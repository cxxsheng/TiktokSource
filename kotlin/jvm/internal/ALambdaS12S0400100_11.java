package kotlin.jvm.internal;

import X.C0IYZ;
import X.C472600IYl;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextWatcher;
import com.bytedance.bdp.app.interactgame.process.manager.InteractLaunchInfoPool;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadEntity;
import com.bytedance.bdp.bdpbase.core.preload.BdpAppPreloadListener;
import com.bytedance.bdp.bdpbase.schema.SchemaInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.minigame.common.engine.UnityJsEngine;
import com.bytedance.minigame.webglgame.WebGlGameLoadingState;
import com.bytedance.minigame.webglgame.model.UnityJsModel;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapphost.util.TimeMeter;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONException;

/* loaded from: classes4.dex */
public class ALambdaS12S0400100_11 extends Lambda implements Function0 {
    public final int $t;
    public long j4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS12S0400100_11 aLambdaS12S0400100_11) throws JSONException {
        Function2 function2 = (Function2) aLambdaS12S0400100_11.l1;
        TimeMeter cpJsEvalTime = (TimeMeter) aLambdaS12S0400100_11.l0;
        Intrinsics.checkNotNullExpressionValue(cpJsEvalTime, "cpJsEvalTime");
        TMGRuntime tMGRuntime = ((UnityJsEngine) aLambdaS12S0400100_11.l3).jsRuntime;
        Intrinsics.checkNotNull(tMGRuntime);
        function2.invoke(cpJsEvalTime, tMGRuntime);
        UnityJsEngine unityJsEngine = (UnityJsEngine) aLambdaS12S0400100_11.l3;
        Function1<? super TextWatcher, Unit> function1 = unityJsEngine.keyBoardTextChangeListener;
        if (function1 != null) {
            function1.invoke(unityJsEngine.getTextWatcher());
        }
        if (((UnityJsModel) aLambdaS12S0400100_11.l2).getWebglEnv()) {
            ((GameTimeline) ((UnityJsEngine) aLambdaS12S0400100_11.l3).appContext.getService(GameTimeline.class)).gameJsReady(SystemClock.elapsedRealtime() - aLambdaS12S0400100_11.j4);
        } else {
            ((GameTimeline) ((UnityJsEngine) aLambdaS12S0400100_11.l3).appContext.getService(GameTimeline.class)).recordJscDurationWhenGameJsReady(SystemClock.elapsedRealtime() - aLambdaS12S0400100_11.j4);
        }
        ((UnityJsEngine) aLambdaS12S0400100_11.l3).loadingView.updateGameLoadProgress(WebGlGameLoadingState.LOAD_GAME_JS_SUCCESS.getProgress());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS12S0400100_11 aLambdaS12S0400100_11) {
        SchemaInfo schemaInfo;
        SchemaInfo schemaInfo2 = null;
        try {
            Context context = (Context) aLambdaS12S0400100_11.l1;
            InteractLaunchInfoPool interactLaunchInfoPool = InteractLaunchInfoPool.LIZ;
            Intrinsics.checkNotNullParameter(context, "context");
            BdpTask.Builder builder = new BdpTask.Builder();
            builder.delayedMillis(0);
            builder.runnable(new C0IYZ(context));
            builder.start();
            BdpAppPreloadListener bdpAppPreloadListener = (BdpAppPreloadListener) aLambdaS12S0400100_11.l3;
            if (bdpAppPreloadListener != null) {
                bdpAppPreloadListener.onPreloadProgress(100);
            }
            BdpAppPreloadListener bdpAppPreloadListener2 = (BdpAppPreloadListener) aLambdaS12S0400100_11.l3;
            if (bdpAppPreloadListener2 != null) {
                bdpAppPreloadListener2.onPreloadFinish(0, "", null);
            }
            BdpAppPreloadEntity bdpAppPreloadEntity = (BdpAppPreloadEntity) aLambdaS12S0400100_11.l0;
            if (bdpAppPreloadEntity != null) {
                schemaInfo = bdpAppPreloadEntity.getSchemaInfo();
            } else {
                schemaInfo = null;
            }
            C472600IYl.LIZJ(schemaInfo, "success", "", SystemClock.elapsedRealtime() - aLambdaS12S0400100_11.j4, (Map) aLambdaS12S0400100_11.l2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.bd.ap.int4.biz.lau.InteractPreloadManager$startSubProcessPreload$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            BdpLogger.e("InteractPreloadManager", "interact ipc error:", th);
            BdpAppPreloadEntity bdpAppPreloadEntity2 = (BdpAppPreloadEntity) aLambdaS12S0400100_11.l0;
            if (bdpAppPreloadEntity2 != null) {
                schemaInfo2 = bdpAppPreloadEntity2.getSchemaInfo();
            }
            Map map = (Map) aLambdaS12S0400100_11.l2;
            String message = th.getMessage();
            if (message == null) {
                message = "unknown error";
            }
            C472600IYl.LIZJ(schemaInfo2, "fail", message, SystemClock.elapsedRealtime() - aLambdaS12S0400100_11.j4, map);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0000: IPUT (r9 I:int), (r2 I:kotlin.jvm.internal.ALambdaS12S0400100_11) (LINE:100859904) kotlin.jvm.internal.ALambdaS12S0400100_11.$t int, block:B:2:0x0000 */
    public ALambdaS12S0400100_11(Function2 function2, Function2<? super TimeMeter, ? super JsRuntime, Unit> function22, TimeMeter timeMeter, UnityJsEngine unityJsEngine, UnityJsModel unityJsModel, long j) {
        int i;
        super(0);
        this.$t = i;
        this.l1 = function2;
        this.l0 = function22;
        this.l3 = timeMeter;
        this.l2 = unityJsEngine;
        this.j4 = unityJsModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 9, insn: 0x0000: IPUT (r9 I:int), (r2 I:kotlin.jvm.internal.ALambdaS12S0400100_11) (LINE:100925440) kotlin.jvm.internal.ALambdaS12S0400100_11.$t int, block:B:2:0x0000 */
    public ALambdaS12S0400100_11(Context context, Context context2, BdpAppPreloadListener bdpAppPreloadListener, BdpAppPreloadEntity bdpAppPreloadEntity, Map<String, String> map, long j) {
        int i;
        super(0);
        this.$t = i;
        this.l1 = context;
        this.l3 = context2;
        this.l0 = bdpAppPreloadListener;
        this.l2 = bdpAppPreloadEntity;
        this.j4 = map;
    }
}
