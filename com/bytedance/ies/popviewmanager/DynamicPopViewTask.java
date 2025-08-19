package com.bytedance.ies.popviewmanager;

import X.AbstractC1022380cbR;
import X.C1017170cT2;
import X.C112J;
import X.C19527511Li;
import X.C19820912a4;
import X.C549160LYx;
import X.C856600XcF;
import X.InterfaceC1017210cT6;
import X.InterfaceC19821612aB;
import X.InterfaceC19822312aI;
import X.InterfaceC20854316cM;
import android.os.Handler;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes35.dex */
public final class DynamicPopViewTask extends AbstractC1022380cbR {
    public final DynamicPopView a;
    public final Lazy b;
    public DynamicPopViewTask$runAsyncTask$runnable$1 c;
    public DynamicPopViewTask$showPopView$runnable$1 d;

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    /* renamed from: com.bytedance.ies.popviewmanager.DynamicPopViewTask$showPopView$1, reason: invalid class name and case insensitive filesystem */
    public static final class C2428691 implements InterfaceC20854316cM {
        public final /* synthetic */ C856600XcF LIZIZ;

        @Override // X.InterfaceC20854316cM
        public final void onDismissed() {
            this.LIZIZ.LIZIZ();
        }

        @Override // X.InterfaceC20854316cM
        public final void onFailed() {
            this.LIZIZ.LIZJ();
        }

        @Override // X.InterfaceC20854316cM
        public final void onShown() {
            C19527511Li.LIZ(new ALambdaS870S0100000_39(DynamicPopViewTask.this, 418));
        }

        public C2428691(C856600XcF c856600XcF) {
            this.LIZIZ = c856600XcF;
        }
    }

    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return this.a.getCanShowWithOtherTriggerPop();
    }

    public DynamicPopViewTask(DynamicPopView dynamicPopView) {
        Intrinsics.checkNotNullParameter(dynamicPopView, "dynamicPopView");
        this.a = dynamicPopView;
        this.b = LazyKt__LazyJVMKt.lazy((DynamicPopViewTask$handler$2) new Function0<Handler>() { // from class: com.bytedance.ies.popviewmanager.DynamicPopViewTask$handler$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Handler invoke() {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "DynamicPopViewTask$handler$2_invoke");
                return transmitHandler;
            }
        });
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [com.bytedance.ies.popviewmanager.DynamicPopViewTask$runAsyncTask$runnable$1, java.lang.Runnable] */
    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(final C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        final String controllerSchema = this.a.getControllerSchema();
        final String id = this.a.getId();
        final FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        PopViewManager.LIZ.getClass();
        final InterfaceC19822312aI interfaceC19822312aI = PopViewManager.LIZIZ().LJIIJ;
        final InterfaceC19821612aB interfaceC19821612aB = null;
        C19820912a4 wrapper$popview_release = this.a.getWrapper$popview_release(null, null);
        if (wrapper$popview_release != null) {
            interfaceC19821612aB = wrapper$popview_release.LIZ;
        }
        if (controllerSchema != null && controllerSchema.length() != 0 && id != null && id.length() != 0 && fragmentActivityLIZJ != null && interfaceC19822312aI != null && interfaceC19821612aB != null) {
            TimonTransmit.android_app_Activity_runOnUiThread(fragmentActivityLIZJ, new Runnable() { // from class: com.bytedance.ies.popviewmanager.DynamicPopViewTask.runAsyncTask.1
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r3v0, types: [com.bytedance.ies.popviewmanager.DynamicPopViewTask$runAsyncTask$1$1] */
                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC19822312aI interfaceC19822312aI2 = interfaceC19822312aI;
                    InterfaceC19821612aB interfaceC19821612aB2 = interfaceC19821612aB;
                    String str = controllerSchema;
                    FragmentActivity fragmentActivity = fragmentActivityLIZJ;
                    final String str2 = id;
                    final C112J c112j = context;
                    final DynamicPopViewTask dynamicPopViewTask = this;
                    interfaceC19822312aI2.LIZ(interfaceC19821612aB2, str, fragmentActivity, new InterfaceC1017210cT6() { // from class: com.bytedance.ies.popviewmanager.DynamicPopViewTask.runAsyncTask.1.1
                        @Override // X.InterfaceC1017210cT6
                        public final void onLoadFailed() {
                            C549160LYx.LIZ(dynamicPopViewTask, false);
                            C1017170cT2.LIZ(str2);
                        }

                        @Override // X.InterfaceC1017210cT6
                        public final void onLoadSuccess() {
                            String id2 = str2;
                            ALambdaS907S0100000_23 aLambdaS907S0100000_23 = new ALambdaS907S0100000_23(dynamicPopViewTask, 12);
                            Intrinsics.checkNotNullParameter(id2, "id");
                            C1017170cT2.LIZ.put(id2, aLambdaS907S0100000_23);
                            Lifecycle lifecycle = c112j.LIZIZ.getLifecycle();
                            final DynamicPopViewTask dynamicPopViewTask2 = dynamicPopViewTask;
                            final String str3 = str2;
                            lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0cT4
                                @Override // androidx.lifecycle.LifecycleEventObserver
                                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                                    if (event == Lifecycle.Event.ON_DESTROY) {
                                        onDestroy();
                                    }
                                }

                                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                                public final void onDestroy() {
                                    if (dynamicPopViewTask2.isAsyncTaskRunning().get()) {
                                        C549160LYx.LIZ(dynamicPopViewTask2, false);
                                        C1017170cT2.LIZ(str3);
                                    }
                                }
                            });
                        }
                    });
                }
            });
            long lynxControllerUrlTimeout = this.a.getLynxControllerUrlTimeout();
            if (lynxControllerUrlTimeout > 0) {
                ?? r5 = new Runnable() { // from class: com.bytedance.ies.popviewmanager.DynamicPopViewTask$runAsyncTask$runnable$1
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (this.a.isAsyncTaskRunning().get()) {
                            C19527511Li.LIZ(new ALambdaS870S0100000_39(this.a, 417));
                            C549160LYx.LIZ(this.a, false);
                            C1017170cT2.LIZ(id);
                        }
                    }
                };
                ((Handler) this.b.getValue()).postDelayed(r5, TimeUnit.SECONDS.toMillis(lynxControllerUrlTimeout));
                this.c = r5;
                return;
            }
            return;
        }
        C549160LYx.LIZ(this, false);
    }

    @Override // X.AbstractC856610XcG
    public final void onPopViewStateChanged(PopViewState fromState, PopViewState toState) {
        Intrinsics.checkNotNullParameter(fromState, "fromState");
        Intrinsics.checkNotNullParameter(toState, "toState");
        super.onPopViewStateChanged(fromState, toState);
        if (toState == PopViewState.ON_IGNORED || toState == PopViewState.ON_DISMISSED || toState == PopViewState.ON_FAILED) {
            DynamicPopViewTask$runAsyncTask$runnable$1 dynamicPopViewTask$runAsyncTask$runnable$1 = this.c;
            if (dynamicPopViewTask$runAsyncTask$runnable$1 != null) {
                QmiHandler.removeCallbacks2((Handler) this.b.getValue(), dynamicPopViewTask$runAsyncTask$runnable$1);
            }
            DynamicPopViewTask$showPopView$runnable$1 dynamicPopViewTask$showPopView$runnable$1 = this.d;
            if (dynamicPopViewTask$showPopView$runnable$1 != null) {
                QmiHandler.removeCallbacks2((Handler) this.b.getValue(), dynamicPopViewTask$showPopView$runnable$1);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [com.bytedance.ies.popviewmanager.DynamicPopViewTask$showPopView$runnable$1, java.lang.Runnable] */
    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, final C856600XcF wrapper) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        String schema = this.a.getSchema();
        FragmentActivity fragmentActivityLIZJ = context.LIZJ();
        PopViewManager.LIZ.getClass();
        InterfaceC19822312aI interfaceC19822312aI = PopViewManager.LIZIZ().LJIIJ;
        InterfaceC19821612aB interfaceC19821612aB = null;
        C19820912a4 wrapper$popview_release = this.a.getWrapper$popview_release(null, null);
        if (wrapper$popview_release != null) {
            interfaceC19821612aB = wrapper$popview_release.LIZ;
        }
        if (schema != null && schema.length() != 0 && fragmentActivityLIZJ != null && interfaceC19822312aI != null && interfaceC19821612aB != null) {
            interfaceC19822312aI.LIZIZ(interfaceC19821612aB, schema, fragmentActivityLIZJ, new C2428691(wrapper));
            long lynxUrlTimeout = this.a.getLynxUrlTimeout();
            if (lynxUrlTimeout > 0) {
                ?? r5 = new Runnable(this) { // from class: com.bytedance.ies.popviewmanager.DynamicPopViewTask$showPopView$runnable$1
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ DynamicPopViewTask b;

                    {
                        this.b = this;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        C19527511Li.LIZ(new ALambdaS870S0100000_39(this.b, 419));
                        wrapper.LIZIZ();
                    }
                };
                ((Handler) this.b.getValue()).postDelayed(r5, TimeUnit.SECONDS.toMillis(lynxUrlTimeout));
                this.d = r5;
                return;
            }
            return;
        }
        wrapper.LIZJ();
    }
}
