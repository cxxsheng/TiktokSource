package com.ss.android.ugc.aweme.share.qrcode.paramsgroup;

import X.C1027220cjF;
import X.C20668315nS;
import X.C785020Uk5;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.backflow.service.CommandServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.metrics.QrCodeSaveEvent;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.VideoShareQrCodeParams;
import com.ss.android.ugc.aweme.share.qrcode.service.UgPublishShareServiceImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ShareQrCodeClickParamsGroup extends ShareQrCodeParamGroup {
    public static final ShareQrCodeClickParamsGroup INSTANCE = new ShareQrCodeClickParamsGroup();
    public static final List<ShareQrCodeParams> LIZ = CollectionsKt__CollectionsJVMKt.listOf(VideoShareQrCodeParams.INSTANCE);

    @Override // com.ss.android.ugc.aweme.share.qrcode.paramsgroup.ShareQrCodeParamGroup
    public final List<ShareQrCodeParams> LJJII() {
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.share.qrcode.paramsgroup.ShareQrCodeParamGroup
    public final int LJJI(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        return UgPublishShareServiceImpl.LJFF().LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams
    public final void LJIJ(SharePackage sharePackage, String channelKey) {
        Intrinsics.checkNotNullParameter(channelKey, "channelKey");
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        super.LJIJ(sharePackage, channelKey);
        if (!(sharePackage instanceof AwemeSharePackage)) {
            return;
        }
        CommandServiceImpl.LIZJ().LIZIZ(((AwemeSharePackage) sharePackage).a);
        C1027220cjF.LIZIZ().getShareService().LJIIIIZZ(sharePackage.getExtras().getString("ecom_share_track_params"), sharePackage.getItemType(), channelKey, "qr_code", null, null);
        QrCodeSaveEvent qrCodeSaveEvent = new QrCodeSaveEvent();
        qrCodeSaveEvent.LJIJJ = sharePackage.getExtras().getString("enter_from");
        qrCodeSaveEvent.LJIJJLI = channelKey;
        qrCodeSaveEvent.LJIL = "shaped";
        qrCodeSaveEvent.LJJ = "click_qr_code";
        CommandServiceImpl.LIZJ().LJIIZILJ();
        qrCodeSaveEvent.LJJIFFI = UGCMonitor.TYPE_VIDEO;
        ShareQrCodeClickParamsGroup shareQrCodeClickParamsGroup = INSTANCE;
        Intrinsics.checkNotNull(qrCodeSaveEvent);
        Aweme aweme = ((AwemeSharePackage) sharePackage).a;
        shareQrCodeClickParamsGroup.getClass();
        qrCodeSaveEvent.LJJIIJZLJL = C20668315nS.LIZJ(sharePackage);
        for (Map.Entry entry : C785020Uk5.LIZJ(aweme, CollectionsKt__CollectionsKt.emptyList()).entrySet()) {
            qrCodeSaveEvent.LIZLLL((String) entry.getKey(), (String) entry.getValue());
        }
        qrCodeSaveEvent.post();
    }
}
