package com.ss.android.ugc.aweme.search.helper;

import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public interface ISearchInterDataPrefetchHelper {
    public static final Companion Companion = Companion.LIZ;

    void cancelGold(String str, String str2);

    void cancelHot(String str, String str2);

    boolean notPrefetchCoinData();

    boolean notPrefetchHotData();

    boolean prefetchCoinData(SearchEnterParam searchEnterParam);

    boolean prefetchHotBoard(SearchEnterParam searchEnterParam);

    void resetGold();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();

        public static void sendInterDataPrefetchMob$default(Companion companion, String type, String enterFrom, String str, String scene, int i, Object obj) {
            if ((i & 4) != 0) {
                str = null;
            }
            companion.getClass();
            Intrinsics.checkNotNullParameter(type, "type");
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intrinsics.checkNotNullParameter(scene, "scene");
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            eventMapBuilderNewBuilder.appendParam("type", type);
            eventMapBuilderNewBuilder.appendParam("param_diff_info", str);
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, scene);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("search_newdata_touch_prefetch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.search.helper.ISearchInterDataPrefetchHelper", "com.ss.android.ugc.aweme.search.helper.ISearchInterDataPrefetchHelper$Companion", "sendInterDataPrefetchMob", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        }
    }
}
