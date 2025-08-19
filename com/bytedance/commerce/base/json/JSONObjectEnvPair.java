package com.bytedance.commerce.base.json;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public final class JSONObjectEnvPair {
    public final Function1<JSONObject, Unit> init;

    private Object[] getObjects() {
        return new Object[]{this.init};
    }

    public final JSONObjectEnvPair copy(Function1<? super JSONObject, Unit> function1) {
        return new JSONObjectEnvPair(function1);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof JSONObjectEnvPair) {
            return CheckNpe.checkEqual(((JSONObjectEnvPair) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("JSONObjectEnvPair:%s", getObjects());
    }

    public final Function1<JSONObject, Unit> getInit() {
        return this.init;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JSONObjectEnvPair(Function1<? super JSONObject, Unit> function1) {
        this.init = function1;
    }

    public final void apply(JSONObject jSONObject) {
        this.init.invoke(jSONObject);
    }
}
