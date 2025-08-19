package com.ss.android.ugc.aweme.utils;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.view.SurfaceView;
import androidx.fragment.app.FragmentActivity;
import bolts.TaskCompletionSource;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.im.mangguo.answer.IMGuessFacialFragment;
import com.bytedance.im.mangguo.answer.IMGuessFacialFragment$recognizeSenseMsgCallback$1;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.im.FaceFeaturePickMessage;
import com.ss.android.ugc.aweme.im.IMRecognizeSenseEntryData;
import com.ss.android.ugc.aweme.im.STShootResult;
import com.ss.android.ugc.aweme.im.ShootTogetherEntryData;
import com.ss.android.ugc.aweme.im.business.mediaselectpage.choose.MediaChooseActivity;
import com.ss.android.ugc.aweme.im.camera.IMStartEditPageParam;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.mediachoose.helper.MediaModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.composer.flow.result.InfiniIMShareModel;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.ALambdaS21S0310000_12;
import kotlin.jvm.internal.ALambdaS232S0300000_9;
import kotlin.jvm.internal.ALambdaS235S0300000_12;
import kotlin.jvm.internal.ALambdaS33S0301000_9;
import kotlin.jvm.internal.ALambdaS41S0210000_12;
import kotlin.jvm.internal.ALambdaS485S0200000_12;
import kotlin.jvm.internal.ALambdaS7S2400000_12;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes5.dex */
public final class ToolsServiceHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(475));

    @JvmStatic
    public static final IExternalService LIZ() {
        return (IExternalService) ServiceManagerExt.getOrNull(Reflection.getOrCreateKotlinClass(IExternalService.class));
    }

    public static boolean LJI() {
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        LJFF(false, null, new ALambdaS893S0100000_9(taskCompletionSource, (TaskCompletionSource<String>) 1025), new ALambdaS843S0100000_12(taskCompletionSource, (TaskCompletionSource<Boolean>) 363));
        taskCompletionSource.getTask().waitForCompletion();
        Object result = taskCompletionSource.getTask().getResult();
        Intrinsics.checkNotNullExpressionValue(result, "getResult(...)");
        return ((Boolean) result).booleanValue();
    }

    public static void LJIIJ(Activity activity, InfiniIMShareModel infiniIMShareModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(infiniIMShareModel, "infiniIMShareModel");
        LJFF(true, activity, new ALambdaS485S0200000_12(activity, infiniIMShareModel, 390), AFLambdaS309S0000000_12.get$arr$(528));
    }

    public static void LJIIJJI(Activity activity, IMStartEditPageParam param) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(param, "param");
        LJFF(true, activity, new ALambdaS485S0200000_12(activity, param, 391), AFLambdaS309S0000000_12.get$arr$(529));
    }

    public static void LJIIL(Activity activity, IMRecognizeSenseEntryData entryData) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(entryData, "entryData");
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new ALambdaS485S0200000_12(activity, entryData, 392));
    }

    public static void LIZIZ(Serializable creationData, Function1 compileCallBack) {
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(compileCallBack, "compileCallBack");
        ALambdaS485S0200000_12 aLambdaS485S0200000_12 = new ALambdaS485S0200000_12(creationData, (Serializable) compileCallBack, (Function1<? super String, Unit>) 389);
        IExternalService iExternalServiceLIZ = LIZ();
        if (iExternalServiceLIZ != null) {
            aLambdaS485S0200000_12.invoke(iExternalServiceLIZ);
        } else {
            LJFF(false, AppContextManager.INSTANCE.getApplicationContext(), aLambdaS485S0200000_12, AFLambdaS309S0000000_12.get$arr$(523));
        }
    }

    public static void LIZJ(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        ALambdaS232S0300000_9 aLambdaS232S0300000_9 = new ALambdaS232S0300000_9(context, (Context) null, (Function2<? super Context, ? super Intent, Unit>) intent, (Intent) 100);
        IExternalService iExternalServiceLIZ = LIZ();
        if (iExternalServiceLIZ != null) {
            aLambdaS232S0300000_9.invoke(iExternalServiceLIZ);
        } else {
            LJFF(true, context, aLambdaS232S0300000_9, AFLambdaS309S0000000_12.get$arr$(524));
        }
    }

    public static void LIZLLL(Activity context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        ALambdaS33S0301000_9 aLambdaS33S0301000_9 = new ALambdaS33S0301000_9(context, (Activity) null, (Function2<? super Context, ? super Intent, Unit>) intent, (Intent) 1101, 8);
        IExternalService iExternalServiceLIZ = LIZ();
        if (iExternalServiceLIZ != null) {
            aLambdaS33S0301000_9.invoke(iExternalServiceLIZ);
        } else {
            LJFF(true, context, aLambdaS33S0301000_9, AFLambdaS309S0000000_12.get$arr$(525));
        }
    }

    public static void LJ(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(intent, "intent");
        ALambdaS41S0210000_12 aLambdaS41S0210000_12 = new ALambdaS41S0210000_12(context, intent, true, 21);
        IExternalService iExternalServiceLIZ = LIZ();
        if (iExternalServiceLIZ != null) {
            aLambdaS41S0210000_12.invoke(iExternalServiceLIZ);
        } else {
            LJFF(true, context, aLambdaS41S0210000_12, AFLambdaS309S0000000_12.get$arr$(526));
        }
    }

    public static void LJIILIIL(FragmentActivity activity, ShootTogetherEntryData entryData, Function1 function1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(entryData, "entryData");
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new ALambdaS235S0300000_12((Activity) activity, (Activity) entryData, (ShootTogetherEntryData) function1, (Function1<? super STShootResult, Unit>) 109));
    }

    public static void LJII(FragmentActivity activity, IMGuessFacialFragment fragment, FaceFeaturePickMessage msg) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(msg, "msg");
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new ALambdaS235S0300000_12(activity, fragment, msg, 108));
    }

    @JvmStatic
    public static final void LJFF(boolean z, Context context, Function1<? super IExternalService, Unit> function1, final Function0<Unit> function0) {
        AsyncService asyncServiceFrom = AsyncService.Companion.from(IExternalService.class);
        if (z && context != null && (context instanceof Activity)) {
            asyncServiceFrom.withDialog(context);
        }
        asyncServiceFrom.onLoadFinish(new Function2<Boolean, Throwable, Unit>() { // from class: com.ss.android.ugc.aweme.utils.ToolsServiceHelper$loadPluginAsync$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Throwable th) {
                String message;
                Throwable th2 = th;
                if (!bool.booleanValue()) {
                    Function0<Unit> function02 = function0;
                    if (function02 != null) {
                        function02.invoke();
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("loadPluginAsync load fail, throwable=");
                    if (th2 != null) {
                        message = th2.getMessage();
                    } else {
                        message = null;
                    }
                    sb.append(message);
                    IMLog.e("ToolsServiceHelper", StringBuilderCache.release(sb));
                }
                return Unit.INSTANCE;
            }
        });
        asyncServiceFrom.execute((Handler) LIZ.getValue(), new ALambdaS896S0100000_12((Function1) function1, (Function1<? super Long, Unit>) 1107));
    }

    public static void LJIIIIZZ(MediaChooseActivity activity, boolean z, List imageList, Map map) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(imageList, "imageList");
        LJFF(true, activity, new ALambdaS21S0310000_12((Activity) activity, (Activity) z, (boolean) imageList, (List<MediaModel>) map, (Map<String, String>) 8), AFLambdaS309S0000000_12.get$arr$(527));
    }

    public static void LJIIIZ(FragmentActivity activity, IMGuessFacialFragment fragment, String imagePath, SurfaceView surfaceView, String effectPath, IMGuessFacialFragment$recognizeSenseMsgCallback$1 iMGuessFacialFragment$recognizeSenseMsgCallback$1) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(imagePath, "imagePath");
        Intrinsics.checkNotNullParameter(surfaceView, "surfaceView");
        Intrinsics.checkNotNullParameter(effectPath, "effectPath");
        AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
        asyncServiceAsyncSpi.withDialog(activity);
        asyncServiceAsyncSpi.execute(new ALambdaS7S2400000_12(activity, fragment, imagePath, surfaceView, effectPath, iMGuessFacialFragment$recognizeSenseMsgCallback$1, 5));
    }
}
