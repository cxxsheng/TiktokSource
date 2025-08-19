package com.google.gson;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.gson.internal.LinkedTreeMap;
import java.util.Map;
import java.util.Set;

/* loaded from: classes21.dex */
public final class JsonObject extends JsonElement {
    public static final Parcelable.Creator<JsonObject> CREATOR = new C445510HSg(JsonObject.class);
    public final LinkedTreeMap<String, JsonElement> members;

    @Override // com.google.gson.JsonElement, android.os.Parcelable
    public int describeContents() {
        return super.describeContents();
    }

    @Override // com.google.gson.JsonElement, android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        super.writeToParcel(parcel, i);
        parcel.writeParcelable(this.members, i);
    }

    public Set<Map.Entry<String, JsonElement>> entrySet() {
        return this.members.entrySet();
    }

    public int hashCode() {
        return this.members.hashCode();
    }

    public Set<String> keySet() {
        return this.members.keySet();
    }

    public int size() {
        return this.members.size();
    }

    public JsonObject() {
        this.members = new LinkedTreeMap<>();
    }

    @Override // com.google.gson.JsonElement
    public JsonObject deepCopy() {
        JsonObject jsonObject = new JsonObject();
        for (Map.Entry<String, JsonElement> entry : this.members.entrySet()) {
            jsonObject.add(entry.getKey(), entry.getValue().deepCopy());
        }
        return jsonObject;
    }

    public boolean has(String str) {
        return this.members.containsKey(str);
    }

    private JsonElement createJsonElement(Object obj) {
        if (obj == null) {
            return JsonNull.INSTANCE;
        }
        return new JsonPrimitive(obj);
    }

    public JsonElement get(String str) {
        return this.members.get(str);
    }

    public JsonArray getAsJsonArray(String str) {
        return (JsonArray) this.members.get(str);
    }

    public JsonObject getAsJsonObject(String str) {
        return (JsonObject) this.members.get(str);
    }

    public JsonPrimitive getAsJsonPrimitive(String str) {
        return (JsonPrimitive) this.members.get(str);
    }

    public JsonElement remove(String str) {
        return this.members.remove(str);
    }

    public JsonObject(Parcel parcel) {
        super(parcel);
        this.members = new LinkedTreeMap<>();
        this.members = (LinkedTreeMap) parcel.readParcelable(LinkedTreeMap.class.getClassLoader());
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            if ((obj instanceof JsonObject) && ((JsonObject) obj).members.equals(this.members)) {
                return true;
            }
            return false;
        }
        return true;
    }

    public void addProperty(String str, Character ch) {
        add(str, createJsonElement(ch));
    }

    public void add(String str, JsonElement jsonElement) {
        if (jsonElement == null) {
            jsonElement = JsonNull.INSTANCE;
        }
        this.members.put(str, jsonElement);
    }

    public void addProperty(String str, String str2) {
        add(str, createJsonElement(str2));
    }

    public void addProperty(String str, Boolean bool) {
        add(str, createJsonElement(bool));
    }

    public void addProperty(String str, Number number) {
        add(str, createJsonElement(number));
    }
}
