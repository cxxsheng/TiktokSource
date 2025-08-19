package com.ss.android.ugc.aweme.commerce.sdk.mall.view;

import X.C1027390cjW;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.OpenResultCallback;
import com.im.infra.utils.IMExtKt;
import com.im.infra.utils.IMExtKt$tryCatch$1;
import com.ss.android.agilelogger.ALog;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS102S1000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ECMallBackView$openSchemaWithStep$1 implements OpenResultCallback {
    public final /* synthetic */ String LIZ;

    @Override // com.bytedance.router.OpenResultCallback
    public final void onSuccess() {
        if (C1027390cjW.LIZ(this.LIZ)) {
            IMExtKt.LJIJJLI(new ALambdaS102S1000000_1(this.LIZ, 8), (IMExtKt$tryCatch$1) new Function1<Exception, Unit>() { // from class: com.im.infra.utils.IMExtKt$tryCatch$1
                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Exception exc) {
                    Exception e = exc;
                    Intrinsics.checkNotNullParameter(e, "e");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    return Unit.INSTANCE;
                }
            });
        }
        ALog.i("ECMallBackView", "open schema success with route tabId");
    }

    public ECMallBackView$openSchemaWithStep$1(String str) {
        this.LIZ = str;
    }

    @Override // com.bytedance.router.OpenResultCallback
    public final void onIntercept(String str) {
        ALog.i("ECMallBackView", "open schema onIntercept");
    }

    @Override // com.bytedance.router.OpenResultCallback
    public final void onMatched(String str) {
        ALog.i("ECMallBackView", "open schema onMatched");
    }

    @Override // com.bytedance.router.OpenResultCallback
    public final void onMissed(String str) {
        ALog.i("ECMallBackView", "open schema onMissed");
    }

    @Override // com.bytedance.router.OpenResultCallback
    public final void onActionResult(Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("open schema onActionResult: ");
        sb.append(obj);
        ALog.i("ECMallBackView", StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.router.OpenResultCallback
    public final void onFail(String str, String str2) {
        ALog.i("ECMallBackView", "open schema fail");
    }
}
