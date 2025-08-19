package com.bytedance.android.livesdk.message.model;

import X.C0CXL;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.ArrayList;
import java.util.List;

@ProtoMessage("webcast.im.SunDailyRankMessage")
/* loaded from: classes49.dex */
public class DailyRankMessage extends BaseLiveMessage {

    @SerializedName("after_content")
    public String afterContent;

    @SerializedName("after_display_text")
    public Text afterDisplayText;

    @SerializedName("after_display_text_v2")
    public Text afterDisplayTextV2;

    @SerializedName("begin_time")
    public int beginTime;

    @SerializedName("city_code")
    public String cityCode;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("rich_content")
    public String contentForDy;

    @SerializedName("content_type")
    public long contentType;

    @SerializedName("delta_time")
    public int deltaTime;

    @SerializedName("display_text_v2")
    public Text displayTextV2;

    @SerializedName("duration")
    public int duration;

    @SerializedName("duration_v2")
    public int durationV2;

    @SerializedName("entrance_appearing_text")
    public Text entranceAppearingText;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public C0CXL extra;

    @SerializedName(PushMessageHelper.MESSAGE_TYPE)
    public int messageType;

    @SerializedName("rank")
    public int rank;

    @SerializedName("ranks")
    public List<RankInfo> rankInfos = new ArrayList();

    @SerializedName("rank_stage")
    public int rankStage;

    @SerializedName("style")
    public String style;

    @IgnoreProtoFieldCheck
    @SerializedName("trace_id")
    public String traceId;

    @SerializedName("user_side_content")
    public String userSideContent;

    public Text getAfterDisplayText() {
        return this.afterDisplayText;
    }

    public Text getAfterDisplayTextV2() {
        return this.afterDisplayTextV2;
    }

    public int getBeginTime() {
        return this.beginTime;
    }

    public String getCityCode() {
        return this.cityCode;
    }

    public long getContentType() {
        return this.contentType;
    }

    public int getDeltaTime() {
        return this.deltaTime;
    }

    public Text getDisplayTextV2() {
        return this.displayTextV2;
    }

    public int getDuration() {
        return this.duration;
    }

    public int getDurationV2() {
        return this.durationV2;
    }

    public Text getEntranceAppearingText() {
        return this.entranceAppearingText;
    }

    public C0CXL getExtra() {
        return this.extra;
    }

    public int getRank() {
        return this.rank;
    }

    public List<RankInfo> getRankInfos() {
        return this.rankInfos;
    }

    public int getRankMessageType() {
        return this.messageType;
    }

    public String getTraceId() {
        return this.traceId;
    }

    public String getUserSideContent() {
        return this.userSideContent;
    }

    public String getAfterContent() {
        String str = this.afterContent;
        if (str == null) {
            return "";
        }
        return str;
    }

    public String getContent() {
        String str = this.content;
        if (str == null) {
            return "";
        }
        return str;
    }

    public String getContentForDy() {
        String str = this.contentForDy;
        if (str == null) {
            return "";
        }
        return str;
    }

    public DailyRankMessage() {
        this.type = MessageType.DAILY_RANK;
    }

    @Override // com.bytedance.android.livesdk.message.model.BaseLiveMessage, X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean supportDisplayText() {
        if (getBaseMessage() != null && getBaseMessage().supportDisplayText()) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DailyRankMessage{content='");
        sb.append(this.content);
        sb.append('\'');
        sb.append(", afterContent='");
        sb.append(this.afterContent);
        sb.append('\'');
        sb.append(", userSideContent='");
        sb.append(this.userSideContent);
        sb.append('\'');
        sb.append(", afterDisplayText=");
        sb.append(this.afterDisplayText);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", messageType=");
        sb.append(this.messageType);
        sb.append(", extra=");
        sb.append(this.extra);
        sb.append(", traceId='");
        sb.append(this.traceId);
        sb.append('\'');
        sb.append(", rank=");
        sb.append(this.rank);
        sb.append(", contentForDy='");
        sb.append(this.contentForDy);
        sb.append('\'');
        sb.append(", contentType=");
        sb.append(this.contentType);
        sb.append(", cityCode='");
        sb.append(this.cityCode);
        sb.append('\'');
        sb.append(", style='");
        sb.append(this.style);
        sb.append('\'');
        sb.append(", rankStage=");
        sb.append(this.rankStage);
        sb.append(", rankInfos=");
        sb.append(this.rankInfos);
        sb.append(", beginTime=");
        sb.append(this.beginTime);
        sb.append(", deltaTime=");
        sb.append(this.deltaTime);
        sb.append(", entranceAppearingText=");
        sb.append(this.entranceAppearingText);
        sb.append(", displayTextV2=");
        sb.append(this.displayTextV2);
        sb.append(", afterDisplayTextV2=");
        sb.append(this.afterDisplayTextV2);
        sb.append(", durationV2=");
        sb.append(this.durationV2);
        sb.append(", isLocalInsertMsg=");
        sb.append(this.isLocalInsertMsg);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", timestamp=");
        sb.append(this.timestamp);
        sb.append(", localTimestamp=");
        sb.append(this.localTimestamp);
        sb.append(", baseMessage=");
        sb.append(getBaseMessage());
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setAfterContent(String str) {
        this.afterContent = str;
    }

    public void setAfterDisplayText(Text text) {
        this.afterDisplayText = text;
    }

    public void setCityCode(String str) {
        this.cityCode = str;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setContentType(long j) {
        this.contentType = j;
    }

    public void setDuration(int i) {
        this.duration = i;
    }

    public void setExtra(C0CXL c0cxl) {
        this.extra = c0cxl;
    }

    public void setMessageType(int i) {
        this.messageType = i;
    }

    public void setTraceId(String str) {
        this.traceId = str;
    }

    public void setUserSideContent(String str) {
        this.userSideContent = str;
    }
}
