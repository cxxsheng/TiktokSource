package com.ss.android.ugc.aweme.closefriends.moment3.item.quick.toplayout;

import X.C1401650mTA;
import X.C1402880mV9;
import X.C508180Jpd;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QArchLiveData;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import kotlin.Triple;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class MomentContainerScrollAnimPresenter extends MomentSyncPresenter {
    public static final float o = FunctoolsKt.LIZJ(100);
    public View n;

    public MomentContainerScrollAnimPresenter() {
        super(0);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void bind(VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        super.bind(videoItemParams);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.n = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getQContext().getUiManager().rootView(), R.id.ris);
    }

    @Override // com.ss.android.ugc.aweme.closefriends.moment3.base.MomentSyncPresenter
    public final void observeVM(Fragment fragment) {
        QArchLiveData<Boolean> qArchLiveData;
        QArchLiveData<Triple<Integer, Integer, Float>> qArchLiveData2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.observeVM(fragment);
        C1402880mV9 c1402880mV9 = this.a.LIZ;
        if (c1402880mV9 != null && (qArchLiveData2 = c1402880mV9.c) != null) {
            qArchLiveData2.observe(fragment, new C508180Jpd(new ALambdaS913S0100000_29(this, 213)));
        }
        C1401650mTA c1401650mTA = this.a.LIZIZ;
        if (c1401650mTA != null && (qArchLiveData = c1401650mTA.b) != null) {
            qArchLiveData.observe(fragment, new C508180Jpd(new ALambdaS913S0100000_29(this, 214)), true);
        }
    }

    public final void Z(Triple<Integer, Integer, Float> triple) {
        boolean z;
        float fMin;
        View view;
        float fIntValue = triple.getFirst().intValue();
        float f = o;
        int i = 0;
        if (fIntValue < f) {
            z = true;
        } else {
            z = false;
        }
        float f2 = 2;
        if (triple.getFirst().intValue() <= f2 * f) {
            fMin = Math.min(triple.getFirst().floatValue() * 1.0f, f2 * f) - f;
        } else {
            fMin = f;
        }
        float f3 = fMin / f;
        View view2 = this.n;
        if (view2 != null) {
            if (z) {
                i = 4;
            }
            view2.setVisibility(i);
        }
        if (!z && (view = this.n) != null) {
            if (f3 < 0.0f) {
                f3 = 0.0f;
            }
            view.setAlpha(f3);
        }
        if (triple.getFirst().floatValue() + (f2 * f) >= triple.getSecond().intValue()) {
            Math.min(Math.max(triple.getSecond().floatValue() - (triple.getFirst().floatValue() * 1.0f), 0.0f), f2 * f);
        }
    }
}
