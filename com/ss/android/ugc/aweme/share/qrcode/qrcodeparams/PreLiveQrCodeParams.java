package com.ss.android.ugc.aweme.share.qrcode.qrcodeparams;

import X.C1027220cjF;
import X.C1084620eDp;
import X.C1090390eN8;
import X.C1280360jJX;
import X.C15OA;
import X.C20650815kd;
import X.C20652715kw;
import X.C20662215mT;
import X.InterfaceC1094340eTV;
import X.InterfaceC1094520eTn;
import android.app.Activity;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareSubScene;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.metrics.QrCodeSaveEvent;
import com.ss.android.ugc.aweme.pad_impl.business.ug.PadBusinessUGServiceImpl;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.share.CommonVerQrCodeDialog;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class PreLiveQrCodeParams extends ShareQrCodeParams {
    public static final PreLiveQrCodeParams INSTANCE = new PreLiveQrCodeParams();

    public static boolean LJJIFFI(SharePackage sharePackage) {
        LiveSharePackage liveSharePackage;
        ShareParams shareParams;
        ShareSubScene shareSubScene = null;
        if ((sharePackage instanceof LiveSharePackage) && (liveSharePackage = (LiveSharePackage) sharePackage) != null && (shareParams = liveSharePackage.a) != null) {
            shareSubScene = shareParams.getShareSubScene();
        }
        if (shareSubScene == ShareSubScene.LiveAnnouncement) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        LiveSharePackage liveSharePackage = (LiveSharePackage) sharePackage;
        boolean zLJJIFFI = LJJIFFI(liveSharePackage);
        Integer numValueOf = Integer.valueOf(R.id.ll8);
        if (zLJJIFFI) {
            return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(C20652715kw.LIZ(liveSharePackage.LIZLLL()), Integer.valueOf(R.id.alt)), TuplesKt.to(C20652715kw.LIZ, numValueOf));
        }
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(C20652715kw.LIZ(liveSharePackage.LIZLLL()), Integer.valueOf(R.id.k92)), TuplesKt.to(C20652715kw.LIZ, numValueOf));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) {
        String str;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        LiveSharePackage liveSharePackage = (LiveSharePackage) sharePackage;
        Bundle extras = liveSharePackage.getExtras();
        HashMap map = new HashMap();
        LJJI(extras, "anchor_sec_uid", map);
        LJJI(extras, "episode_stage", map);
        map.put("room_id", String.valueOf(liveSharePackage.a.getRoomId()));
        LJJI(extras, "from_request_id", map);
        LJJI(extras, "im_channel_invite_id", map);
        HashMap<String, String> extraParams = liveSharePackage.a.getExtraParams();
        if (extraParams != null && extraParams.containsKey("announcement")) {
            try {
                HashMap<String, String> extraParams2 = liveSharePackage.a.getExtraParams();
                if (extraParams2 != null) {
                    str = extraParams2.get("announcement");
                } else {
                    str = null;
                }
                JSONObject jSONObject = new JSONObject(str);
                map.put("announcement_id", jSONObject.optString("announcement_id"));
                map.put("announcement_type", jSONObject.optString("announcement_type"));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.qr.qrc1.pre59", "extann1i", "java/lang/Exception", ProfileManager.VERSION);
                e.getMessage();
            }
        }
        Map<String, String> mapLIZ = C1027220cjF.LIZIZ().getShareService().LIZ(liveSharePackage.getExtras().getString("ecom_share_track_params", ""), liveSharePackage.getItemType());
        if (mapLIZ != null) {
            map.putAll(mapLIZ);
        }
        String ownerId = liveSharePackage.a.getOwnerId();
        ownerId.toString();
        return new QrCodeMessageV2(-1, ownerId, 0, map, new HashMap(), null);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIIZILJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        super.LJIIZILJ(sharePackage, channelKey);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (LJJIFFI(sharePackage)) {
            return C15OA.LIZ.get(1).LIZ(config);
        }
        return C15OA.LIZ.get(0).LIZ(config);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILL(ShareQrcodeConfig config, SharePackage sharePackage) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (LJJIFFI(sharePackage)) {
            return C15OA.LIZ.get(1).LIZLLL(config);
        }
        Map<String, Object> map = config.LJII;
        Drawable drawable = UGFileUtilsKt.getContext().getResources().getDrawable(R.drawable.__res_0x7f085931);
        Intrinsics.checkNotNullExpressionValue(drawable, "getDrawable(...)");
        drawable.setBounds(0, 0, (int) UIUtils.dip2Px(UGFileUtilsKt.getContext(), 12.0f), (int) UIUtils.dip2Px(UGFileUtilsKt.getContext(), 12.0f));
        map.put("pre_live_drawable", drawable);
        map.put("pre_live_tips", Integer.valueOf(R.string.__res_0x7f118109));
        return C15OA.LIZ.get(0).LIZLLL(config);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (Intrinsics.areEqual(channelKey, "save_local")) {
            channelKey = LiveAudienceAvatarConfig.DEFAULT;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonQrShareDialog save Qr to img, platform: ");
        sb.append(channelKey);
        CrashlyticsWrapper.log(4, "BaseQRCodeShareDialog", StringBuilderCache.release(sb));
        QrCodeSaveEvent qrCodeSaveEvent = new QrCodeSaveEvent();
        String string = sharePackage.getExtras().getString("previous_page");
        if (string == null) {
            string = "";
        }
        qrCodeSaveEvent.LJIJJ = string;
        qrCodeSaveEvent.LJIJJLI = channelKey;
        qrCodeSaveEvent.LJIL = "shaped";
        qrCodeSaveEvent.LJJ = "click_qr_code";
        qrCodeSaveEvent.post();
    }

    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        HashMap<? extends String, ? extends String> map = new HashMap<>();
        String string = sharePackage.getExtras().getString("live_id");
        String str = "";
        if (string == null) {
            string = "";
        }
        map.put("anchor_id", string);
        String string2 = sharePackage.getExtras().getString("user_type");
        if (string2 == null) {
            string2 = "";
        }
        map.put("use_type", string2);
        String string3 = sharePackage.getExtras().getString("request_id");
        if (string3 == null) {
            string3 = "";
        }
        map.put("request_id", string3);
        String string4 = sharePackage.getExtras().getString("previous_page");
        if (string4 == null) {
            string4 = "";
        }
        map.put("previous_page", string4);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        String string5 = sharePackage.getExtras().getString("live_id");
        if (string5 != null) {
            str = string5;
        }
        eventMapBuilderNewBuilder.appendParam("anchor_id", str);
        eventMapBuilderNewBuilder.appendParam("platform", "scan");
        eventMapBuilderNewBuilder.appendParam(map);
        eventMapBuilderNewBuilder.appendParam("qr_code_type", "shaped");
        eventMapBuilderNewBuilder.appendParam("enter_from", "live_page");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("click_qr_code", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.PreLiveQrCodeParams", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.PreLiveQrCodeParams", "onClickMob", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Lcom/ss/android/ugc/aweme/share/CommonShareCallBack;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrShowInfo LJIIL(Activity context, SharePackage sharePackage) {
        String str;
        String strRelease;
        boolean zLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        LiveSharePackage liveSharePackage = (LiveSharePackage) sharePackage;
        String str2 = "";
        if (LJJIFFI(liveSharePackage)) {
            try {
                HashMap<String, String> extraParams = liveSharePackage.a.getExtraParams();
                if (extraParams != null && (str = extraParams.get("announcement")) != null) {
                    str2 = str;
                }
                JSONObject jSONObject = new JSONObject(str2);
                Bundle bundle = new Bundle();
                bundle.putString("announce_anchor_name", jSONObject.optString("nick_name"));
                bundle.putString("announce_content", jSONObject.optString(MiPushMessage.KEY_CONTENT));
                bundle.putString("announce_time", jSONObject.optString("scheduled_time_text"));
                return new QrShowInfo(0, null, false, null, null, null, bundle, 255);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sha.qr.qrc1.pre59", "glivann1qrsi", "org/json/JSONException", ProfileManager.VERSION);
                return new QrShowInfo(0, null, false, null, null, null, new Bundle(), 255);
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('@');
        String string = liveSharePackage.getExtras().getString("author_name");
        if (string == null) {
            string = "";
        }
        sb.append(string);
        String strRelease2 = StringBuilderCache.release(sb);
        Bundle extras = liveSharePackage.getExtras();
        ShareParams shareParams = liveSharePackage.a;
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(shareParams, "shareParams");
        if (shareParams.getCurrentPeriod() == null) {
            strRelease = "";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(shareParams.getCurrentPeriod());
            sb2.append(' ');
            strRelease = StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        String string2 = extras.getString("room_title");
        if (string2 == null) {
            string2 = "";
        }
        sb3.append(string2);
        String strRelease3 = StringBuilderCache.release(sb3);
        if (!C1084620eDp.LIZ(C1280360jJX.LIZIZ(context))) {
            zLIZIZ = false;
        } else {
            zLIZIZ = PadBusinessUGServiceImpl.LIZLLL().LIZIZ(AFLambdaS340S0000000_42.get$arr$(306));
        }
        Bundle bundle2 = new Bundle();
        String string3 = liveSharePackage.getExtras().getString("room_member_count");
        if (string3 != null) {
            str2 = string3;
        }
        bundle2.putString("room_member_count", str2);
        return new QrShowInfo(0, null, zLIZIZ, strRelease2, strRelease3, null, bundle2, 151);
    }

    public final void LJJI(Bundle extras, String key, HashMap metaParams) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(metaParams, "metaParams");
        Object obj = extras.get(key);
        if (!(obj instanceof String) || obj == null) {
            obj = "";
        }
        metaParams.put(key, obj);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(ShareQrcodeConfig config, C1090390eN8 c1090390eN8, SharePackage sharePackage) {
        InterfaceC1094520eTn interfaceC1094520eTn;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (LJJIFFI(sharePackage)) {
            interfaceC1094520eTn = C15OA.LIZ.get(1);
        } else {
            interfaceC1094520eTn = C15OA.LIZ.get(0);
        }
        CommonVerQrCodeDialog commonVerQrCodeDialog = new CommonVerQrCodeDialog(config.getContext(), config, interfaceC1094520eTn.LIZIZ(), c1090390eN8);
        config.getDymModel().setDialog(commonVerQrCodeDialog);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonVerQrCodeDialog);
        c1090390eN8.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJLI(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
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
            if (LJJIFFI(sharePackage)) {
                C15OA.LIZ.get(1).LIZJ(false, config);
            } else {
                C15OA.LIZ.get(0).LIZJ(false, config);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIL(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (LJJIFFI(sharePackage)) {
            C15OA.LIZ.get(1).LJ(i, config);
        } else {
            C15OA.LIZ.get(0).LJ(i, config);
        }
        if (!z) {
            return;
        }
        if (LJJIFFI(sharePackage)) {
            C15OA.LIZ.get(1).LIZJ(true, config);
        } else {
            C15OA.LIZ.get(0).LIZJ(true, config);
        }
        InterfaceC1094340eTV dialog = config.getDymModel().getDialog();
        if (dialog != null) {
            dialog.anim(true);
        }
    }
}
