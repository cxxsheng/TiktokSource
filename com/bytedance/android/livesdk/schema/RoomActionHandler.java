package com.bytedance.android.livesdk.schema;

import X.C04OI;
import X.C06N6;
import X.C0BDG;
import X.C0BVR;
import X.C0CAZ;
import X.C0QEX;
import X.C1238990iEo;
import X.C1407900mdF;
import X.C1408630meQ;
import X.C1430760nE7;
import X.C1449390niA;
import X.C1484910odS;
import X.C1486070ofK;
import X.C14O1;
import X.C1656006Tr;
import X.C1713006gX;
import X.C1756906nc;
import X.C18448074h;
import X.C1IE6;
import X.C2282101EEb;
import X.C2359291HGy;
import X.C276310AlW;
import X.C277080Aml;
import X.C278470Ap0;
import X.C281090AtE;
import X.C285720B1r;
import X.C289910BHu;
import X.C442650HHg;
import X.C5679023e;
import X.C921570Zyq;
import X.C941030aUE;
import Y.AConsumerS0S3400000_41;
import Y.AConsumerS150S0300000_52;
import Y.AFunctionS245S0000000_52;
import Y.AOSubscribeS787S0100000_52;
import Y.AObjectS133S0000000_42;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.abtest.LiveClientABKeys;
import com.bytedance.android.live.base.model.ad.LiveAdRawData;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.base.model.user.UserIdCompat;
import com.bytedance.android.live.core.activity.ActivityMonitor;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.SafetyGuard;
import com.bytedance.android.live.core.utils.ActivityUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.floatwindow.onlinewindow.LinkmicOnlineFloatWindowManager;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.room.IRoomService;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livehostapi.business.IHostLiveAd;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livehostapi.foundation.IHostContext;
import com.bytedance.android.livehostapi.platform.IHostAction;
import com.bytedance.android.livehostapi.platform.IMiddlewareHostAction;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.RoomBundleUtilsKt;
import com.bytedance.android.livesdk.chatroom.api.RoomRetrofitApi;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.listener.IEnterReplayCallback;
import com.bytedance.android.livesdk.chatroom.room.SchemaStreamRequestManager;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.schema.RoomActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.ILiveActionHandler;
import com.bytedance.android.livesdk.schema.interfaces.IRoomActionHandler;
import com.bytedance.android.livesdk.schema.model.RoomSchemaMode;
import com.bytedance.android.livesdk.service.UserSearchService;
import com.bytedance.android.livesdk.service.UserSearchServiceV2;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.config.LiveBundleOptUtils;
import com.bytedance.android.livesdkapi.depend.event.JumpFromOutsideLiveAdEvent;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.feed.ArgumentsBuilder;
import com.bytedance.android.livesdkapi.paramtransfer.model.RoomBundleParams;
import com.bytedance.android.livesdkapi.paramtransfer.utils.RoomParamTransferUtils;
import com.bytedance.android.livesdkapi.service.XTabRoomCacheService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.SingleObserver;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public class RoomActionHandler implements IRoomActionHandler<RoomSchemaMode> {
    public boolean isFromPush;

    public static /* synthetic */ void lambda$enterRoomAsyncForMultiRoom$11(Throwable th) {
    }

    public boolean isFromPush() {
        return this.isFromPush;
    }

    private Bundle buildBundle(Bundle bundle, C1IE6 c1ie6) throws NumberFormatException {
        long j;
        Object objCreateFailure;
        Object objCreateFailure2;
        Object objCreateFailure3;
        Bundle bundle2;
        Bundle bundle3;
        Bundle bundle4;
        Bundle bundle5 = bundle;
        if (bundle5 == null) {
            bundle5 = new Bundle();
        }
        if (c1ie6 != null && (bundle4 = c1ie6.LJJIII) != null) {
            bundle5.putAll(bundle4);
        }
        bundle5.putLong("live.intent.extra.latest_watch_time", c1ie6.LLJJIII);
        bundle5.putString("live.intent.extra.live_feed_source_key", c1ie6.LLJJIJI);
        bundle5.putLong("live.intent.extra.EXTRA_VS_CAMERA_ID", c1ie6.LLJJJ);
        bundle5.putLong("multitab_select_tabid", c1ie6.LLIZLLLIL.longValue());
        bundle5.putString("collection_id", c1ie6.LJLJI);
        bundle5.putLong("live.intent.extra.EXTRA_MATCH_SEEK_TIME", c1ie6.LLJ.longValue());
        bundle5.putLong("live.intent.extra.ROOM_ID", c1ie6.LIZ);
        bundle5.putString("live.intent.extra.ENTER_LIVE_SOURCE", c1ie6.LJ);
        bundle5.putString("source", c1ie6.LJII);
        bundle5.putString("live.intent.extra.REQUEST_ID", c1ie6.LJJ);
        bundle5.putString("live.intent.extra.LOG_PB", c1ie6.LJJIFFI);
        bundle5.putLong("live.intent.extra.USER_FROM", c1ie6.LJJII);
        bundle5.putInt("orientation", c1ie6.LJJIIJZLJL);
        bundle5.putInt("enter_room_type", c1ie6.LJJIJIIJI);
        bundle5.putString("author_id", c1ie6.LJJIIZI);
        bundle5.putString("pop_type", c1ie6.LJJIJIIJIL);
        bundle5.putString("ecom_live_params", c1ie6.LJJLIIIJLJLI);
        bundle5.putString("from_request_id", c1ie6.LLILLL);
        bundle5.putString("live.intent.extra.ENTER_AWEME_ID", c1ie6.LJJJJLL);
        bundle5.putString("source", c1ie6.LJJJJZ);
        bundle5.putString("ad_data_params", c1ie6.LJJJJZI);
        bundle5.putString("csj_host_back", c1ie6.LJJJLIIL);
        bundle5.putString("csj_host_icon", c1ie6.LJJJLL);
        bundle5.putString("csj_host_appname", c1ie6.LJJJLZIJ);
        bundle5.putString("live_ad_type", c1ie6.LJJLIIIJLLLLLLLZ);
        bundle5.putString("IESLiveEffectAdTrackExtraServiceKey", c1ie6.LJLLL);
        bundle5.putString("is_other_channel", c1ie6.LJLLLL);
        bundle5.putBoolean("is_ad_coin", c1ie6.LJJLIIJ);
        bundle5.putString("ad_schema_enter_time", c1ie6.LJJLJ);
        bundle5.putString("extra_adx_coin_task_info", c1ie6.LJJLJLI);
        bundle5.putString("anchor_id", c1ie6.LJJIIZI);
        bundle5.putString("enter_from_user_id", c1ie6.LJJIIZI);
        bundle5.putString("search_id", c1ie6.LJJL);
        bundle5.putString("search_type", c1ie6.LJJJZ);
        bundle5.putString("search_params", c1ie6.LJJLI);
        try {
            bundle5.putInt("request_feed_once", Integer.parseInt(c1ie6.LLJJIJIIJIL));
        } catch (NumberFormatException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.roo1", "bubun", "java/lang/NumberFormatException", ProfileManager.VERSION);
            ALogger.e("RoomActionHandler", "format request feed once failed");
        }
        if (bundle5.getInt("live.intent.extra.ITEM_TYPE", -1) == -1) {
            bundle5.putInt("live.intent.extra.ITEM_TYPE", c1ie6.LJZI);
        }
        bundle5.putString("auto_link_mic", c1ie6.LJZL);
        bundle5.putString("from_sec_uid", c1ie6.LL);
        bundle5.putString("action", c1ie6.LLD);
        String str = c1ie6.LLF;
        if (str != null) {
            bundle5.putString("from_user_id", str);
        }
        String str2 = c1ie6.LLFZ;
        if (str2 != null) {
            bundle5.putString("link_mic_float_hint", str2);
        }
        bundle5.putString("content_type", c1ie6.LJLZ);
        bundle5.putString("token_form", c1ie6.LJZ);
        bundle5.putString("from_user_type", c1ie6.LLFF);
        bundle5.putInt("apply_type", c1ie6.LLFFF);
        bundle5.putString("apply_source", c1ie6.LLFII);
        bundle5.putString("extra_short_touch_params", c1ie6.LLJZIJLIL);
        if (!TextUtils.isEmpty(c1ie6.LLL)) {
            bundle5.putString("extra_pangle_scheme_params", c1ie6.LLL);
        }
        bundle5.putString("paid_live_entrance_form", c1ie6.LLIIIL);
        bundle5.putString("extra_room_business_extra", c1ie6.LLLF);
        bundle5.putBoolean("paid_room", c1ie6.LLIIIILZ);
        bundle5.putString("extra_live_enter_room_handle_schema", c1ie6.LLIIIJ);
        bundle5.putString("locallife_live_params", c1ie6.LLILL);
        bundle5.putString("locallife_live_env_params", c1ie6.LLILLIZIL);
        bundle5.putString("dynamic_FEED_ID_PARAMS", c1ie6.LLILLJJLI);
        bundle5.putBoolean("live_reenter_room", c1ie6.LJLJLJ);
        if (!TextUtils.isEmpty(c1ie6.LJLJL) && (bundle3 = c1ie6.LJJIIJ) != null) {
            bundle3.putString("popularity_box_id", c1ie6.LJLJL);
        }
        if (shouldPutOriginSchema(c1ie6.LJLJJI)) {
            bundle5.putString("key_extra_origin_schema", c1ie6.LJLJJI);
        }
        if (!TextUtils.isEmpty(c1ie6.LLLFF)) {
            bundle5.putString("link_user_id", c1ie6.LLLFF);
        }
        if (!TextUtils.isEmpty(c1ie6.LLLI)) {
            bundle5.putString("is_joint_room", c1ie6.LLLI);
            bundle5.putString("joint_anchor_id", c1ie6.LLLFZ);
        }
        Long l = c1ie6.LLIIIZ;
        if (l != null) {
            bundle5.putLong("program_id", l.longValue());
        }
        optSearchUser(c1ie6);
        if (!TextUtils.isEmpty(c1ie6.LJJZ)) {
            LiveBundleOptUtils.putStringBinderData(bundle5, "live.intent.extra.PULL_STREAM_DATA", c1ie6.LJJZ);
        }
        if (!TextUtils.isEmpty(c1ie6.LJJZZIII)) {
            bundle5.putString("live.intent.extra.PULL_DEFAULT_RESOLUTION", c1ie6.LJJZZIII);
        }
        bundle5.putString("widget_enter_type", c1ie6.LJJIJLIJ);
        bundle5.putString("enter_component", c1ie6.LJJIL);
        bundle5.putBoolean("share_player", c1ie6.LLJJJJ);
        bundle5.putBoolean("live.intent.extra.FORCE_NEW_ACTIVITY_WHEN_JUMP_ROOM", c1ie6.LLJL);
        bundle5.putBoolean("enter_preview_smooth", c1ie6.LLJJJJJIL);
        bundle5.putString("isInnerFromDrawer", c1ie6.LJLIIIL);
        bundle5.putInt("from_drawer", c1ie6.LLJLILLLLZIIL);
        bundle5.putString("origin_enter_from", c1ie6.LLJLL);
        bundle5.putString("origin_enter_method", c1ie6.LLJLLIL);
        if (!TextUtils.isEmpty(c1ie6.LJJZZI)) {
            LiveBundleOptUtils.putStringBinderData(bundle5, "live.intent.extra.PULL_SHARE_URL", c1ie6.LJJZZI);
        }
        long[] jArr = c1ie6.LIZIZ;
        if (jArr != null) {
            bundle5.putLongArray("live.intent.extra.ENTER_ROOM_IDS", jArr);
        }
        if (!TextUtils.isEmpty(c1ie6.LIZJ)) {
            bundle5.putString("live.intent.extra.XTRA_DRAW_URL", c1ie6.LIZJ);
        }
        bundle5.putBoolean("live.intent.extra.IS_FROM_XTAB", c1ie6.LJIJ);
        int[] iArr = c1ie6.LIZLLL;
        if (iArr != null) {
            bundle5.putIntArray("live.intent.extra.story.type.array", iArr);
        }
        if (c1ie6.LJJJIL != null) {
            bundle5.putBoolean("enter_from_effect_ad", true);
            bundle5.putSerializable("live_effect_ad_log_extra_map", c1ie6.LJJJIL);
            Object obj = c1ie6.LJJJIL.get("value");
            if (obj != null) {
                bundle5.putString("creative_id", obj.toString());
            }
        }
        bundle5.putString("anchor_id", c1ie6.LJJIIZI);
        String str3 = c1ie6.LJJJJI;
        if (str3 != null) {
            bundle5.putString("enable_feed_drawer", str3);
        }
        if (!TextUtils.isEmpty(c1ie6.LLILIL)) {
            bundle5.putString("im_tracker_extra", c1ie6.LLILIL);
        }
        String str4 = c1ie6.LLILZIL;
        if (str4 != null) {
            bundle5.putString("im_channel_invite_id", str4);
        }
        if (c1ie6.LJJIIJ == null) {
            c1ie6.LJJIIJ = new Bundle();
        }
        if (!TextUtils.isEmpty(c1ie6.LLJJIJIL)) {
            bundle5.putString("from_push_room_id", c1ie6.LLJJIJIL);
        }
        bundle5.putInt("live.intent.extra.BACK_TAB_INDEX", c1ie6.LLJILLL);
        bundle5.putString("live.intent.extra.BACK_TAB_ID", c1ie6.LLJJ);
        bundle5.putString("template_id", c1ie6.LJJJJL);
        bundle5.putString("share_user_id", c1ie6.LLJILJIL);
        Bundle bundle6 = bundle5.getBundle("live.intent.extra.EXTRA_COMMON_LOG");
        if (bundle6 == null) {
            bundle6 = new Bundle();
            bundle5.putBundle("live.intent.extra.EXTRA_COMMON_LOG", bundle6);
        }
        if (!TextUtils.isEmpty(c1ie6.LLJIJIL)) {
            try {
                j = Long.parseLong(c1ie6.LLJIJIL);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.sc.roo1", "bubun", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
                j = 0;
            }
            if (j > 0 && j != c1ie6.LIZ) {
                bundle6.putString("from_share_room_id", String.valueOf(j));
            }
        }
        if (!TextUtils.isEmpty(c1ie6.LJLJJL)) {
            bundle6.putString("is_dynamic_preview", c1ie6.LJLJJL);
        }
        if (!TextUtils.isEmpty(c1ie6.LJLJJLL)) {
            bundle6.putString("is_guess_instant", c1ie6.LJLJJLL);
        }
        if (!TextUtils.isEmpty(c1ie6.LJI)) {
            bundle5.putString("enter_from_merge", c1ie6.LJI);
        }
        if (!TextUtils.isEmpty(c1ie6.LJFF)) {
            bundle5.putString("enter_from", c1ie6.LJFF);
        }
        if (!TextUtils.isEmpty(c1ie6.LJLJLLL)) {
            c1ie6.LJJIIJ.putString("comment_id", c1ie6.LJLJLLL);
        }
        c1ie6.LJJIIJ.putString("enter_from", c1ie6.LJFF);
        c1ie6.LJJIIJ.putString("source", c1ie6.LJJJJZ);
        c1ie6.LJJIIJ.putString("enter_from_merge", c1ie6.LJI);
        c1ie6.LJJIIJ.putString("pop_type", c1ie6.LJJIJIIJIL);
        c1ie6.LJJIIJ.putString("enter_method", c1ie6.LJIIIIZZ);
        c1ie6.LJJIIJ.putBoolean("live.intent.extra.OPEN_GIFT_PANEL", c1ie6.LJIILJJIL);
        c1ie6.LJJIIJ.putBoolean("live.intent.extra.OPEN_PROP_PANEL", c1ie6.LJIILL);
        c1ie6.LJJIIJ.putBoolean("paid_room", c1ie6.LLIIIILZ);
        c1ie6.LJJIIJ.putBoolean("live.intent.extra.OPEN_FOLLOW_GUIDE", c1ie6.LJIILLIIL);
        c1ie6.LJJIIJ.putBoolean("live.intent.extra.OPEN_FANS_CLUB_GUIDE", c1ie6.LJIIZILJ);
        c1ie6.LJJIIJ.putBoolean("live.intent.extra.OPEN_SHOW_LIST_PAGE", c1ie6.LJIJI);
        c1ie6.LJJIIJ.putString("live.intent.extra.FANS_CLUB_GUIDE_MSG", c1ie6.LJIJJ);
        c1ie6.LJJIIJ.putString("live.intent.extra.FANS_CLUB_GUIDE_SOURCE", c1ie6.LJIJJLI);
        c1ie6.LJJIIJ.putString("top_message_type", c1ie6.LJJIJ);
        c1ie6.LJJIIJ.putString("video_id", c1ie6.LJJIZ);
        c1ie6.LJJIIJ.putBoolean("live.intent.extra.OPEN_PICK_PROFILE_PANEL", c1ie6.LJJIJIL);
        c1ie6.LJJIIJ.putBoolean("live.intent.extra.OPEN_PICK_TOP", c1ie6.LJJIJL);
        c1ie6.LJJIIJ.putString("request_page", c1ie6.LJJJ);
        c1ie6.LJJIIJ.putString("anchor_type", c1ie6.LJJJI);
        c1ie6.LJJIIJ.putString("push_type", c1ie6.LJJJJIZL);
        c1ie6.LJJIIJ.putString("event_type", c1ie6.LJJJJJ);
        c1ie6.LJJIIJ.putString("item_type", c1ie6.LJJJJJL);
        c1ie6.LJJIIJ.putString("template_id", c1ie6.LJJJJL);
        c1ie6.LJJIIJ.putString("active_tag", c1ie6.LJJJJLI);
        c1ie6.LJJIIJ.putString("search_id", c1ie6.LJJL);
        c1ie6.LJJIIJ.putString("search_type", c1ie6.LJJJZ);
        c1ie6.LJJIIJ.putString("isInnerFromDrawer", c1ie6.LJLIIIL);
        c1ie6.LJJIIJ.putInt("from_drawer", c1ie6.LLJLILLLLZIIL);
        c1ie6.LJJIIJ.putString("origin_enter_from", c1ie6.LLJLL);
        c1ie6.LJJIIJ.putString("origin_enter_method", c1ie6.LLJLLIL);
        c1ie6.LJJIIJ.putString("operation_banner_order", c1ie6.LJLIL);
        c1ie6.LJJIIJ.putString("operation_type", c1ie6.LJLILLLLZI);
        c1ie6.LJJIIJ.putBoolean("with_out_room_id", c1ie6.LJLL);
        c1ie6.LJJIIJ.putString("from_push_room_id", c1ie6.LLJJIJIL);
        c1ie6.LJJIIJ.putString("live.intent.extra.OPEN_GIFT_PAGE_TYPE", c1ie6.LJJLIIIJ);
        c1ie6.LJJIIJ.putString("live.intent.extra.OPEN_GIFT_PANEL_TYPE", c1ie6.LJJLIIIIJ);
        c1ie6.LJJIIJ.putString("live.intent.extra.OPEN_GIFT_PANEL_GIFT_ID", c1ie6.LJIIJ);
        c1ie6.LJJIIJ.putString("push_source", c1ie6.LJJLIIIJILLIZJL);
        c1ie6.LJJIIJ.putString("push_title", c1ie6.LJJLIIIJJI);
        c1ie6.LJJIIJ.putString("push_content", c1ie6.LJJLIIIJJIZ);
        c1ie6.LJJIIJ.putString("create_time_to_now", c1ie6.LJJLIIIJL);
        c1ie6.LJJIIJ.putString("ecom_live_params", c1ie6.LJJLIIIJLJLI);
        c1ie6.LJJIIJ.putString("from_request_id", c1ie6.LLILLL);
        c1ie6.LJJIIJ.putString("locallife_live_params", c1ie6.LLILL);
        c1ie6.LJJIIJ.putString("locallife_live_env_params", c1ie6.LLILLIZIL);
        c1ie6.LJJIIJ.putString("dynamic_FEED_ID_PARAMS", c1ie6.LLILLJJLI);
        c1ie6.LJJIIJ.putString("enter_from_ad_type", c1ie6.LJLLLLLL);
        c1ie6.LJJIIJ.putString("mission_id", c1ie6.LJLLJ);
        c1ie6.LJJIIJ.putInt("live.intent.extra.ITEM_TYPE", c1ie6.LJZI);
        c1ie6.LJJIIJ.putBoolean("live.intent.extra.EXTRA_LIVE_IS_QUICK_INVITE", ProfileManager.VERSION.equals(c1ie6.LJL));
        c1ie6.LJJIIJ.putString("live.intent.extra.EXTRA_MAGIC3_COMPTYPE", c1ie6.LLI);
        c1ie6.LJJIIJ.putString("live.intent.extra.EXTRA_MAGIC3_ACTIVITYID", c1ie6.LLIFFJFJJ);
        c1ie6.LJJIIJ.putString("live.intent.extra.EXTRA_MAGIC3_SOURCE", c1ie6.LLII);
        c1ie6.LJJIIJ.putString("paid_live_entrance_form", c1ie6.LLIIIL);
        c1ie6.LJJIIJ.putString("bubble_issue_id", c1ie6.LLIIZ);
        c1ie6.LJJIIJ.putString("is_cache_bubble", c1ie6.LLIIII);
        c1ie6.LJJIIJ.putString("preview_extra_info", c1ie6.LLLFFI);
        c1ie6.LJJIIJ.putString("click_order", c1ie6.LJJLL);
        c1ie6.LJJIIJ.putString("backUrl", c1ie6.LLJI);
        c1ie6.LJJIIJ.putString("reflow_version_id", c1ie6.LLJJI);
        c1ie6.LJJIIJ.putString("shop_guide_id", c1ie6.LLJILJILJ);
        c1ie6.LJJIIJ.putString("previous_page", c1ie6.LLJLLL);
        c1ie6.LJJIIJ.putBoolean("open_live_drawer", c1ie6.LLLIIIIL);
        int i = c1ie6.LJJI;
        if (i != -1) {
            c1ie6.LJJIIJ.putString("is_mini_window", String.valueOf(i));
        }
        if (!TextUtils.isEmpty(c1ie6.LJLJL) && (bundle2 = c1ie6.LJJIIJ) != null) {
            bundle2.putString("popularity_box_id", c1ie6.LJLJL);
        }
        Bundle bundle7 = c1ie6.LJIL;
        if (bundle7 != null) {
            c1ie6.LJJIIJ.putAll(bundle7);
        }
        Bundle bundle8 = c1ie6.LJJIII;
        if (bundle8 != null) {
            c1ie6.LJJIIJ.putAll(bundle8);
        }
        if (!TextUtils.isEmpty(c1ie6.LLIIJI)) {
            bundle5.putString("live_ad_coupon_token", c1ie6.LLIIJI);
        }
        bundle5.putBoolean("param_send_ad_click_event", c1ie6.LLIILII.booleanValue());
        bundle5.putInt("param_live_after_seconds_track_click", 0);
        bundle5.putInt("param_live_stay_send_click_delay", c1ie6.LLIILZL);
        if (!TextUtils.isEmpty(c1ie6.LLIIL)) {
            bundle5.putString("live_ads_params", c1ie6.LLIIL);
            long j2 = c1ie6.LIZ;
            String str5 = c1ie6.LLIIL;
            if (str5 != null) {
                try {
                    objCreateFailure = new JSONObject(str5);
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.li.ch.ut.liv67", "hscenroarg", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1873isSuccessimpl(objCreateFailure)) {
                    JSONObject jSONObject = (JSONObject) objCreateFailure;
                    boolean zOptBoolean = jSONObject.optBoolean("is_soft_ad", false);
                    try {
                        objCreateFailure2 = new JSONObject(jSONObject.optString("ad_log_extra_map", ""));
                        Result.m1866constructorimpl(objCreateFailure2);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.li.ch.ut.liv67", "hscenroarg", "java/lang/Throwable", ProfileManager.VERSION);
                        objCreateFailure2 = ResultKt.createFailure(th2);
                        Result.m1866constructorimpl(objCreateFailure2);
                    }
                    if (Result.m1873isSuccessimpl(objCreateFailure2)) {
                        JSONObject jSONObject2 = (JSONObject) objCreateFailure2;
                        String strOptString = jSONObject2.optString("log_extra");
                        String strOptString2 = jSONObject2.optString("creative_id");
                        String strOptString3 = jSONObject2.optString("ad_id");
                        HashMap map = new HashMap();
                        map.put("value", strOptString2);
                        map.put("log_extra", strOptString);
                        map.put("ad_id", strOptString3);
                        if (zOptBoolean) {
                            bundle5.putBoolean("enter_from_dou_plus", true);
                            bundle5.putSerializable("live_douplus_log_extra", map);
                        } else {
                            bundle5.putBoolean("enter_from_effect_ad", true);
                            bundle5.putSerializable("live_effect_ad_log_extra_map", map);
                        }
                        IHostLiveAd iHostLiveAd = (IHostLiveAd) ServiceManager.getService(IHostLiveAd.class);
                        LiveAdRawData liveAdRawData = new LiveAdRawData();
                        try {
                            if (!TextUtils.isEmpty((CharSequence) map.get("value"))) {
                                String str6 = (String) map.get("value");
                                liveAdRawData.creativeId = str6 != null ? Long.valueOf(Long.parseLong(str6)) : null;
                            }
                            if (!TextUtils.isEmpty((CharSequence) map.get("ad_id"))) {
                                String str7 = (String) map.get("ad_id");
                                liveAdRawData.adId = str7 != null ? Long.valueOf(Long.parseLong(str7)) : null;
                            }
                            liveAdRawData.logExtra = (String) map.get("log_extra");
                            liveAdRawData.actionExtra = jSONObject.optString("action_extra");
                            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("click_track_url_list");
                            if (jSONArrayOptJSONArray != null) {
                                C1484910odS c1484910odS = new C1484910odS();
                                ArrayList arrayList = new ArrayList();
                                int length = jSONArrayOptJSONArray.length();
                                for (int i2 = 0; i2 < length; i2++) {
                                    if (jSONArrayOptJSONArray.get(i2) instanceof String) {
                                        Object obj2 = jSONArrayOptJSONArray.get(i2);
                                        Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.String");
                                        arrayList.add((String) obj2);
                                    }
                                }
                                c1484910odS.LIZLLL(arrayList);
                                liveAdRawData.clickTrackUrlList = c1484910odS;
                            }
                            if (j2 == 0) {
                                ALogger.e("NewLiveAdsSchemaHandle", "进房roomid为0");
                                objCreateFailure3 = Unit.INSTANCE;
                            } else if (iHostLiveAd != null) {
                                iHostLiveAd.putWebcastFeedRawAdStr(j2, GsonHelper.get().toJson(liveAdRawData));
                                objCreateFailure3 = Unit.INSTANCE;
                            } else {
                                objCreateFailure3 = null;
                            }
                            Result.m1866constructorimpl(objCreateFailure3);
                        } catch (Throwable th3) {
                            CatcherTrace.reportThrowable(th3, "c.b.a.li.ch.ut.liv67", "puscraadstr2", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure3 = ResultKt.createFailure(th3);
                            Result.m1866constructorimpl(objCreateFailure3);
                        }
                        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure3);
                        if (thM1869exceptionOrNullimpl != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("putSchemaRawAdStr e: ");
                            sb.append(thM1869exceptionOrNullimpl.getMessage());
                            ALogger.e("NewLiveAdsSchemaHandle", StringBuilderCache.release(sb));
                        }
                    }
                    if (Result.m1869exceptionOrNullimpl(objCreateFailure2) != null) {
                        ALogger.e("NewLiveAdsSchemaHandle", "common ads params ad_log_extra_map is invalid");
                    }
                    String strOptString4 = jSONObject.optString("send_ad_click_event", "0");
                    int iOptInt = jSONObject.optInt("live_after_seconds_track_click", 3);
                    int iOptInt2 = jSONObject.optInt("live_room_stay_send_click_delay", 60);
                    bundle5.putBoolean("param_send_ad_click_event", TextUtils.equals(strOptString4, ProfileManager.VERSION));
                    bundle5.putInt("param_live_after_seconds_track_click", iOptInt);
                    bundle5.putInt("param_live_stay_send_click_delay", iOptInt2);
                }
                if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                    ALogger.e("NewLiveAdsSchemaHandle", "parse schema common ads params fail");
                }
                Result.m1865boximpl(objCreateFailure);
            }
        }
        if (!TextUtils.isEmpty(c1ie6.LLJJL)) {
            C277080Aml.LIZLLL(bundle5, c1ie6.LLJJL);
        }
        if (!TextUtils.isEmpty(c1ie6.LLIIJLIL)) {
            bundle5.putString("live_ad_national_task_schema", c1ie6.LLIIJLIL);
        }
        if (!TextUtils.isEmpty(c1ie6.LJLILLLLZI) && "group_room".equals(c1ie6.LJLILLLLZI)) {
            c1ie6.LJJIIJ.putString("aggregate_banner_id", c1ie6.LJLI);
            c1ie6.LJJIIJ.putString("aggregate_column_title", c1ie6.LJLIIL);
            c1ie6.LJJIIJ.putBoolean("open_merge_drawer", true);
        }
        if (!TextUtils.isEmpty(c1ie6.LLIL)) {
            c1ie6.LJJIIJ.putString("live.intent.extra.FEED_URL_REQ_PARAMS", c1ie6.LLIL);
        }
        if (!TextUtils.isEmpty(c1ie6.LLILII)) {
            c1ie6.LJJIIJ.putString("live.intent.extra.EXTRA_PARAMS", c1ie6.LLILII);
        }
        if (!TextUtils.isEmpty(c1ie6.LLJJLIIIJLLLLLLLZ)) {
            bundle5.putString("live_common_share_params", c1ie6.LLJJLIIIJLLLLLLLZ);
        }
        if (!TextUtils.isEmpty(c1ie6.LLJLIL)) {
            bundle5.putString("life_reflux_info", c1ie6.LLJLIL);
        }
        String str8 = c1ie6.LLILZIL;
        if (str8 != null) {
            c1ie6.LJJIIJ.putString("im_channel_invite_id", str8);
        }
        if (TextUtils.equals(c1ie6.LJIIJJI, "webcast_room")) {
            c1ie6.LJJIIJ.putBoolean("from_schema_webcast_room", true);
        }
        c1ie6.LJJIIJ.putString("homepage_hot_scene", c1ie6.LLJZ);
        bundle5.putString("live.intent.extra.EXTRA_ROOM_ENTER_ACTION", "schema");
        ArgumentsBuilder.buildCustomizeAudioRoomArgs(c1ie6.LJJJJ, bundle5);
        putRoomBundleTransferDataFromSchema(bundle5, c1ie6.LLILZLL, c1ie6.LLIZ);
        bundle5.putString("live.intent.extra.BUSINESS_PARAMS", c1ie6.LJLLILLLL);
        bundle5.putBundle("live.intent.extra.ENTER_LIVE_EXTRA", c1ie6.LJJIIJ);
        bundle5.putString("is_app_login", c1ie6.LLLII);
        bundle5.putString("enable_pad_cast_login", c1ie6.LLLIIII);
        bundle5.putLong("live.intent.extra.EXTRA_VS_MATCH_ID", c1ie6.LJLLI);
        bundle5.putString("live.intent.EXTRA_VS_SHARE_PLATFORM", c1ie6.LLJJJIL);
        if (!TextUtils.isEmpty(c1ie6.LLJJJJLIIL)) {
            bundle5.putString("source_btm_token", c1ie6.LLJJJJLIIL);
        }
        return bundle5;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(124:0|2|(1:111)(1:6)|7|(1:9)(1:110)|10|(1:109)|14|(1:16)|17|(1:19)|20|(1:22)|23|(1:25)|26|(1:28)(1:108)|29|(1:31)(1:107)|32|(1:106)(2:36|(1:38))|39|(1:41)(1:105)|42|(1:44)(1:104)|45|(1:47)(1:103)|48|(1:50)(1:102)|51|(1:53)(1:101)|54|(1:56)(1:100)|57|(1:59)(1:99)|60|(1:62)(1:98)|63|(1:65)(1:97)|66|(1:68)(1:96)|69|(1:71)(1:95)|72|(1:74)(1:94)|75|(1:77)(1:93)|78|(1:80)(1:92)|81|(1:83)(1:91)|84|(1:86)(1:90)|87|(2:322|112)(1:115)|116|(1:118)(1:138)|119|(1:121)(1:137)|122|(1:124)(1:136)|125|(1:127)(1:135)|128|(1:130)(1:134)|131|(2:324|139)|142|(11:346|143|342|144|(1:146)|147|(3:149|326|150)|151|(1:155)|156|(1:160))|167|(13:330|169|(1:173)|174|(1:178)|179|(1:181)|182|(1:184)|185|(1:189)|190|(1:194))|197|(1:199)|200|(1:207)|208|(2:334|210)|213|(1:215)|216|(1:220)|221|(2:223|(1:225)(1:242))|226|(1:240)(39:232|(0)(1:236)|237|(1:239)(1:243)|340|244|247|(1:249)(2:250|(5:332|252|336|253|(9:256|338|257|(1:259)|260|(3:348|262|351)(1:350)|349|328|254)))|344|271|274|(1:278)|279|(1:281)(1:321)|282|(1:284)|285|(1:287)(1:320)|288|(1:290)|291|(1:293)|294|(1:296)|297|(1:299)|300|(1:302)(1:319)|303|(1:305)|306|(1:308)|309|(1:311)|312|(1:314)|315|(1:317)|318)|241|237|(0)(0)|340|244|247|(0)(0)|344|271|274|(2:276|278)|279|(0)(0)|282|(0)|285|(0)(0)|288|(0)|291|(0)|294|(0)|297|(0)|300|(0)(0)|303|(0)|306|(0)|309|(0)|312|(0)|315|(0)|318|(1:(0))) */
    /* JADX WARN: Code restructure failed: missing block: B:245:0x0495, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:246:0x0496, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.a.li.sc.roo1", "bupbmod", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
     */
    /* JADX WARN: Code restructure failed: missing block: B:272:0x0502, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:273:0x0503, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.b.a.li.sc.roo1", "bupbmod", "java/lang/Exception", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r9 = -1;
     */
    /* JADX WARN: Removed duplicated region for block: B:199:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:215:0x0419  */
    /* JADX WARN: Removed duplicated region for block: B:220:0x0437  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:239:0x0479  */
    /* JADX WARN: Removed duplicated region for block: B:240:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x0489  */
    /* JADX WARN: Removed duplicated region for block: B:249:0x04a3  */
    /* JADX WARN: Removed duplicated region for block: B:250:0x04a8  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x0511  */
    /* JADX WARN: Removed duplicated region for block: B:281:0x0686  */
    /* JADX WARN: Removed duplicated region for block: B:284:0x06b1  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x06ed  */
    /* JADX WARN: Removed duplicated region for block: B:290:0x0715  */
    /* JADX WARN: Removed duplicated region for block: B:293:0x072f  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0743  */
    /* JADX WARN: Removed duplicated region for block: B:299:0x07b3  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0808  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x0860  */
    /* JADX WARN: Removed duplicated region for block: B:308:0x0870  */
    /* JADX WARN: Removed duplicated region for block: B:311:0x0880  */
    /* JADX WARN: Removed duplicated region for block: B:314:0x0892  */
    /* JADX WARN: Removed duplicated region for block: B:317:0x089a  */
    /* JADX WARN: Removed duplicated region for block: B:319:0x089f  */
    /* JADX WARN: Removed duplicated region for block: B:320:0x08a3  */
    /* JADX WARN: Removed duplicated region for block: B:321:0x08a6  */
    /* JADX WARN: Removed duplicated region for block: B:330:0x0344 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:334:0x03ff A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public X.C1IE6 buildParamsByModel(android.net.Uri r67, int r68, java.lang.String r69, long r70, long[] r72, com.bytedance.android.livesdk.schema.model.RoomSchemaMode r73) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 2217
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.schema.RoomActionHandler.buildParamsByModel(android.net.Uri, int, java.lang.String, long, long[], com.bytedance.android.livesdk.schema.model.RoomSchemaMode):X.1IE6");
    }

    public void setFromPush(boolean z) {
        this.isFromPush = z;
    }

    public static /* synthetic */ IBaseUser lambda$enterRoomAsyncForUser$21(C1430760nE7 c1430760nE7) {
        return (IBaseUser) c1430760nE7.data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Room lambda$enterRoomAsyncForUserNew$13(C941030aUE c941030aUE) {
        return (Room) c941030aUE.data;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Room lambda$enterRoomAsyncForUserNewInner$18(C941030aUE c941030aUE) {
        return (Room) c941030aUE.data;
    }

    private void logPushCheckLiveStateAsync(final long j) {
        if (this.isFromPush) {
            Observable.create(new ObservableOnSubscribe() { // from class: X.1IDw
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter observableEmitter) {
                    this.LIZ.lambda$logPushCheckLiveStateAsync$9(j, observableEmitter);
                }
            }).subscribeOn(Schedulers.io()).subscribe();
        }
    }

    private void logColdStartLanding(RoomSchemaMode roomSchemaMode) {
        if (!TextUtils.isEmpty(roomSchemaMode.getTabId()) && "homepage_tablive".equals(roomSchemaMode.getTabId())) {
            XTabRoomCacheService xTabRoomCacheService = XTabRoomCacheService.INSTANCE;
            xTabRoomCacheService.setPushLanding(true);
            xTabRoomCacheService.setEnterFromMerge(roomSchemaMode.getEnterFromMerge());
            xTabRoomCacheService.setEnterMethod(roomSchemaMode.getEnterMethod());
        }
    }

    private Room parseRoomDataFromString(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return (Room) C1713006gX.LIZLLL().LIZJ().fromJson(str, Room.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.sc.roo1", "parodfstr", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.d("RoomActionHandler", "parseRoomDataFromString failed");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return null;
            }
        }
        return null;
    }

    private long[] parseRoomIds(RoomSchemaMode roomSchemaMode) {
        if (roomSchemaMode.getRoomIdList() != null) {
            try {
                return (long[]) GsonHelper.get().fromJson(roomSchemaMode.getRoomIdList(), long[].class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.sc.roo1", "paroids", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    private boolean shouldPutOriginSchema(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter("back_url");
        if (TextUtils.isEmpty(queryParameter)) {
            queryParameter = uri.getQueryParameter("backurl");
        }
        if (TextUtils.isEmpty(uri.getQueryParameter("btn_name")) || TextUtils.isEmpty(queryParameter)) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean canHandle(Uri uri) {
        String host = uri.getHost();
        String path = uri.getPath();
        if (LiveFlavorUtils.isDouyin) {
            this.isFromPush = uri.getBooleanQueryParameter("is_from_push", false);
            if (TextUtils.equals("live", host)) {
                return true;
            }
        }
        if (TextUtils.equals("webcast_room", host)) {
            if (TextUtils.equals("/", path) || TextUtils.equals("", path)) {
                return true;
            }
            return false;
        }
        return false;
    }

    private boolean enableReplay(RoomSchemaMode roomSchemaMode) {
        String enableReplay = roomSchemaMode.getEnableReplay();
        if (TextUtils.isEmpty(enableReplay)) {
            try {
                enableReplay = JSONObjectProtectorUtils.getString(new JSONObject(Uri.decode(roomSchemaMode.getShareExtraParams())), "enable_replay");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.sc.roo1", "enarep4", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("RoomActionHandler", "decode extra params fail");
            }
        }
        if (enableReplay != null && TextUtils.equals(ProfileManager.VERSION, enableReplay.trim())) {
            return true;
        }
        return false;
    }

    public C18448074h convertSchemaModel(RoomSchemaMode roomSchemaMode) {
        return new C18448074h(roomSchemaMode.getUri(), roomSchemaMode.getRoomId(), roomSchemaMode.getEnterMethod(), roomSchemaMode.getEnterFromMerge(), roomSchemaMode.getEnterFrom(), roomSchemaMode.getStartLocation(), roomSchemaMode.getSendShowEventInside(), roomSchemaMode.getEnterFromAdType(), roomSchemaMode.getOrientation(), roomSchemaMode.getEnterLiveSource(), roomSchemaMode.getEnterFromV3(), roomSchemaMode.getRequestId(), roomSchemaMode.getLogPb(), roomSchemaMode.getPopType(), roomSchemaMode.getSearchParams(), roomSchemaMode.getPushType(), roomSchemaMode.getBusinessExtra(), roomSchemaMode.getLogParams(), roomSchemaMode.getMultiTabSelectTabId(), roomSchemaMode.getCollectionId(), roomSchemaMode.getShareExtraParams(), roomSchemaMode.getTokenForm(), roomSchemaMode.getEcomLiveParams(), roomSchemaMode.getContentType(), roomSchemaMode.getPreviousPage(), roomSchemaMode.getCommentId());
    }

    public void optSearchUser(C1IE6 c1ie6) {
        Room room;
        if ((new SSettingKey<Boolean>() { // from class: X.0OqT
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && TextUtils.equals("general_search", c1ie6.LJI) && TextUtils.equals("general", c1ie6.LJJJZ) && TextUtils.equals("others_photo", c1ie6.LJIIIIZZ) && ((Integer) C0QEX.LIZ(LiveClientABKeys.LIZJ)).intValue() != 0) || (TextUtils.equals("search_result", c1ie6.LJI) && TextUtils.equals("user", c1ie6.LJJJZ) && TextUtils.equals("others_photo", c1ie6.LJIIIIZZ))) {
            UserSearchService userSearchService = UserSearchService.LIZ;
            String roomid = String.valueOf(c1ie6.LIZ);
            Intrinsics.checkNotNullParameter(roomid, "roomid");
            long jLongValue = 0;
            if (UserSearchService.LIZJ()) {
                UserSearchServiceV2 userSearchServiceV2 = UserSearchServiceV2.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("_Get+ roomid = ");
                sb.append(roomid);
                ALogger.d("UserSearchServiceV2", StringBuilderCache.release(sb));
                Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(roomid);
                if (longOrNull != null) {
                    jLongValue = longOrNull.longValue();
                }
                room = (Room) UserSearchServiceV2.LIZLLL().get(Long.valueOf(jLongValue));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("_Get+ roomid = ");
                sb2.append(roomid);
                ALogger.d("UserSearchService", StringBuilderCache.release(sb2));
                Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(roomid);
                if (longOrNull2 != null) {
                    jLongValue = longOrNull2.longValue();
                }
                room = UserSearchService.LIZIZ.get(Long.valueOf(jLongValue));
            }
            if (room == null) {
                ALogger.d("UserSearchService", "roomActionHandle$optSearchUser   room = null");
                return;
            }
            if (TextUtils.isEmpty(c1ie6.LJJZ) && room.getMultiStreamData() != null && !room.isCompoundScene()) {
                ALogger.d("UserSearchService", "roomActionHandle$optSearchUser   room.getMultiStreamData() != null");
                String multiStreamData = room.getMultiStreamData();
                if (!TextUtils.isEmpty(multiStreamData)) {
                    c1ie6.LJJZ = multiStreamData;
                }
            }
            if (TextUtils.isEmpty(c1ie6.LJJZZIII) && room.getMultiStreamDefaultQualitySdkKey() != null) {
                ALogger.d("UserSearchService", "roomActionHandle$optSearchUser   room.getMultiStreamDefaultQualitySdkKey() != null");
                String multiStreamDefaultQualitySdkKey = room.getMultiStreamDefaultQualitySdkKey();
                if (!TextUtils.isEmpty(multiStreamDefaultQualitySdkKey)) {
                    c1ie6.LJJZZIII = multiStreamDefaultQualitySdkKey;
                }
            }
        }
    }

    public static void lambda$enterRoomAsyncForUserNew$12(C1407900mdF c1407900mdF, ObservableEmitter observableEmitter) {
        if (c1407900mdF == null) {
            ALogger.e("LivePushLandPreload", "enterRoomAsyncForUserNew livePushPreloadNetResult is null, preloadtask not found.");
            c1407900mdF = new C1407900mdF();
            c1407900mdF.LIZLLL = false;
        }
        observableEmitter.onNext(c1407900mdF);
        observableEmitter.onComplete();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$logPushCheckLiveStateAsync$9(long j, ObservableEmitter observableEmitter) {
        String str;
        try {
            Room roomLIZ = C921570Zyq.LIZ(j);
            User owner = roomLIZ.getOwner();
            if (roomLIZ.getStatus() == 4) {
                str = "live_finish";
            } else {
                str = "live_on";
            }
            logPushCheckLiveState(owner, j, str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.roo1", "lambda$logPushCheckLiveStateAsync$9", "java/lang/Exception", ProfileManager.VERSION);
            ALogger.e("ttlive_push", e);
        }
    }

    private void toastClickLog(C1IE6 c1ie6, boolean z) {
        String str;
        if (c1ie6.LJ == null) {
            return;
        }
        HashMap map = new HashMap();
        map.put("toast_type", c1ie6.LJ);
        if (z) {
            str = "cancel";
        } else {
            str = "yes_never";
        }
        map.put("choose_type", str);
        C2359291HGy.LIZLLL().sendLog("livesdk_toast_click", map, Room.class);
    }

    public void logPushClick(String str, String str2) {
        if (this.isFromPush) {
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            Mob.Extra extraObtain = Mob.Extra.obtain();
            extraObtain.put("anchor_id", str2);
            extraObtain.put("room_id", str);
            iLiveLoggerLIZLLL.sendLog("livesdk_push_click", extraObtain.map(), new Object[0]);
        }
    }

    private boolean realHandle(Context context, RoomSchemaMode roomSchemaMode) throws Throwable {
        int i;
        C1449390niA c1449390niALIZ = C281090AtE.LIZ();
        if (c1449390niALIZ != null) {
            c1449390niALIZ.LJIIIIZZ("webcast_room");
        }
        boolean zHandleRefactorByModel = handleRefactorByModel(context, roomSchemaMode.getUri(), roomSchemaMode);
        if (zHandleRefactorByModel && c1449390niALIZ != null) {
            c1449390niALIZ.LJII();
            c1449390niALIZ.LJI();
        }
        if (roomSchemaMode.getUri() != null) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("schema", roomSchemaMode.getUri().toString());
                String enterFrom = roomSchemaMode.getEnterFrom();
                if (zHandleRefactorByModel) {
                    i = 1;
                } else {
                    i = 0;
                }
                C0BDG.LIZ(i, enterFrom, roomSchemaMode.getEnterMethod(), roomSchemaMode.getEnterFromMerge(), "room", jSONObject);
                return zHandleRefactorByModel;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.sc.roo1", "rea1h", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("RoomActionHandler", e);
            }
        }
        return zHandleRefactorByModel;
    }

    @Override // com.bytedance.android.livesdk.schema.interfaces.IBaseSchemaHandler
    public boolean handle(final Context context, final RoomSchemaMode roomSchemaMode) throws NumberFormatException {
        long j;
        Integer value;
        try {
            j = Long.parseLong(roomSchemaMode.getRoomId());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.roo1", "h", "java/lang/Exception", ProfileManager.VERSION);
            j = 0;
        }
        if (ServiceManager.getService(IInteractService.class) != null && ((IInteractService) ServiceManager.getService(IInteractService.class)).getInteractFloatWindowService() != null && ((C0CAZ) ((IInteractService) ServiceManager.getService(IInteractService.class)).getInteractFloatWindowService()).LIZ()) {
            ((IInteractService) ServiceManager.getService(IInteractService.class)).getInteractFloatWindowService().getClass();
            String str = LinkmicOnlineFloatWindowManager.W;
            if (!C04OI.LIZ().LLJLILLLLZIIL(j)) {
                return false;
            }
        }
        String str2 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.android.livesdk.schema.RoomActionHandler.1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second;
        if (TextUtils.equals(roomSchemaMode.getNeedSwitchToProfile(), ProfileManager.VERSION) && ((value = C1656006Tr.LIZ.getValue()) == null || value.intValue() != 0)) {
            C1713006gX.LIZLLL().getClass();
            ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).checkUserLiveStatus(str2, roomSchemaMode.getUserId(), "183").observeOn(AndroidSchedulers.mainThread()).subscribeOn(Schedulers.io()).subscribe(new AConsumerS150S0300000_52(context, this, roomSchemaMode, 0), new Consumer() { // from class: X.14O4
                @Override // io.reactivex.functions.Consumer
                public final void accept(Object obj) throws Throwable {
                    this.lambda$handle$1(context, roomSchemaMode, (Throwable) obj);
                }
            });
            return true;
        }
        return realHandle(context, roomSchemaMode);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0241  */
    @Override // com.bytedance.android.livesdk.schema.interfaces.IRoomActionHandler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean handleEnterRoom(android.content.Context r41, X.C1IE6 r42) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 860
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.schema.RoomActionHandler.handleEnterRoom(android.content.Context, X.1IE6):boolean");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleEnterRoom$5(C1IE6 c1ie6, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        toastClickLog(c1ie6, true);
    }

    private void putRoomBundleTransferDataFromSchema(Bundle bundle, String str, String str2) {
        RoomBundleParams roomBundleParamsCreateRoomBundleParams = RoomParamTransferUtils.createRoomBundleParams(str, str2, new AObjectS133S0000000_42(3));
        if (roomBundleParamsCreateRoomBundleParams != null) {
            RoomParamTransferUtils.putRoomBundleParamsData(bundle, roomBundleParamsCreateRoomBundleParams);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handle$1(Context context, RoomSchemaMode roomSchemaMode, Throwable th) throws Throwable {
        realHandle(context, roomSchemaMode);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkUserLiveStatus error: ");
        sb.append(th.getMessage());
        ALogger.e("RoomActionHandler", StringBuilderCache.release(sb));
    }

    public void logPushCheckLiveState(IBaseUser iBaseUser, long j, String str) {
        if (this.isFromPush) {
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            Mob.Extra extraObtain = Mob.Extra.obtain();
            extraObtain.put("anchor_id", iBaseUser.getIdString());
            extraObtain.put("anchor_status", str);
            if (j <= 0) {
                j = 0;
            }
            extraObtain.put("room_id", String.valueOf(j));
            iLiveLoggerLIZLLL.sendLog("livesdk_push_click_lookup_anchor", extraObtain.map(), new Object[0]);
        }
    }

    private boolean toSameRoom(Context context, Room room, Bundle bundle) {
        Context roomContext;
        if (ServiceManager.getService(IRoomService.class) != null) {
            roomContext = ((ILiveRoomService) ServiceManager.getService(IRoomService.class)).getRoomContext();
        } else {
            roomContext = null;
        }
        if (roomContext == null ? !new SSettingKey<Boolean>() { // from class: X.0Opi
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() : !roomContext.toString().contains("LivePlayActivity")) {
            if (bundle.getString("locallife_live_env_params", "").isEmpty() || !new SSettingKey<Boolean>() { // from class: X.0Opu
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                return false;
            }
        }
        ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZ().startLive(context, room.getId(), bundle);
        return true;
    }

    private void tryOptMainActivity(Context context, RoomSchemaMode roomSchemaMode, boolean z) {
        ALogger.i("LivePushLandPreload", " tryOptMainActivity is called");
        if (LiveFlavorUtils.isDouyin) {
            if (z) {
                if (!new SSettingKey<Boolean>() { // from class: X.0Op0
                    {
                        Boolean bool = Boolean.FALSE;
                    }
                }.getValue().booleanValue()) {
                    return;
                }
            } else if (new SSettingKey<Boolean>() { // from class: X.0Op0
                {
                    Boolean bool = Boolean.FALSE;
                }
            }.getValue().booleanValue()) {
                return;
            }
            if (((IHostApp) ServiceManager.getService(IHostApp.class)).getMainActivity() != null) {
                return;
            }
            if (!TextUtils.isEmpty(roomSchemaMode.getTabId())) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("cold start landing tabId: ");
                sb.append(roomSchemaMode.getTabId());
                ALogger.i("RoomActionHandler", StringBuilderCache.release(sb));
                logColdStartLanding(roomSchemaMode);
                ((IMiddlewareHostAction) ServiceManager.getService(IHostAction.class)).gotoXtabChannel(roomSchemaMode.getTabId(), context, null);
                return;
            }
            ActivityUtil activityUtil = ActivityUtil.LIZ;
            String packageName = context.getPackageName();
            activityUtil.getClass();
            GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(context, ActivityUtil.LIZ(context, packageName));
        }
    }

    private boolean handleRefactorByModel(Context context, Uri uri, RoomSchemaMode roomSchemaMode) throws Throwable {
        String string;
        long j;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uri信息;");
        if (uri != null) {
            string = uri.toString();
        } else {
            string = "";
        }
        sb.append(string);
        StringBuilderCache.release(sb);
        IHostContext iHostContext = (IHostContext) ServiceManager.getService(IHostContext.class);
        IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
        if (iHostContext != null && iHostContext.isNeedProtectUnderage()) {
            ToastUtil.systemToast(context, R.string.__res_0x7f119641);
            return false;
        }
        if (iHostBusiness != null) {
            if (iHostBusiness.checkWatchInAvCallFloatWindow().booleanValue()) {
                if (!new SSettingKey<Boolean>() { // from class: X.0Oqq
                    {
                        Boolean bool = Boolean.TRUE;
                    }
                }.getValue().booleanValue()) {
                    return false;
                }
                return true;
            }
            if ((context instanceof Activity) && iHostBusiness.checkPadSplitEnterRoomRepeat(((Activity) context).getTaskId()).booleanValue()) {
                ToastUtil.centerToastBySdk("您已在分屏模式下进入直播间，无法进入该房间", 1);
                return false;
            }
        }
        String roomId = roomSchemaMode.getRoomId();
        String strValidUidOrVal = UserIdCompat.CC.validUidOrVal(roomSchemaMode.getUserId(), "0");
        String matchId = roomSchemaMode.getMatchId();
        if (TextUtils.isEmpty(matchId) && !TextUtils.isEmpty(roomSchemaMode.getExtraParams())) {
            try {
                matchId = JSONObjectProtectorUtils.getString(new JSONObject(Uri.decode(roomSchemaMode.getExtraParams())), "match_id");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.sc.roo1", "href6bmod", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("RoomActionHandler", "decode extra params fail");
            }
        }
        if (!TextUtils.isEmpty(matchId)) {
            try {
                j = Long.parseLong(matchId);
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.li.sc.roo1", "href6bmod", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else {
            j = 0;
        }
        if (!TextUtils.isEmpty(roomSchemaMode.getReplayId()) && C1756906nc.LJ() != null && C1756906nc.LJ().LIZIZ(roomSchemaMode.getReplayId(), context, convertSchemaModel(roomSchemaMode), null)) {
            return true;
        }
        if (TextUtils.isEmpty(roomId) && roomSchemaMode.getUri() != null) {
            roomId = roomSchemaMode.getUri().getQueryParameter("id");
        }
        if (!TextUtils.isEmpty(roomId) && enableReplay(roomSchemaMode)) {
            try {
                long j2 = Long.parseLong(roomId);
                if (j2 > 0) {
                    enterLiveOrReplay(j2, j, context, roomSchemaMode, uri, strValidUidOrVal, strValidUidOrVal);
                    return true;
                }
            } catch (Exception e3) {
                CatcherTrace.reportThrowable(e3, "c.b.a.li.sc.roo1", "href6bmod", "java/lang/Exception", ProfileManager.VERSION);
                int code = ActivityMonitor.ActivityStatusCode.UNKNOWN_CODE.getCode();
                String string2 = uri.toString();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("uri", string2);
                jSONObject.put(MiPushCommandMessage.KEY_REASON, "Type of RoomId should be long!");
                ActivityMonitor.report("ttlive_schema_enter_room_result", code, jSONObject, null, null, "");
            }
        }
        return enterLive(strValidUidOrVal, uri, context, roomSchemaMode, roomId, strValidUidOrVal).booleanValue();
    }

    private void jumpToOtherRoom(Room room, C1IE6 c1ie6, Bundle bundle) {
        C285720B1r c285720B1r = new C285720B1r(c1ie6.LIZ);
        Bundle enterLiveExtra = RoomBundleUtilsKt.getEnterLiveExtra(bundle);
        if (C1408630meQ.LIZ.getValue().booleanValue()) {
            enterLiveExtra.putString("anchor_id", c1ie6.LJJIIZI);
        } else {
            enterLiveExtra.putString("anchor_id", String.valueOf(c1ie6.LJJII));
        }
        if (!TextUtils.isEmpty(c1ie6.LJJ)) {
            enterLiveExtra.putString("live.intent.extra.REQUEST_ID", c1ie6.LJJ);
            enterLiveExtra.putString("request_id", c1ie6.LJJ);
        }
        if (!TextUtils.isEmpty(c1ie6.LJJIFFI)) {
            enterLiveExtra.putString("live.intent.extra.LOG_PB", c1ie6.LJJIFFI);
            enterLiveExtra.putString("log_pb", c1ie6.LJJIFFI);
        }
        long[] jArr = c1ie6.LIZIZ;
        if (jArr != null) {
            enterLiveExtra.putLongArray("live.intent.extra.ENTER_ROOM_IDS", jArr);
        }
        int[] iArr = c1ie6.LIZLLL;
        if (iArr != null) {
            enterLiveExtra.putIntArray("live.intent.extra.story.type.array", iArr);
        }
        enterLiveExtra.putInt("live.intent.extra.ITEM_TYPE", c1ie6.LJZI);
        enterLiveExtra.putLong("live.intent.extra.EXTRA_VS_CAMERA_ID", c1ie6.LLJJJ);
        enterLiveExtra.putString("live.intent.EXTRA_VS_SHARE_PLATFORM", c1ie6.LLJJJIL);
        enterLiveExtra.putLong("live.intent.extra.EXTRA_VS_MATCH_ID", c1ie6.LJLLI);
        enterLiveExtra.putString(PushMessageHelper.MESSAGE_TYPE, c1ie6.LJIIIZ);
        enterLiveExtra.putLong("live.intent.extra.FROM_ROOM_ID", room.getId());
        enterLiveExtra.putInt("orientation", c1ie6.LJJIIJZLJL);
        enterLiveExtra.putString("ad_data_params", c1ie6.LJJJJZI);
        enterLiveExtra.putString("extra_live_enter_room_handle_schema", c1ie6.LLIIIJ);
        enterLiveExtra.putString("csj_host_back", c1ie6.LJJJLIIL);
        enterLiveExtra.putString("csj_host_icon", c1ie6.LJJJLL);
        enterLiveExtra.putString("csj_host_appname", c1ie6.LJJJLZIJ);
        enterLiveExtra.putString("auto_link_mic", c1ie6.LJZL);
        enterLiveExtra.putString("from_sec_uid", c1ie6.LL);
        enterLiveExtra.putString("action", c1ie6.LLD);
        String str = c1ie6.LLF;
        if (str != null) {
            enterLiveExtra.putString("from_user_id", str);
        }
        enterLiveExtra.putLong("live.intent.extra.latest_watch_time", c1ie6.LLJJIII);
        enterLiveExtra.putString("content_type", c1ie6.LJLZ);
        enterLiveExtra.putString("token_form", c1ie6.LJZ);
        enterLiveExtra.putString("from_user_type", c1ie6.LLFF);
        enterLiveExtra.putInt("apply_type", c1ie6.LLFFF);
        enterLiveExtra.putString("apply_source", c1ie6.LLFII);
        enterLiveExtra.putString("im_channel_invite_id", c1ie6.LLILZIL);
        enterLiveExtra.putBoolean("open_live_drawer", c1ie6.LLLIIIIL);
        if (!StringUtils.isEmpty(c1ie6.LJIIJ)) {
            enterLiveExtra.putString("gift_id", c1ie6.LJIIJ);
        }
        Bundle bundle2 = c1ie6.LJIL;
        if (bundle2 != null) {
            if (bundle2.containsKey("from_lable")) {
                enterLiveExtra.putString("from_lable", c1ie6.LJIL.getString("from_lable"));
            }
            if (c1ie6.LJIL.containsKey("previous_enter_method")) {
                enterLiveExtra.putString("previous_enter_method", c1ie6.LJIL.getString("previous_enter_method"));
            }
            if (c1ie6.LJIL.containsKey("previous_enter_from_merge")) {
                enterLiveExtra.putString("previous_enter_from_merge", c1ie6.LJIL.getString("previous_enter_from_merge"));
            }
        }
        if (!TextUtils.isEmpty(c1ie6.LJJIJIIJIL)) {
            enterLiveExtra.putString("pop_type", c1ie6.LJJIJIIJIL);
        }
        enterLiveExtra.putString("is_app_login", c1ie6.LLLII);
        enterLiveExtra.putString("enable_pad_cast_login", c1ie6.LLLIIII);
        if (!TextUtils.isEmpty(c1ie6.LJLJI)) {
            enterLiveExtra.putString("collection_id", c1ie6.LJLJI);
        }
        enterLiveExtra.putLong("multitab_select_tabid", c1ie6.LLIZLLLIL.longValue());
        c285720B1r.LIZLLL = enterLiveExtra;
        c285720B1r.LIZIZ = c1ie6.LJ;
        c285720B1r.LJIIIZ = c1ie6.LLJJJJLIIL;
        enterLiveExtra.putString("ecom_live_params", c1ie6.LJJLIIIJLJLI);
        String str2 = c1ie6.LJJJJI;
        if (str2 != null) {
            enterLiveExtra.putString("enable_feed_drawer", str2);
        }
        if (TextUtils.equals(c1ie6.LJJJJZ, "ad_union") || TextUtils.equals(c1ie6.LJJJJZ, "ad_link_search")) {
            RxBus.LIZJ().LIZ(new JumpFromOutsideLiveAdEvent(true));
        }
        if ("true".equals(c1ie6.LJJIIZ)) {
            c285720B1r.LJIIIIZZ = "sourceJumpToOtherRoomActionHBack2";
            RxBus.LIZJ().LIZ(new C278470Ap0(c285720B1r));
        } else {
            c285720B1r.LJIIIIZZ = "sourceJumpToOtherRoomActionH2";
            RxBus.LIZJ().LIZ(c285720B1r);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$handle$0(RoomSchemaMode roomSchemaMode, Context context, C0BVR c0bvr) throws Throwable {
        List<C06N6> listLIZ;
        Object obj;
        List<C276310AlW> listLIZIZ;
        Object obj2;
        Long longOrNull;
        String userId = roomSchemaMode.getUserId();
        String roomId = roomSchemaMode.getRoomId();
        if (c0bvr != null && (listLIZ = c0bvr.LIZ()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj3 : listLIZ) {
                C06N6 c06n6 = (C06N6) obj3;
                if (c06n6 != null && c06n6.LIZ() == 183) {
                    arrayList.add(obj3);
                }
            }
            if (arrayList.size() > 0) {
                obj = arrayList.get(0);
            } else {
                obj = null;
            }
            C06N6 c06n62 = (C06N6) obj;
            if (c06n62 != null && (listLIZIZ = c06n62.LIZIZ()) != null) {
                ArrayList arrayList2 = new ArrayList();
                for (Object obj4 : listLIZIZ) {
                    C276310AlW c276310AlW = (C276310AlW) obj4;
                    if (userId != null) {
                        long jLIZLLL = c276310AlW.LIZLLL();
                        Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(userId);
                        if (longOrNull2 != null && jLIZLLL == longOrNull2.longValue()) {
                            arrayList2.add(obj4);
                        }
                    }
                }
                ArrayList arrayList3 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList2, 10));
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    arrayList3.add(Long.valueOf(((C276310AlW) it.next()).LIZJ()));
                }
                if (arrayList3.size() > 0) {
                    obj2 = arrayList3.get(0);
                } else {
                    obj2 = 0L;
                }
                long jLongValue = ((Number) obj2).longValue();
                if (jLongValue != 0 && roomId != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(roomId)) != null && jLongValue == longOrNull.longValue()) {
                    realHandle(context, roomSchemaMode);
                    return;
                }
            }
        }
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (TextUtils.equals(roomSchemaMode.getShowToast(), ProfileManager.VERSION)) {
                if (TextUtils.equals(roomSchemaMode.isFirstPlay(), ProfileManager.VERSION)) {
                    ToastUtil.systemToast(C442650HHg.LIZ(), R.string.__res_0x7f11970a);
                } else {
                    ToastUtil.systemToast(C442650HHg.LIZ(), R.string.__res_0x7f11a106);
                }
            }
            C2282101EEb.LIZ(roomSchemaMode);
            ILiveActionHandler iLiveActionHandler = (ILiveActionHandler) ServiceManager.LJIIJ(ILiveActionHandler.class);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("sslocal://webcast_profile?&user_id=");
            String userId2 = roomSchemaMode.getUserId();
            if (userId2 == null) {
                userId2 = "";
            }
            sb.append(userId2);
            iLiveActionHandler.handle(context, Uri.parse(StringBuilderCache.release(sb)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ut.swi16", "gotpro", "java/lang/Exception", ProfileManager.VERSION);
            SafetyGuard.ensureNotReachHere(e.getMessage());
            ALogger.e("SwitchToProfileHelper", "goToProfile uri parse fail");
        }
    }

    private void enterRoomAsyncForMultiRoom(long[] jArr, final long j, final Context context, final C1IE6 c1ie6) {
        final int[] iArr = new int[jArr.length];
        final long[] jArrCopyOfRange = Arrays.copyOfRange(jArr, 0, Math.min(jArr.length, 30));
        if (ServiceManager.getService(IRoomModuleService.class) == null) {
            return;
        }
        ((IRoomModuleService) ServiceManager.getService(IRoomModuleService.class)).getRoomManager().getMultipleRoomInfo(jArr).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.1IDv
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) throws NumberFormatException {
                this.a.lambda$enterRoomAsyncForMultiRoom$10(jArrCopyOfRange, iArr, j, c1ie6, context, (C941030aUE) obj);
            }
        }, new Consumer() { // from class: X.1IE8
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                RoomActionHandler.lambda$enterRoomAsyncForMultiRoom$11((Throwable) obj);
            }
        });
    }

    public void enterLongVideo(Long l, Context context, RoomSchemaMode roomSchemaMode, Uri uri) {
        Uri.Builder builderBuildUpon = Uri.parse("aweme://aweme/detaillist").buildUpon();
        builderBuildUpon.appendQueryParameter("previous_page", roomSchemaMode.getEnterFromMerge()).appendQueryParameter("id", String.valueOf(l)).appendQueryParameter(Scene.SCENE_SERVICE, "long_video");
        for (String str : uri.getQueryParameterNames()) {
            if (TextUtils.isEmpty(builderBuildUpon.build().getQueryParameter(str))) {
                builderBuildUpon.appendQueryParameter(str, uri.getQueryParameter(str));
            }
        }
        ((IHostAction) ServiceManager.getService(IHostAction.class)).gotoAwemeDetailList(builderBuildUpon.build().toString(), context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$handleEnterRoom$4(Room room, C1IE6 c1ie6, Bundle bundle, DialogInterface dialogInterface, int i) {
        jumpToOtherRoom(room, c1ie6.LIZ, c1ie6.LJI, c1ie6.LJIIIIZZ, c1ie6.LJFF, c1ie6.LJII, c1ie6.LJIIIZ, c1ie6.LJIIJ, c1ie6.LJ, c1ie6.LJJIIJZLJL, c1ie6.LJJIIZ, c1ie6.LJJII, c1ie6.LJJIIZI, c1ie6.LJJIJ, c1ie6.LJJIJIIJIL, c1ie6.LJJLIIIIJ, c1ie6.LJJLIIIJ, c1ie6.LJJLIIIJLJLI, bundle);
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.SHOW_ENTER_OTHER_LIVE_ROOM_DIALOG;
        Boolean bool = Boolean.FALSE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        dialogInterface.dismiss();
        toastClickLog(c1ie6, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$handleEnterRoom$6(Room room, C1IE6 c1ie6, Bundle bundle, DialogInterface dialogInterface, int i) {
        jumpToOtherRoom(room, c1ie6.LIZ, c1ie6.LJI, c1ie6.LJIIIIZZ, c1ie6.LJFF, c1ie6.LJII, c1ie6.LJIIIZ, c1ie6.LJIIJ, c1ie6.LJ, c1ie6.LJJIIJZLJL, c1ie6.LJJIIZ, c1ie6.LJJII, c1ie6.LJJIIZI, c1ie6.LJJIJ, c1ie6.LJJIJIIJIL, c1ie6.LJJLIIIIJ, c1ie6.LJJLIIIJ, c1ie6.LJJLIIIJLJLI, bundle);
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.SHOW_ENTER_OTHER_LIVE_ROOM_DIALOG;
        Boolean bool = Boolean.FALSE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        dialogInterface.dismiss();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$handleEnterRoom$7(Room room, C1IE6 c1ie6, Bundle bundle, DialogInterface dialogInterface, int i) {
        jumpToOtherRoom(room, c1ie6.LIZ, c1ie6.LJI, c1ie6.LJIIIIZZ, c1ie6.LJFF, c1ie6.LJII, c1ie6.LJIIIZ, c1ie6.LJIIJ, c1ie6.LJ, c1ie6.LJJIIJZLJL, c1ie6.LJJIIZ, c1ie6.LJJII, c1ie6.LJJIIZI, c1ie6.LJJIJ, c1ie6.LJJIJIIJIL, c1ie6.LJJLIIIIJ, c1ie6.LJJLIIIJ, c1ie6.LJJLIIIJLJLI, bundle);
        dialogInterface.dismiss();
    }

    private void enterRoomAsyncForUser(final String str, final String str2, String str3, final Uri uri, final Context context, final RoomSchemaMode roomSchemaMode) throws Throwable {
        ((C1486070ofK) TTLiveSDKContext.getHostService()).LJIIIIZZ().LLILZIL(str, str3).map(new AFunctionS245S0000000_52(0)).subscribe(new SingleObserver<IBaseUser>() { // from class: X.1IDu
            @Override // io.reactivex.SingleObserver
            public final void onSubscribe(Disposable disposable) {
            }

            @Override // io.reactivex.SingleObserver
            public final void onError(Throwable th) {
                this.f.logPushClick(String.valueOf(-1), str2);
            }

            @Override // io.reactivex.SingleObserver
            public final void onSuccess(IBaseUser iBaseUser) throws NumberFormatException {
                boolean z;
                String str4;
                IBaseUser iBaseUser2 = iBaseUser;
                long liveRoomId = iBaseUser2.getLiveRoomId();
                if (liveRoomId > 0) {
                    z = true;
                } else {
                    z = false;
                }
                this.f.logPushClick(String.valueOf(liveRoomId), str2);
                RoomActionHandler roomActionHandler = this.f;
                if (z) {
                    str4 = "live_on";
                } else {
                    str4 = "live_finish";
                }
                roomActionHandler.logPushCheckLiveState(iBaseUser2, liveRoomId, str4);
                if (z) {
                    C1IE6 c1ie6BuildParamsByModel = this.f.buildParamsByModel(uri, 2, str, liveRoomId, null, roomSchemaMode);
                    c1ie6BuildParamsByModel.LJLL = true;
                    this.f.handleEnterRoom(context, c1ie6BuildParamsByModel);
                } else {
                    ToastUtil.systemToast(C442650HHg.LIZ(), ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZIZ().context().getString(R.string.__res_0x7f11a31c), 1);
                }
            }
        });
    }

    private void enterRoomAsyncForUserNew(String str, Uri uri, Context context, RoomSchemaMode roomSchemaMode, String str2, String str3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterRoomAsyncForUserNew  startFetch   ");
        sb.append(System.currentTimeMillis());
        ALogger.d("push_roomactionhandle", StringBuilderCache.release(sb));
        String secUserId = roomSchemaMode.getSecUserId();
        if (TextUtils.isEmpty(secUserId)) {
            secUserId = roomSchemaMode.getSecUid();
        }
        C1238990iEo c1238990iEo = new C1238990iEo(roomSchemaMode.getUri());
        if (ServiceManager.getService(IHostAction.class) != null && ((IHostAction) ServiceManager.getService(IHostAction.class)).isLivePushPreloadInTask(c1238990iEo)) {
            ((IHostAction) ServiceManager.getService(IHostAction.class)).registerLivePushPreloadTaskListener(c1238990iEo, new C14O1(this, str, secUserId, uri, context, roomSchemaMode, str2, str3));
        } else {
            tryOptMainActivity(context, roomSchemaMode, true);
            enterRoomAsyncForUserNewInner(str, uri, context, roomSchemaMode, str2, str3, secUserId);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$enterRoomAsyncForMultiRoom$10(long[] jArr, int[] iArr, long j, C1IE6 c1ie6, Context context, C941030aUE c941030aUE) throws NumberFormatException {
        T t2;
        int i = 0;
        Room room = null;
        if (c941030aUE != null && (t2 = c941030aUE.data) != 0) {
            Map map = (Map) t2;
            int length = jArr.length;
            int i2 = 0;
            int i3 = 0;
            while (i < length) {
                long j2 = jArr[i];
                Room room2 = (Room) map.get(String.valueOf(j2));
                if (room2 != null) {
                    if (room2.getLiveRoomMode() == 6) {
                        iArr[i2] = 14;
                    } else if (room2.getLiveRoomMode() == 7) {
                        iArr[i2] = 15;
                    } else {
                        iArr[i2] = 1;
                    }
                    if (j2 == j) {
                        i3 = iArr[i2];
                        room = room2;
                    }
                    i2++;
                }
                i++;
            }
            i = i3;
        }
        c1ie6.LIZLLL = iArr;
        c1ie6.LJZI = i;
        if (c1ie6.LJJJJ == null && room != null && ((Boolean) SchemaStreamRequestManager.LJIIJ.getValue().LJIIIZ.getValue()).booleanValue()) {
            c1ie6.LJJJJ = room;
            c1ie6.LJJLIL = true;
        }
        handleEnterRoom(context, c1ie6);
    }

    public Boolean enterLive(String str, Uri uri, Context context, RoomSchemaMode roomSchemaMode, String str2, String str3) throws Throwable {
        if ((roomSchemaMode != null && !TextUtils.isEmpty(roomSchemaMode.getCameraId())) || !C5679023e.LIZ(str2, roomSchemaMode.getEnterFromMerge(), roomSchemaMode.getEnterMethod())) {
            List<String> list = C5679023e.LIZ;
            if (!TextUtils.isEmpty(str2) && !TextUtils.equals(str2, "0")) {
                return Boolean.valueOf(tryEnterFromRoomId(str, uri, context, roomSchemaMode, str2, str3));
            }
            String secUserId = roomSchemaMode.getSecUserId();
            if (TextUtils.isEmpty(secUserId)) {
                secUserId = roomSchemaMode.getSecUid();
            }
            if (!UserIdCompat.CC.isValidUid(str) && TextUtils.isEmpty(secUserId)) {
                return Boolean.FALSE;
            }
            tryOptMainActivity(context, roomSchemaMode, true);
            enterRoomAsyncForUser(str, str3, secUserId, uri, context, roomSchemaMode);
            return Boolean.TRUE;
        }
        logPushClick(str2, str3);
        enterRoomAsyncForUserNew(str, uri, context, roomSchemaMode, str2, str3);
        return Boolean.TRUE;
    }

    private boolean tryEnterFromRoomId(String str, Uri uri, Context context, RoomSchemaMode roomSchemaMode, String str2, String str3) throws JSONException, NumberFormatException {
        if (TextUtils.isEmpty(str2)) {
            ToastUtil.systemToast(C442650HHg.LIZ(), ((C1486070ofK) TTLiveSDKContext.getHostService()).LIZIZ().context().getString(R.string.__res_0x7f11a31c), 1);
            return false;
        }
        logPushClick(str2, str3);
        try {
            long j = Long.parseLong(str2);
            if (j > 0) {
                logPushCheckLiveStateAsync(j);
                long[] roomIds = parseRoomIds(roomSchemaMode);
                C1IE6 c1ie6BuildParamsByModel = buildParamsByModel(uri, 1, str, j, roomIds, roomSchemaMode);
                if (roomIds != null) {
                    enterRoomAsyncForMultiRoom(roomIds, j, context, c1ie6BuildParamsByModel);
                    return true;
                }
                return handleEnterRoom(context, c1ie6BuildParamsByModel);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.sc.roo1", "trenfroid", "java/lang/Exception", ProfileManager.VERSION);
            int code = ActivityMonitor.ActivityStatusCode.UNKNOWN_CODE.getCode();
            String string = uri.toString();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("uri", string);
            jSONObject.put(MiPushCommandMessage.KEY_REASON, "Type of RoomId should be long!");
            ActivityMonitor.report("ttlive_schema_enter_room_result", code, jSONObject, null, null, "");
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$enterRoomAsyncForUserNew$14(String str, Uri uri, Context context, RoomSchemaMode roomSchemaMode, String str2, String str3, Room room) {
        if (!lambda$enterRoomAsyncForUserNewInner$19(str, uri, context, roomSchemaMode, str2, str3, room)) {
            tryOptMainActivity(context, roomSchemaMode, false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$enterRoomAsyncForUserNewInner$20(String str, Uri uri, Context context, RoomSchemaMode roomSchemaMode, String str2, String str3, Throwable th) throws JSONException, NumberFormatException {
        ALogger.d("push_roomActionHandle", "enterRoomAsyncForUserNew  error");
        tryEnterFromRoomId(str, uri, context, roomSchemaMode, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$enterRoomAsyncForUserNew$15(String str, Uri uri, Context context, RoomSchemaMode roomSchemaMode, String str2, String str3, Throwable th) {
        ALogger.d("push_roomActionHandle", "enterRoomAsyncForUserNew  error");
        if (!tryEnterFromRoomId(str, uri, context, roomSchemaMode, str2, str3)) {
            tryOptMainActivity(context, roomSchemaMode, false);
        }
    }

    private void enterLiveOrReplay(final long j, long j2, final Context context, final RoomSchemaMode roomSchemaMode, final Uri uri, final String str, final String str2) throws Throwable {
        if (roomSchemaMode == null) {
            return;
        }
        if (C1756906nc.LJI() == null) {
            enterLive(str, uri, context, roomSchemaMode, String.valueOf(j), str2);
            ALogger.i("RoomActionHandler", "enter replay failed : replayOutPlayService is null");
        } else {
            C1756906nc.LJI().LIZLLL(j, j2, "pre_load_video_info", new IEnterReplayCallback() { // from class: X.1EQC
                @Override // com.bytedance.android.livesdk.chatroom.replay_api.service.out.listener.IEnterReplayCallback
                public final void LIZ(String str3) throws Throwable {
                    this.LJI.enterLive(str, uri, context, roomSchemaMode, String.valueOf(j), str2);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("enter replay failed ");
                    sb.append(str3);
                    ALogger.i("RoomActionHandler", StringBuilderCache.release(sb));
                }

                @Override // com.bytedance.android.livesdk.chatroom.replay_api.service.out.listener.IEnterReplayCallback
                public final void onEnterReplaySuccess(Episode episode, Long l) throws Throwable {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("enter replay request success :  long video id ");
                    sb.append(l);
                    sb.append(" episode ");
                    sb.append(episode);
                    ALogger.i("RoomActionHandler", StringBuilderCache.release(sb));
                    if (l != null && l.longValue() > 0) {
                        this.LJI.enterLongVideo(l, context, roomSchemaMode, uri);
                    } else if (episode != null && C1756906nc.LJ() != null) {
                        C1756906nc.LJ().LIZIZ(String.valueOf(episode.getIdExt()), context, this.LJI.convertSchemaModel(roomSchemaMode), episode.getPlayVideoModel());
                    } else {
                        this.LJI.enterLive(str, uri, context, roomSchemaMode, String.valueOf(j), str2);
                    }
                }
            });
        }
    }

    private void enterRoomAsyncForUserNewInner(String str, Uri uri, Context context, RoomSchemaMode roomSchemaMode, String str2, String str3, String str4) {
        C1713006gX.LIZLLL().getClass();
        ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).fetchUserRoom(str, str4).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS245S0000000_52(1)).subscribe(new AConsumerS0S3400000_41(this, str, uri, context, roomSchemaMode, str2, str3, 0), new AConsumerS0S3400000_41(this, str, uri, context, roomSchemaMode, str2, str3, 1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: enterRoomAsyncForUserNewCallback, reason: merged with bridge method [inline-methods] */
    public boolean lambda$enterRoomAsyncForUserNewInner$19(String str, Uri uri, Context context, RoomSchemaMode roomSchemaMode, String str2, String str3, IRoom iRoom) throws NumberFormatException {
        boolean z;
        String str4;
        if (iRoom == null) {
            return tryEnterFromRoomId(str, uri, context, roomSchemaMode, str2, str3);
        }
        long roomId = iRoom.getRoomId();
        if (roomId > 0) {
            z = true;
        } else {
            z = false;
        }
        if (iRoom.getOwner() != null) {
            logPushClick(String.valueOf(roomId), iRoom.getOwner().getIdString());
            IBaseUser owner = iRoom.getOwner();
            if (z) {
                str4 = "live_on";
            } else {
                str4 = "live_finish";
            }
            logPushCheckLiveState(owner, roomId, str4);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enterRoomAsyncForUserNew  success   ");
        sb.append(z);
        sb.append("   ");
        sb.append(System.currentTimeMillis());
        ALogger.i("push_roomActionHandle", StringBuilderCache.release(sb));
        if (z) {
            C1IE6 c1ie6BuildParamsByModel = buildParamsByModel(uri, 2, str, roomId, null, roomSchemaMode);
            c1ie6BuildParamsByModel.LJJZ = iRoom.getMultiStreamData();
            c1ie6BuildParamsByModel.LJJZZIII = iRoom.getMultiStreamDefaultQualitySdkKey();
            if ("push".equals(roomSchemaMode.getEnterFromMerge())) {
                c1ie6BuildParamsByModel.LLJJIJIL = roomSchemaMode.getRoomId();
            }
            if (TextUtils.isEmpty(str2)) {
                c1ie6BuildParamsByModel.LJLL = true;
            }
            return handleEnterRoom(context, c1ie6BuildParamsByModel);
        }
        return tryEnterFromRoomId(str, uri, context, roomSchemaMode, str2, str3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void lambda$enterRoomAsyncForUserNew$17(final String str, final String str2, final Uri uri, final Context context, final RoomSchemaMode roomSchemaMode, final String str3, final String str4, C1407900mdF c1407900mdF) {
        Observable.create(new AOSubscribeS787S0100000_52(c1407900mdF, 0)).observeOn(AndroidSchedulers.mainThread()).subscribe(new Consumer() { // from class: X.14O2
            @Override // io.reactivex.functions.Consumer
            public final void accept(Object obj) {
                this.a.lambda$enterRoomAsyncForUserNew$16(str, str2, uri, context, roomSchemaMode, str3, str4, (C1407900mdF) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void lambda$enterRoomAsyncForUserNew$16(String str, String str2, Uri uri, Context context, RoomSchemaMode roomSchemaMode, String str3, String str4, C1407900mdF c1407900mdF) {
        if (c1407900mdF != null && c1407900mdF.LIZLLL) {
            if (c1407900mdF.LIZJ) {
                Room room = c1407900mdF.LIZ;
                ALogger.i("LivePushLandPreload", " enterRoomAsyncForUserNew livePushPreloadNetResult callback success");
                if (!lambda$enterRoomAsyncForUserNewInner$19(str, uri, context, roomSchemaMode, str3, str4, room)) {
                    tryOptMainActivity(context, roomSchemaMode, false);
                    return;
                }
                return;
            }
            ALogger.e("LivePushLandPreload", "error enterRoomAsyncForUserNew", c1407900mdF.LIZIZ);
            if (tryEnterFromRoomId(str, uri, context, roomSchemaMode, str3, str4)) {
                return;
            }
            tryOptMainActivity(context, roomSchemaMode, false);
            return;
        }
        ALogger.i("LivePushLandPreload", " enterRoomAsyncForUserNew livePushPreloadNetResult is not network, preload not trigger.");
        C1713006gX.LIZLLL().getClass();
        ((RoomRetrofitApi) LiveClient.get().getService(RoomRetrofitApi.class)).fetchUserRoom(str, str2).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).map(new AFunctionS245S0000000_52(2)).subscribe(new AConsumerS0S3400000_41(this, str, uri, context, roomSchemaMode, str3, str4, 2), new AConsumerS0S3400000_41(this, str, uri, context, roomSchemaMode, str3, str4, 3));
    }

    private void jumpToOtherRoom(Room room, long j, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, long j2, String str9, String str10, String str11, String str12, String str13, String str14, Bundle bundle) {
        C285720B1r c285720B1r = new C285720B1r(j);
        bundle.putString("enter_from", str3);
        bundle.putString("source", str4);
        bundle.putString("enter_from_merge", str);
        bundle.putString("enter_method", str2);
        if (C1408630meQ.LIZ.getValue().booleanValue()) {
            bundle.putString("anchor_id", str9);
        } else {
            bundle.putLong("anchor_id", j2);
        }
        bundle.putString("top_message_type", str10);
        if (!TextUtils.isEmpty(str14)) {
            bundle.putString("ecom_live_params", str14);
        }
        if (!TextUtils.isEmpty(str11)) {
            bundle.putString("pop_type", str11);
        }
        bundle.putString(PushMessageHelper.MESSAGE_TYPE, str5);
        bundle.putLong("live.intent.extra.FROM_ROOM_ID", room.getId());
        bundle.putInt("orientation", i);
        if (!StringUtils.isEmpty(str6)) {
            bundle.putString("gift_id", str6);
            bundle.putString("live.intent.extra.OPEN_GIFT_PANEL_GIFT_ID", str6);
        }
        if (!TextUtils.isEmpty(str13)) {
            bundle.putString("live.intent.extra.OPEN_GIFT_PAGE_TYPE", str13);
        }
        if (!TextUtils.isEmpty(str12)) {
            bundle.putString("live.intent.extra.OPEN_GIFT_PANEL_TYPE", str12);
        }
        c285720B1r.LIZLLL = bundle;
        c285720B1r.LIZIZ = str7;
        if ("true".equals(str8)) {
            c285720B1r.LJIIIIZZ = "sourceJumpToOtherRoomActionHBack";
            RxBus.LIZJ().LIZ(new C278470Ap0(c285720B1r));
        } else {
            c285720B1r.LJIIIIZZ = "sourceJumpToOtherRoomActionH";
            RxBus.LIZJ().LIZ(c285720B1r);
        }
    }
}
