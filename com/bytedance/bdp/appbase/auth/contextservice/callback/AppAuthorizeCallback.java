package com.bytedance.bdp.appbase.auth.contextservice.callback;

import android.util.Log;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AppPermissionResult;
import com.bytedance.bdp.appbase.auth.contextservice.entity.AuthorizeError;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener;
import com.bytedance.bdp.appbase.context.service.operate.sync.ExtendDataFetchResult;
import com.bytedance.bdp.appbase.context.service.operate.sync.ResultType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public abstract class AppAuthorizeCallback extends ExtendDataFetchListener<AppPermissionResult, AuthorizeError> {
    public static final Companion Companion = new Companion();
    public Function1<? super AppPermissionResult, Unit> resultNotifier;

    public static final class Companion {
    }

    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[ResultType.values().length];
            try {
                iArr[ResultType.ERROR_USER_AUTH_DENY.ordinal()] = 1;
            } catch (NoSuchFieldError e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.app.aut.con8.cal1.AppAuthorizeCallback$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            try {
                iArr[ResultType.ERROR_SYSTEM_AUTH_DENY.ordinal()] = 2;
            } catch (NoSuchFieldError e2) {
                CatcherTrace.reportThrowable(e2, "c.b.bd.app.aut.con8.cal1.AppAuthorizeCallback$WhenMappings", "<clinit>", "java/lang/NoSuchFieldError", ProfileManager.VERSION);
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public abstract void onDenied(AppPermissionResult appPermissionResult);

    public abstract void onFail(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> extendDataFetchResult);

    public abstract void onGranted(AppPermissionResult appPermissionResult);

    public final Function1<AppPermissionResult, Unit> getResultNotifier() {
        return this.resultNotifier;
    }

    public final void setResultNotifier(Function1<? super AppPermissionResult, Unit> function1) {
        this.resultNotifier = function1;
    }

    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
    public void onSuccess(AppPermissionResult data) {
        Intrinsics.checkNotNullParameter(data, "data");
        onGranted(data);
        Function1<? super AppPermissionResult, Unit> function1 = this.resultNotifier;
        if (function1 != null) {
            function1.invoke(data);
        }
    }

    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
    public void onCommonError(ExtendDataFetchResult<AppPermissionResult, AuthorizeError> operateResult) {
        List<AppPermissionResult.ResultEntity> list;
        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
        int i = WhenMappings.$EnumSwitchMapping$0[operateResult.getResultType().ordinal()];
        if (i != 1 && i != 2) {
            onFail(operateResult);
            return;
        }
        AppPermissionResult data = operateResult.getData();
        if (data != null && (list = data.authResult) != null && (!list.isEmpty())) {
            onDenied(data);
            Function1<? super AppPermissionResult, Unit> function1 = this.resultNotifier;
            if (function1 == null) {
                return;
            }
            function1.invoke(data);
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request permission fail, errMsg:");
        sb.append(operateResult.getErrMsg());
        sb.append(", stack:");
        sb.append(Log.getStackTraceString(new Throwable()));
        BdpLogger.i("AppAuthorizeCallback", StringBuilderCache.release(sb));
        onFail(ExtendDataFetchResult.Companion.createInternalError("request permission fail", null));
    }

    @Override // com.bytedance.bdp.appbase.context.service.operate.ExtendDataFetchListener
    public /* bridge */ /* synthetic */ void onBusinessError(Enum r1, ExtendDataFetchResult extendDataFetchResult) {
        onBusinessError((AuthorizeError) r1, (ExtendDataFetchResult<AppPermissionResult, AuthorizeError>) extendDataFetchResult);
    }

    public void onBusinessError(AuthorizeError failType, ExtendDataFetchResult<AppPermissionResult, AuthorizeError> operateResult) {
        Intrinsics.checkNotNullParameter(failType, "failType");
        Intrinsics.checkNotNullParameter(operateResult, "operateResult");
        onFail(operateResult);
    }
}
