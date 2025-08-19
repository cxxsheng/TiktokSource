package com.ss.android.ugc.aweme.shortvideo.recommend.contentunderstand;

import X.C21074087h;
import X.C21077087k;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.IAVMobService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class ContentUnderstandingMobUtils {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(432));

    public static void LIZ(int i, int i2, long j, String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        IAVMobService iAVMobService = (IAVMobService) LIZ.getValue();
        if (iAVMobService != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("is_success", i);
            eventMapBuilderNewBuilder.appendParam("duration", j);
            eventMapBuilderNewBuilder.appendParam(Scene.SCENE_SERVICE, scene);
            eventMapBuilderNewBuilder.appendParam("frame_count", i2);
            iAVMobService.onEventV3("content_understanding_performance", eventMapBuilderNewBuilder.builder());
        }
    }

    public static void LIZIZ(int i, Long l, boolean z, String str, String contentType, Integer num) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("feature", i);
        eventMapBuilderNewBuilder.appendParam("duration", l);
        eventMapBuilderNewBuilder.appendParam("is_album_preload", Boolean.valueOf(z));
        if (i == 1) {
            C21074087h.LIZ.getClass();
            C21077087k c21077087kLIZ = C21074087h.LIZ(str);
            eventMapBuilderNewBuilder.appendParam("has_c300_feature", c21077087kLIZ.LIZ);
            eventMapBuilderNewBuilder.appendParam("has_clip_128_feature", c21077087kLIZ.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("has_clip_128_30m_feature", c21077087kLIZ.LIZJ);
            eventMapBuilderNewBuilder.appendParam("frame_count", num);
        }
        IAVMobService iAVMobService = (IAVMobService) LIZ.getValue();
        if (iAVMobService != null) {
            iAVMobService.onEventV3("music_recommend_request_performance", eventMapBuilderNewBuilder.builder());
        }
    }
}
