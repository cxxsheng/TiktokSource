package com.ss.android.ugc.playerkit.model;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class DaspSignal {
    public final String name;
    public final String type;
    public final String value;

    public final String getName() {
        return this.name;
    }

    public final String getType() {
        return this.type;
    }

    public final String getValue() {
        return this.value;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{name:");
        sb.append(this.name);
        sb.append(" | value:");
        sb.append(this.value);
        sb.append(" | type:");
        sb.append(this.type);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public DaspSignal(String name, String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.name = name;
        this.value = value;
        this.type = "str";
    }

    public DaspSignal(String name, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.value = String.valueOf(i);
        this.type = "int";
    }

    public DaspSignal(String name, float f) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.value = String.valueOf(f);
        this.type = "float";
    }

    public DaspSignal(String name, boolean z) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.value = String.valueOf(z);
        this.type = "bool";
    }

    public DaspSignal(String name, Object obj) {
        String string;
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.value = (obj == null || (string = obj.toString()) == null) ? "None" : string;
        if (obj instanceof Boolean) {
            this.type = "bool";
            return;
        }
        if (obj instanceof Integer) {
            this.type = "int";
            return;
        }
        if (obj instanceof Long) {
            this.type = "int";
            return;
        }
        if (obj instanceof Float) {
            this.type = "float";
            return;
        }
        if (obj instanceof Double) {
            this.type = "float";
        } else if (obj instanceof String) {
            this.type = "str";
        } else {
            this.type = "str";
        }
    }
}
