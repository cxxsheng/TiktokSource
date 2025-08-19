package com.bytedance.bdp.app.interactgame.util;

import android.os.SystemClock;
import com.bytedance.bdp.app.interactgame.biz.launch.InteractLaunchSchedulerService;
import com.bytedance.bdp.app.interactgame.biz.render.InteractGameView;
import com.bytedance.bdp.appbase.base.event.BdpAppEvent;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.chain.ICnCall;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.event.EcoCoreEvent;
import com.bytedance.bdp.bdpbase.util.NetUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.settings.data.SettingsDAO;
import com.tt.miniapp.settings.keys.Settings;
import com.tt.miniapp.util.BlankViewUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS424S0000000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS75S0200100_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class InteractBlankDetector {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(31));
    public static Boolean LIZIZ;

    public static void LIZIZ(final BdpAppContext appContext, InteractGameView gameView, final long j) {
        boolean zBooleanValue;
        final String str = "close";
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(gameView, "gameView");
        Boolean bool = LIZIZ;
        if (bool != null) {
            Intrinsics.checkNotNull(bool);
            zBooleanValue = bool.booleanValue();
        } else {
            if (SettingsDAO.getInt(appContext.getApplicationContext(), 1, Settings.BDP_INTERACT_CONFIG, Settings.BdpInteractConfig.ENABLE_BLANK_SCREEN_DETECT) == 1) {
                zBooleanValue = true;
            } else {
                zBooleanValue = false;
            }
            LIZIZ = Boolean.valueOf(zBooleanValue);
        }
        if (!zBooleanValue) {
            BdpLogger.i("InteractBlankDetector", "InteractGame blank detect closed");
            return;
        }
        final long jElapsedRealtime = SystemClock.elapsedRealtime();
        final BlankViewUtil.DetectResult detectResult = new BlankViewUtil.DetectResult(false, false, false, false, "", null, null, null, null, null, "", -1L, -1L, -1L, -1L, -1L, false, -1, null);
        long jElapsedRealtime2 = SystemClock.elapsedRealtime();
        Chain<N> chainJoin = Chain.Companion.create().join(new ALambdaS587S0200000_11(appContext, gameView, 19));
        chainJoin.runOnAsync();
        Chain chainCertain = chainJoin.join(new ALambdaS75S0200100_11(detectResult, jElapsedRealtime2, appContext, 0)).certain(new Function3() { // from class: com.bytedance.bdp.app.interactgame.util.InteractBlankDetector$detectBlankView$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(3);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) throws JSONException {
                String message;
                final JSONObject jSONObjectLIZ;
                Flow certain = (Flow) obj;
                BlankViewUtil.DetectResult detectResult2 = (BlankViewUtil.DetectResult) obj2;
                Throwable th = (Throwable) obj3;
                Intrinsics.checkNotNullParameter(certain, "$this$certain");
                BdpLogger.i("InteractBlankDetector", "sonic detectBlankView finish", detectResult2, th);
                long jElapsedRealtime3 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                if (detectResult2 != null) {
                    Lazy lazy = InteractBlankDetector.LIZ;
                    BdpAppContext bdpAppContext = appContext;
                    long j2 = j;
                    detectResult2.setTotalDuration(jElapsedRealtime3);
                    jSONObjectLIZ = InteractBlankDetector.LIZ(bdpAppContext, j2, detectResult2, str);
                } else if (th instanceof BlankViewUtil.StopEvent) {
                    Lazy lazy2 = InteractBlankDetector.LIZ;
                    BdpAppContext bdpAppContext2 = appContext;
                    long j3 = j;
                    BlankViewUtil.DetectResult detectResult3 = ((BlankViewUtil.StopEvent) th).getDetectResult();
                    detectResult3.setTotalDuration(jElapsedRealtime3);
                    jSONObjectLIZ = InteractBlankDetector.LIZ(bdpAppContext2, j3, detectResult3, str);
                } else {
                    Lazy lazy3 = InteractBlankDetector.LIZ;
                    BdpAppContext bdpAppContext3 = appContext;
                    long j4 = j;
                    BlankViewUtil.DetectResult detectResult4 = detectResult;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(detectResult4.getErrMsg());
                    if (th == null || (message = th.getMessage()) == null) {
                        message = "";
                    }
                    sb.append(message);
                    detectResult4.setErrMsg(StringBuilderCache.release(sb));
                    detectResult4.setTotalDuration(jElapsedRealtime3);
                    jSONObjectLIZ = InteractBlankDetector.LIZ(bdpAppContext3, j4, detectResult4, str);
                }
                BdpAppContext bdpAppContext4 = appContext;
                final String mLastErrorMsg = ((InteractLaunchSchedulerService) bdpAppContext4.getService(InteractLaunchSchedulerService.class)).getMLastErrorMsg();
                EcoCoreEvent.Builder builder = EcoCoreEvent.Companion.builder("mp_blank_screen_detect", bdpAppContext4, null, null);
                builder.lazyParamsBuilder(new BdpAppEvent.LazyParamsBuilder() { // from class: X.0IbH
                    @Override // com.bytedance.bdp.appbase.base.event.BdpAppEvent.LazyParamsBuilder
                    public final void lazyParams() {
                        kv("blank_js_error", mLastErrorMsg);
                        addKVJsonObject(jSONObjectLIZ);
                    }
                });
                builder.flush();
                return null;
            }
        });
        final AFLambdaS424S0000000_11 aFLambdaS424S0000000_11 = AFLambdaS424S0000000_11.get$arr$(17);
        chainCertain.catchJava(Throwable.class, new ICnCall() { // from class: X.0Hny
            @Override // com.bytedance.bdp.appbase.chain.ICnCall
            public final Object call(Object param, Flow flow) {
                Function2 function2 = aFLambdaS424S0000000_11;
                Intrinsics.checkNotNullExpressionValue(flow, "flow");
                Intrinsics.checkNotNullExpressionValue(param, "param");
                return function2.invoke(flow, param);
            }
        }).start();
    }

    public static JSONObject LIZ(BdpAppContext bdpAppContext, long j, BlankViewUtil.DetectResult detectResult, String str) throws JSONException {
        String str2;
        boolean mGameFirstPaint = ((InteractLaunchSchedulerService) bdpAppContext.getService(InteractLaunchSchedulerService.class)).getMGameFirstPaint();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("is_blank", detectResult.isFullBlank() ? 1 : 0);
        jSONObject.put("screen_pic", detectResult.getImageUri());
        jSONObject.put("screenshot_duration", detectResult.getScreenshotDuration());
        jSONObject.put("detect_duration", detectResult.getDetectDuration());
        jSONObject.put("upload_duration", detectResult.getUploadDuration());
        jSONObject.put("total_duration", detectResult.getTotalDuration());
        jSONObject.put("stay_duration", j);
        jSONObject.put("is_domready", mGameFirstPaint ? 1 : 0);
        jSONObject.put("blank_detect_error", detectResult.getErrMsg());
        if (detectResult.isFullBlankSuccess()) {
            str2 = "success";
        } else {
            str2 = "fail";
        }
        jSONObject.put("result_type", str2);
        jSONObject.put("blank_scene", str);
        jSONObject.put("net_type", NetUtil.getNetType(bdpAppContext.getApplicationContext()));
        return jSONObject;
    }
}
