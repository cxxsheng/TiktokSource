package com.ss.android.ugc.aweme.setting;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;

@ABKey("cover_save_async")
/* loaded from: classes11.dex */
public final class CoverSaveAsyncExperiment {

    @Group(isDefault = true, value = "线上")
    public static final boolean ENABLE = false;
    public static final CoverSaveAsyncExperiment INSTANCE = new CoverSaveAsyncExperiment();

    public final boolean enable() {
        return ABManager.getInstance().getBooleanValue(true, "cover_save_async", 31744, false);
    }
}
