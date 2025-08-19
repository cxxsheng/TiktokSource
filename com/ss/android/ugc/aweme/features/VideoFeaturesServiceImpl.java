package com.ss.android.ugc.aweme.features;

import X.C0JX5;
import X.C526200Kdb;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.features.VideoFeaturesRequestApi;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import io.reactivex.Observable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class VideoFeaturesServiceImpl implements C0JX5 {
    @Override // X.C0JX5
    public final Observable<C526200Kdb> getVideoFeatures(Long l, String str) {
        VideoFeaturesRequestApi.LIZ.getClass();
        return VideoFeaturesRequestApi.Companion.LIZIZ.getValue().getVidFeatures(l, str);
    }

    @Override // X.C0JX5
    public final void monitorUseVideoFeatures(final String str, final String scene, final boolean z, final boolean z2) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        CreativeMonitorExperiment.LJII("performance_follow_use_video_features", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.features.VideoFeaturesServiceImpl.monitorUseVideoFeatures.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("item_id", str);
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, scene);
                creativeMobEvent.appendParam("has_features", Boolean.valueOf(z));
                creativeMobEvent.appendParam("fetch_features", Boolean.valueOf(z2));
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.C0JX5
    public final void monitorFetchVideoFeatures(final String str, final String scene, final boolean z, final long j, final int i, final String str2) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        CreativeMonitorExperiment.LJII("performance_follow_fetch_video_features", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.features.VideoFeaturesServiceImpl.monitorFetchVideoFeatures.1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("item_id", str);
                creativeMobEvent.appendParam(Scene.SCENE_SERVICE, scene);
                creativeMobEvent.appendParam("has_features", Boolean.valueOf(z));
                creativeMobEvent.appendParam("duration", j);
                creativeMobEvent.appendParam("error_code", i);
                creativeMobEvent.appendParam("error_msg", str2);
                return Unit.INSTANCE;
            }
        });
    }
}
