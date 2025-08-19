package kotlin.jvm.internal;

import X.C0U52;
import X.C0U5C;
import X.C1373030lj0;
import X.C1G59;
import X.C693630R2o;
import X.C731310Sfe;
import X.C767190TwQ;
import X.C770610U4q;
import X.C771820U9h;
import X.InterfaceC741680SwN;
import X.InterfaceC760660Tlt;
import com.ss.android.ugc.aweme.log.ToolsLogBusiness;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.model.NewTemplateViewModel;
import com.ss.android.ugc.aweme.shortvideo.edit.newcover.model.RecentUseViewModel;
import com.ss.android.ugc.aweme.tools.infini.core.window.InfiniWindowsPreviewComponent;
import com.ss.android.ugc.aweme.tools.infini.settings.EnableChangeUIPermanentSequence;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.CancellableContinuation;

/* loaded from: classes11.dex */
public class ALambdaS24S0310000_18 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public boolean z3;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS24S0310000_18 aLambdaS24S0310000_18, Object obj) {
        C771820U9h setState = (C771820U9h) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C771820U9h.LIZ(setState, null, null, null, null, null, null, new C693630R2o(new Triple(Integer.valueOf(((Ref.IntRef) aLambdaS24S0310000_18.l2).element), Integer.valueOf(((Ref.IntRef) aLambdaS24S0310000_18.l1).element), Integer.valueOf(((Ref.IntRef) aLambdaS24S0310000_18.l0).element))), null, null, null, new C693630R2o(Boolean.valueOf(aLambdaS24S0310000_18.z3)), null, null, 28415);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS24S0310000_18 aLambdaS24S0310000_18, Object obj) {
        LinkedHashSet linkedHashSet;
        C770610U4q c770610U4q;
        LinkedHashMap<C0U5C, List<C0U52>> linkedHashMap;
        C770610U4q c770610U4q2;
        LinkedHashMap<C0U5C, List<C0U52>> linkedHashMap2;
        if (((Unit) obj) != null) {
            if (((RecentUseViewModel) aLambdaS24S0310000_18.l2).a == null) {
                CancellableContinuation cancellableContinuation = (CancellableContinuation) aLambdaS24S0310000_18.l0;
                List listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                Result.m1866constructorimpl(listEmptyList);
                cancellableContinuation.resumeWith(listEmptyList);
            } else {
                if (aLambdaS24S0310000_18.z3) {
                    linkedHashSet = new LinkedHashSet();
                    NewTemplateViewModel newTemplateViewModel = ((RecentUseViewModel) aLambdaS24S0310000_18.l2).a;
                    if (newTemplateViewModel != null && (c770610U4q2 = newTemplateViewModel.i) != null && (linkedHashMap2 = c770610U4q2.LIZIZ) != null) {
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        for (Map.Entry<C0U5C, List<C0U52>> entry : linkedHashMap2.entrySet()) {
                            if (Intrinsics.areEqual(entry.getKey().LIZJ(), Boolean.FALSE)) {
                                linkedHashMap3.put(entry.getKey(), entry.getValue());
                            }
                        }
                        List list = (List) aLambdaS24S0310000_18.l1;
                        Iterator it = linkedHashMap3.entrySet().iterator();
                        while (it.hasNext()) {
                            int i = 0;
                            for (Object obj2 : CollectionsKt___CollectionsKt.toList((Iterable) ((Map.Entry) it.next()).getValue())) {
                                if (list.contains(obj2) || !linkedHashSet.add(obj2) || (i = i + 1) < 2) {
                                }
                            }
                        }
                    }
                } else {
                    linkedHashSet = new LinkedHashSet();
                    NewTemplateViewModel newTemplateViewModel2 = ((RecentUseViewModel) aLambdaS24S0310000_18.l2).a;
                    if (newTemplateViewModel2 != null && (c770610U4q = newTemplateViewModel2.i) != null && (linkedHashMap = c770610U4q.LIZJ) != null) {
                        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                        for (Map.Entry<C0U5C, List<C0U52>> entry2 : linkedHashMap.entrySet()) {
                            if (Intrinsics.areEqual(entry2.getKey().LIZJ(), Boolean.FALSE)) {
                                linkedHashMap4.put(entry2.getKey(), entry2.getValue());
                            }
                        }
                        List list2 = (List) aLambdaS24S0310000_18.l1;
                        Iterator it2 = linkedHashMap4.entrySet().iterator();
                        while (it2.hasNext()) {
                            int i2 = 0;
                            for (Object obj3 : CollectionsKt___CollectionsKt.toList((Iterable) ((Map.Entry) it2.next()).getValue())) {
                                if (list2.contains(obj3) || !linkedHashSet.add(obj3) || (i2 = i2 + 1) < 2) {
                                }
                            }
                        }
                    }
                }
                CancellableContinuation cancellableContinuation2 = (CancellableContinuation) aLambdaS24S0310000_18.l0;
                List list3 = CollectionsKt___CollectionsKt.toList(linkedHashSet);
                Result.m1866constructorimpl(list3);
                cancellableContinuation2.resumeWith(list3);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS24S0310000_18 aLambdaS24S0310000_18, Object obj) {
        C731310Sfe it = (C731310Sfe) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!it.LIZIZ) {
            if (((InfiniWindowsPreviewComponent) aLambdaS24S0310000_18.l2).b1.isEmpty() && ((C767190TwQ) aLambdaS24S0310000_18.l0).LJIILL) {
                ((InfiniWindowsPreviewComponent) aLambdaS24S0310000_18.l2).mj(C1373030lj0.LIZIZ);
            }
            ToolsLogBusiness.InfiniFramework infiniFramework = ToolsLogBusiness.InfiniFramework.LIZIZ;
            HashSet<String> hashSet = ((InfiniWindowsPreviewComponent) aLambdaS24S0310000_18.l2).b1;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet, 10));
            Iterator<String> it2 = hashSet.iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next());
            }
            arrayList.toString();
            C1G59.LJ(infiniFramework);
        } else {
            if (((InfiniWindowsPreviewComponent) aLambdaS24S0310000_18.l2).V0.isEmpty()) {
                ((InfiniWindowsPreviewComponent) aLambdaS24S0310000_18.l2).rW(C1373030lj0.LIZIZ);
            }
            if (aLambdaS24S0310000_18.z3) {
                ((InfiniWindowsPreviewComponent) aLambdaS24S0310000_18.l2).u1.LJI(TuplesKt.to(Boolean.TRUE, ((C767190TwQ) aLambdaS24S0310000_18.l0).LJ));
            }
            ToolsLogBusiness.InfiniFramework infiniFramework2 = ToolsLogBusiness.InfiniFramework.LIZIZ;
            HashSet<String> hashSet2 = ((InfiniWindowsPreviewComponent) aLambdaS24S0310000_18.l2).V0;
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(hashSet2, 10));
            Iterator<String> it3 = hashSet2.iterator();
            while (it3.hasNext()) {
                arrayList2.add(it3.next());
            }
            arrayList2.toString();
            C1G59.LJ(infiniFramework2);
        }
        ((InfiniWindowsPreviewComponent) aLambdaS24S0310000_18.l2).g1.LJI(new Pair<>((InterfaceC741680SwN) aLambdaS24S0310000_18.l1, it));
        InfiniWindowsPreviewComponent infiniWindowsPreviewComponent = (InfiniWindowsPreviewComponent) aLambdaS24S0310000_18.l2;
        InterfaceC760660Tlt interfaceC760660Tlt = (InterfaceC760660Tlt) infiniWindowsPreviewComponent.e.getValue(infiniWindowsPreviewComponent, InfiniWindowsPreviewComponent.G3[1]);
        if (interfaceC760660Tlt != null) {
            interfaceC760660Tlt.rp("windowPreview", true);
        }
        if (((Boolean) EnableChangeUIPermanentSequence.LIZ.getValue()).booleanValue() && !it.LIZIZ && aLambdaS24S0310000_18.z3) {
            ((InfiniWindowsPreviewComponent) aLambdaS24S0310000_18.l2).u1.LJI(TuplesKt.to(Boolean.FALSE, ((C767190TwQ) aLambdaS24S0310000_18.l0).LJ));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS24S0310000_18(RecentUseViewModel recentUseViewModel, RecentUseViewModel recentUseViewModel2, CancellableContinuation<? super List<C0U52>> cancellableContinuation, boolean z, List<C0U52> list) {
        super(1);
        this.$t = list;
        this.l2 = recentUseViewModel;
        this.l0 = recentUseViewModel2;
        this.z3 = cancellableContinuation;
        this.l1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0310000_18(InfiniWindowsPreviewComponent infiniWindowsPreviewComponent, C767190TwQ c767190TwQ, boolean z, InterfaceC741680SwN interfaceC741680SwN, int i) {
        super(1);
        this.$t = i;
        this.l2 = infiniWindowsPreviewComponent;
        this.l0 = c767190TwQ;
        this.z3 = z;
        this.l1 = interfaceC741680SwN;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0310000_18(Ref.IntRef intRef, Ref.IntRef intRef2, Ref.IntRef intRef3, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l2 = intRef;
        this.l1 = intRef2;
        this.l0 = intRef3;
        this.z3 = z;
    }
}
