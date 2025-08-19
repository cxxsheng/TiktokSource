package com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share;

import X.C1027220cjF;
import X.C1027390cjW;
import X.C1027810ckC;
import X.C1094460eTh;
import X.C1440650nU4;
import X.C20653215l1;
import X.C20662215mT;
import android.os.Bundle;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ShareCommandParams;
import com.ss.android.ugc.aweme.backflow.command.CommandMessage;
import com.ss.android.ugc.aweme.backflow.command.CommandMessageV1;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class AnchorV3GoodParams extends ShareCommandParams {
    public static final AnchorV3GoodParams INSTANCE = new AnchorV3GoodParams();

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final List<String> LJIIZILJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return CollectionsKt__CollectionsJVMKt.listOf(((AnchorV3GoodSharePackage) sharePackage).a.getString(MiPushMessage.KEY_TITLE, ""));
    }

    @Override // com.ss.android.ugc.aweme.ShareCommandParams
    public final CommandMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (C1027390cjW.LIZ(sharePackage.getExtras().getString("token_schema"))) {
            String strLJIJI = LJIJI(sharePackage);
            Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.AnchorV3GoodSharePackage");
            String string = ((AnchorV3GoodSharePackage) sharePackage).a.getString("promotion_id", "");
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return new CommandMessageV1(string, new HashMap(), strLJIJI);
        }
        String strLJIJI2 = LJIJI(sharePackage);
        Intrinsics.checkNotNull(sharePackage, "null cannot be cast to non-null type com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.AnchorV3GoodSharePackage");
        String string2 = ((AnchorV3GoodSharePackage) sharePackage).a.getString("promotion_id", "");
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return new CommandMessageV1(string2, new HashMap(), strLJIJI2);
    }

    public final String LJIJI(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Bundle bundle = ((AnchorV3GoodSharePackage) sharePackage).a;
        C1440650nU4 c1440650nU4 = new C1440650nU4("sslocal://ec_goods_detail/");
        c1440650nU4.LIZLLL("author_id", bundle.getString("author_id"));
        c1440650nU4.LIZLLL("kol_id", bundle.getString("author_id"));
        c1440650nU4.LIZLLL("sec_author_id", bundle.getString("sec_author_id"));
        c1440650nU4.LIZLLL("promotion_id", bundle.getString("promotion_id"));
        c1440650nU4.LIZLLL("product_id", bundle.getString("product_id"));
        c1440650nU4.LIZLLL("commodity_id", bundle.getString("commodity_id"));
        c1440650nU4.LIZLLL("commodity_type", bundle.getString("promotion_source"));
        c1440650nU4.LIZLLL("promotion_source", bundle.getString("promotion_source"));
        c1440650nU4.LIZLLL("enter_method", bundle.getString("enter_method"));
        c1440650nU4.LIZLLL("item_id", bundle.getString("item_id"));
        c1440650nU4.LIZLLL("meta_params", C1027810ckC.LIZ(bundle.getString("meta_param", ""), "token_share"));
        c1440650nU4.LIZLLL("source_page", "token");
        if (C1027220cjF.LIZIZ().getShareService().LJFF()) {
            c1440650nU4.LIZLLL("bcm", sharePackage.getExtras().getString("bcm"));
        }
        AnchorV3GoodParams anchorV3GoodParams = INSTANCE;
        Map<String, String> mapLIZ = C1027220cjF.LIZIZ().getShareService().LIZ(sharePackage.getExtras().getString("ecom_share_track_params"), sharePackage.getItemType());
        anchorV3GoodParams.getClass();
        C1094460eTh.LIZ(c1440650nU4, mapLIZ);
        c1440650nU4.LIZLLL("request_additions", bundle.getString("request_additions"));
        Object obj = Boolean.FALSE;
        try {
            Object obj2 = ExperimentEntityUtiilKt.setting("ec_community_share_schema_without_detail_url", Boolean.class, obj, Setting.INSTANCE.isSticky());
            if (obj2 == null) {
                Intrinsics.throwNpe();
            }
            obj = obj2;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.set.CommerceSettings", "getSHARE_ENABLE_SCHEMA_WITHOUT_DETAIL_URL", "java/lang/Exception", ProfileManager.VERSION);
        }
        if (!((Boolean) obj).booleanValue()) {
            c1440650nU4.LIZLLL("detail_url", bundle.getString("detail_url"));
        }
        c1440650nU4.LIZLLL("share_extra_info", bundle.getString("share_extra_info"));
        c1440650nU4.LIZLLL("is_from_seckill_channel", sharePackage.getExtras().getString("is_from_seckill_channel"));
        c1440650nU4.LIZLLL("channel_id", sharePackage.getExtras().getString("channel_id"));
        c1440650nU4.LIZIZ("channel_type", sharePackage.getExtras().getInt("channel_type"));
        c1440650nU4.LIZLLL("campaign_type", String.valueOf(sharePackage.getExtras().getInt("campaign_type", 0)));
        c1440650nU4.LIZLLL("request_page", String.valueOf(sharePackage.getExtras().getInt("request_page", 1)));
        c1440650nU4.LIZLLL("ngroup_buy_token", sharePackage.getExtras().getString("ngroup_buy_token"));
        c1440650nU4.LIZLLL("share_group_info", sharePackage.getExtras().getString("benefit_group_info"));
        String strLJ = c1440650nU4.LJ();
        Intrinsics.checkNotNullExpressionValue(strLJ, "toString(...)");
        return strLJ;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Bundle bundle = ((AnchorV3GoodSharePackage) sharePackage).a;
        String str = "";
        String string = sharePackage.getExtras().getString("click_button", "");
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        switch (string.hashCode()) {
            case -929929834:
                if (string.equals("weixin_moments")) {
                    str = "c26271.d97187";
                    break;
                }
                break;
            case -791575966:
                if (string.equals("weixin")) {
                    str = "c26271.d54224";
                    break;
                }
                break;
            case 3616:
                if (string.equals("qq")) {
                    str = "c26271.d654954";
                    break;
                }
                break;
            case 108102557:
                if (string.equals("qzone")) {
                    str = "c26271.d903469";
                    break;
                }
                break;
            case 113011944:
                if (string.equals("weibo")) {
                    str = "c26271.d98165";
                    break;
                }
                break;
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(bundle.getString("btm_page_id"));
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams(str, pageFinderVia);
        Intrinsics.checkNotNull(mapCreateReportParams, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.String>");
        C20653215l1 c20653215l1 = new C20653215l1();
        c20653215l1.LJ = bundle.getString("item_id");
        c20653215l1.LJFF = bundle.getString("product_id");
        c20653215l1.LJI = bundle.getString("author_id");
        c20653215l1.LJIIJ = bundle.getString("enter_from");
        c20653215l1.LJII = "full_screen_card";
        c20653215l1.LJIIIZ = "product_detail";
        c20653215l1.LJIIIIZZ = String.valueOf(bundle.getLong("promotion_source"));
        c20653215l1.LJIIJJI = bundle.getString("enter_method");
        c20653215l1.LJIIL = bundle.getString("product_id");
        c20653215l1.LJIILJJIL = "token";
        c20653215l1.LJIILIIL = ProfileManager.VERSION;
        c20653215l1.LJIILL = bundle.getString("carrier_source");
        if (!mapCreateReportParams.isEmpty()) {
            c20653215l1.LIZ(mapCreateReportParams);
        }
        c20653215l1.LJI();
    }
}
