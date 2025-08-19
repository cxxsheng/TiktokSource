package com.ss.android.ugc.aweme.im.business.desktopfriendpage.edit;

import X.C20553215Nv;
import X.C552320Led;
import X.C552500Lev;
import X.InterfaceC555310LjS;
import android.content.Context;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS538S0200000_13;
import kotlinx.coroutines.CoroutineScope;

@DebugMetadata(c = "com.ss.android.ugc.aweme.im.business.desktopfriendpage.edit.IMWidgetEditFragment$updatePetWidgetPreviewView$1$1$1", f = "IMWidgetEditFragment.kt", i = {0}, l = {157}, m = "invokeSuspend", n = {"$this$launch"}, s = {"L$0"})
/* loaded from: classes6.dex */
public final class IMWidgetEditFragment$updatePetWidgetPreviewView$1$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ Context $it;
    public final /* synthetic */ C552500Lev $widgetData;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ C552320Led this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public IMWidgetEditFragment$updatePetWidgetPreviewView$1$1$1(C552500Lev c552500Lev, Context context, C552320Led c552320Led, Continuation<? super IMWidgetEditFragment$updatePetWidgetPreviewView$1$1$1> continuation) {
        super(2, continuation);
        this.$widgetData = c552500Lev;
        this.$it = context;
        this.this$0 = c552320Led;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        IMWidgetEditFragment$updatePetWidgetPreviewView$1$1$1 iMWidgetEditFragment$updatePetWidgetPreviewView$1$1$1 = new IMWidgetEditFragment$updatePetWidgetPreviewView$1$1$1(this.$widgetData, this.$it, this.this$0, continuation);
        iMWidgetEditFragment$updatePetWidgetPreviewView$1$1$1.L$0 = obj;
        return iMWidgetEditFragment$updatePetWidgetPreviewView$1$1$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object obj2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                obj2 = this.L$0;
                ResultKt.throwOnFailure(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(obj);
            obj2 = this.L$0;
            InterfaceC555310LjS interfaceC555310LjSLJJIII = C20553215Nv.LIZIZ.LJJIII();
            C552500Lev c552500Lev = this.$widgetData;
            Context context = this.$it;
            this.L$0 = obj2;
            this.label = 1;
            if (interfaceC555310LjSLJJIII.LJIILIIL(c552500Lev, context, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        MapModeKtxKt.runOnUiThread(obj2, 0L, new ALambdaS538S0200000_13(this.this$0, this.$widgetData, 32));
        return Unit.INSTANCE;
    }
}
