package com.ss.android.ugc.aweme.shortvideo.subtitle;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.music.model.Music;
import com.ss.android.ugc.aweme.shortvideo.VideoPublishEditModelExtKt;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoEditPageMobHelper;
import com.ss.android.ugc.aweme.shortvideo.edit.VideoPublishEditModel;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS1S0320000_17;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes10.dex */
public final class SubtitleMobExtKt {
    public static long LIZ;
    public static String LIZIZ;
    public static long LIZJ;
    public static long LIZLLL;
    public static int LJ;
    public static final List<Long> LJFF = new ArrayList();

    public static final EventMapBuilder LIZ(VideoPublishEditModel mModel, boolean z) {
        String mid;
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "video_edit_page");
        eventMapBuilderNewBuilder.appendParam("shoot_way", mModel.getEditReportModel().getShootWay());
        eventMapBuilderNewBuilder.appendParam("creation_id", mModel.getEditContextModel().getCreationId());
        eventMapBuilderNewBuilder.appendParam("content_source", VideoPublishEditModelExtKt.LJIJJ(mModel));
        eventMapBuilderNewBuilder.appendParam("content_type", VideoEditPageMobHelper.LJIIIIZZ(mModel));
        Music music = mModel.getEditMusicModel().getMusic();
        if (music != null) {
            mid = music.getMid();
        } else {
            mid = null;
        }
        eventMapBuilderNewBuilder.appendParam("music_id", mid);
        eventMapBuilderNewBuilder.appendParam("music_selected_from", mModel.getEditMusicModel().getMusicSelectedFrom());
        eventMapBuilderNewBuilder.appendParam("is_from_music_entrance", z ? 1 : 0);
        eventMapBuilderNewBuilder.appendParam("music_id", mModel.getPublishMusicId());
        eventMapBuilderNewBuilder.appendParam("music_selected_from", mModel.getEditMusicModel().getSelectedFrom());
        return eventMapBuilderNewBuilder;
    }

    public static final void LIZLLL(VideoPublishEditModel mModel, boolean z, Integer num, boolean z2, Long l) {
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        CreativeMonitorExperiment.LJII("subtitle_to_mandarin_end", new ALambdaS1S0320000_17(mModel, z, num, z2, l, 0));
    }

    public static final void LIZIZ(final String str, final String loadStatus, final String str2, VideoPublishEditModel mModel, final int i, final String stage) {
        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
        Intrinsics.checkNotNullParameter(mModel, "mModel");
        Intrinsics.checkNotNullParameter(stage, "stage");
        Iterator it = ((ArrayList) LJFF).iterator();
        final long jLongValue = 0;
        while (it.hasNext()) {
            jLongValue += ((Number) it.next()).longValue();
        }
        CreativeMonitorExperiment.LJII("auto_subtitle_end", new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.subtitle.SubtitleMobExtKt$mobAutoSubtitleEnd$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam("video_duration", i);
                creativeMobEvent.appendParam("load_time", System.currentTimeMillis() - SubtitleMobExtKt.LIZ);
                creativeMobEvent.appendParam("load_status", loadStatus);
                creativeMobEvent.appendParam("action_type", SubtitleMobExtKt.LIZIZ);
                creativeMobEvent.appendParam(PushMessageHelper.ERROR_TYPE, str2);
                creativeMobEvent.appendParam("error_stage", stage);
                creativeMobEvent.appendParam("extract_audio_duration", SubtitleMobExtKt.LIZJ - SubtitleMobExtKt.LIZ);
                creativeMobEvent.appendParam("upload_audio_duration", SubtitleMobExtKt.LIZLLL - SubtitleMobExtKt.LIZJ);
                creativeMobEvent.appendParam("request_subtitle_num", SubtitleMobExtKt.LJ);
                creativeMobEvent.appendParam("request_subtitle_times", jLongValue);
                creativeMobEvent.appendParam("language", str);
                return Unit.INSTANCE;
            }
        });
    }
}
