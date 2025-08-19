package kotlin.jvm.internal;

import X.C1IR8;
import X.C898510Z6o;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ChunkStreamNetworkCoreNew;
import com.ss.android.ugc.aweme.search.handler.PriorityHandlerNew;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes20.dex */
public class ALambdaS86S0210000_26 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS86S0210000_26 aLambdaS86S0210000_26) {
        ViewGroup viewGroup;
        if (aLambdaS86S0210000_26.z2 && (viewGroup = (ViewGroup) aLambdaS86S0210000_26.l0) != null) {
            viewGroup.setBackgroundColor(0);
        }
        ((View) aLambdaS86S0210000_26.l1).setVisibility(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS86S0210000_26 aLambdaS86S0210000_26) {
        C1IR8 c1ir8 = (C1IR8) aLambdaS86S0210000_26.l0;
        if (c1ir8 instanceof C898510Z6o) {
            ((C898510Z6o) c1ir8).LIZIZ().LJIIIIZZ = System.currentTimeMillis();
        }
        if (aLambdaS86S0210000_26.z2) {
            PriorityHandlerNew priorityHandlerNew = ((ChunkStreamNetworkCoreNew.ChunkStateMachineImplNew) aLambdaS86S0210000_26.l1).LJ.LJFF.LIZIZ;
            synchronized (priorityHandlerNew) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("flushSlowTasks called, shouldPendSlowTasks: ");
                sb.append(priorityHandlerNew.s);
                CachalotALog.LJ("PriorityHandler", StringBuilderCache.release(sb));
                if (priorityHandlerNew.s) {
                    Iterator it = ((ArrayList) priorityHandlerNew.u).iterator();
                    while (it.hasNext()) {
                        priorityHandlerNew.post((Runnable) it.next());
                    }
                    ((ArrayList) priorityHandlerNew.u).clear();
                    priorityHandlerNew.s = false;
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS86S0210000_26(C1IR8 c1ir8, T t2, boolean z, ChunkStreamNetworkCoreNew.ChunkStateMachineImplNew<T> chunkStateMachineImplNew) {
        super(0);
        this.$t = chunkStateMachineImplNew;
        this.l0 = c1ir8;
        this.z2 = t2;
        this.l1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS86S0210000_26(boolean z, ViewGroup viewGroup, View view, int i) {
        super(0);
        this.$t = i;
        this.z2 = z;
        this.l0 = viewGroup;
        this.l1 = view;
    }
}
