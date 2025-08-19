package com.ss.android.ugc.aweme.hotspot.xtab.common;

import X.C1360120lOB;
import X.C1690660tzJ;
import X.InterfaceC1659530tB6;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScopeKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes54.dex */
public final class HotSpotFeedComponent extends AbsFeedComponent {
    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "HotSpotFeedComponent";
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroy() {
        HotSpotMultiTabBubble hotSpotMultiTabBubble = HotSpotMultiTabBubble.LIZ;
        CoroutineScopeKt.cancel$default(HotSpotMultiTabBubble.LIZIZ, null, 1, null);
        EventBusWrapper.unregister(hotSpotMultiTabBubble);
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onCreate(Bundle bundle) {
        EventBusWrapper.register(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotSpotFeedComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void handleResumeP(C1690660tzJ params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.handleResumeP(params);
        Fragment fragmentP = this.a.getFragmentP();
        if (fragmentP != null) {
            HotSpotMultiTabBubble hotSpotMultiTabBubble = HotSpotMultiTabBubble.LIZ;
            HotSpotMultiTabBubble.LIZ(fragmentP);
        }
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onTabScrollEvent(C1360120lOB event) {
        Fragment fragmentP;
        Intrinsics.checkNotNullParameter(event, "event");
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null && topTabAbility.tabViewCompletedShow("homepage_pad_hot") && (fragmentP = this.a.getFragmentP()) != null) {
            HotSpotMultiTabBubble hotSpotMultiTabBubble = HotSpotMultiTabBubble.LIZ;
            HotSpotMultiTabBubble.LIZ(fragmentP);
        }
    }
}
