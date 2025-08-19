package com.bytedance.ttcjpaysdk.code.skm.api.bean;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class CodePayPushData {
    public final JSONObject LIZ;

    public final JSONObject getMsgData() {
        return this.LIZ;
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CodePayPushData:%s", this.LIZ);
    }

    public CodePayPushData(JSONObject msgData) {
        Intrinsics.checkNotNullParameter(msgData, "msgData");
        this.LIZ = msgData;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CodePayPushData)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((CodePayPushData) obj).LIZ}, new Object[]{this.LIZ});
    }
}
