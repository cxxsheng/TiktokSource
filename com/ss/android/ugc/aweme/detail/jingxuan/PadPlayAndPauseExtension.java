package com.ss.android.ugc.aweme.detail.jingxuan;

import X.C03AH;
import X.C03B7;
import X.C1068800doJ;
import X.C928210a9Y;
import X.InterfaceC1992507kW;
import com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension;
import com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.jingxuan.core.experiment.JXPadCleanModeExp;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.AFLambdaS297S0000000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class PadPlayAndPauseExtension implements IExtendTrackExtension {
    public static volatile PadPlayAndPauseExtension LIZJ;
    public final Set<String> LIZ = SetsKt__SetsKt.setOf((Object[]) new String[]{"click_video_play", "video_play_pause"});
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS297S0000000_1.get$arr$(179));

    public static PadPlayAndPauseExtension LIZJ() {
        if (LIZJ == null) {
            synchronized (PadPlayAndPauseExtension.class) {
                if (LIZJ == null) {
                    LIZJ = new PadPlayAndPauseExtension();
                }
            }
        }
        return LIZJ;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final boolean LIZIZ(String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (this.LIZ.contains(eventName) && ((Boolean) this.LIZIZ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ies.ugc.aweme.track.extend.IExtendTrackExtension
    public final void LIZ(String eventName, C03B7 params, C03AH contextGetter) {
        String eventType;
        IFeedViewHolder iFeedViewHolder;
        VideoItemParams videoItemParams;
        FeedParam feedParamLJJ;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(contextGetter, "contextGetter");
        C928210a9Y c928210a9Y = (C928210a9Y) contextGetter.get(C928210a9Y.class);
        if (c928210a9Y != null && (iFeedViewHolder = c928210a9Y.LIZ) != null && (videoItemParams = iFeedViewHolder.getVideoItemParams()) != null && (feedParamLJJ = videoItemParams.LJJ()) != null) {
            eventType = feedParamLJJ.getEventType();
        } else {
            eventType = null;
        }
        if (!JXPadCleanModeExp.LIZ(eventType)) {
            return;
        }
        if (Intrinsics.areEqual(eventName, "click_video_play")) {
            C1068800doJ.LIZ(params, "enter_method", "click_double_play", InterfaceC1992507kW.LIZ);
        } else {
            if (!Intrinsics.areEqual(eventName, "video_play_pause")) {
                return;
            }
            C1068800doJ.LIZ(params, "enter_method", "click_double_pause", InterfaceC1992507kW.LIZ);
        }
    }
}
