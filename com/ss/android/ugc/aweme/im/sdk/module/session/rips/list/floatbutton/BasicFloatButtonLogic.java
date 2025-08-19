package com.ss.android.ugc.aweme.im.sdk.module.session.rips.list.floatbutton;

import X.C1708080uRP;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public abstract class BasicFloatButtonLogic extends BasicRipsLogic<C1708080uRP> {
    public abstract void onClick();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BasicFloatButtonLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }
}
