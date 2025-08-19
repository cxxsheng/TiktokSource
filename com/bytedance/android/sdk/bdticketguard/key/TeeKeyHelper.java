package com.bytedance.android.sdk.bdticketguard.key;

import X.AbstractC813310Voc;
import X.AbstractC813420Von;
import X.AbstractC813540Voz;
import X.C21751019xh;
import X.C812910Vny;
import X.C813300Vob;
import X.C813360Voh;
import X.C813440Vop;
import X.C813550Vp0;
import android.content.Context;
import android.util.Base64;
import android.util.Log;
import com.bytedance.android.sdk.bdticketguard.AttestationLocalException;
import com.bytedance.android.sdk.bdticketguard.TicketGuardEventHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.nio.charset.Charset;
import java.security.KeyPair;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.PrivateKey;
import java.security.cert.Certificate;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS404S0000000_45;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class TeeKeyHelper extends AbstractC813310Voc<C813550Vp0, Certificate> {
    public boolean LJI;
    public final String LJII;

    @Override // X.AbstractC813310Voc
    public final String LIZLLL() {
        return "tee_create_key_log";
    }

    @Override // X.AbstractC813310Voc
    public final String LJFF() {
        return "sp_key_private_key";
    }

    @Override // X.AbstractC813310Voc
    public final String LJII() {
        return "sp_key_public_key";
    }

    @Override // X.AbstractC813310Voc
    public final boolean LIZ() {
        C813550Vp0 c813550Vp0 = (C813550Vp0) this.LIZ;
        if (c813550Vp0 == null) {
            return false;
        }
        c813550Vp0.LIZJ = LJIILIIL(c813550Vp0.LIZIZ);
        return c813550Vp0.LIZ();
    }

    public final String LJIILL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("client_cert_");
        sb.append(this.LJFF);
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC813310Voc
    public final boolean LIZIZ() {
        try {
            String str = this.LJFF;
            LJI();
            LJ();
            KeyStore keyStore = KeyStore.getInstance("AndroidKeyStore");
            keyStore.load(null);
            return keyStore.containsAlias(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sd.bdticketguard.key7.TeeKeyHelper", "containsAlias", "java/lang/Throwable", ProfileManager.VERSION);
            LJIIJJI("contains alias", th);
            throw th;
        }
    }

    public final String LJIILIIL(KeyPair keyPair) throws JSONException {
        int i = 1;
        while (true) {
            String str = null;
            if (i > 3) {
                return null;
            }
            try {
                String strLIZIZ = C21751019xh.LIZIZ(this.LJII, keyPair);
                C812910Vny.LIZ("TeeKeyHelper", "生成 csr 成功");
                TicketGuardEventHelper.LJI(0, i, null);
                str = strLIZIZ;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sd.bdticketguard.key7.TeeKeyHelper", "realGenCsr", "java/lang/Throwable", ProfileManager.VERSION);
                LJIIJJI("generate csr", th);
                C812910Vny.LIZJ(6, "TeeKeyHelper", "生成 csr 失败", th);
                TicketGuardEventHelper.LJI(3001, i, th);
            }
            if (str != null) {
                return str;
            }
            i++;
        }
    }

    public final Boolean LJIILLIIL(byte[] bArr) {
        C813550Vp0 c813550Vp0 = (C813550Vp0) this.LIZ;
        Boolean boolValueOf = null;
        if (c813550Vp0 != null) {
            try {
                PrivateKey privateKey = c813550Vp0.LIZIZ.getPrivate();
                Intrinsics.checkExpressionValueIsNotNull(privateKey, "it.keyPair.private");
                boolValueOf = Boolean.valueOf(C21751019xh.LIZLLL(privateKey, bArr));
                return boolValueOf;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sd.bdticketguard.key7.TeeKeyHelper", "isKeyMatch", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return boolValueOf;
    }

    @Override // X.AbstractC813310Voc
    public final AbstractC813540Voz LIZJ(String str) throws JSONException {
        String str2;
        KeyPair keyPairLIZJ;
        for (int i = 1; i <= 3; i++) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            try {
                str2 = str;
                String str3 = this.LJFF;
                Intrinsics.checkExpressionValueIsNotNull(this.LIZIZ.edit(), "sp.edit()");
                LJI();
                LJ();
                keyPairLIZJ = C21751019xh.LIZJ(str3);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sd.bdticketguard.key7.TeeKeyHelper", "realGenKey", "java/lang/Throwable", ProfileManager.VERSION);
                LJIIJJI("generate key", th);
                C812910Vny.LIZJ(6, "TeeKeyHelper", "生成 Key pair 失败", th);
                TicketGuardEventHelper.LJII(-1, th, System.currentTimeMillis() - jCurrentTimeMillis, true, i, str2);
            }
            if (keyPairLIZJ != null) {
                C812910Vny.LIZ("TeeKeyHelper", "生成 Key pair 成功");
                TicketGuardEventHelper.LJII(0, null, System.currentTimeMillis() - jCurrentTimeMillis, true, i, str2);
                return new C813550Vp0(true, keyPairLIZJ, LJIILIIL(keyPairLIZJ), null);
            }
            C812910Vny.LIZ("TeeKeyHelper", "生成 Key pair 失败");
            TicketGuardEventHelper.LJII(-1, null, System.currentTimeMillis() - jCurrentTimeMillis, true, i, str2);
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:29:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x0153  */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v3, types: [X.0Voc, com.bytedance.android.sdk.bdticketguard.key.TeeKeyHelper] */
    @Override // X.AbstractC813310Voc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.AbstractC813540Voz LJIIIIZZ(java.lang.String r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 342
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.sdk.bdticketguard.key.TeeKeyHelper.LJIIIIZZ(java.lang.String):X.0Voz");
    }

    public TeeKeyHelper(Context context, String str) {
        super(context);
        this.LJII = str;
        this.LJI = this.LIZIZ.getBoolean("has_ever_fail", false);
    }

    public static void LJIIL(AbstractC813420Von abstractC813420Von, AbstractC813420Von abstractC813420Von2) throws KeyStoreException {
        C812910Vny.LIZJ(5, "TeeKeyHelper", "deleteAttestationKey", null);
        KeyStore keyStoreLIZIZ = abstractC813420Von.LIZIZ();
        if (keyStoreLIZIZ.containsAlias("bd_ticket_guard_key_attestation")) {
            C812910Vny.LIZIZ("TeeKeyHelper", "Key attestation, need regenerate, delete old key");
            keyStoreLIZIZ.deleteEntry("bd_ticket_guard_key_attestation");
        }
        if (!Intrinsics.areEqual(abstractC813420Von2.LIZLLL(), abstractC813420Von.LIZLLL())) {
            KeyStore keyStoreLIZIZ2 = abstractC813420Von2.LIZIZ();
            if (keyStoreLIZIZ2.containsAlias("bd_ticket_guard_key_attestation")) {
                C812910Vny.LIZIZ("TeeKeyHelper", "Key attestation, need regenerate, delete old key");
                keyStoreLIZIZ2.deleteEntry("bd_ticket_guard_key_attestation");
            }
        }
    }

    public final void LJIIJJI(String str, Throwable th) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(" fail, error=");
        sb.append(Log.getStackTraceString(th));
        C812910Vny.LIZ("TeeKeyHelper", StringBuilderCache.release(sb));
        if (!this.LJI) {
            this.LJI = true;
            this.LIZIZ.edit().putBoolean("has_ever_fail", true).apply();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.lang.Object[], java.security.cert.Certificate[]] */
    public static String LJIILJJIL(C813300Vob c813300Vob, C813360Voh c813360Voh) throws KeyStoreException {
        boolean z;
        boolean z2;
        boolean z3 = false;
        if (c813360Voh.LIZ.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        C813440Vop.LIZ((TeeKeyHelper$getAttestationCertChainEncoded$1) new Function0<Pair<? extends Integer, ? extends String>>() { // from class: com.bytedance.android.sdk.bdticketguard.key.TeeKeyHelper$getAttestationCertChainEncoded$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Pair<? extends Integer, ? extends String> invoke() {
                return TuplesKt.to(-1004, "teePublicKey is empty");
            }
        }, z);
        if (c813360Voh.LIZJ.length() > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        C813440Vop.LIZ((TeeKeyHelper$getAttestationCertChainEncoded$2) new Function0<Pair<? extends Integer, ? extends String>>() { // from class: com.bytedance.android.sdk.bdticketguard.key.TeeKeyHelper$getAttestationCertChainEncoded$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Pair<? extends Integer, ? extends String> invoke() {
                return TuplesKt.to(-1004, "reePublicKey is empty");
            }
        }, z2);
        KeyStore keyStoreLIZIZ = c813360Voh.LIZLLL.LIZIZ();
        boolean zContainsAlias = keyStoreLIZIZ.containsAlias("bd_ticket_guard_key_attestation");
        c813300Vob.LJIIIIZZ();
        String certificateChain = "getAttestationCertChain";
        if (zContainsAlias && !c813360Voh.LJ) {
            C812910Vny.LIZIZ("TeeKeyHelper", "Key attestation, key already exists");
        } else {
            C812910Vny.LIZIZ("TeeKeyHelper", "Key attestation, genAttestationKey");
            try {
                C21751019xh.LIZ(c813300Vob, c813360Voh);
                c813300Vob.LJII();
                C21751019xh.LIZ = true;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.sd.bdticketguard.key7.TeeApi", "getAttestationCertChain", "java/lang/Throwable", ProfileManager.VERSION);
                throw new AttestationLocalException(c813300Vob, -1101, "genAttestationKeyPair fail", th);
            }
        }
        try {
            certificateChain = keyStoreLIZIZ.getCertificateChain("bd_ticket_guard_key_attestation");
            if (certificateChain != 0) {
                if (certificateChain.length == 0) {
                    z3 = true;
                }
                if (!z3) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Key attestation success, certChain size=");
                    sb.append(certificateChain.length);
                    C812910Vny.LIZIZ("TeeKeyHelper", StringBuilderCache.release(sb));
                    c813300Vob.LIZLLL(certificateChain.length);
                    try {
                        String strJoinToString$default = ArraysKt___ArraysKt.joinToString$default((Object[]) certificateChain, Constants.ACCEPT_TIME_SEPARATOR_SP, (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, AFLambdaS404S0000000_45.get$arr$(0), 30, (Object) null);
                        Charset charset = Charsets.UTF_8;
                        if (strJoinToString$default != null) {
                            byte[] bytes = strJoinToString$default.getBytes(charset);
                            Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
                            String encoded = Base64.encodeToString(bytes, 2);
                            Intrinsics.checkExpressionValueIsNotNull(encoded, "encoded");
                            return encoded;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.sd.bdticketguard.key7.TeeKeyHelper", "getAttestationCertChainEncoded", "java/lang/Throwable", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("getAttestationCertChainEncoded fail, ");
                        sb2.append(Log.getStackTraceString(th2));
                        C812910Vny.LIZIZ("TeeKeyHelper", StringBuilderCache.release(sb2));
                        throw new AttestationLocalException(c813300Vob, -1103, "encode cert chain failed", th2);
                    }
                }
            }
            throw new AttestationLocalException(c813300Vob, -1102, "getCertificateChain fail, certChain is empty", null);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.a.sd.bdticketguard.key7.TeeApi", certificateChain, "java/lang/Throwable", ProfileManager.VERSION);
            throw new AttestationLocalException(c813300Vob, -1102, "getCertificateChain fail", th3);
        }
    }
}
