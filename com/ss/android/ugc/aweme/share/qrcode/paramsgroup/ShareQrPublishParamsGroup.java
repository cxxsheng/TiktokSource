package com.ss.android.ugc.aweme.share.qrcode.paramsgroup;

import X.C1094700eU5;
import com.ss.android.ugc.aweme.qrcode.platform.ShareQrCodeParams;
import com.ss.android.ugc.aweme.share.improve.pkg.AwemeSharePackage;
import com.ss.android.ugc.aweme.share.qrcode.qrcodeparams.VideoShareQrImParams;
import com.ss.android.ugc.aweme.share.qrcode.service.UgPublishShareServiceImpl;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class ShareQrPublishParamsGroup extends ShareQrCodeParamGroup {
    public static final ShareQrPublishParamsGroup INSTANCE = new ShareQrPublishParamsGroup();
    public static final List<ShareQrCodeParams> LIZ = CollectionsKt__CollectionsJVMKt.listOf(VideoShareQrImParams.INSTANCE);

    @Override // com.ss.android.ugc.aweme.share.qrcode.paramsgroup.ShareQrCodeParamGroup
    public final List<ShareQrCodeParams> LJJII() {
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.share.qrcode.paramsgroup.ShareQrCodeParamGroup
    public final int LJJI(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
        if (!(sharePackage instanceof AwemeSharePackage)) {
            return 3;
        }
        if (!C1094700eU5.LIZ(((AwemeSharePackage) sharePackage).a, sharePackage.getExtras().getBoolean("ShowAvatarPendant", false), sharePackage.getExtras().getBoolean("BanPublishShareToast", false))) {
            return 0;
        }
        UgPublishShareServiceImpl.LJFF().LIZIZ();
        return 0;
    }
}
