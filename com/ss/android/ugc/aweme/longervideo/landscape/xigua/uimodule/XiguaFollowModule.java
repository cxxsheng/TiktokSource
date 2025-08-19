package com.ss.android.ugc.aweme.longervideo.landscape.xigua.uimodule;

import X.C1501905na;
import Y.ACListenerS42S0100000_4;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeSimplePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class XiguaFollowModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "XiguaFollowModule";
    }

    public XiguaFollowModule() {
        super(R.id.p7s);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new LandscapeSimplePresenter(fragment) { // from class: X.08nG
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(fragment);
                Intrinsics.checkNotNullParameter(fragment, "fragment");
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeSimplePresenter
            public final void LLJZ(LandscapeFeedItem model) {
                Intrinsics.checkNotNullParameter(model, "model");
                getQuery().clickListener(new ACListenerS42S0100000_4(this, 407));
                C2307808uH.LIZ(getQuery(), C2297808sf.LJIIIIZZ);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        if (qModel instanceof LandscapeFeedItem) {
            landscapeFeedItem = (LandscapeFeedItem) qModel;
        } else {
            landscapeFeedItem = null;
        }
        if (landscapeFeedItem == null || !landscapeFeedItem.isFromXiGua()) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        duxImageView.setImageResource(R.drawable.__res_0x7f08446d);
        int iLIZ = C1501905na.LIZ(16.0f);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(iLIZ, iLIZ, 16);
        layoutParams.setMargins(0, 0, C1501905na.LIZ(6.0f), 0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
        return duxImageView;
    }
}
