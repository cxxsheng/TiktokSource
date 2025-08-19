package com.ss.android.ugc.aweme.innerpush.api.model;

import android.text.TextUtils;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.push.PushBody;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* loaded from: classes44.dex */
public final class InnerPushMessage implements Serializable {

    @SerializedName("business_type")
    public String businessType;

    @SerializedName("group_id")
    public long groupId;

    @SerializedName("id")
    public long id;
    public String pitayaTraceId;
    public transient PushBody pushBody;
    public String pushType;
    public String sourceType;

    @SerializedName("inner_push")
    public InnerPushTemplateInfo templateInfo;
    public transient TraceLog traceLog;

    @SerializedName("template_tag")
    public String templateTag = "";

    @SerializedName("template_id")
    public Long templateId = 0L;

    @SerializedName("push_show_type")
    public int pushShowType = 1;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";

    @SerializedName("text")
    public String text = "";

    @SerializedName("open_url")
    public String openUrl = "";

    @SerializedName("image_url")
    public String imageUrl = "";

    @SerializedName("extra_str")
    public String extraStr = "";

    public final String getBusinessType() {
        return this.businessType;
    }

    public final String getExtraStr() {
        return this.extraStr;
    }

    public final long getGroupId() {
        return this.groupId;
    }

    public final long getId() {
        return this.id;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getOpenUrl() {
        return this.openUrl;
    }

    public final String getPitayaTraceId() {
        return this.pitayaTraceId;
    }

    public final PushBody getPushBody() {
        return this.pushBody;
    }

    public final int getPushShowType() {
        return this.pushShowType;
    }

    public final String getPushType() {
        return this.pushType;
    }

    public final String getSourceType() {
        return this.sourceType;
    }

    public final Long getTemplateId() {
        return this.templateId;
    }

    public final InnerPushTemplateInfo getTemplateInfo() {
        return this.templateInfo;
    }

    public final String getTemplateTag() {
        return this.templateTag;
    }

    public final String getText() {
        return this.text;
    }

    public final String getTitle() {
        return this.title;
    }

    public final TraceLog getTraceLog() {
        return this.traceLog;
    }

    public final String imcBusinessKey() {
        String groupTag;
        String typeTag;
        InnerPushTemplateInfo innerPushTemplateInfo = this.templateInfo;
        String groupTag2 = null;
        if (innerPushTemplateInfo != null) {
            groupTag = innerPushTemplateInfo.getGroupTag();
        } else {
            groupTag = null;
        }
        if (TextUtils.isEmpty(groupTag)) {
            return null;
        }
        InnerPushTemplateInfo innerPushTemplateInfo2 = this.templateInfo;
        if (innerPushTemplateInfo2 == null || (typeTag = innerPushTemplateInfo2.getTypeTag()) == null) {
            typeTag = "";
        }
        StringBuilder sb = StringBuilderCache.get();
        InnerPushTemplateInfo innerPushTemplateInfo3 = this.templateInfo;
        if (innerPushTemplateInfo3 != null) {
            groupTag2 = innerPushTemplateInfo3.getGroupTag();
        }
        sb.append(groupTag2);
        sb.append(':');
        sb.append(typeTag);
        return StringBuilderCache.release(sb);
    }

    public final String getSimplePushInfo() {
        String groupTag;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[ttag=");
        sb.append(this.templateTag);
        sb.append(", group=");
        InnerPushTemplateInfo innerPushTemplateInfo = this.templateInfo;
        String typeTag = null;
        if (innerPushTemplateInfo != null) {
            groupTag = innerPushTemplateInfo.getGroupTag();
        } else {
            groupTag = null;
        }
        sb.append(groupTag);
        sb.append(", type=");
        InnerPushTemplateInfo innerPushTemplateInfo2 = this.templateInfo;
        if (innerPushTemplateInfo2 != null) {
            typeTag = innerPushTemplateInfo2.getTypeTag();
        }
        sb.append(typeTag);
        sb.append(", tid=");
        sb.append(this.templateId);
        sb.append(", business=");
        sb.append(this.businessType);
        sb.append(", id=");
        sb.append(this.id);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public final Map<String, Object> getSimplePushInfoMap() {
        Long lValueOf;
        String groupTag;
        Pair[] pairArr = new Pair[7];
        TraceLog traceLog = this.traceLog;
        String typeTag = null;
        if (traceLog != null) {
            lValueOf = Long.valueOf(traceLog.LIZ);
        } else {
            lValueOf = null;
        }
        pairArr[0] = TuplesKt.to("opID", lValueOf);
        pairArr[1] = TuplesKt.to("ttag", this.templateTag);
        InnerPushTemplateInfo innerPushTemplateInfo = this.templateInfo;
        if (innerPushTemplateInfo != null) {
            groupTag = innerPushTemplateInfo.getGroupTag();
        } else {
            groupTag = null;
        }
        pairArr[2] = TuplesKt.to("group", groupTag);
        InnerPushTemplateInfo innerPushTemplateInfo2 = this.templateInfo;
        if (innerPushTemplateInfo2 != null) {
            typeTag = innerPushTemplateInfo2.getTypeTag();
        }
        pairArr[3] = TuplesKt.to("type", typeTag);
        pairArr[4] = TuplesKt.to("tid", this.templateId);
        pairArr[5] = TuplesKt.to("business", this.businessType);
        pairArr[6] = TuplesKt.to("id", Long.valueOf(this.id));
        return MapsKt__MapsKt.mapOf(pairArr);
    }

    public String toString() {
        return "InnerPushMessage(templateTag='" + this.templateTag + "', templateId='" + this.templateId + "', businessType='" + this.businessType + "', pushShowType='" + this.pushShowType + "', title=" + this.title + ", text=" + this.text + ", openUrl=" + this.openUrl + ", imageUrl=" + this.imageUrl + ", sourceType=" + this.sourceType + ", pushType=" + this.pushType + ", pitayaTraceId=" + this.pitayaTraceId + ", extraStr=" + this.extraStr + ')';
    }

    public final void setBusinessType(String str) {
        this.businessType = str;
    }

    public final void setExtraStr(String str) {
        this.extraStr = str;
    }

    public final void setGroupId(long j) {
        this.groupId = j;
    }

    public final void setId(long j) {
        this.id = j;
    }

    public final void setImageUrl(String str) {
        this.imageUrl = str;
    }

    public final void setOpenUrl(String str) {
        this.openUrl = str;
    }

    public final void setPitayaTraceId(String str) {
        this.pitayaTraceId = str;
    }

    public final void setPushBody(PushBody pushBody) {
        this.pushBody = pushBody;
    }

    public final void setPushShowType(int i) {
        this.pushShowType = i;
    }

    public final void setPushType(String str) {
        this.pushType = str;
    }

    public final void setSourceType(String str) {
        this.sourceType = str;
    }

    public final void setTemplateId(Long l) {
        this.templateId = l;
    }

    public final void setTemplateInfo(InnerPushTemplateInfo innerPushTemplateInfo) {
        this.templateInfo = innerPushTemplateInfo;
    }

    public final void setTemplateTag(String str) {
        this.templateTag = str;
    }

    public final void setText(String str) {
        this.text = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setTraceLog(TraceLog traceLog) {
        this.traceLog = traceLog;
    }
}
