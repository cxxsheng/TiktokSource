package com.tananaev.jsonpatch;

import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonElement;
import com.tananaev.jsonpatch.gson.JsonPathSerializer;
import com.tananaev.jsonpatch.operation.AbsOperation;
import com.tananaev.jsonpatch.operation.InPlaceElementWrapper;
import java.util.Iterator;
import java.util.LinkedList;

/* loaded from: classes21.dex */
public class JsonPatch extends LinkedList<AbsOperation> {
    @Override // java.util.AbstractCollection
    public String toString() {
        GsonBuilder gsonBuilder = new GsonBuilder();
        gsonBuilder.registerTypeAdapter(JsonPath.class, new JsonPathSerializer());
        return GsonProtectorUtils.toJson(gsonBuilder.create(), this);
    }

    public JsonElement apply(JsonElement jsonElement) {
        InPlaceElementWrapper inPlaceElementWrapper = new InPlaceElementWrapper(jsonElement.deepCopy());
        Iterator<AbsOperation> it = iterator();
        while (it.hasNext()) {
            it.next().applyInPlace(inPlaceElementWrapper);
        }
        return inPlaceElementWrapper.getJsonElement();
    }
}
