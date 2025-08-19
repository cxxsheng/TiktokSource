package com.ss.android.ugc.aweme.downgradeimpl;

import android.content.Context;
import com.ss.android.ugc.aweme.goldbooster_api.IShortCutService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DowngradeShortCutServiceImpl implements IShortCutService {
    public static volatile DowngradeShortCutServiceImpl LIZ;

    public static DowngradeShortCutServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (DowngradeShortCutServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new DowngradeShortCutServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.goldbooster_api.IShortCutService
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }
}
