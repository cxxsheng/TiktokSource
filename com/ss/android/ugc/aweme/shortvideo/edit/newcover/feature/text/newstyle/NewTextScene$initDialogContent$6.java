package com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.newstyle;

import X.AbstractC1371610lgi;
import X.C0T36;
import X.C1371290lgC;
import X.C1371380lgL;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextManager;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.EffectTextViewModel;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;

@DebugMetadata(c = "com.ss.android.ugc.aweme.shortvideo.edit.newcover.feature.text.newstyle.NewTextScene$initDialogContent$6", f = "NewTextScene.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes24.dex */
public final class NewTextScene$initDialogContent$6 extends SuspendLambda implements Function2<C1371380lgL, Continuation<? super Unit>, Object> {
    public final /* synthetic */ C1371290lgC $selectFontLayout;
    public /* synthetic */ Object L$0;
    public int label;
    public final /* synthetic */ NewTextScene this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewTextScene$initDialogContent$6(NewTextScene newTextScene, C1371290lgC c1371290lgC, Continuation<? super NewTextScene$initDialogContent$6> continuation) {
        super(2, continuation);
        this.this$0 = newTextScene;
        this.$selectFontLayout = c1371290lgC;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        NewTextScene$initDialogContent$6 newTextScene$initDialogContent$6 = new NewTextScene$initDialogContent$6(this.this$0, this.$selectFontLayout, continuation);
        newTextScene$initDialogContent$6.L$0 = obj;
        return newTextScene$initDialogContent$6;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C1371380lgL c1371380lgL, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c1371380lgL, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        EffectTextViewModel effectTextViewModel;
        MutableLiveData<AbstractC1371610lgi> mutableLiveData;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C1371380lgL c1371380lgL = (C1371380lgL) this.L$0;
            EffectTextManager effectTextManager = this.this$0.n;
            if (effectTextManager != null && (effectTextViewModel = effectTextManager.c) != null && (mutableLiveData = effectTextViewModel.j) != null && mutableLiveData.getValue() != null) {
                C0T36.LJIIIIZZ().LJIJ(3, c1371380lgL.LJ);
                C1371290lgC c1371290lgC = this.$selectFontLayout;
                if (c1371290lgC != null) {
                    c1371290lgC.LJFF();
                }
            } else {
                this.this$0.LLJJIJIIJIL(false);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
