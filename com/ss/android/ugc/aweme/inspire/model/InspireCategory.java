package com.ss.android.ugc.aweme.inspire.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.rv.ICategory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InspireCategory implements ICategory {
    public final int id;
    public final String name;

    public final int getId() {
        return this.id;
    }

    @Override // com.ss.android.ugc.aweme.rv.ICategory
    public String getName() {
        return this.name;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InspireCategory id:");
        sb.append(this.id);
        sb.append(", name:name");
        return StringBuilderCache.release(sb);
    }

    public InspireCategory(String name, int i) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
        this.id = i;
    }
}
