package com.bytedance.ies.ugc.aweme.classroom.course.video.tips;

import X.C305070Bqo;
import X.C842180Wu5;
import X.C842260WuD;
import X.C842270WuE;
import X.C843460Ww9;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.aweme.classroom.vm.base.BaseStateViewModel;
import com.ss.android.ugc.aweme.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.tips.TipVisibilityPresenter$initObserver$1$3", f = "TipVisibilityPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class TipVisibilityPresenter$initObserver$1$3 extends SuspendLambda implements Function3<C843460Ww9, Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ C842270WuE this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TipVisibilityPresenter$initObserver$1$3(C842270WuE c842270WuE, Continuation<? super TipVisibilityPresenter$initObserver$1$3> continuation) {
        super(3, continuation);
        this.this$0 = c842270WuE;
    }

    public final Object invoke(C843460Ww9 c843460Ww9, boolean z, Continuation<? super Unit> continuation) {
        TipVisibilityPresenter$initObserver$1$3 tipVisibilityPresenter$initObserver$1$3 = new TipVisibilityPresenter$initObserver$1$3(this.this$0, continuation);
        tipVisibilityPresenter$initObserver$1$3.L$0 = c843460Ww9;
        tipVisibilityPresenter$initObserver$1$3.Z$0 = z;
        return tipVisibilityPresenter$initObserver$1$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(C843460Ww9 c843460Ww9, Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(c843460Ww9, bool.booleanValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C305070Bqo c305070Bqo;
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            C843460Ww9 c843460Ww9 = (C843460Ww9) this.L$0;
            if (this.Z$0) {
                C842270WuE c842270WuE = this.this$0;
                c842270WuE.getClass();
                if (C842180Wu5.LJ(c842270WuE) || (!c842270WuE.n0().ml1() && !((C842260WuD) ((BaseStateViewModel) c842270WuE.r.getValue()).hl1()).LIZ)) {
                    if (c843460Ww9 == null) {
                        return Unit.INSTANCE;
                    }
                    C842270WuE c842270WuE2 = this.this$0;
                    if (c842270WuE2.o == null) {
                        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c842270WuE2.getQContext().getUiManager().rootView(), R.id.e8p);
                        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null || !viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.isShown()) {
                            c842270WuE2.w0(null, c842270WuE2.v0());
                            c842270WuE2.o = c843460Ww9;
                            C305070Bqo c305070Bqo2 = c842270WuE2.n;
                            if (c305070Bqo2 != null) {
                                c305070Bqo2.setBackground(c843460Ww9.LIZLLL);
                                c305070Bqo2.setPadding(c843460Ww9.LJ, c305070Bqo2.getPaddingTop(), c305070Bqo2.getPaddingRight(), c305070Bqo2.getPaddingBottom());
                                CharSequence tip = c843460Ww9.LIZ;
                                Intrinsics.checkNotNullParameter(tip, "tip");
                                c305070Bqo2.a.setText(tip);
                                c305070Bqo2.a.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                                c305070Bqo2.LIZ(1, c305070Bqo2.a.getMeasuredWidth() + c305070Bqo2.getPaddingLeft() + c305070Bqo2.getPaddingRight(), null);
                                ViewExtensionsKt.LJIIIIZZ(c305070Bqo2);
                            }
                            ViewExtensionsKt.LJIIIIZZ(c842270WuE2.getView());
                        }
                    } else {
                        c842270WuE2.o = c843460Ww9;
                        C305070Bqo c305070Bqo3 = c842270WuE2.n;
                        if (c305070Bqo3 != null) {
                            c305070Bqo3.setBackground(c843460Ww9.LIZLLL);
                            c305070Bqo3.setPadding(c843460Ww9.LJ, c305070Bqo3.getPaddingTop(), c305070Bqo3.getPaddingRight(), c305070Bqo3.getPaddingBottom());
                            CharSequence tip2 = c843460Ww9.LIZ;
                            Intrinsics.checkNotNullParameter(tip2, "tip");
                            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(c305070Bqo3.getWidth(), 1);
                            c305070Bqo3.a.setText(tip2);
                            c305070Bqo3.a.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
                            int measuredWidth = c305070Bqo3.a.getMeasuredWidth() + c305070Bqo3.getPaddingLeft() + c305070Bqo3.getPaddingRight();
                            if (Math.abs(measuredWidth - iCoerceAtLeast) > MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))) {
                                c305070Bqo3.LIZ(iCoerceAtLeast, measuredWidth, null);
                            } else {
                                ViewGroup.LayoutParams layoutParams = c305070Bqo3.getLayoutParams();
                                if (layoutParams != null) {
                                    layoutParams.width = -2;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c305070Bqo3, layoutParams);
                                } else {
                                    throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                                }
                            }
                            ViewExtensionsKt.LJIIIIZZ(c305070Bqo3);
                        }
                        ViewExtensionsKt.LJIIIIZZ(c842270WuE2.getView());
                    }
                } else {
                    return Unit.INSTANCE;
                }
            } else {
                C842270WuE c842270WuE3 = this.this$0;
                if (c842270WuE3.o != null || ((c305070Bqo = c842270WuE3.n) != null && c305070Bqo.getVisibility() == 0)) {
                    c842270WuE3.o = null;
                    C305070Bqo c305070Bqo4 = c842270WuE3.n;
                    if (c305070Bqo4 != null) {
                        c305070Bqo4.LIZIZ(new ALambdaS851S0100000_20(c842270WuE3, 124));
                    }
                }
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
