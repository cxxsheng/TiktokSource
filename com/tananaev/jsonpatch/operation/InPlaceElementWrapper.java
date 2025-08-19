package com.tananaev.jsonpatch.operation;

import com.google.gson.JsonElement;

/* loaded from: classes21.dex */
public class InPlaceElementWrapper {
    public JsonElement jsonElement;

    public JsonElement getJsonElement() {
        return this.jsonElement;
    }

    public void setJsonElement(JsonElement jsonElement) {
        this.jsonElement = jsonElement;
    }

    public InPlaceElementWrapper(JsonElement jsonElement) {
        this.jsonElement = jsonElement;
    }
}
