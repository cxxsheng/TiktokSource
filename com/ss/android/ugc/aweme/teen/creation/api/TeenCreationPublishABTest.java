package com.ss.android.ugc.aweme.teen.creation.api;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;

@ABKey("teen_creation_publish")
/* loaded from: classes10.dex */
public final class TeenCreationPublishABTest {
    public static final TeenCreationPublishABTest INSTANCE = new TeenCreationPublishABTest();

    public final int getValue() {
        return ABManager.getInstance().getIntValue(true, "teen_creation_publish", 31744, 2);
    }

    public final boolean isPublishValid() {
        if (getValue() != 0) {
            return true;
        }
        return false;
    }
}
