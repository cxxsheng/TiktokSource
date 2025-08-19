package com.ss.android.ugc.aweme.scanhandler;

import X.C942640aWp;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.locks.LockSupport;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;

@ScanHandler(desc = "支持二维码扫描调起拍摄页：https://bytedance.feishu.cn/docs/doccnrhWj0XX4oGrEjatzAEIF0d", owner = "brian.hu@bytedance.com", priority = 24000, uri = {"aweme://studio/create.*", "aweme://studio/task/create.*", "aweme://studio/composer.*", "aweme://stickers/detail.*", "aweme://music/detail.*", "aweme://duet/detail.*", "aweme://aweme_theme_story.*"})
/* loaded from: classes16.dex */
public final class RecordSchemaHandler extends AbstractScanResultHandler {
    public static final C942640aWp Companion = new Object() { // from class: X.0aWp
    };

    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "video_shoot_page";
    }

    /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v0, types: [T, java.lang.String] */
    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        ?? result = scanResult.getResult();
        if (result == 0 || result.length() == 0) {
            return false;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = result;
        if (StringsKt__StringsJVMKt.startsWith$default(result, "\ufeff", false, 2, null)) {
            ?? Substring = result.substring(1);
            Intrinsics.checkNotNullExpressionValue(Substring, "substring(...)");
            objectRef.element = Substring;
        }
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.0LYh
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                SmartRouter.buildRoute(AppMonitor.INSTANCE.getCurrentActivity(), objectRef.element).open();
                LockSupport.unpark(ThreadMethodProxy.getAttachThread(this.getMCurrentThread()));
            }
        });
        LockSupport.park();
        return true;
    }
}
