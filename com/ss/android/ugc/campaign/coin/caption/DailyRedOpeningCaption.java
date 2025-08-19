package com.ss.android.ugc.campaign.coin.caption;

import X.C0XUX;
import X.C0XV2;
import X.C1153700g1F;
import X.C961960b1z;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.coin.network.CaptionServer;
import com.ss.android.ugc.campaign.coin.sidebar.EnterFrom;
import com.ss.android.ugc.campaign.coin.sidebar.EnterTo;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;
import kotlin.jvm.internal.ALambdaS41S2200000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class DailyRedOpeningCaption {
    public static final DailyRedOpeningCaption LIZ = new DailyRedOpeningCaption();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) AFLambdaS321S0000000_23.get$arr$(868));

    public static C961960b1z LIZ(EnterTo enterTo, int i) {
        try {
            if (enterTo == EnterTo.DAILY) {
                return CaptionServer.LIZ.getCaptionInfo(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", Integer.valueOf(i)))).get();
            }
            if (enterTo == EnterTo.BLESSINGS) {
                return CaptionServer.LIZ.getBlessingsCaptionInfo(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("type", Integer.valueOf(i)))).get();
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.cap1.dai", "gd", "java/lang/Exception", ProfileManager.VERSION);
            CampaignLogger.INSTANCE.e("DailyRedOpeningCaption", String.valueOf(e.getMessage()));
            return null;
        }
    }

    public static String LIZIZ(String businessId, EnterFrom enterFrom) {
        Intrinsics.checkNotNullParameter(businessId, "businessId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mapBusinessIdToComponentId businessId: ");
        sb.append(businessId);
        campaignLogger.d("DailyRedOpeningCaption", StringBuilderCache.release(sb));
        if (enterFrom == EnterFrom.MASTER && Intrinsics.areEqual(businessId, "red_packet_everyday")) {
            return "side_bar_open_red_packet_caption_bubble";
        }
        EnterFrom enterFrom2 = EnterFrom.APPRENTICE;
        if (enterFrom == enterFrom2 && Intrinsics.areEqual(businessId, "red_packet_everyday")) {
            return "side_bar_open_red_packet_apprentice_caption_bubble";
        }
        if (enterFrom == enterFrom2 && Intrinsics.areEqual(businessId, "red_packet_blessings")) {
            return "side_bar_blessing_red_packet_caption_bubble";
        }
        return null;
    }

    public static void LIZLLL(C0XV2 c0xv2, C0XUX c0xux) {
        String strLIZLLL = c0xv2.LIZLLL();
        if (strLIZLLL == null) {
            CampaignLogger.INSTANCE.i("DailyRedOpeningCaption", "show Caption fail businessID null");
            return;
        }
        String strLJFF = c0xv2.LJFF();
        if (strLJFF == null) {
            CampaignLogger.INSTANCE.i("DailyRedOpeningCaption", "show Caption fail componentId null");
            return;
        }
        final ALambdaS41S2200000_20 aLambdaS41S2200000_20 = new ALambdaS41S2200000_20(strLIZLLL, c0xv2, strLJFF, c0xux, 1);
        if (c0xv2.LJII() > 0) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("caption delay:");
            sb.append(c0xv2.LJII());
            campaignLogger.i("DailyRedOpeningCaption", StringBuilderCache.release(sb));
            ThreadUtils.LIZJ(c0xv2.LJII(), new Runnable() { // from class: X.0JbU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    aLambdaS41S2200000_20.invoke();
                }
            });
            return;
        }
        aLambdaS41S2200000_20.invoke();
    }

    public static void LIZJ(EnterFrom enterFrom, EnterTo enterTo, String str, String str2, JSONObject jSONObject) {
        XReadableMap xReadableMap;
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterTo, "enterTo");
        long jLIZ = C1153700g1F.LIZ();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryGetAndShowCaption(), enterFrom:");
        sb.append(enterFrom);
        sb.append(", businessId:");
        sb.append(str);
        sb.append(", componentId:");
        sb.append(str2);
        sb.append(", data:");
        sb.append(jSONObject);
        campaignLogger.d("DailyRedOpeningCaption", StringBuilderCache.release(sb));
        try {
            if (enterFrom == EnterFrom.MASTER) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("tryGetAndShowCaption(), request api, enterFeedTime:");
                sb2.append(jLIZ);
                campaignLogger.i("DailyRedOpeningCaption", StringBuilderCache.release(sb2));
                BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new DailyRedOpeningCaption$tryGetAndShowCaption$1(enterTo, str2, str, null), 3, null);
                return;
            }
            if (enterFrom == EnterFrom.APPRENTICE && jSONObject != null) {
                Object objOpt = jSONObject.opt("js_params");
                try {
                    if ((objOpt instanceof XReadableMap) && ((XReadableMap) objOpt) != null) {
                        String strOptString = jSONObject.optString("event_time", "0");
                        Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                        Long longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strOptString);
                        int iOptInt = jSONObject.optInt("confidence_interval_s", 60) * 1000;
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("data effective, enterFeedTime:");
                        sb3.append(jLIZ);
                        sb3.append(", eventTime:");
                        sb3.append(longOrNull);
                        sb3.append(",confidenceTime:");
                        sb3.append(iOptInt);
                        campaignLogger.i("DailyRedOpeningCaption", StringBuilderCache.release(sb3));
                        try {
                            if (longOrNull != null && jLIZ - longOrNull.longValue() < iOptInt && jLIZ - longOrNull.longValue() > 0) {
                                Object objOpt2 = jSONObject.opt("js_params");
                                if ((objOpt2 instanceof XReadableMap) && (xReadableMap = (XReadableMap) objOpt2) != null) {
                                    String string = xReadableMap.getString("desc");
                                    String string2 = xReadableMap.getString("redpacket_url");
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append("tryGetAndShowCaption(), effective data : desc = ");
                                    sb4.append(string);
                                    sb4.append(", redUrl = ");
                                    sb4.append(string2);
                                    campaignLogger.i("DailyRedOpeningCaption", StringBuilderCache.release(sb4));
                                    C0XV2 c0xv2 = new C0XV2(string, string2, string2, str2, str, null, null, 0, 0, null, null, null);
                                    LIZ.getClass();
                                    LIZLLL(c0xv2, (C0XUX) LIZIZ.getValue());
                                    return;
                                }
                                return;
                            }
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("tryGetAndShowCaption(), network data , enterFeedTime:");
                            sb5.append(jLIZ);
                            sb5.append(", eventTime:");
                            sb5.append(longOrNull);
                            campaignLogger.i("DailyRedOpeningCaption", StringBuilderCache.release(sb5));
                            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new DailyRedOpeningCaption$tryGetAndShowCaption$2$2(enterTo, str2, str, null), 3, null);
                            return;
                        } catch (Exception e) {
                            e = e;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.cam.coi.cap1.dai", "trgandscap1", "java/lang/Exception", ProfileManager.VERSION);
                            CampaignLogger campaignLogger2 = CampaignLogger.INSTANCE;
                            StringBuilder sb6 = StringBuilderCache.get();
                            sb6.append("tryGetAndShowCaption(), e = ");
                            sb6.append(e.getMessage());
                            campaignLogger2.e("DailyRedOpeningCaption", StringBuilderCache.release(sb6));
                            return;
                        }
                    }
                    campaignLogger.d("DailyRedOpeningCaption", "tryGetAndShowCaption(), APPRENTICE KEY_JS_PARAMS is error");
                } catch (Exception e2) {
                    e = e2;
                }
            }
        } catch (Exception e3) {
            e = e3;
        }
    }
}
