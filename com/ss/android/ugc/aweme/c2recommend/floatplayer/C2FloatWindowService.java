package com.ss.android.ugc.aweme.c2recommend.floatplayer;

import X.C0MFC;
import X.C1682640tmN;
import X.C1682680tmR;
import X.C979103lS;
import Y.AObjectS0S2500000_46;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.ability.IC2FloatWindowService;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2FloatWindowService implements IC2FloatWindowService {
    public static volatile C2FloatWindowService LIZIZ;

    public static C2FloatWindowService LIZLLL() {
        if (LIZIZ == null) {
            synchronized (C2FloatWindowService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C2FloatWindowService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.ability.IC2FloatWindowService
    public final int[] LIZ(FragmentActivity fragmentActivity) {
        C0MFC value = C1682680tmR.LIZ(fragmentActivity).d.getValue();
        if (value != null) {
            return value.LIZIZ;
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.ability.IC2FloatWindowService
    public final void LIZIZ(FragmentActivity activity, AObjectS0S2500000_46 observer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(observer, "observer");
        C979103lS.LIZIZ(C1682680tmR.LIZ(activity).d, activity, PageSessionHandleDelay.DEFAULT, observer);
    }

    @Override // com.ss.android.ugc.aweme.ability.IC2FloatWindowService
    public final void LIZJ(FragmentActivity activity, C1682640tmN floatAwemeInfo) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(floatAwemeInfo, "floatAwemeInfo");
        C1682680tmR.LIZ(activity).a.setValue(floatAwemeInfo);
    }
}
