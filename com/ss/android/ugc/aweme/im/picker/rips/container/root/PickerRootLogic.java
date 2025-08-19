package com.ss.android.ugc.aweme.im.picker.rips.container.root;

import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.RootLogic;
import kotlin.jvm.internal.AFLambdaS394S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public class PickerRootLogic extends RootLogic {
    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic, X.InterfaceC1738350vEE
    public void onCreate() {
        super.onCreate();
        attach(AFLambdaS394S0000000_36.get$arr$(77));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PickerRootLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }
}
