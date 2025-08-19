package com.tt.miniapp.component.nativeview.camera;

import android.graphics.Bitmap;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.serviceapi.hostimpl.video.BdpPicScanner;
import com.bytedance.bdp.serviceapi.hostimpl.video.BdpQrScanService;
import kotlin.jvm.internal.ALambdaS560S0200000_35;

/* loaded from: classes30.dex */
public final class BdpQrScanServiceImpl implements BdpQrScanService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.video.BdpQrScanService
    public BdpPicScanner getPicScanner() {
        return new BdpPicScanner() { // from class: com.tt.miniapp.component.nativeview.camera.BdpQrScanServiceImpl.getPicScanner.1
            @Override // com.bytedance.bdp.serviceapi.hostimpl.video.BdpPicScanner
            public void release() {
            }

            @Override // com.bytedance.bdp.serviceapi.hostimpl.video.BdpPicScanner
            public int startScan(Bitmap bitmap, BdpPicScanner.BdpPicScannerListener bdpPicScannerListener) {
                Bitmap bitmapCopy;
                if (bitmap != null) {
                    bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false);
                    if (!bitmap.isRecycled()) {
                        bitmap.recycle();
                    }
                } else {
                    bitmapCopy = null;
                }
                BdpPool.execute(BdpTask.TaskType.CPU, new ALambdaS560S0200000_35(bitmapCopy, bdpPicScannerListener, 73));
                return 0;
            }
        };
    }
}
