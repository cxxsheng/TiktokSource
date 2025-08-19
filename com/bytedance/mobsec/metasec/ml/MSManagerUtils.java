package com.bytedance.mobsec.metasec.ml;

import X.C442270HFu;
import X.C442290HFw;
import X.InterfaceC442260HFt;
import android.content.Context;
import com.bytedance.mobsec.matrix.a;
import com.bytedance.mobsec.metasec.core.e;

/* loaded from: classes3.dex */
public final class MSManagerUtils {
    public static synchronized MSManager get(String str) {
        e eVarLIZ;
        eVarLIZ = C442270HFu.LIZ(str);
        return eVarLIZ != null ? new MSManager(eVarLIZ) : null;
    }

    public static int registerScenePageNameCallback(int i, InterfaceC442260HFt interfaceC442260HFt) {
        return ms.bd.c.e.a(i, interfaceC442260HFt);
    }

    public static String versionInfo() {
        return (String) a.a(67108867, 0, 0L, null, null);
    }

    public static synchronized boolean init(Context context, C442290HFw c442290HFw) {
        return C442270HFu.LIZJ(context, c442290HFw.LJIJ);
    }
}
