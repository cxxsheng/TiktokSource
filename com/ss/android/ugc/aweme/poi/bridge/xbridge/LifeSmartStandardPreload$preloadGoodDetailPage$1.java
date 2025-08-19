package com.ss.android.ugc.aweme.poi.bridge.xbridge;

import X.C1002310c54;
import X.C13IQ;
import X.C13IS;
import X.C1511740pKj;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.poi.bean.DetailEnterPage;
import com.ss.android.ugc.aweme.poi.bean.PoiBizCode;
import com.ss.android.ugc.aweme.poi.service.IGoodsDetailService;
import com.ss.android.ugc.aweme.trade.goods.GoodsDetailServiceImpl;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import org.json.JSONArray;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.bridge.xbridge.LifeSmartStandardPreload$preloadGoodDetailPage$1", f = "LifeSmartStandardPreload.kt", i = {0}, l = {375}, m = "invokeSuspend", n = {"spuList"}, s = {"L$3"})
/* loaded from: classes36.dex */
public final class LifeSmartStandardPreload$preloadGoodDetailPage$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ String $goodDetailEnterPage;
    public final /* synthetic */ PTYTaskData $outputDataPTY;
    public final /* synthetic */ PitayaLifeSmartPreloadViewModel $pitayaVM;
    public Object L$0;
    public Object L$1;
    public Object L$2;
    public Object L$3;
    public int label;
    public final /* synthetic */ LifeSmartStandardPreload this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LifeSmartStandardPreload$preloadGoodDetailPage$1(PTYTaskData pTYTaskData, LifeSmartStandardPreload lifeSmartStandardPreload, PitayaLifeSmartPreloadViewModel pitayaLifeSmartPreloadViewModel, String str, Continuation<? super LifeSmartStandardPreload$preloadGoodDetailPage$1> continuation) {
        super(2, continuation);
        this.$outputDataPTY = pTYTaskData;
        this.this$0 = lifeSmartStandardPreload;
        this.$pitayaVM = pitayaLifeSmartPreloadViewModel;
        this.$goodDetailEnterPage = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new LifeSmartStandardPreload$preloadGoodDetailPage$1(this.$outputDataPTY, this.this$0, this.$pitayaVM, this.$goodDetailEnterPage, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        JSONObject params;
        String str;
        String string;
        PitayaLifeSmartPreloadViewModel pitayaLifeSmartPreloadViewModel;
        LifeSmartStandardPreload lifeSmartStandardPreload;
        String str2;
        String string2;
        List list;
        boolean z;
        DetailEnterPage detailEnterPage;
        boolean z2;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    list = (List) this.L$3;
                    str2 = (String) this.L$2;
                    lifeSmartStandardPreload = (LifeSmartStandardPreload) this.L$1;
                    pitayaLifeSmartPreloadViewModel = (PitayaLifeSmartPreloadViewModel) this.L$0;
                    ResultKt.throwOnFailure(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                ResultKt.throwOnFailure(obj);
                PTYTaskData pTYTaskData = this.$outputDataPTY;
                if (pTYTaskData != null && (params = pTYTaskData.getParams()) != null) {
                    boolean zOptBoolean = params.optBoolean("need_preload");
                    long jOptLong = params.optLong("delay_time");
                    JSONArray jSONArrayOptJSONArray = params.optJSONArray("target_id_list");
                    String strOptString = params.optString("poi_id");
                    LifeSmartStandardPreload lifeSmartStandardPreload2 = this.this$0;
                    List<String> list2 = lifeSmartStandardPreload2.h;
                    if (list2 == null || (str = list2.get(0)) == null) {
                        str = "";
                    }
                    String str3 = (String) ((LinkedHashMap) lifeSmartStandardPreload2.LIZIZ(str)).get("poi_id");
                    if (str3 == null) {
                        str3 = "";
                    }
                    if (!TextUtils.isEmpty(strOptString) && !TextUtils.equals(strOptString, str3)) {
                        return Unit.INSTANCE;
                    }
                    int i2 = PreloadPoiShelfMethod.e;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("al spuList Array: ");
                    if (jSONArrayOptJSONArray != null) {
                        string = jSONArrayOptJSONArray.toString();
                    } else {
                        string = null;
                    }
                    sb.append(string);
                    sb.append(" storeGoodDetailPreloadInfos is ");
                    sb.append(this.$pitayaVM.b);
                    C13IS.LIZ(StringBuilderCache.release(sb));
                    if (!zOptBoolean) {
                        LifeSmartStandardPreload lifeSmartStandardPreload3 = this.this$0;
                        LifePitayaPitayaErrorCode lifePitayaPitayaErrorCode = LifePitayaPitayaErrorCode.NEED_PRELOAD_FALSE;
                        String code = lifePitayaPitayaErrorCode.getCode();
                        String message = lifePitayaPitayaErrorCode.getMessage();
                        lifeSmartStandardPreload3.getClass();
                        C1002310c54.LIZJ("life_smart_preload_action", lifeSmartStandardPreload3.LIZ(code, message, null));
                        return Unit.INSTANCE;
                    }
                    Type type = new TypeToken<List<? extends String>>() { // from class: X.01oP
                    }.getType();
                    pitayaLifeSmartPreloadViewModel = this.$pitayaVM;
                    lifeSmartStandardPreload = this.this$0;
                    str2 = this.$goodDetailEnterPage;
                    if (jSONArrayOptJSONArray == null) {
                        string2 = null;
                    } else {
                        string2 = jSONArrayOptJSONArray.toString();
                    }
                    Object objFromJson = GsonUtil.fromJson(string2, type);
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                    list = (List) objFromJson;
                    if (jOptLong > 0) {
                        this.L$0 = pitayaLifeSmartPreloadViewModel;
                        this.L$1 = lifeSmartStandardPreload;
                        this.L$2 = str2;
                        this.L$3 = list;
                        this.label = 1;
                        if (DelayKt.delay(jOptLong, this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    }
                } else {
                    return Unit.INSTANCE;
                }
            }
            Set<C13IQ> set = pitayaLifeSmartPreloadViewModel.b;
            Intrinsics.checkNotNullExpressionValue(set, "<get-storeGoodDetailPreloadInfos>(...)");
            ArrayList arrayList = new ArrayList();
            for (Object obj2 : set) {
                C13IQ c13iq = (C13IQ) obj2;
                if (list != null && (!(list instanceof Collection) || !list.isEmpty())) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual((String) it.next(), c13iq.LIZ)) {
                            z2 = true;
                            break;
                        }
                    }
                    z2 = false;
                } else {
                    z2 = false;
                }
                if (z2) {
                    arrayList.add(obj2);
                }
            }
            int i3 = PreloadPoiShelfMethod.e;
            StringBuilder sb2 = new StringBuilder();
            sb2.append("filterFinish: ");
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((C13IQ) it2.next()).LIZ);
            }
            sb2.append(arrayList2);
            C13IS.LIZ(sb2.toString());
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                C13IQ c13iq2 = (C13IQ) it3.next();
                synchronized (c13iq2) {
                    z = c13iq2.LIZLLL;
                }
                if (z) {
                    LifePitayaPitayaErrorCode lifePitayaPitayaErrorCode2 = LifePitayaPitayaErrorCode.TARGET_HAS_PRELOAD;
                    String code2 = lifePitayaPitayaErrorCode2.getCode();
                    String message2 = lifePitayaPitayaErrorCode2.getMessage();
                    int i4 = LifeSmartStandardPreload.f11672t;
                    lifeSmartStandardPreload.getClass();
                    C1002310c54.LIZJ("life_smart_preload_action", lifeSmartStandardPreload.LIZ(code2, message2, null));
                    int i5 = PreloadPoiShelfMethod.e;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append('[');
                    sb3.append(c13iq2.LIZ);
                    sb3.append("]已经预加载过了");
                    C13IS.LIZ(StringBuilderCache.release(sb3));
                } else {
                    c13iq2.LIZ();
                    int i6 = PreloadPoiShelfMethod.e;
                    C13IS.LIZ("发起预加载 spuID = " + c13iq2.LIZ);
                    Map<String, String> mapLIZIZ = lifeSmartStandardPreload.LIZIZ(c13iq2.LIZIZ);
                    IGoodsDetailService iGoodsDetailServiceLJFF = GoodsDetailServiceImpl.LJFF();
                    LinkedHashMap linkedHashMap = (LinkedHashMap) mapLIZIZ;
                    String str4 = (String) linkedHashMap.get("biz_code");
                    if (str4 == null) {
                        str4 = "";
                    }
                    PoiBizCode poiBizCodeLIZ = C1511740pKj.LIZ(str4);
                    String str5 = c13iq2.LIZ;
                    if (str5 == null) {
                        str5 = "";
                    }
                    if (TextUtils.equals(str2, "poi")) {
                        detailEnterPage = DetailEnterPage.POI;
                    } else if (TextUtils.equals(str2, "livebroadcasting")) {
                        detailEnterPage = DetailEnterPage.LIVE;
                    } else if (TextUtils.equals(str2, "project_detail_page")) {
                        detailEnterPage = DetailEnterPage.GOODSDETAIL;
                    } else if (TextUtils.equals(str2, "search")) {
                        detailEnterPage = DetailEnterPage.SEARCH;
                    } else {
                        detailEnterPage = DetailEnterPage.POI;
                    }
                    String str6 = (String) linkedHashMap.get("biz_code");
                    if (str6 == null) {
                        str6 = "";
                    }
                    iGoodsDetailServiceLJFF.LIZJ(poiBizCodeLIZ, str5, detailEnterPage, mapLIZIZ, false, lifeSmartStandardPreload.LIZ("0", "success", str6));
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.br.xb.LifeSmartStandardPreload$preloadGoodDetailPage$1", "invokeSuspend", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }
}
