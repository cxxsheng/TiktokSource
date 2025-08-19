package com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.recommend.mob;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes45.dex */
public final class RecommendV2Mob {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class VideoPreviewStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ VideoPreviewStatus[] $VALUES;
        public static final VideoPreviewStatus NOT_PREVIEW;
        public static final VideoPreviewStatus PREVIEW_COMPLETE;
        public static final VideoPreviewStatus PREVIEW_PLAYING;
        public final String msg;

        public static EnumEntries<VideoPreviewStatus> getEntries() {
            return $ENTRIES;
        }

        public final String getMsg() {
            return this.msg;
        }

        public static VideoPreviewStatus[] values() {
            return (VideoPreviewStatus[]) $VALUES.clone();
        }

        static {
            VideoPreviewStatus videoPreviewStatus = new VideoPreviewStatus("NOT_PREVIEW", 0, "");
            NOT_PREVIEW = videoPreviewStatus;
            VideoPreviewStatus videoPreviewStatus2 = new VideoPreviewStatus("PREVIEW_PLAYING", 1, "on_trail");
            PREVIEW_PLAYING = videoPreviewStatus2;
            VideoPreviewStatus videoPreviewStatus3 = new VideoPreviewStatus("PREVIEW_COMPLETE", 2, "trail_end");
            PREVIEW_COMPLETE = videoPreviewStatus3;
            VideoPreviewStatus[] videoPreviewStatusArr = {videoPreviewStatus, videoPreviewStatus2, videoPreviewStatus3};
            $VALUES = videoPreviewStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(videoPreviewStatusArr);
        }

        public static VideoPreviewStatus valueOf(String str) {
            return (VideoPreviewStatus) Enum.valueOf(VideoPreviewStatus.class, str);
        }

        public VideoPreviewStatus(String str, int i, String str2) {
            this.msg = str2;
        }
    }
}
