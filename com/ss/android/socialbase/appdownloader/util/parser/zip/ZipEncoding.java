package com.ss.android.socialbase.appdownloader.util.parser.zip;

import java.nio.ByteBuffer;

/* loaded from: classes49.dex */
public interface ZipEncoding {
    boolean canEncode(String str);

    String decode(byte[] bArr);

    ByteBuffer encode(String str);
}
