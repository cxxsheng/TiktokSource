package com.ss.android.ugc.aweme.profile.tab3.core;

import com.ss.android.ugc.aweme.profile.ui.ProfileDetailParam;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class FirefoxProfileDetailParam extends ProfileDetailParam {
    public Map<String, String> mobParam = new LinkedHashMap();

    public final Map<String, String> getMobParam() {
        return this.mobParam;
    }

    public final void setMobParam(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.mobParam = map;
    }
}
