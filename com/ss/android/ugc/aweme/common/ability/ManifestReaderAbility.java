package com.ss.android.ugc.aweme.common.ability;

import com.ss.android.ugc.aweme.ability.IManifestReaderAbility;

/* loaded from: classes12.dex */
public final class ManifestReaderAbility implements IManifestReaderAbility {
    public static volatile ManifestReaderAbility LIZ;

    public static ManifestReaderAbility LIZ() {
        if (LIZ == null) {
            synchronized (ManifestReaderAbility.class) {
                if (LIZ == null) {
                    LIZ = new ManifestReaderAbility();
                }
            }
        }
        return LIZ;
    }
}
