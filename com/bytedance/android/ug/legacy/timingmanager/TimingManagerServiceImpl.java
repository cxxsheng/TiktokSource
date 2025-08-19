package com.bytedance.android.ug.legacy.timingmanager;

import X.C15EU;
import X.C15G1;
import X.C15G2;
import X.C15G8;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.api.timingmanager.ITimingManagerService;
import com.bytedance.android.ug.legacy.api.timingmanager.TimingCallbackBlock;
import com.bytedance.android.ug.legacy.api.timingmanager.TimingManagerConfigExperiment;
import com.bytedance.android.ug.legacy.api.timingmanager.TimingManagerDelayExperiment;
import com.bytedance.android.ug.legacy.api.timingmanager.TimingManagerEnableExperiment;
import com.bytedance.android.ug.legacy.api.timingmanager.TimingManagerSubSwitchExperiment;
import com.bytedance.android.ug.legacy.timingmanager.TimingManagerServiceImpl;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class TimingManagerServiceImpl implements ITimingManagerService {
    public static volatile TimingManagerServiceImpl LJ;
    public final HashMap<String, C15G1> LIZ = new HashMap<>();
    public final HashMap<String, ArrayList<String>> LIZIZ = new HashMap<>();
    public final HashMap<String, TimingCallbackBlock> LIZJ = new HashMap<>();
    public final TransmitHandler LIZLLL;

    public static TimingManagerServiceImpl LJII() {
        if (LJ == null) {
            synchronized (TimingManagerServiceImpl.class) {
                if (LJ == null) {
                    LJ = new TimingManagerServiceImpl();
                }
            }
        }
        return LJ;
    }

    public static ITimingManagerService LJI() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITimingManagerService.class, false);
        if (serviceFromMap != null) {
            return (ITimingManagerService) serviceFromMap;
        }
        return LJII();
    }

    public TimingManagerServiceImpl() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TimingManagerServiceImpl_<init>_handler");
        this.LIZLLL = transmitHandler;
        new HashMap();
    }

    @Override // com.bytedance.android.ug.legacy.api.timingmanager.ITimingManagerService
    public final void init() {
        if (TimingManagerEnableExperiment.LIZ()) {
            Runnable runnable = new Runnable() { // from class: X.15G4
                public CallbackRunnable _d_p;

                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.lang.Runnable
                public final void run() {
                    final TimingManagerServiceImpl timingManagerServiceImpl = this.a;
                    timingManagerServiceImpl.getClass();
                    Set<Map.Entry> setEntrySet = ((HashMap) TimingManagerConfigExperiment.LIZIZ.getValue()).entrySet();
                    Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                    for (Map.Entry entry : setEntrySet) {
                        Object value = entry.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                        C15G5 c15g5 = (C15G5) value;
                        if (c15g5.LIZLLL()) {
                            String strLJFF = TimingManagerServiceImpl.LJFF(c15g5.LIZ(), c15g5.LIZIZ());
                            timingManagerServiceImpl.LIZ.put(strLJFF, new C15G1() { // from class: X.15G3
                                @Override // X.C15G1
                                public void onEvent(C15G2 event) throws JSONException {
                                    Intrinsics.checkNotNullParameter(event, "event");
                                    timingManagerServiceImpl.onSignalEvent(event);
                                }
                            });
                            ArrayList arrayList = timingManagerServiceImpl.LIZIZ.get(strLJFF);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                timingManagerServiceImpl.LIZIZ.put(strLJFF, arrayList);
                            }
                            arrayList.add(entry.getKey());
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("register signal listener = ");
                            sb.append(strLJFF);
                            sb.append(", combineKey = ");
                            sb.append((String) entry.getKey());
                            CrashlyticsWrapper.log(4, "TimingManagerService", StringBuilderCache.release(sb));
                        }
                    }
                    final TimingManagerServiceImpl timingManagerServiceImpl2 = this.a;
                    timingManagerServiceImpl2.getClass();
                    ApplicationHolder.getApplication().registerActivityLifecycleCallbacks(new Application.ActivityLifecycleCallbacks() { // from class: X.15G6
                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityPaused(Activity activity) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityResumed(Activity activity) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivitySaveInstanceState(Activity activity, Bundle outState) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            Intrinsics.checkNotNullParameter(outState, "outState");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityStarted(Activity activity) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityStopped(Activity activity) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityDestroyed(Activity activity) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            TimingManagerServiceImpl timingManagerServiceImpl3 = timingManagerServiceImpl2;
                            String simpleName = activity.getClass().getSimpleName();
                            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                            timingManagerServiceImpl3.LIZ(simpleName);
                        }

                        @Override // android.app.Application.ActivityLifecycleCallbacks
                        public final void onActivityCreated(Activity activity, Bundle bundle) {
                            Intrinsics.checkNotNullParameter(activity, "activity");
                            TimingManagerServiceImpl timingManagerServiceImpl3 = timingManagerServiceImpl2;
                            String simpleName = activity.getClass().getSimpleName();
                            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                            timingManagerServiceImpl3.LJ(simpleName);
                        }
                    });
                }
            };
            Lazy lazy = TimingManagerDelayExperiment.LIZ;
            if (((Number) lazy.getValue()).longValue() > 0) {
                this.LIZLLL.postDelayed(runnable, ((Number) lazy.getValue()).longValue());
            } else {
                runnable.run();
            }
        }
    }

    @Override // com.bytedance.android.ug.legacy.api.timingmanager.ITimingManagerService
    public final void LIZLLL(C15EU callbackBlock) {
        Intrinsics.checkNotNullParameter(callbackBlock, "callbackBlock");
        if (!TimingManagerEnableExperiment.LIZ()) {
            return;
        }
        this.LIZJ.put("nunki_push_guide_show", callbackBlock);
    }

    @Override // com.bytedance.android.ug.legacy.api.timingmanager.ITimingManagerService
    public final void LIZ(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        if (!TimingManagerEnableExperiment.LIZ() || !((C15G8) TimingManagerSubSwitchExperiment.LIZIZ.getValue()).LIZIZ()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), null, null, new TimingManagerServiceImpl$onPageExit$1(null, this, pageName, null), 3, null);
    }

    @Override // com.bytedance.android.ug.legacy.api.timingmanager.ITimingManagerService
    public final void LJ(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        if (!TimingManagerEnableExperiment.LIZ() || !((C15G8) TimingManagerSubSwitchExperiment.LIZIZ.getValue()).LIZIZ()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), null, null, new TimingManagerServiceImpl$onEnterPage$1(null, pageName, this, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0269  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0097 A[Catch: Exception -> 0x00ab, LOOP:1: B:19:0x0097->B:21:0x009d, LOOP_START, TryCatch #0 {Exception -> 0x00ab, blocks: (B:12:0x0077, B:14:0x007d, B:16:0x0083, B:17:0x0091, B:19:0x0097, B:21:0x009d), top: B:114:0x0077 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x0265  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onSignalEvent(X.C15G2 r25) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 739
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ug.legacy.timingmanager.TimingManagerServiceImpl.onSignalEvent(X.15G2):void");
    }

    public static String LJFF(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.ug.legacy.api.timingmanager.ITimingManagerService
    public final void LIZIZ(String playerState, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(playerState, "playerState");
        if (!TimingManagerEnableExperiment.LIZ() || !((C15G8) TimingManagerSubSwitchExperiment.LIZIZ.getValue()).LIZJ()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), null, null, new TimingManagerServiceImpl$videoPlayer$1(playerState, this, jSONObject, null), 3, null);
    }

    @Override // com.bytedance.android.ug.legacy.api.timingmanager.ITimingManagerService
    public final void LIZJ(String str, JSONObject jSONObject) {
        String strOptString;
        if (!TimingManagerEnableExperiment.LIZ()) {
            return;
        }
        C15G1 c15g1 = this.LIZ.get(LJFF("applog", str));
        if (c15g1 != null) {
            C15G2 c15g2 = new C15G2(0, "applog", str, jSONObject);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("on signal event, channel = ");
            sb.append(c15g2.LIZ);
            sb.append(", eventName = ");
            sb.append(str);
            CrashlyticsWrapper.log(4, "TimingManagerService", StringBuilderCache.release(sb));
            c15g1.onEvent(c15g2);
        }
        if (!Intrinsics.areEqual(str, "launch_log") || jSONObject == null || (strOptString = jSONObject.optString("launch_method")) == null || !TimingManagerEnableExperiment.LIZ() || !((C15G8) TimingManagerSubSwitchExperiment.LIZIZ.getValue()).LIZ()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault()), null, null, new TimingManagerServiceImpl$appLaunch$1(strOptString, jSONObject, this, null), 3, null);
    }
}
