package com.ss.android.ugc.aweme.c2page.impl.store;

import X.C0MDG;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.c2_image.store.util.StoreFileHelper;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2FeedCommonCacheManager;
import com.ss.android.ugc.aweme.video.FileHelper;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;

/* loaded from: classes6.dex */
public final class HomepageSquareCleanStore extends C0MDG {
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(57));

    @Override // X.InterfaceC2221041Bpb
    public final File LIZIZ() {
        Lazy lazy = StoreFileHelper.LIZ;
        return StoreFileHelper.LIZ(C2Scene.HOMEPAGE_SQUARE.getValue());
    }

    @Override // X.InterfaceC2221041Bpb
    public final boolean LIZJ() {
        LIZ();
        C2FeedCommonCacheManager c2FeedCommonCacheManager = (C2FeedCommonCacheManager) this.LIZ.getValue();
        c2FeedCommonCacheManager.LIZ().clear();
        FileHelper.LJIJI(c2FeedCommonCacheManager.LJII());
        c2FeedCommonCacheManager.LJIIIIZZ = null;
        FileHelper.LJIJ(LIZIZ());
        return true;
    }
}
