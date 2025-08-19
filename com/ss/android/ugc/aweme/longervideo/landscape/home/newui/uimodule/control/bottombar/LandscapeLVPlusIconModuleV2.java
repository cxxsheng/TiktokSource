package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.bottombar;

import X.C2297808sf;
import Y.ACListenerS4S0300000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.longervideo.landscape.common.LandscapeVisibilityQUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutUIOpt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.android.ugc.aweme.longvideoplus.api.ILongVideoPlusService;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeLVPlusIconModuleV2 extends LandscapeVisibilityQUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeLVPlusIconModuleV2";
    }

    public LandscapeLVPlusIconModuleV2() {
        super(R.id.p6v, 2);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new LandscapeFragmentBasePresenter(fragment) { // from class: X.08sH
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeFragmentBasePresenter
            public final void LLLFZ(View view, QModel qModel) {
                LandscapeFeedItem landscapeFeedItem;
                Intrinsics.checkNotNullParameter(view, "view");
                if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
                    if (C1690970tzo.LIZ(landscapeFeedItem.getAweme()) && LLJZ().b2) {
                        ViewExtensionsKt.LJIIIIZZ(view);
                        HashMap map = new HashMap();
                        map.put("enter_from", "landscape");
                        ILongVideoPlusService.LIZ.getClass();
                        map.putAll(ILongVideoPlusService.Companion.LIZ().LJIJJ(null, landscapeFeedItem.getAweme(), "landscape"));
                        map.putAll(C1694610u5g.LIZIZ.LJIILL(landscapeFeedItem.getAweme()));
                        getQuery().clickListener(new ACListenerS4S0300000_2(map, landscapeFeedItem, this, 108));
                        CharSequence text = getQuery().getText();
                        if (text != null) {
                            C0HHR.LIZ(view, text.toString());
                        }
                        Query query = getQuery();
                        int i = C2297808sf.LJIIIIZZ;
                        int i2 = C2297808sf.LJIIIZ;
                        query.expandTouchSize(i, i2, i, i2);
                        C1689120twp.LJFF(map);
                        return;
                    }
                    ViewExtensionsKt.makeGone(view);
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        duxTextView.setShadowLayer(1.0f, 0.0f, 0.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#66000000"));
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
        duxTextView.setTextSpec(DuxTextView.TextSpec.P1S);
        duxTextView.setText("选集");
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
