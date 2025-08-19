package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MPM;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ILiveContent;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes37.dex */
public final class RefLiveContent extends BaseContent implements ILiveContent {

    @SerializedName("room_cover")
    public final UrlModel roomCover;

    @SerializedName("room_id")
    public final String roomId;

    @SerializedName("room_owner_avatar")
    public final UrlModel roomOwnerAvatar;

    @SerializedName("room_owner_name")
    public final String roomOwnerName;

    @SerializedName("room_owner_sec_uid")
    public final String roomOwnerSecUid;

    @SerializedName("room_owner_uid")
    public final String roomOwnerUid;

    @SerializedName("text")
    public final String text;

    public final RefLiveContent copy(String str, String str2, UrlModel urlModel, UrlModel urlModel2, String str3, String str4, String str5) {
        return new RefLiveContent(str, str2, urlModel, urlModel2, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RefLiveContent)) {
            return false;
        }
        RefLiveContent refLiveContent = (RefLiveContent) obj;
        return Intrinsics.areEqual(this.text, refLiveContent.text) && Intrinsics.areEqual(this.roomId, refLiveContent.roomId) && Intrinsics.areEqual(this.roomCover, refLiveContent.roomCover) && Intrinsics.areEqual(this.roomOwnerAvatar, refLiveContent.roomOwnerAvatar) && Intrinsics.areEqual(this.roomOwnerUid, refLiveContent.roomOwnerUid) && Intrinsics.areEqual(this.roomOwnerSecUid, refLiveContent.roomOwnerSecUid) && Intrinsics.areEqual(this.roomOwnerName, refLiveContent.roomOwnerName);
    }

    public int hashCode() {
        String str = this.text;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.roomId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        UrlModel urlModel = this.roomCover;
        int iHashCode3 = (iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31;
        UrlModel urlModel2 = this.roomOwnerAvatar;
        int iHashCode4 = (iHashCode3 + (urlModel2 == null ? 0 : urlModel2.hashCode())) * 31;
        String str3 = this.roomOwnerUid;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.roomOwnerSecUid;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.roomOwnerName;
        return iHashCode6 + (str5 != null ? str5.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RefLiveContent(text=");
        sb.append(this.text);
        sb.append(", roomId=");
        sb.append(this.roomId);
        sb.append(", roomCover=");
        sb.append(this.roomCover);
        sb.append(", roomOwnerAvatar=");
        sb.append(this.roomOwnerAvatar);
        sb.append(", roomOwnerUid=");
        sb.append(this.roomOwnerUid);
        sb.append(", roomOwnerSecUid=");
        sb.append(this.roomOwnerSecUid);
        sb.append(", roomOwnerName=");
        sb.append(this.roomOwnerName);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final UrlModel getRoomCover() {
        return this.roomCover;
    }

    public final String getRoomId() {
        return this.roomId;
    }

    public final UrlModel getRoomOwnerAvatar() {
        return this.roomOwnerAvatar;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ILiveContent
    public String getRoomOwnerId() {
        return this.roomOwnerUid;
    }

    public final String getRoomOwnerName() {
        return this.roomOwnerName;
    }

    public final String getRoomOwnerSecUid() {
        return this.roomOwnerSecUid;
    }

    public final String getRoomOwnerUid() {
        return this.roomOwnerUid;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ILiveContent
    public String getRoomSecOwnerId() {
        return this.roomOwnerSecUid;
    }

    public final String getText() {
        return this.text;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        String str = this.text;
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ILiveContent
    public boolean isGroupLive() {
        return ILiveContent.DefaultImpls.isGroupLive(this);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ILiveContent
    public boolean isShowBottomCardFix() {
        return ILiveContent.DefaultImpls.isShowBottomCardFix(this);
    }

    public RefLiveContent() {
        this(null, null, null, null, null, null, null);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("text");
        sharePackageLIZ.getExtras().putString("share_text", this.text);
        return sharePackageLIZ;
    }

    public RefLiveContent(String str, String str2, UrlModel urlModel, UrlModel urlModel2, String str3, String str4, String str5) {
        this.text = str;
        this.roomId = str2;
        this.roomCover = urlModel;
        this.roomOwnerAvatar = urlModel2;
        this.roomOwnerUid = str3;
        this.roomOwnerSecUid = str4;
        this.roomOwnerName = str5;
    }
}
