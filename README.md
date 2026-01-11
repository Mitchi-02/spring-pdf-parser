# PDF Form Parser

## Endpoints

### Extract PDF Form Fields
```
POST /api/forms/extract-data
```
Extracts form fields from a PDF file.

**Parameters:**
- `file` (multipart/form-data) - PDF file with form fields
- `userId` (form-data) - User ID
- `documentTitle` (form-data) - Document title

### Serve File
```
GET /api/files/{filename}
```
Serves uploaded PDF files.

**Parameters:**
- `filename` (path) - The filename to retrieve