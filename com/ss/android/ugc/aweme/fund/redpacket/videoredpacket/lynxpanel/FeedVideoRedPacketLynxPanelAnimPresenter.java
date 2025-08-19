package com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.lynxpanel;

import X.AbstractC2153208Ox;
import X.C2153008Ov;
import X.C2153308Oy;
import X.C2273508ok;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.feed.desc.utils.FeedDescExternalKt;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS477S0200000_4;
import kotlin.jvm.internal.ALambdaS835S0100000_4;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class FeedVideoRedPacketLynxPanelAnimPresenter extends AbstractC2153208Ox {
    public final Lazy j = FeedDescExternalKt.LIZLLL(new ALambdaS835S0100000_4(this, 310));
    public final Lazy k = FeedDescExternalKt.LIZLLL(new ALambdaS835S0100000_4(this, 311));
    public final Lazy l = FeedDescExternalKt.LIZLLL(new ALambdaS835S0100000_4(this, 312));

    @Override // X.AbstractC2153208Ox
    public final void LJJIJ(C2153308Oy panelParams) {
        MutableLiveData<Pair<Float, Float>> mutableLiveData;
        MutableLiveData<Integer> mutableLiveData2;
        MutableLiveData<Float> mutableLiveData3;
        Intrinsics.checkNotNullParameter(panelParams, "panelParams");
        Fragment fragment = this.h;
        if (fragment != null) {
            C2153008Ov c2153008Ov = this.i;
            if (c2153008Ov != null && (mutableLiveData3 = c2153008Ov.b) != null) {
                mutableLiveData3.observe(fragment.getViewLifecycleOwner(), new C2273508ok(new ALambdaS477S0200000_4(this, panelParams, 35)));
            }
            C2153008Ov c2153008Ov2 = this.i;
            if (c2153008Ov2 != null && (mutableLiveData2 = c2153008Ov2.c) != null) {
                mutableLiveData2.observe(fragment.getViewLifecycleOwner(), new C2273508ok(new ALambdaS477S0200000_4(this, panelParams, 36)));
            }
            C2153008Ov c2153008Ov3 = this.i;
            if (c2153008Ov3 != null && (mutableLiveData = c2153008Ov3.d) != null) {
                mutableLiveData.observe(fragment.getViewLifecycleOwner(), new C2273508ok(new ALambdaS477S0200000_4(this, panelParams, 37)));
            }
        }
    }
}
