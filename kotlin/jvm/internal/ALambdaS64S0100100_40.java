package kotlin.jvm.internal;

import X.C20282514Hs;
import android.content.SharedPreferences;
import android.os.SystemClock;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.livesdk.livecommerce.live.channel.LiveChannelService;
import com.bytedance.android.livesdk.livecommerce.utils.EComABUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.hangout.cache.HangoutCardDataManager;
import com.bytedance.ies.ugc.aweme.hangout.feed.api.CardRequestParam;
import com.bytedance.ies.ugc.aweme.hangout.feed.bean.CardListResponse;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonNull;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes36.dex */
public class ALambdaS64S0100100_40 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS64S0100100_40 aLambdaS64S0100100_40, Object obj) {
        HangoutCardDataManager hangoutCardDataManager = HangoutCardDataManager.LIZ;
        HangoutCardDataManager.LIZJ((CardRequestParam.PullTrigger) aLambdaS64S0100100_40.l0, aLambdaS64S0100100_40.j1, (CardListResponse) obj, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS64S0100100_40 aLambdaS64S0100100_40, Object obj) {
        HangoutCardDataManager hangoutCardDataManager = HangoutCardDataManager.LIZ;
        HangoutCardDataManager.LIZJ((CardRequestParam.PullTrigger) aLambdaS64S0100100_40.l0, aLambdaS64S0100100_40.j1, null, (Throwable) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS64S0100100_40 aLambdaS64S0100100_40, Object obj) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        final C20282514Hs c20282514Hs = (C20282514Hs) obj;
        try {
            SharedPreferences sharedPreferences = LiveChannelService.LJI;
            LinkedHashMap linkedHashMap = null;
            if (sharedPreferences != null) {
                editorEdit = sharedPreferences.edit();
            } else {
                editorEdit = null;
            }
            ((LiveChannelService) aLambdaS64S0100100_40.l0).LIZIZ.put("status_code", String.valueOf(c20282514Hs.statusCode));
            ((LiveChannelService) aLambdaS64S0100100_40.l0).LIZIZ.put("failed_reason", c20282514Hs.statusMessage);
            if (c20282514Hs.statusCode == 0) {
                ((LiveChannelService) aLambdaS64S0100100_40.l0).LIZIZ.put("prefetch_status", ProfileManager.VERSION);
                linkedHashMap = new LinkedHashMap();
                String strLIZIZ = EComABUtils.getEcLiveChannelPrefetchOpt().LIZIZ();
                Intrinsics.checkNotNull(c20282514Hs);
                linkedHashMap.put(strLIZIZ, new Object(c20282514Hs) { // from class: X.14Hr

                    @SerializedName("GYLList")
                    public JsonObject LIZ;

                    @SerializedName("live_square")
                    public JsonObject LIZIZ;

                    @SerializedName("TabList")
                    public JsonObject LIZJ;

                    @SerializedName("LIVE_APP")
                    public JsonObject LIZLLL;

                    public static JsonElement LIZ(JsonArray jsonArray) {
                        if (jsonArray == null) {
                            JsonNull INSTANCE = JsonNull.INSTANCE;
                            Intrinsics.checkNotNullExpressionValue(INSTANCE, "INSTANCE");
                            return INSTANCE;
                        }
                        if (jsonArray.size() <= 0) {
                            JsonNull INSTANCE2 = JsonNull.INSTANCE;
                            Intrinsics.checkNotNullExpressionValue(INSTANCE2, "INSTANCE");
                            return INSTANCE2;
                        }
                        JsonElement jsonElement = jsonArray.get(0);
                        Intrinsics.checkNotNullExpressionValue(jsonElement, "get(...)");
                        return jsonElement;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:120:0x03b5  */
                    {
                        /*
                            Method dump skipped, instructions count: 969
                            To view this dump add '--comments-level debug' option
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C20282414Hr.<init>(X.14Hs):void");
                    }
                });
            } else {
                ((LiveChannelService) aLambdaS64S0100100_40.l0).LIZIZ.put("prefetch_status", "0");
            }
            ((LiveChannelService) aLambdaS64S0100100_40.l0).LIZJ.put("time_usage", Long.valueOf(SystemClock.uptimeMillis() - aLambdaS64S0100100_40.j1));
            if (linkedHashMap != null) {
                ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag("LiveChannelService");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("requestGylApi result = ");
                Gson gson = LiveChannelService.LJ;
                sb.append(gson.toJson(linkedHashMap));
                eCLoggerTag.i(StringBuilderCache.release(sb));
                if (editorEdit != null && (editorPutString = editorEdit.putString("ecom_live_square_injection_mall_tab", gson.toJson(linkedHashMap))) != null) {
                    editorPutString.apply();
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.liv.l.cha1.LiveChannelService$requestGylApi$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ((LiveChannelService) aLambdaS64S0100100_40.l0).LIZIZ.put("prefetch_status", "0");
            ((LiveChannelService) aLambdaS64S0100100_40.l0).LIZIZ.put("status_code", "-10101");
            ((LiveChannelService) aLambdaS64S0100100_40.l0).LIZIZ.put("failed_reason", String.valueOf(th.getMessage()));
            ECExceptionMonitor.ensureNotReachHere(th);
        }
        ((LiveChannelService) aLambdaS64S0100100_40.l0).LIZ();
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS64S0100100_40(CardRequestParam.PullTrigger pullTrigger, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = pullTrigger;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS64S0100100_40(LiveChannelService liveChannelService, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = liveChannelService;
        this.j1 = j;
    }
}
