package com.ss.android.ugc.aweme.homepage.tab.lottie;

import X.C039G;
import X.C0O4K;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes47.dex */
public final class MPFTabLottieComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection c;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 209));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 210));

    static {
        ArrayList arrayList = new ArrayList(1);
        c = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_VIEW_CREATED, false, "onViewCreated"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return c;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MPFTabLottieComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            Lazy lazy = TabLottieScope.LIZ;
            BuildersKt__Builders_commonKt.launch$default((CoroutineScope) TabLottieScope.LIZ.getValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookDefault(), null, new MPFTabLottieComponent$onViewCreated$1(this, null), 2, null);
        }
    }
}
