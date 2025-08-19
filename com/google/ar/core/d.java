package com.google.ar.core;

import com.google.ar.core.ArCoreApk;

/* loaded from: classes41.dex */
public enum d extends ArCoreApk.Availability {
    @Override // com.google.ar.core.ArCoreApk.Availability
    public final boolean isUnknown() {
        return true;
    }

    public d() {
        super("UNKNOWN_TIMED_OUT", 2, 2);
    }
}
