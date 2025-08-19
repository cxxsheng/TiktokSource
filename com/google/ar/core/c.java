package com.google.ar.core;

import com.google.ar.core.ArCoreApk;

/* loaded from: classes41.dex */
public enum c extends ArCoreApk.Availability {
    @Override // com.google.ar.core.ArCoreApk.Availability
    public final boolean isTransient() {
        return true;
    }

    @Override // com.google.ar.core.ArCoreApk.Availability
    public final boolean isUnknown() {
        return true;
    }

    public c() {
        super("UNKNOWN_CHECKING", 1, 1);
    }
}
