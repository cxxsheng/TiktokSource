package com.ss.android.ugc.aweme.c2recommend.service.preloadtask;

import X.C03B5;
import X.C03VR;
import X.C2206531BHk;
import X.C489701oi;
import X.C565860M1d;
import X.C775770UOm;
import X.C8175031e;
import X.C997103oM;
import X.InterfaceC2207861BMn;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.infra.utils.IMExtKt;
import com.ss.android.agilelogger.utils.StackTraceUtils;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2feed.helper.C2MoveAnimHelper;
import com.ss.android.ugc.aweme.c2feed.helper.EnterMethod;
import com.ss.android.ugc.aweme.c2feed.viewmodel.C2PreviewViewModel;
import com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask;
import com.ss.android.ugc.aweme.c2page.api.PreloadTaskPriority;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.model.C2PreloadType;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendPreRenderAb;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.exp.C2PreCreateWhenIdleExp;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2RecommendIdlePreCreateFragmentTask implements IC2LaunchPreloadTask {
    public static volatile C2RecommendIdlePreCreateFragmentTask LIZIZ;

    public static C2RecommendIdlePreCreateFragmentTask LIZJ() {
        if (LIZIZ == null) {
            synchronized (C2RecommendIdlePreCreateFragmentTask.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C2RecommendIdlePreCreateFragmentTask();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask
    public final int priority() {
        return PreloadTaskPriority.PRE_CREATE_WHEN_LAUNCH_IDLE.getValue();
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask
    public final void LIZ(Map<String, ? extends Object> paramsMap) {
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        MapModeKtxKt.runOnUiThread(this, 0L, new ALambdaS877S0100000_46(this, 325));
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask
    public final boolean LIZIZ(C2PreloadType preloadType, Map<String, ? extends Object> paramsMap) {
        String string;
        long jLIZ;
        Intrinsics.checkNotNullParameter(preloadType, "preloadType");
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        Object obj = paramsMap.get("preload_page");
        if (obj == null || (string = obj.toString()) == null) {
            string = "";
        }
        C2FeedCommonCacheManager c2FeedCommonCacheManagerLJIIJ = C2VariableStore.LJIIJ(string);
        if (C2PreCreateWhenIdleExp.LIZ()) {
            jLIZ = ((C775770UOm) C2PreCreateWhenIdleExp.LIZIZ.getValue()).LIZ();
        } else {
            jLIZ = -1;
        }
        boolean zLJ = c2FeedCommonCacheManagerLJIIJ.LJ(jLIZ);
        if (C2PreCreateWhenIdleExp.LIZ()) {
            C2RecommendPreRenderAb.LIZ.getClass();
            if (C2RecommendPreRenderAb.LJFF() && preloadType == C2PreloadType.COLD_LAUNCH_IDLE && Intrinsics.areEqual(string, "homepage_square") && zLJ) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static void LIZLLL(FragmentActivity fragmentActivity, InterfaceC2207861BMn interfaceC2207861BMn) {
        boolean z;
        MutableLiveData<Boolean> mutableLiveData;
        C2MoveAnimHelper.LIZ.getClass();
        if (!C2MoveAnimHelper.LJJIII(interfaceC2207861BMn)) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            IMExtKt.setValueSafely(((C2206531BHk) ViewModelProviders.of(fragmentActivity).get(C2206531BHk.class)).b, EnterMethod.IDLE_PRE_CREATE.getMethod());
            C2PreviewViewModel c2PreviewViewModelLIZ = C03VR.LIZ(fragmentActivity);
            if (c2PreviewViewModelLIZ != null && (mutableLiveData = c2PreviewViewModelLIZ.f) != null) {
                IMExtKt.setValueSafely(mutableLiveData, Boolean.TRUE);
            }
            C2MoveAnimHelper.LJIJJLI(interfaceC2207861BMn);
            C2VariableStore.INSTANCE.getClass();
            z = true;
            C2VariableStore.LJIIIZ("homepage_square").LJJIFFI = true;
            th = null;
        } catch (Throwable th) {
            th = th;
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.c2r.se.pre148.C2RecommendIdlePreCreateFragmentTask", "doPreCreateFragment", "java/lang/Throwable", ProfileManager.VERSION);
            z = false;
        }
        if (C03B5.LIZ((C8175031e) C489701oi.LIZIZ(C2Scene.HOMEPAGE_SQUARE.getValue(), C8175031e.class, "c2_monitor_sample_config", null), "idle_task_monitor_event")) {
            C565860M1d c565860M1d = new C565860M1d(null);
            HashMap map = new HashMap();
            if (z) {
                map.put("preload_action", "preCreate_fragment_success");
                map.put("cost_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            } else {
                map.put("preload_action", "preCreate_fragment_fail");
                map.put("error_msg", StackTraceUtils.getStackTraceString(th));
            }
            map.put("cost_time_by_cold_boot", String.valueOf(System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ));
            synchronized (c565860M1d.LJIIIIZZ) {
                c565860M1d.LJIIIIZZ.putAll(map);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_square");
            eventMapBuilderNewBuilder.appendParam(c565860M1d.LJ(null));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("c2feed_common_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2recommend.service.preloadtask.C2RecommendIdlePreCreateFragmentTask", "com.ss.android.ugc.aweme.c2recommend.service.preloadtask.C2RecommendIdlePreCreateFragmentTask", "reportMonitorData", "(ZJLjava/lang/Throwable;)V", "0");
        }
    }
}
