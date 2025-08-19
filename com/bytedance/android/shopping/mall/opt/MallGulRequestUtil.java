package com.bytedance.android.shopping.mall.opt;

import X.C020M;
import X.C0NBA;
import X.C587180Mtl;
import X.C591350N1e;
import X.InterfaceC585920Mrj;
import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.log.mall.ECMallLogUtil;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.shopping.mall.opt.MallGulRequestUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class MallGulRequestUtil implements PTYMessageHandler {
    public static volatile boolean isAddPyListener;
    public static final MallGulRequestUtil INSTANCE = new MallGulRequestUtil();
    public static final Map<String, InterfaceC585920Mrj> listener = new LinkedHashMap();

    private final void addPyListener() {
        ECHybrid.INSTANCE.getClass();
        ECHybrid.LIZIZ().submit(new Runnable() { // from class: X.0Mts
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String appId = HybridAppInfoService.INSTANCE.getAppId();
                if (appId == null) {
                    return;
                }
                Lazy lazy = ECMallLogUtil.LIZ;
                ECMallLogUtil.LIZLLL(C0NBA.LIZIZ, "start register pitaya");
                PitayaCoreFactory.getCore(appId).registerMessageHandler("ecom_gyl_refresh", MallGulRequestUtil.INSTANCE);
            }
        });
    }

    public final void unRegisterListener(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        listener.remove(pageName);
    }

    public final void exposureEvent(C020M data) {
        Intrinsics.checkNotNullParameter(data, "data");
        Lazy lazy = ECMallLogUtil.LIZ;
        ECMallLogUtil.LIZLLL(C0NBA.LIZIZ, "exposure event notice to pitaya ");
        try {
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("homepage_ecom_resume", FastJSONObject.anyToJSONObject(C591350N1e.LIZJ(), data), "com.bytedance.android.shopping.mall.opt.MallGulRequestUtil", "com.bytedance.android.shopping.mall.opt.MallGulRequestUtil", "exposureEvent", "(Lcom/bytedance/android/shopping/mall/opt/GulExposureForPitaya;)V", "0");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.op.mal13", "exp6e", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    @Override // com.bytedance.pitaya.api.PTYMessageHandler
    public JSONObject onMessage(JSONObject message) {
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        Intrinsics.checkNotNullParameter(message, "message");
        Lazy lazy = ECMallLogUtil.LIZ;
        C0NBA c0nba = C0NBA.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on message from pitaya is ");
        sb.append(message);
        ECMallLogUtil.LIZLLL(c0nba, StringBuilderCache.release(sb));
        int iOptInt = message.optInt("code");
        String strOptString2 = message.optString("type");
        if (iOptInt != 0) {
            return null;
        }
        if (Intrinsics.areEqual(strOptString2, "refresh")) {
            JSONObject jSONObjectOptJSONObject2 = message.optJSONObject("data");
            if (jSONObjectOptJSONObject2 != null) {
                Integer numValueOf = Integer.valueOf(jSONObjectOptJSONObject2.optInt("hit_rule"));
                String strOptString3 = jSONObjectOptJSONObject2.optString("page_name");
                if (numValueOf != null && strOptString3 != null) {
                    C587180Mtl c587180Mtl = new C587180Mtl(numValueOf.intValue(), false, 2);
                    InterfaceC585920Mrj interfaceC585920Mrj = listener.get(strOptString3);
                    if (interfaceC585920Mrj != null) {
                        interfaceC585920Mrj.LIZ(c587180Mtl);
                    }
                    INSTANCE.onPyCallback(strOptString3, c587180Mtl);
                }
            }
        } else if (Intrinsics.areEqual(strOptString2, "gyl_refresh") && (jSONObjectOptJSONObject = message.optJSONObject("data")) != null && (strOptString = jSONObjectOptJSONObject.optString("page_name")) != null && strOptString.length() > 0) {
            C587180Mtl c587180Mtl2 = new C587180Mtl(0, true, 1);
            InterfaceC585920Mrj interfaceC585920Mrj2 = listener.get(strOptString);
            if (interfaceC585920Mrj2 != null) {
                interfaceC585920Mrj2.LIZ(c587180Mtl2);
                return null;
            }
        }
        return null;
    }

    public final void registerListener(String pageName, InterfaceC585920Mrj listener2) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(listener2, "listener");
        listener.put(pageName, listener2);
        if (!isAddPyListener) {
            addPyListener();
            isAddPyListener = true;
        }
    }

    private final void onPyCallback(String str, C587180Mtl c587180Mtl) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("page_name", str);
            jSONObject.putOpt("hit_rule", Integer.valueOf(c587180Mtl.LIZ));
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("homepage_ecom_refresh", jSONObject, "com.bytedance.android.shopping.mall.opt.MallGulRequestUtil", "com.bytedance.android.shopping.mall.opt.MallGulRequestUtil", "onPyCallback", "(Ljava/lang/String;Lcom/bytedance/android/shopping/mall/opt/GulReqByPitayaData;)V", "0");
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ma.op.mal13", "opycal1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
