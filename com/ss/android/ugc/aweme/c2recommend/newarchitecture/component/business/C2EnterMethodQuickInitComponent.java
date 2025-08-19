package com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business;

import X.C1B8J;
import X.C1BCP;
import X.C2206531BHk;
import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.c2feed.helper.EnterMethod;
import com.ss.android.ugc.aweme.c2page.impl.newarchitecture.component.mob.MobComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes42.dex */
public final class C2EnterMethodQuickInitComponent extends C1B8J {
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 285));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS844S0100000_13(this, 142));

    @Override // X.C1B8J
    public final void LJIJ() {
        MutableLiveData<String> mutableLiveData;
        String value;
        C2206531BHk c2206531BHk = (C2206531BHk) this.c.getValue();
        if (c2206531BHk != null && (mutableLiveData = c2206531BHk.b) != null && (value = mutableLiveData.getValue()) != null) {
            String str = ((MobComponent) this.b.getValue()).f.LIZIZ;
            if (StringsKt__StringsJVMKt.equals$default(str, "click_xtab", false, 2, null) || StringsKt__StringsJVMKt.equals$default(str, EnterMethod.IDLE_PRE_CREATE.getMethod(), false, 2, null)) {
                MobComponent mobComponent = (MobComponent) this.b.getValue();
                C1BCP c1bcp = ((MobComponent) this.b.getValue()).f;
                c1bcp.LIZIZ = value;
                mobComponent.getClass();
                mobComponent.f = c1bcp;
                mobComponent.LJIILIIL().LIZLLL(c1bcp);
            }
        }
    }
}
