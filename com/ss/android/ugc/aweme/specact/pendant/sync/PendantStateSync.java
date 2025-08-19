package com.ss.android.ugc.aweme.specact.pendant.sync;

import X.C1150040fvL;
import com.bytedance.sync.SyncBiz;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.specact.common.ByteSyncRegister;

/* loaded from: classes37.dex */
public final class PendantStateSync implements ByteSyncRegister {
    public static volatile PendantStateSync LIZIZ;

    public static PendantStateSync LIZIZ() {
        if (LIZIZ == null) {
            synchronized (PendantStateSync.class) {
                if (LIZIZ == null) {
                    LIZIZ = new PendantStateSync();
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
            j = 900;
        } else {
            j = 29;
        }
        SyncBiz.Builder builder = new SyncBiz.Builder(j);
        builder.addOnUpdateListener(C1150040fvL.a);
        return new SyncBiz(builder);
    }
}
