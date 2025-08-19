package com.ss.android.ugc.aweme.homepage.tetris.ability.mainactivity;

import X.C1318760kJT;
import X.InterfaceC21634319es;
import android.content.Intent;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS859S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public final class MADataCenterComponent extends BaseComponent<ViewModel> implements InterfaceC21634319es {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS859S0100000_28(this, 284));

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "MADataCenterComponent";
    }

    @Override // X.InterfaceC21634319es
    public final boolean onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        ((C1318760kJT) this.a.getValue()).bl1(intent, "onNewIntent");
        return false;
    }
}
