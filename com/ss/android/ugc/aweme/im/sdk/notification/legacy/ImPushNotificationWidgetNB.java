package com.ss.android.ugc.aweme.im.sdk.notification.legacy;

import X.C0XNL;
import X.C116P;
import X.C1740710vI2;
import X.C1744080vNT;
import X.C1754270vdu;
import X.C2245351Cni;
import X.C2245971Coi;
import X.C2245981Coj;
import X.InterfaceC205053155k;
import android.app.Activity;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImInsertAwemeAfterPushExp;
import com.ss.android.ugc.aweme.im.sdk.chat.lightcamera.LightCameraInteractiveHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeAnswerContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePhotosContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActivePushHandler;
import com.ss.android.ugc.aweme.im.sdk.resource.BaseInteractionMessageConf;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative;
import com.ss.android.ugc.aweme.innerpush.api.handler.IInnerPushHandler;
import com.ss.android.ugc.aweme.innerpush.api.model.NormativeBannerMobParams;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import defpackage.v2;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS1030S0100000_48;
import kotlin.jvm.internal.ALambdaS190S0101000_48;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class ImPushNotificationWidgetNB extends BaseBannerViewNormative {
    public static boolean i;
    public NotificationContent a;
    public int b;
    public TransmitHandler c;
    public Pair<Integer, BaseInteractionMessageConf> d;
    public EntryLightInteractionConf e;
    public final Function3<? super View, ? super View, ? super View, Unit> f;
    public final Function0<Unit> g;
    public String h;

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public Function0<Unit> getMRootViewClickListener() {
        return this.g;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onSlidePullDown() {
        super.onSlidePullDown();
        LIZ(8, null);
    }

    public final boolean isExchangeAnswerMsg() {
        Message imMessage;
        NotificationContent notificationContent = this.a;
        if (notificationContent == null || (imMessage = notificationContent.getImMessage()) == null || imMessage.getMsgType() != 118) {
            return false;
        }
        return true;
    }

    public final boolean isLightCameraType() {
        Message imMessage;
        int i2 = this.b;
        if (i2 != 15 && i2 != 0) {
            return false;
        }
        Message message = LightCameraInteractiveHelper.LIZ;
        NotificationContent notificationContent = this.a;
        if (notificationContent != null) {
            imMessage = notificationContent.getImMessage();
        } else {
            imMessage = null;
        }
        if (!LightCameraInteractiveHelper.LJI(imMessage)) {
            return false;
        }
        return true;
    }

    public final boolean isHideMsgDetail() {
        NotificationContent notificationContent;
        NotificationContent notificationContent2 = this.a;
        if (((notificationContent2 == null || !notificationContent2.isImMsgPush()) && ((notificationContent = this.a) == null || !notificationContent.isImPush())) || !NotificationManager.LIZ().LJJJIL()) {
            return false;
        }
        return true;
    }

    public final boolean isLiveChannelInviteMsg() {
        Message imMessage;
        Message imMessage2;
        NotificationContent notificationContent = this.a;
        if (notificationContent != null && (imMessage = notificationContent.getImMessage()) != null && imMessage.getMsgType() == 21) {
            IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
            NotificationContent notificationContent2 = this.a;
            if (notificationContent2 != null) {
                imMessage2 = notificationContent2.getImMessage();
            } else {
                imMessage2 = null;
            }
            BaseContent baseContentLJLIL = iChatRoomServiceLIZIZ.LJLIL(imMessage2, true);
            if (baseContentLJLIL != null && baseContentLJLIL.getType() == 2104) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean isStoryChangeMsg() {
        Message imMessage;
        Message imMessage2;
        NotificationContent notificationContent = this.a;
        if (notificationContent != null && (imMessage2 = notificationContent.getImMessage()) != null && imMessage2.getMsgType() == 111) {
            return true;
        }
        NotificationContent notificationContent2 = this.a;
        if (notificationContent2 != null && (imMessage = notificationContent2.getImMessage()) != null && imMessage.getMsgType() == 116) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public final void onWindowDismissNoConsume() {
        NotificationContent notificationContent;
        String insertAwemeId;
        NotificationContent notificationContent2;
        Lazy lazy = ABImInsertAwemeAfterPushExp.LIZ;
        if (ABImInsertAwemeAfterPushExp.LIZIZ && (notificationContent = this.a) != null && notificationContent.isImMsgPush() && (insertAwemeId = getInsertAwemeId()) != null && (notificationContent2 = this.a) != null) {
            PlatformAbility.LIZIZ.getAwemeMain().t0(notificationContent2.getImMessage(), insertAwemeId, notificationContent2.getFromUserId(), notificationContent2.getFromSecUid(), notificationContent2.getConversationId());
        }
    }

    private final String getInsertAwemeId() {
        Integer messageType;
        BaseContent baseContent;
        ShareAwemeContent shareAwemeContent;
        BaseContent baseContent2;
        ImBulletViewContent imBulletViewContent;
        BaseContent baseContent3;
        ShareAwemeContent shareAwemeContent2;
        NotificationContent notificationContent = this.a;
        if (notificationContent == null || (messageType = notificationContent.getMessageType()) == null) {
            return null;
        }
        if (messageType.intValue() != 8 && messageType.intValue() != 168) {
            if (messageType.intValue() == 77) {
                NotificationContent notificationContent2 = this.a;
                if (notificationContent2 != null) {
                    baseContent3 = notificationContent2.getBaseContent();
                } else {
                    baseContent3 = null;
                }
                if (!(baseContent3 instanceof SharePhotosContent) || (shareAwemeContent2 = (ShareAwemeContent) baseContent3) == null) {
                    return null;
                }
                return shareAwemeContent2.getItemId();
            }
            if (messageType.intValue() != 110) {
                return null;
            }
            NotificationContent notificationContent3 = this.a;
            if (notificationContent3 != null) {
                baseContent2 = notificationContent3.getBaseContent();
            } else {
                baseContent2 = null;
            }
            if (!(baseContent2 instanceof ImBulletViewContent) || (imBulletViewContent = (ImBulletViewContent) baseContent2) == null || imBulletViewContent.getType() != 11054) {
                return null;
            }
            return imBulletViewContent.getItemId();
        }
        NotificationContent notificationContent4 = this.a;
        if (notificationContent4 != null) {
            baseContent = notificationContent4.getBaseContent();
        } else {
            baseContent = null;
        }
        if (!(baseContent instanceof ShareAwemeContent) || (shareAwemeContent = (ShareAwemeContent) baseContent) == null) {
            return null;
        }
        return shareAwemeContent.getItemId();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final kotlin.Pair<java.lang.Integer, com.ss.android.ugc.aweme.im.sdk.resource.BaseInteractionMessageConf> getInteractionData() {
        /*
            r6 = this;
            com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent r0 = r6.a
            r2 = 1
            r5 = 0
            if (r0 == 0) goto L19
            java.lang.Integer r0 = r0.getConversationType()
            int r1 = com.bytedance.im.core.client.IMEnum.ConversationType.GROUP_CHAT
            if (r0 == 0) goto L19
            int r0 = r0.intValue()
            if (r0 != r1) goto L19
            r0 = 1
        L15:
            r4 = 0
            if (r0 == 0) goto L1b
            return r4
        L19:
            r0 = 0
            goto L15
        L1b:
            com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent r0 = r6.a
            if (r0 == 0) goto L77
            boolean r0 = r0.isImMsgPush()
            if (r0 != r2) goto L77
            com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent r0 = r6.a
            if (r0 == 0) goto L5b
            java.lang.String r2 = r0.getFromUserId()
        L2d:
            long r0 = X.C568800MCl.LIZLLL()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L77
            com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService r2 = com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService.LIZIZ
            com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent r0 = r6.a
            if (r0 == 0) goto L59
            java.util.Map r1 = r0.getMsgExt()
        L45:
            com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent r0 = r6.a
            if (r0 == 0) goto L57
            java.lang.String r0 = r0.getFromSecUid()
        L4d:
            r2.getClass()
            X.0v8n r3 = com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService.LJIILIIL(r0, r1)
            if (r3 != 0) goto L5d
            return r4
        L57:
            r0 = r4
            goto L4d
        L59:
            r1 = r4
            goto L45
        L5b:
            r2 = r4
            goto L2d
        L5d:
            java.lang.String r1 = r3.LIZ()
            r0 = 6
            com.ss.android.ugc.aweme.im.sdk.resource.BaseInteractionMessageConf r2 = X.C1735120v91.LIZIZ(r1, r5, r4, r0)
            if (r2 != 0) goto L69
            return r4
        L69:
            kotlin.Pair r1 = new kotlin.Pair
            int r0 = r3.LIZIZ()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r1.<init>(r0, r2)
            return r1
        L77:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImPushNotificationWidgetNB.getInteractionData():kotlin.Pair");
    }

    public final boolean isFriendOnlineSayHiMsg() {
        int i2;
        BaseContent baseContent;
        BaseContent baseContent2;
        TextContent textContent;
        NotificationContent notificationContent = this.a;
        if (notificationContent != null && notificationContent.isImMsgPush() && ((i2 = this.b) == 15 || i2 == 0)) {
            NotificationContent notificationContent2 = this.a;
            String scene = null;
            if (notificationContent2 != null) {
                baseContent = notificationContent2.getBaseContent();
            } else {
                baseContent = null;
            }
            if (baseContent instanceof TextContent) {
                NotificationContent notificationContent3 = this.a;
                if (notificationContent3 != null) {
                    baseContent2 = notificationContent3.getBaseContent();
                } else {
                    baseContent2 = null;
                }
                if ((baseContent2 instanceof TextContent) && (textContent = (TextContent) baseContent2) != null) {
                    scene = textContent.getScene();
                }
                FriendActivePushHandler.Companion.getClass();
                if (Intrinsics.areEqual(scene, FriendActivePushHandler.tag) || Intrinsics.areEqual(scene, "notify_online_friends")) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    private final EntryLightInteractionConf getEntryConf() {
        String pushType;
        String str;
        Object contentObj;
        SystemContent systemContent;
        SystemContent.Key[] template;
        SystemContent.Key[] template2;
        SystemContent.Key key;
        Map<String, String> extra;
        String str2;
        Message imMessage;
        Message imMessage2;
        Map<String, String> ext;
        NotificationContent notificationContent = this.a;
        String fromSecUid = null;
        if (notificationContent != null) {
            pushType = notificationContent.getPushType();
        } else {
            pushType = null;
        }
        if (!Intrinsics.areEqual(pushType, ProfileManager.VERSION)) {
            NotificationContent notificationContent2 = this.a;
            if (notificationContent2 != null && (imMessage2 = notificationContent2.getImMessage()) != null && (ext = imMessage2.getExt()) != null) {
                str = ext.get("a:light_interaction_enable");
            } else {
                str = null;
            }
            if (!TextUtils.equals(str, ProfileManager.VERSION)) {
                if (C2245971Coi.LIZLLL(this.a)) {
                    NotificationContent notificationContent3 = this.a;
                    if (notificationContent3 != null && (imMessage = notificationContent3.getImMessage()) != null) {
                        contentObj = imMessage.getContentObj();
                    } else {
                        contentObj = null;
                    }
                    if ((contentObj instanceof SystemContent) && (systemContent = (SystemContent) contentObj) != null && systemContent.getType() == 159 && (template = systemContent.getTemplate()) != null && template.length != 0 && (template2 = systemContent.getTemplate()) != null && (key = template2[0]) != null && (extra = key.getExtra()) != null && (str2 = extra.get("light_interaction_path")) != null) {
                        this.h = "chat_background";
                        LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
                        NotificationContent notificationContent4 = this.a;
                        if (notificationContent4 != null) {
                            fromSecUid = notificationContent4.getFromSecUid();
                        }
                        return lightInteractionService.LJIIIIZZ(str2, fromSecUid);
                    }
                }
                return null;
            }
        }
        LightInteractionService lightInteractionService2 = LightInteractionService.LIZIZ;
        NotificationContent notificationContent5 = this.a;
        if (notificationContent5 != null) {
            fromSecUid = notificationContent5.getFromSecUid();
        }
        return lightInteractionService2.LJIIIIZZ("followed_by_following", fromSecUid);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    public final NormativeBannerMobParams providerMobParams() {
        NotificationContent notificationContent = this.a;
        Map<String, Map<String, String>> mapLIZ = null;
        if (notificationContent != null) {
            mapLIZ = C2245981Coj.LIZ(C2245971Coi.LIZIZ(notificationContent, "", null), false);
        }
        if (mapLIZ == null) {
            NormativeBannerMobParams normativeBannerMobParams = new NormativeBannerMobParams(true, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "");
            normativeBannerMobParams.setUseNewMobRule(true);
            return normativeBannerMobParams;
        }
        NormativeBannerMobParams normativeBannerMobParams2 = new NormativeBannerMobParams(true, null, new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "");
        normativeBannerMobParams2.setUseNewMobRule(true);
        Map<String, String> map = mapLIZ.get("log_general_extra");
        if (map != null) {
            normativeBannerMobParams2.getGeneralParams().putAll(map);
        }
        Map<String, String> map2 = mapLIZ.get("log_click_extra");
        if (map2 != null) {
            normativeBannerMobParams2.getClickParams().putAll(map2);
        }
        Map<String, String> map3 = mapLIZ.get("log_show_extra");
        if (map3 == null) {
            return normativeBannerMobParams2;
        }
        normativeBannerMobParams2.getShowParams().putAll(map3);
        return normativeBannerMobParams2;
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01f0  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0066  */
    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onWindowShow() {
        /*
            Method dump skipped, instructions count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImPushNotificationWidgetNB.onWindowShow():void");
    }

    public final void bindAvatarIcon(int i2) {
        BaseBannerViewNormative.setAvatarIconImgRes$default(this, i2, 0, 2, (Object) null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ImPushNotificationWidgetNB(IInnerPushHandler handler) {
        super(handler);
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.h = "follow_back";
        this.g = new ALambdaS879S0100000_48(this, 285);
        this.f = new ALambdaS1030S0100000_48(this, 3);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.ImPushNotificationWidgetNB", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_ImPushNotificationWidgetNB_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void doEnterCurrentConversation(int i2) {
        IIMMainProxy proxy;
        IIMXRtcProxy xrtcProxy;
        IIMXRtcProxy xrtcProxy2;
        String conversationId = null;
        if (ActivityStack.getTopActivity() != null && (proxy = C1754270vdu.LIZ().getProxy()) != null && (xrtcProxy = proxy.getXrtcProxy()) != null) {
            Activity topActivity = ActivityStack.getTopActivity();
            Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
            if (xrtcProxy.LIZJ(topActivity)) {
                IIMMainProxy proxy2 = C1754270vdu.LIZ().getProxy();
                if (proxy2 != null && (xrtcProxy2 = proxy2.getXrtcProxy()) != null) {
                    NotificationContent notificationContent = this.a;
                    if (notificationContent != null) {
                        conversationId = notificationContent.getConversationId();
                    }
                    xrtcProxy2.LJJIIZ(conversationId, new ALambdaS190S0101000_48(this, i2, 4));
                    return;
                }
                return;
            }
        }
        NotificationContent notificationContent2 = this.a;
        if (notificationContent2 != null) {
            notificationContent2.enterCurrentConversation(i2);
        }
        logInnerPushEvent("click", null);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0071  */
    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative, com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onWindowDismiss(boolean r7) {
        /*
            r6 = this;
            X.15Nv r1 = X.C20553215Nv.LIZIZ
            com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent r0 = r6.a
            r5 = 0
            if (r0 == 0) goto L84
            java.lang.String r0 = r0.getConversationId()
        Lb:
            r1.LJJIIJ(r0)
            X.1Cnf r0 = new X.1Cnf
            r0.<init>()
            com.ss.android.ugc.aweme.utils.EventBusWrapper.post(r0)
            com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent r0 = r6.a
            if (r0 == 0) goto L71
            java.lang.Integer r0 = r0.getConversationType()
            int r1 = com.bytedance.im.core.client.IMEnum.ConversationType.SINGLE_CHAT
            if (r0 == 0) goto L71
            int r0 = r0.intValue()
            if (r0 != r1) goto L71
        L28:
            boolean r0 = com.ss.android.ugc.aweme.im.abtest.ABIMSmartPreloadChatRoomExp.LIZ()
            if (r0 == 0) goto L66
            com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent r0 = r6.a
            if (r0 == 0) goto L66
            boolean r0 = r0.getHasEnterConversation()
            if (r0 != 0) goto L66
            com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent r0 = r6.a
            if (r0 == 0) goto L66
            java.lang.String r4 = r0.getConversationId()
            if (r4 == 0) goto L66
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = r6.c
            if (r0 != 0) goto L58
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = new com.ss.android.ugc.bytex.async.stack.TransmitHandler
            android.os.Looper r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()
            r1.<init>(r0)
            java.lang.String r0 = "ImPushNotificationWidgetNB_clearPreloadData_delayHandler"
            com.bytedance.qmi.handler.base.QmiHandler.setName2(r1, r0)
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = (com.ss.android.ugc.bytex.async.stack.TransmitHandler) r1
            r6.c = r1
        L58:
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r3 = r6.c
            if (r3 == 0) goto L66
            X.0LrA r2 = new X.0LrA
            r2.<init>()
            r0 = 3000(0xbb8, double:1.482E-320)
            r3.postDelayed(r2, r0)
        L66:
            if (r7 == 0) goto L6d
            java.lang.String r0 = "slide_up"
            r6.logInnerPushEvent(r0, r5)
        L6d:
            super.onWindowDismiss(r7)
            return
        L71:
            com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent r0 = r6.a
            if (r0 == 0) goto L66
            java.lang.Integer r0 = r0.getConversationType()
            int r1 = com.bytedance.im.core.client.IMEnum.ConversationType.GROUP_CHAT
            if (r0 == 0) goto L66
            int r0 = r0.intValue()
            if (r0 != r1) goto L66
            goto L28
        L84:
            r0 = r5
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImPushNotificationWidgetNB.onWindowDismiss(boolean):void");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:153:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x042e  */
    /* JADX WARN: Removed duplicated region for block: B:279:0x04b4  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x0642  */
    /* JADX WARN: Removed duplicated region for block: B:379:0x06bf  */
    /* JADX WARN: Removed duplicated region for block: B:390:0x06fe  */
    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerViewNormative
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void bindBannerContent(com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo r23) {
        /*
            Method dump skipped, instructions count: 1840
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImPushNotificationWidgetNB.bindBannerContent(com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo):void");
    }

    public final void logInnerPushEvent(String str, Map<String, String> map) {
        C2245971Coi.LJIIIIZZ(this.a, str, map, false);
    }

    public final void LIZ(int i2, final View view) {
        Message imMessage;
        ExchangeAnswerContent exchangeAnswerContent;
        String fromUserId;
        String fromUserId2;
        Activity activityLJ;
        if (i2 != 0) {
            String fromSecUid = null;
            if (i2 != 12) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        switch (i2) {
                            case 6:
                                cancelWindowTimer();
                                logInnerPushEvent("click_text", null);
                                if (this.a != null && (activityLJ = C1740710vI2.LJ()) != null && (activityLJ instanceof FragmentActivity)) {
                                    BaseBannerView.dismiss$default(this, false, false, null, 7, null);
                                    ViewGroup rootBannerView = getRootBannerView();
                                    if (rootBannerView != null) {
                                        C1744080vNT.LJI(rootBannerView, this.a, LinkScene.INNER_PUSH);
                                    }
                                    NotificationContent notificationContent = this.a;
                                    Intrinsics.checkNotNull(notificationContent);
                                    C2245351Cni.LIZ((FragmentActivity) activityLJ, notificationContent, "click_reply");
                                    break;
                                }
                                break;
                            case 7:
                                cancelWindowTimer();
                                logInnerPushEvent("click", null);
                                NotificationContent notificationContent2 = this.a;
                                if (notificationContent2 != null) {
                                    notificationContent2.enterCurrentConversation(i2);
                                    break;
                                }
                                break;
                            case 9:
                                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                                InterfaceC205053155k follow = platformAbility.getFollow();
                                NotificationContent notificationContent3 = this.a;
                                if (notificationContent3 != null) {
                                    fromUserId = notificationContent3.getFromUserId();
                                } else {
                                    fromUserId = null;
                                }
                                NotificationContent notificationContent4 = this.a;
                                if (notificationContent4 != null) {
                                    fromSecUid = notificationContent4.getFromSecUid();
                                }
                                platformAbility.getRelation().LJJJJZ();
                                platformAbility.getRelation().LJIL();
                                follow.LIZ(fromUserId, fromSecUid, 1, 35, -1, 1, null, new C116P() { // from class: X.0mOD
                                    @Override // X.C116P
                                    public final void LIZIZ(String str) {
                                    }

                                    @Override // X.C116P
                                    public final void LIZJ() {
                                        TextView textView;
                                        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), C0FEA.LIZ(R.string.__res_0x7f113ff2), 0).show();
                                        View view2 = view;
                                        if ((view2 instanceof DuxTextView) && (textView = (TextView) view2) != null) {
                                            textView.setText(C0FEA.LIZ(R.string.__res_0x7f113ffe));
                                            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060192));
                                        }
                                    }

                                    @Override // X.C116P
                                    public final void LIZ() {
                                        TextView textView;
                                        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), C0FEA.LIZ(R.string.__res_0x7f113ff1), 0).show();
                                        View view2 = view;
                                        if ((view2 instanceof DuxTextView) && (textView = (TextView) view2) != null) {
                                            textView.setText(C0FEA.LIZ(R.string.__res_0x7f113fff));
                                            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060192));
                                        }
                                        C19471010zp.LIZIZ.LJJIIJZLJL(1, 35, -1, true);
                                    }

                                    @Override // X.C116P
                                    public final void onFailed(Exception exc) {
                                        PlatformAbility.LIZIZ.getLegacy().LJJIIJZLJL(AppContextManager.INSTANCE.getApplicationContext(), exc, R.string.__res_0x7f113ff0);
                                    }
                                });
                                HashMap map = new HashMap();
                                map.put("follow_type", "mutual");
                                map.put("enter_method", "shuren_follow_back_push");
                                NotificationContent notificationContent5 = this.a;
                                if (notificationContent5 != null && (fromUserId2 = notificationContent5.getFromUserId()) != null) {
                                    map.put("to_user_id", fromUserId2);
                                }
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("follow", map, "com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImPushNotificationWidgetNB", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImPushNotificationWidgetNB", "logNotificationFollowBackClickEvent", "()V", "0");
                                platformAbility.getFamiliar().LJIIIIZZ();
                                HashMap map2 = new HashMap();
                                map2.put("action_type", "follow");
                                map2.put("chat_type", "shuren_follow_back");
                                TrackerAttributionWrapper.mobClickHelperOnEventV3("inner_push", map2, "com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImPushNotificationWidgetNB", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImPushNotificationWidgetNB", "logNotificationFollowBackClickEvent", "()V", "0");
                                break;
                        }
                        return;
                    }
                    resetWindowTimer();
                    logInnerPushEvent("slide_down", null);
                    C2245971Coi.LJII(this.a, "show");
                    return;
                }
                BaseBannerView.dismiss$default(this, false, false, null, 7, null);
                logInnerPushEvent("slide_up", null);
                return;
            }
            NotificationContent notificationContent6 = this.a;
            if (notificationContent6 == null || (imMessage = notificationContent6.getImMessage()) == null) {
                return;
            }
            BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(imMessage, true);
            if (!(baseContentLJLIL instanceof ExchangeAnswerContent) || (exchangeAnswerContent = (ExchangeAnswerContent) baseContentLJLIL) == null) {
                return;
            }
            C1754270vdu.LIZIZ().LLIILII(imMessage, exchangeAnswerContent);
            return;
        }
        NotificationContent notificationContent7 = this.a;
        if (notificationContent7 != null && notificationContent7.isImMsgPush()) {
            BaseBannerView.dismiss$default(this, false, false, null, 7, null);
            doEnterCurrentConversation(i2);
        } else {
            BaseBannerView.dismiss$default(this, false, false, new ALambdaS190S0101000_48(this, i2, 3), 3, null);
        }
    }
}
