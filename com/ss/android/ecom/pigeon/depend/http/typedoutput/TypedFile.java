package com.ss.android.ecom.pigeon.depend.http.typedoutput;

import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.OutputStream;

/* loaded from: classes3.dex */
public class TypedFile implements TypedOutput {
    public final String LIZ;
    public final File LIZIZ;

    @Override // com.ss.android.ecom.pigeon.depend.http.typedoutput.TypedOutput
    public final String mimeType() {
        return this.LIZ;
    }

    @Override // com.ss.android.ecom.pigeon.depend.http.typedoutput.TypedOutput
    public final String fileName() {
        return this.LIZIZ.getName();
    }

    public final int hashCode() {
        return this.LIZIZ.hashCode();
    }

    @Override // com.ss.android.ecom.pigeon.depend.http.typedoutput.TypedOutput
    public final long length() {
        return this.LIZIZ.length();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ.getAbsolutePath());
        sb.append(" (");
        sb.append(this.LIZ);
        sb.append(")");
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TypedFile) {
            return this.LIZIZ.equals(((TypedFile) obj).LIZIZ);
        }
        return false;
    }

    @Override // com.ss.android.ecom.pigeon.depend.http.typedoutput.TypedOutput
    public final void writeTo(OutputStream outputStream) throws IOException {
        byte[] bArr = new byte[4096];
        FileInputStream fileInputStream = new FileInputStream(this.LIZIZ);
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

    public TypedFile(String str, File file) {
        str = str == null ? "application/octet-stream" : str;
        if (file != null) {
            this.LIZ = str;
            this.LIZIZ = file;
            return;
        }
        throw new NullPointerException("file");
    }
}
