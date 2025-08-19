package com.ss.android.ugc.aweme.live.feedpage;

import X.C0ZUK;
import X.InterfaceC1659530tB6;
import X.InterfaceC21587719Ts;
import android.view.MotionEvent;
import androidx.lifecycle.LiveData;
import com.bytedance.android.live.strategy.api.IStrategyService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.android.ugc.aweme.base.common.ServiceCache;
import com.ss.android.ugc.aweme.common.widget.VerticalViewPager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.proxy.service.ILiveSDKService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveTouchPullStreamComponent extends AbsFeedComponent implements InterfaceC21587719Ts {
    public boolean j;
    public long k;
    public final Lazy l;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LiveTouchPullStreamComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStart() {
        VerticalViewPager verticalViewPager = (VerticalViewPager) this.l.getValue();
        if (verticalViewPager != null) {
            verticalViewPager.LJIIJJI(this);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onStop() {
        List<InterfaceC21587719Ts> list;
        VerticalViewPager verticalViewPager = (VerticalViewPager) this.l.getValue();
        if (verticalViewPager != null && (list = verticalViewPager.V2) != null) {
            ((ArrayList) list).remove(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveTouchPullStreamComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.l = LazyKt__LazyJVMKt.lazy(new ALambdaS832S0100000_1(feedContext, 329));
    }

    @Override // X.InterfaceC21587719Ts
    public final void onTouch(MotionEvent motionEvent) {
        if (motionEvent != null && motionEvent.getAction() == 0 && this.j) {
            EventBusWrapper.post(new C0ZUK(this.k));
            this.j = false;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageSelected(int i) {
        long roomId;
        LiveData factor$default;
        Boolean bool;
        super.onPageSelected(i);
        List<Aweme> listV3 = this.a.feedDataContext().v3();
        Lazy lazy = ServiceCache.LIZ;
        IStrategyService iStrategyService = (IStrategyService) ((ILiveSDKService) ServiceCache.LIZJ(ILiveSDKService.class, false)).getService(IStrategyService.class);
        if (iStrategyService != null && (factor$default = IStrategyService.DefaultImpls.getFactor$default(iStrategyService, "preview_touch_wormhole", Boolean.FALSE, false, false, 12, null)) != null && (bool = (Boolean) factor$default.getValue()) != null) {
            bool.booleanValue();
        }
        Aweme aweme = (Aweme) CollectionsKt___CollectionsKt.getOrNull(listV3, i + 1);
        if (aweme != null) {
            this.j = aweme.isLive();
            IRoom liveRoom = aweme.getLiveRoom();
            if (liveRoom != null) {
                roomId = liveRoom.getRoomId();
            } else {
                roomId = 0;
            }
            this.k = roomId;
        }
    }
}
