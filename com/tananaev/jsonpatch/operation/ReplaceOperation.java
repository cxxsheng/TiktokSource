package com.tananaev.jsonpatch.operation;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.tananaev.jsonpatch.JsonPath;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes21.dex */
public class ReplaceOperation extends AbsOperation {

    @SerializedName("value")
    public JsonElement data;

    @Override // com.tananaev.jsonpatch.operation.AbsOperation
    public String getOperationName() {
        return "replace";
    }

    @Override // com.tananaev.jsonpatch.operation.AbsOperation
    public void applyInPlace(InPlaceElementWrapper inPlaceElementWrapper) {
        int iIntValue;
        JsonElement jsonElementNavigate = this.path.head().navigate(inPlaceElementWrapper.getJsonElement());
        if (jsonElementNavigate.isJsonObject()) {
            jsonElementNavigate.getAsJsonObject().add(this.path.tail(), this.data);
            return;
        }
        if (jsonElementNavigate.isJsonArray()) {
            JsonArray asJsonArray = jsonElementNavigate.getAsJsonArray();
            if (this.path.tail().equals(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) {
                iIntValue = asJsonArray.size();
            } else {
                iIntValue = Integer.valueOf(this.path.tail()).intValue();
            }
            if (iIntValue < asJsonArray.size()) {
                asJsonArray.set(iIntValue, this.data);
                return;
            } else {
                asJsonArray.add(this.data);
                return;
            }
        }
        inPlaceElementWrapper.setJsonElement(this.data);
    }

    public ReplaceOperation(JsonPath jsonPath, JsonElement jsonElement) {
        this.path = jsonPath;
        this.data = jsonElement;
    }
}
