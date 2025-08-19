package com.bytedance.android.ug.expore.widget.guide;

import X.C0I43;
import X.C1117620f53;
import X.C1117670f58;
import X.C464520I3j;
import X.C464620I3t;
import Y.AConsumerS112S0100000_25;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.ug.expore.widget.TaskPageAppWidgetAction;
import com.bytedance.android.ug.expore.widget.guide.TaskPageWidgetFacade;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.example.ug.explore.api.experiment.CoinWidgetRefreshOptExp;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class TaskPageWidgetFacade {
    public static volatile boolean LIZ;

    public static void LIZ(final Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        boolean z = C1117670f58.LIZ;
        if (!context.getPackageManager().hasSystemFeature("android.software.app_widgets") || C1117670f58.LIZ || LIZ) {
            return;
        }
        LIZ = true;
        AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.0f54
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "TaskPageWidgetFacade";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
                TaskPageWidgetFacade.LIZIZ(AppContextManager.INSTANCE.getApplicationContext(), "onUserLogin");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
                TaskPageWidgetFacade.LIZIZ(AppContextManager.INSTANCE.getApplicationContext(), "onUserLogout");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                TaskPageWidgetFacade.LIZIZ(AppContextManager.INSTANCE.getApplicationContext(), "onUserSwitched");
            }
        });
        ComplianceServiceProvider.teenModeService().addTeenModeStatusListener(new TeenModeStatusListener() { // from class: X.0f57
            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onTeenModeStatusChange(boolean z2) {
                TaskPageWidgetFacade.LIZIZ(context, "onTeenModeStatusChange");
            }

            @Override // com.ss.android.ugc.aweme.compliance.api.interfaces.TeenModeStatusListener
            public final void onReceiveServerStatus(boolean z2) {
                if (z2) {
                    TaskPageWidgetFacade.LIZIZ(context, "onTeenModeOn");
                }
            }
        }, true);
        if (!((C1117620f53) CoinWidgetRefreshOptExp.LIZIZ.getValue()).LIZLLL()) {
            AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS112S0100000_25((Function1) new ALambdaS909S0100000_25(context, 15), 11));
        }
    }

    /* JADX WARN: Type inference failed for: r0v13, types: [T, kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, kotlin.Unit] */
    public static void LIZIZ(Context context, String dataFrom) {
        TaskPageAppWidgetAction taskPageAppWidgetAction;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(dataFrom, "dataFrom");
        if (C464520I3j.LIZ) {
            Bundle bundle = new Bundle();
            bundle.putString("data_from", dataFrom);
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                C464620I3t.LIZJ(context, bundle, AppWidgetKey.TASK_PAGE_APP_WIDGET);
                if (!Intrinsics.areEqual(dataFrom, "onAppBackground")) {
                    C464620I3t.LIZJ(context, bundle, AppWidgetKey.TASK_PAGE_APP_WIDGET_11);
                }
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
            CallScope callScope2 = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope2.getHasMatched()) {
                callScope2.getCallResult().value = Unit.INSTANCE;
            }
            callScope2.getCallResult();
            return;
        }
        String str = TaskPageWidgetGuideManage.LIZ;
        Bundle bundle2 = new Bundle();
        bundle2.putString("data_from", dataFrom);
        Map<AppWidgetKey, TaskPageAppWidgetAction> map = C0I43.LIZ;
        AppWidgetKey appWidgetKey = AppWidgetKey.TASK_PAGE_APP_WIDGET;
        if (appWidgetKey == null || (taskPageAppWidgetAction = C0I43.LIZ.get(appWidgetKey)) == null) {
            return;
        }
        taskPageAppWidgetAction.LJFF(context, bundle2, C0I43.LIZ(context, appWidgetKey));
    }
}
