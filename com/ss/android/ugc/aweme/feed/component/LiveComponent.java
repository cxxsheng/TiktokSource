package com.ss.android.ugc.aweme.feed.component;

import X.C1328480kZ9;
import X.C1EWD;
import X.C927410a8G;
import X.C927510a8Q;
import X.C928580aA9;
import X.InterfaceC1659530tB6;
import X.InterfaceC20106713f4;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent;
import com.ss.android.ugc.aweme.feed.setting.LiveSearchSlideJerkOptAB;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS547S0200000_22;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class LiveComponent extends AbsFeedComponent {
    public final Lazy j;

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, X.C0O4J
    public final String key() {
        return "LiveComponent";
    }

    public final boolean LJL() {
        BaseListFragmentPanel baseListFragmentPanel;
        InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
        String eventType = null;
        if ((interfaceC1659530tB6 instanceof BaseListFragmentPanel) && (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC1659530tB6) != null && baseListFragmentPanel.isInDetailPage()) {
            FeedParam param = baseListFragmentPanel.getParam();
            if (param != null) {
                eventType = param.getEventType();
            }
            if (C927410a8G.LIZ(eventType)) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onDestroyView() {
        super.onDestroyView();
        Fragment fragment = getFragment();
        if (fragment != null) {
            C1328480kZ9.LIZ(fragment).LIZLLL(InterfaceC20106713f4.class, (C928580aA9) this.j.getValue());
        }
        if (LJJZ()) {
            C927510a8Q.LIZJ();
        }
    }

    public final boolean LJJZ() {
        BaseListFragmentPanel baseListFragmentPanel;
        try {
            InterfaceC1659530tB6 interfaceC1659530tB6 = this.a;
            if (!(interfaceC1659530tB6 instanceof BaseListFragmentPanel) || (baseListFragmentPanel = (BaseListFragmentPanel) interfaceC1659530tB6) == null || !baseListFragmentPanel.isInDetailPage()) {
                return false;
            }
            if (!LiveSearchSlideJerkOptAB.LIZ() || LJL()) {
                if (!LiveSearchSlideJerkOptAB.LIZIZ()) {
                    return false;
                }
                if (!LJL()) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.com3.LiveComponent", "enableDetailLiveSlideJerkOpt", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("LiveComponent", "enableDetailLiveSlideJerkOpt error:" + e);
            return false;
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onPageScrollStateChanged(int i) {
        C927510a8Q.LIZLLL(i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveComponent(InterfaceC1659530tB6 feedContext) {
        super(feedContext);
        Intrinsics.checkNotNullParameter(feedContext, "feedContext");
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS547S0200000_22(this, feedContext, 171));
    }

    @Override // com.ss.android.ugc.aweme.feed.plato.core.AbsFeedComponent, com.ss.android.ugc.aweme.feed.plato.core.IFeedLifeComponent
    public final void onViewCreated(View view, Bundle bundle) {
        Fragment fragment = getFragment();
        if (fragment != null) {
            C1328480kZ9.LIZ(fragment).LIZIZ(InterfaceC20106713f4.class, (C928580aA9) this.j.getValue());
        }
        if (LJJZ()) {
            C927510a8Q.LIZ = true;
            C1EWD.LIZJ(4, "LiveExternalTaskManager", "init success");
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0045  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJLIL(com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder r4, com.ss.android.ugc.aweme.feed.model.Aweme r5) {
        /*
            r3 = this;
            if (r4 == 0) goto L5e
            if (r5 == 0) goto L5e
            boolean r0 = r3.LJL()
            r2 = 1
            if (r0 != 0) goto L4e
            java.lang.String r0 = r3.getEventType()
            boolean r0 = X.C928590aAA.LIZ(r0)
            if (r0 == 0) goto L45
            X.0tB6 r1 = r3.a
            boolean r0 = r1 instanceof com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel
            if (r0 == 0) goto L4e
            com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel r1 = (com.ss.android.ugc.aweme.feed.panel.BaseListFragmentPanel) r1
            if (r1 == 0) goto L4e
            com.ss.android.ugc.aweme.feed.param.FeedParam r0 = r1.getParam()
            if (r0 == 0) goto L4e
            boolean r0 = r0.isCommerceHybridPage()
            if (r0 != r2) goto L4e
            com.bytedance.android.livesdkapi.service.ILiveService r0 = com.bytedance.android.livesdkapi.TTLiveService.getLiveService()
            if (r0 == 0) goto L4e
            com.bytedance.android.livesdkapi.service.ILiveService r2 = com.bytedance.android.livesdkapi.TTLiveService.getLiveService()
            java.lang.String r1 = "live_detail_enable_multi_player"
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            java.lang.Object r0 = r2.getLiveSettingValue(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L4e
        L45:
            X.0tB6 r0 = r3.a
            com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext r0 = r0.feedPlayerContext()
            r0.LJJIII()
        L4e:
            com.ss.android.ugc.aweme.feed.adapter.IFeedPlayerView r2 = r4.getFeedPlayerView()
            if (r2 == 0) goto L5e
            int r1 = r2.getContentType()
            r0 = 2
            if (r1 != r0) goto L5e
            r2.resumeFeedPlay(r5)
        L5e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.component.LiveComponent.LJLIL(com.ss.android.ugc.aweme.feed.adapter.IFeedViewHolder, com.ss.android.ugc.aweme.feed.model.Aweme):void");
    }
}
