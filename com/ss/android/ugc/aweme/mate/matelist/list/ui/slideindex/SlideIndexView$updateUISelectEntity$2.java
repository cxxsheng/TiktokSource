package com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex;

import X.C370730EYq;
import X.C370820EYz;
import X.InterfaceC379540End;
import android.view.View;
import com.GlobalProxyLancet;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex.SlideIndexView$updateUISelectEntity$2", f = "SlideIndexView.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class SlideIndexView$updateUISelectEntity$2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public int label;
    public final /* synthetic */ SlideIndexView this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SlideIndexView$updateUISelectEntity$2(SlideIndexView slideIndexView, Continuation<? super SlideIndexView$updateUISelectEntity$2> continuation) {
        super(2, continuation);
        this.this$0 = slideIndexView;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new SlideIndexView$updateUISelectEntity$2(this.this$0, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C370820EYz c370820EYz;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            SlideIndexView slideIndexView = this.this$0;
            C370730EYq value = slideIndexView.d.getValue();
            if (value != null) {
                c370820EYz = value.LIZ;
            } else {
                c370820EYz = null;
            }
            slideIndexView.f = c370820EYz;
            int childCount = this.this$0.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this.this$0, i);
                Object tag = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag();
                Intrinsics.checkNotNull(tag, "null cannot be cast to non-null type com.ss.android.ugc.aweme.mate.matelist.list.ui.slideindex.SlideIndexEntity");
                InterfaceC379540End interfaceC379540End = ((C370820EYz) tag).LIZIZ;
                if (interfaceC379540End != null) {
                    interfaceC379540End.LIZJ(Intrinsics.areEqual(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.getTag(), this.this$0.f));
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
