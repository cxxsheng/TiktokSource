package com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.activity;

import X.C2382209Ez;
import Y.AObjectS144S0100000_4;
import android.content.Context;
import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter;
import com.ss.android.ugc.aweme.longervideo.landscape.home.uimodule.activity.LandscapeActivityTransitionModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class LandscapeActivityTransitionModule extends QUIModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LandscapeActivityTransitionModule";
    }

    public LandscapeActivityTransitionModule() {
        super(-1, null);
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new LandscapeActivityBasePresenter() { // from class: X.09Ex
            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
            public final void Z() {
            }

            @Override // com.ss.android.ugc.aweme.longervideo.landscape.home.presenter.base.LandscapeActivityBasePresenter
            public final void a0() {
                boolean z;
                Bitmap bitmapLIZ = C2382209Ez.LIZ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("transition start, bitmap is null = ");
                if (bitmapLIZ == null) {
                    z = true;
                } else {
                    z = false;
                }
                sb.append(z);
                ALog.i("LandscapeTransition", StringBuilderCache.release(sb));
                if (bitmapLIZ == null) {
                    getQContext().getUiManager().setVisibility(LandscapeActivityTransitionModule.class, 8);
                } else {
                    getQuery().find(R.id.p7f).image(bitmapLIZ);
                    C979103lS.LIZ(U().o, getQContext().lifecycleOwner(), new AObjectS144S0100000_4(this, 288));
                }
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        if (C2382209Ez.LIZ() == null) {
            return 8;
        }
        return 0;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d22f2, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
