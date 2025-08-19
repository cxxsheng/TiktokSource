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
public final class ShareTemplateContent extends BaseContent {
    public static final Companion Companion = new Companion();

    @SerializedName("video_cover_urls")
    public List<UrlModel> awemeCoverList;

    @SerializedName("cover_url")
    public UrlModel cover;

    @SerializedName("template_id")
    public String templateId = "";

    @SerializedName("text")
    public String title = "";

    @SerializedName("user_count")
    public Long userCount = 0L;

    @SerializedName("mv_loki_id")
    public String mvLokiId = "";

    @SerializedName("mv_type")
    public Integer mvType = 0;

    @JvmStatic
    public static final ShareTemplateContent fromSharePackage(SharePackage sharePackage) {
        return Companion.fromSharePackage(sharePackage);
    }

    public final List<UrlModel> getAwemeCoverList() {
        return this.awemeCoverList;
    }

    public final UrlModel getCover() {
        return this.cover;
    }

    public final String getMvLokiId() {
        return this.mvLokiId;
    }

    public final Integer getMvType() {
        return this.mvType;
    }

    public final String getTemplateId() {
        return this.templateId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Long getUserCount() {
        return this.userCount;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("template");
        sharePackageLIZ.getExtras().putSerializable("video_cover", this.cover);
        return sharePackageLIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() throws Resources.NotFoundException {
        if (IMShareMsgHintV2OptExp.LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11132c));
            sb.append(' ');
            sb.append(this.title);
            return StringBuilderCache.release(sb);
        }
        if (IMShareMsgHintV2OptExp.LIZJ()) {
            String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11132c);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11132b, this.title);
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    public final void setAwemeCoverList(List<UrlModel> list) {
        this.awemeCoverList = list;
    }

    public final void setCover(UrlModel urlModel) {
        this.cover = urlModel;
    }

    public final void setMvLokiId(String str) {
        this.mvLokiId = str;
    }

    public final void setMvType(Integer num) {
        this.mvType = num;
    }

    public final void setTemplateId(String str) {
        this.templateId = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setUserCount(Long l) {
        this.userCount = l;
    }

    public static final class Companion {
        @JvmStatic
        public final ShareTemplateContent fromSharePackage(SharePackage sharePackage) {
            UrlModel urlModel;
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            ShareTemplateContent shareTemplateContent = new ShareTemplateContent();
            Bundle extras = sharePackage.getExtras();
            shareTemplateContent.type = 18300;
            shareTemplateContent.setTemplateId(extras.getString("template_id"));
            shareTemplateContent.setMvLokiId(extras.getString("mv_loki_id"));
            shareTemplateContent.setTitle(extras.getString("template_title"));
            shareTemplateContent.setMvType(Integer.valueOf(extras.getInt("mv_type")));
            shareTemplateContent.setUserCount(Long.valueOf(extras.getInt("user_count")));
            Serializable serializable = extras.getSerializable("video_cover");
            List<UrlModel> list = null;
            if (serializable instanceof UrlModel) {
                urlModel = (UrlModel) serializable;
            } else {
                urlModel = null;
            }
            shareTemplateContent.setCover(urlModel);
            String string = extras.getString("aweme_cover_list");
            if (string != null && string.length() != 0) {
                Object objLIZJ = JsonParseUtils.LIZJ(string, List.class);
                if (TypeIntrinsics.isMutableList(objLIZJ)) {
                    list = (List) objLIZJ;
                }
                shareTemplateContent.setAwemeCoverList(list);
            }
            return shareTemplateContent;
        }
    }
}
