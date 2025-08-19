package com.bytedance.bdp.app.interactgame.biz.launch;

import X.C472600IYl;
import X.C483160IqN;
import android.content.Context;
import android.os.SystemClock;
import com.bytedance.bdp.app.interactgame.core.InteractGameContextCreator;
import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.app.miniapp.core.MiniAppInitParam;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppSources;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadListener;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS12S0400100_11;
import kotlin.jvm.internal.ALambdaS172S0400000_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes4.dex */
public final class InteractPreloadManager {
    public static final AtomicInteger LIZ = new AtomicInteger(-1);

    @JvmStatic
    public static final void LIZ() {
        try {
            C483160IqN.LIZ.LIZ(new MiniAppInitParam("InteractGame_preload_app", null, null));
            AppContextManager.preloadContext(InteractGameContextCreator.LIZ.getValue(), "", "", null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.int4.biz.lau.InteractPreloadManager", "preloadInSubProcess", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("InteractPreloadManager", "preloadInSubProcess error", th);
        }
    }

    @JvmStatic
    public static final void LIZIZ(Context context, BdpAppPreloadEntity appPreloadEntity, Map<String, String> map, BdpAppPreloadListener bdpAppPreloadListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appPreloadEntity, "appPreloadEntity");
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        Chain<Object> chainCreate = Chain.Companion.create();
        chainCreate.postOnOWN();
        Chain map2 = chainCreate.join(new ALambdaS172S0400000_11(objectRef, (Ref.ObjectRef<Long>) appPreloadEntity, (BdpAppPreloadEntity) map, (Map<String, String>) context, (Context) 0)).join(new ALambdaS948S0100000_11(bdpAppPreloadListener, 59)).map(new ALambdaS172S0400000_11(bdpAppPreloadListener, (BdpAppPreloadListener) appPreloadEntity, (BdpAppPreloadEntity) map, (Map<String, String>) objectRef, (Ref.ObjectRef<Long>) 1));
        final ALambdaS172S0400000_11 aLambdaS172S0400000_11 = new ALambdaS172S0400000_11(bdpAppPreloadListener, (BdpAppPreloadListener) appPreloadEntity, (BdpAppPreloadEntity) map, (Map<String, String>) objectRef, (Ref.ObjectRef<Long>) 2);
        map2.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hnr
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aLambdaS172S0400000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        }).start();
    }

    @JvmStatic
    public static final void LIZJ(Context context, BdpAppPreloadEntity bdpAppPreloadEntity, Map<String, String> map, BdpAppPreloadListener bdpAppPreloadListener) {
        Intrinsics.checkNotNullParameter(context, "context");
        SchemaInfo schemaInfo = null;
        if (!ProcessUtil.isMainProcess(context)) {
            if (bdpAppPreloadListener != null) {
                bdpAppPreloadListener.onPreloadFinish(-2, "must preload in main process", null);
                return;
            }
            return;
        }
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (bdpAppPreloadEntity != null) {
            schemaInfo = bdpAppPreloadEntity.getSchemaInfo();
        }
        C472600IYl.LIZLLL(schemaInfo, map);
        if (bdpAppPreloadListener != null) {
            bdpAppPreloadListener.onPreloadProgress(10);
        }
        if (bdpAppPreloadEntity != null && bdpAppPreloadEntity.getSchemaInfo() != null) {
            SchemaInfo schemaInfo2 = bdpAppPreloadEntity.getSchemaInfo();
            Intrinsics.checkNotNullExpressionValue(schemaInfo2, "appPreloadEntity.schemaInfo");
            MiniAppSources.LJFF(context, schemaInfo2, false, TriggerType.preload, null, false).start();
            if (bdpAppPreloadListener != null) {
                bdpAppPreloadListener.onPreloadProgress(50);
            }
        }
        BdpPool.execute(BdpTask.TaskType.IO, new ALambdaS12S0400100_11(context, (Context) bdpAppPreloadListener, (BdpAppPreloadListener) bdpAppPreloadEntity, (BdpAppPreloadEntity) map, (Map<String, String>) jElapsedRealtime, 0L));
    }
}
