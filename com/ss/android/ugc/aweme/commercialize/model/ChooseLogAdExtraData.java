package com.ss.android.ugc.aweme.commercialize.model;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class ChooseLogAdExtraData {
    public final JSONObject adExtraData;

    private Object[] getObjects() {
        return new Object[]{this.adExtraData};
    }

    public final ChooseLogAdExtraData copy(JSONObject adExtraData) {
        Intrinsics.checkNotNullParameter(adExtraData, "adExtraData");
        return new ChooseLogAdExtraData(adExtraData);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ChooseLogAdExtraData) {
            return CheckNpe.checkEqual(((ChooseLogAdExtraData) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ChooseLogAdExtraData:%s", getObjects());
    }

    public final JSONObject getAdExtraData() {
        return this.adExtraData;
    }

    public ChooseLogAdExtraData(JSONObject adExtraData) {
        Intrinsics.checkNotNullParameter(adExtraData, "adExtraData");
        this.adExtraData = adExtraData;
    }
}
