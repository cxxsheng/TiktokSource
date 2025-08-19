package com.bytedance.badger.module;

import O.O;
import X.C0I6R;
import X.C0I6X;
import X.C0IIP;
import X.C21751119xi;
import X.C2353411Gxc;
import X.C465240I6d;
import X.InterfaceC465250I6e;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.security.keystore.KeyGenParameterSpec;
import com.GlobalProxyLancet;
import com.bytedance.badger.data.BadgerResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.IOException;
import java.security.InvalidAlgorithmParameterException;
import java.security.KeyPairGenerator;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.reflect.KProperty;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class SoterProvider extends BadgerModuleBase {
    @Override // com.bytedance.badger.module.BadgerModuleBase
    public final BadgerResult LIZ(Context context) {
        String strC;
        String strLIZJ;
        String str;
        try {
            if (C0I6R.LIZIZ()) {
                strLIZJ = LIZIZ();
                str = "provider";
            } else {
                strLIZJ = LIZJ(context);
                str = "service";
            }
            Pair pair = TuplesKt.to(strLIZJ, str);
            return new BadgerResult.Success(MapsKt__MapsKt.mapOf(TuplesKt.to("soter", (String) pair.getFirst()), TuplesKt.to("type", (String) pair.getSecond())));
        } catch (Throwable th) {
            if (th instanceof b) {
                strC = "timeout";
            } else {
                new StringBuilder();
                strC = O.C(th.getClass().getName(), " ", th.getMessage());
            }
            return new BadgerResult.Failure(-2001, strC);
        }
    }

    @Override // com.bytedance.badger.module.BadgerModuleBase
    public String getName() {
        return "soter";
    }

    public static String LIZIZ() throws NoSuchAlgorithmException, IOException, KeyStoreException, CertificateException, NoSuchProviderException, InvalidAlgorithmParameterException {
        boolean z;
        KeyStore keyStore;
        try {
            keyStore = KeyStore.getInstance(C0I6R.LJFF);
            keyStore.load(null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.badger.mod.SoterProvider", "b", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("hasAskProvider exception: ");
            sb.append(e.getMessage());
            C465240I6d.LIZ("Soter", StringBuilderCache.release(sb));
        }
        if (keyStore.getCertificate("Abc1") != null) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", C0I6R.LJFF);
            keyPairGenerator.initialize(new KeyGenParameterSpec.Builder("Abc1.addcounter.auto_signed_when_get_pubkey_attk", 16).setDigests("SHA-256").setSignaturePaddings("PSS").build());
            keyPairGenerator.generateKeyPair();
        }
        KeyStore keyStore2 = KeyStore.getInstance(C0I6R.LJFF);
        keyStore2.load(null);
        String string = JSONObjectProtectorUtils.getString(new JSONObject(new String(C21751119xi.LIZIZ((X509Certificate) keyStore2.getCertificate("Abc1")))), "cpu_id");
        Intrinsics.checkExpressionValueIsNotNull(string, "Soter.GetDeviceIdByAskProvider()");
        return string;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LIZJ(Context context) {
        CountDownLatch countDownLatch = new CountDownLatch(1);
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        C0I6R.LIZIZ = new C0I6X(objectRef, countDownLatch);
        if (C0I6R.LIZJ) {
            if (C0I6R.LIZIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("已经初始化，直接返回,");
                sb.append(ThreadMethodProxy.currentThread().getName());
                String strRelease = StringBuilderCache.release(sb);
                InterfaceC465250I6e interfaceC465250I6e = C465240I6d.LIZ;
                if (interfaceC465250I6e != null) {
                    interfaceC465250I6e.d(strRelease);
                }
                ((C0I6X) C0I6R.LIZIZ).LIZ();
            }
        } else {
            Intent intent = new Intent();
            intent.setAction("com.tencent.soter.soterserver.ISoterService");
            intent.setPackage("com.tencent.soter.soterserver");
            intent.setComponent(new ComponentName("com.tencent.soter.soterserver", "com.tencent.soter.soterserver.SoterService"));
            C0I6R.LIZJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(context, intent, C0I6R.LIZLLL, 1);
        }
        C2353411Gxc.LJIIL.getClass();
        C0IIP c0iip = C2353411Gxc.LJIIIZ;
        KProperty[] kPropertyArr = C2353411Gxc.LIZ;
        if (countDownLatch.await(((Number) c0iip.LIZ()).longValue(), TimeUnit.MILLISECONDS)) {
            return (String) objectRef.element;
        }
        throw new b();
    }
}
