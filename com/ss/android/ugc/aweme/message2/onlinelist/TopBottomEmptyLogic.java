package com.ss.android.ugc.aweme.message2.onlinelist;

import X.C0UU6;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.ALambdaS29S0010000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class TopBottomEmptyLogic extends BasicRipsLogic<C0UU6> implements TopBottomEmptyApi {
    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TopBottomEmptyLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }

    @Override // com.ss.android.ugc.aweme.message2.onlinelist.TopBottomEmptyApi
    public void setShow(boolean z) {
        setState(new ALambdaS29S0010000_19(z, 13));
    }
}
