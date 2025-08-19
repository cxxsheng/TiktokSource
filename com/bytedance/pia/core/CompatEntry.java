package com.bytedance.pia.core;

import X.C1GBC;
import X.C1GBK;
import X.C1GC7;
import X.C1GC9;
import X.C2332421GBp;
import X.C2332501GBx;
import X.C2332511GBy;
import android.net.Uri;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pia.core.metrics.PvEventType;
import com.bytedance.pia.core.plugins.BridgeDowngradePlugin;
import com.bytedance.pia.core.plugins.BridgePlugin;
import com.bytedance.pia.core.plugins.NsrPlugin;
import com.bytedance.pia.core.plugins.PrefetchPlugin;
import com.bytedance.pia.core.plugins.SnapshotPlugin;
import com.bytedance.pia.core.setting.Settings;
import com.google.gson.Gson;
import java.util.HashMap;
import kotlin.Lazy;

/* loaded from: classes47.dex */
public class CompatEntry {
    public static void initialize() {
        C1GBC c1gbc;
        C1GBK.LJFF("Initialize PIA-Core-Compat.");
        C1GBC c1gbc2 = new C1GBC() { // from class: X.1GBb
            @Override // X.C1GBC
            public final void LIZ(C2332391GBm c2332391GBm) {
                super.LIZ(c2332391GBm);
                if (c2332391GBm.LJIIIZ()) {
                    return;
                }
                C2332371GBk c2332371GBk = c2332391GBm.LJIIIZ;
                PvEventType pvEventType = PvEventType.NSR_ENABLED;
                c2332371GBk.onPvEvent(pvEventType, 0);
                C2332371GBk c2332371GBk2 = c2332391GBm.LJIIIZ;
                PvEventType pvEventType2 = PvEventType.SNAPSHOT_ENABLED;
                c2332371GBk2.onPvEvent(pvEventType2, 0);
                C2332371GBk c2332371GBk3 = c2332391GBm.LJIIIZ;
                PvEventType pvEventType3 = PvEventType.PREFETCH_ENABLED;
                c2332371GBk3.onPvEvent(pvEventType3, 0);
                if (c2332391GBm.LJI.getBooleanQueryParameter("__pia_manifest__", false)) {
                    Gson gson = C2332321GBf.LJI;
                    C2332321GBf c2332321GBfLIZ = C2332271GBa.LIZ(c2332391GBm, c2332391GBm.LJI.toString());
                    if (c2332321GBfLIZ == null) {
                        return;
                    }
                    Uri uri = c2332321GBfLIZ.LIZJ;
                    Lazy<Settings> lazy = Settings.LJJIII;
                    if (!C19869612hv.LIZ().LJIIIZ(uri)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("[CompatPluginRegistry]: register failed, public path not support. Public path = ");
                        sb.append(uri);
                        C1GBK.LJIIIIZZ(StringBuilderCache.release(sb));
                        return;
                    }
                    c2332391GBm.LJIIIIZZ(BridgePlugin.class, null);
                    c2332391GBm.LJIIIIZZ(BridgeDowngradePlugin.class, c2332321GBfLIZ);
                    if (c2332321GBfLIZ.LJFF && C19869612hv.LIZ().LJIIJJI()) {
                        c2332391GBm.LJIIIIZZ(NsrPlugin.class, c2332321GBfLIZ);
                        c2332391GBm.LJIIIZ.onPvEvent(pvEventType, 1);
                    }
                    if (c2332321GBfLIZ.LJ && C19869612hv.LIZ().LJIILLIIL()) {
                        c2332391GBm.LJIIIIZZ(SnapshotPlugin.class, c2332321GBfLIZ);
                        c2332391GBm.LJIIIZ.onPvEvent(pvEventType2, 1);
                    }
                    if (c2332321GBfLIZ.LIZLLL && C19869612hv.LIZ().LJIILL()) {
                        c2332391GBm.LJIIIIZZ(PrefetchPlugin.class, c2332321GBfLIZ);
                        c2332391GBm.LJIIIZ.onPvEvent(pvEventType3, 1);
                    }
                    C1GBK.LJIIIIZZ("[CompatPluginRegistry]: register success.");
                }
            }
        };
        C1GBC c1gbc3 = C1GBC.LIZIZ;
        C1GBC c1gbc4 = c1gbc3.LIZ;
        if (c1gbc4 == null) {
            c1gbc3.LIZ = c1gbc2;
        } else {
            C1GBC c1gbc5 = c1gbc4.LIZ;
            while (true) {
                c1gbc = c1gbc4;
                c1gbc4 = c1gbc5;
                if (c1gbc4 == null) {
                    break;
                } else {
                    c1gbc5 = c1gbc4.LIZ;
                }
            }
            c1gbc.LIZ = c1gbc2;
        }
        HashMap map = (HashMap) C1GC9.LIZIZ;
        map.put("pia.nsr", C2332501GBx.LIZ);
        map.put("pia.saveSnapshot", C2332421GBp.LIZ);
        map.put("pia.removeSnapshot", C1GC7.LIZ);
        map.put("pia.postWorkerMessage", C2332511GBy.LIZ);
    }
}
