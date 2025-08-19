package com.ss.android.ugc.aweme.net;

import O.O;
import X.C1242230iK2;
import X.C1256980ihp;
import X.C1258030ijW;
import X.C1291980jcH;
import X.C1291990jcI;
import X.C13Q2;
import X.C13Q3;
import X.C13U1;
import X.C154500bk;
import X.C19948512ue;
import X.C235200ol;
import X.C533500KpN;
import X.C709802j7;
import X.C786800Umx;
import X.C789890Urw;
import X.C855730Xaq;
import X.C958903iC;
import X.C997103oM;
import X.InterfaceC20213613wJ;
import Y.ACallableS427S0100000_40;
import android.os.Build;
import android.os.Bundle;
import android.os.Process;
import android.os.SystemClock;
import android.text.TextUtils;
import bolts.Task;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.dux.common.DuxConfig;
import com.bytedance.frameworks.baselib.netx.weaknet.NetworkLevelType;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.ttnet.TTMultiNetwork;
import com.bytedance.ttnet.TTNetInit;
import com.bytedance.ttnet.cronet.AbsCronetDependAdapter;
import com.ss.android.account.TTAccountInit;
import com.ss.android.common.applog.AppLog;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.token.TTTokenManager;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CustomHeaderAddIpStrSetting;
import com.ss.android.ugc.aweme.experiment.SecurityLogReportAB;
import com.ss.android.ugc.aweme.experiment.WeakNetAbility;
import com.ss.android.ugc.aweme.feature.api.MLDataCenterService;
import com.ss.android.ugc.aweme.feed.Feed0VVManagerUtils;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.switchnet.SwitchNetTask;
import com.ss.android.ugc.aweme.frontier.ws.connect.TTNetDetectListener;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.lancet.network.CookieMonitor;
import com.ss.android.ugc.aweme.language.RegionHelper;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.net.preload.TTnetSoPreloadTask;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.setting.SwitchNetLogReportSetting;
import com.ss.android.ugc.aweme.setting.SwitchNetSetting;
import com.ss.android.ugc.aweme.setting.ab.SwitchNetPreciseExp;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadTimer;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ugc.clientai.core.api.SmartServiceManager;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class CronetDepeendAdapter extends AbsCronetDependAdapter {
    public static final CronetDepeendAdapter INSTANCE = new CronetDepeendAdapter();
    public static int LJIIIIZZ = 0;
    public static final Keva LJIIIZ = Keva.getRepo("network_keva");
    public static int LJIIJ = 0;
    public static String LJIIJJI = "";
    public static final PublishSubject<Integer> LJIIL = PublishSubject.create();
    public InterfaceC20213613wJ LIZ;
    public TTNetDetectListener LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public boolean LJ;
    public final boolean LJFF = C709802j7.LIZIZ();
    public boolean LJI;
    public String LJII;

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final String getAbClient() {
        return null;
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final String getAbFeature() {
        return null;
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final String getAbVersion() {
        return null;
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final String getStoreIdcRuleJSON() {
        return "{\"update_store_idc_path_list\": [\"/service/*/device_register/\", \"/service/*/device_register_only/\", \"/passport/*\", \"/ucenter_auth/*\"],\"add_store_idc_host_list\": [\"*.snssdk.com\", \"*.amemv.com\"]}";
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final String getUUID() {
        return "";
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final boolean needCustomLoadLibrary() {
        return true;
    }

    public int getChromiumNetTid() {
        return this.LIZJ;
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final String getGetDomainDefaultJSON() {
        return "{\n  \"data\": {\n    \"opaque_data_enabled\": 1,\n    \"chromium_open\": 1,\n    \"frontier_urls\": [\n      \"wss://frontier-aweme.snssdk.com/ws/v2\"\n    ],\n    \"http_dns_enabled\": 1,\n    \"send_tnc_host_arrays\": [\n      \"tnc3-bjlgy.zijieapi.com\",\n      \"tnc3-alisc1.zijieapi.com\",\n      \"tnc3-aliec2.zijieapi.com\"\n    ],\n    \"share_cookie_host_list\": \".amemv.com,.juliangyinqing.com,.snssdk.com,dypay.douyin.com,renzheng.douyin.com\",\n    \"ttnet_dispatch_actions\": [\n      {\n        \"act_priority\": 2,\n        \"action\": \"tc\",\n        \"lifecycle\": \"2021-01-29 17:00:00~2021-01-29 18:00:00\",\n        \"param\": {\n          \"drop\": 1,\n          \"host_group\": [\n            \"*\"\n          ],\n          \"pattern_group\": [\n            \"/v1/config/get/?\",\n            \"/aweme/v1/notice/count/?\",\n            \"/aweme/v1/notice/multi/?\",\n            \"/passport/token/beat/v2/?\",\n            \"/src/server/v2/package/?\",\n            \"/monitor/collect/c/cloudcontrol/get/?\",\n            \"/monitor/collect/?\",\n            \"/monitor/appmonitor/v2/settings/?\",\n            \"/monitor/appmonitor/v2/batch_settings/?\",\n            \"/monitor/collect/c/trace_collect/?\",\n            \"/monitor/collect/c/code_coverage/?\",\n            \"/common/?\",\n            \"/api/ad/v1/splash/stock/?\",\n            \"/api/ad/splash/aweme/v14/?\",\n            \"/webcast/room/live_room_id/?\",\n            \"/video/live/qos/v2/ipSettings/?\",\n            \"/aweme/v1/hotspot/msg/?\",\n            \"/promotion/app/lt/v2/?\",\n            \"/cloudpush/local_push/v1/report_launch/?\",\n            \"/cloudpush/local_push/pull_active/?\",\n            \"/cloudpush/pull_active_badge/?\",\n            \"/promotion/app/lt/v3/?\",\n            \"/cloudpush/pull_compose_data/?\",\n            \"/cloudpush/promotion/keep_alive/?\",\n            \"/aweme/v2/startup/popups/?\",\n            \"/aweme/v1/birthday/video/?\",\n            \"/effect/api/hoteffects/?\",\n            \"/aweme/v2/new/recommend/user/count/?\",\n            \"/aweme/v1/social/count/?\",\n            \"/activity/carrier_flow/query_flow/?\",\n            \"/location/geocode/?\",\n            \"/location/submit/?\",\n            \"/location/sulite/?\",\n            \"/location/config/?\",\n            \"/location/bytelocation/v1/locate/?\",\n            \"/location/bytelocation/v1/settings/?\",\n            \"/location/bytelocation/v1/report/?\",\n            \"/ies/speed/?\",\n            \"/aweme/v1/privacy-policy-statistics/report/?\",\n            \"/aweme/v1/social/heartbeat/?\",\n            \"/aweme/v1/social/settings/?\",\n            \"/aweme/v1/poi/samecity/active/?\",\n            \"/aweme/v1/play/?\",\n            \"/api/feedback/v1/newest_reply/?\",\n            \"/mscc/host_setting/?\",\n            \"/ri/report/?\",\n            \"/mscc/common_setting/?\",\n            \"/aweme/v1/app/data/access/?\",\n            \"/cloudpush/callback/android_red_badge/?\",\n            \"/webcast/room/recommend_follow_anchor/?\",\n            \"/monitor/appmonitor/v3/settings/?\"\n          ],\n          \"possibility\": 100\n        }\n      },\n      {\n        \"act_priority\": 3,\n        \"action\": \"tc\",\n        \"lifecycle\": \"2021-02-01 07:00:00~2021-02-01 08:00:00\",\n        \"param\": {\n          \"drop\": 1,\n          \"host_group\": [\n            \"*\"\n          ],\n          \"pattern_group\": [\n            \"/v1/config/get/?\",\n            \"/aweme/v1/notice/count/?\",\n            \"/aweme/v1/notice/multi/?\",\n            \"/passport/token/beat/v2/?\",\n            \"/src/server/v2/package/?\",\n            \"/monitor/collect/c/cloudcontrol/get/?\",\n            \"/monitor/collect/?\",\n            \"/monitor/appmonitor/v2/settings/?\",\n            \"/monitor/appmonitor/v2/batch_settings/?\",\n            \"/monitor/collect/c/trace_collect/?\",\n            \"/monitor/collect/c/code_coverage/?\",\n            \"/common/?\",\n            \"/api/ad/v1/splash/stock/?\",\n            \"/api/ad/splash/aweme/v14/?\",\n            \"/webcast/room/live_room_id/?\",\n            \"/video/live/qos/v2/ipSettings/?\",\n            \"/aweme/v1/hotspot/msg/?\",\n            \"/promotion/app/lt/v2/?\",\n            \"/cloudpush/local_push/v1/report_launch/?\",\n            \"/cloudpush/local_push/pull_active/?\",\n            \"/cloudpush/pull_active_badge/?\",\n            \"/promotion/app/lt/v3/?\",\n            \"/cloudpush/pull_compose_data/?\",\n            \"/cloudpush/promotion/keep_alive/?\",\n            \"/aweme/v2/startup/popups/?\",\n            \"/aweme/v1/birthday/video/?\",\n            \"/effect/api/hoteffects/?\",\n            \"/aweme/v2/new/recommend/user/count/?\",\n            \"/aweme/v1/social/count/?\",\n            \"/activity/carrier_flow/query_flow/?\",\n            \"/location/geocode/?\",\n            \"/location/submit/?\",\n            \"/location/sulite/?\",\n            \"/location/config/?\",\n            \"/location/bytelocation/v1/locate/?\",\n            \"/location/bytelocation/v1/settings/?\",\n            \"/location/bytelocation/v1/report/?\",\n            \"/ies/speed/?\",\n            \"/aweme/v1/privacy-policy-statistics/report/?\",\n            \"/aweme/v1/social/heartbeat/?\",\n            \"/aweme/v1/social/settings/?\",\n            \"/aweme/v1/poi/samecity/active/?\",\n            \"/aweme/v1/play/?\",\n            \"/api/feedback/v1/newest_reply/?\",\n            \"/mscc/host_setting/?\",\n            \"/ri/report/?\",\n            \"/mscc/common_setting/?\",\n            \"/aweme/v1/app/data/access/?\",\n            \"/cloudpush/callback/android_red_badge/?\",\n            \"/webcast/room/recommend_follow_anchor/?\",\n            \"/monitor/appmonitor/v3/settings/?\"\n          ],\n          \"possibility\": 100\n        }\n      },\n      {\n        \"act_priority\": 4,\n        \"action\": \"tc\",\n        \"lifecycle\": \"2021-02-04 12:00:00~2021-02-04 16:30:00\",\n        \"param\": {\n          \"drop\": 1,\n          \"host_group\": [\n            \"*\"\n          ],\n          \"pattern_group\": [\n            \"/v1/config/get/?\",\n            \"/aweme/v1/notice/count/?\",\n            \"/aweme/v1/notice/multi/?\",\n            \"/passport/token/beat/v2/?\",\n            \"/src/server/v2/package/?\",\n            \"/monitor/collect/c/cloudcontrol/get/?\",\n            \"/monitor/collect/?\",\n            \"/monitor/appmonitor/v2/settings/?\",\n            \"/monitor/appmonitor/v2/batch_settings/?\",\n            \"/monitor/collect/c/trace_collect/?\",\n            \"/monitor/collect/c/code_coverage/?\",\n            \"/common/?\",\n            \"/api/ad/v1/splash/stock/?\",\n            \"/api/ad/splash/aweme/v14/?\",\n            \"/webcast/room/live_room_id/?\",\n            \"/video/live/qos/v2/ipSettings/?\",\n            \"/aweme/v1/hotspot/msg/?\",\n            \"/promotion/app/lt/v2/?\",\n            \"/cloudpush/local_push/v1/report_launch/?\",\n            \"/cloudpush/local_push/pull_active/?\",\n            \"/cloudpush/pull_active_badge/?\",\n            \"/promotion/app/lt/v3/?\",\n            \"/cloudpush/pull_compose_data/?\",\n            \"/cloudpush/promotion/keep_alive/?\",\n            \"/aweme/v2/startup/popups/?\",\n            \"/aweme/v1/birthday/video/?\",\n            \"/effect/api/hoteffects/?\",\n            \"/aweme/v2/new/recommend/user/count/?\",\n            \"/aweme/v1/social/count/?\",\n            \"/activity/carrier_flow/query_flow/?\",\n            \"/location/geocode/?\",\n            \"/location/submit/?\",\n            \"/location/sulite/?\",\n            \"/location/config/?\",\n            \"/location/bytelocation/v1/locate/?\",\n            \"/location/bytelocation/v1/settings/?\",\n            \"/location/bytelocation/v1/report/?\",\n            \"/ies/speed/?\",\n            \"/aweme/v1/privacy-policy-statistics/report/?\",\n            \"/aweme/v1/social/heartbeat/?\",\n            \"/aweme/v1/social/settings/?\",\n            \"/aweme/v1/poi/samecity/active/?\",\n            \"/aweme/v1/play/?\",\n            \"/api/feedback/v1/newest_reply/?\",\n            \"/mscc/host_setting/?\",\n            \"/ri/report/?\",\n            \"/mscc/common_setting/?\",\n            \"/aweme/v1/app/data/access/?\",\n            \"/cloudpush/callback/android_red_badge/?\",\n            \"/webcast/room/recommend_follow_anchor/?\",\n            \"/monitor/appmonitor/v3/settings/?\"\n          ],\n          \"possibility\": 100\n        }\n      },\n      {\n        \"act_priority\": 5,\n        \"action\": \"tc\",\n        \"lifecycle\": \"2021-02-11 10:00:00~2021-02-11 16:30:00\",\n        \"param\": {\n          \"drop\": 1,\n          \"host_group\": [\n            \"*\"\n          ],\n          \"pattern_group\": [\n            \"/v1/config/get/?\",\n            \"/aweme/v1/notice/count/?\",\n            \"/aweme/v1/notice/multi/?\",\n            \"/passport/token/beat/v2/?\",\n            \"/src/server/v2/package/?\",\n            \"/monitor/collect/c/cloudcontrol/get/?\",\n            \"/monitor/collect/?\",\n            \"/monitor/appmonitor/v2/settings/?\",\n            \"/monitor/appmonitor/v2/batch_settings/?\",\n            \"/monitor/collect/c/trace_collect/?\",\n            \"/monitor/collect/c/code_coverage/?\",\n            \"/common/?\",\n            \"/api/ad/v1/splash/stock/?\",\n            \"/api/ad/splash/aweme/v14/?\",\n            \"/webcast/room/live_room_id/?\",\n            \"/video/live/qos/v2/ipSettings/?\",\n            \"/aweme/v1/hotspot/msg/?\",\n            \"/promotion/app/lt/v2/?\",\n            \"/cloudpush/local_push/v1/report_launch/?\",\n            \"/cloudpush/local_push/pull_active/?\",\n            \"/cloudpush/pull_active_badge/?\",\n            \"/promotion/app/lt/v3/?\",\n            \"/cloudpush/pull_compose_data/?\",\n            \"/cloudpush/promotion/keep_alive/?\",\n            \"/aweme/v2/startup/popups/?\",\n            \"/aweme/v1/birthday/video/?\",\n            \"/effect/api/hoteffects/?\",\n            \"/aweme/v2/new/recommend/user/count/?\",\n            \"/aweme/v1/social/count/?\",\n            \"/activity/carrier_flow/query_flow/?\",\n            \"/location/geocode/?\",\n            \"/location/submit/?\",\n            \"/location/sulite/?\",\n            \"/location/config/?\",\n            \"/location/bytelocation/v1/locate/?\",\n            \"/location/bytelocation/v1/settings/?\",\n            \"/location/bytelocation/v1/report/?\",\n            \"/ies/speed/?\",\n            \"/aweme/v1/privacy-policy-statistics/report/?\",\n            \"/aweme/v1/social/heartbeat/?\",\n            \"/aweme/v1/social/settings/?\",\n            \"/aweme/v1/poi/samecity/active/?\",\n            \"/aweme/v1/play/?\",\n            \"/api/feedback/v1/newest_reply/?\",\n            \"/mscc/host_setting/?\",\n            \"/ri/report/?\",\n            \"/mscc/common_setting/?\",\n            \"/aweme/v1/app/data/access/?\",\n            \"/cloudpush/callback/android_red_badge/?\",\n            \"/webcast/room/recommend_follow_anchor/?\",\n            \"/monitor/appmonitor/v3/settings/?\"\n          ],\n          \"possibility\": 100\n        }\n      },\n      {\n        \"act_priority\": 101,\n        \"action\": \"dispatch\",\n        \"param\": {\n          \"contain_group\": [\n            \"/ws\",\n            \"/webcast/im/push/\"\n          ],\n          \"dispatch_strategy\": 0,\n          \"host_group\": [\n            \"*frontier*\",\n            \"webcast*.amemv.com\"\n          ]\n        },\n        \"set_req_priority\": 199\n      },\n      {\n        \"act_priority\": 102,\n        \"action\": \"tc\",\n        \"param\": {\n          \"contain_group\": [\n            \"/\"\n          ],\n          \"host_group\": [\n            \"*.snssdk.com\",\n            \"*.amemv.com\",\n            \"*.douyin.com\"\n          ],\n          \"scheme_replace\": \"https\"\n        }\n      },\n      {\n        \"act_priority\": 1000,\n        \"action\": \"tc\",\n        \"param\": {\n          \"host_group\": [\n            \"*\"\n          ],\n          \"host_replace\": \"api3-core-c.amemv.com\",\n          \"pattern_group\": [\n            \"/aweme/v\\\\d+/aweme/post/\",\n            \"/aweme/v\\\\d+/create/aweme/\",\n            \"/aweme/v\\\\d+/feed/\",\n            \"/aweme/v\\\\d+/follow/feed/\",\n            \"/aweme/v\\\\d+/nearby/feed/\",\n            \"/aweme/v\\\\d+/notice/\",\n            \"/aweme/v\\\\d+/user/\",\n            \"/aweme/v\\\\d+/user/profile/other/\",\n            \"/aweme/v\\\\d+/user/profile/self/\",\n            \"/video/openapi/v\\\\d+/\"\n          ]\n        }\n      },\n      {\n        \"act_priority\": 1001,\n        \"action\": \"tc\",\n        \"param\": {\n          \"host_group\": [\n            \"*\"\n          ],\n          \"host_replace\": \"api3-normal-c.amemv.com\",\n          \"pattern_group\": [\n            \"/v1/message/get_by_user\",\n            \"/v1/message/get_by_user_init\",\n            \"/v1/message/send\",\n            \"/v1/stranger/get_conversation_list\",\n            \"/v1/stranger/get_messages\",\n            \"/v2/conversation/create\",\n            \"/v2/message/get_by_user_init\",\n            \"/v1/message/get_cmd_message/\",\n            \"/v1/message/get_recent_message/\",\n            \"/v1/message/get_message_by_index_v2_range/\",\n            \"/effect/api/.*\",\n            \"/model/api/.*\",\n            \"/media/api/.*\",\n            \"/[23]/status/[sz]f\",\n            \"/api/v[23]/data/.*\",\n            \"/gecko/server/.*\",\n            \"/src/server/.*\"\n          ]\n        }\n      },\n      {\n        \"act_priority\": 1002,\n        \"action\": \"tc\",\n        \"description\": \"search\",\n        \"param\": {\n          \"host_group\": [\n            \"*\"\n          ],\n          \"host_replace\": \"search3-search.amemv.com\",\n          \"pattern_group\": [\n            \"/aweme/v1/challenge/search/\",\n            \"/aweme/v1/discover/search/\",\n            \"/aweme/v1/general/poi/search/\",\n            \"/aweme/v1/general/search/single/\",\n            \"/aweme/v1/home/search/item/\",\n            \"/aweme/v1/internal/discover/search/\",\n            \"/aweme/v1/live/search/\",\n            \"/aweme/v1/loadmore/lvideo/episodes\",\n            \"/aweme/v1/loadmore/wish/\",\n            \"/aweme/v1/music/search/\",\n            \"/aweme/v1/personal/search/item/\",\n            \"/aweme/v1/search/challengesug/\",\n            \"/aweme/v1/search/forecast/\",\n            \"/aweme/v1/search/item/\",\n            \"/aweme/v1/search/pack/\",\n            \"/aweme/v1/search/sug/\",\n            \"/aweme/v1/visual/search/\",\n            \"/aweme/v1/ad/search/association/\",\n            \"/api/suggest_words/\",\n            \"/aweme/v1/general/search/stream/\",\n            \"/aweme/v1/search/recommend/word/\"\n          ]\n        }\n      },\n      {\n        \"act_priority\": 1003,\n        \"action\": \"dispatch\",\n        \"param\": {\n          \"contain_group\": [\n            \"/\"\n          ],\n          \"dispatch_strategy\": 1,\n          \"host_group\": [\n            \"api-eagle.amemv.com\",\n            \"api.amemv.com\",\n            \"aweme-eagle.snssdk.com\",\n            \"aweme.snssdk.com\"\n          ],\n          \"strategy_info\": {\n            \"api-eagle.amemv.com\": \"api3-normal-c.amemv.com\",\n            \"api.snssdk.com\": \"api3-normal-c.amemv.com\",\n            \"aweme-eagle.snssdk.com\": \"api3-normal-c.amemv.com\",\n            \"aweme.snssdk.com\": \"api3-normal-c.amemv.com\"\n          }\n        }\n      }\n    ],\n    \"ttnet_enable_br\": 1,\n    \"ttnet_enable_cronet_request_report\": 1,\n    \"ttnet_h2_enabled\": 1,\n    \"ttnet_http_dns_enabled\": 1,\n    \"ttnet_http_dns_prefer\": 1,\n    \"ttnet_http_dns_timeout\": 2,\n    \"ttnet_local_dns_time_out\": 120,\n    \"ttnet_tt_http_dns\": 1,\n    \"ttnet_url_dispatcher_enabled\": 1\n  },\n  \"message\": \"success\"\n}";
    }

    public int getTtNetAnTid() {
        return this.LIZLLL;
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetDepend
    public final boolean loggerDebug() {
        return false;
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final String getAbFlag() {
        return String.valueOf(0);
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final String getAppName() {
        return AppContextManager.INSTANCE.getAppName();
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final String getCarrierRegion() {
        return RegionHelper.LIZLLL();
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final String getChannel() {
        return AppContextManager.INSTANCE.getChannel();
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final String getDeviceId() {
        return AppLog.getServerDeviceId();
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final boolean getOptInit() {
        if (C154500bk.LIZ != 0) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final boolean getOptNqePersist() {
        if (C154500bk.LIZ == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final String getUserId() {
        return AppLog.getUserId();
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final String getVersionName() {
        return AppContextManager.INSTANCE.getBussinessVersionName();
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final long getAppStartTime() {
        return Keva.getRepo("ab_repo_cold_boot").getLong("start_nano_key", 0L);
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final String getManifestVersionCode() {
        return String.valueOf(AppContextManager.INSTANCE.getVersionCode());
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final boolean getOptNqeDefault() {
        if (C154500bk.LIZ == 2) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final String getUpdateVersionCode() {
        return String.valueOf(AppContextManager.INSTANCE.getUpdateVersionCode());
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final String getVersionCode() {
        return String.valueOf(AppContextManager.INSTANCE.getBussinessVersionCode());
    }

    public CronetDepeendAdapter() {
        AppMonitor.INSTANCE.isAppBackground();
        this.LJI = false;
        this.LJII = null;
    }

    public static int LIZJ() {
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin;
        if (!C1256980ihp.LIZ() && !Feed0VVManagerUtils.isFirstInstallAndFirstLaunch().booleanValue() && (iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false)) != null) {
            return iPluginServiceCreateIPluginServicebyMonsterPlugin.getInstalledVersion("com.bytedance.aweme.cronet.plugin");
        }
        return -1;
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final String getOpenUdid() {
        HashMap map = new HashMap();
        AppLog.getSSIDs(map);
        String str = (String) map.get("openudid");
        if (StringUtils.isEmpty(str)) {
            return "";
        }
        return str;
    }

    public static JSONArray LIZ() {
        JSONArray jSONArray = new JSONArray();
        String str = C1258030ijW.LIZ;
        if (!TextUtils.isEmpty(str)) {
            jSONArray.put(str);
        }
        jSONArray.put("pay-boe.snssdk.com");
        jSONArray.put("103.25.21.46");
        jSONArray.put("frontier-boe.bytedance.net");
        Iterator<String> it = LocalTest.get().getBoeBypassHostList().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        return jSONArray;
    }

    public static JSONArray LIZIZ() {
        JSONArray jSONArray = new JSONArray();
        jSONArray.put("/api/plugin/config/v?/");
        jSONArray.put("/et_api/logview/verify/");
        jSONArray.put("/et_api/logview/android_sdk_verify/");
        Iterator<String> it = LocalTest.get().getBoeBypassPathList().iterator();
        while (it.hasNext()) {
            jSONArray.put(it.next());
        }
        return jSONArray;
    }

    public static boolean LJFF() {
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin;
        if (C1256980ihp.LIZ() || Feed0VVManagerUtils.isFirstInstallAndFirstLaunch().booleanValue() || (iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false)) == null || !iPluginServiceCreateIPluginServicebyMonsterPlugin.checkPluginInstalled("com.bytedance.aweme.cronet.plugin")) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final String getBypassBOEJSON() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("bypass_boe_host_list", LIZ());
            jSONObject.put("bypass_boe_path_list", LIZIZ());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.cro6", "gbypboejson", "org/json/JSONException", ProfileManager.VERSION);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final ArrayList<byte[]> getOpaqueData() {
        if (!ABManager.getInstance().getBooleanValue(true, "ttnet_enable_ca", 31744, true) || !LJIIIZ.getBoolean("opaque_data_enabled", true)) {
            return null;
        }
        ArrayList<byte[]> opaqueDataList = (ArrayList) OpaqueData.LIZIZ.getValue();
        Intrinsics.checkNotNullParameter(opaqueDataList, "opaqueDataList");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new OpaqueData$setHttpURLConnectionSelfCAPolicy$1(opaqueDataList, null), 2, null);
        return opaqueDataList;
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final Map<String, String> getTNCRequestQuery() {
        HashMap map = new HashMap();
        boolean z = DuxConfig.LIZ;
        map.put("is_android_pad", String.valueOf(DuxConfig.LIZ ? 1 : 0));
        int i = 0;
        if (System.currentTimeMillis() - KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "prefs_feed_check", 0).getLong("key_first_launch_time", 0L) < 86400000) {
            i = 1;
        }
        map.put("new_user", String.valueOf(i));
        return map;
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final String getAppId() {
        String name = ThreadMethodProxy.currentThread().getName();
        if (!this.LJ && ThreadMethodProxy.currentThread().getName().startsWith("ChromiumNet-")) {
            this.LJ = true;
            this.LIZJ = Process.myTid();
        }
        if (name.equals("TTNet-AN-IO") || name.equals("network")) {
            this.LJ = true;
            this.LIZLLL = Process.myTid();
        }
        return String.valueOf(AppContextManager.INSTANCE.getAppId());
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final Map<String, String> getTNCRequestHeader() {
        HashMap map = new HashMap();
        if (LocalTest.get().enablePpe()) {
            map.put("x-use-ppe", ProfileManager.VERSION);
        }
        if (LocalTest.get().getEnvConfig().LIZ() && LocalTest.get().enableBoe()) {
            map.put("x-boe-vdc-option", "boe2");
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append(TTAccountInit.getConfig().host());
        Map<String, String> mapAddRequestHeader = TTTokenManager.addRequestHeader(StringBuilderCache.release(sb));
        if (mapAddRequestHeader != null && !mapAddRequestHeader.isEmpty()) {
            map.putAll(mapAddRequestHeader);
        }
        String strLIZLLL = LIZLLL();
        if (!TextUtils.isEmpty(strLIZLLL)) {
            map.put("solaria-tag", strLIZLLL);
        }
        return map;
    }

    public final String LIZLLL() {
        ConcurrentHashMap<String, String> concurrentHashMapFetchStrategyPortraitsForColdBoot;
        if (this.LJI) {
            return this.LJII;
        }
        HashMap map = new HashMap();
        try {
            Map map2 = (Map) ABManager.getInstance().getValueSafely(true, "tnc_solaria", 31744, Map.class, null);
            if (map2 == null) {
                map2 = null;
            }
            if (map2 != null && !map2.isEmpty()) {
                for (Map.Entry entry : map2.entrySet()) {
                    if (((Double) entry.getValue()).doubleValue() == 1.0d && (concurrentHashMapFetchStrategyPortraitsForColdBoot = MLDataCenterService.instance().fetchStrategyPortraitsForColdBoot((String) entry.getKey())) != null) {
                        map.putAll(concurrentHashMapFetchStrategyPortraitsForColdBoot);
                    }
                }
            }
            if (!map.isEmpty()) {
                this.LJII = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ne.cro6", "gtncsol1str3", "java/lang/Throwable", ProfileManager.VERSION);
        }
        this.LJI = true;
        return this.LJII;
    }

    public static void LJ(JSONObject jSONObject) {
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ttnet_duration");
            if (jSONObjectOptJSONObject != null) {
                Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    C997103oM.LIZ.LJ(jSONObjectOptJSONObject.optLong(next), String.format("%s_%s", "ttnet_duration", next));
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.cro6", "insttnet1inl", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final void doLoadLibrary(String str) {
        SystemClock.uptimeMillis();
        if (LJFF()) {
            IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
            if (iPluginServiceCreateIPluginServicebyMonsterPlugin != null) {
                iPluginServiceCreateIPluginServicebyMonsterPlugin.loadLibrary("com.bytedance.aweme.cronet.plugin", str);
            }
        } else {
            TTnetSoPreloadTask.LIZ(str);
        }
        SystemClock.uptimeMillis();
        Task.callInBackground(new ACallableS427S0100000_40(this, 31));
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter
    public final void onTTNetDetectResult(String str) {
        InterfaceC20213613wJ interfaceC20213613wJ;
        super.onTTNetDetectResult(str);
        TTNetDetectListener tTNetDetectListener = this.LIZIZ;
        if (tTNetDetectListener != null) {
            tTNetDetectListener.onTTNetDetectResult(str);
        }
        if (WeakNetAbility.LIZ() && (interfaceC20213613wJ = this.LIZ) != null) {
            interfaceC20213613wJ.onTTNetDetectResult(str);
        }
        if (this.LJFF && C235200ol.LIZ() && LiveOuterService.LLLLLLIL() != null) {
            LiveOuterService.LLLLLLIL().onTTNetDetectResult(str);
        }
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final void onEffectiveConnectionTypeChanged(int i) {
        super.onEffectiveConnectionTypeChanged(i);
        if (WeakNetAbility.LIZ() && this.LJFF && (i == -1 || i == 1)) {
            C13Q3.LIZJ().LIZ();
        }
        C19948512ue c19948512ue = new C19948512ue();
        c19948512ue.LJIIJJI(Integer.valueOf(i), "type");
        SmartServiceManager.LIZJ().onNotifyCommonEvent("net_level_change", c19948512ue);
        if (this.LJFF && C235200ol.LIZ() && LiveOuterService.LLLLLLIL() != null) {
            LiveOuterService.LLLLLLIL().onEffectiveConnectionTypeChanged(i);
        }
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter
    public final void onTTNetworkStateChanged(int i) throws JSONException {
        super.onTTNetworkStateChanged(i);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", i);
            jSONObject.put("counter", LJIIIIZZ);
            jSONObject.put("event", "tt_network_status");
            jSONObject.put(Scene.SCENE_SERVICE, "network");
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.cro6", "ottnetsta1cha1", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        AppLog.recordMiscLog(AppContextManager.INSTANCE.getApplicationContext(), "app_perf", jSONObject);
        LJIIIIZZ++;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter
    public final void onNQEEffectiveConnectionTypeChanged(int i) {
        C1291980jcH c1291980jcH;
        super.onNQEEffectiveConnectionTypeChanged(i);
        C958903iC c958903iC = C533500KpN.LIZIZ;
        T value = c958903iC.getValue();
        Intrinsics.checkNotNull(value);
        if (i != ((Number) ((Pair) value).getSecond()).intValue()) {
            C958903iC c958903iC2 = C533500KpN.LIZ;
            T value2 = c958903iC.getValue();
            Intrinsics.checkNotNull(value2);
            c958903iC2.postValue(new Pair(((Pair) value2).getSecond(), Integer.valueOf(i)));
        }
        if (C1291990jcI.LIZ.LIZIZ != i) {
            if (i == -1) {
                c1291980jcH = new C1291980jcH(NetworkLevelType.FAKE_NET, i);
            } else if (i == 0) {
                c1291980jcH = new C1291980jcH(NetworkLevelType.UNKNOWN, i);
            } else if (i == 1) {
                c1291980jcH = new C1291980jcH(NetworkLevelType.OFFLINE, i);
            } else if (i == 2) {
                c1291980jcH = new C1291980jcH(NetworkLevelType.SLOW_2G, i);
            } else if (i == 3) {
                c1291980jcH = new C1291980jcH(NetworkLevelType.NORMAL_2G, i);
            } else if (i == 4) {
                c1291980jcH = new C1291980jcH(NetworkLevelType.NORMAL_3G, i);
            } else if (i == 5) {
                c1291980jcH = new C1291980jcH(NetworkLevelType.SLOW_4G, i);
            } else if (i == 6) {
                c1291980jcH = new C1291980jcH(NetworkLevelType.MODERATE_4G, i);
            } else if (i == 7) {
                c1291980jcH = new C1291980jcH(NetworkLevelType.GOOD_4G, i);
            } else if (i == 8) {
                c1291980jcH = new C1291980jcH(NetworkLevelType.EXCELLENT_4G, i);
            } else {
                c1291980jcH = new C1291980jcH(NetworkLevelType.UNDEFINED, i);
            }
            C1291990jcI.LIZ = c1291980jcH;
        }
        C789890Urw.LIZIZ.LIZ(new C786800Umx(i));
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final void onServerConfigUpdated(String str) {
        HashMap map;
        CookieMonitor.cookieCommonLog("tnc ", true);
        super.onServerConfigUpdated(str);
        try {
            JSONObject jSONObject = JSONObjectProtectorUtils.getJSONObject(new JSONObject(str), "data");
            String string = JSONObjectProtectorUtils.getString(jSONObject, "share_cookie_host_list");
            String[] strArrSplit = string.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
            ArrayList arrayList = new ArrayList();
            for (String strSubstring : strArrSplit) {
                if (strSubstring.startsWith(".")) {
                    strSubstring = strSubstring.substring(1);
                }
                arrayList.add(strSubstring);
            }
            TTTokenManager.LIZ(arrayList);
            new StringBuilder();
            CookieMonitor.cookieCustomLog(O.C("tnc shareCookieList ", string), true);
            JSONObject jSONObject2 = JSONObjectProtectorUtils.getJSONObject(jSONObject, "ttnet_http_dns_addr");
            if (jSONObject2 == null) {
                map = null;
            } else {
                map = new HashMap();
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, String.valueOf(jSONObject2.get(next)));
                }
            }
            synchronized (C13U1.LIZ) {
                IVideoPreloadManager iVideoPreloadManager = C13U1.LIZIZ;
                if (iVideoPreloadManager != null) {
                    iVideoPreloadManager.LJIILLIIL(map);
                } else {
                    C13U1.LIZJ = map;
                }
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ne.cro6", "oser1conupd", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static void LJI(String str, String str2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("internet_speed", Double.valueOf(C13Q2.LIZ().LIZ));
        eventMapBuilderNewBuilder.appendParam("network_type_start", str);
        eventMapBuilderNewBuilder.appendParam("network_type_end", str2);
        eventMapBuilderNewBuilder.appendParam("network_status", TTNetInit.getEffectiveConnectionType());
        eventMapBuilderNewBuilder.appendParam("network_speed_timestamp", String.valueOf(C13Q2.LIZ().LIZIZ));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("internet_type_switch", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.net.CronetDepeendAdapter", "com.ss.android.ugc.aweme.net.CronetDepeendAdapter", "switchNetReport", "(Ljava/lang/String;Ljava/lang/String;)V", "0");
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final void sendAppMonitorEvent(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            if ("cookie_mismatch".equals(str2)) {
                jSONObject = new JSONObject();
                jSONObject.put("ttnet_psk", str);
            }
            TerminalMonitor.monitorCommonLog(str2, jSONObject);
            if (((Boolean) SecurityLogReportAB.LIZ.getValue()).booleanValue()) {
                SecurityServiceImpl.LJIIIIZZ().LJI();
                C1242230iK2.LIZ.LIZ(str2, jSONObject);
            }
            if ("ttnet_init".equals(str2)) {
                LJ(jSONObject);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ne.cro6", "senappmoe", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final void onPublicIPsChanged(List<String> list, List<String> list2) {
        super.onPublicIPsChanged(list, list2);
        if (Build.VERSION.SDK_INT >= 26 && ((Boolean) CustomHeaderAddIpStrSetting.LIZ.getValue()).booleanValue()) {
            Bundle bundle = new Bundle();
            if (list != null && list.size() > 0) {
                StringBuilder sb = new StringBuilder();
                Iterator<String> it = list.iterator();
                if (it.hasNext()) {
                    while (true) {
                        sb.append((CharSequence) it.next());
                        if (!it.hasNext()) {
                            break;
                        } else {
                            sb.append((CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                    }
                }
                bundle.putString("client_ipv4", sb.toString());
            }
            if (list2 != null && list2.size() > 0) {
                StringBuilder sb2 = new StringBuilder();
                Iterator<String> it2 = list2.iterator();
                if (it2.hasNext()) {
                    while (true) {
                        sb2.append((CharSequence) it2.next());
                        if (!it2.hasNext()) {
                            break;
                        } else {
                            sb2.append((CharSequence) Constants.ACCEPT_TIME_SEPARATOR_SP);
                        }
                    }
                }
                bundle.putString("client_ipv6", sb2.toString());
            }
            AppLog.setCustomerHeader(bundle);
        }
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final void onMultiNetworkStateChanged(int i, int i2) {
        if (WeakNetAbility.LIZ() && this.LJFF && i != i2) {
            C13Q3.LIZJ().LIZ();
        }
        SwitchNetTask.d = i2;
        AccountProxyService.get().prefetchPhoneService().onMultiNetworkStateChanged(i, i2);
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 5) {
                        if (i2 == 6) {
                            TTVideoEngine.switchToCellularNetwork();
                            if (this.LJFF && LiveOuterService.LLLLLLIL() != null) {
                                LiveOuterService.LLLLLLIL().LJIJ();
                            }
                            TrackerAttributionWrapper.LIZLLL("weak_network_switched", "com.ss.android.ugc.aweme.net.CronetDepeendAdapter", "com.ss.android.ugc.aweme.net.CronetDepeendAdapter", "onMultiNetworkStateChanged", "(II)V", "0");
                            if (SwitchNetLogReportSetting.INSTANCE.isEnable()) {
                                String networkAccessType = NetworkUtils.getNetworkAccessType(AppContextManager.INSTANCE.getApplicationContext());
                                LJIIJJI = networkAccessType;
                                if (networkAccessType.equalsIgnoreCase("wifi")) {
                                    LJIIJJI = "4G";
                                }
                                LJI("wifi", LJIIJJI);
                            }
                        }
                    } else {
                        LJIIIZ.storeBoolean("key_has_weak_net_happened_r", true);
                        if (C855730Xaq.LIZJ.LIZ(0, "key_switch_net_permission_r") == 1 && ((Boolean) SwitchNetPreciseExp.LIZIZ.getValue()).booleanValue()) {
                            TTMultiNetwork.notifySwitchToMultiNetwork(true);
                        }
                    }
                } else {
                    if (!SwitchNetSetting.INSTANCE.isEnable()) {
                        return;
                    }
                    if (i == 6) {
                        TTVideoEngine.switchToDefaultNetwork();
                        if (this.LJFF && LiveOuterService.LLLLLLIL() != null) {
                            LiveOuterService.LLLLLLIL().LJJIIJZLJL();
                        }
                        if (SwitchNetLogReportSetting.INSTANCE.isEnable()) {
                            LJI(LJIIJJI, "wifi");
                        }
                    }
                }
            } else if (i == 6 && SwitchNetLogReportSetting.INSTANCE.isEnable()) {
                LJI(LJIIJJI, "wifi");
            }
        } else {
            if (!SwitchNetSetting.INSTANCE.isEnable()) {
                return;
            }
            TTVideoEngine.switchToDefaultNetwork();
            if (this.LJFF && LiveOuterService.LLLLLLIL() != null) {
                LiveOuterService.LLLLLLIL().LJJIIJZLJL();
            }
        }
        LJIIL.onNext(Integer.valueOf(i2));
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final void onRTTOrThroughputEstimatesComputed(int i, int i2, int i3) {
        PthreadTimer pthreadTimer;
        super.onRTTOrThroughputEstimatesComputed(i, i2, i3);
        if (WeakNetAbility.LIZ() && this.LJFF) {
            C13Q3 c13q3LIZJ = C13Q3.LIZJ();
            c13q3LIZJ.getClass();
            if (i == -1) {
                C13Q3.LJIILJJIL = 2;
                C13Q3.LJIILL = 2;
            } else if (i > 500) {
                if (C13Q3.LJIILJJIL != 2) {
                    c13q3LIZJ.LIZ();
                }
            } else if (i != -1 && i < 300 && C13Q3.LJIILJJIL != 0) {
                c13q3LIZJ.LIZ();
            }
            int i4 = C13Q3.LJIILJJIL;
            if (i4 != 1 && i4 != 2) {
                if (i4 == 0 && (pthreadTimer = C13Q3.LJIIZILJ) != null) {
                    pthreadTimer.cancel();
                    C13Q3.LJIIZILJ = null;
                }
            } else if (C13Q3.LJIIZILJ == null) {
                PthreadTimer pthreadTimer2 = new PthreadTimer("WeakNetDetectManager");
                C13Q3.LJIIZILJ = pthreadTimer2;
                pthreadTimer2.schedule(c13q3LIZJ.LJI, 2000L, ImSdkSlowDbOpCostLimitSettings.DEFAULT);
            }
        }
        LJIIJ = i3;
        if (this.LJFF && C235200ol.LIZ() && LiveOuterService.LLLLLLIL() != null) {
            LiveOuterService.LLLLLLIL().onRTTOrThroughputEstimatesComputed(i, i2, i3);
        }
    }

    @Override // com.bytedance.ttnet.cronet.AbsCronetDependAdapter, com.bytedance.frameworks.baselib.network.http.cronet.ICronetAppProvider
    public final void onPacketLossComputed(int i, double d, double d2, double d3, double d4) {
        super.onPacketLossComputed(i, d, d2, d3, d4);
        if (this.LJFF && C235200ol.LIZ() && LiveOuterService.LLLLLLIL() != null) {
            LiveOuterService.LLLLLLIL().onPacketLossComputed(i, d, d2, d3, d4);
        }
    }
}
