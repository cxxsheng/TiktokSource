package com.ss.android.ugc.aweme.longervideo.landscape.cast.uimodule;

import X.C2297808sf;
import android.content.Context;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QGroupPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.presenter.LandscapeCastPlayIconPresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.cast.presenter.SVLandscapeCastPlayIconPresenter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes45.dex */
public final class LandscapeCastPlayIconModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeCastPlayIconModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 8;
    }

    public LandscapeCastPlayIconModule() {
        super(R.id.p6q);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        QGroupPresenter qGroupPresenter = new QGroupPresenter();
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        qGroupPresenter.add(new LandscapeCastPlayIconPresenter(fragment));
        Fragment fragment2 = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment2);
        qGroupPresenter.add(new SVLandscapeCastPlayIconPresenter(fragment2));
        return qGroupPresenter;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        int i = C2297808sf.LIZ;
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i);
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1.5f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        int i2 = C2297808sf.LIZJ;
        layoutParams.setMargins(0, i2 - iRoundToInt, i, i2 + iRoundToInt);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams);
        duxImageView.setImageResource(R.drawable.__res_0x7f084428);
        return duxImageView;
    }
}
