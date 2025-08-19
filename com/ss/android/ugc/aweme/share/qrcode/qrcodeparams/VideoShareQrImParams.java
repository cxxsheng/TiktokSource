package com.ss.android.ugc.aweme.share.qrcode.qrcodeparams;

import X.C1027220cjF;
import X.C1090390eN8;
import X.C1280360jJX;
import X.C20650815kd;
import X.InterfaceC1094210eTI;
import X.InterfaceC1094340eTV;
import android.app.Activity;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.sdk.share.publish.IMPublishTopAvatarShareDialog;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.service.IImContactService;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.ShareServiceImpl;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class VideoShareQrImParams extends ShareQrCodeParams {
    public static final VideoShareQrImParams INSTANCE = new VideoShareQrImParams();

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJLI(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIL(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return new LinkedHashMap();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        AwemeSharePackage awemeSharePackage = (AwemeSharePackage) sharePackage;
        awemeSharePackage.getExtras();
        HashMap map = new HashMap();
        Map<String, String> mapLIZ = C1027220cjF.LIZIZ().getShareService().LIZ(awemeSharePackage.getExtras().getString("ecom_share_track_params", ""), awemeSharePackage.getItemType());
        if (mapLIZ != null) {
            map.putAll(mapLIZ);
        }
        return new QrCodeMessageV2(-1, awemeSharePackage.a.getAid(), 0, map, new HashMap(), null);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrShowInfo LJIIL(Activity context, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return new QrShowInfo(0, null, false, "", "", null, null, 415);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(ShareQrcodeConfig config, C1090390eN8 c1090390eN8, SharePackage sharePackage) {
        List list;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Object obj = ((LinkedHashMap) config.LJII).get("ImList");
        if ((obj instanceof List) && (list = (List) obj) != null) {
            LJJI(config, sharePackage, c1090390eN8, list);
        } else {
            final ALambdaS247S0300000_24 aLambdaS247S0300000_24 = new ALambdaS247S0300000_24(config, sharePackage, c1090390eN8, 60);
            IMProxy.get().getContactService().loadRecentContact(new IImContactService.ILoadCallback() { // from class: X.0FPM
                @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
                public final void onLoadError(Throwable t2) {
                    Intrinsics.checkNotNullParameter(t2, "t");
                    aLambdaS247S0300000_24.invoke(CollectionsKt__CollectionsKt.emptyList());
                }

                @Override // com.ss.android.ugc.aweme.im.service.service.IImContactService.ILoadCallback
                public final void onLoadSuccess(List<IMContact> list2) {
                    Intrinsics.checkNotNullParameter(list2, "list");
                    aLambdaS247S0300000_24.invoke(list2);
                }
            });
        }
    }

    public static void LJJI(ShareQrcodeConfig config, SharePackage sharePackage, C1090390eN8 c1090390eN8, List list) {
        List mutableList;
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        Intrinsics.checkNotNullParameter(list, "list");
        List<InterfaceC1094210eTI> publishChannelList = ShareServiceImpl.LIZIZ().getPublishChannelList(C1280360jJX.LIZIZ(config.getContext()), sharePackage);
        ShareFeedImpl.LJJI().LJIJJLI();
        int size = 1073741823;
        if (1073741823 >= list.size()) {
            size = list.size();
        }
        if (size <= 0) {
            mutableList = new ArrayList();
        } else {
            mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list.subList(0, size));
        }
        if ((publishChannelList == null || publishChannelList.isEmpty()) && (mutableList == null || mutableList.isEmpty())) {
            if (c1090390eN8 != null) {
                c1090390eN8.LIZLLL();
                return;
            }
            return;
        }
        IMPublishTopAvatarShareDialog iMPublishTopAvatarShareDialogLJJJJI = IMProxy.get().getShareService().LJJJJI(config.getContext(), sharePackage, mutableList, publishChannelList);
        if (iMPublishTopAvatarShareDialogLJJJJI == null) {
            if (c1090390eN8 != null) {
                c1090390eN8.LIZLLL();
            }
        } else {
            if (c1090390eN8 != null) {
                c1090390eN8.LIZJ();
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(iMPublishTopAvatarShareDialogLJJJJI);
        }
        config.getDymModel().setDialog(new InterfaceC1094340eTV() { // from class: X.0eTF
            @Override // X.InterfaceC1094340eTV
            public final void anim(boolean z) {
            }

            @Override // X.InterfaceC1094340eTV
            public final void dismiss() {
            }

            @Override // X.InterfaceC1094340eTV
            public final void setDismissListener(Function0<Unit> listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                listener.invoke();
            }
        });
    }
}
