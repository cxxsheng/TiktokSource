package com.bytedance.live.artist.core;

import X.C1602060rgP;
import X.C1606840ro7;
import X.InterfaceC1602110rgU;
import com.bytedance.live.artist.render.EntityState;
import com.bytedance.live.artist.render.RenderEntity;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;

/* loaded from: classes27.dex */
public final class EntityManager implements InterfaceC1602110rgU {
    public final C1602060rgP<RenderEntity> LIZ = new C1602060rgP<>();
    public final Set<RenderEntity> LIZIZ = new LinkedHashSet();
    public final Function0<RenderEntity> LIZJ = new ALambdaS863S0100000_32(this, 378);
    public final C1606840ro7 LIZLLL;

    public final void LIZIZ() {
        if (this.LIZIZ.isEmpty()) {
            return;
        }
        for (RenderEntity renderEntity : this.LIZIZ) {
            C1602060rgP<RenderEntity> c1602060rgP = this.LIZ;
            ALambdaS916S0100000_32 aLambdaS916S0100000_32 = new ALambdaS916S0100000_32(renderEntity, 986);
            c1602060rgP.getClass();
            aLambdaS916S0100000_32.invoke(renderEntity);
            int i = c1602060rgP.LIZIZ;
            int i2 = 0;
            while (true) {
                if (i2 < i) {
                    if (c1602060rgP.LIZ[i2] != renderEntity) {
                        i2++;
                    }
                } else {
                    int i3 = c1602060rgP.LIZIZ;
                    Object[] objArr = c1602060rgP.LIZ;
                    if (i3 < objArr.length) {
                        objArr[i3] = renderEntity;
                        c1602060rgP.LIZIZ = i3 + 1;
                    }
                }
            }
        }
        this.LIZIZ.clear();
    }

    public EntityManager(C1606840ro7 c1606840ro7) {
        this.LIZLLL = c1606840ro7;
    }

    @Override // X.InterfaceC1602110rgU
    public final void LIZ(RenderEntity renderEntity, EntityState entityState) {
        if (entityState == EntityState.WaitDestroy) {
            this.LIZIZ.add(renderEntity);
        }
    }
}
