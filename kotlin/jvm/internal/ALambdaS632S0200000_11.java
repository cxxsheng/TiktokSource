package kotlin.jvm.internal;

import X.AbstractRunnableC482130Ioi;
import X.C477680IhX;
import X.C477710Iha;
import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.util.Log;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.AppLaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.bytedance.bdp.app.miniapp.business.regulus.RegulusManager;
import com.bytedance.bdp.app.miniapp.industrysdk.IndustrySDKLazyLoadAB;
import com.bytedance.bdp.app.miniapp.pkg.TeaEvent;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.app.miniapp.pkg.app.PkgFileData;
import com.bytedance.bdp.app.miniapp.pkg.plugin.PluginFileManager;
import com.bytedance.bdp.app.miniapp.pkg.requester.MiniAppMetaRequester;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Accumulate;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.bdp.appbase.meta.impl.pkg.TriggerType;
import com.bytedance.bdp.appbase.service.protocol.path.PathService;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.bytedance.unisus.unicorn.BufferPool;
import com.bytedance.unisus.unicorn.Unicorn;
import com.minigame.merge.miniapp.jsbridge.TMGRuntime;
import com.minigame.merge.miniapp.livecast.core.caster.MiniGameLiveCastWrapper;
import com.minigame.merge.miniapp.report.gametimeline.GameTimeline;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.jsbridge.JsRuntime;
import com.tt.miniapp.jsbridge.JsRuntimeService;
import com.tt.miniapp.jsbridge.JscCoreService;
import com.tt.miniapp.jsbridge.RouteData;
import com.tt.miniapp.jsbridge.TMARuntime;
import com.tt.miniapp.jsworker.JsWorker;
import com.tt.miniapp.jsworker.PreLaunchJsStatus;
import com.tt.miniapp.livecast.core.LiveBizActionHandler;
import com.tt.miniapp.livecast.core.LiveCastForegroundServiceHelper;
import com.tt.miniapp.livecast.core.MediaProjectorLiveCaster;
import com.tt.miniapp.livecast.core.MiniAppLiveCastWrapper;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.tmatest.TmaTestActivity;
import com.tt.miniapp.util.BlankViewUtil;
import com.tt.miniapp.view.webcore.NestWebView;
import com.tt.miniapp.view.webcore.WebJsFileResult;
import com.tt.miniapphost.cardhost.MiniAppCardHost;
import com.tt.miniapphost.util.TimeMeter;
import java.io.File;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlin.text.Charsets;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class ALambdaS632S0200000_11 extends Lambda implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS632S0200000_11(Context context, C477710Iha c477710Iha, int i) {
        super(3);
        this.$t = i;
        this.l0 = context;
        this.l1 = c477710Iha;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS632S0200000_11(MiniAppMetaRequester miniAppMetaRequester, Ref.LongRef longRef, int i) {
        super(3);
        this.$t = i;
        this.l1 = miniAppMetaRequester;
        this.l0 = longRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS632S0200000_11(RouteData routeData, JscCoreService jscCoreService, int i) {
        super(3);
        this.$t = i;
        this.l0 = routeData;
        this.l1 = jscCoreService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS632S0200000_11(TMARuntime tMARuntime, TMARuntime.JsRuntimeType jsRuntimeType, int i) {
        super(3);
        this.$t = i;
        this.l1 = tMARuntime;
        this.l0 = jsRuntimeType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS632S0200000_11(PreLaunchJsStatus preLaunchJsStatus, JsWorker jsWorker, int i) {
        super(3);
        this.$t = i;
        this.l0 = preLaunchJsStatus;
        this.l1 = jsWorker;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS632S0200000_11(BlankViewUtil.DetectResult detectResult, MiniAppCardHost miniAppCardHost, int i) {
        super(3);
        this.$t = i;
        this.l0 = detectResult;
        this.l1 = miniAppCardHost;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS632S0200000_11(WebJsFileResult webJsFileResult, NestWebView nestWebView, int i) {
        super(3);
        this.$t = i;
        this.l0 = webJsFileResult;
        this.l1 = nestWebView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS632S0200000_11(ByteBuffer byteBuffer, JsRuntime jsRuntime, int i) {
        super(3);
        this.$t = i;
        this.l0 = byteBuffer;
        this.l1 = jsRuntime;
    }

    @Override // kotlin.jvm.functions.Function3
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            case 2:
                return invoke$2(this, obj, obj2, obj3);
            case 3:
                return invoke$3(this, obj, obj2, obj3);
            case 4:
                return invoke$4(this, obj, obj2, obj3);
            case 5:
                return invoke$5(this, obj, obj2, obj3);
            case 6:
                return invoke$6(this, obj, obj2, obj3);
            case 7:
                return invoke$7(this, obj, obj2, obj3);
            case 8:
                return invoke$8(this, obj, obj2, obj3);
            case 9:
                return invoke$9(this, obj, obj2, obj3);
            case 10:
                return invoke$10(this, obj, obj2, obj3);
            case 11:
                return invoke$11(this, obj, obj2, obj3);
            case 12:
                return invoke$12(this, obj, obj2, obj3);
            case 13:
                return invoke$13(this, obj, obj2, obj3);
            case 14:
                return invoke$14(this, obj, obj2, obj3);
            case 15:
                return invoke$15(this, obj, obj2, obj3);
            case 16:
                return invoke$16(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS632S0200000_11(com.minigame.merge.miniapp.jsbridge.JscCoreService jscCoreService, TMGRuntime tMGRuntime, int i) {
        super(3);
        this.$t = i;
        this.l1 = jscCoreService;
        this.l0 = tMGRuntime;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS632S0200000_11(MiniAppLiveCastWrapper miniAppLiveCastWrapper, Activity activity, int i) {
        super(3);
        this.$t = i;
        this.l1 = miniAppLiveCastWrapper;
        this.l0 = activity;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS632S0200000_11(AppLaunchScheduler appLaunchScheduler, TimeMeter timeMeter, int i) {
        super(3);
        this.$t = i;
        this.l1 = appLaunchScheduler;
        this.l0 = timeMeter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS632S0200000_11(MiniGameLiveCastWrapper miniGameLiveCastWrapper, BdpAppContext bdpAppContext, int i) {
        super(3);
        this.$t = i;
        this.l1 = miniGameLiveCastWrapper;
        this.l0 = bdpAppContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS632S0200000_11(NestWebView nestWebView, MiniAppFileDao miniAppFileDao, int i) {
        super(3);
        this.$t = i;
        this.l1 = nestWebView;
        this.l0 = miniAppFileDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS632S0200000_11(TMARuntime tMARuntime, MiniAppFileDao miniAppFileDao, int i) {
        super(3);
        this.$t = i;
        this.l1 = tMARuntime;
        this.l0 = miniAppFileDao;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS632S0200000_11(NestWebView nestWebView, WebJsFileResult webJsFileResult, int i) {
        super(3);
        this.$t = i;
        this.l1 = nestWebView;
        this.l0 = webJsFileResult;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS632S0200000_11(JSONObject jSONObject, PathService pathService, int i) {
        super(3);
        this.$t = i;
        this.l1 = jSONObject;
        this.l0 = pathService;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS632S0200000_11 aLambdaS632S0200000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        ((PreLaunchJsStatus) aLambdaS632S0200000_11.l0).setInjectPreLaunchJsResult(th);
        ((JsWorker) aLambdaS632S0200000_11.l1).putPreLaunchJsStatus((PreLaunchJsStatus) aLambdaS632S0200000_11.l0);
        return th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Throwable] */
    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS632S0200000_11 aLambdaS632S0200000_11, Object obj, Object obj2, Object obj3) {
        ErrorCodeEvent errorCodeEvent;
        Flow certain = (Flow) obj;
        ErrorCodeEvent errorCodeEvent2 = (ErrorCodeEvent) obj2;
        ?? r8 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (errorCodeEvent2 == null && (errorCodeEvent2 = r8) == null) {
            return null;
        }
        NestWebView nestWebView = (NestWebView) aLambdaS632S0200000_11.l1;
        WebJsFileResult webJsFileResult = (WebJsFileResult) aLambdaS632S0200000_11.l0;
        if (!(errorCodeEvent2 instanceof ErrorCodeEvent)) {
            errorCodeEvent = new ErrorCodeEvent(ErrorCode.WEBVIEW.RECEIVE_WEBVIEW_ERROR, "waitNativeMessagePort error ", errorCodeEvent2, null);
        } else {
            errorCodeEvent = errorCodeEvent2;
        }
        long nativeMessagePort = nestWebView.getNativeMessagePort();
        if (nativeMessagePort != 0) {
            Unicorn.ReleaseNativePort(nativeMessagePort);
        }
        webJsFileResult.finishResult.setValueIfAbsent(errorCodeEvent);
        return errorCodeEvent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS632S0200000_11 aLambdaS632S0200000_11, Object obj, Object obj2, Object obj3) {
        ErrorCodeEvent errorCodeEvent;
        Flow certain = (Flow) obj;
        Throwable th = (Event) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        if (th != null) {
            if (th instanceof ErrorCodeEvent) {
                errorCodeEvent = (ErrorCodeEvent) th;
                if (errorCodeEvent == null) {
                }
                return errorCodeEvent;
            }
            return new ErrorCodeEvent(ErrorCode.JSCORE.TMG_SETUP_ENGINE_ERROR, "setupEngine ", th2, null);
        }
        errorCodeEvent = null;
        ((GameTimeline) ((com.minigame.merge.miniapp.jsbridge.JscCoreService) aLambdaS632S0200000_11.l1).getAppContext().getService(GameTimeline.class)).setupEngineReady(((TMGRuntime) aLambdaS632S0200000_11.l0).LJJII);
        return errorCodeEvent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS632S0200000_11 aLambdaS632S0200000_11, Object obj, Object obj2, Object obj3) throws JSONException {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        BufferPool.release((ByteBuffer) aLambdaS632S0200000_11.l0);
        if (th == null) {
            th = th2;
        }
        if (th != null) {
            ((JsRuntime) aLambdaS632S0200000_11.l1).logError("JsRuntime", "#callbackJsonToJsc error", th);
            JsRuntime jsRuntime = (JsRuntime) aLambdaS632S0200000_11.l1;
            String stackTraceString = Log.getStackTraceString(th);
            Intrinsics.checkNotNullExpressionValue(stackTraceString, "getStackTraceString(err)");
            jsRuntime.monitorInvokeApiFailed("callbackJsonToJsc", "callHandler", stackTraceString, 1);
        }
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS632S0200000_11 aLambdaS632S0200000_11, Object obj, Object obj2, Object obj3) throws Throwable {
        int size;
        String str;
        String stackTraceString;
        Flow certain = (Flow) obj;
        ArrayList arrayList = (ArrayList) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        TriggerType triggerType = ((MiniAppMetaRequester) aLambdaS632S0200000_11.l1).triggerType;
        if (arrayList != null) {
            size = arrayList.size();
        } else {
            size = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - ((Ref.LongRef) aLambdaS632S0200000_11.l0).element;
        if (arrayList == null) {
            str = "fail";
        } else {
            str = "success";
        }
        if (arrayList == null) {
            stackTraceString = Log.getStackTraceString(th);
        } else {
            stackTraceString = "";
        }
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "if (batchMeta == null) L…ckTraceString(tr) else \"\"");
        TeaEvent.LIZ(triggerType, true, size, jCurrentTimeMillis, str, stackTraceString);
        if (arrayList == null) {
            if (th == null) {
                throw new IllegalArgumentException("batchMeta is null");
            }
            throw th;
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS632S0200000_11 aLambdaS632S0200000_11, Object obj, Object obj2, Object obj3) {
        String message;
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th != null) {
            MiniAppLiveCastWrapper miniAppLiveCastWrapper = (MiniAppLiveCastWrapper) aLambdaS632S0200000_11.l1;
            Activity activity = (Activity) aLambdaS632S0200000_11.l0;
            miniAppLiveCastWrapper.mError = th;
            miniAppLiveCastWrapper.dispatchToAll(new ALambdaS895S0100000_11(th, 119));
            LiveBizActionHandler liveBizActionHandler = miniAppLiveCastWrapper.actionHandler;
            String message2 = th.getMessage();
            if (message2 == null) {
                message2 = "";
            }
            liveBizActionHandler.notifyErrorToLiveBiz(message2);
            if (miniAppLiveCastWrapper.liveCaster instanceof MediaProjectorLiveCaster) {
                LiveCastForegroundServiceHelper.INSTANCE.stopForegroundService(activity, miniAppLiveCastWrapper.appId);
            }
            miniAppLiveCastWrapper.disposeAppContext();
        }
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniAppLiveCaster startScreencast certain tr:");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("live_cast_importance_key", objArr);
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS632S0200000_11 aLambdaS632S0200000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        C477680IhX c477680IhX = RegulusManager.LIZ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("regulus_debug_config", 1).storeBoolean("enable", true);
        RegulusManager.LJIIJ = true;
        if (th == null) {
            TmaTestActivity.Companion companion = TmaTestActivity.Companion;
            Context context = (Context) aLambdaS632S0200000_11.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("成功");
            sb.append(((C477710Iha) aLambdaS632S0200000_11.l1).LIZ());
            sb.append("，请重启");
            companion.showToast(context, StringBuilderCache.release(sb));
        } else {
            TmaTestActivity.Companion companion2 = TmaTestActivity.Companion;
            Context context2 = (Context) aLambdaS632S0200000_11.l0;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("失败");
            sb2.append(((C477710Iha) aLambdaS632S0200000_11.l1).LIZ());
            sb2.append((char) 65306);
            sb2.append(th.getMessage());
            companion2.showToast(context2, StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
    
        if (r3 != null) goto L12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$14(kotlin.jvm.internal.ALambdaS632S0200000_11 r4, java.lang.Object r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            com.bytedance.bdp.appbase.chain.Flow r5 = (com.bytedance.bdp.appbase.chain.Flow) r5
            com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent r6 = (com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent) r6
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            java.lang.String r0 = "$this$certain"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            if (r6 != 0) goto L1d
            r6 = r7
            if (r6 != 0) goto L1d
            r3 = 0
        L11:
            java.lang.Object r2 = r4.l1
            com.tt.miniapp.view.webcore.NestWebView r2 = (com.tt.miniapp.view.webcore.NestWebView) r2
            java.lang.String r1 = r2.TAG
            java.lang.String r0 = "triggerIndustryReady suc"
            r2.logInfo(r1, r0)
            return r3
        L1d:
            boolean r0 = r6 instanceof com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent
            if (r0 != 0) goto L40
            com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent r3 = new com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent
            com.bytedance.bdp.appbase.errorcode.ErrorCode$WEBVIEW r2 = com.bytedance.bdp.appbase.errorcode.ErrorCode.WEBVIEW.RECEIVE_WEBVIEW_ERROR
            java.lang.String r1 = "triggerIndustryReady crash"
            r0 = 0
            r3.<init>(r2, r1, r6, r0)
        L2b:
            java.lang.Object r0 = r4.l0
            com.tt.miniapp.view.webcore.WebJsFileResult r0 = (com.tt.miniapp.view.webcore.WebJsFileResult) r0
            com.bytedance.bdp.appbase.chain.AbsentValue<com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent> r0 = r0.finishResult
            r0.setValueIfAbsent(r3)
            java.lang.Object r2 = r4.l1
            com.tt.miniapp.view.webcore.NestWebView r2 = (com.tt.miniapp.view.webcore.NestWebView) r2
            java.lang.String r1 = r2.TAG
            java.lang.String r0 = "triggerIndustryReady error:"
            r2.logError(r1, r0, r3)
            return r3
        L40:
            r3 = r6
            com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent r3 = (com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent) r3
            if (r3 == 0) goto L11
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS632S0200000_11.invoke$14(kotlin.jvm.internal.ALambdaS632S0200000_11, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
    
        if (r3 != null) goto L12;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [java.lang.Throwable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$15(kotlin.jvm.internal.ALambdaS632S0200000_11 r4, java.lang.Object r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            com.bytedance.bdp.appbase.chain.Flow r5 = (com.bytedance.bdp.appbase.chain.Flow) r5
            com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent r6 = (com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent) r6
            java.lang.Throwable r7 = (java.lang.Throwable) r7
            java.lang.String r0 = "$this$certain"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            if (r6 != 0) goto L1d
            r6 = r7
            if (r6 != 0) goto L1d
            r3 = 0
        L11:
            java.lang.Object r2 = r4.l1
            com.tt.miniapp.view.webcore.NestWebView r2 = (com.tt.miniapp.view.webcore.NestWebView) r2
            java.lang.String r1 = r2.TAG
            java.lang.String r0 = "triggerPageFrameReady suc"
            r2.logInfo(r1, r0)
            return r3
        L1d:
            boolean r0 = r6 instanceof com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent
            if (r0 != 0) goto L40
            com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent r3 = new com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent
            com.bytedance.bdp.appbase.errorcode.ErrorCode$WEBVIEW r2 = com.bytedance.bdp.appbase.errorcode.ErrorCode.WEBVIEW.RECEIVE_WEBVIEW_ERROR
            java.lang.String r1 = "triggerPageFrameReady crash"
            r0 = 0
            r3.<init>(r2, r1, r6, r0)
        L2b:
            java.lang.Object r0 = r4.l0
            com.tt.miniapp.view.webcore.WebJsFileResult r0 = (com.tt.miniapp.view.webcore.WebJsFileResult) r0
            com.bytedance.bdp.appbase.chain.AbsentValue<com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent> r0 = r0.finishResult
            r0.setValueIfAbsent(r3)
            java.lang.Object r2 = r4.l1
            com.tt.miniapp.view.webcore.NestWebView r2 = (com.tt.miniapp.view.webcore.NestWebView) r2
            java.lang.String r1 = r2.TAG
            java.lang.String r0 = "triggerPageFrameReady error:"
            r2.logError(r1, r0, r3)
            return r3
        L40:
            r3 = r6
            com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent r3 = (com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent) r3
            if (r3 == 0) goto L11
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS632S0200000_11.invoke$15(kotlin.jvm.internal.ALambdaS632S0200000_11, java.lang.Object, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS632S0200000_11 aLambdaS632S0200000_11, Object obj, Object obj2, Object obj3) {
        String message;
        Flow certain = (Flow) obj;
        BlankViewUtil.DetectResult detectResult = (BlankViewUtil.DetectResult) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (detectResult == null) {
            if (th instanceof BlankViewUtil.StopEvent) {
                detectResult = ((BlankViewUtil.StopEvent) th).getDetectResult();
            } else {
                BlankViewUtil.DetectResult detectResult2 = (BlankViewUtil.DetectResult) aLambdaS632S0200000_11.l0;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(detectResult2.getErrMsg());
                if (th != null) {
                    message = th.getMessage();
                } else {
                    message = null;
                }
                sb.append(message);
                detectResult2.setErrMsg(StringBuilderCache.release(sb));
                detectResult = (BlankViewUtil.DetectResult) aLambdaS632S0200000_11.l0;
            }
        }
        ((MiniAppCardHost) aLambdaS632S0200000_11.l1).eventReport(detectResult);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS632S0200000_11 aLambdaS632S0200000_11, Object obj, Object obj2, Object obj3) throws Throwable {
        int size;
        String str;
        String stackTraceString;
        Flow certain = (Flow) obj;
        ArrayList arrayList = (ArrayList) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        TriggerType triggerType = ((MiniAppMetaRequester) aLambdaS632S0200000_11.l1).triggerType;
        if (arrayList != null) {
            size = arrayList.size();
        } else {
            size = 0;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - ((Ref.LongRef) aLambdaS632S0200000_11.l0).element;
        if (arrayList == null) {
            str = "fail";
        } else {
            str = "success";
        }
        if (arrayList == null) {
            stackTraceString = Log.getStackTraceString(th);
        } else {
            stackTraceString = "";
        }
        Intrinsics.checkNotNullExpressionValue(stackTraceString, "if (batchMeta == null) L…ckTraceString(tr) else \"\"");
        TeaEvent.LIZ(triggerType, false, size, jCurrentTimeMillis, str, stackTraceString);
        if (arrayList == null) {
            if (th == null) {
                throw new IllegalArgumentException("batchMeta is null");
            }
            throw th;
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS632S0200000_11 aLambdaS632S0200000_11, Object obj, Object obj2, Object obj3) throws JSONException, IOException {
        File toFile = (File) obj;
        Bitmap bitmap = (Bitmap) obj2;
        int iIntValue = ((Number) obj3).intValue();
        Intrinsics.checkNotNullParameter(toFile, "toFile");
        JSONObject jSONObject = (JSONObject) aLambdaS632S0200000_11.l1;
        PathService pathService = (PathService) aLambdaS632S0200000_11.l0;
        String canonicalPath = toFile.getCanonicalPath();
        Intrinsics.checkNotNullExpressionValue(canonicalPath, "toFile.canonicalPath");
        jSONObject.put("tempFilePath", pathService.toSchemePath(canonicalPath));
        ((JSONObject) aLambdaS632S0200000_11.l1).put("size", toFile.length());
        ((JSONObject) aLambdaS632S0200000_11.l1).put("mediaType", UGCMonitor.TYPE_VIDEO);
        if (bitmap != null) {
            JSONObject jSONObject2 = (JSONObject) aLambdaS632S0200000_11.l1;
            jSONObject2.put("width", bitmap.getWidth());
            jSONObject2.put("height", bitmap.getHeight());
        }
        ((JSONObject) aLambdaS632S0200000_11.l1).put("duration", iIntValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS632S0200000_11 aLambdaS632S0200000_11, Object obj, Object obj2, Object obj3) {
        String message;
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th != null) {
            MiniGameLiveCastWrapper miniGameLiveCastWrapper = (MiniGameLiveCastWrapper) aLambdaS632S0200000_11.l1;
            BdpAppContext bdpAppContext = (BdpAppContext) aLambdaS632S0200000_11.l0;
            miniGameLiveCastWrapper.LJIIJJI = th;
            miniGameLiveCastWrapper.LIZ(new ALambdaS895S0100000_11(th, 71));
            miniGameLiveCastWrapper.LIZIZ();
            BdpPool.runOnMain(new ALambdaS833S0100000_2(bdpAppContext, 172));
        }
        Object[] objArr = new Object[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MiniGameLiveCaster startScreencast certain tr:");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        objArr[0] = StringBuilderCache.release(sb);
        BdpLogger.i("live_cast_importance_key", objArr);
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS632S0200000_11 aLambdaS632S0200000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th != null) {
            TMARuntime tMARuntime = (TMARuntime) aLambdaS632S0200000_11.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#createIdleJsc (failed) jsRuntimeType=");
            sb.append((TMARuntime.JsRuntimeType) aLambdaS632S0200000_11.l0);
            tMARuntime.logError("JsRuntimeCache", StringBuilderCache.release(sb), th);
        } else {
            TMARuntime tMARuntime2 = (TMARuntime) aLambdaS632S0200000_11.l1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#createIdleJsc (success) jsRuntimeType=");
            sb2.append((TMARuntime.JsRuntimeType) aLambdaS632S0200000_11.l0);
            tMARuntime2.logInfo("JsRuntimeCache", StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS632S0200000_11 aLambdaS632S0200000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th != null) {
            TMARuntime tMARuntime = (TMARuntime) aLambdaS632S0200000_11.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#preloadPdf (catch error) appId=");
            sb.append(((MiniAppFileDao) aLambdaS632S0200000_11.l0).cachePkgId);
            tMARuntime.logError("JsRuntimeCache", StringBuilderCache.release(sb), th);
        } else {
            TMARuntime tMARuntime2 = (TMARuntime) aLambdaS632S0200000_11.l1;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#preloadPdf (success) appId=");
            sb2.append(((MiniAppFileDao) aLambdaS632S0200000_11.l0).cachePkgId);
            sb2.append(" pdfCount:");
            sb2.append(((TMARuntime) aLambdaS632S0200000_11.l1).newPdfPkgInfo.size());
            sb2.append(" info:");
            sb2.append(((TMARuntime) aLambdaS632S0200000_11.l1).newPdfPkgInfo.get(((MiniAppFileDao) aLambdaS632S0200000_11.l0).cachePkgId));
            tMARuntime2.logInfo("JsRuntimeCache", StringBuilderCache.release(sb2));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS632S0200000_11 aLambdaS632S0200000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        if (th == null) {
            ((AppLaunchScheduler) aLambdaS632S0200000_11.l1).LIZLLL().startRenderTime();
            ((AppLaunchScheduler) aLambdaS632S0200000_11.l1).LIZLLL().setLoadState("rendering");
            LaunchScheduler launchSchedulerLIZIZ = ((AppLaunchScheduler) aLambdaS632S0200000_11.l1).LIZIZ();
            final List listListOf = CollectionsKt__CollectionsJVMKt.listOf("render_view_ready");
            final AppLaunchScheduler appLaunchScheduler = (AppLaunchScheduler) aLambdaS632S0200000_11.l1;
            launchSchedulerLIZIZ.postRun(new AbstractRunnableC482130Ioi(listListOf) { // from class: X.0IY7
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((LaunchScheduler) appLaunchScheduler.LIZ.getService(LaunchScheduler.class)).onEnvironmentReady();
                }
            });
            ((LaunchScheduler) ((AppLaunchScheduler) aLambdaS632S0200000_11.l1).LIZ.getService(LaunchScheduler.class)).onMainJsLoaded();
            InnerEventHelper.mpCpJsLoadResult(((AppLaunchScheduler) aLambdaS632S0200000_11.l1).LIZ, "success", TimeMeter.stop((TimeMeter) aLambdaS632S0200000_11.l0), "");
        } else {
            InnerEventHelper.mpCpJsLoadResult(((AppLaunchScheduler) aLambdaS632S0200000_11.l1).LIZ, "fail", TimeMeter.stop((TimeMeter) aLambdaS632S0200000_11.l0), Log.getStackTraceString(th));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS632S0200000_11 aLambdaS632S0200000_11, Object obj, Object obj2, Object obj3) throws ErrorCodeEvent {
        Chain<ErrorCodeEvent> chainSimple;
        Flow foldJoin = (Flow) obj;
        ArrayList list = (ArrayList) obj2;
        Accumulate acc = (Accumulate) obj3;
        Intrinsics.checkNotNullParameter(foldJoin, "$this$foldJoin");
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(acc, "acc");
        if (((NestWebView) aLambdaS632S0200000_11.l1).getMAppContext() == null) {
            if (list.size() > ((Number) acc.acc).intValue()) {
                Object obj4 = list.get(((Number) acc.acc).intValue());
                Intrinsics.checkNotNullExpressionValue(obj4, "list[acc.acc]");
                PkgFileData pkgFileData = (PkgFileData) obj4;
                String str = pkgFileData.LIZIZ;
                StringBuilder sb = new StringBuilder(1024);
                sb.append(((NestWebView) aLambdaS632S0200000_11.l1).concatJsFileName((String) pkgFileData.LJ.getValue()));
                sb.append(new String(pkgFileData.LIZJ, Charsets.UTF_8));
                ((NestWebView) aLambdaS632S0200000_11.l1).addNewJsFile(str);
                NestWebView nestWebView = (NestWebView) aLambdaS632S0200000_11.l1;
                if (nestWebView.isInPreloadStatus && pkgFileData.LJI) {
                    nestWebView.getPreloadXPluginSet().add(pkgFileData.LIZLLL);
                }
                NestWebView nestWebView2 = (NestWebView) aLambdaS632S0200000_11.l1;
                String str2 = nestWebView2.TAG;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(" appendPageFrame eval:");
                sb2.append(str);
                nestWebView2.logInfo(str2, StringBuilderCache.release(sb2));
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "jsSb.toString()");
                if (PluginFileManager.LJI(str) && !IndustrySDKLazyLoadAB.LIZ(((MiniAppFileDao) aLambdaS632S0200000_11.l0).metaInfo.appId)) {
                    chainSimple = ((NestWebView) aLambdaS632S0200000_11.l1).triggerIndustryReady();
                } else {
                    chainSimple = Chain.Companion.simple(null);
                }
                return chainSimple.join(new ALambdaS85S2100000_11((NestWebView) aLambdaS632S0200000_11.l1, str, string, 18)).map(new ALambdaS331S0300000_11((NestWebView) aLambdaS632S0200000_11.l1, (NestWebView) list, (ArrayList<PkgFileData>) acc, (Accumulate<Integer>) 171));
            }
            return Chain.Companion.simple(null);
        }
        throw new ErrorCodeEvent(ErrorCode.WEBVIEW.APPEND_PAGE_FRAME, "appContext != null", null, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS632S0200000_11 aLambdaS632S0200000_11, Object obj, Object obj2, Object obj3) {
        ErrorCodeEvent errorCodeEvent;
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        RouteData routeData = (RouteData) aLambdaS632S0200000_11.l0;
        JscCoreService jscCoreService = (JscCoreService) aLambdaS632S0200000_11.l1;
        if (Intrinsics.areEqual(routeData.routeType, "appLaunch")) {
            jscCoreService.mFirstRouteResult.setValueIfAbsent(th);
        }
        if (th != null) {
            if (th instanceof ErrorCodeEvent) {
                errorCodeEvent = (ErrorCodeEvent) th;
            } else {
                ErrorCode.META meta = ErrorCode.META.UNKNOWN;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sendOnAppRoute error:");
                sb.append(routeData.routeType);
                errorCodeEvent = new ErrorCodeEvent(meta, StringBuilderCache.release(sb), th, null);
            }
            ((PageTimeline) jscCoreService.getAppContext().getService(PageTimeline.class)).loadFailed(routeData.routeId, errorCodeEvent);
            JsRuntimeService jsRuntimeService = jscCoreService.mJsc;
            String tag = jscCoreService.getTAG();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#sendOnAppRoute (failed) webId:");
            sb2.append(routeData.renderViewId);
            sb2.append(" pageUrl=");
            sb2.append(routeData.pageUrl);
            jsRuntimeService.logError(tag, StringBuilderCache.release(sb2), th);
            return th;
        }
        JsRuntimeService jsRuntimeService2 = jscCoreService.mJsc;
        String tag2 = jscCoreService.getTAG();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("#sendOnAppRoute (success) webId:");
        sb3.append(routeData.renderViewId);
        sb3.append(" pageUrl=");
        sb3.append(routeData.pageUrl);
        jsRuntimeService2.logInfo(tag2, StringBuilderCache.release(sb3));
        return th;
    }
}
