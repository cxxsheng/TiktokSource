package com.tt.miniapp.component;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes30.dex */
public abstract class Event {
    public final String name;

    public boolean autoAddData() {
        return true;
    }

    public JSONObject toJson(JSONObject jsonObject) {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        return jsonObject;
    }

    public final String getName() {
        return this.name;
    }

    public Event(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
    }
}
