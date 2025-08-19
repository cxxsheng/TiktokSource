package com.bytedance.reparo.core;

import X.C1G7C;
import X.C1G84;
import X.C1G88;
import X.C1G8A;
import X.C2331451G7w;
import com.bytedance.reparo.core.PatchEventReporter;
import com.bytedance.reparo.core.common.event.Event;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes47.dex */
public final class PatchEventReporter {
    public static final C2331451G7w LIZ = new C1G8A() { // from class: X.1G7w
        @Override // X.C1G8A
        public final void LIZ(Event event) {
            PatchEventReporter.LIZIZ.LIZ(event);
        }
    };
    public static C1G84 LIZIZ = new C1G84() { // from class: X.1G7U
        @Override // X.C1G84
        public final void LIZ(Event event) {
            if (event.LJI) {
                C2331381G7p.LIZJ("PatchEventReporter", event.toString());
            } else {
                C2331381G7p.LIZ("PatchEventReporter", event.toString());
            }
        }
    };

    public static Event LIZ(C1G7C c1g7c, int i) {
        Event event = new Event();
        event.LIZ = "PatchEventReporter";
        event.LIZJ = "patch_install";
        event.LJIILIIL = LIZ;
        if (i == 0) {
            event.LIZIZ = 2;
            event.LJI = false;
        } else {
            event.LIZIZ = 0;
            event.LJI = true;
        }
        event.LJIIIIZZ(C1G88.LIZ(c1g7c.LJIIIIZZ), "patch_version");
        event.LJIIIIZZ(C1G88.LIZ(c1g7c.LJIIIZ), "patch_id");
        event.LJIIIIZZ(Integer.valueOf(i), "install_status");
        return event;
    }

    public static Event LIZJ(List list, boolean z) {
        Event event = new Event();
        event.LIZ = "SoLoader";
        event.LIZJ = "so_md5_check";
        event.LJIILIIL = LIZ;
        if (z) {
            event.LIZIZ = 0;
            event.LJI = true;
        } else {
            event.LIZIZ = 2;
            event.LJI = false;
        }
        Integer numValueOf = Integer.valueOf(list.size());
        if (event.LJIIJ == null) {
            event.LJIIJ = new HashMap<>();
        }
        event.LJIIJ.put("so_list_size", numValueOf);
        return event;
    }

    public static Event LIZLLL(C1G7C c1g7c, int i) {
        Event event = new Event();
        event.LIZ = "PatchEventReporter";
        event.LIZJ = "patch_update";
        event.LJIILIIL = LIZ;
        if (i == 2) {
            event.LIZIZ = 0;
            event.LJI = true;
        } else {
            event.LIZIZ = 2;
            event.LJI = false;
        }
        event.LJIIIIZZ(C1G88.LIZ(c1g7c.LJIIIIZZ), "patch_version");
        event.LJIIIIZZ(C1G88.LIZ(c1g7c.LJIIIZ), "patch_id");
        event.LJIIIIZZ(Integer.valueOf(i), "update_status");
        return event;
    }

    public static Event LIZIZ(C1G7C c1g7c, boolean z) {
        Event event = new Event();
        event.LIZ = "PatchEventReporter";
        event.LIZJ = "patch_load";
        event.LJIILIIL = LIZ;
        if (z) {
            event.LIZIZ = 0;
            event.LJI = true;
        } else {
            event.LIZIZ = 2;
            event.LJI = false;
        }
        event.LJIIIIZZ(C1G88.LIZ(c1g7c.LJIIIIZZ), "patch_version");
        event.LJIIIIZZ(C1G88.LIZ(c1g7c.LJIIIZ), "patch_id");
        event.LJIIIIZZ(C1G88.LIZ(Boolean.valueOf(c1g7c.LJIIJJI)), "is_async");
        return event;
    }
}
