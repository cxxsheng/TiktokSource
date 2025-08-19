package com.google.gson.internal.bind;

import com.google.gson.patch.PatchTree;
import com.google.gson.stream.JsonReader;
import com.google.gson.stream.JsonWriter;
import java.lang.reflect.Field;
import java.util.Map;
import java.util.Set;

/* loaded from: classes21.dex */
public abstract class BoundField {
    public final boolean deserialized;
    public final String name;
    public final boolean serialized;

    public abstract void apply(PatchTree patchTree, Object obj, Map<Object, Set<String>> map);

    public abstract Field getField();

    public abstract Object getFileValue(Object obj);

    public abstract void read(JsonReader jsonReader, Object obj);

    public abstract void setFieldValue(Object obj, Object obj2);

    public abstract void write(JsonWriter jsonWriter, Object obj);

    public abstract boolean writeField(Object obj);

    public BoundField(String str, boolean z, boolean z2) {
        this.name = str;
        this.serialized = z;
        this.deserialized = z2;
    }
}
