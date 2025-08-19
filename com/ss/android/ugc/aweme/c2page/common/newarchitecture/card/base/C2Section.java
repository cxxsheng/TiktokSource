package com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base;

import X.AbstractC2204171B8i;
import X.C0ME3;
import X.InterfaceC1688400tvf;
import android.content.Context;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleRegistry;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.o.focusplay.common.CardContextState;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* loaded from: classes42.dex */
public abstract class C2Section {
    public View a;
    public Aweme b;
    public volatile C2CardContext c;
    public C0ME3 d;
    public final SparseArray<View> e = new SparseArray<>();
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 167));
    public final Lazy g = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 168));
    public final Lazy h = LazyKt__LazyJVMKt.lazy(new ALambdaS877S0100000_46(this, 166));

    public abstract InterfaceC1688400tvf LJIIZILJ(Context context, ViewGroup viewGroup);

    public List<AbstractC2204171B8i> LJIILIIL() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public Map<KClass<? extends C2Section>, Integer> LJIILJJIL() {
        return MapsKt__MapsKt.emptyMap();
    }

    public List<C2Section> LJIILL() {
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public final C2CardContext LJIJ() {
        C2CardContext c2CardContext = this.c;
        if (c2CardContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_cardContext");
            return null;
        }
        return c2CardContext;
    }

    public List<AbstractC2204171B8i> LJIJI() {
        return (List) this.h.getValue();
    }

    public final List<C2Section> LJIJJ() {
        return (List) this.g.getValue();
    }

    public final C0ME3 LJIL() {
        C0ME3 c0me3 = this.d;
        if (c0me3 != null) {
            return c0me3;
        }
        Intrinsics.throwUninitializedPropertyAccessException("_pageContext");
        return null;
    }

    public final List<AbstractC2204171B8i> LJIIL() {
        List listCreateListBuilder = CollectionsKt__CollectionsJVMKt.createListBuilder();
        listCreateListBuilder.addAll(LJIJI());
        List<C2Section> listLJIJJ = LJIJJ();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = listLJIJJ.iterator();
        while (it.hasNext()) {
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, ((C2Section) it.next()).LJIIL());
        }
        listCreateListBuilder.addAll(arrayList);
        return CollectionsKt__CollectionsJVMKt.build(listCreateListBuilder);
    }

    public final void LJJI() {
        Iterator<T> it = LJIJJ().iterator();
        while (it.hasNext()) {
            ((C2Section) it.next()).LJJI();
        }
        Iterator<T> it2 = LJIJI().iterator();
        while (it2.hasNext()) {
            ((AbstractC2204171B8i) it2.next()).onCardClick();
        }
    }

    public final boolean LJJIIJ() {
        Iterator<T> it = LJIJJ().iterator();
        while (it.hasNext()) {
            if (((C2Section) it.next()).LJJIIJ()) {
                return true;
            }
        }
        Iterator<T> it2 = LJIJI().iterator();
        while (it2.hasNext()) {
            if (((AbstractC2204171B8i) it2.next()).onCardLongClick()) {
                return true;
            }
        }
        return false;
    }

    public void LJJIIZ() {
        Iterator<T> it = LJIJJ().iterator();
        while (it.hasNext()) {
            ((C2Section) it.next()).LJJIIZ();
        }
        Iterator<T> it2 = LJIJI().iterator();
        while (it2.hasNext()) {
            ((AbstractC2204171B8i) it2.next()).onViewAttached();
        }
    }

    public void LJJIIZI() {
        Iterator<T> it = LJIJJ().iterator();
        while (it.hasNext()) {
            ((C2Section) it.next()).LJJIIZI();
        }
        Iterator<T> it2 = LJIJI().iterator();
        while (it2.hasNext()) {
            ((AbstractC2204171B8i) it2.next()).onViewDetached();
        }
    }

    public void LJJIJ() {
        C2CardContext c2CardContextLJIJ = LJIJ();
        ((Map) c2CardContextLJIJ.a.a.getValue()).clear();
        ((LifecycleRegistry) c2CardContextLJIJ.e.getValue()).handleLifecycleEvent(Lifecycle.Event.ON_DESTROY);
        Iterator<T> it = LJIJJ().iterator();
        while (it.hasNext()) {
            ((C2Section) it.next()).LJJIJ();
        }
        Iterator<T> it2 = LJIJI().iterator();
        while (it2.hasNext()) {
            ((AbstractC2204171B8i) it2.next()).onViewRecycled();
        }
    }

    public final void LJJIFFI(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Iterator<T> it = LJIJJ().iterator();
        while (it.hasNext()) {
            ((C2Section) it.next()).LJJIFFI(contextState);
        }
        Iterator<T> it2 = LJIJI().iterator();
        while (it2.hasNext()) {
            ((AbstractC2204171B8i) it2.next()).onCardDisplay(contextState);
        }
    }

    public final void LJJII(CardContextState contextState) {
        Intrinsics.checkNotNullParameter(contextState, "contextState");
        Iterator<T> it = LJIJJ().iterator();
        while (it.hasNext()) {
            ((C2Section) it.next()).LJJII(contextState);
        }
        Iterator<T> it2 = LJIJI().iterator();
        while (it2.hasNext()) {
            ((AbstractC2204171B8i) it2.next()).onCardGone(contextState);
        }
    }

    public void LJJIIJZLJL(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Iterator<T> it = LJIJI().iterator();
        while (it.hasNext()) {
            ((AbstractC2204171B8i) it.next()).onCardViewCreated(itemView);
        }
        Iterator<T> it2 = LJIJJ().iterator();
        while (it2.hasNext()) {
            ((C2Section) it2.next()).LJJIIJZLJL(itemView);
        }
    }

    public void LJJ(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.b = aweme;
        LJIJ().l = aweme;
        ((LifecycleRegistry) LJIJ().e.getValue()).handleLifecycleEvent(Lifecycle.Event.ON_RESUME);
        for (AbstractC2204171B8i abstractC2204171B8i : LJIJI()) {
            abstractC2204171B8i.set_aweme$c2feed_page_common_release(aweme);
            abstractC2204171B8i.onBindData(aweme);
        }
        for (C2Section c2Section : LJIJJ()) {
            c2Section.b = aweme;
            c2Section.LJJ(aweme);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public android.view.View LJIILLIIL(android.view.LayoutInflater r11, int r12, android.view.ViewGroup r13, boolean r14) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.c2page.common.newarchitecture.card.base.C2Section.LJIILLIIL(android.view.LayoutInflater, int, android.view.ViewGroup, boolean):android.view.View");
    }
}
