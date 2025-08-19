package com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive;

import X.C0FF8;
import X.C0XNL;
import X.C1382170lxk;
import X.C15IO;
import X.C15NY;
import X.C1730050v0q;
import X.C1734970v8m;
import X.C1735060v8v;
import X.C1737590vD0;
import X.C1754050vdY;
import X.C1754620veT;
import X.C1847660y4X;
import X.C1849310y7C;
import X.C20433714qi;
import X.C20553215Nv;
import X.C2245441Cnr;
import X.C2245971Coi;
import X.InterfaceC1861020yQ5;
import Y.ACListenerS40S0100000_2;
import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.StartNodeInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImLightFriendActivePushAniTimeSetting;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.ColdLaunchFriendsOnlinePushContent;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendOnlineColdLaunchNotificationWidget;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerViewStyle;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.ALambdaS172S1100000_48;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS573S0200000_48;
import kotlin.jvm.internal.ALambdaS82S2100000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class FriendOnlineColdLaunchNotificationWidget extends BaseBannerView {
    public LinearLayout actionCallIv;
    public DmtTextView actionTv;
    public final CircleImageView avatarIv;
    public final DmtTextView chatIconTv;
    public ColdLaunchFriendsOnlinePushContent curColdLaunchFriendsOnlineContent;
    public Handler delayHandler;
    public final DmtTextView descriptionTv;
    public boolean dismissRightNow;
    public final Runnable dismissRunnable;
    public EntryLightInteractionConf entryConf;
    public final View mContentView;
    public final View mRootView;
    public final CircleImageView multiAvatar1;
    public final CircleImageView multiAvatar2;
    public final RelativeLayout multiAvatarFl;
    public final DmtTextView nameTv;
    public InterfaceC1861020yQ5 streak;

    public boolean com_ss_android_ugc_aweme_im_sdk_notification_legacy_friendactive_FriendOnlineColdLaunchNotificationWidget__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_im_sdk_notification_legacy_friendactive_FriendOnlineColdLaunchNotificationWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void setActionListener(Function1<? super Integer, Unit> function1) {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public BannerViewStyle getBannerViewStyle() {
        return BannerViewStyle.PUSH;
    }

    public final void recordBtmInfo() {
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        StartNodeInfo startNodeInfo = new StartNodeInfo();
        startNodeInfo.setType("inner_push");
        btmSDK.externalEvoke(startNodeInfo);
    }

    public final void bindActionTv() {
        this.actionCallIv.setVisibility(8);
        this.actionTv.setVisibility(0);
        this.actionTv.setText(getSayHelloText());
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowShow() {
        long jLongValue;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Long lLIZIZ = ((C20433714qi) C1730050v0q.LIZ()).LIZIZ();
        if (lLIZIZ != null) {
            jLongValue = lLIZIZ.longValue();
        } else {
            jLongValue = 0;
        }
        C1754050vdY.LJ().LJLJJL(jCurrentTimeMillis + jLongValue);
        mobPushEvent("show");
    }

    private final String getSayHelloText() {
        if (C2245441Cnr.LIZ()) {
            CharSequence charSequenceLJIIIZ = LightInteractionService.LIZIZ.LJIIIZ(this.entryConf, this.actionTv.getLineHeight());
            if (!TextUtils.isEmpty(charSequenceLJIIIZ)) {
                String string = charSequenceLJIIIZ.toString();
                try {
                    boolean z = false;
                    if (StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "[", false, 2, (Object) null) && StringsKt__StringsKt.contains$default((CharSequence) string, (CharSequence) "]", false, 2, (Object) null)) {
                        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) string, new String[]{"]"}, false, 0, 6, (Object) null);
                        if (listSplit$default.size() > 1) {
                            if (((CharSequence) listSplit$default.get(1)).length() > 0) {
                                z = true;
                            }
                            if (z) {
                                return (String) listSplit$default.get(1);
                            }
                            return string;
                        }
                        return string;
                    }
                    return string;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.fri1.fri6", "gsayhel1te", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("error hapen ");
                    sb.append(e);
                    IMLog.i(StringBuilderCache.release(sb));
                    return string;
                }
            }
        }
        return "打招呼";
    }

    public FriendOnlineColdLaunchNotificationWidget() {
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d1726, this);
        this.mRootView = viewInflate;
        this.mContentView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.content);
        this.avatarIv = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.avatar_iv);
        this.multiAvatarFl = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rnk);
        this.multiAvatar1 = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rnl);
        this.multiAvatar2 = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rnm);
        this.nameTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.si5);
        this.chatIconTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dfx);
        this.descriptionTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ehv);
        this.actionTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u7_);
        this.actionCallIv = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u7__res_0x7f0a8ae3);
        this.dismissRightNow = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS40S0100000_2(this, 2841));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.actionTv, new ACListenerS40S0100000_2(this, 2842));
        this.dismissRunnable = new Runnable() { // from class: com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendOnlineColdLaunchNotificationWidget$dismissRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BaseBannerView.dismiss$default(this.a, false, false, AFLambdaS346S0000000_48.get$arr$(309), 3, null);
            }
        };
    }

    private final void bindMultiOnlineUser(final List<IMUser> list) {
        TimonTransmit.android_view_View_post(this.nameTv, new Runnable() { // from class: X.1Cnn
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int size;
                String title;
                String title2;
                List<String> avatarUrlList;
                this.a.multiAvatarFl.setVisibility(0);
                this.a.avatarIv.setVisibility(8);
                ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContent = this.a.curColdLaunchFriendsOnlineContent;
                if (coldLaunchFriendsOnlinePushContent != null && (avatarUrlList = coldLaunchFriendsOnlinePushContent.getAvatarUrlList()) != null) {
                    size = avatarUrlList.size();
                } else {
                    size = 0;
                }
                if (size >= 2) {
                    FriendOnlineColdLaunchNotificationWidget friendOnlineColdLaunchNotificationWidget = this.a;
                    CircleImageView circleImageView = friendOnlineColdLaunchNotificationWidget.multiAvatar1;
                    ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContent2 = friendOnlineColdLaunchNotificationWidget.curColdLaunchFriendsOnlineContent;
                    Intrinsics.checkNotNull(coldLaunchFriendsOnlinePushContent2);
                    List<String> avatarUrlList2 = coldLaunchFriendsOnlinePushContent2.getAvatarUrlList();
                    Intrinsics.checkNotNull(avatarUrlList2);
                    ImFrescoHelper.LIZIZ(circleImageView, avatarUrlList2.get(0), "FriendOnlineColdLaunchNotificationWidget");
                    FriendOnlineColdLaunchNotificationWidget friendOnlineColdLaunchNotificationWidget2 = this.a;
                    CircleImageView circleImageView2 = friendOnlineColdLaunchNotificationWidget2.multiAvatar2;
                    ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContent3 = friendOnlineColdLaunchNotificationWidget2.curColdLaunchFriendsOnlineContent;
                    Intrinsics.checkNotNull(coldLaunchFriendsOnlinePushContent3);
                    List<String> avatarUrlList3 = coldLaunchFriendsOnlinePushContent3.getAvatarUrlList();
                    Intrinsics.checkNotNull(avatarUrlList3);
                    ImFrescoHelper.LIZIZ(circleImageView2, avatarUrlList3.get(1), "FriendOnlineColdLaunchNotificationWidget1");
                } else if (list.size() >= 2) {
                    ImFrescoHelper.LIZ(this.a.multiAvatar1, list.get(0).getAvatarThumb(), "FriendOnlineColdLaunchNotificationWidget2");
                    ImFrescoHelper.LIZ(this.a.multiAvatar2, list.get(1).getAvatarThumb(), "FriendOnlineColdLaunchNotificationWidget3");
                }
                FriendOnlineColdLaunchNotificationWidget friendOnlineColdLaunchNotificationWidget3 = this.a;
                DmtTextView dmtTextView = friendOnlineColdLaunchNotificationWidget3.nameTv;
                ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContent4 = friendOnlineColdLaunchNotificationWidget3.curColdLaunchFriendsOnlineContent;
                String text = null;
                if (coldLaunchFriendsOnlinePushContent4 != null) {
                    title = coldLaunchFriendsOnlinePushContent4.getTitle();
                } else {
                    title = null;
                }
                if (!TextUtils.isEmpty(title)) {
                    ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContent5 = this.a.curColdLaunchFriendsOnlineContent;
                    if (coldLaunchFriendsOnlinePushContent5 != null) {
                        title2 = coldLaunchFriendsOnlinePushContent5.getTitle();
                    } else {
                        title2 = null;
                    }
                } else {
                    title2 = "你的好友上线了";
                }
                dmtTextView.setText(title2);
                FriendOnlineColdLaunchNotificationWidget friendOnlineColdLaunchNotificationWidget4 = this.a;
                DmtTextView dmtTextView2 = friendOnlineColdLaunchNotificationWidget4.descriptionTv;
                ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContent6 = friendOnlineColdLaunchNotificationWidget4.curColdLaunchFriendsOnlineContent;
                if (coldLaunchFriendsOnlinePushContent6 != null) {
                    text = coldLaunchFriendsOnlinePushContent6.getText();
                }
                dmtTextView2.setText(text);
                this.a.actionCallIv.setVisibility(8);
                this.a.actionTv.setVisibility(0);
                this.a.actionTv.setText("查看");
            }
        });
    }

    private final void bindSingleOnlineUser(final IMUser iMUser) {
        TimonTransmit.android_view_View_post(this.nameTv, new Runnable() { // from class: X.1Cno
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String title;
                String displayName;
                this.a.multiAvatarFl.setVisibility(8);
                this.a.avatarIv.setVisibility(0);
                FriendOnlineColdLaunchNotificationWidget friendOnlineColdLaunchNotificationWidget = this.a;
                DmtTextView dmtTextView = friendOnlineColdLaunchNotificationWidget.nameTv;
                ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContent = friendOnlineColdLaunchNotificationWidget.curColdLaunchFriendsOnlineContent;
                String text = null;
                if (coldLaunchFriendsOnlinePushContent != null) {
                    title = coldLaunchFriendsOnlinePushContent.getTitle();
                } else {
                    title = null;
                }
                if (!TextUtils.isEmpty(title)) {
                    ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContent2 = this.a.curColdLaunchFriendsOnlineContent;
                    if (coldLaunchFriendsOnlinePushContent2 != null) {
                        displayName = coldLaunchFriendsOnlinePushContent2.getTitle();
                    } else {
                        displayName = null;
                    }
                } else {
                    displayName = iMUser.getDisplayName();
                }
                dmtTextView.setText(displayName);
                this.a.entryConf = LightInteractionService.LIZIZ.LJIIIIZZ("click_inner_push", iMUser.getSecUid());
                this.a.bindChatIconState(iMUser);
                FriendOnlineColdLaunchNotificationWidget friendOnlineColdLaunchNotificationWidget2 = this.a;
                DmtTextView dmtTextView2 = friendOnlineColdLaunchNotificationWidget2.descriptionTv;
                ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContent3 = friendOnlineColdLaunchNotificationWidget2.curColdLaunchFriendsOnlineContent;
                if (coldLaunchFriendsOnlinePushContent3 != null) {
                    text = coldLaunchFriendsOnlinePushContent3.getText();
                }
                dmtTextView2.setText(text);
                ImFrescoHelper.LIZ(this.a.avatarIv, iMUser.getAvatarThumb(), "FriendOnlineColdLaunchNotificationWidget4");
                this.a.bindActionTv();
            }
        });
    }

    public final void bindChatIconState(IMUser iMUser) {
        String uid;
        if (iMUser != null) {
            uid = iMUser.getUid();
        } else {
            uid = null;
        }
        String strLIZJ = C1754620veT.LIZJ(uid);
        initNewStreak(strLIZJ);
        C20553215Nv.LIZIZ.LJJIJL(strLIZJ, new ALambdaS520S0200000_48(this, iMUser, 57));
    }

    public final void sendHelloText(String str) {
        BaseBannerView.dismiss$default(this, false, false, new ALambdaS82S2100000_48(this, str, C2245971Coi.LIZ(), 3), 3, null);
    }

    private final void sayHello(String str) {
        if (C2245441Cnr.LIZ() && this.entryConf != null) {
            C0FF8 c0ff8 = new C0FF8();
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZ = "";
            userRequestParam.LIZIZ = str;
            c0ff8.LIZ.LJ = "notify_online_friends";
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
            IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS172S1100000_48(this, str, 10));
            return;
        }
        sendHelloText(str);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismiss(boolean z) {
        if (z) {
            mobPushEvent("slide_up");
            C1754050vdY.LJ().LIZ();
        } else {
            C1754050vdY.LJ().LIZ.storeInt("key_last_scenario_push_online_time", 0);
            C1754050vdY.LJ().LIZ.storeLong("key_online_push_can_show_time", 0L);
        }
        Handler handler = this.delayHandler;
        if (handler != null) {
            QmiHandler.removeCallbacks2(handler, this.dismissRunnable);
        }
    }

    private final void initNewStreak(String str) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (str == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.mRootView, R.id.y_m)) == null) {
            return;
        }
        if (this.streak == null) {
            this.streak = C20553215Nv.LIZIZ.LJIILLIIL();
        }
        StreakUIConfigParams.Companion.getClass();
        C1849310y7C c1849310y7C = new C1849310y7C();
        c1849310y7C.LIZ.setIconWidth(14);
        c1849310y7C.LIZ.setIconHeight(18);
        c1849310y7C.LIZ.setIcon2TextMargin(2);
        c1849310y7C.LIZ.setTextSizeDp(14);
        C15NY c15ny = new C15NY(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, str, "inner_push", false, c1849310y7C.LIZ, 32);
        DmtTextView dmtTextView = this.chatIconTv;
        if (dmtTextView != null) {
            dmtTextView.setVisibility(8);
        }
        InterfaceC1861020yQ5 interfaceC1861020yQ5 = this.streak;
        if (interfaceC1861020yQ5 != null) {
            interfaceC1861020yQ5.setViewVisibility(0);
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        InterfaceC1861020yQ5 interfaceC1861020yQ52 = this.streak;
        if (interfaceC1861020yQ52 != null) {
            interfaceC1861020yQ52.LIZ(c15ny);
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void showBannerContent(BannerInfo content) {
        List<IMUser> userList;
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof ColdLaunchFriendsOnlinePushContent)) {
            return;
        }
        this.chatIconTv.setVisibility(8);
        InterfaceC1861020yQ5 interfaceC1861020yQ5 = this.streak;
        if (interfaceC1861020yQ5 != null) {
            interfaceC1861020yQ5.setViewVisibility(0);
        }
        C15IO.LIZIZ(false);
        ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContent = (ColdLaunchFriendsOnlinePushContent) content;
        this.curColdLaunchFriendsOnlineContent = coldLaunchFriendsOnlinePushContent;
        if (coldLaunchFriendsOnlinePushContent != null && (userList = coldLaunchFriendsOnlinePushContent.getUserList()) != null && !userList.isEmpty()) {
            if (userList.size() == 1) {
                bindSingleOnlineUser(userList.get(0));
            } else {
                bindMultiOnlineUser(userList);
            }
        }
    }

    private final void mobPushEvent(String str) {
        int size;
        String str2;
        InnerPushMessage innerPushMessage;
        try {
            ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContent = this.curColdLaunchFriendsOnlineContent;
            if (coldLaunchFriendsOnlinePushContent != null) {
                List<IMUser> userList = coldLaunchFriendsOnlinePushContent.getUserList();
                if (userList != null) {
                    size = userList.size();
                } else {
                    size = 0;
                }
                if (size >= 2) {
                    str2 = "group";
                } else {
                    str2 = "single";
                }
                if (!TextUtils.isEmpty("online_friend")) {
                    Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", "online_friend"), TuplesKt.to("user_type", str2), TuplesKt.to("enter_from", C2245971Coi.LIZ()));
                    InnerPushMobParams innerPushMobParams = new InnerPushMobParams("", new LinkedHashMap(), "");
                    innerPushMobParams.setActionType(str);
                    innerPushMobParams.setExtra(mapMutableMapOf);
                    innerPushMobParams.setBannerRequestId(getInnerPushRequestId());
                    IInnerPushService iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
                    ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContent2 = this.curColdLaunchFriendsOnlineContent;
                    if (coldLaunchFriendsOnlinePushContent2 != null) {
                        innerPushMessage = coldLaunchFriendsOnlinePushContent2.getInnerPushMessage();
                    } else {
                        innerPushMessage = null;
                    }
                    iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin.logInnerPush(innerPushMobParams, innerPushMessage);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.fri1.fri6", "mpuse", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mobPushEvent error, ");
            sb.append(e);
            IMLog.i(StringBuilderCache.release(sb));
        }
    }

    public final void sendLightText(IMUser iMUser) {
        String strLIZ = C2245971Coi.LIZ();
        if (getLeftShowTime() > ImLightFriendActivePushAniTimeSetting.LIZ()) {
            LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
            C1735060v8v c1735060v8v = new C1735060v8v();
            c1735060v8v.LJFF(this.entryConf);
            c1735060v8v.LJIILIIL(iMUser.getUid());
            c1735060v8v.LJI(new C1734970v8m("click_inner_push", null, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", "online_friend")), MapsKt__MapsKt.mutableMapOf(TuplesKt.to("push_type", "online_friend")), null, false, false, null, null, false, null, null, null, null, null, null, null, 0, null, null, 1048562));
            c1735060v8v.LIZIZ(new C1737590vD0(this.actionTv, this.avatarIv));
            c1735060v8v.LJII(new C1382170lxk(true, 2));
            lightInteractionService.LIZJ(c1735060v8v.LIZ());
            this.dismissRightNow = false;
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "FriendOnlineColdLaunchNotificationWidget_sendLightText_delayHandler");
            this.delayHandler = transmitHandler;
            transmitHandler.postDelayed(this.dismissRunnable, ImLightFriendActivePushAniTimeSetting.LIZ());
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            getRootBannerView();
            C1847660y4X.LIZ(iMUser, context, strLIZ, AFLambdaS346S0000000_48.get$arr$(310));
            return;
        }
        BaseBannerView.dismiss$default(this, false, false, new ALambdaS573S0200000_48(this, iMUser, 39), 3, null);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        getRootBannerView();
        C1847660y4X.LIZ(iMUser, context2, strLIZ, new ALambdaS879S0100000_48(this, 291));
    }

    public static boolean com_ss_android_ugc_aweme_im_sdk_notification_legacy_friendactive_FriendOnlineColdLaunchNotificationWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(FriendOnlineColdLaunchNotificationWidget friendOnlineColdLaunchNotificationWidget, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(friendOnlineColdLaunchNotificationWidget.com_ss_android_ugc_aweme_im_sdk_notification_legacy_friendactive_FriendOnlineColdLaunchNotificationWidget__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, friendOnlineColdLaunchNotificationWidget);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.fri1.fri6", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_friendactive_FriendOnlineColdLaunchNotificationWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void onClick(View view, boolean z) {
        List<IMUser> userList;
        int size;
        IMUser iMUser;
        String secUid;
        C15IO.LIZIZ(true);
        mobPushEvent("click");
        ColdLaunchFriendsOnlinePushContent coldLaunchFriendsOnlinePushContent = this.curColdLaunchFriendsOnlineContent;
        if (coldLaunchFriendsOnlinePushContent != null) {
            userList = coldLaunchFriendsOnlinePushContent.getUserList();
        } else {
            userList = null;
        }
        if (userList != null) {
            size = userList.size();
        } else {
            size = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onClick user size ");
        sb.append(size);
        IMLog.i(StringBuilderCache.release(sb));
        if (size > 1) {
            BaseBannerView.dismiss$default(this, false, false, new ALambdaS879S0100000_48(this, 290), 3, null);
            return;
        }
        if (size != 1) {
            return;
        }
        if (z) {
            if (userList == null || (iMUser = userList.get(0)) == null || (secUid = iMUser.getSecUid()) == null) {
                return;
            }
            sayHello(secUid);
            return;
        }
        BaseBannerView.dismiss$default(this, false, false, new ALambdaS573S0200000_48(this, (FriendOnlineColdLaunchNotificationWidget) userList, (List<IMUser>) 38), 3, null);
    }
}
