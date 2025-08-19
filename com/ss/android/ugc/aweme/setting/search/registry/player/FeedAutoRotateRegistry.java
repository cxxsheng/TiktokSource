package com.ss.android.ugc.aweme.setting.search.registry.player;

import X.C034G;
import X.C03BS;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.longervideo.service.LongerVideoProxyService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class FeedAutoRotateRegistry extends C034G {
    public static volatile FeedAutoRotateRegistry LJ;
    public final String LIZJ;
    public final String LIZLLL;

    public static FeedAutoRotateRegistry LJI() {
        if (LJ == null) {
            synchronized (FeedAutoRotateRegistry.class) {
                if (LJ == null) {
                    LJ = new FeedAutoRotateRegistry();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getId() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final String getTitle() {
        return this.LIZLLL;
    }

    @Override // X.C034G, com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry
    public final boolean LIZIZ() {
        return LongerVideoProxyService.landscapeService().LJFF().LJIIJ();
    }

    public FeedAutoRotateRegistry() {
        String title = C03BS.LIZ(R.string.__res_0x7f117b3a);
        Intrinsics.checkNotNullParameter(title, "title");
        this.LIZJ = "feed_auto_rotate";
        this.LIZLLL = title;
    }
}
