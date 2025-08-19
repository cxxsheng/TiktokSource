package com.bytedance.badger;

import O.O;
import X.C0I6W;
import X.C0IIQ;
import X.C0UR2;
import X.C0VTD;
import X.C0VXH;
import X.C20305114Qk;
import X.C2353411Gxc;
import X.C465230I6c;
import X.C465240I6d;
import X.InterfaceC2353421Gxd;
import X.InterfaceC2353431Gxe;
import android.content.Context;
import android.os.Build;
import com.GlobalProxyLancet;
import com.bytedance.badger.e.d;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.nio.charset.Charset;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TypeCastException;
import kotlin.UInt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class BadgerCore implements IBadger {
    public static final C465230I6c Companion = new C465230I6c();
    public static final Lazy instance$delegate = LazyKt__LazyJVMKt.lazy(b.a);
    public volatile Context applicationContext;
    public volatile Function0 deviceIdGetter;
    public volatile boolean isCoreInitialized;
    public volatile boolean isInitialized;
    public volatile C0VTD netRequestInterface;

    private final native String nativeGetInformationEncoded(String str, int i, int i2, int[] iArr);

    private final native int nativeHash(byte[] bArr);

    private final native void nativeInit();

    private final native void nativeUpdateDeviceInfo(String str, String str2);

    private final native void nativeUpdateDisabledFeatures(String[] strArr);

    public final String genChallenge(String str, long j) {
        if (!initCore()) {
            throw new IllegalStateException("BadgerCore init failed");
        }
        String str2 = str + j;
        Charset charset = Charsets.UTF_8;
        if (str2 == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        byte[] bytes = str2.getBytes(charset);
        Intrinsics.checkExpressionValueIsNotNull(bytes, "(this as java.lang.String).getBytes(charset)");
        int iNativeHash = nativeHash(bytes);
        UInt.m1961constructorimpl(iNativeHash);
        return UInt.m2007toStringimpl(iNativeHash);
    }

    @Override // com.bytedance.badger.IBadger
    public Context getContext() {
        if (!this.isInitialized) {
            throw new IllegalStateException("Badger not initialized");
        }
        Context context = this.applicationContext;
        if (context == null) {
            Intrinsics.throwUninitializedPropertyAccessException("applicationContext");
        }
        return context;
    }

    public final String getDeviceId() {
        Function0 function0 = this.deviceIdGetter;
        if (function0 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("deviceIdGetter");
        }
        return (String) function0.invoke();
    }

    @Override // com.bytedance.badger.IBadger
    public C0VTD getNetRequestInterface() {
        if (!this.isInitialized) {
            throw new IllegalStateException("Badger not initialized");
        }
        C0VTD c0vtd = this.netRequestInterface;
        if (c0vtd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("netRequestInterface");
        }
        return c0vtd;
    }

    @Override // com.bytedance.badger.IBadger
    public InterfaceC2353421Gxd getNetworkHandler() {
        return d.c;
    }

    @Override // com.bytedance.badger.IBadger
    public boolean isInitialized() {
        return this.isInitialized;
    }

    @Override // com.bytedance.badger.IBadger
    public boolean initCore() {
        if (this.isCoreInitialized) {
            return true;
        }
        C2353411Gxc c2353411Gxc = C2353411Gxc.LJIIL;
        if (!C2353411Gxc.LIZ()) {
            return false;
        }
        synchronized (this) {
            if (this.isCoreInitialized) {
                return true;
            }
            try {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_LoadSoLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_JatoBoostLancet_loadLibrary_com_ss_android_ugc_aweme_lancet_ExcludeSoLoadLancet_loadLibrary("bdbadger");
                C465240I6d.LIZIZ("BadgerCore", "load library success");
                C0I6W.LIZ();
                try {
                    C0IIQ c0iiq = C2353411Gxc.LJIIJJI;
                    KProperty[] kPropertyArr = C2353411Gxc.LIZ;
                    Object[] array = ((Collection) c0iiq.LIZ()).toArray(new String[0]);
                    if (array != null) {
                        nativeUpdateDisabledFeatures((String[]) array);
                        nativeInit();
                        this.isCoreInitialized = true;
                        return true;
                    }
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Array<T>");
                } catch (Throwable th) {
                    C465240I6d.LIZ("BadgerCore", O.C("Failed to init core: ", th.getMessage()));
                    return false;
                }
            } catch (UnsatisfiedLinkError e) {
                CatcherTrace.reportThrowable(e, "c.b.badger.BadgerCore", "initCore", "java/lang/UnsatisfiedLinkError", ProfileManager.VERSION);
                C465240I6d.LIZ("BadgerCore", O.C("Failed to load library: ", e.getMessage()));
                return false;
            } catch (Throwable th2) {
                C465240I6d.LIZ("BadgerCore", O.C("Failed to load library, unknown error: ", th2.getMessage()));
                return false;
            }
        }
    }

    @Override // com.bytedance.badger.IBadger
    public boolean init(InterfaceC2353431Gxe interfaceC2353431Gxe) {
        if (this.isInitialized) {
            return true;
        }
        synchronized (this) {
            if (this.isInitialized) {
                return true;
            }
            Context applicationContext = interfaceC2353431Gxe.getContext().getApplicationContext();
            Intrinsics.checkExpressionValueIsNotNull(applicationContext, "initParams.getContext().applicationContext");
            this.applicationContext = applicationContext;
            this.netRequestInterface = interfaceC2353431Gxe.getNetRequestInterface();
            this.deviceIdGetter = interfaceC2353431Gxe.LIZ();
            C0VXH logger = interfaceC2353431Gxe.getLogger();
            if (logger != null) {
                C465240I6d.LIZ = logger;
            }
            this.isInitialized = true;
            return true;
        }
    }

    @Override // com.bytedance.badger.IBadger
    public void updateConfig(JSONObject jSONObject) {
        Integer numValueOf;
        C2353411Gxc.LJIIL.getClass();
        StringBuilder sb = new StringBuilder("updateConfig: ");
        if (jSONObject != null) {
            numValueOf = Integer.valueOf(jSONObject.length());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        C465240I6d.LIZIZ("BadgerConfig", sb.toString());
        C2353411Gxc.LIZIZ = jSONObject;
    }

    @Override // com.bytedance.badger.IBadger
    public C0UR2 getBadgerReport(C20305114Qk c20305114Qk, int i) {
        String strNativeGetInformationEncoded;
        boolean z;
        C2353411Gxc.LJIIL.getClass();
        if (!C2353411Gxc.LIZ()) {
            C465240I6d.LIZJ("BadgerCore", "Badger not enabled");
            return null;
        }
        if (this.isInitialized) {
            if (initCore()) {
                String str = c20305114Qk.LIZJ;
                String str2 = Build.MODEL;
                Intrinsics.checkExpressionValueIsNotNull(str2, "Build.MODEL");
                nativeUpdateDeviceInfo(str, str2);
                String strGenChallenge = genChallenge(c20305114Qk.LIZ, c20305114Qk.LIZLLL);
                long jNanoTime = System.nanoTime();
                int[] iArr = new int[2];
                synchronized (this) {
                    strNativeGetInformationEncoded = nativeGetInformationEncoded(strGenChallenge, c20305114Qk.LIZIZ, i, iArr);
                }
                int i2 = iArr[0];
                if (iArr[1] == 1) {
                    z = true;
                } else {
                    z = false;
                }
                return new C0UR2(strNativeGetInformationEncoded, i2, z, System.nanoTime() - jNanoTime);
            }
            throw new IllegalStateException("BadgerCore not initialized");
        }
        throw new IllegalStateException("Badger not initialized");
    }
}
