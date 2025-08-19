package com.ss.android.ugc.aweme.im.sdk.module.session.rips.school;

import X.C515630K3y;
import X.C783720Uhz;
import X.C969890bEm;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.ALambdaS920S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ChooseSchoolStatusLogic extends BasicRipsLogic<C969890bEm> {
    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        C783720Uhz.LIZ((FragmentActivity) getInjectionAware().get(FragmentActivity.class, null)).b.observe(getOwner(), new C515630K3y(new ALambdaS920S0100000_36(this, 300)));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ChooseSchoolStatusLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }
}
