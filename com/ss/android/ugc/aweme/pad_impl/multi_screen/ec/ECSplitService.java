package com.ss.android.ugc.aweme.pad_impl.multi_screen.ec;

import X.C2249351CuA;
import com.ss.android.ugc.aweme.pad_api.multi_screen.ec.IECSplitService;

/* loaded from: classes38.dex */
public final class ECSplitService implements IECSplitService {
    public static volatile ECSplitService LIZIZ;

    public static ECSplitService LIZIZ() {
        if (LIZIZ == null) {
            synchronized (ECSplitService.class) {
                if (LIZIZ == null) {
                    LIZIZ = new ECSplitService();
                }
            }
        }
        return LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.multi_screen.ec.IECSplitService
    public final int LIZ() {
        return C2249351CuA.LIZIZ(null);
    }
}
