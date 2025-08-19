package com.bytedance.ies.ugc.aweme.hunter.init;

import com.ss.android.ugc.aweme.discover.extensions.LegoTaskProvider;
import com.ss.android.ugc.aweme.lego.LegoTask;

/* loaded from: classes12.dex */
public final class HunterSyncInitTaskProvider implements LegoTaskProvider {
    public static volatile HunterSyncInitTaskProvider LIZIZ;

    public static HunterSyncInitTaskProvider LIZIZ() {
        if (LIZIZ == null) {
            synchronized (HunterSyncInitTaskProvider.class) {
                if (LIZIZ == null) {
                    LIZIZ = new HunterSyncInitTaskProvider();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.extensions.LegoTaskProvider
    public final LegoTask LIZ() {
        return new HunterInitTask();
    }
}
