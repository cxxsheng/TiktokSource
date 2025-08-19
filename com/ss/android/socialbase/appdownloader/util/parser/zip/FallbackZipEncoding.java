package com.ss.android.socialbase.appdownloader.util.parser.zip;

import java.nio.ByteBuffer;

/* loaded from: classes30.dex */
public class FallbackZipEncoding implements ZipEncoding {
    public final String charset;

    @Override // com.ss.android.socialbase.appdownloader.util.parser.zip.ZipEncoding
    public boolean canEncode(String str) {
        return true;
    }

    public FallbackZipEncoding() {
    }

    public FallbackZipEncoding(String str) {
        this.charset = str;
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.zip.ZipEncoding
    public String decode(byte[] bArr) {
        String str = this.charset;
        if (str == null) {
            return new String(bArr);
        }
        return new String(bArr, str);
    }

    @Override // com.ss.android.socialbase.appdownloader.util.parser.zip.ZipEncoding
    public ByteBuffer encode(String str) {
        String str2 = this.charset;
        if (str2 == null) {
            return ByteBuffer.wrap(str.getBytes());
        }
        return ByteBuffer.wrap(str.getBytes(str2));
    }
}
