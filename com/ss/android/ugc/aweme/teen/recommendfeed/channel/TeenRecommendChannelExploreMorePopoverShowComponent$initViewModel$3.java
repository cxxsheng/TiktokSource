package com.ss.android.ugc.aweme.teen.recommendfeed.channel;

import X.C1305840jyd;
import X.InterfaceC1308480k2t;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.teen.homepage.api.channel.TeenFeedChannelSelectActivityVM;
import com.ss.android.ugc.aweme.teen.homepage.api.channel.TeenFeedChannelSelectActivityVMKt;
import com.ss.android.ugc.aweme.teen.homepage.api.setting.TeenHomeFeedChannelConfig;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes22.dex */
public final /* synthetic */ class TeenRecommendChannelExploreMorePopoverShowComponent$initViewModel$3 extends FunctionReferenceImpl implements Function1<Aweme, Unit> {
    public TeenRecommendChannelExploreMorePopoverShowComponent$initViewModel$3(Object obj) {
        super(1, obj, TeenRecommendChannelExploreMorePopoverShowComponent.class, "onCurPlayedSource", "onCurPlayedSource(Lcom/ss/android/ugc/aweme/feed/model/Aweme;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Aweme aweme) {
        invoke2(aweme);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(Aweme aweme) {
        String aid;
        long curPosition;
        int duration;
        InterfaceC1308480k2t interfaceC1308480k2t;
        Aweme aweme2;
        TeenRecommendChannelExploreMorePopoverShowComponent teenRecommendChannelExploreMorePopoverShowComponent = (TeenRecommendChannelExploreMorePopoverShowComponent) this.receiver;
        if ((!TeenFeedChannelSelectActivityVMKt.isRecommendChannel((TeenFeedChannelSelectActivityVM) teenRecommendChannelExploreMorePopoverShowComponent.b.getValue())) && aweme != null && (aid = aweme.getAid()) != null) {
            C1305840jyd c1305840jyd = (C1305840jyd) teenRecommendChannelExploreMorePopoverShowComponent.d.getValue();
            String aid2 = null;
            if (c1305840jyd != null && (aweme2 = c1305840jyd.b) != null) {
                aid2 = aweme2.getAid();
            }
            C1305840jyd c1305840jyd2 = (C1305840jyd) teenRecommendChannelExploreMorePopoverShowComponent.d.getValue();
            if (c1305840jyd2 != null && (interfaceC1308480k2t = c1305840jyd2.a) != null) {
                curPosition = interfaceC1308480k2t.getCurPosition();
            } else {
                curPosition = 0;
            }
            Video video = aweme.getVideo();
            if (video != null) {
                duration = video.getDuration();
            } else {
                duration = 0;
            }
            if (Integer.valueOf(duration).intValue() > 0) {
                float fIntValue = curPosition / r3.intValue();
                teenRecommendChannelExploreMorePopoverShowComponent.f.add(aid);
                boolean zContains = CollectionsKt___CollectionsKt.contains(teenRecommendChannelExploreMorePopoverShowComponent.f, aid2);
                boolean zContains2 = CollectionsKt___CollectionsKt.contains(teenRecommendChannelExploreMorePopoverShowComponent.h, aid2);
                if (zContains && !zContains2 && fIntValue < TeenHomeFeedChannelConfig.get().getFeedChannelPlayCompletedLimit()) {
                    if (aid2 != null) {
                        teenRecommendChannelExploreMorePopoverShowComponent.g.add(aid2);
                    }
                } else {
                    teenRecommendChannelExploreMorePopoverShowComponent.g.clear();
                }
                teenRecommendChannelExploreMorePopoverShowComponent.LLIIZ();
            }
        }
    }
}
