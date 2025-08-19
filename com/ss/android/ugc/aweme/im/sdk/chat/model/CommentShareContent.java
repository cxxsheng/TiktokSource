package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0FEA;
import X.C0MPM;
import X.C1740710vI2;
import X.C1748690vUu;
import X.C1754270vdu;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.IMUrlModel;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareMsgHintV2OptExp;
import com.ss.android.ugc.aweme.im.sdk.setting.ContentParseSetting;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class CommentShareContent extends BaseContent implements Parcelable {
    public static final CREATOR CREATOR = new CREATOR();

    @SerializedName("itemId")
    public String awemeId;

    @SerializedName(UGCMonitor.EVENT_COMMENT)
    public String comment;

    @SerializedName("comment_content_type")
    public int commentContentType;

    @SerializedName("comment_id")
    public String commentId;

    @SerializedName("comment_secuid")
    public String commentSecUId;

    @SerializedName("comment_url")
    public IMUrlModel commentUrl;

    @SerializedName("comment_user_name")
    public String commentUserName;

    @SerializedName("cover_url")
    public IMUrlModel coverUrl;
    public transient boolean isCommentValid;

    @SerializedName("media_type")
    public int mediaType;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final String getComment() {
        return this.comment;
    }

    public final int getCommentContentType() {
        return this.commentContentType;
    }

    public final String getCommentId() {
        return this.commentId;
    }

    public final String getCommentSecUId() {
        return this.commentSecUId;
    }

    public final IMUrlModel getCommentUrl() {
        return this.commentUrl;
    }

    public final String getCommentUserName() {
        return this.commentUserName;
    }

    public final IMUrlModel getCoverUrl() {
        return this.coverUrl;
    }

    public final int getMediaType() {
        return this.mediaType;
    }

    public final boolean isCommentValid() {
        return this.isCommentValid;
    }

    public CommentShareContent() {
        this.isCommentValid = true;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public byte getParcelVersion() {
        return (byte) (((byte) ContentParseSetting.LIZJ().LIZLLL()) + ContentParseSetting.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("text");
        sharePackageLIZ.getExtras().putString("share_text", getCommentText(true));
        return sharePackageLIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getSearchContent() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.comment);
        sb.append(' ');
        sb.append(this.commentUserName);
        return StringBuilderCache.release(sb);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() throws Resources.NotFoundException {
        int i;
        if (IMShareMsgHintV2OptExp.LIZ()) {
            i = R.string.__res_0x7f1144c1;
        } else {
            i = R.string.__res_0x7f1144c0;
        }
        String string = C1740710vI2.LIZJ().getResources().getString(i);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (IMShareMsgHintV2OptExp.LIZIZ()) {
            if (C1748690vUu.LIZ(this.comment)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(string);
                sb.append(' ');
                sb.append(this.comment);
                return StringBuilderCache.release(sb);
            }
            return string;
        }
        if (IMShareMsgHintV2OptExp.LIZJ()) {
            return string;
        }
        String string2 = C1740710vI2.LIZJ().getResources().getString(i);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    public static final class CREATOR implements Parcelable.Creator<CommentShareContent> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CommentShareContent[] newArray(int i) {
            return new CommentShareContent[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public CommentShareContent createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CommentShareContent(parcel);
        }
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setComment(String str) {
        this.comment = str;
    }

    public final void setCommentContentType(int i) {
        this.commentContentType = i;
    }

    public final void setCommentId(String str) {
        this.commentId = str;
    }

    public final void setCommentSecUId(String str) {
        this.commentSecUId = str;
    }

    public final void setCommentUrl(IMUrlModel iMUrlModel) {
        this.commentUrl = iMUrlModel;
    }

    public final void setCommentUserName(String str) {
        this.commentUserName = str;
    }

    public final void setCommentValid(boolean z) {
        this.isCommentValid = z;
    }

    public final void setCoverUrl(IMUrlModel iMUrlModel) {
        this.coverUrl = iMUrlModel;
    }

    public final void setMediaType(int i) {
        this.mediaType = i;
    }

    public final boolean isCommentValid(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (C1754270vdu.LIZIZ().LJLL(message) && CommonExtKt.LJIL(message) && this.isCommentValid) {
            return true;
        }
        return false;
    }

    public final String getShareCommentStr(Message message) {
        if (message != null && (!C1754270vdu.LIZIZ().LJLL(message) || !CommonExtKt.LJIL(message) || !this.isCommentValid)) {
            return C0FEA.LIZ(R.string.__res_0x7f113d38);
        }
        return getCommentText(true);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentShareContent(Parcel parcel) {
        super(parcel);
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        this.isCommentValid = true;
        this.comment = parcel.readString();
        this.commentId = parcel.readString();
        this.commentSecUId = parcel.readString();
        this.commentUserName = parcel.readString();
        this.awemeId = parcel.readString();
        this.coverUrl = (IMUrlModel) parcel.readParcelable(IMUrlModel.class.getClassLoader());
        this.commentUrl = (IMUrlModel) parcel.readParcelable(IMUrlModel.class.getClassLoader());
        this.mediaType = parcel.readInt();
        this.commentContentType = parcel.readInt();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String getCommentText(boolean r5) {
        /*
            r4 = this;
            boolean r0 = r4.isCommentValid
            if (r0 == 0) goto L74
            java.lang.String r3 = ""
            if (r5 != 0) goto Lc
            com.ss.android.ugc.aweme.emoji.model.IMUrlModel r0 = r4.commentUrl
            if (r0 != 0) goto L72
        Lc:
            int r2 = r4.commentContentType
            com.im.platform.PlatformAbility r1 = com.im.platform.PlatformAbility.LIZIZ
            X.0MPW r0 = r1.getAwemeComment()
            r0.LIZIZ()
            r0 = 2
            if (r2 != r0) goto L3c
            r0 = 2131839812(0x7f114b44, float:1.9312886E38)
            java.lang.String r2 = X.C0FEA.LIZ(r0)
        L21:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r4.comment
            if (r0 == 0) goto L31
            int r0 = r0.length()
            if (r0 == 0) goto L31
            java.lang.String r3 = r4.comment
        L31:
            r1.append(r3)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r0
        L3c:
            X.0MPW r0 = r1.getAwemeComment()
            r0.LJJIIJZLJL()
            r0 = 3
            if (r2 != r0) goto L4e
            r0 = 2131836214(0x7f113d36, float:1.9305588E38)
            java.lang.String r2 = X.C0FEA.LIZ(r0)
            goto L21
        L4e:
            X.0MPW r0 = r1.getAwemeComment()
            r0.LJIJJLI()
            r0 = 4
            if (r2 != r0) goto L60
            r0 = 2131839819(0x7f114b4b, float:1.93129E38)
            java.lang.String r2 = X.C0FEA.LIZ(r0)
            goto L21
        L60:
            X.0MPW r0 = r1.getAwemeComment()
            r0.LJJIJ()
            r0 = 5
            if (r2 != r0) goto L72
            r0 = 2131836212(0x7f113d34, float:1.9305584E38)
            java.lang.String r2 = X.C0FEA.LIZ(r0)
            goto L21
        L72:
            r2 = r3
            goto L21
        L74:
            r0 = 2131836216(0x7f113d38, float:1.9305593E38)
            java.lang.String r0 = X.C0FEA.LIZ(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.model.CommentShareContent.getCommentText(boolean):java.lang.String");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint4RefMode(int i) throws Resources.NotFoundException {
        int i2;
        if (i != 0) {
            i2 = R.string.__res_0x7f1144c1;
        } else {
            i2 = R.string.__res_0x7f1144c0;
        }
        String string = C1740710vI2.LIZJ().getResources().getString(i2);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        if (i != 1) {
            if (i != 2) {
                String string2 = C1740710vI2.LIZJ().getResources().getString(i2);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                return string2;
            }
            return string;
        }
        if (C1748690vUu.LIZ(this.comment)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(string);
            sb.append(' ');
            sb.append(this.comment);
            return StringBuilderCache.release(sb);
        }
        return string;
    }

    public static final class Companion {
        public static final Companion INSTANCE = new Companion();

        @JvmStatic
        public static final CommentShareContent fromSharePackage(SharePackage sharePackage) {
            UrlModel urlModel;
            int i;
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            CommentShareContent commentShareContent = new CommentShareContent();
            Bundle extras = sharePackage.getExtras();
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            platformAbility.getAwemeComment().LJIJI();
            commentShareContent.setComment(extras.getString("comment_text"));
            Bundle extras2 = sharePackage.getExtras();
            platformAbility.getAwemeComment().LJIJ();
            commentShareContent.setCommentId(extras2.getString("comment_id"));
            Bundle extras3 = sharePackage.getExtras();
            platformAbility.getAwemeComment().LJIJJ();
            commentShareContent.setCommentSecUId(extras3.getString("comment_sec_id"));
            Bundle extras4 = sharePackage.getExtras();
            platformAbility.getAwemeComment().LJIILL();
            commentShareContent.setCommentUserName(extras4.getString("comment_user_name"));
            Bundle extras5 = sharePackage.getExtras();
            platformAbility.getAwemeComment().LIZJ();
            commentShareContent.setAwemeId(extras5.getString("aid"));
            Serializable serializable = sharePackage.getExtras().getSerializable("aweme_cover_list");
            UrlModel urlModel2 = null;
            if (serializable instanceof UrlModel) {
                urlModel = (UrlModel) serializable;
            } else {
                urlModel = null;
            }
            commentShareContent.setCoverUrl(new IMUrlModel(urlModel));
            Bundle extras6 = sharePackage.getExtras();
            platformAbility.getAwemeComment().LJJIIJ();
            Serializable serializable2 = extras6.getSerializable("comment_url");
            if (serializable2 instanceof UrlModel) {
                urlModel2 = (UrlModel) serializable2;
            }
            commentShareContent.setCommentUrl(new IMUrlModel(urlModel2));
            Bundle extras7 = sharePackage.getExtras();
            platformAbility.getAwemeComment().LJ();
            commentShareContent.setMediaType(extras7.getInt("media_type"));
            Bundle extras8 = sharePackage.getExtras();
            platformAbility.getAwemeComment().LJIIIZ();
            commentShareContent.setCommentContentType(extras8.getInt("comment_content_type"));
            if (platformAbility.getAweme().LLIIJLIL(commentShareContent.getAwemeId())) {
                i = 10501;
            } else {
                i = 10500;
            }
            commentShareContent.type = i;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("commentShare fromSharePackage awemeId = ");
            sb.append(commentShareContent.getAwemeId());
            sb.append(", ");
            sb.append(platformAbility.getAweme().getAwemeById(commentShareContent.getAwemeId()));
            sb.append(",  type = ");
            sb.append(commentShareContent.type);
            IMLog.i(StringBuilderCache.release(sb));
            return commentShareContent;
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel dest, int i) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        super.writeBaseToParcel(dest, i);
        dest.writeString(this.comment);
        dest.writeString(this.commentId);
        dest.writeString(this.commentSecUId);
        dest.writeString(this.commentUserName);
        dest.writeString(this.awemeId);
        dest.writeParcelable(this.coverUrl, i);
        dest.writeParcelable(this.commentUrl, i);
        dest.writeInt(this.mediaType);
        dest.writeInt(this.commentContentType);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgSearchContent(Message message, boolean z, boolean z2, String str, int i) {
        return getSearchContent();
    }
}
