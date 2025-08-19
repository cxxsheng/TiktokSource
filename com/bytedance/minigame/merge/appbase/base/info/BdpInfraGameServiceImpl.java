package com.bytedance.minigame.merge.appbase.base.info;

import X.ActivityC489520J1n;
import X.C481170InA;
import X.C830730Wbc;
import X.InterfaceC489530J1o;
import android.app.Activity;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.base.launchcache.meta.MetaInfo;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.merge.appbase.core.IBdpInfraGameService;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.minigame.merge.miniapp.MiniGameCloudSettings;
import com.minigame.merge.miniapp.cloudminigame.util.XPlayConfigInfo;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BdpInfraGameServiceImpl implements IBdpInfraGameService {
    @Override // com.bytedance.minigame.merge.appbase.core.IBdpInfraGameService
    public int getEngineCode() {
        Activity next;
        Activity activity;
        InterfaceC489530J1o interfaceC489530J1o;
        synchronized (C830730Wbc.LIZ) {
            Iterator<Activity> it = C830730Wbc.LIZIZ.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (next instanceof ActivityC489520J1n) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            activity = next;
        }
        if (activity == null || !(activity instanceof ActivityC489520J1n) || (interfaceC489530J1o = ((ActivityC489520J1n) activity).c) == null) {
            return 0;
        }
        return interfaceC489530J1o.getEngineCode();
    }

    @Override // com.bytedance.minigame.merge.appbase.core.IBdpInfraGameService
    public int getTechType(SchemaInfo schemaInfo) {
        Object objCreateFailure;
        int i;
        Intrinsics.checkNotNullParameter(schemaInfo, "schemaInfo");
        BdpAppContext appContextByAppId = AppContextManager.getAppContextByAppId(schemaInfo.getAppId());
        if (appContextByAppId != null) {
            try {
                MetaInfo metaInfo = appContextByAppId.getAppInfo().getMetaInfo();
                if (metaInfo != null && metaInfo.mixType > 0) {
                    i = 2;
                } else {
                    i = Integer.parseInt(appContextByAppId.getAppInfo().getTechType());
                }
                objCreateFailure = Integer.valueOf(i);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.mi.me.app.ba.inf7.BdpInfraGameServiceImpl", "getTechType", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                objCreateFailure = Integer.valueOf(schemaInfo.getTechType());
            }
            return ((Number) objCreateFailure).intValue();
        }
        return schemaInfo.getTechType();
    }

    @Override // com.bytedance.minigame.merge.appbase.core.IBdpInfraGameService
    public int getMiniGameType(boolean z, String appId, MetaInfo metaInfo) {
        Object objCreateFailure;
        JSONObject originData;
        String strOptString;
        Object objCreateFailure2;
        JSONObject originData2;
        String strOptString2;
        Intrinsics.checkNotNullParameter(appId, "appId");
        int i = 0;
        Object obj = 0;
        String str = "";
        if (z) {
            try {
                if (metaInfo != null && (originData2 = metaInfo.getOriginData()) != null && (strOptString2 = originData2.optString("version_state_json")) != null) {
                    str = strOptString2;
                }
                XPlayConfigInfo xPlayConfigInfo = (XPlayConfigInfo) new Gson().fromJson(new JSONObject(str).optString("xplay_config_info"), XPlayConfigInfo.class);
                if (xPlayConfigInfo.getEnableUseCloud()) {
                    if (xPlayConfigInfo.getOnlyCloud()) {
                        i = 3;
                    } else {
                        i = 2;
                    }
                }
                objCreateFailure2 = Integer.valueOf(i);
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.mi.me.app.ba.inf7.BdpInfraGameServiceImpl", "getMiniGameType", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                obj = objCreateFailure2;
            }
            return ((Number) obj).intValue();
        }
        try {
            if (metaInfo != null && (originData = metaInfo.getOriginData()) != null && (strOptString = originData.optString("cloud_game_settings")) != null) {
                str = strOptString;
            }
            if (((XPlayConfigInfo) new Gson().fromJson(new JSONObject(str).optString("xplay_config_info"), XPlayConfigInfo.class)).getEnableUseCloud()) {
                Lazy<JSONObject> lazy = MiniGameCloudSettings.LIZ;
                if (C481170InA.LIZIZ(appId)) {
                    i = 1;
                }
            }
            objCreateFailure = Integer.valueOf(i);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.mi.me.app.ba.inf7.BdpInfraGameServiceImpl", "getMiniGameType", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        return ((Number) obj).intValue();
    }
}
