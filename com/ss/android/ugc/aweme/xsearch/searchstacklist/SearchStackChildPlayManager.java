package com.ss.android.ugc.aweme.xsearch.searchstacklist;

import X.C0YD0;
import X.C1181120gjT;
import X.C2290181Edp;
import X.C876030YIc;
import X.C881190Yao;
import X.InterfaceC873680Y9b;
import X.ViewOnAttachStateChangeListenerC1220090hkK;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class SearchStackChildPlayManager implements InterfaceC873680Y9b, View.OnAttachStateChangeListener {
    public final C2290181Edp a;
    public final XSearchStackList b;
    public final SearchStackPlayManager c;
    public C881190Yao d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;

    @Override // X.InterfaceC873680Y9b
    public final void LLIFFJFJJ() {
    }

    @Override // X.InterfaceC873680Y9b
    public final String M1() {
        return "defaultString";
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.view.View] */
    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        return this.b.getView();
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        C1181120gjT.LIZLLL("SearchStackChildPlayManager", "playMedia()");
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1Ef0
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((a0) this.a.f.getValue()).LJIILL();
            }
        });
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
        C1181120gjT.LIZLLL("SearchStackChildPlayManager", "contextPause()");
        if (!LIZIZ()) {
            return;
        }
        LIZ(AFLambdaS379S0000000_21.get$arr$(122));
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLI() {
        C1181120gjT.LIZLLL("SearchStackChildPlayManager", "contextResume()");
        if (!LIZIZ()) {
            return;
        }
        LIZ(AFLambdaS379S0000000_21.get$arr$(123));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZIZ() {
        C1181120gjT.LIZLLL("SearchStackChildPlayManager", "validCheck()");
        if (((RecyclerView) this.b.getView()).getLayoutManager() == null || ((ViewGroup) this.b.getView()).getChildCount() <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIZ() {
        C1181120gjT.LIZLLL("SearchStackChildPlayManager", "pauseMedia()");
        ((a0) this.f.getValue()).LJIJ();
        if (!LIZIZ()) {
            return;
        }
        C1181120gjT.LIZLLL("SearchStackChildPlayManager", "pauseAll()");
        if (LIZIZ()) {
            LIZ(AFLambdaS379S0000000_21.get$arr$(124));
        }
    }

    @Override // X.InterfaceC873680Y9b
    public final void releaseMedia() {
        C1181120gjT.LIZLLL("SearchStackChildPlayManager", "releaseMedia()");
        ((a0) this.f.getValue()).LIZ();
        C1181120gjT.LIZLLL("SearchStackChildPlayManager", "pauseAll()");
        if (LIZIZ()) {
            LIZ(AFLambdaS379S0000000_21.get$arr$(124));
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        ViewOnAttachStateChangeListenerC1220090hkK viewOnAttachStateChangeListenerC1220090hkK = (ViewOnAttachStateChangeListenerC1220090hkK) this.e.getValue();
        viewOnAttachStateChangeListenerC1220090hkK.getClass();
        viewOnAttachStateChangeListenerC1220090hkK.LIZ();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        ((ViewOnAttachStateChangeListenerC1220090hkK) this.e.getValue()).onViewDetachedFromWindow(v);
    }

    public final void LIZ(Function1<? super C0YD0, ? extends Object> function1) {
        List<Integer> list;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doForChildren(");
        sb.append(function1);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchStackChildPlayManager", StringBuilderCache.release(sb));
        C0YD0 c0yd0 = this.a.LIZ;
        if (c0yd0 != null && (list = c0yd0.LJIIIIZZ) != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                Object next = it.next();
                Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                C0YD0 c0yd0LIZIZ = C876030YIc.LIZ.LIZIZ(((Number) next).intValue());
                if (c0yd0LIZIZ != null) {
                    function1.invoke(c0yd0LIZIZ);
                }
            }
        }
    }

    public SearchStackChildPlayManager(C2290181Edp searchStackData, XSearchStackList xSearchStackList, SearchStackPlayManager searchStackPlayManager, SearchStackPlayManager parentPlayManager) {
        Intrinsics.checkNotNullParameter(searchStackData, "searchStackData");
        Intrinsics.checkNotNullParameter(xSearchStackList, "xSearchStackList");
        Intrinsics.checkNotNullParameter(parentPlayManager, "parentPlayManager");
        this.a = searchStackData;
        this.b = xSearchStackList;
        this.c = parentPlayManager;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 256));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 257));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 258));
    }
}
