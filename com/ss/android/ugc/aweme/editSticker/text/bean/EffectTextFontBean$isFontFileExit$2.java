package com.ss.android.ugc.aweme.editSticker.text.bean;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.editSticker.effectPlatform.EffectExtKt;
import java.io.File;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.editSticker.text.bean.EffectTextFontBean$isFontFileExit$2", f = "EffectTextBean.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes10.dex */
public final class EffectTextFontBean$isFontFileExit$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Boolean>, Object> {
    public int label;
    public final /* synthetic */ EffectTextFontBean this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EffectTextFontBean$isFontFileExit$2(EffectTextFontBean effectTextFontBean, Continuation<? super EffectTextFontBean$isFontFileExit$2> continuation) {
        super(2, continuation);
        this.this$0 = effectTextFontBean;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new EffectTextFontBean$isFontFileExit$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Boolean> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            EffectTextFontBean effectTextFontBean = this.this$0;
            Intrinsics.checkNotNullParameter(effectTextFontBean, "<this>");
            boolean zExists = false;
            try {
                if (EffectExtKt.LIZIZ(effectTextFontBean.LIZ)) {
                    zExists = new File(effectTextFontBean.LIZJ.LIZIZ).exists();
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.edi1.tex.be.eff4", "isfonfiexiunsus", "java/lang/Exception", ProfileManager.VERSION);
            }
            return Boxing.boxBoolean(zExists);
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
