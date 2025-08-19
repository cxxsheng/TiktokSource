package com.ss.android.ugc.aweme.c2page.common.newarchitecture.config;

import X.C0ME1;
import X.C1224810hrw;
import X.C1231650i2y;
import android.os.Bundle;
import com.ss.android.ugc.aweme.c2page.common.C2Scene;
import com.ss.android.ugc.aweme.c2page.common.flow.C2FeedAbsFlow;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.PageConfig;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.card.CardConfig;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS405S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class C2FeedArguments {
    public final PageConfig LIZ;
    public final CardConfig LIZIZ;
    public final C1231650i2y LIZJ;
    public final C0ME1 LIZLLL;
    public final C2Scene LJ;
    public final C2FeedAbsFlow<?, ?, ?> LJFF;

    public static final class Builder {
        public C2FeedAbsFlow<?, ?, ?> LJ;
        public Function1<? super PageConfig.Builder, Unit> LIZ = AFLambdaS405S0000000_46.get$arr$(80);
        public Function1<? super CardConfig.Builder, Unit> LIZIZ = AFLambdaS405S0000000_46.get$arr$(79);
        public C1231650i2y LIZJ = new C1231650i2y(null, 0, 31);
        public C0ME1 LIZLLL = new C1224810hrw();
        public Bundle LJFF = new Bundle();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C2FeedArguments() {
        int i = 0;
        this(new PageConfig(i), new CardConfig(i), new C1231650i2y(null, 0, 31), new C1224810hrw(), C2Scene.NONE, null, new Bundle());
    }

    public C2FeedArguments(PageConfig pageConfig, CardConfig cardConfig, C1231650i2y mobConfig, C0ME1 repository, C2Scene scene, C2FeedAbsFlow<?, ?, ?> c2FeedAbsFlow, Bundle extra) {
        Intrinsics.checkNotNullParameter(pageConfig, "pageConfig");
        Intrinsics.checkNotNullParameter(cardConfig, "cardConfig");
        Intrinsics.checkNotNullParameter(mobConfig, "mobConfig");
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = pageConfig;
        this.LIZIZ = cardConfig;
        this.LIZJ = mobConfig;
        this.LIZLLL = repository;
        this.LJ = scene;
        this.LJFF = c2FeedAbsFlow;
    }
}
