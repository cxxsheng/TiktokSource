package com.ss.android.ugc.aweme.search.intermediate.dynamic.helper;

import X.C1168060gOP;
import X.C1168500gP7;
import X.C1168920gPn;
import X.C896070Yyo;
import X.InterfaceC1168100gOT;
import X.InterfaceC1168590gPG;
import X.RunnableC1169730gR6;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.api.AnnieXApi;
import com.bytedance.android.anniex.api.AnnieXLynxModelBuilder;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.model.LynxViewBuilderParams;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.bullet.core.device.BulletDeviceUtils;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.ugc.aha.util.component.ActivityUtil;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.info.ScreenUtils;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.TemplateData;
import com.lynx.tasm.base.TraceEvent;
import com.ss.android.ugc.aweme.bullet.impl.BulletService;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.search.intermediate.dynamic.helper.SearchIntermediatePreloadHelper;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.utils.DynamicTool;
import com.ss.android.ugc.aweme.search.utils.SearchDynamicTools;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.android.cachalot.core.model.FeedModel;
import com.ss.ugc.android.cachalot.core.model.RenderInfoItem;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;
import kotlin.jvm.internal.AFLambdaS379S0000000_21;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes20.dex */
public final class SearchIntermediatePreloadHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(771));

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class PreloadEventType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ PreloadEventType[] $VALUES;
        public static final PreloadEventType CANCEL;
        public static final PreloadEventType HIT;
        public static final PreloadEventType START;
        public final String type;

        public static EnumEntries<PreloadEventType> getEntries() {
            return $ENTRIES;
        }

        public final String getType() {
            return this.type;
        }

        public static PreloadEventType[] values() {
            return (PreloadEventType[]) $VALUES.clone();
        }

        static {
            PreloadEventType preloadEventType = new PreloadEventType("START", 0, "start");
            START = preloadEventType;
            PreloadEventType preloadEventType2 = new PreloadEventType("CANCEL", 1, "cancel");
            CANCEL = preloadEventType2;
            PreloadEventType preloadEventType3 = new PreloadEventType("HIT", 2, "hit");
            HIT = preloadEventType3;
            PreloadEventType[] preloadEventTypeArr = {preloadEventType, preloadEventType2, preloadEventType3};
            $VALUES = preloadEventTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(preloadEventTypeArr);
        }

        public static PreloadEventType valueOf(String str) {
            return (PreloadEventType) Enum.valueOf(PreloadEventType.class, str);
        }

        public PreloadEventType(String str, int i, String str2) {
            this.type = str2;
        }
    }

    public static C1168920gPn LIZIZ(SearchEnterParam searchEnterParam) throws JSONException {
        int i;
        C1168920gPn c1168920gPn = null;
        if (searchEnterParam != null) {
            String simpleName = C1168060gOP.LIZIZ(searchEnterParam).getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            Lazy lazy = LIZ;
            Future future = (Future) ((ConcurrentHashMap) lazy.getValue()).get(simpleName);
            if (future != null) {
                ((ConcurrentHashMap) lazy.getValue()).remove(simpleName);
                long jCurrentTimeMillis = System.currentTimeMillis();
                try {
                    c1168920gPn = (C1168920gPn) future.get(0L, TimeUnit.MILLISECONDS);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.int7.dy.h.sea356", "gpreres", "java/lang/Exception", ProfileManager.VERSION);
                }
                long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                PreloadEventType preloadEventType = PreloadEventType.HIT;
                String searchStyle = searchEnterParam.getSearchStyle();
                String enterSearchFrom = searchEnterParam.getEnterSearchFrom();
                Long lValueOf = Long.valueOf(jCurrentTimeMillis2);
                if (c1168920gPn == null) {
                    i = 1;
                } else {
                    i = 0;
                }
                LIZLLL(preloadEventType, searchStyle, enterSearchFrom, 0L, lValueOf, Integer.valueOf(i));
                return c1168920gPn;
            }
        }
        return null;
    }

    /* JADX WARN: Type inference failed for: r3v1, types: [X.0gR6] */
    public static RunnableC1169730gR6 LIZ(final SearchEnterParam searchEnterParam, final String str) {
        FeedModel feedModelLJIL;
        CopyOnWriteArrayList<RenderInfoItem> renderInfo;
        RenderInfoItem renderInfoItem;
        JsonObject jsonObjectLIZ;
        JsonElement jsonElement;
        final String asString;
        final InterfaceC1168590gPG interfaceC1168590gPGLJIIZILJ;
        if (searchEnterParam == null) {
            return null;
        }
        final String simpleName = C1168060gOP.LIZIZ(searchEnterParam).getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        Lazy lazy = LIZ;
        if (((ConcurrentHashMap) lazy.getValue()).get(simpleName) != null || C1168500gP7.LJFF(searchEnterParam)) {
            return null;
        }
        BulletService.createIBulletServicebyMonsterPlugin(false).getBulletBid();
        final InterfaceC1168100gOT interfaceC1168100gOTLIZIZ = C1168060gOP.LIZIZ(searchEnterParam);
        C896070Yyo c896070YyoLJFF = interfaceC1168100gOTLIZIZ.LJFF();
        if (!c896070YyoLJFF.LIZ || !c896070YyoLJFF.LJ || (feedModelLJIL = interfaceC1168100gOTLIZIZ.LJIL()) == null || (renderInfo = feedModelLJIL.getRenderInfo()) == null || (renderInfoItem = (RenderInfoItem) CollectionsKt___CollectionsKt.firstOrNull((List) renderInfo)) == null || (jsonObjectLIZ = renderInfoItem.LIZ()) == null || (jsonElement = jsonObjectLIZ.get("schema")) == null || (asString = jsonElement.getAsString()) == null || (interfaceC1168590gPGLJIIZILJ = interfaceC1168100gOTLIZIZ.LJIIZILJ()) == null) {
            return null;
        }
        final Future futureSubmit = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor().submit(new Callable() { // from class: X.0gR2
            @Override // java.util.concurrent.Callable
            public final Object call() throws Throwable {
                C1169710gR4 c1169710gR4LIZIZ;
                Uri uriRemoveQueryParameterSafely;
                Context applicationContext;
                AnnieXLynxModelBuilder annieXLynxModelBuilder;
                Lazy lazy2 = SearchIntermediatePreloadHelper.LIZ;
                SearchIntermediatePreloadHelper.LIZLLL(SearchIntermediatePreloadHelper.PreloadEventType.START, searchEnterParam.getSearchStyle(), searchEnterParam.getEnterSearchFrom(), null, null, null);
                InterfaceC1169700gR3 interfaceC1169700gR3LJJIIZ = interfaceC1168100gOTLIZIZ.LJJIIZ();
                if (interfaceC1169700gR3LJJIIZ != null) {
                    interfaceC1169700gR3LJJIIZ.LIZ();
                }
                Map<String, ? extends Object> mapLIZLLL = interfaceC1168590gPGLJIIZILJ.LIZLLL(searchEnterParam);
                TemplateData templateDataLJ = interfaceC1168590gPGLJIIZILJ.LJ(searchEnterParam);
                String str2 = asString;
                InterfaceC1169700gR3 interfaceC1169700gR3LJJIIZ2 = interfaceC1168100gOTLIZIZ.LJJIIZ();
                if (interfaceC1169700gR3LJJIIZ2 != null) {
                    c1169710gR4LIZIZ = interfaceC1169700gR3LJJIIZ2.LIZIZ();
                } else {
                    c1169710gR4LIZIZ = null;
                }
                if (DynamicTool.LIZIZ()) {
                    TraceEvent.beginSection(0L, "qqq#contextFreePreload");
                }
                try {
                    uriRemoveQueryParameterSafely = SchemaUtilsKt.removeQueryParameterSafely(SearchDynamicTools.LIZ(SearchDynamicTools.LIZ, str2, "search_intermediate", false, null, 12), "enable_vsync_aligned_message_loop");
                    applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                    annieXLynxModelBuilder = new AnnieXLynxModelBuilder("default_bid", MapsKt__MapsKt.emptyMap(), LynxViewBuilderParams.copy$default(LynxViewBuilderParams.Companion.parseUri(uriRemoveQueryParameterSafely), false, null, null, null, 0, View.MeasureSpec.makeMeasureSpec(applicationContext.getResources().getDisplayMetrics().widthPixels, 1073741824), 0.0f, false, false, AFLambdaS379S0000000_21.get$arr$(104), false, 0, 0, null, null, null, null, true, false, false, false, null, false, 0.0f, 12451295, null), false);
                    SearchIntermediatePreloadHelper.LIZJ(applicationContext, mapLIZLLL);
                } catch (Throwable th) {
                    th = th;
                }
                try {
                    AnnieXLynxModel annieXLynxModelBuild = annieXLynxModelBuilder.build(uriRemoveQueryParameterSafely, false, templateDataLJ, mapLIZLLL, "dy_search");
                    AnnieXApi annieXApi = AnnieXApi.INSTANCE;
                    ContextProviderFactory contextProviderFactory = new ContextProviderFactory();
                    if (c1169710gR4LIZIZ != null) {
                        contextProviderFactory.registerHolder(TemplateBundle.class, c1169710gR4LIZIZ.LIZ);
                        TemplateData globalProps = annieXLynxModelBuild.getGlobalProps();
                        if (globalProps != null) {
                            globalProps.put("templateGeckoId", c1169710gR4LIZIZ.LIZJ);
                        }
                        C1186340grt.LIZIZ("qqq#registerHolderTemplateBundle");
                    }
                    annieXApi.getClass();
                    AnnieXApi.LIZ(applicationContext, annieXLynxModelBuild, contextProviderFactory);
                    if (DynamicTool.LIZIZ()) {
                        TraceEvent.endSection(0L, "qqq#contextFreePreload");
                    }
                    return new C1168920gPn(annieXLynxModelBuild, str);
                } catch (Throwable th2) {
                    th = th2;
                    if (DynamicTool.LIZIZ()) {
                        TraceEvent.endSection(0L, "qqq#contextFreePreload");
                    }
                    throw th;
                }
            }
        });
        ((ConcurrentHashMap) lazy.getValue()).put(simpleName, futureSubmit);
        return new Runnable() { // from class: X.0gR6
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                futureSubmit.cancel(true);
                Lazy lazy2 = SearchIntermediatePreloadHelper.LIZ;
                ((ConcurrentHashMap) SearchIntermediatePreloadHelper.LIZ.getValue()).remove(simpleName);
                SearchIntermediatePreloadHelper.LIZLLL(SearchIntermediatePreloadHelper.PreloadEventType.CANCEL, searchEnterParam.getSearchStyle(), searchEnterParam.getEnterSearchFrom(), null, null, null);
            }
        };
    }

    public static void LIZJ(Context context, Map map) {
        boolean z;
        int iMin;
        int iMax;
        if (DynamicTool.LIZIZ()) {
            TraceEvent.beginSection(0L, "qqq#injectPreloadGlobalProps");
        }
        try {
            Activity activityLIZJ = ActivityUtil.INSTANCE.LIZJ();
            if (activityLIZJ != null) {
                BulletDeviceUtils bulletDeviceUtils = BulletDeviceUtils.INSTANCE;
                double screenWidth = UIUtils.getScreenWidth(activityLIZJ);
                bulletDeviceUtils.getClass();
                map.put("contentWidth", Integer.valueOf(BulletDeviceUtils.LJIIIZ(activityLIZJ, screenWidth)));
            }
            BulletDeviceUtils bulletDeviceUtils2 = BulletDeviceUtils.INSTANCE;
            int screenWidth2 = bulletDeviceUtils2.getScreenWidth(context);
            int screenHeight = bulletDeviceUtils2.getScreenHeight(context);
            int i = 1;
            if (context.getResources().getConfiguration().orientation == 2) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                i = 0;
            }
            map.put("orientation", Integer.valueOf(i));
            if (screenWidth2 != 0 && screenHeight != 0) {
                map.put("screenWidth", Integer.valueOf(BulletDeviceUtils.LJIIIZ(context, screenWidth2)));
                map.put("screenHeight", Integer.valueOf(BulletDeviceUtils.LJIIIZ(context, screenHeight)));
                map.put("screenWidthPx", Integer.valueOf(screenWidth2));
                map.put("screenHeightPx", Integer.valueOf(screenHeight));
            } else {
                ScreenUtils screenUtils = ScreenUtils.INSTANCE;
                int screenWidth3 = screenUtils.getScreenWidth(context);
                int screenHeight2 = screenUtils.getScreenHeight(context);
                if (z) {
                    iMin = Math.max(screenWidth3, screenHeight2);
                    iMax = Math.min(screenWidth3, screenHeight2);
                } else {
                    iMin = Math.min(screenWidth3, screenHeight2);
                    iMax = Math.max(screenWidth3, screenHeight2);
                }
                map.put("screenWidth", Integer.valueOf(BulletDeviceUtils.LJIIIZ(context, iMin)));
                map.put("screenHeight", Integer.valueOf(BulletDeviceUtils.LJIIIZ(context, iMax)));
                map.put("screenWidthPx", Integer.valueOf(iMin));
                map.put("screenHeightPx", Integer.valueOf(iMax));
            }
        } finally {
            if (DynamicTool.LIZIZ()) {
                TraceEvent.endSection(0L, "qqq#injectPreloadGlobalProps");
            }
        }
    }

    public static void LIZLLL(PreloadEventType preloadEventType, String str, String str2, Long l, Long l2, Integer num) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("event_type", preloadEventType.getType());
        jSONObject.put("search_style", str);
        jSONObject.put("enter_from", str2);
        jSONObject.put("wait_ms", l);
        jSONObject.put("actual_wait_ms", l2);
        jSONObject.put("result_is_null", num);
        jSONObject.put("preload_type", "context_free");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("search_intermediate_preload", jSONObject, "com.ss.android.ugc.aweme.search.intermediate.dynamic.helper.SearchIntermediatePreloadHelper", "com.ss.android.ugc.aweme.search.intermediate.dynamic.helper.SearchIntermediatePreloadHelper", "sendPreloadEvent", "(Lcom/ss/android/ugc/aweme/search/intermediate/dynamic/helper/SearchIntermediatePreloadHelper$PreloadEventType;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Integer;)V", "0");
    }
}
