package defpackage;

import X.C19899612ml;
import X.C21237017wz;
import Y.AConsumerS127S0100000_40;
import android.text.TextUtils;
import android.util.LruCache;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.utils.ErrorUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.feed.detail_page_panel.api.IPDetailPageApi;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPageCacheExpireTimeSetting;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPageEnableOptimizeAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.ugc.aweme.AlbumInfoStruct;
import com.ss.ugc.aweme.LVideoBriefStruct;
import defpackage.IPDetailPageCacheManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.ALambdaS133S1200000_1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class IPDetailPageCacheManager {
    public static final long LIZ = ((Number) DetailPageCacheExpireTimeSetting.LIZ.getValue()).intValue() * 1000;
    public static final Set<String> LIZIZ = Collections.synchronizedSet(new LinkedHashSet());
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(0));

    @JvmStatic
    public static final Map<String, Object> LIZ(JsonObject jsonObject) {
        String str;
        JSONObject jSONObject;
        String jSONString;
        Pair[] pairArr = new Pair[3];
        if (jsonObject == null) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        pairArr[0] = TuplesKt.to("inj_code", str);
        if (jsonObject != null && (jSONString = FormatExtensionKtKt.toJSONString(jsonObject)) != null) {
            jSONObject = new JSONObject(jSONString);
        } else {
            jSONObject = new JSONObject();
        }
        pairArr[1] = TuplesKt.to("inj_data", jSONObject);
        pairArr[2] = TuplesKt.to("inj_extra", new JSONObject());
        return MapsKt__MapsKt.mutableMapOf(pairArr);
    }

    @JvmStatic
    public static final synchronized JsonObject LIZJ(Aweme aweme, String sceneId) {
        String aid;
        Object next;
        C19899612ml c19899612ml;
        Intrinsics.checkNotNullParameter(sceneId, "sceneId");
        JsonObject jsonObject = null;
        if (aweme == null) {
            aid = null;
        } else {
            aid = aweme.getAid();
        }
        if (TextUtils.isEmpty(aid) || !((Boolean) DetailPageEnableOptimizeAB.LIZ.getValue()).booleanValue()) {
            return null;
        }
        Iterator it = ((LruCache) LIZJ.getValue()).snapshot().entrySet().iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((Map.Entry) next).getKey(), aid)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        if (entry != null && (c19899612ml = (C19899612ml) entry.getValue()) != null) {
            if (System.currentTimeMillis() - c19899612ml.LIZJ < LIZ) {
                ALog.d("IPDetailPageCacheManager", "拿到缓存");
                LIZIZ("ce_data_inj_get_cache_result", aweme, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result_code", "0"), TuplesKt.to("sciene_id", sceneId)));
                jsonObject = c19899612ml.LIZIZ;
            } else {
                ((LruCache) LIZJ.getValue()).remove(c19899612ml.LIZ);
                ALog.d("IPDetailPageCacheManager", "缓存过期");
                LIZIZ("ce_data_inj_get_cache_result", aweme, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("result_code", "4"), TuplesKt.to("sciene_id", sceneId)));
            }
        }
        return jsonObject;
    }

    public static void LIZIZ(String str, Aweme aweme, Map map) {
        UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, false, new ALambdaS133S1200000_1(str, (String) map, (Map<String, String>) aweme, (Aweme) 0));
    }

    @JvmStatic
    public static final synchronized void LIZLLL(final Aweme aweme, String str, String str2, String str3, final String sceneId) {
        String str4;
        AlbumInfoStruct albumInfoStruct;
        String str5 = str2;
        synchronized (IPDetailPageCacheManager.class) {
            Intrinsics.checkNotNullParameter(sceneId, "sceneId");
            if (!((Boolean) DetailPageEnableOptimizeAB.LIZ.getValue()).booleanValue()) {
                return;
            }
            if (aweme == null) {
                return;
            }
            final String aid = aweme.getAid();
            if (aid == null) {
                return;
            }
            LVideoBriefStruct lVideoBriefStruct = aweme.lvideoBrief;
            if (lVideoBriefStruct == null || (albumInfoStruct = lVideoBriefStruct.albumInfo) == null || (str4 = albumInfoStruct.compassId) == null) {
                if (str3 == null) {
                    return;
                } else {
                    str4 = str3;
                }
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("put: awemeId=");
            sb.append(aid);
            sb.append(", cid=");
            sb.append(str4);
            sb.append(", from=");
            sb.append(str);
            sb.append(", previousPage=");
            sb.append(str5);
            ALog.d("IPDetailPageCacheManager", StringBuilderCache.release(sb));
            if (LIZJ(aweme, sceneId) != null) {
                return;
            }
            Set<String> set = LIZIZ;
            if (set.contains(aid)) {
                return;
            }
            set.add(aid);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("put: 开始预请求 awemeId=");
            sb2.append(aid);
            sb2.append(", cid=");
            sb2.append(str4);
            sb2.append(", from=");
            sb2.append(str);
            sb2.append(", previousPage=");
            sb2.append(str5);
            ALog.d("IPDetailPageCacheManager", StringBuilderCache.release(sb2));
            LIZIZ("ce_data_inj_pre_request", aweme, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("sciene_id", sceneId)));
            final long jCurrentTimeMillis = System.currentTimeMillis();
            IPDetailPageApi.LIZ.getClass();
            Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder(Api.LIZIZ).build().create(IPDetailPageApi.class);
            Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
            IPDetailPageApi iPDetailPageApi = (IPDetailPageApi) objCreate;
            if (str5 == null) {
                str5 = "";
            }
            iPDetailPageApi.getCardFeed(str4, aid, false, "", str, str5, true).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).doFinally(new Action() { // from class: X.12qV
                @Override // io.reactivex.functions.Action
                public final void run() {
                    IPDetailPageCacheManager.LIZIZ.remove(aid);
                }
            }).subscribe(new AConsumerS127S0100000_40((Function1) new Function1<JsonObject, Unit>() { // from class: IPDetailPageCacheManager$put$2
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(JsonObject jsonObject) {
                    JsonObject jsonObject2 = jsonObject;
                    LruCache lruCache = (LruCache) IPDetailPageCacheManager.LIZJ.getValue();
                    String str6 = aid;
                    Intrinsics.checkNotNull(jsonObject2);
                    lruCache.put(str6, new C19899612ml(str6, jsonObject2));
                    IPDetailPageCacheManager.LIZIZ("ce_data_inj_save_cache", aweme, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("sciene_id", sceneId)));
                    Aweme aweme2 = aweme;
                    Pair[] pairArr = new Pair[4];
                    pairArr[0] = TuplesKt.to("sciene_id", sceneId);
                    pairArr[1] = TuplesKt.to("load_status", ProfileManager.VERSION);
                    pairArr[2] = TuplesKt.to("load_duration", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
                    String string = Integer.valueOf(jsonObject2.size()).toString();
                    if (string == null) {
                        string = "";
                    }
                    pairArr[3] = TuplesKt.to("receive_length", string);
                    IPDetailPageCacheManager.LIZIZ("ce_data_inj_request_result", aweme2, MapsKt__MapsKt.mutableMapOf(pairArr));
                    return Unit.INSTANCE;
                }
            }, 0), new AConsumerS127S0100000_40((Function1) new Function1<Throwable, Unit>() { // from class: IPDetailPageCacheManager$put$3
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Throwable th) {
                    Throwable th2 = th;
                    ALog.e("IPDetailPageCacheManager", "getCardFeed error", th2);
                    Set<String> set2 = IPDetailPageCacheManager.LIZIZ;
                    Aweme aweme2 = aweme;
                    Intrinsics.checkNotNull(th2);
                    IPDetailPageCacheManager.LIZIZ("ce_data_inj_request_result", aweme2, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("sciene_id", sceneId), TuplesKt.to("load_status", "0"), TuplesKt.to("load_duration", String.valueOf(System.currentTimeMillis() - jCurrentTimeMillis)), TuplesKt.to("error_code", String.valueOf(C21237017wz.LIZ(th2))), TuplesKt.to("error_msg", String.valueOf(ErrorUtilsKt.errorMsg(th2)))));
                    return Unit.INSTANCE;
                }
            }, 0));
        }
    }
}
