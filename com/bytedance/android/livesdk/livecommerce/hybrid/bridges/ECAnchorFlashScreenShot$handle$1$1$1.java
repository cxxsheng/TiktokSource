package com.bytedance.android.livesdk.livecommerce.hybrid.bridges;

import com.bytedance.android.ec.host.api.hybrid.ECBaseBridgeMethod;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.livesdk.livecommerce.utils.FileUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;
import java.net.URI;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONException;
import org.json.JSONObject;

@DebugMetadata(c = "com.bytedance.android.livesdk.livecommerce.hybrid.bridges.ECAnchorFlashScreenShot$handle$1$1$1", f = "ECAnchorFlashScreenShot.kt", i = {}, l = {32}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes53.dex */
public final class ECAnchorFlashScreenShot$handle$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $filePath;
    public final /* synthetic */ ECBaseBridgeMethod.IReturn $iReturn;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECAnchorFlashScreenShot$handle$1$1$1(String str, ECBaseBridgeMethod.IReturn iReturn, Continuation<? super ECAnchorFlashScreenShot$handle$1$1$1> continuation) {
        super(2, continuation);
        this.$filePath = str;
        this.$iReturn = iReturn;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new ECAnchorFlashScreenShot$handle$1$1$1(this.$filePath, this.$iReturn, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) throws JSONException {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            File file = new File(new URI(this.$filePath));
            this.label = 1;
            obj = FileUtils.LIZIZ(file, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        String str = (String) obj;
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag("ECAnchorFlashScreenShot");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("base64Str = ");
        sb.append(str);
        eCLoggerTag.d(StringBuilderCache.release(sb));
        if (str != null && str.length() != 0) {
            ECBaseBridgeMethod.IReturn iReturn = this.$iReturn;
            JSONObject jSONObject = new JSONObject();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("data:image/jpeg;base64,");
            sb2.append(str);
            jSONObject.put("img", StringBuilderCache.release(sb2));
            iReturn.onSuccess(jSONObject);
        } else {
            ILogger.DefaultImpls.e$default(eCLogService.tag("ECAnchorFlashScreenShot"), "base64Str is empty", null, 2, null);
        }
        return Unit.INSTANCE;
    }
}
