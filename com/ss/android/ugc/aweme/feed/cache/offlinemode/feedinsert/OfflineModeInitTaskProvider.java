package com.ss.android.ugc.aweme.feed.cache.offlinemode.feedinsert;

import com.ss.android.ugc.aweme.discover.extensions.LegoTaskProvider;
import com.ss.android.ugc.aweme.lego.LegoTask;

/* loaded from: classes12.dex */
public final class OfflineModeInitTaskProvider implements LegoTaskProvider {
    public static volatile OfflineModeInitTaskProvider LIZIZ;

    public static OfflineModeInitTaskProvider LIZIZ() {
        if (LIZIZ == null) {
            synchronized (OfflineModeInitTaskProvider.class) {
                if (LIZIZ == null) {
                    LIZIZ = new OfflineModeInitTaskProvider();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.extensions.LegoTaskProvider
    public final LegoTask LIZ() {
        return new OfflineModeInitTask();
    }
}
