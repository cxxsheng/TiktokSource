package com.bytedance.android.window.shop.holder.presenter;

import X.C2246508kO;
import X.C609900NpJ;
import Y.AObjectS152S0100000_14;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.android.window.shop.widget.WindowEveryoneTalkCard;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import java.util.List;
import kotlin.jvm.internal.ALambdaS898S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowHeaderEveryoneTalkItemPresenter extends ECWindowHolderBaseFragmentPresenter {
    public WindowEveryoneTalkCard d;
    public C609900NpJ e;
    public final AObjectS152S0100000_14 f;

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onUnBind() {
        LLJJL().y.removeObserver(this.f);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WindowHeaderEveryoneTalkItemPresenter(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.f = new AObjectS152S0100000_14(this, 284);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.presenter.QFragmentPresenter
    public final void onBind(QModel qModel) {
        C609900NpJ c609900NpJ;
        WindowEveryoneTalkCard windowEveryoneTalkCard = null;
        if ((qModel instanceof C609900NpJ) && (c609900NpJ = (C609900NpJ) qModel) != null) {
            this.e = c609900NpJ;
            View view = getView();
            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type com.bytedance.android.window.shop.widget.WindowEveryoneTalkCard");
            WindowEveryoneTalkCard windowEveryoneTalkCard2 = (WindowEveryoneTalkCard) view;
            this.d = windowEveryoneTalkCard2;
            List<C2246508kO> list = c609900NpJ.j;
            if (list != null) {
                if (windowEveryoneTalkCard2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("rootView");
                } else {
                    windowEveryoneTalkCard = windowEveryoneTalkCard2;
                }
                windowEveryoneTalkCard.D1(list, new ALambdaS898S0100000_14(this, 421));
            }
            LLJJL().y.observe(LLJL(), this.f);
        }
    }
}
