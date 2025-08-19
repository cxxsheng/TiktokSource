package com.bytedance.android.livesdk.schema;

import X.C076L;
import X.C0E5W;
import X.C1414420mnl;
import X.C1449390niA;
import X.C1486070ofK;
import X.C1566805y3;
import X.C1713006gX;
import X.C1756906nc;
import X.C281090AtE;
import X.C5790027l;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.IMiddlewareBaseInteractService;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.chatroom.VSDataContext;
import com.bytedance.android.livesdk.chatroom.event.UserProfileEvent;
import com.bytedance.android.livesdk.config.FIX_LIVE_FIX_USER_PROFILE_SCHEME;
import com.bytedance.android.livesdk.config.LIVE_FIX_USER_PROFILE_SCHEME;
import com.bytedance.android.livesdk.config.LIVE_SUPPORT_ONLY_SECUID_JUMP_HOST_PROFILE;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.interfaces.IUserProfileActionHandler;
import com.bytedance.android.livesdk.schema.model.UserProfileSchemaModel;
import com.bytedance.android.livesdk.user.LiveFollowExtraInfoHelper;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes25.dex */
public class UserProfileActionHandler implements IUserProfileActionHandler<UserProfileSchemaModel> {
    private boolean isReplayRoom() {
        if (C1756906nc.LIZLLL(null) != null) {
            return true;
        }
        return false;
    }

    private boolean removeOpenProfileFallback() {
        return FIX_LIVE_FIX_USER_PROFILE_SCHEME.INSTANCE.getValue().booleanValue();
    }

    private boolean isVSVideoRoom() {
        VSDataContext.f6253m.getClass();
        VSDataContext vSDataContextLIZ = C1566805y3.LIZ();
        if (vSDataContextLIZ != null) {
            return vSDataContextLIZ.cl1().getValue().booleanValue();
        }
        return false;
    }

    private boolean isInRoom() {
        if (!LIVE_FIX_USER_PROFILE_SCHEME.INSTANCE.getValue().booleanValue()) {
            return true;
        }
        if ((ServiceManager.getService(IRoomService.class) != null && ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoomFromRoomContext() != null) || isVSVideoRoom() || isReplayRoom()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        if (uri == null) {
            return false;
        }
        return TextUtils.equals("webcast_profile", uri.getHost());
    }

    private boolean onlyUseSecUid(Map<String, String> map) {
        if (map.containsKey("only_sec_uid_jump_host") && LIVE_SUPPORT_ONLY_SECUID_JUMP_HOST_PROFILE.INSTANCE.getValue().booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(Context context, UserProfileSchemaModel userProfileSchemaModel) {
        C1449390niA c1449390niALIZ = C281090AtE.LIZ();
        if (c1449390niALIZ != null) {
            c1449390niALIZ.LJIIIIZZ("webcast_profile");
        }
        String userId = userProfileSchemaModel.getUserId();
        String secUserId = userProfileSchemaModel.getSecUserId();
        if (TextUtils.isEmpty(secUserId)) {
            secUserId = userProfileSchemaModel.getSecUid();
        }
        Map<String, String> mapLIZ = C5790027l.LIZ(userProfileSchemaModel.getUri());
        if (!TextUtils.isEmpty(secUserId)) {
            ((HashMap) mapLIZ).put("sec_user_id", secUserId);
        }
        if (userProfileSchemaModel.getOrder() != null) {
            ((HashMap) mapLIZ).put("order", userProfileSchemaModel.getOrder().toString());
        }
        boolean zHandleUserProfile = handleUserProfile(context, userId, userProfileSchemaModel.getType(), mapLIZ);
        if (zHandleUserProfile && c1449390niALIZ != null) {
            c1449390niALIZ.LJII();
            c1449390niALIZ.LJI();
        }
        return zHandleUserProfile;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IUserProfileActionHandler
    public boolean handleUserProfile(Context context, String str, String str2, Map<String, String> map) {
        boolean z;
        if (C1713006gX.LIZLLL().LJ().isRecording()) {
            ToastUtil.centerToast(R.string.__res_0x7f11ad1f);
            return true;
        }
        ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getCurrentRoom();
        boolean zContainsKey = map.containsKey("is_in_room");
        if ((isInRoom() || removeOpenProfileFallback()) && TextUtils.equals(str2, "half")) {
            if (!isInRoom() && !zContainsKey) {
                return false;
            }
            if (!UserIdCompat.CC.isValidUid(str)) {
                str = ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).getCurrentUserIdStr();
            }
            UserProfileEvent userProfileEvent = new UserProfileEvent(str);
            if (map.containsKey("click_user_position")) {
                userProfileEvent.mClickUserPosition = map.get("click_user_position");
            }
            if (map.containsKey("is_from_recommend_dialog")) {
                try {
                    if (Integer.parseInt(map.get("is_from_recommend_dialog")) == 1) {
                        z = true;
                    } else {
                        z = false;
                    }
                    userProfileEvent.isFromRecommendDialog = z;
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.sc.use8", "huspro", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                }
            }
            if (map.containsKey("sec_user_id")) {
                userProfileEvent.secUserId = map.get("sec_user_id");
            }
            if (map.containsKey("dress_id")) {
                userProfileEvent.wearId = map.get("dress_id");
            }
            if (map.containsKey("interact_log_label")) {
                userProfileEvent.interactLogLabel = map.get("interact_log_label");
            }
            if (map.containsKey("event_module")) {
                userProfileEvent.mEventModule = map.get("event_module");
            }
            if (map.containsKey("source")) {
                userProfileEvent.mSource = map.get("source");
            }
            if (map.containsKey("report_source")) {
                userProfileEvent.mReportSource = map.get("report_source");
            }
            if (C1414420mnl.LIZ.getValue().booleanValue()) {
                if (map.containsKey("show_send_gift")) {
                    String str3 = map.get("show_send_gift");
                    if (!TextUtils.isEmpty(str3) && ProfileManager.VERSION.equals(str3)) {
                        userProfileEvent.setShowSendGift(true);
                    }
                }
                if (map.containsKey("from_interact_emoji_panel")) {
                    String str4 = map.get("from_interact_emoji_panel");
                    if (!TextUtils.isEmpty(str4) && ProfileManager.VERSION.equals(str4)) {
                        userProfileEvent.setFromInteractEmojiPanel(true);
                    }
                }
            }
            if (!TextUtils.isEmpty(map.get("show_anchor_live_entrance")) && TextUtils.equals(map.get("show_anchor_live_entrance"), ProfileManager.VERSION)) {
                userProfileEvent.forceShowRoomEntrance = true;
            } else {
                userProfileEvent.forceShowRoomEntrance = false;
            }
            if (map.containsKey("user_status")) {
                userProfileEvent.mUserStatus = map.get("user_status");
            }
            if (map.containsKey("report_type_for_log")) {
                userProfileEvent.mReportTypeForLog = map.get("report_type_for_log");
            }
            if (map.containsKey("commont_report_model")) {
                userProfileEvent.mCommentReportModel = (C076L) GsonProtectorUtils.fromJson(C0E5W.LIZJ, map.get("commont_report_model"), C076L.class);
            }
            if (map.containsKey("to_comment_category")) {
                userProfileEvent.toCommentCategory = map.get("to_comment_category");
            }
            if (map.containsKey("is_from_at_user_nickname")) {
                try {
                    userProfileEvent.isFromUserNickname = Integer.parseInt(map.get("is_from_at_user_nickname"));
                } catch (NumberFormatException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.li.sc.use8", "huspro", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    ALogger.i("UserProfileActionHandler", "opt isFromUserNickname fail");
                }
            }
            if (map.containsKey("report_type")) {
                userProfileEvent.reportType = map.get("report_type");
            }
            if (map.containsKey("request_page")) {
                userProfileEvent.requestPage = map.get("request_page");
            }
            if (map.containsKey("to_discussion_board_comment_id")) {
                userProfileEvent.toDiscussionBoardCommentId = map.get("to_discussion_board_comment_id");
            }
            if (map.containsKey("from_fallback") && TextUtils.equals(map.get("from_fallback"), ProfileManager.VERSION)) {
                userProfileEvent.setFallbackFromLynx(true);
            }
            if (map.containsKey("vs_follow_position")) {
                userProfileEvent.setVsFollowPosition(map.get("vs_follow_position"));
            }
            if (map.containsKey("mystery_man")) {
                String str5 = map.get("mystery_man");
                if (!TextUtils.isEmpty(str5)) {
                    try {
                        userProfileEvent.mysteryMan = Integer.parseInt(str5);
                    } catch (NumberFormatException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.a.li.sc.use8", "huspro", "java/lang/NumberFormatException", ProfileManager.VERSION);
                        ALogger.e("UserProfileActionHandler", "parse mysteryMan error" + e3);
                    }
                }
            }
            if (map.containsKey("is_anonymous")) {
                String str6 = map.get("is_anonymous");
                if (!TextUtils.isEmpty(str6)) {
                    userProfileEvent.isAnonymous = "true".equals(str6);
                }
            }
            if (ServiceManager.getService(IInteractService.class) != null && ((IMiddlewareBaseInteractService) ServiceManager.getService(IInteractService.class)).isAnonymousUser(str)) {
                userProfileEvent.isAnonymous = true;
            }
            if (map.containsKey("ktv_challenge_player_type")) {
                userProfileEvent.setKtvChallengePlayerType(map.get("ktv_challenge_player_type"));
            }
            if (map.containsKey("skip_privacy_check")) {
                String str7 = map.get("skip_privacy_check");
                if (!TextUtils.isEmpty(str7) && ProfileManager.VERSION.equals(str7)) {
                    userProfileEvent.setSkipPrivacyCheck(true);
                }
            }
            if (map.containsKey("skip_android_exist_panel_check")) {
                String str8 = map.get("skip_android_exist_panel_check");
                if (!TextUtils.isEmpty(str8) && ProfileManager.VERSION.equals(str8)) {
                    userProfileEvent.setSkipExistPanelCheck(true);
                }
            }
            if (map.containsKey("order")) {
                userProfileEvent.setOrder(Integer.parseInt(map.get("order")));
            }
            if (map.containsKey("ksong_user_type")) {
                userProfileEvent.setKsongUserType(map.get("ksong_user_type"));
            }
            if (map.containsKey("ksong_to_user_type")) {
                userProfileEvent.setKsongToUserType(map.get("ksong_to_user_type"));
            }
            try {
                if (map.containsKey("extra_follow_params")) {
                    userProfileEvent.setExtraFollowParams((HashMap) JsonUtil.parse(map.get("extra_follow_params"), HashMap.class));
                }
            } catch (Exception e4) {
                CatcherTrace.reportThrowable(e4, "c.b.a.li.sc.use8", "huspro", "java/lang/Exception", ProfileManager.VERSION);
                SafetyGuard.ensureNotReachHere(e4);
            }
            if (map.containsKey("follow_scene")) {
                try {
                    HashMap<String, String> followExtraParamsMap = LiveFollowExtraInfoHelper.getFollowExtraParamsMap(Integer.parseInt(map.get("follow_scene")));
                    if (followExtraParamsMap != null) {
                        userProfileEvent.setExtraFollowParams(followExtraParamsMap);
                    }
                } catch (Exception e5) {
                    CatcherTrace.reportThrowable(e5, "c.b.a.li.sc.use8", "huspro", "java/lang/Exception", ProfileManager.VERSION);
                    SafetyGuard.ensureNotReachHere(e5);
                }
            }
            RxBus.LIZJ().LIZ(userProfileEvent);
            return true;
        }
        if (!UserIdCompat.CC.isValidUid(str)) {
            if (onlyUseSecUid(map)) {
                if (LiveFlavorUtils.isDouyin) {
                    str = GeckoXAdapter.INVALID_BUCKET_ID;
                }
            } else {
                str = ((UserCenter) ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ()).getCurrentUserIdStr();
            }
        }
        ALogger.d("zbd-test", "roomService1 = " + ServiceManager.getService(IRoomService.class));
        ((IMiddlewareRoomService) ServiceManager.getService(IRoomService.class)).setIsOnNeedMuteAudioFullPage(true);
        ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZ().openUserProfilePage(str, map);
        return true;
    }
}
