package com.tananaev.jsonpatch.operation;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.tananaev.jsonpatch.JsonPath;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes21.dex */
public class MoveOperation extends AbsOperation {
    public final JsonPath from;

    @Override // com.tananaev.jsonpatch.operation.AbsOperation
    public String getOperationName() {
        return "move";
    }

    @Override // com.tananaev.jsonpatch.operation.AbsOperation
    public void applyInPlace(InPlaceElementWrapper inPlaceElementWrapper) {
        int iIntValue;
        int iIntValue2;
        JsonElement jsonElement = inPlaceElementWrapper.getJsonElement();
        JsonElement jsonElementNavigate = this.from.navigate(jsonElement);
        JsonElement jsonElementNavigate2 = this.from.head().navigate(jsonElement);
        JsonElement jsonElementNavigate3 = this.path.head().navigate(jsonElement);
        if (jsonElementNavigate2.isJsonObject()) {
            jsonElementNavigate2.getAsJsonObject().remove(this.from.tail());
        } else if (jsonElementNavigate2.isJsonArray()) {
            JsonArray asJsonArray = jsonElementNavigate2.getAsJsonArray();
            if (this.from.tail().equals(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) {
                iIntValue = asJsonArray.size();
            } else {
                iIntValue = Integer.valueOf(this.from.tail()).intValue();
            }
            asJsonArray.remove(iIntValue);
        }
        if (jsonElementNavigate3.isJsonObject()) {
            jsonElementNavigate3.getAsJsonObject().add(this.path.tail(), jsonElementNavigate);
            return;
        }
        if (!jsonElementNavigate3.isJsonArray()) {
            return;
        }
        JsonArray asJsonArray2 = jsonElementNavigate3.getAsJsonArray();
        if (this.path.tail().equals(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) {
            iIntValue2 = asJsonArray2.size();
        } else {
            iIntValue2 = Integer.valueOf(this.path.tail()).intValue();
        }
        ArrayList arrayList = new ArrayList();
        Iterator<JsonElement> it = asJsonArray2.iterator();
        while (it.hasNext()) {
            JsonElement next = it.next();
            it.remove();
            arrayList.add(next);
        }
        arrayList.add(iIntValue2, jsonElementNavigate);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            asJsonArray2.add((JsonElement) it2.next());
        }
    }

    public MoveOperation(JsonPath jsonPath, JsonPath jsonPath2) {
        this.path = jsonPath2;
        this.from = jsonPath;
    }
}
