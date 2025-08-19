package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.titlebar;

import X.C14K8;
import X.C1693080u3D;
import X.C1693090u3E;
import X.C1694520u5X;
import X.C2297808sf;
import X.C2315108vS;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.impl.FlsExpServiceImpl;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutUIOpt;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandScapeFeedShareBtnModule extends QUIModule {
    public static final /* synthetic */ int a = 0;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandScapeFeedShareBtnModule";
    }

    public LandScapeFeedShareBtnModule() {
        super(R.id.p6w);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        return new C14K8(fragment);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme;
        Aweme aweme2;
        Aweme aweme3;
        if (!(!C2315108vS.LJIIIIZZ(qModel)) || !(qModel instanceof LandscapeFeedItem) || (aweme = (landscapeFeedItem = (LandscapeFeedItem) qModel).getAweme()) == null || !aweme.isCopyRightLongVideo() || !FlsExpServiceImpl.LJIIJ().LJIIL() || (aweme2 = landscapeFeedItem.getAweme()) == null || !C1693090u3E.LJIIJJI(aweme2) || C1694520u5X.LIZIZ.LJIIL(landscapeFeedItem.getAweme()) || ((aweme3 = landscapeFeedItem.getAweme()) != null && C1693080u3D.LJIILIIL(aweme3))) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        int i;
        Drawable drawableMutate;
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawable = null;
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        int i2 = C2297808sf.LIZ;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i2, i2);
        if (LandscapeLayoutUIOpt.LIZJ()) {
            int i3 = C2297808sf.LIZJ;
            layoutParams.setMargins(i3, i3, i3, i3);
        } else {
            int i4 = C2297808sf.LIZIZ;
            int i5 = C2297808sf.LIZJ;
            layoutParams.setMargins(i4, i5, i4, i5);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
        if (LandscapeLayoutUIOpt.LJ()) {
            i = R.drawable.__res_0x7f082ed1;
        } else {
            i = R.drawable.__res_0x7f08443b;
        }
        Drawable drawable2 = ContextCompat.getDrawable(context, i);
        if (drawable2 != null && (drawableMutate = drawable2.mutate()) != null) {
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.white));
            drawable = drawableMutate;
        }
        duxImageView.setImageDrawable(drawable);
        return duxImageView;
    }
}
