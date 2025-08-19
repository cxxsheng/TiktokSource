package com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle;

import com.ss.android.vesdk.VEUtils;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.VEUtilsExtKt$getVideoFileInfo$2", f = "VEUtilsExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class VEUtilsExtKt$getVideoFileInfo$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super VEUtils.VEVideoFileInfo>, Object> {
    public final /* synthetic */ String $videoPath;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VEUtilsExtKt$getVideoFileInfo$2(String str, Continuation<? super VEUtilsExtKt$getVideoFileInfo$2> continuation) {
        super(2, continuation);
        this.$videoPath = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VEUtilsExtKt$getVideoFileInfo$2(this.$videoPath, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super VEUtils.VEVideoFileInfo> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return VEUtils.getVideoFileInfo(this.$videoPath);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
