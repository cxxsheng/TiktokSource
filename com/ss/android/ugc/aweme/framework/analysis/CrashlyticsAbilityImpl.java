package com.ss.android.ugc.aweme.framework.analysis;

import com.ss.android.ugc.aweme.ability.ICrashlyticsAbility;

/* loaded from: classes.dex */
public class CrashlyticsAbilityImpl implements ICrashlyticsAbility {
    public static volatile CrashlyticsAbilityImpl LIZ;

    public static CrashlyticsAbilityImpl LIZ() {
        if (LIZ == null) {
            synchronized (CrashlyticsAbilityImpl.class) {
                if (LIZ == null) {
                    LIZ = new CrashlyticsAbilityImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ability.ICrashlyticsAbility
    public final void catchException(Exception exc) {
        CrashlyticsWrapper.catchException(exc);
    }
}
