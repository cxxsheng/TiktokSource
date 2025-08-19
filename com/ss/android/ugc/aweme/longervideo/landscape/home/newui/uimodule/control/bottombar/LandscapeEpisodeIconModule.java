package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.bottombar;

import X.C1667410tNo;
import X.C2293908s2;
import X.C2297808sf;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.util.Query;
import com.ss.android.ugc.aweme.longervideo.landscape.common.LandscapeVisibilityQUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutUIOpt;
import com.ss.android.ugc.aweme.longervideo.landscape.home.newui.opresenter.OEpisodeAutoPlayPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeSimplePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeEpisodeIconModule extends LandscapeVisibilityQUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeEpisodeIconModule";
    }

    public LandscapeEpisodeIconModule() {
        super(R.id.p6v, 2);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        C2293908s2 c2293908s2 = new C2293908s2();
        final Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        c2293908s2.add(new LandscapeSimplePresenter(fragment) { // from class: X.08nb
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeSimplePresenter
            public final void LLJZ(LandscapeFeedItem model) {
                String string;
                Intrinsics.checkNotNullParameter(model, "model");
                if (LLJLIL().b2) {
                    ViewExtensionsKt.makeGone(getView());
                    return;
                }
                getQuery().clickListener(new ACListenerS40S0100000_2(this, 3078));
                Query query = getQuery();
                int i = C2297808sf.LJIIIIZZ;
                int i2 = C2297808sf.LJIIIZ;
                query.expandTouchSize(i, i2, i, i2);
                View view = getView();
                CharSequence text = getQuery().getText();
                if (text != null) {
                    string = text.toString();
                } else {
                    string = null;
                }
                C0HHR.LIZ(view, string);
            }
        });
        Fragment fragment2 = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment2);
        c2293908s2.add(new OEpisodeAutoPlayPresenter(fragment2));
        return c2293908s2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme;
        LandscapeFeedItem landscapeFeedItem2;
        Aweme aweme2;
        LVideoBriefStruct lVideoBriefStruct;
        AlbumInfoStruct albumInfoStruct;
        LandscapeFeedItem landscapeFeedItem3;
        Aweme aweme3;
        boolean z = qModel instanceof LandscapeFeedItem;
        if (z && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null && (aweme = landscapeFeedItem.getAweme()) != null && aweme.isCopyRightLongVideo() && z && (landscapeFeedItem2 = (LandscapeFeedItem) qModel) != null && (aweme2 = landscapeFeedItem2.getAweme()) != null && (lVideoBriefStruct = aweme2.lvideoBrief) != null && (albumInfoStruct = lVideoBriefStruct.albumInfo) != null && albumInfoStruct.seqsCount > 1 && (!z || (landscapeFeedItem3 = (LandscapeFeedItem) qModel) == null || (aweme3 = landscapeFeedItem3.getAweme()) == null || !C1667410tNo.LJI(aweme3))) {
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
