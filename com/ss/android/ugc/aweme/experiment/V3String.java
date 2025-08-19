package com.ss.android.ugc.aweme.experiment;

import com.bytedance.ies.abmock.annotations.ConfigKey;
import com.bytedance.ies.abmock.annotations.Group;

@ConfigKey("test_settings_v3")
/* loaded from: classes.dex */
public final class V3String {
    public static final V3String INSTANCE = new V3String();

    @Group
    public static final int VALUE = 10086;

    public final int getVALUE() {
        return VALUE;
    }
}
