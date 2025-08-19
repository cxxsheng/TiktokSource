package com.ss.android.ugc.aweme.share.qrcode.qrcodeparams;

import X.C1027220cjF;
import X.C1084620eDp;
import X.C1090390eN8;
import X.C1280360jJX;
import X.C14NT;
import X.C15OA;
import X.C20650815kd;
import X.C20652715kw;
import X.C20662215mT;
import X.InterfaceC1094340eTV;
import X.InterfaceC1094520eTn;
import X.InterfaceC1992507kW;
import X.InterfaceC20666515nA;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.metrics.QrCodeSaveEvent;
import com.ss.android.ugc.aweme.pad_impl.business.ug.PadBusinessUGServiceImpl;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.share.CommonVerQrCodeDialog;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS340S0000000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class LiveQrCodeParams extends ShareQrCodeParams {
    public static final LiveQrCodeParams INSTANCE = new LiveQrCodeParams();

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(C20652715kw.LIZ(((LiveSharePackage) sharePackage).LIZLLL()), Integer.valueOf(R.id.k92)), TuplesKt.to(C20652715kw.LIZ, Integer.valueOf(R.id.ll8)));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        LiveSharePackage liveSharePackage = (LiveSharePackage) sharePackage;
        Bundle extras = liveSharePackage.getExtras();
        HashMap map = new HashMap();
        LJJI(extras, "anchor_sec_uid", map);
        LJJI(extras, "episode_stage", map);
        map.put("room_id", String.valueOf(liveSharePackage.a.getRoomId()));
        String ownerSecUid = liveSharePackage.a.getOwnerSecUid();
        if (ownerSecUid == null) {
            ownerSecUid = "";
        }
        map.put("sec_author_id", ownerSecUid);
        LJJI(extras, "from_request_id", map);
        LJJI(extras, "im_channel_invite_id", map);
        HashMap<String, String> extraParams = liveSharePackage.a.getExtraParams();
        if (extraParams == null) {
            extraParams = new HashMap<>();
        }
        map.putAll(extraParams);
        map.put("share_platform", "share_qrcode");
        String string = liveSharePackage.getExtras().getString("life_extra_info");
        if (string != null || (string = liveSharePackage.a.getLifeExtraInfo()) != null) {
            map.put("life_extra_info", string);
        }
        Object obj = liveSharePackage.getExtras().get("life_reflux_info");
        if ((obj instanceof String) && obj != null) {
            map.put("life_reflux_info", obj);
        }
        Map<String, String> mapLIZ = C1027220cjF.LIZIZ().getShareService().LIZ(liveSharePackage.getExtras().getString("ecom_share_track_params", ""), liveSharePackage.getItemType());
        if (mapLIZ != null) {
            map.putAll(mapLIZ);
        }
        String strValueOf = String.valueOf(liveSharePackage.a.getRoomId());
        HashMap<String, String> activityInfo = liveSharePackage.a.getActivityInfo();
        if (activityInfo == null) {
            activityInfo = new HashMap<>();
        }
        return new QrCodeMessageV2(-1, strValueOf, 0, map, activityInfo, liveSharePackage.a.getShareSceneConfigName());
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return C15OA.LIZ.get(0).LIZ(config);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        config.LJII.put("is_chat_channel_share", Boolean.valueOf(!TextUtils.isEmpty(sharePackage.getExtras().getString("im_channel_invite_id"))));
        return C15OA.LIZ.get(0).LIZLLL(config);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJ(SharePackage sharePackage, String channelKey) {
        LiveSharePackage liveSharePackage;
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Long lValueOf = null;
        if ((sharePackage instanceof LiveSharePackage) && (liveSharePackage = (LiveSharePackage) sharePackage) != null) {
            QrCodeSaveEvent qrCodeSaveEvent = new QrCodeSaveEvent();
            String string = sharePackage.getExtras().getString("previous_page");
            if (string == null) {
                string = "";
            }
            qrCodeSaveEvent.LJIJJ = string;
            qrCodeSaveEvent.LJIJJLI = channelKey;
            qrCodeSaveEvent.LJIL = "shaped";
            qrCodeSaveEvent.LJJ = "click_qr_code";
            ShareParams shareParams = liveSharePackage.a;
            if (shareParams != null) {
                lValueOf = Long.valueOf(shareParams.getRoomId());
            }
            qrCodeSaveEvent.LJ("room_id", String.valueOf(lValueOf), InterfaceC1992507kW.LIZ);
            qrCodeSaveEvent.post();
        }
    }

    @Override // X.C1094460eTh
    public final void LJ(SharePackage sharePackage, C20662215mT c20662215mT) {
        LiveSharePackage liveSharePackage;
        String userIdStr;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Long lValueOf = null;
        if ((sharePackage instanceof LiveSharePackage) && (liveSharePackage = (LiveSharePackage) sharePackage) != null) {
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
            if (string5 == null) {
                string5 = "";
            }
            eventMapBuilderNewBuilder.appendParam("anchor_id", string5);
            eventMapBuilderNewBuilder.appendParam("platform", "scan");
            eventMapBuilderNewBuilder.appendParam(map);
            eventMapBuilderNewBuilder.appendParam("qr_code_type", "shaped");
            eventMapBuilderNewBuilder.appendParam("enter_from", "live_page");
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_qr_code", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.LiveQrCodeParams", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.LiveQrCodeParams", "onClickMob", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Lcom/ss/android/ugc/aweme/share/CommonShareCallBack;)V", "0");
            EventMapBuilder eventMapBuilderNewBuilder2 = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder2.appendParam("enter_method", "click_qr_code");
            ShareParams shareParams = liveSharePackage.a;
            if (shareParams != null) {
                lValueOf = Long.valueOf(shareParams.getRoomId());
            }
            eventMapBuilderNewBuilder2.appendParam("room_id", String.valueOf(lValueOf));
            eventMapBuilderNewBuilder2.appendParam("platform", ChannelKey.qrCode.getValue());
            ShareParams shareParams2 = liveSharePackage.a;
            if (shareParams2 != null && (userIdStr = shareParams2.getUserIdStr()) != null) {
                str = userIdStr;
            }
            eventMapBuilderNewBuilder2.appendParam("author_id", str);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("share_live", eventMapBuilderNewBuilder2.builder(), "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.LiveQrCodeParams", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.LiveQrCodeParams", "onClickMob", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Lcom/ss/android/ugc/aweme/share/CommonShareCallBack;)V", "0");
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrShowInfo LJIIL(Activity context, SharePackage sharePackage) {
        String strRelease;
        boolean zLIZIZ;
        String string;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        LiveSharePackage liveSharePackage = (LiveSharePackage) sharePackage;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('@');
        String string2 = liveSharePackage.getExtras().getString("author_name");
        String str = "";
        if (string2 == null) {
            string2 = "";
        }
        sb.append(string2);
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
        String string3 = extras.getString("room_title");
        if (string3 == null) {
            string3 = "";
        }
        sb3.append(string3);
        String strRelease3 = StringBuilderCache.release(sb3);
        if (!C1084620eDp.LIZ(C1280360jJX.LIZIZ(context))) {
            zLIZIZ = false;
        } else {
            zLIZIZ = PadBusinessUGServiceImpl.LIZLLL().LIZIZ(AFLambdaS340S0000000_42.get$arr$(304));
        }
        Bundle bundle = new Bundle();
        String string4 = liveSharePackage.getExtras().getString("room_member_count");
        if (string4 != null) {
            str = string4;
        }
        bundle.putString("room_member_count", str);
        Object obj = liveSharePackage.getExtras().get("episode_stage");
        if (obj != null) {
            string = obj.toString();
        } else {
            string = null;
        }
        bundle.putString("episode_stage", string);
        return new QrShowInfo(0, null, zLIZIZ, strRelease2, strRelease3, null, bundle, 151);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIIZILJ(SharePackage sharePackage, String channelKey) {
        LiveSharePackage liveSharePackage;
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Long lValueOf = null;
        if ((sharePackage instanceof LiveSharePackage) && (liveSharePackage = (LiveSharePackage) sharePackage) != null) {
            InterfaceC20666515nA shareService = C1027220cjF.LIZIZ().getShareService();
            String string = liveSharePackage.getExtras().getString("ecom_share_track_params");
            String itemType = liveSharePackage.getItemType();
            String string2 = liveSharePackage.getExtras().getString("previous_page");
            if (string2 == null) {
                string2 = "";
            }
            shareService.LJIIIIZZ(string, itemType, channelKey, "qr_code", string2, null);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("enter_method", "click_qr_code");
            ShareParams shareParams = liveSharePackage.a;
            if (shareParams != null) {
                lValueOf = Long.valueOf(shareParams.getRoomId());
            }
            eventMapBuilderNewBuilder.appendParam("room_id", String.valueOf(lValueOf));
            eventMapBuilderNewBuilder.appendParam("platform", channelKey);
            eventMapBuilderNewBuilder.appendParam("previous_page", sharePackage.getExtras().getString("previous_page"));
            TrackerAttributionWrapper.mobClickHelperOnEventV3("qr_code_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.LiveQrCodeParams", "com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.LiveQrCodeParams", "mobChannelClick", "(Ljava/lang/String;Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;)V", "0");
        }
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

    @Override // X.C1094460eTh
    public final void LJII(int i, SharePackage sharePackage, C20662215mT c20662215mT) {
        Object obj;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        C14NT c14nt = null;
        if (c20662215mT != null) {
            obj = c20662215mT.LIZ;
        } else {
            obj = null;
        }
        if (obj instanceof C14NT) {
            c14nt = (C14NT) obj;
        }
        String string = sharePackage.getExtras().getString("click_button", "");
        if (c14nt != null) {
            c14nt.onSuccess(string, "qr_code");
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(ShareQrcodeConfig config, C1090390eN8 c1090390eN8, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        CommonVerQrCodeDialog commonVerQrCodeDialog = new CommonVerQrCodeDialog(config.getContext(), config, C15OA.LIZ.get(0).LIZIZ(), c1090390eN8);
        config.getDymModel().setDialog(commonVerQrCodeDialog);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(commonVerQrCodeDialog);
        c1090390eN8.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIL(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        List<InterfaceC1094520eTn> list = C15OA.LIZ;
        list.get(0).LJ(i, config);
        if (!z) {
            return;
        }
        list.get(0).LIZJ(true, config);
        InterfaceC1094340eTV dialog = config.getDymModel().getDialog();
        if (dialog != null) {
            dialog.anim(true);
        }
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
            C15OA.LIZ.get(0).LIZJ(false, config);
        }
    }
}
