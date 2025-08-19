package com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.bottombar;

import X.C1501905na;
import X.C1688530tvs;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.AppCompatSeekBar;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes28.dex */
public final class LandscapeLockSeekBarModule extends QUIModule {
    public C1688530tvs a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeLockSeekBarModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return 8;
    }

    public LandscapeLockSeekBarModule() {
        super(R.id.p6j);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        Fragment fragment = getUiManager().getFragment();
        Intrinsics.checkNotNull(fragment);
        C1688530tvs c1688530tvs = new C1688530tvs(fragment);
        this.a = c1688530tvs;
        return c1688530tvs;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final boolean handleVisibility(int i) {
        C1688530tvs c1688530tvs;
        if (i != 0) {
            if (i == 8 && (c1688530tvs = this.a) != null) {
                c1688530tvs.getView().setAlpha(0.0f);
                return true;
            }
            return true;
        }
        final C1688530tvs c1688530tvs2 = this.a;
        if (c1688530tvs2 == null) {
            return true;
        }
        c1688530tvs2.getView().setAlpha(0.0f);
        TimonTransmit.android_view_View_postDelayed(c1688530tvs2.getView(), new Runnable() { // from class: X.0tut
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                c1688530tvs2.getView().setAlpha(1.0f);
            }
        }, 200L);
        return true;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        AppCompatSeekBar appCompatSeekBar = new AppCompatSeekBar(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(appCompatSeekBar, new ViewGroup.LayoutParams(-1, C1501905na.LIZ(2.0f)));
        appCompatSeekBar.setPadding(0, 0, 0, 0);
        appCompatSeekBar.setMax(100);
        return appCompatSeekBar;
    }
}
