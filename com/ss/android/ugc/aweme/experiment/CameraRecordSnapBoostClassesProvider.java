package com.ss.android.ugc.aweme.experiment;

import com.ss.android.ugc.aweme.discover.extensions.ISnapBoostClassesProvider;

/* loaded from: classes12.dex */
public final class CameraRecordSnapBoostClassesProvider implements ISnapBoostClassesProvider {
    public static CameraRecordSnapBoostClassesProvider LIZIZ() {
        return new CameraRecordSnapBoostClassesProvider();
    }

    @Override // com.ss.android.ugc.aweme.discover.extensions.ISnapBoostClassesProvider
    public final String LIZ() {
        if (!((Boolean) CameraRecordSnapBoostExperiment.LIZ.getValue()).booleanValue()) {
            return null;
        }
        return "snapboost_camera_record.txt";
    }
}
