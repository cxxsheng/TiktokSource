package com.ss.android.ugc.aweme.projectscreen_api.init.live;

import X.C1679510thK;
import X.C1D7C;
import X.C287560B8t;
import com.bytedance.android.livehostapi.business.IHostMultiDeviceResume;
import com.ss.android.ugc.aweme.projectscreen_api.multi_device.experiment.MultiDeviceLiveEntryOptExperiment;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class HostMultiDeviceResume implements IHostMultiDeviceResume {
    @Override // com.bytedance.android.livehostapi.business.IHostMultiDeviceResume
    public boolean canUseNew() {
        return C1679510thK.LJFF;
    }

    @Override // com.bytedance.android.livehostapi.business.IHostMultiDeviceResume
    public boolean hostIconEnable() {
        return C1D7C.LIZJ();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostMultiDeviceResume
    public boolean liveIconOpt() {
        Lazy lazy = MultiDeviceLiveEntryOptExperiment.LIZ;
        return ((Boolean) MultiDeviceLiveEntryOptExperiment.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.android.livehostapi.business.IHostMultiDeviceResume
    public void startResume(boolean z, long j, String str, String roomSchema, String pointData) {
        Intrinsics.checkNotNullParameter(roomSchema, "roomSchema");
        Intrinsics.checkNotNullParameter(pointData, "pointData");
        C1679510thK.LJ = z;
        C1679510thK.LIZ = Long.valueOf(j);
        C1679510thK.LIZIZ = str;
        C1679510thK.LIZJ = roomSchema;
        C1679510thK.LIZLLL = pointData;
        C287560B8t.a.getClass();
        C287560B8t.c.setValue(Boolean.TRUE);
    }
}
