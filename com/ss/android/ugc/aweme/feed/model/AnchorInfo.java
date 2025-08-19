package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.annotations.SerializedName;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.ugc.aweme.AnchorStyleInfo;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public class AnchorInfo implements Serializable, Parcelable {

    @SerializedName("anchor_message")
    public String anchorMessage;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public String content;

    @SerializedName("display_info")
    public AnchorDisplayInfo displayInfo;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String extra;

    @SerializedName("icon")
    public UrlModel icon;

    @SerializedName("id")
    public String id;

    @SerializedName("log_extra")
    public String logExtra;

    @SerializedName("mp_url")
    public String mpUrl;
    public boolean openGrouponAuto;

    @SerializedName("open_url")
    public String openUrl;
    public String openUrlForPersonPage;

    @SerializedName(Scene.SCENE_SERVICE)
    public String scene;

    @SerializedName("search_extra_info")
    public String searchExtraInfo;

    @SerializedName("style_info")
    public AnchorStyleInfo styleInfo;

    @SerializedName("sub_desc")
    public String subDesc;

    @SerializedName("sub_type")
    public int subType;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("title_tag")
    public String titleTag;

    @SerializedName("type")
    public Integer type;

    @SerializedName("web_url")
    public String webUrl;
    public static final Parcelable.Creator<AnchorInfo> CREATOR = new C445510HSg(AnchorInfo.class);
    public static final ProtoAdapter<AnchorInfo> ADAPTER = new ProtobufAwemeAnchorStructV2Adapter();

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.id);
        if (this.type == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.type.intValue());
        }
        parcel.writeString(this.title);
        parcel.writeString(this.extra);
        parcel.writeString(this.searchExtraInfo);
        parcel.writeParcelable(this.icon, i);
        parcel.writeString(this.openUrl);
        parcel.writeString(this.openUrlForPersonPage);
        parcel.writeString(this.mpUrl);
        parcel.writeString(this.subDesc);
        parcel.writeString(this.webUrl);
        parcel.writeString(this.logExtra);
        parcel.writeString(this.anchorMessage);
        parcel.writeString(this.titleTag);
        parcel.writeParcelable(this.displayInfo, i);
        parcel.writeString(this.content);
        parcel.writeByte(this.openGrouponAuto ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.styleInfo, i);
        parcel.writeInt(this.subType);
        parcel.writeString(this.scene);
    }

    public String getAnchorMessage() {
        return this.anchorMessage;
    }

    public String getContent() {
        return this.content;
    }

    public AnchorDisplayInfo getDisplayInfo() {
        return this.displayInfo;
    }

    public String getExtra() {
        return this.extra;
    }

    public UrlModel getIcon() {
        return this.icon;
    }

    public String getId() {
        return this.id;
    }

    public String getLogExtra() {
        return this.logExtra;
    }

    public String getMpUrl() {
        return this.mpUrl;
    }

    public boolean getOpenGrouponAuto() {
        return this.openGrouponAuto;
    }

    public String getOpenUrl() {
        return this.openUrl;
    }

    public String getOpenUrlForPersonPage() {
        return this.openUrlForPersonPage;
    }

    public String getSearchExtraInfo() {
        return this.searchExtraInfo;
    }

    public String getSubDesc() {
        return this.subDesc;
    }

    public String getTitle() {
        return this.title;
    }

    public String getTitleTag() {
        return this.titleTag;
    }

    public Integer getType() {
        return this.type;
    }

    public String getWebUrl() {
        return this.webUrl;
    }

    public AnchorInfo() {
        this.type = -1;
        this.openGrouponAuto = false;
    }

    public String safeGetExtendTemplateIdFromExtra() {
        try {
            if (TextUtils.isEmpty(this.extra)) {
                return "";
            }
            return Uri.parse(JSONObjectProtectorUtils.getString(new JSONObject(this.extra).optJSONObject("anchor"), "new_url")).getQueryParameter("extend_template_id");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.AnchorInfo", "safeGetExtendTemplateIdFromExtra", "java/lang/Exception", ProfileManager.VERSION);
            return "";
        }
    }

    public void setAnchorMessage(String str) {
        this.anchorMessage = str;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public void setDisplayInfo(AnchorDisplayInfo anchorDisplayInfo) {
        this.displayInfo = anchorDisplayInfo;
    }

    public void setExtra(String str) {
        this.extra = str;
    }

    public void setIcon(UrlModel urlModel) {
        this.icon = urlModel;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setLogExtra(String str) {
        this.logExtra = str;
    }

    public void setMpUrl(String str) {
        this.mpUrl = str;
    }

    public void setOpenGrouponAuto(boolean z) {
        this.openGrouponAuto = z;
    }

    public void setOpenUrl(String str) {
        this.openUrl = str;
    }

    public void setSearchExtraInfo(String str) {
        this.searchExtraInfo = str;
    }

    public void setSubDesc(String str) {
        this.subDesc = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTitleTag(String str) {
        this.titleTag = str;
    }

    public void setType(Integer num) {
        this.type = num;
    }

    public void setWebUrl(String str) {
        this.webUrl = str;
    }

    public AnchorInfo(Parcel parcel) {
        Integer numValueOf;
        this.type = -1;
        this.openGrouponAuto = false;
        this.id = parcel.readString();
        if (parcel.readByte() == 0) {
            numValueOf = null;
        } else {
            numValueOf = Integer.valueOf(parcel.readInt());
        }
        this.type = numValueOf;
        this.title = parcel.readString();
        this.extra = parcel.readString();
        this.searchExtraInfo = parcel.readString();
        this.icon = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.openUrl = parcel.readString();
        this.openUrlForPersonPage = parcel.readString();
        this.mpUrl = parcel.readString();
        this.subDesc = parcel.readString();
        this.webUrl = parcel.readString();
        this.logExtra = parcel.readString();
        this.anchorMessage = parcel.readString();
        this.titleTag = parcel.readString();
        this.displayInfo = (AnchorDisplayInfo) parcel.readParcelable(AnchorDisplayInfo.class.getClassLoader());
        this.content = parcel.readString();
        this.openGrouponAuto = parcel.readByte() != 0;
        this.styleInfo = (AnchorStyleInfo) parcel.readParcelable(AnchorStyleInfo.class.getClassLoader());
        this.subType = parcel.readInt();
        this.scene = parcel.readString();
    }
}
