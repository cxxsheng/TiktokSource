package com.bytedance.android.window.shop.holder.presenter;

import X.C610110Npe;
import X.C612510NtW;
import Y.AObjectS152S0100000_14;
import android.content.Context;
import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.window.shop.widget.WindowRecommendAndBoughtCard;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes7.dex */
public final class WindowHeaderFansBuyItemPresenter extends ECWindowHolderBaseFragmentPresenter {
    public WindowRecommendAndBoughtCard d;
    public final AObjectS152S0100000_14 e;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        LLJJL().y.removeObserver(this.e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowHeaderFansBuyItemPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.e = new AObjectS152S0100000_14(this, 285);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        C610110Npe c610110Npe;
        WindowRecommendAndBoughtCard windowRecommendAndBoughtCard = null;
        if ((qModel instanceof C610110Npe) && (c610110Npe = (C610110Npe) qModel) != null) {
            View view = getView();
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.window.shop.widget.WindowRecommendAndBoughtCard");
            WindowRecommendAndBoughtCard windowRecommendAndBoughtCard2 = (WindowRecommendAndBoughtCard) view;
            this.d = windowRecommendAndBoughtCard2;
            if (windowRecommendAndBoughtCard2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
                windowRecommendAndBoughtCard2 = null;
            }
            windowRecommendAndBoughtCard2.getClass();
            String str = c610110Npe.k;
            if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
                SpannableString spannableString = new SpannableString(ResUtilKt.format(R.string.__res_0x7f112914, CollectionsKt__CollectionsJVMKt.listOf(str)));
                int length = str.length() + 7;
                Context context = windowRecommendAndBoughtCard2.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new ForegroundColorSpan(C612510NtW.LIZJ(R.color.__res_0x7f060850, context)), 7, length, 33);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_SetSpanLancet_setSpan(spannableString, new StyleSpan(1), 7, length, 33);
                TextView textView = windowRecommendAndBoughtCard2.b;
                if (textView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recommendName");
                    textView = null;
                }
                Context context2 = textView.getContext();
                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                textView.setTextColor(C612510NtW.LIZJ(R.color.__res_0x7f061953, context2));
                textView.setText(spannableString);
            } else {
                TextView textView2 = windowRecommendAndBoughtCard2.b;
                if (textView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("recommendName");
                    textView2 = null;
                }
                textView2.setText(textView2.getContext().getString(R.string.__res_0x7f11290c));
                Context context3 = textView2.getContext();
                Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                textView2.setTextColor(C612510NtW.LIZJ(R.color.__res_0x7f061953, context3));
            }
            String str2 = c610110Npe.j;
            if (str2 != null && str2.length() != 0 && !Intrinsics.areEqual(c610110Npe.j, "0")) {
                TextView textView3 = windowRecommendAndBoughtCard2.d;
                if (textView3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("boughtCount");
                    textView3 = null;
                }
                textView3.setText(c610110Npe.j);
            } else {
                View view2 = windowRecommendAndBoughtCard2.c;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("userBoughtContainer");
                    view2 = null;
                }
                view2.setVisibility(8);
                View view3 = windowRecommendAndBoughtCard2.a;
                if (view3 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("boughtEmpty");
                    view3 = null;
                }
                view3.setVisibility(0);
            }
            Function0<Unit> function0 = windowRecommendAndBoughtCard2.e;
            if (function0 != null) {
                function0.invoke();
            }
            WindowRecommendAndBoughtCard windowRecommendAndBoughtCard3 = this.d;
            if (windowRecommendAndBoughtCard3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("rootView");
            } else {
                windowRecommendAndBoughtCard = windowRecommendAndBoughtCard3;
            }
            windowRecommendAndBoughtCard.setDoEventAction(new ALambdaS845S0100000_14(this, 604));
            LLJJL().y.observe(LLJL(), this.e);
        }
    }
}
