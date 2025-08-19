package com.bytedance.dataplatform.config;

import com.bytedance.dataplatform.ExperimentManager;
import java.lang.reflect.Type;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public class ExperimentKey<T> {
    public boolean LIZ;
    public final boolean LIZIZ = true;
    public boolean LIZJ;
    public final String LIZLLL;
    public final Type LJ;
    public final T LJFF;

    public final T getValue() {
        return LIZ(true);
    }

    public final ExperimentKey<T> bindToUser(boolean z) {
        this.LIZJ = z;
        return this;
    }

    public final T LIZ(boolean z) {
        T t2 = (T) ExperimentManager.getExperimentValue(this.LIZLLL, this.LJ, this.LJFF, this.LIZIZ, this.LIZ, z, this.LIZJ, null);
        if (t2 == null) {
            Intrinsics.throwNpe();
        }
        return t2;
    }

    public ExperimentKey(String str, Type type, T t2) {
        this.LIZLLL = str;
        this.LJ = type;
        this.LJFF = t2;
    }
}
