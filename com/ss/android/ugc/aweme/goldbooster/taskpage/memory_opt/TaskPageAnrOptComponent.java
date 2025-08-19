package com.ss.android.ugc.aweme.goldbooster.taskpage.memory_opt;

import X.C039G;
import X.C0O4K;
import android.os.Bundle;
import androidx.lifecycle.ViewModel;
import com.bytedance.sysoptimizer.anr.AnrListener;
import com.bytedance.sysoptimizer.anr.AnrManager;
import com.ss.android.ugc.aweme.tetris.BaseComponent;
import com.ss.android.ugc.aweme.tetris.State;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.ALambdaS850S0100000_19;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes13.dex */
public final class TaskPageAnrOptComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection d;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(640));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(158));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS850S0100000_19(this, 490));

    static {
        ArrayList arrayList = new ArrayList(2);
        d = arrayList;
        arrayList.add(new C0O4K(101, 0, State.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return d;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "TaskPageAnrOptComponent";
    }

    public final void LLFZ() {
        BuildersKt__Builders_commonKt.async$default((CoroutineScope) this.b.getValue(), null, null, new TaskPageAnrOptComponent$tryRemoveMoneyGrowthFragment$1(this, null), 3, null);
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            AnrManager.getInstance().registerListener((AnrListener) this.c.getValue());
        } else if (i == 102) {
            AnrManager.getInstance().unRegisterListener((AnrListener) this.c.getValue());
        }
    }
}
