package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MPM;
import X.C1740710vI2;
import android.text.TextUtils;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareMsgHintV2OptExp;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;

/* loaded from: classes6.dex */
public class ShareMusicContent extends BaseContent {

    @SerializedName("cover_url")
    public List<UrlModel> awemeCoverList;

    @SerializedName("music_cover")
    public UrlModel coverThumb;

    @SerializedName("music_id")
    public String musicId;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String musicName;

    @SerializedName("push_detail")
    public String pushDetail;

    @SerializedName("user_count")
    public int userCount;

    public List<UrlModel> getAwemeCoverList() {
        return this.awemeCoverList;
    }

    public UrlModel getCoverThumb() {
        return this.coverThumb;
    }

    public String getMusicId() {
        return this.musicId;
    }

    public String getMusicName() {
        return this.musicName;
    }

    public String getPushDetail() {
        return this.pushDetail;
    }

    public int getUserCount() {
        return this.userCount;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getSearchContent() {
        return getMusicName();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("music");
        sharePackageLIZ.getExtras().putSerializable("video_cover", getCoverThumb());
        return sharePackageLIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        if (IMShareMsgHintV2OptExp.LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114504));
            sb.append(" ");
            sb.append(getMusicName());
            return StringBuilderCache.release(sb);
        }
        if (IMShareMsgHintV2OptExp.LIZJ()) {
            return C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114504);
        }
        return C1740710vI2.LIZJ().getString(R.string.__res_0x7f114503, getMusicName());
    }

    public void setAwemeCoverList(List<UrlModel> list) {
        this.awemeCoverList = list;
    }

    public void setCoverThumb(UrlModel urlModel) {
        this.coverThumb = urlModel;
    }

    public void setMusicId(String str) {
        this.musicId = str;
    }

    public void setMusicName(String str) {
        this.musicName = str;
    }

    public void setPushDetail(String str) {
        this.pushDetail = str;
    }

    public void setUserCount(int i) {
        this.userCount = i;
    }

    public static ShareMusicContent fromSharePackage(SharePackage sharePackage) {
        String string = sharePackage.getExtras().getString("music_id");
        String string2 = sharePackage.getExtras().getString("music_name");
        int i = sharePackage.getExtras().getInt("user_count");
        UrlModel urlModel = (UrlModel) sharePackage.getExtras().getSerializable("video_cover");
        UrlModel urlModel2 = (UrlModel) sharePackage.getExtras().getSerializable("cover_thumb");
        String string3 = sharePackage.getExtras().getString("aweme_cover_list");
        ShareMusicContent shareMusicContent = new ShareMusicContent();
        shareMusicContent.musicId = string;
        shareMusicContent.musicName = string2;
        shareMusicContent.pushDetail = string2;
        shareMusicContent.userCount = i;
        if (urlModel != null) {
            shareMusicContent.coverThumb = urlModel;
        } else if (urlModel2 != null) {
            shareMusicContent.coverThumb = urlModel2;
        }
        if (!TextUtils.isEmpty(string3)) {
            shareMusicContent.awemeCoverList = (List) JsonParseUtils.LIZJ(string3, List.class);
        }
        return shareMusicContent;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint4RefMode(int i) {
        if (i == 1) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114504));
            sb.append(" ");
            sb.append(getMusicName());
            return StringBuilderCache.release(sb);
        }
        if (i == 2) {
            return C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f114504);
        }
        return C1740710vI2.LIZJ().getString(R.string.__res_0x7f114503, getMusicName());
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgSearchContent(Message message, boolean z, boolean z2, String str, int i) {
        return getSearchContent();
    }
}
