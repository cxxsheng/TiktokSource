package com.ss.android.ugc.aweme.minigame_impl.merge.scanhandler;

import X.C551550LdO;
import android.net.Uri;
import com.bytedance.dux.toast.DuxToastV2;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.detail.ultra.DetailFeedScene;
import com.ss.android.ugc.aweme.qrcode.annotation.ScanHandler;
import com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler;
import com.ss.android.ugc.aweme.qrcode.handler.ScanResult;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

@ScanHandler(desc = "小游戏后台直玩内流测试扫码", owner = "yangchao.orci@bytedance.com", priority = 23000, uri = {".*://mglfeedtest.*"})
/* loaded from: classes21.dex */
public final class MicroGameFeedTestHandler extends AbstractScanResultHandler {
    @Override // com.ss.android.ugc.aweme.qrcode.handler.IScanResultHandler
    public String getMobLoadingPage() {
        return "mini_app";
    }

    @Override // com.ss.android.ugc.aweme.qrcode.handler.AbstractScanResultHandler
    public boolean doHandle(ScanResult scanResult) {
        Long longOrNull;
        Intrinsics.checkNotNullParameter(scanResult, "scanResult");
        String result = scanResult.getResult();
        if (result != null) {
            Uri uri = Uri.parse(result);
            String queryParameter = uri.getQueryParameter("expire_time");
            if (queryParameter != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(queryParameter)) != null && longOrNull.longValue() >= System.currentTimeMillis()) {
                C551550LdO.LIZ(DetailFeedScene.MINIGAME_FEED_GAME, scanResult.LIZJ.getSourceType(), new ALambdaS897S0100000_13(uri, 561));
                return true;
            }
            ThreadUtils.runOnUiThread(new Runnable() { // from class: X.03hU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    DuxToastV2.makeShowSystemToast$default(DuxToastV2.INSTANCE, AppContextManager.INSTANCE.getApplicationContext(), "二维码已过期，请重新生成后扫码", null, null, 0, false, null, false, 252, null);
                }
            });
            return true;
        }
        return false;
    }
}
