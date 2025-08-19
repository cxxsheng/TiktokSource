package com.ss.android.ugc.aweme.shortvideo.subtitle;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class RequestHighlightParams {

    @SerializedName("canvas")
    public final Canvas canvas;

    @SerializedName("item_duration")
    public final int itemDuration;

    @SerializedName("request_model")
    public final String requestModel;

    @SerializedName("utterances")
    public final List<UtteranceWithWords> utterances;

    private Object[] getObjects() {
        return new Object[]{Integer.valueOf(this.itemDuration), this.canvas, this.utterances, this.requestModel};
    }

    public final RequestHighlightParams copy(int i, Canvas canvas, List<UtteranceWithWords> utterances, String requestModel) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(utterances, "utterances");
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        return new RequestHighlightParams(i, canvas, utterances, requestModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RequestHighlightParams) {
            return CheckNpe.checkEqual(((RequestHighlightParams) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("RequestHighlightParams:%s,%s,%s,%s", getObjects());
    }

    public final Canvas getCanvas() {
        return this.canvas;
    }

    public final int getItemDuration() {
        return this.itemDuration;
    }

    public final String getRequestModel() {
        return this.requestModel;
    }

    public final List<UtteranceWithWords> getUtterances() {
        return this.utterances;
    }

    public RequestHighlightParams(int i, Canvas canvas, List<UtteranceWithWords> utterances, String requestModel) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(utterances, "utterances");
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        this.itemDuration = i;
        this.canvas = canvas;
        this.utterances = utterances;
        this.requestModel = requestModel;
    }
}
