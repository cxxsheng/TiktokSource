package com.ss.android.ugc.aweme.poi.anchor.poi.publish;

import X.C1490100olp;
import X.C167H;
import X.C20831116Ws;
import X.C20831816Wz;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.poi.IPoiSearchService;
import com.ss.android.ugc.aweme.poi.bean.PoiCpsInfo;
import com.ss.android.ugc.aweme.poi.bean.SearchTab;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.services.composer.flow.result.LocalLifePoinInfoResult;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import org.json.JSONObject;

@DebugMetadata(c = "com.ss.android.ugc.aweme.poi.anchor.poi.publish.PoiPublishExtension$initPreAudit$1$1", f = "PoiPublishExtension.kt", i = {}, l = {977}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes38.dex */
public final class PoiPublishExtension$initPreAudit$1$1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
    public final /* synthetic */ LocalLifePoinInfoResult $composerPassData;
    public final /* synthetic */ String $this_apply;
    public int label;
    public final /* synthetic */ PoiPublishExtension this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PoiPublishExtension$initPreAudit$1$1(String str, PoiPublishExtension poiPublishExtension, LocalLifePoinInfoResult localLifePoinInfoResult, Continuation<? super PoiPublishExtension$initPreAudit$1$1> continuation) {
        super(2, continuation);
        this.$this_apply = str;
        this.this$0 = poiPublishExtension;
        this.$composerPassData = localLifePoinInfoResult;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new PoiPublishExtension$initPreAudit$1$1(this.$this_apply, this.this$0, this.$composerPassData, continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
        return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        String str;
        String str2;
        String str3;
        String str4;
        C1490100olp c1490100olp;
        String str5;
        boolean z;
        String strOptString;
        SearchTab searchTab;
        String str6;
        Double d;
        int iDoubleValue;
        String str7;
        String str8;
        String str9;
        boolean z2;
        String str10;
        PoiStruct poiStruct;
        Pair pair;
        SearchTab searchTab2;
        String strOptString2;
        Object objWithContext = obj;
        Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                ResultKt.throwOnFailure(objWithContext);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            ResultKt.throwOnFailure(objWithContext);
            CoroutineDispatcher coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO();
            PoiPublishExtension$initPreAudit$1$1$poiMap$1 poiPublishExtension$initPreAudit$1$1$poiMap$1 = new PoiPublishExtension$initPreAudit$1$1$poiMap$1(this.$this_apply, null);
            this.label = 1;
            objWithContext = BuildersKt.withContext(coroutineDispatcherCom_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO, poiPublishExtension$initPreAudit$1$1$poiMap$1, this);
            if (objWithContext == coroutine_suspended) {
                return coroutine_suspended;
            }
        }
        HashMap map = (HashMap) objWithContext;
        if (map != null) {
            PoiPublishExtension poiPublishExtension = this.this$0;
            LocalLifePoinInfoResult localLifePoinInfoResult = this.$composerPassData;
            poiPublishExtension.E = true;
            POISearchLynxPlatform pOISearchLynxPlatform = poiPublishExtension.w;
            C20831816Wz poiSearchListener = poiPublishExtension.P;
            pOISearchLynxPlatform.getClass();
            Intrinsics.checkNotNullParameter(poiSearchListener, "poiSearchListener");
            Object obj2 = map.get("update_anchor_from");
            String str11 = "";
            if (!Intrinsics.areEqual(obj2, "poi_combo_list_title_page") && !Intrinsics.areEqual(obj2, "poi_combo_list_summary_page")) {
                Object obj3 = map.get("poi_info");
                if (obj3 instanceof String) {
                    str6 = (String) obj3;
                } else {
                    str6 = null;
                }
                Object obj4 = map.get("tab_id");
                if (obj4 instanceof Double) {
                    d = (Double) obj4;
                } else {
                    d = null;
                }
                if (d != null) {
                    iDoubleValue = (int) d.doubleValue();
                } else {
                    iDoubleValue = 0;
                }
                Object obj5 = map.get("cps_info");
                if (obj5 instanceof String) {
                    str7 = (String) obj5;
                } else {
                    str7 = null;
                }
                Object obj6 = map.get("poi_content_extra");
                if (obj6 instanceof String) {
                    str8 = (String) obj6;
                } else {
                    str8 = null;
                }
                Object obj7 = map.get("poi_select_from");
                Object obj8 = map.get("poi_publish_type");
                Object obj9 = map.get("trace_session_id");
                if (obj9 instanceof String) {
                    str9 = (String) obj9;
                } else {
                    str9 = null;
                }
                if (str9 != null && str9.length() != 0) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                if (z2) {
                    str9 = pOISearchLynxPlatform.LIZJ;
                    if (str9 == null) {
                        str9 = "";
                    }
                    ALog.d("PoiPublishLynx", "onSelectPOI trackSessionId isNullOrEmpty, fallback global");
                }
                Object obj10 = map.get("poi_publish_param");
                if (obj10 instanceof String) {
                    str10 = (String) obj10;
                } else {
                    str10 = null;
                }
                if (str10 == null) {
                    str10 = "";
                }
                IPoiSearchService.ResultType resultType = IPoiSearchService.ResultType.RESULT_MANUAL;
                try {
                    poiStruct = (PoiStruct) GsonUtil.fromJson(str6, PoiStruct.class);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.pu.poi6", "oselsinpoifoaud3", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e, "poi_publish_response_data_error");
                    poiStruct = null;
                }
                ALog.d("PoiPublishLynx", "on poi selected, sessionId:" + str9 + ",from:" + obj7 + ", tabId:" + iDoubleValue + ", cpsInfo:" + str7 + ", mLogId:" + pOISearchLynxPlatform.LIZIZ);
                JSONObject jSONObjectLJ = C167H.LJ(str9);
                if (jSONObjectLJ != null) {
                    pOISearchLynxPlatform.LJIIIZ(poiStruct, jSONObjectLJ);
                    pair = new Pair(jSONObjectLJ.optString("search_region_type", ""), jSONObjectLJ.optString("poi_publish_scenes", ""));
                } else {
                    pair = new Pair("", "");
                }
                String str12 = (String) pair.getFirst();
                String str13 = (String) pair.getSecond();
                if (jSONObjectLJ != null && (strOptString2 = jSONObjectLJ.optString("poi_select_params", "")) != null) {
                    str11 = strOptString2;
                }
                HashMap map2 = new HashMap();
                map2.put("poi_select_from", obj7);
                map2.put("poi_publish_type", obj8);
                PoiCpsInfo poiCpsInfo = new PoiCpsInfo(str7, str8);
                SearchTab.Companion.getClass();
                if (iDoubleValue == 0) {
                    searchTab2 = SearchTab.Location;
                } else {
                    searchTab2 = SearchTab.Store;
                }
                poiSearchListener.LIZ(new C20831116Ws(resultType, poiStruct, poiCpsInfo, null, iDoubleValue, searchTab2, str12, new LinkedHashMap(), POISearchLynxPlatform.LJIIIIZZ(str10), POISearchLynxPlatform.LJIIIIZZ(str11), str13, map2));
            } else {
                int value = SearchTab.Mix.getValue();
                Object obj11 = map.get("poi_list_info");
                if (obj11 instanceof String) {
                    str = (String) obj11;
                } else {
                    str = null;
                }
                Object obj12 = map.get("poi_publish_param");
                if (obj12 instanceof String) {
                    str2 = (String) obj12;
                } else {
                    str2 = null;
                }
                if (str2 == null) {
                    str2 = "";
                }
                Object obj13 = map.get("poi_select_from");
                Object obj14 = map.get("cps_info");
                if (obj14 instanceof String) {
                    str3 = (String) obj14;
                } else {
                    str3 = null;
                }
                Object obj15 = map.get("poi_content_extra");
                if (obj15 instanceof String) {
                    str4 = (String) obj15;
                } else {
                    str4 = null;
                }
                Object obj16 = map.get("poi_publish_type");
                PoiStruct poiStruct2 = new PoiStruct();
                IPoiSearchService.ResultType resultType2 = IPoiSearchService.ResultType.RESULT_MANUAL;
                try {
                    c1490100olp = (C1490100olp) GsonUtil.fromJson(str, C1490100olp.class);
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.p.an.p.pu.poi6", "oselpoilifoaud3", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e2, "poi_publish_response_data_error");
                    c1490100olp = null;
                }
                Object obj17 = map.get("trace_session_id");
                if (obj17 instanceof String) {
                    str5 = (String) obj17;
                } else {
                    str5 = null;
                }
                if (str5 == null) {
                    str5 = "";
                }
                if (str5.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    str5 = pOISearchLynxPlatform.LIZJ;
                    if (str5 == null) {
                        str5 = "";
                    }
                    ALog.d("PoiPublishLynx", "onSelectPOI trackSessionId isNullOrEmpty, fallback global");
                }
                JSONObject jSONObjectLJ2 = C167H.LJ(str5);
                if (jSONObjectLJ2 == null || (strOptString = jSONObjectLJ2.optString("poi_select_params", "")) == null) {
                    strOptString = "";
                }
                HashMap map3 = new HashMap();
                map3.put("poi_select_from", obj13);
                map3.put("poi_publish_type", obj16);
                PoiCpsInfo poiCpsInfo2 = new PoiCpsInfo(str3, str4);
                SearchTab.Companion.getClass();
                if (value == 0) {
                    searchTab = SearchTab.Location;
                } else {
                    searchTab = SearchTab.Store;
                }
                poiSearchListener.LIZ(new C20831116Ws(resultType2, poiStruct2, poiCpsInfo2, c1490100olp, value, searchTab, "", new LinkedHashMap(), POISearchLynxPlatform.LJIIIIZZ(str2), POISearchLynxPlatform.LJIIIIZZ(strOptString), "", map3));
            }
            poiPublishExtension.LJIIIZ(localLifePoinInfoResult);
        }
        return Unit.INSTANCE;
    }
}
