package com.bytedance.retrofit2.mime;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;

/* loaded from: classes3.dex */
public class TypedFile implements TypedInput, TypedOutput {
    public final File file;
    public final String mimeType;

    @Override // com.bytedance.retrofit2.mime.TypedOutput
    public String md5Stub() {
        return null;
    }

    public File file() {
        return this.file;
    }

    @Override // com.bytedance.retrofit2.mime.TypedInput
    public String mimeType() {
        return this.mimeType;
    }

    @Override // com.bytedance.retrofit2.mime.TypedOutput
    public String fileName() {
        return this.file.getName();
    }

    public int hashCode() {
        return this.file.hashCode();
    }

    @Override // com.bytedance.retrofit2.mime.TypedInput
    public InputStream in() {
        return new FileInputStream(this.file);
    }

    @Override // com.bytedance.retrofit2.mime.TypedInput
    public long length() {
        return this.file.length();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.file.getAbsolutePath());
        sb.append(" (");
        sb.append(mimeType());
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TypedFile) {
            return this.file.equals(((TypedFile) obj).file);
        }
        return false;
    }

    public void writeTo(OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        FileInputStream fileInputStream = new FileInputStream(this.file);
        while (true) {
            try {
                int i = fileInputStream.read(bArr);
                if (i != -1) {
                    outputStream.write(bArr, 0, i);
                } else {
                    return;
                }
            } finally {
                fileInputStream.close();
            }
        }
    }

    public void moveTo(TypedFile typedFile) throws IOException {
        if (mimeType().equals(typedFile.mimeType())) {
            if (this.file.renameTo(typedFile.file())) {
                return;
            } else {
                throw new IOException("Rename failed!");
            }
        }
        throw new IOException("Type mismatch.");
    }

    public TypedFile(String str, File file) {
        str = str == null ? "application/octet-stream" : str;
        if (file != null) {
            this.mimeType = str;
            this.file = file;
            return;
        }
        throw new NullPointerException("file");
    }
}
