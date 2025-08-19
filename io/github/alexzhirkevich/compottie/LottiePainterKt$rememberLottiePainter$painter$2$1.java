package io.github.alexzhirkevich.compottie;

import X.AnonymousClass0974;
import X.C094S;
import X.C0EUW;
import X.C0EV8;
import X.C0EV9;
import X.C0EVA;
import X.C0EVB;
import X.InterfaceC376370EiW;
import com.GlobalProxyLancet;
import java.util.List;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KFunction;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Deferred;

@DebugMetadata(c = "io.github.alexzhirkevich.compottie.LottiePainterKt$rememberLottiePainter$painter$2$1", f = "LottiePainter.kt", i = {0}, l = {112, 113}, m = "invokeSuspend", n = {"fonts"}, s = {"L$0"})
/* loaded from: classes54.dex */
public final class LottiePainterKt$rememberLottiePainter$painter$2$1 extends SuspendLambda implements Function2<C094S<LottiePainter>, Continuation<? super Unit>, Object> {
    public final /* synthetic */ boolean $applyOpacityToLayers;
    public final /* synthetic */ C0EV8 $assetsManager;
    public final /* synthetic */ boolean $clipTextToBoundingBoxes;
    public final /* synthetic */ boolean $clipToCompositionBounds;
    public final /* synthetic */ LottieComposition $composition;
    public final /* synthetic */ boolean $copy;
    public final /* synthetic */ C0EUW $dp;
    public final /* synthetic */ boolean $enableExpressions;
    public final /* synthetic */ boolean $enableMergePaths;
    public final /* synthetic */ boolean $enableTextGrouping;
    public final /* synthetic */ InterfaceC376370EiW $fontFamilyResolver;
    public final /* synthetic */ C0EVB $fontManager;
    public final /* synthetic */ C0EV9<Function0<Float>> $updatedProgress$delegate;
    public /* synthetic */ Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LottiePainterKt$rememberLottiePainter$painter$2$1(LottieComposition lottieComposition, boolean z, C0EUW c0euw, InterfaceC376370EiW interfaceC376370EiW, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, C0EV8 c0ev8, C0EVB c0evb, C0EV9<? extends Function0<Float>> c0ev9, Continuation<? super LottiePainterKt$rememberLottiePainter$painter$2$1> continuation) {
        super(2, continuation);
        this.$composition = lottieComposition;
        this.$copy = z;
        this.$dp = c0euw;
        this.$fontFamilyResolver = interfaceC376370EiW;
        this.$applyOpacityToLayers = z2;
        this.$clipTextToBoundingBoxes = z3;
        this.$enableTextGrouping = z4;
        this.$clipToCompositionBounds = z5;
        this.$enableMergePaths = z6;
        this.$enableExpressions = z7;
        this.$assetsManager = c0ev8;
        this.$fontManager = c0evb;
        this.$updatedProgress$delegate = c0ev9;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        LottiePainterKt$rememberLottiePainter$painter$2$1 lottiePainterKt$rememberLottiePainter$painter$2$1 = new LottiePainterKt$rememberLottiePainter$painter$2$1(this.$composition, this.$copy, this.$dp, this.$fontFamilyResolver, this.$applyOpacityToLayers, this.$clipTextToBoundingBoxes, this.$enableTextGrouping, this.$clipToCompositionBounds, this.$enableMergePaths, this.$enableExpressions, this.$assetsManager, this.$fontManager, this.$updatedProgress$delegate, continuation);
        lottiePainterKt$rememberLottiePainter$painter$2$1.L$0 = obj;
        return lottiePainterKt$rememberLottiePainter$painter$2$1;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(C094S<LottiePainter> c094s, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(c094s, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    /* renamed from: io.github.alexzhirkevich.compottie.LottiePainterKt$rememberLottiePainter$painter$2$1$1, reason: invalid class name */
    /* loaded from: classes52.dex */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function0<Float> {
        public AnonymousClass1(Object obj) {
            super(0, obj, Function0.class, "invoke", "invoke()Ljava/lang/Object;", 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        public final Float invoke() {
            return (Float) ((Function0) this.receiver).invoke();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v5, types: [X.0974] */
    /* JADX WARN: Type inference failed for: r2v7, types: [X.0974] */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Deferred deferredAsync$default;
        LottieComposition lottieCompositionLIZ;
        KFunction anonymousClass1;
        C094S c094s;
        List list;
        C094S c094s2;
        Object objAwait = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ?? r2 = (AnonymousClass0974) this.L$3;
                    list = (List) this.L$2;
                    anonymousClass1 = (KFunction) this.L$1;
                    lottieCompositionLIZ = (LottieComposition) this.L$0;
                    ResultKt.throwOnFailure(objAwait);
                    c094s2 = r2;
                    c094s2.setValue(new LottiePainter(lottieCompositionLIZ, (Function0) anonymousClass1, list, (Map) objAwait, this.$dp, this.$fontFamilyResolver, this.$applyOpacityToLayers, this.$clipTextToBoundingBoxes, this.$enableTextGrouping, this.$clipToCompositionBounds, this.$enableMergePaths, this.$enableExpressions));
                    return Unit.INSTANCE;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ?? r22 = (AnonymousClass0974) this.L$3;
            anonymousClass1 = (KFunction) this.L$2;
            lottieCompositionLIZ = (LottieComposition) this.L$1;
            deferredAsync$default = (Deferred) this.L$0;
            ResultKt.throwOnFailure(objAwait);
            c094s = r22;
        } else {
            ResultKt.throwOnFailure(objAwait);
            C094S c094s3 = (C094S) this.L$0;
            if (this.$composition != null) {
                Intrinsics.checkNotNullParameter(C0EVA.LIZ, "<this>");
                Deferred deferredAsync$default2 = BuildersKt__Builders_commonKt.async$default(c094s3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LottiePainterKt$rememberLottiePainter$painter$2$1$assets$1(this.$composition, this.$assetsManager, this.$copy, null), 2, null);
                deferredAsync$default = BuildersKt__Builders_commonKt.async$default(c094s3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LottiePainterKt$rememberLottiePainter$painter$2$1$fonts$1(this.$composition, this.$fontManager, null), 2, null);
                if (this.$copy) {
                    lottieCompositionLIZ = this.$composition.LIZ();
                } else {
                    lottieCompositionLIZ = this.$composition;
                }
                anonymousClass1 = new AnonymousClass1(this.$updatedProgress$delegate.getValue());
                this.L$0 = deferredAsync$default;
                this.L$1 = lottieCompositionLIZ;
                this.L$2 = anonymousClass1;
                this.L$3 = c094s3;
                this.label = 1;
                objAwait = deferredAsync$default2.await(this);
                c094s = c094s3;
                if (objAwait == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            return Unit.INSTANCE;
        }
        list = (List) objAwait;
        this.L$0 = lottieCompositionLIZ;
        this.L$1 = anonymousClass1;
        this.L$2 = list;
        this.L$3 = c094s;
        this.label = 2;
        objAwait = deferredAsync$default.await(this);
        c094s2 = c094s;
        if (objAwait == coroutine_suspended) {
            return coroutine_suspended;
        }
        c094s2.setValue(new LottiePainter(lottieCompositionLIZ, (Function0) anonymousClass1, list, (Map) objAwait, this.$dp, this.$fontFamilyResolver, this.$applyOpacityToLayers, this.$clipTextToBoundingBoxes, this.$enableTextGrouping, this.$clipToCompositionBounds, this.$enableMergePaths, this.$enableExpressions));
        return Unit.INSTANCE;
    }
}
