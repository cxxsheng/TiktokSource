package com.ss.android.ugc.aweme.miniapp.bdp.service.startegy;

import android.graphics.Bitmap;
import com.bytedance.bdp.serviceapi.hostimpl.image.BdpQRDecodeService;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.awemepaas_adapt.MiniAppQRDecodeFlavorServiceForDouyin;
import com.ss.android.ugc.aweme.miniapp.bdp.service.startegy.awemepaas_adapt.IMiniAppQRDecodeFlavorService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class BdpHostQRDecodeServiceImpl implements BdpQRDecodeService {
    static {
        new Companion(0);
    }

    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        public Companion() {
        }
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.image.BdpQRDecodeService
    public final String decode(Bitmap bitmap) {
        IMiniAppQRDecodeFlavorService iMiniAppQRDecodeFlavorServiceLIZ;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IMiniAppQRDecodeFlavorService.class, false);
        if (serviceFromMap != null) {
            iMiniAppQRDecodeFlavorServiceLIZ = (IMiniAppQRDecodeFlavorService) serviceFromMap;
        } else {
            iMiniAppQRDecodeFlavorServiceLIZ = MiniAppQRDecodeFlavorServiceForDouyin.LIZ();
        }
        return iMiniAppQRDecodeFlavorServiceLIZ.decode(bitmap);
    }
}
