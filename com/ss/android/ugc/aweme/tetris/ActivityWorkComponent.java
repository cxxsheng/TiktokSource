package com.ss.android.ugc.aweme.tetris;

import X.C039G;
import X.C0O4K;
import X.C19853012fF;
import android.os.Bundle;
import android.os.Handler;
import androidx.lifecycle.ViewModel;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.ugc.nunki.impl.optimize.MainThreadDelayExecutorByVSyncExp;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.aweme.tetris.TetrisExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class ActivityWorkComponent extends BaseComponent<ViewModel> {
    public static final /* synthetic */ Collection b;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(269));

    static {
        ArrayList arrayList = new ArrayList(3);
        b = arrayList;
        arrayList.add(new C0O4K(101, UserPublishActiveness.INVALID_VALUE, State.BEFORE_SUPER_ON_CREATE, false, "beforeSuperOnCreate"));
        arrayList.add(new C0O4K(102, 0, State.ON_WINDOW_FOCUS_CHANGED_FIRST_VISIBLE, false, "onActivityFirstFocused"));
        arrayList.add(new C0O4K(103, 0, State.ON_DESTROY, false, "onDestroy"));
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final Collection<C0O4K<State>> getComponentMessages() {
        return b;
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent, X.C0O4J
    public final String key() {
        return "ActivityWorkComponent";
    }

    @Override // com.ss.android.ugc.aweme.tetris.BaseComponent
    public final void run(int i, State state, Bundle bundle, C039G c039g, boolean z) {
        super.run(i, state, bundle, c039g, z);
        if (i == 101) {
            TetrisExecutor.LIZ.getClass();
            TetrisExecutor.LJIIJJI = true;
            TetrisExecutor.LJIIL = true;
            return;
        }
        if (i == 102) {
            TetrisExecutor.LIZ.getClass();
            TetrisExecutor.LJIIJJI = false;
            Iterator it = ((List) TetrisExecutor.LJI.getValue()).iterator();
            while (it.hasNext()) {
                C19853012fF.LIZ((Runnable) it.next());
            }
            TetrisExecutor.LIZ.getClass();
            Iterator it2 = ((List) TetrisExecutor.LJ.getValue()).iterator();
            while (it2.hasNext()) {
                C19853012fF.LIZ((Runnable) it2.next());
            }
            ((Handler) this.a.getValue()).postDelayed(new Runnable() { // from class: X.0i5S
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    TetrisExecutor.LIZ.getClass();
                    TetrisExecutor.LJIIL = false;
                    Iterator it3 = ((List) TetrisExecutor.LJFF.getValue()).iterator();
                    while (it3.hasNext()) {
                        C19853012fF.LIZ((Runnable) it3.next());
                    }
                }
            }, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            return;
        }
        if (i == 103) {
            TetrisExecutor.LIZ.getClass();
            TetrisExecutor.LJIIJJI = false;
            TetrisExecutor.LJIIL = false;
            Iterator it3 = ((List) TetrisExecutor.LJ.getValue()).iterator();
            while (it3.hasNext()) {
                C19853012fF.LJ((Runnable) it3.next());
            }
            TetrisExecutor.LIZ.getClass();
            Iterator it4 = ((List) TetrisExecutor.LJFF.getValue()).iterator();
            while (it4.hasNext()) {
                C19853012fF.LJ((Runnable) it4.next());
            }
            TetrisExecutor.LIZ.getClass();
            Iterator it5 = ((List) TetrisExecutor.LJII.getValue()).iterator();
            while (it5.hasNext()) {
                C19853012fF.LJ((Runnable) it5.next());
            }
            TetrisExecutor.LIZ.getClass();
            Iterator it6 = ((List) TetrisExecutor.LJI.getValue()).iterator();
            while (it6.hasNext()) {
                C19853012fF.LJ((Runnable) it6.next());
            }
            TetrisExecutor.LIZ.getClass();
            Iterator<Runnable> it7 = TetrisExecutor.LJIIIZ.iterator();
            while (it7.hasNext()) {
                C19853012fF.LJ(it7.next());
            }
            Iterator<Runnable> it8 = MainThreadDelayExecutorByVSyncExp.LIZ.iterator();
            Intrinsics.checkNotNullExpressionValue(it8, "iterator(...)");
            while (it8.hasNext()) {
                Runnable next = it8.next();
                Intrinsics.checkNotNull(next);
                C19853012fF.LJ(next);
            }
            TetrisExecutor.LIZ.getClass();
            ((List) TetrisExecutor.LJ.getValue()).clear();
            ((List) TetrisExecutor.LJFF.getValue()).clear();
            ((List) TetrisExecutor.LJII.getValue()).clear();
            ((List) TetrisExecutor.LJI.getValue()).clear();
            TetrisExecutor.LJIIIZ.clear();
            MainThreadDelayExecutorByVSyncExp.LIZ.clear();
            QmiHandler.removeCallbacksAndMessages2((Handler) this.a.getValue(), null);
        }
    }
}
