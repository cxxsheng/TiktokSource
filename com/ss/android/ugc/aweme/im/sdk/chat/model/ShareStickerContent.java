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
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes6.dex */
public final class ShareStickerContent extends BaseContent {
    public static final Companion Companion = new Companion();

    @SerializedName("video_cover_urls")
    public List<UrlModel> awemeCoverList;

    @SerializedName("cover_url")
    public UrlModel cover;

    @SerializedName("is_image_template_sticker")
    public boolean isImageTemplate;

    @SerializedName("sticker_id")
    public String stickerId = "";

    @SerializedName("text")
    public String title = "";

    @SerializedName("user_count")
    public Long userCount = 0L;

    @JvmStatic
    public static final ShareStickerContent fromSharePackage(SharePackage sharePackage) {
        return Companion.fromSharePackage(sharePackage);
    }

    public final List<UrlModel> getAwemeCoverList() {
        return this.awemeCoverList;
    }

    public final UrlModel getCover() {
        return this.cover;
    }

    public final String getStickerId() {
        return this.stickerId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Long getUserCount() {
        return this.userCount;
    }

    public final boolean isImageTemplate() {
        return this.isImageTemplate;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("sticker");
        sharePackageLIZ.getExtras().putSerializable("video_cover", this.cover);
        return sharePackageLIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() throws Resources.NotFoundException {
        if (IMShareMsgHintV2OptExp.LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11132a));
            sb.append(' ');
            sb.append(this.title);
            return StringBuilderCache.release(sb);
        }
        if (IMShareMsgHintV2OptExp.LIZJ()) {
            String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11132a);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f111329, this.title);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    public final void setAwemeCoverList(List<UrlModel> list) {
        this.awemeCoverList = list;
    }

    public final void setCover(UrlModel urlModel) {
        this.cover = urlModel;
    }

    public final void setImageTemplate(boolean z) {
        this.isImageTemplate = z;
    }

    public final void setStickerId(String str) {
        this.stickerId = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUserCount(Long l) {
        this.userCount = l;
    }

    public static final class Companion {
        @JvmStatic
        public final ShareStickerContent fromSharePackage(SharePackage sharePackage) {
            UrlModel urlModel;
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            ShareStickerContent shareStickerContent = new ShareStickerContent();
            Bundle extras = sharePackage.getExtras();
            shareStickerContent.setStickerId(extras.getString("sticker_id"));
            shareStickerContent.setTitle(extras.getString("sticker_name"));
            shareStickerContent.setUserCount(Long.valueOf(extras.getInt("user_count")));
            Serializable serializable = extras.getSerializable("video_cover");
            List<UrlModel> list = null;
            if (serializable instanceof UrlModel) {
                urlModel = (UrlModel) serializable;
            } else {
                urlModel = null;
            }
            shareStickerContent.setCover(urlModel);
            shareStickerContent.setImageTemplate(extras.getBoolean("is_image_template_sticker"));
            String string = extras.getString("aweme_cover_list");
            if (string != null && string.length() != 0) {
                Object objLIZJ = JsonParseUtils.LIZJ(string, List.class);
                if (TypeIntrinsics.isMutableList(objLIZJ)) {
                    list = (List) objLIZJ;
                }
                shareStickerContent.setAwemeCoverList(list);
            }
            return shareStickerContent;
        }
    }
}
