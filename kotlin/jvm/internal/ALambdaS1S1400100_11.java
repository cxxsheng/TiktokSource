package kotlin.jvm.internal;

import X.C0IZB;
import X.C474830Icw;
import X.C485620IuL;
import X.C496620JSv;
import X.C496630JSw;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.smartclient.FeatureCenterService;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.IpcException;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import com.bytedance.bdp.bdpbase.util.StringUtils;
import com.bytedance.bdp.serviceapi.hostimpl.setting.BdpHostSettingService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.report.gametimeline.RouteIdData;
import com.tt.miniapp.pageextract.GetPageTextAndImageApiHandler;
import com.tt.miniapp.util.GsonUtil;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS1S1400100_11 extends Lambda implements Function0 {
    public final int $t;
    public long j5;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S1400100_11 aLambdaS1S1400100_11) throws JSONException {
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        Object objOpt;
        Object objOpt2;
        Object objOpt3;
        List<String> exposeVidList;
        List<String> listEmptyList;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("name", "na_route_start");
        jSONObject.put("timestamp", aLambdaS1S1400100_11.j5);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("common", jSONObject2);
        jSONObject2.put("na_mp_id", ((SchemaInfo) aLambdaS1S1400100_11.l3).getAppId());
        jSONObject2.put("na_route_type", ((C0IZB) aLambdaS1S1400100_11.l2).LIZ);
        JSONObject query = ((SchemaInfo) aLambdaS1S1400100_11.l3).getQuery();
        if (query == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(query)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        jSONObject2.put("na_schema_query", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        jSONObject2.put("na_scene", ((SchemaInfo) aLambdaS1S1400100_11.l3).getScene());
        jSONObject2.put("na_launch_from", ((SchemaInfo) aLambdaS1S1400100_11.l3).getLaunchFrom());
        jSONObject2.put("na_location", ((SchemaInfo) aLambdaS1S1400100_11.l3).getLocation());
        JSONObject bdpLog = ((SchemaInfo) aLambdaS1S1400100_11.l3).getBdpLog();
        if (bdpLog != null) {
            objOpt = bdpLog.opt("entrance_form");
        } else {
            objOpt = null;
        }
        jSONObject2.put("na_entrance_from", objOpt);
        JSONObject bdpLog2 = ((SchemaInfo) aLambdaS1S1400100_11.l3).getBdpLog();
        if (bdpLog2 != null) {
            objOpt2 = bdpLog2.opt("enter_from_merge");
        } else {
            objOpt2 = null;
        }
        jSONObject2.put("na_enter_from_merge", objOpt2);
        JSONObject bdpLog3 = ((SchemaInfo) aLambdaS1S1400100_11.l3).getBdpLog();
        if (bdpLog3 != null) {
            objOpt3 = bdpLog3.opt("enter_position");
        } else {
            objOpt3 = null;
        }
        jSONObject2.put("na_enter_position", objOpt3);
        jSONObject2.put("na_mp_type", ((SchemaInfo) aLambdaS1S1400100_11.l3).getMpType());
        jSONObject2.put("na_mp_version_type", ((SchemaInfo) aLambdaS1S1400100_11.l3).getVersionType().name());
        jSONObject2.put("na_bdp_log", String.valueOf(((SchemaInfo) aLambdaS1S1400100_11.l3).getBdpLog()));
        if (ProcessUtil.isMainProcess(((GameTimeline) aLambdaS1S1400100_11.l4).getAppContext().getApplicationContext())) {
            exposeVidList = ((BdpHostSettingService) BdpManager.getInst().getService(BdpHostSettingService.class)).getExposeVids();
        } else {
            try {
                exposeVidList = C485620IuL.LIZLLL().getExposeVidList();
                if (exposeVidList != null) {
                    listEmptyList = exposeVidList;
                } else {
                    try {
                        listEmptyList = Collections.emptyList();
                    } catch (IpcException e) {
                        e = e;
                        CatcherTrace.reportThrowable(e, "c.mi.me.min1.pro3.hos6", "gexp3vid2libipc", "com/bytedance/bdp/bdpbase/ipc/IpcException", ProfileManager.VERSION);
                        BdpLogger.e("HostProcessBridge", "getExposeVidListByIpc ipc fail", e);
                        jSONObject2.put("vid", StringUtils.append(exposeVidList, Constants.ACCEPT_TIME_SEPARATOR_SP));
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject.put("params", jSONObject3);
                        jSONObject3.put("is_restart", String.valueOf(StringsKt__StringsJVMKt.equals$default(((SchemaInfo) aLambdaS1S1400100_11.l3).getCustomField("bdp_launch_type"), "restart", false, 2, null)));
                        jSONObject3.put("start_from", aLambdaS1S1400100_11.s0);
                        ((RouteIdData) aLambdaS1S1400100_11.l1).LJ.put(jSONObject);
                        return Unit.INSTANCE;
                    }
                }
                C485620IuL.LIZIZ = listEmptyList;
            } catch (IpcException e2) {
                e = e2;
                exposeVidList = null;
            }
        }
        jSONObject2.put("vid", StringUtils.append(exposeVidList, Constants.ACCEPT_TIME_SEPARATOR_SP));
        JSONObject jSONObject32 = new JSONObject();
        jSONObject.put("params", jSONObject32);
        jSONObject32.put("is_restart", String.valueOf(StringsKt__StringsJVMKt.equals$default(((SchemaInfo) aLambdaS1S1400100_11.l3).getCustomField("bdp_launch_type"), "restart", false, 2, null)));
        jSONObject32.put("start_from", aLambdaS1S1400100_11.s0);
        ((RouteIdData) aLambdaS1S1400100_11.l1).LJ.put(jSONObject);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S1400100_11 aLambdaS1S1400100_11) {
        int iOptInt;
        int iOptInt2;
        Object objCreateFailure;
        String strSubstring;
        boolean z;
        String str;
        C474830Icw pageContent = ((FeatureCenterService) aLambdaS1S1400100_11.l2).getPageContent(aLambdaS1S1400100_11.s0);
        long jUptimeMillis = SystemClock.uptimeMillis() - aLambdaS1S1400100_11.j5;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("get page content duration: ");
        sb.append(jUptimeMillis);
        BdpLogger.i("GetPageTextAndImageApiHandler", StringBuilderCache.release(sb));
        if (pageContent != null) {
            JSONObject jSONObject = (JSONObject) aLambdaS1S1400100_11.l1;
            C496620JSv c496620JSv = (C496620JSv) aLambdaS1S1400100_11.l3;
            if (jSONObject == null) {
                iOptInt = 0;
                iOptInt2 = 0;
            } else {
                try {
                    iOptInt = jSONObject.optInt("text_length_limit", 0);
                    iOptInt2 = jSONObject.optInt("image_length_limit", 0);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.tt.m.pageextract.GetPageTextAndImageApiHandler$handleApi$1$1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
            }
            JSONObject jSONObject2 = new JSONObject();
            if (pageContent.LIZ.length() > iOptInt) {
                strSubstring = pageContent.LIZ.substring(0, iOptInt);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                z = true;
            } else {
                strSubstring = pageContent.LIZ;
                z = false;
            }
            jSONObject2.put("text", strSubstring);
            ArrayList arrayList = new ArrayList();
            Iterator<String> it = pageContent.LIZIZ.iterator();
            int length = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                String next = it.next();
                length += next.length();
                if (length <= iOptInt2) {
                    arrayList.add(next);
                } else {
                    z = true;
                    break;
                }
            }
            jSONObject2.put("url", GsonUtil.INSTANCE.toJson(arrayList));
            jSONObject2.put("isCropped", z);
            String str2 = c496620JSv.LIZJ;
            if (str2 != null && str2.length() != 0 && (str = c496620JSv.LIZLLL) != null && str.length() != 0) {
                String str3 = c496620JSv.LIZLLL;
                objCreateFailure = SafetyUtil.AESEncrypt(str3, str3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            } else {
                objCreateFailure = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
            }
            Result.m1866constructorimpl(objCreateFailure);
            GetPageTextAndImageApiHandler getPageTextAndImageApiHandler = (GetPageTextAndImageApiHandler) aLambdaS1S1400100_11.l4;
            if (Result.m1873isSuccessimpl(objCreateFailure)) {
                C496630JSw c496630JSw = new C496630JSw();
                c496630JSw.LIZ.put("data", objCreateFailure);
                getPageTextAndImageApiHandler.callbackOk(c496630JSw.LIZ);
            }
            GetPageTextAndImageApiHandler getPageTextAndImageApiHandler2 = (GetPageTextAndImageApiHandler) aLambdaS1S1400100_11.l4;
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("build result json error, msg: ");
                sb2.append(thM1869exceptionOrNullimpl.getMessage());
                BdpLogger.e("GetPageTextAndImageApiHandler", StringBuilderCache.release(sb2));
                getPageTextAndImageApiHandler2.callbackExtractFail();
            }
        } else {
            BdpLogger.e("GetPageTextAndImageApiHandler", "content is null");
            ((GetPageTextAndImageApiHandler) aLambdaS1S1400100_11.l4).callbackExtractFail();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1400100_11(FeatureCenterService featureCenterService, String str, long j, GetPageTextAndImageApiHandler getPageTextAndImageApiHandler, JSONObject jSONObject, C496620JSv c496620JSv, int i) {
        super(0);
        this.$t = i;
        this.l2 = featureCenterService;
        this.s0 = str;
        this.j5 = j;
        this.l4 = getPageTextAndImageApiHandler;
        this.l1 = jSONObject;
        this.l3 = c496620JSv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS1S1400100_11(long j, SchemaInfo schemaInfo, C0IZB c0izb, GameTimeline gameTimeline, String str, RouteIdData routeIdData, int i) {
        super(0);
        this.$t = i;
        this.j5 = j;
        this.l3 = schemaInfo;
        this.l2 = c0izb;
        this.l4 = gameTimeline;
        this.s0 = str;
        this.l1 = routeIdData;
    }
}
