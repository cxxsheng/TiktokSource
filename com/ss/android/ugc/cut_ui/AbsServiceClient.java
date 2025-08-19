package com.ss.android.ugc.cut_ui;

import X.InterfaceC1377800lqh;
import X.ServiceConnectionC1377790lqg;
import android.content.ComponentName;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.cut_ui.AbsServiceClient;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.SafeContinuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public abstract class AbsServiceClient<INTERFACE> {
    public final Context a;
    public final String b;
    public final ComponentName c;
    public final InterfaceC1377800lqh<INTERFACE> d;
    public ServiceConnectionC1377790lqg<INTERFACE> e;

    public final Object LIZJ(Continuation<? super INTERFACE> continuation) {
        SafeContinuation safeContinuation = new SafeContinuation(IntrinsicsKt__IntrinsicsJvmKt.intercepted(continuation));
        LIZIZ(new ALambdaS913S0100000_29((Continuation) safeContinuation, 1130));
        Object orThrow = safeContinuation.getOrThrow();
        if (orThrow == IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(continuation);
        }
        return orThrow;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(final kotlin.jvm.functions.Function1<? super INTERFACE, kotlin.Unit> r8) {
        /*
            r7 = this;
            X.0lqg<INTERFACE> r0 = r7.e
            r3 = 0
            if (r0 != 0) goto L63
            android.content.Intent r4 = new android.content.Intent
            java.lang.String r0 = r7.b
            r4.<init>(r0)
            android.content.ComponentName r0 = r7.c
            r4.setComponent(r0)
            android.content.Context r0 = r7.a
            java.lang.String r0 = r0.getPackageName()
            r4.setPackage(r0)
            android.content.Context r0 = r7.a
            android.content.pm.PackageManager r0 = r0.getPackageManager()
            r6 = 0
            java.util.List r5 = r0.queryIntentServices(r4, r6)
            java.lang.String r0 = "context.packageManager.q…IntentServices(intent, 0)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            int r0 = r5.size()
            if (r0 <= 0) goto L6d
            android.content.ComponentName r2 = new android.content.ComponentName
            java.lang.Object r0 = r5.get(r6)
            android.content.pm.ResolveInfo r0 = (android.content.pm.ResolveInfo) r0
            android.content.pm.ServiceInfo r0 = r0.serviceInfo
            java.lang.String r1 = r0.packageName
            java.lang.Object r0 = r5.get(r6)
            android.content.pm.ResolveInfo r0 = (android.content.pm.ResolveInfo) r0
            android.content.pm.ServiceInfo r0 = r0.serviceInfo
            java.lang.String r0 = r0.name
            r2.<init>(r1, r0)
            r4.setComponent(r2)
            X.0lqg r2 = new X.0lqg
            androidx.lifecycle.MutableLiveData r1 = new androidx.lifecycle.MutableLiveData
            r1.<init>()
            X.0lqh<INTERFACE> r0 = r7.d
            r2.<init>(r1, r0)
            android.content.Context r1 = r7.a
            r0 = 1
            boolean r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_StartServiceLancet_bindService(r1, r4, r2, r0)
            if (r0 == 0) goto L6d
        L61:
            r7.e = r2
        L63:
            X.0lqg<INTERFACE> r0 = r7.e
            if (r0 != 0) goto L6f
            if (r8 == 0) goto L6c
            r8.invoke(r3)
        L6c:
            return
        L6d:
            r2 = r3
            goto L61
        L6f:
            androidx.lifecycle.MutableLiveData<INTERFACE> r1 = r0.a
            X.0lqi r0 = new X.0lqi
            r0.<init>(r7, r8)
            r1.observeForever(r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.cut_ui.AbsServiceClient.LIZIZ(kotlin.jvm.functions.Function1):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbsServiceClient(Context context, String serviceInterface, ComponentName componentName, InterfaceC1377800lqh<INTERFACE> serviceInterfaceCreator) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(serviceInterface, "serviceInterface");
        Intrinsics.checkNotNullParameter(serviceInterfaceCreator, "serviceInterfaceCreator");
        this.a = context;
        this.b = serviceInterface;
        this.c = componentName;
        this.d = serviceInterfaceCreator;
        if (context instanceof LifecycleOwner) {
            ((LifecycleOwner) context).getLifecycle().addObserver(new ByteXGenericLifecycleObserver(this) { // from class: X.0lqa
                public final /* synthetic */ AbsServiceClient<INTERFACE> a;

                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_CREATE) {
                        onCreate();
                    } else if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
                public final void onCreate() {
                    this.a.LIZIZ(null);
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    AbsServiceClient<INTERFACE> absServiceClient = this.a;
                    ServiceConnectionC1377790lqg<INTERFACE> serviceConnectionC1377790lqg = absServiceClient.e;
                    if (serviceConnectionC1377790lqg != 0) {
                        absServiceClient.a.unbindService(serviceConnectionC1377790lqg);
                        serviceConnectionC1377790lqg.a.setValue(null);
                    }
                    absServiceClient.e = null;
                }

                {
                    this.a = this;
                }
            });
        }
    }
}
