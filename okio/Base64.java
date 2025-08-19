package okio;

import kotlin.jvm.internal.Intrinsics;
import okio.ByteString;

/* renamed from: okio.-Base64, reason: invalid class name */
/* loaded from: classes47.dex */
public final class Base64 {
    public static final byte[] BASE64;
    public static final byte[] BASE64_URL_SAFE;

    public static /* synthetic */ void getBASE64$annotations() {
    }

    public static /* synthetic */ void getBASE64_URL_SAFE$annotations() {
    }

    public static final byte[] getBASE64() {
        return BASE64;
    }

    public static final byte[] getBASE64_URL_SAFE() {
        return BASE64_URL_SAFE;
    }

    static {
        ByteString.Companion companion = ByteString.Companion;
        BASE64 = companion.encodeUtf8("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/").getData$okio();
        BASE64_URL_SAFE = companion.encodeUtf8("ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_").getData$okio();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006f  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0061 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final byte[] decodeBase64ToArray(java.lang.String r14) {
        /*
            Method dump skipped, instructions count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: okio.Base64.decodeBase64ToArray(java.lang.String):byte[]");
    }

    public static final String encodeBase64(byte[] bArr, byte[] map) {
        Intrinsics.checkNotNullParameter(bArr, "<this>");
        Intrinsics.checkNotNullParameter(map, "map");
        byte[] bArr2 = new byte[((bArr.length + 2) / 3) * 4];
        int length = bArr.length - (bArr.length % 3);
        int i = 0;
        int i2 = 0;
        while (i < length) {
            int i3 = i + 1;
            byte b = bArr[i];
            int i4 = i3 + 1;
            byte b2 = bArr[i3];
            i = i4 + 1;
            byte b3 = bArr[i4];
            int i5 = i2 + 1;
            bArr2[i2] = map[(b & 255) >> 2];
            int i6 = i5 + 1;
            bArr2[i5] = map[((b & 3) << 4) | ((b2 & 255) >> 4)];
            int i7 = i6 + 1;
            bArr2[i6] = map[((b2 & 15) << 2) | ((b3 & 255) >> 6)];
            i2 = i7 + 1;
            bArr2[i7] = map[b3 & 63];
        }
        int length2 = bArr.length - length;
        if (length2 != 1) {
            if (length2 == 2) {
                byte b4 = bArr[i];
                byte b5 = bArr[i + 1];
                int i8 = i2 + 1;
                bArr2[i2] = map[(b4 & 255) >> 2];
                int i9 = i8 + 1;
                bArr2[i8] = map[((b4 & 3) << 4) | ((b5 & 255) >> 4)];
                bArr2[i9] = map[(b5 & 15) << 2];
                bArr2[i9 + 1] = 61;
            }
        } else {
            byte b6 = bArr[i];
            int i10 = i2 + 1;
            bArr2[i2] = map[(b6 & 255) >> 2];
            int i11 = i10 + 1;
            bArr2[i10] = map[(b6 & 3) << 4];
            bArr2[i11] = 61;
            bArr2[i11 + 1] = 61;
        }
        return _JvmPlatformKt.toUtf8String(bArr2);
    }

    public static /* synthetic */ String encodeBase64$default(byte[] bArr, byte[] bArr2, int i, Object obj) {
        if ((i & 1) != 0) {
            bArr2 = BASE64;
        }
        return encodeBase64(bArr, bArr2);
    }
}
