package com.bytedance.hotfix.runtime;

import X.C1G7Z;
import X.C1G83;
import X.C1G89;
import X.C2330971G6a;
import X.C2331051G6i;
import com.bytedance.hotfix.common.event.Event;
import com.bytedance.hotfix.runtime.PatchEventReporter;
import java.util.HashMap;
import java.util.List;

/* loaded from: classes47.dex */
public final class PatchEventReporter {
    public static final C1G7Z LIZ = new C1G89() { // from class: X.1G7Z
        @Override // X.C1G89
        public final void LIZ(Event event) {
            PatchEventReporter.LIZIZ.LIZ(event);
        }
    };
    public static C1G83 LIZIZ = new C1G83() { // from class: X.1G7T
        @Override // X.C1G83
        public final void LIZ(Event event) {
            if (event.LJI) {
                C2331081G6l.LIZLLL("PatchEventReporter", event.toString());
            } else {
                C2331081G6l.LIZIZ("PatchEventReporter", event.toString());
            }
        }
    };

    public static Event LIZ(C2331051G6i c2331051G6i, int i) {
        Event event = new Event();
        event.LIZ = "PatchEventReporter";
        event.LIZJ = "patch_install";
        event.LJIIL = LIZ;
        if (i == 0) {
            event.LIZIZ = 2;
            event.LJI = false;
        } else {
            event.LIZIZ = 0;
            event.LJI = true;
        }
        event.LJII(C2330971G6a.LIZ(c2331051G6i.LJIIIZ), "patch_version");
        event.LJII(C2330971G6a.LIZ(c2331051G6i.LJIIJ), "patch_id");
        event.LJII(Integer.valueOf(i), "install_status");
        return event;
    }

    public static Event LIZIZ(C2331051G6i c2331051G6i, boolean z) {
        Event event = new Event();
        event.LIZ = "PatchEventReporter";
        event.LIZJ = "patch_load";
        event.LJIIL = LIZ;
        if (z) {
            event.LIZIZ = 0;
            event.LJI = true;
        } else {
            event.LIZIZ = 2;
            event.LJI = false;
        }
        event.LJII(C2330971G6a.LIZ(c2331051G6i.LJIIIZ), "patch_version");
        event.LJII(C2330971G6a.LIZ(c2331051G6i.LJIIJ), "patch_id");
        return event;
    }

    public static Event LIZJ(List list, boolean z) {
        Event event = new Event();
        event.LIZ = "SoLoader";
        event.LIZJ = "so_md5_check";
        event.LJIIL = LIZ;
        if (z) {
            event.LIZIZ = 0;
            event.LJI = true;
        } else {
            event.LIZIZ = 2;
            event.LJI = false;
        }
        Integer numValueOf = Integer.valueOf(list.size());
        if (event.LJIIIZ == null) {
            event.LJIIIZ = new HashMap<>();
        }
        event.LJIIIZ.put("so_list_size", numValueOf);
        return event;
    }

    public static Event LIZLLL(C2331051G6i c2331051G6i, int i) {
        Event event = new Event();
        event.LIZ = "PatchEventReporter";
        event.LIZJ = "patch_update";
        event.LJIIL = LIZ;
        if (i == 2) {
            event.LIZIZ = 0;
            event.LJI = true;
        } else {
            event.LIZIZ = 2;
            event.LJI = false;
        }
        event.LJII(C2330971G6a.LIZ(c2331051G6i.LJIIIZ), "patch_version");
        event.LJII(C2330971G6a.LIZ(c2331051G6i.LJIIJ), "patch_id");
        event.LJII(Integer.valueOf(i), "update_status");
        return event;
    }
}
