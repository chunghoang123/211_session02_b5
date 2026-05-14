# Web Service Than den

## Phan 1 - Phan tich logic

Web Service dung REST API de bieu dien 3 dieu uoc:

| Dieu uoc | Method | Endpoint | Y nghia |
| --- | --- | --- | --- |
| Tao vat pham phep thuat | `POST` | `/api/genie/wishes/items` | Tao mot tai nguyen moi nen dung `POST`, thanh cong tra `201 Created`. |
| Doi trang thai vat pham | `PATCH` | `/api/genie/wishes/items/{id}/status` | Cap nhat mot phan tai nguyen nen dung `PATCH`, thanh cong tra `200 OK`. |
| Nhan loi tien tri | `GET` | `/api/genie/wishes/fortune` | Lay thong tin ngau nhien, khong can request body, thanh cong tra `200 OK`. |

Ma trang thai HTTP:

- `201 Created`: dieu uoc tao vat pham thanh cong.
- `200 OK`: dieu uoc lay thong tin hoac cap nhat trang thai thanh cong.
- `400 Bad Request`: du lieu request khong hop le, vi du thieu `name`, `purpose`, hoac `status`.
- `403 Forbidden`: dieu uoc bi cam hoac da het 3 luot uoc.
- `404 Not Found`: cap nhat vat pham khong ton tai.
- `500 Internal Server Error`: loi ngoai y muon.

Lich su dieu uoc duoc luu tam thoi trong bo nho bang `List<WishHistoryEntry>`. Moi dieu uoc thanh cong hoac bi tu choi do loi nghiep vu deu duoc ghi lai voi thoi gian, endpoint, loai dieu uoc, trang thai va thong diep. Truy xuat bang `GET /api/genie/history`. Endpoint xem lich su khong tinh la mot dieu uoc.

## Phan 2 - Huong dan chay va kiem thu

Chay ung dung:

```powershell
.\gradlew.bat bootRun
```

Base URL:

```text
http://localhost:8080
```

### 1. Tao vat pham phep thuat

`POST /api/genie/wishes/items`

```json
{
  "name": "Den soi viec lam",
  "purpose": "Goi y cong viec Java tot hon"
}
```

Thanh cong: `201 Created`.

### 2. Doi trang thai vat pham

`PATCH /api/genie/wishes/items/1/status`

```json
{
  "status": "ACTIVE"
}
```

Thanh cong: `200 OK`.

### 3. Nhan loi tien tri

`GET /api/genie/wishes/fortune`

Thanh cong: `200 OK`.

### 4. Xem lich su

`GET /api/genie/history`

Thanh cong: `200 OK`.

### Test loi trong Postman

Request thieu du lieu:

```json
{
  "name": ""
}
```

Ket qua mong doi: `400 Bad Request`.

Dieu uoc bi cam:

```json
{
  "name": "Them dieu uoc",
  "purpose": "Toi muon co thêm điều ước"
}
```

Ket qua mong doi: `403 Forbidden`.

Sau khi da co 3 dieu uoc thanh cong, gui bat ky dieu uoc nao tiep theo se nhan:

```json
{
  "message": "Thần đèn đã hết lượt ước!"
}
```
