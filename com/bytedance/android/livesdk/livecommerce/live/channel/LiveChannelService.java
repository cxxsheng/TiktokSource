package com.bytedance.android.livesdk.livecommerce.live.channel;

import X.C0OY9;
import X.C14I6;
import X.C19884912kO;
import X.InterfaceC19884712kM;
import Y.AConsumerS127S0100000_40;
import android.content.Context;
import android.content.SharedPreferences;
import android.os.MessageQueue;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.live.api.commerce.live.channel.ILiveChannelService;
import com.bytedance.android.ec.model.ECApiData;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECSPService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.android.livesdk.livecommerce.model.FilterNullArrayList;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS64S0100100_40;

/* loaded from: classes36.dex */
public final class LiveChannelService implements ILiveChannelService {
    public static final Companion LIZLLL = new Companion();
    public static final Gson LJ = new Gson();
    public static final JsonParser LJFF = new JsonParser();
    public static final SharedPreferences LJI;
    public static final LiveChannelService LJII;
    public MessageQueue.IdleHandler LIZ;
    public Map<String, String> LIZIZ = new LinkedHashMap();
    public Map<String, Number> LIZJ = new LinkedHashMap();

    @JvmStatic
    public static final LiveChannelService getInstance() {
        return LIZLLL.getInstance();
    }

    public static final class Companion {
        @JvmStatic
        public final LiveChannelService getInstance() {
            return LiveChannelService.LJII;
        }
    }

    @Override // com.bytedance.android.ec.live.api.commerce.live.channel.ILiveChannelService
    public final void unregisterLiveChannelPrefetchHandler() {
        MessageQueue.IdleHandler idleHandler = this.LIZ;
        if (idleHandler != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().getQueue().removeIdleHandler(idleHandler);
        }
    }

    public final void LIZ() {
        IECMonitorService iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class);
        if (iECMonitorService != null) {
            iECMonitorService.monitorEvent("live_channel_client_prefetch", BtmExtKt.buildJSONObject(this.LIZIZ), BtmExtKt.buildJSONObject(this.LIZJ), null);
        }
    }

    @Override // com.bytedance.android.ec.live.api.commerce.live.channel.ILiveChannelService
    public final void onEnterLiveChannel() {
        ECLogService.INSTANCE.tag("LiveChannelService").d("onEnterLiveChannel");
        ECSPService.INSTANCE.setBoolean("ec_live_channel_has_entered_live_channel", true);
    }

    static {
        SharedPreferences sharedPreferences;
        Context applicationContext = ECAppInfoService.INSTANCE.getApplicationContext();
        if (applicationContext != null) {
            sharedPreferences = KevaSpAopHook.getSharedPreferences(applicationContext, "js_kv_methods_20191113", 0);
        } else {
            sharedPreferences = null;
        }
        LJI = sharedPreferences;
        LJII = new LiveChannelService();
    }

    public final void LIZIZ() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        ECLogService.INSTANCE.tag("LiveChannelService").i("requestGylApi start");
        final ArrayList arrayList = new ArrayList();
        arrayList.add(C19884912kO.LIZ("can_apply_coupon", ProfileManager.VERSION));
        arrayList.add(C19884912kO.LIZ("count", "10"));
        arrayList.add(C19884912kO.LIZ("cursor", "0"));
        arrayList.add(C19884912kO.LIZ("ecom_scene_id", "1099,1031"));
        arrayList.add(C19884912kO.LIZ("feature_version", "new_operate_resource"));
        arrayList.add(C19884912kO.LIZ("only_entrance", "0"));
        arrayList.add(C19884912kO.LIZ("page_name", "ecom_live_channel"));
        arrayList.add(C19884912kO.LIZ("page_num", ProfileManager.VERSION));
        arrayList.add(C19884912kO.LIZ("preload", "0"));
        arrayList.add(C19884912kO.LIZ("recommend_back_up_offset", "0"));
        arrayList.add(C19884912kO.LIZ("render_purchase", ProfileManager.VERSION));
        arrayList.add(C19884912kO.LIZ("server_force_insert", ProfileManager.VERSION));
        arrayList.add(C19884912kO.LIZ("with_live_product", ProfileManager.VERSION));
        arrayList.add(C19884912kO.LIZ("with_tabs", ProfileManager.VERSION));
        arrayList.add(C19884912kO.LIZ("latch_prefetch_type", "native_prefetch"));
        arrayList.add(C19884912kO.LIZ("feature_version", "new_operate_resource"));
        arrayList.add(C19884912kO.LIZ("enter_from", "homepage_bottom_tab__xtab_homepage_mall_tab_live"));
        C0OY9.LIZIZ("https://ecom.snssdk.com/live/channel/common/favorite/feed", new InterfaceC19884712kM() { // from class: X.12kl
            @Override // X.InterfaceC19884712kM
            public final C21386718g2 execute() {
                List list = arrayList;
                FilterNullArrayList filterNullArrayList = new FilterNullArrayList();
                filterNullArrayList.addAll(list);
                return C0OY9.LIZJ((ECApiData) GsonProtectorUtils.fromJson(C19871112iA.LIZ, C0OY9.LIZLLL("https://ecom.snssdk.com/live/channel/common/favorite/feed", filterNullArrayList), C20282514Hs.class), C19884412kJ.LIZ(filterNullArrayList), null);
            }
        }).subscribe(new AConsumerS127S0100000_40((Function1) new ALambdaS64S0100100_40(this, jUptimeMillis, 0), 2));
    }

    @Override // com.bytedance.android.ec.live.api.commerce.live.channel.ILiveChannelService
    public final void registerLiveChannelPrefetchHandler() {
        String string;
        final long jUptimeMillis = SystemClock.uptimeMillis();
        this.LIZIZ = new HashMap();
        this.LIZJ = new HashMap();
        final C14I6 ecLiveChannelPrefetchOpt = EComABUtils.getEcLiveChannelPrefetchOpt();
        final boolean z = ECSPService.INSTANCE.getBoolean("ec_live_channel_has_entered_live_channel", false);
        this.LIZIZ.put("strategy", String.valueOf(ecLiveChannelPrefetchOpt.LIZ()));
        this.LIZIZ.put("has_entered", String.valueOf(z));
        ECLogService eCLogService = ECLogService.INSTANCE;
        ECLogService.ECLogger eCLoggerTag = eCLogService.tag("LiveChannelService");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("registerHandler，optSettings=");
        sb.append(ecLiveChannelPrefetchOpt.LIZ());
        sb.append(",debugMode=");
        sb.append(EComABUtils.getEcLiveChannelPrefetchOptDebug());
        eCLoggerTag.i(StringBuilderCache.release(sb));
        if (ECAppInfoService.INSTANCE.isDebugOrLocalTest() && EComABUtils.getEcLiveChannelPrefetchOptDebug()) {
            MessageQueue.IdleHandler idleHandler = new MessageQueue.IdleHandler() { // from class: X.14I9
                @Override // android.os.MessageQueue.IdleHandler
                public final boolean queueIdle() {
                    this.LIZ.LIZIZ();
                    return false;
                }
            };
            this.LIZ = idleHandler;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().getQueue().addIdleHandler(idleHandler);
            return;
        }
        if (ecLiveChannelPrefetchOpt.LIZ() == 0) {
            this.LIZIZ.put("prefetch_status", GeckoXAdapter.INVALID_BUCKET_ID);
            this.LIZIZ.put("status_code", "-10099");
            ILogger.DefaultImpls.e$default(eCLogService.tag("LiveChannelService"), "registerLiveChannelPrefetchHandler，not hit experiment", null, 2, null);
            LIZ();
            return;
        }
        SharedPreferences sharedPreferences = LJI;
        String str = "";
        if (sharedPreferences != null && (string = sharedPreferences.getString("ecom_live_square_injection_mall_tab", "")) != null) {
            str = string;
        }
        if (str.length() != 0) {
            try {
                GsonProtectorUtils.parse(LJFF, str);
                this.LIZIZ.put("status_code", "-10100");
                this.LIZIZ.put("prefetch_status", GeckoXAdapter.INVALID_BUCKET_ID);
                ILogger.DefaultImpls.e$default(ECLogService.INSTANCE.tag("LiveChannelService"), "registerLiveChannelPrefetchHandler，already have prefetch data", null, 2, null);
                LIZ();
                return;
            } catch (JsonParseException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.l.cha1.liv659", "isvaljd", "com/google/gson/JsonParseException", ProfileManager.VERSION);
            }
        }
        MessageQueue.IdleHandler idleHandler2 = new MessageQueue.IdleHandler() { // from class: X.14I8
            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                this.LIZ.LIZJ.put("start_time", Long.valueOf(SystemClock.uptimeMillis() - jUptimeMillis));
                if (ecLiveChannelPrefetchOpt.LIZ() == 2 || (ecLiveChannelPrefetchOpt.LIZ() == 1 && z)) {
                    this.LIZ.LIZIZ();
                    return false;
                }
                return false;
            }
        };
        this.LIZ = idleHandler2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper().getQueue().addIdleHandler(idleHandler2);
    }
}
