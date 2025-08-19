package com.bytedance.caijing.sdk.infra.base.impl.imagex;

import android.content.Context;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.api.env.CJHostService;
import com.bytedance.caijing.sdk.infra.base.api.env.INetEnv;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ttcjpaysdk.code.skm.api.depend.imagex.AuthTokenConfig;
import com.bytedance.ttcjpaysdk.code.skm.api.depend.imagex.ImageXConfig;
import com.bytedance.ttcjpaysdk.code.skm.api.depend.imagex.ImageXService;
import com.bytedance.ttcjpaysdk.code.skm.api.depend.imagex.ImageXUploadResultCallback;
import com.ss.bduploader.BDImageXUploader;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ImageXServiceImpl implements ImageXService {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(100));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(219));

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

    /* JADX WARN: Type inference failed for: r0v22, types: [com.bytedance.caijing.sdk.infra.base.impl.imagex.ImageXServiceImpl$uploadImg$uploader$1$1] */
    @Override // com.bytedance.ttcjpaysdk.code.skm.api.depend.imagex.ImageXService
    public final void uploadImg(Context context, List<byte[]> byteImgList, ImageXConfig config, final ImageXUploadResultCallback callback) {
        boolean z;
        INetEnv netEnvHelper;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(byteImgList, "byteImgList");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(callback, "callback");
        final BDImageXUploader bDImageXUploader = new BDImageXUploader();
        bDImageXUploader.setFileData(byteImgList.size(), (byte[][]) byteImgList.toArray(new byte[0][]));
        AuthTokenConfig authTokenConfig = config.LIZJ;
        bDImageXUploader.setTopAccessKey(authTokenConfig.LIZ);
        bDImageXUploader.setTopSecretKey(authTokenConfig.LIZIZ);
        bDImageXUploader.setTopSessionToken(authTokenConfig.LIZJ);
        bDImageXUploader.setServiceID(authTokenConfig.LIZLLL);
        bDImageXUploader.setNetworkType(403, 0);
        bDImageXUploader.setNetworkType(404, 1);
        if (config.LIZ.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        bDImageXUploader.setUploadDomain((String) KtSafeMethodExtensionKt.tf(z, "imagex.bytedanceapi.com", config.LIZ));
        bDImageXUploader.setFileStoreKeys(1, new String[]{config.LIZIZ});
        CJHostService cJHostService = (CJHostService) this.b.getValue();
        if (cJHostService != null && (netEnvHelper = cJHostService.getNetEnvHelper()) != null && netEnvHelper.isBoe()) {
            bDImageXUploader.setOpenBoe(true);
            bDImageXUploader.setUploadDomain("staging-openapi-boe.byted.org");
        }
        bDImageXUploader.setListener(new ImageXUploadListenerWrapper(context, new ImageXUploadResultCallback() { // from class: com.bytedance.caijing.sdk.infra.base.impl.imagex.ImageXServiceImpl$uploadImg$uploader$1$1
            @Override // com.bytedance.ttcjpaysdk.code.skm.api.depend.imagex.ImageXUploadResultCallback
            public final void onComplete() {
                ALogService aLogService = (ALogService) this.LIZ.a.getValue();
                if (aLogService != null) {
                    aLogService.i("ImageXServiceImpl", "onComplete");
                }
                callback.onComplete();
                bDImageXUploader.close();
            }

            @Override // com.bytedance.ttcjpaysdk.code.skm.api.depend.imagex.ImageXUploadResultCallback
            public final void onSuccess(String imgKey) {
                Intrinsics.checkNotNullParameter(imgKey, "imgKey");
                ImageXServiceImpl imageXServiceImpl = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onSuccess: imgKey=");
                sb.append(imgKey);
                String strRelease = StringBuilderCache.release(sb);
                ALogService aLogService = (ALogService) imageXServiceImpl.a.getValue();
                if (aLogService != null) {
                    aLogService.i("ImageXServiceImpl", strRelease);
                }
                callback.onSuccess(imgKey);
            }

            @Override // com.bytedance.ttcjpaysdk.code.skm.api.depend.imagex.ImageXUploadResultCallback
            public final void onFail(String imgKey, int i) {
                Intrinsics.checkNotNullParameter(imgKey, "imgKey");
                ImageXServiceImpl imageXServiceImpl = this.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onFail: imgKey=");
                sb.append(imgKey);
                sb.append(", errCode=");
                sb.append(i);
                String strRelease = StringBuilderCache.release(sb);
                ALogService aLogService = (ALogService) imageXServiceImpl.a.getValue();
                if (aLogService != null) {
                    aLogService.i("ImageXServiceImpl", strRelease);
                }
                callback.onFail(imgKey, i);
            }
        }));
        bDImageXUploader.start();
    }
}
