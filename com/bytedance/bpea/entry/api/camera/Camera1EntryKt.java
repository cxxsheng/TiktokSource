package com.bytedance.bpea.entry.api.camera;

import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.basics.EntryCategory;
import com.bytedance.ugc.glue.monitor.UGCMonitor;

/* loaded from: classes14.dex */
public final class Camera1EntryKt {
    public static final CertContext buildVideoContext(Cert cert, String str, int i) {
        return new CertContext(cert, str, i, new String[]{UGCMonitor.TYPE_VIDEO}, Integer.valueOf(EntryCategory.BPEA_ENTRY.getType()), "Collect");
    }
}
