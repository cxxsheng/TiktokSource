package com.ss.android.ugc.aweme.enterprise.util;

import android.app.Activity;
import bolts.Task;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncResult;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.views.DmtLoadingDialog;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class LoadToolPluginUtil {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Activity activity, final Function0 successCallback) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        DmtLoadingDialog dmtLoadingDialog = new DmtLoadingDialog(activity);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(dmtLoadingDialog);
        AsyncResult asyncResultExecute = AsyncService.Companion.from(IExternalService.class).execute(new Function1<IExternalService, Task<Unit>>() { // from class: com.ss.android.ugc.aweme.enterprise.util.LoadToolPluginUtil$loadToolPlugin$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Task<Unit> invoke(IExternalService iExternalService) {
                IExternalService execute = iExternalService;
                Intrinsics.checkNotNullParameter(execute, "$this$execute");
                final Function0<Unit> function0 = successCallback;
                return Task.call(new Callable() { // from class: X.01n4
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        function0.invoke();
                        return Unit.INSTANCE;
                    }
                }, Task.UI_THREAD_EXECUTOR);
            }
        });
        asyncResultExecute.onFailure(AFLambdaS356S0000000_4.get$arr$(264));
        asyncResultExecute.onComplete(new ALambdaS896S0100000_12(dmtLoadingDialog, 274));
    }
}
