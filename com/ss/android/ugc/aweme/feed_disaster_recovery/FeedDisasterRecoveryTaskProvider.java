package com.ss.android.ugc.aweme.feed_disaster_recovery;

import com.ss.android.ugc.aweme.discover.extensions.LegoTaskProvider;
import com.ss.android.ugc.aweme.lego.LegoTask;

/* loaded from: classes.dex */
public final class FeedDisasterRecoveryTaskProvider implements LegoTaskProvider {
    public static volatile FeedDisasterRecoveryTaskProvider LIZIZ;

    public static FeedDisasterRecoveryTaskProvider LIZIZ() {
        if (LIZIZ == null) {
            synchronized (FeedDisasterRecoveryTaskProvider.class) {
                if (LIZIZ == null) {
                    LIZIZ = new FeedDisasterRecoveryTaskProvider();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.extensions.LegoTaskProvider
    public final LegoTask LIZ() {
        return new FeedDisasterRecoveryTask();
    }
}
