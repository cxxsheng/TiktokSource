package com.ss.android.legoimpl;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class CIInstallInfoEvent {
    public final int duration;
    public final Map<String, String> extra_data;
    public final String name;
    public final int status;

    public final int getDuration() {
        return this.duration;
    }

    public final Map<String, String> getExtra_data() {
        return this.extra_data;
    }

    public final String getName() {
        return this.name;
    }

    public final int getStatus() {
        return this.status;
    }

    public CIInstallInfoEvent(String name, int i, int i2, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.duration = i;
        this.status = i2;
        this.extra_data = map;
    }
}
