package com.tt.miniapp.component.nativeview.camera.qrcode;

import java.nio.charset.Charset;

/* loaded from: classes30.dex */
public final class StringUtils {
    public static final boolean ASSUME_SHIFT_JIS;
    public static final String PLATFORM_DEFAULT_ENCODING;

    static {
        boolean z;
        String strName = Charset.defaultCharset().name();
        PLATFORM_DEFAULT_ENCODING = strName;
        if (!"SJIS".equalsIgnoreCase(strName) && !"EUC_JP".equalsIgnoreCase(strName)) {
            z = false;
        } else {
            z = true;
        }
        ASSUME_SHIFT_JIS = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x00a4  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00d9 A[PHI: r15
      0x00d9: PHI (r15v6 int) = (r15v1 int), (r15v5 int), (r15v1 int) binds: [B:76:0x00bc, B:84:0x00d4, B:26:0x0055] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String guessEncoding(byte[] r18, java.util.Map<com.tt.miniapp.component.nativeview.camera.qrcode.DecodeHintType, ?> r19) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tt.miniapp.component.nativeview.camera.qrcode.StringUtils.guessEncoding(byte[], java.util.Map):java.lang.String");
    }
}
