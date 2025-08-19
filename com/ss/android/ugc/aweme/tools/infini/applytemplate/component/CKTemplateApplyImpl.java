package com.ss.android.ugc.aweme.tools.infini.applytemplate.component;

import X.AbstractC771430U7u;
import X.C0U72;
import X.C0U79;
import X.C545170LJo;
import X.C771070U6k;
import X.C771150U6s;
import X.C771410U7s;
import X.C771420U7t;
import X.InterfaceC422920GbP;
import X.InterfaceC730710Seg;
import X.InterfaceC771450U7w;
import Y.AComparatorS71S0000000_18;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.creationkit.jni.NPPreprocessParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewApi;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.ALambdaS543S0200000_18;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class CKTemplateApplyImpl implements C0U72 {
    public final LifecycleOwner LIZ;
    public final Function1<String, Unit> LIZIZ;
    public final CreationData LIZJ;
    public final InfiniWindowsPreviewApi LIZLLL;
    public final InterfaceC730710Seg LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;

    public final C0U79 LIZ() {
        return (C0U79) this.LJIIIZ.getValue();
    }

    @Override // X.C0U72
    public final void Ye() {
        ((LinkedHashMap) ((C771420U7t) this.LJIIJ.getValue()).LIZLLL).clear();
    }

    @Override // X.C0U72
    public final NPPreprocessParams Db(String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        C771420U7t c771420U7t = (C771420U7t) this.LJIIJ.getValue();
        c771420U7t.getClass();
        AbstractC771430U7u abstractC771430U7u = (AbstractC771430U7u) ((LinkedHashMap) c771420U7t.LIZLLL).getOrDefault(uuid, null);
        if (abstractC771430U7u == null) {
            return null;
        }
        return abstractC771430U7u.LIZIZ();
    }

    @Override // X.C0U72
    public final void G8(C771070U6k config) {
        Intrinsics.checkNotNullParameter(config, "config");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("------ ck removeTemplate ");
        sb.append(C771150U6s.LIZIZ(config.LIZIZ));
        C545170LJo.LIZ(StringBuilderCache.release(sb));
        LIZ().LIZIZ(config);
        LIZ().LJFF(config, ((C771420U7t) this.LJIIJ.getValue()).LIZIZ(config));
    }

    @Override // X.C0U72
    public final void Xe(C771410U7s config) {
        Intrinsics.checkNotNullParameter(config, "config");
        InterfaceC730710Seg interfaceC730710Seg = this.LJ;
        if (interfaceC730710Seg != null) {
            interfaceC730710Seg.LJJIJLIJ();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("------ ck applyTemplate ");
        sb.append(C771150U6s.LIZIZ(config.LIZJ));
        C545170LJo.LIZ(StringBuilderCache.release(sb));
        ((InterfaceC422920GbP) this.LJIIIIZZ.getValue()).LIZ(config.LIZJ, config.LIZIZ, new ALambdaS543S0200000_18(this, config, 41), new ALambdaS491S0200000_18(this, config, 125));
    }

    @Override // X.C0U72
    public final void l3(List<? extends InterfaceC771450U7w> handlers) {
        Intrinsics.checkNotNullParameter(handlers, "handlers");
        ((List) this.LJFF.getValue()).addAll(handlers);
        List list = (List) this.LJI.getValue();
        list.clear();
        list.addAll((List) this.LJFF.getValue());
        if (list.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(list, new AComparatorS71S0000000_18(7));
        }
        StringBuilder sb = new StringBuilder("applySortHandlers: ");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC771450U7w) it.next()).getScene().LIZ);
        }
        sb.append(arrayList);
        C545170LJo.LIZ(sb.toString());
        List list2 = (List) this.LJII.getValue();
        list2.clear();
        list2.addAll((List) this.LJFF.getValue());
        if (list2.size() > 1) {
            CollectionsKt__MutableCollectionsJVMKt.sortWith(list2, new AComparatorS71S0000000_18(8));
        }
        StringBuilder sb2 = new StringBuilder("removeSortHandlers: ");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
        Iterator it2 = list2.iterator();
        while (it2.hasNext()) {
            arrayList2.add(((InterfaceC771450U7w) it2.next()).getScene().LIZ);
        }
        sb2.append(arrayList2);
        C545170LJo.LIZ(sb2.toString());
    }

    public CKTemplateApplyImpl(CKTemplateApplyComponent lifeOwner, Function1 toastFun, CreationData creationData, InfiniWindowsPreviewApi infiniWindowsPreviewApi, InterfaceC730710Seg interfaceC730710Seg) {
        Intrinsics.checkNotNullParameter(lifeOwner, "lifeOwner");
        Intrinsics.checkNotNullParameter(toastFun, "toastFun");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(infiniWindowsPreviewApi, "infiniWindowsPreviewApi");
        this.LIZ = lifeOwner;
        this.LIZIZ = toastFun;
        this.LIZJ = creationData;
        this.LIZLLL = infiniWindowsPreviewApi;
        this.LJ = interfaceC730710Seg;
        this.LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(521));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(520));
        this.LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(522));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(733));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 416));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 415));
    }
}
