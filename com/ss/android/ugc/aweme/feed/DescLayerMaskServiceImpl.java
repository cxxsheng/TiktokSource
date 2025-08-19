package com.ss.android.ugc.aweme.feed;

import X.C1230400i0x;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.experiment.VideoMaskLayerConfigExp;
import com.ss.android.ugc.aweme.feed.services.IDescLayerMaskService;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class DescLayerMaskServiceImpl implements IDescLayerMaskService {
    public static volatile DescLayerMaskServiceImpl LIZ;

    public static DescLayerMaskServiceImpl LIZLLL() {
        if (LIZ == null) {
            synchronized (DescLayerMaskServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DescLayerMaskServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.services.IDescLayerMaskService
    public final boolean LIZJ() {
        return VideoMaskLayerConfigExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.services.IDescLayerMaskService
    public final boolean LIZ(FragmentActivity activity) {
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1230400i0x c1230400i0x = (C1230400i0x) ViewModelProviders.of(activity).get(C1230400i0x.class);
        if (c1230400i0x == null || (qLiveData = c1230400i0x.b) == null || !Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.feed.services.IDescLayerMaskService
    public final boolean LIZIZ(FragmentActivity activity) {
        C1230400i0x c1230400i0x;
        QLiveData<Boolean> qLiveData;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (!VideoMaskLayerConfigExp.LIZ() || (c1230400i0x = (C1230400i0x) ViewModelProviders.of(activity).get(C1230400i0x.class)) == null || (qLiveData = c1230400i0x.a) == null || !Intrinsics.areEqual(qLiveData.getValue(), Boolean.TRUE)) {
            return false;
        }
        return true;
    }
}
