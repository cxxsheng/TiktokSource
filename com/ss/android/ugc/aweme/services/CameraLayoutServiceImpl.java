package com.ss.android.ugc.aweme.services;

import X.C423810Gcq;
import android.view.ViewGroup;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.services.external.ICameraLayoutService;

/* loaded from: classes42.dex */
public final class CameraLayoutServiceImpl implements ICameraLayoutService {
    @Override // com.ss.android.ugc.aweme.services.external.ICameraLayoutService
    public int getRecordButtonBottomMargin() {
        int iLIZ = C423810Gcq.LIZ(54.0d);
        int iLJIIIZ = AVScreenAdaptPresenter.LIZ.LJIIIZ();
        if (iLJIIIZ == 1 || iLJIIIZ == 2 || iLJIIIZ == 4 || iLJIIIZ == 5) {
            iLIZ += C423810Gcq.LIZ(33.0d);
        }
        return iLIZ + DuxUnitExtensionKt.dp2px(11);
    }

    @Override // com.ss.android.ugc.aweme.services.external.ICameraLayoutService
    public ViewGroup.MarginLayoutParams getSurfaceSize(int i, int i2) {
        return AVScreenAdaptPresenter.LIZ.LJIIJJI(i, i2, null, null, true);
    }
}
