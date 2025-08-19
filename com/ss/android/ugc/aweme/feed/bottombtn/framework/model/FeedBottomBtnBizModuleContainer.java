package com.ss.android.ugc.aweme.feed.bottombtn.framework.model;

import android.content.Context;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnAbility;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnBizModule;
import com.ss.android.ugc.aweme.feed.bottombtn.framework.service.IFeedBottomBtnPresenter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS544S0200000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedBottomBtnBizModuleContainer {
    public final IFeedBottomBtnBizModule LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;

    public final IFeedBottomBtnPresenter LIZ() {
        return (IFeedBottomBtnPresenter) this.LIZIZ.getValue();
    }

    public FeedBottomBtnBizModuleContainer(Context context, IFeedBottomBtnAbility ability, IFeedBottomBtnBizModule module) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(ability, "ability");
        Intrinsics.checkNotNullParameter(module, "module");
        this.LIZ = module;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS544S0200000_19(this, ability, 53));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS544S0200000_19(context, this, 52));
    }
}
