package com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live;

import X.C0XNL;
import X.C0YGY;
import X.C0YU2;
import X.C0ZTR;
import X.C0ZTZ;
import X.C10935049i;
import X.C15NY;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1849310y7C;
import X.C1854550yFe;
import X.C20553215Nv;
import X.C2246721Cpv;
import X.C2246761Cpz;
import X.C2246771Cq0;
import X.C2246781Cq1;
import X.C559630LqQ;
import X.C904420ZTh;
import X.C904430ZTi;
import X.C916150Zq6;
import X.InterfaceC1861020yQ5;
import X.InterfaceC1866230yYU;
import X.InterfaceC19498211Ab;
import X.InterfaceC2245341Cnh;
import X.InterfaceC916180Zq9;
import Y.ACListenerS84S0100000_48;
import android.net.Uri;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.RoomFeedData;
import com.bytedance.android.livesdkapi.depend.model.live.StreamCutPosition;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.avatarpreview.LiveAvatarPreviewManager;
import com.ss.android.ugc.aweme.base.ui.CircleImageView;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.ui.LiveCircleView;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveNotificationWidget;
import com.ss.android.ugc.aweme.im.service.IIMMainProxy;
import com.ss.android.ugc.aweme.im.service.model.LivePushExtraMessage;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.streak.model.StreakUIConfigParams;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushContent;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.live.ILiveOuterService;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.avatarPreview.AvatarPreviewState;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class LiveNotificationWidget extends BaseBannerView {
    public static final C2246771Cq0 Companion = new Object() { // from class: X.1Cq0
    };
    public String eventType;
    public String itemType;
    public View liveCircleView;
    public Function1<? super Integer, Unit> mActionListener;
    public InterfaceC2245341Cnh mAvatarBorderViewController;
    public FrameLayout mAvatarContainer;
    public FrameLayout mAvatarFl;
    public final FrameLayout mAvatarIconIvFl;
    public final CircleImageView mAvatarIv;
    public RemoteImageView mAvatarLive;
    public final DmtTextView mChatIconTv;
    public final View mContentView;
    public InnerPushContent mCurlivePushContent;
    public final DmtTextView mDescriptionTv;
    public LivePushExtraMessage mLivePushExtraMessage;
    public final DmtTextView mNameSecondTv;
    public final DmtTextView mNameTv;
    public RelativeLayout mNormalContent;
    public FrameLayout mPreviewContainer;
    public InterfaceC19498211Ab mPreviewManager;
    public DmtTextView mPushActionTv;
    public final DmtTextView mRelationTag;
    public Room mRoom;
    public final View mRootView;
    public int mStatusBarHeight;
    public final C0ZTZ previewCallback;
    public String pushType;
    public HashMap<String, String> schemaExtraParams;
    public InterfaceC1861020yQ5 streak;
    public String templateId;

    public boolean com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_live_LiveNotificationWidget__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_live_LiveNotificationWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    private final void showAvatarNormalStyle() {
        showAvatarLabel();
        showAvatarRedCircle(true);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        startAnimation();
    }

    private final void parseLiveDataFromContent() {
        LivePushExtraMessage livePushExtraMessageLIZ = C2246761Cpz.LIZ(this.mCurlivePushContent);
        this.mLivePushExtraMessage = livePushExtraMessageLIZ;
        this.mRoom = C2246761Cpz.LIZIZ(livePushExtraMessageLIZ);
    }

    private final void startAnimation() {
        Object obj = this.mAvatarBorderViewController;
        if (obj != null) {
            ((C0YU2) obj).LJI();
        }
    }

    private final void stopAnimation() {
        Object obj = this.mAvatarBorderViewController;
        if (obj != null) {
            ((C0YU2) obj).LIZJ();
        }
    }

    public final boolean isDynamicAvatar() {
        return C2246761Cpz.LIZJ(this.mRoom, this.mLivePushExtraMessage);
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        stopAnimation();
        InterfaceC19498211Ab interfaceC19498211Ab = this.mPreviewManager;
        if (interfaceC19498211Ab != null) {
            interfaceC19498211Ab.unbind();
        }
    }

    private final void bindChatIconState() {
        String string;
        LivePushExtraMessage livePushExtraMessage = this.mLivePushExtraMessage;
        if (livePushExtraMessage != null) {
            string = Long.valueOf(livePushExtraMessage.getAuthorId()).toString();
        } else {
            string = null;
        }
        initNewStreak(C1754620veT.LIZJ(string));
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismissNoConsume() {
        Long lValueOf;
        super.onWindowDismissNoConsume();
        if (C904430ZTi.LIZ()) {
            Room room = this.mRoom;
            if (room != null) {
                lValueOf = Long.valueOf(room.getId());
            } else {
                lValueOf = null;
            }
            EventBusWrapper.post(new C904420ZTh(lValueOf));
        }
    }

    private final void showAvatarLabel() {
        String avatarStyle;
        int i;
        this.mAvatarLive.setVisibility(0);
        String value = LivePushExtraMessage.AVATAR_STYLE.LIVE_AVATAR_PREMIERE_CIRCLE.getVALUE();
        LivePushExtraMessage livePushExtraMessage = this.mLivePushExtraMessage;
        if (livePushExtraMessage != null) {
            avatarStyle = livePushExtraMessage.getAvatarStyle();
        } else {
            avatarStyle = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(value, avatarStyle);
        C0YGY.LIZ(zAreEqual, (LiveCircleView) this.liveCircleView);
        RemoteImageView remoteImageView = this.mAvatarLive;
        if (zAreEqual) {
            i = R.drawable.im_ic_im_live_avatar_premiere;
        } else {
            i = R.drawable.im_ic_im_live_avatar;
        }
        remoteImageView.setBackgroundResource(i);
    }

    private final void parseExtraParamsFromSchema() {
        String schema;
        InnerPushContent innerPushContent = this.mCurlivePushContent;
        if (innerPushContent != null) {
            schema = innerPushContent.getSchema();
        } else {
            schema = null;
        }
        String queryParameter = Uri.parse(schema).buildUpon().build().getQueryParameter("extra_params");
        HashMap<String, String> map = new HashMap<>();
        if (IMExtensionsKt.isNonNullOrEmpty(queryParameter)) {
            try {
                JSONObject jSONObject = new JSONObject(queryParameter);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    String strOptString = jSONObject.optString(next);
                    if (!StringUtils.isEmpty(next) && !StringUtils.isEmpty(strOptString)) {
                        map.put(next, strOptString);
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.l.liv276", "paexpfsc", "java/lang/Exception", ProfileManager.VERSION);
                String message = e.getMessage();
                if (message != null) {
                    C559630LqQ.LJFF(message, false, false, false, 14);
                }
            }
        }
        this.schemaExtraParams = map;
    }

    private final void showAvatarPreview() {
        String str;
        RoomFeedData roomFeedData;
        C0ZTR c0ztrLIZIZ;
        LiveAvatarPreviewManager liveAvatarPreviewManagerLLIZ;
        if (this.mPreviewContainer == null || !isDynamicAvatar()) {
            return;
        }
        InterfaceC19498211Ab interfaceC19498211Ab = this.mPreviewManager;
        StreamCutPosition cutPosition = null;
        if (interfaceC19498211Ab == null) {
            ILiveOuterService iLiveOuterServiceLLLLLLIL = LiveOuterService.LLLLLLIL();
            if (iLiveOuterServiceLLLLLLIL != null) {
                liveAvatarPreviewManagerLLIZ = iLiveOuterServiceLLLLLLIL.LLIZ(getContext());
            } else {
                liveAvatarPreviewManagerLLIZ = null;
            }
            this.mPreviewManager = liveAvatarPreviewManagerLLIZ;
        } else {
            interfaceC19498211Ab.unbind();
        }
        InterfaceC19498211Ab interfaceC19498211Ab2 = this.mPreviewManager;
        if (interfaceC19498211Ab2 != null && (c0ztrLIZIZ = interfaceC19498211Ab2.LIZIZ()) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.mPreviewContainer);
            this.mPreviewContainer.addView(c0ztrLIZIZ);
        }
        Room room = this.mRoom;
        if (room != null && (roomFeedData = room.roomFeedData) != null) {
            cutPosition = roomFeedData.getCutPosition();
        }
        if (ABManager.getInstance().getIntValue(true, "live_inner_push_preview_opt", 31744, 0) == 1) {
            str = "ld";
        } else {
            str = "";
        }
        C916150Zq6 c916150Zq6 = new C916150Zq6(cutPosition, false, str, C904430ZTi.LIZIZ(), C904430ZTi.LIZ(), 2);
        InterfaceC19498211Ab interfaceC19498211Ab3 = this.mPreviewManager;
        if (interfaceC19498211Ab3 != null) {
            interfaceC19498211Ab3.LIZ(this.mRoom, c916150Zq6, this.previewCallback);
        }
    }

    /* JADX WARN: Type inference failed for: r0v46, types: [X.0ZTZ] */
    public LiveNotificationWidget() {
        View viewInflate = View.inflate(getContext(), R.layout.__res_0x7f0d1cc2, this);
        this.mRootView = viewInflate;
        this.mContentView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.content);
        this.mAvatarIv = (CircleImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.avatar_iv);
        this.mAvatarIconIvFl = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bev);
        this.mNameTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.si5);
        this.mChatIconTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.dfx);
        this.mRelationTag = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rx8);
        this.mNameSecondTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.rya);
        this.mDescriptionTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.ehv);
        this.mAvatarContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.avatar_container);
        this.mAvatarLive = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id._3z6_res_0x7f0ac27b);
        this.mAvatarFl = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bd5);
        this.mNormalContent = (RelativeLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.r_c_res_0x7f0a78d6);
        this.mPushActionTv = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.u7_);
        this.mPreviewContainer = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.bft);
        this.mStatusBarHeight = UIUtils.getStatusBarHeight(getContext());
        this.templateId = "";
        this.pushType = "";
        this.eventType = "";
        this.itemType = "";
        this.schemaExtraParams = new HashMap<>();
        this.previewCallback = new InterfaceC916180Zq9() { // from class: X.0ZTZ
            @Override // X.InterfaceC916180Zq9
            public final void onDataReady() {
                FrameLayout frameLayout;
                final LiveNotificationWidget liveNotificationWidget = this.a;
                FrameLayout frameLayout2 = liveNotificationWidget.mPreviewContainer;
                if (frameLayout2 != null) {
                    TimonTransmit.android_view_View_post(frameLayout2, new Runnable() { // from class: X.0Zq7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            InterfaceC19498211Ab interfaceC19498211Ab = liveNotificationWidget.mPreviewManager;
                            if (interfaceC19498211Ab != null) {
                                interfaceC19498211Ab.LIZJ(null, false);
                            }
                        }
                    });
                }
                if (C904430ZTi.LIZ() && (frameLayout = this.a.mPreviewContainer) != null) {
                    frameLayout.setVisibility(0);
                }
            }

            @Override // X.InterfaceC916180Zq9
            public final void LJIL(AvatarPreviewState state) {
                FrameLayout frameLayout;
                Intrinsics.checkNotNullParameter(state, "state");
                switch (C0ZTV.LIZ[state.ordinal()]) {
                    case 1:
                        FrameLayout frameLayout2 = this.a.mPreviewContainer;
                        if ((frameLayout2 == null || frameLayout2.getVisibility() != 0) && (frameLayout = this.a.mPreviewContainer) != null) {
                            frameLayout.setVisibility(0);
                            break;
                        }
                        break;
                    case 2:
                    case 3:
                    case 4:
                        FrameLayout frameLayout3 = this.a.mPreviewContainer;
                        if (frameLayout3 != null) {
                            frameLayout3.setVisibility(8);
                            break;
                        }
                        break;
                    case 5:
                        FrameLayout frameLayout4 = this.a.mPreviewContainer;
                        if (frameLayout4 != null) {
                            frameLayout4.setVisibility(8);
                            break;
                        }
                        break;
                    case 6:
                        FrameLayout frameLayout5 = this.a.mPreviewContainer;
                        if (frameLayout5 != null) {
                            frameLayout5.setVisibility(8);
                            break;
                        }
                        break;
                }
            }
        };
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewInflate, new ACListenerS84S0100000_48(this, 12));
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowShow() {
        String watchPaidliveStatus;
        LivePushExtraMessage livePushExtraMessage;
        String watchPaidliveStatus2;
        logInAppPushEvent("show");
        LivePushExtraMessage livePushExtraMessage2 = this.mLivePushExtraMessage;
        if (livePushExtraMessage2 == null || livePushExtraMessage2.getIsPaidLive() != 1) {
            LiveInnerPushHelper.LIZ.getClass();
            ((ArrayList) LiveInnerPushHelper.LIZIZ).add(Long.valueOf(System.currentTimeMillis()));
        }
        HashMap<String, String> map = this.schemaExtraParams;
        if (IMExtensionsKt.isNonNullOrEmpty(this.eventType)) {
            map.put("push_reason", this.eventType);
            map.put("event_type", this.eventType);
        }
        if (IMExtensionsKt.isNonNullOrEmpty(this.pushType)) {
            map.put("push_type", this.pushType);
        }
        if (IMExtensionsKt.isNonNullOrEmpty(this.itemType)) {
            map.put("item_type", this.itemType);
        }
        if (IMExtensionsKt.isNonNullOrEmpty(this.templateId)) {
            map.put("template_id", this.templateId);
        }
        LivePushExtraMessage livePushExtraMessage3 = this.mLivePushExtraMessage;
        if (livePushExtraMessage3 != null) {
            watchPaidliveStatus = livePushExtraMessage3.getWatchPaidliveStatus();
        } else {
            watchPaidliveStatus = null;
        }
        if (!StringUtils.isEmpty(watchPaidliveStatus) && (livePushExtraMessage = this.mLivePushExtraMessage) != null && (watchPaidliveStatus2 = livePushExtraMessage.getWatchPaidliveStatus()) != null) {
            map.put("watch_paidlive_status", watchPaidliveStatus2);
        }
        logInnerPushShow(map);
        C1854550yFe.LLII("show", map);
    }

    public final Map<String, String> getCommonParams() {
        Long lValueOf;
        String anchorType;
        Long lValueOf2;
        String logId;
        String pushSource;
        Integer numValueOf;
        String privacyStatus;
        String functionType;
        Long lValueOf3;
        Long lValueOf4;
        String str;
        Integer numValueOf2;
        HashMap map = new HashMap();
        map.put("enter_from_merge", "inner_push");
        map.put("enter_method", "inner_push");
        map.put("action_type", "click");
        LivePushExtraMessage livePushExtraMessage = this.mLivePushExtraMessage;
        Long lValueOf5 = null;
        if (livePushExtraMessage != null) {
            lValueOf = Long.valueOf(livePushExtraMessage.getAuthorId());
        } else {
            lValueOf = null;
        }
        map.put("anchor_id", String.valueOf(lValueOf));
        LivePushExtraMessage livePushExtraMessage2 = this.mLivePushExtraMessage;
        if (livePushExtraMessage2 != null) {
            anchorType = livePushExtraMessage2.getAnchorType();
        } else {
            anchorType = null;
        }
        map.put("anchor_type", String.valueOf(anchorType));
        LivePushExtraMessage livePushExtraMessage3 = this.mLivePushExtraMessage;
        if (livePushExtraMessage3 != null) {
            lValueOf2 = Long.valueOf(livePushExtraMessage3.getRoomId());
        } else {
            lValueOf2 = null;
        }
        map.put("room_id", String.valueOf(lValueOf2));
        InterfaceC1866230yYU liveProxy = C1754270vdu.LIZ().getProxy().getLiveProxy();
        if (liveProxy != null) {
            map.put("request_page", ((C2246721Cpv) liveProxy).LIZ());
        }
        LivePushExtraMessage livePushExtraMessage4 = this.mLivePushExtraMessage;
        if (livePushExtraMessage4 != null) {
            logId = livePushExtraMessage4.getLogId();
        } else {
            logId = null;
        }
        map.put("request_id", String.valueOf(logId));
        map.put("push_type", this.pushType);
        map.put("push_event", this.eventType);
        LivePushExtraMessage livePushExtraMessage5 = this.mLivePushExtraMessage;
        if (livePushExtraMessage5 != null) {
            pushSource = livePushExtraMessage5.getPushSource();
        } else {
            pushSource = null;
        }
        map.put("push_source", String.valueOf(pushSource));
        LivePushExtraMessage livePushExtraMessage6 = this.mLivePushExtraMessage;
        if (livePushExtraMessage6 != null) {
            numValueOf = Integer.valueOf(livePushExtraMessage6.getIsPaidLive());
        } else {
            numValueOf = null;
        }
        map.put("is_paidlive", String.valueOf(numValueOf));
        LivePushExtraMessage livePushExtraMessage7 = this.mLivePushExtraMessage;
        if (livePushExtraMessage7 != null && livePushExtraMessage7.getLiveRoomMode() == 5) {
            LivePushExtraMessage livePushExtraMessage8 = this.mLivePushExtraMessage;
            if (livePushExtraMessage8 != null) {
                privacyStatus = livePushExtraMessage8.getPrivacyStatus();
            } else {
                privacyStatus = null;
            }
            map.put("privacy_status", String.valueOf(privacyStatus));
            LivePushExtraMessage livePushExtraMessage9 = this.mLivePushExtraMessage;
            if (livePushExtraMessage9 != null) {
                functionType = livePushExtraMessage9.getFunctionType();
            } else {
                functionType = null;
            }
            map.put("function_type", String.valueOf(functionType));
            LivePushExtraMessage livePushExtraMessage10 = this.mLivePushExtraMessage;
            if (livePushExtraMessage10 != null) {
                lValueOf3 = Long.valueOf(livePushExtraMessage10.getAuthorId());
            } else {
                lValueOf3 = null;
            }
            LivePushExtraMessage livePushExtraMessage11 = this.mLivePushExtraMessage;
            if (livePushExtraMessage11 != null) {
                lValueOf4 = Long.valueOf(livePushExtraMessage11.getDistributeUserId());
            } else {
                lValueOf4 = null;
            }
            if (Intrinsics.areEqual(lValueOf3, lValueOf4)) {
                str = "anchor";
            } else {
                str = "chat_guest";
            }
            map.put("distribute_source", str);
            LivePushExtraMessage livePushExtraMessage12 = this.mLivePushExtraMessage;
            if (livePushExtraMessage12 != null) {
                numValueOf2 = Integer.valueOf(livePushExtraMessage12.getLiveRoomMode());
            } else {
                numValueOf2 = null;
            }
            map.put("live_room_mode", String.valueOf(numValueOf2));
            LivePushExtraMessage livePushExtraMessage13 = this.mLivePushExtraMessage;
            if (livePushExtraMessage13 != null) {
                lValueOf5 = Long.valueOf(livePushExtraMessage13.getDistributeUserId());
            }
            map.put("user_id", String.valueOf(lValueOf5));
        }
        return map;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void setActionListener(Function1<? super Integer, Unit> function1) {
        this.mActionListener = function1;
    }

    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    public void onWindowDismiss(boolean z) {
        if (z) {
            logInAppPushEvent("slide_up");
        }
        LivePushExtraMessage livePushExtraMessage = this.mLivePushExtraMessage;
        if (livePushExtraMessage != null && livePushExtraMessage.getIsPaidLive() == 0) {
            LiveInnerPushHelper.LIZ.getClass();
            LiveInnerPushHelper.LIZ();
        }
    }

    private final void parsePushCommonParamsFromTTPush(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        String strOptString = jSONObject.optString("template_id");
        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
        this.templateId = strOptString;
        String strOptString2 = jSONObject.optString("push_type");
        Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
        this.pushType = strOptString2;
        String strOptString3 = jSONObject.optString("event_type");
        Intrinsics.checkNotNullExpressionValue(strOptString3, "optString(...)");
        this.eventType = strOptString3;
        String strOptString4 = jSONObject.optString("item_type");
        Intrinsics.checkNotNullExpressionValue(strOptString4, "optString(...)");
        this.itemType = strOptString4;
    }

    private final Map<String, String> getParamFromExtraStr(String str) {
        String str2;
        if (str != null) {
            if (StringExtKt.isNotNullOrEmpty(str)) {
                str2 = str;
            } else {
                str2 = null;
            }
            if (str2 != null) {
                try {
                    JSONObject jSONObject = new JSONObject(str);
                    HashMap map = new HashMap();
                    map.put("push_type", jSONObject.optString("push_type"));
                    map.put("chat_type", jSONObject.optString("chat_type"));
                    return map;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.l.liv276", "gparfexstr2", "java/lang/Exception", ProfileManager.VERSION);
                    String message = e.getMessage();
                    if (message != null) {
                        C559630LqQ.LJFF(message, false, false, false, 14);
                    }
                }
            }
        }
        return MapsKt__MapsKt.emptyMap();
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
        DmtTextView dmtTextView = this.mChatIconTv;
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

    public final void logInAppPushEvent(String str) {
        InnerPushMessage message;
        String str2;
        InnerPushMobParams innerPushMobParams = new InnerPushMobParams("", new LinkedHashMap(), "");
        InnerPushContent innerPushContent = this.mCurlivePushContent;
        if (innerPushContent != null) {
            innerPushMobParams.setActionType(str);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.putAll(getParamFromExtraStr(innerPushContent.getExtraStr()));
            if (Intrinsics.areEqual(innerPushContent.getBusinessType(), "fans_groups")) {
                str2 = "enter_fans_group";
            } else {
                str2 = "";
            }
            linkedHashMap.put("im_push_type", str2);
            innerPushMobParams.setExtra(linkedHashMap);
            innerPushMobParams.setBannerRequestId(getInnerPushRequestId());
        }
        IInnerPushService iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin = InnerPushService.createIInnerPushServicebyMonsterPlugin(false);
        InnerPushContent innerPushContent2 = this.mCurlivePushContent;
        if (innerPushContent2 != null) {
            message = innerPushContent2.getMessage();
        } else {
            message = null;
        }
        iInnerPushServiceCreateIInnerPushServicebyMonsterPlugin.logInnerPush(innerPushMobParams, message);
    }

    private final void logInnerPushShow(HashMap<String, String> map) {
        String str;
        HashMap map2 = new HashMap();
        map2.putAll(getCommonParams());
        map2.putAll(map);
        if (isDynamicAvatar()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map2.put("is_dynamic_preview", str);
        LivePushExtraMessage livePushExtraMessage = this.mLivePushExtraMessage;
        if (livePushExtraMessage != null && livePushExtraMessage.getLiveRoomMode() == 5) {
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_co_play_show", map2, "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveNotificationWidget", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveNotificationWidget", "logInnerPushShow", "(Ljava/util/HashMap;)V", "0");
            return;
        }
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(ActivityStack.getTopActivity());
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c0.d0", pageFinderVia);
        if (!(true ^ mapCreateReportParams.isEmpty())) {
            PageFinder pageFinderVia2 = PageFinder.via(ActivityStack.getTopActivity());
            Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
            mapCreateReportParams = btmSDK.createReportParams("a1128.b3295.c0.d0", pageFinderVia2);
        }
        for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
            if (entry.getValue() != null) {
                map2.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_live_show", map2, "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveNotificationWidget", "com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveNotificationWidget", "logInnerPushShow", "(Ljava/util/HashMap;)V", "0");
    }

    private final void showAvatarRedCircle(boolean z) {
        C10935049i c10935049iLLLLL;
        IIMMainProxy proxy = C1754270vdu.LIZ().getProxy();
        C2246781Cq1 c2246781Cq1LJJLIIIJILLIZJL = null;
        if (proxy != null && proxy.getLiveProxy() != null) {
            c10935049iLLLLL = LiveOuterService.LLLLLLIL().LLLLL(getContext());
        } else {
            c10935049iLLLLL = null;
        }
        if (c10935049iLLLLL instanceof View) {
            this.liveCircleView = c10935049iLLLLL;
            if (c10935049iLLLLL != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c10935049iLLLLL, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.llx).getLayoutParams());
            }
            int iDip2Px = (int) UIUtils.dip2Px(getContext(), 3.0f);
            View view = this.liveCircleView;
            if (view != null) {
                view.setPadding(iDip2Px, iDip2Px, iDip2Px, iDip2Px);
            }
            this.mAvatarContainer.addView(this.liveCircleView, 0);
        }
        if (this.liveCircleView == null) {
            ALog.e("LiveNotificationWidget", "liveCircleView is null");
            return;
        }
        if (z) {
            IIMMainProxy proxy2 = C1754270vdu.LIZ().getProxy();
            if (proxy2 != null && proxy2.getLiveProxy() != null) {
                c2246781Cq1LJJLIIIJILLIZJL = LiveOuterService.LLLLLLIL().LJJLIIIJILLIZJL();
            }
            this.mAvatarBorderViewController = c2246781Cq1LJJLIIIJILLIZJL;
            if (c2246781Cq1LJJLIIIJILLIZJL != null) {
                c2246781Cq1LJJLIIIJILLIZJL.LIZIZ(this.mAvatarFl, this.liveCircleView);
            }
            Object obj = this.mAvatarBorderViewController;
            if (obj != null) {
                ((C0YU2) obj).LIZLLL(0);
            }
            Object obj2 = this.mAvatarBorderViewController;
            if (obj2 != null) {
                ((C0YU2) obj2).LJI();
                return;
            }
            return;
        }
        updateRadius(this.mAvatarFl, 49.0f);
        updateRadius(this.mAvatarIv, 49.0f);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0093  */
    @Override // com.ss.android.ugc.aweme.innerpush.api.banner.BaseBannerView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void showBannerContent(com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo r7) {
        /*
            Method dump skipped, instructions count: 240
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.opt.live.LiveNotificationWidget.showBannerContent(com.ss.android.ugc.aweme.innerpush.api.banner.BannerInfo):void");
    }

    private final void updateRadius(View view, float f) {
        if (getContext() == null || view == null) {
            return;
        }
        int iDip2Px = (int) UIUtils.dip2Px(view.getContext(), f);
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        layoutParams.height = iDip2Px;
        layoutParams.width = iDip2Px;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
    }

    public static boolean com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_live_LiveNotificationWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(LiveNotificationWidget liveNotificationWidget, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(liveNotificationWidget.com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_live_LiveNotificationWidget__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, liveNotificationWidget);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.no.leg.op.l.liv276", "com_ss_android_ugc_aweme_im_sdk_notification_legacy_opt_live_LiveNotificationWidget_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final Uri removeQueryParameterSafely(Uri uri, String str) {
        if (!uri.isHierarchical()) {
            return uri;
        }
        Uri.Builder builderClearQuery = uri.buildUpon().clearQuery();
        Intrinsics.checkNotNullExpressionValue(builderClearQuery, "clearQuery(...)");
        for (String str2 : uri.getQueryParameterNames()) {
            if (!Intrinsics.areEqual(str2, str)) {
                Iterator<String> it = uri.getQueryParameters(str2).iterator();
                while (it.hasNext()) {
                    builderClearQuery.appendQueryParameter(str2, it.next());
                }
            }
        }
        Uri uriBuild = builderClearQuery.build();
        Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
        return uriBuild;
    }

    private final void bindAvatarView(boolean z, String str) {
        String avatarStyle;
        String avatarStyle2;
        LivePushExtraMessage livePushExtraMessage = this.mLivePushExtraMessage;
        String avatarStyle3 = null;
        if (livePushExtraMessage != null) {
            avatarStyle = livePushExtraMessage.getAvatarStyle();
        } else {
            avatarStyle = null;
        }
        LivePushExtraMessage.AVATAR_STYLE avatar_style = LivePushExtraMessage.AVATAR_STYLE.NONE;
        if (!Intrinsics.areEqual(avatarStyle, avatar_style.getVALUE())) {
            this.mAvatarContainer.setVisibility(0);
            this.mAvatarFl.setVisibility(0);
            updateRadius(this.mAvatarFl, 42.0f);
            updateRadius(this.mAvatarIv, 42.0f);
            ImFrescoHelper.LIZIZ(this.mAvatarIv, str, "LiveNotificationWidget");
            if (z) {
                LivePushExtraMessage livePushExtraMessage2 = this.mLivePushExtraMessage;
                if (livePushExtraMessage2 != null) {
                    avatarStyle2 = livePushExtraMessage2.getAvatarStyle();
                } else {
                    avatarStyle2 = null;
                }
                if (Intrinsics.areEqual(avatarStyle2, LivePushExtraMessage.AVATAR_STYLE.LIVE_AVATAR_PREMIERE_CIRCLE.getVALUE())) {
                    showAvatarLabel();
                    showAvatarRedCircle(true);
                    return;
                }
                if (Intrinsics.areEqual(avatarStyle2, LivePushExtraMessage.AVATAR_STYLE.PREVIEW_WITHOUT_LABEL.getVALUE())) {
                    if (isDynamicAvatar()) {
                        showAvatarRedCircle(false);
                        showAvatarPreview();
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cut_pos empty, style: ");
                    LivePushExtraMessage livePushExtraMessage3 = this.mLivePushExtraMessage;
                    if (livePushExtraMessage3 != null) {
                        avatarStyle3 = livePushExtraMessage3.getAvatarStyle();
                    }
                    sb.append(avatarStyle3);
                    ALog.i("LiveNotificationWidget", StringBuilderCache.release(sb));
                    showAvatarNormalStyle();
                    return;
                }
                if (Intrinsics.areEqual(avatarStyle2, LivePushExtraMessage.AVATAR_STYLE.PREVIEW_WITH_LABEL.getVALUE())) {
                    if (isDynamicAvatar()) {
                        showAvatarLabel();
                        showAvatarRedCircle(false);
                        showAvatarPreview();
                        return;
                    }
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("cut_pos empty, style: ");
                    LivePushExtraMessage livePushExtraMessage4 = this.mLivePushExtraMessage;
                    if (livePushExtraMessage4 != null) {
                        avatarStyle3 = livePushExtraMessage4.getAvatarStyle();
                    }
                    sb2.append(avatarStyle3);
                    ALog.i("LiveNotificationWidget", StringBuilderCache.release(sb2));
                    showAvatarNormalStyle();
                    return;
                }
                if (Intrinsics.areEqual(avatarStyle2, LivePushExtraMessage.AVATAR_STYLE.ONLY_AVATAR.getVALUE()) || Intrinsics.areEqual(avatarStyle2, avatar_style.getVALUE())) {
                    return;
                }
                showAvatarNormalStyle();
                return;
            }
            return;
        }
        this.mAvatarContainer.setVisibility(8);
        this.mAvatarFl.setVisibility(8);
    }
}
