package com.ss.android.ugc.aweme.xsearch.searchlist;

import X.C0YD0;
import X.C1181120gjT;
import X.C876030YIc;
import X.C881510YbK;
import X.InterfaceC2290391EeA;
import X.InterfaceC873680Y9b;
import X.ViewOnAttachStateChangeListenerC1220090hkK;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.flowfeed.utils.a0;
import com.ss.android.ugc.aweme.xsearch.searchlist.ILynxSearchList;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.camera.sdk.BuildConfig;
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
public final class SearchListChildPlayManager implements InterfaceC873680Y9b, InterfaceC2290391EeA, View.OnAttachStateChangeListener {
    public final SearchListData a;
    public final XSearchList b;
    public final SearchListPlayManager c;
    public C881510YbK d;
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

    @Override // X.InterfaceC873680Y9b
    public final void LJJLIIIJLJLI() {
        C1181120gjT.LIZLLL("SearchListChildPlayManager", "playMedia()");
        ThreadUtils.runOnUiThread(new Runnable() { // from class: X.1Eez
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ((a0) this.a.f.getValue()).LJIILL();
            }
        });
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIIZZ() {
        C1181120gjT.LIZLLL("SearchListChildPlayManager", "contextPause()");
        if (!LIZJ()) {
            return;
        }
        LIZIZ(AFLambdaS379S0000000_21.get$arr$(119));
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJJLI() {
        C1181120gjT.LIZLLL("SearchListChildPlayManager", "contextResume()");
        if (!LIZJ()) {
            return;
        }
        LIZIZ(AFLambdaS379S0000000_21.get$arr$(120));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final boolean LIZJ() {
        C1181120gjT.LIZLLL("SearchListChildPlayManager", "validCheck()");
        if (((RecyclerView) this.b.getView()).getLayoutManager() == null || ((ViewGroup) this.b.getView()).getChildCount() <= 0) {
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC873680Y9b
    public final void LJIIIZ() {
        C1181120gjT.LIZLLL("SearchListChildPlayManager", "pauseMedia()");
        ((a0) this.f.getValue()).LJIJ();
        if (!LIZJ()) {
            return;
        }
        C1181120gjT.LIZLLL("SearchListChildPlayManager", "pauseAll()");
        if (LIZJ()) {
            LIZIZ(AFLambdaS379S0000000_21.get$arr$(BuildConfig.VERSION_CODE));
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [android.view.View] */
    @Override // X.InterfaceC873680Y9b
    public final View LJJLIIIJLLLLLLLZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("container(): ");
        sb.append(this.b.getView());
        C1181120gjT.LIZLLL("SearchListChildPlayManager", StringBuilderCache.release(sb));
        return this.b.getView();
    }

    @Override // X.InterfaceC873680Y9b
    public final void releaseMedia() {
        C1181120gjT.LIZLLL("SearchListChildPlayManager", "releaseMedia()");
        ((a0) this.f.getValue()).LIZ();
        C1181120gjT.LIZLLL("SearchListChildPlayManager", "pauseAll()");
        if (LIZJ()) {
            LIZIZ(AFLambdaS379S0000000_21.get$arr$(BuildConfig.VERSION_CODE));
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

    @Override // X.InterfaceC2290391EeA
    public final void LIZ(ILynxSearchList.ActiveArea activeArea) {
        Intrinsics.checkNotNullParameter(activeArea, "activeArea");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onActiveAreaChange(");
        sb.append(activeArea);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListChildPlayManager", StringBuilderCache.release(sb));
        C881510YbK c881510YbK = this.d;
        if (c881510YbK != null) {
            c881510YbK.LJJI(activeArea.getX(), activeArea.getY(), activeArea.getWidth(), activeArea.getHeight());
        }
    }

    public final void LIZIZ(Function1<? super C0YD0, ? extends Object> function1) {
        List<Integer> list;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doForChildren(");
        sb.append(function1);
        sb.append(')');
        C1181120gjT.LIZLLL("SearchListChildPlayManager", StringBuilderCache.release(sb));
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

    public SearchListChildPlayManager(SearchListData searchListData, XSearchList xSearchList, SearchListPlayManager searchListPlayManager, SearchListPlayManager parentPlayManager) {
        Intrinsics.checkNotNullParameter(searchListData, "searchListData");
        Intrinsics.checkNotNullParameter(xSearchList, "xSearchList");
        Intrinsics.checkNotNullParameter(parentPlayManager, "parentPlayManager");
        this.a = searchListData;
        this.b = xSearchList;
        this.c = parentPlayManager;
        this.e = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 249));
        this.f = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 250));
        this.g = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 251));
    }
}
