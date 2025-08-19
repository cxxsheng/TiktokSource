package com.bytedance.android.livesdkapi.model.com.bytedance.android.livesdk.config;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes.dex */
public final class LocalComponentXLoadConfig {
    public String LIZ;
    public String LIZIZ;
    public int LIZJ;

    public LocalComponentXLoadConfig() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LocalComponentXLoadConfig) {
            return CheckNpe.checkEqual(((LocalComponentXLoadConfig) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LocalComponentXLoadConfig:%s,%s,%s", LIZ());
    }

    public final String getBatch() {
        return this.LIZ;
    }

    public final int getComponentCount() {
        return this.LIZJ;
    }

    public final String getComponentListStr() {
        return this.LIZIZ;
    }

    public LocalComponentXLoadConfig(int i) {
        this.LIZ = "";
        this.LIZIZ = "";
        this.LIZJ = 0;
    }
}
