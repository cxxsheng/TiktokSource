package com.ss.android.ugc.aweme.ml.video.channel.event;

import X.C1686900ttF;
import X.C1688600tvz;
import X.C1690690tzM;
import X.C1B6Z;
import X.C1B7M;
import X.InterfaceC2203521B5v;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.feed.controller.FeedPlayerWrapperV3;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.ml.video.channel.strategy.RecommendByPlayProgressStrategy;
import kotlin.jvm.internal.ALambdaS506S0200000_33;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes28.dex */
public final class VideoJumpComponent extends C1B6Z {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoJumpComponent(InterfaceC2203521B5v context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final void LJJ(Aweme aweme) {
        int duration;
        Video video = aweme.getVideo();
        if (video != null && (duration = video.getDuration()) > 0) {
            CoroutineScope coroutineScope = RecommendByPlayProgressStrategy.LIZ;
            RecommendByPlayProgressStrategy.LIZLLL((((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition() * 1.0f) / duration, aweme.getAid());
            C1686900ttF.LIZIZ((int) ((FeedPlayerWrapperV3) C1690690tzM.LIZJ()).getCurrentPosition(), aweme.getAid());
        }
    }

    @Override // X.C1B6Z
    public final void LJIJJLI(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        C1B7M.LIZIZ(LJIIIIZZ(), LJI(), Reflection.getOrCreateKotlinClass(C1688600tvz.class), new ALambdaS506S0200000_33(this, view, 59));
    }
}
