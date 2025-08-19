package com.ss.android.ugc.aweme.shortvideo.mob;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.publish.VideoSyncModel;
import com.ss.android.ugc.aweme.shortvideo.BaseShortVideoContext;
import com.ss.android.ugc.aweme.shortvideo.VideoSyncStruct;
import com.ss.android.ugc.aweme.shortvideo.mob.VideoSyncMob;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import java.util.Arrays;
import kotlin.Unit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS122S0101000_18;
import kotlin.jvm.internal.ALambdaS902S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class VideoSyncMob {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class VideoSyncEvent {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ VideoSyncEvent[] $VALUES;
        public static final VideoSyncEvent CHANGE_VIDEO_SYNCHRO_MODE;
        public static final VideoSyncEvent CLICK_VIDEO_SYNCHRO_ENTRANCE;
        public static final VideoSyncEvent CLICK_VIDEO_SYNCHRO_NOTES;
        public static final VideoSyncEvent GET_SOME_PARAMETER_VALUE;
        public static final VideoSyncEvent LEGAL_AFFAIRS_TOAST_SHOW;
        public static final VideoSyncEvent QUIT_VIDEO_SYNCHRO_TOAST;
        public static final VideoSyncEvent VIDEO_SYNCHRO_ENTRANCE_SHOW;
        public static final VideoSyncEvent VIDEO_SYNCHRO_TOAST_SHOW;
        public final String value;

        public static EnumEntries<VideoSyncEvent> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static VideoSyncEvent[] values() {
            return (VideoSyncEvent[]) $VALUES.clone();
        }

        static {
            VideoSyncEvent videoSyncEvent = new VideoSyncEvent("GET_SOME_PARAMETER_VALUE", 0, "get_some_parameter_value");
            GET_SOME_PARAMETER_VALUE = videoSyncEvent;
            VideoSyncEvent videoSyncEvent2 = new VideoSyncEvent("VIDEO_SYNCHRO_ENTRANCE_SHOW", 1, "video_synchro_entrance_show");
            VIDEO_SYNCHRO_ENTRANCE_SHOW = videoSyncEvent2;
            VideoSyncEvent videoSyncEvent3 = new VideoSyncEvent("CLICK_VIDEO_SYNCHRO_ENTRANCE", 2, "click_video_synchro_entrance");
            CLICK_VIDEO_SYNCHRO_ENTRANCE = videoSyncEvent3;
            VideoSyncEvent videoSyncEvent4 = new VideoSyncEvent("VIDEO_SYNCHRO_TOAST_SHOW", 3, "video_synchro_toast_show");
            VIDEO_SYNCHRO_TOAST_SHOW = videoSyncEvent4;
            VideoSyncEvent videoSyncEvent5 = new VideoSyncEvent("CHANGE_VIDEO_SYNCHRO_MODE", 4, "change_video_synchro_mode");
            CHANGE_VIDEO_SYNCHRO_MODE = videoSyncEvent5;
            VideoSyncEvent videoSyncEvent6 = new VideoSyncEvent("QUIT_VIDEO_SYNCHRO_TOAST", 5, "quit_video_synchro_toast");
            QUIT_VIDEO_SYNCHRO_TOAST = videoSyncEvent6;
            VideoSyncEvent videoSyncEvent7 = new VideoSyncEvent("CLICK_VIDEO_SYNCHRO_NOTES", 6, "click_video_synchro_notes");
            CLICK_VIDEO_SYNCHRO_NOTES = videoSyncEvent7;
            VideoSyncEvent videoSyncEvent8 = new VideoSyncEvent("LEGAL_AFFAIRS_TOAST_SHOW", 7, "legal_affairs_toast_show");
            LEGAL_AFFAIRS_TOAST_SHOW = videoSyncEvent8;
            VideoSyncEvent[] videoSyncEventArr = {videoSyncEvent, videoSyncEvent2, videoSyncEvent3, videoSyncEvent4, videoSyncEvent5, videoSyncEvent6, videoSyncEvent7, videoSyncEvent8};
            $VALUES = videoSyncEventArr;
            $ENTRIES = EnumEntriesKt.enumEntries(videoSyncEventArr);
        }

        public static VideoSyncEvent valueOf(String str) {
            return (VideoSyncEvent) Enum.valueOf(VideoSyncEvent.class, str);
        }

        public VideoSyncEvent(String str, int i, String str2) {
            this.value = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class VideoSyncParams {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ VideoSyncParams[] $VALUES;
        public static final VideoSyncParams AUTHOR_PLAN_STATUS;
        public static final VideoSyncParams CHANGE_STATUS;
        public static final VideoSyncParams CHANGE_TYPE;
        public static final VideoSyncParams CLICK_TYPE;
        public static final VideoSyncParams CONTENT_TYPE;
        public static final VideoSyncParams SYNC_FAIL_REASONS;
        public static final VideoSyncParams VIDEO_DURATION;
        public static final VideoSyncParams VIDEO_LANDSCAPE_STATUS;
        public static final VideoSyncParams VIDEO_SYNCHRO_PLAN_STATUS;
        public final String value;

        public static EnumEntries<VideoSyncParams> getEntries() {
            return $ENTRIES;
        }

        public final String getValue() {
            return this.value;
        }

        public static VideoSyncParams[] values() {
            return (VideoSyncParams[]) $VALUES.clone();
        }

        static {
            VideoSyncParams videoSyncParams = new VideoSyncParams("AUTHOR_PLAN_STATUS", 0, "author_plan_status");
            AUTHOR_PLAN_STATUS = videoSyncParams;
            VideoSyncParams videoSyncParams2 = new VideoSyncParams("VIDEO_DURATION", 1, "video_duration");
            VIDEO_DURATION = videoSyncParams2;
            VideoSyncParams videoSyncParams3 = new VideoSyncParams("VIDEO_LANDSCAPE_STATUS", 2, "video_landscape_status");
            VIDEO_LANDSCAPE_STATUS = videoSyncParams3;
            VideoSyncParams videoSyncParams4 = new VideoSyncParams("CLICK_TYPE", 3, "click_type");
            CLICK_TYPE = videoSyncParams4;
            VideoSyncParams videoSyncParams5 = new VideoSyncParams("CHANGE_TYPE", 4, "change_type");
            CHANGE_TYPE = videoSyncParams5;
            VideoSyncParams videoSyncParams6 = new VideoSyncParams("CHANGE_STATUS", 5, "change_status");
            CHANGE_STATUS = videoSyncParams6;
            VideoSyncParams videoSyncParams7 = new VideoSyncParams("VIDEO_SYNCHRO_PLAN_STATUS", 6, "video_synchro_plan_status");
            VIDEO_SYNCHRO_PLAN_STATUS = videoSyncParams7;
            VideoSyncParams videoSyncParams8 = new VideoSyncParams("SYNC_FAIL_REASONS", 7, "sync_fail_reasons");
            SYNC_FAIL_REASONS = videoSyncParams8;
            VideoSyncParams videoSyncParams9 = new VideoSyncParams("CONTENT_TYPE", 8, "content_type");
            CONTENT_TYPE = videoSyncParams9;
            VideoSyncParams[] videoSyncParamsArr = {videoSyncParams, videoSyncParams2, videoSyncParams3, videoSyncParams4, videoSyncParams5, videoSyncParams6, videoSyncParams7, videoSyncParams8, videoSyncParams9};
            $VALUES = videoSyncParamsArr;
            $ENTRIES = EnumEntriesKt.enumEntries(videoSyncParamsArr);
        }

        public static VideoSyncParams valueOf(String str) {
            return (VideoSyncParams) Enum.valueOf(VideoSyncParams.class, str);
        }

        public VideoSyncParams(String str, int i, String str2) {
            this.value = str2;
        }
    }

    public static void LIZIZ(BaseShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        CreativeMonitorExperiment.LJII(VideoSyncEvent.CLICK_VIDEO_SYNCHRO_ENTRANCE.getValue(), new ALambdaS902S0100000_18(shortVideoContext, 141));
    }

    public static void LIZLLL(VideoSyncStruct model) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII(VideoSyncEvent.GET_SOME_PARAMETER_VALUE.getValue(), new ALambdaS902S0100000_18(model, 142));
    }

    public static void LJ(VideoSyncStruct model) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII(VideoSyncEvent.LEGAL_AFFAIRS_TOAST_SHOW.getValue(), new ALambdaS902S0100000_18(model, 143));
    }

    public static void LJFF(BaseShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        CreativeMonitorExperiment.LJII(VideoSyncEvent.QUIT_VIDEO_SYNCHRO_TOAST.getValue(), new ALambdaS902S0100000_18(shortVideoContext, 144));
    }

    public static void LJI(BaseShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        CreativeMonitorExperiment.LJII(VideoSyncEvent.VIDEO_SYNCHRO_ENTRANCE_SHOW.getValue(), new ALambdaS902S0100000_18(shortVideoContext, 145));
    }

    public static void LJII(BaseShortVideoContext shortVideoContext) {
        Intrinsics.checkNotNullParameter(shortVideoContext, "shortVideoContext");
        CreativeMonitorExperiment.LJII(VideoSyncEvent.VIDEO_SYNCHRO_TOAST_SHOW.getValue(), new ALambdaS902S0100000_18(shortVideoContext, 146));
    }

    public static void LIZJ(int i, VideoSyncStruct model) {
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII(VideoSyncEvent.CLICK_VIDEO_SYNCHRO_NOTES.getValue(), new ALambdaS122S0101000_18(i, model, 2));
    }

    public static void LIZ(final int i, final String changeStatus, final VideoSyncStruct model, final boolean z) {
        Intrinsics.checkNotNullParameter(changeStatus, "changeStatus");
        Intrinsics.checkNotNullParameter(model, "model");
        CreativeMonitorExperiment.LJII(VideoSyncEvent.CHANGE_VIDEO_SYNCHRO_MODE.getValue(), new Function1<EventMapBuilder, Unit>() { // from class: com.ss.android.ugc.aweme.shortvideo.mob.VideoSyncMob$mobChangeVideoSyncMode$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(EventMapBuilder eventMapBuilder) {
                String str;
                String str2;
                String str3;
                EventMapBuilder creativeMobEvent = eventMapBuilder;
                Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
                creativeMobEvent.appendParam(VideoSyncMob.VideoSyncParams.CHANGE_TYPE.getValue(), i);
                creativeMobEvent.appendParam(VideoSyncMob.VideoSyncParams.CHANGE_STATUS.getValue(), changeStatus);
                String value = VideoSyncMob.VideoSyncParams.VIDEO_SYNCHRO_PLAN_STATUS.getValue();
                VideoSyncModel videoSyncModel = VideoSyncModel.INSTANCE;
                String str4 = "on";
                if (videoSyncModel.isOpenSync()) {
                    str = "on";
                } else {
                    str = "off";
                }
                creativeMobEvent.appendParam(value, str);
                if (videoSyncModel.isOpenOriginal()) {
                    str2 = "on";
                } else {
                    str2 = "off";
                }
                creativeMobEvent.appendParam("original_content_status", str2);
                if (!videoSyncModel.isOpenExclusive()) {
                    str4 = "off";
                }
                creativeMobEvent.appendParam("exclusive_status", str4);
                creativeMobEvent.appendParam(VideoSyncMob.VideoSyncParams.AUTHOR_PLAN_STATUS.getValue(), model.getRewardAuthorType());
                String value2 = VideoSyncMob.VideoSyncParams.VIDEO_DURATION.getValue();
                String str5 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(model.getVideoLength())}, 1));
                Intrinsics.checkNotNullExpressionValue(str5, "format(...)");
                creativeMobEvent.appendParam(value2, str5);
                creativeMobEvent.appendParam(VideoSyncMob.VideoSyncParams.VIDEO_LANDSCAPE_STATUS.getValue(), model.getLandScapeStatus());
                if (z) {
                    str3 = "2";
                } else {
                    str3 = ProfileManager.VERSION;
                }
                creativeMobEvent.appendParam("synchro_mode_page_level", str3);
                return Unit.INSTANCE;
            }
        });
    }
}
