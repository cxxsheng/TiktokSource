package com.ss.android.ugc.aweme.base.module.interaction;

import X.C864110XoM;
import X.C864120XoN;
import X.C864190XoU;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.search.ShortAnswer;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.search.videoabstractshortanswer.ShortAnswerDescHelper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes15.dex */
public final class InteractionModule extends SearchBaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "InteractionModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        InteractionBasePresenter interactionBasePresenter = new InteractionBasePresenter() { // from class: X.0XoS
            @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
            public final void Y(SearchCardParams model) {
                C864720XpL c864720XpL;
                Intrinsics.checkNotNullParameter(model, "model");
                if (!C389501Wo.LIZ) {
                    View view = getView();
                    SearchCardParams searchCardParams = this.h;
                    if (searchCardParams != null && (c864720XpL = searchCardParams.f8615J) != null) {
                        c864720XpL.LIZIZ(view);
                    }
                }
                View view2 = getView();
                Intrinsics.checkNotNullParameter(view2, "view");
                SearchCardParams searchCardParams2 = this.h;
                if (searchCardParams2 != null && searchCardParams2.F) {
                    C870700Xyz.LIZ(0.0f, 0.0f, view2);
                    view2.setPadding(view2.getPaddingLeft(), (int) C864440Xot.LJIIIIZZ, view2.getPaddingRight(), view2.getPaddingBottom());
                } else {
                    C870700Xyz.LIZ(16.0f, 16.0f, view2);
                    view2.setPadding(view2.getPaddingLeft(), (int) C864440Xot.LJI, view2.getPaddingRight(), view2.getPaddingBottom());
                }
            }

            @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter, X.InterfaceC862420Xld
            public final void LLLFZ(View view, SearchCardParams searchCardParams) {
                C864720XpL c864720XpL;
                Intrinsics.checkNotNullParameter(view, "view");
                SearchCardParams searchCardParams2 = this.h;
                if (searchCardParams2 != null && (c864720XpL = searchCardParams2.f8615J) != null) {
                    c864720XpL.LIZIZ(view);
                }
            }
        };
        LJJ(interactionBasePresenter);
        qGroupPresenter2.add(interactionBasePresenter);
        C864120XoN c864120XoN = new C864120XoN();
        LJJ(c864120XoN);
        qGroupPresenter2.add(c864120XoN);
        C864110XoM c864110XoM = new C864110XoM();
        LJJ(c864110XoM);
        qGroupPresenter2.add(c864110XoM);
        InteractionCollectPresenter interactionCollectPresenter = new InteractionCollectPresenter();
        LJJ(interactionCollectPresenter);
        qGroupPresenter2.add(interactionCollectPresenter);
        C864190XoU c864190XoU = new C864190XoU();
        LJJ(c864190XoU);
        qGroupPresenter2.add(c864190XoU);
        return qGroupPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InteractionModule(View rootView) {
        super(rootView, 0, null, null, 14);
        Intrinsics.checkNotNullParameter(rootView, "rootView");
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        SearchCardParams searchCardParams;
        Aweme aweme;
        ShortAnswer shortAnswerLIZLLL;
        if ((qModel instanceof SearchCardParams) && (searchCardParams = (SearchCardParams) qModel) != null && (aweme = searchCardParams.f8617m) != null && (shortAnswerLIZLLL = ShortAnswerDescHelper.LIZLLL(aweme)) != null && shortAnswerLIZLLL.getDisplayType() == 1) {
            return 8;
        }
        return super.visibility(qModel);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLJIIZILJ = LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d11a4);
        ViewGroup.LayoutParams layoutParams = viewLJIIZILJ.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            float f = 16;
            marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            marginLayoutParams.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return viewLJIIZILJ;
    }
}
