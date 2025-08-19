package com.bytedance.caijing.sdk.infra.base.impl.imagex;

import O.O;
import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.GlobalProxyLancet;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttcjpaysdk.code.skm.api.depend.imagex.ImageXUploadResultCallback;
import com.ss.bduploader.BDImageXInfo;
import com.ss.bduploader.BDImageXUploaderListener;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ImageXUploadListenerWrapper implements BDImageXUploaderListener {
    public final Context LIZ;
    public final ImageXUploadResultCallback LIZIZ;
    public final String LIZJ;
    public final Lazy LIZLLL;

    public ImageXUploadListenerWrapper(Context context, ImageXServiceImpl$uploadImg$uploader$1$1 callback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ = context;
        this.LIZIZ = callback;
        this.LIZJ = "ImageXUploadListenerWrapper";
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(101));
    }

    @Override // com.ss.bduploader.BDImageXUploaderListener
    public final int imageXUploadCheckNetState(int i, int i2) {
        try {
            Object systemService = this.LIZ.getSystemService("connectivity");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
            NetworkInfo networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo((ConnectivityManager) systemService);
            if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo != null) {
                if (networkInfoCom_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo.isAvailable()) {
                    return 1;
                }
                return 0;
            }
            return 0;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.cai.sd.inf1.ba.im.ima2.ima77", "isnetava", "java/lang/Exception", ProfileManager.VERSION);
            ALogService aLogService = (ALogService) this.LIZLLL.getValue();
            if (aLogService != null) {
                aLogService.e(this.LIZJ, O.C("ex.msg=", e.getMessage()));
                return 0;
            }
            return 0;
        }
    }

    @Override // com.ss.bduploader.BDImageXUploaderListener
    public final void onLog(int i, int i2, String str) {
        ALogService aLogService = (ALogService) this.LIZLLL.getValue();
        if (aLogService != null) {
            String str2 = this.LIZJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onLog: what=");
            sb.append(i);
            sb.append(", code=");
            sb.append(i2);
            sb.append(", info=");
            sb.append(str);
            aLogService.i(str2, StringBuilderCache.release(sb));
        }
    }

    @Override // com.ss.bduploader.BDImageXUploaderListener
    public final void onNotify(int i, long j, BDImageXInfo bDImageXInfo) {
        String str;
        if (bDImageXInfo == null || (str = bDImageXInfo.mImageTosKey) == null) {
            str = "";
        }
        if (i != 0) {
            if (i != 6) {
                if (i == 7) {
                    this.LIZIZ.onFail(str, (int) j);
                    return;
                }
                return;
            } else if (str.length() > 0) {
                this.LIZIZ.onSuccess(str);
                return;
            } else {
                this.LIZIZ.onFail(str, (int) j);
                return;
            }
        }
        this.LIZIZ.onComplete();
    }
}
