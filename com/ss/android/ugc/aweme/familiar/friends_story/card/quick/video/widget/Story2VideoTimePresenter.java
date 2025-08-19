package com.ss.android.ugc.aweme.familiar.friends_story.card.quick.video.widget;

import X.AbstractC1078480e3v;
import X.C03LK;
import X.C1078470e3u;
import X.C1668510tPa;
import X.C21629519e6;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.friends_story.card.view.Story2VideoTimeView;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Story2VideoTimePresenter extends AbstractC1078480e3v {
    public Story2VideoTimeView n;
    public C1668510tPa o;

    @Override // X.AbstractC1078480e3v
    public final void T(C1078470e3u c1078470e3u) {
        super.T(c1078470e3u);
        if (C21629519e6.LJJIJIL(this.j)) {
            Story2VideoTimeView story2VideoTimeView = this.n;
            if (story2VideoTimeView != null) {
                story2VideoTimeView.setVisibility(8);
                return;
            }
            return;
        }
        Story2VideoTimeView story2VideoTimeView2 = this.n;
        if (story2VideoTimeView2 == null) {
            return;
        }
        story2VideoTimeView2.setVisibility(0);
    }

    @Override // X.AbstractC1078480e3v
    public final void V(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.V(fragment);
        this.o = (C1668510tPa) ViewModelProviders.of(fragment).get(C1668510tPa.class);
    }

    @Override // X.AbstractC1078480e3v
    public final void initView(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.n = (Story2VideoTimeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.ruu);
    }

    @Override // X.AbstractC1078480e3v
    public final void observeVM(Fragment fragment) {
        MutableLiveData mutableLiveData;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1668510tPa c1668510tPa = this.o;
        if (c1668510tPa != null && (mutableLiveData = c1668510tPa.x) != null) {
            mutableLiveData.observe(fragment, new C03LK(new ALambdaS917S0100000_33(this, 241)));
        }
    }
}
