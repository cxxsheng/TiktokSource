package com.ss.android.ugc.aweme.rig;

import X.C1261570ipE;
import X.C1261580ipF;
import X.C1263440isF;
import X.C1267680iz5;
import X.C1267690iz6;
import X.C1274240j9f;
import X.C1282220jMX;
import X.C468000IGt;
import X.C997103oM;
import X.InterfaceC1263430isE;
import android.app.Activity;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import java.io.File;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS858S0100000_27;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes21.dex */
public final class RigServiceImpl implements IRigService {
    public static volatile RigServiceImpl LIZLLL;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, new Function0<Long>() { // from class: com.ss.android.ugc.aweme.rig.RigServiceImpl$buildTime$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Long invoke() throws JSONException {
            String strLIZ = C468000IGt.LIZIZ(ApplicationHolder.getApplication()).LIZ("build_timestamp", "0");
            Intrinsics.checkNotNullExpressionValue(strLIZ, "getString(...)");
            return Long.valueOf(Long.parseLong(strLIZ));
        }
    });
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS858S0100000_27(this, 215));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new Function0<Map<String, Object>>() { // from class: com.ss.android.ugc.aweme.rig.RigServiceImpl$comParams$2
        {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Map<String, Object> invoke() {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            RigServiceImpl rigServiceImpl = this.this$0;
            linkedHashMap.put("launch_timestamp", Long.valueOf(C997103oM.LIZ.LJIIIIZZ));
            linkedHashMap.put("build_timestamp", Long.valueOf(((Number) rigServiceImpl.LIZ.getValue()).longValue()));
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            linkedHashMap.put(Constants.EXTRA_KEY_APP_VERSION, appContextManager.getVersionName());
            linkedHashMap.put("version_code", Long.valueOf(appContextManager.getVersionCode()));
            linkedHashMap.put("update_version_code", Long.valueOf(appContextManager.getUpdateVersionCode()));
            return linkedHashMap;
        }
    });

    public static RigServiceImpl LJ() {
        if (LIZLLL == null) {
            synchronized (RigServiceImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new RigServiceImpl();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.rig.IRigService
    public final void LIZ() {
        LIZJ();
    }

    public static IRigService LIZLLL() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IRigService.class, false);
        if (serviceFromMap != null) {
            return (IRigService) serviceFromMap;
        }
        return LJ();
    }

    public final void LIZJ() {
        C1274240j9f c1274240j9f = C1274240j9f.LIZ;
        c1274240j9f.getClass();
        if (!C1274240j9f.LIZIZ) {
            InterfaceC1263430isE interfaceC1263430isE = new InterfaceC1263430isE() { // from class: X.0imO
                @Override // X.InterfaceC1263430isE
                public final List<Header> LIZ() {
                    return (ArrayList) this.LIZ.LIZIZ.getValue();
                }

                @Override // X.InterfaceC1263430isE
                public final boolean LIZIZ() {
                    return NetworkUtils.isWifi(ApplicationHolder.getApplication());
                }

                @Override // X.InterfaceC1263430isE
                public final Object LIZJ(Class<? extends Object> clz) {
                    Intrinsics.checkNotNullParameter(clz, "clz");
                    Object objCreate = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://scalpel-perf.zijieapi.com").build().create(clz);
                    Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
                    return objCreate;
                }
            };
            c1274240j9f.getClass();
            if (!C1274240j9f.LIZIZ) {
                C1274240j9f.LIZJ = interfaceC1263430isE;
                C1274240j9f.LIZIZ = true;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.rig.IRigService
    public final void reportEvent(String eventName, JSONObject params) throws JSONException {
        String name;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        for (Map.Entry entry : ((Map) this.LIZJ.getValue()).entrySet()) {
            params.put((String) entry.getKey(), entry.getValue());
        }
        params.put("report_timestamp", System.currentTimeMillis());
        try {
            Activity topActivity = ActivityStack.getTopActivity();
            if (topActivity != null) {
                name = topActivity.getClass().getName();
            } else {
                name = null;
            }
            C1261580ipF c1261580ipFLIZ = C1261570ipE.LIZ(C1282220jMX.LJIIL);
            if (c1261580ipFLIZ != null && (c1261580ipFLIZ.LIZIZ() instanceof C1267680iz5)) {
                Object objLIZIZ = c1261580ipFLIZ.LIZIZ();
                Intrinsics.checkNotNull(objLIZIZ, "null cannot be cast to non-null type com.bytedance.jarvis.experiencemap.monitor.bean.ActivityItem");
                name = ((C1267680iz5) objLIZIZ).LIZIZ;
            }
            String str = "";
            if (name == null) {
                name = "";
            }
            params.put("page_activity", name);
            C1261580ipF c1261580ipFLIZ2 = C1261570ipE.LIZ(C1282220jMX.LJIILJJIL);
            if (c1261580ipFLIZ2 != null && (c1261580ipFLIZ2.LIZIZ() instanceof C1267690iz6)) {
                Object objLIZIZ2 = c1261580ipFLIZ2.LIZIZ();
                Intrinsics.checkNotNull(objLIZIZ2, "null cannot be cast to non-null type com.bytedance.jarvis.experiencemap.monitor.bean.FragmentItem");
                str = ((C1267690iz6) objLIZIZ2).LIZIZ;
                Intrinsics.checkNotNullExpressionValue(str, "getName(...)");
            }
            Result.m1866constructorimpl(params.put("page_fragment", str));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rig1.RigServiceImpl", "re", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        TrackerAttributionWrapper.appLogNewUtilsOnEventV3(eventName, params, "com.ss.android.ugc.aweme.rig.RigServiceImpl", "com.ss.android.ugc.aweme.rig.RigServiceImpl", "reportEvent", "(Ljava/lang/String;Lorg/json/JSONObject;)V", "0");
    }

    @Override // com.ss.android.ugc.aweme.rig.IRigService
    public final Observable LIZIZ(File file, String jsonExt, int i) {
        Intrinsics.checkNotNullParameter(file, "file");
        Intrinsics.checkNotNullParameter(jsonExt, "jsonExt");
        LIZJ();
        C1274240j9f.LIZ.getClass();
        Observable observableCreate = Observable.create(new C1263440isF(file, jsonExt, i));
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create { _observer ->\n            uploadFileInternal(file, type, extraJson, _observer)\n        }");
        return observableCreate;
    }
}
