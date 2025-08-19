package com.ss.android.ugc.aweme.base.module.header;

import X.C0Y5K;
import X.C861710XkU;
import X.C863830Xnu;
import X.C868400XvH;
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
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes15.dex */
public final class HeaderModule extends SearchBaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "HeaderModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        C868400XvH c868400XvH = new C868400XvH();
        LJJ(c868400XvH);
        qGroupPresenter2.add(c868400XvH);
        C863830Xnu c863830Xnu = new C863830Xnu();
        LJJ(c863830Xnu);
        qGroupPresenter2.add(c863830Xnu);
        C861710XkU c861710XkU = new C861710XkU();
        LJJ(c861710XkU);
        qGroupPresenter2.add(c861710XkU);
        return qGroupPresenter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public HeaderModule(View rootView) {
        super(rootView, 0, null, 0 == true ? 1 : 0, 14);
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

    @Override // com.ss.android.ugc.aweme.base.card.SearchBaseUIModule
    public final void LJIL(Aweme data, Map dirtyFields) {
        Intrinsics.checkNotNullParameter(dirtyFields, "dirtyFields");
        Intrinsics.checkNotNullParameter(data, "data");
        super.LJIL(data, dirtyFields);
        Set set = (Set) dirtyFields.get(data);
        if (set != null) {
            if (set.contains("author") || set.contains("nickname_position")) {
                C0Y5K.LIZIZ(getUiManager(), this, this.b);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(context, "context");
        View viewLJIIZILJ = LJIIZILJ(context, viewGroup, R.layout.__res_0x7f0d30fd);
        ViewGroup.LayoutParams layoutParams = viewLJIIZILJ.getLayoutParams();
        if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            float f = 16;
            marginLayoutParams.leftMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            marginLayoutParams.rightMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        return viewLJIIZILJ;
    }
}
