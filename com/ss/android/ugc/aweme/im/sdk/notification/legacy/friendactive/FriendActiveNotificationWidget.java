package com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive;

import X.C0FF8;
import X.C0XNL;
import X.C1373505Ja;
import X.C15NY;
import X.C1730050v0q;
import X.C1748700vUv;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1754620veT;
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
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.StartNodeInfo;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.xrtc.proxy.IMXRtcProxyImpl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActiveActionHelper;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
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
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.ALambdaS172S1100000_48;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS55S0100100_29;
import kotlin.jvm.internal.ALambdaS57S2100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes44.dex */
public final class FriendActiveNotificationWidget extends BaseBannerView {
    public LinearLayout actionCallIv;
    public DmtTextView actionTv;
    public final CircleImageView avatarIv;
    public final DmtTextView chatIconTv;
    public FriendActiveContent curFriendActiveContent;
    public Handler delayHandler;
    public final DmtTextView descriptionTv;
    public boolean dismissRightNow;
    public final Runnable dismissRunnable;
    public EntryLightInteractionConf entryConf;
    public final View mContentView;
    public final View mRootView;
    public final DmtTextView nameTv;
    public InterfaceC1861020yQ5 streak;
    public IMUser user;

    public boolean com_ss_android_ugc_aweme_im_sdk_notification_legacy_friendactive_FriendActiveNotificationWidget__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_im_sdk_notification_legacy_friendactive_FriendActiveNotificationWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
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

    public FriendActiveNotificationWidget() {
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d1863, this);
        this.mRootView = viewInflate;
        this.mContentView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.content);
        this.avatarIv = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.avatar_iv);
        this.nameTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.si5);
        this.chatIconTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dfx);
        this.descriptionTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ehv);
        this.actionTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u7_);
        this.actionCallIv = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u7__res_0x7f0a8ae3);
        this.dismissRightNow = true;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS40S0100000_2(this, 2838));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.actionTv, new ACListenerS40S0100000_2(this, 2839));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.actionCallIv, new ACListenerS40S0100000_2(this, 2840));
        this.dismissRunnable = new Runnable() { // from class: com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActiveNotificationWidget$dismissRunnable$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                BaseBannerView.dismiss$default(this.a, false, false, AFLambdaS346S0000000_48.get$arr$(307), 3, null);
            }
        };
    }

    private final String getSayHelloText() {
        String remindActionText;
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
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.fri1.fri4", "gsayhel1te", "java/lang/Exception", ProfileManager.VERSION);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("error hapen ");
                    sb.append(e);
                    IMLog.i(StringBuilderCache.release(sb));
                }
                return string;
            }
        } else {
            FriendActiveContent friendActiveContent = this.curFriendActiveContent;
            if (friendActiveContent != null) {
                remindActionText = friendActiveContent.getRemindActionText();
            } else {
                remindActionText = null;
            }
            if (!TextUtils.isEmpty(remindActionText)) {
                FriendActiveContent friendActiveContent2 = this.curFriendActiveContent;
                if (friendActiveContent2 == null) {
                    return null;
                }
                return friendActiveContent2.getRemindActionText();
            }
        }
        return "打招呼";
    }

    public final void bindActionTv() {
        Integer launchRemindType;
        String remindActionText;
        String remindActionText2;
        String remindActionText3;
        FriendActiveContent friendActiveContent = this.curFriendActiveContent;
        String remindActionText4 = null;
        if (friendActiveContent != null) {
            launchRemindType = friendActiveContent.getLaunchRemindType();
        } else {
            launchRemindType = null;
        }
        if (launchRemindType != null) {
            if (launchRemindType.intValue() == 0) {
                this.actionTv.setVisibility(8);
                this.actionCallIv.setVisibility(8);
                return;
            }
            if (launchRemindType != null) {
                if (launchRemindType.intValue() == 2) {
                    this.actionCallIv.setVisibility(0);
                    this.actionTv.setVisibility(8);
                    return;
                }
                if (launchRemindType != null) {
                    if (launchRemindType.intValue() == 1) {
                        this.actionCallIv.setVisibility(8);
                        this.actionTv.setVisibility(0);
                        this.actionTv.setText(getSayHelloText());
                        return;
                    }
                    if (launchRemindType.intValue() == 3) {
                        this.actionCallIv.setVisibility(8);
                        this.actionTv.setVisibility(0);
                        FriendActiveContent friendActiveContent2 = this.curFriendActiveContent;
                        if (friendActiveContent2 != null) {
                            remindActionText3 = friendActiveContent2.getRemindActionText();
                        } else {
                            remindActionText3 = null;
                        }
                        if (!TextUtils.isEmpty(remindActionText3)) {
                            DmtTextView dmtTextView = this.actionTv;
                            FriendActiveContent friendActiveContent3 = this.curFriendActiveContent;
                            if (friendActiveContent3 != null) {
                                remindActionText4 = friendActiveContent3.getRemindActionText();
                            }
                            dmtTextView.setText(remindActionText4);
                            return;
                        }
                        this.actionTv.setText("邀请");
                        return;
                    }
                    if (launchRemindType.intValue() == 6) {
                        FriendActiveContent friendActiveContent4 = this.curFriendActiveContent;
                        if (friendActiveContent4 != null && friendActiveContent4.isMissCallFeedRemind()) {
                            this.actionCallIv.setVisibility(8);
                            this.actionTv.setVisibility(0);
                            FriendActiveContent friendActiveContent5 = this.curFriendActiveContent;
                            if (friendActiveContent5 != null) {
                                remindActionText2 = friendActiveContent5.getRemindActionText();
                            } else {
                                remindActionText2 = null;
                            }
                            if (!TextUtils.isEmpty(remindActionText2)) {
                                DmtTextView dmtTextView2 = this.actionTv;
                                FriendActiveContent friendActiveContent6 = this.curFriendActiveContent;
                                if (friendActiveContent6 != null) {
                                    remindActionText4 = friendActiveContent6.getRemindActionText();
                                }
                                dmtTextView2.setText(remindActionText4);
                                return;
                            }
                            this.actionTv.setText("一起看");
                            return;
                        }
                        FriendActiveContent friendActiveContent7 = this.curFriendActiveContent;
                        if (friendActiveContent7 != null && friendActiveContent7.isMissCallGameRemind()) {
                            this.actionCallIv.setVisibility(8);
                            this.actionTv.setVisibility(0);
                            FriendActiveContent friendActiveContent8 = this.curFriendActiveContent;
                            if (friendActiveContent8 != null) {
                                remindActionText = friendActiveContent8.getRemindActionText();
                            } else {
                                remindActionText = null;
                            }
                            if (!TextUtils.isEmpty(remindActionText)) {
                                DmtTextView dmtTextView3 = this.actionTv;
                                FriendActiveContent friendActiveContent9 = this.curFriendActiveContent;
                                if (friendActiveContent9 != null) {
                                    remindActionText4 = friendActiveContent9.getRemindActionText();
                                }
                                dmtTextView3.setText(remindActionText4);
                                return;
                            }
                            this.actionTv.setText("一起玩");
                            return;
                        }
                        this.actionCallIv.setVisibility(0);
                        this.actionTv.setVisibility(8);
                        return;
                    }
                }
            }
        }
        this.actionTv.setVisibility(8);
        this.actionCallIv.setVisibility(8);
    }

    public final void bindChatIcon(IMUser iMUser) {
        String uid;
        if (iMUser != null) {
            uid = iMUser.getUid();
        } else {
            uid = null;
        }
        String strLIZJ = C1754620veT.LIZJ(uid);
        initNewStreak(strLIZJ);
        C20553215Nv.LIZIZ.LJJIJL(strLIZJ, new ALambdaS520S0200000_48(this, iMUser, 55));
    }

    private final void enterPersonalDetail(String str) {
        C0FF8 c0ff8 = new C0FF8();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LIZ = "";
        userRequestParam.LIZIZ = str;
        FriendActivePushHandler.Companion.getClass();
        c0ff8.LIZJ(FriendActivePushHandler.tag);
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        IMUserRepository.LJIILJJIL(c0ff8.LIZ, AFLambdaS360S0000000_8.get$arr$(228));
    }

    private final void updateMissCallRemind(FriendActiveContent friendActiveContent) {
        IIMXRtcProxy iIMXRtcProxyLJJJLZIJ;
        if (friendActiveContent.isMissCallRemind() && (iIMXRtcProxyLJJJLZIJ = IMXRtcProxyImpl.LJJJLZIJ()) != null) {
            iIMXRtcProxyLJJJLZIJ.LJIJJ(Long.valueOf(friendActiveContent.getRoomId()), Long.valueOf(friendActiveContent.getLastCallTime()), friendActiveContent.getFromSecUid());
        }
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

    private final void clickActionIcon(String str) {
        FriendActiveContent friendActiveContent = this.curFriendActiveContent;
        if (friendActiveContent != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clickActionIcon type ");
            sb.append(friendActiveContent.getLaunchRemindType());
            IMLog.i(StringBuilderCache.release(sb));
            Integer launchRemindType = friendActiveContent.getLaunchRemindType();
            if (launchRemindType != null) {
                if (launchRemindType.intValue() == 2) {
                    recordBtmInfo();
                    FriendActiveActionHelper.Companion.LIZ(str, null, 0, false, 14);
                } else {
                    if (launchRemindType.intValue() != 6) {
                        return;
                    }
                    checkCallIsAlive(friendActiveContent, new ALambdaS172S1100000_48(this, str, 8));
                }
            }
        }
    }

    private final void clickOtherField(String str) {
        FriendActiveContent friendActiveContent = this.curFriendActiveContent;
        if (friendActiveContent != null) {
            Integer clickOtherFieldType = friendActiveContent.getClickOtherFieldType();
            if (clickOtherFieldType != null) {
                if (clickOtherFieldType.intValue() != 0) {
                    if (clickOtherFieldType.intValue() == 1) {
                        recordBtmInfo();
                        C1748700vUv.LIZ.LIZLLL("", str, "inner_push", null, null, "chat");
                        enterPersonalDetail(str);
                        return;
                    } else if (clickOtherFieldType.intValue() == 2) {
                        recordBtmInfo();
                        Context context = this.mRootView.getContext();
                        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                        FriendActiveActionHelper.Companion.LIZLLL(context, str, null, null, null, null, 124);
                        return;
                    }
                } else {
                    return;
                }
            }
            clickActionText(str);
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

    private final void sayHello(String str) {
        String strLIZ = C2245971Coi.LIZ();
        if (C2245441Cnr.LIZ() && this.entryConf != null) {
            C0FF8 c0ff8 = new C0FF8();
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZ = "";
            userRequestParam.LIZIZ = str;
            FriendActivePushHandler.Companion.getClass();
            c0ff8.LIZJ(FriendActivePushHandler.tag);
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB_NET);
            IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS57S2100000_48(this, strLIZ, str, 2));
            return;
        }
        Context context = this.mRootView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        FriendActivePushHandler.Companion.getClass();
        FriendActiveActionHelper.Companion.LJ(context, str, FriendActivePushHandler.tag, strLIZ, null, null, "get_online", getRootBannerView());
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void showBannerContent(BannerInfo content) {
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof FriendActiveContent)) {
            return;
        }
        FriendActiveContent friendActiveContent = (FriendActiveContent) content;
        this.curFriendActiveContent = friendActiveContent;
        this.chatIconTv.setVisibility(8);
        InterfaceC1861020yQ5 interfaceC1861020yQ5 = this.streak;
        if (interfaceC1861020yQ5 != null) {
            interfaceC1861020yQ5.setViewVisibility(8);
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = "";
        c0ff8.LIZ.LIZIZ = friendActiveContent.getFromSecUid();
        FriendActivePushHandler.Companion.getClass();
        c0ff8.LIZJ(FriendActivePushHandler.tag);
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
        IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS520S0200000_48(this, friendActiveContent, 56));
        updateMissCallRemind(friendActiveContent);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0081  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void clickActionText(java.lang.String r17) {
        /*
            r16 = this;
            r10 = r16
            com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActiveContent r3 = r10.curFriendActiveContent
            if (r3 == 0) goto L35
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "type "
            r1.append(r0)
            java.lang.Integer r0 = r3.getLaunchRemindType()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog.i(r0)
            java.lang.Integer r2 = r3.getLaunchRemindType()
            r4 = r17
            if (r2 == 0) goto L81
            int r0 = r2.intValue()
            if (r0 == 0) goto L35
            int r1 = r2.intValue()
            r0 = 1
            if (r1 != r0) goto L49
            r10.sayHello(r4)
        L35:
            boolean r0 = r10.dismissRightNow
            if (r0 == 0) goto L48
            r11 = 0
            r0 = 304(0x130, float:4.26E-43)
            kotlin.jvm.internal.AFLambdaS346S0000000_48 r13 = kotlin.jvm.internal.AFLambdaS346S0000000_48.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS346S0000000_48 r13 = (kotlin.jvm.internal.AFLambdaS346S0000000_48) r13
            r14 = 3
            r15 = 0
            r12 = r11
            com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView.dismiss$default(r10, r11, r12, r13, r14, r15)
        L48:
            return
        L49:
            int r1 = r2.intValue()
            r0 = 2
            if (r1 != r0) goto L5b
            r10.recordBtmInfo()
            r2 = 0
            r1 = 14
            r0 = 0
            com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActiveActionHelper.Companion.LIZ(r4, r2, r0, r0, r1)
            goto L35
        L5b:
            int r1 = r2.intValue()
            r0 = 3
            if (r1 != r0) goto L6f
            android.app.Activity r0 = X.C1740710vI2.LJ()
            if (r0 == 0) goto L35
            r10.recordBtmInfo()
            com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActiveActionHelper.Companion.LIZIZ(r0, r4)
            goto L35
        L6f:
            int r1 = r2.intValue()
            r0 = 6
            if (r1 != r0) goto L81
            kotlin.jvm.internal.ALambdaS172S1100000_48 r1 = new kotlin.jvm.internal.ALambdaS172S1100000_48
            r0 = 9
            r1.<init>(r10, r4, r0)
            r10.checkCallIsAlive(r3, r1)
            goto L35
        L81:
            r10.recordBtmInfo()
            android.view.View r0 = r10.mRootView
            android.content.Context r3 = r0.getContext()
            java.lang.String r0 = "getContext(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            r5 = 0
            r9 = 124(0x7c, float:1.74E-43)
            r6 = r5
            r7 = r5
            r8 = r5
            com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActiveActionHelper.Companion.LIZLLL(r3, r4, r5, r6, r7, r8, r9)
            goto L35
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActiveNotificationWidget.clickActionText(java.lang.String):void");
    }

    private final void mobPushEvent(String str) {
        String str2;
        String str3;
        InnerPushMessage innerPushMessage;
        try {
            FriendActiveContent friendActiveContent = this.curFriendActiveContent;
            if (friendActiveContent != null) {
                String str4 = "";
                if (friendActiveContent.isCallRemindType()) {
                    str2 = "call";
                } else if (friendActiveContent.isFeedLiveRemindType()) {
                    str2 = "co_play_watch";
                } else if (!friendActiveContent.isSayHelloRemindType()) {
                    str2 = "";
                } else {
                    str2 = "chat";
                }
                if (!friendActiveContent.isMissCallAudioRemind() && !friendActiveContent.isMissCallVideoRemind()) {
                    if (friendActiveContent.isMissCallFeedRemind()) {
                        str3 = "co_play_watch_call_back";
                    } else if (!friendActiveContent.isMissCallGameRemind()) {
                        str3 = "";
                    } else {
                        str3 = "co_play_game_call_back";
                    }
                } else {
                    str3 = "video_call_back";
                }
                if (friendActiveContent.isMissCallRemind()) {
                    str4 = "friend_online_call_remind";
                }
                if (!TextUtils.isEmpty(str2) || !TextUtils.isEmpty(str3)) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    linkedHashMap.put("push_type", str2);
                    if (!TextUtils.isEmpty(str3)) {
                        linkedHashMap.put("im_push_type", str3);
                    }
                    if (!TextUtils.isEmpty(str4)) {
                        linkedHashMap.put("chat_type", str4);
                    }
                    InnerPushMobParams innerPushMobParams = new InnerPushMobParams("", new LinkedHashMap(), "");
                    innerPushMobParams.setActionType(str);
                    innerPushMobParams.setExtra(linkedHashMap);
                    innerPushMobParams.setBannerRequestId(getInnerPushRequestId());
                    IInnerPushService iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
                    FriendActiveContent friendActiveContent2 = this.curFriendActiveContent;
                    if (friendActiveContent2 != null) {
                        innerPushMessage = friendActiveContent2.getInnerPushMessage();
                    } else {
                        innerPushMessage = null;
                    }
                    iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin.logInnerPush(innerPushMobParams, innerPushMessage);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.fri1.fri4", "mpuse", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mobPushEvent error, ");
            sb.append(e);
            IMLog.i(StringBuilderCache.release(sb));
        }
    }

    public static boolean com_ss_android_ugc_aweme_im_sdk_notification_legacy_friendactive_FriendActiveNotificationWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(FriendActiveNotificationWidget friendActiveNotificationWidget, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(friendActiveNotificationWidget.com_ss_android_ugc_aweme_im_sdk_notification_legacy_friendactive_FriendActiveNotificationWidget__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, friendActiveNotificationWidget);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.fri1.fri4", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_friendactive_FriendActiveNotificationWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    private final void checkCallIsAlive(FriendActiveContent friendActiveContent, Function1<? super Boolean, Unit> function1) {
        IIMXRtcProxy iIMXRtcProxyLJJJLZIJ = IMXRtcProxyImpl.LJJJLZIJ();
        if (iIMXRtcProxyLJJJLZIJ != null && iIMXRtcProxyLJJJLZIJ.LJIIJJI() && friendActiveContent.getRoomId() != 0 && friendActiveContent.getRoomId() == iIMXRtcProxyLJJJLZIJ.LJIIJ()) {
            long roomId = friendActiveContent.getRoomId();
            IIMXRtcProxy xrtcProxy = C1754270vdu.LIZ().getProxy().getXrtcProxy();
            if (xrtcProxy != null) {
                xrtcProxy.LJJIJIIJIL(String.valueOf(roomId), null, new ALambdaS55S0100100_29(this, roomId, 7));
            }
            function1.invoke(Boolean.TRUE);
            return;
        }
        function1.invoke(Boolean.FALSE);
    }

    private final void clickBanner(View view, boolean z, boolean z2, boolean z3) {
        String fromSecUid;
        if (!C1373505Ja.LIZIZ(view, 1200)) {
            mobPushEvent("click");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clickBanner, isClickActionIcon: ");
            sb.append(z);
            sb.append(", isClickActionText: ");
            sb.append(z2);
            sb.append(", isClickOtherField: ");
            sb.append(z3);
            sb.append(", curFriendActiveContent: ");
            sb.append(this.curFriendActiveContent);
            IMLog.i(StringBuilderCache.release(sb));
            FriendActiveContent friendActiveContent = this.curFriendActiveContent;
            if (friendActiveContent != null && (fromSecUid = friendActiveContent.getFromSecUid()) != null) {
                if (z) {
                    clickActionIcon(fromSecUid);
                    BaseBannerView.dismiss$default(this, false, false, AFLambdaS346S0000000_48.get$arr$(305), 3, null);
                } else if (z2) {
                    clickActionText(fromSecUid);
                } else if (z3) {
                    clickOtherField(fromSecUid);
                    BaseBannerView.dismiss$default(this, false, false, AFLambdaS346S0000000_48.get$arr$(306), 3, null);
                } else {
                    clickActionText(fromSecUid);
                }
            }
        }
    }

    public static /* synthetic */ void clickBanner$default(FriendActiveNotificationWidget friendActiveNotificationWidget, View view, boolean z, boolean z2, boolean z3, int i, Object obj) {
        if ((i & 2) != 0) {
            z = false;
        }
        if ((i & 4) != 0) {
            z2 = false;
        }
        if ((i & 8) != 0) {
            z3 = false;
        }
        friendActiveNotificationWidget.clickBanner(view, z, z2, z3);
    }
}
