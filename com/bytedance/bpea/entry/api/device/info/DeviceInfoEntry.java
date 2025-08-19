package com.bytedance.bpea.entry.api.device.info;

import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.basics.EntryCategory;

/* loaded from: classes3.dex */
public final class DeviceInfoEntry {
    public static final Companion Companion = new Companion();

    /* loaded from: classes14.dex */
    public static final class Companion {
        public final CertContext buildDeviceInfoContext(Cert cert, String str, int i) {
            return new CertContext(cert, str, i, new String[]{"deviceInfo"}, Integer.valueOf(EntryCategory.BPEA_ENTRY.getType()), "Collect");
        }
    }
}
