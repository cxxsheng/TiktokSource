package com.bytedance.helios.binder.impl;

import X.C1248500iU9;
import X.C1248540iUD;
import X.C1248630iUM;
import X.InterfaceC1248710iUU;
import android.content.Intent;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public final class SharingProceedController implements InterfaceC1248710iUU {
    public static final SharingProceedController INSTANCE = new SharingProceedController();
    public static final C1248630iUM localProceed;
    public static final Map<String, InterfaceC1248710iUU> proceedControls;

    @Override // X.InterfaceC1248710iUU
    public String proceedName() {
        return "";
    }

    static {
        C1248630iUM c1248630iUM = new C1248630iUM();
        localProceed = c1248630iUM;
        ConcurrentHashMap concurrentHashMap = new ConcurrentHashMap();
        concurrentHashMap.put("legacy", c1248630iUM);
        proceedControls = concurrentHashMap;
    }

    @JvmStatic
    public static final void registerProceedControl(InterfaceC1248710iUU interfaceC1248710iUU) {
        proceedControls.put(interfaceC1248710iUU.proceedName(), interfaceC1248710iUU);
    }

    @Override // X.InterfaceC1248710iUU
    public boolean jumpExportCheck(Intent intent, String str) {
        C1248540iUD c1248540iUD = C1248500iU9.LIZ;
        String str2 = C1248500iU9.LIZ.LIZLLL;
        if (Intrinsics.areEqual(str2, "all")) {
            Iterator<T> it = proceedControls.values().iterator();
            while (it.hasNext()) {
                boolean zJumpExportCheck = ((InterfaceC1248710iUU) it.next()).jumpExportCheck(intent, str);
                if (zJumpExportCheck) {
                    return zJumpExportCheck;
                }
            }
            return false;
        }
        Map<String, InterfaceC1248710iUU> map = proceedControls;
        if (map.containsKey(str2) && map.get(str2) != null) {
            InterfaceC1248710iUU interfaceC1248710iUU = map.get(str2);
            if (interfaceC1248710iUU == null) {
                return false;
            }
            return interfaceC1248710iUU.jumpExportCheck(intent, str);
        }
        return localProceed.jumpExportCheck(intent, str);
    }

    @Override // X.InterfaceC1248710iUU
    public boolean jumpExportCheck(Intent[] intentArr, String str) {
        C1248540iUD c1248540iUD = C1248500iU9.LIZ;
        String str2 = C1248500iU9.LIZ.LIZLLL;
        if (Intrinsics.areEqual(str2, "all")) {
            Iterator<T> it = proceedControls.values().iterator();
            while (it.hasNext()) {
                boolean zJumpExportCheck = ((InterfaceC1248710iUU) it.next()).jumpExportCheck(intentArr, str);
                if (zJumpExportCheck) {
                    return zJumpExportCheck;
                }
            }
            return false;
        }
        Map<String, InterfaceC1248710iUU> map = proceedControls;
        if (map.containsKey(str2) && map.get(str2) != null) {
            InterfaceC1248710iUU interfaceC1248710iUU = map.get(str2);
            if (interfaceC1248710iUU == null) {
                return false;
            }
            return interfaceC1248710iUU.jumpExportCheck(intentArr, str);
        }
        localProceed.getClass();
        return false;
    }
}
