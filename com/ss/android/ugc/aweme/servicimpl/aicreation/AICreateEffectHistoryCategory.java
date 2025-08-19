package com.ss.android.ugc.aweme.servicimpl.aicreation;

import com.ss.android.ugc.aweme.rv.ICategory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class AICreateEffectHistoryCategory implements ICategory {
    public final String name;

    @Override // com.ss.android.ugc.aweme.rv.ICategory
    public String getName() {
        return this.name;
    }

    public AICreateEffectHistoryCategory(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
    }
}
