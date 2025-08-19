package com.google.ar.core;

import com.google.ar.core.ArCoreApk;

/* loaded from: classes41.dex */
public enum e extends ArCoreApk.Availability {
    @Override // com.google.ar.core.ArCoreApk.Availability
    public final boolean isUnsupported() {
        return true;
    }

    public e() {
        super("UNSUPPORTED_DEVICE_NOT_CAPABLE", 3, 100);
    }
}
