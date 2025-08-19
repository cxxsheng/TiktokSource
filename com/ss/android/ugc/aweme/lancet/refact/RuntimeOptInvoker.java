package com.ss.android.ugc.aweme.lancet.refact;

import X.C465720I7z;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.utils.imm.IRuntimeOptInvoker;

/* loaded from: classes3.dex */
public class RuntimeOptInvoker implements IRuntimeOptInvoker {
    public static volatile RuntimeOptInvoker singletonServiceImplInstanceOfSPI;

    public static RuntimeOptInvoker createNewServiceImplInstanceForSPI() {
        if (singletonServiceImplInstanceOfSPI == null) {
            synchronized (RuntimeOptInvoker.class) {
                if (singletonServiceImplInstanceOfSPI == null) {
                    singletonServiceImplInstanceOfSPI = new RuntimeOptInvoker();
                }
            }
        }
        return singletonServiceImplInstanceOfSPI;
    }

    @Override // com.ss.android.ugc.aweme.utils.imm.IRuntimeOptInvoker
    public Boolean invokeCheckIs360Rom() {
        return C465720I7z.LIZLLL("360");
    }

    @Override // com.ss.android.ugc.aweme.utils.imm.IRuntimeOptInvoker
    public Boolean invokeHuaweiRom() {
        return C465720I7z.LIZLLL("huawei");
    }

    @Override // com.ss.android.ugc.aweme.utils.imm.IRuntimeOptInvoker
    public Boolean invokeLenovoRom() {
        return C465720I7z.LIZLLL("lenovo");
    }

    @Override // com.ss.android.ugc.aweme.utils.imm.IRuntimeOptInvoker
    public Boolean invokeLetvRom() {
        return C465720I7z.LIZLLL("letv");
    }

    @Override // com.ss.android.ugc.aweme.utils.imm.IRuntimeOptInvoker
    public Boolean invokeMeizuROM() {
        return C465720I7z.LIZLLL("meizu");
    }

    @Override // com.ss.android.ugc.aweme.utils.imm.IRuntimeOptInvoker
    public Boolean invokeMiuiRom() {
        return C465720I7z.LIZLLL("miui");
    }

    @Override // com.ss.android.ugc.aweme.utils.imm.IRuntimeOptInvoker
    public Boolean invokeOppoRom() {
        return C465720I7z.LIZLLL("oppo");
    }

    @Override // com.ss.android.ugc.aweme.utils.imm.IRuntimeOptInvoker
    public Boolean invokeSmartisan() {
        return C465720I7z.LIZLLL("smartisan");
    }

    @Override // com.ss.android.ugc.aweme.utils.imm.IRuntimeOptInvoker
    public Boolean invokeVivoRom() {
        return C465720I7z.LIZLLL("vivo");
    }

    public static IRuntimeOptInvoker createIRuntimeOptInvokerbyMonsterPlugin(boolean z) {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRuntimeOptInvoker.class, z);
        if (serviceFromMap != null) {
            return (IRuntimeOptInvoker) serviceFromMap;
        }
        return createNewServiceImplInstanceForSPI();
    }
}
