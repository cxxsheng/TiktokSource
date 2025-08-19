package com.bytedance.bpea.entry.api.ve;

import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.basics.EntryCategory;

/* loaded from: classes14.dex */
public final class VEPrivacyCertCheckEntryKt {
    public static final CertContext buildVEContext(Cert cert, String[] strArr, String str) {
        return new CertContext(cert, str, strArr, Integer.valueOf(EntryCategory.BPEA_ENTRY.getType()), "Collect");
    }
}
