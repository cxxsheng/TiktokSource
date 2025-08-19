package com.google.gson.patch;

import com.google.gson.TypeAdapter;
import java.util.Map;
import java.util.Set;

/* loaded from: classes21.dex */
public abstract class PatchTypeAdapter<T> extends TypeAdapter<T> {
    public abstract T apply(PatchTree patchTree, T t2, Map<Object, Set<String>> map);
}
