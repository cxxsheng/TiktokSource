package com.ss.android.ugc.aweme.shortvideo.subtitle;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class RequestIntelligentPackParams {

    @SerializedName("canvas")
    public final Canvas canvas;

    @SerializedName("face_res")
    public final String faceResult;

    @SerializedName("item_duration")
    public final int itemDuration;

    @SerializedName("origin_str")
    public final String originStr;

    @SerializedName("request_model")
    public final String requestModel;

    @SerializedName("style")
    public final String style;

    @SerializedName("utterances")
    public final List<UtteranceWithWords> utterances;

    public final RequestIntelligentPackParams copy(int i, Canvas canvas, List<UtteranceWithWords> utterances, String str, String str2, String style, String requestModel) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(utterances, "utterances");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        return new RequestIntelligentPackParams(i, canvas, utterances, str, str2, style, requestModel);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RequestIntelligentPackParams)) {
            return false;
        }
        RequestIntelligentPackParams requestIntelligentPackParams = (RequestIntelligentPackParams) obj;
        return this.itemDuration == requestIntelligentPackParams.itemDuration && Intrinsics.areEqual(this.canvas, requestIntelligentPackParams.canvas) && Intrinsics.areEqual(this.utterances, requestIntelligentPackParams.utterances) && Intrinsics.areEqual(this.originStr, requestIntelligentPackParams.originStr) && Intrinsics.areEqual(this.faceResult, requestIntelligentPackParams.faceResult) && Intrinsics.areEqual(this.style, requestIntelligentPackParams.style) && Intrinsics.areEqual(this.requestModel, requestIntelligentPackParams.requestModel);
    }

    public int hashCode() {
        int iHashCode = ((((this.itemDuration * 31) + this.canvas.hashCode()) * 31) + this.utterances.hashCode()) * 31;
        String str = this.originStr;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.faceResult;
        return ((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.style.hashCode()) * 31) + this.requestModel.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RequestIntelligentPackParams(itemDuration=");
        sb.append(this.itemDuration);
        sb.append(", canvas=");
        sb.append(this.canvas);
        sb.append(", utterances=");
        sb.append(this.utterances);
        sb.append(", originStr=");
        sb.append(this.originStr);
        sb.append(", faceResult=");
        sb.append(this.faceResult);
        sb.append(", style=");
        sb.append(this.style);
        sb.append(", requestModel=");
        sb.append(this.requestModel);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Canvas getCanvas() {
        return this.canvas;
    }

    public final String getFaceResult() {
        return this.faceResult;
    }

    public final int getItemDuration() {
        return this.itemDuration;
    }

    public final String getOriginStr() {
        return this.originStr;
    }

    public final String getRequestModel() {
        return this.requestModel;
    }

    public final String getStyle() {
        return this.style;
    }

    public final List<UtteranceWithWords> getUtterances() {
        return this.utterances;
    }

    public RequestIntelligentPackParams(int i, Canvas canvas, List<UtteranceWithWords> utterances, String str, String str2, String style, String requestModel) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        Intrinsics.checkNotNullParameter(utterances, "utterances");
        Intrinsics.checkNotNullParameter(style, "style");
        Intrinsics.checkNotNullParameter(requestModel, "requestModel");
        this.itemDuration = i;
        this.canvas = canvas;
        this.utterances = utterances;
        this.originStr = str;
        this.faceResult = str2;
        this.style = style;
        this.requestModel = requestModel;
    }
}
