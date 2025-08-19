package io.github.alexzhirkevich.compottie;

import X.C0EV2;
import X.C0EV9;
import X.InterfaceC376370EiW;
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

@DebugMetadata(c = "io.github.alexzhirkevich.compottie.LottiePainterKt$rememberLottiePainter$1$1", f = "LottiePainter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes54.dex */
public final class LottiePainterKt$rememberLottiePainter$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $applyOpacityToLayers;
    public final /* synthetic */ boolean $clipTextToBoundingBoxes;
    public final /* synthetic */ boolean $clipToCompositionBounds;
    public final /* synthetic */ boolean $enableExpressions;
    public final /* synthetic */ boolean $enableMergePaths;
    public final /* synthetic */ InterfaceC376370EiW $fontFamilyResolver;
    public final /* synthetic */ C0EV9<LottiePainter> $painter$delegate;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LottiePainterKt$rememberLottiePainter$1$1(C0EV9<LottiePainter> c0ev9, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, InterfaceC376370EiW interfaceC376370EiW, Continuation<? super LottiePainterKt$rememberLottiePainter$1$1> continuation) {
        super(2, continuation);
        this.$painter$delegate = c0ev9;
        this.$enableMergePaths = z;
        this.$enableExpressions = z2;
        this.$applyOpacityToLayers = z3;
        this.$clipToCompositionBounds = z4;
        this.$clipTextToBoundingBoxes = z5;
        this.$fontFamilyResolver = interfaceC376370EiW;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LottiePainterKt$rememberLottiePainter$1$1(this.$painter$delegate, this.$enableMergePaths, this.$enableExpressions, this.$applyOpacityToLayers, this.$clipToCompositionBounds, this.$clipTextToBoundingBoxes, this.$fontFamilyResolver, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            LottiePainter value = this.$painter$delegate.getValue();
            if (value != null) {
                boolean z = this.$enableMergePaths;
                boolean z2 = this.$enableExpressions;
                boolean z3 = this.$applyOpacityToLayers;
                boolean z4 = this.$clipToCompositionBounds;
                boolean z5 = this.$clipTextToBoundingBoxes;
                InterfaceC376370EiW interfaceC376370EiW = this.$fontFamilyResolver;
                value.f14262m.LJIIIZ.setValue(Boolean.valueOf(z));
                value.f14262m.LJIIJ.setValue(Boolean.valueOf(z2));
                value.f14262m.LJIIIIZZ.setValue(Boolean.valueOf(z3));
                value.f14262m.LJFF.setValue(Boolean.valueOf(z4));
                value.f14262m.LJI.setValue(Boolean.valueOf(z5));
                Intrinsics.checkNotNullParameter(interfaceC376370EiW, "<set-?>");
                C0EV2 c0ev2 = value.f14262m;
                c0ev2.getClass();
                c0ev2.LJII.setValue(interfaceC376370EiW);
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
