package com.ss.android.ugc.aweme.specact.pendant.sync;

import X.C1150040fvL;
import com.bytedance.sync.SyncBiz;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.specact.common.ByteSyncRegister;

/* loaded from: classes37.dex */
public final class PendantStateSyncAllDeviceChannel implements ByteSyncRegister {
    public static volatile PendantStateSyncAllDeviceChannel LIZIZ;

    public static PendantStateSyncAllDeviceChannel LIZIZ() {
        if (LIZIZ == null) {
            synchronized (PendantStateSyncAllDeviceChannel.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PendantStateSyncAllDeviceChannel();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.specact.common.ByteSyncRegister
    public final SyncBiz LIZ() {
        long j;
        if (((Boolean) PendantDisableByteSyncAb.LIZ.getValue()).booleanValue()) {
            return null;
        }
        if (LocalTest.get().enableBoe()) {
            j = 910;
        } else {
            j = 37;
        }
        SyncBiz.Builder builder = new SyncBiz.Builder(j);
        builder.addOnUpdateListener(C1150040fvL.a);
        return new SyncBiz(builder);
    }
}
