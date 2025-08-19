package com.ss.android.ugc.aweme.minigame.merge.cloudgame;

import X.C489900J2z;
import android.content.Context;
import android.net.Uri;
import com.byted.mgl.merge.base.service.protocol.media.ImageService;
import com.byted.mgl.merge.base.service.protocol.media.entity.BdpMediaEntity;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.thread.BdpThreadUtil;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.ToastUtils;
import com.minigame.merge.miniapp.cloudminigame.base.IBatManManger;
import com.ss.android.ugc.aweme.plugin.xground.player.api.function.media.CGMediaUploadListener;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.ALambdaS895S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class XGroundMediaUploadListener implements CGMediaUploadListener {
    public final BdpAppContext LIZ;

    @Override // com.ss.android.ugc.aweme.plugin.xground.player.api.function.media.CGMediaUploadListener
    public final void onUploadAlbumImage() {
        BdpLogger.d("XGroundMediaUploadListener", "onUploadAlbumImage");
        BdpThreadUtil.runOnUIThread(new Runnable() { // from class: com.ss.android.ugc.aweme.minigame.merge.cloudgame.XGroundMediaUploadListener.onUploadAlbumImage.1
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                ImageService imageService = (ImageService) XGroundMediaUploadListener.this.LIZ.getService(ImageService.class);
                final XGroundMediaUploadListener xGroundMediaUploadListener = XGroundMediaUploadListener.this;
                imageService.chooseImages(2, 1, 1, new ImageService.ResultCallback<List<? extends BdpMediaEntity>>() { // from class: com.ss.android.ugc.aweme.minigame.merge.cloudgame.XGroundMediaUploadListener.onUploadAlbumImage.1.1
                    @Override // com.byted.mgl.merge.base.service.protocol.media.ImageService.ResultCallback
                    public final void onSucceed(List<? extends BdpMediaEntity> list) {
                        final List<? extends BdpMediaEntity> result = list;
                        Intrinsics.checkNotNullParameter(result, "result");
                        BdpLogger.i("XGroundMediaUploadListener", "choose Image success");
                        final XGroundMediaUploadListener xGroundMediaUploadListener2 = xGroundMediaUploadListener;
                        BdpThreadUtil.runOnWorkIO(new Runnable() { // from class: com.ss.android.ugc.aweme.minigame.merge.cloudgame.XGroundMediaUploadListener$onUploadAlbumImage$1$1$onSucceed$1
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                File file;
                                Uri uriFromFile = null;
                                if (result.size() == 1) {
                                    file = new File(result.get(0).path);
                                } else {
                                    BdpLogger.e("XGroundMediaUploadListener", "choose Images error , result.size is not 1");
                                    ToastUtils toastUtils = ToastUtils.INSTANCE;
                                    Context applicationContext = xGroundMediaUploadListener2.LIZ.getApplicationContext().getApplicationContext();
                                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                                    toastUtils.showToast(applicationContext, "上传失败，选择图片失败", 0);
                                    file = null;
                                }
                                IBatManManger iBatManMangerLIZ = C489900J2z.LIZ();
                                if (file != null) {
                                    uriFromFile = Uri.fromFile(file);
                                }
                                iBatManMangerLIZ.LJIILJJIL(uriFromFile, new ALambdaS842S0100000_11(xGroundMediaUploadListener2, 490), new ALambdaS895S0100000_11(xGroundMediaUploadListener2, 95));
                            }
                        });
                    }

                    @Override // com.byted.mgl.merge.base.service.protocol.media.ImageService.ResultCallback
                    public final void onFailed(int i, String extraMsg) {
                        Intrinsics.checkNotNullParameter(extraMsg, "extraMsg");
                        if (i != 3) {
                            if (i != 7) {
                                if (i != 9) {
                                    if (i != 16) {
                                        BdpLogger.e("XGroundMediaUploadListener", "choose image fail, unknown error");
                                        ToastUtils toastUtils = ToastUtils.INSTANCE;
                                        Context applicationContext = xGroundMediaUploadListener.LIZ.getApplicationContext().getApplicationContext();
                                        Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                                        toastUtils.showToast(applicationContext, "上传失败", 0);
                                    } else {
                                        BdpLogger.e("XGroundMediaUploadListener", "choose image fail, system auth denied");
                                        ToastUtils toastUtils2 = ToastUtils.INSTANCE;
                                        Context applicationContext2 = xGroundMediaUploadListener.LIZ.getApplicationContext().getApplicationContext();
                                        Intrinsics.checkNotNullExpressionValue(applicationContext2, "getApplicationContext(...)");
                                        toastUtils2.showToast(applicationContext2, "上传失败，系统授权失败", 0);
                                    }
                                } else {
                                    BdpLogger.e("XGroundMediaUploadListener", "choose image fail, auth denied");
                                    ToastUtils toastUtils3 = ToastUtils.INSTANCE;
                                    Context applicationContext3 = xGroundMediaUploadListener.LIZ.getApplicationContext().getApplicationContext();
                                    Intrinsics.checkNotNullExpressionValue(applicationContext3, "getApplicationContext(...)");
                                    toastUtils3.showToast(applicationContext3, "上传失败，授权失败", 0);
                                }
                            } else {
                                BdpLogger.e("XGroundMediaUploadListener", "choose image fail, user cancel");
                                ToastUtils toastUtils4 = ToastUtils.INSTANCE;
                                Context applicationContext4 = xGroundMediaUploadListener.LIZ.getApplicationContext().getApplicationContext();
                                Intrinsics.checkNotNullExpressionValue(applicationContext4, "getApplicationContext(...)");
                                toastUtils4.showToast(applicationContext4, "上传失败，用户取消", 0);
                            }
                        } else {
                            BdpLogger.e("XGroundMediaUploadListener", "choose image fail, internal error");
                            ToastUtils toastUtils5 = ToastUtils.INSTANCE;
                            Context applicationContext5 = xGroundMediaUploadListener.LIZ.getApplicationContext().getApplicationContext();
                            Intrinsics.checkNotNullExpressionValue(applicationContext5, "getApplicationContext(...)");
                            toastUtils5.showToast(applicationContext5, "上传失败，选择图片错误", 0);
                        }
                        C489900J2z.LIZ().LJIILJJIL(null, new ALambdaS842S0100000_11(xGroundMediaUploadListener, 489), new ALambdaS895S0100000_11(xGroundMediaUploadListener, 94));
                    }
                });
            }
        });
    }

    public XGroundMediaUploadListener(BdpAppContext context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
    }
}
