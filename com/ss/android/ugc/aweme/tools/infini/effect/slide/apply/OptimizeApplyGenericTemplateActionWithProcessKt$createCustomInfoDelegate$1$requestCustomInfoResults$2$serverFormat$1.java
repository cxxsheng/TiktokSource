package com.ss.android.ugc.aweme.tools.infini.effect.slide.apply;

import X.C545170LJo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.creationkit.jni.NPCustomInfoResource;
import com.bytedance.creationkit.jni.NPCustomSlotInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.CKTemplateServerFormatInfoHandler;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.effect.slide.apply.OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$requestCustomInfoResults$2$serverFormat$1", f = "OptimizeApplyGenericTemplateActionWithProcess.kt", i = {}, l = {903}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$requestCustomInfoResults$2$serverFormat$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super List<? extends NPCustomInfoResource>>, Object> {
    public final /* synthetic */ List<NPCustomSlotInfo> $serverFormatInfos;
    public int label;
    public final /* synthetic */ OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$requestCustomInfoResults$2$serverFormat$1(OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1 optimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1, List<? extends NPCustomSlotInfo> list, Continuation<? super OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$requestCustomInfoResults$2$serverFormat$1> continuation) {
        super(2, continuation);
        this.this$0 = optimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1;
        this.$serverFormatInfos = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$requestCustomInfoResults$2$serverFormat$1(this.this$0, this.$serverFormatInfos, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super List<? extends NPCustomInfoResource>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objCreateFailure;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            } else {
                ResultKt.throwOnFailure(obj);
                OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1 optimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1 = this.this$0;
                List<NPCustomSlotInfo> list = this.$serverFormatInfos;
                CKTemplateServerFormatInfoHandler cKTemplateServerFormatInfoHandler = (CKTemplateServerFormatInfoHandler) optimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1.LIZJ.getValue();
                this.label = 1;
                obj = cKTemplateServerFormatInfoHandler.LIZ(list, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            objCreateFailure = (List) obj;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.t.inf.ef.sli9.app30.OptimizeApplyGenericTemplateActionWithProcessKt$createCustomInfoDelegate$1$requestCustomInfoResults$2$serverFormat$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("【requestServerFormatInfoResults】 onFailure ");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            sb.append('}');
            C545170LJo.LIZ(StringBuilderCache.release(sb));
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            return null;
        }
        return objCreateFailure;
    }
}
