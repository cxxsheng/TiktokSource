package com.bytedance.forest.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes26.dex */
public final class ForestEnvData {
    public final String name;
    public final ForestEnvType type;

    private Object[] getObjects() {
        return new Object[]{this.type, this.name};
    }

    public final ForestEnvData copy(ForestEnvType forestEnvType, String str) {
        return new ForestEnvData(forestEnvType, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ForestEnvData) {
            return CheckNpe.checkEqual(((ForestEnvData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ForestEnvData:%s,%s", getObjects());
    }

    public final String getName() {
        return this.name;
    }

    public final ForestEnvType getType() {
        return this.type;
    }

    public ForestEnvData(ForestEnvType forestEnvType, String str) {
        this.type = forestEnvType;
        this.name = str;
    }
}
