package com.bytedance.android.livesdk.monitor;

import X.C18567078w;
import X.C1887107Ko;
import X.C2396611Il6;
import X.C944660aa5;
import X.C944690aa8;
import X.C944710aaA;
import android.app.Activity;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.livesdk.HostAppMonitorService;
import com.bytedance.android.livesdk.monitor.LiveBroadcastLifecycleMonitor;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.common.profilesdk.ProfileManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveBroadcastLifecycleMonitor {
    public static final LiveBroadcastLifecycleMonitor LIZ = new LiveBroadcastLifecycleMonitor();
    public static final C944690aa8 LIZIZ = new C18567078w() { // from class: X.0aa8
        @Override // X.C18567078w, android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityPaused(Activity activity) {
            String str;
            Intrinsics.checkNotNullParameter(activity, "activity");
            String simpleName = activity.getClass().getSimpleName();
            C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_PAGE_DISMISS, null, null, null);
            c944660aa5LIZJ.LIZJ(simpleName);
            c944660aa5LIZJ.LJIIIIZZ(simpleName, "status_msg");
            if (LiveBroadcastLifecycleMonitor.LIZLLL) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            c944660aa5LIZJ.LJ("isLivePage", str);
            c944660aa5LIZJ.LIZ().LIZ();
        }

        @Override // X.C18567078w, android.app.Application.ActivityLifecycleCallbacks
        public final void onActivityResumed(Activity activity) {
            String str;
            Intrinsics.checkNotNullParameter(activity, "activity");
            String simpleName = activity.getClass().getSimpleName();
            C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_PAGE_SHOW, null, null, null);
            c944660aa5LIZJ.LIZJ(simpleName);
            c944660aa5LIZJ.LJIIIIZZ(simpleName, "status_msg");
            if (LiveBroadcastLifecycleMonitor.LIZLLL) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            c944660aa5LIZJ.LJ("isLivePage", str);
            c944660aa5LIZJ.LIZ().LIZ();
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0058  */
        @Override // X.C18567078w, android.app.Application.ActivityLifecycleCallbacks
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final void onActivityDestroyed(android.app.Activity r8) throws org.json.JSONException {
            /*
                r7 = this;
                java.lang.String r0 = "activity"
                kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
                X.0aZz r0 = X.C944600aZz.LIZ
                java.lang.Object r1 = r0.getValue()
                java.lang.Boolean r0 = java.lang.Boolean.FALSE
                boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                if (r0 == 0) goto L14
                return
            L14:
                java.lang.Class r0 = r8.getClass()
                java.lang.String r1 = r0.getSimpleName()
                java.lang.String r0 = "ttlive_anchor_prefix_page_destroy"
                r6 = 0
                X.0aa5 r5 = com.bytedance.android.live.core.monitor.NewBroadcastMonitor.LIZJ(r0, r6, r6, r6)
                r5.LIZJ(r1)
                java.lang.String r0 = "status_msg"
                r5.LJIIIIZZ(r1, r0)
                boolean r0 = com.bytedance.android.livesdk.monitor.LiveBroadcastLifecycleMonitor.LIZLLL
                if (r0 == 0) goto L80
                java.lang.String r1 = "1"
            L31:
                java.lang.String r0 = "isLivePage"
                r5.LJ(r0, r1)
                java.lang.String r1 = r8.getLocalClassName()
                java.lang.String r4 = "getLocalClassName(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
                java.lang.String r0 = "live.LiveBroadcastActivity"
                r3 = 0
                r2 = 2
                boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r3, r2, r6)
                if (r0 != 0) goto L58
                java.lang.String r1 = r8.getLocalClassName()
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
                java.lang.String r0 = "live.TransparentLiveBroadcastActivity"
                boolean r0 = kotlin.text.StringsKt.contains$default(r1, r0, r3, r2, r6)
                if (r0 == 0) goto L78
            L58:
                java.lang.Class<com.bytedance.android.livehostapi.foundation.IHostApp> r0 = com.bytedance.android.livehostapi.foundation.IHostApp.class
                com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
                com.bytedance.android.livehostapi.foundation.IHostApp r0 = (com.bytedance.android.livehostapi.foundation.IHostApp) r0
                if (r0 == 0) goto L78
                android.app.Activity r0 = r0.getTopActivity()
                if (r0 == 0) goto L78
                java.lang.Class r0 = r0.getClass()
                java.lang.String r1 = r0.getSimpleName()
                r5.LIZLLL(r1)
                java.lang.String r0 = "topActivity"
                r5.LJIIIIZZ(r1, r0)
            L78:
                com.bytedance.android.live.core.monitor.LiveMonitor r0 = r5.LIZ()
                r0.LIZ()
                return
            L80:
                java.lang.String r1 = "0"
                goto L31
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C944690aa8.onActivityDestroyed(android.app.Activity):void");
        }

        @Override // X.C18567078w, X.InterfaceC1269100j1N
        public final void LJ(boolean z, boolean z2) {
            if (z2) {
                return;
            }
            if (z) {
                NewBroadcastMonitor.LJIIIZ(NewBroadcastMonitor.SERVICE.SERVICE_ENTER_BACKGROUND);
            } else {
                NewBroadcastMonitor.LJIIIZ(NewBroadcastMonitor.SERVICE.SERVICE_ENTER_FOREGROUND);
            }
        }
    };
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(509));
    public static boolean LIZLLL;
    public static Disposable LJ;
    public static boolean LJFF;

    public static void LIZ() {
        if (LJFF) {
            return;
        }
        LJFF = true;
        Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
        C1887107Ko.LIZ().LIZ(LIZIZ);
        LJ = RxBus.LIZJ().LIZIZ(C944710aaA.class).observeOn(AndroidSchedulers.mainThread()).subscribe((Consumer) new Consumer() { // from class: X.0aa9
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                C944710aaA c944710aaA = (C944710aaA) obj;
                LiveBroadcastLifecycleMonitor liveBroadcastLifecycleMonitor = LiveBroadcastLifecycleMonitor.LIZ;
                Intrinsics.checkNotNull(c944710aaA);
                liveBroadcastLifecycleMonitor.onEvent(c944710aaA);
            }
        });
        Object listener = LIZJ.getValue();
        Intrinsics.checkNotNullParameter(listener, "listener");
        ArrayList arrayList = (ArrayList) C2396611Il6.LIZIZ;
        if (!arrayList.contains(listener)) {
            arrayList.add(listener);
        }
    }

    public final void onEvent(C944710aaA c944710aaA) {
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_PAGE_SHOW, null, null, null);
        c944660aa5LIZJ.LIZJ("WebView");
        c944660aa5LIZJ.LJIIIIZZ(c944710aaA.LIZ, "url");
        c944660aa5LIZJ.LJIIIIZZ("WebView", "status_msg");
        c944660aa5LIZJ.LIZ().LIZ();
    }
}
