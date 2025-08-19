package com.bytedance.minigame.merge.cpapi.impl.handler.scene;

import X.ActivityC489520J1n;
import X.C472780IZd;
import X.C473820IbJ;
import X.InterfaceC473960IbX;
import X.InterfaceC489530J1o;
import android.app.Activity;
import android.graphics.Bitmap;
import android.os.SystemClock;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntime;
import com.bytedance.bdp.appbase.cpapi.contextservice.base.IApiRuntimeBase;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInfoEntity;
import com.bytedance.bdp.appbase.cpapi.contextservice.entity.ApiInvokeInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.minigame.merge.miniapp.service.AbsImageXRequester;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.minigame.merge.miniapp.util.BlankScreenUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class ReportSceneEventApiHandler extends AbsAsyncApiHandler {
    public static final Companion Companion = new Companion();
    public final boolean hostEnable;

    public static final class Companion {
    }

    private final boolean enableDetect() {
        if (!BlankScreenUtil.LIZLLL()) {
            return false;
        }
        if (BlankScreenUtil.LIZJ().LJI != 1 && !this.hostEnable) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.bdp.appbase.cpapi.contextservice.base.AbsAsyncApiHandler
    public void handleApi(ApiInvokeInfo apiInvokeInfo) {
        String str;
        long jLongValue;
        IApiRuntime iApiRuntime;
        BdpAppContext appContext;
        GameTimeline gameTimeline;
        IApiRuntime iApiRuntime2;
        BdpAppContext appContext2;
        Long l;
        String str2;
        Intrinsics.checkNotNullParameter(apiInvokeInfo, "apiInvokeInfo");
        Object param = apiInvokeInfo.getParam("eventName", String.class);
        if (param instanceof String) {
            str = (String) param;
        } else {
            str = null;
        }
        String str3 = "";
        if (str == null) {
            str = "";
        }
        Object param2 = apiInvokeInfo.getParam("sceneName", String.class);
        if ((param2 instanceof String) && (str2 = (String) param2) != null) {
            str3 = str2;
        }
        Object param3 = apiInvokeInfo.getParam("timeStamp", Long.TYPE);
        if ((param3 instanceof Long) && (l = (Long) param3) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        BdpLogger.i("ReportSceneEventApiHandler", "==============================================");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("params = ");
        sb.append(apiInvokeInfo.getJsonParams());
        BdpLogger.i("ReportSceneEventApiHandler", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(str, "EVENT_AFTER_SCENE_DRAW")) {
            IApiRuntimeBase currentApiRuntime = getCurrentApiRuntime();
            if ((currentApiRuntime instanceof IApiRuntime) && (iApiRuntime2 = (IApiRuntime) currentApiRuntime) != null && (appContext2 = iApiRuntime2.getAppContext()) != null) {
                detectBlank(appContext2, str3);
            }
        }
        IApiRuntimeBase currentApiRuntime2 = getCurrentApiRuntime();
        if ((currentApiRuntime2 instanceof IApiRuntime) && (iApiRuntime = (IApiRuntime) currentApiRuntime2) != null && (appContext = iApiRuntime.getAppContext()) != null && (gameTimeline = (GameTimeline) appContext.getService(GameTimeline.class)) != null) {
            gameTimeline.onFeSceneEventData(str3, str, jLongValue);
        }
        callbackOk();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReportSceneEventApiHandler(IApiRuntime currentApiRuntime, ApiInfoEntity apiInfoEntity) {
        super(currentApiRuntime, apiInfoEntity);
        Intrinsics.checkNotNullParameter(currentApiRuntime, "currentApiRuntime");
        Intrinsics.checkNotNullParameter(apiInfoEntity, "apiInfoEntity");
        JSONObject jSONObjectLIZ = C472780IZd.LIZ(GameSettings.MGL_HOST_AB_CONFIG.toString());
        this.hostEnable = jSONObjectLIZ != null ? jSONObjectLIZ.optBoolean("mg_scene_change_blank_enable", false) : false;
    }

    private final void detectBlank(final BdpAppContext bdpAppContext, final String str) {
        final InterfaceC473960IbX interfaceC473960IbX;
        ActivityC489520J1n activityC489520J1n;
        if (!enableDetect()) {
            return;
        }
        Activity currentActivity = bdpAppContext.getCurrentActivity();
        InterfaceC489530J1o interfaceC489530J1o = null;
        if ((currentActivity instanceof ActivityC489520J1n) && (activityC489520J1n = (ActivityC489520J1n) currentActivity) != null) {
            interfaceC489530J1o = activityC489520J1n.c;
        }
        if ((interfaceC489530J1o instanceof InterfaceC473960IbX) && (interfaceC473960IbX = (InterfaceC473960IbX) interfaceC489530J1o) != null) {
            final long jElapsedRealtime = SystemClock.elapsedRealtime();
            BdpPool.execute(BdpTask.TaskType.IO, new Runnable() { // from class: com.bytedance.minigame.merge.cpapi.impl.handler.scene.ReportSceneEventApiHandler.detectBlank.1
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Bitmap snapshot = interfaceC473960IbX.getSnapshot(true);
                    long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                    C473820IbJ c473820IbJ = new C473820IbJ(0);
                    String str2 = str;
                    Intrinsics.checkNotNullParameter(str2, "<set-?>");
                    c473820IbJ.LJIIJJI = str2;
                    c473820IbJ.LJIIIIZZ = jCurrentTimeMillis2;
                    BdpAppContext appContext = bdpAppContext;
                    long j = jElapsedRealtime;
                    AbsImageXRequester absImageXRequester = BlankScreenUtil.LIZ;
                    Intrinsics.checkNotNullParameter(appContext, "appContext");
                    BlankScreenUtil.LIZIZ(appContext, snapshot, j, c473820IbJ).start();
                }
            });
        }
    }
}
