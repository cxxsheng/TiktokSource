package com.bytedance.ies.ugc.aweme.hunter.init;

import com.ss.android.ugc.aweme.discover.extensions.LegoTaskProvider;
import com.ss.android.ugc.aweme.lego.LegoTask;

/* loaded from: classes12.dex */
public final class HunterInitTaskProvider implements LegoTaskProvider {
    public static volatile HunterInitTaskProvider LIZIZ;

    public static HunterInitTaskProvider LIZIZ() {
        if (LIZIZ == null) {
            synchronized (HunterInitTaskProvider.class) {
                if (LIZIZ == null) {
                    LIZIZ = new HunterInitTaskProvider();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.extensions.LegoTaskProvider
    public final LegoTask LIZ() {
        return new HunterSyncInitTask();
    }
}
