package com.tt.miniapp.component.nativeview.camera;

import android.graphics.Bitmap;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.serviceapi.hostimpl.image.BdpQRDecodeService;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class BdpQRDecodeServiceImpl implements BdpQRDecodeService {
    public static final Companion Companion = new Companion();

    public static final class Companion {
    }

    @Override // com.bytedance.bdp.serviceapi.hostimpl.image.BdpQRDecodeService
    public String decode(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        String strSyncDecodeQRCode = QRCodeDecoder.syncDecodeQRCode(bitmap);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[普通解码] ");
        sb.append(strSyncDecodeQRCode);
        BdpLogger.i("BdpQRDecodeServiceImpl", StringBuilderCache.release(sb));
        return strSyncDecodeQRCode;
    }
}
