package com.ss.android.ugc.aweme.share.qrcode.qrcodeparams;

import X.C1027220cjF;
import X.C1084620eDp;
import X.C1090390eN8;
import X.C1094510eTm;
import X.C1280360jJX;
import X.C20650815kd;
import X.C20652715kw;
import X.InterfaceC1094340eTV;
import X.InterfaceC1094520eTn;
import android.app.Activity;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.Toast;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class VsSharePanelParams extends ShareQrCodeParams {
    public static final VsSharePanelParams INSTANCE = new VsSharePanelParams();
    public static final List<InterfaceC1094520eTn> LIZ = CollectionsKt__CollectionsJVMKt.listOf(C1094510eTm.LIZ);

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(ShareQrcodeConfig config, C1090390eN8 c1090390eN8, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
    }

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
        LJJI(extras, "from_request_id", map);
        Map<String, String> mapLIZ = C1027220cjF.LIZIZ().getShareService().LIZ(liveSharePackage.getExtras().getString("ecom_share_track_params", ""), liveSharePackage.getItemType());
        if (mapLIZ != null) {
            map.putAll(mapLIZ);
        }
        return new QrCodeMessageV2(-1, String.valueOf(liveSharePackage.a.getEpisodeId()), 0, map, new HashMap(), null);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return LIZ.get(0).LIZ(config);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return LIZ.get(0).LIZLLL(config);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrShowInfo LJIIL(Activity context, SharePackage sharePackage) {
        int i;
        String strRelease;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        LiveSharePackage liveSharePackage = (LiveSharePackage) sharePackage;
        boolean zLIZ = C1084620eDp.LIZ(C1280360jJX.LIZIZ(context));
        if (zLIZ) {
            i = R.style.__res_0x7f120ce2;
        } else {
            i = R.style.__res_0x7f120ae7;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append('@');
        String string = liveSharePackage.getExtras().getString("author_name");
        String str = "";
        if (string == null) {
            string = "";
        }
        sb.append(string);
        String strRelease2 = StringBuilderCache.release(sb);
        Bundle extras = liveSharePackage.getExtras();
        ShareParams live = liveSharePackage.a;
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(live, "live");
        if (live.getCurrentPeriod() == null) {
            strRelease = "";
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("");
            sb2.append(live.getCurrentPeriod());
            sb2.append(' ');
            strRelease = StringBuilderCache.release(sb2);
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strRelease);
        String string2 = extras.getString("room_title");
        if (string2 != null) {
            str = string2;
        }
        sb3.append(str);
        return new QrShowInfo(i, null, zLIZ, strRelease2, StringBuilderCache.release(sb3), null, null, 406);
    }

    public final void LJJI(Bundle extras, String key, HashMap metaParams) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Intrinsics.checkNotNullParameter(metaParams, "metaParams");
        metaParams.put(key, String.valueOf(extras.get(key)));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIL(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        List<InterfaceC1094520eTn> list = LIZ;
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
            LIZ.get(0).LIZJ(false, config);
        }
    }
}
