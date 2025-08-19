package com.ss.android.ugc.aweme.impl;

import com.ss.android.ugc.aweme.experiment.LiveAdvancedInitOpt;
import com.ss.android.ugc.aweme.interfaces.ILiveAdvancedInitOpt;

/* loaded from: classes21.dex */
public final class LiveAdvancedInitOptImpl implements ILiveAdvancedInitOpt {
    public static volatile LiveAdvancedInitOptImpl LIZ;

    public static LiveAdvancedInitOptImpl LIZ() {
        if (LIZ == null) {
            synchronized (LiveAdvancedInitOptImpl.class) {
                if (LIZ == null) {
                    LIZ = new LiveAdvancedInitOptImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.interfaces.ILiveAdvancedInitOpt
    public final boolean enable() {
        return LiveAdvancedInitOpt.LIZ();
    }
}
