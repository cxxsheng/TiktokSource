package com.google.gson.patch;

import com.google.gson.JsonElement;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class PatchTree {
    public List<PatchTree> children;
    public final String name;
    public String op;
    public final String path;
    public JsonElement value;

    public final List<PatchTree> getChildren() {
        return this.children;
    }

    public final String getName() {
        return this.name;
    }

    public final String getOp() {
        return this.op;
    }

    public final String getPath() {
        return this.path;
    }

    public final JsonElement getValue() {
        return this.value;
    }

    public final void setChildren(List<PatchTree> list) {
        this.children = list;
    }

    public final void setOp(String str) {
        this.op = str;
    }

    public final void setValue(JsonElement jsonElement) {
        this.value = jsonElement;
    }

    public PatchTree(String path, String name) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(name, "name");
        this.path = path;
        this.name = name;
    }
}
