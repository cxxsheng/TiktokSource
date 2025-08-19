package com.ss.android.ugc.aweme.base.module.singlecomment;

import X.C861730XkW;
import X.C862860XmL;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.card.SearchBaseUIModule;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter2;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes15.dex */
public final class SingleCommentHeaderModule extends SearchBaseUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SingleCommentHeaderModule";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SingleCommentHeaderModule() {
        super(null, 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 15);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter2 qGroupPresenter2 = new QGroupPresenter2();
        C862860XmL c862860XmL = new C862860XmL();
        LJJ(c862860XmL);
        qGroupPresenter2.add(c862860XmL);
        C861730XkW c861730XkW = new C861730XkW();
        LJJ(c861730XkW);
        qGroupPresenter2.add(c861730XkW);
        return qGroupPresenter2;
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
