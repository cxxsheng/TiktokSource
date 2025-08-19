package com.ss.android.ugc.aweme.commerce.sdk.share.qrcode;

import X.C1027220cjF;
import X.C1090390eN8;
import X.C20650815kd;
import X.C20652715kw;
import X.C20652815kx;
import X.C20652915ky;
import X.C20662215mT;
import X.C618250O6q;
import X.C618600O7z;
import X.InterfaceC1094340eTV;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.model.ECShopShareQrCodeInfo;
import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.facebook.drawee.view.DraweeView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.CommonVerQrCodeDialog;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class ShopShareQrCodeV2Params extends ShareQrCodeParams {
    public final ECShopShareQrCodeInfo LIZ;
    public final int LIZIZ;

    public ShopShareQrCodeV2Params(ECShopShareQrCodeInfo eCShopShareQrCodeInfo) {
        int iIntValue;
        List<String> shopProductList;
        Integer numValueOf;
        this.LIZ = eCShopShareQrCodeInfo;
        if (eCShopShareQrCodeInfo != null && (shopProductList = eCShopShareQrCodeInfo.getShopProductList()) != null && (numValueOf = Integer.valueOf(shopProductList.size())) != null) {
            iIntValue = numValueOf.intValue();
        } else {
            iIntValue = 0;
        }
        this.LIZIZ = iIntValue;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string = sharePackage.getExtras().getString("sec_shop_id");
        HashMap map = new HashMap();
        String string2 = sharePackage.getExtras().getString("sec_shop_id");
        String str = "";
        if (string2 == null) {
            string2 = "";
        }
        map.put("sec_shop_id", string2);
        Map<String, String> mapLIZ = C1027220cjF.LIZIZ().getShareService().LIZ(sharePackage.getExtras().getString("ecom_share_track_params", ""), sharePackage.getItemType());
        if (mapLIZ == null) {
            mapLIZ = new HashMap<>();
        }
        map.putAll(mapLIZ);
        map.put("ecom_share_secret_params", "page_shop");
        if (C1027220cjF.LIZIZ().getShareService().LJIIJ()) {
            String string3 = sharePackage.getExtras().getString("bcm");
            if (string3 != null) {
                str = string3;
            }
            map.put("bcm", str);
        }
        return new QrCodeMessageV2(38, string, 0, map, new HashMap(), null);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        Object objFirstOrNull;
        Object objFirstOrNull2;
        Object objFirstOrNull3;
        Object orNull;
        Object orNull2;
        List<String> shopProductList;
        Object orNull3;
        List<String> shopProductList2;
        List<String> shopProductList3;
        List<String> shopProductList4;
        ECUrlModel shopXzgIcon;
        List<String> urlList;
        ECUrlModel shopTagIcon;
        List<String> urlList2;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        ECShopShareQrCodeInfo eCShopShareQrCodeInfo = this.LIZ;
        Object obj = "";
        if (eCShopShareQrCodeInfo == null || (shopTagIcon = eCShopShareQrCodeInfo.getShopTagIcon()) == null || (urlList2 = shopTagIcon.getUrlList()) == null || (objFirstOrNull = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList2)) == null) {
            objFirstOrNull = "";
        }
        C20650815kd c20650815kdLIZIZ = C20652715kw.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(objFirstOrNull));
        ECShopShareQrCodeInfo eCShopShareQrCodeInfo2 = this.LIZ;
        if (eCShopShareQrCodeInfo2 == null || (shopXzgIcon = eCShopShareQrCodeInfo2.getShopXzgIcon()) == null || (urlList = shopXzgIcon.getUrlList()) == null || (objFirstOrNull2 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) urlList)) == null) {
            objFirstOrNull2 = "";
        }
        C20650815kd c20650815kdLIZIZ2 = C20652715kw.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(objFirstOrNull2));
        ECShopShareQrCodeInfo eCShopShareQrCodeInfo3 = this.LIZ;
        if (eCShopShareQrCodeInfo3 == null || (shopProductList4 = eCShopShareQrCodeInfo3.getShopProductList()) == null || (objFirstOrNull3 = CollectionsKt___CollectionsKt.firstOrNull((List<? extends Object>) shopProductList4)) == null) {
            objFirstOrNull3 = "";
        }
        C20650815kd c20650815kdLIZIZ3 = C20652715kw.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(objFirstOrNull3));
        ECShopShareQrCodeInfo eCShopShareQrCodeInfo4 = this.LIZ;
        if (eCShopShareQrCodeInfo4 == null || (shopProductList3 = eCShopShareQrCodeInfo4.getShopProductList()) == null || (orNull = CollectionsKt___CollectionsKt.getOrNull(shopProductList3, 1)) == null) {
            orNull = "";
        }
        C20650815kd c20650815kdLIZIZ4 = C20652715kw.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(orNull));
        ECShopShareQrCodeInfo eCShopShareQrCodeInfo5 = this.LIZ;
        if (eCShopShareQrCodeInfo5 == null || (shopProductList2 = eCShopShareQrCodeInfo5.getShopProductList()) == null || (orNull2 = CollectionsKt___CollectionsKt.getOrNull(shopProductList2, 2)) == null) {
            orNull2 = "";
        }
        C20650815kd c20650815kdLIZIZ5 = C20652715kw.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(orNull2));
        ECShopShareQrCodeInfo eCShopShareQrCodeInfo6 = this.LIZ;
        if (eCShopShareQrCodeInfo6 != null && (shopProductList = eCShopShareQrCodeInfo6.getShopProductList()) != null && (orNull3 = CollectionsKt___CollectionsKt.getOrNull(shopProductList, 3)) != null) {
            obj = orNull3;
        }
        C20650815kd c20650815kdLIZIZ6 = C20652715kw.LIZIZ(CollectionsKt__CollectionsJVMKt.listOf(obj));
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(C20652715kw.LIZ, Integer.valueOf(R.id.u_s));
        LJJIFFI(linkedHashMap, c20650815kdLIZIZ, R.id.x9__res_0x7f0a9e30);
        LJJIFFI(linkedHashMap, c20650815kdLIZIZ2, R.id.x_f_res_0x7f0a9e37);
        int i = this.LIZIZ;
        if (i >= 4) {
            LJJIFFI(linkedHashMap, c20650815kdLIZIZ3, R.id.qe__res_0x7f0a6d2d);
            LJJIFFI(linkedHashMap, c20650815kdLIZIZ4, R.id.ut8);
            LJJIFFI(linkedHashMap, c20650815kdLIZIZ5, R.id.ut9);
            LJJIFFI(linkedHashMap, c20650815kdLIZIZ6, R.id.ut__res_0x7f0a88b0);
        } else if (i >= 1) {
            LJJIFFI(linkedHashMap, c20650815kdLIZIZ3, R.id.qe__res_0x7f0a6d2d);
            return linkedHashMap;
        }
        return linkedHashMap;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0106  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJI(android.view.View r7) {
        /*
            Method dump skipped, instructions count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.commerce.sdk.share.qrcode.ShopShareQrCodeV2Params.LJJI(android.view.View):void");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrShowInfo LJIIL(Activity context, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return new QrShowInfo(0, null, false, sharePackage.getExtras().getString("name"), null, null, null, 479);
    }

    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C20652915ky c20652915ky = new C20652915ky();
        c20652915ky.LJIIJ = sharePackage.getExtras().getString("shop_id");
        ChannelKey channelKey = ChannelKey.qrCode;
        c20652915ky.LJFF = channelKey.getValue();
        c20652915ky.LJIIIZ = "shop";
        c20652915ky.LJI();
        C20652815kx c20652815kx = new C20652815kx();
        c20652815kx.LJI = sharePackage.getExtras().getString("shop_id");
        c20652815kx.LJ = channelKey.getValue();
        c20652815kx.LJFF = "shop";
        c20652815kx.LJII = "new";
        c20652815kx.LJI();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILL(ShareQrcodeConfig config, SharePackage sharePackage) throws Exception {
        View viewLIZ;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Activity context = config.getContext();
        int i = this.LIZIZ;
        if (i >= 4) {
            viewLIZ = C618600O7z.LIZ(context, R.layout.__res_0x7f0d0e97, null, false);
            LJJIII(52.0f, 14.0f, viewLIZ);
            LJJIIJ(52.0f, 14.0f, viewLIZ);
        } else if (i >= 1) {
            viewLIZ = C618600O7z.LIZ(context, R.layout.__res_0x7f0d0e99, null, false);
            LJJIII(52.0f, 14.0f, viewLIZ);
            LJJIIJ(52.0f, 14.0f, viewLIZ);
        } else {
            viewLIZ = C618600O7z.LIZ(context, R.layout.__res_0x7f0d0e98, null, false);
            LJJIII(70.0f, 19.0f, viewLIZ);
            LJJIIJ(70.0f, 19.0f, viewLIZ);
        }
        LJJI(viewLIZ);
        if (viewLIZ instanceof ViewGroup) {
            return (ViewGroup) viewLIZ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIIZILJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C1027220cjF.LIZIZ().getShareService().LJIIIIZZ(sharePackage.getExtras().getString("ecom_share_track_params"), sharePackage.getItemType(), channelKey, "qr_code", null, null);
        C20652915ky c20652915ky = new C20652915ky();
        c20652915ky.LJIIJ = sharePackage.getExtras().getString("shop_id");
        c20652915ky.LJFF = channelKey;
        c20652915ky.LJIIIZ = "shop";
        c20652915ky.LJI();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) throws Exception {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Activity context = config.getContext();
        Map<Integer, Bitmap> map = config.getDymModel().LIZ;
        int i = this.LIZIZ;
        if (i >= 4) {
            View viewLIZ = C618600O7z.LIZ(context, R.layout.__res_0x7f0d0e93, null, false);
            if ((viewLIZ instanceof ViewGroup) && (viewGroup3 = (ViewGroup) viewLIZ) != null) {
                LJJIII(62.4f, 16.8f, viewGroup3);
                LJJIIJ(62.4f, 16.8f, viewGroup3);
                LJJII(R.id.x9__res_0x7f0a9e30, viewGroup3, map);
                LJJII(R.id.x_f_res_0x7f0a9e37, viewGroup3, map);
                LJJII(R.id.u_s, viewGroup3, map);
                LJJII(R.id.qe__res_0x7f0a6d2d, viewGroup3, map);
                LJJII(R.id.ut8, viewGroup3, map);
                LJJII(R.id.ut9, viewGroup3, map);
                LJJII(R.id.ut__res_0x7f0a88b0, viewGroup3, map);
                LJJI(viewGroup3);
                viewGroup3.measure(View.MeasureSpec.makeMeasureSpec(DimensUtilKt.getDp(375), 1073741824), View.MeasureSpec.makeMeasureSpec(DimensUtilKt.getDp(700), 1073741824));
                viewGroup3.layout(0, 0, viewGroup3.getMeasuredWidth(), viewGroup3.getMeasuredHeight());
                return viewGroup3;
            }
        } else if (i >= 1) {
            View viewLIZ2 = C618600O7z.LIZ(context, R.layout.__res_0x7f0d0e95, null, false);
            if ((viewLIZ2 instanceof ViewGroup) && (viewGroup2 = (ViewGroup) viewLIZ2) != null) {
                LJJIII(62.4f, 16.8f, viewGroup2);
                LJJIIJ(62.4f, 16.8f, viewGroup2);
                LJJII(R.id.x9__res_0x7f0a9e30, viewGroup2, map);
                LJJII(R.id.u_s, viewGroup2, map);
                LJJII(R.id.x_f_res_0x7f0a9e37, viewGroup2, map);
                LJJII(R.id.qe__res_0x7f0a6d2d, viewGroup2, map);
                LJJI(viewGroup2);
                viewGroup2.measure(View.MeasureSpec.makeMeasureSpec(DimensUtilKt.getDp(375), 1073741824), View.MeasureSpec.makeMeasureSpec(DimensUtilKt.getDp(600), 1073741824));
                viewGroup2.layout(0, 0, viewGroup2.getMeasuredWidth(), viewGroup2.getMeasuredHeight());
                return viewGroup2;
            }
        } else {
            View viewLIZ3 = C618600O7z.LIZ(context, R.layout.__res_0x7f0d0e94, null, false);
            if ((viewLIZ3 instanceof ViewGroup) && (viewGroup = (ViewGroup) viewLIZ3) != null) {
                LJJIII(88.0f, 24.0f, viewGroup);
                LJJIIJ(88.0f, 24.0f, viewGroup);
                LJJII(R.id.x9__res_0x7f0a9e30, viewGroup, map);
                LJJII(R.id.x_f_res_0x7f0a9e37, viewGroup, map);
                LJJII(R.id.u_s, viewGroup, map);
                LJJI(viewGroup);
                viewGroup.measure(View.MeasureSpec.makeMeasureSpec(DimensUtilKt.getDp(375), 1073741824), View.MeasureSpec.makeMeasureSpec(DimensUtilKt.getDp(518), 1073741824));
                viewGroup.layout(0, 0, viewGroup.getMeasuredWidth(), viewGroup.getMeasuredHeight());
                return viewGroup;
            }
        }
        return null;
    }

    public static void LJJIFFI(Map map, C20650815kd c20650815kd, int i) {
        CharSequence charSequence;
        if (!c20650815kd.LIZ.isEmpty() && (charSequence = (CharSequence) CollectionsKt___CollectionsKt.firstOrNull((List) c20650815kd.LIZ)) != null && charSequence.length() != 0) {
            map.put(c20650815kd, Integer.valueOf(i));
        }
    }

    public static void LJJII(int i, View view, Map map) {
        DraweeView draweeView;
        Bitmap bitmap = (Bitmap) ((LinkedHashMap) map).get(Integer.valueOf(i));
        if (bitmap != null && (draweeView = (DraweeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
            draweeView.setImageBitmap(bitmap);
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(ShareQrcodeConfig config, C1090390eN8 c1090390eN8, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        CommonVerQrCodeDialog commonVerQrCodeDialog = new CommonVerQrCodeDialog(config.getContext(), config, 12, c1090390eN8);
        config.getDymModel().setDialog(commonVerQrCodeDialog);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonVerQrCodeDialog);
        c1090390eN8.LIZJ();
    }

    public final void LJJIII(float f, float f2, View view) {
        ECUrlModel shopTagIcon;
        ViewGroup.LayoutParams layoutParams;
        ECShopShareQrCodeInfo eCShopShareQrCodeInfo = this.LIZ;
        if (eCShopShareQrCodeInfo != null) {
            shopTagIcon = eCShopShareQrCodeInfo.getShopTagIcon();
        } else {
            shopTagIcon = null;
        }
        float[] fArrLIZ = C618250O6q.LIZ(eCShopShareQrCodeInfo, shopTagIcon, f, f2);
        Float orNull = ArraysKt___ArraysKt.getOrNull(fArrLIZ, 0);
        if (orNull != null) {
            f = orNull.floatValue();
        }
        Float orNull2 = ArraysKt___ArraysKt.getOrNull(fArrLIZ, 1);
        if (orNull2 != null) {
            f2 = orNull2.floatValue();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x9__res_0x7f0a9e30);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
            layoutParams.height = DimensUtilKt.getDp(Float.valueOf(f2));
            layoutParams.width = DimensUtilKt.getDp(Float.valueOf(f));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        }
    }

    public final void LJJIIJ(float f, float f2, View view) {
        ECUrlModel shopXzgIcon;
        ViewGroup.LayoutParams layoutParams;
        ECShopShareQrCodeInfo eCShopShareQrCodeInfo = this.LIZ;
        if (eCShopShareQrCodeInfo != null) {
            shopXzgIcon = eCShopShareQrCodeInfo.getShopXzgIcon();
        } else {
            shopXzgIcon = null;
        }
        float[] fArrLIZ = C618250O6q.LIZ(eCShopShareQrCodeInfo, shopXzgIcon, f, f2);
        Float orNull = ArraysKt___ArraysKt.getOrNull(fArrLIZ, 0);
        if (orNull != null) {
            f = orNull.floatValue();
        }
        Float orNull2 = ArraysKt___ArraysKt.getOrNull(fArrLIZ, 1);
        if (orNull2 != null) {
            f2 = orNull2.floatValue();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.x_f_res_0x7f0a9e37);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
            layoutParams.height = DimensUtilKt.getDp(Float.valueOf(f2));
            layoutParams.width = DimensUtilKt.getDp(Float.valueOf(f));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, layoutParams);
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJLI(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        DmtStatusView dmtStatusView;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (z) {
            if (!config.getQrShowInfo().k) {
                if (!NetworkUtils.isNetworkAvailable(config.getContext())) {
                    Toast toast = DuxToast.lastShownToast.get();
                    if (toast != null) {
                        toast.cancel();
                    }
                    DuxToast.showToast(UGFileUtilsKt.getContext(), "网络异常，请稍后再试", (Drawable) null);
                } else {
                    Toast toast2 = DuxToast.lastShownToast.get();
                    if (toast2 != null) {
                        toast2.cancel();
                    }
                    DuxToast.showToast(UGFileUtilsKt.getContext(), "分享异常，请稍后再试", (Drawable) null);
                }
            }
            config.getQrShowInfo().setQrDataLoadFinish(false);
            ViewGroup viewGroupLIZ = config.getDymModel().LIZ();
            if (viewGroupLIZ != null && (dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.uje)) != null) {
                dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
                dmtStatusView.setVisibility(8);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIL(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        DmtStatusView dmtStatusView;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!z) {
            return;
        }
        config.getQrShowInfo().setQrDataLoadFinish(true);
        ViewGroup viewGroupLIZ = config.getDymModel().LIZ();
        if (viewGroupLIZ != null && (dmtStatusView = (DmtStatusView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroupLIZ, R.id.uje)) != null) {
            dmtStatusView.setBuilder(DmtStatusView.Builder.createDefaultBuilder(dmtStatusView.getContext()));
            dmtStatusView.setVisibility(8);
        }
        InterfaceC1094340eTV dialog = config.getDymModel().getDialog();
        if (dialog != null) {
            dialog.anim(true);
        }
    }
}
