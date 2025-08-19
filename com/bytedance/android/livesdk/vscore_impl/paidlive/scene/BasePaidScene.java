package com.bytedance.android.livesdk.vscore_impl.paidlive.scene;

import X.AbstractC909630Zfa;
import X.C07PG;
import X.C07U5;
import X.C07UR;
import X.C07VM;
import X.C07W4;
import X.C07W5;
import X.C183P;
import X.C1912007Ud;
import X.C1926807Zv;
import X.C1926907Zw;
import X.C1IMB;
import X.C1IMC;
import X.C1IMD;
import X.C1IME;
import X.C1IMF;
import X.C1IMG;
import X.C1IMH;
import X.C1IMI;
import X.C21234017wV;
import X.C909610ZfY;
import X.C909620ZfZ;
import X.InterfaceC1893907Ne;
import X.InterfaceC1910407Tn;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidSceneScope;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public abstract class BasePaidScene implements InterfaceC1910407Tn {
    public final IPaidScope a;
    public final PaidSceneViewEntry b;
    public final HashMap<Class<? extends InterfaceC1893907Ne>, InterfaceC1893907Ne> c;
    public C07U5 d;
    public Disposable e;
    public CompositeDisposable f;
    public C07UR g;

    public void LJIILL(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        Intrinsics.checkNotNullParameter(transition, "transition");
    }

    public void LJIILLIIL(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        Intrinsics.checkNotNullParameter(transition, "transition");
    }

    public void LJIIZILJ(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        Intrinsics.checkNotNullParameter(transition, "transition");
    }

    public void LJIJ(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        Intrinsics.checkNotNullParameter(transition, "transition");
    }

    public void LJIJI(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        Intrinsics.checkNotNullParameter(transition, "transition");
    }

    public void LJIJJ(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        Intrinsics.checkNotNullParameter(transition, "transition");
    }

    public void LJJIFFI(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        Intrinsics.checkNotNullParameter(transition, "transition");
    }

    public void LJJIIJ(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        Intrinsics.checkNotNullParameter(transition, "transition");
    }

    public void LJJIIJZLJL(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        Intrinsics.checkNotNullParameter(transition, "transition");
    }

    public void LJJIIZI(boolean z) {
    }

    public void LJJIJIIJI() {
    }

    @Override // X.InterfaceC1910407Tn
    public void LJL(IRoom iRoom) {
    }

    @Override // X.InterfaceC1910407Tn
    public void LJZL() {
    }

    @Override // X.InterfaceC1910407Tn
    public void Ze(long j) {
    }

    @Override // X.InterfaceC1910407Tn
    public int k81() {
        return -1;
    }

    @Override // X.InterfaceC1910407Tn
    public void nE0(Room room) {
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC1910407Tn
    public Boolean NV() {
        return Boolean.FALSE;
    }

    @Override // X.InterfaceC1910407Tn
    public final PaidSceneViewEntry Pv0() {
        return this.b;
    }

    @Override // X.InterfaceC1910407Tn
    public final C07U5 RL0() {
        return this.d;
    }

    @Override // X.InterfaceC1910407Tn
    public PaidSceneEnum getSceneEnum() {
        return PaidSceneEnum.PAID_ROOM;
    }

    @Override // X.InterfaceC1910407Tn
    public final PaidSceneState pn0() {
        return this.g.LIZIZ();
    }

    @Override // X.InterfaceC1910407Tn
    public boolean O00() {
        return pn0().isActive();
    }

    public final String LJIL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidScene[");
        sb.append(hashCode());
        sb.append("][");
        sb.append(getSceneEnum());
        sb.append("][");
        sb.append(this.a.getPaidSceneViewEntry());
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC1910407Tn
    public void onDestroy() {
        LJJIIZI(true);
        PaidSceneEnum paidSceneEnum = getSceneEnum();
        IPaidScope paidScope = this.a;
        Intrinsics.checkNotNullParameter(paidSceneEnum, "paidSceneEnum");
        Intrinsics.checkNotNullParameter(paidScope, "paidScope");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start leaveSceneScope:");
        sb.append(paidSceneEnum.name());
        sb.append(" in PaidScope:");
        sb.append(paidScope);
        ALogger.e("PaidSceneScopeUtil", StringBuilderCache.release(sb));
        Map<IPaidScope, Map<PaidSceneEnum, IPaidSceneScope>> map = C07PG.LIZ;
        Map<PaidSceneEnum, IPaidSceneScope> map2 = (Map) ((LinkedHashMap) map).get(paidScope);
        if (map2 != null) {
            IPaidSceneScope iPaidSceneScope = map2.get(paidSceneEnum);
            if (iPaidSceneScope != null && C21234017wV.LIZIZ(iPaidSceneScope)) {
                C21234017wV.LIZJ(iPaidSceneScope);
            }
            map2.remove(paidSceneEnum);
            map.put(paidScope, map2);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("remove:");
            sb2.append(paidSceneEnum.name());
            sb2.append(" in PaidScope:");
            sb2.append(paidScope);
            ALogger.e("PaidSceneScopeUtil", StringBuilderCache.release(sb2));
            if (map2.isEmpty()) {
                map.remove(paidScope);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("all map remove:");
                sb3.append(paidSceneEnum.name());
                sb3.append(" in PaidScope:");
                sb3.append(paidScope);
                sb3.append(", currentSize:");
                sb3.append(map.size());
                ALogger.e("PaidSceneScopeUtil", StringBuilderCache.release(sb3));
            }
        }
        Disposable disposable = this.e;
        if (disposable != null) {
            disposable.dispose();
        }
        Iterator<Map.Entry<Class<? extends InterfaceC1893907Ne>, InterfaceC1893907Ne>> it = this.c.entrySet().iterator();
        while (it.hasNext()) {
            it.next().getValue().onStop();
        }
        this.c.clear();
        this.f.clear();
    }

    @Override // X.InterfaceC1910407Tn
    public void onInit() {
        Pair pairLIZ = C183P.LIZ(AFLambdaS299S0000000_3.get$arr$(384));
        C07U5 c07u5 = (C07U5) pairLIZ.getFirst();
        Disposable disposable = (Disposable) pairLIZ.getSecond();
        this.d = c07u5;
        this.e = disposable;
        PaidSceneEnum paidSceneEnum = getSceneEnum();
        C07U5 paidSceneContext = this.d;
        IPaidScope paidScope = this.a;
        Intrinsics.checkNotNullParameter(paidSceneEnum, "paidSceneEnum");
        Intrinsics.checkNotNullParameter(paidSceneContext, "paidSceneContext");
        Intrinsics.checkNotNullParameter(paidScope, "paidScope");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("start createSceneScope:");
        sb.append(paidSceneEnum.name());
        sb.append(" in PaidScope:");
        sb.append(paidScope);
        ALogger.e("PaidSceneScopeUtil", StringBuilderCache.release(sb));
        Map<IPaidScope, Map<PaidSceneEnum, IPaidSceneScope>> map = C07PG.LIZ;
        Map<PaidSceneEnum, IPaidSceneScope> linkedHashMap = (Map) ((LinkedHashMap) map).get(paidScope);
        if (linkedHashMap == null) {
            linkedHashMap = new LinkedHashMap<>();
        }
        if (linkedHashMap.containsKey(paidSceneEnum)) {
            ALogger.e("PaidSceneScopeUtil", "duplicate key, skip");
        } else {
            IPaidSceneScope.__ScopeImpl __scopeimpl = new IPaidSceneScope.__ScopeImpl(paidScope);
            __scopeimpl.setSceneEnum(paidSceneEnum);
            __scopeimpl.setSceneContext(paidSceneContext);
            __scopeimpl.__buildScope();
            C21234017wV.LIZ(__scopeimpl);
            linkedHashMap.put(paidSceneEnum, __scopeimpl);
            map.put(paidScope, linkedHashMap);
        }
        this.g = new C07UR(getSceneEnum(), this.b);
        this.d.il1().setValue(this.g);
        this.g.LIZ(new BasePaidScene$createStateMachine$1(this));
        this.f = new CompositeDisposable();
    }

    @Override // X.InterfaceC1910407Tn
    public void ZI(C1912007Ud listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    public final void LJJ(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.i(LJIL(), msg);
    }

    public final void LJJI(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ALogger.w(LJIL(), msg);
    }

    public BasePaidScene(IPaidScope scope) {
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.a = scope;
        PaidSceneViewEntry paidSceneViewEntry = scope.getPaidSceneViewEntry();
        this.b = paidSceneViewEntry;
        this.c = new HashMap<>();
        this.d = new C07U5();
        this.f = new CompositeDisposable();
        this.g = new C07UR(getSceneEnum(), paidSceneViewEntry);
    }

    @Override // java.lang.Comparable
    public final int compareTo(InterfaceC1910407Tn interfaceC1910407Tn) {
        InterfaceC1910407Tn other = interfaceC1910407Tn;
        Intrinsics.checkNotNullParameter(other, "other");
        if (Intrinsics.areEqual(this, other)) {
            return 0;
        }
        return getSceneEnum().getPriority() - other.getSceneEnum().getPriority();
    }

    @Override // X.InterfaceC1910407Tn
    public final <T extends InterfaceC1893907Ne> T getAbility(Class<? extends InterfaceC1893907Ne> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        try {
            if (!this.c.containsKey(clazz) || this.c.get(clazz) == null) {
                return null;
            }
            T t2 = (T) this.c.get(clazz);
            if (t2 != null) {
                return t2;
            }
            throw new RuntimeException("是不是传错东西进来了？");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.vsc.pai.sce.bas112", "gabi1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public void LJJIIZ(AbstractC909630Zfa<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        C909620ZfZ c909620ZfZ;
        Object obj;
        C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> c909610ZfY;
        Intrinsics.checkNotNullParameter(transition, "transition");
        Object obj2 = null;
        if ((transition instanceof C909610ZfY) && (c909610ZfY = (C909610ZfY) transition) != null) {
            STATE state = c909610ZfY.LIZJ;
            LJJIJIIJIL(c909610ZfY);
            if (this.d.isCleared()) {
                return;
            }
            this.d.al1().setValue(state);
            return;
        }
        if (transition instanceof C909620ZfZ) {
            c909620ZfZ = (C909620ZfZ) transition;
        } else {
            c909620ZfZ = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStateTransition, InValid transition from: ");
        if (c909620ZfZ != null) {
            obj = c909620ZfZ.LIZ;
        } else {
            obj = null;
        }
        sb.append(obj);
        sb.append(",event: ");
        if (c909620ZfZ != null) {
            obj2 = c909620ZfZ.LIZIZ;
        }
        sb.append(obj2);
        LJJ(StringBuilderCache.release(sb));
    }

    public void LJJIJIIJIL(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> validTransition) {
        Intrinsics.checkNotNullParameter(validTransition, "validTransition");
        SIDE_EFFECT side_effect = validTransition.LIZLLL;
        if (side_effect instanceof C1IME) {
            LJIJ(validTransition);
            return;
        }
        if (side_effect instanceof C1926907Zw) {
            LJIJJ(validTransition);
            return;
        }
        if (side_effect instanceof C07W5) {
            LJIIZILJ(validTransition);
            return;
        }
        if (side_effect instanceof C1IMF) {
            LJIJI(validTransition);
            return;
        }
        if (side_effect instanceof C1IMD) {
            LJIILLIIL(validTransition);
            return;
        }
        if (side_effect instanceof C1IMB) {
            LJJIIJZLJL(validTransition);
            return;
        }
        if (side_effect instanceof C1IMG) {
            LJJIFFI(validTransition);
            return;
        }
        if (side_effect instanceof C1926807Zv) {
            LJJIIJ(validTransition);
            return;
        }
        if (side_effect instanceof C1IMH) {
            LJJIIZI(false);
        } else if (side_effect instanceof C1IMC) {
            LJIILL(validTransition);
        } else {
            if (!(side_effect instanceof C1IMI)) {
                return;
            }
            LJJIJIIJI();
        }
    }

    @Override // X.InterfaceC1910407Tn
    public final void u20(Class<? extends InterfaceC1893907Ne> clazz, InterfaceC1893907Ne instance) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Intrinsics.checkNotNullParameter(instance, "instance");
        this.c.put(clazz, instance);
    }
}
