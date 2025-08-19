package com.ss.ugc.clientai.common;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class AIModel {
    public final String LIZ;
    public final File LIZIZ;
    public final AIModelType LIZJ;

    public final String getName() {
        return this.LIZ;
    }

    public final File getPath() {
        return this.LIZIZ;
    }

    public final AIModelType getType() {
        return this.LIZJ;
    }

    public AIModel(String name, File path, AIModelType type) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = name;
        this.LIZIZ = path;
        this.LIZJ = type;
    }
}
