package com.ss.android.ugc.aweme.longervideo.landscape.split.module;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.MixStruct;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QPresenterKt;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class SplitMixTitleModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "SplitMixTitleModule";
    }

    public SplitMixTitleModule() {
        super(R.id.yt_);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        final Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new QPresenter(fragment) { // from class: X.0XDn
            public LandscapeFeedItem a;

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onUnBind() {
                super.onUnBind();
            }

            {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            @Override // com.ss.android.ugc.aweme.kiwi.presenter.QPresenter
            public final void onBind(QModel qModel) {
                LandscapeFeedItem landscapeFeedItem;
                MixStruct mixInfo;
                LandscapeFeedItem landscapeFeedItem2 = null;
                if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null) {
                    this.a = landscapeFeedItem;
                    TextView textView = (TextView) getQuery().find(R.id.b9s).view();
                    getQuery().find(R.id.p0o).view();
                    TextView textView2 = (TextView) getQuery().find(R.id.b9t).view();
                    getQuery().find(R.id.rfr).view();
                    LandscapeFeedItem landscapeFeedItem3 = this.a;
                    if (landscapeFeedItem3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("feedModel");
                    } else {
                        landscapeFeedItem2 = landscapeFeedItem3;
                    }
                    Aweme aweme = landscapeFeedItem2.getAweme();
                    if (aweme != null && (mixInfo = aweme.getMixInfo()) != null) {
                        textView.setText(C1698990uCk.LIZIZ().LJIIIIZZ(mixInfo, QPresenterKt.getContext(this)));
                        textView2.setText(mixInfo.mixName);
                        DuxTextView duxTextView = (DuxTextView) getQuery().find(R.id.f2g).view();
                        C1698990uCk.LIZIZ().LJII(duxTextView, mixInfo.chargeInfo, false);
                        if (duxTextView.getVisibility() == 0) {
                            textView2.setMaxWidth((int) UIUtils.dip2Px(QPresenterKt.getContext(this), 90.0f));
                        } else {
                            textView2.setMaxWidth((int) UIUtils.dip2Px(QPresenterKt.getContext(this), 140.0f));
                        }
                    }
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d2336, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
