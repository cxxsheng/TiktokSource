package com.bytedance.locallife.aweme.groupon.bizmodule.multitab.component.guesslike;

import X.C977870bRe;
import X.C982670bZO;
import X.C983210baG;
import X.InterfaceC984800bcp;
import com.bytedance.locallife.aweme.groupon.bizmodule.multitab.component.guesslike.root.IGuessLikeFeedComponentFactory;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class GuessLikeFeedPartlyRefreshComponentFactory implements IGuessLikeFeedComponentFactory {
    public static GuessLikeFeedPartlyRefreshComponentFactory LIZJ() {
        return new GuessLikeFeedPartlyRefreshComponentFactory();
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.multitab.component.guesslike.root.IGuessLikeFeedComponentFactory
    public final String getId() {
        return "GuessLikeFeedPartlyRefreshComponent";
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.multitab.component.guesslike.root.IGuessLikeFeedComponentFactory
    public final int priority() {
        return C983210baG.LIZ();
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.multitab.component.guesslike.root.IGuessLikeFeedComponentFactory
    public final void LIZ(C982670bZO feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.bytedance.locallife.aweme.groupon.bizmodule.multitab.component.guesslike.root.IGuessLikeFeedComponentFactory
    public final InterfaceC984800bcp LIZIZ(C982670bZO feedContext) {
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        return new C977870bRe(feedContext);
    }
}
