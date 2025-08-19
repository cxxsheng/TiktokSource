package com.ss.android.ugc.aweme.im.sdk.chat.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* loaded from: classes38.dex */
public final class LiveAdvancedNoticeContent extends BaseContent {
    public static final Companion Companion = new Companion();

    @SerializedName("announcement_id")
    public Long announcementId = 0L;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content = "";

    @SerializedName("schedule_time")
    public Long scheduleTime = 0L;

    public final Long getAnnouncementId() {
        return this.announcementId;
    }

    public final String getContent() {
        return this.content;
    }

    public final String toJson() {
        String json = GsonProtectorUtils.toJson(new Gson(), this);
        Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
        return json;
    }

    public final Long getScheduleTime() {
        Long l = this.scheduleTime;
        if (l == null || Long.valueOf(l.longValue()) == null) {
            return null;
        }
        return Long.valueOf(l.longValue() * 1000);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("直播时间：");
        sb.append(Companion.toDisplayTime(getScheduleTime()));
        sb.append('\n');
        sb.append(this.content);
        return StringBuilderCache.release(sb);
    }

    public final void setAnnouncementId(Long l) {
        this.announcementId = l;
    }

    public final void setContent(String str) {
        this.content = str;
    }

    public final void setScheduleTime(Long l) {
        Long lValueOf = null;
        if (l != null && Long.valueOf(l.longValue()) != null) {
            lValueOf = Long.valueOf(l.longValue() / 1000);
        }
        this.scheduleTime = lValueOf;
    }

    public static final class Companion {
        public final String toDisplayTime(Long l) {
            if (l != null) {
                l.longValue();
                long jCurrentTimeMillis = System.currentTimeMillis();
                long startTimestampFromTime = TimeUtils.getStartTimestampFromTime(jCurrentTimeMillis, 0);
                long startTimestampFromTime2 = TimeUtils.getStartTimestampFromTime(jCurrentTimeMillis, 1);
                long startTimestampFromTime3 = TimeUtils.getStartTimestampFromTime(jCurrentTimeMillis, 2);
                long startTimestampFromTime4 = TimeUtils.getStartTimestampFromTime(jCurrentTimeMillis, 3);
                String str = new SimpleDateFormat("HH:mm", Locale.CHINA).format(new Date(l.longValue()));
                if (RangesKt___RangesKt.until(startTimestampFromTime, startTimestampFromTime2).contains(l.longValue())) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("今天 ");
                    sb.append(str);
                    return StringBuilderCache.release(sb);
                }
                if (RangesKt___RangesKt.until(startTimestampFromTime2, startTimestampFromTime3).contains(l.longValue())) {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("明天 ");
                    sb2.append(str);
                    return StringBuilderCache.release(sb2);
                }
                if (RangesKt___RangesKt.until(startTimestampFromTime3, startTimestampFromTime4).contains(l.longValue())) {
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("后天 ");
                    sb3.append(str);
                    return StringBuilderCache.release(sb3);
                }
                String str2 = new SimpleDateFormat("yyyy/MM/dd HH:mm", Locale.CHINA).format(new Date(l.longValue()));
                Intrinsics.checkNotNull(str2);
                return str2;
            }
            return "无";
        }

        public final LiveAdvancedNoticeContent obtain(Long l, Long l2, String str) {
            LiveAdvancedNoticeContent liveAdvancedNoticeContent = new LiveAdvancedNoticeContent();
            liveAdvancedNoticeContent.setAnnouncementId(l);
            liveAdvancedNoticeContent.setScheduleTime(l2);
            liveAdvancedNoticeContent.setContent(str);
            return liveAdvancedNoticeContent;
        }
    }
}
