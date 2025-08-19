package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C1733220v5x;
import android.os.Parcel;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.internal.utils.Exclude;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.sdk.setting.ContentParseSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import java.util.HashMap;

/* loaded from: classes29.dex */
public class BaseContent extends C1733220v5x implements Serializable {

    @SerializedName("ai_business_ext")
    public AIBusinessExt aiBusinessExt;

    @SerializedName("ai_ext")
    public String aiExt;

    @Exclude
    public long createdAt;

    @SerializedName("ext")
    public SystemContent extContent;

    @SerializedName("external_reference")
    public ExternalRefInfo externalRefInfo;

    @SerializedName("is_card")
    public boolean isCard;
    public transient HashMap<String, String> logParams;
    public String msgHint = "";

    @SerializedName("prev_id")
    public Long prevId;

    @SerializedName("root_id")
    public Long rootId;

    @SerializedName("send_source")
    public String sendSource;

    @SerializedName("aweType")
    public int type;

    public BaseContent copyWithoutRef() {
        return this;
    }

    public BaseContent fillContent(Message message) {
        return this;
    }

    public SharePackage generateSharePackage() {
        return null;
    }

    public void injectForwardExt(SharePackage sharePackage, Message message) {
    }

    public boolean isAutoMessageAweType() {
        return false;
    }

    public boolean isValid() {
        return true;
    }

    public Serializable transformForIntent() {
        return this;
    }

    public void tryInit() {
    }

    public AIBusinessExt getAiBusinessExt() {
        return this.aiBusinessExt;
    }

    public String getAiExt() {
        return this.aiExt;
    }

    public ExternalRefInfo getExternalRefInfo() {
        return this.externalRefInfo;
    }

    public int getType() {
        return this.type;
    }

    public BaseContent() {
    }

    public SystemContent getExtContent() {
        setSystem(this.extContent);
        return this.extContent;
    }

    public String getMsgHint() {
        tryInit();
        return this.msgHint;
    }

    public byte getParcelVersion() {
        return ContentParseSetting.LIZ();
    }

    public String getSearchContent() {
        return getMsgHint();
    }

    public boolean hasExternalRef() {
        if (this.externalRefInfo != null) {
            return true;
        }
        return false;
    }

    public final boolean isAutoMessage() {
        if (isAutoMessageAweType()) {
            if (ProfileManager.VERSION.equals(this.sendSource) || "1000".equals(this.sendSource)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public boolean isTransMsg() {
        Long l = this.prevId;
        if (l != null && l.longValue() != 0) {
            return true;
        }
        return false;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(getClass().getSimpleName());
        sb.append("{createdAt=");
        sb.append(this.createdAt);
        sb.append("type=");
        sb.append(this.type);
        sb.append(", prevId=");
        sb.append(this.prevId);
        sb.append(", rootId=");
        sb.append(this.rootId);
        sb.append(", isCard=");
        sb.append(this.isCard);
        sb.append(", extContent=");
        sb.append(this.extContent);
        sb.append(", msgHint='");
        sb.append(this.msgHint);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public void setAiBusinessExt(AIBusinessExt aIBusinessExt) {
        this.aiBusinessExt = aIBusinessExt;
    }

    public void setAiExt(String str) {
        this.aiExt = str;
    }

    public void setCreatedAt(long j) {
        this.createdAt = j;
    }

    public void setExternalRefInfo(ExternalRefInfo externalRefInfo) {
        this.externalRefInfo = externalRefInfo;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String getMsgHint4RefMode(int i) {
        tryInit();
        return getMsgHint();
    }

    public void setExtContent(SystemContent systemContent) {
        setSystem(systemContent);
        this.extContent = systemContent;
    }

    public void setSystem(SystemContent systemContent) {
        if (systemContent != null) {
            systemContent.setType(100);
        }
    }

    public static long safelyReturnLong(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return 0L;
            }
            return Long.parseLong(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.BaseContent", "saf1ret1lon", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
            return 0L;
        }
    }

    public void copyFrom(BaseContent baseContent) {
        this.type = baseContent.type;
        this.prevId = baseContent.prevId;
        this.rootId = baseContent.rootId;
        this.extContent = baseContent.extContent;
        this.sendSource = baseContent.sendSource;
        this.msgHint = baseContent.msgHint;
        this.isCard = baseContent.isCard;
        this.logParams = baseContent.logParams;
        this.aiExt = baseContent.aiExt;
        this.externalRefInfo = baseContent.externalRefInfo;
        this.aiBusinessExt = baseContent.aiBusinessExt;
    }

    public BaseContent getForwardContent(int i) {
        if (this.externalRefInfo != null) {
            BaseContent baseContentCopyWithoutRef = copyWithoutRef();
            if (baseContentCopyWithoutRef == this) {
                IMModuleTag iMModuleTag = IMModuleTag.FAST_REPLY;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("copyWithoutRef not impl, aweType=");
                sb.append(this.type);
                IMLog2.LIZJ(iMModuleTag, StringBuilderCache.release(sb));
            }
            return baseContentCopyWithoutRef;
        }
        return this;
    }

    public BaseContent(Parcel parcel) {
        boolean z;
        this.type = parcel.readInt();
        if (parcel.readByte() == 0) {
            this.prevId = null;
        } else {
            this.prevId = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.rootId = null;
        } else {
            this.rootId = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.isCard = z;
        this.extContent = (SystemContent) parcel.readParcelable(SystemContent.class.getClassLoader());
        this.sendSource = parcel.readString();
        this.aiExt = parcel.readString();
        this.externalRefInfo = (ExternalRefInfo) parcel.readParcelable(ExternalRefInfo.class.getClassLoader());
        this.aiBusinessExt = (AIBusinessExt) parcel.readParcelable(AIBusinessExt.class.getClassLoader());
    }

    public static void wrapForward(BaseContent baseContent, long j) {
        if (baseContent != null && j > 0) {
            baseContent.prevId = Long.valueOf(j);
            Long l = baseContent.rootId;
            if (l == null || l.longValue() <= 0) {
                baseContent.rootId = Long.valueOf(j);
            }
        }
    }

    public void writeBaseToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.type);
        if (this.prevId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.prevId.longValue());
        }
        if (this.rootId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.rootId.longValue());
        }
        parcel.writeByte(this.isCard ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.extContent, i);
        parcel.writeString(this.sendSource);
        parcel.writeString(this.aiExt);
        parcel.writeParcelable(this.externalRefInfo, i);
        parcel.writeParcelable(this.aiBusinessExt, i);
    }

    public String wrapMsgHint(boolean z, boolean z2, String str, int i, Message message) {
        return getMsgHint();
    }

    public String wrapMsgSearchContent(Message message, boolean z, boolean z2, String str, int i) {
        return wrapMsgHint(z, z2, str, i, message);
    }
}
