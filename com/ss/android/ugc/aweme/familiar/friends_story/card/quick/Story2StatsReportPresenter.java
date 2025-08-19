package com.ss.android.ugc.aweme.familiar.friends_story.card.quick;

import X.AbstractC1078480e3v;
import X.C850103Ds;
import X.InterfaceC987503mo;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.MutableLiveData;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.ALambdaS885S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class Story2StatsReportPresenter extends AbstractC1078480e3v {
    public static String o;
    public final Lazy n = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(259));

    @Override // X.AbstractC1078480e3v
    public final void observeVM(Fragment fragment) {
        MutableLiveData mutableLiveDataU80;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        InterfaceC987503mo interfaceC987503mo = this.k;
        if (interfaceC987503mo != null && (mutableLiveDataU80 = interfaceC987503mo.u80()) != null) {
            mutableLiveDataU80.observe(fragment, new C850103Ds(new ALambdaS885S0100000_1(this, 110)));
        }
    }
}
