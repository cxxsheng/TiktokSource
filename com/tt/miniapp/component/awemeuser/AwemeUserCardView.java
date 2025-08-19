package com.tt.miniapp.component.awemeuser;

import X.C1803110wug;
import android.app.Application;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.basebundle.MiniAppBaseBundleManager;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;
import com.bytedance.bdp.appbase.service.protocol.aweme.AwemeUserInfoModel;
import com.bytedance.bdp.appbase.service.protocol.im.ImService;
import com.bytedance.bdp.appbase.ui.contextservice.BasicUiService;
import com.bytedance.bdp.appbase.util.ResUtils;
import com.bytedance.bdp.bdpbase.util.DensityUtil;
import com.bytedance.bdp.serviceapi.hostimpl.aweme.FollowAwemeCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.base.MiniAppContext;
import com.tt.miniapp.component.Event;
import com.tt.miniapp.component.awemeuser.AwemeUserCardEvents;
import com.tt.miniapp.component.nativeview.BaseAppComponent;
import com.tt.miniapp.component.nativeview.NativeComponentService;
import com.tt.miniapp.component.nativeview.api.ComponentPositionEntity;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.view.webcore.AbsoluteLayout;
import java.util.Arrays;
import kotlin.jvm.internal.ALambdaS519S0200000_47;
import kotlin.jvm.internal.ALambdaS560S0200000_35;
import kotlin.jvm.internal.ALambdaS851S0100000_20;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.ALambdaS904S0100000_20;
import kotlin.jvm.internal.ALambdaS931S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public class AwemeUserCardView {
    public static final Companion Companion = new Companion();
    public final MiniAppContext appContext;
    public final String awemeId;
    public final ImageView btnClose;
    public final TextView btnFollow;
    public String cardId;
    public final AwemeUserCardController controller;
    public final CardEventSubscriber eventSubscriber;
    public final String expand;
    public final boolean expandVailable;
    public final View followPanelLayout;
    public boolean hasFollowStateChange;
    public boolean hasFollowed;
    public boolean isDataReady;
    public boolean isFetchDataFailed;
    public boolean isFirstResume;
    public boolean isFixed;
    public boolean isViewAdded;
    public final View nicknameAutoCompatLayout;
    public final String openId;
    public final AbsoluteLayout parent;
    public final AwemeUserCardReporter reporter;
    public final String secUid;
    public final TextView tvFollowTip;
    public final TextView tvNickname;
    public final String uid;
    public final int webviewId;

    public interface CardEventSubscriber {
        void onEvent(Event event);
    }

    public static final class Companion {
    }

    public String getFunctionType() {
        return "cp_function_component";
    }

    public final MiniAppContext getAppContext() {
        return this.appContext;
    }

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final ImageView getBtnClose() {
        return this.btnClose;
    }

    public final TextView getBtnFollow() {
        return this.btnFollow;
    }

    public final String getCardId() {
        return this.cardId;
    }

    public final CardEventSubscriber getEventSubscriber() {
        return this.eventSubscriber;
    }

    public final String getExpand() {
        return this.expand;
    }

    public final boolean getExpandVailable() {
        return this.expandVailable;
    }

    public final View getFollowPanelLayout() {
        return this.followPanelLayout;
    }

    public final boolean getHasFollowStateChange() {
        return this.hasFollowStateChange;
    }

    public final boolean getHasFollowed() {
        return this.hasFollowed;
    }

    public final View getNicknameAutoCompatLayout() {
        return this.nicknameAutoCompatLayout;
    }

    public final String getOpenId() {
        return this.openId;
    }

    public final AbsoluteLayout getParent() {
        return this.parent;
    }

    public final AwemeUserCardReporter getReporter() {
        return this.reporter;
    }

    public final String getSecUid() {
        return this.secUid;
    }

    public final TextView getTvFollowTip() {
        return this.tvFollowTip;
    }

    public final TextView getTvNickname() {
        return this.tvNickname;
    }

    public final String getUid() {
        return this.uid;
    }

    public final int getWebviewId() {
        return this.webviewId;
    }

    public final boolean isFirstResume() {
        return this.isFirstResume;
    }

    public final boolean isFixed() {
        return this.isFixed;
    }

    public final Application getContext() {
        Application applicationContext = this.appContext.getApplicationContext();
        Intrinsics.checkNotNullExpressionValue(applicationContext, "appContext.applicationContext");
        return applicationContext;
    }

    public void onAvatarClick() {
        this.controller.openUserProfile(new AwemeCardProfileCallback(this, "head"));
    }

    public final void onFetchDataFailed() {
        this.isFetchDataFailed = true;
        BdpPool.postMain(new ALambdaS851S0100000_20(this, 814));
    }

    public final void onFollowFailed() {
        BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.component.awemeuser.AwemeUserCardView.onFollowFailed.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BasicUiService basicUiService = (BasicUiService) AwemeUserCardView.this.getAppContext().getService(BasicUiService.class);
                String string = ResUtils.getString(R.string.__res_0x7f115a06);
                Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.micro…iew_follow_result_failed)");
                basicUiService.showToast(string);
            }
        });
    }

    public void onNicknameClick() {
        this.controller.openUserProfile(new AwemeCardProfileCallback(this, "nickname"));
    }

    public void onFollowClick() {
        if (this.hasFollowed) {
            this.controller.unfollow(new ALambdaS904S0100000_20(this, 342));
        } else {
            this.controller.follow(new ALambdaS904S0100000_20(this, 343));
        }
    }

    public final void onPageResume() {
        if (this.isFirstResume) {
            this.isFirstResume = false;
        } else {
            this.controller.getFollowState(new ALambdaS931S0100000_47(this, 117));
        }
    }

    public final void onUnfollowSucceed() {
        this.hasFollowed = false;
        this.hasFollowStateChange = true;
        BdpPool.runOnMain(new ALambdaS878S0100000_47(this, 291));
    }

    public final void onDestroy() {
        String str;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.parent, this.followPanelLayout);
        if (this.hasFollowed) {
            this.reporter.reportFollowResult(true, null);
            return;
        }
        if (this.hasFollowStateChange) {
            str = "user_unfollow";
        } else if (this.isFetchDataFailed) {
            str = "native_exception";
        } else {
            str = "user_cancel";
        }
        this.reporter.reportFollowResult(false, str);
    }

    public final void notifyDuplicatedCardsFollowStateChange() {
        BdpLogger.d("AwemeUserCardView", "notifyDuplicatedCardsFollowStateChange");
        for (BaseAppComponent baseAppComponent : ((NativeComponentService) this.appContext.getService(NativeComponentService.class)).getComponentsByName(this.webviewId, "followAwemeUser")) {
            if (baseAppComponent instanceof AwemeUserComponent) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("notify component ");
                sb.append(baseAppComponent);
                sb.append(" changeFollowState");
                BdpLogger.i("AwemeUserCardView", StringBuilderCache.release(sb));
                ((AwemeUserComponent) baseAppComponent).changeFollowState(this.hasFollowed, this.uid);
            }
        }
    }

    public final void setFirstResume(boolean z) {
        this.isFirstResume = z;
    }

    public final void setFixed(boolean z) {
        this.isFixed = z;
    }

    public final void setHasFollowStateChange(boolean z) {
        this.hasFollowStateChange = z;
    }

    public final void setHasFollowed(boolean z) {
        this.hasFollowed = z;
    }

    public final void setCardId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.cardId = str;
    }

    public final void updateView(AwemeUserModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        AwemeUserCardController awemeUserCardController = this.controller;
        String str = model.uid;
        Intrinsics.checkNotNullExpressionValue(str, "model.uid");
        String str2 = model.secUid;
        Intrinsics.checkNotNullExpressionValue(str2, "model.secUid");
        awemeUserCardController.updateUserIfNeeded(str, str2, new ALambdaS519S0200000_47(model, this, 30));
    }

    public final View addView(AwemeUserModel model) {
        boolean z;
        Intrinsics.checkNotNullParameter(model, "model");
        this.parent.addView(this.followPanelLayout);
        if (model.hasFixed) {
            z = model.fixed;
        } else {
            z = model.fixedPosition;
        }
        this.isFixed = z;
        setUpStyle(model);
        updatePosition(model);
        if (this.isDataReady) {
            this.reporter.reportCardShow(this.isFixed, this.hasFollowed);
        }
        this.isViewAdded = true;
        return this.followPanelLayout;
    }

    public int calculateNicknameWidth(AwemeUserModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        return (this.followPanelLayout.getLayoutParams().width - (this.followPanelLayout.getPaddingStart() * 2)) - DensityUtil.dip2px(getContext(), 152.0f);
    }

    public final void sendOnFollowAwemeUserSuccessEventToJsc(int i) {
        JsRuntimeService jsRuntimeService = (JsRuntimeService) this.appContext.getService(JsRuntimeService.class);
        C1803110wug c1803110wug = new C1803110wug();
        c1803110wug.LIZ.put("awemeId", this.awemeId);
        c1803110wug.LIZ.put("hasCallPrivateMessageView", Integer.valueOf(i));
        jsRuntimeService.sendMsgToJsCore("onFollowAwemeUserSuccess", new BdpCpApiInvokeParam(c1803110wug.LIZ).toJson().toString());
    }

    public void setUpStyle(AwemeUserModel model) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.followPanelLayout.setBackground(new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f061372)));
        this.btnFollow.getLayoutParams().width = (int) getContext().getResources().getDimension(R.dimen.__res_0x7f070775);
    }

    public void setUpUserData(AwemeUserInfoModel data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.reporter.setUpCommonData(data.getAwemeId(), data.getNickName(), data.getUid(), getFunctionType(), data.getHasFollowed());
        if (this.isViewAdded) {
            this.reporter.reportCardShow(this.isFixed, this.hasFollowed);
        }
        this.isDataReady = true;
        BdpPool.runOnMain(new ALambdaS560S0200000_35(this, data, 72));
    }

    public final class AwemeCardProfileCallback implements FollowAwemeCallback {
        public final String clickType;
        public final /* synthetic */ AwemeUserCardView this$0;

        @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.FollowAwemeCallback
        public void onFollowAwemeResult(Boolean bool) {
            String str;
            if (bool != null) {
                if (!Intrinsics.areEqual(bool, Boolean.valueOf(this.this$0.getHasFollowed()))) {
                    AwemeUserCardReporter reporter = this.this$0.getReporter();
                    boolean zIsFixed = this.this$0.isFixed();
                    String str2 = this.clickType;
                    if (bool.booleanValue()) {
                        str = "success_by_profile";
                    } else {
                        str = "fail_by_profile";
                    }
                    reporter.reportCardClickResult(zIsFixed, str2, str);
                }
                if (Intrinsics.areEqual(bool, Boolean.TRUE) && !Intrinsics.areEqual(bool, Boolean.valueOf(this.this$0.getHasFollowed()))) {
                    this.this$0.sendOnFollowAwemeUserSuccessEventToJsc(0);
                }
            }
        }

        public AwemeCardProfileCallback(AwemeUserCardView awemeUserCardView, String clickType) {
            Intrinsics.checkNotNullParameter(clickType, "clickType");
            this.this$0 = awemeUserCardView;
            this.clickType = clickType;
        }

        @Override // com.bytedance.bdp.serviceapi.hostimpl.aweme.FollowAwemeCallback
        public void onFailure(int i, String str) {
            CardEventSubscriber eventSubscriber = this.this$0.getEventSubscriber();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("openAwemeUserProfile callback failed, ");
            sb.append(str);
            String str2 = String.format("open user profile failed, %s", Arrays.copyOf(new Object[]{StringBuilderCache.release(sb)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            eventSubscriber.onEvent(new AwemeUserCardEvents.OnErrorEvent(18, str2, "F"));
            this.this$0.getReporter().reportCardClickResult(this.this$0.isFixed(), this.clickType, "fail");
        }
    }

    public void changeFollowBtnStyle(boolean z) {
        if (z) {
            this.btnFollow.setText(ResUtils.getString(R.string.__res_0x7f115a08));
            this.btnFollow.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0612fc));
            Drawable background = this.btnFollow.getBackground();
            Intrinsics.checkNotNull(background, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
            ((GradientDrawable) background).setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0612fb));
            return;
        }
        this.btnFollow.setText(ResUtils.getString(R.string.__res_0x7f115a05));
        this.btnFollow.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0612fa));
        Drawable background2 = this.btnFollow.getBackground();
        Intrinsics.checkNotNull(background2, "null cannot be cast to non-null type android.graphics.drawable.GradientDrawable");
        ((GradientDrawable) background2).setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getContext().getResources(), R.color.__res_0x7f0612f9));
    }

    public final void onFollowSucceed(int i) {
        int i2 = 1;
        this.hasFollowed = true;
        this.hasFollowStateChange = true;
        BdpPool.runOnMain(new Runnable() { // from class: com.tt.miniapp.component.awemeuser.AwemeUserCardView.onFollowSucceed.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                AwemeUserCardView.this.changeFollowBtnStyle(true);
                BasicUiService basicUiService = (BasicUiService) AwemeUserCardView.this.getAppContext().getService(BasicUiService.class);
                String string = ResUtils.getString(R.string.__res_0x7f115a07);
                Intrinsics.checkNotNullExpressionValue(string, "getString(R.string.micro…ew_follow_result_succeed)");
                basicUiService.showToast(string);
                AwemeUserCardView.this.notifyDuplicatedCardsFollowStateChange();
            }
        });
        if (this.expandVailable && i == 1 && Intrinsics.areEqual("authorizePrivateMessage", this.expand) && !TextUtils.isEmpty(this.openId)) {
            ImService imService = (ImService) this.appContext.getService(ImService.class);
            String appId = this.appContext.getAppInfo().getAppId();
            String str = "";
            if (appId == null) {
                appId = "";
            }
            String str2 = this.openId;
            if (str2 != null) {
                str = str2;
            }
            imService.openAuthorizePrivateMessageSchema(appId, str, "mp_follow_account", 1);
        } else {
            i2 = 0;
        }
        sendOnFollowAwemeUserSuccessEventToJsc(i2);
    }

    public final void updatePosition(AwemeUserModel awemeUserModel) {
        ViewGroup.LayoutParams layoutParams = this.followPanelLayout.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type com.tt.miniapp.view.webcore.AbsoluteLayout.LayoutParams");
        AbsoluteLayout.LayoutParams layoutParams2 = (AbsoluteLayout.LayoutParams) layoutParams;
        if (awemeUserModel.hasPosition) {
            ComponentPositionEntity componentPositionEntity = awemeUserModel.position;
            ((ViewGroup.LayoutParams) layoutParams2).width = componentPositionEntity.width;
            ((ViewGroup.LayoutParams) layoutParams2).height = componentPositionEntity.height;
            layoutParams2.x = componentPositionEntity.left;
            layoutParams2.y = componentPositionEntity.top - this.parent.getWebScrollY();
        } else {
            if (awemeUserModel.hasWidth) {
                ((ViewGroup.LayoutParams) layoutParams2).width = awemeUserModel.width;
            }
            if (awemeUserModel.hasHeight) {
                ((ViewGroup.LayoutParams) layoutParams2).height = awemeUserModel.height;
            }
            if (awemeUserModel.hasX & awemeUserModel.hasY) {
                layoutParams2.x = awemeUserModel.x;
                layoutParams2.y = awemeUserModel.y - this.parent.getWebScrollY();
            }
        }
        int i = 0;
        if (awemeUserModel.hasPadding) {
            View view = this.followPanelLayout;
            int i2 = awemeUserModel.padding;
            view.setPadding(i2, 0, i2, 0);
        }
        if (this.isFixed) {
            layoutParams2.isFixed = true;
            layoutParams2.zIndex = UserPublishActiveness.INVALID_VALUE;
        } else {
            layoutParams2.isFixed = false;
            layoutParams2.zIndex = 0;
        }
        if (awemeUserModel.hasHidden) {
            View view2 = this.followPanelLayout;
            if (awemeUserModel.hidden) {
                i = 8;
            }
            view2.setVisibility(i);
        }
        this.nicknameAutoCompatLayout.getLayoutParams().width = calculateNicknameWidth(awemeUserModel);
        this.followPanelLayout.requestLayout();
    }

    public final void onFollowStateChangeSilently(boolean z, String str) {
        if (Intrinsics.areEqual(str, this.uid)) {
            this.hasFollowed = z;
            this.hasFollowStateChange = true;
            changeFollowBtnStyle(z);
        }
    }

    public AwemeUserCardView(MiniAppContext appContext, AbsoluteLayout parent, int i, String uid, String secUid, String str, String str2, String str3, CardEventSubscriber eventSubscriber) throws Throwable {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(parent, "parent");
        Intrinsics.checkNotNullParameter(uid, "uid");
        Intrinsics.checkNotNullParameter(secUid, "secUid");
        Intrinsics.checkNotNullParameter(eventSubscriber, "eventSubscriber");
        this.appContext = appContext;
        this.parent = parent;
        this.webviewId = i;
        this.uid = uid;
        this.secUid = secUid;
        this.openId = str;
        this.expand = str2;
        this.awemeId = str3;
        this.eventSubscriber = eventSubscriber;
        this.cardId = "";
        this.isFirstResume = true;
        this.controller = new AwemeUserCardController(uid, secUid, appContext, this);
        this.reporter = new AwemeUserCardReporter(appContext);
        this.expandVailable = MiniAppBaseBundleManager.INSTANCE.getCurrentVersionInfo().getUpdateVersionInt() >= 3070000;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d24f3, parent, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "from(getContext())\n     …ew_follow, parent, false)");
        this.followPanelLayout = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.cj8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "followPanelLayout.findVi….btn_live_preview_follow)");
        this.btnFollow = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2ly_res_0x7f0ab9ed);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "followPanelLayout.findVi…live_preview_follow_name)");
        this.tvNickname = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2aa_res_0x7f0ab817);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "followPanelLayout.findVi…(R.id.tv_follow_user_tip)");
        this.tvFollowTip = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.m8__res_0x7f0a58bc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "followPanelLayout.findVi…ive_preview_follow_close)");
        this.btnClose = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.od__res_0x7f0a6077);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "followPanelLayout.findVi…ickname_auto_compat_area)");
        this.nicknameAutoCompatLayout = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
    }
}
