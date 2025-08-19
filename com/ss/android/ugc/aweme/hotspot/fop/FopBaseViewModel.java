package com.ss.android.ugc.aweme.hotspot.fop;

import X.AbstractC1320090kLc;
import X.AbstractC1320130kLg;
import X.AbstractC1320230kLq;
import X.C0QWN;
import X.C1320020kLV;
import X.C1320100kLd;
import X.C1320140kLh;
import android.text.TextUtils;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotInnerBlackScreenAb;
import com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSearchNode;
import com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotHiddenVideoNode;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS1013S0100000_28;
import kotlin.jvm.internal.ALambdaS912S0100000_28;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes22.dex */
public abstract class FopBaseViewModel extends ViewModel {
    public boolean g;
    public Disposable h;
    public AbstractC1320090kLc i;
    public AbstractC1320090kLc n;
    public List<? extends AbstractC1320090kLc> a = CollectionsKt__CollectionsKt.emptyList();
    public boolean b = true;
    public final HashMap<String, AbstractC1320090kLc> c = new HashMap<>();
    public final MutableLiveData<AbstractC1320090kLc> d = new MutableLiveData<>();
    public final MutableLiveData<AbstractC1320130kLg> e = new MutableLiveData<>();
    public final MutableLiveData<Boolean> f = new MutableLiveData<>();
    public final HashSet<AbstractC1320090kLc> j = new HashSet<>();
    public final HashSet<AbstractC1320090kLc> k = new HashSet<>();
    public final HashSet<String> l = new HashSet<>();

    /* renamed from: m, reason: collision with root package name */
    public final Function1<? super Aweme, String> f10416m = new ALambdaS912S0100000_28(this, BalanceExecutionNormalLow.ID);
    public final Function4<? super AbstractC1320090kLc, ? super List<? extends Aweme>, ? super Integer, Object, Unit> o = new Function4<AbstractC1320090kLc, List<? extends Aweme>, Integer, Object, Unit>() { // from class: com.ss.android.ugc.aweme.hotspot.fop.FopBaseViewModel$onDataLoadSuccess$1
        {
            super(4);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC1320090kLc abstractC1320090kLc, List<? extends Aweme> list, Integer num, Object obj) {
            boolean z;
            AbstractC1320090kLc abstractC1320090kLcNl1;
            List<? extends Aweme> listReversed;
            AbstractC1320090kLc abstractC1320090kLcLIZIZ;
            AbstractC1320090kLc abstractC1320090kLcFl1;
            int i;
            List<? extends Aweme> list2;
            AbstractC1320090kLc abstractC1320090kLcLIZIZ2;
            List<? extends Aweme> list3;
            List<? extends Aweme> listReversed2;
            String strLIZJ;
            int size;
            int i2;
            List<? extends Aweme> listReversed3;
            String strLIZJ2;
            List<? extends Aweme> listReversed4;
            String strLIZJ3;
            List<? extends AbstractC1320090kLc> list4;
            AbstractC1320090kLc node = abstractC1320090kLc;
            List<? extends Aweme> list5 = list;
            int iIntValue = num.intValue();
            Intrinsics.checkNotNullParameter(node, "node");
            if (list5 != null) {
                this.this$0.jl1(node, list5, iIntValue, obj);
                FopBaseViewModel fopBaseViewModel = this.this$0;
                fopBaseViewModel.getClass();
                if (iIntValue != 1) {
                    if (iIntValue != 2) {
                        if (iIntValue == 4) {
                            List listPlus = CollectionsKt___CollectionsKt.plus((Collection) node.LIZIZ, (Iterable) list5);
                            Function1<? super Aweme, String> function1 = fopBaseViewModel.f10416m;
                            HashSet hashSet = new HashSet();
                            ArrayList arrayList = new ArrayList();
                            for (Object obj2 : listPlus) {
                                if (hashSet.add(function1.invoke(obj2))) {
                                    arrayList.add(obj2);
                                }
                            }
                            node.LJI(arrayList);
                        }
                    } else {
                        List listPlus2 = CollectionsKt___CollectionsKt.plus((Collection) list5, (Iterable) node.LIZIZ);
                        Function1<? super Aweme, String> function12 = fopBaseViewModel.f10416m;
                        HashSet hashSet2 = new HashSet();
                        ArrayList arrayList2 = new ArrayList();
                        for (Object obj3 : listPlus2) {
                            if (hashSet2.add(function12.invoke(obj3))) {
                                arrayList2.add(obj3);
                            }
                        }
                        node.LJI(arrayList2);
                        node.LJI = true;
                        fopBaseViewModel.j.add(node);
                    }
                } else {
                    Function1<? super Aweme, String> function13 = fopBaseViewModel.f10416m;
                    HashSet hashSet3 = new HashSet();
                    ArrayList arrayList3 = new ArrayList();
                    for (Object obj4 : list5) {
                        if (hashSet3.add(function13.invoke(obj4))) {
                            arrayList3.add(obj4);
                        }
                    }
                    node.LJI(arrayList3);
                }
                fopBaseViewModel.g = false;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hashCode  ");
                sb.append(node.hashCode());
                sb.append("  id: ");
                sb.append(node.LIZJ());
                sb.append(" isInit ");
                sb.append(node.LJIIJ);
                sb.append(" type ");
                sb.append(iIntValue);
                sb.append(" size ");
                sb.append(list5.size());
                sb.append("  suceess sync ");
                List<? extends AbstractC1320090kLc> list6 = fopBaseViewModel.a;
                if (list6 != null && !list6.isEmpty()) {
                    z = false;
                } else {
                    z = true;
                }
                sb.append(!z);
                StringBuilderCache.release(sb);
                if (node.LJIIJ && (list4 = fopBaseViewModel.a) != null && !list4.isEmpty()) {
                    abstractC1320090kLcNl1 = fopBaseViewModel.nl1(node);
                } else {
                    abstractC1320090kLcNl1 = node;
                }
                ArrayList arrayList4 = new ArrayList();
                if (abstractC1320090kLcNl1.LJI) {
                    listReversed = CollectionsKt___CollectionsKt.reversed(abstractC1320090kLcNl1.LIZIZ);
                } else {
                    listReversed = abstractC1320090kLcNl1.LIZIZ;
                }
                arrayList4.addAll(listReversed);
                Iterator<? extends AbstractC1320090kLc> it = fopBaseViewModel.a.iterator();
                int i3 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    if (TextUtils.equals(it.next().LIZJ(), abstractC1320090kLcNl1.LIZJ())) {
                        if (i3 >= 0) {
                            if (iIntValue != 2) {
                                if (iIntValue == 4) {
                                    String strLIZJ4 = abstractC1320090kLcNl1.LIZJ();
                                    AbstractC1320090kLc abstractC1320090kLc2 = fopBaseViewModel.n;
                                    if (abstractC1320090kLc2 != null) {
                                        strLIZJ = abstractC1320090kLc2.LIZJ();
                                    } else {
                                        strLIZJ = null;
                                    }
                                    if (!TextUtils.equals(strLIZJ4, strLIZJ)) {
                                        int i4 = i3 - 1;
                                        while (true) {
                                            if (-1 < i4) {
                                                AbstractC1320090kLc abstractC1320090kLc3 = fopBaseViewModel.a.get(i4);
                                                if (abstractC1320090kLc3.LJI) {
                                                    listReversed4 = CollectionsKt___CollectionsKt.reversed(abstractC1320090kLc3.LIZIZ);
                                                } else {
                                                    listReversed4 = abstractC1320090kLc3.LIZIZ;
                                                }
                                                if (abstractC1320090kLc3.LJFF() || abstractC1320090kLc3.LJFF || !(!(abstractC1320090kLc3 instanceof HotSpotHiddenVideoNode))) {
                                                    arrayList4.addAll(0, listReversed4);
                                                }
                                                String strLIZJ5 = abstractC1320090kLc3.LIZJ();
                                                AbstractC1320090kLc abstractC1320090kLc4 = fopBaseViewModel.n;
                                                if (abstractC1320090kLc4 != null) {
                                                    strLIZJ3 = abstractC1320090kLc4.LIZJ();
                                                } else {
                                                    strLIZJ3 = null;
                                                }
                                                if (TextUtils.equals(strLIZJ5, strLIZJ3)) {
                                                    break;
                                                }
                                                i4--;
                                            } else if (fopBaseViewModel.al1() && (i2 = i3 + 1) <= fopBaseViewModel.a.size() - 1) {
                                                while (true) {
                                                    AbstractC1320090kLc abstractC1320090kLc5 = fopBaseViewModel.a.get(size);
                                                    if (abstractC1320090kLc5.LJI) {
                                                        listReversed3 = CollectionsKt___CollectionsKt.reversed(abstractC1320090kLc5.LIZIZ);
                                                    } else {
                                                        listReversed3 = abstractC1320090kLc5.LIZIZ;
                                                    }
                                                    if (abstractC1320090kLc5.LJFF() || abstractC1320090kLc5.LJFF || !(!(abstractC1320090kLc5 instanceof HotSpotHiddenVideoNode))) {
                                                        arrayList4.addAll(0, listReversed3);
                                                    }
                                                    String strLIZJ6 = abstractC1320090kLc5.LIZJ();
                                                    AbstractC1320090kLc abstractC1320090kLc6 = fopBaseViewModel.n;
                                                    if (abstractC1320090kLc6 != null) {
                                                        strLIZJ2 = abstractC1320090kLc6.LIZJ();
                                                    } else {
                                                        strLIZJ2 = null;
                                                    }
                                                    if (TextUtils.equals(strLIZJ6, strLIZJ2) || size == i2) {
                                                        break;
                                                    }
                                                    size--;
                                                }
                                            }
                                        }
                                    }
                                }
                            } else if (i3 != fopBaseViewModel.a.size() - 1) {
                                int size2 = fopBaseViewModel.a.size();
                                for (int i5 = i3 + 1; i5 < size2; i5++) {
                                    AbstractC1320090kLc abstractC1320090kLc7 = fopBaseViewModel.a.get(i5);
                                    C1320140kLh c1320140kLh = abstractC1320090kLc7.LIZ;
                                    if (abstractC1320090kLc7.LJI) {
                                        listReversed2 = CollectionsKt___CollectionsKt.reversed(abstractC1320090kLc7.LIZIZ);
                                    } else {
                                        listReversed2 = abstractC1320090kLc7.LIZIZ;
                                    }
                                    arrayList4.addAll(listReversed2);
                                    if (c1320140kLh.LIZ && ((abstractC1320090kLc7.LJFF() || abstractC1320090kLc7.LJFF) && (!(abstractC1320090kLc7 instanceof HotSpotHiddenVideoNode)))) {
                                        break;
                                    }
                                }
                            }
                        }
                    } else {
                        i3++;
                    }
                }
                C0QWN.LIZIZ(fopBaseViewModel.e, new C1320100kLd(arrayList4, iIntValue, fopBaseViewModel.Yk1(abstractC1320090kLcNl1, iIntValue), abstractC1320090kLcNl1, obj));
                C0QWN.LIZIZ(fopBaseViewModel.f, Boolean.FALSE);
                if (iIntValue == 1 && (!(abstractC1320090kLcNl1 instanceof HotSpotHiddenVideoNode)) && fopBaseViewModel.Yk1(abstractC1320090kLcNl1, iIntValue) && list5.size() < 3 && ((abstractC1320090kLcLIZIZ2 = abstractC1320090kLcNl1.LIZIZ()) == null || (list3 = abstractC1320090kLcLIZIZ2.LIZIZ) == null || list3.isEmpty())) {
                    fopBaseViewModel.il1(arrayList4.isEmpty());
                } else if (((Number) HotSpotInnerBlackScreenAb.LIZ.getValue()).intValue() == 1 && arrayList4.isEmpty() && ((abstractC1320090kLcLIZIZ = node.LIZIZ()) == null || (list2 = abstractC1320090kLcLIZIZ.LIZIZ) == null || list2.isEmpty())) {
                    Boolean value = fopBaseViewModel.f.getValue();
                    Boolean bool = Boolean.TRUE;
                    if (!Intrinsics.areEqual(value, bool) && (abstractC1320090kLcFl1 = fopBaseViewModel.fl1(node)) != null) {
                        C0QWN.LIZIZ(fopBaseViewModel.d, abstractC1320090kLcFl1);
                        C0QWN.LIZIZ(fopBaseViewModel.f, bool);
                        fopBaseViewModel.g = true;
                        if (abstractC1320090kLcFl1 instanceof HotSearchNode) {
                            i = 1;
                        } else {
                            i = 4;
                        }
                        fopBaseViewModel.h = fopBaseViewModel.ol1(abstractC1320090kLcFl1, i);
                    }
                }
            }
            return Unit.INSTANCE;
        }
    };
    public final Function3<? super AbstractC1320090kLc, ? super Throwable, ? super Integer, Unit> p = new ALambdaS1013S0100000_28(this, 1);
    public final Function1<? super AbstractC1320090kLc, Unit> q = new ALambdaS912S0100000_28(this, 161);

    public boolean Zk1() {
        return false;
    }

    public boolean al1() {
        return true;
    }

    public AbstractC1320090kLc bl1() {
        return null;
    }

    public abstract AbstractC1320230kLq el1();

    public void jl1(AbstractC1320090kLc loadNode, List<? extends Aweme> list, int i, Object obj) {
        Intrinsics.checkNotNullParameter(loadNode, "loadNode");
        Intrinsics.checkNotNullParameter(list, "list");
    }

    public final void refresh() {
        AbstractC1320090kLc abstractC1320090kLcBl1 = bl1();
        if (abstractC1320090kLcBl1 == null) {
            if (this.i == null) {
                abstractC1320090kLcBl1 = el1();
                abstractC1320090kLcBl1.LJIIJ = true;
                abstractC1320090kLcBl1.LJII = this.o;
                abstractC1320090kLcBl1.LJIIIIZZ = this.p;
                abstractC1320090kLcBl1.LJIIIZ = this.q;
                this.i = abstractC1320090kLcBl1;
            } else {
                return;
            }
        }
        ml1(abstractC1320090kLcBl1);
    }

    public String dl1(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        String aid = aweme.getAid();
        if (aid == null) {
            return "";
        }
        return aid;
    }

    public final AbstractC1320090kLc cl1(String str) {
        HashMap<String, AbstractC1320090kLc> map;
        if (TextUtils.isEmpty(str) || (map = this.c) == null || map.isEmpty()) {
            return null;
        }
        return this.c.get(str);
    }

    public final List<AbstractC1320090kLc> ll1(List<? extends AbstractC1320090kLc> list) {
        ArrayList arrayList = new ArrayList();
        for (AbstractC1320090kLc abstractC1320090kLc : list) {
            kl1(abstractC1320090kLc);
            arrayList.add(abstractC1320090kLc);
            AbstractC1320090kLc abstractC1320090kLcLIZIZ = abstractC1320090kLc.LIZIZ();
            if (abstractC1320090kLcLIZIZ != null) {
                do {
                    abstractC1320090kLcLIZIZ.LJ = abstractC1320090kLc;
                    kl1(abstractC1320090kLcLIZIZ);
                    arrayList.add(abstractC1320090kLcLIZIZ);
                    abstractC1320090kLcLIZIZ = abstractC1320090kLcLIZIZ.LIZIZ();
                } while (abstractC1320090kLcLIZIZ != null);
            }
        }
        return arrayList;
    }

    public final AbstractC1320090kLc gl1(String str) {
        Object obj = null;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        List<? extends AbstractC1320090kLc> list = this.a;
        if (list != null && !list.isEmpty()) {
            Iterator<T> it = this.a.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (TextUtils.equals(str, ((AbstractC1320090kLc) next).LIZJ())) {
                    obj = next;
                    break;
                }
            }
            return (AbstractC1320090kLc) obj;
        }
        AbstractC1320090kLc abstractC1320090kLc = this.i;
        if (abstractC1320090kLc == null || !TextUtils.equals(abstractC1320090kLc.LIZJ(), str)) {
            return null;
        }
        return this.i;
    }

    public final void il1(boolean z) {
        AbstractC1320090kLc value;
        Boolean value2 = this.f.getValue();
        Boolean bool = Boolean.TRUE;
        if (Intrinsics.areEqual(value2, bool) || (value = this.d.getValue()) == null) {
            return;
        }
        int i = 1;
        if (value.LIZ.LIZ && (!(value instanceof HotSpotHiddenVideoNode))) {
            C0QWN.LIZIZ(this.f, bool);
            this.g = true;
            this.h = ol1(value, 4);
            return;
        }
        AbstractC1320090kLc abstractC1320090kLcFl1 = fl1(value);
        if (abstractC1320090kLcFl1 == null) {
            return;
        }
        C0QWN.LIZIZ(this.d, abstractC1320090kLcFl1);
        C0QWN.LIZIZ(this.f, bool);
        this.g = true;
        if (((Number) HotSpotInnerBlackScreenAb.LIZ.getValue()).intValue() == 1) {
            if (!(abstractC1320090kLcFl1 instanceof HotSearchNode) || !z) {
                i = 4;
            }
            this.h = ol1(abstractC1320090kLcFl1, i);
            return;
        }
        this.h = ol1(abstractC1320090kLcFl1, 4);
    }

    public final void kl1(AbstractC1320090kLc abstractC1320090kLc) {
        AbstractC1320090kLc abstractC1320090kLc2;
        abstractC1320090kLc.LJII = this.o;
        abstractC1320090kLc.LJIIIIZZ = this.p;
        abstractC1320090kLc.LJIIIZ = this.q;
        if (this.c.containsKey(abstractC1320090kLc.LIZJ()) && (abstractC1320090kLc2 = this.c.get(abstractC1320090kLc.LIZJ())) != null) {
            abstractC1320090kLc.LJI(abstractC1320090kLc2.LIZIZ);
            C1320140kLh c1320140kLh = abstractC1320090kLc2.LIZ;
            Intrinsics.checkNotNullParameter(c1320140kLh, "<set-?>");
            abstractC1320090kLc.LIZ = c1320140kLh;
            abstractC1320090kLc.LIZJ = abstractC1320090kLc2.LIZJ;
            abstractC1320090kLc.LIZLLL = abstractC1320090kLc2.LIZLLL;
            abstractC1320090kLc.LJFF = abstractC1320090kLc2.LJFF;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x00ae  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final X.AbstractC1320090kLc fl1(X.AbstractC1320090kLc r8) {
        /*
            r7 = this;
            java.util.List<? extends X.0kLc> r0 = r7.a
            java.util.Iterator r2 = r0.iterator()
            r6 = 0
            r5 = 0
        L8:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L25
            java.lang.Object r0 = r2.next()
            X.0kLc r0 = (X.AbstractC1320090kLc) r0
            java.lang.String r1 = r0.LIZJ()
            java.lang.String r0 = r8.LIZJ()
            boolean r0 = android.text.TextUtils.equals(r1, r0)
            if (r0 != 0) goto L26
            int r5 = r5 + 1
            goto L8
        L25:
            r5 = -1
        L26:
            r0 = 0
            r2 = 1
            if (r5 >= 0) goto L43
            java.util.List<? extends X.0kLc> r1 = r7.a
            if (r1 == 0) goto L43
            boolean r1 = r1.isEmpty()
            if (r1 != 0) goto L43
            boolean r1 = r7.al1()
            if (r1 == 0) goto L42
            java.util.List<? extends X.0kLc> r0 = r7.a
            java.lang.Object r0 = kotlin.collections.CollectionsKt.firstOrNull(r0)
            X.0kLc r0 = (X.AbstractC1320090kLc) r0
        L42:
            return r0
        L43:
            java.util.List<? extends X.0kLc> r1 = r7.a
            int r1 = r1.size()
            int r1 = r1 - r2
            if (r5 >= r1) goto Lae
            java.util.List<? extends X.0kLc> r3 = r7.a
            int r2 = r5 + 1
            int r1 = r3.size()
            java.util.List r1 = r3.subList(r2, r1)
            if (r1 == 0) goto Lae
            java.util.Iterator r4 = r1.iterator()
        L5e:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto Lac
            java.lang.Object r3 = r4.next()
            r2 = r3
            X.0kLc r2 = (X.AbstractC1320090kLc) r2
            boolean r1 = r2.LJFF()
            if (r1 == 0) goto L5e
            boolean r1 = r2 instanceof com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotHiddenVideoNode
            r1 = r1 ^ 1
            if (r1 == 0) goto L5e
        L77:
            X.0kLc r3 = (X.AbstractC1320090kLc) r3
            if (r3 != 0) goto Lb0
        L7b:
            boolean r1 = r7.al1()
            if (r1 == 0) goto Lb0
            if (r5 <= 0) goto Lab
            java.util.List<? extends X.0kLc> r1 = r7.a
            java.util.List r1 = r1.subList(r6, r5)
            if (r1 == 0) goto Lab
            java.util.Iterator r4 = r1.iterator()
        L8f:
            boolean r1 = r4.hasNext()
            if (r1 == 0) goto La9
            java.lang.Object r3 = r4.next()
            r2 = r3
            X.0kLc r2 = (X.AbstractC1320090kLc) r2
            boolean r1 = r2.LJFF()
            if (r1 == 0) goto L8f
            boolean r1 = r2 instanceof com.ss.android.ugc.aweme.hotspot.fop.hotspot.HotSpotHiddenVideoNode
            r1 = r1 ^ 1
            if (r1 == 0) goto L8f
            r0 = r3
        La9:
            X.0kLc r0 = (X.AbstractC1320090kLc) r0
        Lab:
            return r0
        Lac:
            r3 = r0
            goto L77
        Lae:
            r3 = r0
            goto L7b
        Lb0:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.hotspot.fop.FopBaseViewModel.fl1(X.0kLc):X.0kLc");
    }

    public final AbstractC1320090kLc hl1(AbstractC1320090kLc abstractC1320090kLc) {
        List<? extends AbstractC1320090kLc> listSubList;
        AbstractC1320090kLc abstractC1320090kLc2;
        Object objPrevious;
        Iterator<? extends AbstractC1320090kLc> it = this.a.iterator();
        int i = 0;
        while (true) {
            if (it.hasNext()) {
                if (TextUtils.equals(it.next().LIZJ(), abstractC1320090kLc.LIZJ())) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        AbstractC1320090kLc abstractC1320090kLc3 = null;
        if (i < 0) {
            return null;
        }
        if (i > 0) {
            listSubList = this.a.subList(0, i);
        } else {
            listSubList = null;
        }
        if (listSubList != null) {
            ListIterator<? extends AbstractC1320090kLc> listIterator = listSubList.listIterator(listSubList.size());
            while (true) {
                if (listIterator.hasPrevious()) {
                    objPrevious = listIterator.previous();
                    if (((AbstractC1320090kLc) objPrevious).LJFF() && (!(r1 instanceof HotSpotHiddenVideoNode))) {
                        break;
                    }
                } else {
                    objPrevious = null;
                    break;
                }
            }
            abstractC1320090kLc2 = (AbstractC1320090kLc) objPrevious;
            if (abstractC1320090kLc2 == null) {
            }
            return abstractC1320090kLc2;
        }
        abstractC1320090kLc2 = null;
        if (al1()) {
            if (i >= this.a.size() - 1) {
                return null;
            }
            List<? extends AbstractC1320090kLc> list = this.a;
            List<? extends AbstractC1320090kLc> listSubList2 = list.subList(i + 1, list.size());
            if (listSubList2 == null) {
                return null;
            }
            ListIterator<? extends AbstractC1320090kLc> listIterator2 = listSubList2.listIterator(listSubList2.size());
            while (true) {
                if (!listIterator2.hasPrevious()) {
                    break;
                }
                AbstractC1320090kLc abstractC1320090kLcPrevious = listIterator2.previous();
                if (abstractC1320090kLcPrevious.LJFF() && (!(r1 instanceof HotSpotHiddenVideoNode))) {
                    abstractC1320090kLc3 = abstractC1320090kLcPrevious;
                    break;
                }
            }
            return abstractC1320090kLc3;
        }
        return abstractC1320090kLc2;
    }

    public final void ml1(AbstractC1320090kLc node) {
        Intrinsics.checkNotNullParameter(node, "node");
        AbstractC1320090kLc abstractC1320090kLc = this.n;
        if (abstractC1320090kLc != null) {
            abstractC1320090kLc.LJFF = false;
        }
        this.n = node;
        node.LJFF = true;
        if (Intrinsics.areEqual(this.f.getValue(), Boolean.TRUE)) {
            Disposable disposable = this.h;
            if (disposable != null) {
                disposable.dispose();
            }
            C1320020kLV.LIZ(this.d.getValue(), node);
        }
        C0QWN.LIZIZ(this.d, node);
        Iterator<AbstractC1320090kLc> it = this.j.iterator();
        while (it.hasNext()) {
            it.next().LJI = false;
        }
        this.j.clear();
        Iterator<AbstractC1320090kLc> it2 = this.k.iterator();
        while (it2.hasNext()) {
            AbstractC1320090kLc next = it2.next();
            next.getClass();
            next.LJI(CollectionsKt__CollectionsKt.emptyList());
            next.LIZ = new C1320140kLh();
        }
        this.k.clear();
        List<? extends Aweme> list = node.LIZIZ;
        if (list != null && !list.isEmpty()) {
            Function4<? super AbstractC1320090kLc, ? super List<? extends Aweme>, ? super Integer, Object, Unit> function4 = node.LJII;
            if (function4 != null) {
                function4.invoke(node, node.LIZIZ, 1, null);
                return;
            }
            return;
        }
        C0QWN.LIZIZ(this.f, Boolean.TRUE);
        this.g = true;
        this.h = ol1(node, 1);
    }

    public final AbstractC1320090kLc nl1(AbstractC1320090kLc abstractC1320090kLc) {
        boolean z;
        boolean z2;
        boolean z3;
        List<? extends Aweme> list;
        Object next;
        AbstractC1320090kLc abstractC1320090kLcLIZIZ;
        List<? extends Aweme> list2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("!nodeList.isEmpty() ");
        List<? extends AbstractC1320090kLc> list3 = this.a;
        if (list3 != null && !list3.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        sb.append(!z);
        sb.append(" tempNode!=null ");
        if (this.i != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        sb.append(z2);
        sb.append("  !node.awemeData.Empty() ");
        List<? extends Aweme> list4 = abstractC1320090kLc.LIZIZ;
        if (list4 != null && !list4.isEmpty()) {
            z3 = false;
        } else {
            z3 = true;
        }
        sb.append(!z3);
        sb.append("  !node.hasMore  ");
        sb.append(!abstractC1320090kLc.LIZ.LIZ);
        StringBuilderCache.release(sb);
        List<? extends AbstractC1320090kLc> list5 = this.a;
        if (list5 != null && !list5.isEmpty() && this.i != null && (((list = abstractC1320090kLc.LIZIZ) != null && !list.isEmpty()) || (abstractC1320090kLc.LJIIJ && !abstractC1320090kLc.LIZ.LIZ))) {
            AbstractC1320090kLc value = this.d.getValue();
            if (value != null && value.LJIIJ && this.g) {
                return abstractC1320090kLc;
            }
            Iterator<T> it = this.a.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (TextUtils.equals(((AbstractC1320090kLc) next).LIZJ(), abstractC1320090kLc.LIZJ())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            AbstractC1320090kLc abstractC1320090kLc2 = (AbstractC1320090kLc) next;
            if (abstractC1320090kLc2 == null) {
                CollectionsKt___CollectionsKt.toMutableList((Collection) this.a).add(0, abstractC1320090kLc);
                C0QWN.LIZIZ(this.d, abstractC1320090kLc);
                abstractC1320090kLc2 = abstractC1320090kLc;
            } else {
                abstractC1320090kLc2.LJI(abstractC1320090kLc.LIZIZ);
                C1320140kLh c1320140kLh = abstractC1320090kLc.LIZ;
                Intrinsics.checkNotNullParameter(c1320140kLh, "<set-?>");
                abstractC1320090kLc2.LIZ = c1320140kLh;
                abstractC1320090kLc2.LIZJ = abstractC1320090kLc.LIZJ;
                abstractC1320090kLc2.LIZLLL = abstractC1320090kLc.LIZLLL;
                abstractC1320090kLc2.LJFF = abstractC1320090kLc.LJFF;
                C0QWN.LIZIZ(this.d, abstractC1320090kLc2);
                this.i = null;
            }
            this.n = abstractC1320090kLc2;
            if (!abstractC1320090kLc2.LJIIJ) {
                this.c.put(abstractC1320090kLc2.LIZJ(), abstractC1320090kLc2);
            }
            if ((!(abstractC1320090kLc instanceof HotSpotHiddenVideoNode)) && Yk1(abstractC1320090kLc, 1) && abstractC1320090kLc.LIZIZ.size() < 3 && ((abstractC1320090kLcLIZIZ = abstractC1320090kLc.LIZIZ()) == null || (list2 = abstractC1320090kLcLIZIZ.LIZIZ) == null || list2.isEmpty())) {
                il1(false);
            }
            return abstractC1320090kLc2;
        }
        return abstractC1320090kLc;
    }

    public final Disposable ol1(AbstractC1320090kLc loadNode, int i) {
        Intrinsics.checkNotNullParameter(loadNode, "loadNode");
        this.l.add(loadNode.LIZJ());
        if (this.l.size() > 1) {
            this.b = false;
        }
        if (!loadNode.LJIIJ) {
            this.c.put(loadNode.LIZJ(), loadNode);
        }
        return loadNode.LJII(i);
    }

    public final boolean Yk1(AbstractC1320090kLc abstractC1320090kLc, int i) {
        if (abstractC1320090kLc.LIZ.LIZ) {
            return true;
        }
        List<? extends AbstractC1320090kLc> list = this.a;
        if (list != null && !list.isEmpty()) {
            if (Zk1() && this.b) {
                return false;
            }
            if (i != 1) {
                if (i != 2) {
                    if (i == 4 && fl1(abstractC1320090kLc) != null) {
                        return true;
                    }
                    return false;
                }
                if (hl1(abstractC1320090kLc) != null) {
                    return true;
                }
                return false;
            }
            if (fl1(abstractC1320090kLc) != null) {
                return true;
            }
            return false;
        }
        return !Zk1();
    }
}
