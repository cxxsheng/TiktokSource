package com.bytedance.ies.ugc.aweme.classroom.course.video.tips;

import X.AbstractC843550WwI;
import X.C843490WwC;
import X.C843570WwK;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.classroom.hostapi.dependency.video.IEPVideoResolution;
import com.bytedance.ies.dmt.ui.common.CenterImageSpan;
import com.bytedance.ies.ugc.aweme.classroom.course.video.resolution.ResolutionUtil;
import com.ss.android.ugc.aweme.R;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

@DebugMetadata(c = "com.bytedance.ies.ugc.aweme.classroom.course.video.tips.TipItemStatusPresenter$initResolutionChangeObserver$1$3", f = "TipItemStatusPresenter.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes14.dex */
public final class TipItemStatusPresenter$initResolutionChangeObserver$1$3 extends SuspendLambda implements Function3<IEPVideoResolution, Boolean, Continuation<? super Unit>, Object> {
    public /* synthetic */ Object L$0;
    public /* synthetic */ boolean Z$0;
    public int label;
    public final /* synthetic */ TipItemStatusPresenter this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TipItemStatusPresenter$initResolutionChangeObserver$1$3(TipItemStatusPresenter tipItemStatusPresenter, Continuation<? super TipItemStatusPresenter$initResolutionChangeObserver$1$3> continuation) {
        super(3, continuation);
        this.this$0 = tipItemStatusPresenter;
    }

    public final Object invoke(IEPVideoResolution iEPVideoResolution, boolean z, Continuation<? super Unit> continuation) {
        TipItemStatusPresenter$initResolutionChangeObserver$1$3 tipItemStatusPresenter$initResolutionChangeObserver$1$3 = new TipItemStatusPresenter$initResolutionChangeObserver$1$3(this.this$0, continuation);
        tipItemStatusPresenter$initResolutionChangeObserver$1$3.L$0 = iEPVideoResolution;
        tipItemStatusPresenter$initResolutionChangeObserver$1$3.Z$0 = z;
        return tipItemStatusPresenter$initResolutionChangeObserver$1$3.invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(IEPVideoResolution iEPVideoResolution, Boolean bool, Continuation<? super Unit> continuation) {
        return invoke(iEPVideoResolution, bool.booleanValue(), continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label == 0) {
            ResultKt.throwOnFailure(obj);
            IEPVideoResolution iEPVideoResolution = (IEPVideoResolution) this.L$0;
            if (this.Z$0) {
                final C843570WwK c843570WwK = (C843570WwK) this.this$0.r.getValue();
                String string = c843570WwK.LIZ.context().getString(R.string.__res_0x7f11142b);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                String string2 = c843570WwK.LIZ.context().getString(R.string.__res_0x7f111450);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                String string3 = c843570WwK.LIZ.context().getString(R.string.__res_0x7f11146d);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(string);
                int length = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) string2);
                int length2 = spannableStringBuilder.length();
                spannableStringBuilder.append((CharSequence) string3);
                CenterImageSpan centerImageSpan = new CenterImageSpan(c843570WwK.LIZ.context(), R.drawable.__res_0x7f081048);
                spannableStringBuilder.setSpan(new AbsoluteSizeSpan(13, true), 0, spannableStringBuilder.length(), 33);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c843570WwK.LIZ.context(), R.color.__res_0x7f060096)), 0, length, 33);
                spannableStringBuilder.setSpan(centerImageSpan, length, length2, 33);
                spannableStringBuilder.setSpan(new StyleSpan(1), length2, spannableStringBuilder.length(), 33);
                spannableStringBuilder.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c843570WwK.LIZ.context(), R.color.__res_0x7f0606f7)), length2, spannableStringBuilder.length(), 33);
                spannableStringBuilder.setSpan(new ClickableSpan() { // from class: X.0WwL
                    @Override // android.text.style.ClickableSpan
                    public final void onClick(View widget) {
                        Intrinsics.checkNotNullParameter(widget, "widget");
                        c843570WwK.LIZIZ().jl1();
                    }

                    @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
                    public final void updateDrawState(TextPaint ds) {
                        Intrinsics.checkNotNullParameter(ds, "ds");
                        ds.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c843570WwK.LIZ.context(), R.color.__res_0x7f0606f7));
                        ds.setUnderlineText(false);
                    }
                }, length2, spannableStringBuilder.length(), 33);
                c843570WwK.LIZIZ().ml1(spannableStringBuilder, TipType.GUIDE_USER_SWITCH_RESOLUTION, 3300L, C843490WwC.LIZ, R.drawable.__res_0x7f081000, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            if (iEPVideoResolution != null) {
                AbstractC843550WwI abstractC843550WwI = (AbstractC843550WwI) this.this$0.r.getValue();
                abstractC843550WwI.getClass();
                String string4 = abstractC843550WwI.LIZ.context().getString(R.string.__res_0x7f11144d, ResolutionUtil.LIZIZ(iEPVideoResolution));
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                VideoTipsViewModel videoTipsViewModelLIZIZ = abstractC843550WwI.LIZIZ();
                SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(string4);
                int length3 = spannableStringBuilder2.length();
                spannableStringBuilder2.setSpan(new ForegroundColorSpan(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#BFFFFFFF")), 0, length3, 33);
                spannableStringBuilder2.setSpan(new AbsoluteSizeSpan(13, true), 0, length3, 33);
                videoTipsViewModelLIZIZ.ml1(spannableStringBuilder2, TipType.CHANGE_RESOLUTION, 3300L, C843490WwC.LIZ, R.drawable.__res_0x7f081000, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            return Unit.INSTANCE;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}
