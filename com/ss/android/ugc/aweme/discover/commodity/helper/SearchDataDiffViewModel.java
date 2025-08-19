package com.ss.android.ugc.aweme.discover.commodity.helper;

import X.C509760JsB;
import X.InterfaceC1181750gkU;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class SearchDataDiffViewModel extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public InterfaceC1181750gkU a;

    public final void Yk1(LifecycleOwner lifecycleOwner, InterfaceC1181750gkU interfaceC1181750gkU) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = interfaceC1181750gkU;
        new NextLiveData().observe(lifecycleOwner, new C509760JsB(new ALambdaS910S0100000_26(interfaceC1181750gkU, 34)));
        new NextLiveData().observe(lifecycleOwner, new C509760JsB(new ALambdaS910S0100000_26(interfaceC1181750gkU, 35)));
        new NextLiveData().observe(lifecycleOwner, new C509760JsB(new ALambdaS910S0100000_26(interfaceC1181750gkU, 36)));
    }
}
