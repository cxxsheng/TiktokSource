package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MPM;
import X.C1740710vI2;
import android.content.res.Resources;
import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareMsgHintV2OptExp;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.Arrays;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class SharePoiRankContent extends BaseContent {
    public static final Companion Companion = new Companion();

    @SerializedName("can_switch")
    public boolean canSwitch;

    @SerializedName("cover_url")
    public UrlModel cover;

    @SerializedName("rank_code")
    public String rankCode = "";

    @SerializedName("city_code")
    public String cityCode = "";

    @SerializedName(MiPushMessage.KEY_TITLE)
    public String title = "";

    @SerializedName("update_time")
    public String updateTime = "";

    @JvmStatic
    public static final SharePoiRankContent fromSharePackage(SharePackage sharePackage) {
        return Companion.fromSharePackage(sharePackage);
    }

    public final boolean getCanSwitch() {
        return this.canSwitch;
    }

    public final String getCityCode() {
        return this.cityCode;
    }

    public final UrlModel getCover() {
        return this.cover;
    }

    public final String getRankCode() {
        return this.rankCode;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getUpdateTime() {
        return this.updateTime;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("poi_rank");
        sharePackageLIZ.getExtras().putSerializable("video_cover", this.cover);
        return sharePackageLIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() throws Resources.NotFoundException {
        if (IMShareMsgHintV2OptExp.LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11465c));
            sb.append(' ');
            sb.append(this.title);
            return StringBuilderCache.release(sb);
        }
        if (IMShareMsgHintV2OptExp.LIZJ()) {
            String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11465c);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        String string2 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11465b);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        String str = String.format(string2, Arrays.copyOf(new Object[]{this.title}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void setCanSwitch(boolean z) {
        this.canSwitch = z;
    }

    public final void setCityCode(String str) {
        this.cityCode = str;
    }

    public final void setCover(UrlModel urlModel) {
        this.cover = urlModel;
    }

    public final void setRankCode(String str) {
        this.rankCode = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUpdateTime(String str) {
        this.updateTime = str;
    }

    public static final class Companion {
        @JvmStatic
        public final SharePoiRankContent fromSharePackage(SharePackage sharePackage) {
            UrlModel urlModel;
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            SharePoiRankContent sharePoiRankContent = new SharePoiRankContent();
            Bundle extras = sharePackage.getExtras();
            String string = extras.getString(MiPushMessage.KEY_TITLE);
            String str = "";
            if (string == null) {
                string = "";
            }
            sharePoiRankContent.setTitle(string);
            String string2 = extras.getString("rank_code");
            if (string2 == null) {
                string2 = "";
            }
            sharePoiRankContent.setRankCode(string2);
            String string3 = extras.getString("city_code");
            if (string3 == null) {
                string3 = "";
            }
            sharePoiRankContent.setCityCode(string3);
            Serializable serializable = extras.getSerializable("cover_url");
            if (serializable instanceof UrlModel) {
                urlModel = (UrlModel) serializable;
            } else {
                urlModel = null;
            }
            sharePoiRankContent.setCover(urlModel);
            sharePoiRankContent.setCanSwitch(extras.getBoolean("can_switch"));
            String string4 = extras.getString("update_time");
            if (string4 != null) {
                str = string4;
            }
            sharePoiRankContent.setUpdateTime(str);
            return sharePoiRankContent;
        }
    }
}
