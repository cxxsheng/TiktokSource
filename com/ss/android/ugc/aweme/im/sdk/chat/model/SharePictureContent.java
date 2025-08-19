package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C1740710vI2;
import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareMsgHintV2OptExp;
import com.ss.android.ugc.aweme.im.sdk.setting.ContentParseSetting;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;

/* loaded from: classes29.dex */
public class SharePictureContent extends ShareAwemeContent {
    public static final Parcelable.Creator<SharePictureContent> CREATOR = new Parcelable.Creator<SharePictureContent>() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.model.SharePictureContent.1
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SharePictureContent[] newArray(int i) {
            return new SharePictureContent[i];
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public SharePictureContent createFromParcel(Parcel parcel) {
            return new SharePictureContent(parcel);
        }
    };
    public static String pictureMsgHint = "";

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent, android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent
    public int getAwemeType() {
        this.awemeType = 2;
        return 2;
    }

    public SharePictureContent() {
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        super.getMsgHint();
        return pictureMsgHint;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public byte getParcelVersion() {
        return (byte) (((byte) ContentParseSetting.LIZJ().LJIIL()) + ContentParseSetting.LIZIZ() + ContentParseSetting.LIZ());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent, com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public void tryInit() {
        Context contextLIZJ;
        if (TextUtils.isEmpty(pictureMsgHint) && (contextLIZJ = C1740710vI2.LIZJ()) != null) {
            if (IMShareMsgHintV2OptExp.LIZIZ()) {
                String str = this.title;
                if (str != null && !str.isEmpty()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(contextLIZJ.getString(R.string.__res_0x7f114979));
                    sb.append(" ");
                    sb.append(this.title);
                    pictureMsgHint = StringBuilderCache.release(sb);
                    return;
                }
                pictureMsgHint = contextLIZJ.getString(R.string.__res_0x7f114979);
                return;
            }
            if (IMShareMsgHintV2OptExp.LIZJ()) {
                pictureMsgHint = contextLIZJ.getString(R.string.__res_0x7f114979);
            } else {
                pictureMsgHint = contextLIZJ.getString(R.string.__res_0x7f114978);
            }
        }
    }

    public SharePictureContent(Parcel parcel) {
        super(parcel);
    }

    public static SharePictureContent fromSharePackage(SharePackage sharePackage) {
        SharePictureContent sharePictureContent = new SharePictureContent();
        sharePictureContent.setUser(sharePackage.getExtras().getString("uid_for_share"));
        sharePictureContent.setItemId(sharePackage.getExtras().getString("item_id_string"));
        sharePictureContent.setCoverUrl((UrlModel) sharePackage.getExtras().getSerializable("video_cover"));
        sharePictureContent.setContentThumb((UrlModel) sharePackage.getExtras().getSerializable("thumb_for_share"));
        sharePictureContent.setContentName(sharePackage.getExtras().getString("author_name"));
        sharePictureContent.setWidth(sharePackage.getExtras().getInt("aweme_width"));
        sharePictureContent.setHeight(sharePackage.getExtras().getInt("aweme_height"));
        sharePictureContent.setNeedSkipStrange(sharePackage.getExtras().getInt("key_message_source", 0));
        sharePictureContent.setAwemeType(2);
        sharePictureContent.setType(800);
        sharePictureContent.setTitle(sharePackage.getTitle());
        sharePictureContent.setProfileUid(sharePackage.getExtras().getString("profile_uid"));
        sharePictureContent.setProfileSecUid(sharePackage.getExtras().getString("profile_sec_uid"));
        sharePictureContent.setShareId(sharePackage.getExtras().getString("share_id"));
        return sharePictureContent;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
    }
}
