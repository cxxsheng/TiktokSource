package com.bytedance.ies.ugc.aweme.cube.api.model;

import com.lynx.tasm.TemplateBundle;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class DecodeInfo extends DecodeRecord {
    public final TemplateBundle bundle;

    public final TemplateBundle getBundle() {
        return this.bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DecodeInfo(long j, TemplateBundle bundle, boolean z) {
        super(j, z);
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        this.bundle = bundle;
    }
}
