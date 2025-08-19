package com.ss.android.ugc.aweme.share.socialpanel.viewmodel;

import X.C1083300eBh;
import X.C1083310eBi;
import X.C1083470eBy;
import X.C1083540eC5;
import X.C1083890eCe;
import X.C1084000eCp;
import X.C1084050eCu;
import X.C20728915xE;
import X.InterfaceC1083010eBE;
import X.InterfaceC1083380eBp;
import X.InterfaceC1083860eCb;
import X.InterfaceC1428605bl;
import X.InterfaceC549240LZf;
import X.InterfaceC549260LZh;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.ui.masklayer2.ActionsManager;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.share.improve.action.DownloadAction;
import com.ss.android.ugc.aweme.share.socialpanel.actions.MultiStateDownloadAction;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SocialActionsPanelVM extends ViewModel {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f12334t = 0;
    public C1084050eCu a;
    public Aweme b;
    public C20728915xE c;
    public ActionsManager d;
    public C1084000eCp e;
    public InterfaceC549260LZh l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1428605bl f12335m;
    public InterfaceC1083010eBE n;
    public InterfaceC1083860eCb o;
    public boolean p;
    public boolean q;
    public boolean r;
    public final List<InterfaceC1083380eBp> f = new ArrayList();
    public final LinkedHashSet<IMContact> g = new LinkedHashSet<>();
    public final LinkedHashSet<IMContact> h = new LinkedHashSet<>();
    public List<InterfaceC549240LZf> i = new ArrayList();
    public final Set<String> j = new LinkedHashSet();
    public final Set<String> k = new LinkedHashSet();
    public final Lazy s = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(607));

    public final C1084050eCu Zk1() {
        C1084050eCu c1084050eCu = this.a;
        if (c1084050eCu != null) {
            return c1084050eCu;
        }
        Intrinsics.throwUninitializedPropertyAccessException("config");
        return null;
    }

    public final C1083890eCe al1() {
        return (C1083890eCe) this.s.getValue();
    }

    public final boolean dl1() {
        SharePackage sharePackage;
        C1084050eCu c1084050eCuZk1 = Zk1();
        if (c1084050eCuZk1 != null && (sharePackage = c1084050eCuZk1.LJIIL) != null) {
            return sharePackage.isFeedLiveShare();
        }
        return false;
    }

    public final int bl1() {
        Iterator it = ((ArrayList) this.f).iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next = it.next();
            if (!(next instanceof C1083310eBi) && !(next instanceof C1083300eBh) && !(next instanceof C1083470eBy)) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        ((ArrayList) this.f).clear();
        this.g.clear();
        this.i.clear();
        this.j.clear();
        this.k.clear();
        this.c = null;
        this.d = null;
        this.e = null;
        super.onCleared();
    }

    public final void cl1() {
        if (this.o == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) Zk1().LJIIIZ).iterator();
        while (it.hasNext()) {
            InterfaceC549240LZf interfaceC549240LZf = (InterfaceC549240LZf) it.next();
            if (interfaceC549240LZf instanceof DownloadAction) {
                InterfaceC1083860eCb interfaceC1083860eCb = this.o;
                Intrinsics.checkNotNull(interfaceC1083860eCb);
                arrayList.add(new MultiStateDownloadAction(interfaceC1083860eCb.getContext(), 1));
            } else if (interfaceC549240LZf instanceof MultiStateDownloadAction) {
                if (Zk1().LJFF && Zk1().LJ && !Zk1().LJII) {
                    arrayList.add(interfaceC549240LZf);
                }
                if (((MultiStateDownloadAction) interfaceC549240LZf).LIZJ()) {
                    this.p = true;
                }
            } else {
                arrayList.add(interfaceC549240LZf);
            }
        }
        Iterator it2 = ((ArrayList) this.f).iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (next instanceof C1083540eC5) {
                if (next != null) {
                    CollectionsKt__MutableCollectionsKt.removeAll((List) arrayList, (Function1) AFLambdaS382S0000000_24.get$arr$(133));
                }
            }
        }
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            InterfaceC549240LZf interfaceC549240LZf2 = (InterfaceC549240LZf) it3.next();
            if (interfaceC549240LZf2 instanceof SheetAction) {
                if (!((SheetAction) interfaceC549240LZf2).enable()) {
                    arrayList2.add(interfaceC549240LZf2);
                } else if ((interfaceC549240LZf2 instanceof MultiStateDownloadAction) && ((MultiStateDownloadAction) interfaceC549240LZf2).b == 1 && (!Zk1().LIZLLL || !Zk1().LJFF)) {
                    arrayList2.add(interfaceC549240LZf2);
                } else {
                    arrayList3.add(interfaceC549240LZf2);
                }
            }
        }
        arrayList3.addAll(arrayList2);
        this.i = arrayList3;
        C1083890eCe c1083890eCeAl1 = al1();
        List<InterfaceC549240LZf> list = this.i;
        ArrayList arrayList4 = new ArrayList();
        for (InterfaceC549240LZf interfaceC549240LZf3 : list) {
            if (interfaceC549240LZf3 instanceof MultiStateDownloadAction) {
                arrayList4.add(interfaceC549240LZf3);
            }
        }
        c1083890eCeAl1.getClass();
        Iterator it4 = arrayList4.iterator();
        while (it4.hasNext()) {
            c1083890eCeAl1.LIZ.put(((MultiStateDownloadAction) it4.next()).key(), 0);
        }
    }

    public final void Yk1(InterfaceC1083380eBp item, int i) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (i == -1) {
            ((ArrayList) this.f).add(item);
        } else {
            ((ArrayList) this.f).add(i, item);
        }
    }
}
