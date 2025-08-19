package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("cover_optimization_permission")
/* loaded from: classes11.dex */
public final class CoverDiagnoseExperience {

    @Group(isDefault = true, value = "线上")
    public static final int DEFAULT = 0;
    public static final CoverDiagnoseExperience INSTANCE = new CoverDiagnoseExperience();

    public final int enable() {
        return ABManager.getInstance().getIntValue(true, "cover_optimization_permission", 31744, 0);
    }
}
