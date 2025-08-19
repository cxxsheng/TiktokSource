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
public class ShareChallengeContent extends BaseContent {

    @SerializedName("challenge_id")
    public String challengeId;

    @SerializedName("cover_url")
    public List<UrlModel> coverUrl;

    @SerializedName("is_commerce")
    public boolean isCommerce;

    @SerializedName("push_detail")
    public String pushDetail;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title;

    @SerializedName("user_count")
    public long userCount;

    public String getChallengeId() {
        return this.challengeId;
    }

    public List<UrlModel> getCoverUrl() {
        return this.coverUrl;
    }

    public String getPushDetail() {
        return this.pushDetail;
    }

    public String getTitle() {
        return this.title;
    }

    public long getUserCount() {
        return this.userCount;
    }

    public boolean isCommerce() {
        return this.isCommerce;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        return C0MPM.LIZ("challenge");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getSearchContent() {
        return getTitle();
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        if (IMShareMsgHintV2OptExp.LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113c12));
            sb.append(" ");
            sb.append(this.pushDetail);
            return StringBuilderCache.release(sb);
        }
        if (IMShareMsgHintV2OptExp.LIZJ()) {
            return C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113c12);
        }
        return C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f113c11, this.pushDetail);
    }

    public void setChallengeId(String str) {
        this.challengeId = str;
    }

    public void setCommerce(boolean z) {
        this.isCommerce = z;
    }

    public void setCoverUrl(List<UrlModel> list) {
        this.coverUrl = list;
    }

    public void setPushDetail(String str) {
        this.pushDetail = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setUserCount(int i) {
        this.userCount = i;
    }

    public static ShareChallengeContent fromSharePackage(SharePackage sharePackage) {
        String string = sharePackage.getExtras().getString("challenge_id");
        String string2 = sharePackage.getExtras().getString("challenge_name");
        Boolean boolValueOf = Boolean.valueOf(sharePackage.getExtras().getBoolean("is_commerce"));
        long j = sharePackage.getExtras().getLong("view_count");
        String string3 = sharePackage.getExtras().getString("cover_thumb");
        ShareChallengeContent shareChallengeContent = new ShareChallengeContent();
        shareChallengeContent.challengeId = string;
        shareChallengeContent.title = string2;
        shareChallengeContent.isCommerce = boolValueOf.booleanValue();
        shareChallengeContent.userCount = j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#");
        sb.append(shareChallengeContent.title);
        shareChallengeContent.pushDetail = StringBuilderCache.release(sb);
        if (!TextUtils.isEmpty(string3)) {
            shareChallengeContent.coverUrl = (List) JsonParseUtils.LIZJ(string3, List.class);
        }
        return shareChallengeContent;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String wrapMsgSearchContent(Message message, boolean z, boolean z2, String str, int i) {
        return getSearchContent();
    }
}
