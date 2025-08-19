package com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert;

import X.C1B52;
import X.C1B5T;
import X.C1B5U;
import X.C1B5V;
import X.C1B6Z;
import X.C1B7M;
import X.C2203331B5c;
import X.InterfaceC2203341B5d;
import X.InterfaceC2203521B5v;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.ml.video.channel.component.jingxuan.insert.CancelReason;
import com.ss.android.ugc.aweme.o.c2feed.core.C2Feed;
import java.util.AbstractCollection;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes42.dex */
public final class MLVideoDynamicInsertComponent extends C1B6Z {
    public final Lazy b;
    public final Lazy c;

    @Override // X.C1B6Z
    public final void onResume() {
        LJJ();
    }

    @Override // X.C1B6Z
    public final void onDestroy() {
        C1B5V.LJII = null;
        List<InterfaceC2203341B5d> list = C1B5V.LJIIIIZZ;
        if (list != null) {
            ((ArrayList) list).clear();
        }
        C1B5V.LIZJ = null;
        C1B5V.LJ = null;
        C1B5V.LIZLLL = null;
    }

    public final void LJJ() {
        Function0<Unit> function0;
        Function0<Unit> function02;
        C1B5U c1b5u = (C1B5U) ((PriorityBlockingQueue) this.b.getValue()).poll();
        if (c1b5u != null && (function02 = c1b5u.LIZLLL) != null) {
            function02.invoke();
        }
        while (!((AbstractCollection) this.b.getValue()).isEmpty()) {
            C1B5U c1b5u2 = (C1B5U) ((PriorityBlockingQueue) this.b.getValue()).poll();
            if (c1b5u2 != null && (function0 = c1b5u2.LJFF) != null) {
                function0.invoke();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MLVideoDynamicInsertComponent(InterfaceC2203521B5v context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(422));
        this.c = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(421));
    }

    @Override // X.C1B6Z
    public final void LJIJJLI(View view, Bundle bundle) {
        RecyclerView recyclerView;
        Intrinsics.checkNotNullParameter(view, "view");
        C1B52 viewModel = LJIIIIZZ();
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        C1B5V.LJII = viewModel;
        C1B7M.LIZ(LJIIIIZZ(), Reflection.getOrCreateKotlinClass(C2203331B5c.class), Dispatchers.getMain(), new ALambdaS930S0100000_46(this, 598));
        C1B7M.LIZ(LJIIIIZZ(), Reflection.getOrCreateKotlinClass(C1B5T.class), Dispatchers.getMain(), new ALambdaS930S0100000_46(this, 599));
        C2Feed c2FeedLIZLLL = LIZLLL();
        if (c2FeedLIZLLL != null && (recyclerView = c2FeedLIZLLL.getRecyclerView()) != null) {
            recyclerView.addOnItemTouchListener(new RecyclerView.OnItemTouchListener() { // from class: X.1B3n
                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public void onRequestDisallowInterceptTouchEvent(boolean z) {
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public void onTouchEvent(RecyclerView rv, MotionEvent e) {
                    Intrinsics.checkNotNullParameter(rv, "rv");
                    Intrinsics.checkNotNullParameter(e, "e");
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnItemTouchListener
                public final boolean onInterceptTouchEvent(RecyclerView rv, MotionEvent e) {
                    C1690890tzg c1690890tzg;
                    Intrinsics.checkNotNullParameter(rv, "rv");
                    Intrinsics.checkNotNullParameter(e, "e");
                    if (e.getAction() != 0 || (c1690890tzg = C1B5V.LIZLLL) == null || c1690890tzg.LIZJ == null) {
                        return false;
                    }
                    C1B5V.LIZ(CancelReason.TOUCH);
                    return false;
                }
            });
        }
    }
}
