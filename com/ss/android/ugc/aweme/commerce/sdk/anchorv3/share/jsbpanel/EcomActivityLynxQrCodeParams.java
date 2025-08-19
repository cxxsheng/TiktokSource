package com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.jsbpanel;

import X.C1027220cjF;
import X.C1027390cjW;
import X.C1090390eN8;
import X.C11HE;
import X.C20650815kd;
import X.C20652315ks;
import X.C20652715kw;
import X.C550160Lb9;
import Y.ADListenerS722S0100000_42;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.channel.LocalQrChannelNewStyle;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.channel.QQChannelNewStyle;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.channel.QzoneChannelNewStyle;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.channel.WechatChannelNewStyle;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.channel.WechatMomentChannelNewStyle;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.channel.WeiboChannelNewStyle;
import com.ss.android.ugc.aweme.commerce.sdk.share.qrcode.GoodsShareLynxVerQrCodeDialog;
import com.ss.android.ugc.aweme.qrcode.model.QRCodeInfo;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.DecorateQrChannel;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.ByteArrayOutputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class EcomActivityLynxQrCodeParams extends ShareQrCodeParams {
    public static final EcomActivityLynxQrCodeParams INSTANCE = new EcomActivityLynxQrCodeParams();

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C20652315ks.LIZ(sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(C20652715kw.LIZ, 0));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) throws JSONException {
        String strOptString;
        String strOptString2;
        JSONObject jSONObjectLJ;
        JSONObject jSONObjectLJ2;
        String string;
        JSONObject jSONObjectLJ3;
        JSONObject jSONObjectLJ4;
        String strLIZ;
        JSONObject jSONObjectLJ5;
        Map<String, Object> map;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string2 = sharePackage.getExtras().getString("object_id");
        HashMap map2 = new HashMap();
        String string3 = sharePackage.getExtras().getString("qr_extra");
        if (string3 != null && (jSONObjectLJ5 = C1027390cjW.LJ(string3)) != null && (map = BtmExtKt.toMap(jSONObjectLJ5)) != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if ((key instanceof String) && (value instanceof String)) {
                    map2.put(key, value);
                }
            }
        }
        String string4 = sharePackage.getExtras().getString("bcm_share_id");
        if (string4 != null && (strLIZ = C550160Lb9.LIZ(string4)) != null) {
            map2.put("bcm_share_id", strLIZ);
        }
        String string5 = sharePackage.getExtras().getString("ecom_share_track_params");
        String str = "";
        if (string5 == null || (jSONObjectLJ4 = C1027390cjW.LJ(string5)) == null || (strOptString = jSONObjectLJ4.optString("share_content")) == null) {
            strOptString = "";
        }
        String string6 = sharePackage.getExtras().getString("share_id");
        if (string6 == null && ((string = sharePackage.getExtras().getString("ecom_share_track_params")) == null || (jSONObjectLJ3 = C1027390cjW.LJ(string)) == null || (string6 = jSONObjectLJ3.optString("share_id")) == null)) {
            string6 = "";
        }
        String string7 = sharePackage.getExtras().getString("ecom_share_track_params");
        if (string7 == null || (jSONObjectLJ2 = C1027390cjW.LJ(string7)) == null || (strOptString2 = jSONObjectLJ2.optString("enter_from")) == null) {
            strOptString2 = "";
        }
        map2.put("share_content", strOptString);
        map2.put("share_id", string6);
        map2.put("share_previous_page", strOptString2);
        map2.put("share_object", "qr_code");
        String string8 = sharePackage.getExtras().getString("share_scene");
        HashMap map3 = new HashMap();
        String string9 = sharePackage.getExtras().getString("ecom_share_track_params");
        if (string9 != null && (jSONObjectLJ = C1027390cjW.LJ(string9)) != null) {
            jSONObjectLJ.put("share_object", "qr_code");
            jSONObjectLJ.put("share_previous_page", jSONObjectLJ.optString("enter_from"));
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLJ);
            if (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString != null) {
                str = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
            }
        }
        map3.put("ecom_share_track_params", str);
        return new QrCodeMessageV2(60, string2, 0, map2, map3, string8);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        EcomActivityQrTemplateView ecomActivityQrTemplateView;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        WeakReference<EcomActivityQrTemplateView> weakReference = C20652315ks.LIZ;
        if (weakReference != null && (ecomActivityQrTemplateView = weakReference.get()) != null) {
            return ecomActivityQrTemplateView.LJJI(sharePackage);
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        super.LJIJ(sharePackage, channelKey);
        C20652315ks.LIZ(sharePackage);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIIZILJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C1027220cjF.LIZIZ().getShareService().LJIIIIZZ(sharePackage.getExtras().getString("ecom_share_track_params"), sharePackage.getItemType(), channelKey, "qr_code", null, null);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrShowInfo LJIIL(Activity context, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return new QrShowInfo(0, CollectionsKt__CollectionsKt.mutableListOf(new DecorateQrChannel(new WechatChannelNewStyle()), new DecorateQrChannel(new WechatMomentChannelNewStyle()), new DecorateQrChannel(new QQChannelNewStyle()), new DecorateQrChannel(new QzoneChannelNewStyle()), new DecorateQrChannel(new WeiboChannelNewStyle(0)), new LocalQrChannelNewStyle()), false, MiPushMessage.KEY_TITLE, MiPushMessage.KEY_DESC, null, null, 411);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILL(ShareQrcodeConfig config, SharePackage sharePackage) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Activity context = config.getContext();
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d0736, new ConstraintLayout(context));
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        EcomActivityQrTemplateView ecomActivityQrTemplateView = (EcomActivityQrTemplateView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.j66);
        if (ecomActivityQrTemplateView != null) {
            String string = sharePackage.getExtras().getString("shopping_lynx_qr_url");
            Intrinsics.checkNotNullParameter(context, "context");
            try {
                Bundle extras = sharePackage.getExtras();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("base_qr_json_data", extras.getString("shopping_lynx_qr_json_data"));
                jSONObject.put("extra_qr_json_data", extras.getString("before_share_data"));
                jSONObject.put("container_height", UnitUtils.px2dp(ScreenUtils.getFullScreenHeight(context)) - UnitUtils.px2dp(DeviceUtils.getNavigationBarHeight(context) + UIUtils.getStatusBarHeight(context)));
                jSONObject.put("is_market_panel", extras.getBoolean("is_market_panel", false) ? 1 : 0);
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.anc.sha.jsb4.eco18", "gecacqrjstr2", "java/lang/Exception", ProfileManager.VERSION);
                strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
                EnsureManager.ensureNotReachHere("");
            }
            ecomActivityQrTemplateView.LJJ(sharePackage, new C11HE(string, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString), config);
            ecomActivityQrTemplateView.setCloseCallBack(new ALambdaS873S0100000_42(config, 148));
            C20652315ks.LIZ = new WeakReference<>(ecomActivityQrTemplateView);
        }
        return viewGroup;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(ShareQrcodeConfig config, C1090390eN8 c1090390eN8, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        GoodsShareLynxVerQrCodeDialog goodsShareLynxVerQrCodeDialog = new GoodsShareLynxVerQrCodeDialog(config.getContext(), config, 0, c1090390eN8, sharePackage);
        config.getDymModel().setDialog(goodsShareLynxVerQrCodeDialog);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(goodsShareLynxVerQrCodeDialog);
        c1090390eN8.LIZJ();
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_setOnDismissListener(goodsShareLynxVerQrCodeDialog, new ADListenerS722S0100000_42(sharePackage, 5));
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
        EcomActivityQrTemplateView ecomActivityQrTemplateView;
        String str;
        Object objCreateFailure;
        UrlModel urlModelLJJLJ;
        List<String> urlList;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        WeakReference<EcomActivityQrTemplateView> weakReference = C20652315ks.LIZ;
        if (weakReference != null && (ecomActivityQrTemplateView = weakReference.get()) != null) {
            QRCodeInfo qRCodeInfo = config.LJI;
            Object obj = null;
            if (qRCodeInfo != null && (urlModelLJJLJ = qRCodeInfo.LJJLJ()) != null && (urlList = urlModelLJJLJ.getUrlList()) != null) {
                str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urlList);
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str)) {
                ecomActivityQrTemplateView.LJJIFFI(str, "");
            } else {
                Bitmap bitmap = (Bitmap) ((LinkedHashMap) config.getDymModel().LIZ).get(0);
                if (bitmap == null) {
                    return;
                }
                try {
                    ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                    bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                    objCreateFailure = Base64.encodeToString(byteArrayOutputStream.toByteArray(), 0);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.anc.sha.jsb4.bit12", "bittbas2", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure)) {
                    obj = objCreateFailure;
                }
                String str2 = (String) obj;
                if (str2 == null) {
                    str2 = "";
                }
                ecomActivityQrTemplateView.LJJIFFI("", str2);
            }
            ALambdaS873S0100000_42 aLambdaS873S0100000_42 = new ALambdaS873S0100000_42(config, 149);
            if (ecomActivityQrTemplateView.a) {
                aLambdaS873S0100000_42.invoke();
            }
            ecomActivityQrTemplateView.b = aLambdaS873S0100000_42;
        }
    }
}
