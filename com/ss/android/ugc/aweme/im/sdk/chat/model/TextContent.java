package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MPM;
import X.C1712290uYC;
import X.C1740710vI2;
import X.C576750Mcw;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.sdk.DefaultFlavorService;
import com.ss.android.ugc.aweme.im.sdk.setting.ContentParseSetting;
import com.ss.android.ugc.aweme.im.sdk.utils.TimeUtils;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes29.dex */
public class TextContent extends BaseContent implements Parcelable, Cloneable {
    public static final Parcelable.Creator<TextContent> CREATOR = new Parcelable.Creator<TextContent>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TextContent[] newArray(int i) {
            return new TextContent[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public TextContent createFromParcel(Parcel parcel) {
            return new TextContent(parcel);
        }
    };

    @SerializedName("suggestions")
    public List<String> aiGuidanceWords;

    @SerializedName("answer_finish")
    public Boolean answerFinished;

    @SerializedName("card_append_info")
    public TextAppendInfo appendInfo;

    @SerializedName("button_text")
    public String buttonText;

    @SerializedName("card_hint")
    public String cardHint;

    @SerializedName("content_max_lines")
    public Integer contentMaxLen;

    @SerializedName("type")
    public int heartType;

    @SerializedName("instruction_type")
    public int instructionType;
    public transient boolean isDefault;
    public transient boolean isOnceView;
    public transient boolean isShareText;

    @SerializedName("item_type_local")
    public int itemType;

    @SerializedName("android_filter_min_version")
    public String minVersion;
    public transient ReferenceInfo referenceInfo;

    @SerializedName("related_share_video")
    public RelatedShareVideoContent relatedShareVideo;

    @SerializedName("richTextInfos")
    public ArrayList<RichTextInfo> richTextInfos;

    @SerializedName(Scene.SCENE_SERVICE)
    public String scene;

    @SerializedName("share_id")
    public String shareId;

    @SerializedName("stream_id")
    public String streamId;

    @SerializedName("stream_status")
    public Integer streamStatus;

    @SerializedName("text")
    public String text;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public List<String> getAiGuidanceWords() {
        return this.aiGuidanceWords;
    }

    public TextAppendInfo getAppendInfo() {
        return this.appendInfo;
    }

    public String getButtonText() {
        return this.buttonText;
    }

    public String getCardHint() {
        return this.cardHint;
    }

    public Integer getContentMaxLines() {
        return this.contentMaxLen;
    }

    public int getHeartType() {
        return this.heartType;
    }

    public int getInstructionType() {
        return this.instructionType;
    }

    public boolean getIsOnceView() {
        return this.isOnceView;
    }

    public int getItemType() {
        return this.itemType;
    }

    public ReferenceInfo getReferenceInfo() {
        return this.referenceInfo;
    }

    public RelatedShareVideoContent getRelatedShareVideo() {
        return this.relatedShareVideo;
    }

    public ArrayList<RichTextInfo> getRichTextInfos() {
        return this.richTextInfos;
    }

    public String getScene() {
        return this.scene;
    }

    public String getShareId() {
        return this.shareId;
    }

    public String getStreamId() {
        return this.streamId;
    }

    public Integer getStreamStatus() {
        return this.streamStatus;
    }

    public Boolean isAnswerFinished() {
        return this.answerFinished;
    }

    public boolean isDefault() {
        return this.isDefault;
    }

    public TextContent() {
        this.itemType = -1;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public TextContent copyWithoutRef() {
        return obtain(this);
    }

    public Long getMinVersion() {
        return Long.valueOf(BaseContent.safelyReturnLong(this.minVersion));
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public byte getParcelVersion() {
        return (byte) (((byte) ContentParseSetting.LIZJ().LJIILLIIL()) + ContentParseSetting.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public boolean isValid() {
        return !TextUtils.isEmpty(this.text);
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public TextContent m908clone() {
        try {
            return (TextContent) super.clone();
        } catch (CloneNotSupportedException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.mo.TextContent", "clo1", "java/lang/CloneNotSupportedException", ProfileManager.VERSION);
            return null;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("text");
        sharePackageLIZ.getExtras().putString("share_text", getText());
        return sharePackageLIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        int i = this.heartType;
        if (i != 1 && i != 2) {
            return getText();
        }
        return C1740710vI2.LIZJ().getString(R.string.__res_0x7f114d4f);
    }

    public String getText() {
        int i = this.heartType;
        if (i != 1 && i != 2) {
            return this.text;
        }
        return C1740710vI2.LIZJ().getString(R.string.__res_0x7f114d4f);
    }

    public void setAiGuidanceWords(List<String> list) {
        this.aiGuidanceWords = list;
    }

    public void setButtonText(String str) {
        this.buttonText = str;
    }

    public void setDefault(boolean z) {
        this.isDefault = z;
    }

    public void setHeartType(int i) {
        this.heartType = i;
    }

    public void setInstructionType(int i) {
        this.instructionType = i;
    }

    public void setIsOnceView(boolean z) {
        this.isOnceView = z;
    }

    public void setItemType(int i) {
        this.itemType = i;
    }

    public void setReferenceInfo(ReferenceInfo referenceInfo) {
        this.referenceInfo = referenceInfo;
    }

    public void setRelatedShareVideo(RelatedShareVideoContent relatedShareVideoContent) {
        this.relatedShareVideo = relatedShareVideoContent;
    }

    public void setRichTextInfos(ArrayList<RichTextInfo> arrayList) {
        this.richTextInfos = arrayList;
    }

    public void setScene(String str) {
        this.scene = str;
    }

    public void setShareId(String str) {
        this.shareId = str;
    }

    public void setStreamId(String str) {
        this.streamId = str;
    }

    public void setText(String str) {
        this.text = str;
    }

    public void setAnswerFinished(boolean z) {
        this.answerFinished = Boolean.valueOf(z);
    }

    public void setStreamStatus(int i) {
        this.streamStatus = Integer.valueOf(i);
    }

    public static TextContent obtain(String str) {
        return obtain(str, 700, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public BaseContent fillContent(Message message) {
        if (message != null && message.getMsgType() != 7 && C576750Mcw.LIZJ(message)) {
            return C576750Mcw.LIZ(message);
        }
        super.fillContent(message);
        return this;
    }

    public static TextContent obtain(TextContent textContent) {
        TextContent textContent2 = new TextContent();
        textContent2.setText(textContent.getText());
        textContent2.setRichTextInfos(textContent.getRichTextInfos());
        textContent2.setType(700);
        textContent2.prevId = textContent.prevId;
        textContent2.rootId = textContent.rootId;
        textContent2.isOnceView = textContent.isOnceView;
        textContent2.referenceInfo = textContent.referenceInfo;
        return textContent2;
    }

    public TextContent(Parcel parcel) {
        super(parcel);
        this.itemType = -1;
        this.text = parcel.readString();
        if (parcel.readInt() == 1) {
            if (this.richTextInfos == null) {
                this.richTextInfos = new ArrayList<>();
            }
            parcel.readTypedList(this.richTextInfos, RichTextInfo.CREATOR);
        }
        this.heartType = parcel.readInt();
        this.itemType = parcel.readInt();
        this.scene = parcel.readString();
        if (this.aiGuidanceWords == null) {
            this.aiGuidanceWords = new ArrayList();
        }
        parcel.readStringList(this.aiGuidanceWords);
        this.relatedShareVideo = (RelatedShareVideoContent) parcel.readParcelable(RelatedShareVideoContent.class.getClassLoader());
        this.streamId = parcel.readString();
        this.streamStatus = Integer.valueOf(parcel.readInt());
        this.answerFinished = Boolean.valueOf(parcel.readInt() != 0);
        this.instructionType = parcel.readInt();
        this.buttonText = parcel.readString();
        this.minVersion = parcel.readString();
    }

    public static TextContent obtain(String str, int i) {
        return obtain(str, i, null);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        int iIntValue;
        super.writeBaseToParcel(parcel, i);
        parcel.writeString(this.text);
        int i2 = 1;
        if (this.richTextInfos == null) {
            parcel.writeInt(0);
        } else {
            parcel.writeInt(1);
            parcel.writeTypedList(this.richTextInfos);
        }
        parcel.writeInt(this.heartType);
        parcel.writeInt(this.itemType);
        parcel.writeString(this.scene);
        parcel.writeStringList(this.aiGuidanceWords);
        parcel.writeParcelable(this.relatedShareVideo, i);
        parcel.writeString(this.streamId);
        Integer num = this.streamStatus;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        parcel.writeInt(iIntValue);
        Boolean bool = this.answerFinished;
        if (bool == null || !bool.booleanValue()) {
            i2 = 0;
        }
        parcel.writeInt(i2);
        parcel.writeInt(this.instructionType);
        parcel.writeString(this.buttonText);
        parcel.writeString(this.minVersion);
    }

    public static TextContent obtain(String str, int i, ArrayList<RichTextInfo> arrayList) {
        TextContent textContent = new TextContent();
        textContent.setText(str);
        textContent.setType(i);
        textContent.setRichTextInfos(arrayList);
        return textContent;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgHint(boolean z, boolean z2, String str, int i, Message message) {
        Integer num;
        Context contextLIZJ = C1740710vI2.LIZJ();
        if (!this.isOnceView && getType() != 10400 && getType() != 10401) {
            if (C1712290uYC.LIZ(this, Long.valueOf(this.createdAt)) && z) {
                String string = contextLIZJ.getString(R.string.__res_0x7f114483);
                this.msgHint = string;
                return string;
            }
            if (this.type == 714 && (num = this.streamStatus) != null && num.intValue() == 1 && message != null && message.getCreatedAt() + 60000 > TimeUtils.getServerTimeMillis()) {
                String string2 = contextLIZJ.getString(R.string.__res_0x7f113b1a);
                this.msgHint = string2;
                return string2;
            }
            if (getType() == 702) {
                if (z) {
                    this.msgHint = contextLIZJ.getString(R.string.__res_0x7f1112d7);
                } else {
                    this.msgHint = contextLIZJ.getString(R.string.__res_0x7f1112dd);
                }
                return this.msgHint;
            }
            if (799 == getType()) {
                return DefaultFlavorService.LIZIZ().LJIJI();
            }
            return super.wrapMsgHint(z, z2, str, i, message);
        }
        String string3 = contextLIZJ.getString(R.string.__res_0x7f1145ad);
        this.msgHint = string3;
        return string3;
    }
}
