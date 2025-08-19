package com.ss.android.ugc.aweme.teen.commonfeed.api.mob;

import java.io.Serializable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MobParams implements Serializable {
    public final String enterFrom;
    public final HashMap<String, String> extraMob;
    public final HashMap<String, String> qualityMob;

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final HashMap<String, String> getExtraMob() {
        return this.extraMob;
    }

    public final HashMap<String, String> getQualityMob() {
        return this.qualityMob;
    }

    public MobParams() {
        this("", new HashMap(), new HashMap());
    }

    public MobParams(String enterFrom, HashMap<String, String> extraMob, HashMap<String, String> qualityMob) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(extraMob, "extraMob");
        Intrinsics.checkNotNullParameter(qualityMob, "qualityMob");
        this.enterFrom = enterFrom;
        this.extraMob = extraMob;
        this.qualityMob = qualityMob;
    }
}
