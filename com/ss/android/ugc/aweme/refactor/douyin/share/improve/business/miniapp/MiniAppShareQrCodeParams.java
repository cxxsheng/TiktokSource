package com.ss.android.ugc.aweme.refactor.douyin.share.improve.business.miniapp;

import X.C1090390eN8;
import X.C20650815kd;
import X.C20652715kw;
import X.InterfaceC1094340eTV;
import android.app.Activity;
import android.app.Application;
import android.net.Uri;
import android.os.Build;
import android.view.ViewGroup;
import androidx.core.content.FileProvider;
import com.GlobalProxyLancet;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.DecorateQrChannel;
import com.ss.android.ugc.aweme.share.InnerImChannel;
import com.ss.android.ugc.aweme.share.LocalQrChannel;
import com.ss.android.ugc.aweme.share.config.QrCodeMessage;
import com.ss.android.ugc.aweme.share.config.QrCodeMessageV2;
import com.ss.android.ugc.aweme.share.config.QrShowInfo;
import com.ss.android.ugc.aweme.share.config.ShareQrcodeConfig;
import com.ss.android.ugc.aweme.sharer.ext.QQChannel;
import com.ss.android.ugc.aweme.sharer.ext.QzoneChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatChannel;
import com.ss.android.ugc.aweme.sharer.ext.WechatMomentChannel;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class MiniAppShareQrCodeParams extends ShareQrCodeParams {
    public static final MiniAppShareQrCodeParams INSTANCE = new MiniAppShareQrCodeParams();

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrCodeMessage LJIIJ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string = sharePackage.getExtras().getString("schema");
        if (string == null) {
            string = "";
        }
        return new QrCodeMessageV2(12, string, 0, new HashMap(), new HashMap(), null);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final Map<C20650815kd, Integer> LJIIIIZZ(SharePackage sharePackage) {
        Uri uriFromFile;
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string = sharePackage.getExtras().getString("screen_shot_path");
        if (string == null) {
            string = "";
        }
        Application application = ApplicationUtil.INSTANCE.getApplication();
        if (Build.VERSION.SDK_INT >= 24) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(application.getPackageName());
            sb.append(".fileprovider");
            uriFromFile = FileProvider.getUriForFile(application, StringBuilderCache.release(sb), new File(string));
        } else {
            uriFromFile = Uri.fromFile(new File(string));
        }
        return MapsKt__MapsKt.mutableMapOf(TuplesKt.to(new C20650815kd(CollectionsKt__CollectionsJVMKt.listOf(uriFromFile.toString())), Integer.valueOf(R.id.lk__res_0x7f0a4e97)), TuplesKt.to(C20652715kw.LIZ, Integer.valueOf(R.id.ll8)));
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILJJIL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return MiniAppQrCodeView.LIZ.LIZ(config);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final ViewGroup LJIILL(ShareQrcodeConfig config, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return MiniAppQrCodeView.LIZ.LIZLLL(config);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final QrShowInfo LJIIL(Activity context, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        String string = sharePackage.getExtras().getString("app_name");
        String str = "";
        if (string == null) {
            string = "";
        }
        String string2 = sharePackage.getExtras().getString("app_summary");
        if (string2 != null) {
            str = string2;
        }
        return new QrShowInfo(0, CollectionsKt__CollectionsKt.mutableListOf(new InnerImChannel(), new DecorateQrChannel(new QQChannel()), new DecorateQrChannel(new QzoneChannel()), new DecorateQrChannel(new WechatChannel()), new DecorateQrChannel(new WechatMomentChannel()), new LocalQrChannel(null)), false, string, str, null, null, 411);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJJ(ShareQrcodeConfig config, C1090390eN8 c1090390eN8, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        MiniAppShareQrCodeDialog miniAppShareQrCodeDialog = new MiniAppShareQrCodeDialog(config.getContext(), sharePackage, config, 24, c1090390eN8);
        config.getDymModel().setDialog(miniAppShareQrCodeDialog);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(miniAppShareQrCodeDialog);
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJJLI(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (z) {
            MiniAppQrCodeView.LIZ.LIZJ(false, config);
        }
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIL(ShareQrcodeConfig config, int i, boolean z, SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        MiniAppQrCodeView miniAppQrCodeView = MiniAppQrCodeView.LIZ;
        if (!z) {
            return;
        }
        miniAppQrCodeView.LIZJ(true, config);
        InterfaceC1094340eTV dialog = config.getDymModel().getDialog();
        if (dialog != null) {
            dialog.anim(true);
        }
    }
}
