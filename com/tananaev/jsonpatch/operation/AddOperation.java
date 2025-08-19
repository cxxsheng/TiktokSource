package com.tananaev.jsonpatch.operation;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.tananaev.jsonpatch.JsonPath;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes21.dex */
public class AddOperation extends AbsOperation {

    @SerializedName("value")
    public JsonElement data;

    @Override // com.tananaev.jsonpatch.operation.AbsOperation
    public String getOperationName() {
        return "add";
    }

    @Override // com.tananaev.jsonpatch.operation.AbsOperation
    public void applyInPlace(InPlaceElementWrapper inPlaceElementWrapper) {
        int iIntValue;
        JsonElement jsonElementNavigate = this.path.head().navigate(inPlaceElementWrapper.getJsonElement());
        if (jsonElementNavigate.isJsonObject()) {
            jsonElementNavigate.getAsJsonObject().add(this.path.tail(), this.data);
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
        ArrayList arrayList = new ArrayList();
        Iterator<JsonElement> it = asJsonArray.iterator();
        while (it.hasNext()) {
            JsonElement next = it.next();
            it.remove();
            arrayList.add(next);
        }
        arrayList.add(iIntValue, this.data);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            asJsonArray.add((JsonElement) it2.next());
        }
    }

    public AddOperation(JsonPath jsonPath, JsonElement jsonElement) {
        this.data = jsonElement;
        this.path = jsonPath;
    }
}
