package com.tt.miniapp.component.awemeuser;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeUserInfoModel;
import com.bytedance.bdp.bdpbase.util.UIUtils;
import com.ss.android.ugc.aweme.R;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.awemeuser.AwemeUserCardEvents;
import com.tt.miniapp.component.awemeuser.AwemeUserCardView;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class LivePreviewAwemeUserCardView extends AwemeUserCardView {
    @Override // com.tt.miniapp.component.awemeuser.AwemeUserCardView
    public String getFunctionType() {
        return "platform_function_component";
    }

    @Override // com.tt.miniapp.component.awemeuser.AwemeUserCardView
    public void onAvatarClick() {
        super.onAvatarClick();
        getEventSubscriber().onEvent(new AwemeUserCardEvents.OnClickAvatar());
    }

    @Override // com.tt.miniapp.component.awemeuser.AwemeUserCardView
    public void onNicknameClick() {
        super.onNicknameClick();
        getEventSubscriber().onEvent(new AwemeUserCardEvents.OnClickNickname());
    }

    @Override // com.tt.miniapp.component.awemeuser.AwemeUserCardView
    public void onFollowClick() {
        super.onFollowClick();
        getEventSubscriber().onEvent(new AwemeUserCardEvents.OnClickFollow(getHasFollowed()));
    }

    @Override // com.tt.miniapp.component.awemeuser.AwemeUserCardView
    public int calculateNicknameWidth(AwemeUserModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return (int) getContext().getResources().getDimension(R.dimen.__res_0x7f07077a);
    }

    @Override // com.tt.miniapp.component.awemeuser.AwemeUserCardView
    public void changeFollowBtnStyle(boolean z) {
        super.changeFollowBtnStyle(z);
        if (z) {
            getBtnFollow().setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f06131f));
        }
    }

    @Override // com.tt.miniapp.component.awemeuser.AwemeUserCardView
    public void setUpUserData(AwemeUserInfoModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        super.setUpUserData(data);
        BdpPool.runOnMain(new ALambdaS878S0100000_47(this, 292));
    }

    @Override // com.tt.miniapp.component.awemeuser.AwemeUserCardView
    public void setUpStyle(AwemeUserModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        getFollowPanelLayout().setVisibility(0);
        getFollowPanelLayout().setAlpha(0.0f);
        getFollowPanelLayout().animate().alpha(1.0f).setDuration(300L).start();
        getFollowPanelLayout().setBackground(getContext().getDrawable(R.drawable.__res_0x7f08468f));
        getFollowPanelLayout().setElevation(getContext().getResources().getDimension(R.dimen.__res_0x7f070777));
        getBtnFollow().getLayoutParams().width = (int) getContext().getResources().getDimension(R.dimen.__res_0x7f070778);
        getBtnClose().setVisibility(0);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LivePreviewAwemeUserCardView(MiniAppContext appContext, AbsoluteLayout parent, int i, String uid, String secUid, AwemeUserCardView.CardEventSubscriber eventSubscriber) {
        super(appContext, parent, i, uid, secUid, null, null, null, eventSubscriber);
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(eventSubscriber, "eventSubscriber");
        int iDip2Px = (int) UIUtils.dip2Px(parent.getContext(), 42.0f);
        int iDip2Px2 = (int) UIUtils.dip2Px(parent.getContext(), 40.0f);
        int iDip2Px3 = (int) UIUtils.dip2Px(parent.getContext(), 12.0f);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getFollowPanelLayout(), R.id.n_u_res_0x7f0a5f92);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().width = iDip2Px;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams().height = iDip2Px2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getFollowPanelLayout(), R.id.mmg);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams().width = iDip2Px2;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams().height = iDip2Px2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getFollowPanelLayout(), R.id.mmh);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams().width = iDip2Px2;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.getLayoutParams().height = iDip2Px2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(getFollowPanelLayout(), R.id.lna);
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams().width = iDip2Px3;
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getLayoutParams().height = iDip2Px3;
    }
}
