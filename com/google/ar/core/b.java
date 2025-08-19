package com.google.ar.core;

import com.google.ar.core.ArCoreApk;

/* loaded from: classes41.dex */
public enum b extends ArCoreApk.Availability {
    @Override // com.google.ar.core.ArCoreApk.Availability
    public final boolean isUnknown() {
        return true;
    }

    public b() {
        super("UNKNOWN_ERROR", 0, 0);
    }
}
