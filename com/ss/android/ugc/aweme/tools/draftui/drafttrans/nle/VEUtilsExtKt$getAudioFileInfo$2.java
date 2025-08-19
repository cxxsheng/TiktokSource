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

@DebugMetadata(c = "com.ss.android.ugc.aweme.tools.draftui.drafttrans.nle.VEUtilsExtKt$getAudioFileInfo$2", f = "VEUtilsExt.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class VEUtilsExtKt$getAudioFileInfo$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super VEUtils.VEAudioFileInfo>, Object> {
    public final /* synthetic */ String $audioPath;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VEUtilsExtKt$getAudioFileInfo$2(String str, Continuation<? super VEUtilsExtKt$getAudioFileInfo$2> continuation) {
        super(2, continuation);
        this.$audioPath = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new VEUtilsExtKt$getAudioFileInfo$2(this.$audioPath, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super VEUtils.VEAudioFileInfo> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            return VEUtils.getAudioFileInfo(this.$audioPath);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
