package com.ss.android.ugc.aweme.im.sdk.chat.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.emoji.model.IMUrlModel;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* loaded from: classes29.dex */
public final class ExternalRefInfo implements Serializable, Parcelable {

    @SerializedName("mapping_awe_type")
    public int aweType;

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    public String commentContent;

    @SerializedName("comment_id")
    public String commentId;

    @SerializedName("comment_content_type")
    public Integer commentType;

    @SerializedName("content_type")
    public int contentType;

    @SerializedName("cover_height")
    public float coverHeight;

    @SerializedName("cover_url")
    public IMUrlModel coverUrl;

    @SerializedName("cover_width")
    public float coverWidth;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public Map<String, String> extra;

    @SerializedName("sec_uid")
    public String itemAuthorSecUid;

    @SerializedName("uid")
    public String itemAuthorUid;

    @SerializedName("item_id")
    public String itemId;

    @SerializedName("mate_apply_info")
    public MateApplyInfo mateApplyInfo;

    @SerializedName("ref_uid")
    public String refUid;

    @SerializedName("scene_type")
    public int sceneType;

    @SerializedName("content_title")
    public String title;
    public static final Companion Companion = new Companion();
    public static final Parcelable.Creator<ExternalRefInfo> CREATOR = new Parcelable.Creator<ExternalRefInfo>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.ExternalRefInfo$Companion$CREATOR$1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ExternalRefInfo[] newArray(int i) {
            return new ExternalRefInfo[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public ExternalRefInfo createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new ExternalRefInfo(parcel);
        }
    };

    public static final class Companion {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final int getAweType() {
        return this.aweType;
    }

    public final String getCommentContent() {
        return this.commentContent;
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final Integer getCommentType() {
        return this.commentType;
    }

    public final int getContentType() {
        return this.contentType;
    }

    public final float getCoverHeight() {
        return this.coverHeight;
    }

    public final IMUrlModel getCoverUrl() {
        return this.coverUrl;
    }

    public final float getCoverWidth() {
        return this.coverWidth;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final String getItemAuthorSecUid() {
        return this.itemAuthorSecUid;
    }

    public final String getItemAuthorUid() {
        return this.itemAuthorUid;
    }

    public final String getItemId() {
        return this.itemId;
    }

    public final MateApplyInfo getMateApplyInfo() {
        return this.mateApplyInfo;
    }

    public final String getRefUid() {
        return this.refUid;
    }

    public final int getSceneType() {
        return this.sceneType;
    }

    public final String getTitle() {
        return this.title;
    }

    public ExternalRefInfo() {
        this.contentType = 8000;
        this.extra = new HashMap();
    }

    public final String getAwemeId() {
        if (this.contentType == 8000) {
            return this.itemId;
        }
        return null;
    }

    public final boolean isAwemeType() {
        if (this.contentType == 8000) {
            return true;
        }
        return false;
    }

    public final boolean isMentionCommentContent() {
        if (this.sceneType == 12) {
            return true;
        }
        return false;
    }

    public final boolean isReplyInputContent() {
        if (this.sceneType == 6) {
            return true;
        }
        return false;
    }

    public final boolean isShareRefContent() {
        if (this.sceneType == 5) {
            return true;
        }
        return false;
    }

    public final boolean isNotes() {
        Integer intOrNull;
        String str = this.extra.get("cf_item_type");
        if (str != null) {
            intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str);
        } else {
            intOrNull = null;
        }
        return PlatformAbility.LIZIZ.getMoment().LJJJJLL(intOrNull);
    }

    public final void setAweType(int i) {
        this.aweType = i;
    }

    public final void setCommentContent(String str) {
        this.commentContent = str;
    }

    public final void setCommentId(String str) {
        this.commentId = str;
    }

    public final void setCommentType(Integer num) {
        this.commentType = num;
    }

    public final void setContentType(int i) {
        this.contentType = i;
    }

    public final void setCoverHeight(float f) {
        this.coverHeight = f;
    }

    public final void setCoverUrl(IMUrlModel iMUrlModel) {
        this.coverUrl = iMUrlModel;
    }

    public final void setCoverWidth(float f) {
        this.coverWidth = f;
    }

    public final void setItemAuthorSecUid(String str) {
        this.itemAuthorSecUid = str;
    }

    public final void setItemAuthorUid(String str) {
        this.itemAuthorUid = str;
    }

    public final void setItemId(String str) {
        this.itemId = str;
    }

    public final void setMateApplyInfo(MateApplyInfo mateApplyInfo) {
        this.mateApplyInfo = mateApplyInfo;
    }

    public final void setRefUid(String str) {
        this.refUid = str;
    }

    public final void setSceneType(int i) {
        this.sceneType = i;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setExtra(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.extra = map;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ExternalRefInfo(Parcel parcel) {
        Integer num;
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.contentType = parcel.readInt();
        this.aweType = parcel.readInt();
        this.itemId = parcel.readString();
        this.coverUrl = (IMUrlModel) parcel.readParcelable(IMUrlModel.class.getClassLoader());
        this.sceneType = parcel.readInt();
        this.coverWidth = parcel.readFloat();
        this.coverHeight = parcel.readFloat();
        this.itemAuthorUid = parcel.readString();
        this.itemAuthorSecUid = parcel.readString();
        this.refUid = parcel.readString();
        this.commentId = parcel.readString();
        this.commentContent = parcel.readString();
        Object value = parcel.readValue(Integer.TYPE.getClassLoader());
        if (value instanceof Integer) {
            num = (Integer) value;
        } else {
            num = null;
        }
        this.commentType = num;
        this.title = parcel.readString();
        this.mateApplyInfo = (MateApplyInfo) parcel.readParcelable(MateApplyInfo.class.getClassLoader());
        parcel.readMap(this.extra, ExternalRefInfo.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeInt(this.contentType);
        dest.writeInt(this.aweType);
        dest.writeString(this.itemId);
        dest.writeParcelable(this.coverUrl, i);
        dest.writeInt(this.sceneType);
        dest.writeFloat(this.coverWidth);
        dest.writeFloat(this.coverHeight);
        dest.writeString(this.itemAuthorUid);
        dest.writeString(this.itemAuthorSecUid);
        dest.writeString(this.refUid);
        dest.writeString(this.commentId);
        dest.writeString(this.commentContent);
        dest.writeValue(this.commentType);
        dest.writeString(this.title);
        dest.writeParcelable(this.mateApplyInfo, i);
        dest.writeMap(this.extra);
    }
}
