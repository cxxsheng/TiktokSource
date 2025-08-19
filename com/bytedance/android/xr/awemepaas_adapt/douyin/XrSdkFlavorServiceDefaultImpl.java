package com.bytedance.android.xr.awemepaas_adapt.douyin;

import com.bytedance.android.xr.awemepaas_adapt.service.IXrSdkFlavorService;
import com.ss.android.ugc.aweme.R;

/* loaded from: classes12.dex */
public final class XrSdkFlavorServiceDefaultImpl implements IXrSdkFlavorService {
    public static volatile XrSdkFlavorServiceDefaultImpl LIZ;

    public static XrSdkFlavorServiceDefaultImpl LIZ() {
        if (LIZ == null) {
            synchronized (XrSdkFlavorServiceDefaultImpl.class) {
                if (LIZ == null) {
                    LIZ = new XrSdkFlavorServiceDefaultImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.bytedance.android.xr.awemepaas_adapt.service.IXrSdkFlavorService
    public final int showFloatWindowContentResId() {
        return R.string.__res_0x7f11bb85;
    }
}
