package com.bytedance.xbridge.cn.gen;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.legacy.deeplink.DeeplinkUtilsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.sdk.xbridge.cn.registry.core.IBDXBridgeContext;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.CompletionBlock;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseParamModel;
import com.bytedance.sdk.xbridge.cn.registry.core.model.idl.XBaseResultModel;
import com.bytedance.sdk.xbridge.cn.registry.core.utils.XBridgeKTXKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.share.ShareInfo;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.hotspot.share.HotspotTimelineShareAbility;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.HotSearchShareDialog;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.channel.ImChannel;
import com.ss.android.ugc.aweme.refactor.douyin.share.improve.pkg.HotspotTimelinePackage;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SharePanelConfig;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import defpackage.o1;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public class xbridge3_Creator_shareHotspotTimeline {
    public static IDLXBridgeMethod create() {
        return new o1() { // from class: X.15sr
            @Override // com.bytedance.sdk.xbridge.cn.registry.core.bridgeInterfaces.XCoreIDLBridgeMethod
            public final void handle(IBDXBridgeContext bridgeContext, XBaseParamModel xBaseParamModel, CompletionBlock callback) {
                View engineView;
                int width;
                int iIntValue;
                InterfaceC20701915ss params = (InterfaceC20701915ss) xBaseParamModel;
                Intrinsics.checkNotNullParameter(bridgeContext, "bridgeContext");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(callback, "callback");
                Activity ownerActivity = bridgeContext.getOwnerActivity();
                if (ownerActivity != null && (engineView = bridgeContext.getEngineView()) != null) {
                    ShareInfo shareInfo = new ShareInfo();
                    shareInfo.setShareUrl(params.getShareUrl());
                    shareInfo.setShareTitle(params.getShareTitle());
                    shareInfo.setShareLinkDesc(params.getShareLinkDesc());
                    HashMap map = new HashMap();
                    map.put("type", "0");
                    map.put("aweme_type", 1801);
                    map.put("list_name", params.getListName());
                    map.put("list_cell_count", params.getListCellCount());
                    map.put("header_image_local_path", params.getHeaderImageLocalPath());
                    map.put("image", params.getImage());
                    HotspotTimelineShareAbility hotspotTimelineShareAbility = new HotspotTimelineShareAbility(engineView, ownerActivity, shareInfo, map);
                    int i = 0;
                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(ScreenUtils.getScreenSize()[0], hotspotTimelineShareAbility.LIZLLL(), Bitmap.Config.RGB_565);
                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                    Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
                    canvas.drawColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(AppContextManager.INSTANCE.getApplicationContext(), R.color.__res_0x7f060005));
                    Bitmap bitmap = (Bitmap) hotspotTimelineShareAbility.LJII.getValue();
                    String str = null;
                    if (bitmap != null) {
                        canvas.drawBitmap(bitmap, 0.0f, 0.0f, (Paint) null);
                    }
                    if (((Bitmap) hotspotTimelineShareAbility.LJII.getValue()) != null) {
                        canvas.translate(0.0f, r0.getHeight());
                    }
                    int iDp2px = UnitUtils.dp2px(16.0d);
                    View view = (View) hotspotTimelineShareAbility.LJFF.getValue();
                    if (view != null) {
                        width = view.getWidth();
                    } else {
                        width = 0;
                    }
                    Rect rect = new Rect(0, 0, width, hotspotTimelineShareAbility.LIZLLL());
                    float f = iDp2px;
                    canvas.translate(f, f);
                    canvas.clipRect(rect);
                    View view2 = (View) hotspotTimelineShareAbility.LJFF.getValue();
                    if (view2 != null) {
                        view2.draw(canvas);
                    }
                    hotspotTimelineShareAbility.LJ = bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
                    Activity context = hotspotTimelineShareAbility.LIZIZ;
                    ShareInfo shareInfo2 = hotspotTimelineShareAbility.LIZJ;
                    HashMap<String, Object> extraMap = hotspotTimelineShareAbility.LIZLLL;
                    Intrinsics.checkNotNullParameter(context, "context");
                    Intrinsics.checkNotNullParameter(shareInfo2, "shareInfo");
                    Intrinsics.checkNotNullParameter(extraMap, "extraMap");
                    SharePackage.Builder builder = new SharePackage.Builder();
                    builder.itemType("web");
                    builder.LIZIZ = "hotspot_timeline";
                    String shareTitle = shareInfo2.getShareTitle();
                    String str2 = "";
                    if (shareTitle == null) {
                        shareTitle = "";
                    }
                    builder.LIZJ = shareTitle;
                    String shareLinkDesc = shareInfo2.getShareLinkDesc();
                    if (shareLinkDesc == null) {
                        shareLinkDesc = "";
                    }
                    builder.LIZLLL = shareLinkDesc;
                    String shareUrl = shareInfo2.getShareUrl();
                    if (shareUrl != null) {
                        str2 = shareUrl;
                    }
                    builder.LJ = str2;
                    HotspotTimelinePackage hotspotTimelinePackage = new HotspotTimelinePackage(builder);
                    Bundle extras = hotspotTimelinePackage.getExtras();
                    extras.putString("panel_name", "share_3row_panel");
                    extras.putString("app_name", context.getString(R.string.app_name));
                    extras.putString("im_image_path", DeeplinkUtilsKt.LIZ(extraMap, "image"));
                    Integer numLIZLLL = FormatExtensionKtKt.LIZLLL("aweme_type", extraMap);
                    if (numLIZLLL != null) {
                        iIntValue = numLIZLLL.intValue();
                    } else {
                        iIntValue = 0;
                    }
                    extras.putInt("aweme_type", iIntValue);
                    extras.putString("update_time", DeeplinkUtilsKt.LIZ(extraMap, "update_time"));
                    SharePanelConfig.Builder builder2 = new SharePanelConfig.Builder();
                    ShareProxyService.shareService().injectUniversalConfig(builder2, C1280360jJX.LIZIZ(context), true);
                    builder2.supportIm(true);
                    builder2.addChannel(new ImChannel(6, hotspotTimelinePackage, str, i));
                    builder2.addChannel(new WechatChannel());
                    builder2.addChannel(new WechatMomentChannel());
                    builder2.sharePackage(hotspotTimelinePackage);
                    builder2.setSchemeType(11);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(new HotSearchShareDialog(C1280360jJX.LIZIZ(context), builder2.build(), R.style.__res_0x7f120924, hotspotTimelineShareAbility));
                    CompletionBlock.DefaultImpls.onSuccess$default(callback, (XBaseResultModel) XBridgeKTXKt.createXModel(InterfaceC514601sj.class), null, 2, null);
                }
            }
        };
    }
}
