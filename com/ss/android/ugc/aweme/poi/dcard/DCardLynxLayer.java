package com.ss.android.ugc.aweme.poi.dcard;

import X.C1006140cBF;
import X.C1011150cJK;
import X.C1011190cJO;
import X.C1011200cJP;
import X.C1011360cJf;
import X.C1011420cJl;
import X.C1011450cJo;
import X.C1011470cJq;
import X.C1011540cJx;
import X.C1011570cK0;
import X.C1011580cK1;
import X.C1011780cKL;
import X.C1012160cKx;
import X.C1012180cKz;
import X.C1012240cL5;
import X.C1012250cL6;
import X.C1012260cL7;
import X.C14HE;
import X.C1509930pHo;
import X.C1532150pre;
import X.C1GFB;
import X.C2197008cP;
import X.C779790Ube;
import X.C781902uk;
import X.C895903Vi;
import X.C920003bv;
import android.app.Activity;
import android.content.res.Configuration;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.commerce.base.util.ScreenUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.geckox.GeckoClient;
import com.bytedance.geckox.GeckoClientManager;
import com.bytedance.geckox.OptionCheckUpdateParams;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.model.CheckRequestBodyModel;
import com.bytedance.geckox.model.UpdatePackage;
import com.bytedance.ies.bullet.service.base.ResourceInfo;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.aweme.cube.Cube;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeContext;
import com.bytedance.ies.ugc.aweme.cube.api.config.CubeInitConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxInitConfig;
import com.bytedance.ies.ugc.aweme.cube.api.config.LynxLoadConfig;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeGlobalListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener;
import com.bytedance.ies.ugc.aweme.cube.api.i.IPoiLynxKitDelegate;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeInternalSchemaModel;
import com.bytedance.ies.ugc.aweme.cube.api.model.CubeLynxError;
import com.bytedance.ies.xbridge.XCollectionsKt;
import com.bytedance.ies.xbridge.XReadableMap;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.resource.UnslidableGeckoHelper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.location.SimpleLocationHelper;
import com.ss.android.ugc.aweme.poi.dcard.DCard;
import com.ss.android.ugc.aweme.poi.dcard.DCardLynxLayer;
import com.ss.android.ugc.aweme.poi.dcard.DCardLynxLayerLoaderConfig;
import com.ss.android.ugc.aweme.poi.dcard.experiment.DcardNeedFetchGeckoExperiment;
import com.ss.android.ugc.aweme.poi.service.IPoiDCardService;
import com.ss.android.ugc.aweme.poi.service.LifeServiceCardStatus;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GeckoUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.PoiDcardControlStruct;
import com.ss.ugc.aweme.PoiDcardStruct;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import defpackage.v2;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS548S0200000_23;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class DCardLynxLayer extends C1011420cJl {
    public static int LJIILIIL;
    public static final HashMap<String, Integer> LJIILJJIL = new HashMap<>();
    public final Activity LIZ;
    public final C1011150cJK LIZIZ;
    public final C1011190cJO LIZJ;
    public final String LIZLLL;
    public IPoiLynxKitDelegate LJ;
    public final C1012240cL5 LJFF;
    public LoadStatus LJI;
    public boolean LJII;
    public int LJIIIIZZ;
    public boolean LJIIIZ;
    public GeckoClient LJIIJ;
    public final C2197008cP LJIIJJI;
    public final C1012180cKz LJIIL;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class LoadStatus {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ LoadStatus[] $VALUES;
        public static final LoadStatus BIZ_FAILED;
        public static final LoadStatus LOADING_BIZ;
        public static final LoadStatus LOADING_LYNX;
        public static final LoadStatus LOADING_URI;
        public static final LoadStatus LOAD_SUCCEED;
        public static final LoadStatus LYNX_LOAD_FAILED;
        public static final LoadStatus NOT_LOAD;
        public static final LoadStatus SETTINGS_FAILED;
        public static final LoadStatus URI_LOAD_FAILED;
        public final int statusCode;

        public static EnumEntries<LoadStatus> getEntries() {
            return $ENTRIES;
        }

        public final int getStatusCode() {
            return this.statusCode;
        }

        public final boolean isSucceed() {
            if (this == LOAD_SUCCEED) {
                return true;
            }
            return false;
        }

        public static LoadStatus[] values() {
            return (LoadStatus[]) $VALUES.clone();
        }

        public final boolean isFailed() {
            if (this != URI_LOAD_FAILED && this != LYNX_LOAD_FAILED && this != BIZ_FAILED && this != SETTINGS_FAILED) {
                return false;
            }
            return true;
        }

        static {
            LoadStatus loadStatus = new LoadStatus("NOT_LOAD", 0, 1);
            NOT_LOAD = loadStatus;
            LoadStatus loadStatus2 = new LoadStatus("LOADING_URI", 1, 2);
            LOADING_URI = loadStatus2;
            LoadStatus loadStatus3 = new LoadStatus("URI_LOAD_FAILED", 2, 3);
            URI_LOAD_FAILED = loadStatus3;
            LoadStatus loadStatus4 = new LoadStatus("LOADING_LYNX", 3, 4);
            LOADING_LYNX = loadStatus4;
            LoadStatus loadStatus5 = new LoadStatus("LYNX_LOAD_FAILED", 4, 5);
            LYNX_LOAD_FAILED = loadStatus5;
            LoadStatus loadStatus6 = new LoadStatus("LOADING_BIZ", 5, 6);
            LOADING_BIZ = loadStatus6;
            LoadStatus loadStatus7 = new LoadStatus("BIZ_FAILED", 6, 7);
            BIZ_FAILED = loadStatus7;
            LoadStatus loadStatus8 = new LoadStatus("SETTINGS_FAILED", 7, 8);
            SETTINGS_FAILED = loadStatus8;
            LoadStatus loadStatus9 = new LoadStatus("LOAD_SUCCEED", 8, 0);
            LOAD_SUCCEED = loadStatus9;
            LoadStatus[] loadStatusArr = {loadStatus, loadStatus2, loadStatus3, loadStatus4, loadStatus5, loadStatus6, loadStatus7, loadStatus8, loadStatus9};
            $VALUES = loadStatusArr;
            $ENTRIES = EnumEntriesKt.enumEntries(loadStatusArr);
        }

        public static LoadStatus valueOf(String str) {
            return (LoadStatus) Enum.valueOf(LoadStatus.class, str);
        }

        public LoadStatus(String str, int i, int i2) {
            this.statusCode = i2;
        }
    }

    @Override // X.C1011420cJl
    public final View LIZIZ() {
        return this.LJIIJJI;
    }

    @Override // X.C1011420cJl
    public final void LIZ() {
        ALog.d(this.LIZLLL, "calling destroy");
        super.LIZ();
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.LJ;
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.destroy();
        }
        ALog.d(this.LIZLLL, "unsubscribeJsEvents");
        EventBusWrapper.unregister(this);
        EventCenter.unregisterJsEventSubscriber("dcardLoadBizFail", this.LJIIL);
        EventCenter.unregisterJsEventSubscriber("dcardLoadBizSuccess", this.LJIIL);
        EventCenter.unregisterJsEventSubscriber("dcardBizEvent", this.LJIIL);
        this.LJ = null;
        this.LJIIIZ = true;
        this.LJIIJ = null;
    }

    public final HashMap<String, Object> LJII() {
        int iIntValue;
        boolean z;
        PoiDcardStruct poiDcardStruct;
        String str;
        String aid;
        HashMap<String, Object> map = new HashMap<>();
        map.put(Scene.SCENE_SERVICE, this.LIZIZ.LIZ.LIZ);
        Integer num = C1011540cJx.LIZ.get("homepage_hot");
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            int i = C14HE.LJIIL;
            iIntValue = C920003bv.LIZ.LIZJ;
        }
        map.put("contentHeight", Integer.valueOf(UIUtils.px2dip(this.LIZ, iIntValue)));
        C1011450cJo c1011450cJo = this.LIZJ.LIZJ.LIZIZ;
        Float f = c1011450cJo.LIZ;
        if (f != null) {
            map.put("clipTopRatio", Float.valueOf(f.floatValue()));
        }
        Integer num2 = c1011450cJo.LIZIZ;
        if (num2 != null) {
            map.put("feedPosition", Integer.valueOf(num2.intValue()));
        }
        if (c1011450cJo.LIZJ != null) {
            map.put("contentHeight", Integer.valueOf(UIUtils.px2dip(this.LIZ, r0.intValue())));
        }
        Aweme aweme = this.LIZIZ.LIZ.LIZIZ;
        if (aweme != null && (aid = aweme.getAid()) != null) {
            map.put("awemeId", aid);
        }
        Aweme aweme2 = this.LIZIZ.LIZ.LIZIZ;
        if (aweme2 != null && (poiDcardStruct = aweme2.poiDcardStruct) != null && (str = poiDcardStruct.dcardId) != null) {
            map.put("dcardId", str);
        }
        map.put("isOnForeground", Boolean.valueOf(this.LJII));
        int i2 = C14HE.LJIIL;
        C920003bv.LIZ.getClass();
        if (C14HE.LJIIZILJ == 0) {
            z = true;
        } else {
            z = false;
        }
        map.put("useStatusBar", Boolean.valueOf(z));
        map.put("useBottomTabBar", Boolean.valueOf(C14HE.LJJI()));
        map.put("hasLocationPermission", Boolean.valueOf(SimpleLocationHelper.Companion.isLocationEnabled()));
        map.put("cityCode", C1006140cBF.LIZJ());
        return map;
    }

    @Override // X.C1011420cJl
    public final void LJ(Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        super.LJ(params);
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.LJ;
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.sendEvent("onLongPressPanelEvent", new JSONObject(params));
        }
    }

    @Deprecated(message = "use publish event jsb instead.")
    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onJsBroadCastEvent(C895903Vi c895903Vi) {
        if (c895903Vi == null) {
            return;
        }
        JSONObject jSONObject = c895903Vi.LIZIZ;
        String strOptString = jSONObject.optString("eventName");
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("data");
        if (jSONObjectOptJSONObject != null && Intrinsics.areEqual(jSONObjectOptJSONObject.optString(Scene.SCENE_SERVICE), this.LIZIZ.LIZ.LIZ)) {
            if (Intrinsics.areEqual(strOptString, "dcardLoadBizFail")) {
                LJIIIIZZ(LoadStatus.BIZ_FAILED, jSONObjectOptJSONObject.optString("errorCode"), jSONObjectOptJSONObject.optString("errorMsg"));
            } else {
                if (!Intrinsics.areEqual(strOptString, "dcardLoadBizSuccess")) {
                    return;
                }
                this.LJFF.LJ = Long.valueOf(System.currentTimeMillis());
                LJIIIIZZ(LoadStatus.LOAD_SUCCEED, null, null);
            }
        }
    }

    @Override // X.C1011420cJl
    public final void LIZJ(DCard.HideReason reason) {
        String aid;
        boolean z;
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LJII = false;
        C1012240cL5 c1012240cL5 = this.LJFF;
        if (c1012240cL5.LJFF == null) {
            c1012240cL5.LJFF = Long.valueOf(System.currentTimeMillis());
            if (this.LJI.isSucceed()) {
                final C1012240cL5 timingMetrics = this.LJFF;
                final LoadStatus loadStatus = this.LJI;
                final C1011470cJq props = this.LIZIZ.LIZ;
                Intrinsics.checkNotNullParameter(timingMetrics, "timingMetrics");
                Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
                Intrinsics.checkNotNullParameter(props, "props");
                C1011580cK1.LIZ(new C1011570cK0(timingMetrics, loadStatus, props) { // from class: X.0cL1
                    public final C1012240cL5 LIZJ;
                    public final DCardLynxLayer.LoadStatus LIZLLL;

                    @Override // X.C1011570cK0
                    public final JSONObject LIZ() throws JSONException {
                        long jLongValue;
                        Map map;
                        Map map2;
                        Object obj;
                        Object obj2;
                        Object obj3;
                        Long l;
                        Long l2;
                        Map map3;
                        JSONObject jSONObjectLIZ = super.LIZ();
                        C1012240cL5 c1012240cL52 = this.LIZJ;
                        Long l3 = c1012240cL52.LIZ;
                        Long l4 = c1012240cL52.LIZIZ;
                        Long l5 = c1012240cL52.LIZJ;
                        Long l6 = c1012240cL52.LIZLLL;
                        Long l7 = c1012240cL52.LJ;
                        Long l8 = c1012240cL52.LJFF;
                        Map<String, Object> map4 = c1012240cL52.LJI;
                        if (map4 != null) {
                            Object obj4 = map4.get("metrics");
                            if ((obj4 instanceof Map) && (map3 = (Map) obj4) != null) {
                                for (Map.Entry entry : map3.entrySet()) {
                                    jSONObjectLIZ.put((String) entry.getKey(), entry.getValue());
                                }
                            }
                            Object obj5 = map4.get("setup_timing");
                            if (obj5 instanceof Map) {
                                map = (Map) obj5;
                            } else {
                                map = null;
                            }
                            Object obj6 = map4.get("update_timings");
                            if (obj6 instanceof Map) {
                                map2 = (Map) obj6;
                            } else {
                                map2 = null;
                            }
                            if (map == null || (obj = map.get("create_lynx_start")) == null || !(obj instanceof Long)) {
                                obj = null;
                            }
                            if ((obj instanceof Long) && (l2 = (Long) obj) != null) {
                                l2.longValue();
                            }
                            if (map == null || (obj2 = map.get("draw_end")) == null || !(obj2 instanceof Long)) {
                                obj2 = null;
                            }
                            boolean z2 = obj2 instanceof Long;
                            if (map2 == null || (obj3 = map2.get("draw_end")) == null || !(obj3 instanceof Long)) {
                                obj3 = null;
                            }
                            if ((obj3 instanceof Long) && (l = (Long) obj3) != null) {
                                l7 = l;
                            }
                        }
                        if (l4 != null) {
                            if (l3 != null) {
                                jSONObjectLIZ.put("uri_load_duration", l4.longValue() - l3.longValue());
                            }
                            if (l6 != null) {
                                jSONObjectLIZ.put("lynx_fcp", l6.longValue() - l4.longValue());
                            }
                        }
                        if (l7 != null) {
                            if (l3 != null) {
                                jSONObjectLIZ.put("total_actual_fmp", l7.longValue() - l3.longValue());
                            }
                            if (l4 != null) {
                                jSONObjectLIZ.put("lynx_actual_fmp", l7.longValue() - l4.longValue());
                            }
                        }
                        if (l5 != null && l3 != null) {
                            jSONObjectLIZ.put("load_duration_before_first_show", l5.longValue() - l3.longValue());
                        }
                        if (l7 != null && l5 != null) {
                            jSONObjectLIZ.put("fmp_after_first_show", l7.longValue() - l5.longValue());
                        }
                        if (l8 != null) {
                            if (l7 != null) {
                                jLongValue = l8.longValue() - l7.longValue();
                            } else {
                                jLongValue = -1;
                            }
                            jSONObjectLIZ.put("stay_duration_after_fmp", jLongValue);
                        }
                        jSONObjectLIZ.put("status_code", this.LIZLLL.getStatusCode());
                        return jSONObjectLIZ;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super("feed_card_container_lynx_timeline", props);
                        Intrinsics.checkNotNullParameter(timingMetrics, "timingMetrics");
                        Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
                        Intrinsics.checkNotNullParameter(props, "props");
                        this.LIZJ = timingMetrics;
                        this.LIZLLL = loadStatus;
                    }
                });
            }
        }
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.LJ;
        if (iPoiLynxKitDelegate != null) {
            IPoiLynxKitDelegate.DefaultImpls.updateGlobalProps$default(iPoiLynxKitDelegate, LJII(), null, 2, null);
        }
        Aweme aweme = this.LIZIZ.LIZ.LIZIZ;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        Integer num = LJIILJJIL.get(aid);
        if (num != null && num.intValue() != 1) {
            z = false;
        } else {
            z = true;
        }
        C1012260cL7 c1012260cL7 = new C1012260cL7(reason, z);
        IPoiLynxKitDelegate iPoiLynxKitDelegate2 = this.LJ;
        if (iPoiLynxKitDelegate2 != null) {
            iPoiLynxKitDelegate2.sendEvent(c1012260cL7.LIZ, new JSONObject(MapsKt__MapsKt.mapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, c1012260cL7.LIZIZ.getTag()), TuplesKt.to("is_first_display_session", Integer.valueOf(c1012260cL7.LIZJ ? 1 : 0)))));
        }
        IPoiLynxKitDelegate iPoiLynxKitDelegate3 = this.LJ;
        if (iPoiLynxKitDelegate3 != null) {
            iPoiLynxKitDelegate3.onHide();
        }
    }

    public final void LJFF(Uri uri) {
        boolean zLJ;
        String str;
        CubeContext cubeContext;
        List<String> listLIZ;
        String string = uri.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        C781902uk c781902ukLIZ = DCardSettings.LIZ().LIZ();
        boolean zLJ2 = false;
        if (c781902ukLIZ != null && (listLIZ = c781902ukLIZ.LIZ()) != null && listLIZ.contains(this.LIZIZ.LIZ.LIZ)) {
            LJIIIIZZ(LoadStatus.SETTINGS_FAILED, null, "setting failed");
            return;
        }
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.LJ;
        if (iPoiLynxKitDelegate != null) {
            iPoiLynxKitDelegate.destroy();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this.LJIIJJI);
        }
        String queryParameter = uri.getQueryParameter("enable_canvas_optimize");
        if (queryParameter != null) {
            zLJ = C1012160cKx.LJ(queryParameter);
        } else {
            zLJ = true;
        }
        String queryParameter2 = uri.getQueryParameter("enable_dynamic_v8");
        if (queryParameter2 != null) {
            zLJ2 = C1012160cKx.LJ(queryParameter2);
        }
        try {
            ConcurrentHashSet<ICubeGlobalListener> concurrentHashSet = Cube.LIZ;
            Activity activity = this.LIZ;
            String str2 = this.LIZIZ.LIZ.LIZ;
            String str3 = null;
            CubeInitConfig cubeInitConfig = new CubeInitConfig("poi_feed_card", null);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dcard_");
            sb.append(this.LIZIZ.LIZ.LIZ);
            IPoiLynxKitDelegate iPoiLynxKitDelegateLIZLLL = Cube.LIZLLL(new CubeConfig(activity, str2, cubeInitConfig, new LynxInitConfig(null, null, false, false, StringBuilderCache.release(sb), false, true, null, zLJ2, zLJ, ScreenUtil.INSTANCE.getScreenWidth(), 1073741824, 0, 0, null, false, LynxInitConfig.DEFAULT_THREAD_STRATEGY.id(), false, new LinkedHashMap(), false, true), new LynxLoadConfig(false, false, null, null, null, false, false)), null, System.currentTimeMillis());
            this.LJ = iPoiLynxKitDelegateLIZLLL;
            if (iPoiLynxKitDelegateLIZLLL != null) {
                C1GFB c1gfb = C1GFB.LIZ;
                long jCurrentTimeMillis = System.currentTimeMillis();
                c1gfb.getClass();
                CubeInternalSchemaModel cubeInternalSchemaModelLIZLLL = C1GFB.LIZLLL(jCurrentTimeMillis, string);
                cubeInternalSchemaModelLIZLLL.getSchema();
                iPoiLynxKitDelegateLIZLLL.addCubeListener(new ICubeListener.Base() { // from class: X.0cL0
                    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                    public final void loadTemplateReady(ResourceInfo resourceInfo) {
                        Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
                        this.a.LJFF.LIZIZ = Long.valueOf(System.currentTimeMillis());
                        this.a.LJIIIIZZ(DCardLynxLayer.LoadStatus.LOADING_LYNX, null, null);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                    public final void onLoadSuccess(CubeContext context) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        this.a.LJFF.LIZLLL = Long.valueOf(System.currentTimeMillis());
                        DCardLynxLayer dCardLynxLayer = this.a;
                        if (dCardLynxLayer.LIZJ.LIZJ.LJ) {
                            dCardLynxLayer.LJIIIIZZ(DCardLynxLayer.LoadStatus.LOADING_BIZ, null, null);
                        } else {
                            dCardLynxLayer.LJIIIIZZ(DCardLynxLayer.LoadStatus.LOAD_SUCCEED, null, null);
                        }
                    }

                    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                    public final void onLoadUriSucceed(String uri2, CubeContext context) {
                        Intrinsics.checkNotNullParameter(uri2, "uri");
                        Intrinsics.checkNotNullParameter(context, "context");
                        super.onLoadUriSucceed(uri2, context);
                    }

                    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                    public final void onTimingSetup(CubeContext context, Map<String, Object> map) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (map != null) {
                            this.a.LJFF.LJI = map;
                        }
                    }

                    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                    public final void onReceivedError(CubeContext context, CubeLynxError cubeLynxError) {
                        Integer numValueOf;
                        Intrinsics.checkNotNullParameter(context, "context");
                        String str4 = this.a.LIZLLL;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("receive Lynx error: ");
                        String errorMsg = null;
                        if (cubeLynxError != null) {
                            numValueOf = Integer.valueOf(cubeLynxError.getErrorCode());
                        } else {
                            numValueOf = null;
                        }
                        sb2.append(numValueOf);
                        sb2.append(' ');
                        if (cubeLynxError != null) {
                            errorMsg = cubeLynxError.getErrorMsg();
                        }
                        sb2.append(errorMsg);
                        ALog.w(str4, StringBuilderCache.release(sb2));
                        if (cubeLynxError != null) {
                            if (cubeLynxError.getErrorCode() > 0 && cubeLynxError.getErrorCode() < 200) {
                                this.a.LJIIIIZZ(DCardLynxLayer.LoadStatus.LYNX_LOAD_FAILED, String.valueOf(cubeLynxError.getErrorCode()), cubeLynxError.getErrorMsg());
                                return;
                            }
                            C1011470cJq props = this.a.LIZIZ.LIZ;
                            String errorCode = String.valueOf(cubeLynxError.getErrorCode());
                            String errorMsg2 = cubeLynxError.getErrorMsg();
                            Intrinsics.checkNotNullParameter(props, "props");
                            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                            if (errorMsg2 == null) {
                                errorMsg2 = "";
                            }
                            C1011580cK1.LIZ(new C1011570cK0(props, errorCode, errorMsg2) { // from class: X.0cK9
                                public final String LIZJ;
                                public final String LIZLLL;

                                @Override // X.C1011570cK0
                                public final JSONObject LIZ() throws JSONException {
                                    JSONObject jSONObjectLIZ = super.LIZ();
                                    jSONObjectLIZ.put("error_code", this.LIZJ);
                                    jSONObjectLIZ.put("error_msg", this.LIZLLL);
                                    return jSONObjectLIZ;
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super("dcard_lynx_runtime_error", props);
                                    Intrinsics.checkNotNullParameter(props, "props");
                                    Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                                    this.LIZJ = errorCode;
                                    this.LIZLLL = errorMsg2;
                                }
                            });
                        }
                    }

                    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                    public final void onLoadUriFailed(String uri2, CubeContext context, Throwable cause) {
                        Intrinsics.checkNotNullParameter(uri2, "uri");
                        Intrinsics.checkNotNullParameter(context, "context");
                        Intrinsics.checkNotNullParameter(cause, "cause");
                        this.a.LJIIIIZZ(DCardLynxLayer.LoadStatus.URI_LOAD_FAILED, null, cause.getMessage());
                    }

                    @Override // com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener.Base, com.bytedance.ies.ugc.aweme.cube.api.i.ICubeListener
                    public final void onTimingUpdate(CubeContext context, Map<String, Object> map, Map<String, Long> map2, String str4) {
                        Intrinsics.checkNotNullParameter(context, "context");
                        if (map != null) {
                            this.a.LJFF.LJI = map;
                        }
                    }
                });
                LifeServiceCardStatus lifeServiceCardStatus = LifeServiceCardStatus.START_PRELOAD;
                C1011470cJq c1011470cJq = this.LIZIZ.LIZ;
                C1011780cKL.LIZ(lifeServiceCardStatus, c1011470cJq.LIZIZ, c1011470cJq.LIZLLL, c1011470cJq.LIZJ, null);
                iPoiLynxKitDelegateLIZLLL.load(cubeInternalSchemaModelLIZLLL, new ALambdaS907S0100000_23(this, 443));
                View viewRealView = iPoiLynxKitDelegateLIZLLL.realView();
                if (viewRealView != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(this.LJIIJJI, viewRealView);
                    addView(viewRealView);
                }
                View viewRealView2 = iPoiLynxKitDelegateLIZLLL.realView();
                if (viewRealView2 != null) {
                    viewRealView2.setTag(R.id.fgc, this.LJIIJJI);
                }
                IPoiLynxKitDelegate iPoiLynxKitDelegate2 = this.LJ;
                if (iPoiLynxKitDelegate2 != null && (cubeContext = iPoiLynxKitDelegate2.getCubeContext()) != null) {
                    str3 = cubeContext.LJIILL;
                }
                C1509930pHo.LIZ(str3).registerHolder(Aweme.class, this.LIZIZ.LIZ.LIZIZ);
                return;
            }
            if (!this.LIZ.isDestroyed() && !this.LIZ.isFinishing()) {
                LJIIIIZZ(LoadStatus.URI_LOAD_FAILED, null, "Cube.getDelegate return null, maybe lynx env not ready.");
                return;
            }
            LoadStatus loadStatus = LoadStatus.URI_LOAD_FAILED;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Invalid activity state: ");
            if (this.LIZ.isDestroyed()) {
                str = "destroyed";
            } else if (this.LIZ.isFinishing()) {
                str = "is finishing";
            } else {
                str = "unknown";
            }
            sb2.append(str);
            sb2.append(", isAppBackground: ");
            sb2.append(AppMonitor.INSTANCE.isAppBackground());
            LJIIIIZZ(loadStatus, null, StringBuilderCache.release(sb2));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.dc.dca1", "dolo", "java/lang/Throwable", ProfileManager.VERSION);
            String str4 = this.LIZLLL;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("exception when load: ");
            sb3.append(th);
            ALog.e(str4, StringBuilderCache.release(sb3));
        }
    }

    @Override // X.C1011420cJl
    public final void LIZLLL(DCard.ShowReason reason, Integer num) {
        String aid;
        boolean z;
        PoiDcardStruct poiDcardStruct;
        PoiDcardControlStruct poiDcardControlStruct;
        int iLJIIIIZZ;
        Integer num2;
        int iIntValue;
        Intrinsics.checkNotNullParameter(reason, "reason");
        boolean z2 = true;
        this.LJII = true;
        C1012240cL5 c1012240cL5 = this.LJFF;
        if (c1012240cL5.LIZJ == null) {
            c1012240cL5.LIZJ = Long.valueOf(System.currentTimeMillis());
        }
        C1012240cL5 c1012240cL52 = this.LJFF;
        System.currentTimeMillis();
        c1012240cL52.getClass();
        IPoiLynxKitDelegate iPoiLynxKitDelegate = this.LJ;
        String str = null;
        if (iPoiLynxKitDelegate != null) {
            IPoiLynxKitDelegate.DefaultImpls.updateGlobalProps$default(iPoiLynxKitDelegate, LJII(), null, 2, null);
        }
        Aweme aweme = this.LIZIZ.LIZ.LIZIZ;
        if (aweme == null || (aid = aweme.getAid()) == null) {
            aid = "";
        }
        DCard.ShowReason showReason = DCard.ShowReason.PAGE_SELECT;
        if (reason == showReason) {
            HashMap<String, Integer> map = LJIILJJIL;
            Integer num3 = map.get(aid);
            if (num3 != null) {
                iIntValue = num3.intValue();
            } else {
                iIntValue = 0;
            }
            map.put(aid, Integer.valueOf(iIntValue + 1));
        }
        Integer num4 = LJIILJJIL.get(aid);
        if (num4 != null && num4.intValue() != 1) {
            z = false;
        } else {
            z = true;
        }
        C1012250cL6 c1012250cL6 = new C1012250cL6(reason, z, num);
        IPoiLynxKitDelegate iPoiLynxKitDelegate2 = this.LJ;
        if (iPoiLynxKitDelegate2 != null) {
            String str2 = c1012250cL6.LIZ;
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to(MiPushCommandMessage.KEY_REASON, c1012250cL6.LIZIZ.getTag()), TuplesKt.to("is_first_display_session", Integer.valueOf(c1012250cL6.LIZJ ? 1 : 0)));
            if (TextUtils.equals(c1012250cL6.LIZIZ.getTag(), showReason.getTag())) {
                IPoiDCardService iPoiDCardServiceLJIJ = DCardServiceImpl.LJIJ();
                if (iPoiDCardServiceLJIJ == null || (iLJIIIIZZ = iPoiDCardServiceLJIJ.LJIIIIZZ()) == -1 || ((num2 = c1012250cL6.LIZLLL) != null && num2.intValue() == iLJIIIIZZ)) {
                    z2 = false;
                }
                mapMutableMapOf.put("fastScroll", Boolean.valueOf(z2));
            }
            iPoiLynxKitDelegate2.sendEvent(str2, new JSONObject(mapMutableMapOf));
        }
        if (z) {
            Aweme aweme2 = this.LIZIZ.LIZ.LIZIZ;
            if (aweme2 != null && (poiDcardStruct = aweme2.poiDcardStruct) != null && (poiDcardControlStruct = poiDcardStruct.controlStruct) != null) {
                str = poiDcardControlStruct.pageId;
            }
            DCardServiceImpl.LJIJ().LIZLLL(str, aid);
        }
        IPoiLynxKitDelegate iPoiLynxKitDelegate3 = this.LJ;
        if (iPoiLynxKitDelegate3 != null) {
            iPoiLynxKitDelegate3.onShow();
        }
    }

    public static void LJI(final DCardLynxLayer dCardLynxLayer, final String str, final Function0 function0) {
        boolean z;
        int iLIZIZ;
        dCardLynxLayer.getClass();
        boolean zCheckIsExists = GeckoUtils.checkIsExists(str);
        if (C1012160cKx.LIZIZ(str) && !zCheckIsExists) {
            z = true;
        } else {
            z = false;
        }
        C779790Ube c779790UbeLIZLLL = DCardSettings.LIZ().LIZLLL();
        if (c779790UbeLIZLLL != null) {
            iLIZIZ = c779790UbeLIZLLL.LIZIZ();
        } else {
            iLIZIZ = 3;
        }
        ALambdaS907S0100000_23 aLambdaS907S0100000_23 = new ALambdaS907S0100000_23(dCardLynxLayer, 444);
        if (z) {
            String str2 = dCardLynxLayer.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("gecko not exist, channel ");
            sb.append(str);
            sb.append(", config.geckoRetryTimes: ");
            sb.append(iLIZIZ);
            sb.append(", cur retry: ");
            sb.append(dCardLynxLayer.LJIIIIZZ);
            ALog.d(str2, StringBuilderCache.release(sb));
            int i = dCardLynxLayer.LJIIIIZZ;
            if (i < iLIZIZ) {
                dCardLynxLayer.LJIIIIZZ = i + 1;
                if (dCardLynxLayer.LJIIJ == null) {
                    dCardLynxLayer.LJIIJ = GeckoClientManager.INSTANCE.getGeckoClientFromRegister(C1532150pre.LJ.LIZ());
                }
                HashMap map = new HashMap();
                map.put(UnslidableGeckoHelper.LIZ(), CollectionsKt__CollectionsKt.mutableListOf(new CheckRequestBodyModel.TargetChannel(str)));
                GeckoClient geckoClient = dCardLynxLayer.LJIIJ;
                if (geckoClient != null) {
                    OptionCheckUpdateParams optionCheckUpdateParams = new OptionCheckUpdateParams();
                    optionCheckUpdateParams.setEnableThrottle(false);
                    optionCheckUpdateParams.setChannelUpdatePriority(2);
                    optionCheckUpdateParams.setListener(new GeckoUpdateListener() { // from class: X.0cLM
                        public final void LJIIIZ(String msg) {
                            Intrinsics.checkNotNullParameter(msg, "msg");
                            DCardLynxLayer dCardLynxLayer2 = dCardLynxLayer;
                            if (!dCardLynxLayer2.LJIIIZ) {
                                DCardLynxLayer.LJI(dCardLynxLayer2, str, function0);
                            }
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onUpdateFailed(UpdatePackage updatePackage, Throwable th) {
                            String channel;
                            if (updatePackage != null) {
                                channel = updatePackage.getChannel();
                            } else {
                                channel = null;
                            }
                            if (TextUtils.equals(channel, str)) {
                                if (th != null) {
                                    th.getMessage();
                                }
                                LJIIIZ("onUpdateFailed");
                            }
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onUpdateSuccess(UpdatePackage updatePackage, long j) {
                            String channel;
                            if (updatePackage != null) {
                                channel = updatePackage.getChannel();
                            } else {
                                channel = null;
                            }
                            if (TextUtils.equals(channel, str)) {
                                LJIIIZ("onUpdateSuccess");
                            }
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onCheckServerVersionFail(Map<String, List<Pair<String, Long>>> map2, Throwable th) {
                            List<Pair<String, Long>> list;
                            if (map2 != null && (list = map2.get(UnslidableGeckoHelper.LIZ())) != null) {
                                String str3 = str;
                                for (Object obj : list) {
                                    if (Intrinsics.areEqual(((Pair) obj).first, str3)) {
                                        if (obj != null) {
                                            if (th != null) {
                                                th.getMessage();
                                            }
                                            LJIIIZ("onCheckServerVersionFail");
                                            return;
                                        }
                                        return;
                                    }
                                }
                            }
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onCheckServerVersionSuccess(Map<String, List<Pair<String, Long>>> map2, Map<String, List<UpdatePackage>> map3) {
                            List<UpdatePackage> list;
                            List<Pair<String, Long>> list2;
                            if (map2 != null && (list2 = map2.get(UnslidableGeckoHelper.LIZ())) != null) {
                                String str3 = str;
                                Iterator<T> it = list2.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        break;
                                    }
                                    Object next = it.next();
                                    if (Intrinsics.areEqual(((Pair) next).first, str3)) {
                                        if (next != null) {
                                            return;
                                        }
                                    }
                                }
                            }
                            if (map3 != null && (list = map3.get(UnslidableGeckoHelper.LIZ())) != null) {
                                String str4 = str;
                                Iterator<T> it2 = list.iterator();
                                while (true) {
                                    if (!it2.hasNext()) {
                                        break;
                                    }
                                    Object next2 = it2.next();
                                    if (Intrinsics.areEqual(((UpdatePackage) next2).getChannel(), str4)) {
                                        if (next2 != null) {
                                            return;
                                        }
                                    }
                                }
                            }
                            LJIIIZ("onCheckServerVersionSuccess");
                        }

                        @Override // com.bytedance.geckox.listener.GeckoUpdateListener
                        public final void onCheckRequestIntercept(int i2, Map<String, List<Pair<String, Long>>> map2, Throwable th) {
                            List<Pair<String, Long>> list;
                            if (map2 != null && (list = map2.get(UnslidableGeckoHelper.LIZ())) != null) {
                                String str3 = str;
                                for (Object obj : list) {
                                    if (Intrinsics.areEqual(((Pair) obj).first, str3)) {
                                        if (obj != null) {
                                            if (th != null) {
                                                th.getMessage();
                                            }
                                            LJIIIZ("onCheckRequestIntercept");
                                            return;
                                        }
                                        return;
                                    }
                                }
                            }
                        }
                    });
                    geckoClient.checkUpdateMulti((String) null, map, optionCheckUpdateParams);
                    return;
                }
                LJI(dCardLynxLayer, str, function0);
                return;
            }
            aLambdaS907S0100000_23.invoke("gecko retry count over max count");
            function0.invoke();
            return;
        }
        if (C1012160cKx.LIZIZ(str)) {
            aLambdaS907S0100000_23.invoke("gecko channel exist");
        }
        function0.invoke();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v8, types: [X.08cP] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.0cKz, com.bytedance.ies.xbridge.event.JsEventSubscriber] */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r4v3, types: [android.net.Uri, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v4 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v7 */
    public DCardLynxLayer(final Activity context, C1011150cJK cardConfig, C1011190cJO layerConfig) {
        super(layerConfig);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(cardConfig, "cardConfig");
        Intrinsics.checkNotNullParameter(layerConfig, "layerConfig");
        this.LIZ = context;
        this.LIZIZ = cardConfig;
        this.LIZJ = layerConfig;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DCardLynxLayer(");
        int i = LJIILIIL;
        LJIILIIL = i + 1;
        sb.append(i);
        sb.append(')');
        String strRelease = StringBuilderCache.release(sb);
        this.LIZLLL = strRelease;
        this.LJFF = new C1012240cL5();
        this.LJI = LoadStatus.NOT_LOAD;
        this.LJIIJJI = new FrameLayout(context) { // from class: X.08cP
            @Override // android.view.ViewGroup, android.view.View
            public final void dispatchConfigurationChanged(Configuration configuration) {
                super.dispatchConfigurationChanged(configuration);
                IPoiLynxKitDelegate iPoiLynxKitDelegate = this.a.LJ;
                if (iPoiLynxKitDelegate != null) {
                    iPoiLynxKitDelegate.onConfigurationChanged(configuration);
                }
            }

            @Override // android.view.View
            public final boolean onTouchEvent(MotionEvent motionEvent) {
                Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
                if (boolValueOf != null) {
                    boolean zBooleanValue = boolValueOf.booleanValue();
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            v2.LIZJ(zBooleanValue, motionEvent, this);
                            return zBooleanValue;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.dc.DCardLynxLayer$rootView$1", "com_ss_android_ugc_aweme_poi_dcard_DCardLynxLayer$rootView$1_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    return zBooleanValue;
                }
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
            }

            {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new ViewGroup.LayoutParams(-1, -1));
                setImportantForAccessibility(4);
            }
        };
        ?? r1 = new JsEventSubscriber() { // from class: X.0cKz
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) {
                String strOptString;
                String strOptString2;
                String str;
                Function1<? super Js2NativeEvent, Unit> function1;
                CubeContext cubeContext;
                CubeContext cubeContext2;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                XReadableMap params = jsEvent.getParams();
                String str2 = null;
                if (params != null) {
                    strOptString = XCollectionsKt.optString(params, Scene.SCENE_SERVICE, "");
                    strOptString2 = XCollectionsKt.optString(params, "containerID", "");
                } else {
                    strOptString = null;
                    strOptString2 = null;
                }
                if (!Intrinsics.areEqual(strOptString, this.a.LIZIZ.LIZ.LIZ)) {
                    String str3 = this.a.LIZLLL;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("received js event: ");
                    sb2.append(jsEvent.getEventName());
                    sb2.append(", but scene not match. Received: ");
                    sb2.append(strOptString);
                    sb2.append(", Expected: ");
                    sb2.append(this.a.LIZIZ.LIZ.LIZ);
                    ALog.w(str3, StringBuilderCache.release(sb2));
                    return;
                }
                IPoiLynxKitDelegate iPoiLynxKitDelegate = this.a.LJ;
                if (iPoiLynxKitDelegate != null && (cubeContext2 = iPoiLynxKitDelegate.getCubeContext()) != null) {
                    str = cubeContext2.LJIILL;
                } else {
                    str = null;
                }
                if (!Intrinsics.areEqual(strOptString2, str)) {
                    String str4 = this.a.LIZLLL;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("received js event: ");
                    sb3.append(jsEvent.getEventName());
                    sb3.append(", but containerId not match. Received: ");
                    sb3.append(strOptString2);
                    sb3.append(", Expected: ");
                    IPoiLynxKitDelegate iPoiLynxKitDelegate2 = this.a.LJ;
                    if (iPoiLynxKitDelegate2 != null && (cubeContext = iPoiLynxKitDelegate2.getCubeContext()) != null) {
                        str2 = cubeContext.LJIILL;
                    }
                    sb3.append(str2);
                    sb3.append(", cubeDelegate: ");
                    sb3.append(this.a.LJ);
                    ALog.w(str4, StringBuilderCache.release(sb3));
                    return;
                }
                String eventName = jsEvent.getEventName();
                int iHashCode = eventName.hashCode();
                if (iHashCode != -1851288869) {
                    if (iHashCode != -392365833) {
                        if (iHashCode == 1149969290 && eventName.equals("dcardLoadBizSuccess")) {
                            this.a.LJFF.LJ = Long.valueOf(System.currentTimeMillis());
                            this.a.LJIIIIZZ(DCardLynxLayer.LoadStatus.LOAD_SUCCEED, null, null);
                            return;
                        }
                        return;
                    }
                    if (!eventName.equals("dcardLoadBizFail")) {
                        return;
                    }
                    this.a.LJIIIIZZ(DCardLynxLayer.LoadStatus.BIZ_FAILED, XCollectionsKt.optString(params, "errorCode", ""), XCollectionsKt.optString(params, "errorMsg", ""));
                    return;
                }
                if (!eventName.equals("dcardBizEvent") || (function1 = this.a.LIZJ.LIZLLL.LIZ) == null) {
                    return;
                }
                function1.invoke(jsEvent);
            }
        };
        this.LJIIL = r1;
        ALog.d(strRelease, "subscribeJsEvents");
        EventBusWrapper.register(this);
        EventCenter.registerJsEventSubscriber("dcardLoadBizFail", r1);
        EventCenter.registerJsEventSubscriber("dcardLoadBizSuccess", r1);
        EventCenter.registerJsEventSubscriber("dcardBizEvent", r1);
        DCardLynxLayerLoaderConfig dCardLynxLayerLoaderConfig = layerConfig.LIZJ;
        if (dCardLynxLayerLoaderConfig.LIZJ == DCardLynxLayerLoaderConfig.LoadMode.IMMEDIATE) {
            String str = dCardLynxLayerLoaderConfig.LIZ;
            boolean zLIZIZ = C1012160cKx.LIZIZ(str);
            final String str2 = str;
            if (!zLIZIZ) {
                if (C1012160cKx.LIZIZ(layerConfig.LIZJ.LIZ)) {
                    str2 = layerConfig.LIZJ.LIZ;
                } else {
                    str2 = 0;
                }
            }
            try {
                str2 = Uri.parse(str2);
                if (str2 != 0) {
                    LJIIIIZZ(LoadStatus.LOADING_URI, null, null);
                    this.LJFF.LIZ = Long.valueOf(System.currentTimeMillis());
                    try {
                        String queryParameter = str2.getQueryParameter("channel");
                        if (((Boolean) DcardNeedFetchGeckoExperiment.LIZ.getValue()).booleanValue()) {
                            ThreadUtils.LIZIZ(new Runnable() { // from class: X.0cL8
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    this.a.LJFF(str2);
                                }
                            });
                            return;
                        } else {
                            LJI(this, queryParameter, new ALambdaS548S0200000_23(this, (Uri) str2, 29));
                            return;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.dc.dca1", "lo", "java/lang/Exception", ProfileManager.VERSION);
                        LoadStatus loadStatus = LoadStatus.URI_LOAD_FAILED;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("parse channel error, uri: ");
                        sb2.append((Object) str2);
                        LJIIIIZZ(loadStatus, null, StringBuilderCache.release(sb2));
                        return;
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.p.dc.dca1", "paur", "java/lang/Throwable", ProfileManager.VERSION);
                ALog.e(this.LIZLLL, "failed to parse uri, raw is: " + str2);
            }
            LJIIIIZZ(LoadStatus.URI_LOAD_FAILED, null, "uri is empty");
        }
    }

    public final void LJIIIIZZ(final LoadStatus loadStatus, final String str, final String str2) {
        Object next;
        Object objCreateFailure;
        int i;
        Integer numValueOf;
        if (loadStatus.isFailed()) {
            String str3 = this.LIZLLL;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set load status ");
            sb.append(loadStatus);
            sb.append(", errorCode: ");
            sb.append(str);
            sb.append(", errorMsg: ");
            sb.append(str2);
            sb.append(", scene: ");
            sb.append(this.LIZIZ.LIZ.LIZ);
            ALog.e(str3, StringBuilderCache.release(sb));
        } else {
            String str4 = this.LIZLLL;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("set load status ");
            sb2.append(loadStatus);
            sb2.append(", scene: ");
            sb2.append(this.LIZIZ.LIZ.LIZ);
            sb2.append(", cube delegate: ");
            sb2.append(this.LJ);
            ALog.i(str4, StringBuilderCache.release(sb2));
        }
        Integer numValueOf2 = null;
        if (!this.LIZJ.LIZJ.LJ) {
            if (this.LJI == LoadStatus.BIZ_FAILED) {
                C1011360cJf c1011360cJf = new C1011360cJf();
                c1011360cJf.LIZ = "not wait for biz success but got biz failed.";
                C1011470cJq c1011470cJq = this.LIZIZ.LIZ;
                c1011360cJf.LIZJ = c1011470cJq.LIZ;
                Aweme aweme = c1011470cJq.LIZIZ;
                if (aweme != null) {
                    numValueOf = Integer.valueOf(aweme.getAwemeType());
                } else {
                    numValueOf = null;
                }
                c1011360cJf.LIZLLL = numValueOf;
                C1011780cKL.LIZIZ(c1011360cJf);
            }
        } else if ((this.LJI.isFailed() || this.LJI.isSucceed()) && (loadStatus.isFailed() || loadStatus.isSucceed())) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("cur load status: ");
            sb3.append(this.LJI);
            sb3.append(" is terminated, it shouldn't update.");
            Throwable th = new Throwable(StringBuilderCache.release(sb3));
            ALog.e(this.LIZLLL, th.getMessage());
            CrashlyticsWrapper.logException(th);
            return;
        }
        this.LJI = loadStatus;
        Function3<? super LoadStatus, ? super String, ? super String, Unit> function3 = this.LIZJ.LIZLLL.LIZIZ;
        if (function3 != null) {
            function3.invoke(loadStatus, str, str2);
        }
        if (loadStatus.isFailed() || loadStatus.isSucceed()) {
            final C1011470cJq props = this.LIZIZ.LIZ;
            Intrinsics.checkNotNullParameter(props, "props");
            C1011580cK1.LIZ(new C1011570cK0(loadStatus, str, str2, props) { // from class: X.0cKy
                public final DCardLynxLayer.LoadStatus LIZJ;
                public final String LIZLLL;
                public final String LJ;
                public final Boolean LJFF;

                @Override // X.C1011570cK0
                public final JSONObject LIZ() throws JSONException {
                    int i2;
                    JSONObject jSONObjectLIZ = super.LIZ();
                    if (this.LIZJ == DCardLynxLayer.LoadStatus.LOAD_SUCCEED) {
                        i2 = 1;
                    } else {
                        i2 = 0;
                    }
                    jSONObjectLIZ.put("load_status", i2);
                    jSONObjectLIZ.put("status_code", this.LIZJ.getStatusCode());
                    jSONObjectLIZ.put("error_code", this.LIZLLL);
                    jSONObjectLIZ.put("error_msg", this.LJ);
                    Boolean bool = this.LJFF;
                    if (bool != null) {
                        jSONObjectLIZ.put("from_pre_create", bool.booleanValue() ? 1 : 0);
                    }
                    return jSONObjectLIZ;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("feed_card_container_lynx_load_status", props);
                    Boolean bool = Boolean.FALSE;
                    Intrinsics.checkNotNullParameter(loadStatus, "loadStatus");
                    Intrinsics.checkNotNullParameter(props, "props");
                    this.LIZJ = loadStatus;
                    this.LIZLLL = str;
                    this.LJ = str2;
                    this.LJFF = bool;
                }
            });
            if (loadStatus.isFailed()) {
                C1011150cJK config = this.LIZIZ;
                Intrinsics.checkNotNullParameter(config, "config");
                if (Intrinsics.areEqual(str2, "cdn Invalid URL")) {
                    Iterator<T> it = config.LIZIZ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (next instanceof C1011190cJO) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    C1011200cJP c1011200cJP = (C1011200cJP) next;
                    if (c1011200cJP != null) {
                        try {
                            String str5 = ((C1011190cJO) c1011200cJP).LIZJ.LIZ;
                            String queryParameter = Uri.parse(str5).getQueryParameter("channel");
                            boolean zCheckIsExists = GeckoUtils.checkIsExists(queryParameter);
                            if (zCheckIsExists) {
                                GeckoUtils.clearPackageByChannel(C1532150pre.LJ.LIZ(), queryParameter);
                            }
                            C1011360cJf c1011360cJf2 = new C1011360cJf();
                            c1011360cJf2.LIZ = "fix cdn invalid url";
                            if (!zCheckIsExists) {
                                i = 0;
                            } else {
                                i = 1;
                            }
                            c1011360cJf2.LIZIZ = i;
                            c1011360cJf2.LIZJ = str5;
                            Aweme aweme2 = config.LIZ.LIZIZ;
                            if (aweme2 != null) {
                                numValueOf2 = Integer.valueOf(aweme2.getAwemeType());
                            }
                            c1011360cJf2.LIZLLL = numValueOf2;
                            C1011780cKL.LIZIZ(c1011360cJf2);
                            objCreateFailure = Unit.INSTANCE;
                            Result.m1866constructorimpl(objCreateFailure);
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.p.dc.dca4", "tryFixCdnInvalidIfNeed$poi_dcard_release", "java/lang/Throwable", ProfileManager.VERSION);
                            objCreateFailure = ResultKt.createFailure(th2);
                            Result.m1866constructorimpl(objCreateFailure);
                        }
                        Result.m1865boximpl(objCreateFailure);
                    }
                }
            }
        }
        if (loadStatus.isFailed() || this.LJIIIZ) {
            if (this.LJIIIZ) {
                String str6 = this.LIZLLL;
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("dcard layer is already destroyed, but received load status: ");
                sb4.append(loadStatus);
                ALog.w(str6, StringBuilderCache.release(sb4));
            }
            LIZ();
        }
    }
}
