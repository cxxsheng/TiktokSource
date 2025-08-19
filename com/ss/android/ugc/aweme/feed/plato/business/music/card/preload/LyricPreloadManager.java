package com.ss.android.ugc.aweme.feed.plato.business.music.card.preload;

import X.AbstractC20274714Es;
import X.C20274514Eq;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.ss.android.constants.CommonConstants;
import com.ss.android.ugc.aweme.feed.plato.business.music.card.api.IMusicCardApi;
import com.ss.android.ugc.aweme.feed.plato.business.music.card.api.MusicCardDataResponse;
import io.reactivex.Observable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class LyricPreloadManager extends AbstractC20274714Es<C20274514Eq, MusicCardDataResponse> {
    public static final Lazy<LyricPreloadManager> LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(431));
    public final IMusicCardApi LIZLLL;

    @Override // X.AbstractC20274714Es
    public final String LIZIZ() {
        return "LyricPreloadManager";
    }

    public LyricPreloadManager() {
        super(0);
        this.LIZLLL = (IMusicCardApi) RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(CommonConstants.LIZIZ).build().create(IMusicCardApi.class);
    }

    @Override // X.AbstractC20274714Es
    public final String LIZ(C20274514Eq necInfo) {
        Intrinsics.checkNotNullParameter(necInfo, "necInfo");
        return necInfo.LIZ;
    }

    @Override // X.AbstractC20274714Es
    public final Observable LIZLLL(C20274514Eq necInfo) {
        Intrinsics.checkNotNullParameter(necInfo, "necInfo");
        return this.LIZLLL.musicCardData(necInfo.LIZ);
    }
}
