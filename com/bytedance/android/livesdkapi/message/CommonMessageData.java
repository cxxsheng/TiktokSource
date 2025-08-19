package com.bytedance.android.livesdkapi.message;

import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.livesdkapi.message.lazy.ITextWrapper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes27.dex */
public class CommonMessageData extends FlexModelBase<ICommonMessageData> implements ICommonMessageData {

    @SerializedName("anchor_fold_duration")
    public long anchorFoldDuration;

    @SerializedName("anchor_fold_type")
    public long anchorFoldType;

    @SerializedName("anchor_fold_type_v2")
    public long anchorFoldTypeV2;

    @SerializedName("channel_id")
    public long channelId;

    @SerializedName("create_time")
    public long createTime;

    @SerializedName("describe")
    public String describe;

    @SerializedName("diff_sei2abs_second")
    public long diffSei2absSecond;

    @SerializedName("display_text")
    public ITextWrapper displayText;

    @SerializedName("fold_type")
    public long foldType;
    public transient Text internalDisplayText;

    @SerializedName("is_dispatch")
    public boolean isDispatch;

    @SerializedName("log_id")
    public String logId;

    @SerializedName("msg_id")
    public long messageId;

    @SerializedName("method")
    public String method;

    @SerializedName("monitor")
    public int monitor;

    @SerializedName("msg_process_filter_k")
    public String msgProcessFilterK;

    @SerializedName("msg_process_filter_v")
    public String msgProcessFilterV;

    @SerializedName("priority_score")
    public long priorityScore;

    @SerializedName("process_at_sei_time_ms")
    public long process_at_sei_time_ms;

    @SerializedName("random_dispatch_ms")
    public long randomDispatchMs;

    @SerializedName("room_id")
    public long roomId;

    @SerializedName("is_show_msg")
    public boolean showMsg;

    @SerializedName("user")
    public IBaseUser user;

    @Override // com.bytedance.android.live.base.model.message.ICommonMessageData
    public long getAnchorFoldDuration() {
        return this.anchorFoldDuration;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonMessageData
    public long getAnchorFoldType() {
        return this.anchorFoldType;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonMessageData
    public long getAnchorFoldTypeV2() {
        return this.anchorFoldTypeV2;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonMessageData
    public long getChannelId() {
        return this.channelId;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonMessageData
    public long getCreateTime() {
        return this.createTime;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonMessageData
    public String getDescribe() {
        return this.describe;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonMessageData
    public long getDiffSei2absSecond() {
        return this.diffSei2absSecond;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonMessageData
    public long getFoldType() {
        return this.foldType;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonMessageData
    public String getLogId() {
        return this.logId;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonMessageData
    public long getMessageId() {
        return this.messageId;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonMessageData
    public String getMethod() {
        return this.method;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonMessageData
    public int getMonitor() {
        return this.monitor;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonMessageData
    public String getMsgProcessFilterK() {
        return this.msgProcessFilterK;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonMessageData
    public String getMsgProcessFilterV() {
        return this.msgProcessFilterV;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonMessageData
    public long getPriorityScore() {
        return this.priorityScore;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonMessageData
    public long getRandomDispatchMs() {
        return this.randomDispatchMs;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonMessageData
    public long getRoomId() {
        return this.roomId;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonMessageData
    public IBaseUser getUser() {
        return this.user;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonMessageData
    public boolean isDispatch() {
        return this.isDispatch;
    }

    public CommonMessageData() {
        super(ICommonMessageData.class);
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonMessageData
    public boolean supportDisplayText() {
        if (this.displayText == null && this.internalDisplayText == null) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonMessageData
    public Text getDisplayText() {
        ITextWrapper iTextWrapper;
        IText text;
        if (this.internalDisplayText == null && (iTextWrapper = this.displayText) != null && (text = iTextWrapper.getText()) != null) {
            setDisplayText(text);
        }
        return this.internalDisplayText;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonMessageData{createTime=");
        sb.append(this.createTime);
        sb.append(", roomId=");
        sb.append(this.roomId);
        sb.append(", messageId=");
        sb.append(this.messageId);
        sb.append(", method='");
        sb.append(this.method);
        sb.append('\'');
        sb.append(", describe='");
        sb.append(this.describe);
        sb.append('\'');
        sb.append(", showMsg=");
        sb.append(this.showMsg);
        sb.append(", monitor=");
        sb.append(this.monitor);
        sb.append(", displayText=");
        sb.append(this.internalDisplayText);
        sb.append(", foldType=");
        sb.append(this.foldType);
        sb.append(", anchorFoldType=");
        sb.append(this.anchorFoldType);
        sb.append(", priorityScore=");
        sb.append(this.priorityScore);
        sb.append(", isDispatch=");
        sb.append(this.isDispatch);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonMessageData
    public void setChannelId(long j) {
        this.channelId = j;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonMessageData
    public void setCreateTime(long j) {
        this.createTime = j;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonMessageData
    public void setDescribe(String str) {
        this.describe = str;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonMessageData
    public void setMessageId(long j) {
        this.messageId = j;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonMessageData
    public void setMethod(String str) {
        this.method = str;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonMessageData
    public void setRoomId(long j) {
        this.roomId = j;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonMessageData
    public void setShowMsg(boolean z) {
        this.showMsg = z;
    }

    @Override // com.bytedance.android.live.base.model.message.ICommonMessageData
    public void setDisplayText(IText iText) {
        this.internalDisplayText = (Text) ModelUtilsKt.LIZ(Text.class, iText);
    }

    public static CommonMessageData fake(long j, boolean z) {
        CommonMessageData commonMessageData = new CommonMessageData();
        commonMessageData.createTime = System.currentTimeMillis();
        commonMessageData.roomId = j;
        commonMessageData.messageId = -1L;
        commonMessageData.showMsg = z;
        return commonMessageData;
    }
}
