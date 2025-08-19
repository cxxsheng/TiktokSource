package com.ss.android.ugc.aweme.feed.adapter.load;

import X.AbstractC20345214cR;
import X.C1278270jGA;
import X.C20342914c4;
import X.C20345814cX;
import X.InterfaceC20344614cL;
import X.InterfaceC20345714cW;
import X.InterfaceC20346414cd;
import android.os.Looper;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.aweme.preload.ILoaderType;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class ItemViewLoader extends AbstractC20345214cR {
    public static final Lazy<ThreadLocal<Looper>> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(265));

    @Override // X.AbstractC20345214cR, X.InterfaceC20345914cY
    public final ILoaderType LIZLLL() {
        return ILoaderType.VIEW;
    }

    @Override // X.AbstractC20345214cR, X.InterfaceC20345914cY
    public final InterfaceC20345714cW scheduler() {
        return new InterfaceC20345714cW() { // from class: X.14cJ
            @Override // X.InterfaceC20345714cW
            public final void LIZ(Runnable runnable) {
                Intrinsics.checkNotNullParameter(runnable, "runnable");
                LegoExecutor.INSTANCE.getUIResource().post(runnable);
            }
        };
    }

    public ItemViewLoader(int i) {
        super(i);
    }

    @Override // X.InterfaceC20345914cY
    public final void LIZ(C20345814cX chain, InterfaceC20346414cd interfaceC20346414cd) {
        Object obj;
        ThreadLocal threadLocalLIZ;
        InterfaceC20344614cL context = (InterfaceC20344614cL) interfaceC20346414cd;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Intrinsics.checkNotNullParameter(context, "context");
        ThreadLocal threadLocalLIZ2 = C20342914c4.LIZ();
        if (threadLocalLIZ2 != null) {
            obj = threadLocalLIZ2.get();
        } else {
            obj = null;
        }
        try {
            ThreadLocal threadLocalLIZ3 = C20342914c4.LIZ();
            if (threadLocalLIZ3 != null) {
                threadLocalLIZ3.set(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            }
            View viewLIZIZ = context.LIZIZ(this.LIZ);
            if (viewLIZIZ != null) {
                context.LJFF(this.LIZ, viewLIZIZ);
                chain.LIZ(context);
                threadLocalLIZ = C20342914c4.LIZ();
                if (threadLocalLIZ == null) {
                }
            }
        } catch (Throwable th) {
            try {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ada.loa6.ite2", "lo", "java/lang/Throwable", ProfileManager.VERSION);
                CrashlyticsWrapper.log(6, "ItemViewLoader", C1278270jGA.LIZ(th));
                threadLocalLIZ = C20342914c4.LIZ();
                if (threadLocalLIZ == null) {
                }
            } finally {
                ThreadLocal threadLocalLIZ4 = C20342914c4.LIZ();
                if (threadLocalLIZ4 != null) {
                    threadLocalLIZ4.set(obj);
                }
            }
        }
    }
}
