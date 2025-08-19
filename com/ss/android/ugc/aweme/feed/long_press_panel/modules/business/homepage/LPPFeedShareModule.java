package com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage;

import X.C841600Wt9;
import X.InterfaceC841560Wt5;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.service.AccountService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.long_press_panel.base.LPPFeedbackAndControlSpace;
import com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule;
import com.ss.android.ugc.aweme.feed.long_press_panel.ui.framework.LongPressPanelCommonItemView;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class LPPFeedShareModule extends LongPressPanelAbsModule {
    public final Lazy g = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(813));
    public final LPPFeedbackAndControlSpace h = LPPFeedbackAndControlSpace.PRIORITY_FEED_SHARE;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "LPPFeedShareModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final InterfaceC841560Wt5 LJJ() {
        return this.h;
    }

    public final String LJJIL() {
        if (TextUtils.equals(getEnterFrom(), "chat")) {
            return "chat_video";
        }
        return getEnterFrom();
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final void onShow() {
        String curUserId = AccountService.LIZLLL().userService().getCurUserId();
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LJJIL());
        eventMapBuilderNewBuilder.appendParam("function_type", "co_play_watch");
        eventMapBuilderNewBuilder.appendParam("anchor_id", curUserId);
        eventMapBuilderNewBuilder.appendParam("event_page", "trans_layer");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_icon_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPFeedShareModule", "com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPFeedShareModule", "onShow", "()V", "0");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0026  */
    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJJIII(com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams r9) {
        /*
            r8 = this;
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.getAweme()
            r3 = 1
            r7 = 0
            if (r0 == 0) goto L4f
            com.bytedance.android.livesdkapi.depend.model.live.IRoom r0 = r0.getLiveRoom()
            if (r0 == 0) goto L4f
            com.bytedance.android.livesdkapi.depend.model.live.Room r6 = com.bytedance.android.livesdkapi.util.AwemeUtilsKt.toRoom(r0)
            if (r6 == 0) goto L4f
            com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData r0 = r6.paidLiveData
            if (r0 == 0) goto L2c
            int r0 = r0.paidType
            long r4 = (long) r0
            r1 = 1
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 != 0) goto L2c
        L26:
            r0 = 0
        L27:
            r4 = 8
            if (r0 != 0) goto L5a
            return r4
        L2c:
            boolean r0 = r6.isPaidSubscribeRoom()
            if (r0 == r3) goto L26
            boolean r0 = r6.isOfficialChannelRoom
            if (r0 == r3) goto L26
            long r4 = r6.getLiveRoomMode()
            r1 = 5
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 == 0) goto L26
            com.bytedance.android.live.base.model.user.User r0 = r6.getOwner()
            if (r0 == 0) goto L4d
            int r0 = r0.getSecret()
            if (r0 != r3) goto L4d
            goto L26
        L4d:
            r0 = 1
            goto L27
        L4f:
            com.ss.android.ugc.aweme.feedliveshare.api.service.FlsExpService r0 = com.ss.android.ugc.aweme.feedliveshare.impl.FlsExpServiceImpl.LJIIJ()
            if (r0 == 0) goto L26
            boolean r0 = r0.LJ()
            goto L27
        L5a:
            kotlin.Lazy r0 = r8.g
            java.lang.Object r2 = r0.getValue()
            java.util.List r2 = (java.util.List) r2
            java.util.Locale r1 = java.util.Locale.ROOT
            java.lang.String r0 = "ROOT"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.String r0 = "FEED_LIVE_SHARE"
            java.lang.String r1 = r0.toLowerCase(r1)
            java.lang.String r0 = "toLowerCase(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            boolean r0 = r2.contains(r1)
            if (r0 != 0) goto L7b
            return r4
        L7b:
            r8.LJJIL()
            com.ss.android.ugc.aweme.feedliveshare.api.service.FlsExpService r1 = com.ss.android.ugc.aweme.feedliveshare.impl.FlsExpServiceImpl.LJIIJ()
            if (r1 == 0) goto Ldd
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r8.getAweme()
            boolean r0 = r1.LJI(r0)
            if (r0 != r3) goto Ldd
            X.14BS r0 = X.C14BS.LIZIZ
            X.0tPE r1 = r0.LJII()
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r0 = r0.getCurrentActivity()
            boolean r0 = r1.LLLIILIL(r0)
            if (r0 == 0) goto La1
            return r4
        La1:
            com.bytedance.ies.abmock.ABManager r2 = com.bytedance.ies.abmock.ABManager.getInstance()
            r1 = 31744(0x7c00, float:4.4483E-41)
            java.lang.String r0 = "forward_post_play_support_feed_share"
            boolean r0 = r2.getBooleanValue(r3, r0, r1, r3)
            if (r0 != 0) goto Lc2
            X.0eSH r0 = X.C1093580eSH.LIZIZ
            X.0tYD r2 = r0.LIZIZ()
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = r9.getAweme()
            java.lang.String r0 = r9.b
            boolean r0 = r2.LJIIIIZZ(r1, r0)
            if (r0 == 0) goto Lc2
            return r4
        Lc2:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r9.getAweme()
            boolean r0 = X.C21629519e6.LJJLIIIJLLLLLLLZ(r0)
            if (r0 != 0) goto Lda
            com.ss.android.ugc.aweme.account.service.IAccountUserService r0 = com.ss.android.ugc.aweme.account.AccountProxyService.userService()
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getCurUser()
            boolean r0 = r0.isOverseaNewUser()
            if (r0 == 0) goto Ldc
        Lda:
            r7 = 8
        Ldc:
            return r7
        Ldd:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.long_press_panel.modules.business.homepage.LPPFeedShareModule.LJJIII(com.ss.android.ugc.aweme.feed.long_press_panel.model.LongPressPanelParams):int");
    }

    @Override // com.ss.android.ugc.aweme.feed.long_press_panel.modules.LongPressPanelAbsModule
    public final View LJJIJ(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        Lazy<Integer> lazy = LongPressPanelCommonItemView.q;
        LongPressPanelCommonItemView longPressPanelCommonItemViewLIZ = C841600Wt9.LIZ(context, LJIL());
        longPressPanelCommonItemViewLIZ.T1(R.drawable.__res_0x7f082d9a, false);
        longPressPanelCommonItemViewLIZ.e2("一起看视频");
        longPressPanelCommonItemViewLIZ.H1();
        LJJIJL(longPressPanelCommonItemViewLIZ, new ALambdaS908S0100000_24(this, 425));
        return longPressPanelCommonItemViewLIZ;
    }
}
