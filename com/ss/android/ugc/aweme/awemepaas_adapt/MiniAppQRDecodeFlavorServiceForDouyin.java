package com.ss.android.ugc.aweme.awemepaas_adapt;

import android.graphics.Bitmap;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.miniapp.bdp.service.startegy.awemepaas_adapt.IMiniAppQRDecodeFlavorService;
import com.ss.android.vesdk.VESDK;
import com.ss.android.vesdk.VEUtils;
import com.ss.android.vesdk.algorithm.VEBachQRCodeParam;
import com.ss.android.vesdk.algorithm.VEBachQRCodeResult;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes30.dex */
public final class MiniAppQRDecodeFlavorServiceForDouyin implements IMiniAppQRDecodeFlavorService {
    public static volatile MiniAppQRDecodeFlavorServiceForDouyin LIZIZ;
    public boolean LIZ;

    public static MiniAppQRDecodeFlavorServiceForDouyin LIZ() {
        if (LIZIZ == null) {
            synchronized (MiniAppQRDecodeFlavorServiceForDouyin.class) {
                if (LIZIZ == null) {
                    LIZIZ = new MiniAppQRDecodeFlavorServiceForDouyin();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.miniapp.bdp.service.startegy.awemepaas_adapt.IMiniAppQRDecodeFlavorService
    public final String decode(Bitmap bitmap) {
        String result;
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!this.LIZ) {
            try {
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                String path = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication()), "bdp/vesdk").getPath();
                File file = new File(path);
                if (!file.exists()) {
                    file.mkdirs();
                }
                VESDK.init(((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication(), path);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("VESDK完成初始化, ");
                sb.append(path);
                sb.append(", ");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis2);
                BdpLogger.i("BdpHostQRDecodeServiceImpl", StringBuilderCache.release(sb));
                this.LIZ = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.awemepaas_adapt.MiniAppQRDecodeFlavorServiceForDouyin", "invesdkifnee", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("VESDK初始化失败, ");
                sb2.append(e.getMessage());
                BdpLogger.e("BdpHostQRDecodeServiceImpl", StringBuilderCache.release(sb2));
            }
        }
        Bitmap bitmapCopy = bitmap.copy(Bitmap.Config.ARGB_8888, false);
        try {
            VEBachQRCodeParam.Builder builder = new VEBachQRCodeParam.Builder();
            builder.setCodeType(3);
            builder.setScanMode(VEBachQRCodeParam.VE_SCAN_MODE.CAMERA);
            VEBachQRCodeParam vEBachQRCodeParam = builder.LIZ;
            vEBachQRCodeParam.bitmap = bitmapCopy;
            vEBachQRCodeParam.LJIIIIZZ = true;
            VEBachQRCodeResult vEBachQRCodeResultScanPicture = VEUtils.scanPicture(builder.build());
            long jCurrentTimeMillis3 = System.currentTimeMillis();
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("[VE解码] scan=");
            sb3.append(jCurrentTimeMillis3 - jCurrentTimeMillis);
            sb3.append(' ');
            sb3.append(vEBachQRCodeResultScanPicture);
            BdpLogger.i("BdpHostQRDecodeServiceImpl", StringBuilderCache.release(sb3));
            if (vEBachQRCodeResultScanPicture != null) {
                result = vEBachQRCodeResultScanPicture.getResult();
            } else {
                result = null;
            }
            return result;
        } finally {
            bitmapCopy.recycle();
        }
    }
}
