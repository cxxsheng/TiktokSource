package com.bytedance.android.livesdk.vs.model.message;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class VSMessageDescriptor {
    public final String LIZ;

    public final String getMainMethod() {
        return this.LIZ;
    }

    public VSMessageDescriptor(String mainMethod) {
        Intrinsics.checkNotNullParameter(mainMethod, "mainMethod");
        this.LIZ = mainMethod;
    }
}
