package com.google.ar.core;

import com.google.ar.core.ArCoreApk;

/* loaded from: classes41.dex */
public enum f extends ArCoreApk.Availability {
    @Override // com.google.ar.core.ArCoreApk.Availability
    public final boolean isSupported() {
        return true;
    }

    public f() {
        super("SUPPORTED_NOT_INSTALLED", 4, 201);
    }
}
