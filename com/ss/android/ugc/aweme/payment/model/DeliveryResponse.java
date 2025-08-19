package com.ss.android.ugc.aweme.payment.model;

import java.util.ArrayList;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes13.dex */
public final class DeliveryResponse {
    public int LIZ;
    public List<Integer> LIZIZ;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PayStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PayStatus[] $VALUES;
        public static final PayStatus CANCEL;
        public static final PayStatus FAILURE;
        public static final PayStatus SUCCESS;
        public final int type;

        public static EnumEntries<PayStatus> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static PayStatus[] values() {
            return (PayStatus[]) $VALUES.clone();
        }

        static {
            PayStatus payStatus = new PayStatus("FAILURE", 0, 0);
            FAILURE = payStatus;
            PayStatus payStatus2 = new PayStatus("CANCEL", 1, 1);
            CANCEL = payStatus2;
            PayStatus payStatus3 = new PayStatus("SUCCESS", 2, 2);
            SUCCESS = payStatus3;
            PayStatus[] payStatusArr = {payStatus, payStatus2, payStatus3};
            $VALUES = payStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(payStatusArr);
        }

        public static PayStatus valueOf(String str) {
            return (PayStatus) Enum.valueOf(PayStatus.class, str);
        }

        public PayStatus(String str, int i, int i2) {
            this.type = i2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class VideoType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ VideoType[] $VALUES;
        public static final VideoType AWEME;
        public static final VideoType LONG_VIDEO;
        public static final VideoType MIX;
        public static final VideoType SERIES;
        public final int type;

        public static EnumEntries<VideoType> getEntries() {
            return $ENTRIES;
        }

        public final int getType() {
            return this.type;
        }

        public static VideoType[] values() {
            return (VideoType[]) $VALUES.clone();
        }

        static {
            VideoType videoType = new VideoType("AWEME", 0, 2);
            AWEME = videoType;
            VideoType videoType2 = new VideoType("LONG_VIDEO", 1, 3);
            LONG_VIDEO = videoType2;
            VideoType videoType3 = new VideoType("SERIES", 2, 4);
            SERIES = videoType3;
            VideoType videoType4 = new VideoType("MIX", 3, 5);
            MIX = videoType4;
            VideoType[] videoTypeArr = {videoType, videoType2, videoType3, videoType4};
            $VALUES = videoTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(videoTypeArr);
        }

        public static VideoType valueOf(String str) {
            return (VideoType) Enum.valueOf(VideoType.class, str);
        }

        public VideoType(String str, int i, int i2) {
            this.type = i2;
        }
    }

    public DeliveryResponse() {
        new ArrayList();
    }
}
