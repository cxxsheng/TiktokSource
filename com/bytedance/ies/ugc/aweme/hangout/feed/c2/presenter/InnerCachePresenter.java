package com.bytedance.ies.ugc.aweme.hangout.feed.c2.presenter;

import X.C0ME3;
import com.bytedance.ies.ugc.aweme.hangout.cache.HangoutInnerCacheManager;
import com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.BaseFragmentPresenter;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public final class InnerCachePresenter extends BaseFragmentPresenter {
    public final C0ME3 c;

    @Override // com.bytedance.ies.ugc.aweme.hangout.feed.fragment.presenter.BaseFragmentPresenter
    public final void LLJJL() {
        HangoutInnerCacheManager hangoutInnerCacheManager = HangoutInnerCacheManager.LIZ;
        if (HangoutInnerCacheManager.LIZIZ().LIZ && !HangoutInnerCacheManager.LIZLLL) {
            HangoutInnerCacheManager.LIZLLL = true;
        }
        this.c.y31().LJIIIZ(AFLambdaS398S0000000_40.get$arr$(13));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InnerCachePresenter(C0ME3 c2Context) {
        super(c2Context.getFragment());
        Intrinsics.checkNotNullParameter(c2Context, "c2Context");
        this.c = c2Context;
    }
}
