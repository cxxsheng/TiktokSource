package com.ss.android.ugc.aweme.helper.ambient;

import X.C03OF;
import X.C0Z8X;
import X.C0ZIX;
import X.C1177660gdt;
import X.C1177680gdv;
import X.C1177920geJ;
import X.C860140Xhx;
import X.InterfaceC1177720gdz;
import X.InterfaceC1177910geI;
import Y.AUListenerS211S0100000_26;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.os.Handler;
import android.os.Message;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.discover.absettings.SearchAmbientRefactorAB;
import com.ss.android.ugc.aweme.discover.commodity.experiment.ECSearchAmbientOptAB;
import com.ss.android.ugc.aweme.framework.tab.TabFeedModel;
import com.ss.android.ugc.aweme.helper.ambient.PropertyManager;
import com.ss.android.ugc.aweme.helper.ambient.appbar.GuideSearchAmbientHelper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes20.dex */
public final class PropertyManager extends ViewModel implements WeakHandler.IHandler {
    public static final /* synthetic */ int v = 0;
    public WeakReference<FragmentActivity> a;
    public InterfaceC1177910geI b;
    public boolean c;
    public final Set<InterfaceC1177720gdz<?>> d = new HashSet();
    public C1177660gdt e = new C1177660gdt(5, 12);
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;
    public final Lazy j;
    public boolean k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public TabInfo f10352m;
    public final Lazy n;
    public final Lazy o;
    public final Lazy p;
    public final Lazy q;
    public final Lazy r;
    public final Lazy s;

    /* renamed from: t, reason: collision with root package name */
    public Animator f10353t;
    public final Lazy u;

    public final FragmentActivity Zk1() {
        WeakReference<FragmentActivity> weakReference = this.a;
        if (weakReference != null) {
            return weakReference.get();
        }
        return null;
    }

    public final List<C1177680gdv> bl1() {
        return (List) this.r.getValue();
    }

    public final Map<String, Map<Integer, Boolean>> cl1() {
        return (Map) this.s.getValue();
    }

    public final void reset() {
        boolean z;
        if (!C860140Xhx.LIZ() && !C0ZIX.LIZ(Zk1())) {
            z = false;
        } else {
            z = true;
        }
        jl1(0.0f, 8, z, null);
    }

    public PropertyManager() {
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS857S0100000_26(this, 316));
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS857S0100000_26(this, 315));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS857S0100000_26(this, 313));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS857S0100000_26(this, 314));
        this.j = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS857S0100000_26(this, 311));
        this.f10352m = new TabInfo(0, false, false, false);
        this.n = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS857S0100000_26(this, 318));
        this.o = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS857S0100000_26(this, 317));
        this.p = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS857S0100000_26(this, 319));
        this.q = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS305S0000000_9.get$arr$(246));
        this.r = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) AFLambdaS324S0000000_26.get$arr$(379));
        this.s = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, new Function0<Map<String, Map<Integer, Boolean>>>() { // from class: com.ss.android.ugc.aweme.helper.ambient.PropertyManager$tabSourceMaps$2
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Map<String, Map<Integer, Boolean>> invoke() {
                return new LinkedHashMap();
            }
        });
        this.u = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS857S0100000_26(this, 312));
    }

    public final <T> void fl1(InterfaceC1177720gdz<T> interfaceC1177720gdz) {
        if (interfaceC1177720gdz != null && ((HashSet) this.d).remove(interfaceC1177720gdz)) {
            ECSearchAmbientOptAB.LIZ.getClass();
            if (ECSearchAmbientOptAB.LIZIZ || SearchAmbientRefactorAB.LIZ()) {
                interfaceC1177720gdz.LIZ(10);
            }
            interfaceC1177720gdz.LIZIZ(interfaceC1177720gdz.LJI());
        }
    }

    public final void gl1(C1177680gdv c1177680gdv) {
        Message messageObtainMessage = ((Handler) this.u.getValue()).obtainMessage(0, c1177680gdv);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        C1177660gdt c1177660gdt = c1177680gdv.LIZ;
        if (c1177660gdt != null && c1177660gdt.LIZJ) {
            C1177660gdt c1177660gdt2 = null;
            Object obj = messageObtainMessage.obj;
            if (obj instanceof C1177680gdv) {
                C1177680gdv c1177680gdv2 = (C1177680gdv) obj;
                if (c1177680gdv2.LIZ != null) {
                    C1177680gdv c1177680gdv3 = (C1177680gdv) CollectionsKt___CollectionsKt.lastOrNull((List) bl1());
                    if (c1177680gdv3 != null) {
                        c1177660gdt2 = c1177680gdv3.LIZ;
                    }
                    if (Intrinsics.areEqual(c1177660gdt2, c1177680gdv2.LIZ)) {
                        return;
                    }
                }
                C1177660gdt c1177660gdt3 = c1177680gdv2.LIZ;
                if (c1177660gdt3 == null) {
                    c1177660gdt3 = this.e;
                }
                if (!el1(c1177660gdt3, c1177680gdv2.LIZIZ, c1177680gdv2.LIZJ)) {
                    return;
                }
                this.e = c1177660gdt3;
                return;
            }
            return;
        }
        ((Handler) this.u.getValue()).sendMessage(messageObtainMessage);
    }

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Integer numValueOf;
        boolean zIsEmpty;
        C1177660gdt c1177660gdt = null;
        if (message != null && (numValueOf = Integer.valueOf(message.what)) != null) {
            if (numValueOf.intValue() == 0) {
                Object obj = message.obj;
                if (obj instanceof C1177680gdv) {
                    C1177680gdv c1177680gdv = (C1177680gdv) obj;
                    if (c1177680gdv.LIZ != null) {
                        C1177680gdv c1177680gdv2 = (C1177680gdv) CollectionsKt___CollectionsKt.lastOrNull((List) bl1());
                        if (c1177680gdv2 != null) {
                            c1177660gdt = c1177680gdv2.LIZ;
                        }
                        if (Intrinsics.areEqual(c1177660gdt, c1177680gdv.LIZ)) {
                            return;
                        }
                    }
                    bl1().add(c1177680gdv);
                    if (bl1().isEmpty()) {
                        return;
                    }
                    ((Handler) this.u.getValue()).sendEmptyMessage(1);
                    return;
                }
                return;
            }
            if (numValueOf.intValue() != 1) {
                return;
            }
            if (this.c) {
                zIsEmpty = bl1().isEmpty();
            } else {
                this.c = true;
                if (!bl1().isEmpty()) {
                    C1177680gdv c1177680gdvRemove = bl1().remove(0);
                    C1177660gdt c1177660gdt2 = c1177680gdvRemove.LIZ;
                    if (c1177660gdt2 == null) {
                        c1177660gdt2 = this.e;
                    }
                    if (el1(c1177660gdt2, c1177680gdvRemove.LIZIZ, c1177680gdvRemove.LIZJ)) {
                        this.e = c1177660gdt2;
                    }
                }
                this.c = false;
                zIsEmpty = bl1().isEmpty();
            }
            if (!(!zIsEmpty) || bl1().isEmpty()) {
                return;
            }
            ((Handler) this.u.getValue()).sendEmptyMessage(1);
        }
    }

    public final boolean il1(C1177660gdt c1177660gdt) {
        String str;
        boolean z;
        Boolean bool;
        Set<Map.Entry<Integer, Boolean>> setEntrySet;
        int i;
        boolean z2;
        Set<Map.Entry<Integer, Boolean>> setEntrySet2;
        TabFeedModel tabFeedModel = this.f10352m.LJ;
        if (tabFeedModel == null || (str = tabFeedModel.tabType) == null) {
            str = "";
        }
        if (cl1().get(str) == null) {
            cl1().put(str, new LinkedHashMap());
        }
        Map<Integer, Boolean> map = cl1().get(str);
        if (map != null && (setEntrySet2 = map.entrySet()) != null) {
            Iterator<T> it = setEntrySet2.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("before：：statusMap: tabType:");
                sb.append(str);
                sb.append("  source: ");
                sb.append(((Number) entry.getKey()).intValue());
                sb.append("; allow show ambient: ");
                sb.append(((Boolean) entry.getValue()).booleanValue());
                C1177920geJ.LIZ(StringBuilderCache.release(sb));
            }
        }
        if (SearchAmbientRefactorAB.LIZ() && ((i = c1177660gdt.LIZIZ) == 0 || i == 3)) {
            Iterator<T> it2 = cl1().values().iterator();
            while (it2.hasNext()) {
                Map map2 = (Map) it2.next();
                Integer numValueOf = Integer.valueOf(c1177660gdt.LIZIZ);
                if (c1177660gdt.LIZ == 0.0f) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                map2.put(numValueOf, Boolean.valueOf(!z2));
            }
        } else {
            Map<Integer, Boolean> map3 = cl1().get(str);
            if (map3 != null) {
                Integer numValueOf2 = Integer.valueOf(c1177660gdt.LIZIZ);
                if (c1177660gdt.LIZ == 0.0f) {
                    z = true;
                } else {
                    z = false;
                }
                map3.put(numValueOf2, Boolean.valueOf(!z));
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("updateStatusMap: tabType:");
        sb2.append(str);
        sb2.append(" source: ");
        sb2.append(c1177660gdt.LIZIZ);
        sb2.append("; allow show ambient: ");
        Map<Integer, Boolean> map4 = cl1().get(str);
        Set<Map.Entry<Integer, Boolean>> setEntrySet3 = null;
        if (map4 != null) {
            bool = map4.get(Integer.valueOf(c1177660gdt.LIZIZ));
        } else {
            bool = null;
        }
        sb2.append(bool);
        C1177920geJ.LIZIZ(StringBuilderCache.release(sb2));
        Map<Integer, Boolean> map5 = cl1().get(str);
        if (map5 != null && (setEntrySet = map5.entrySet()) != null) {
            Iterator<T> it3 = setEntrySet.iterator();
            while (it3.hasNext()) {
                Map.Entry entry2 = (Map.Entry) it3.next();
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("statusMap: tabType:");
                sb3.append(str);
                sb3.append("  source: ");
                sb3.append(((Number) entry2.getKey()).intValue());
                sb3.append("; allow show ambient: ");
                sb3.append(((Boolean) entry2.getValue()).booleanValue());
                C1177920geJ.LIZ(StringBuilderCache.release(sb3));
            }
        }
        Map<Integer, Boolean> map6 = cl1().get(str);
        if (map6 != null) {
            setEntrySet3 = map6.entrySet();
        }
        Intrinsics.checkNotNull(setEntrySet3);
        Iterator<Map.Entry<Integer, Boolean>> it4 = setEntrySet3.iterator();
        while (it4.hasNext()) {
            if (!it4.next().getValue().booleanValue()) {
                return false;
            }
        }
        return true;
    }

    public static void hl1(boolean z, InterfaceC1177720gdz... propertyHolders) {
        Intrinsics.checkNotNullParameter(propertyHolders, "propertyHolders");
        for (InterfaceC1177720gdz interfaceC1177720gdz : propertyHolders) {
            if (interfaceC1177720gdz != null) {
                interfaceC1177720gdz.LJFF(z);
            }
        }
    }

    public final <C extends ViewModel> void al1(Class<C> cls, Function2<? super FragmentActivity, ? super C, Unit> function2) {
        FragmentActivity fragmentActivityZk1 = Zk1();
        if (fragmentActivityZk1 == null) {
            return;
        }
        function2.invoke(fragmentActivityZk1, ViewModelProviders.of(fragmentActivityZk1).get(cls));
    }

    public static void dl1(InterfaceC1177720gdz interfaceC1177720gdz, C1177660gdt c1177660gdt) {
        Object objLJI;
        if (interfaceC1177720gdz != null) {
            if ((c1177660gdt.LIZ == 0.0f || interfaceC1177720gdz.LJ()) && !interfaceC1177720gdz.LJII().contains(Integer.valueOf(c1177660gdt.LIZIZ))) {
                Object objLIZLLL = interfaceC1177720gdz.LIZLLL(1 - c1177660gdt.LIZ);
                interfaceC1177720gdz.LIZ(c1177660gdt.LIZIZ);
                if (objLIZLLL != null) {
                    interfaceC1177720gdz.LIZIZ(objLIZLLL);
                    return;
                }
                if (c1177660gdt.LIZ >= 0.5f) {
                    objLJI = interfaceC1177720gdz.LIZJ();
                } else {
                    objLJI = interfaceC1177720gdz.LJI();
                }
                interfaceC1177720gdz.LIZIZ(objLJI);
            }
        }
    }

    public final void Yk1(boolean z, InterfaceC1177720gdz[] propertyHolders) {
        String str;
        Collection<Boolean> collectionValues;
        Intrinsics.checkNotNullParameter(propertyHolders, "propertyHolders");
        for (InterfaceC1177720gdz interfaceC1177720gdz : propertyHolders) {
            if (interfaceC1177720gdz != null) {
                ((HashSet) this.d).add(interfaceC1177720gdz);
                if (!SearchAmbientRefactorAB.LIZ() && !z && !C0Z8X.LIZ(Zk1())) {
                    dl1(interfaceC1177720gdz, GuideSearchAmbientHelper.LJIIL);
                } else if (SearchAmbientRefactorAB.LIZ()) {
                    TabFeedModel tabFeedModel = this.f10352m.LJ;
                    if (tabFeedModel == null || (str = tabFeedModel.tabType) == null) {
                        str = "";
                    }
                    Map<Integer, Boolean> map = cl1().get(str);
                    if (map != null && (collectionValues = map.values()) != null) {
                        if (!collectionValues.isEmpty()) {
                            Iterator<T> it = collectionValues.iterator();
                            while (it.hasNext()) {
                                if (!((Boolean) it.next()).booleanValue()) {
                                    break;
                                }
                            }
                            dl1(interfaceC1177720gdz, this.e);
                        } else {
                            dl1(interfaceC1177720gdz, this.e);
                        }
                    }
                } else {
                    dl1(interfaceC1177720gdz, this.e);
                }
            }
        }
    }

    public final boolean el1(C1177660gdt c1177660gdt, Collection collection, boolean z) {
        Integer numValueOf;
        boolean z2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("notifyPropertyChange: ");
        if (collection != null) {
            numValueOf = Integer.valueOf(collection.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append("; ");
        sb.append(c1177660gdt);
        sb.append("; ");
        sb.append(z);
        StringBuilderCache.release(sb);
        if (c1177660gdt.LIZIZ != 5) {
            Set setMutableSetOf = SetsKt__SetsKt.mutableSetOf(6, 7, 9);
            if (SearchAmbientRefactorAB.LIZ()) {
                setMutableSetOf.add(2);
                setMutableSetOf.add(11);
            }
            if (!setMutableSetOf.contains(Integer.valueOf(c1177660gdt.LIZIZ))) {
                InterfaceC1177910geI interfaceC1177910geI = this.b;
                if (interfaceC1177910geI != null && interfaceC1177910geI.mq()) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                boolean z3 = !z2;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("[checkStatus] canSetProperty ");
                sb2.append(z3);
                C1177920geJ.LIZ(StringBuilderCache.release(sb2));
                if (c1177660gdt.LIZ == 0.0f || (il1(c1177660gdt) && !z3)) {
                    if (c1177660gdt.LIZ == 0.0f) {
                        il1(c1177660gdt);
                    }
                }
            }
            int i = c1177660gdt.LIZIZ;
            if (i != 6 && i != 7 && z) {
                ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(this.e.LIZ, c1177660gdt.LIZ);
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0ge7
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        PropertyManager propertyManager = this.a;
                        Animator animator = propertyManager.f10353t;
                        if (animator != null) {
                            animator.cancel();
                        }
                        propertyManager.f10353t = null;
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        PropertyManager propertyManager = this.a;
                        Animator animator = propertyManager.f10353t;
                        if (animator != null) {
                            animator.cancel();
                        }
                        propertyManager.f10353t = null;
                    }
                });
                valueAnimatorOfFloat.addUpdateListener(new AUListenerS211S0100000_26(this, 18));
                valueAnimatorOfFloat.setDuration(250L);
                this.f10353t = valueAnimatorOfFloat;
                valueAnimatorOfFloat.start();
                this.f10353t = valueAnimatorOfFloat;
                return false;
            }
            if (collection == null) {
                collection = this.d;
            }
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                dl1((InterfaceC1177720gdz) it.next(), c1177660gdt);
            }
            return true;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("notifyPropertyChange check false status:");
        sb3.append(c1177660gdt);
        C1177920geJ.LIZ(StringBuilderCache.release(sb3));
        return false;
    }

    public final void jl1(float f, int i, boolean z, ArrayList<PropertyHolder<?>> arrayList) {
        FragmentActivity fragmentActivityZk1 = Zk1();
        if (fragmentActivityZk1 == null) {
            return;
        }
        PropertyManagerViewModel propertyManagerViewModelLIZ = C03OF.LIZ(fragmentActivityZk1);
        C1177660gdt c1177660gdt = new C1177660gdt(f, i, z, arrayList);
        propertyManagerViewModelLIZ.getClass();
        ((LiveData) propertyManagerViewModelLIZ.a.getValue()).setValue(c1177660gdt);
    }
}
