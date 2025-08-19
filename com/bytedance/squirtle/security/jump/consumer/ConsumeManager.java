package com.bytedance.squirtle.security.jump.consumer;

import X.C1233800i6R;
import X.C1235350i8w;
import X.C1236370iAa;
import X.C1236380iAb;
import X.InterfaceC1235320i8t;
import com.bytedance.squirtle.security.sfw.SFWManager;
import com.bytedance.squirtle.security.sfw.SFWModuleName;
import com.bytedance.squirtle.security.sfw.log.SFWLogTrace;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.ALambdaS858S0100000_27;

/* loaded from: classes21.dex */
public final class ConsumeManager {
    public static final CopyOnWriteArrayList<InterfaceC1235320i8t> LIZ;
    public static final C1236370iAa LIZIZ;
    public static final UnitEventReport LIZJ;

    static {
        CopyOnWriteArrayList<InterfaceC1235320i8t> copyOnWriteArrayList = new CopyOnWriteArrayList<>();
        LIZ = copyOnWriteArrayList;
        LIZIZ = new C1236370iAa();
        LIZJ = new UnitEventReport();
        InterfaceC1235320i8t interfaceC1235320i8t = new InterfaceC1235320i8t() { // from class: com.bytedance.squirtle.security.jump.consumer.ConsumeManager.1
            @Override // X.InterfaceC1235320i8t
            public final boolean LIZ() {
                return false;
            }

            @Override // X.InterfaceC1235320i8t
            public void onJumpEvent(C1236380iAb c1236380iAb) {
                ALambdaS858S0100000_27 aLambdaS858S0100000_27 = new ALambdaS858S0100000_27(c1236380iAb, 58);
                C1233800i6R c1233800i6R = SFWManager.LIZ;
                SFWModuleName sFWModuleName = SFWModuleName.APP_JUMP;
                if (SFWManager.LJI(sFWModuleName, aLambdaS858S0100000_27)) {
                    C1235350i8w c1235350i8w = SFWLogTrace.LIZ;
                    SFWLogTrace.LIZLLL(sFWModuleName.getValue());
                }
            }
        };
        if (!copyOnWriteArrayList.contains(interfaceC1235320i8t)) {
            copyOnWriteArrayList.add(interfaceC1235320i8t);
        }
    }
}
