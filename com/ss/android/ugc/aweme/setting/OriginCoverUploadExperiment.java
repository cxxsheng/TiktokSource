package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("origin_cover_cut_coordinate_upload")
/* loaded from: classes11.dex */
public final class OriginCoverUploadExperiment {

    @Group(isDefault = true, value = "线上")
    public static final boolean ENABLE = false;
    public static final OriginCoverUploadExperiment INSTANCE = new OriginCoverUploadExperiment();

    public final boolean enable() {
        return ABManager.getInstance().getBooleanValue(true, "origin_cover_cut_coordinate_upload", 31744, false);
    }
}
