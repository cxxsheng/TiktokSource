package com.ss.android.ugc.aweme.router;

import com.ss.android.ugc.aweme.discover.extensions.LegoTaskProvider;
import com.ss.android.ugc.aweme.lego.LegoTask;

/* loaded from: classes12.dex */
public final class AnnieRedirectTaskProvider implements LegoTaskProvider {
    public static volatile AnnieRedirectTaskProvider LIZIZ;

    public static AnnieRedirectTaskProvider LIZIZ() {
        if (LIZIZ == null) {
            synchronized (AnnieRedirectTaskProvider.class) {
                if (LIZIZ == null) {
                    LIZIZ = new AnnieRedirectTaskProvider();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.discover.extensions.LegoTaskProvider
    public final LegoTask LIZ() {
        return new AnnieRedirectInitTask();
    }
}
