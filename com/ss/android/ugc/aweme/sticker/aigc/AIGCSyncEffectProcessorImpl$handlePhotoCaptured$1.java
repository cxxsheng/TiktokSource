package com.ss.android.ugc.aweme.sticker.aigc;

import X.C1G59;
import X.C540660L2f;
import android.graphics.Bitmap;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ttve.model.VEFrame;
import com.ss.android.ugc.asve.recorder.effect.IEffectController;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.sticker.aigc.AIGCSyncEffectProcessorImpl$handlePhotoCaptured$1", f = "AIGCSyncEffectProcessorImpl.kt", i = {}, l = {100}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class AIGCSyncEffectProcessorImpl$handlePhotoCaptured$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $effectId;
    public final /* synthetic */ String $key;
    public final /* synthetic */ String $photoPath;
    public int label;
    public final /* synthetic */ AIGCSyncEffectProcessorImpl this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AIGCSyncEffectProcessorImpl$handlePhotoCaptured$1(AIGCSyncEffectProcessorImpl aIGCSyncEffectProcessorImpl, String str, String str2, String str3, Continuation<? super AIGCSyncEffectProcessorImpl$handlePhotoCaptured$1> continuation) {
        super(2, continuation);
        this.this$0 = aIGCSyncEffectProcessorImpl;
        this.$key = str;
        this.$effectId = str2;
        this.$photoPath = str3;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AIGCSyncEffectProcessorImpl$handlePhotoCaptured$1(this.this$0, this.$key, this.$effectId, this.$photoPath, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Bitmap bitmap;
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
            IEffectController iEffectController = this.this$0.LIZIZ;
            String str = this.$key;
            this.label = 1;
            obj = iEffectController.getFrameByConfig(str, this);
            if (obj == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        VEFrame vEFrame = (VEFrame) obj;
        if (vEFrame != null) {
            bitmap = vEFrame.toBitmap();
        } else {
            bitmap = null;
        }
        ToolsLogBusiness.AIGCSyncEffect aIGCSyncEffect = ToolsLogBusiness.AIGCSyncEffect.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIGCSyncEffectProcessorImpl effectId: ");
        sb.append(this.$effectId);
        sb.append(", imagePath：");
        sb.append(this.$photoPath);
        C1G59.LJIILIIL(aIGCSyncEffect, StringBuilderCache.release(sb));
        C540660L2f.LJII(100, Bitmap.CompressFormat.PNG, bitmap, new File(this.$photoPath));
        return Unit.INSTANCE;
    }
}
