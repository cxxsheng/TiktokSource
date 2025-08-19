package com.bytedance.android.window.shop.widget;

import X.AbstractC597440NOp;
import X.AbstractC598910NUg;
import X.C0NJ1;
import X.C0NJ2;
import X.C0NL0;
import X.C0NL1;
import X.C0NL4;
import X.C0NL5;
import X.C0NL6;
import X.C0NP0;
import X.C0NPE;
import X.C596430NKs;
import X.C596500NKz;
import X.C597090NNg;
import X.C597380NOj;
import X.C597390NOk;
import X.C597400NOl;
import X.C597450NOq;
import X.C597500NOv;
import X.C597520NOx;
import X.C597620NPh;
import X.C605410Ni4;
import X.C606080Nj9;
import X.InterfaceC612540NtZ;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.utils.DimensUtilKt;
import com.bytedance.android.ec.window.base.product.lynxcard.ECLynxCardEvent;
import com.bytedance.android.window.shop.eventcard.windowability.WindowAnchorAbility;
import com.bytedance.android.window.shop.holder.WindowGroupHolder;
import com.bytedance.android.window.shop.holder.WindowHotsaleLatestLiveInfoHolder;
import com.bytedance.android.window.shop.holder.WindowHotsaleLoadMoreHolder;
import com.bytedance.android.window.shop.holder.WindowHotsaleProductHolder;
import com.bytedance.android.window.shop.holder.WindowLynxHolder;
import com.bytedance.android.window.shop.holder.footer.FooterStatus;
import com.bytedance.android.window.shop.holder.footer.WindowFooterHolder;
import com.bytedance.android.window.shop.home.tab.common.WindowConstDef;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import com.bytedance.android.window.shop.widget.WindowTypeSeparatedAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class WindowTypeSeparatedAdapter extends AbstractC598910NUg<C0NL6<? extends C0NPE>> implements InterfaceC612540NtZ, LifecycleEventObserver {
    public static final C605410Ni4<WindowLayoutType> s = new C605410Ni4<>("discover_product_tab_layout", new WindowLayoutType[0]);

    /* renamed from: t, reason: collision with root package name */
    public static final C605410Ni4<Boolean> f7355t;
    public final Fragment b;
    public final List<Integer> c;
    public final Function1<Integer, Unit> d;
    public final Function0<Unit> e;
    public final boolean f;
    public final List<Runnable> g;
    public final C597400NOl h;
    public final C0NL5 i;
    public final C0NL5 j;
    public WindowLayoutType k;
    public final List<C0NPE> l;

    /* renamed from: m, reason: collision with root package name */
    public final LinkedHashMap<Integer, C0NPE> f7356m;
    public WindowFooterHolder n;
    public final C606080Nj9 o;
    public RecyclerView p;
    public FooterStatus q;
    public final Map<ECLynxCardEvent, AbstractC597440NOp> r;

    @Override // X.InterfaceC612540NtZ
    public final void clear() {
        ((ArrayList) this.l).clear();
    }

    @Override // X.AbstractC598910NUg
    public final int getBasicItemCount() {
        return ((ArrayList) this.l).size();
    }

    static {
        new C605410Ni4("show_coupon_skeleton", new Boolean[0]);
        f7355t = new C605410Ni4<>("show_sort_skeleton", new Boolean[0]);
    }

    public final void LLLLL() {
        int iIndexOf;
        Iterator it = ((ArrayList) this.l).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (((C0NPE) next).a == 2508) {
                if (next == null || -1 == (iIndexOf = ((ArrayList) this.l).indexOf(next))) {
                    return;
                }
                ((ArrayList) this.l).remove(iIndexOf);
                notifyItemRemoved(iIndexOf);
                return;
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x002f, code lost:
    
        if (r2.hasNext() == false) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0037, code lost:
    
        if ((r2.next() instanceof X.C606970Nka) == false) goto L24;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0039, code lost:
    
        r3 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x003a, code lost:
    
        r6 = r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0061, code lost:
    
        r1 = r1 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0022, code lost:
    
        r2 = ((java.util.ArrayList) r7.l).iterator();
        r1 = 0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLLLLL() {
        /*
            r7 = this;
            java.util.List<X.0NPE> r0 = r7.l
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r5 = r0.size()
            java.util.List<X.0NPE> r0 = r7.l
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r1 = r0.iterator()
            r6 = 0
        L11:
            boolean r0 = r1.hasNext()
            r3 = -1
            if (r0 == 0) goto L22
            java.lang.Object r0 = r1.next()
            boolean r0 = r0 instanceof X.C606840NkN
            if (r0 == 0) goto L64
            if (r3 != r6) goto L3b
        L22:
            java.util.List<X.0NPE> r0 = r7.l
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r2 = r0.iterator()
            r1 = 0
        L2b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L3a
            java.lang.Object r0 = r2.next()
            boolean r0 = r0 instanceof X.C606970Nka
            if (r0 == 0) goto L61
            r3 = r1
        L3a:
            r6 = r3
        L3b:
            java.util.List<X.0NPE> r0 = r7.l
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r3 = r0.iterator()
            r2 = 0
        L49:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L67
            java.lang.Object r1 = r3.next()
            int r0 = r2 + 1
            if (r2 >= 0) goto L5a
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L5a:
            if (r2 > r6) goto L5f
            r4.add(r1)
        L5f:
            r2 = r0
            goto L49
        L61:
            int r1 = r1 + 1
            goto L2b
        L64:
            int r6 = r6 + 1
            goto L11
        L67:
            java.util.List<X.0NPE> r0 = r7.l
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.clear()
            java.util.List<X.0NPE> r0 = r7.l
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            r0.addAll(r4)
            java.util.List<X.0NPE> r0 = r7.l
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = r0.size()
            java.util.List<X.0NPE> r0 = r7.l
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r0 = r0.size()
            int r5 = r5 - r0
            r7.notifyItemRangeRemoved(r1, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.window.shop.widget.WindowTypeSeparatedAdapter.LLLLLLL():void");
    }

    @Override // X.AbstractC598910NUg
    public final boolean LLLLIL(RecyclerView.ViewHolder viewHolder) {
        C0NL6 holder = (C0NL6) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        return holder.o2();
    }

    public final void LLLLLJLJLL(FooterStatus footerStatus) {
        Intrinsics.checkNotNullParameter(footerStatus, "footerStatus");
        this.q = footerStatus;
        WindowFooterHolder windowFooterHolder = this.n;
        if (windowFooterHolder != null) {
            windowFooterHolder.q2(footerStatus);
        }
    }

    @Override // X.InterfaceC612540NtZ
    public final void add(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ((ArrayList) this.l).add(data);
    }

    @Override // X.InterfaceC612540NtZ
    public final Object getItem(int i) {
        return ((ArrayList) this.l).get(i);
    }

    @Override // X.AbstractC598910NUg, androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        super.onAttachedToRecyclerView(recyclerView);
        this.p = recyclerView;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        this.p = null;
        super.onDetachedFromRecyclerView(recyclerView);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onViewRecycled(RecyclerView.ViewHolder viewHolder) {
        C0NL6 holder = (C0NL6) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.onViewRecycled(holder);
        holder.p2();
    }

    @Override // X.InterfaceC612540NtZ
    public final void remove(Object data) {
        Intrinsics.checkNotNullParameter(data, "data");
        TypeIntrinsics.asMutableCollection(this.l).remove(data);
    }

    public final synchronized void LLLLLJIL(List<? extends C0NPE> list) {
        Intrinsics.checkNotNullParameter(list, "list");
        LLLLLILLIL(((ArrayList) this.l).size(), list);
    }

    public final void LLLLLLJ(WindowLayoutType windowLayoutType) {
        if (windowLayoutType != null && windowLayoutType != this.k) {
            this.k = windowLayoutType;
            C606080Nj9 c606080Nj9 = this.o;
            C605410Ni4<WindowLayoutType> c605410Ni4 = WindowConstDef.LIZ;
            c606080Nj9.LIZIZ(WindowConstDef.LIZ, windowLayoutType);
            c606080Nj9.LIZIZ(s, this.k);
        }
    }

    @Override // X.AbstractC598910NUg
    public final RecyclerView.ViewHolder onCreateFooterViewHolder(ViewGroup parent) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        Context context = parent.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        WindowFooterHolder windowFooterHolder = new WindowFooterHolder(context);
        this.n = windowFooterHolder;
        return windowFooterHolder;
    }

    public final void LLLLLL(C597620NPh vo) {
        Intrinsics.checkNotNullParameter(vo, "vo");
        Iterator it = ((ArrayList) this.l).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((C0NPE) next).a == 2508) {
                if (next != null) {
                    return;
                }
            }
        }
        ((ArrayList) this.l).add(vo);
        notifyItemChanged(((ArrayList) this.l).size() - 1);
    }

    @Override // X.AbstractC598910NUg
    public final void onBindFooterViewHolder(RecyclerView.ViewHolder viewHolder) {
        WindowFooterHolder windowFooterHolder;
        C0NL6 holder = (C0NL6) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C597450NOq vo = C597450NOq.j;
        holder.getClass();
        Intrinsics.checkNotNullParameter(vo, "vo");
        holder.l2(vo);
        FooterStatus footerStatus = this.q;
        if (footerStatus != null && (holder instanceof WindowFooterHolder) && (windowFooterHolder = (WindowFooterHolder) holder) != null) {
            windowFooterHolder.q2(footerStatus);
        }
    }

    @Override // X.AbstractC598910NUg
    public final int getBasicItemViewType(int i) {
        boolean zBooleanValue;
        int iLIZ;
        C0NPE c0npe = (C0NPE) ((ArrayList) this.l).get(i);
        if (this.k == WindowLayoutType.DOUBLECOLUMN) {
            Intrinsics.checkNotNullParameter(c0npe, "<this>");
            c0npe.g.LIZLLL(C597380NOj.LIZLLL, Boolean.FALSE);
        } else {
            Intrinsics.checkNotNullParameter(c0npe, "<this>");
            c0npe.g.LIZLLL(C597380NOj.LIZLLL, Boolean.TRUE);
        }
        IntRange intRange = C0NJ1.LIZ;
        String str = c0npe.d;
        if (str != null) {
            C0NJ2 c0nj2 = C0NJ1.LIZIZ;
            int i2 = c0npe.a;
            c0nj2.getClass();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(i2);
            String strRelease = StringBuilderCache.release(sb);
            Integer num = c0nj2.LIZ.get(strRelease);
            if (num != null) {
                iLIZ = num.intValue();
            } else {
                iLIZ = c0nj2.LJ.getAndIncrement();
                c0nj2.LIZ.put(strRelease, Integer.valueOf(iLIZ));
                c0nj2.LIZLLL.put(Integer.valueOf(iLIZ), Integer.valueOf(i2));
            }
        } else {
            C0NJ2 c0nj22 = C0NJ1.LIZIZ;
            int i3 = c0npe.a;
            Boolean bool = (Boolean) c0npe.g.LIZ(C597380NOj.LIZLLL);
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            iLIZ = c0nj22.LIZ(i3, zBooleanValue);
        }
        Boolean bool2 = (Boolean) c0npe.g.LIZ(C597380NOj.LIZLLL);
        if (bool2 != null && bool2.booleanValue()) {
            return 1073741824 | iLIZ;
        }
        return (-1073741825) & iLIZ;
    }

    public final void LLLLLIL(final WindowAnchorAbility anchorAbility) {
        int i;
        Intrinsics.checkNotNullParameter(anchorAbility, "anchorAbility");
        if (this.b.getLifecycle().getCurrentState().compareTo(Lifecycle.State.RESUMED) < 0) {
            ((ArrayList) this.g).add(new Runnable() { // from class: X.0NOn
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LLLLLIL(anchorAbility);
                }
            });
            return;
        }
        if (!StringsKt__StringsKt.isBlank(anchorAbility.LIZ)) {
            Iterator it = ((ArrayList) this.l).iterator();
            i = 0;
            while (it.hasNext()) {
                C0NPE c0npe = (C0NPE) it.next();
                Intrinsics.checkNotNullParameter(c0npe, "<this>");
                Object objLIZ = c0npe.d;
                if (objLIZ == null) {
                    objLIZ = c0npe.g.LIZ(C597380NOj.LIZJ);
                }
                if (!Intrinsics.areEqual(objLIZ, anchorAbility.LIZ)) {
                    i++;
                }
            }
            return;
        }
        i = anchorAbility.LIZIZ;
        if (i >= 0 && i < ((ArrayList) this.l).size()) {
            int i2 = C597520NOx.LIZ[anchorAbility.LIZJ.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            if (anchorAbility.LIZLLL.isEmpty()) {
                                return;
                            }
                            List<? extends C0NPE> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) anchorAbility.LIZLLL);
                            C0NL0 c0nl0 = new C0NL0(mutableList.remove(0), (C0NPE) ((ArrayList) this.l).get(i));
                            C0NPE c0npe2 = (C0NPE) ((ArrayList) this.l).get(i);
                            if (true ^ mutableList.isEmpty()) {
                                LLLLLILLIL(i, mutableList);
                            }
                            LLLLJI(c0npe2, CollectionsKt__CollectionsJVMKt.listOf(c0nl0));
                        } else {
                            throw new NoWhenBranchMatchedException();
                        }
                    } else {
                        if (anchorAbility.LIZLLL.isEmpty()) {
                            return;
                        }
                        List<? extends C0NPE> mutableList2 = CollectionsKt___CollectionsKt.toMutableList((Collection) anchorAbility.LIZLLL);
                        mutableList2.add(0, new C0NL0((C0NPE) ((ArrayList) this.l).get(i), mutableList2.remove(0)));
                        LLLLJI((C0NPE) ((ArrayList) this.l).get(i), mutableList2);
                    }
                } else {
                    LLLLLILLIL(i + 1, anchorAbility.LIZLLL);
                }
            } else {
                LLLLLILLIL(i, anchorAbility.LIZLLL);
            }
            RecyclerView recyclerView = this.p;
            if (recyclerView != null) {
                TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0NOo
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        RecyclerView recyclerView2 = this.a.p;
                        if (recyclerView2 != null) {
                            recyclerView2.invalidateItemDecorations();
                        }
                    }
                });
            }
        }
    }

    public final void LLLLJI(C0NPE targetVO, List<? extends C0NPE> list) {
        int iIndexOf;
        Intrinsics.checkNotNullParameter(targetVO, "targetVO");
        Intrinsics.checkNotNullParameter(list, "list");
        if (list.isEmpty() || (iIndexOf = ((ArrayList) this.l).indexOf(targetVO)) < 0) {
            return;
        }
        ((ArrayList) this.l).set(iIndexOf, list.get(0));
        if (list.size() > 1) {
            LLLLLILLIL(iIndexOf + 1, CollectionsKt___CollectionsKt.drop(list, 1));
        }
        notifyItemChanged(iIndexOf);
    }

    @Override // X.AbstractC598910NUg
    public final void onBindBasicViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C0NL6<? extends C0NPE> holder = (C0NL6) viewHolder;
        Intrinsics.checkNotNullParameter(holder, "holder");
        C0NPE vo = (C0NPE) ((ArrayList) this.l).get(i);
        this.j.LIZ(holder, vo, i);
        Intrinsics.checkNotNullParameter(vo, "vo");
        holder.l2(vo);
        this.i.LIZ(holder, vo, i);
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (source.getLifecycle().getCurrentState().compareTo(Lifecycle.State.RESUMED) >= 0) {
            Iterator<Runnable> it = this.g.iterator();
            while (it.hasNext()) {
                it.next().run();
            }
            ((ArrayList) this.g).clear();
        }
    }

    public final void LLLLLILLIL(int i, List<? extends C0NPE> list) {
        if (i < 0) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        for (Object obj : list) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C0NPE c0npe = (C0NPE) obj;
            if (this.c.contains(Integer.valueOf(c0npe.a & (-1073741825)))) {
                this.f7356m.put(Integer.valueOf(i2 + i), c0npe);
            } else {
                arrayList.add(c0npe);
            }
            i2 = i3;
        }
        ((ArrayList) this.l).addAll(i, arrayList);
        if (i == 0) {
            notifyItemRangeChanged(i, ((ArrayList) this.l).size());
        } else {
            notifyItemRangeInserted(i, arrayList.size());
        }
    }

    @Override // X.AbstractC598910NUg
    public final RecyclerView.ViewHolder onCreateBasicViewHolder(ViewGroup parent, int i) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        int iIntValue = i & (-1073741825) & (-1073741825);
        Integer num = C0NJ1.LIZIZ.LIZLLL.get(Integer.valueOf(iIntValue));
        if (num != null) {
            iIntValue = num.intValue();
        }
        int i2 = iIntValue & (-1073741825);
        IntRange intRange = C0NL1.LIZLLL;
        int first = intRange.getFirst();
        int last = intRange.getLast();
        int i3 = (-1073741825) & i2;
        if (first <= i3 && i3 <= last) {
            return C596500NKz.LIZ(this.b, i2, this.o, new WindowTypeSeparatedAdapter$onCreateBasicViewHolder$holder$1(this));
        }
        if (C597090NNg.LIZ(i2)) {
            Fragment fragment = this.b;
            boolean z = this.f;
            WindowTypeSeparatedAdapter$onCreateBasicViewHolder$holder$2 windowTypeSeparatedAdapter$onCreateBasicViewHolder$holder$2 = new WindowTypeSeparatedAdapter$onCreateBasicViewHolder$holder$2(this);
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            return new WindowLynxHolder(fragment, windowTypeSeparatedAdapter$onCreateBasicViewHolder$holder$2, z);
        }
        final C0NL6<? extends C0NPE> c0nl6LIZ = C596430NKs.LIZ.LIZ(i2, this.b, this.o);
        if (!(c0nl6LIZ instanceof WindowHotsaleLoadMoreHolder)) {
            return c0nl6LIZ;
        }
        ((WindowHotsaleLoadMoreHolder) c0nl6LIZ).w = new C0NP0() { // from class: X.0NOy
            @Override // X.C0NP0
            public final void LIZIZ(int i4, List<? extends C607030Nkg> list) {
                Intrinsics.checkNotNullParameter(list, "list");
                this.LIZ.LLLLLILLIL(i4, list);
            }

            @Override // X.C0NP0
            public final void LIZ(final int i4, C0NP3 loadMoreVO, List<? extends C607030Nkg> list) {
                Intrinsics.checkNotNullParameter(loadMoreVO, "loadMoreVO");
                Intrinsics.checkNotNullParameter(list, "list");
                final List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) list);
                Integer numValueOf = Integer.valueOf(((ArrayList) this.LIZ.l).indexOf(loadMoreVO));
                if (numValueOf.intValue() >= 0) {
                    WindowTypeSeparatedAdapter windowTypeSeparatedAdapter = this.LIZ;
                    int iIntValue2 = numValueOf.intValue();
                    ((ArrayList) windowTypeSeparatedAdapter.l).set(iIntValue2, mutableList.remove(0));
                    windowTypeSeparatedAdapter.notifyItemChanged(iIntValue2);
                }
                if (mutableList.isEmpty()) {
                    return;
                }
                View view = c0nl6LIZ.itemView;
                final WindowTypeSeparatedAdapter windowTypeSeparatedAdapter2 = this.LIZ;
                TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0NOz
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        windowTypeSeparatedAdapter2.LLLLLILLIL(i4 + 1, mutableList);
                    }
                });
            }
        };
        return c0nl6LIZ;
    }

    public /* synthetic */ WindowTypeSeparatedAdapter(Fragment fragment, List list, Function1 function1, Function0 function0) {
        this(fragment, list, function1, function0, false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public WindowTypeSeparatedAdapter(Fragment fragment, List<Integer> dataBufferItemTypes, Function1<? super Integer, Unit> bindCallback, Function0<Unit> playTriggerCallback, boolean z) {
        AbstractC597440NOp abstractC597440NOp;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(dataBufferItemTypes, "dataBufferItemTypes");
        Intrinsics.checkNotNullParameter(bindCallback, "bindCallback");
        Intrinsics.checkNotNullParameter(playTriggerCallback, "playTriggerCallback");
        this.b = fragment;
        this.c = dataBufferItemTypes;
        this.d = bindCallback;
        this.e = playTriggerCallback;
        this.f = z;
        fragment.getLifecycle().addObserver(this);
        this.g = new ArrayList();
        C597400NOl c597400NOl = new C597400NOl();
        this.h = c597400NOl;
        C0NL5 c0nl5 = new C0NL5();
        CollectionsKt__MutableCollectionsKt.addAll(c0nl5.LIZ, new C0NL4[]{new C0NL4() { // from class: X.0NLy
            @Override // X.C0NL4
            public final void LIZ(C0NL6<? extends C0NPE> holder, C0NPE vo, int i) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(vo, "vo");
                holder.getClass();
                if (!(holder instanceof C597610NPg)) {
                    this.LIZ.d.invoke(Integer.valueOf(i));
                }
            }
        }, new C0NL4() { // from class: X.0NOe
            @Override // X.C0NL4
            public final void LIZ(C0NL6<? extends C0NPE> holder, C0NPE vo, int i) {
                StaggeredGridLayoutManager.LayoutParams layoutParams;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(vo, "vo");
                if (holder instanceof WindowLynxHolder) {
                    ViewGroup.LayoutParams layoutParams2 = holder.itemView.getLayoutParams();
                    if (!(layoutParams2 instanceof StaggeredGridLayoutManager.LayoutParams) || (layoutParams = (StaggeredGridLayoutManager.LayoutParams) layoutParams2) == null) {
                        layoutParams = new StaggeredGridLayoutManager.LayoutParams(-1, -2);
                    }
                    layoutParams.setFullSpan(holder.o2());
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(holder.itemView, layoutParams);
                }
            }
        }, new C597500NOv(new ALambdaS845S0100000_14(this, 845), playTriggerCallback), c597400NOl.LIZLLL});
        this.i = c0nl5;
        C0NL5 c0nl52 = new C0NL5();
        final ALambdaS845S0100000_14 aLambdaS845S0100000_14 = new ALambdaS845S0100000_14(this, 846);
        final WindowTypeSeparatedAdapter$preparePreProcessors$2 windowTypeSeparatedAdapter$preparePreProcessors$2 = new WindowTypeSeparatedAdapter$preparePreProcessors$2(this);
        CollectionsKt__MutableCollectionsKt.addAll(c0nl52.LIZ, new C0NL4[]{c597400NOl.LIZJ, new C0NL4(aLambdaS845S0100000_14, windowTypeSeparatedAdapter$preparePreProcessors$2) { // from class: X.0NL3
            public final Function0<WindowLayoutType> LIZ;
            public final Function1<Integer, Integer> LIZIZ;

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(aLambdaS845S0100000_14, "layoutTypeFetcher");
                Intrinsics.checkNotNullParameter(windowTypeSeparatedAdapter$preparePreProcessors$2, "positionMapper");
                this.LIZ = aLambdaS845S0100000_14;
                this.LIZIZ = windowTypeSeparatedAdapter$preparePreProcessors$2;
            }

            @Override // X.C0NL4
            public final void LIZ(C0NL6<? extends C0NPE> holder, C0NPE vo, int i) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(vo, "vo");
                if (holder instanceof WindowLynxHolder) {
                    WindowLynxHolder windowLynxHolder = (WindowLynxHolder) holder;
                    WindowLayoutType windowLayoutTypeInvoke = this.LIZ.invoke();
                    windowLynxHolder.getClass();
                    Intrinsics.checkNotNullParameter(windowLayoutTypeInvoke, "<set-?>");
                    windowLynxHolder.A = windowLayoutTypeInvoke;
                } else if (holder instanceof WindowGroupHolder) {
                    ((WindowGroupHolder) holder).q2(this.LIZ.invoke());
                }
                C0NL2.LIZIZ(vo, this.LIZIZ.invoke(Integer.valueOf(i)).intValue());
            }
        }, new C0NL4() { // from class: X.0NlS
            @Override // X.C0NL4
            public final void LIZ(C0NL6<? extends C0NPE> holder, C0NPE vo, int i) {
                C607030Nkg c607030Nkg;
                Object obj;
                Object obj2;
                Intrinsics.checkNotNullParameter(holder, "holder");
                Intrinsics.checkNotNullParameter(vo, "vo");
                if (vo instanceof C608730NnQ) {
                    ((C608730NnQ) vo).o = Integer.valueOf(i + 1);
                }
                int i2 = 8;
                if (holder instanceof WindowHotsaleProductHolder) {
                    boolean z2 = vo instanceof C607030Nkg;
                    if (z2) {
                        C607030Nkg c607030Nkg2 = (C607030Nkg) vo;
                        if (c607030Nkg2 != null) {
                            boolean z3 = c607030Nkg2.k;
                            if (z3) {
                                if (c607030Nkg2.f1882m) {
                                    obj = new AbstractC618120O6d() { // from class: X.0O6g
                                        @Override // X.AbstractC618120O6d
                                        public final void LIZ(Canvas c, Rect area, Paint paint, AbstractC608380Nmr areaCutter) {
                                            Intrinsics.checkNotNullParameter(c, "c");
                                            Intrinsics.checkNotNullParameter(area, "area");
                                            Intrinsics.checkNotNullParameter(paint, "paint");
                                            Intrinsics.checkNotNullParameter(areaCutter, "areaCutter");
                                            int color = paint.getColor();
                                            Rect rectLIZ = areaCutter.LIZ(area);
                                            paint.setColor(-1);
                                            Path path = new Path();
                                            AbstractC618120O6d.LIZIZ(c, rectLIZ, paint, 15, DimensUtilKt.getDpFloat(10), path);
                                            c.drawPath(path, paint);
                                            paint.setColor(color);
                                        }
                                    };
                                } else {
                                    obj = new AbstractC618120O6d() { // from class: X.0O6j
                                        @Override // X.AbstractC618120O6d
                                        public final void LIZ(Canvas c, Rect area, Paint paint, AbstractC608380Nmr areaCutter) {
                                            Intrinsics.checkNotNullParameter(c, "c");
                                            Intrinsics.checkNotNullParameter(area, "area");
                                            Intrinsics.checkNotNullParameter(paint, "paint");
                                            Intrinsics.checkNotNullParameter(areaCutter, "areaCutter");
                                            int color = paint.getColor();
                                            paint.setColor(-1);
                                            c.drawRect(areaCutter.LIZ(area), paint);
                                            paint.setColor(color);
                                        }
                                    };
                                }
                            } else if (c607030Nkg2.f1882m) {
                                obj = new AbstractC618120O6d() { // from class: X.0O6h
                                    @Override // X.AbstractC618120O6d
                                    public final void LIZ(Canvas c, Rect area, Paint paint, AbstractC608380Nmr areaCutter) {
                                        Intrinsics.checkNotNullParameter(c, "c");
                                        Intrinsics.checkNotNullParameter(area, "area");
                                        Intrinsics.checkNotNullParameter(paint, "paint");
                                        Intrinsics.checkNotNullParameter(areaCutter, "areaCutter");
                                        int color = paint.getColor();
                                        Rect rectLIZ = areaCutter.LIZ(area);
                                        paint.setColor(-1);
                                        Path path = new Path();
                                        AbstractC618120O6d.LIZIZ(c, rectLIZ, paint, 12, DimensUtilKt.getDpFloat(10), path);
                                        c.drawPath(path, paint);
                                        paint.setColor(color);
                                    }
                                };
                            } else if (c607030Nkg2.l) {
                                obj = new AbstractC618120O6d() { // from class: X.0O6e
                                    @Override // X.AbstractC618120O6d
                                    public final void LIZ(Canvas c, Rect area, Paint paint, AbstractC608380Nmr areaCutter) {
                                        Intrinsics.checkNotNullParameter(c, "c");
                                        Intrinsics.checkNotNullParameter(area, "area");
                                        Intrinsics.checkNotNullParameter(paint, "paint");
                                        Intrinsics.checkNotNullParameter(areaCutter, "areaCutter");
                                        int color = paint.getColor();
                                        Rect rectLIZ = areaCutter.LIZ(area);
                                        paint.setColor(-1);
                                        Path path = new Path();
                                        AbstractC618120O6d.LIZIZ(c, rectLIZ, paint, 3, DimensUtilKt.getDpFloat(10), path);
                                        c.drawPath(path, paint);
                                        paint.setColor(color);
                                    }
                                };
                            } else {
                                obj = new AbstractC618120O6d() { // from class: X.0O6j
                                    @Override // X.AbstractC618120O6d
                                    public final void LIZ(Canvas c, Rect area, Paint paint, AbstractC608380Nmr areaCutter) {
                                        Intrinsics.checkNotNullParameter(c, "c");
                                        Intrinsics.checkNotNullParameter(area, "area");
                                        Intrinsics.checkNotNullParameter(paint, "paint");
                                        Intrinsics.checkNotNullParameter(areaCutter, "areaCutter");
                                        int color = paint.getColor();
                                        paint.setColor(-1);
                                        c.drawRect(areaCutter.LIZ(area), paint);
                                        paint.setColor(color);
                                    }
                                };
                            }
                            if (!c607030Nkg2.l || !c607030Nkg2.f1882m || z3) {
                                obj2 = new AbstractC608380Nmr() { // from class: X.0Nms
                                    @Override // X.AbstractC608380Nmr
                                    public final Rect LIZ(Rect area) {
                                        Intrinsics.checkNotNullParameter(area, "area");
                                        return new Rect(area);
                                    }
                                };
                            } else {
                                obj2 = new AbstractC608380Nmr() { // from class: X.0Nmq
                                    @Override // X.AbstractC608380Nmr
                                    public final Rect LIZ(Rect area) {
                                        Intrinsics.checkNotNullParameter(area, "area");
                                        int iHeight = area.top + (area.height() / 2);
                                        return new Rect(area.left, iHeight, area.right, iHeight);
                                    }
                                };
                            }
                            holder.itemView.setTag(R.id.g57, obj);
                            holder.itemView.setTag(R.id.g58, obj2);
                        }
                        if (z2 && (c607030Nkg = (C607030Nkg) vo) != null) {
                            if (c607030Nkg.l) {
                                View view = holder.itemView;
                                view.setPadding(view.getPaddingLeft(), 0, view.getPaddingRight(), C357840Dtj.LIZIZ(2));
                                return;
                            } else if (c607030Nkg.f1882m) {
                                View view2 = holder.itemView;
                                view2.setPadding(view2.getPaddingLeft(), C357840Dtj.LIZIZ(2), view2.getPaddingRight(), C357840Dtj.LIZIZ(8));
                                return;
                            } else {
                                View view3 = holder.itemView;
                                view3.setPadding(view3.getPaddingLeft(), C357840Dtj.LIZIZ(2), view3.getPaddingRight(), C357840Dtj.LIZIZ(2));
                                return;
                            }
                        }
                        return;
                    }
                    return;
                }
                if (holder instanceof WindowHotsaleLoadMoreHolder) {
                    holder.itemView.setTag(R.id.g57, new AbstractC618120O6d() { // from class: X.0O6f
                        @Override // X.AbstractC618120O6d
                        public final void LIZ(Canvas c, Rect area, Paint paint, AbstractC608380Nmr areaCutter) {
                            Intrinsics.checkNotNullParameter(c, "c");
                            Intrinsics.checkNotNullParameter(area, "area");
                            Intrinsics.checkNotNullParameter(paint, "paint");
                            Intrinsics.checkNotNullParameter(areaCutter, "areaCutter");
                            Rect rectLIZ = areaCutter.LIZ(area);
                            int color = paint.getColor();
                            paint.setColor(-1);
                            Path path = new Path();
                            AbstractC618120O6d.LIZIZ(c, rectLIZ, paint, 12, DimensUtilKt.getDpFloat(10), path);
                            c.drawPath(path, paint);
                            paint.setColor(color);
                        }
                    });
                    holder.itemView.setTag(R.id.g58, new AbstractC608380Nmr() { // from class: X.0Nms
                        @Override // X.AbstractC608380Nmr
                        public final Rect LIZ(Rect area) {
                            Intrinsics.checkNotNullParameter(area, "area");
                            return new Rect(area);
                        }
                    });
                } else {
                    if (!(holder instanceof WindowHotsaleLatestLiveInfoHolder)) {
                        return;
                    }
                    holder.itemView.setTag(R.id.g57, new AbstractC618120O6d() { // from class: X.0O6i
                        @Override // X.AbstractC618120O6d
                        public final void LIZ(Canvas c, Rect area, Paint paint, AbstractC608380Nmr areaCutter) {
                            Intrinsics.checkNotNullParameter(c, "c");
                            Intrinsics.checkNotNullParameter(area, "area");
                            Intrinsics.checkNotNullParameter(paint, "paint");
                            Intrinsics.checkNotNullParameter(areaCutter, "areaCutter");
                            int color = paint.getColor();
                            paint.setColor(-1);
                            Path path = new Path();
                            AbstractC618120O6d.LIZIZ(c, areaCutter.LIZ(area), paint, 3, DimensUtilKt.getDpFloat(10), path);
                            c.drawPath(path, paint);
                            paint.setColor(color);
                        }
                    });
                    if (holder.getLayoutPosition() != 0) {
                        i2 = 4;
                    }
                    View view4 = holder.itemView;
                    final int iLIZIZ = C357840Dtj.LIZIZ(Integer.valueOf(i2));
                    view4.setTag(R.id.g58, new AbstractC608380Nmr(iLIZIZ) { // from class: X.0Nmp
                        public final int LIZIZ;
                        public final int LIZ = 0;
                        public final int LIZJ = 0;
                        public final int LIZLLL = 0;

                        {
                            this.LIZIZ = iLIZIZ;
                        }

                        @Override // X.AbstractC608380Nmr
                        public final Rect LIZ(Rect area) {
                            Intrinsics.checkNotNullParameter(area, "area");
                            return new Rect(area.left + this.LIZ, area.top + this.LIZIZ, area.right - this.LIZJ, area.bottom - this.LIZLLL);
                        }
                    });
                }
            }
        }});
        this.j = c0nl52;
        this.k = WindowLayoutType.DOUBLECOLUMN;
        this.l = new ArrayList();
        this.f7356m = new LinkedHashMap<>();
        C606080Nj9 c606080Nj9 = new C606080Nj9();
        c606080Nj9.LIZIZ(WindowConstDef.LIZ, this.k);
        c606080Nj9.LIZIZ(s, this.k);
        this.o = c606080Nj9;
        FallbackStrategy strategy = FallbackStrategy.REPLACE;
        final WindowTypeSeparatedAdapter$removeExecutor$1 windowTypeSeparatedAdapter$removeExecutor$1 = new WindowTypeSeparatedAdapter$removeExecutor$1(this);
        final AFLambdaS311S0000000_14 aFLambdaS311S0000000_14 = AFLambdaS311S0000000_14.get$arr$(502);
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        int i = C597390NOk.LIZ[strategy.ordinal()];
        if (i != 1) {
            if (i == 2) {
                Intrinsics.checkNotNull(windowTypeSeparatedAdapter$removeExecutor$1);
                abstractC597440NOp = new AbstractC597440NOp(windowTypeSeparatedAdapter$removeExecutor$1) { // from class: X.0NOh
                    public final Function1<Integer, Unit> LIZ;

                    /* JADX WARN: Multi-variable type inference failed */
                    {
                        Intrinsics.checkNotNullParameter(windowTypeSeparatedAdapter$removeExecutor$1, "removeNotifier");
                        this.LIZ = windowTypeSeparatedAdapter$removeExecutor$1;
                    }

                    @Override // X.AbstractC597440NOp
                    public final void LIZ(C0NPE vo, List list, WindowTypeSeparatedAdapter adapter) {
                        Intrinsics.checkNotNullParameter(vo, "vo");
                        Intrinsics.checkNotNullParameter(list, "list");
                        Intrinsics.checkNotNullParameter(adapter, "adapter");
                        ArrayList arrayList = (ArrayList) list;
                        Integer numValueOf = Integer.valueOf(arrayList.indexOf(vo));
                        if (numValueOf.intValue() >= 0) {
                            int iIntValue = numValueOf.intValue();
                            arrayList.remove(iIntValue);
                            adapter.notifyItemRemoved(iIntValue);
                            this.LIZ.invoke(Integer.valueOf(iIntValue));
                        }
                    }
                };
            } else {
                throw new NoWhenBranchMatchedException();
            }
        } else {
            Intrinsics.checkNotNull(aFLambdaS311S0000000_14);
            abstractC597440NOp = new AbstractC597440NOp(aFLambdaS311S0000000_14) { // from class: X.0NOi
                public final Function0<C0NPE> LIZ;

                /* JADX WARN: Multi-variable type inference failed */
                {
                    Intrinsics.checkNotNullParameter(aFLambdaS311S0000000_14, "voGenerator");
                    this.LIZ = aFLambdaS311S0000000_14;
                }

                @Override // X.AbstractC597440NOp
                public final void LIZ(C0NPE vo, List list, WindowTypeSeparatedAdapter adapter) {
                    Intrinsics.checkNotNullParameter(vo, "vo");
                    Intrinsics.checkNotNullParameter(list, "list");
                    Intrinsics.checkNotNullParameter(adapter, "adapter");
                    ArrayList arrayList = (ArrayList) list;
                    Integer numValueOf = Integer.valueOf(arrayList.indexOf(vo));
                    if (numValueOf.intValue() >= 0) {
                        int iIntValue = numValueOf.intValue();
                        arrayList.set(iIntValue, this.LIZ.invoke());
                        adapter.notifyItemChanged(iIntValue);
                    }
                }
            };
        }
        this.r = MapsKt__MapsKt.mapOf(TuplesKt.to(ECLynxCardEvent.FAILED, abstractC597440NOp), TuplesKt.to(ECLynxCardEvent.TIMEOUT, abstractC597440NOp));
    }
}
