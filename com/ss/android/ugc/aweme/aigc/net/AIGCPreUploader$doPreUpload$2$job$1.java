package com.ss.android.ugc.aweme.aigc.net;

import X.C0GYD;
import X.C1G59;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Arrays;
import java.util.List;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.aigc.net.AIGCPreUploader$doPreUpload$2$job$1", f = "AIGCPreUploader.kt", i = {}, l = {64, 68}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AIGCPreUploader$doPreUpload$2$job$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C0GYD $aigcPreloadTask;
    public final /* synthetic */ String $creationId;
    public final /* synthetic */ Effect $effect;
    public final /* synthetic */ String $scene;
    public final /* synthetic */ List<String> $uploadFileList;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCPreUploader$doPreUpload$2$job$1(List<String> list, String str, Effect effect, String str2, C0GYD c0gyd, Continuation<? super AIGCPreUploader$doPreUpload$2$job$1> continuation) {
        super(2, continuation);
        this.$uploadFileList = list;
        this.$creationId = str;
        this.$effect = effect;
        this.$scene = str2;
        this.$aigcPreloadTask = c0gyd;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCPreUploader$doPreUpload$2$job$1(this.$uploadFileList, this.$creationId, this.$effect, this.$scene, this.$aigcPreloadTask, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ResultKt.throwOnFailure(obj);
                    Object[] objArr = (Object[]) obj;
                    ToolsLogBusiness.AigcCore aigcCore = ToolsLogBusiness.AigcCore.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("pre-upload result: ");
                    String string = Arrays.toString(objArr);
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    sb.append(string);
                    sb.append(' ');
                    C1G59.LJIILIIL(aigcCore, StringBuilderCache.release(sb));
                    C0GYD c0gyd = this.$aigcPreloadTask;
                    c0gyd.LIZLLL = ArraysKt___ArraysJvmKt.asList(objArr);
                    c0gyd.LIZJ = SystemClock.uptimeMillis();
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        } else {
            ResultKt.throwOnFailure(obj);
            C1G59.LJIILIIL(ToolsLogBusiness.AigcCore.INSTANCE, "pre-upload adjustImageSize");
            AIGCPreUploader aIGCPreUploader = AIGCPreUploader.LIZ;
            List<String> list = this.$uploadFileList;
            String str = this.$creationId;
            Effect effect = this.$effect;
            this.label = 1;
            obj = aIGCPreUploader.LIZ(list, str, effect, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        C1G59.LJIILIIL(ToolsLogBusiness.AigcCore.INSTANCE, "pre-upload doPreUploadImpl");
        AIGCPreUploader aIGCPreUploader2 = AIGCPreUploader.LIZ;
        String str2 = this.$scene;
        this.label = 2;
        obj = aIGCPreUploader2.LIZJ(str2, (List) obj, this);
        if (obj == coroutine_suspended) {
            return coroutine_suspended;
        }
        Object[] objArr2 = (Object[]) obj;
        ToolsLogBusiness.AigcCore aigcCore2 = ToolsLogBusiness.AigcCore.INSTANCE;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("pre-upload result: ");
        String string2 = Arrays.toString(objArr2);
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        sb2.append(string2);
        sb2.append(' ');
        C1G59.LJIILIIL(aigcCore2, StringBuilderCache.release(sb2));
        C0GYD c0gyd2 = this.$aigcPreloadTask;
        c0gyd2.LIZLLL = ArraysKt___ArraysJvmKt.asList(objArr2);
        c0gyd2.LIZJ = SystemClock.uptimeMillis();
        return Unit.INSTANCE;
    }
}
