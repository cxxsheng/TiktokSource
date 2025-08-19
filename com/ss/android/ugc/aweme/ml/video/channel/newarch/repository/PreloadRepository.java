package com.ss.android.ugc.aweme.ml.video.channel.newarch.repository;

import O.O;
import X.C09I9;
import X.C1292660jdN;
import X.C18QS;
import X.C1AZY;
import X.C20293014Lt;
import X.C21331418Td;
import X.C2202831B3e;
import X.C2202971B3s;
import X.C2203201B4p;
import X.C2203211B4q;
import X.C2203221B4r;
import X.C2203231B4s;
import X.C2203241B4t;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bdinstall.Level;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.google.gson.stream.JsonReader;
import com.ss.android.common.applog.NetUtil;
import com.ss.android.ugc.aweme.commercialize.service.FeedAdServiceImpl;
import com.ss.android.ugc.aweme.jingxuan.core.api.IAwemeJingxuanService;
import com.ss.android.ugc.aweme.ml.video.channel.abtest.MLChannelFirstFeedReadOpt;
import com.ss.android.ugc.aweme.ml.video.channel.network.api.MLVideoChannelApi;
import com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse;
import com.ss.android.ugc.aweme.ml.video.channel.repository.cache.MLVideoChannelCacheManager;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.OutFlowParams;
import com.ss.android.ugc.aweme.ml.video.channel.repository.params.PullType;
import com.ss.android.ugc.aweme.ml.video.channel.service.monitor.PageMonitor;
import com.ss.android.ugc.aweme.ml.video.channel.utils.CardUIUtilsKt;
import com.ss.android.ugc.core.fastloader.preload.CacheStatus;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.io.StringReader;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Deferred;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public final class PreloadRepository {
    public static Deferred<MLViewChannelResponse> LIZIZ;
    public static volatile boolean LIZLLL;
    public static volatile boolean LJ;
    public static volatile boolean LJFF;
    public static volatile boolean LJI;
    public static volatile boolean LJII;
    public static SsResponse<?> LJIIIIZZ;
    public static volatile int LJIIIZ;
    public static volatile boolean LJIIJ;
    public static volatile int LJIIJJI;
    public static volatile boolean LJIIL;
    public static volatile boolean LJIILIIL;
    public static final PreloadRepository LIZ = new PreloadRepository();
    public static volatile boolean LIZJ = true;
    public static final Lazy LJIILJJIL = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(482));
    public static final Lazy LJIILL = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(483));

    /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
    public static void LIZJ(boolean z) {
        if (z && !LIZJ) {
            return;
        }
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new PreloadRepository$firstRefreshPreloadStart$1(z, null), 3, null);
        LIZJ = false;
    }

    public static Pair LIZ(boolean z) {
        long jCurrentTimeMillis = System.currentTimeMillis();
        OutFlowParams outFlowParams = new OutFlowParams(0);
        outFlowParams.LJ = true;
        MLVideoChannelCacheManager.LIZ.getClass();
        PullType pullType = MLVideoChannelCacheManager.LJFF;
        if (pullType == null) {
            pullType = PullType.FIRST_REQUEST;
        }
        outFlowParams.LJ(pullType);
        MLVideoChannelCacheManager.LJFF = null;
        C2202831B3e c2202831B3eLIZIZ = outFlowParams.LIZIZ();
        Map queryMap = MapsKt__MapsKt.toMutableMap(c2202831B3eLIZIZ.LIZ);
        if (z) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            NetUtil.putCommonParamsWithLevel(linkedHashMap, true, Level.L1);
            queryMap.putAll(linkedHashMap);
        }
        IAwemeJingxuanService.LIZ.getClass();
        C2202971B3s.LIZ().LJIIJJI();
        outFlowParams.LJII = c2202831B3eLIZIZ.LIZIZ.containsKey("diversion_insert");
        Map<String, String> fieldMap = c2202831B3eLIZIZ.LIZIZ;
        Intrinsics.checkNotNullParameter(queryMap, "queryMap");
        Intrinsics.checkNotNullParameter(fieldMap, "fieldMap");
        C2202831B3e c2202831B3e = new C2202831B3e(queryMap, fieldMap);
        Lazy lazy = PageMonitor.LIZ;
        PageMonitor.LJLJJL = System.currentTimeMillis() - jCurrentTimeMillis;
        return new Pair(outFlowParams, c2202831B3e);
    }

    public static MLViewChannelResponse LIZLLL(SsResponse ssResponse) {
        ArrayList arrayList;
        Unit unit;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONArray jSONArrayOptJSONArray;
        String str;
        C2203221B4r c2203221B4r;
        C2203211B4q c2203211B4q;
        ArrayList<String> arrayList2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Lazy lazy = PageMonitor.LIZ;
        Object objBody = ssResponse.body();
        Intrinsics.checkNotNull(objBody, "null cannot be cast to non-null type com.bytedance.retrofit2.mime.TypedByteArray");
        byte[] bytes = ((TypedByteArray) objBody).getBytes();
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        Charset UTF_8 = StandardCharsets.UTF_8;
        Intrinsics.checkNotNullExpressionValue(UTF_8, "UTF_8");
        String str2 = new String(bytes, UTF_8);
        PageMonitor.LJLILLLLZI = System.currentTimeMillis() - jCurrentTimeMillis;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("耗时了1 ");
        sb.append(PageMonitor.LJLILLLLZI);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        C2203231B4s.LIZ.getClass();
        int iLIZJ = MLChannelFirstFeedReadOpt.LIZ().LIZJ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("耗时了,getCoverListData类型: ");
        sb2.append(iLIZJ);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb2));
        int i = 0;
        if (iLIZJ != 1) {
            if (iLIZJ != 2) {
                if (iLIZJ != 3) {
                    arrayList = null;
                } else {
                    arrayList = new ArrayList();
                    try {
                        Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("small_card_url\"[^}]*\"url_list\"\\s*:\\s*\\[\\s*\"(.+?)\",", 32);
                        Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(...)");
                        Matcher matcher = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(str2);
                        Intrinsics.checkNotNullExpressionValue(matcher, "matcher(...)");
                        while (matcher.find()) {
                            i++;
                            if (i <= MLChannelFirstFeedReadOpt.LIZ().LIZIZ()) {
                                String strGroup = matcher.group(1);
                                Intrinsics.checkNotNullExpressionValue(strGroup, "group(...)");
                                arrayList.add(StringsKt__StringsJVMKt.replace$default(strGroup, "\\u0026", "&", false, 4, (Object) null));
                            }
                        }
                        C21331418Td.LIZIZ("耗时了,提取到的 URL 列表 3：");
                        Iterator it = arrayList.iterator();
                        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                        while (it.hasNext()) {
                            Object next = it.next();
                            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
                            C21331418Td.LIZIZ((String) next);
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ml.vi.cha1.new9.rep.JsonUtil", "coverListDataZengze", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            } else {
                arrayList = new ArrayList();
                JsonReader jsonReader = new JsonReader(new StringReader(str2));
                try {
                    C2203201B4p c2203201B4p = new C2203201B4p();
                    C2203231B4s.LIZ(jsonReader, c2203201B4p);
                    ArrayList<C2203241B4t> arrayList3 = c2203201B4p.LIZ;
                    if (arrayList3 != null) {
                        Iterator<C2203241B4t> it2 = arrayList3.iterator();
                        int i2 = 0;
                        while (it2.hasNext()) {
                            C2203241B4t next2 = it2.next();
                            i2++;
                            if (i2 <= MLChannelFirstFeedReadOpt.LIZ().LIZIZ()) {
                                if (next2 == null || (c2203221B4r = next2.LIZ) == null || (c2203211B4q = c2203221B4r.LIZ) == null || (arrayList2 = c2203211B4q.LIZ) == null || (str = arrayList2.get(0)) == null) {
                                    str = "";
                                }
                                arrayList.add(str);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.ml.vi.cha1.new9.rep.JsonUtil", "coverListDataGJsonObject", "java/lang/Throwable", ProfileManager.VERSION);
                    C21331418Td.LIZIZ("coverListDataGJsonObject, error, " + th2);
                }
                C21331418Td.LIZIZ("耗时了,提取到的 URL 列表 2：");
                Iterator it3 = arrayList.iterator();
                Intrinsics.checkNotNullExpressionValue(it3, "iterator(...)");
                while (it3.hasNext()) {
                    Object next3 = it3.next();
                    Intrinsics.checkNotNullExpressionValue(next3, "next(...)");
                    C21331418Td.LIZIZ((String) next3);
                }
            }
        } else {
            arrayList = new ArrayList();
            try {
                JSONArray jSONArrayOptJSONArray2 = new JSONObject(str2).optJSONArray("aweme_list");
                if (jSONArrayOptJSONArray2 != null) {
                    int length = jSONArrayOptJSONArray2.length();
                    int i3 = 0;
                    for (int i4 = 0; i4 < length; i4++) {
                        JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray2, i4);
                        Intrinsics.checkNotNullExpressionValue(jSONObject, "this.getJSONObject(i)");
                        i3++;
                        if (i3 <= MLChannelFirstFeedReadOpt.LIZ().LIZIZ() && (jSONObjectOptJSONObject = jSONObject.optJSONObject("chan_feed_video")) != null && (jSONObjectOptJSONObject2 = jSONObjectOptJSONObject.optJSONObject("small_card_url")) != null && (jSONArrayOptJSONArray = jSONObjectOptJSONObject2.optJSONArray("url_list")) != null && jSONArrayOptJSONArray.length() >= 0) {
                            arrayList.add(jSONArrayOptJSONArray.optString(0));
                        }
                    }
                    unit = Unit.INSTANCE;
                } else {
                    unit = null;
                }
                Result.m1866constructorimpl(unit);
            } catch (Throwable th3) {
                CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.ml.vi.cha1.new9.rep.JsonUtil", "coverListDataJsonObject", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th3));
            }
            C21331418Td.LIZIZ("耗时了,提取到的 URL 列表 1：");
            Iterator it4 = arrayList.iterator();
            Intrinsics.checkNotNullExpressionValue(it4, "iterator(...)");
            while (it4.hasNext()) {
                Object next4 = it4.next();
                Intrinsics.checkNotNullExpressionValue(next4, "next(...)");
                C21331418Td.LIZIZ((String) next4);
            }
        }
        Lazy lazy2 = PageMonitor.LIZ;
        PageMonitor.LJLJI = System.currentTimeMillis() - jCurrentTimeMillis;
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("耗时了2 ");
        sb3.append(PageMonitor.LJLJI);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb3));
        CardUIUtilsKt.LJI(arrayList);
        MLViewChannelResponse mLViewChannelResponse = (MLViewChannelResponse) GsonProtectorUtils.fromJson(C18QS.LIZ(C18QS.LIZ), str2, MLViewChannelResponse.class);
        PageMonitor.LJLJJI = System.currentTimeMillis() - jCurrentTimeMillis;
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("耗时了4 ");
        sb4.append(PageMonitor.LJLJJI);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb4));
        Intrinsics.checkNotNull(mLViewChannelResponse);
        return mLViewChannelResponse;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01cb  */
    /* JADX WARN: Type inference failed for: r0v23, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v24, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r0v8, types: [T, java.lang.Object] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(kotlin.coroutines.Continuation<? super kotlin.Pair<com.ss.android.ugc.aweme.ml.video.channel.repository.params.OutFlowParams, com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse>> r16) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 567
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.ml.video.channel.newarch.repository.PreloadRepository.LIZIZ(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void LJ(SsResponse ssResponse, MLViewChannelResponse mLViewChannelResponse) {
        Map<String, Number> mapLIZIZ;
        CacheStatus cacheStatus;
        if (PageMonitor.LJJJJI == 0) {
            PageMonitor.LJJJJI = SystemClock.uptimeMillis();
        }
        C1AZY c1azy = C1AZY.LJIILL;
        long j = c1azy.LIZIZ;
        boolean z = false;
        status = 0;
        int status = 0;
        if (LJII && LJIIIIZZ != null) {
            MLVideoChannelApi.LIZ.getClass();
            C20293014Lt c20293014Lt = MLVideoChannelApi.Companion.LIZIZ.LIZIZ;
            if (c20293014Lt != null && (cacheStatus = c20293014Lt.LIZ) != null) {
                status = cacheStatus.getStatus();
            }
            PageMonitor.LJLIL = status;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("命中preload type : ");
            sb.append(PageMonitor.LJLIL);
            C21331418Td.LIZIZ(StringBuilderCache.release(sb));
            SsResponse<?> ssResponse2 = LJIIIIZZ;
            Intrinsics.checkNotNull(ssResponse2);
            mapLIZIZ = C1292660jdN.LIZIZ(ssResponse2, j);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("命中preload type : preloadSuccess: ");
            sb2.append(LJII);
            sb2.append(", preloadResponse: ");
            if (LJIIIIZZ != null) {
                z = true;
            }
            sb2.append(z);
            C21331418Td.LIZIZ(StringBuilderCache.release(sb2));
            mapLIZIZ = C1292660jdN.LIZIZ(ssResponse, j);
        }
        c1azy.LIZLLL(mLViewChannelResponse, new C09I9(mLViewChannelResponse), mapLIZIZ);
        PageMonitor.LJIIIIZZ(ssResponse, "首刷正式发出");
        LJIIIIZZ = null;
        LJIIJ = true;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [T, kotlin.Unit] */
    public static void LJFF(Map map, SsResponse ssResponse, MLViewChannelResponse mLViewChannelResponse) throws NumberFormatException {
        int i;
        List<Header> listHeaders;
        try {
            String str = (String) map.get("pull_type");
            if (str != null) {
                i = Integer.parseInt(str);
            } else {
                i = 0;
            }
            FeedAdServiceImpl.LIZLLL().LIZJ(Integer.valueOf(i), mLViewChannelResponse.getFeedList());
            if (ssResponse != null && (listHeaders = ssResponse.headers()) != null) {
                String value = "";
                Iterator<Header> it = listHeaders.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    Header next = it.next();
                    String lowerCase = null;
                    if (next == null) {
                        break;
                    }
                    String name = next.getName();
                    if (name != null) {
                        lowerCase = name.toLowerCase();
                        Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                    }
                    if (Intrinsics.areEqual(lowerCase, "provider")) {
                        value = next.getValue();
                        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                        break;
                    }
                }
                if (value.length() > 0) {
                    mLViewChannelResponse.LJJLIIJ(value);
                }
            }
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                C21331418Td.LIZIZ("handleInterceptor, MLVideoChannelApi addInterceptor");
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ml.vi.cha1.new9.rep.PreloadRepository", "handleInterceptor", "java/lang/Exception", ProfileManager.VERSION);
            C21331418Td.LJFF(O.C("firstRefreshPreloadRequestParams 错误 error: ", e.getMessage()));
        }
    }
}
