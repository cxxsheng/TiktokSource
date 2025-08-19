package com.ss.android.ugc.aweme.follow.presenter.newmodel.handler.response.filter;

import X.C20219613xH;
import X.InterfaceC20219913xK;
import com.ss.android.ugc.aweme.familiar.service.IFamiliarRepetitionService;
import com.ss.android.ugc.aweme.follow.presenter.FollowFeed;
import com.ss.android.ugc.aweme.follow.presenter.newmodel.FollowFeedModelV2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class FamiliarFeedReadFilter implements InterfaceC20219913xK {
    public static final FamiliarFeedReadFilter LIZ = new FamiliarFeedReadFilter();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(909));

    @Override // X.InterfaceC20219913xK
    public final C20219613xH LIZ(FollowFeed followFeed, FollowFeedModelV2 model) {
        Intrinsics.checkNotNullParameter(followFeed, "followFeed");
        Intrinsics.checkNotNullParameter(model, "model");
        if (((IFamiliarRepetitionService) LIZIZ.getValue()).LJIILLIIL(followFeed.getAweme())) {
            model.f10214t.LIZIZ++;
            return new C20219613xH(true, "has shown in familiar feed");
        }
        return C20219613xH.LIZJ;
    }
}
