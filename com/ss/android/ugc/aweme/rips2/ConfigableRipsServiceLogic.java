package com.ss.android.ugc.aweme.rips2;

import X.InterfaceC1728110uxi;
import X.InterfaceC1752980vbp;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public class ConfigableRipsServiceLogic<T extends InterfaceC1752980vbp> extends RipsServiceLogic {
    public final T c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ConfigableRipsServiceLogic(InterfaceC1728110uxi ripsContext, T config, InjectionAware injectionAware) {
        super(ripsContext, injectionAware);
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.c = config;
    }
}
