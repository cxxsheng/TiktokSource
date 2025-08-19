package com.ss.android.ugc.aweme.homepage.tab.monitor.stat;

import X.C1BN7;
import X.C1BRW;
import X.C2179051A9s;
import X.InterfaceC21636619fF;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.api.tab.IEnterTabPredict;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.experiment.HomeTopTabFragLoadDelay;
import com.ss.android.ugc.aweme.homepage.tab.monitor.stat.BusinessEnterEventConsumer;
import com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IBusinessEnterEventConsumer;
import com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IStateSeriesManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class BusinessEnterEventConsumer implements IBusinessEnterEventConsumer, ByteXGenericLifecycleObserver {
    public final WeakReference<LifecycleOwner> a;
    public String b;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    public final IStateSeriesManager LIZ() {
        LifecycleOwner lifecycleOwner = this.a.get();
        if (lifecycleOwner == null) {
            return new IStateSeriesManager() { // from class: X.0Ut5
                @Override // com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IStateSeriesManager
                public final void LIZ(String seriesName, String businessId, String startState, Map<String, String> map) {
                    Intrinsics.checkNotNullParameter(seriesName, "seriesName");
                    Intrinsics.checkNotNullParameter(businessId, "businessId");
                    Intrinsics.checkNotNullParameter(startState, "startState");
                }

                @Override // com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IStateSeriesManager
                public final void LIZIZ(long j, String seriesName, String businessId) {
                    Intrinsics.checkNotNullParameter(seriesName, "seriesName");
                    Intrinsics.checkNotNullParameter(businessId, "businessId");
                }

                @Override // com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IStateSeriesManager
                public final void LIZJ(String businessId, String newState) {
                    Intrinsics.checkNotNullParameter(businessId, "businessId");
                    Intrinsics.checkNotNullParameter(newState, "newState");
                }
            };
        }
        IStateSeriesManager.k1.getClass();
        if (HomeStateSeriesExp.LIZ()) {
            Lazy<WeakHashMap<LifecycleOwner, IStateSeriesManager>> lazy = IStateSeriesManager.Companion.LIZIZ;
            IStateSeriesManager iStateSeriesManager = lazy.getValue().get(lifecycleOwner);
            if (iStateSeriesManager == null) {
                StateSeriesManager stateSeriesManager = new StateSeriesManager();
                lifecycleOwner.getLifecycle().addObserver(stateSeriesManager);
                IStateSeriesManager.Companion companion = IStateSeriesManager.Companion.LIZ;
                lazy.getValue().put(lifecycleOwner, stateSeriesManager);
                return stateSeriesManager;
            }
            return iStateSeriesManager;
        }
        return new IStateSeriesManager() { // from class: X.0Ut5
            @Override // com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IStateSeriesManager
            public final void LIZ(String seriesName, String businessId, String startState, Map<String, String> map) {
                Intrinsics.checkNotNullParameter(seriesName, "seriesName");
                Intrinsics.checkNotNullParameter(businessId, "businessId");
                Intrinsics.checkNotNullParameter(startState, "startState");
            }

            @Override // com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IStateSeriesManager
            public final void LIZIZ(long j, String seriesName, String businessId) {
                Intrinsics.checkNotNullParameter(seriesName, "seriesName");
                Intrinsics.checkNotNullParameter(businessId, "businessId");
            }

            @Override // com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IStateSeriesManager
            public final void LIZJ(String businessId, String newState) {
                Intrinsics.checkNotNullParameter(businessId, "businessId");
                Intrinsics.checkNotNullParameter(newState, "newState");
            }
        };
    }

    public BusinessEnterEventConsumer(LifecycleOwner owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        this.a = new WeakReference<>(owner);
        this.b = "";
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IBusinessEnterEventConsumer
    public void onMotionEvent(C1BN7 c1bn7, MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        if (c1bn7 == null) {
            return;
        }
        int action = event.getAction();
        if (action != 0) {
            if (action != 1) {
                if (action == 3) {
                    onCustomEvent(c1bn7.tabId(), IBusinessEnterEventConsumer.Event.KEY_CANCEL);
                    return;
                }
                return;
            }
            onCustomEvent(c1bn7.tabId(), IBusinessEnterEventConsumer.Event.KEY_UP);
            return;
        }
        InterfaceC21636619fF.LIZ.getClass();
        C1BRW.LIZ(c1bn7, IEnterTabPredict.SCENE.SCENE_KEY_DOWN, this.a.get());
    }

    @Override // com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IBusinessEnterEventConsumer
    public void onCustomEvent(final String businessId, IBusinessEnterEventConsumer.Event event) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = C2179051A9s.LIZ[event.ordinal()];
        if (i != 1) {
            if (i != 2 && i != 3) {
                if (i == 4) {
                    LIZ().LIZJ(this.b, "end");
                    LIZ().LIZIZ(0L, "tab_switch_scroll", this.b);
                    this.b = "";
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            ThreadUtils.runOnUiThread(new Runnable(this) { // from class: X.1AAn
                public CallbackRunnable _d_p;
                public final /* synthetic */ BusinessEnterEventConsumer b;

                {
                    this.b = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    final String str = businessId;
                    final BusinessEnterEventConsumer businessEnterEventConsumer = this.b;
                    ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1BRU
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            if (Intrinsics.areEqual(C1BTA.LIZIZ.LJIJJLI(str), "homepage_bottom")) {
                                businessEnterEventConsumer.LIZ().LIZIZ(ViewConfiguration.getDoubleTapTimeout(), "bottom_tab_switch_click", str);
                                return;
                            }
                            C8327037a c8327037a = HomeTopTabFragLoadDelay.LIZ;
                            if (HomeTopTabFragLoadDelay.LIZIZ(str)) {
                                final BusinessEnterEventConsumer businessEnterEventConsumer2 = businessEnterEventConsumer;
                                final String str2 = str;
                                ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1BRV
                                    public CallbackRunnable _d_p;

                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        businessEnterEventConsumer2.LIZ().LIZIZ(0L, "top_tab_switch_click", str2);
                                    }
                                });
                                return;
                            }
                            businessEnterEventConsumer.LIZ().LIZIZ(0L, "top_tab_switch_click", str);
                        }
                    });
                }
            });
            return;
        }
        LIZ().LIZJ(businessId, "click");
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00e0  */
    @Override // com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IBusinessEnterEventConsumer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onPredictEvent(com.ss.android.ugc.aweme.api.tab.IEnterTabPredict.SCENE r7, java.lang.String r8) {
        /*
            r6 = this;
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "businessId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            int[] r1 = X.C2179051A9s.LIZIZ
            int r0 = r7.ordinal()
            r1 = r1[r0]
            r0 = 1
            java.lang.String r5 = ""
            java.lang.String r4 = "before_business_id"
            if (r1 == r0) goto L84
            r0 = 2
            if (r1 == r0) goto L7a
            r0 = 3
            if (r1 == r0) goto L70
            r0 = 4
            if (r1 == r0) goto L35
            r0 = 5
            if (r1 != r0) goto L2f
            com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IStateSeriesManager r1 = r6.LIZ()
            java.lang.String r0 = "start_loading_offset"
            r1.LIZJ(r8, r0)
            return
        L2f:
            kotlin.NoWhenBranchMatchedException r0 = new kotlin.NoWhenBranchMatchedException
            r0.<init>()
            throw r0
        L35:
            r6.b = r8
            com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IStateSeriesManager r3 = r6.LIZ()
            java.util.LinkedHashMap r2 = new java.util.LinkedHashMap
            r2.<init>()
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            if (r0 == 0) goto L4d
            java.lang.String r0 = r0.currentShowTab()
            if (r0 == 0) goto L4d
            r5 = r0
        L4d:
            r2.put(r4, r5)
            java.lang.String r1 = "tab_switch_scroll"
            java.lang.String r0 = "start"
            r3.LIZ(r1, r8, r0, r2)
            kotlin.jvm.internal.ALambdaS170S1100000_46 r1 = new kotlin.jvm.internal.ALambdaS170S1100000_46
            r0 = 26
            r1.<init>(r6, r8, r0)
            java.util.Map<java.lang.String, kotlin.jvm.functions.Function1<androidx.fragment.app.Fragment, kotlin.Unit>> r0 = X.C790580Ut3.LIZIZ
            r0.put(r8, r1)
            kotlin.jvm.internal.ALambdaS170S1100000_46 r1 = new kotlin.jvm.internal.ALambdaS170S1100000_46
            r0 = 27
            r1.<init>(r6, r8, r0)
            java.util.Map<java.lang.String, kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit>> r0 = X.C790690UtE.LIZ
            r0.put(r8, r1)
            return
        L70:
            com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IStateSeriesManager r1 = r6.LIZ()
            java.lang.String r0 = "after_former_page_stop"
            r1.LIZJ(r8, r0)
            return
        L7a:
            com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IStateSeriesManager r1 = r6.LIZ()
            java.lang.String r0 = "before_former_page_stop"
            r1.LIZJ(r8, r0)
            return
        L84:
            X.1BTA r2 = X.C1BTA.LIZIZ
            java.lang.String r0 = r2.LJIJJLI(r8)
            java.lang.String r1 = "homepage_bottom"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto Le2
            java.lang.String r3 = "bottom_tab_switch_click"
        L94:
            java.lang.String r0 = r2.LJIJJLI(r8)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto Ld5
            com.ss.android.ugc.aweme.api.tab.ability.IHomeBottomTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getBottomTabAbility()
            if (r0 == 0) goto Le0
            java.lang.String r0 = r0.currentShowTab()
        La8:
            com.ss.android.ugc.aweme.homepage.tab.monitor.stat.IStateSeriesManager r2 = r6.LIZ()
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap
            r1.<init>()
            if (r0 == 0) goto Lb4
            r5 = r0
        Lb4:
            r1.put(r4, r5)
            java.lang.String r0 = "key_down"
            r2.LIZ(r3, r8, r0, r1)
            kotlin.jvm.internal.ALambdaS170S1100000_46 r1 = new kotlin.jvm.internal.ALambdaS170S1100000_46
            r0 = 24
            r1.<init>(r6, r8, r0)
            java.util.Map<java.lang.String, kotlin.jvm.functions.Function1<androidx.fragment.app.Fragment, kotlin.Unit>> r0 = X.C790580Ut3.LIZIZ
            r0.put(r8, r1)
            kotlin.jvm.internal.ALambdaS170S1100000_46 r1 = new kotlin.jvm.internal.ALambdaS170S1100000_46
            r0 = 25
            r1.<init>(r6, r8, r0)
            java.util.Map<java.lang.String, kotlin.jvm.functions.Function1<java.lang.String, kotlin.Unit>> r0 = X.C790690UtE.LIZ
            r0.put(r8, r1)
            return
        Ld5:
            com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility r0 = com.ss.android.ugc.aweme.ability.EzHomePage.getTopTabAbility()
            if (r0 == 0) goto Le0
            java.lang.String r0 = r0.currentShowTab()
            goto La8
        Le0:
            r0 = 0
            goto La8
        Le2:
            java.lang.String r3 = "top_tab_switch_click"
            goto L94
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.homepage.tab.monitor.stat.BusinessEnterEventConsumer.onPredictEvent(com.ss.android.ugc.aweme.api.tab.IEnterTabPredict$SCENE, java.lang.String):void");
    }
}
