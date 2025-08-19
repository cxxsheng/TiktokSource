package com.ss.android.ugc.aweme.business;

import X.C0RSN;
import X.C1391540mCr;
import X.C1391630mD0;
import X.C1391640mD1;
import X.C1391680mD5;
import X.C1391690mD6;
import X.C1391850mDM;
import X.C1391980mDZ;
import X.C1392030mDe;
import X.C1392110mDm;
import X.C1392210mDw;
import X.C698360RKt;
import X.C698400RKx;
import X.C700880RUl;
import X.C701020RUz;
import X.InterfaceC1391780mDF;
import X.InterfaceC1391800mDH;
import X.InterfaceC1392000mDb;
import X.InterfaceC1392020mDd;
import X.InterfaceC1392200mDv;
import X.InterfaceC1392380mED;
import X.InterfaceC1392410mEG;
import X.InterfaceC698300RKn;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.common.base.Supplier;
import com.ss.android.ugc.aweme.CKBeautyContextImpl;
import com.ss.android.ugc.aweme.DefaultBeautyEffectDataImpl;
import com.ss.android.ugc.aweme.DefaultCKBeautyUIOperationApiImpl$1;
import com.ss.android.ugc.aweme.core.BeautyCategoryGender;
import com.ss.android.ugc.aweme.data.CKBeautyUIChangeType;
import com.ss.android.ugc.aweme.data.ItemBeautyDownloadState;
import com.ss.android.ugc.aweme.util.CKBeautyLog;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS239S0300000_16;
import kotlin.jvm.internal.ALambdaS44S0100100_16;
import kotlin.jvm.internal.ALambdaS860S0100000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes24.dex */
public class CKBeautyBusinessManagerImpl implements InterfaceC698300RKn {
    public final CKBeautyContextImpl LIZ;
    public final InterfaceC1392020mDd LIZIZ;
    public final InterfaceC1392000mDb LIZJ;
    public final C0RSN LIZLLL;
    public boolean LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;

    public void LJII() {
    }

    @Override // X.InterfaceC698300RKn
    public final C698360RKt getData() {
        return this.LIZJ.LJIILIIL();
    }

    public final C1391980mDZ LIZ() {
        return (C1391980mDZ) this.LJFF.getValue();
    }

    public InterfaceC1392380mED LIZIZ() {
        return (InterfaceC1392380mED) this.LJII.getValue();
    }

    public InterfaceC1391780mDF LIZJ() {
        return (InterfaceC1391780mDF) this.LJIIIIZZ.getValue();
    }

    public InterfaceC1391800mDH LIZLLL() {
        return (InterfaceC1391800mDH) this.LJIIIZ.getValue();
    }

    public InterfaceC1392200mDv LJ() {
        return (InterfaceC1392200mDv) this.LJI.getValue();
    }

    @Override // X.InterfaceC698300RKn
    public final List W() {
        LIZ().LIZJ.LJFF(CollectionsKt__CollectionsKt.emptyList());
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC698300RKn
    public final void Z() {
        if (this.LIZLLL.LIZ.LJIIIIZZ) {
            InterfaceC1392000mDb interfaceC1392000mDb = this.LIZJ;
            interfaceC1392000mDb.LJIILJJIL(interfaceC1392000mDb.LJII());
        } else {
            InterfaceC1392000mDb interfaceC1392000mDb2 = this.LIZJ;
            interfaceC1392000mDb2.LJIILJJIL(interfaceC1392000mDb2.LJIJ());
        }
    }

    @Override // X.InterfaceC698300RKn
    public final void c0() {
        LIZ().LIZLLL(null);
        if (!this.LIZLLL.LIZ.LJJIII) {
            j0();
        }
        CKBeautyLog.LIZIZ("xmq-beauty: inner load beauty");
    }

    public final boolean LJIIIIZZ() {
        Boolean boolValueOf = Boolean.valueOf(LJ().LIZJ());
        if (getData().LIZIZ.LIZ == boolValueOf.booleanValue()) {
            return false;
        }
        getData().LIZIZ.LIZ = boolValueOf.booleanValue();
        return true;
    }

    @Override // X.InterfaceC698300RKn
    public final boolean LJZI() {
        boolean z;
        List<C1391680mD5> list = this.LIZJ.LJIILIIL().LIZ;
        if ((list instanceof Collection) && list.isEmpty()) {
            z = false;
        } else {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                if (this.LIZJ.LJJIIZI((C1391680mD5) it.next(), true)) {
                    z = true;
                    break;
                }
            }
            z = false;
        }
        return !z;
    }

    @Override // X.InterfaceC698300RKn
    public final void LJLLL() {
        C1391680mD5 c1391680mD5 = (C1391680mD5) CollectionsKt___CollectionsKt.firstOrNull((List) this.LIZJ.LJIILIIL().LIZ);
        if (c1391680mD5 != null && !this.LIZJ.LJJIIZI(c1391680mD5, true)) {
            Iterator<T> it = c1391680mD5.LIZJ.iterator();
            while (it.hasNext()) {
                C1391540mCr c1391540mCr = ((C1391640mD1) it.next()).LJ;
                c1391540mCr.LIZIZ = true;
                c1391540mCr.LIZ = false;
            }
            this.LIZJ.LJJIJIIJI(c1391680mD5, true);
            Iterator<T> it2 = this.LIZJ.LJII().iterator();
            while (it2.hasNext()) {
                this.LIZJ.LJJIJIIJIL((C1391640mD1) it2.next());
            }
            LIZ().LIZIZ(c1391680mD5, false);
        }
    }

    @Override // X.InterfaceC698300RKn
    public List<C701020RUz> X() {
        List<C701020RUz> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C701020RUz(CKBeautyUIChangeType.NONE), new C701020RUz(CKBeautyUIChangeType.LIST_CHANGE), new C701020RUz(CKBeautyUIChangeType.SELECT_ITEM_CHANGE));
        C1391680mD5 c1391680mD5LJJIFFI = this.LIZJ.LJJIFFI();
        if (c1391680mD5LJJIFFI != null) {
            C1391980mDZ c1391980mDZLIZ = LIZ();
            c1391980mDZLIZ.getClass();
            c1391980mDZLIZ.LIZIZ(c1391680mD5LJJIFFI, false);
            Iterator<T> it = c1391980mDZLIZ.LIZIZ.LJFF(c1391680mD5LJJIFFI).iterator();
            while (it.hasNext()) {
                c1391980mDZLIZ.LIZJ((C1391640mD1) it.next());
            }
        }
        LIZIZ().X();
        if (LJIIIIZZ()) {
            listMutableListOf.add(new C701020RUz(CKBeautyUIChangeType.GLOBAL_RESET_CHANGE));
        }
        Function0<Unit> function0 = this.LIZLLL.LIZIZ.LJ;
        if (function0 != null) {
            function0.invoke();
        }
        return listMutableListOf;
    }

    @Override // X.InterfaceC698300RKn
    public final List<C701020RUz> m0() {
        List<C1391640mD1> listLJIIIZ = this.LIZJ.LJIIIZ();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJIIIZ) {
            if (true ^ ((C1391640mD1) obj).LJ.LIZLLL) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        boolean z = false;
        while (it.hasNext()) {
            C1391640mD1 c1391640mD1 = (C1391640mD1) it.next();
            c1391640mD1.LJ.LIZLLL = true;
            if (c1391640mD1.LJIIJJI()) {
                LJI(c1391640mD1);
            } else if (c1391640mD1.LJ.LIZ) {
                LJI(c1391640mD1);
            }
            z = true;
        }
        if (z) {
            return CollectionsKt__CollectionsKt.listOf((Object[]) new C701020RUz[]{new C701020RUz(CKBeautyUIChangeType.NONE), new C701020RUz(CKBeautyUIChangeType.LIST_CHANGE)});
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    @Override // X.InterfaceC698300RKn
    public final List<C701020RUz> V() {
        C1391680mD5 c1391680mD5;
        List<C1391640mD1> list;
        List<C701020RUz> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new C701020RUz[]{new C701020RUz(CKBeautyUIChangeType.NONE), new C701020RUz(CKBeautyUIChangeType.LIST_CHANGE), new C701020RUz(CKBeautyUIChangeType.GLOBAL_RESET_CHANGE), new C701020RUz(CKBeautyUIChangeType.MODE_RESET_CHANGE)});
        List<C1391640mD1> beautyList = LJ().V();
        C1391980mDZ c1391980mDZLIZ = LIZ();
        c1391980mDZLIZ.getClass();
        Intrinsics.checkNotNullParameter(beautyList, "beautyList");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : beautyList) {
            C1391640mD1 c1391640mD1 = (C1391640mD1) obj;
            if (!c1391640mD1.LJIIJJI() && c1391980mDZLIZ.LIZIZ.LJIIJ(c1391640mD1)) {
                arrayList2.add(obj);
            }
        }
        Iterator it = arrayList2.iterator();
        while (it.hasNext()) {
            arrayList.addAll(c1391980mDZLIZ.LIZIZ.LJIJJLI((C1391640mD1) it.next()));
        }
        c1391980mDZLIZ.LIZJ.LJI(arrayList);
        if (this.LIZLLL.LIZ.LJJII && (c1391680mD5 = (C1391680mD5) CollectionsKt___CollectionsKt.firstOrNull((List) getData().LIZ)) != null && (list = c1391680mD5.LIZJ) != null) {
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (((C1391640mD1) obj2).LJIIZILJ()) {
                    arrayList3.add(obj2);
                }
            }
            Iterator it2 = arrayList3.iterator();
            while (it2.hasNext()) {
                ((C1391640mD1) it2.next()).LJ.LJ = false;
            }
        }
        LIZ().LIZLLL(null);
        j0();
        return listListOf;
    }

    @Override // X.InterfaceC698300RKn
    public final void j0() {
        C1391850mDM c1391850mDM = this.LIZLLL.LIZ;
        if (c1391850mDM.LJJII && c1391850mDM.LJJIIZI) {
            C1391980mDZ c1391980mDZLIZ = LIZ();
            c1391980mDZLIZ.getClass();
            ArrayList arrayList = new ArrayList();
            C1391680mD5 c1391680mD5LJJIFFI = c1391980mDZLIZ.LIZIZ.LJJIFFI();
            if (c1391680mD5LJJIFFI != null) {
                List<C700880RUl> listLJIIL = c1391980mDZLIZ.LIZIZ.LJIIL(c1391680mD5LJJIFFI);
                ArrayList arrayList2 = new ArrayList();
                for (Object obj : listLJIIL) {
                    if (Intrinsics.areEqual(((C700880RUl) obj).LJFF, 0.0f)) {
                        arrayList2.add(obj);
                    }
                }
                arrayList.addAll(arrayList2);
            }
            c1391980mDZLIZ.LIZJ.LJI(arrayList);
            List<C1391640mD1> listLJIIIZ = this.LIZJ.LJIIIZ();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : listLJIIIZ) {
                C1391640mD1 c1391640mD1 = (C1391640mD1) obj2;
                if (!c1391640mD1.LJIILL() && !c1391640mD1.LJIIZILJ()) {
                    arrayList3.add(obj2);
                }
            }
            LJIIIZ(arrayList3, new ALambdaS44S0100100_16(System.currentTimeMillis(), this, 2), true);
        }
    }

    public final void LJFF(DefaultCKBeautyUIOperationApiImpl$1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZJ.LJI(listener);
    }

    @Override // X.InterfaceC698300RKn
    public final void o0(C1391640mD1 beauty) {
        Intrinsics.checkNotNullParameter(beauty, "beauty");
        LIZ().LIZ(beauty);
    }

    @Override // X.InterfaceC698300RKn
    public final void q0(boolean z) {
        if (z) {
            LIZ().LIZLLL(null);
        } else {
            LIZ().LIZJ.LJII();
        }
    }

    public final void LJI(C1391640mD1 itemBeauty) {
        boolean z;
        Intrinsics.checkNotNullParameter(itemBeauty, "itemBeauty");
        C1391640mD1 c1391640mD1LJ = itemBeauty.LJ(getData());
        C1391540mCr c1391540mCr = itemBeauty.LJ;
        if (c1391540mCr.LJII.LIZIZ == 0) {
            z = true;
        } else {
            z = false;
        }
        if (c1391640mD1LJ != null) {
            if (!z) {
                c1391640mD1LJ.LJ.LJ = true;
                c1391540mCr.LJ = false;
                return;
            } else {
                C1391540mCr c1391540mCr2 = c1391640mD1LJ.LJ;
                if (c1391540mCr2 != null) {
                    c1391540mCr2.LJ = false;
                }
            }
        } else if (!z) {
            c1391540mCr.LJ = true;
            return;
        }
        c1391540mCr.LJ = false;
    }

    @Override // X.InterfaceC698300RKn
    public final void f0(Function1<? super List<C701020RUz>, Unit> callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        List<C1391640mD1> listLJIIIZ = this.LIZJ.LJIIIZ();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listLJIIIZ) {
            if (this.LIZJ.LJIIJ((C1391640mD1) obj)) {
                arrayList.add(obj);
            }
        }
        LJIIIZ(arrayList, callBack, false);
    }

    @Override // X.InterfaceC698300RKn
    public final void g0(C698360RKt data) {
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        CKBeautyLog.LIZ("PreFetchBeautyData-Step preSetBeautyComposer");
        C1391850mDM c1391850mDM = this.LIZLLL.LIZ;
        if (c1391850mDM.LJJIIJ && !c1391850mDM.LJJIIJZLJL.invoke().booleanValue()) {
            Supplier<String> supplier = this.LIZLLL.LIZJ;
            if (supplier != null) {
                str = supplier.get();
            } else {
                str = null;
            }
            if (str == null || StringsKt__StringsKt.isBlank(str)) {
                Iterator<T> it = data.LIZ.iterator();
                while (it.hasNext()) {
                    this.LIZJ.LJJIJIIJI((C1391680mD5) it.next(), false);
                }
            }
        }
        LIZ().LIZLLL(data);
    }

    @Override // X.InterfaceC698300RKn
    public final boolean r0(BeautyCategoryGender gender) {
        Intrinsics.checkNotNullParameter(gender, "gender");
        int detectFemaleCount = this.LIZJ.getDetectFemaleCount();
        BeautyCategoryGender beautyCategoryGender = this.LIZ.LIZLLL;
        C1391850mDM c1391850mDM = this.LIZLLL.LIZ;
        if (!c1391850mDM.LJIIL && detectFemaleCount >= c1391850mDM.LJII && beautyCategoryGender == BeautyCategoryGender.FEMALE) {
            return false;
        }
        if (gender == BeautyCategoryGender.FEMALE && detectFemaleCount < c1391850mDM.LJII) {
            this.LIZJ.LJIIJJI();
        }
        if (beautyCategoryGender == gender || this.LJ) {
            return false;
        }
        this.LJ = true;
        this.LIZ.LJ(gender);
        this.LIZJ.LJJIJ(gender.getFlag());
        return true;
    }

    @Override // X.InterfaceC698300RKn
    public final void h0(C698360RKt data) {
        C1391680mD5 c1391680mD5;
        C1391690mD6 c1391690mD6;
        Supplier<String> supplier;
        String str;
        Intrinsics.checkNotNullParameter(data, "data");
        CKBeautyLog.LIZ("PreFetchBeautyData-Step initBeautyData");
        C1391850mDM c1391850mDM = this.LIZLLL.LIZ;
        if (c1391850mDM.LJJIIJ && !c1391850mDM.LJJIIJZLJL.invoke().booleanValue() && ((supplier = this.LIZLLL.LIZJ) == null || (str = supplier.get()) == null || StringsKt__StringsKt.isBlank(str))) {
            Iterator<T> it = data.LIZ.iterator();
            while (it.hasNext()) {
                this.LIZJ.LJJIJIIJI((C1391680mD5) it.next(), false);
            }
        }
        BeautyCategoryGender beautyCategoryGender = this.LIZ.LIZLLL;
        this.LIZJ.LJJIIZ(data);
        LIZLLL().LIZ(data, beautyCategoryGender);
        this.LIZJ.LJIILL();
        LJ().LIZ(data);
        if (this.LIZLLL.LIZ.LJJIIZ && (c1391680mD5 = (C1391680mD5) CollectionsKt___CollectionsKt.firstOrNull((List) data.LIZ)) != null && (c1391690mD6 = c1391680mD5.LJ) != null) {
            c1391690mD6.LIZ = true;
        }
        if (this.LIZLLL.LIZ.LJJII) {
            for (C1391680mD5 c1391680mD52 : data.LIZ) {
                if (this.LIZJ.LJJIIZI(c1391680mD52, true)) {
                    Iterator<T> it2 = c1391680mD52.LIZJ.iterator();
                    while (it2.hasNext()) {
                        ((C1391640mD1) it2.next()).LJ.LIZ = false;
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC698300RKn
    public final List<C701020RUz> p0(C1391680mD5 mode) {
        C1391680mD5 c1391680mD5LIZJ;
        Intrinsics.checkNotNullParameter(mode, "mode");
        Iterator<T> it = this.LIZJ.LJIJI(mode).iterator();
        while (it.hasNext()) {
            this.LIZJ.LJJIJIIJIL((C1391640mD1) it.next());
        }
        LIZ().LIZIZ(mode, false);
        List<C701020RUz> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C701020RUz(CKBeautyUIChangeType.NONE), new C701020RUz(CKBeautyUIChangeType.LIST_CHANGE));
        Iterator<T> it2 = this.LIZJ.LJJIIJZLJL().iterator();
        while (it2.hasNext()) {
            ((C1391680mD5) it2.next()).LJ.LIZ = false;
        }
        mode.LJ.LIZ = true;
        if (LJIIIIZZ()) {
            listMutableListOf.add(new C701020RUz(CKBeautyUIChangeType.GLOBAL_RESET_CHANGE));
        }
        this.LIZJ.LJJIII(mode, this.LIZ.LIZLLL);
        C698360RKt beautyData = getData();
        Intrinsics.checkNotNullParameter(beautyData, "beautyData");
        Iterator<T> it3 = beautyData.LIZ.iterator();
        if (it3.hasNext() && (c1391680mD5LIZJ = C1391680mD5.LIZJ((C1391680mD5) it3.next(), mode.LIZ.LIZIZ)) != null) {
            this.LIZJ.LJJIJIIJI(c1391680mD5LIZJ, true);
        }
        return listMutableListOf;
    }

    @Override // X.InterfaceC698300RKn
    public final void i0(C1391640mD1 beauty, Function1<? super List<C701020RUz>, Unit> callBack) {
        Intrinsics.checkNotNullParameter(beauty, "beauty");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        LJIIIZ(CollectionsKt__CollectionsJVMKt.listOf(beauty), callBack, false);
    }

    @Override // X.InterfaceC698300RKn
    public List<C701020RUz> Y(C1391640mD1 beauty, boolean z) {
        Intrinsics.checkNotNullParameter(beauty, "beauty");
        List<C701020RUz> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C701020RUz(CKBeautyUIChangeType.NONE), new C701020RUz(CKBeautyUIChangeType.LIST_CHANGE), new C701020RUz(CKBeautyUIChangeType.SELECT_ITEM_CHANGE));
        LIZJ().LIZ(getData(), this.LIZ.LIZLLL);
        C1391680mD5 c1391680mD5 = (C1391680mD5) CollectionsKt___CollectionsKt.firstOrNull((List) getData().LIZ);
        if (c1391680mD5 != null) {
            C1391630mD0.LJIIIZ(c1391680mD5);
        }
        C1391680mD5 c1391680mD5LJJIFFI = this.LIZJ.LJJIFFI();
        if (c1391680mD5LJJIFFI != null) {
            LIZ().LJ(this.LIZJ.LJFF(c1391680mD5LJJIFFI));
        }
        j0();
        if (LJIIIIZZ()) {
            listMutableListOf.add(new C701020RUz(CKBeautyUIChangeType.GLOBAL_RESET_CHANGE));
        }
        return listMutableListOf;
    }

    @Override // X.InterfaceC698300RKn
    public final void e0(C1391640mD1 beauty, int i) {
        Intrinsics.checkNotNullParameter(beauty, "beauty");
        if (!this.LIZJ.LJIIJ(beauty)) {
            Effect effect = beauty.LIZ;
            InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update composer error, Cant Update Nodes:effectId:");
            sb.append(effect.getEffectId());
            sb.append(",name:");
            sb.append(effect.getName());
            sb.append(",id:");
            sb.append(effect.getId());
            CKBeautyLog.LIZIZ(StringBuilderCache.release(sb));
            return;
        }
        beauty.LJ.LJII.LIZIZ = i;
        C1391980mDZ c1391980mDZLIZ = LIZ();
        c1391980mDZLIZ.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(c1391980mDZLIZ.LIZIZ.LJIJJLI(beauty));
        c1391980mDZLIZ.LIZJ.LIZJ(arrayList);
    }

    @Override // X.InterfaceC698300RKn
    public final void a0(C1391640mD1 beauty, int i) {
        C1391640mD1 c1391640mD1LIZIZ;
        Intrinsics.checkNotNullParameter(beauty, "beauty");
        if (!this.LIZJ.LJIIJ(beauty)) {
            Effect effect = beauty.LIZ;
            InterfaceC1392410mEG interfaceC1392410mEG = CKBeautyLog.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update composer error, Cant Update Nodes:effectId:");
            sb.append(effect.getEffectId());
            sb.append(",name:");
            sb.append(effect.getName());
            sb.append(",id:");
            sb.append(effect.getId());
            CKBeautyLog.LIZIZ(StringBuilderCache.release(sb));
            return;
        }
        beauty.LJ.LJII.LIZIZ = i;
        ArrayList arrayList = new ArrayList();
        List<C1392110mDm> listLIZ = beauty.LIZLLL.LIZ();
        if (listLIZ != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listLIZ) {
                if (((C1392110mDm) obj).LJI() != 0) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                C1392110mDm c1392110mDm = (C1392110mDm) it.next();
                C1391680mD5 c1391680mD5LIZJ = beauty.LIZJ(getData());
                if (c1391680mD5LIZJ != null && (c1391640mD1LIZIZ = C1391630mD0.LIZIZ(c1391680mD5LIZJ, c1392110mDm.LIZLLL())) != null) {
                    if (!c1391640mD1LIZIZ.LJIIZILJ()) {
                        c1391640mD1LIZIZ.LJ.LJII.LIZIZ = (int) (C1392210mDw.LIZ(c1392110mDm, c1392110mDm.LJI()) * (i / 100.0f));
                    }
                    arrayList.add(c1391640mD1LIZIZ);
                }
            }
        }
        LIZ().LJFF(arrayList);
    }

    @Override // X.InterfaceC698300RKn
    public final List<C701020RUz> k0(C1391640mD1 beauty, int i) {
        Intrinsics.checkNotNullParameter(beauty, "beauty");
        if (i == 0 && this.LIZLLL.LIZ.LJIIJJI) {
            beauty.LJ.LJII.LIZIZ = 0;
            LIZ().LIZJ(beauty);
        } else {
            C698400RKx c698400RKx = beauty.LJ.LJII;
            if (c698400RKx.LIZIZ != i) {
                c698400RKx.LIZIZ = i;
                C1391980mDZ c1391980mDZLIZ = LIZ();
                c1391980mDZLIZ.getClass();
                ArrayList arrayList = new ArrayList();
                arrayList.addAll(c1391980mDZLIZ.LIZIZ.LJIJJLI(beauty));
                c1391980mDZLIZ.LIZJ.LIZJ(arrayList);
            }
        }
        j0();
        List<C701020RUz> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C701020RUz(CKBeautyUIChangeType.NONE), new C701020RUz(CKBeautyUIChangeType.LIST_CHANGE));
        this.LIZJ.LJJ(beauty, this.LIZ.LIZLLL, i);
        if (beauty.LJIIIZ()) {
            C1391640mD1 c1391640mD1LJ = beauty.LJ(getData());
            if (c1391640mD1LJ != null) {
                this.LIZJ.LJIIIIZZ(c1391640mD1LJ, beauty, this.LIZ.LIZLLL);
            }
        } else {
            C1391680mD5 c1391680mD5LIZJ = beauty.LIZJ(getData());
            if (c1391680mD5LIZJ != null) {
                this.LIZJ.LJJIIJ(beauty, c1391680mD5LIZJ, this.LIZ.LIZLLL);
            }
        }
        LJI(beauty);
        if (LJIIIIZZ()) {
            listMutableListOf.add(new C701020RUz(CKBeautyUIChangeType.GLOBAL_RESET_CHANGE));
        }
        C1391680mD5 c1391680mD5LIZJ2 = beauty.LIZJ(getData());
        if (c1391680mD5LIZJ2 != null) {
            LJ().LIZIZ(c1391680mD5LIZJ2);
            Boolean bool = Boolean.FALSE;
            if (c1391680mD5LIZJ2.LJ.LIZIZ && bool != null) {
                c1391680mD5LIZJ2.LJ.LIZIZ = bool.booleanValue();
                listMutableListOf.add(new C701020RUz(CKBeautyUIChangeType.MODE_RESET_CHANGE));
            }
        }
        return listMutableListOf;
    }

    @Override // X.InterfaceC698300RKn
    public List<C701020RUz> b0(C1391640mD1 beauty, boolean z) {
        boolean z2;
        boolean z3;
        Intrinsics.checkNotNullParameter(beauty, "beauty");
        this.LIZJ.LJJIJIIJIL(beauty);
        C1391680mD5 c1391680mD5LIZJ = beauty.LIZJ(getData());
        if (c1391680mD5LIZJ != null && !this.LIZJ.LJJIIZI(c1391680mD5LIZJ, true)) {
            Iterator<T> it = c1391680mD5LIZJ.LIZJ.iterator();
            while (it.hasNext()) {
                ((C1391640mD1) it.next()).LJ.LIZIZ = true;
            }
            this.LIZJ.LJJIJIIJI(c1391680mD5LIZJ, true);
            Iterator<T> it2 = this.LIZJ.LJII().iterator();
            while (it2.hasNext()) {
                this.LIZJ.LJJIJIIJIL((C1391640mD1) it2.next());
            }
            LIZ().LIZIZ(c1391680mD5LIZJ, false);
        }
        if (z) {
            if (beauty.LJIIIZ()) {
                LIZ().LIZ(beauty);
                j0();
            }
            if (beauty.LJ.LJIIIIZZ != ItemBeautyDownloadState.DOWNLOADED) {
                LJII();
            }
        }
        List<C701020RUz> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C701020RUz(CKBeautyUIChangeType.NONE), new C701020RUz(CKBeautyUIChangeType.LIST_CHANGE), new C701020RUz(CKBeautyUIChangeType.SELECT_ITEM_CHANGE));
        if (beauty.LJIIIZ()) {
            C1391640mD1 c1391640mD1LJ = beauty.LJ(getData());
            if (c1391640mD1LJ != null) {
                for (C1391640mD1 c1391640mD1 : c1391640mD1LJ.LIZJ) {
                    C1391540mCr c1391540mCr = c1391640mD1.LJ;
                    if (Intrinsics.areEqual(c1391640mD1.LJI(), beauty.LJI()) && c1391640mD1.LIZ()) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    c1391540mCr.LIZ = z3;
                }
                C1391680mD5 c1391680mD5LIZJ2 = beauty.LIZJ(getData());
                if (c1391680mD5LIZJ2 != null) {
                    Iterator<T> it3 = c1391680mD5LIZJ2.LIZJ.iterator();
                    while (it3.hasNext()) {
                        ((C1391640mD1) it3.next()).LJ.LIZ = false;
                    }
                    this.LIZJ.LJJIIJ(null, c1391680mD5LIZJ2, this.LIZ.LIZLLL);
                }
                this.LIZJ.LJIIIIZZ(c1391640mD1LJ, beauty, this.LIZ.LIZLLL);
            }
            LJI(beauty);
        } else {
            C1391680mD5 c1391680mD5LIZJ3 = beauty.LIZJ(getData());
            if (c1391680mD5LIZJ3 != null) {
                for (C1391640mD1 c1391640mD12 : c1391680mD5LIZJ3.LIZJ) {
                    C1391540mCr c1391540mCr2 = c1391640mD12.LJ;
                    if (Intrinsics.areEqual(c1391640mD12.LJI(), beauty.LJI()) && c1391640mD12.LIZ()) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    c1391540mCr2.LIZ = z2;
                }
                this.LIZJ.LJJIIJ(beauty, c1391680mD5LIZJ3, this.LIZ.LIZLLL);
            }
        }
        if (beauty.LJIIJJI()) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        if (LJIIIIZZ()) {
            listMutableListOf.add(new C701020RUz(CKBeautyUIChangeType.GLOBAL_RESET_CHANGE));
        }
        return listMutableListOf;
    }

    @Override // X.InterfaceC698300RKn
    public final List<C701020RUz> d0(C1391640mD1 beauty, int i) {
        C1391680mD5 c1391680mD5;
        List<C1391640mD1> list;
        Object next;
        C1391640mD1 c1391640mD1LIZIZ;
        Intrinsics.checkNotNullParameter(beauty, "beauty");
        beauty.LJ.LJII.LIZIZ = i;
        ArrayList arrayList = new ArrayList();
        List<C1392110mDm> listLIZ = beauty.LIZLLL.LIZ();
        boolean z = true;
        if (listLIZ != null) {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listLIZ) {
                if (((C1392110mDm) obj).LJI() != 0) {
                    arrayList2.add(obj);
                }
            }
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                C1392110mDm c1392110mDm = (C1392110mDm) it.next();
                C1391680mD5 c1391680mD5LIZJ = beauty.LIZJ(getData());
                if (c1391680mD5LIZJ != null && (c1391640mD1LIZIZ = C1391630mD0.LIZIZ(c1391680mD5LIZJ, c1392110mDm.LIZLLL())) != null) {
                    if (!c1391640mD1LIZIZ.LJIIZILJ()) {
                        c1391640mD1LIZIZ.LJ.LJII.LIZIZ = (int) (C1392210mDw.LIZ(c1392110mDm, c1392110mDm.LJI()) * (i / 100.0f));
                        LJI(c1391640mD1LIZIZ);
                    }
                    arrayList.add(c1391640mD1LIZIZ);
                    this.LIZJ.LJJ(c1391640mD1LIZIZ, this.LIZ.LIZLLL, c1391640mD1LIZIZ.LJ.LJII.LIZIZ);
                }
            }
        }
        LIZ().LJFF(arrayList);
        j0();
        List<C701020RUz> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new C701020RUz(CKBeautyUIChangeType.NONE), new C701020RUz(CKBeautyUIChangeType.LIST_CHANGE));
        if (beauty.LJIIIZ()) {
            C1391640mD1 c1391640mD1LJ = beauty.LJ(getData());
            if (c1391640mD1LJ != null) {
                this.LIZJ.LJIIIIZZ(c1391640mD1LJ, beauty, this.LIZ.LIZLLL);
            }
        } else {
            C1391680mD5 c1391680mD5LIZJ2 = beauty.LIZJ(getData());
            if (c1391680mD5LIZJ2 != null) {
                this.LIZJ.LJJIIJ(beauty, c1391680mD5LIZJ2, this.LIZ.LIZLLL);
            }
        }
        LJI(beauty);
        if (beauty.LJIIIZ() && (c1391680mD5 = (C1391680mD5) CollectionsKt___CollectionsKt.firstOrNull((List) getData().LIZ)) != null && (list = c1391680mD5.LIZJ) != null) {
            Iterator<T> it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    C1391640mD1 c1391640mD1 = (C1391640mD1) next;
                    if (c1391640mD1.LJIIZILJ() && Intrinsics.areEqual(c1391640mD1.LJIIIIZZ(), beauty.LJIIIIZZ())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C1391640mD1 c1391640mD12 = (C1391640mD1) next;
            if (c1391640mD12 != null) {
                C1391540mCr c1391540mCr = c1391640mD12.LJ;
                C1391540mCr c1391540mCr2 = beauty.LJ;
                if (!c1391540mCr2.LIZ || c1391540mCr2.LJII.LIZIZ == 0) {
                    z = false;
                }
                c1391540mCr.LJ = z;
            }
        }
        if (LJIIIIZZ()) {
            listMutableListOf.add(new C701020RUz(CKBeautyUIChangeType.GLOBAL_RESET_CHANGE));
        }
        C1391680mD5 c1391680mD5LIZJ3 = beauty.LIZJ(getData());
        if (c1391680mD5LIZJ3 != null) {
            LJ().LIZIZ(c1391680mD5LIZJ3);
            Boolean bool = Boolean.FALSE;
            if (c1391680mD5LIZJ3.LJ.LIZIZ && bool != null) {
                c1391680mD5LIZJ3.LJ.LIZIZ = bool.booleanValue();
                listMutableListOf.add(new C701020RUz(CKBeautyUIChangeType.MODE_RESET_CHANGE));
            }
        }
        return listMutableListOf;
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x016d  */
    @Override // X.InterfaceC698300RKn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void l0(X.C1391640mD1 r15, int r16) {
        /*
            Method dump skipped, instructions count: 380
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.business.CKBeautyBusinessManagerImpl.l0(X.0mD1, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:123:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0085  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x008d  */
    @Override // X.InterfaceC698300RKn
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.util.List<X.C701020RUz> n0(X.C1391640mD1 r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 1047
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.business.CKBeautyBusinessManagerImpl.n0(X.0mD1, boolean):java.util.List");
    }

    public final void LJIIIZ(final List<C1391640mD1> beauties, Function1<? super List<C701020RUz>, Unit> function1, boolean z) {
        final ALambdaS239S0300000_16 aLambdaS239S0300000_16 = new ALambdaS239S0300000_16(this, (CKBeautyBusinessManagerImpl) function1, (Function1<? super List<C701020RUz>, Unit>) new Ref.BooleanRef(), (Ref.BooleanRef) 18);
        if (this.LIZLLL.LIZ.LJJII) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : beauties) {
                if (!((C1391640mD1) obj).LJIIZILJ()) {
                    arrayList.add(obj);
                }
            }
            beauties = arrayList;
        }
        if (z) {
            C1391980mDZ c1391980mDZLIZ = LIZ();
            c1391980mDZLIZ.getClass();
            Intrinsics.checkNotNullParameter(beauties, "beauties");
            ArrayList arrayList2 = new ArrayList();
            Iterator<T> it = beauties.iterator();
            while (it.hasNext()) {
                arrayList2.addAll(c1391980mDZLIZ.LIZIZ.LJIJJ((C1391640mD1) it.next()));
            }
            c1391980mDZLIZ.LIZJ.LIZLLL(arrayList2, new Function1<Map<String, ? extends Boolean>, Unit>() { // from class: com.ss.android.ugc.aweme.business.CKBeautyComposerBusiness$checkComposerNodesExclusionSync$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends Boolean> map) {
                    Map<String, ? extends Boolean> map2 = map;
                    Intrinsics.checkNotNullParameter(map2, "map");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    List<C1391640mD1> list = beauties;
                    for (Map.Entry<String, ? extends Boolean> entry : map2.entrySet()) {
                        String key = entry.getKey();
                        boolean zBooleanValue = entry.getValue().booleanValue();
                        Iterator<T> it2 = list.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                Object next = it2.next();
                                if (Intrinsics.areEqual(((C1391640mD1) next).LJI(), key)) {
                                    if (next != null) {
                                        linkedHashMap.put(next, Boolean.valueOf(zBooleanValue));
                                    }
                                }
                            }
                        }
                    }
                    aLambdaS239S0300000_16.invoke(linkedHashMap);
                    return Unit.INSTANCE;
                }
            });
            return;
        }
        C1391980mDZ c1391980mDZLIZ2 = LIZ();
        c1391980mDZLIZ2.getClass();
        Intrinsics.checkNotNullParameter(beauties, "beauties");
        ArrayList arrayList3 = new ArrayList();
        Iterator<T> it2 = beauties.iterator();
        while (it2.hasNext()) {
            arrayList3.addAll(c1391980mDZLIZ2.LIZIZ.LJIJJLI((C1391640mD1) it2.next()));
        }
        c1391980mDZLIZ2.LIZJ.LIZIZ(arrayList3, new Function1<Map<String, ? extends Boolean>, Unit>() { // from class: com.ss.android.ugc.aweme.business.CKBeautyComposerBusiness$checkComposerNodesExclusion$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Map<String, ? extends Boolean> map) {
                Map<String, ? extends Boolean> map2 = map;
                Intrinsics.checkNotNullParameter(map2, "map");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                List<C1391640mD1> list = beauties;
                for (Map.Entry<String, ? extends Boolean> entry : map2.entrySet()) {
                    String key = entry.getKey();
                    boolean zBooleanValue = entry.getValue().booleanValue();
                    Iterator<T> it3 = list.iterator();
                    while (true) {
                        if (it3.hasNext()) {
                            Object next = it3.next();
                            if (Intrinsics.areEqual(((C1391640mD1) next).LJI(), key)) {
                                if (next != null) {
                                    linkedHashMap.put(next, Boolean.valueOf(zBooleanValue));
                                }
                            }
                        }
                    }
                }
                aLambdaS239S0300000_16.invoke(linkedHashMap);
                return Unit.INSTANCE;
            }
        });
    }

    public CKBeautyBusinessManagerImpl(CKBeautyContextImpl beautyContext, DefaultBeautyEffectDataImpl effectApi, C1392030mDe beautySource, C0RSN beautyConfig) {
        Intrinsics.checkNotNullParameter(beautyContext, "beautyContext");
        Intrinsics.checkNotNullParameter(effectApi, "effectApi");
        Intrinsics.checkNotNullParameter(beautySource, "beautySource");
        Intrinsics.checkNotNullParameter(beautyConfig, "beautyConfig");
        this.LIZ = beautyContext;
        this.LIZIZ = effectApi;
        this.LIZJ = beautySource;
        this.LIZLLL = beautyConfig;
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 138));
        this.LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 142));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 139));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 140));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS860S0100000_29(this, 141));
        BeautyCategoryGender beautyCategoryGender = BeautyCategoryGender.FEMALE;
        BeautyCategoryGender beautyCategoryGenderLJJIJLIJ = beautySource.LJJIJLIJ(beautyCategoryGender);
        beautyContext.LJ((!(beautyCategoryGenderLJJIJLIJ == beautyCategoryGender || beautyCategoryGenderLJJIJLIJ == BeautyCategoryGender.MALE) || beautyCategoryGenderLJJIJLIJ == null) ? beautyConfig.LIZ.LJI : beautyCategoryGenderLJJIJLIJ);
    }
}
