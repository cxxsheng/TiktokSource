package com.ss.android.ugc.aweme.im.sdk.chat.model;

import X.C0MPM;
import X.C1740710vI2;
import android.content.res.Resources;
import android.os.Bundle;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMShareMsgHintV2OptExp;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes6.dex */
public final class SharePlayletContent extends ShareBaseMixContent {
    public static final Companion Companion = new Companion();

    @SerializedName("series_id")
    public String seriesId = "";

    @JvmStatic
    public static final SharePlayletContent fromSharePackage(SharePackage sharePackage) {
        return Companion.fromSharePackage(sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShareBaseMixContent
    public int getDisplayIcon() {
        return R.drawable.im_ic_playlet_icon;
    }

    public final String getSeriesId() {
        return this.seriesId;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public SharePackage generateSharePackage() {
        SharePackage sharePackageLIZ = C0MPM.LIZ("playlet");
        sharePackageLIZ.getExtras().putSerializable("video_cover", getCover());
        return sharePackageLIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShareBaseMixContent
    public String getSimpleTagText() throws Resources.NotFoundException {
        String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f1167c6);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent
    public String getMsgHint() throws Resources.NotFoundException {
        if (IMShareMsgHintV2OptExp.LIZIZ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f111328));
            sb.append(' ');
            sb.append(getTitle());
            return StringBuilderCache.release(sb);
        }
        if (IMShareMsgHintV2OptExp.LIZJ()) {
            String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f111328);
            Intrinsics.checkNotNull(string);
            return string;
        }
        String string2 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f111326, getTitle());
        Intrinsics.checkNotNull(string2);
        return string2;
    }

    public final void setSeriesId(String str) {
        this.seriesId = str;
    }

    public static final class Companion {
        @JvmStatic
        public final SharePlayletContent fromSharePackage(SharePackage sharePackage) {
            UrlModel urlModel;
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            SharePlayletContent sharePlayletContent = new SharePlayletContent();
            Bundle extras = sharePackage.getExtras();
            sharePlayletContent.setSeriesId(extras.getString("series_id"));
            sharePlayletContent.setAuthorId(extras.getString("user_id"));
            sharePlayletContent.setTitle(extras.getString("series_name"));
            sharePlayletContent.setViewCount(Long.valueOf(extras.getLong("view_count")));
            Serializable serializable = extras.getSerializable("video_cover");
            List<UrlModel> list = null;
            if (serializable instanceof UrlModel) {
                urlModel = (UrlModel) serializable;
            } else {
                urlModel = null;
            }
            sharePlayletContent.setCover(urlModel);
            String string = extras.getString("aweme_cover_list");
            if (string != null && string.length() != 0) {
                Object objLIZJ = JsonParseUtils.LIZJ(string, List.class);
                if (TypeIntrinsics.isMutableList(objLIZJ)) {
                    list = (List) objLIZJ;
                }
                sharePlayletContent.setAwemeCoverList(list);
            }
            ArrayList<String> stringArrayList = extras.getStringArrayList("aweme_id_list");
            if (stringArrayList != null && !stringArrayList.isEmpty()) {
                sharePlayletContent.setAwemeIdList(stringArrayList);
            }
            return sharePlayletContent;
        }
    }

    @Override // com.ss.android.ugc.aweme.im.sdk.chat.model.ShareBaseMixContent
    public String getMsgHint(Message msg) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (IMShareMsgHintV2OptExp.LIZ()) {
            if (ShareBaseMixContent.Companion.isMixInfoInValidate(msg)) {
                String string = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f111328);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            if (IMShareMsgHintV2OptExp.LIZIZ()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f111328));
                sb.append(' ');
                sb.append(getTitle());
                return StringBuilderCache.release(sb);
            }
            if (IMShareMsgHintV2OptExp.LIZJ()) {
                String string2 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f111328);
                Intrinsics.checkNotNull(string2);
                return string2;
            }
            String string3 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f111326, getTitle());
            Intrinsics.checkNotNull(string3);
            return string3;
        }
        if (ShareBaseMixContent.Companion.isMixInfoInValidate(msg)) {
            String string4 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f111327);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            return string4;
        }
        String string5 = C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f111326, getTitle());
        Intrinsics.checkNotNullExpressionValue(string5, "getString(...)");
        return string5;
    }
}
