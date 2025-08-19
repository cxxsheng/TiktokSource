package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.route;

import X.AbstractC2204171B8i;
import X.C0ME3;
import X.C1686610tsm;
import X.C1686900ttF;
import X.C1688630tw2;
import X.C1690690tzM;
import android.graphics.Rect;
import android.view.View;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.ml.video.channel.strategy.RecommendByPlayProgressStrategy;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.ALambdaS864S0100000_33;
import kotlin.jvm.internal.ALambdaS917S0100000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes28.dex */
public final class RouteInnerPresenter extends AbstractC2204171B8i {
    public static long g;
    public static final /* synthetic */ int h = 0;
    public Rect c;
    public boolean d;
    public int e;
    public final Lazy a = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 658));
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 655));
    public final Lazy f = LazyKt__LazyJVMKt.lazy(new ALambdaS864S0100000_33(this, 656));

    public final View LIZ() {
        return (View) this.b.getValue();
    }

    public final void LIZIZ(Aweme aweme) {
        Video video;
        int duration;
        if (aweme != null && (video = aweme.getVideo()) != null && (duration = video.getDuration()) > 0) {
            CoroutineScope coroutineScope = RecommendByPlayProgressStrategy.LIZ;
            RecommendByPlayProgressStrategy.LIZLLL((((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition() * 1.0f) / duration, aweme.getAid());
            C1686900ttF.LIZIZ((int) ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition(), aweme.getAid());
        }
    }

    @Override // X.AbstractC2204171B8i
    public final void onCardViewCreated(View itemView) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        super.onCardViewCreated(itemView);
        getCardContext().LJIIIZ(Reflection.getOrCreateKotlinClass(C1686610tsm.class), new ALambdaS506S0200000_33(this, itemView, 61));
        C0ME3 pageContext = getPageContext();
        pageContext.WE0(Reflection.getOrCreateKotlinClass(C1688630tw2.class), pageContext.getFragment(), Dispatchers.getMain().getImmediate(), new ALambdaS917S0100000_33(this, 437));
    }
}
