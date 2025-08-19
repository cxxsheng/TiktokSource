package com.bytedance.dataplatform;

import X.InterfaceC1415205Zb;
import android.content.Context;
import java.util.Set;

/* loaded from: classes23.dex */
public final class ExperimentPanel {
    public static InterfaceC1415205Zb LIZ;

    public static void enableExperimentPanel(boolean z) {
        InterfaceC1415205Zb interfaceC1415205Zb = LIZ;
        if (interfaceC1415205Zb == null) {
            return;
        }
        interfaceC1415205Zb.enableExperimentPanel(z);
    }

    public static void show(Context context) {
        InterfaceC1415205Zb interfaceC1415205Zb = LIZ;
        if (interfaceC1415205Zb == null) {
            return;
        }
        interfaceC1415205Zb.show(context);
    }

    public static void add(String str, Set<ExperimentEntity> set) {
        InterfaceC1415205Zb interfaceC1415205Zb = LIZ;
        if (interfaceC1415205Zb == null) {
            return;
        }
        interfaceC1415205Zb.add(str, set);
    }
}
