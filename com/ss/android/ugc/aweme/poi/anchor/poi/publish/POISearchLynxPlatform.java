package com.ss.android.ugc.aweme.poi.anchor.poi.publish;

import O.O;
import X.C015W;
import X.C041T;
import X.C1002310c54;
import X.C1183904dO;
import X.C1298050jm4;
import X.C1298390jmc;
import X.C1492340opR;
import X.C1504080p8N;
import X.C160L;
import X.C167H;
import X.C16KM;
import X.C16YH;
import X.C1972707hK;
import X.C20831116Ws;
import X.C439930H6u;
import X.C543870LEo;
import X.C807910Vfu;
import X.C807920Vfv;
import X.InterfaceC20830816Wp;
import X.InterfaceC20831016Wr;
import X.InterfaceC2159608Rj;
import Y.AConsumerS129S0100000_42;
import android.content.Context;
import android.net.Uri;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.BulletSdk;
import com.bytedance.ies.bullet.prefetchv2.PrefetchV2;
import com.bytedance.ies.bullet.service.base.api.IBulletUIComponent;
import com.bytedance.ies.bullet.service.base.router.config.RouterOpenConfig;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.location.LocationResult;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.IPoiSearchService;
import com.ss.android.ugc.aweme.poi.anchor.ab.PoiCreationListEnablePrefetch;
import com.ss.android.ugc.aweme.poi.anchor.poi.publish.POISearchLynxPlatform;
import com.ss.android.ugc.aweme.poi.anchor.settings.InjectParamConfig;
import com.ss.android.ugc.aweme.poi.anchor.settings.PoiVideoSetting;
import com.ss.android.ugc.aweme.poi.anchor.settings.PublishPageItem;
import com.ss.android.ugc.aweme.poi.bean.SearchTab;
import com.ss.android.ugc.aweme.poi.experiment.RequestLocationOnClickChooseLocationExperiment;
import com.ss.android.ugc.aweme.poi.model.AnchorPostRole;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.search.SearchPoiLynxParams;
import com.ss.android.ugc.aweme.services.publish.AnchorTransData;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes38.dex */
public final class POISearchLynxPlatform implements InterfaceC2159608Rj {
    public static final /* synthetic */ int LJII = 0;
    public InterfaceC20830816Wp LIZ;
    public String LIZIZ;
    public String LIZJ;
    public InterfaceC20831016Wr LJ;
    public long LJFF;
    public final C1298390jmc LIZLLL = new C1298390jmc();
    public final POISearchLynxPlatform$subscriber$1 LJI = new JsEventSubscriber() { // from class: com.ss.android.ugc.aweme.poi.anchor.poi.publish.POISearchLynxPlatform$subscriber$1
        /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
        @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
        public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
            POISearchLynxPlatform pOISearchLynxPlatform;
            InterfaceC20830816Wp interfaceC20830816Wp;
            Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
            if (C015W.LIZ() && this.a.LJFF > 0) {
                Intrinsics.checkNotNull(Single.timer(100L, TimeUnit.MILLISECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS129S0100000_42((Function1) new ALambdaS515S0200000_42(jsEvent, this.a, 70), 81), new AConsumerS129S0100000_42((Function1) AFLambdaS383S0000000_25.get$arr$(480), 81)));
            }
            String eventName = jsEvent.getEventName();
            switch (eventName.hashCode()) {
                case -1718064669:
                    if (eventName.equals("lynx_publish_poi_update_track_params")) {
                        this.a.LJII(jsEvent);
                        break;
                    }
                    break;
                case -1637693553:
                    if (eventName.equals("lynx_publish_poi_update_title")) {
                        this.a.LJI(jsEvent);
                        break;
                    }
                    break;
                case -1404789015:
                    if (eventName.equals("lynx_publish_poi_select")) {
                        this.a.LJ(jsEvent);
                        break;
                    }
                    break;
                case 1315557773:
                    if (eventName.equals("poi_publish_page_close") && (interfaceC20830816Wp = (pOISearchLynxPlatform = this.a).LIZ) != null) {
                        interfaceC20830816Wp.onDismiss(pOISearchLynxPlatform.LIZIZ);
                        break;
                    }
                    break;
                case 1329188152:
                    if (eventName.equals("poi_publish_page_ready")) {
                        synchronized (this.a) {
                            break;
                        }
                    }
                    break;
                case 1746814116:
                    if (eventName.equals("lynx_publish_product_select")) {
                        this.a.getClass();
                        POISearchLynxPlatform.LJFF(jsEvent);
                        break;
                    }
                    break;
            }
        }
    };

    public static boolean LIZIZ() {
        List listLJIIIIZZ;
        PoiVideoSetting.LIZ.getClass();
        if (C041T.LIZ(PoiVideoSetting.LJIIJ()) && (listLJIIIIZZ = PoiVideoSetting.LJIIIIZZ()) != null) {
            for (Object obj : listLJIIIIZZ) {
                if (Intrinsics.areEqual(((PublishPageItem) obj).getTag(), "poiList")) {
                    if (obj != null) {
                        return true;
                    }
                    return false;
                }
            }
            return false;
        }
        return false;
    }

    public final void LIZLLL() {
        EventCenter.unregisterJsEventSubscriber("lynx_publish_poi_select", this.LJI);
        EventCenter.unregisterJsEventSubscriber("poi_publish_page_ready", this.LJI);
        EventCenter.unregisterJsEventSubscriber("poi_publish_page_close", this.LJI);
        EventCenter.unregisterJsEventSubscriber("lynx_publish_product_select", this.LJI);
        EventCenter.unregisterJsEventSubscriber("lynx_publish_poi_update_title", this.LJI);
        EventCenter.unregisterJsEventSubscriber("lynx_publish_poi_update_track_params", this.LJI);
        EventBusWrapper.unregister(this);
        if (C041T.LIZ(this.LIZJ)) {
            String str = this.LIZJ;
            Intrinsics.checkNotNull(str);
            C167H.LJFF(str);
            this.LIZJ = null;
        }
        C1298390jmc c1298390jmc = this.LIZLLL;
        ((LinkedHashMap) c1298390jmc.LIZ).clear();
        ((ArrayList) c1298390jmc.LIZIZ).clear();
        ((ArrayList) c1298390jmc.LIZJ).clear();
        this.LJFF = 0L;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x00ba  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ() {
        /*
            Method dump skipped, instructions count: 263
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.poi.publish.POISearchLynxPlatform.LIZJ():void");
    }

    public final void LJI(Js2NativeEvent js2NativeEvent) {
        String string;
        XReadableMap params = js2NativeEvent.getParams();
        if (params == null) {
            return;
        }
        XReadableMap map = params.getMap("text");
        if (map == null || (string = map.getString("body")) == null) {
            string = "";
        }
        InterfaceC20831016Wr interfaceC20831016Wr = this.LJ;
        if (interfaceC20831016Wr != null) {
            interfaceC20831016Wr.LIZ(string);
        }
    }

    @Subscribe(priority = 2, threadMode = ThreadMode.POSTING)
    public final void onPoiListInfoChooseEvent(C1492340opR event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC20830816Wp interfaceC20830816Wp = this.LIZ;
        if (interfaceC20830816Wp == null) {
            return;
        }
        IPoiSearchService.ResultType resultType = IPoiSearchService.ResultType.RESULT_MANUAL;
        PoiStruct poiStruct = new PoiStruct();
        SearchTab searchTab = SearchTab.Mix;
        JSONObject jSONObjectLJ = C167H.LJ("");
        if (jSONObjectLJ != null) {
            LJIIIZ(poiStruct, jSONObjectLJ);
        }
        interfaceC20830816Wp.LIZ(new C20831116Ws(resultType, poiStruct, null, event.LIZ, searchTab.getValue(), searchTab, null, new LinkedHashMap(), event.LIZJ, null, event.LIZIZ, null));
    }

    public static Map LJIIIIZZ(String str) {
        JSONObject jSONObject;
        String string;
        try {
            jSONObject = new JSONObject(str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.pu.poi6", "papubp", "org/json/JSONException", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "publish params failed");
            jSONObject = new JSONObject();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (objOpt != null && (string = objOpt.toString()) != null) {
                linkedHashMap.put(next, string);
            }
        }
        return linkedHashMap;
    }

    public final void LJII(Js2NativeEvent js2NativeEvent) {
        Object objCreateFailure;
        Map<String, Object> map;
        XReadableMap params = js2NativeEvent.getParams();
        if (params == null) {
            return;
        }
        Object obj = null;
        try {
            XReadableMap map2 = params.getMap("track_params");
            if (map2 != null) {
                map = map2.toMap();
            } else {
                map = null;
            }
            if (!(map instanceof HashMap) || (objCreateFailure = (HashMap) map) == null) {
                objCreateFailure = new HashMap();
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.an.p.pu.poi6", "outrap", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        final HashMap map3 = (HashMap) obj;
        if (map3 != null) {
            ThreadUtils.LIZJ(50L, new Runnable() { // from class: X.16Wo
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC20830816Wp interfaceC20830816Wp = this.a.LIZ;
                    if (interfaceC20830816Wp != null) {
                        interfaceC20830816Wp.LIZIZ(map3);
                    }
                }
            });
        }
    }

    public static void LJFF(Js2NativeEvent js2NativeEvent) {
        int i;
        UrlModel urlModel;
        XReadableMap params = js2NativeEvent.getParams();
        if (params == null) {
            return;
        }
        int i2 = params.getInt("type");
        String string = params.getString("anchor_title");
        String string2 = params.getString("anchor_icon");
        String string3 = params.getString(MiPushMessage.KEY_CONTENT);
        String string4 = params.getString("anchor_id");
        String string5 = params.getString("spu_info");
        if (params.getInt("source_type") == 0) {
            i = 1;
        } else {
            i = params.getInt("source_type");
        }
        String string6 = params.getString("anchor_publish_param");
        String string7 = params.getString("life_publish_finish_params");
        String string8 = params.getString("life_add_anchor_mob_params");
        Map<String, String> mapLJIIIIZZ = LJIIIIZZ(string7);
        mapLJIIIIZZ.put("anchor_add_method", "add_poi");
        if (string2.length() > 0) {
            urlModel = new UrlModel();
            urlModel.setUrlList(new ArrayList());
            List<String> urlList = urlModel.getUrlList();
            if (urlList != null) {
                urlList.add(string2);
            }
        } else {
            urlModel = null;
        }
        HashMap<String, Object> map = new HashMap<>();
        map.put("spu_info", string5);
        map.put("life_add_anchor_mob_params", string8);
        AnchorTransData anchorTransData = new AnchorTransData("unknown", i2, string3, string, "", Integer.valueOf(i), string4, urlModel, LJIIIIZZ(string6));
        anchorTransData.setLynxCacheMap(map);
        anchorTransData.setFinishEventParams(mapLJIIIIZZ);
        anchorTransData.setAddFromPoiExtension(true);
        EventBusWrapper.post(new C16YH(anchorTransData));
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x01af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJ(com.bytedance.ies.xbridge.event.Js2NativeEvent r41) {
        /*
            Method dump skipped, instructions count: 605
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.poi.anchor.poi.publish.POISearchLynxPlatform.LJ(com.bytedance.ies.xbridge.event.Js2NativeEvent):void");
    }

    public final void LJIIIZ(PoiStruct poiStruct, JSONObject jSONObject) {
        LogPbBean logPbBean;
        String strOptString = jSONObject.optString("log_pb");
        if (strOptString == null) {
            strOptString = "{}";
        }
        try {
            logPbBean = (LogPbBean) GsonUtil.fromJson(strOptString, LogPbBean.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.pu.poi6", "pre2poistr5", "java/lang/Exception", ProfileManager.VERSION);
            logPbBean = new LogPbBean();
        }
        this.LIZIZ = C1972707hK.LIZ.LIZ(logPbBean);
        String strOptString2 = jSONObject.optString("key_word", "");
        String strOptString3 = jSONObject.optString("search_region_type", "");
        String strOptString4 = jSONObject.optString("poi_publish_scenes", "");
        String strOptString5 = jSONObject.optString("order", "0");
        if (poiStruct != null) {
            poiStruct.put("logpb", this.LIZIZ);
            poiStruct.put("order", strOptString5);
            poiStruct.put("keyword", strOptString2);
        }
        ALog.d("PoiPublishLynx", O.C("prepare poi struct, sessionId:", this.LIZJ, ", searchType:", strOptString3, ", keywords:", strOptString2, ", mLogId:", this.LIZIZ, ", scenes:", strOptString4, ", order:", strOptString5));
    }

    public final void LIZ(final Context context, final SearchPoiLynxParams selectLocationParams, final InterfaceC20830816Wp poiSearchListener) {
        String str;
        String[] strArrLIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(selectLocationParams, "selectLocationParams");
        Intrinsics.checkNotNullParameter(poiSearchListener, "poiSearchListener");
        String str2 = "";
        if (C041T.LIZ(selectLocationParams.getLife_scene())) {
            C1298390jmc c1298390jmc = this.LIZLLL;
            String life_scene = selectLocationParams.getLife_scene();
            if (life_scene == null) {
                life_scene = "";
            }
            c1298390jmc.LIZ(life_scene, "lifeScene");
        }
        if (C041T.LIZ(selectLocationParams.getCurrentPoiId())) {
            C1298390jmc c1298390jmc2 = this.LIZLLL;
            String currentPoiId = selectLocationParams.getCurrentPoiId();
            if (currentPoiId == null) {
                currentPoiId = "";
            }
            c1298390jmc2.LIZ(currentPoiId, "alreadySelectPoiId");
        }
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.LJ = selectLocationParams.getUpdateCallBack();
        Function2<String, String, Unit> function2 = new Function2<String, String, Unit>() { // from class: com.ss.android.ugc.aweme.poi.anchor.poi.publish.POISearchLynxPlatform$jumpToSearchPoiLynx$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str3, String str4) {
                JSONObject jSONObject;
                int iOptInt;
                String label;
                JSONArray jSONArrayOptJSONArray;
                JSONArray jSONArrayOptJSONArray2;
                JSONObject jSONObjectOptJSONObject;
                int i;
                String label2;
                String strLIZIZ;
                boolean zBooleanValue;
                int i2;
                String label3;
                int i3;
                int i4;
                String strLJIIIZ;
                Object staticValue;
                String str5;
                Integer num;
                String latitude = str3;
                String longitude = str4;
                Intrinsics.checkNotNullParameter(latitude, "latitude");
                Intrinsics.checkNotNullParameter(longitude, "longitude");
                SearchPoiLynxParams searchPoiLynxParams = selectLocationParams;
                String strLIZIZ2 = C1504080p8N.LIZIZ(latitude);
                Intrinsics.checkNotNullExpressionValue(strLIZIZ2, "getBase64EncodedStr(...)");
                searchPoiLynxParams.setLatitude(StringsKt__StringsJVMKt.replace$default(strLIZIZ2, "\n", "", false, 4, (Object) null));
                SearchPoiLynxParams searchPoiLynxParams2 = selectLocationParams;
                String strLIZIZ3 = C1504080p8N.LIZIZ(longitude);
                Intrinsics.checkNotNullExpressionValue(strLIZIZ3, "getBase64EncodedStr(...)");
                searchPoiLynxParams2.setLongitude(StringsKt__StringsJVMKt.replace$default(strLIZIZ3, "\n", "", false, 4, (Object) null));
                StringBuilder sb = StringBuilderCache.get();
                sb.append("请求Location耗时, url:");
                sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
                ALog.d("PoiPublishExtension", StringBuilderCache.release(sb));
                final POISearchLynxPlatform pOISearchLynxPlatform = this;
                Context context2 = context;
                SearchPoiLynxParams searchPoiLynxParams3 = selectLocationParams;
                pOISearchLynxPlatform.LIZ = poiSearchListener;
                searchPoiLynxParams3.getCreationId();
                HashMap map = new HashMap();
                if (C041T.LIZ(pOISearchLynxPlatform.LIZJ)) {
                    String str6 = pOISearchLynxPlatform.LIZJ;
                    Intrinsics.checkNotNull(str6);
                    C167H.LJFF(str6);
                    pOISearchLynxPlatform.LIZJ = null;
                }
                pOISearchLynxPlatform.LIZJ = C167H.LIZLLL(map);
                boolean zLIZIZ = POISearchLynxPlatform.LIZIZ();
                try {
                    String poiPublishTitleRawData = searchPoiLynxParams3.getPoiPublishTitleRawData();
                    if (poiPublishTitleRawData == null) {
                        poiPublishTitleRawData = "";
                    }
                    jSONObject = new JSONObject(poiPublishTitleRawData);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.pu.poi6", "opseapoily", "java/lang/Exception", ProfileManager.VERSION);
                    jSONObject = null;
                }
                if (!zLIZIZ) {
                    iOptInt = 0;
                } else {
                    try {
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.p.an.p.pu.poi6", "opseapoily", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    if (C041T.LIZ(searchPoiLynxParams3.getPoiPublishTitleRawData()) && jSONObject != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("poi_mode_list")) != null && jSONArrayOptJSONArray.length() >= 2) {
                        if (!C041T.LIZ(searchPoiLynxParams3.getRecommendPoiId())) {
                            String strLIZ = C807920Vfv.LIZ.LIZ(AccountProxyService.userService().getCurUserId() + "_poi_publish_last_mode", "");
                            if (strLIZ != null && strLIZ.length() > 0) {
                                iOptInt = new JSONObject(strLIZ).optInt("type", 1);
                            } else if (jSONObject != null && (jSONArrayOptJSONArray2 = jSONObject.optJSONArray("poi_mode_list")) != null && (jSONObjectOptJSONObject = jSONArrayOptJSONArray2.optJSONObject(0)) != null) {
                                iOptInt = jSONObjectOptJSONObject.optInt("type", 1);
                            }
                        }
                    } else {
                        AnchorPostRole userType = searchPoiLynxParams3.getUserType();
                        if (userType == null || (label = userType.getLabel()) == null || Intrinsics.areEqual(label, "") || Intrinsics.areEqual(label, "ugc")) {
                            iOptInt = 2;
                        }
                    }
                    iOptInt = 1;
                }
                String string = UUID.randomUUID().toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                if (searchPoiLynxParams3.getEnablePrefetch() && (num = (Integer) PoiCreationListEnablePrefetch.LIZ.getValue()) != null && num.intValue() == 1) {
                    i = 1;
                } else {
                    i = 0;
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                int iLIZIZ = C1183904dO.LIZIZ(searchPoiLynxParams3.getContentType());
                HashMap map2 = new HashMap();
                map2.put("poi_lynx_click_time", Long.valueOf(jCurrentTimeMillis2));
                String str7 = pOISearchLynxPlatform.LIZJ;
                Intrinsics.checkNotNull(str7);
                map2.put("trace_session_id", str7);
                map2.put("enable_global_search", Boolean.valueOf(searchPoiLynxParams3.getEnableGlobalSearch()));
                map2.put("is_over_sea", Boolean.valueOf(searchPoiLynxParams3.isOverSea()));
                String shootWay = searchPoiLynxParams3.getShootWay();
                if (shootWay == null) {
                    shootWay = "";
                }
                map2.put("shoot_way", shootWay);
                String creationId = searchPoiLynxParams3.getCreationId();
                if (creationId == null) {
                    creationId = "";
                }
                map2.put("creation_id", creationId);
                map2.put("is_image_album_style", Integer.valueOf(iLIZIZ));
                String topIdsByVideo = searchPoiLynxParams3.getTopIdsByVideo();
                if (topIdsByVideo == null) {
                    topIdsByVideo = "";
                }
                map2.put("top_ids_by_video", topIdsByVideo);
                String candidateLoc = searchPoiLynxParams3.getCandidateLoc();
                if (candidateLoc == null) {
                    candidateLoc = "";
                }
                map2.put("candidate_loc_base", candidateLoc);
                String latitude2 = searchPoiLynxParams3.getLatitude();
                if (latitude2 == null) {
                    latitude2 = "";
                }
                map2.put("cached_latitude", latitude2);
                String longitude2 = searchPoiLynxParams3.getLongitude();
                if (longitude2 == null) {
                    longitude2 = "";
                }
                map2.put("cached_longitude", longitude2);
                AnchorPostRole userType2 = searchPoiLynxParams3.getUserType();
                if (userType2 == null || (label2 = userType2.getLabel()) == null) {
                    label2 = "";
                }
                map2.put("origin_user_type", label2);
                map2.put("enable_prefetch", Integer.valueOf(i));
                String search_extra = searchPoiLynxParams3.getSearch_extra();
                if (search_extra == null) {
                    search_extra = "";
                }
                map2.put("search_extra", search_extra);
                String challengeIds = searchPoiLynxParams3.getChallengeIds();
                if (challengeIds == null) {
                    challengeIds = "";
                }
                map2.put("challenge_ids", challengeIds);
                if (POISearchLynxPlatform.LIZIZ()) {
                    Object publishInfo = searchPoiLynxParams3.getPublishInfo();
                    if (publishInfo == null) {
                        publishInfo = "";
                    }
                    map2.put("poi_video_publish_info", publishInfo);
                }
                String currentPoiId2 = searchPoiLynxParams3.getCurrentPoiId();
                if (currentPoiId2 != null) {
                    map2.put("current_poi_id", currentPoiId2);
                }
                String recommendPoiId = searchPoiLynxParams3.getRecommendPoiId();
                if (recommendPoiId != null) {
                    map2.put("recommend_poi_id", recommendPoiId);
                }
                Integer tabId = searchPoiLynxParams3.getTabId();
                if (tabId != null) {
                    map2.put("tab_id", Integer.valueOf(tabId.intValue()));
                }
                String cpsInfo = searchPoiLynxParams3.getCpsInfo();
                if (cpsInfo != null) {
                    map2.put("cps_info", cpsInfo);
                }
                String poiContentExtra = searchPoiLynxParams3.getPoiContentExtra();
                if (poiContentExtra != null) {
                    map2.put("poi_content_extra", poiContentExtra);
                }
                String poiActivity = searchPoiLynxParams3.getPoiActivity();
                if (poiActivity != null) {
                    map2.put("poi_activity", poiActivity);
                }
                String life_scene2 = searchPoiLynxParams3.getLife_scene();
                if (life_scene2 != null) {
                    map2.put("life_scene", life_scene2);
                    if (Intrinsics.areEqual(life_scene2, "supplement")) {
                        String awemeId = searchPoiLynxParams3.getAwemeId();
                        if (awemeId == null) {
                            awemeId = "";
                        }
                        map2.put("aweme_id", awemeId);
                    }
                }
                map2.put("native_container_id", string);
                map2.put("default_poi_mode", Integer.valueOf(iOptInt));
                if (1 == ((Number) RequestLocationOnClickChooseLocationExperiment.LIZ.getValue()).intValue()) {
                    if (SimpleLocationHelper.Companion.isLocationEnabled()) {
                        str5 = ProfileManager.VERSION;
                    } else {
                        str5 = "0";
                    }
                    map2.put("has_location_permission", str5);
                }
                Map<String, Object> autoOpenParams = searchPoiLynxParams3.getAutoOpenParams();
                if (autoOpenParams != null) {
                    map2.put("auto_open_params", autoOpenParams);
                }
                String enterFrom = searchPoiLynxParams3.getEnterFrom();
                if (enterFrom != null) {
                    map2.put("enter_from", enterFrom);
                }
                String enterMethod = searchPoiLynxParams3.getEnterMethod();
                if (enterMethod != null) {
                    map2.put("enter_method", enterMethod);
                }
                String anchorAddMethod = searchPoiLynxParams3.getAnchorAddMethod();
                if (anchorAddMethod != null) {
                    map2.put("anchor_add_method", anchorAddMethod);
                }
                String strIsCancelTagAddPoi = searchPoiLynxParams3.isCancelTagAddPoi();
                if (strIsCancelTagAddPoi != null) {
                    map2.put("is_cancel_tag_add_poi", strIsCancelTagAddPoi);
                }
                C1298390jmc c1298390jmc3 = pOISearchLynxPlatform.LIZLLL;
                c1298390jmc3.getClass();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("GlobalProps before inject : map = ");
                sb2.append(map2);
                ALog.d("PoiPublishLynxParamsInjector", StringBuilderCache.release(sb2));
                List<InjectParamConfig> list = c1298390jmc3.LIZJ;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("ParamPool content = ");
                sb3.append(c1298390jmc3.LIZ);
                ALog.d("PoiPublishLynxParamsInjector", StringBuilderCache.release(sb3));
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    InjectParamConfig injectParamConfig = (InjectParamConfig) it.next();
                    String key = injectParamConfig.getKey();
                    if (key != null && key.length() != 0 && (Intrinsics.areEqual(injectParamConfig.isForceRewrite(), Boolean.TRUE) || !map2.containsKey(key))) {
                        String type = injectParamConfig.getType();
                        if (Intrinsics.areEqual(type, "static")) {
                            staticValue = injectParamConfig.getStaticValue();
                        } else if (Intrinsics.areEqual(type, "local")) {
                            staticValue = ((LinkedHashMap) c1298390jmc3.LIZ).get(injectParamConfig.getLocalKey());
                            if (staticValue != null) {
                                map2.put(key, staticValue);
                            } else {
                                staticValue = injectParamConfig.getDefaultValue();
                            }
                        }
                        if (staticValue != null) {
                            map2.put(key, staticValue);
                        }
                    }
                }
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("GlobalProps after inject : map = ");
                sb4.append(map2);
                ALog.d("PoiPublishLynxParamsInjector", StringBuilderCache.release(sb4));
                Pair[] pairArr = new Pair[3];
                PoiVideoSetting.LIZ.getClass();
                if (PoiVideoSetting.LJII()) {
                    String strLIZIZ4 = C1504080p8N.LIZIZ(searchPoiLynxParams3.getCandidateLoc());
                    Intrinsics.checkNotNullExpressionValue(strLIZIZ4, "getBase64EncodedStr(...)");
                    strLIZIZ = StringsKt__StringsJVMKt.replace$default(strLIZIZ4, "\n", "", false, 4, (Object) null);
                } else {
                    strLIZIZ = C1504080p8N.LIZIZ(searchPoiLynxParams3.getCandidateLoc());
                }
                pairArr[0] = TuplesKt.to("candidate_loc_base_encode", strLIZIZ);
                String activityId = searchPoiLynxParams3.getActivityId();
                if (activityId == null) {
                    activityId = "";
                }
                pairArr[1] = TuplesKt.to("activity_id", activityId);
                C807910Vfu c807910Vfu = C807920Vfv.LIZ;
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(AccountProxyService.userService().getCurUserId());
                sb5.append("_has_show_filter_tips");
                String strRelease = StringBuilderCache.release(sb5);
                String str8 = "false";
                String strLIZ2 = c807910Vfu.LIZ(strRelease, "false");
                if (strLIZ2 != null) {
                    str8 = strLIZ2;
                }
                Boolean boolLIZ = C439930H6u.LIZ(str8);
                if (boolLIZ != null) {
                    zBooleanValue = boolLIZ.booleanValue();
                } else {
                    zBooleanValue = false;
                }
                pairArr[2] = TuplesKt.to("not_show_filter_tips", Boolean.valueOf(!zBooleanValue));
                Map mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
                try {
                    if (zLIZIZ) {
                        try {
                            searchPoiLynxParams3.getShowSpuTab();
                            searchPoiLynxParams3.getSpuTabSchema();
                            i2 = 1;
                            C1298050jm4.LIZ(context2, map2, searchPoiLynxParams3.getShowSpuTab(), searchPoiLynxParams3.getSpuTabSchema(), searchPoiLynxParams3.getPoiPublishTitleRawData(), FormatExtensionKtKt.toJSONString(mapMapOf));
                        } catch (Exception e3) {
                            e = e3;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.pu.poi6", "opseapoily", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e, "jump poi publish lynx page failed");
                            return Unit.INSTANCE;
                        }
                    } else {
                        i2 = 1;
                        if (i == 0) {
                            strLJIIIZ = PoiVideoSetting.LJIIIZ();
                        } else {
                            strLJIIIZ = C1183904dO.LIZ(PoiVideoSetting.LJIIIZ(), C16KM.LIZ(), map2, mapMapOf);
                        }
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("jumpToSelectLocationLynx, url:");
                        sb6.append(strLJIIIZ);
                        ALog.d("PoiPublishExtension", StringBuilderCache.release(sb6));
                        RouterOpenConfig routerOpenConfig = new RouterOpenConfig();
                        routerOpenConfig.setGlobalProps(map2);
                        routerOpenConfig.setUiLifecycleListener(new C543870LEo() { // from class: X.16Wk
                            @Override // X.C543870LEo, com.bytedance.ies.bullet.service.base.api.IBulletUILifecycleListener
                            public final void onClose(IBulletUIComponent component) {
                                Intrinsics.checkNotNullParameter(component, "component");
                                POISearchLynxPlatform pOISearchLynxPlatform2 = pOISearchLynxPlatform;
                                InterfaceC20830816Wp interfaceC20830816Wp = pOISearchLynxPlatform2.LIZ;
                                if (interfaceC20830816Wp != null) {
                                    interfaceC20830816Wp.onDismiss(pOISearchLynxPlatform2.LIZIZ);
                                }
                            }
                        });
                        Uri uri = Uri.parse(strLJIIIZ);
                        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
                        if (i != 0) {
                            PrefetchV2.INSTANCE.prefetchBySchemaUri(uri, null, "default_bid");
                        }
                        try {
                            BulletSdk.INSTANCE.open(context2, uri, routerOpenConfig, "default_bid");
                        } catch (Exception e4) {
                            e = e4;
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.an.p.pu.poi6", "opseapoily", "java/lang/Exception", ProfileManager.VERSION);
                            EnsureManager.ensureNotReachHere(e, "jump poi publish lynx page failed");
                            return Unit.INSTANCE;
                        }
                    }
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("page", "poi_choose_page_lynx");
                    AnchorPostRole userType3 = searchPoiLynxParams3.getUserType();
                    if (userType3 == null || (label3 = userType3.getLabel()) == null) {
                        label3 = "";
                    }
                    eventMapBuilderNewBuilder.appendParam("user_type", label3);
                    if (searchPoiLynxParams3.getRecommendReady()) {
                        i3 = 1;
                    } else {
                        i3 = 0;
                    }
                    eventMapBuilderNewBuilder.appendParam("recommend_ready", i3);
                    if (searchPoiLynxParams3.getPermissionReady()) {
                        i4 = 1;
                    } else {
                        i4 = 0;
                    }
                    eventMapBuilderNewBuilder.appendParam("permission_ready", i4);
                    eventMapBuilderNewBuilder.appendParam("user_type_from_permission", i2);
                    Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
                    Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
                    C1002310c54.LIZJ("poi_lynx_location_container_create", mapBuilder);
                } catch (Exception e5) {
                    e = e5;
                }
                return Unit.INSTANCE;
            }
        };
        LocationResult locationFromCache = SimpleLocationHelper.Companion.getINSTANCE().getLocationFromCache(TokenCert.Companion.with("bpea-publish_poi_anchor_recomment_poi_getlocation_from_cache"));
        if (locationFromCache == null || (strArrLIZ = C160L.LIZ(locationFromCache)) == null) {
            str = "";
        } else {
            str2 = strArrLIZ[0];
            Intrinsics.checkNotNullExpressionValue(str2, "get(...)");
            str = strArrLIZ[1];
            Intrinsics.checkNotNullExpressionValue(str, "get(...)");
        }
        function2.invoke(str2, str);
    }
}
