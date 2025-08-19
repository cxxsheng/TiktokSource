package com.bytedance.android.window.shop.holder;

import X.C0NOU;
import X.C597910NQk;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.fragment.app.Fragment;
import com.bytedance.commerce.base.dimens.DimensUtilKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowCategoryHintHolder extends C0NOU<C597910NQk> {
    @Override // X.C0NL6
    public final boolean o2() {
        return true;
    }

    @Override // X.C0NOU
    public final QIPresenter q2(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        return new HintPresenter();
    }

    public static final class HintPresenter extends QPresenter {
        public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 550));

        @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
        public final void onBind(QModel qModel) {
            C597910NQk c597910NQk;
            TextView textView = (TextView) this.a.getValue();
            if (textView != null && (qModel instanceof C597910NQk) && (c597910NQk = (C597910NQk) qModel) != null) {
                textView.setText(c597910NQk.j);
            }
        }
    }

    public WindowCategoryHintHolder(Fragment fragment) {
        ViewGroup viewGroup;
        TextView textView;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FrameLayout frameLayout = new FrameLayout(fragment.requireContext());
        frameLayout.addView(new AppCompatTextView(fragment.requireContext()), -1, -2);
        super(fragment, frameLayout);
        View view = this.itemView;
        if ((view instanceof FrameLayout) && (viewGroup = (ViewGroup) view) != null && viewGroup.getChildCount() != 0) {
            viewGroup.setPadding(0, DimensUtilKt.getDp(10), 0, DimensUtilKt.getDp(20));
            View childAt = viewGroup.getChildAt(0);
            if ((childAt instanceof TextView) && (textView = (TextView) childAt) != null) {
                textView.setGravity(17);
                textView.setTextColor(1461065763);
                textView.setTextSize(1, 12.0f);
            }
        }
    }
}
