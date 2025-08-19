package com.bytedance.live.artist.render;

import X.AbstractC1601570rfc;
import X.AbstractC1601660rfl;
import X.C1601790rfy;
import X.C1601840rg3;
import X.C1606840ro7;
import X.InterfaceC1602110rgU;
import X.InterfaceC775090ULw;
import com.bytedance.live.artist.core.EntityManager;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;

/* loaded from: classes27.dex */
public final class RenderEntity {
    public long LJI;
    public AbstractC1601570rfc LJIIIIZZ;
    public final C1606840ro7 LJIIIZ;
    public final InterfaceC1602110rgU LJIIJ;
    public final Map<Class<?>, InterfaceC775090ULw> LIZ = new HashMap();
    public final List<AbstractC1601660rfl> LIZIZ = new ArrayList();
    public final C1601790rfy LIZJ = new C1601790rfy(0.0f, 0.0f);
    public final C1601840rg3 LIZLLL = new C1601840rg3();
    public final C1601840rg3 LJ = new C1601840rg3();
    public int LJFF = 1;
    public EntityState LJII = EntityState.Init;

    public final void LIZJ() {
        LIZLLL(AFLambdaS390S0000000_32.get$arr$(323));
        ((ArrayList) this.LIZIZ).clear();
        ((HashMap) this.LIZ).clear();
        C1601790rfy c1601790rfy = this.LIZJ;
        c1601790rfy.a = 0.0f;
        c1601790rfy.b = 0.0f;
        C1601840rg3 c1601840rg3 = this.LIZLLL;
        c1601840rg3.a = 0.0f;
        c1601840rg3.b = 0.0f;
        LJI(EntityState.Destroyed);
    }

    public final void LIZIZ(InterfaceC775090ULw interfaceC775090ULw) {
        LIZ(interfaceC775090ULw.getClass(), interfaceC775090ULw);
    }

    public final void LJI(EntityState entityState) {
        this.LJII = entityState;
        this.LJIIJ.LIZ(this, entityState);
    }

    public final <T extends InterfaceC775090ULw> T LJ(Class<T> cls) {
        Object obj = ((HashMap) this.LIZ).get(cls);
        if (!(obj instanceof InterfaceC775090ULw)) {
            obj = null;
        }
        return (T) obj;
    }

    public final void LIZLLL(Function1<? super AbstractC1601660rfl, Unit> function1) {
        Iterator it = ((ArrayList) this.LIZIZ).iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
    }

    public final void LIZ(Class<?> cls, InterfaceC775090ULw interfaceC775090ULw) {
        ((HashMap) this.LIZ).put(cls, interfaceC775090ULw);
    }

    public RenderEntity(C1606840ro7 c1606840ro7, EntityManager entityManager) {
        this.LJIIIZ = c1606840ro7;
        this.LJIIJ = entityManager;
    }

    public static void LJFF(RenderEntity renderEntity, Function1 function1) {
        if (renderEntity.LJII == EntityState.Rendering) {
            Iterator it = ((ArrayList) renderEntity.LIZIZ).iterator();
            while (it.hasNext()) {
                AbstractC1601660rfl abstractC1601660rfl = (AbstractC1601660rfl) it.next();
                function1.invoke(abstractC1601660rfl);
                abstractC1601660rfl.LJFF();
            }
        }
    }
}
