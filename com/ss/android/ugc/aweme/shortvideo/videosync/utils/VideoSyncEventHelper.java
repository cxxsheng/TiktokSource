package com.ss.android.ugc.aweme.shortvideo.videosync.utils;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.aweme.shortvideo.publish.pageparams.publishdata.PublishData;
import com.ss.android.ugc.aweme.shortvideo.videosync.data.model.VideoSyncData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS375S0000000_18;
import kotlin.jvm.internal.ALambdaS490S0200000_17;
import kotlin.jvm.internal.ALambdaS69S1000000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class VideoSyncEventHelper {
    public static final VideoSyncEventHelper LIZ = new VideoSyncEventHelper();

    public static void LIZIZ(PublishData publishData, String enterMethod) {
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        CreativeMonitorExperiment.LJII("click_video_synchro_entrance", new ALambdaS490S0200000_17(publishData, (PublishData) new ALambdaS69S1000000_18(enterMethod, 13), (Function1<? super EventMapBuilder, Unit>) 88));
    }

    public static void LIZLLL(PublishData publishData, VideoSyncData videoSyncData) {
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        Intrinsics.checkNotNullParameter(videoSyncData, "videoSyncData");
        CreativeMonitorExperiment.LJII("video_synchro_status_statistical", new ALambdaS490S0200000_17(publishData, (PublishData) new ALambdaS902S0100000_18(videoSyncData, 407), (Function1<? super EventMapBuilder, Unit>) 88));
    }

    public static void LIZ(PublishData publishData, final String tagName, final boolean z) {
        Intrinsics.checkNotNullParameter(publishData, "publishData");
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        CreativeMonitorExperiment.LJII("change_video_synchro_mode", new ALambdaS490S0200000_17(publishData, (PublishData) new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.videosync.utils.VideoSyncEventHelper$sendChangeVideoSynchroModeEvent$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str;
                int i;
                EventMapBuilder sendEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
                if (z) {
                    str = "on";
                } else {
                    str = "off";
                }
                sendEvent.appendParam("to_status", str);
                if (tagName.length() == 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                sendEvent.appendParam("is_remember_last_choice", i);
                sendEvent.appendParam("app_name", tagName);
                return Unit.INSTANCE;
            }
        }, (Function1<? super EventMapBuilder, Unit>) 88));
    }

    public static void LIZJ(VideoSyncEventHelper videoSyncEventHelper, String str, PublishData publishData) {
        AFLambdaS375S0000000_18 aFLambdaS375S0000000_18 = AFLambdaS375S0000000_18.get$arr$(162);
        videoSyncEventHelper.getClass();
        CreativeMonitorExperiment.LJII(str, new ALambdaS490S0200000_17(publishData, (PublishData) aFLambdaS375S0000000_18, (Function1<? super EventMapBuilder, Unit>) 88));
    }
}
