package com.tananaev.jsonpatch.operation;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.tananaev.jsonpatch.JsonPath;
import com.xiaomi.mipush.sdk.Constants;

/* loaded from: classes21.dex */
public class RemoveOperation extends AbsOperation {
    @Override // com.tananaev.jsonpatch.operation.AbsOperation
    public String getOperationName() {
        return "remove";
    }

    public RemoveOperation(JsonPath jsonPath) {
        this.path = jsonPath;
    }

    @Override // com.tananaev.jsonpatch.operation.AbsOperation
    public void applyInPlace(InPlaceElementWrapper inPlaceElementWrapper) {
        int iIntValue;
        JsonElement jsonElementNavigate = this.path.head().navigate(inPlaceElementWrapper.getJsonElement());
        if (jsonElementNavigate.isJsonObject()) {
            jsonElementNavigate.getAsJsonObject().remove(this.path.tail());
            return;
        }
        if (!jsonElementNavigate.isJsonArray()) {
            return;
        }
        JsonArray asJsonArray = jsonElementNavigate.getAsJsonArray();
        if (this.path.tail().equals(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) {
            iIntValue = asJsonArray.size();
        } else {
            iIntValue = Integer.valueOf(this.path.tail()).intValue();
        }
        asJsonArray.remove(iIntValue);
    }
}
