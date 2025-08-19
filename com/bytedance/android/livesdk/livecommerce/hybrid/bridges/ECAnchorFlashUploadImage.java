package com.bytedance.android.livesdk.livecommerce.hybrid.bridges;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.livesdk.livecommerce.room.controller.ControllerCenter;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ECAnchorFlashUploadImage extends ECBaseBridgeMethod {
    public final String a = "ec.AnchorFlashUploadImage";
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(251));

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.ec.model.hybrid.IECBridgeMethod
    public final String getName() {
        return this.a;
    }

    @Override // com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod
    public final void handle(JSONObject params, ECBaseBridgeMethod.IReturn iReturn) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(iReturn, "iReturn");
        String strOptString = params.optString("imgData");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        String strReplaceFirst = ((Regex) this.b.getValue()).replaceFirst(strOptString, "");
        ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("ECAnchorFlashUploadImage");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("base64Str = ");
        sb.append(strReplaceFirst);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        try {
            objCreateFailure = BuildersKt__Builders_commonKt.launch$default(ControllerCenter.LJII(params.optString("roomID"), params.optString("roomUniqueKey")).LJIILL(), null, null, new ECAnchorFlashUploadImage$handle$1$1(strReplaceFirst, iReturn, null), 3, null);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.hy.bri.ECAnchorFlashUploadImage", "h", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag("ECAnchorFlashUploadImage"), "error", null, 2, null);
        }
    }
}
