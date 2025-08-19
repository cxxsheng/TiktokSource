package com.ss.android.ugc.aweme.experiment;

import com.ss.android.ugc.aweme.discover.extensions.ISnapBoostClassesProvider;

/* loaded from: classes12.dex */
public final class CameraEditSnapBoostClassesProvider implements ISnapBoostClassesProvider {
    public static CameraEditSnapBoostClassesProvider LIZIZ() {
        return new CameraEditSnapBoostClassesProvider();
    }

    @Override // com.ss.android.ugc.aweme.discover.extensions.ISnapBoostClassesProvider
    public final String LIZ() {
        if (!((Boolean) CameraEditSnapBoostExperiment.LIZ.getValue()).booleanValue()) {
            return null;
        }
        return "snapboost_camera_edit.txt";
    }
}
