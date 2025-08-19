package com.ss.android.ugc.aweme.feed.experiment;

import X.C1020920cZ5;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.DetailFeedServiceImpl;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl;
import com.ss.android.ugc.aweme.cache.FeedCacheCenterService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@ABKey("open_push_replace_api_exp")
/* loaded from: classes17.dex */
public final class OpenPushReplaceApiExp {
    public static final OpenPushReplaceApiExp LIZ = new OpenPushReplaceApiExp();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(526));
    public static Aweme LIZJ;

    public static Aweme LIZ(String str, String str2) {
        Object objCreateFailure;
        C1020920cZ5 c1020920cZ5LIZJ;
        List<Aweme> list;
        if (DeepLinkServiceImpl.LIZ().enableUseFeedRequestCache(str2) && (c1020920cZ5LIZJ = FeedCacheCenterService.LIZIZ().LIZJ(CollectionsKt__CollectionsJVMKt.listOf(str))) != null && (list = c1020920cZ5LIZJ.LIZ) != null && (!list.isEmpty())) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (str2 == null) {
                str2 = "";
            }
            eventMapBuilderNewBuilder.appendParam("gd_label", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("sys_suggestion_use_feed_cache", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.experiment.OpenPushReplaceApiExp", "com.ss.android.ugc.aweme.feed.experiment.OpenPushReplaceApiExp", "getPushAweme", "(Ljava/lang/String;Ljava/lang/String;)Lcom/ss/android/ugc/aweme/feed/model/Aweme;", "0");
            return (Aweme) CollectionsKt___CollectionsKt.first((List) c1020920cZ5LIZJ.LIZ);
        }
        try {
            objCreateFailure = DetailFeedServiceImpl.LIZ().queryAweme(str, "push", 0, "0", true, ProfileManager.VERSION, "push_open");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ex.ope151", "gpusaw", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        return (Aweme) objCreateFailure;
    }
}
