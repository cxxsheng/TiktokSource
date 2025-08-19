package com.ss.android.ugc.aweme.feed.avatar_entrance.bussiness;

import X.C1IUN;
import X.C807150Veg;
import X.C816150VtC;
import X.C816160VtD;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.avatar_entrance.FeedAvatarEntranceIdentify;
import com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceFactory;
import com.ss.android.ugc.aweme.feed.avatar_entrance.ab.FeedCommonAvatarEntranceExp;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedAISearchModule;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class FeedAISearchEntranceFactory implements IFeedAvatarEntranceFactory {
    public static volatile FeedAISearchEntranceFactory LIZ;

    public static FeedAISearchEntranceFactory LJIIIZ() {
        if (LIZ == null) {
            synchronized (FeedAISearchEntranceFactory.class) {
                if (LIZ == null) {
                    LIZ = new FeedAISearchEntranceFactory();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceFactory
    public final int LIZJ() {
        return R.id.aca;
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceFactory
    public final int LJ() {
        return R.drawable.__res_0x7f082abc;
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceFactory
    public final String LJI() {
        return "隐藏首页AI搜索快捷入口？";
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceFactory
    public final int LJII() {
        return R.layout.__res_0x7f0d07d0;
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceFactory
    public final String LJIIIIZZ() {
        return "首页AI搜索快捷入口";
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceFactory
    public final FeedAvatarEntranceIdentify LJFF() {
        return FeedAvatarEntranceIdentify.AI_SEARCH;
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceFactory
    public final boolean isEnable() {
        return FeedCommonAvatarEntranceExp.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceFactory
    public final boolean LIZIZ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return C1IUN.LIZJ.LLZILL().showFeedAISearchEntrance(eventType);
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceFactory
    public final QUIModule LIZLLL(int i) {
        return new FeedAISearchModule(R.id.ek0);
    }

    @Override // com.ss.android.ugc.aweme.feed.avatar_entrance.IFeedAvatarEntranceFactory
    public final int LIZ(VideoItemParams videoItemParams) {
        C816160VtD c816160VtDLIZ;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        C816150VtC c816150VtC = (C816150VtC) FeedCommonAvatarEntranceExp.LIZIZ.getValue();
        if (c816150VtC != null && (c816160VtDLIZ = c816150VtC.LIZ()) != null && c816160VtDLIZ.LIZ() && FeedCommonAvatarEntranceExp.LIZIZ() && FeedCommonAvatarEntranceExp.LIZ()) {
            return 8;
        }
        return C807150Veg.LIZ(videoItemParams);
    }
}
