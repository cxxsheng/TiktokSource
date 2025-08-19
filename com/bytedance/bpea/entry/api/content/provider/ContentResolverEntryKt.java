package com.bytedance.bpea.entry.api.content.provider;

import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.basics.EntryCategory;

/* loaded from: classes14.dex */
public final class ContentResolverEntryKt {
    public static final CertContext buildContentResolverContext(Cert cert, String[] strArr, String str) {
        return new CertContext(cert, str, strArr, Integer.valueOf(EntryCategory.BPEA_ENTRY.getType()), "Collect");
    }

    public static final CertContext buildContentResolverContext(Cert cert, String[] strArr, String str, int i) {
        return new CertContext(cert, str, i, strArr, Integer.valueOf(EntryCategory.BPEA_ENTRY.getType()), "Collect");
    }
}
