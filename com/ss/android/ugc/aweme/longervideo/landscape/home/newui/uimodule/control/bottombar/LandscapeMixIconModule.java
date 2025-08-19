package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.bottombar;

import X.C1667410tNo;
import X.C2293908s2;
import X.C2297808sf;
import X.C2307208uB;
import X.C2315108vS;
import Y.ACListenerS16S0200000_2;
import Y.AObjectS66S0200000_4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.longervideo.landscape.common.LandscapeVisibilityQUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutUIOpt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.jvm.internal.ALambdaS888S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeMixIconModule extends LandscapeVisibilityQUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeMixIconModule";
    }

    public LandscapeMixIconModule() {
        super(R.id.p6z, 2);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        C2293908s2 c2293908s2 = new C2293908s2();
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        c2293908s2.add(new LandscapeFragmentBasePresenter(fragment) { // from class: X.08sz
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
            public final void LLLIIII(boolean z) {
                if (!z) {
                    LLJZIJLIL().H = false;
                }
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
            public final void LLLFZ(View view, QModel qModel) {
                Intrinsics.checkNotNullParameter(view, "view");
                LandscapeFeedItem landscapeFeedItemLLFZ = LLFZ();
                if (landscapeFeedItemLLFZ == null) {
                    return;
                }
                getQuery().text("合集");
                getQuery().clickListener(new ACListenerS16S0200000_2(this, landscapeFeedItemLLFZ, 747));
                LLJZIJLIL().Z.observe(getQContext().lifecycleOwner(), new AObjectS66S0200000_4(this, landscapeFeedItemLLFZ, 13));
                CharSequence text = getQuery().getText();
                if (text != null) {
                    C0HHR.LIZ(view, text.toString());
                }
                Query query = getQuery();
                int i = C2297808sf.LJIIIIZZ;
                int i2 = C2297808sf.LJIIIZ;
                query.expandTouchSize(i, i2, i, i2);
                if (!LLJZ().xl1()) {
                    LLJZ().V0.observe(getQContext().lifecycleOwner(), new C1387705Om(new ALambdaS888S0100000_4(this, 412)), true);
                }
            }
        });
        Fragment fragment2 = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment2);
        c2293908s2.add(new C2307208uB(fragment2));
        return c2293908s2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        Aweme aweme;
        if ((qModel instanceof LandscapeFeedItem) && (aweme = ((LandscapeFeedItem) qModel).getAweme()) != null && C2315108vS.LJFF(aweme) && !aweme.isCopyRightLongVideo() && !C1667410tNo.LJI(aweme)) {
            return 0;
        }
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        duxTextView.setShadowLayer(1.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66000000"));
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
        duxTextView.setTextSpec(DuxTextView.TextSpec.P1S);
        duxTextView.setText("合集");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-2, -2);
        if (LandscapeLayoutUIOpt.LIZJ()) {
            int i = C2297808sf.LIZJ;
            int i2 = C2297808sf.LIZLLL;
            layoutParams.setMargins(i, i2, i, i2);
        } else {
            int i3 = C2297808sf.LIZIZ;
            int i4 = C2297808sf.LIZLLL;
            layoutParams.setMargins(i3, i4, i3, i4);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams);
        return duxTextView;
    }
}
