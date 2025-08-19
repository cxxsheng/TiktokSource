package com.bytedance.ies.android.loki_api.component.config;

import android.view.View;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public final class LokiUGenEvent {
    public final String LIZ;
    public final View LIZIZ;
    public final int LIZJ;
    public final JSONObject LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LokiUGenEvent) {
            return CheckNpe.checkEqual(((LokiUGenEvent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LokiUGenEvent:%s,%s,%s,%s", LIZ());
    }

    public LokiUGenEvent(String componentId, View target, int i, JSONObject content) {
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(content, "content");
        this.LIZ = componentId;
        this.LIZIZ = target;
        this.LIZJ = i;
        this.LIZLLL = content;
    }
}
