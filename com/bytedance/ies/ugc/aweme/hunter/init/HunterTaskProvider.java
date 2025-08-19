package com.bytedance.ies.ugc.aweme.hunter.init;

import com.ss.android.ugc.aweme.discover.extensions.LegoTaskProvider;
import com.ss.android.ugc.aweme.lego.LegoTask;

/* loaded from: classes12.dex */
public final class HunterTaskProvider implements LegoTaskProvider {
    public static volatile HunterTaskProvider LIZIZ;

    public static HunterTaskProvider LIZIZ() {
        if (LIZIZ == null) {
            synchronized (HunterTaskProvider.class) {
                if (LIZIZ == null) {
                    LIZIZ = new HunterTaskProvider();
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
