package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MPM;
import X.C1740710vI2;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareMsgHintV2OptExp;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ShareTrendsContent extends BaseContent {
    public static final Companion Companion = new Companion();

    @SerializedName("aweme_id")
    public String awemeId;

    @SerializedName("trends_cover")
    public UrlModel coverThumb;

    @SerializedName("flash_mob_id")
    public String flashMobId;

    @SerializedName("flash_mob_title")
    public String flashMobTitle;

    @SerializedName("music_id")
    public String musicId;

    @SerializedName("original_material")
    public String originalMaterial;

    @SerializedName("trends_id")
    public String trendsId;

    @SerializedName("trends_name")
    public String trendsName;

    @SerializedName("ug_id")
    public String ugId;

    @SerializedName("user_count")
    public String userCount;

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final UrlModel getCoverThumb() {
        return this.coverThumb;
    }

    public final String getFlashMobId() {
        return this.flashMobId;
    }

    public final String getFlashMobTitle() {
        return this.flashMobTitle;
    }

    public final String getMusicId() {
        return this.musicId;
    }

    public final String getOriginalMaterial() {
        return this.originalMaterial;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getSearchContent() {
        return this.trendsName;
    }

    public final String getTrendsId() {
        return this.trendsId;
    }

    public final String getTrendsName() {
        return this.trendsName;
    }

    public final String getUgId() {
        return this.ugId;
    }

    public final String getUserCount() {
        return this.userCount;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        return C0MPM.LIZ("trends");
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() {
        if (IMShareMsgHintV2OptExp.LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1740710vI2.LIZJ().getString(R.string.__res_0x7f114c3f));
            sb.append(' ');
            sb.append(this.trendsName);
            return StringBuilderCache.release(sb);
        }
        if (IMShareMsgHintV2OptExp.LIZJ()) {
            String string = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114c3f);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String string2 = C1740710vI2.LIZJ().getString(R.string.__res_0x7f114c3e, this.trendsName);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return string2;
    }

    public final void setAwemeId(String str) {
        this.awemeId = str;
    }

    public final void setCoverThumb(UrlModel urlModel) {
        this.coverThumb = urlModel;
    }

    public final void setFlashMobId(String str) {
        this.flashMobId = str;
    }

    public final void setFlashMobTitle(String str) {
        this.flashMobTitle = str;
    }

    public final void setMusicId(String str) {
        this.musicId = str;
    }

    public final void setOriginalMaterial(String str) {
        this.originalMaterial = str;
    }

    public final void setTrendsId(String str) {
        this.trendsId = str;
    }

    public final void setTrendsName(String str) {
        this.trendsName = str;
    }

    public final void setUgId(String str) {
        this.ugId = str;
    }

    public final void setUserCount(String str) {
        this.userCount = str;
    }

    public static final class Companion {
        public final ShareTrendsContent fromSharePackage(SharePackage sharePackage) {
            UrlModel urlModel;
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            String string = sharePackage.getExtras().getString("music_id");
            String string2 = sharePackage.getExtras().getString("ug_id");
            String string3 = sharePackage.getExtras().getString("trends_title");
            String string4 = sharePackage.getExtras().getString("flash_mob_id");
            String string5 = sharePackage.getExtras().getString("trends_id");
            String string6 = sharePackage.getExtras().getString("user_count");
            Serializable serializable = sharePackage.getExtras().getSerializable("cover_thumb");
            if (serializable instanceof UrlModel) {
                urlModel = (UrlModel) serializable;
            } else {
                urlModel = null;
            }
            String string7 = sharePackage.getExtras().getString("origianl_material");
            String string8 = sharePackage.getExtras().getString("flash_mob_title");
            String string9 = sharePackage.getExtras().getString("aweme_id");
            ShareTrendsContent shareTrendsContent = new ShareTrendsContent();
            shareTrendsContent.setMusicId(string);
            shareTrendsContent.setTrendsId(string5);
            shareTrendsContent.setUgId(string2);
            shareTrendsContent.setFlashMobId(string4);
            shareTrendsContent.setUserCount(string6);
            shareTrendsContent.setTrendsName(string3);
            shareTrendsContent.setCoverThumb(urlModel);
            shareTrendsContent.setOriginalMaterial(string7);
            shareTrendsContent.setFlashMobTitle(string8);
            shareTrendsContent.setAwemeId(string9);
            return shareTrendsContent;
        }
    }
}
