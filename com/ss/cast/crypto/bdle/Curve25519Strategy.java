package com.ss.cast.crypto.bdle;

import O.O;
import X.C21757719ym;
import X.C21757819yn;
import X.C21758019yp;
import X.InterfaceC21757919yo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.byted.cast.common.CastLogger;
import com.byted.cast.common.ContextManager;
import com.byted.cast.common.crypto.JavaCryptoUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.nio.ByteBuffer;
import java.security.SecureRandom;
import java.util.UUID;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

/* loaded from: classes41.dex */
public final class Curve25519Strategy implements InterfaceC21757919yo {
    public static String LJFF;
    public static String LJI;
    public final ThreadLocal<Cipher> LIZ = new ThreadLocal<>();
    public final SecureRandom LIZIZ = new SecureRandom();
    public final ContextManager.CastContext LIZJ;
    public final CastLogger LIZLLL;
    public C21757719ym LJ;

    public static native byte[] curve25519Donna(byte[] bArr, byte[] bArr2);

    public static native byte[] getPublic(byte[] bArr);

    public static native byte[] makePrivate(byte[] bArr);

    public static native byte[] makeSharedSecret(byte[] bArr, byte[] bArr2);

    static {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("Curve25519Donna");
    }

    @Override // X.InterfaceC21757919yo
    public final C21757719ym LIZ() {
        LIZLLL();
        return this.LJ;
    }

    public final Cipher LJ() {
        Cipher cipher = this.LIZ.get();
        if (cipher == null) {
            try {
                cipher = Cipher.getInstance("AES/GCM/NoPadding");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.cas.crypto.bdle.Curve25519Strategy", "getCipher", "java/lang/Throwable", ProfileManager.VERSION);
                this.LIZLLL.d("Curve25519Strategy", O.C("create cipher error: ", th.getMessage()));
            }
            this.LIZ.set(cipher);
            return this.LIZ.get();
        }
        return cipher;
    }

    public final void LIZLLL() {
        if (this.LJ == null) {
            this.LJ = new C21757719ym();
        }
        if (TextUtils.isEmpty(this.LJ.LJFF)) {
            if (TextUtils.isEmpty(C21757819yn.LIZIZ)) {
                C21757819yn.LIZIZ = "1.0";
            }
            this.LJ.LJFF = C21757819yn.LIZIZ;
        }
        if (TextUtils.isEmpty(this.LJ.LIZ)) {
            if (TextUtils.isEmpty(LJFF)) {
                LJFF = UUID.randomUUID().toString().replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
            }
            this.LJ.LIZ = LJFF;
        }
        if (TextUtils.isEmpty(this.LJ.LIZIZ) || TextUtils.isEmpty(this.LJ.LIZJ)) {
            if (TextUtils.isEmpty(LJI) || TextUtils.isEmpty(C21757819yn.LIZ)) {
                byte[] bArrMakePrivate = makePrivate(this.LJ.LIZ.getBytes());
                LJI = JavaCryptoUtil.base64EncodeWithNoWrap(bArrMakePrivate);
                C21757819yn.LIZ = JavaCryptoUtil.base64EncodeWithNoWrap(getPublic(bArrMakePrivate));
            }
            C21757719ym c21757719ym = this.LJ;
            c21757719ym.LIZIZ = LJI;
            c21757719ym.LIZJ = C21757819yn.LIZ;
        }
    }

    public Curve25519Strategy(ContextManager.CastContext castContext) {
        this.LIZJ = castContext;
        this.LIZLLL = ContextManager.getLogger(castContext);
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00aa  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0154  */
    @Override // X.InterfaceC21757919yo
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LIZIZ(java.lang.String r20, java.util.Map<java.lang.String, java.lang.Object> r21) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.cast.crypto.bdle.Curve25519Strategy.LIZIZ(java.lang.String, java.util.Map):int");
    }

    @Override // X.InterfaceC21757919yo
    public final String LIZJ(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            C21758019yp.LIZ(this.LIZJ, str, "CRYPTO_ACTION_ENCRYPT", "failure", "", 304, "originContent is empty");
            return "DEFAULT_CRYPTO_RESULT_ERROR";
        }
        CastLogger castLogger = this.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("encrypt: UUID: ");
        sb.append(this.LJ.LIZ);
        sb.append(", selfPriKey: ");
        sb.append(this.LJ.LIZIZ);
        sb.append(", selfPubKey: ");
        sb.append(this.LJ.LIZJ);
        sb.append(", peerPubKey: ");
        sb.append(this.LJ.LIZLLL);
        sb.append(", AESKey: ");
        sb.append(JavaCryptoUtil.base64EncodeWithNoWrap(this.LJ.LJ));
        castLogger.d("Curve25519Strategy", StringBuilderCache.release(sb));
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i2 * 1000;
            if (i3 >= str2.length()) {
                break;
            }
            CastLogger castLogger2 = this.LIZLLL;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("originContent[");
            sb2.append((str2.length() / 1000) + 1);
            sb2.append("/");
            i2++;
            sb2.append(i2);
            sb2.append("]: ");
            int length = i2 * 1000;
            if (length > str2.length()) {
                length = str2.length();
            }
            sb2.append(str2.substring(i3, length));
            castLogger2.d("Curve25519Strategy", StringBuilderCache.release(sb2));
        }
        try {
            byte[] bArr = new byte[16];
            this.LIZIZ.nextBytes(bArr);
            Cipher cipherLJ = LJ();
            cipherLJ.init(1, new SecretKeySpec(this.LJ.LJ, "AES"), new IvParameterSpec(bArr, 0, 16));
            byte[] bArrDoFinal = cipherLJ.doFinal(str2.getBytes("utf-8"));
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(18 + bArrDoFinal.length);
            byteBufferAllocate.put((byte) -68);
            byteBufferAllocate.put((byte) 16);
            byteBufferAllocate.put(bArr);
            byteBufferAllocate.put(bArrDoFinal);
            String strBase64EncodeWithNoWrap = JavaCryptoUtil.base64EncodeWithNoWrap(byteBufferAllocate.array());
            while (true) {
                int i4 = i * 1000;
                if (i4 < strBase64EncodeWithNoWrap.length()) {
                    CastLogger castLogger3 = this.LIZLLL;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("encrypt result[");
                    sb3.append((strBase64EncodeWithNoWrap.length() / 1000) + 1);
                    sb3.append("/");
                    i++;
                    sb3.append(i);
                    sb3.append("]: ");
                    int length2 = i * 1000;
                    if (length2 > strBase64EncodeWithNoWrap.length()) {
                        length2 = strBase64EncodeWithNoWrap.length();
                    }
                    sb3.append(strBase64EncodeWithNoWrap.substring(i4, length2));
                    castLogger3.d("Curve25519Strategy", StringBuilderCache.release(sb3));
                } else {
                    C21758019yp.LIZ(this.LIZJ, str, "CRYPTO_ACTION_ENCRYPT", "success", "", -1, "");
                    return strBase64EncodeWithNoWrap;
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.cas.crypto.bdle.Curve25519Strategy", "enc1", "java/lang/Throwable", ProfileManager.VERSION);
            this.LIZLLL.e("Curve25519Strategy", "encrypt error: " + th.getLocalizedMessage());
            C21758019yp.LIZ(this.LIZJ, str, "CRYPTO_ACTION_ENCRYPT", "failure", "", 306, "encrypt algorithm error: " + th.getLocalizedMessage());
            return "DEFAULT_CRYPTO_RESULT_ERROR";
        }
    }

    @Override // X.InterfaceC21757919yo
    public final String decrypt(String str, String str2) {
        if (TextUtils.isEmpty(str2)) {
            C21758019yp.LIZ(this.LIZJ, str, "CRYPTO_ACTION_DECRYPT", "failure", "", 405, "encodedContent is empty");
            return "DEFAULT_CRYPTO_RESULT_ERROR";
        }
        CastLogger castLogger = this.LIZLLL;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("decrypt: UUID: ");
        sb.append(this.LJ.LIZ);
        sb.append(", selfPriKey: ");
        sb.append(this.LJ.LIZIZ);
        sb.append(", selfPubKey: ");
        sb.append(this.LJ.LIZJ);
        sb.append(", peerPubKey: ");
        sb.append(this.LJ.LIZLLL);
        sb.append(", AESKey: ");
        sb.append(JavaCryptoUtil.base64EncodeWithNoWrap(this.LJ.LJ));
        castLogger.d("Curve25519Strategy", StringBuilderCache.release(sb));
        int i = 0;
        int i2 = 0;
        while (true) {
            int i3 = i2 * 1000;
            if (i3 < str2.length()) {
                CastLogger castLogger2 = this.LIZLLL;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("encodedContent[");
                sb2.append((str2.length() / 1000) + 1);
                sb2.append("/");
                i2++;
                sb2.append(i2);
                sb2.append("]: ");
                int length = i2 * 1000;
                if (length > str2.length()) {
                    length = str2.length();
                }
                sb2.append(str2.substring(i3, length));
                castLogger2.d("Curve25519Strategy", StringBuilderCache.release(sb2));
            } else {
                try {
                    break;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.cas.crypto.bdle.Curve25519Strategy", "dec1", "java/lang/Throwable", ProfileManager.VERSION);
                    CastLogger castLogger3 = this.LIZLLL;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("decrypt error: ");
                    sb3.append(th.getLocalizedMessage());
                    castLogger3.e("Curve25519Strategy", StringBuilderCache.release(sb3));
                    ContextManager.CastContext castContext = this.LIZJ;
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("decrypt algorithm error: ");
                    sb4.append(th.getLocalizedMessage());
                    C21758019yp.LIZ(castContext, str, "CRYPTO_ACTION_DECRYPT", "failure", "", 407, StringBuilderCache.release(sb4));
                    return "DEFAULT_CRYPTO_RESULT_ERROR";
                }
            }
        }
        byte[] bArrBase64DecodeWithNoWrap = JavaCryptoUtil.base64DecodeWithNoWrap(str2);
        byte[] bArr = new byte[16];
        System.arraycopy(bArrBase64DecodeWithNoWrap, 2, bArr, 0, 16);
        Cipher cipherLJ = LJ();
        cipherLJ.init(2, new SecretKeySpec(this.LJ.LJ, "AES"), new IvParameterSpec(bArr, 0, 16));
        String str3 = new String(cipherLJ.doFinal(bArrBase64DecodeWithNoWrap, 18, bArrBase64DecodeWithNoWrap.length - 18), "utf-8");
        while (true) {
            int i4 = i * 1000;
            if (i4 < str3.length()) {
                CastLogger castLogger4 = this.LIZLLL;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("decrypt result[");
                sb5.append((str3.length() / 1000) + 1);
                sb5.append("/");
                i++;
                sb5.append(i);
                sb5.append("]: ");
                int length2 = i * 1000;
                if (length2 > str3.length()) {
                    length2 = str3.length();
                }
                sb5.append(str3.substring(i4, length2));
                castLogger4.d("Curve25519Strategy", StringBuilderCache.release(sb5));
            } else {
                C21758019yp.LIZ(this.LIZJ, str, "CRYPTO_ACTION_DECRYPT", "success", "", -1, "");
                return str3;
            }
        }
    }
}
