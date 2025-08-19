package com.ss.android.ugc.aweme.container.c2.c2_impl;

import X.C03HW;
import X.C976230bP0;
import X.C977960bRn;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.model.CardFrameAttr;
import com.bytedance.locallife.aweme.groupon.bizmodule.feed.task.ScrollControlInfo;
import com.bytedance.locallife.aweme.groupon.struct.NearbyLiveWindowStruct;
import com.ss.android.ugc.aweme.container.c2.NearbyC2Fragment;
import kotlin.Pair;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyC2FragmentTaskExtKt {
    public static final void LIZ(NearbyC2Fragment nearbyC2Fragment) {
        MutableLiveData<Pair<Integer, CardFrameAttr>> mutableLiveData;
        Intrinsics.checkNotNullParameter(nearbyC2Fragment, "<this>");
        C977960bRn c977960bRnLIZ = C976230bP0.LIZ(nearbyC2Fragment);
        if (c977960bRnLIZ != null && (mutableLiveData = c977960bRnLIZ.c) != null) {
            mutableLiveData.observe(nearbyC2Fragment, new C03HW(new ALambdaS907S0100000_23(nearbyC2Fragment, 325)));
        }
    }

    public static final void LIZIZ(NearbyC2Fragment nearbyC2Fragment) {
        MutableLiveData<NearbyLiveWindowStruct> mutableLiveData;
        Intrinsics.checkNotNullParameter(nearbyC2Fragment, "<this>");
        C977960bRn c977960bRnLIZ = C976230bP0.LIZ(nearbyC2Fragment);
        if (c977960bRnLIZ != null && (mutableLiveData = c977960bRnLIZ.j) != null) {
            mutableLiveData.observe(nearbyC2Fragment, new C03HW(new ALambdaS907S0100000_23(nearbyC2Fragment, 326)));
        }
    }

    public static final void LIZJ(NearbyC2Fragment nearbyC2Fragment) {
        MutableLiveData<ScrollControlInfo> mutableLiveData;
        Intrinsics.checkNotNullParameter(nearbyC2Fragment, "<this>");
        C977960bRn c977960bRnLIZ = C976230bP0.LIZ(nearbyC2Fragment);
        if (c977960bRnLIZ != null && (mutableLiveData = c977960bRnLIZ.a) != null) {
            mutableLiveData.observe(nearbyC2Fragment, new C03HW(new ALambdaS907S0100000_23(nearbyC2Fragment, 327)));
        }
    }
}
