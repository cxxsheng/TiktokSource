package com.ss.android.ugc.aweme.share.improve.pkg;

import X.C1087670eIk;
import X.C1091770ePM;
import X.C1094360eTX;
import X.InterfaceC1084240eDD;
import android.app.Activity;
import android.os.Bundle;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.refactor.douyin.share.LinkShareChannelModel;
import com.ss.android.ugc.aweme.share.LinkDefaultSharePackage;
import com.ss.android.ugc.aweme.share.ShareLinkParams;
import com.ss.android.ugc.aweme.share.SimpleNewSharePanel;
import com.ss.android.ugc.aweme.share.action.LinkSharePlatformAction;
import com.ss.android.ugc.aweme.share.service.SharePanelChannelKey;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.shareplatform.root.ShareChannelModel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.ugc.aweme.TrendsInfo;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS399S0000000_41;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class TrendsSharePackage extends LinkDefaultSharePackage {
    public static final /* synthetic */ int a = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TrendsSharePackage(SharePackage.Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(builder, "builder");
    }

    public static final class Companion {
        @JvmStatic
        public static void LIZ(String str, Activity activity, TrendsInfo trendsInfo, UrlModel urlModel, String str2, InterfaceC1084240eDD listener) {
            String shareDesc;
            String shareUrl;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(listener, "listener");
            if (trendsInfo == null) {
                return;
            }
            SharePackage.Builder builder = new SharePackage.Builder();
            builder.itemType("trends");
            builder.LIZIZ = String.valueOf(trendsInfo.id);
            String str3 = trendsInfo.title;
            String str4 = "";
            if (str3 == null) {
                str3 = "";
            }
            builder.LIZJ = str3;
            ShareInfo shareInfo = trendsInfo.shareInfo;
            if (shareInfo == null || (shareDesc = shareInfo.getShareDesc()) == null) {
                shareDesc = "";
            }
            builder.LIZLLL = shareDesc;
            ShareInfo shareInfo2 = trendsInfo.shareInfo;
            if (shareInfo2 != null && (shareUrl = shareInfo2.getShareUrl()) != null) {
                str4 = shareUrl;
            }
            builder.LJ = str4;
            TrendsSharePackage trendsSharePackage = new TrendsSharePackage(builder);
            Bundle extras = trendsSharePackage.getExtras();
            extras.putString("music_id", String.valueOf(trendsInfo.musicId));
            extras.putString("trends_id", String.valueOf(trendsInfo.id));
            extras.putString("trends_title", trendsInfo.title);
            extras.putString("ug_id", String.valueOf(trendsInfo.ugId));
            extras.putString("flash_mob_id", trendsInfo.flashMobId);
            extras.putSerializable("cover_thumb", urlModel);
            extras.putString("user_count", String.valueOf(trendsInfo.useCount));
            extras.putString("origianl_material", str2);
            extras.putString("flash_mob_title", trendsInfo.flashMobTitle);
            extras.putString("aweme_id", str);
            extras.putString("enter_from", "trends_page");
            extras.putString("panel_name", "share_2row_panel");
            extras.putString("schema_type", "64");
            C1091770ePM c1091770ePM = new C1091770ePM(activity, trendsSharePackage, C1087670eIk.LIZ(listener, null, 64));
            c1091770ePM.LJ = 64;
            Lazy<Map<String, String>> lazy = LinkSharePlatformAction.h;
            ShareLinkParams shareLinkParamsLIZ = C1094360eTX.LIZ(64);
            if (shareLinkParamsLIZ == null) {
                shareLinkParamsLIZ = new ShareLinkParams();
            }
            c1091770ePM.LIZ(new LinkShareChannelModel(shareLinkParamsLIZ));
            ShareChannelModel shareChannelModelLIZJ = ShareFeedImpl.LJJI().LIZJ(SharePanelChannelKey.ChatMerge.getValue());
            if (shareChannelModelLIZJ != null) {
                c1091770ePM.LIZ(shareChannelModelLIZJ);
            }
            new SimpleNewSharePanel(c1091770ePM).LIZ(AFLambdaS399S0000000_41.get$arr$(88));
        }
    }
}
