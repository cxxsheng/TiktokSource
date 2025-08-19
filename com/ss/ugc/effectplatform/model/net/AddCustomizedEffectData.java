package com.ss.ugc.effectplatform.model.net;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Objects;

/* loaded from: classes12.dex */
public final class AddCustomizedEffectData implements Serializable {
    public final long effect_id;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.effect_id)};
    }

    public final AddCustomizedEffectData copy(long j) {
        return new AddCustomizedEffectData(j);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AddCustomizedEffectData) {
            return CheckNpe.checkEqual(((AddCustomizedEffectData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("AddCustomizedEffectData:%s", getObjects());
    }

    public final long getEffect_id() {
        return this.effect_id;
    }

    public AddCustomizedEffectData(long j) {
        this.effect_id = j;
    }
}
