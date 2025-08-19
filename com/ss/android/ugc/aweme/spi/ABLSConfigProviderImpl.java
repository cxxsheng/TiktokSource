package com.ss.android.ugc.aweme.spi;

import com.ss.android.ugc.aweme.ab.ABLSExpGroupList;
import com.ss.android.ugc.aweme.ab.ABLSExpIsDefaultGroupEnable;
import com.ss.android.ugc.aweme.ab_launch_snapshot.core.IABLSConfigProvider;
import java.util.HashSet;

/* loaded from: classes.dex */
public final class ABLSConfigProviderImpl implements IABLSConfigProvider {
    public static volatile ABLSConfigProviderImpl LIZ;

    public static ABLSConfigProviderImpl LIZJ() {
        if (LIZ == null) {
            synchronized (ABLSConfigProviderImpl.class) {
                if (LIZ == null) {
                    LIZ = new ABLSConfigProviderImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.ab_launch_snapshot.core.IABLSConfigProvider
    public final HashSet<String> LIZ() {
        return (HashSet) ABLSExpGroupList.LIZIZ.getValue();
    }

    @Override // com.ss.android.ugc.aweme.ab_launch_snapshot.core.IABLSConfigProvider
    public final Boolean LIZIZ() {
        return Boolean.valueOf(((Boolean) ABLSExpIsDefaultGroupEnable.LIZ.getValue()).booleanValue());
    }
}
