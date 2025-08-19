package com.bytedance.ies.ugc.aweme.evil.view.css;

import X.C1528710pm6;
import X.C1873190yji;
import X.InterfaceC838600WoJ;
import com.bytedance.ies.ugc.aweme.evil.engine.Type;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.evil.view.css.FontManager$loadTypeface$1$loaderData$1", f = "FontManager.kt", i = {}, l = {60}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class FontManager$loadTypeface$1$loaderData$1 extends SuspendLambda implements Function1<Continuation<? super C1528710pm6>, Object> {
    public int label;
    public final /* synthetic */ FontManager$loadTypeface$1 this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FontManager$loadTypeface$1$loaderData$1(FontManager$loadTypeface$1 fontManager$loadTypeface$1, Continuation continuation) {
        super(1, continuation);
        this.this$0 = fontManager$loadTypeface$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Continuation<?> completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        return new FontManager$loadTypeface$1$loaderData$1(this.this$0, completion);
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Continuation<? super C1528710pm6> continuation) {
        return ((BaseContinuationImpl) create(continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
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
            InterfaceC838600WoJ interfaceC838600WoJ = C1873190yji.LIZ;
            if (interfaceC838600WoJ != null) {
                String str = this.this$0.$uri;
                Type type = Type.FONT;
                this.label = 1;
                obj = interfaceC838600WoJ.LIZIZ(str, type, this);
                if (obj == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                return null;
            }
        }
        return obj;
    }
}
