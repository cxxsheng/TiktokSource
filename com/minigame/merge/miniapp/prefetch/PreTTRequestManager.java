package com.minigame.merge.miniapp.prefetch;

import X.C472780IZd;
import android.app.Application;
import com.bytedance.bdp.app.miniapp.business.debug.contextservice.SwitchManager;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.pkg.base.PkgReader;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.bullet.service.base.IPreLoadServiceKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.jsbridge.JscCoreService;
import java.io.File;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS50S0310000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class PreTTRequestManager {
    public static final PreTTRequestManager LIZ = new PreTTRequestManager();
    public static final ConcurrentHashMap<String, Boolean> LIZIZ = new ConcurrentHashMap<>();

    static {
        new HashSet();
    }

    public static File LIZJ(BdpAppContext appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        File file = new File(((PathService) appContext.getService(PathService.class)).getCurrentContextUserDir(), "gamecaches/predownload");
        if (!file.exists()) {
            file.mkdirs();
        }
        return file;
    }

    public static boolean LIZIZ(String appId) {
        JSONObject settingJson;
        boolean z;
        boolean zBooleanValue;
        JSONArray jSONArrayOptJSONArray;
        Object objCreateFailure;
        boolean z2;
        Intrinsics.checkNotNullParameter(appId, "appId");
        ConcurrentHashMap<String, Boolean> concurrentHashMap = LIZIZ;
        Application applicationContext = null;
        if (concurrentHashMap.containsKey(appId)) {
            Boolean bool = concurrentHashMap.get(appId);
            if (bool == null) {
                bool = Boolean.FALSE;
            }
            zBooleanValue = bool.booleanValue();
        } else {
            JSONObject jSONObjectLIZLLL = C472780IZd.LIZLLL("bdp_startpage_prefetch");
            BdpHostSettingService bdpHostSettingService = (BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class);
            if (bdpHostSettingService != null) {
                settingJson = bdpHostSettingService.getSettingJson("bdp_mgl_prefetch_config");
            } else {
                settingJson = null;
            }
            if (jSONObjectLIZLLL != null && (jSONArrayOptJSONArray = jSONObjectLIZLLL.optJSONArray("black_appid_list")) != null && jSONArrayOptJSONArray.length() > 0 && CollectionsKt___CollectionsKt.contains(IPreLoadServiceKt.toStringList(jSONArrayOptJSONArray), appId)) {
                z = true;
            } else {
                z = false;
            }
            if (settingJson != null ? !(settingJson.optInt("enable", 0) != 1 || z) : !(jSONObjectLIZLLL == null || jSONObjectLIZLLL.optInt("enable", 0) != 1 || z)) {
                zBooleanValue = true;
            } else {
                zBooleanValue = false;
            }
            concurrentHashMap.put(appId, Boolean.valueOf(zBooleanValue));
        }
        try {
            BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(appId);
            if (appContextByAppId != null) {
                applicationContext = appContextByAppId.getApplicationContext();
            }
            if (NetworkUtils.isWifi(applicationContext) && zBooleanValue) {
                z2 = true;
            } else {
                z2 = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enable_prefetch ");
            sb.append(z2);
            sb.append(", enable:");
            sb.append(zBooleanValue);
            BdpLogger.i("PreTTRequestManager", StringBuilderCache.release(sb));
            objCreateFailure = Boolean.valueOf(z2);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.mi.me.m.pre3.pre24", "enablePrefetch", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
            objCreateFailure = Boolean.FALSE;
        }
        return ((Boolean) objCreateFailure).booleanValue();
    }

    public static void LIZ(BdpAppContext appContext, Object data) throws JSONException {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(data, "data");
        if (!((SwitchManager) appContext.getService(SwitchManager.class)).isVConsoleSwitchOn()) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("method", "log");
            jSONObject.put("msg", data);
            jSONArray.put(jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.pre3.pre24", "con39", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.i("PreTTRequestManager", e);
        }
        BdpLogger.d("PreTTRequestManager", jSONArray);
        ((JscCoreService) appContext.getService(JscCoreService.class)).sendVConsole(jSONArray);
    }

    public static void LJFF(BdpAppContext appContext, MiniAppMetaInfo newMetaInfo) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(newMetaInfo, "newMetaInfo");
        String appId = appContext.getAppInfo().getAppId();
        if (appId == null) {
            appId = "";
        }
        if (!LIZIZ(appId)) {
            return;
        }
        BdpLogger.i("PreTTRequestManager", "async update pkg , start prefetch");
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        chainCreate.map(new ALambdaS587S0200000_11(appContext, newMetaInfo, 198)).certain((PreTTRequestManager$startPrefetchOnAsyncUpdatePkg$2) new Function3<Flow, Unit, Throwable, Unit>() { // from class: com.minigame.merge.miniapp.prefetch.PreTTRequestManager$startPrefetchOnAsyncUpdatePkg$2
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(Flow flow, Unit unit, Throwable th) {
                Flow certain = flow;
                Throwable th2 = th;
                Intrinsics.checkNotNullParameter(certain, "$this$certain");
                if (th2 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("start prefetch error:");
                    sb.append(th2.getMessage());
                    BdpLogger.e("PreTTRequestManager", StringBuilderCache.release(sb));
                }
                return Unit.INSTANCE;
            }
        }).start();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x016e  */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v2, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r2v7 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0JTC LJI(com.bytedance.bdp.appbase.context.BdpAppContext r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 502
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.prefetch.PreTTRequestManager.LJI(com.bytedance.bdp.appbase.context.BdpAppContext, java.lang.String):X.0JTC");
    }

    public static void LIZLLL(BdpAppContext bdpAppContext, PkgReader pkgLoader, boolean z) {
        Intrinsics.checkNotNullParameter(bdpAppContext, "bdpAppContext");
        Intrinsics.checkNotNullParameter(pkgLoader, "pkgLoader");
        SchemaInfo schemeInfo = bdpAppContext.getAppInfo().getSchemeInfo();
        if (schemeInfo == null) {
            return;
        }
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnIO();
        Chain map = chainCreate.join(new ALambdaS948S0100000_11(pkgLoader, 475)).map(new ALambdaS50S0310000_11(pkgLoader, bdpAppContext, schemeInfo, z, 6));
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(171);
        map.catchJava(Throwable.class, new ICnCall() { // from class: X.0HpE
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        }).start();
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x012e  */
    /* JADX WARN: Type inference failed for: r7v0, types: [X.0JSy] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(final com.bytedance.bdp.appbase.context.BdpAppContext r10, final com.bytedance.bdp.bdpbase.schema.SchemaInfo r11, java.lang.String r12, boolean r13) {
        /*
            Method dump skipped, instructions count: 542
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.minigame.merge.miniapp.prefetch.PreTTRequestManager.LJ(com.bytedance.bdp.appbase.context.BdpAppContext, com.bytedance.bdp.bdpbase.schema.SchemaInfo, java.lang.String, boolean):void");
    }
}
