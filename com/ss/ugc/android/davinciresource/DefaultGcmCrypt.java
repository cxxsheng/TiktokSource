package com.ss.ugc.android.davinciresource;

import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.ugc.android.davinciresource.jni.DAVGcmCryptFunc;
import com.ss.ugc.android.davinciresource.jni.DAVLogLevel;
import com.ss.ugc.android.davinciresource.jni.DAVLoggerListener;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* loaded from: classes40.dex */
public final class DefaultGcmCrypt extends DAVGcmCryptFunc {
    public static final DefaultGcmCrypt INSTANCE = new DefaultGcmCrypt();

    @Override // com.ss.ugc.android.davinciresource.jni.DAVGcmCryptFunc
    public String decrypt(String str, String str2) throws BadPaddingException, NoSuchPaddingException, IllegalBlockSizeException, NoSuchAlgorithmException, InvalidKeyException, InvalidAlgorithmParameterException {
        byte[] bytes;
        try {
            byte[] bArr = new byte[12];
            if (str != null) {
                bytes = str.getBytes(Charsets.UTF_8);
                Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
            } else {
                bytes = null;
            }
            Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
            cipher.init(2, new SecretKeySpec(bytes, "AES"), new GCMParameterSpec(128, bArr));
            byte[] bArrDoFinal = cipher.doFinal(Base64.decode(str2, 0));
            Intrinsics.checkExpressionValueIsNotNull(bArrDoFinal, "cipher.doFinal(Base64.de…aString, Base64.DEFAULT))");
            return new String(bArrDoFinal, Charsets.UTF_8);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.a.davinciresource.DefaultGcmCrypt", "dec1", "java/lang/Exception", ProfileManager.VERSION);
            DAVLoggerListener logger = DavinciResource.INSTANCE.getLogger();
            if (logger != null) {
                DAVLogLevel dAVLogLevel = DAVLogLevel.LEVEL_ERROR;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("DefaultGcmCrypt: Error while decrypting ");
                sb.append(str2);
                sb.append(", exception: ");
                sb.append(e);
                logger.onLog(dAVLogLevel, StringBuilderCache.release(sb));
                return "";
            }
            return "";
        }
    }
}
