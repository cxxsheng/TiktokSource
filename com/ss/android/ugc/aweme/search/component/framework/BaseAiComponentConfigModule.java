package com.ss.android.ugc.aweme.search.component.framework;

import X.C09CR;
import X.C1208680hRv;
import X.C1208720hRz;
import X.C791730Uuu;
import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public abstract class BaseAiComponentConfigModule<S, T, C extends C791730Uuu> extends BaseAiComponentModule<S, T> {
    public final C c;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.init(context);
        C1208720hRz c1208720hRz = (C1208720hRz) C09CR.LIZ(getUiManager(), C1208720hRz.class);
        if (c1208720hRz != null) {
            Class<?> clazz = this.c.getClass();
            C c = this.c;
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            c1208720hRz.a.put(clazz, c);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public BaseAiComponentConfigModule(C1208680hRv bizProcessor, C791730Uuu config, int i) {
        super(bizProcessor, i, null, null);
        Intrinsics.checkNotNullParameter(bizProcessor, "bizProcessor");
        Intrinsics.checkNotNullParameter(config, "config");
        this.c = config;
    }
}
