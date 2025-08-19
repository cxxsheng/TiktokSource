package com.ss.android.ugc.aweme.feed.avatar_entrance.bussiness;

import X.C816150VtC;
import X.C816160VtD;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.avatar_entrance.FeedAvatarEntranceIdentify;
import com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceFactory;
import com.ss.android.ugc.aweme.feed.avatar_entrance.ab.FeedCommonAvatarEntranceExp;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.flow.api.IFlowBizService;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedFlowEntranceFactory implements IFeedAvatarEntranceFactory {
    public static volatile FeedFlowEntranceFactory LIZ;

    public static FeedFlowEntranceFactory LJIIIZ() {
        if (LIZ == null) {
            synchronized (FeedFlowEntranceFactory.class) {
                if (LIZ == null) {
                    LIZ = new FeedFlowEntranceFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceFactory
    public final int LIZJ() {
        return R.id.i_1_res_0x7f0a3fcd;
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceFactory
    public final int LJ() {
        return R.drawable.__res_0x7f082c03;
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceFactory
    public final String LJI() {
        return "隐藏首页豆包快捷入口？";
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceFactory
    public final int LJII() {
        return R.layout.__res_0x7f0d0869;
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceFactory
    public final String LJIIIIZZ() {
        return "首页豆包快捷入口";
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceFactory
    public final FeedAvatarEntranceIdentify LJFF() {
        return FeedAvatarEntranceIdentify.FLOW;
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceFactory
    public final boolean isEnable() {
        return FeedCommonAvatarEntranceExp.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceFactory
    public final QUIModule LIZLLL(int i) {
        return IFlowBizService.Companion.get().LJIILJJIL(R.id.ek0, i);
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceFactory
    public final boolean LIZIZ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (IFlowBizService.Companion.get().LJIILLIIL(null, eventType) != 8) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceFactory
    public final int LIZ(VideoItemParams videoItemParams) {
        C816160VtD c816160VtDLIZJ;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        C816150VtC c816150VtC = (C816150VtC) FeedCommonAvatarEntranceExp.LIZIZ.getValue();
        if (c816150VtC != null && (c816160VtDLIZJ = c816150VtC.LIZJ()) != null && c816160VtDLIZJ.LIZ() && FeedCommonAvatarEntranceExp.LIZIZ() && FeedCommonAvatarEntranceExp.LIZJ()) {
            return 8;
        }
        return IFlowBizService.Companion.get().LJIILLIIL(videoItemParams, null);
    }
}
