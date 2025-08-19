package com.ss.android.ugc.aweme.refactor.douyin.live.share;

import X.AbstractC1069140dor;
import X.AbstractC20673315oG;
import X.C0CVS;
import X.C0CZB;
import X.C0LDV;
import X.C1027220cjF;
import X.C1027510cji;
import X.C1084170eD6;
import X.C1086920eHX;
import X.C1087030eHi;
import X.C1093410eS0;
import X.C1484250ocO;
import X.C1484740odB;
import X.C1484910odS;
import X.C14NO;
import X.C14NT;
import X.C1617670s5a;
import X.C20298014Nr;
import X.C20651915ko;
import X.C20652115kq;
import X.C20658115lo;
import X.C20663815mj;
import X.C20673115oE;
import X.C20675015oX;
import X.C20675215oZ;
import X.C20675315oa;
import X.C20675515oc;
import X.C20703015t3;
import X.C967180bAP;
import X.C967190bAQ;
import X.InterfaceC1028550clO;
import X.InterfaceC1064730dhk;
import X.InterfaceC1081850e9M;
import X.InterfaceC1084240eDD;
import X.InterfaceC1087550eIY;
import X.InterfaceC1093570eSG;
import X.InterfaceC1094210eTI;
import X.InterfaceC1440310nTW;
import X.InterfaceC1618870s7W;
import X.InterfaceC20675415ob;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.livehostapi.business.depend.share.ShareParams;
import com.bytedance.android.livehostapi.business.depend.share.ShareScene;
import com.bytedance.android.livehostapi.business.depend.share.ShareSubScene;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.model.live.IBaseStreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveRoomMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.commerce.base.json.JsonUtilKt;
import com.bytedance.commerce.base.string.StringUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.draft.model.DataTransferHelperKt;
import com.ss.android.ugc.aweme.experiment.SJBLiveSharePanelDowngradeExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.ShareCompleteEvent;
import com.ss.android.ugc.aweme.im.service.service.IExternalShareService;
import com.ss.android.ugc.aweme.im.service.service.IImShareServiceKt;
import com.ss.android.ugc.aweme.im.service.share.callback.IImFetchBulletDataCallback;
import com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback;
import com.ss.android.ugc.aweme.im.share.api.data.source.SharePanelScene;
import com.ss.android.ugc.aweme.im.share.api.sharelist.IMShareContactType;
import com.ss.android.ugc.aweme.kiwi.ui.QUIModule;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage;
import com.ss.android.ugc.aweme.settings.ShareClipWindowDowngradeSettings;
import com.ss.android.ugc.aweme.settings.SharePanelResourceSettings;
import com.ss.android.ugc.aweme.share.LinkDefaultSharePackage;
import com.ss.android.ugc.aweme.share.ShareProxyService;
import com.ss.android.ugc.aweme.share.improve.UniversalConfigKt;
import com.ss.android.ugc.aweme.share.improve.im.ShoppingImFetchBulletDataCallback;
import com.ss.android.ugc.aweme.share.qrcode.loop.LoopItemModel;
import com.ss.android.ugc.aweme.share.qrcode.loop.LoopPresenter;
import com.ss.android.ugc.aweme.share.service.IShareFeedService;
import com.ss.android.ugc.aweme.sharePlatformApi.ChannelKey;
import com.ss.android.ugc.aweme.sharefeed.impl.ShareFeedImpl;
import com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel;
import com.ss.android.ugc.aweme.shareplatform.social.SocialCoreModel;
import com.ss.android.ugc.aweme.sharer.panelv2.base.DefaultChannelKey;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.sharer.ui.SheetAction;
import com.ss.android.ugc.aweme.sharer.ui.bottomoftitle.SharePanelBottomOfTitleViewTag;
import com.ss.android.ugc.aweme.sharer.ui.utils.ExtraKey;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.awemepushapi.PermissionScene;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS102S0400000_24;
import kotlin.jvm.internal.ALambdaS247S0300000_24;
import kotlin.jvm.internal.ALambdaS925S0100000_41;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.greenrobot.eventbus.EventBus;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class LiveSharePackage extends LinkDefaultSharePackage implements C14NO {
    public static C14NT g;
    public static boolean h;
    public static boolean i;
    public static ShareParams l;
    public final ShareParams a;
    public boolean b;
    public boolean c;
    public String d;
    public final int e;
    public static final Companion f = new Companion();
    public static String j = "";
    public static final HashMap<String, List<String>> k = new HashMap<>();

    /* renamed from: m, reason: collision with root package name */
    public static int f11958m = -1;

    @Override // X.C14NO
    public final ShareParams LIZIZ() {
        return this.a;
    }

    @Override // X.C14NO
    public final int LIZJ() {
        return this.e;
    }

    public static final class Companion {
        @JvmStatic
        public static LiveSharePackage LJII(ShareParams params, Context context) {
            List<String> urls;
            String strLJIILL;
            FeedLiveShareParams feedLiveShareParams;
            int i;
            char c;
            String ownerName;
            boolean z;
            String str;
            String string;
            String strOptString;
            String string2;
            JSONObject jsonObject;
            String strOptString2;
            String string3;
            JSONObject jsonObject2;
            JSONObject json;
            String string4;
            String string5;
            Room room;
            Room room2;
            Room room3;
            IImageModel iImageModel;
            List<String> urls2;
            ArrayList<String> arrayList;
            IImageModel iImageModel2;
            Room room4;
            List<String> urls3;
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(context, "context");
            boolean z2 = params.getShareScene() == ShareScene.PRE_LIVE;
            String str2 = (params.getRoomId() != 0 || z2) ? "live" : "web";
            if ((params.getEpisodeId() > 0 && !params.isMergeVS()) || params.getShareScene() == ShareScene.REPLAY) {
                str2 = "live_episode";
            }
            if (params.getInviteId() > 0 && params.isNewLiveChannel()) {
                str2 = "live";
            } else if (params.getInviteId() > 0) {
                str2 = "invite_live_chat";
            }
            SharePackage.Builder builder = new SharePackage.Builder();
            builder.itemType(str2);
            String url = params.getUrl();
            if (url == null) {
                url = "";
            }
            builder.getClass();
            builder.LJ = url;
            String title = params.getTitle();
            if (!(!TextUtils.isEmpty(title))) {
                title = null;
            }
            String str3 = " ";
            if (title == null) {
                title = " ";
            }
            builder.LIZJ = title;
            String description = params.getDescription();
            if ((!TextUtils.isEmpty(description)) && description != null) {
                str3 = description;
            }
            builder.LIZLLL = str3;
            builder.LIZIZ = String.valueOf(params.getRoomId());
            boolean zLJ = LJ(params);
            if (zLJ) {
                builder.LJIIJJI = true;
            }
            IImageModel avatarMedium = params.getAvatarMedium();
            String str4 = (avatarMedium == null || (urls3 = avatarMedium.getUrls()) == null) ? null : (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls3);
            if (C20675515oc.LIZ(params) || params.isMultiCamera()) {
                IImageModel cover = params.getCover();
                str4 = (cover == null || (urls = cover.getUrls()) == null) ? null : (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls);
            }
            FrescoHelper.LJIJJ(str4, null);
            LiveSharePackage liveSharePackage = new LiveSharePackage(params, builder);
            Bundle extras = liveSharePackage.getExtras();
            extras.putSerializable("thumb_for_share", LIZIZ((ImageModel) ModelUtilsKt.LIZ(ImageModel.class, params.getAvatarThumb())));
            if (params.getExtras() != null) {
                extras.putBoolean("enter_from_dou_plus", params.getExtras().getBoolean("enter_from_dou_plus", false));
                extras.putSerializable("live_douplus_log_extra", params.getExtras().getSerializable("live_douplus_log_extra"));
                extras.putSerializable("inroom_share_params", params.getExtras().getSerializable("inroom_share_params"));
                extras.putBoolean("key_no_read_external_storage", params.getExtras().getBoolean("key_no_read_external_storage", false));
                extras.putParcelable("quickShotUri", params.getExtras().getParcelable("quickShotUri"));
            }
            String enterFrom = params.getEnterFrom();
            if (enterFrom != null) {
                extras.putString("enter_from", enterFrom);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            IRoom room5 = params.getRoom();
            if (Intrinsics.areEqual((!(room5 instanceof Room) || (room4 = (Room) room5) == null) ? null : room4.isLifeCart(), ProfileManager.VERSION)) {
                linkedHashMap.put("is_life_item", ProfileManager.VERSION);
            }
            IRoom room6 = params.getRoom();
            if (Intrinsics.areEqual(room6 != null ? room6.isEcomCart() : null, ProfileManager.VERSION)) {
                linkedHashMap.put("is_ecom_item", ProfileManager.VERSION);
            }
            FragmentBundleDataDelegateKt.put(extras, "mob_param_send_message_response", linkedHashMap);
            extras.putSerializable("video_cover", params.getCover() == null ? LIZIZ((ImageModel) ModelUtilsKt.LIZ(ImageModel.class, params.getAvatarLarge())) : LIZIZ((ImageModel) ModelUtilsKt.LIZ(ImageModel.class, params.getCover())));
            extras.putString("postscript_type", "share_live");
            String shareEnterMethod = params.getShareEnterMethod();
            if (shareEnterMethod == null && (shareEnterMethod = params.getEnterMethod()) == null) {
                shareEnterMethod = "long_press";
            }
            extras.putString("enter_method", shareEnterMethod);
            String enterFrom2 = params.getEnterFrom();
            if (enterFrom2 == null) {
                enterFrom2 = "live_room";
            }
            extras.putString("enter_from", enterFrom2);
            extras.putString("content_type", "live");
            extras.putString("author_name", params.getOwnerName());
            extras.putString("author_id", params.getDisplayId());
            extras.putString("app_name", context.getString(R.string.app_name));
            String imageUrl = params.getImageUrl();
            if (imageUrl == null || StringsKt__StringsKt.isBlank(imageUrl)) {
                strLJIILL = FrescoHelper.LJIILL(LIZIZ((ImageModel) ModelUtilsKt.LIZ(ImageModel.class, params.getAvatarMedium())));
            } else {
                strLJIILL = params.getImageUrl();
            }
            extras.putString("thumb_url", strLJIILL);
            extras.putString("uid_for_share", String.valueOf(params.getOwnerId()));
            extras.putString("sec_user_id", params.getOwnerSecUid());
            extras.putLong("group_id", params.getRoomId());
            extras.putLong("item_id", params.getRoomId());
            extras.putBoolean("is_vs_merge", params.isMergeVS());
            extras.putString("share_text", liveSharePackage.getDescription());
            extras.putString("live_id", String.valueOf(params.getOwnerId()));
            extras.putString("room_title", params.getTitle());
            extras.putString("request_id", params.getRequestId());
            extras.putString("user_type", params.isAnchor() ? "host" : "aud");
            extras.putString("previous_page", "live");
            extras.putString("room_member_count", params.getRoomMemberCountStr());
            extras.putLong("room_id", params.getRoomId());
            extras.putString("anchor_sec_uid", params.getOwnerSecUid());
            if (LJ(params)) {
                feedLiveShareParams = new FeedLiveShareParams();
                feedLiveShareParams.setRoomType(6);
                feedLiveShareParams.setWatchType("co_play");
                feedLiveShareParams.setRoomId(String.valueOf(params.getRoomId()));
                String ownerId = params.getOwnerId();
                if (ownerId == null) {
                    ownerId = null;
                }
                feedLiveShareParams.setAnchorId(ownerId);
            } else {
                feedLiveShareParams = new FeedLiveShareParams();
            }
            extras.putSerializable("feed_live_share_params", feedLiveShareParams);
            Bundle extras2 = params.getExtras();
            extras.putBoolean("is_use_dark_mode_force", extras2 != null ? extras2.getBoolean("is_use_dark_mode_force", false) : false);
            Bundle extras3 = params.getExtras();
            if (extras3 != null && extras3.containsKey("aweType")) {
                extras.putInt("aweType", params.getExtras().getInt("aweType"));
                i = params.getExtras().getInt("aweType");
            } else {
                i = 0;
            }
            Bundle extras4 = params.getExtras();
            if (extras4 != null && extras4.containsKey("room_type")) {
                extras.putInt("room_type", params.getExtras().getInt("room_type"));
            }
            if (params.isFastShareInPK()) {
                extras.putString("key_share_panel_cover_replace", "live_pk");
                extras.putString("key_share_panel_top_title", params.getPkTopTitle());
                extras.putString("key_share_panel_default_input_text", params.getPkDefaultInputText());
                extras.putString("key_share_panel_pk_cover_top", params.getCoverTop());
                extras.putString("key_share_panel_pk_cover_bottom", params.getCoverBottom());
                extras.putString("key_share_panel_pk_cover_mask", params.getCoverMask());
                extras.putString("key_share_pk_cover_mask_msg", params.getCoverMaskForMsg());
                extras.putLong("key_share_pk_pkid", params.getPkId());
                extras.putLong("key_share_pk_channel_id", params.getChannelId());
                extras.putLong("key_share_pk_to_room_id", params.getToRoomId());
            }
            if (params.getShareSubScene() == ShareSubScene.LiveAnnouncement) {
                extras.putString("announcement", params.getExtraParams().get("announcement"));
                extras.putInt("bitmap_compress_format", DataTransferHelperKt.toIntSafely(params.getExtraParams().get("bitmap_compress_format")));
                String str5 = params.getExtraParams().get("im_info");
                if (str5 != null && (!StringsKt__StringsKt.isBlank(str5))) {
                    extras.putString("im_extra", str5);
                }
            }
            extras.putString("panel_name", "share_3row_panel");
            extras.putString("schema_type", String.valueOf(LIZLLL(params)));
            extras.putString("episode_stage", Integer.valueOf(params.getEpisodeStage()).toString());
            extras.putString("current_period", params.getCurrentPeriod());
            extras.putInt("episode_stage_type", params.getEpisodeStage());
            extras.putBoolean("is_landscape_opt_enable", params.isEnableLandscapeOpt());
            extras.putInt("episode_record_type", params.getEpisodeRecordType());
            extras.putString("vs_scene_source", params.getVsSceneSource());
            extras.putInt("episode_type", params.getEpisodeType());
            extras.putInt("episode_sub_type", params.getEpisodeSubType());
            String currentPeriod = params.getCurrentPeriod();
            if (currentPeriod == null) {
                currentPeriod = "";
            }
            extras.putString("room_episode", currentPeriod);
            extras.putLong("id", params.getEpisodeId());
            extras.putBoolean("enable_landscape_player_opt", params.isEnableLandscapePlayerOpt());
            extras.putInt("vs_episode_update_status", params.getEpisodeUpdateStatus());
            String episodePreviewText = params.getEpisodePreviewText();
            if (episodePreviewText == null) {
                episodePreviewText = "";
            }
            extras.putString("vs_episode_preview_text", episodePreviewText);
            extras.putString("vs_room_log_params", GsonUtil.toJson(params.getVsRoomLog()));
            extras.putInt("live_paid_type", params.getPaidType());
            extras.putInt("live_view_right", params.getPaidStatus());
            extras.putBoolean("key_is_subscribe_room", params.isSubScribeRoom());
            extras.putString("key_subscribe_room_view_right", params.getSubScribePaidStatus());
            extras.putBoolean("need_clip_window", !((Boolean) ShareClipWindowDowngradeSettings.LIZ.getValue()).booleanValue() && (params.getShareSubScene() == ShareSubScene.LiveQuickRecord || params.getShareSubScene() == ShareSubScene.LiveQuickShot || params.getShareSubScene() == ShareSubScene.LiveMatchMoment));
            extras.putBoolean("enable_match_room_dialog_anim", params.isEnableMatchRoomDialogAnim());
            extras.putBoolean("has_back_button", params.getShareSubScene() == ShareSubScene.LiveQuickRecord || params.getShareSubScene() == ShareSubScene.LiveQuickShot || params.getShareSubScene() == ShareSubScene.LiveMatchMoment);
            C1617670s5a commandShareParams = params.getCommandShareParams();
            List<String> urls4 = (commandShareParams == null || (iImageModel2 = commandShareParams.LIZJ) == null) ? null : iImageModel2.getUrls();
            if ((urls4 instanceof ArrayList) && (arrayList = (ArrayList) urls4) != null) {
                extras.putStringArrayList("command_dialog_bg", arrayList);
            }
            C1617670s5a commandShareParams2 = params.getCommandShareParams();
            extras.putBoolean("poster_share_has_dimming", (commandShareParams2 == null || (iImageModel = commandShareParams2.LIZIZ) == null || (urls2 = iImageModel.getUrls()) == null || !(urls2.isEmpty() ^ true)) ? false : true);
            if (params.getInviteId() > 0) {
                extras.putString("im_channel_invite_id", String.valueOf(params.getInviteId()));
            }
            Map<String, String> vsRoomLog = params.getVsRoomLog();
            if (vsRoomLog != null) {
                for (Map.Entry<String, String> entry : vsRoomLog.entrySet()) {
                    extras.putString(entry.getKey(), entry.getValue());
                }
            }
            if (Intrinsics.areEqual(str2, "live_episode")) {
                extras.putBoolean("hideToast", true);
            }
            if (Intrinsics.areEqual(str2, "invite_live_chat") || (Intrinsics.areEqual(str2, "live") && i == 2104)) {
                extras.putString("key_live_channel_share_title", context.getString(R.string.__res_0x7f118108));
                if (params.getOwnerName().length() > 3) {
                    StringBuilder sb = StringBuilderCache.get();
                    String ownerName2 = params.getOwnerName();
                    Intrinsics.checkNotNullExpressionValue(ownerName2, "getOwnerName(...)");
                    c = 0;
                    String strSubstring = ownerName2.substring(0, 3);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    sb.append(strSubstring);
                    sb.append("...");
                    ownerName = StringBuilderCache.release(sb);
                } else {
                    c = 0;
                    ownerName = params.getOwnerName();
                }
                Object[] objArr = new Object[1];
                objArr[c] = ownerName;
                extras.putString("key_live_channel_share_sub_title", context.getString(R.string.__res_0x7f118107, objArr));
                String string6 = Uri.parse("sslocal://webcast_room").buildUpon().appendQueryParameter("room_id", String.valueOf(params.getRoomId())).appendQueryParameter("user_id", params.getUserIdStr()).appendQueryParameter("im_channel_invite_id", String.valueOf(params.getInviteId())).toString();
                Intrinsics.checkNotNullExpressionValue(string6, "toString(...)");
                extras.putString("key_live_channel_share_schema", string6);
            }
            extras.putBoolean("half_im_chat_fragment_enable", params.getImHalfChatFragmentEnable());
            if (zLJ) {
                ArrayList arrayList2 = new ArrayList();
                List<C1484910odS> avatarList = params.getAvatarList();
                if (avatarList != null) {
                    for (C1484910odS c1484910odS : avatarList) {
                        UrlModel urlModel = new UrlModel();
                        urlModel.setUri(c1484910odS.LIZ());
                        urlModel.setUrlList(c1484910odS.LIZIZ());
                        arrayList2.add(urlModel);
                    }
                }
                extras.putString("room_title", context.getText(R.string.__res_0x7f1180c6).toString());
                extras.putSerializable("avatar_list", arrayList2);
                IRoom room7 = params.getRoom();
                long acquaintanceStatus = -1;
                extras.putLong("feed_live_share_privacy", (room7 == null || (room3 = (Room) ModelUtilsKt.LIZ(Room.class, room7)) == null) ? -1L : room3.getAcquaintanceStatus());
                Bundle extras5 = params.getExtras();
                if (extras5 == null || (string4 = extras5.getString("enter_from")) == null) {
                    string4 = "";
                }
                extras.putString("enter_from", string4);
                UserIdCompat.Companion companion = UserIdCompat.Companion;
                IRoom room8 = params.getRoom();
                extras.putLong("anchor_id", companion.toAwemeUserId((room8 == null || (room2 = (Room) ModelUtilsKt.LIZ(Room.class, room8)) == null) ? null : room2.getOwnerUserIdString()));
                IRoom room9 = params.getRoom();
                extras.putLong("room_id", room9 != null ? room9.getId() : -1L);
                IRoom room10 = params.getRoom();
                if (room10 != null && (room = (Room) ModelUtilsKt.LIZ(Room.class, room10)) != null) {
                    acquaintanceStatus = room.getAcquaintanceStatus();
                }
                extras.putLong("privacy_status", acquaintanceStatus);
                Bundle extras6 = params.getExtras();
                if (extras6 == null || (string5 = extras6.getString("event_page")) == null) {
                    string5 = "";
                }
                extras.putString("event_page", string5);
            }
            if (params.isNeedVisibilityLimit()) {
                extras.putString("IS_FRIEND_PRIVATE", params.isFriendPrivate() ? "true" : "false");
                HashMap<String, String> whiteUidMap = params.getWhiteUidMap();
                if (whiteUidMap != null) {
                    extras.putSerializable("im_share_white_list", whiteUidMap);
                }
                ArrayList<String> blackUidList = params.getBlackUidList();
                if (blackUidList != null) {
                    extras.putStringArrayList("im_share_black_list", blackUidList);
                }
            }
            Bundle extras7 = params.getExtras();
            if (extras7 != null) {
                Boolean boolValueOf = Boolean.valueOf(extras7.getBoolean("has_commerce_goods"));
                if (boolValueOf.booleanValue()) {
                    boolValueOf.booleanValue();
                    Bundle extras8 = liveSharePackage.getExtras();
                    extras8.putSerializable(IImFetchBulletDataCallback.class.getCanonicalName(), ShoppingImFetchBulletDataCallback.class);
                    extras8.remove("im_extra");
                    extras8.putBoolean("data_ready", false);
                    if (SettingsManager.getInstance().getIntValue("ec_share_enable_im_msg_preload", 1) == 1) {
                        InterfaceC1028550clO shareBeforeShareService = C1027220cjF.LIZIZ().getShareBeforeShareService();
                        Bundle bundle = new Bundle();
                        bundle.putString(Scene.SCENE_SERVICE, "live");
                        bundle.putInt("request_page", 6);
                        ShareParams shareParams = liveSharePackage.a;
                        bundle.putString("item_id", shareParams != null ? Long.valueOf(shareParams.getRoomId()).toString() : null);
                        BcmRawChain bcmChainByFinder = BtmSDK.INSTANCE.getBcmChainByFinder((PageFinder) null, 20, false);
                        bundle.putString("bcm_chain", (bcmChainByFinder == null || (json = bcmChainByFinder.toJSON()) == null) ? null : GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json));
                        bundle.putInt("item_type", 3);
                        JSONObject jSONObject = new JSONObject();
                        try {
                            Bundle extras9 = liveSharePackage.getExtras();
                            if (extras9 == null || (string3 = extras9.getString("ecom_share_track_params")) == null || !StringUtilKt.isNotNullOrEmpty(string3) || (jsonObject2 = JsonUtilKt.toJsonObject(string3)) == null || (strOptString = jsonObject2.optString("share_previous_page")) == null) {
                                strOptString = "";
                            }
                            jSONObject.put("enter_from", strOptString);
                            ShareParams shareParams2 = liveSharePackage.a;
                            jSONObject.put("from_request_id", shareParams2 != null ? shareParams2.getRequestId() : null);
                            Bundle extras10 = liveSharePackage.getExtras();
                            if (extras10 == null || (string2 = extras10.getString("ecom_share_track_params")) == null || !StringUtilKt.isNotNullOrEmpty(string2) || (jsonObject = JsonUtilKt.toJsonObject(string2)) == null || (strOptString2 = jsonObject.optString("share_action_type")) == null) {
                                strOptString2 = "";
                            }
                            jSONObject.put("share_action_type", strOptString2);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.re.dou.l.sha.liv98", "paliv", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        bundle.putString(MiPushMessage.KEY_EXTRA, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                        shareBeforeShareService.LIZ("live", bundle, liveSharePackage, new ALambdaS925S0100000_41(params, 102));
                    }
                }
            }
            Bundle extras11 = params.getExtras();
            if (extras11 != null && (string = extras11.getString("ecom_share_track_params")) != null) {
                extras.putString("ecom_share_track_params", string);
            }
            HashMap<String, String> extraParams = params.getExtraParams();
            extras.putString("camera_id", extraParams != null ? extraParams.get("camera_id") : null);
            HashMap<String, String> extraParams2 = params.getExtraParams();
            extras.putString("match_id", extraParams2 != null ? extraParams2.get("match_id") : null);
            Map<String, String> liveCommonShareParams = params.getLiveCommonShareParams();
            if (liveCommonShareParams != null) {
                z = true;
                if (!liveCommonShareParams.isEmpty()) {
                    LIZ(extras, liveCommonShareParams);
                    extras.putString("live_common_share_params", FormatExtensionKtKt.toJSONString(liveCommonShareParams));
                    HashMap<String, String> extraParams3 = params.getExtraParams();
                    if (extraParams3 != null) {
                        extraParams3.put("live_common_share_params", FormatExtensionKtKt.toJSONString(liveCommonShareParams));
                    }
                }
            } else {
                z = true;
            }
            extras.putBoolean("is_multi_camera", params.isMultiCamera());
            Boolean boolValueOf2 = Boolean.valueOf(params.isMultiCamera());
            if (boolValueOf2.booleanValue()) {
                boolValueOf2.booleanValue();
                extras.putString("share_scene", "live_multi_camera_share");
            }
            extras.putBoolean("is_sub_camera", params.isSubCamera());
            extras.putInt("camera_type", params.getCameraType());
            IBaseStreamUrl cameraStreamUrl = params.getCameraStreamUrl();
            extras.putString("live.intent.extra.PULL_ORIGIN_STREAM_URL", cameraStreamUrl != null ? FormatExtensionKtKt.toJSONString(cameraStreamUrl) : null);
            extras.putString("from_request_id", params.getRequestId());
            String string7 = extras.getString("life_reflux_info");
            String lifeExtraInfo = params.getLifeExtraInfo();
            if (!(string7 == null || string7.length() == 0)) {
                if (lifeExtraInfo != null && lifeExtraInfo.length() != 0) {
                    try {
                        JSONObject jSONObject2 = new JSONObject(lifeExtraInfo);
                        JSONObject jSONObject3 = new JSONObject(string7);
                        jSONObject2.put("live_play_id", jSONObject3.get("play_id"));
                        jSONObject2.put("live_play_share_id", jSONObject3.get("play_share_id"));
                        jSONObject2.put("live_share_coupon_id", jSONObject3.get("share_coupon_id"));
                        String strOptString3 = jSONObject2.optString("life_share_ext");
                        Intrinsics.checkNotNull(strOptString3);
                        if (strOptString3.length() > 0) {
                            jSONObject2.put("live_life_share_id", new JSONObject(strOptString3).optString("life_share_id"));
                        }
                        extras.putString("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
                    } catch (JSONException e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.re.dou.l.sha.liv98", "prlivexisha10p", "org/json/JSONException", ProfileManager.VERSION);
                        extras.putString("life_extra_info", lifeExtraInfo);
                    }
                }
            } else {
                extras.putString("life_extra_info", lifeExtraInfo);
            }
            C0LDV sharePublishParam = params.getSharePublishParam();
            if (sharePublishParam != null) {
                Map map = (Map) GsonProtectorUtils.fromJson(GsonUtil.getGson(), sharePublishParam.LIZJ, new TypeToken<Map<String, ? extends String>>() { // from class: X.01oJ
                }.getType());
                extras.putBoolean("key_enable_share_panel_push_guide", sharePublishParam.LIZIZ);
                if (map == null || (str = (String) map.get("push_guide_share_scene")) == null) {
                    str = "";
                }
                extras.putString("push_guide_share_scene", str);
            }
            LJIIJJI(extras, params.getLiveCommonShareParams());
            liveSharePackage.d = str4 != null ? str4 : "";
            if (params.getRoomId() != 0 || z2) {
                z = false;
            }
            liveSharePackage.b = z;
            liveSharePackage.c = C20675515oc.LIZ(params);
            return liveSharePackage;
        }

        public final void LJIIL() {
            EventBus.getDefault().unregister(this);
            LiveSharePackage.g = null;
        }

        public static UrlModel LIZIZ(ImageModel imageModel) {
            if (imageModel == null) {
                return null;
            }
            UrlModel urlModel = new UrlModel();
            urlModel.setUri(imageModel.getUri());
            urlModel.setUrlList(imageModel.getUrls());
            urlModel.setUrlKey(imageModel.getUri());
            urlModel.setWidth(Integer.valueOf(imageModel.width));
            urlModel.setHeight(Integer.valueOf(imageModel.height));
            return urlModel;
        }

        @JvmStatic
        public static boolean LJ(ShareParams shareParams) {
            IRoom room;
            Room room2;
            Intrinsics.checkNotNullParameter(shareParams, "shareParams");
            if (shareParams.getShareScene() != ShareScene.LIVE || (room = shareParams.getRoom()) == null || (room2 = (Room) ModelUtilsKt.LIZ(Room.class, room)) == null || room2.getLiveRoomMode() != LiveRoomMode.Acquaintance.getValue()) {
                return false;
            }
            return true;
        }

        public static int LIZLLL(ShareParams live) {
            IRoom room;
            Room room2;
            Intrinsics.checkNotNullParameter(live, "live");
            if (live.getShareScene() == ShareScene.REPLAY) {
                return 49;
            }
            if (C20675515oc.LIZ(live)) {
                return 35;
            }
            if (live.getShareScene() == ShareScene.PRE_LIVE) {
                return 31;
            }
            if (live.getShareScene() == ShareScene.LIVE && (room = live.getRoom()) != null && (room2 = (Room) ModelUtilsKt.LIZ(Room.class, room)) != null && room2.getLiveRoomMode() == LiveRoomMode.Acquaintance.getValue()) {
                return 36;
            }
            if (live.getShareScene() == ShareScene.H5) {
                return 11;
            }
            return 5;
        }

        public static boolean LJFF(String channelKey) {
            Intrinsics.checkNotNullParameter(channelKey, "channelKey");
            if (!Intrinsics.areEqual(channelKey, ChannelKey.weixin.getValue()) && !Intrinsics.areEqual(channelKey, ChannelKey.weixin_moments.getValue()) && !Intrinsics.areEqual(channelKey, ChannelKey.qzone.getValue()) && !Intrinsics.areEqual(channelKey, ChannelKey.qq.getValue()) && !Intrinsics.areEqual(channelKey, "qr_code") && !Intrinsics.areEqual(channelKey, ChannelKey.weibo.getValue())) {
                return false;
            }
            return true;
        }

        @Subscribe(threadMode = ThreadMode.MAIN)
        public final void onCommandPanelDismiss(C20658115lo event) {
            InterfaceC1093570eSG shareDialogListener;
            InterfaceC1440310nTW interfaceC1440310nTW;
            String str;
            Intrinsics.checkNotNullParameter(event, "event");
            if (!event.LIZ) {
                HashMap<String, List<String>> map = LiveSharePackage.k;
                List<String> list = map.get("code");
                if (list == null || (str = list.get(0)) == null || Integer.parseInt(str) != 1) {
                    map.put("code", CollectionsKt__CollectionsJVMKt.listOf("0"));
                }
                C14NT c14nt = LiveSharePackage.g;
                if ((c14nt instanceof InterfaceC1440310nTW) && (interfaceC1440310nTW = (InterfaceC1440310nTW) c14nt) != null) {
                    interfaceC1440310nTW.LIZIZ(LiveSharePackage.j, MiPushCommandMessage.KEY_COMMAND, map);
                }
                ShareParams shareParams = LiveSharePackage.l;
                if (shareParams != null && (shareDialogListener = shareParams.getShareDialogListener()) != null) {
                    shareDialogListener.k();
                }
                LiveSharePackage.l = null;
                LJIIL();
            }
        }

        @Subscribe(threadMode = ThreadMode.MAIN)
        public final void onMessage(ShareCompleteEvent shareEvent) {
            InterfaceC1440310nTW interfaceC1440310nTW;
            Intrinsics.checkNotNullParameter(shareEvent, "shareEvent");
            if (LiveSharePackage.g instanceof InterfaceC1440310nTW) {
                ArrayList arrayList = new ArrayList();
                HashMap map = new HashMap();
                ArrayList arrayList2 = new ArrayList();
                for (IMContact iMContact : shareEvent.contactList) {
                    if (iMContact instanceof IMUser) {
                        String uid = ((IMUser) iMContact).getUid();
                        if (uid == null) {
                            uid = "";
                        }
                        arrayList.add(uid);
                    } else if (iMContact instanceof IMConversation) {
                        arrayList2.add(((IMConversation) iMContact).getConversationId());
                    }
                }
                map.put("to_user_ids", arrayList);
                map.put("conversation_ids", arrayList2);
                C14NT c14nt = LiveSharePackage.g;
                if ((c14nt instanceof InterfaceC1440310nTW) && (interfaceC1440310nTW = (InterfaceC1440310nTW) c14nt) != null) {
                    interfaceC1440310nTW.LIZIZ("chat_merge", "link", map);
                }
                if (LiveSharePackage.h) {
                    LJIIL();
                    LiveSharePackage.h = false;
                }
            }
        }

        @Subscribe(threadMode = ThreadMode.MAIN)
        public final void onQrCodePanelEvent(C0CVS qrCodePanelEvent) {
            InterfaceC1093570eSG shareDialogListener;
            InterfaceC1440310nTW interfaceC1440310nTW;
            Intrinsics.checkNotNullParameter(qrCodePanelEvent, "qrCodePanelEvent");
            String str = qrCodePanelEvent.LIZ;
            HashMap map = new HashMap();
            if (StringUtilsKt.isNonNullOrEmpty(str)) {
                if (str == null) {
                    str = "cancel";
                }
                map.put("qrcode_alert_platform", CollectionsKt__CollectionsJVMKt.listOf(str));
            } else {
                map.put("code", CollectionsKt__CollectionsJVMKt.listOf("0"));
            }
            C14NT c14nt = LiveSharePackage.g;
            if (c14nt instanceof InterfaceC1440310nTW) {
                if ((c14nt instanceof InterfaceC1440310nTW) && (interfaceC1440310nTW = (InterfaceC1440310nTW) c14nt) != null) {
                    interfaceC1440310nTW.LIZIZ(LiveSharePackage.j, "qr_code", map);
                }
            } else if (c14nt != null) {
                c14nt.onSuccess(LiveSharePackage.j, "qr_code");
            }
            ShareParams shareParams = LiveSharePackage.l;
            if (shareParams != null && (shareDialogListener = shareParams.getShareDialogListener()) != null) {
                shareDialogListener.k();
            }
            LiveSharePackage.l = null;
            LJIIL();
        }

        public static boolean LJI(Activity activity, ShareParams shareParams) {
            if ((PadCommonServiceImpl.LIZJ().isPad() && shareParams.getShareScene() == ShareScene.REPLAY) || activity == null) {
                return false;
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity) != 0 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity) != 6 && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity) != 8) {
                return false;
            }
            return true;
        }

        public static void LJIIJ(Context context, SharePackage sharePackage) {
            ILiveService liveService;
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            if (sharePackage.getExtras().getBoolean("key_enable_share_panel_push_guide") && (liveService = TTLiveService.getLiveService()) != null) {
                liveService.showDefaultNotificationSettingDialog(context, PermissionScene.SCENE_AFTER_LIVE_RESERVATION.getScene());
            }
        }

        public static void LJIIJJI(Bundle bundle, Map map) {
            String str;
            try {
                String string = bundle.getString("im_extra");
                if (string == null) {
                    return;
                }
                JSONObject jSONObject = new JSONObject(string);
                if (jSONObject.optInt("msgType") != 110) {
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("msgContent");
                if (jSONObjectOptJSONObject == null) {
                    jSONObjectOptJSONObject = new JSONObject();
                }
                JSONObject jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("live_info");
                if (jSONObjectOptJSONObject2 == null) {
                    jSONObjectOptJSONObject2 = new JSONObject();
                }
                if (map != null && (str = (String) map.get("group_id_list")) != null) {
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
                    if (!listSplit$default.isEmpty()) {
                        jSONObjectOptJSONObject2.put("group_id_list", new JSONArray((Collection) listSplit$default));
                        jSONObjectOptJSONObject.put("live_info", jSONObjectOptJSONObject2);
                        jSONObject.put("msgContent", jSONObjectOptJSONObject);
                        bundle.putString("im_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.re.dou.l.sha.liv98", "trapgrlivshp", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }

        public static void LIZ(Bundle bundle, Map map) {
            String strLIZ;
            Integer numLIZIZ;
            if (map.containsKey("locallife_live_params")) {
                try {
                    C967190bAQ c967190bAQ = (C967190bAQ) GsonUtil.getGson().fromJson((String) map.get("locallife_live_params"), C967190bAQ.class);
                    String strLIZ2 = null;
                    if (c967190bAQ != null) {
                        if (c967190bAQ.LIZ() != null) {
                            C967180bAP c967180bAPLIZ = c967190bAQ.LIZ();
                            if (c967180bAPLIZ != null) {
                                strLIZ = c967180bAPLIZ.LIZ();
                            } else {
                                strLIZ = null;
                            }
                            if (StringUtilKt.isNotNullOrEmpty(strLIZ)) {
                                Pair[] pairArr = new Pair[2];
                                C967180bAP c967180bAPLIZ2 = c967190bAQ.LIZ();
                                if (c967180bAPLIZ2 != null) {
                                    numLIZIZ = c967180bAPLIZ2.LIZIZ();
                                } else {
                                    numLIZIZ = null;
                                }
                                pairArr[0] = TuplesKt.to("msgType", numLIZIZ);
                                C967180bAP c967180bAPLIZ3 = c967190bAQ.LIZ();
                                if (c967180bAPLIZ3 != null) {
                                    strLIZ2 = c967180bAPLIZ3.LIZ();
                                }
                                pairArr[1] = TuplesKt.to("msgContent", C1027510cji.LIZLLL(strLIZ2));
                                bundle.putString("im_extra", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(MapsKt__MapsKt.mapOf(pairArr))));
                            }
                        } else if (c967190bAQ != null) {
                        }
                        C1484250ocO c1484250ocOLIZIZ = c967190bAQ.LIZIZ();
                        if (c1484250ocOLIZIZ != null) {
                            bundle.putString("share_info", GsonUtil.toJson(c1484250ocOLIZIZ));
                            bundle.putString("life_reflux_info", GsonUtil.toJson(c1484250ocOLIZIZ.LIZIZ()));
                        }
                    }
                    map.remove("locallife_live_params");
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.re.dou.l.sha.liv98", "aplivlifshp", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }

        @JvmStatic
        public static void LJIIIIZZ(final Activity activity, final ShareParams live, final C14NT callback) {
            C14NT c20298014Nr;
            LiveSharePackage liveSharePackage;
            SharePanelModel sharePanelModelLJIIZILJ;
            int iLIZIZ;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(live, "live");
            Intrinsics.checkNotNullParameter(callback, "callback");
            LiveSharePackage.k.clear();
            LiveSharePackage.j = "";
            LiveSharePackage.g = callback;
            int i = 0;
            LiveSharePackage.i = false;
            LiveSharePackage.l = live;
            LiveSharePackage liveSharePackageLJII = LJII(live, activity);
            int i2 = 1;
            liveSharePackageLJII.getExtras().putBoolean("key_share_im_relation_select_activity_need_callback", true);
            liveSharePackageLJII.getExtras().putBoolean(ExtraKey.isLandscapeFirst.getValue(), LJI(activity, live));
            C20675215oZ c20675215oZ = new C20675215oZ(live, activity, liveSharePackageLJII);
            c20675215oZ.LIZIZ = liveSharePackageLJII;
            HashMap<String, Object> map = c20675215oZ.LJ;
            if (callback instanceof InterfaceC1440310nTW) {
                c20298014Nr = new C20298014Nr(callback);
            } else {
                c20298014Nr = callback;
            }
            map.put("listener", c20298014Nr);
            C1087030eHi c1087030eHi = new C1087030eHi();
            UniversalConfigKt.injectUniversal(c1087030eHi, activity);
            Iterator<InterfaceC20675415ob> it = C20675015oX.LIZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                InterfaceC20675415ob next = it.next();
                if (next.LIZIZ(c20675215oZ, activity)) {
                    next.LIZ(c1087030eHi, c20675215oZ, activity, callback);
                    break;
                }
            }
            c1087030eHi.LJIIIZ = liveSharePackageLJII;
            c1087030eHi.LJIIZILJ = LIZLLL(live);
            c1087030eHi.LJIIJJI = new InterfaceC1084240eDD() { // from class: X.15oh
                @Override // X.InterfaceC1084240eDD
                public final void LIZ(Context context, SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    Intrinsics.checkNotNullParameter(context, "context");
                    C1091790ePO.LIZ(sharePackage, context);
                    C1297810jlg.LIZIZ((Activity) context);
                    if (!sharePackage.getExtras().getBoolean("key_disable_share_panel_push_guide_on_close")) {
                        LiveSharePackage.Companion.LJIIJ(activity, sharePackage);
                    }
                }

                @Override // X.InterfaceC1084240eDD
                public final void LIZIZ(Context context, SharePackage sharePackage) {
                    InterfaceC1093570eSG shareDialogListener;
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    Intrinsics.checkNotNullParameter(context, "context");
                    C1091790ePO.LIZJ(sharePackage, context);
                    if (sharePackage.getExtras().getBoolean("dismiss_activity", true)) {
                        C1297810jlg.LIZIZ((Activity) context);
                    }
                    LiveSharePackage.Companion companion = LiveSharePackage.f;
                    if ((LiveSharePackage.j.length() == 0 || !LiveSharePackage.Companion.LJFF(LiveSharePackage.j)) && (shareDialogListener = live.getShareDialogListener()) != null) {
                        shareDialogListener.k();
                    }
                    if (!LiveSharePackage.i) {
                        companion.LJIIL();
                    }
                }

                @Override // X.InterfaceC1084240eDD
                public final void LIZLLL(Long l, C1069070dok c1069070dok, SharePackage sharePackage, Context context) {
                    C1091790ePO.LIZIZ(this, sharePackage, context);
                }

                /* JADX WARN: Removed duplicated region for block: B:74:0x0180  */
                /* JADX WARN: Removed duplicated region for block: B:76:0x0184  */
                @Override // X.InterfaceC1084240eDD
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onChannelShare(java.lang.String r21, boolean r22, com.ss.android.ugc.aweme.sharer.ui.SharePackage r23, android.content.Context r24) {
                    /*
                        Method dump skipped, instructions count: 526
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C20676015oh.onChannelShare(java.lang.String, boolean, com.ss.android.ugc.aweme.sharer.ui.SharePackage, android.content.Context):void");
                }
            };
            c1087030eHi.LJIIL = new InterfaceC1087550eIY() { // from class: X.15oi
                @Override // X.InterfaceC1087550eIY
                public final void LIZJ(boolean z) {
                }

                @Override // X.InterfaceC1087550eIY
                public final boolean onPreShare(SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    return true;
                }

                @Override // X.InterfaceC1087550eIY
                public final void LIZ(SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    if (!(LiveSharePackage.g instanceof InterfaceC1440310nTW)) {
                        callback.onSuccess("chat_merge", "link");
                    }
                    LiveSharePackage.h = true;
                }

                @Override // X.InterfaceC1087550eIY
                public final void onShareCancel(SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    callback.LIZ(new Exception("im share cancel"));
                }

                @Override // X.InterfaceC1087550eIY
                public final void onShareFailed(SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    callback.LIZ(new Exception("im share fail"));
                }

                @Override // X.InterfaceC1087550eIY
                public final void LIZIZ(SharePackage sharePackage, List<? extends Object> list) {
                    C1087630eIg.LIZJ(this, sharePackage, list);
                }

                @Override // X.InterfaceC1087550eIY
                public final void onDataNotReady(SharePackage sharePackage, Function1<? super SharePackage, Unit> function1) {
                    C1087630eIg.LIZIZ(sharePackage, function1);
                }

                @Override // X.InterfaceC1087550eIY
                public final void onShareSuccessWithUser(SharePackage sharePackage, List<? extends Object> list) {
                    C1087630eIg.LIZLLL(this, sharePackage, list);
                }

                @Override // X.InterfaceC1087550eIY
                public final void onChannelShare(String channel, SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(channel, "channel");
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    LiveSharePackage.i = true;
                    if (Intrinsics.areEqual(channel, "chat_merge")) {
                        sharePackage.getExtras().putBoolean("dismiss_activity", false);
                    }
                }
            };
            if (liveSharePackageLJII.getExtras().get("share_info") != null) {
                SharePanelBottomOfTitleViewTag tag = SharePanelBottomOfTitleViewTag.LIVE_LIFE_SERVICE;
                Intrinsics.checkNotNullParameter(tag, "tag");
                c1087030eHi.LJIJ = tag;
            }
            C1086920eHX c1086920eHXLJ = c1087030eHi.LJ();
            InterfaceC1084240eDD interfaceC1084240eDD = c1086920eHXLJ.LJII;
            Intrinsics.checkNotNull(interfaceC1084240eDD);
            c20675215oZ.LJI = new C1084170eD6(interfaceC1084240eDD, liveSharePackageLJII, activity);
            C1093410eS0.LIZ.getClass();
            SharePackage sharePackage = c1086920eHXLJ.LJFF;
            if (sharePackage instanceof LiveSharePackage) {
                liveSharePackage = (LiveSharePackage) sharePackage;
            } else {
                liveSharePackage = null;
            }
            if (liveSharePackage == null) {
                sharePanelModelLJIIZILJ = new SharePanelModel(0, null, false, 7);
            } else {
                C1484740odB liveQrCodeConfig = liveSharePackage.a.getLiveQrCodeConfig();
                if (liveQrCodeConfig != null && liveQrCodeConfig.LIZ == 4) {
                    sharePanelModelLJIIZILJ = new SharePanelModel(0, null, false, 7);
                } else if (liveSharePackage.getExtras().getBoolean(ExtraKey.isLandscapeFirst.getValue(), false)) {
                    sharePanelModelLJIIZILJ = C1093410eS0.LIZ(c1086920eHXLJ, c20675215oZ);
                } else {
                    sharePanelModelLJIIZILJ = ShareFeedImpl.LJJI().LJIIZILJ(c1086920eHXLJ);
                    if (Intrinsics.areEqual(c20675215oZ.LJIIIZ, "qr_code_review")) {
                        C20663815mj c20663815mj = new C20663815mj();
                        c20663815mj.LJIIL(sharePanelModelLJIIZILJ);
                        SharePanelModel sharePanelModel = new SharePanelModel() { // from class: X.0eKY
                            @Override // X.C1069070dok
                            public final boolean LIZLLL() {
                                return false;
                            }

                            {
                                LoopPresenter loopPresenter = new LoopPresenter(0);
                                List<QUIModule> list = this.k;
                                Intrinsics.checkNotNullParameter(list, "<set-?>");
                                loopPresenter.b = list;
                            }

                            @Override // com.ss.android.ugc.aweme.shareplatform.root.SharePanelModel
                            public final SharePanelModel LJII(int i3, SharePanelModel item) {
                                Intrinsics.checkNotNullParameter(item, "item");
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("loopPanelModel add Pannel parentId ");
                                sb.append(i3);
                                sb.append(" SharePanelModel ");
                                sb.append(item);
                                CrashlyticsWrapper.log("LoopPanelModel", StringBuilderCache.release(sb));
                                return this;
                            }
                        };
                        ArrayList arrayList = new ArrayList();
                        SharePackage sharePackageLIZIZ = c20675215oZ.LIZIZ();
                        Intrinsics.checkNotNull(sharePackageLIZIZ, "null cannot be cast to non-null type com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage");
                        LiveSharePackage liveSharePackage2 = (LiveSharePackage) sharePackageLIZIZ;
                        if (C20651915ko.LIZJ(liveSharePackage2) != null && 1 <= (iLIZIZ = C20651915ko.LIZIZ(liveSharePackage2))) {
                            while (true) {
                                arrayList.add(new LoopItemModel(DefaultChannelKey.f67default));
                                if (i2 == iLIZIZ) {
                                    break;
                                } else {
                                    i2++;
                                }
                            }
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("subModules list size ");
                        sb.append(arrayList.size());
                        CrashlyticsWrapper.log("LoopPanelModel", StringBuilderCache.release(sb));
                        Iterator it2 = arrayList.iterator();
                        while (it2.hasNext()) {
                            int i3 = i + 1;
                            AbstractC1069140dor abstractC1069140dor = (AbstractC1069140dor) it2.next();
                            if ((abstractC1069140dor instanceof InterfaceC1064730dhk) && abstractC1069140dor != null) {
                                abstractC1069140dor.setPos(i);
                            }
                            if ((abstractC1069140dor instanceof AbstractC1069140dor) && abstractC1069140dor != null) {
                                sharePanelModel.LIZIZ(-1, abstractC1069140dor);
                            }
                            i = i3;
                        }
                        c20663815mj.LJIILIIL(sharePanelModel);
                        sharePanelModelLJIIZILJ = c20663815mj;
                    }
                }
                sharePanelModelLJIIZILJ.getClass();
                sharePanelModelLJIIZILJ.n = c1086920eHXLJ;
                sharePanelModelLJIIZILJ.l = c20675215oZ;
            }
            C1093410eS0 c1093410eS0 = C1093410eS0.LIZ;
            ALambdaS247S0300000_24 aLambdaS247S0300000_24 = new ALambdaS247S0300000_24(sharePanelModelLJIIZILJ, live, liveSharePackageLJII, 47);
            c1093410eS0.getClass();
            C1093410eS0.LIZIZ(activity, sharePanelModelLJIIZILJ, aLambdaS247S0300000_24);
        }

        @JvmStatic
        public static void LJIIIZ(final Activity activity, final ShareParams live, final C14NT callback) {
            C14NT c20298014Nr;
            String str;
            String str2;
            SharePanelModel sharePanelModel;
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(live, "live");
            Intrinsics.checkNotNullParameter(callback, "callback");
            LiveSharePackage.k.clear();
            LiveSharePackage.j = "";
            LiveSharePackage.g = callback;
            LiveSharePackage.i = false;
            LiveSharePackage.l = live;
            final LiveSharePackage liveSharePackageLJII = LJII(live, activity);
            liveSharePackageLJII.getExtras().putBoolean("key_share_im_relation_select_activity_need_callback", true);
            liveSharePackageLJII.getExtras().putBoolean(ExtraKey.isLandscapeFirst.getValue(), LJI(activity, live));
            C20675315oa c20675315oa = new C20675315oa(live, activity, liveSharePackageLJII);
            c20675315oa.LIZIZ = liveSharePackageLJII;
            HashMap<String, Object> map = c20675315oa.LJ;
            if (callback instanceof InterfaceC1440310nTW) {
                c20298014Nr = new C20298014Nr(callback);
            } else {
                c20298014Nr = callback;
            }
            map.put("listener", c20298014Nr);
            C1087030eHi c1087030eHi = new C1087030eHi();
            UniversalConfigKt.injectUniversal(c1087030eHi, activity);
            Iterator<InterfaceC20675415ob> it = C20675015oX.LIZ.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                InterfaceC20675415ob next = it.next();
                if (next.LIZIZ(c20675315oa, activity)) {
                    next.LIZJ(c1087030eHi, c20675315oa, activity, callback);
                    break;
                }
            }
            c1087030eHi.LJIIIZ = liveSharePackageLJII;
            c1087030eHi.LJIIZILJ = LIZLLL(live);
            SharePanelScene sharePanelScene = SharePanelScene.LIVE_STREAMER_SHARE;
            c1087030eHi.LJIL = sharePanelScene.getScene();
            final Map<String, Map<String, Object>> imUserExtra = live.getImUserExtra();
            c1087030eHi.LJJ = new InterfaceC1081850e9M() { // from class: X.0y6J
                @Override // X.InterfaceC1081850e9M
                public final boolean LIZ(TextView tv, IMContact data, String str3) {
                    Map<String, Object> map2;
                    String str4;
                    Intrinsics.checkNotNullParameter(data, "data");
                    Intrinsics.checkNotNullParameter(tv, "tv");
                    if (data instanceof IMUser) {
                        Map<String, Map<String, Object>> map3 = imUserExtra;
                        if (map3 != null && (map2 = map3.get(((IMUser) data).getUid())) != null) {
                            Object obj = map2.get("live_text");
                            if ((obj instanceof String) && (str4 = (String) obj) != null && str4.length() > 0) {
                                data.putExtra("live_share_im_contact_relation", (Integer) map2.get("live_relation_type"));
                                data.putExtra("live_share_im_contact_label_type", (Integer) map2.get("live_fans_label_type"));
                                tv.setText(str4);
                                tv.setVisibility(0);
                                return true;
                            }
                        }
                    } else if ((data instanceof IMConversation) && ((IMConversation) data).isGroupChat() && str3 != null && str3.length() > 0) {
                        tv.setText(str3);
                        tv.setVisibility(0);
                        return true;
                    }
                    return false;
                }
            };
            c1087030eHi.LJIIJJI = new InterfaceC1084240eDD() { // from class: X.15og
                @Override // X.InterfaceC1084240eDD
                public final void LIZ(Context context, SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    Intrinsics.checkNotNullParameter(context, "context");
                    C1091790ePO.LIZ(sharePackage, context);
                    C1297810jlg.LIZIZ((Activity) context);
                    if (!sharePackage.getExtras().getBoolean("key_disable_share_panel_push_guide_on_close")) {
                        LiveSharePackage.Companion.LJIIJ(activity, sharePackage);
                    }
                }

                @Override // X.InterfaceC1084240eDD
                public final void LIZIZ(Context context, SharePackage sharePackage) {
                    InterfaceC1093570eSG shareDialogListener;
                    LiveSharePackage liveSharePackage;
                    String str3;
                    String str4;
                    String str5;
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    Intrinsics.checkNotNullParameter(context, "context");
                    C1091790ePO.LIZJ(sharePackage, context);
                    LiveSharePackage.Companion companion = LiveSharePackage.f;
                    if ((LiveSharePackage.j.length() == 0 || !LiveSharePackage.Companion.LJFF(LiveSharePackage.j)) && (shareDialogListener = live.getShareDialogListener()) != null) {
                        shareDialogListener.k();
                    }
                    if (!LiveSharePackage.i) {
                        companion.LJIIL();
                    }
                    boolean z = LiveSharePackage.i;
                    if ((sharePackage instanceof LiveSharePackage) && (liveSharePackage = (LiveSharePackage) sharePackage) != null) {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam(liveSharePackage.a.getLogV3Params());
                        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) liveSharePackage.a.getLogExtraParams());
                        if (((LiveSharePackage) sharePackage).e == 31) {
                            str3 = "live_take_page";
                        } else if (liveSharePackage.a.isAnchor()) {
                            str3 = "live_take_detail";
                        } else {
                            str3 = "live_detail";
                        }
                        eventMapBuilderNewBuilder.appendParam("event_page", str3);
                        eventMapBuilderNewBuilder.appendParam("enter_from", "live_room");
                        if (z) {
                            str4 = "button";
                        } else {
                            str4 = "direct_exit";
                        }
                        eventMapBuilderNewBuilder.appendParam("exit_method", str4);
                        if (liveSharePackage.a.isAnchor()) {
                            str5 = "anchor";
                        } else {
                            str5 = "audience";
                        }
                        eventMapBuilderNewBuilder.appendParam("user_type", str5);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("exit_more_button", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveShareMobUtil", "com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveShareMobUtil", "mobLiveSharePanelHide", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;Z)V", "0");
                    }
                }

                @Override // X.InterfaceC1084240eDD
                public final void LIZLLL(Long l, C1069070dok c1069070dok, SharePackage sharePackage, Context context) {
                    C1091790ePO.LIZIZ(this, sharePackage, context);
                }

                @Override // X.InterfaceC1084240eDD
                public final void onChannelShare(String channelKey, boolean z, SharePackage sharePackage, Context context) {
                    String str3;
                    Intrinsics.checkNotNullParameter(channelKey, "channelKey");
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    Intrinsics.checkNotNullParameter(context, "context");
                    LiveSharePackage.Companion companion = LiveSharePackage.f;
                    LiveSharePackage.i = true;
                    String str4 = "link";
                    if (Intrinsics.areEqual(channelKey, ChannelKey.copyLink.getValue())) {
                        str3 = "link";
                    } else {
                        str3 = channelKey;
                    }
                    C14NT c14nt = callback;
                    if (c14nt instanceof C1483850obk) {
                        ((C1483850obk) c14nt).LIZLLL(channelKey);
                    }
                    ArrayList<String> arrayList = C1085920eFv.LIZ;
                    if (!C1085920eFv.LIZ.contains(channelKey)) {
                        str4 = str3;
                    }
                    sharePackage.getExtras().putBoolean("key_disable_share_panel_push_guide_on_close", true);
                    if (z && Intrinsics.areEqual(channelKey, "chat_merge")) {
                        sharePackage.getExtras().putBoolean("dismiss_activity", false);
                    }
                    LiveSharePackage.j = channelKey;
                    if (z) {
                        if (!LiveSharePackage.Companion.LJFF(channelKey) && !Intrinsics.areEqual(channelKey, "chat_merge")) {
                            callback.onSuccess(channelKey, str4);
                            companion.LJIIL();
                            return;
                        }
                        return;
                    }
                    callback.LIZ(new Throwable());
                }
            };
            c1087030eHi.LJIIL = new InterfaceC1087550eIY() { // from class: X.15oj
                @Override // X.InterfaceC1087550eIY
                public final void LIZJ(boolean z) {
                }

                @Override // X.InterfaceC1087550eIY
                public final boolean onPreShare(SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    return true;
                }

                @Override // X.InterfaceC1087550eIY
                public final void LIZ(SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    if (!(LiveSharePackage.g instanceof InterfaceC1440310nTW)) {
                        callback.onSuccess("chat_merge", "link");
                    }
                    LiveSharePackage.h = true;
                }

                @Override // X.InterfaceC1087550eIY
                public final void onShareCancel(SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    callback.LIZ(new Exception("im share cancel"));
                }

                @Override // X.InterfaceC1087550eIY
                public final void onShareFailed(SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    callback.LIZ(new Exception("im share fail"));
                }

                @Override // X.InterfaceC1087550eIY
                public final void LIZIZ(SharePackage sharePackage, List<? extends Object> list) {
                    C1087630eIg.LIZJ(this, sharePackage, list);
                }

                @Override // X.InterfaceC1087550eIY
                public final void onDataNotReady(SharePackage sharePackage, Function1<? super SharePackage, Unit> function1) {
                    C1087630eIg.LIZIZ(sharePackage, function1);
                }

                @Override // X.InterfaceC1087550eIY
                public final void onShareSuccessWithUser(SharePackage sharePackage, List<? extends Object> list) {
                    C1087630eIg.LIZLLL(this, sharePackage, list);
                }

                @Override // X.InterfaceC1087550eIY
                public final void onChannelShare(String channel, SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(channel, "channel");
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    LiveSharePackage.i = true;
                    if (Intrinsics.areEqual(channel, "chat_merge")) {
                        sharePackage.getExtras().putBoolean("dismiss_activity", false);
                    }
                }
            };
            c1087030eHi.LJIILIIL = new IImShareCallback() { // from class: com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveSharePackage$Companion$shareLiveNew$config$1$4
                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onContactSelect(IMContact iMContact) {
                    IImShareCallback.DefaultImpls.onContactSelect(this, iMContact);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareResult(boolean z) {
                    IImShareCallback.DefaultImpls.onShareResult(this, z);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public boolean onPreShare(SharePackage sharePackage) {
                    return IImShareCallback.DefaultImpls.onPreShare(this, sharePackage);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareCancel(SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareFailed(SharePackage sharePackage) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onChannelShare(String str3, SharePackage sharePackage) {
                    IImShareCallback.DefaultImpls.onChannelShare(this, str3, sharePackage);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onDataNotReady(SharePackage sharePackage, Function1<? super SharePackage, Unit> function1) {
                    IImShareCallback.DefaultImpls.onDataNotReady(this, sharePackage, function1);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareComplete(SharePackage sharePackage, List<? extends IMContact> list) {
                    IImShareCallback.DefaultImpls.onShareComplete(this, sharePackage, list);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareStart(SharePackage sharePackage, List<? extends IMContact> list) {
                    IImShareCallback.DefaultImpls.onShareStart(this, sharePackage, list);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareSuccessWithSingleUser(SharePackage sharePackage, IMContact iMContact) {
                    IImShareCallback.DefaultImpls.onShareSuccessWithSingleUser(this, sharePackage, iMContact);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareSuccessWithUser(SharePackage sharePackage, List<? extends IMContact> list) {
                    IImShareCallback.DefaultImpls.onShareSuccessWithUser(this, sharePackage, list);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareSuccess(SharePackage sharePackage, boolean z) {
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onDismiss(Long l, SharePackage sharePackage, Context context) {
                    IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onSendMessageSuccess(Conversation conversation, Message message, SharePackage sharePackage) {
                    IImShareCallback.DefaultImpls.onSendMessageSuccess(this, conversation, message, sharePackage);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onShareFailedWithUser(SharePackage sharePackage, List<? extends IMContact> list, IMError iMError) {
                    IImShareCallback.DefaultImpls.onShareFailedWithUser(this, sharePackage, list, iMError);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onPanelHeadClick(boolean z, IMContact iMContact, String itemType) {
                    String str3;
                    String str4;
                    String str5;
                    String str6;
                    String str7;
                    Intrinsics.checkNotNullParameter(itemType, "itemType");
                    LiveSharePackage sharePackage = liveSharePackageLJII;
                    Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
                    if (sharePackage instanceof LiveSharePackage) {
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam(sharePackage.a.getLogV3Params());
                        eventMapBuilderNewBuilder.appendParam((HashMap<? extends String, ? extends String>) sharePackage.a.getLogExtraParams());
                        if (sharePackage.e == 31) {
                            str3 = "live_take_page";
                        } else if (sharePackage.a.isAnchor()) {
                            str3 = "live_take_detail";
                        } else {
                            str3 = "live_detail";
                        }
                        eventMapBuilderNewBuilder.appendParam("event_page", str3);
                        if (z) {
                            str4 = "select";
                        } else {
                            str4 = "cancel";
                        }
                        eventMapBuilderNewBuilder.appendParam("after_status", str4);
                        boolean zAreEqual = Intrinsics.areEqual(IMShareContactType.MORE.getKey(), itemType);
                        String str8 = ProfileManager.VERSION;
                        if (!zAreEqual) {
                            str5 = "0";
                        } else {
                            str5 = ProfileManager.VERSION;
                        }
                        eventMapBuilderNewBuilder.appendParam("is_more_click", str5);
                        if (!Intrinsics.areEqual(IMShareContactType.RECENT.getKey(), itemType)) {
                            str8 = "0";
                        }
                        eventMapBuilderNewBuilder.appendParam("is_recent_click", str8);
                        if (sharePackage.a.isAnchor()) {
                            str6 = "anchor";
                        } else {
                            str6 = "audience";
                        }
                        eventMapBuilderNewBuilder.appendParam("user_type", str6);
                        if (iMContact instanceof IMUser) {
                            String uid = ((IMUser) iMContact).getUid();
                            if (uid == null) {
                                uid = "";
                            }
                            eventMapBuilderNewBuilder.appendParam("to_user_id", uid);
                            Integer num = (Integer) iMContact.getExtra("live_share_im_contact_relation");
                            Integer num2 = (Integer) iMContact.getExtra("live_share_im_contact_label_type");
                            if (num != null && num.intValue() == 1) {
                                if (num2 != null && num2.intValue() == 2) {
                                    str7 = "fans_group";
                                } else {
                                    str7 = "fans";
                                }
                                eventMapBuilderNewBuilder.appendParam("user_label_type", str7);
                            }
                        } else if (iMContact instanceof IMConversation) {
                            eventMapBuilderNewBuilder.appendParam("conversation_id", ((IMConversation) iMContact).getConversationId());
                        }
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_share_panel_head_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveShareMobUtil", "com.ss.android.ugc.aweme.refactor.douyin.live.share.LiveShareMobUtil", "mobLiveSharePanelHeadClick", "(Lcom/ss/android/ugc/aweme/sharer/ui/SharePackage;ZLcom/ss/android/ugc/aweme/im/service/model/IMContact;Ljava/lang/String;)V", "0");
                    }
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onSendMessageFailed(Conversation conversation, Message message, IMError iMError, SharePackage sharePackage) {
                    IImShareCallback.DefaultImpls.onSendMessageFailed(this, conversation, message, iMError, sharePackage);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onChannelShare(String str3, boolean z, SharePackage sharePackage, Context context) {
                    IImShareCallback.DefaultImpls.onChannelShare(this, str3, z, sharePackage, context);
                }

                @Override // com.ss.android.ugc.aweme.im.service.share.callback.IImShareCallback
                public void onDismiss(Long l, SharePackage sharePackage, Context context, Bundle bundle) {
                    IImShareCallback.DefaultImpls.onDismiss(this, l, sharePackage, context, bundle);
                }
            };
            if (live.isAnchor()) {
                str = "anchor";
            } else {
                str = "audience";
            }
            IImShareServiceKt.LIZ(liveSharePackageLJII, "user_type", str);
            IImShareServiceKt.LIZ(liveSharePackageLJII, "room_id", String.valueOf(live.getRoomId()));
            if (liveSharePackageLJII.e == 31) {
                str2 = "live_take_page";
            } else if (live.isAnchor()) {
                str2 = "live_take_detail";
            } else {
                str2 = "live_detail";
            }
            IImShareServiceKt.LIZ(liveSharePackageLJII, "event_page", str2);
            liveSharePackageLJII.getExtras().putString(ExtraKey.enterFrom.getValue(), "live_room");
            if (liveSharePackageLJII.getExtras().get("share_info") != null) {
                SharePanelBottomOfTitleViewTag tag = SharePanelBottomOfTitleViewTag.LIVE_LIFE_SERVICE;
                Intrinsics.checkNotNullParameter(tag, "tag");
                c1087030eHi.LJIJ = tag;
            }
            C1086920eHX c1086920eHXLJ = c1087030eHi.LJ();
            InterfaceC1084240eDD interfaceC1084240eDD = c1086920eHXLJ.LJII;
            Intrinsics.checkNotNull(interfaceC1084240eDD);
            c20675315oa.LJI = new C1084170eD6(interfaceC1084240eDD, liveSharePackageLJII, activity);
            C1093410eS0.LIZ.getClass();
            SharePackage sharePackage = c1086920eHXLJ.LJFF;
            if ((sharePackage instanceof LiveSharePackage) && sharePackage != null) {
                if (sharePackage.getExtras().getBoolean(ExtraKey.isLandscapeFirst.getValue(), false)) {
                    sharePanelModel = C1093410eS0.LIZ(c1086920eHXLJ, c20675315oa);
                } else {
                    sharePanelModel = ShareFeedImpl.LJJI().LJI(c1086920eHXLJ);
                }
                sharePanelModel.getClass();
                sharePanelModel.n = c1086920eHXLJ;
                sharePanelModel.l = c20675315oa;
            } else {
                sharePanelModel = new SharePanelModel(0, null, false, 7);
            }
            SocialCoreModel socialCoreModel = new SocialCoreModel();
            socialCoreModel.d = new C0CZB("", new LinkedHashMap(), new LinkedHashMap(), new LinkedHashMap(), "", 0);
            socialCoreModel.p = c20675315oa;
            FragmentActivity fragmentActivity = (FragmentActivity) activity;
            Intrinsics.checkNotNullParameter(fragmentActivity, "<set-?>");
            socialCoreModel.a = fragmentActivity;
            c1086920eHXLJ.LJIJ = socialCoreModel;
            IExternalShareService shareService = IMProxy.get().getShareService();
            Intrinsics.checkNotNullExpressionValue(shareService, "<get-shareService>(...)");
            shareService.LJJZ(c1086920eHXLJ.LJIJJ);
            String strValueOf = String.valueOf(System.currentTimeMillis());
            liveSharePackageLJII.getExtras().putString("share_preload_single_id", strValueOf);
            IShareFeedService iShareFeedServiceLJJI = ShareFeedImpl.LJJI();
            Aweme aweme = new Aweme();
            aweme.setShareUniqueId(strValueOf);
            iShareFeedServiceLJJI.LJIILIIL(activity, aweme, sharePanelScene.getScene(), null, sharePanelScene.getScene());
            if (((Boolean) SharePanelResourceSettings.LIZ.getValue()).booleanValue()) {
                int i = LiveSharePackage.f11958m;
                int i2 = c20675315oa.LJIIIIZZ;
                if (i != i2) {
                    LiveSharePackage.f11958m = i2;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_updateConfiguration(activity.getResources(), activity.getResources().getConfiguration(), null);
                }
            }
            C1093410eS0.LIZIZ(activity, sharePanelModel, new ALambdaS102S0400000_24(sharePanelModel, c1086920eHXLJ, live, liveSharePackageLJII, 9));
        }

        public static String LIZJ(ShareParams live, Activity activity, SharePackage sharePackage, boolean z) {
            C1484740odB liveQrCodeConfig;
            InterfaceC1618870s7W interfaceC1618870s7W;
            String string;
            List<? extends IImageModel> list;
            List<? extends IImageModel> list2;
            Intrinsics.checkNotNullParameter(live, "live");
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(sharePackage, "sharePackage");
            if ((((Boolean) SJBLiveSharePanelDowngradeExperiment.LIZ.getValue()).booleanValue() && !LJI(activity, live)) || ((ABManager.getInstance().getBooleanValue(true, "sjb_match_live_room_qr_downgrade", 31744, false) && !LJI(activity, live) && live.getExtras().getBoolean("is_match_room", false) && ((string = live.getExtras().getString("downgrade_share_info")) == null || C20652115kq.LIZ(string).LIZIZ() == null)) || (liveQrCodeConfig = live.getLiveQrCodeConfig()) == null || liveQrCodeConfig.LIZ != 3 || PadCommonServiceImpl.LIZJ().isPad() || (interfaceC1618870s7W = liveQrCodeConfig.LJ) == null || interfaceC1618870s7W.LJIIJ() <= 0)) {
                C1484740odB liveQrCodeConfig2 = live.getLiveQrCodeConfig();
                if (liveQrCodeConfig2 != null && liveQrCodeConfig2.LIZ == 4) {
                    return "qr_code_review";
                }
                C1484740odB liveQrCodeConfig3 = live.getLiveQrCodeConfig();
                if (liveQrCodeConfig3 != null && liveQrCodeConfig3.LIZ == 2 && (list = liveQrCodeConfig3.LIZJ) != null && !list.isEmpty() && (list2 = liveQrCodeConfig3.LIZLLL) != null && !list2.isEmpty() && !sharePackage.getExtras().getBoolean(ExtraKey.isLandscapeFirst.getValue(), false) && !PadCommonServiceImpl.LIZJ().isPad() && LIZLLL(live) == 5) {
                    return "qr_code_review";
                }
                C1484740odB liveQrCodeConfig4 = live.getLiveQrCodeConfig();
                if (liveQrCodeConfig4 == null) {
                    if (live.isEnablePoster()) {
                        return "qr_poster";
                    }
                } else if (liveQrCodeConfig4.LIZ == 1) {
                    return "qr_poster";
                }
                if (z) {
                    return "qr_code_channel";
                }
                if (!sharePackage.getExtras().getBoolean(ExtraKey.isLandscapeFirst.getValue(), false)) {
                    return "qr_code";
                }
                return "";
            }
            return "qr_code_review";
        }
    }

    @Override // X.C14NO
    public final Bundle LIZ() {
        return getExtras();
    }

    public final String LIZLLL() {
        String str = this.d;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("avatarPath");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.share.LinkDefaultSharePackage, com.ss.android.ugc.aweme.sharer.ui.SharePackage
    public final AbstractC20673315oG selectContent(InterfaceC1094210eTI channel) {
        String str;
        List<String> urls;
        Intrinsics.checkNotNullParameter(channel, "channel");
        C20673115oE c20673115oE = new C20673115oE(C20703015t3.LIZ(getUrl(), channel), null, null, getTitle(), getDescription(), 6);
        String imageFilePath = FrescoHelper.getImageFilePath(LIZLLL());
        if (!TextUtils.isEmpty(imageFilePath)) {
            Intrinsics.checkNotNull(imageFilePath);
            c20673115oE.LIZLLL("thumb_path", imageFilePath);
        }
        Bundle bundle = getExtras();
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        c20673115oE.LIZ.putAll(bundle);
        IImageModel cover = this.a.getCover();
        if (cover == null || (urls = cover.getUrls()) == null || (str = (String) CollectionsKt___CollectionsKt.firstOrNull((List) urls)) == null) {
            str = "";
        }
        c20673115oE.LIZLLL("thumb_url_for_share", str);
        return c20673115oE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LiveSharePackage(ShareParams live, SharePackage.Builder builder) {
        super(builder);
        Intrinsics.checkNotNullParameter(live, "live");
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.a = live;
        this.e = Companion.LIZLLL(live);
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SharePackage
    public final boolean interceptSheetAction(SheetAction action, Context context) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(context, "context");
        if (super.interceptSheetAction(action, context)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.sharer.ui.SharePackage, X.C14NO
    public final boolean intercept(InterfaceC1094210eTI channel, Context context) {
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(context, "context");
        if (this.b && !this.c) {
            String strKey = channel.key();
            int iHashCode = strKey.hashCode();
            if (iHashCode != -929929834) {
                if (iHashCode != -791575966) {
                    if (iHashCode != 3616) {
                        if (iHashCode != 108102557 || !strKey.equals("qzone")) {
                            return false;
                        }
                    } else if (!strKey.equals("qq")) {
                        return false;
                    }
                } else if (!strKey.equals("weixin")) {
                    return false;
                }
            } else if (!strKey.equals("weixin_moments")) {
                return false;
            }
            ShareProxyService.extService().LJJIII(context, C20703015t3.LIZ(getUrl(), channel), context.getString(R.string.__res_0x7f111f2b));
            return true;
        }
        return super.intercept(channel, context);
    }
}
