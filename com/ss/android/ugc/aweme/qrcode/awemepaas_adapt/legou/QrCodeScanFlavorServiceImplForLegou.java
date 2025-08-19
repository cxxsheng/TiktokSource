package com.ss.android.ugc.aweme.qrcode.awemepaas_adapt.legou;

import X.C817760Vvn;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.qrcode.awemepaas_adapt.service.IQrCodeScanFlavorService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class QrCodeScanFlavorServiceImplForLegou implements IQrCodeScanFlavorService {
    @Override // com.ss.android.ugc.aweme.qrcode.awemepaas_adapt.service.IQrCodeScanFlavorService
    public String permissionRequestText() {
        return "相机权限被禁用，请到设置中授予抖音允许访问相机权限";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.awemepaas_adapt.service.IQrCodeScanFlavorService
    public String permissionTitleText() {
        String strLJFF = C817760Vvn.LJFF(R.string.__res_0x7f1166d1);
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getString(...)");
        return strLJFF;
    }
}
