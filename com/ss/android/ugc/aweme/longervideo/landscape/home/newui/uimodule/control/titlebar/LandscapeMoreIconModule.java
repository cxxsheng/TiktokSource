package com.ss.android.ugc.aweme.longervideo.landscape.home.newui.uimodule.control.titlebar;

import X.C2293908s2;
import X.C2294708sA;
import X.C2297808sf;
import X.C2303008tV;
import X.C2315108vS;
import X.C817760Vvn;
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
import com.bytedance.ies.ugc.aha.util.AhaUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutStrategyExp;
import com.ss.android.ugc.aweme.longervideo.landscape.home.experiment.LandscapeLayoutUIOpt;
import com.ss.android.ugc.aweme.longervideo.landscape.model.LandscapeFeedItem;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeMoreIconModule extends QUIModule {
    public static final /* synthetic */ int a = 0;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeMoreIconModule";
    }

    public LandscapeMoreIconModule() {
        super(R.id.p60);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        C2293908s2 c2293908s2 = new C2293908s2();
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        c2293908s2.add(new LandscapeMoreIconPresenter(fragment));
        Fragment fragment2 = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment2);
        c2293908s2.add(new C2303008tV(fragment2));
        return c2293908s2;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        boolean z;
        LandscapeFeedItem landscapeFeedItem;
        Aweme aweme;
        if (((C2294708sA) LandscapeLayoutStrategyExp.LIZIZ.getValue()).LIZLLL() && !C2315108vS.LJ(qModel)) {
            z = false;
        } else {
            z = true;
        }
        if (!z || qModel == null) {
            return 8;
        }
        if ((qModel instanceof LandscapeFeedItem) && (landscapeFeedItem = (LandscapeFeedItem) qModel) != null && (aweme = landscapeFeedItem.getAweme()) != null) {
            aweme.isCopyRightLongVideo();
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        int i = C2297808sf.LIZ;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i);
        if (LandscapeLayoutUIOpt.LIZJ()) {
            int i2 = C2297808sf.LIZJ;
            layoutParams.setMargins(i2, i2, i2, i2);
        } else {
            int i3 = C2297808sf.LIZIZ;
            int i4 = C2297808sf.LIZJ;
            layoutParams.setMargins(i3, i4, i3, i4);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
        Drawable drawable = ContextCompat.getDrawable(context, R.drawable.__res_0x7f082b44);
        if (drawable != null) {
            DrawableCompat.wrap(drawable);
            Drawable drawableMutate = drawable.mutate();
            Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
            DrawableCompat.setTint(drawableMutate, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.ConstTextInverse));
            duxImageView.setImageDrawable(drawableMutate);
        }
        AhaUtil.Companion.getClass();
        duxImageView.setContentDescription(C817760Vvn.LJFF(R.string.__res_0x7f115565));
        return duxImageView;
    }
}
