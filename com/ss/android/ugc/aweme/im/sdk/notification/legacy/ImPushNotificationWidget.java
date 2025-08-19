package com.ss.android.ugc.aweme.im.sdk.notification.legacy;

import X.C0FEA;
import X.C0XNL;
import X.C116P;
import X.C1398510mO6;
import X.C15NY;
import X.C16ET;
import X.C1726060uuP;
import X.C1740710vI2;
import X.C1744080vNT;
import X.C1749930vWu;
import X.C1754270vdu;
import X.C1841780xv3;
import X.C1849310y7C;
import X.C20553215Nv;
import X.C20639215il;
import X.C2245301Cnd;
import X.C2245321Cnf;
import X.C2245351Cni;
import X.C2245971Coi;
import X.C555440Ljf;
import X.InterfaceC1861020yQ5;
import X.InterfaceC205053155k;
import Y.ACListenerS59S0200000_48;
import android.app.Activity;
import android.graphics.Bitmap;
import android.os.Handler;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewStub;
import androidx.constraintlayout.widget.ConstraintHelper;
import androidx.constraintlayout.widget.Group;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.NotificationManager;
import com.ss.android.ugc.aweme.im.internal.IChatRoomService;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABImInsertAwemeAfterPushExp;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImFriendOnlinePushSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.lightcamera.LightCameraInteractiveHelper;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ExchangeAnswerContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LiveChannelShareContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SayHelloContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePhotosContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImNotificationContent;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActivePushHandler;
import com.ss.android.ugc.aweme.im.sdk.notification.vibrate.VibrateManager;
import com.ss.android.ugc.aweme.im.sdk.relations.core.active.UserActiveStatusManager;
import com.ss.android.ugc.aweme.im.sdk.resource.BaseInteractionMessageConf;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.security.LinkScene;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerViewStyle;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS190S0101000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class ImPushNotificationWidget extends BaseBannerView {
    public static final C2245301Cnd Companion = new Object() { // from class: X.1Cnd
    };
    public Handler delayHandler;
    public EntryLightInteractionConf entryConf;
    public final long inflateEndTime;
    public final long inflateStartTime = SystemClock.uptimeMillis();
    public Pair<Integer, BaseInteractionMessageConf> lightInteractionConf;
    public final CircleImageView mAvatarIconIv;
    public final View mAvatarIcons;
    public final CircleImageView mAvatarIv;
    public final DuxTextView mChatIconTv;
    public final View mContentView;
    public NotificationContent mCurrNotificationContent;
    public int mCurrentWidgetType;
    public final DuxTextView mDescriptionFirstTv;
    public final C1841780xv3 mDescriptionIconStub;
    public final DuxTextView mDescriptionTv;
    public final DuxTextView mNameSecondTv;
    public final DuxTextView mNameTv;
    public final DuxTextView mPushActionTv;
    public final C1841780xv3 mPushAvatarStub1;
    public final C1841780xv3 mPushAvatarStub2;
    public final View mRootView;
    public String pushType;
    public InterfaceC1861020yQ5 streak;

    private final boolean isNormalType(int i) {
        return i == 15 || i == 0;
    }

    public boolean com_ss_android_ugc_aweme_im_sdk_notification_legacy_ImPushNotificationWidget__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_im_sdk_notification_legacy_ImPushNotificationWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void setActionListener(Function1<? super Integer, Unit> function1) {
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public BannerViewStyle getBannerViewStyle() {
        return BannerViewStyle.PUSH;
    }

    private final void bindImAvatarIconIfNeed() {
        bindAvatarIcon(R.drawable.im_awemenotice_ic_msg);
    }

    private final SmartImageView getMDescriptionIcon() {
        View realView;
        C1841780xv3 c1841780xv3 = this.mDescriptionIconStub;
        if (c1841780xv3 != null) {
            realView = c1841780xv3.getRealView();
        } else {
            realView = null;
        }
        if (!(realView instanceof SmartImageView)) {
            return null;
        }
        return (SmartImageView) realView;
    }

    private final CircleImageView getMPushAvatar1() {
        View realView;
        C1841780xv3 c1841780xv3 = this.mPushAvatarStub1;
        if (c1841780xv3 != null) {
            realView = c1841780xv3.getRealView();
        } else {
            realView = null;
        }
        if (!(realView instanceof CircleImageView)) {
            return null;
        }
        return (CircleImageView) realView;
    }

    private final CircleImageView getMPushAvatar2() {
        View realView;
        C1841780xv3 c1841780xv3 = this.mPushAvatarStub2;
        if (c1841780xv3 != null) {
            realView = c1841780xv3.getRealView();
        } else {
            realView = null;
        }
        if (!(realView instanceof CircleImageView)) {
            return null;
        }
        return (CircleImageView) realView;
    }

    private final boolean isGameShareInvite() {
        Integer messageType;
        NotificationContent notificationContent = this.mCurrNotificationContent;
        if (notificationContent == null || (messageType = notificationContent.getMessageType()) == null || messageType.intValue() != 97) {
            return false;
        }
        return true;
    }

    public final boolean isExchangeAnswerMsg() {
        Message imMessage;
        NotificationContent notificationContent = this.mCurrNotificationContent;
        if (notificationContent == null || (imMessage = notificationContent.getImMessage()) == null || imMessage.getMsgType() != 118) {
            return false;
        }
        return true;
    }

    public final boolean isLightCameraType() {
        Message imMessage;
        if (isNormalType(this.mCurrentWidgetType)) {
            Message message = LightCameraInteractiveHelper.LIZ;
            NotificationContent notificationContent = this.mCurrNotificationContent;
            if (notificationContent != null) {
                imMessage = notificationContent.getImMessage();
            } else {
                imMessage = null;
            }
            if (LightCameraInteractiveHelper.LJI(imMessage)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean isLiveChatInviteMsg() {
        Message imMessage;
        NotificationContent notificationContent = this.mCurrNotificationContent;
        if (notificationContent == null || (imMessage = notificationContent.getImMessage()) == null || imMessage.getMsgType() != 106) {
            return false;
        }
        return true;
    }

    private final void bindActiveIconIfNeed() {
        String fromSecUid;
        NotificationContent notificationContent = this.mCurrNotificationContent;
        if (notificationContent == null || (fromSecUid = notificationContent.getFromSecUid()) == null) {
            fromSecUid = "";
        }
        if (UserActiveStatusManager.LJIILLIIL(fromSecUid, "follow_push").getFirst().booleanValue()) {
            this.mAvatarIconIv.setVisibility(0);
            bindAvatarIcon(R.drawable.im_ic_share_wechat_green_bg);
        } else {
            this.mAvatarIcons.setVisibility(8);
        }
    }

    private final boolean isMentionDuetMsg() {
        String pushType;
        NotificationContent notificationContent = this.mCurrNotificationContent;
        String msgPushType = null;
        if (notificationContent != null) {
            pushType = notificationContent.getPushType();
        } else {
            pushType = null;
        }
        if (Intrinsics.areEqual(pushType, "4")) {
            NotificationContent notificationContent2 = this.mCurrNotificationContent;
            if (notificationContent2 != null) {
                msgPushType = notificationContent2.getMsgPushType();
            }
            if (Intrinsics.areEqual(msgPushType, "21")) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final boolean isSTCompleteMsg() {
        Integer messageType;
        Message imMessage;
        NotificationContent notificationContent = this.mCurrNotificationContent;
        if (notificationContent != null && (messageType = notificationContent.getMessageType()) != null && messageType.intValue() == 1) {
            IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
            NotificationContent notificationContent2 = this.mCurrNotificationContent;
            if (notificationContent2 != null) {
                imMessage = notificationContent2.getImMessage();
            } else {
                imMessage = null;
            }
            BaseContent baseContentLJLIL = iChatRoomServiceLIZIZ.LJLIL(imMessage, true);
            if (baseContentLJLIL != null && baseContentLJLIL.getType() == 249) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final boolean needFollowBackEntryConf() {
        String pushType;
        Message imMessage;
        Map<String, String> ext;
        NotificationContent notificationContent = this.mCurrNotificationContent;
        String str = null;
        if (notificationContent != null) {
            pushType = notificationContent.getPushType();
        } else {
            pushType = null;
        }
        if (!Intrinsics.areEqual(pushType, ProfileManager.VERSION)) {
            NotificationContent notificationContent2 = this.mCurrNotificationContent;
            if (notificationContent2 != null && (imMessage = notificationContent2.getImMessage()) != null && (ext = imMessage.getExt()) != null) {
                str = ext.get("a:light_interaction_enable");
            }
            if (!TextUtils.equals(str, ProfileManager.VERSION)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final boolean isHideMsgDetail() {
        NotificationContent notificationContent;
        NotificationContent notificationContent2 = this.mCurrNotificationContent;
        if (((notificationContent2 == null || !notificationContent2.isImMsgPush()) && ((notificationContent = this.mCurrNotificationContent) == null || !notificationContent.isImPush())) || !NotificationManager.LIZ().LJJJIL()) {
            return false;
        }
        return true;
    }

    public final boolean isLiveChannelInviteMsg() {
        Message imMessage;
        Message imMessage2;
        NotificationContent notificationContent = this.mCurrNotificationContent;
        if (notificationContent != null && (imMessage = notificationContent.getImMessage()) != null && imMessage.getMsgType() == 21) {
            IChatRoomService iChatRoomServiceLIZIZ = C1754270vdu.LIZIZ();
            NotificationContent notificationContent2 = this.mCurrNotificationContent;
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
        NotificationContent notificationContent = this.mCurrNotificationContent;
        if (notificationContent != null && (imMessage2 = notificationContent.getImMessage()) != null && imMessage2.getMsgType() == 111) {
            return true;
        }
        NotificationContent notificationContent2 = this.mCurrNotificationContent;
        if (notificationContent2 != null && (imMessage = notificationContent2.getImMessage()) != null && imMessage.getMsgType() == 116) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismissNoConsume() {
        NotificationContent notificationContent;
        String insertAwemeId;
        NotificationContent notificationContent2;
        Lazy lazy = ABImInsertAwemeAfterPushExp.LIZ;
        if (ABImInsertAwemeAfterPushExp.LIZIZ && (notificationContent = this.mCurrNotificationContent) != null && notificationContent.isImMsgPush() && (insertAwemeId = getInsertAwemeId()) != null && (notificationContent2 = this.mCurrNotificationContent) != null) {
            PlatformAbility.LIZIZ.getAwemeMain().t0(notificationContent2.getImMessage(), insertAwemeId, notificationContent2.getFromUserId(), notificationContent2.getFromSecUid(), notificationContent2.getConversationId());
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowShow() throws JSONException {
        String str;
        EventBusWrapper.post(new C2245321Cnf());
        Map<String, String> mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("inflate_duration", String.valueOf(this.inflateEndTime - this.inflateStartTime)));
        if (!ImPushNotificationWidgetNB.i) {
            if (C1398510mO6.LIZ) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            mapMutableMapOf.put("feed_total_completed", str);
            ImPushNotificationWidgetNB.i = true;
        }
        logInnerPushEvent("show", mapMutableMapOf);
    }

    private final EntryLightInteractionConf getEntryConf() {
        Object contentObj;
        SystemContent systemContent;
        SystemContent.Key[] template;
        SystemContent.Key[] template2;
        SystemContent.Key key;
        Map<String, String> extra;
        String str;
        Message imMessage;
        String fromSecUid = null;
        if (needFollowBackEntryConf()) {
            LightInteractionService lightInteractionService = LightInteractionService.LIZIZ;
            NotificationContent notificationContent = this.mCurrNotificationContent;
            if (notificationContent != null) {
                fromSecUid = notificationContent.getFromSecUid();
            }
            return lightInteractionService.LJIIIIZZ("followed_by_following", fromSecUid);
        }
        if (C2245971Coi.LIZLLL(this.mCurrNotificationContent)) {
            NotificationContent notificationContent2 = this.mCurrNotificationContent;
            if (notificationContent2 != null && (imMessage = notificationContent2.getImMessage()) != null) {
                contentObj = imMessage.getContentObj();
            } else {
                contentObj = null;
            }
            if ((contentObj instanceof SystemContent) && (systemContent = (SystemContent) contentObj) != null && systemContent.getType() == 159 && (template = systemContent.getTemplate()) != null && template.length != 0 && (template2 = systemContent.getTemplate()) != null && (key = template2[0]) != null && (extra = key.getExtra()) != null && (str = extra.get("light_interaction_path")) != null) {
                this.pushType = "chat_background";
                LightInteractionService lightInteractionService2 = LightInteractionService.LIZIZ;
                NotificationContent notificationContent3 = this.mCurrNotificationContent;
                if (notificationContent3 != null) {
                    fromSecUid = notificationContent3.getFromSecUid();
                }
                return lightInteractionService2.LJIIIIZZ(str, fromSecUid);
            }
        }
        return null;
    }

    private final String getInsertAwemeId() {
        Integer messageType;
        BaseContent baseContent;
        ShareAwemeContent shareAwemeContent;
        BaseContent baseContent2;
        ImBulletViewContent imBulletViewContent;
        BaseContent baseContent3;
        ShareAwemeContent shareAwemeContent2;
        NotificationContent notificationContent = this.mCurrNotificationContent;
        if (notificationContent == null || (messageType = notificationContent.getMessageType()) == null) {
            return null;
        }
        if (messageType.intValue() != 8 && messageType.intValue() != 168) {
            if (messageType.intValue() == 77) {
                NotificationContent notificationContent2 = this.mCurrNotificationContent;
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
            NotificationContent notificationContent3 = this.mCurrNotificationContent;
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
        NotificationContent notificationContent4 = this.mCurrNotificationContent;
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
            com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent r0 = r6.mCurrNotificationContent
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
            com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent r0 = r6.mCurrNotificationContent
            if (r0 == 0) goto L77
            boolean r0 = r0.isImMsgPush()
            if (r0 != r2) goto L77
            com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent r0 = r6.mCurrNotificationContent
            if (r0 == 0) goto L5b
            java.lang.String r2 = r0.getFromUserId()
        L2d:
            long r0 = X.C568800MCl.LIZLLL()
            java.lang.String r0 = java.lang.String.valueOf(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
            if (r0 != 0) goto L77
            com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService r2 = com.ss.android.ugc.aweme.im.sdk.lightinteraction.LightInteractionService.LIZIZ
            com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent r0 = r6.mCurrNotificationContent
            if (r0 == 0) goto L59
            java.util.Map r1 = r0.getMsgExt()
        L45:
            com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent r0 = r6.mCurrNotificationContent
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
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImPushNotificationWidget.getInteractionData():kotlin.Pair");
    }

    private final boolean isSayHelloPush() {
        Message imMessage;
        NotificationContent notificationContent;
        BaseContent baseContent;
        String content;
        NotificationContent notificationContent2 = this.mCurrNotificationContent;
        String pushContent = null;
        if (notificationContent2 != null && (imMessage = notificationContent2.getImMessage()) != null && imMessage.getMsgType() == 7 && (notificationContent = this.mCurrNotificationContent) != null && (baseContent = notificationContent.getBaseContent()) != null && baseContent.getType() == 701) {
            if (imMessage != null) {
                content = imMessage.getContent();
            } else {
                content = null;
            }
            SayHelloContent sayHelloContent = (SayHelloContent) GsonUtil.LJII(SayHelloContent.class, content);
            if (sayHelloContent != null) {
                pushContent = sayHelloContent.getPushContent();
            }
            if (StringExtKt.isNotNullOrEmpty(pushContent)) {
                return true;
            }
            return false;
        }
        return false;
    }

    private final void logNotificationFollowBackClickEvent() {
        String fromUserId;
        HashMap map = new HashMap();
        map.put("follow_type", "mutual");
        map.put("enter_method", "shuren_follow_back_push");
        NotificationContent notificationContent = this.mCurrNotificationContent;
        if (notificationContent != null && (fromUserId = notificationContent.getFromUserId()) != null) {
            map.put("to_user_id", fromUserId);
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("follow", map, "com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImPushNotificationWidget", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImPushNotificationWidget", "logNotificationFollowBackClickEvent", "()V", "0");
        PlatformAbility.LIZIZ.getFamiliar().LJIIIIZZ();
        HashMap map2 = new HashMap();
        map2.put("action_type", "follow");
        map2.put("chat_type", "shuren_follow_back");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("inner_push", map2, "com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImPushNotificationWidget", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImPushNotificationWidget", "logNotificationFollowBackClickEvent", "()V", "0");
    }

    public final boolean isFriendOnlineSayHiMsg() {
        BaseContent baseContent;
        BaseContent baseContent2;
        TextContent textContent;
        NotificationContent notificationContent = this.mCurrNotificationContent;
        if (notificationContent != null && notificationContent.isImMsgPush() && isNormalType(this.mCurrentWidgetType)) {
            NotificationContent notificationContent2 = this.mCurrNotificationContent;
            String scene = null;
            if (notificationContent2 != null) {
                baseContent = notificationContent2.getBaseContent();
            } else {
                baseContent = null;
            }
            if (baseContent instanceof TextContent) {
                NotificationContent notificationContent3 = this.mCurrNotificationContent;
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

    public ImPushNotificationWidget() {
        C1841780xv3 c1841780xv3;
        C1841780xv3 c1841780xv32;
        View mRootView = View.inflate(getContext(), R.layout.__res_0x7f0d1cbd, this);
        this.inflateEndTime = SystemClock.uptimeMillis();
        this.mRootView = mRootView;
        this.mContentView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.content);
        this.mAvatarIv = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.avatar_iv);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.bew);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof Group) {
            ((ConstraintHelper) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById).setReferencedIds(new int[]{R.id.beu, R.id.bet});
        }
        this.mAvatarIcons = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.mAvatarIconIv = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.bet);
        ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.u8d);
        if (viewStub != null) {
            c1841780xv3 = new C1841780xv3(viewStub, R.layout.__res_0x7f0d1cd1);
        } else {
            c1841780xv3 = null;
        }
        this.mPushAvatarStub1 = c1841780xv3;
        ViewStub viewStub2 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.u8f);
        if (viewStub2 != null) {
            c1841780xv32 = new C1841780xv3(viewStub2, R.layout.__res_0x7f0d1cd2);
        } else {
            c1841780xv32 = null;
        }
        this.mPushAvatarStub2 = c1841780xv32;
        this.mNameTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.si5);
        this.mChatIconTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.dfx);
        this.mNameSecondTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.rya);
        this.mDescriptionFirstTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.fxe);
        this.mDescriptionTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.ehv);
        ViewStub viewStub3 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.fxg);
        this.mDescriptionIconStub = viewStub3 != null ? new C1841780xv3(viewStub3, R.layout.__res_0x7f0d1cd0) : null;
        DuxTextView mPushActionTv = (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(mRootView, R.id.u7_);
        this.mPushActionTv = mPushActionTv;
        this.pushType = "follow_back";
        Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mRootView, new ACListenerS59S0200000_48(mRootView, this, 2));
        Intrinsics.checkNotNullExpressionValue(mPushActionTv, "mPushActionTv");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(mPushActionTv, new ACListenerS59S0200000_48(mPushActionTv, this, 3));
    }

    private final void bindActionTips() {
        boolean z;
        String strLJI;
        BaseInteractionMessageConf second;
        int i = 0;
        if (isHideMsgDetail()) {
            this.mPushActionTv.setText(C0FEA.LIZ(R.string.__res_0x7f11439c));
            this.mPushActionTv.setVisibility(0);
            return;
        }
        if (this.mCurrentWidgetType == 12) {
            z = true;
        } else {
            z = false;
        }
        Pair<Integer, BaseInteractionMessageConf> pair = this.lightInteractionConf;
        Message imMessage = null;
        strLJIIL = null;
        String strLJIIL = null;
        if (pair != null) {
            BaseInteractionMessageConf second2 = pair.getSecond();
            if (second2 != null) {
                strLJI = second2.LJI();
            } else {
                strLJI = null;
            }
            Pair<Integer, BaseInteractionMessageConf> pair2 = this.lightInteractionConf;
            if (pair2 != null && (second = pair2.getSecond()) != null) {
                strLJIIL = second.LJIIL();
            }
            Pair<Integer, BaseInteractionMessageConf> pair3 = this.lightInteractionConf;
            if (pair3 != null && pair3.getFirst().intValue() == 1 && IMExtensionsKt.isNonNullOrEmpty(strLJI) && IMExtensionsKt.isNonNullOrEmpty(strLJIIL)) {
                this.mPushActionTv.setText(strLJI);
                this.mPushActionTv.setVisibility(0);
                return;
            } else {
                this.mPushActionTv.setVisibility(4);
                return;
            }
        }
        EntryLightInteractionConf entryLightInteractionConf = this.entryConf;
        if (entryLightInteractionConf != null) {
            CharSequence charSequenceLJIIIZ = LightInteractionService.LIZIZ.LJIIIZ(entryLightInteractionConf, this.mPushActionTv.getLineHeight());
            if (!TextUtils.isEmpty(charSequenceLJIIIZ)) {
                this.mPushActionTv.setText(charSequenceLJIIIZ);
                this.mPushActionTv.setVisibility(0);
                return;
            } else {
                this.mPushActionTv.setVisibility(4);
                return;
            }
        }
        if (isLightCameraType()) {
            Message message = LightCameraInteractiveHelper.LIZ;
            NotificationContent notificationContent = this.mCurrNotificationContent;
            if (notificationContent != null) {
                imMessage = notificationContent.getImMessage();
            }
            String strLJ = LightCameraInteractiveHelper.LJ(imMessage);
            if (!TextUtils.isEmpty(strLJ)) {
                this.mPushActionTv.setText(strLJ);
                this.mPushActionTv.setVisibility(0);
                return;
            } else {
                this.mPushActionTv.setVisibility(4);
                return;
            }
        }
        if (isFriendOnlineSayHiMsg()) {
            this.mPushActionTv.setText((String) ImFriendOnlinePushSetting.LIZJ.getValue());
            this.mPushActionTv.setVisibility(0);
            return;
        }
        if (this.mCurrentWidgetType == 100) {
            this.mPushActionTv.setVisibility(4);
            return;
        }
        NotificationContent notificationContent2 = this.mCurrNotificationContent;
        if ((notificationContent2 == null || TextUtils.isEmpty(notificationContent2.m913getNoticeUserAction())) && !z) {
            this.mPushActionTv.setVisibility(4);
            return;
        }
        if (!isLiveChatInviteMsg() && !isLiveChannelInviteMsg()) {
            if (isStoryChangeMsg()) {
                this.mPushActionTv.setText(C0FEA.LIZ(R.string.__res_0x7f11439c));
                this.mPushActionTv.setVisibility(0);
                return;
            }
            if (isExchangeAnswerMsg()) {
                DuxTextView duxTextView = this.mPushActionTv;
                if (duxTextView == null) {
                    return;
                }
                duxTextView.setText(C0FEA.LIZ(R.string.__res_0x7f11439c));
                duxTextView.setVisibility(0);
                return;
            }
            if (isMentionDuetMsg()) {
                this.mPushActionTv.setVisibility(4);
                return;
            }
            if (isSTCompleteMsg()) {
                this.mPushActionTv.setText(C0FEA.LIZ(R.string.__res_0x7f11439d));
                this.mPushActionTv.setVisibility(0);
                return;
            }
            if (z) {
                this.mPushActionTv.setText(C0FEA.LIZ(R.string.__res_0x7f113fec));
            } else {
                NotificationContent notificationContent3 = this.mCurrNotificationContent;
                if (notificationContent3 != null && Intrinsics.areEqual(notificationContent3.isSameUserPush(), Boolean.TRUE)) {
                    this.mPushActionTv.setText(C0FEA.LIZ(R.string.__res_0x7f1146bd));
                } else {
                    DuxTextView duxTextView2 = this.mPushActionTv;
                    NotificationContent notificationContent4 = this.mCurrNotificationContent;
                    Intrinsics.checkNotNull(notificationContent4);
                    duxTextView2.setText(notificationContent4.m913getNoticeUserAction());
                }
            }
            DuxTextView duxTextView3 = this.mPushActionTv;
            if (isGameShareInvite()) {
                i = 8;
            }
            duxTextView3.setVisibility(i);
            return;
        }
        this.mPushActionTv.setText(C0FEA.LIZ(R.string.__res_0x7f1143d5));
        this.mPushActionTv.setVisibility(0);
    }

    private final void logInnerPushButtonEvent(String str) {
        C2245971Coi.LJII(this.mCurrNotificationContent, str);
    }

    private final void setPushAvatarsVisibility(int i) {
        C1841780xv3 c1841780xv3 = this.mPushAvatarStub1;
        if (c1841780xv3 != null) {
            c1841780xv3.setVisibility(i);
        }
        C1841780xv3 c1841780xv32 = this.mPushAvatarStub2;
        if (c1841780xv32 != null) {
            c1841780xv32.setVisibility(i);
        }
    }

    private final void bindAvatarIcon(int i) {
        C555440Ljf c555440Ljf = new C555440Ljf(this.mAvatarIconIv);
        c555440Ljf.LIZ.LJ = i;
        c555440Ljf.LIZ("cause_ImPushNotificationWidget1");
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        this.mAvatarIcons.setVisibility(0);
    }

    private final void bindLocalAvatarIv(int i) {
        C555440Ljf c555440Ljf = new C555440Ljf(this.mAvatarIv);
        c555440Ljf.LIZ.LJ = i;
        c555440Ljf.LIZ("cause_ImPushNotificationWidget3");
        ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
        this.mAvatarIv.setVisibility(0);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismiss(boolean z) throws JSONException {
        EventBusWrapper.post(new C2245321Cnf());
        if (z) {
            C2245971Coi.LJIIIIZZ(this.mCurrNotificationContent, "slide_up", null, true);
        }
    }

    private final void bindChatIcon(NotificationContent notificationContent) {
        if (notificationContent.getConversationType() != null) {
            Integer conversationType = notificationContent.getConversationType();
            int i = IMEnum.ConversationType.SINGLE_CHAT;
            if (conversationType == null || conversationType.intValue() != i) {
                Integer conversationType2 = notificationContent.getConversationType();
                int i2 = IMEnum.ConversationType.GROUP_CHAT;
                if (conversationType2 == null || conversationType2.intValue() != i2) {
                    return;
                }
            }
        }
        initNewStreak(notificationContent.getConversationId());
    }

    private final void bindDescriptionIcon(String str) {
        if (str == null) {
            C1841780xv3 c1841780xv3 = this.mDescriptionIconStub;
            if (c1841780xv3 != null) {
                c1841780xv3.setVisibility(8);
                return;
            }
            return;
        }
        C1841780xv3 c1841780xv32 = this.mDescriptionIconStub;
        if (c1841780xv32 != null) {
            c1841780xv32.setVisibility(0);
        }
        C555440Ljf c555440Ljf = new C555440Ljf(getMDescriptionIcon());
        c555440Ljf.LIZ.setConfig(Bitmap.Config.ARGB_8888);
        c555440Ljf.LIZ("cause_ImPushNotificationWidget2");
        FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
        frescoLoadParams.LIZLLL = str;
        ImFrescoHelper.loadFresco(frescoLoadParams);
    }

    private final void bindTitle(NotificationContent notificationContent) {
        this.mNameTv.setVisibility(0);
        this.mNameSecondTv.setVisibility(0);
        if (isHideMsgDetail()) {
            this.mNameTv.setText(C0FEA.LIZ(R.string.__res_0x7f1146de));
            this.mNameTv.setVisibility(0);
            this.mNameSecondTv.setVisibility(8);
        } else {
            this.mNameSecondTv.setText(notificationContent.getSecondTitle());
            this.mNameTv.setText(notificationContent.getTitle());
            bindChatIcon(notificationContent);
        }
    }

    private final void showPushReplyView(String str) {
        Activity activityLJ;
        if (this.mCurrNotificationContent != null && (activityLJ = C1740710vI2.LJ()) != null && (activityLJ instanceof FragmentActivity)) {
            BaseBannerView.dismiss$default(this, false, false, null, 7, null);
            View mRootView = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            C1744080vNT.LJI(mRootView, this.mCurrNotificationContent, LinkScene.INNER_PUSH);
            NotificationContent notificationContent = this.mCurrNotificationContent;
            Intrinsics.checkNotNull(notificationContent);
            C2245351Cni.LIZ((FragmentActivity) activityLJ, notificationContent, str);
        }
    }

    public final void openLiveRoom(BaseContent baseContent) {
        String schema;
        if (baseContent == null) {
            return;
        }
        if (baseContent instanceof LiveChannelShareContent) {
            schema = ((LiveChannelShareContent) baseContent).getSchema();
        } else if (baseContent instanceof ShareLiveContent) {
            schema = ((ShareLiveContent) baseContent).getSchema();
        } else {
            schema = "";
        }
        C16ET c16etLIZ = C1726060uuP.LIZ(schema, "live_chat_channel_share");
        c16etLIZ.LIZJ.putExtra("enter_from_merge", "inner_push");
        c16etLIZ.LIZJ.putExtra("enter_method", "inner_push");
        c16etLIZ.LIZIZ();
    }

    private final void bindDescriptionIcon(NotificationContent notificationContent) {
        CharSequence description;
        Integer messageType = notificationContent.getMessageType();
        CharSequence charSequenceReplaceRange = null;
        if (messageType != null && messageType.intValue() == 5) {
            BaseContent baseContent = notificationContent.getBaseContent();
            int iIndexOf$default = 0;
            if (baseContent != null && baseContent.getType() == 506 && (notificationContent.getBaseContent() instanceof EmojiContent) && (description = notificationContent.getDescription()) != null && description.length() != 0) {
                CharSequence description2 = notificationContent.getDescription();
                if (description2 != null) {
                    String msgHint = notificationContent.getBaseContent().getMsgHint();
                    Intrinsics.checkNotNullExpressionValue(msgHint, "getMsgHint(...)");
                    iIndexOf$default = StringsKt__StringsKt.indexOf$default(description2, msgHint, 0, false, 6, (Object) null);
                }
                int length = notificationContent.getBaseContent().getMsgHint().length() + iIndexOf$default;
                if (iIndexOf$default != length && iIndexOf$default >= 0) {
                    CharSequence description3 = notificationContent.getDescription();
                    if (description3 != null) {
                        charSequenceReplaceRange = StringsKt__StringsKt.replaceRange(description3, iIndexOf$default, length, "");
                    }
                    notificationContent.setDescription(charSequenceReplaceRange);
                    bindDescriptionIcon(((EmojiContent) notificationContent.getBaseContent()).getLightIcon());
                    return;
                }
                bindDescriptionIcon((String) null);
                return;
            }
        }
        bindDescriptionIcon((String) null);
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
        DuxTextView duxTextView = this.mChatIconTv;
        if (duxTextView != null) {
            duxTextView.setVisibility(8);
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

    public final void doEnterCurrentConversation(int i) throws JSONException {
        IIMXRtcProxy xrtcProxy;
        String conversationId = null;
        if (ActivityStack.getTopActivity() != null && (xrtcProxy = C1754270vdu.LIZ().getProxy().getXrtcProxy()) != null) {
            Activity topActivity = ActivityStack.getTopActivity();
            Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
            if (xrtcProxy.LIZJ(topActivity)) {
                IIMXRtcProxy xrtcProxy2 = C1754270vdu.LIZ().getProxy().getXrtcProxy();
                if (xrtcProxy2 != null) {
                    NotificationContent notificationContent = this.mCurrNotificationContent;
                    if (notificationContent != null) {
                        conversationId = notificationContent.getConversationId();
                    }
                    xrtcProxy2.LJJIIZ(conversationId, new ALambdaS190S0101000_48(this, i, 2));
                    return;
                }
                return;
            }
        }
        NotificationContent notificationContent2 = this.mCurrNotificationContent;
        if (notificationContent2 != null) {
            notificationContent2.enterCurrentConversation(i);
        }
        logInnerPushEvent$default(this, "click", null, 2, null);
    }

    public final void doAction(int i) throws JSONException {
        Message imMessage;
        ExchangeAnswerContent exchangeAnswerContent;
        String fromUserId;
        if (i != 0) {
            String fromSecUid = null;
            if (i != 12) {
                if (i != 3) {
                    if (i != 4) {
                        switch (i) {
                            case 6:
                                cancelWindowTimer();
                                logInnerPushEvent$default(this, "click_text", null, 2, null);
                                showPushReplyView("click_reply");
                                break;
                            case 7:
                                cancelWindowTimer();
                                logInnerPushEvent$default(this, "click", null, 2, null);
                                NotificationContent notificationContent = this.mCurrNotificationContent;
                                if (notificationContent != null) {
                                    notificationContent.enterCurrentConversation(i);
                                    break;
                                }
                                break;
                            case 9:
                                PlatformAbility platformAbility = PlatformAbility.LIZIZ;
                                InterfaceC205053155k follow = platformAbility.getFollow();
                                NotificationContent notificationContent2 = this.mCurrNotificationContent;
                                if (notificationContent2 != null) {
                                    fromUserId = notificationContent2.getFromUserId();
                                } else {
                                    fromUserId = null;
                                }
                                NotificationContent notificationContent3 = this.mCurrNotificationContent;
                                if (notificationContent3 != null) {
                                    fromSecUid = notificationContent3.getFromSecUid();
                                }
                                platformAbility.getRelation().LJJJJZ();
                                platformAbility.getRelation().LJIL();
                                follow.LIZ(fromUserId, fromSecUid, 1, 35, -1, 1, null, new C116P() { // from class: X.0mOE
                                    @Override // X.C116P
                                    public final void LIZIZ(String str) {
                                    }

                                    @Override // X.C116P
                                    public final void LIZ() {
                                        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), C0FEA.LIZ(R.string.__res_0x7f113ff1), 0).show();
                                        DuxTextView duxTextView = this.LIZ.mPushActionTv;
                                        duxTextView.setText(C0FEA.LIZ(R.string.__res_0x7f113fff));
                                        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.__res_0x7f060192));
                                        C19471010zp.LIZIZ.LJJIIJZLJL(1, 35, -1, true);
                                    }

                                    @Override // X.C116P
                                    public final void LIZJ() {
                                        DmtToast.makeNeutralToast(AppContextManager.INSTANCE.getApplicationContext(), C0FEA.LIZ(R.string.__res_0x7f113ff2), 0).show();
                                        DuxTextView duxTextView = this.LIZ.mPushActionTv;
                                        duxTextView.setText(C0FEA.LIZ(R.string.__res_0x7f113ffe));
                                        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getContext(), R.color.__res_0x7f060192));
                                    }

                                    @Override // X.C116P
                                    public final void onFailed(Exception exc) {
                                        PlatformAbility.LIZIZ.getLegacy().LJJIIJZLJL(AppContextManager.INSTANCE.getApplicationContext(), exc, R.string.__res_0x7f113ff0);
                                    }
                                });
                                logNotificationFollowBackClickEvent();
                                break;
                        }
                        return;
                    }
                    resetWindowTimer();
                    logInnerPushEvent$default(this, "slide_down", null, 2, null);
                    logInnerPushButtonEvent("show");
                    return;
                }
                BaseBannerView.dismiss$default(this, false, false, null, 7, null);
                logInnerPushEvent$default(this, "slide_up", null, 2, null);
                return;
            }
            NotificationContent notificationContent4 = this.mCurrNotificationContent;
            if (notificationContent4 == null || (imMessage = notificationContent4.getImMessage()) == null) {
                return;
            }
            BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(imMessage, true);
            if (!(baseContentLJLIL instanceof ExchangeAnswerContent) || (exchangeAnswerContent = (ExchangeAnswerContent) baseContentLJLIL) == null) {
                return;
            }
            C1754270vdu.LIZIZ().LLIILII(imMessage, exchangeAnswerContent);
            return;
        }
        NotificationContent notificationContent5 = this.mCurrNotificationContent;
        if (notificationContent5 != null && notificationContent5.isImMsgPush()) {
            BaseBannerView.dismiss$default(this, false, false, null, 7, null);
            doEnterCurrentConversation(i);
        } else {
            BaseBannerView.dismiss$default(this, false, false, new ALambdaS190S0101000_48(this, i, 1), 3, null);
        }
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void showBannerContent(final BannerInfo content) {
        String conversationId;
        String uid;
        String conversationId2;
        Intrinsics.checkNotNullParameter(content, "content");
        if (!(content instanceof NotificationContent)) {
            return;
        }
        NotificationContent notificationContent = (NotificationContent) content;
        this.mCurrNotificationContent = notificationContent;
        this.mCurrentWidgetType = notificationContent.getType();
        this.mAvatarIv.setVisibility(0);
        setPushAvatarsVisibility(8);
        this.mAvatarIcons.setVisibility(8);
        this.mChatIconTv.setVisibility(8);
        InterfaceC1861020yQ5 interfaceC1861020yQ5 = this.streak;
        if (interfaceC1861020yQ5 != null) {
            interfaceC1861020yQ5.setViewVisibility(8);
        }
        this.lightInteractionConf = getInteractionData();
        this.entryConf = getEntryConf();
        C20639215il.LIZ(!NotificationManager.LIZ().LJJJIL());
        bindHeadImage(notificationContent);
        bindTitle(notificationContent);
        bindActionTips();
        bindDescription(notificationContent);
        NotificationContent notificationContent2 = this.mCurrNotificationContent;
        Message imMessage = null;
        if (notificationContent2 != null) {
            conversationId = notificationContent2.getConversationId();
        } else {
            conversationId = null;
        }
        if (conversationId != null) {
            View mRootView = this.mRootView;
            Intrinsics.checkNotNullExpressionValue(mRootView, "mRootView");
            NotificationContent notificationContent3 = this.mCurrNotificationContent;
            if (notificationContent3 != null) {
                conversationId2 = notificationContent3.getConversationId();
            } else {
                conversationId2 = null;
            }
            C1744080vNT.LIZJ(mRootView, conversationId2);
        } else {
            NotificationContent notificationContent4 = this.mCurrNotificationContent;
            if (notificationContent4 != null && notificationContent4.getUid() != null) {
                View mRootView2 = this.mRootView;
                Intrinsics.checkNotNullExpressionValue(mRootView2, "mRootView");
                NotificationContent notificationContent5 = this.mCurrNotificationContent;
                if (notificationContent5 != null) {
                    uid = notificationContent5.getUid();
                } else {
                    uid = null;
                }
                C1744080vNT.LIZLLL(mRootView2, uid);
            }
        }
        View view = this.mContentView;
        if (view != null) {
            TimonTransmit.android_view_View_postDelayed(view, new Runnable() { // from class: X.1CnY
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strRelease;
                    View view2 = this.a.mContentView;
                    if (view2 != null) {
                        if (!TextUtils.isEmpty(((ImNotificationContent) content).getTitle())) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(((ImNotificationContent) content).getTitle());
                            sb.append(' ');
                            CharSequence description = ((ImNotificationContent) content).getDescription();
                            if (description == null) {
                                description = "";
                            }
                            sb.append((Object) description);
                            strRelease = StringBuilderCache.release(sb);
                        } else {
                            strRelease = "收到了一条站内推送";
                        }
                        view2.setContentDescription(strRelease);
                    }
                    View view3 = this.a.mContentView;
                    if (view3 != null) {
                        view3.sendAccessibilityEvent(128);
                    }
                }
            }, 200L);
        }
        NotificationContent notificationContent6 = this.mCurrNotificationContent;
        if (notificationContent6 != null && notificationContent6.isImMsgPush()) {
            int i = VibrateManager.LIZ;
            NotificationContent notificationContent7 = this.mCurrNotificationContent;
            if (notificationContent7 != null) {
                imMessage = notificationContent7.getImMessage();
            }
            VibrateManager.LIZLLL(imMessage);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:97:0x01bc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void bindDescription(com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent r9) {
        /*
            Method dump skipped, instructions count: 498
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.ImPushNotificationWidget.bindDescription(com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent):void");
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    private final void bindHeadImage(NotificationContent notificationContent) {
        boolean z;
        if (isHideMsgDetail()) {
            bindLocalAvatarIv(R.drawable.im_push_default_icon);
            this.mAvatarIcons.setVisibility(8);
            return;
        }
        CircleImageView mAvatarIv = this.mAvatarIv;
        Intrinsics.checkNotNullExpressionValue(mAvatarIv, "mAvatarIv");
        Integer conversationType = notificationContent.getConversationType();
        int i = IMEnum.ConversationType.GROUP_CHAT;
        if (conversationType != null && conversationType.intValue() == i) {
            z = true;
        } else {
            z = false;
        }
        C1749930vWu.LIZ(mAvatarIv, z);
        if (!isNormalType(notificationContent.getType()) && notificationContent.getType() != 6 && notificationContent.getType() != 12 && notificationContent.getType() != 1 && notificationContent.getType() != 5 && notificationContent.getType() != 17) {
            if (notificationContent.getType() == 11) {
                ImFrescoHelper.LIZIZ(this.mAvatarIv, notificationContent.getAvatarUrl(), "ImPushNotificationWidget2");
                bindAvatarIcon(R.drawable.im_awemenotice_ic_notice_publish_new);
                return;
            }
            if (notificationContent.getType() == 13) {
                ImFrescoHelper.LIZIZ(this.mAvatarIv, notificationContent.getAvatarUrl(), "ImPushNotificationWidget3");
                bindAvatarIcon(R.drawable.im_awemenotice_ic_notice_forward);
                return;
            }
            if (notificationContent.getType() == 7) {
                ImFrescoHelper.LIZIZ(this.mAvatarIv, notificationContent.getAvatarUrl(), "ImPushNotificationWidget4");
                bindAvatarIcon(R.drawable.im_awemenotice_ic_notice_comment);
                return;
            }
            if (notificationContent.getType() == 8) {
                ImFrescoHelper.LIZIZ(this.mAvatarIv, notificationContent.getAvatarUrl(), "ImPushNotificationWidget5");
                bindAvatarIcon(R.drawable.im_awemenotice_ic_notice_like);
                return;
            }
            if (notificationContent.getType() == 9) {
                ImFrescoHelper.LIZIZ(this.mAvatarIv, notificationContent.getAvatarUrl(), "ImPushNotificationWidget6");
                bindAvatarIcon(R.drawable.im_awemenotice_ic_notice_at);
                return;
            }
            if (notificationContent.getType() == 10) {
                List<String> pushAssembleAvatarUrl = notificationContent.getPushAssembleAvatarUrl();
                if (pushAssembleAvatarUrl != null) {
                    if (pushAssembleAvatarUrl.size() > 1) {
                        this.mAvatarIv.setVisibility(8);
                        setPushAvatarsVisibility(0);
                        ImFrescoHelper.LIZIZ(getMPushAvatar1(), pushAssembleAvatarUrl.get(0), "ImPushNotificationWidget7");
                        ImFrescoHelper.LIZIZ(getMPushAvatar2(), pushAssembleAvatarUrl.get(1), "ImPushNotificationWidget8");
                    } else if (pushAssembleAvatarUrl.size() == 1) {
                        this.mAvatarIv.setVisibility(0);
                        setPushAvatarsVisibility(8);
                        ImFrescoHelper.LIZIZ(this.mAvatarIv, pushAssembleAvatarUrl.get(0), "ImPushNotificationWidget9");
                    }
                }
                String pushType = notificationContent.getPushType();
                if (pushType != null) {
                    switch (pushType.hashCode()) {
                        case 50:
                            if (pushType.equals("2")) {
                                bindAvatarIcon(R.drawable.im_awemenotice_ic_notice_comment);
                                return;
                            }
                            break;
                        case 51:
                            if (pushType.equals("3")) {
                                bindAvatarIcon(R.drawable.im_awemenotice_ic_notice_like);
                                return;
                            }
                            break;
                        case 52:
                            if (pushType.equals("4")) {
                                bindAvatarIcon(R.drawable.im_awemenotice_ic_notice_at);
                                return;
                            }
                            break;
                    }
                }
                this.mAvatarIcons.setVisibility(8);
                return;
            }
            if (notificationContent.getType() != 100) {
                return;
            }
            ImFrescoHelper.LIZIZ(this.mAvatarIv, notificationContent.getAvatarUrl(), "ImPushNotificationWidget10");
            this.mAvatarIcons.setVisibility(8);
            return;
        }
        if (notificationContent.getAvatar() != null) {
            ImFrescoHelper.LIZ(this.mAvatarIv, notificationContent.getAvatar(), "ImPushNotificationWidget");
        } else if (notificationContent.getAvatarUrl() != null) {
            ImFrescoHelper.LIZIZ(this.mAvatarIv, notificationContent.getAvatarUrl(), "ImPushNotificationWidget1");
        }
        if (notificationContent.getType() == 6) {
            bindActiveIconIfNeed();
            return;
        }
        if (notificationContent.getType() == 12) {
            return;
        }
        if ((notificationContent.getAvatar() == null && notificationContent.getAvatarUrl() == null) || notificationContent.getType() == 17 || C2245971Coi.LIZLLL(this.mCurrNotificationContent)) {
            return;
        }
        bindImAvatarIconIfNeed();
    }

    private final void logInnerPushEvent(String str, Map<String, String> map) throws JSONException {
        C2245971Coi.LJIIIIZZ(this.mCurrNotificationContent, str, map, true);
    }

    public static boolean com_ss_android_ugc_aweme_im_sdk_notification_legacy_ImPushNotificationWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(ImPushNotificationWidget imPushNotificationWidget, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(imPushNotificationWidget.com_ss_android_ugc_aweme_im_sdk_notification_legacy_ImPushNotificationWidget__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, imPushNotificationWidget);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.ImPushNotificationWidget", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_ImPushNotificationWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void logInnerPushEvent$default(ImPushNotificationWidget imPushNotificationWidget, String str, Map map, int i, Object obj) throws JSONException {
        if ((i & 2) != 0) {
            map = null;
        }
        imPushNotificationWidget.logInnerPushEvent(str, map);
    }
}
