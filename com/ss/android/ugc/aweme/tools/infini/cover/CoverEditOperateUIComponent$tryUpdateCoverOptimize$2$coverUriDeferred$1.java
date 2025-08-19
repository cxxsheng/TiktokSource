package com.ss.android.ugc.aweme.tools.infini.cover;

import X.C548080LUt;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.infini.cover.CoverEditOperateUIComponent$tryUpdateCoverOptimize$2$coverUriDeferred$1", f = "CoverEditOperateUIComponent.kt", i = {}, l = {1222}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes45.dex */
public final class CoverEditOperateUIComponent$tryUpdateCoverOptimize$2$coverUriDeferred$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Result<? extends String>>, Object> {
    public final /* synthetic */ String $coverPath;
    public int label;
    public final /* synthetic */ CoverEditOperateUIComponent this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoverEditOperateUIComponent$tryUpdateCoverOptimize$2$coverUriDeferred$1(String str, CoverEditOperateUIComponent coverEditOperateUIComponent, Continuation<? super CoverEditOperateUIComponent$tryUpdateCoverOptimize$2$coverUriDeferred$1> continuation) {
        super(2, continuation);
        this.$coverPath = str;
        this.this$0 = coverEditOperateUIComponent;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CoverEditOperateUIComponent$tryUpdateCoverOptimize$2$coverUriDeferred$1(this.$coverPath, this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(CoroutineScope coroutineScope, Continuation<? super Result<? extends String>> continuation) {
        return invoke2(coroutineScope, (Continuation<? super Result<String>>) continuation);
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final Object invoke2(CoroutineScope coroutineScope, Continuation<? super Result<String>> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object objLIZ;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(obj);
                objLIZ = ((Result) obj).m1875unboximpl();
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            C548080LUt c548080LUt = C548080LUt.LIZ;
            String str = this.$coverPath;
            LifecycleCoroutineScope lifecycleScope = LifecycleOwnerKt.getLifecycleScope(this.this$0);
            this.label = 1;
            objLIZ = c548080LUt.LIZ(lifecycleScope, str, this);
            if (objLIZ == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        return Result.m1865boximpl(objLIZ);
    }
}
