package com.ss.android.ugc.aweme.commercialize.feed.normalvideo;

import android.view.View;
import com.ss.android.ugc.aweme.commercialize.feed.IAdNormalVideoService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class AdNormalVideoServiceImpl implements IAdNormalVideoService {
    public static volatile AdNormalVideoServiceImpl LIZ;

    public static AdNormalVideoServiceImpl LIZIZ() {
        if (LIZ == null) {
            synchronized (AdNormalVideoServiceImpl.class) {
                if (LIZ == null) {
                    LIZ = new AdNormalVideoServiceImpl();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.commercialize.feed.IAdNormalVideoService
    public final CommonVideoDelegate LIZ(int i, View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        return new CommonVideoDelegate(view, i);
    }
}
