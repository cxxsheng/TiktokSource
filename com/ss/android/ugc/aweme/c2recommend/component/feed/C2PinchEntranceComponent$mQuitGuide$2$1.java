package com.ss.android.ugc.aweme.c2recommend.component.feed;

import android.os.Bundle;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.c2feed.helper.ExitMethod;
import com.ss.android.ugc.aweme.feed.api.FeedC2RecommendService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes42.dex */
public /* synthetic */ class C2PinchEntranceComponent$mQuitGuide$2$1 extends FunctionReferenceImpl implements Function0<Unit> {
    public C2PinchEntranceComponent$mQuitGuide$2$1(Object obj) {
        super(0, obj, C2PinchEntranceComponent.class, "quitC2RecommendFeed", "quitC2RecommendFeed()V", 0);
    }

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Unit invoke() {
        invoke2();
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2() {
        this.receiver.getClass();
        FeedC2RecommendService.INSTANCE.setIsPinchingQuitC2Feed(true);
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("smoothScroll", false);
            bundle.putString("enterType", ExitMethod.PINCH_ZOOM_IN.getMethod());
            bundle.putString("parentTabId", "homepage_hot_container");
            bundle.putString("route_cid", "C2PinchEntranceComponent_quitC2RecommendFeed");
            topTabAbility.switchToTab("homepage_hot", bundle);
        }
    }
}
