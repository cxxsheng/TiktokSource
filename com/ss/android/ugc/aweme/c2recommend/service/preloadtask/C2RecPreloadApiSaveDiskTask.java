package com.ss.android.ugc.aweme.c2recommend.service.preloadtask;

import X.C03B5;
import X.C1B8L;
import X.C1BH4;
import X.C2206391BGw;
import X.C489701oi;
import X.C565860M1d;
import X.C8175031e;
import X.C997103oM;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.utils.StackTraceUtils;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2feed.api.C2RecommendApi;
import com.ss.android.ugc.aweme.c2feed.flow.C2RecommendOuterFlow;
import com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask;
import com.ss.android.ugc.aweme.c2page.api.PreloadTaskPriority;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.model.C2PreloadType;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.utils.DCPadHelper;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecDiskCacheCountExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecPreApiDiskImgExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecPreloadApiSaveDiskExp;
import com.ss.android.ugc.aweme.c2recommend.experiment.C2RecommendPreRenderAb;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes42.dex */
public final class C2RecPreloadApiSaveDiskTask implements IC2LaunchPreloadTask {
    public static volatile C2RecPreloadApiSaveDiskTask LJ;
    public volatile boolean LIZJ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(59));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(58));

    public static C2RecPreloadApiSaveDiskTask LIZJ() {
        if (LJ == null) {
            synchronized (C2RecPreloadApiSaveDiskTask.class) {
                if (LJ == null) {
                    LJ = new C2RecPreloadApiSaveDiskTask();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask
    public final int priority() {
        return PreloadTaskPriority.PRELOAD_API_SAVE_DISK.getValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [T, java.lang.Throwable] */
    @Override // com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask
    public final void LIZ(Map<String, ? extends Object> paramsMap) {
        String str;
        List<Aweme> items;
        int iLIZJ;
        Integer numLIZ;
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        if (this.LIZJ) {
            return;
        }
        this.LIZJ = true;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        long jCurrentTimeMillis = System.currentTimeMillis();
        Ref.BooleanRef booleanRef2 = new Ref.BooleanRef();
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        try {
            Lazy<C2RecommendApi> lazy = C2RecommendOuterFlow.W;
            FeedItemList feedItemList = (FeedItemList) C1BH4.LIZ(true, false, false, null, 14).invoke();
            booleanRef2.element = true;
            if (feedItemList != null && (items = feedItemList.getItems()) != null && !items.isEmpty()) {
                C2FeedCommonCacheManager c2FeedCommonCacheManager = (C2FeedCommonCacheManager) this.LIZIZ.getValue();
                Intrinsics.checkNotNull(feedItemList);
                Lazy lazy2 = C2RecDiskCacheCountExp.LIZIZ;
                Integer numLIZIZ = ((C1B8L) lazy2.getValue()).LIZIZ();
                if (numLIZIZ != null && numLIZIZ.intValue() == 1 && (numLIZ = ((C1B8L) lazy2.getValue()).LIZ()) != null) {
                    iLIZJ = numLIZ.intValue();
                } else {
                    iLIZJ = DCPadHelper.LIZJ();
                }
                c2FeedCommonCacheManager.LJIILJJIL(iLIZJ, feedItemList, true);
                if (((Boolean) C2RecPreApiDiskImgExp.LIZ.getValue()).booleanValue()) {
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new C2RecPreloadApiSaveDiskTask$preload$1(this, feedItemList, null), 2, null);
                }
                booleanRef.element = true;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.c2r.se.pre148.c2r6", "pre", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            objectRef.element = th;
        }
        if (C03B5.LIZ((C8175031e) C489701oi.LIZIZ(C2Scene.HOMEPAGE_SQUARE.getValue(), C8175031e.class, "c2_monitor_sample_config", null), "preload_monitor_event")) {
            C565860M1d c565860M1d = new C565860M1d(null);
            HashMap map = new HashMap();
            if (booleanRef.element) {
                map.put("preload_action", "preload_api_success");
                map.put("cost_time", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
            } else {
                map.put("preload_action", "preload_api_fail");
                if (booleanRef2.element) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                map.put("api_success", str);
                map.put("error_msg", StackTraceUtils.getStackTraceString((Throwable) objectRef.element));
            }
            map.put("cost_time_by_cold_boot", String.valueOf(System.currentTimeMillis() - C997103oM.LIZ.LJIIIIZZ));
            synchronized (c565860M1d.LJFF) {
                c565860M1d.LJFF.putAll(map);
            }
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_square");
            eventMapBuilderNewBuilder.appendParam(c565860M1d.LJ(null));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("c2feed_common_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2recommend.service.preloadtask.C2RecPreloadApiSaveDiskTask", "com.ss.android.ugc.aweme.c2recommend.service.preloadtask.C2RecPreloadApiSaveDiskTask", "preload$reportMonitorData", "(Lkotlin/jvm/internal/Ref$BooleanRef;JLkotlin/jvm/internal/Ref$BooleanRef;Lkotlin/jvm/internal/Ref$ObjectRef;)V", ProfileManager.VERSION);
        }
    }

    @Override // com.ss.android.ugc.aweme.c2page.api.IC2LaunchPreloadTask
    public final boolean LIZIZ(C2PreloadType preloadType, Map<String, ? extends Object> paramsMap) {
        String strCurrentShowTab;
        Intrinsics.checkNotNullParameter(preloadType, "preloadType");
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        if (ComplianceServiceProvider.businessService().isGuestMode() || ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return false;
        }
        C2RecommendPreRenderAb.LIZ.getClass();
        if (!C2RecommendPreRenderAb.LJFF()) {
            return false;
        }
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            strCurrentShowTab = topTabAbility.currentShowTab(true);
        } else {
            strCurrentShowTab = null;
        }
        if (Intrinsics.areEqual(strCurrentShowTab, "homepage_square")) {
            return false;
        }
        C2206391BGw c2206391BGw = C2RecPreloadApiSaveDiskExp.LIZ;
        C2FeedCommonCacheManager cacheManager = (C2FeedCommonCacheManager) this.LIZIZ.getValue();
        Intrinsics.checkNotNullParameter(cacheManager, "cacheManager");
        Lazy lazy = C2RecPreloadApiSaveDiskExp.LIZIZ;
        if (!((C2206391BGw) lazy.getValue()).LIZIZ() || !Intrinsics.areEqual(preloadType.getType(), ((C2206391BGw) lazy.getValue()).LIZ()) || cacheManager.LJ(((C2206391BGw) lazy.getValue()).LIZJ())) {
            return false;
        }
        if (((C2206391BGw) lazy.getValue()).LIZLLL() && (!cacheManager.LJ(-1L) || cacheManager.LJIILIIL())) {
            return false;
        }
        return true;
    }
}
