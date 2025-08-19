package com.ss.android.ugc.aweme.familiar.friends_story.card.quick.video;

import X.AbstractC1078480e3v;
import X.C1668510tPa;
import X.C987403mn;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class Story2VideoPlayMobPresenter extends AbstractC1078480e3v {
    public C1668510tPa n;
    public long o = -1;

    @Override // X.AbstractC1078480e3v
    public final void V(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        super.V(fragment);
        this.n = (C1668510tPa) ViewModelProviders.of(fragment).get(C1668510tPa.class);
    }

    public final boolean X(String str) {
        String aid;
        Aweme aweme = this.j;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        if (!Intrinsics.areEqual(aid, str)) {
            return false;
        }
        return true;
    }

    @Override // X.AbstractC1078480e3v
    public final void observeVM(Fragment fragment) {
        MutableLiveData mutableLiveData;
        MutableLiveData mutableLiveData2;
        MutableLiveData mutableLiveData3;
        MutableLiveData mutableLiveData4;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1668510tPa c1668510tPa = this.n;
        if (c1668510tPa != null && (mutableLiveData4 = c1668510tPa.u) != null) {
            mutableLiveData4.observe(fragment, new C987403mn(new ALambdaS917S0100000_33(this, 237)));
        }
        C1668510tPa c1668510tPa2 = this.n;
        if (c1668510tPa2 != null && (mutableLiveData3 = c1668510tPa2.B) != null) {
            mutableLiveData3.observe(fragment, new C987403mn(new ALambdaS917S0100000_33(this, 238)));
        }
        C1668510tPa c1668510tPa3 = this.n;
        if (c1668510tPa3 != null && (mutableLiveData2 = c1668510tPa3.z) != null) {
            mutableLiveData2.observe(fragment, new C987403mn(new ALambdaS917S0100000_33(this, 239)));
        }
        C1668510tPa c1668510tPa4 = this.n;
        if (c1668510tPa4 != null && (mutableLiveData = c1668510tPa4.y) != null) {
            mutableLiveData.observe(fragment, new C987403mn(new ALambdaS917S0100000_33(this, ReportExperiment.MASK_REPORT)));
        }
    }
}
