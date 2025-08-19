package com.bytedance.ies.powerpreload.task;

import X.C1882060yy1;
import X.C1882130yy8;
import X.C1882240yyJ;
import X.C783160Uh5;
import X.InterfaceC1882070yy2;
import X.InterfaceC1882080yy3;
import X.InterfaceC1882090yy4;
import X.InterfaceC1882120yy7;
import android.os.Bundle;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.powerpreload.outer.PreloadInitConfig;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TypeCastException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes32.dex */
public final class DataTask extends Task<InterfaceC1882120yy7> {
    public CallbackRunnable _d_p;
    public final Lazy g;
    public C1882060yy1<Object> h;

    @Override // com.bytedance.ies.powerpreload.task.Task
    public final void onDetach() {
        super.onDetach();
        ((InterfaceC1882120yy7) this.c).onDetach();
        this.h = null;
    }

    @Override // com.bytedance.ies.powerpreload.task.Task
    public final Object LIZIZ() {
        T t2 = this.c;
        if (t2 instanceof InterfaceC1882090yy4) {
            final InterfaceC1882090yy4 interfaceC1882090yy4 = (InterfaceC1882090yy4) t2;
            ((Handler) this.g.getValue()).post(new Runnable() { // from class: X.0yy5
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Exception {
                    try {
                        InterfaceC1882090yy4 interfaceC1882090yy42 = interfaceC1882090yy4;
                        if (this.a.e == null) {
                            new Bundle();
                        }
                        if (this.a.h != null) {
                            interfaceC1882090yy42.preload();
                            return;
                        }
                        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ies.powerpreload.preload.PreloadData<T>");
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.powerpreload.ta.DataTask$internalRun$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        C1882170yyC.LIZJ.getClass();
                        if (C1882170yyC.LIZIZ != null) {
                            PreloadInitConfig preloadInitConfig = C1882130yy8.LIZ;
                            if (preloadInitConfig == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("config");
                            }
                            if (preloadInitConfig.LIZIZ) {
                                throw e;
                            }
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }
            });
        } else {
            if (t2 instanceof InterfaceC1882080yy3) {
                final InterfaceC1882080yy3 interfaceC1882080yy3 = (InterfaceC1882080yy3) t2;
                PreloadInitConfig preloadInitConfig = C1882130yy8.LIZ;
                if (preloadInitConfig == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("config");
                }
                preloadInitConfig.LIZLLL.invoke().execute(new Runnable() { // from class: X.0yy6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws Exception {
                        try {
                            InterfaceC1882080yy3 interfaceC1882080yy32 = interfaceC1882080yy3;
                            if (this.a.e == null) {
                                new Bundle();
                            }
                            if (this.a.h != null) {
                                interfaceC1882080yy32.preload();
                                return;
                            }
                            throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ies.powerpreload.preload.PreloadData<T>");
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.ie.powerpreload.ta.DataTask$internalRun$2", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            C1882170yyC.LIZJ.getClass();
                            if (C1882170yyC.LIZIZ != null) {
                                PreloadInitConfig preloadInitConfig2 = C1882130yy8.LIZ;
                                if (preloadInitConfig2 == null) {
                                    Intrinsics.throwUninitializedPropertyAccessException("config");
                                }
                                if (preloadInitConfig2.LIZIZ) {
                                    throw e;
                                }
                            }
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                        }
                    }
                });
                return null;
            }
            if (t2 instanceof InterfaceC1882070yy2) {
                try {
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new DataTask$internalRun$3(this, (InterfaceC1882070yy2) t2, null), 2, null);
                    return null;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.powerpreload.ta.DataTask", "internalRun", "java/lang/Exception", ProfileManager.VERSION);
                    return null;
                }
            }
        }
        return null;
    }

    @Override // com.bytedance.ies.powerpreload.task.Task
    public final void LIZ(Bundle bundle) {
        ((InterfaceC1882120yy7) this.c).LIZ(bundle);
    }

    public DataTask(InterfaceC1882120yy7 interfaceC1882120yy7, C1882240yyJ c1882240yyJ, Bundle bundle) {
        super(interfaceC1882120yy7, c1882240yyJ, bundle);
        this.g = LazyKt__LazyJVMKt.lazy((DataTask$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.ies.powerpreload.task.DataTask$mainHandler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "DataTask$mainHandler$2_invoke");
                return transmitHandler;
            }
        });
        this.h = new C1882060yy1<>(new C783160Uh5());
    }
}
