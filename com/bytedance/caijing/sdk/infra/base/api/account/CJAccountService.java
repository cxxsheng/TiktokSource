package com.bytedance.caijing.sdk.infra.base.api.account;

import android.app.Activity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.caijing.sdk.infra.base.core.di.ICJService;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public interface CJAccountService extends ICJService {

    public static final class DefaultImpls {
        public static void addHostAccountKickOutHandler(CJAccountService cJAccountService, HostKickOutHandler handler) {
            Intrinsics.checkNotNullParameter(handler, "handler");
        }

        public static void addHostLoginStatusChangeListener(CJAccountService cJAccountService, HostLoginStatusChangeListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
        }

        public static void addTokenInitListener(CJAccountService cJAccountService, IHostTokenInitListener callback) {
            Intrinsics.checkNotNullParameter(callback, "callback");
        }

        public static void getLatestUserInfoOpt(CJAccountService cJAccountService, Function1<? super HostUserInfo, Unit> onSuc, Function0<Unit> onFail) {
            Intrinsics.checkNotNullParameter(onSuc, "onSuc");
            Intrinsics.checkNotNullParameter(onFail, "onFail");
        }

        public static String getUserId(CJAccountService cJAccountService) {
            return null;
        }

        public static void hostShowLogin(CJAccountService cJAccountService, Activity activity, CJHostLoginParams params, HostLoginResultCallback callback) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(params, "params");
            Intrinsics.checkNotNullParameter(callback, "callback");
        }

        public static boolean isTTTokenInit(CJAccountService cJAccountService) {
            return true;
        }

        public static void removeHostAccountKickOutHandler(CJAccountService cJAccountService, HostKickOutHandler handler) {
            Intrinsics.checkNotNullParameter(handler, "handler");
        }

        public static void removeHostLoginStatusChangeListener(CJAccountService cJAccountService, HostLoginStatusChangeListener listener) {
            Intrinsics.checkNotNullParameter(listener, "listener");
        }
    }

    void addHostAccountKickOutHandler(HostKickOutHandler hostKickOutHandler);

    void addHostLoginStatusChangeListener(HostLoginStatusChangeListener hostLoginStatusChangeListener);

    void addTokenInitListener(IHostTokenInitListener iHostTokenInitListener);

    List<String> allUidList();

    HostUserInfo getHostCurrentUserInfo();

    void getLatestUserInfoOpt(Function1<? super HostUserInfo, Unit> function1, Function0<Unit> function0);

    String getUserId();

    void hostShowLogin(Activity activity, CJHostLoginParams cJHostLoginParams, HostLoginResultCallback hostLoginResultCallback);

    boolean isTTTokenInit();

    void queryShareAccount(String str, Function1<? super Boolean, Unit> function1);

    void removeHostAccountKickOutHandler(HostKickOutHandler hostKickOutHandler);

    void removeHostLoginStatusChangeListener(HostLoginStatusChangeListener hostLoginStatusChangeListener);

    void showSwitchAccount(Activity activity, ICJPaySwitchAccountCallback iCJPaySwitchAccountCallback);

    void showSwitchAccount(LifecycleOwner lifecycleOwner, String str, AvoidRestartData avoidRestartData, ICJPaySwitchAccountCallback iCJPaySwitchAccountCallback);

    List<String> switchAccountNeedKeepActivitys();
}
