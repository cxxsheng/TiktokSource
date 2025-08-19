package com.bytedance.caijing.sdk.infra.base.api.container.annieXCard;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class CJAnnieLynxCardContext {
    public final Context context;

    public final Context getContext() {
        return this.context;
    }

    public CJAnnieLynxCardContext(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }
}
