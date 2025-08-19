package com.tananaev.jsonpatch.operation;

import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.tananaev.jsonpatch.JsonPath;

/* loaded from: classes21.dex */
public abstract class AbsOperation {

    @SerializedName("op")
    public String operationName = getOperationName();
    public JsonPath path;

    public abstract void applyInPlace(InPlaceElementWrapper inPlaceElementWrapper);

    public abstract String getOperationName();

    public JsonElement apply(JsonElement jsonElement) {
        InPlaceElementWrapper inPlaceElementWrapper = new InPlaceElementWrapper(jsonElement.deepCopy());
        applyInPlace(inPlaceElementWrapper);
        return inPlaceElementWrapper.getJsonElement();
    }
}
