package kotlin.jvm.internal;

import androidx.core.view.MotionEventCompat;
import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppFileDao;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.chain.Flow;
import com.bytedance.bdp.appbase.errorcode.ErrorCode;
import com.bytedance.bdp.appbase.errorcode.ErrorCodeEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.webglgame.event.StarkWebGLEvent;
import com.minigame.merge.miniapphost.ubasicbase.stark.common.engine.GameEngineVersion;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.tt.miniapp.util.BlankViewUtil;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;

/* loaded from: classes4.dex */
public class AFLambdaS473S0000000_11 extends Lambda implements Function3 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(35);
    public final int $t;

    public static AFLambdaS473S0000000_11 get$arr$(int i) {
        AFLambdaS473S0000000_11 aFLambdaS473S0000000_11 = (AFLambdaS473S0000000_11) arr$.get(i);
        if (aFLambdaS473S0000000_11 != null) {
            return aFLambdaS473S0000000_11;
        }
        arr$.compareAndSet(i, null, new AFLambdaS473S0000000_11(i));
        return (AFLambdaS473S0000000_11) arr$.get(i);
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
            case 18:
                return invoke$18(this, obj, obj2, obj3);
            case 19:
                return invoke$19(this, obj, obj2, obj3);
            case 20:
                return invoke$20(this, obj, obj2, obj3);
            case 21:
                return invoke$21(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2, obj3);
            case 24:
                return invoke$24(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2, obj3);
            case 26:
                return invoke$26(this, obj, obj2, obj3);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2, obj3);
            case 28:
                return invoke$28(this, obj, obj2, obj3);
            case 29:
                return invoke$29(this, obj, obj2, obj3);
            case 30:
                return invoke$30(this, obj, obj2, obj3);
            case 31:
                return invoke$31(this, obj, obj2, obj3);
            case 32:
                return invoke$32(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2, obj3);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS473S0000000_11(int i) {
        super(3);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            return th2;
        }
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            return th2;
        }
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            return th2;
        }
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            return th2;
        }
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            return th2;
        }
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            return th2;
        }
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            return th2;
        }
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            return th2;
        }
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            return th2;
        }
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            return th2;
        }
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            return th2;
        }
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            return th2;
        }
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            return th2;
        }
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) throws Throwable {
        Flow certain = (Flow) obj;
        MiniAppFileDao miniAppFileDao = (MiniAppFileDao) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (miniAppFileDao == null) {
            if (!(th instanceof ErrorCodeEvent)) {
                throw new ErrorCodeEvent(ErrorCode.DOWNLOAD.UNKNOWN, "loadMiniAppFileDao err", th, null);
            }
            throw th;
        }
        return miniAppFileDao;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str = (String) obj2;
        String str2 = (String) obj3;
        StarkWebGLEvent starkWebGLEvent = StarkWebGLEvent.INSTANCE;
        if (str == null) {
            str = "";
        }
        starkWebGLEvent.reportDownloadResultEvent(null, null, zBooleanValue, str, str2, "preload", GameEngineVersion.UnityWebGL_Unity2019_4_4_LTS);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        BdpLogger.i("TMGRuntime", "certain bindSurfaceView end", th);
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Unit unit = (Unit) obj2;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (unit != null) {
            BdpLogger.e("AbsLaunchScheduler", unit);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Object obj4 = (Void) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (obj4 != null) {
            return (ErrorCodeEvent) obj4;
        }
        if (th instanceof ErrorCodeEvent) {
            return (ErrorCodeEvent) th;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        BdpLogger.i("UnityWebGlEngine", "addSurface view end", th);
        return th;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        String str = (String) obj2;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th != null) {
            BdpLogger.e("SonicRenderServiceImpl", "get sonic performance data error", th);
            return "";
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        ErrorCodeEvent errorCodeEvent;
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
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
            return new ErrorCodeEvent(ErrorCode.MAIN.UNITY_WEBGL_PRELOAD_BUNDLE_ERROR, "get bundle file url list error", th2, null);
        }
        errorCodeEvent = null;
        BdpLogger.d("UnityGameWebGLPrePackageLoadLauncher", "client fetch webgl bundle info success");
        return errorCodeEvent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        ErrorCodeEvent errorCodeEvent;
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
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
            return new ErrorCodeEvent(ErrorCode.MAIN.UNITY_WEBGL_PRELOAD_BUNDLE_ERROR, "inject bundle file buffer list error", th2, null);
        }
        errorCodeEvent = null;
        BdpLogger.d("UnityGameWebGLPrePackageLoadLauncher", "client push bundle buffer data success");
        return errorCodeEvent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        Throwable th;
        Flow certain = (Flow) obj;
        Object obj4 = (Void) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (obj4 != null) {
            th = (Throwable) obj4;
        } else {
            th = th2;
        }
        if (th != null) {
            if (th instanceof ErrorCodeEvent) {
                return (Event) th;
            }
            return new ErrorCodeEvent(ErrorCode.META.UNKNOWN, "bindJscBindMeta:", th2, null);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th != null) {
            BdpLogger.e("NormalGameRuntimeCache", "#preloadAppJsc (catch error)", th);
        } else {
            BdpLogger.i("NormalGameRuntimeCache", "mgl--- #preloadAppJsc (success)");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        String message;
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        Object[] objArr = new Object[2];
        objArr[0] = "MiniGameLiveCaster resumeScreencast finish error:";
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        objArr[1] = message;
        BdpLogger.i("live_cast_importance_key", objArr);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        if (th != null) {
            if (th instanceof ErrorCodeEvent) {
                return (Event) th;
            }
            return new ErrorCodeEvent(ErrorCode.JSCORE.TMA_CONFIG_EXECUTE_ERROR, "prepareEnv", th2, null);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            if (th2 == null) {
                return null;
            }
        } else {
            th2 = th;
        }
        if (th2 instanceof ErrorCodeEvent) {
            return (Event) th2;
        }
        return new ErrorCodeEvent(ErrorCode.JSCORE.TMA_CONFIG_EXECUTE_ERROR, "onIndustrySDKReady", th2, null);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        String message;
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        Object[] objArr = new Object[2];
        objArr[0] = "MiniAppLiveCaster resumeScreencast finish error:";
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        objArr[1] = message;
        BdpLogger.i("live_cast_importance_key", objArr);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.Throwable] */
    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        ErrorCodeEvent errorCodeEvent = (ErrorCodeEvent) obj2;
        ?? r5 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (errorCodeEvent == null && (errorCodeEvent = r5) == null) {
            return null;
        }
        if (!(errorCodeEvent instanceof ErrorCodeEvent)) {
            return new ErrorCodeEvent(ErrorCode.WEBVIEW.APPEND_PAGE_FRAME, "appendPageFrame error", errorCodeEvent, null);
        }
        return errorCodeEvent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        if (th != null) {
            if (!(th instanceof ErrorCodeEvent)) {
                return new ErrorCodeEvent(ErrorCode.JSCORE.UNITY_WEBGL_CORE_EXECUTE_ERROR, "unity webgl js core load err", th2, null);
            }
            return th;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th == null) {
            th = th2;
        }
        if (th != null) {
            if (!(th instanceof ErrorCodeEvent)) {
                return new ErrorCodeEvent(ErrorCode.MAIN.UNITY_WEBGL_REBIND_ENGINE_ERROR, "rebind engine error", th2, null);
            }
            return th;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        ErrorCodeEvent errorCodeEvent;
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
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
            return new ErrorCodeEvent(ErrorCode.MAIN.UNITY_WEBGL_PRELOAD_BUNDLE_ERROR, "inject nativeSCConfig failed", th2, null);
        }
        errorCodeEvent = null;
        BdpLogger.d("UnityGameWebGLPrePackageLoadLauncher", "inject nativeSCConfig success");
        return errorCodeEvent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        ErrorCodeEvent errorCodeEvent;
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj2;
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
            return new ErrorCodeEvent(ErrorCode.MAIN.UNITY_WEBGL_PRELOAD_BUNDLE_ERROR, "preload webgl bundle info failed", th2, null);
        }
        errorCodeEvent = null;
        BdpLogger.d("UnityGameWebGLPrePackageLoadLauncher", "preload webgl bundle info success");
        return errorCodeEvent;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        Flow certain = (Flow) obj;
        Throwable th = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th != null) {
            if (th instanceof BlankViewUtil.StopEvent) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("doRenderExceptionCheck: StopEvent: ");
                sb.append(((BlankViewUtil.StopEvent) th).getDetectResult().getErrMsg());
                BdpLogger.e("IndicatorsManager", StringBuilderCache.release(sb));
            } else {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("doRenderExceptionCheck: ");
                sb2.append(th.getMessage());
                BdpLogger.e("IndicatorsManager", StringBuilderCache.release(sb2));
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS473S0000000_11 aFLambdaS473S0000000_11, Object obj, Object obj2, Object obj3) {
        Throwable th;
        Flow certain = (Flow) obj;
        Object obj4 = (Void) obj2;
        Throwable th2 = (Throwable) obj3;
        Intrinsics.checkNotNullParameter(certain, "$this$certain");
        if (th2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("require plugin error ");
            sb.append(th2.getMessage());
            BdpLogger.e("UnityMixServiceImpl", StringBuilderCache.release(sb));
        }
        if (obj4 != null) {
            th = (Throwable) obj4;
        } else {
            th = th2;
        }
        if (th != null) {
            if (th instanceof ErrorCodeEvent) {
                return (Event) th;
            }
            return new ErrorCodeEvent(ErrorCode.JSCORE.REQUIRE_UNITY_PLUGIN_ERROR, "loadStartGameServiceTask requirePlugin", th2, null);
        }
        return null;
    }
}
