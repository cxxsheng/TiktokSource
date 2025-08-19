package com.ss.android.ugc.aweme.live.multitask;

import X.C1EWD;
import X.C2269341DlJ;
import Y.AConsumerS109S0100000_22;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import com.bytedance.android.livehostapi.business.multitask.IIndependentTaskManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountUserService;
import com.ss.android.ugc.aweme.live.multitask.IndependentTaskManager;
import com.ss.android.ugc.aweme.live.settings.LiveIndependentTaskConfig;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.profile.model.User;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class IndependentTaskManager implements IIndependentTaskManager {
    public static WeakReference<Activity> LIZLLL;
    public static boolean LJ;
    public static boolean LJFF;
    public static boolean LJII;
    public static boolean LJIIIZ;
    public static final IndependentTaskManager LIZ = new IndependentTaskManager();
    public static boolean LIZIZ = true;
    public static int LIZJ = Integer.MIN_VALUE;
    public static final Lazy LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(462));
    public static final Lazy LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(939));
    public static final Lazy LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(461));

    @Override // com.bytedance.android.livehostapi.business.multitask.IIndependentTaskManager
    public final boolean isMultiTaskServerConfigOpen() {
        Lazy lazy = LiveIndependentTaskConfig.LIZ;
        return ((Boolean) LiveIndependentTaskConfig.LIZ.getValue()).booleanValue();
    }

    @Override // com.bytedance.android.livehostapi.business.multitask.IIndependentTaskManager
    public final boolean getCurrentLocalSwitchStatus() {
        Object value = LJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return ((Keva) value).getBoolean("live_multi_task_independent_switch_status", true);
    }

    @Override // com.bytedance.android.livehostapi.business.multitask.IIndependentTaskManager
    public final boolean isMultiTaskOpen() {
        if (isMultiTaskServerConfigOpen() && ((Boolean) LJIIJ.getValue()).booleanValue() && !IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            return true;
        }
        return false;
    }

    @JvmStatic
    public static final void LIZ() {
        if (!LIZ.isMultiTaskOpen()) {
            LIZLLL("IndependentTaskManager", "register failed, switch is close");
            return;
        }
        C2269341DlJ c2269341DlJ = new C2269341DlJ();
        AppMonitor appMonitor = AppMonitor.INSTANCE;
        c2269341DlJ.LJ(appMonitor.isAppBackground(), true);
        appMonitor.getActivityCreatedOb().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS933S0100000_49(c2269341DlJ, 174), 233));
        appMonitor.getActivityStartedOb().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS933S0100000_49(c2269341DlJ, 175), 233));
        appMonitor.getActivityResumedOb().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS933S0100000_49(c2269341DlJ, 176), 233));
        appMonitor.getActivityPausedOb().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS933S0100000_49(c2269341DlJ, 177), 233));
        appMonitor.getActivityStoppedOb().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS933S0100000_49(c2269341DlJ, 178), 233));
        appMonitor.getActivityDestoryedOb().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS933S0100000_49(c2269341DlJ, 179), 233));
        appMonitor.getActivitySaveInstanceOb().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS933S0100000_49(c2269341DlJ, 180), 233));
        appMonitor.getAppEnterBackgroundOb().subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS933S0100000_49(c2269341DlJ, 181), 233));
        AccountProxyService.userService().addUserChangeListener(new IAccountUserService.IAccountUserChangeListener() { // from class: X.1DlH
            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final /* synthetic */ AccountListenerParam getListenerParam() {
                return IAccountUserService.IAccountUserChangeListener.CC.$default$getListenerParam(this);
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final String getListenerTag() {
                return "IndependentTaskManager";
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserInfoUpdate(User user, User newUser) {
                Intrinsics.checkNotNullParameter(newUser, "newUser");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogin(User user) {
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserLogout(User user) {
                Intrinsics.checkNotNullParameter(user, "user");
            }

            @Override // com.ss.android.ugc.aweme.account.service.IAccountUserService.IAccountUserChangeListener
            public final void onUserSwitched(User oldUser, User newUser) {
                Activity activity;
                InterfaceC2269331DlI interfaceC2269331DlI;
                Intrinsics.checkNotNullParameter(oldUser, "oldUser");
                Intrinsics.checkNotNullParameter(newUser, "newUser");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onUserSwitched ");
                IndependentTaskManager independentTaskManager = IndependentTaskManager.LIZ;
                WeakReference<Activity> weakReference = IndependentTaskManager.LIZLLL;
                ComponentCallbacks2 componentCallbacks2 = null;
                if (weakReference != null) {
                    activity = weakReference.get();
                } else {
                    activity = null;
                }
                sb.append(activity);
                IndependentTaskManager.LIZLLL("IndependentTaskManager", StringBuilderCache.release(sb));
                WeakReference<Activity> weakReference2 = IndependentTaskManager.LIZLLL;
                if (weakReference2 != null) {
                    componentCallbacks2 = (Activity) weakReference2.get();
                }
                if ((componentCallbacks2 instanceof InterfaceC2269331DlI) && (interfaceC2269331DlI = (InterfaceC2269331DlI) componentCallbacks2) != null) {
                    IndependentTaskManager.LIZLLL("IndependentTaskManager", "onUserSwitched so finish live container because is not same task");
                    interfaceC2269331DlI.LLLZZIL("onUserSwitched");
                }
            }
        });
    }

    @Override // com.bytedance.android.livehostapi.business.multitask.IIndependentTaskManager
    public final boolean isNewLiveActivity(Context context) {
        return context instanceof LivePlayShadowActivity;
    }

    @Override // com.bytedance.android.livehostapi.business.multitask.IIndependentTaskManager
    public final void setLocalSwitchStatus(boolean z) {
        Object value = LJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        ((Keva) value).storeBoolean("live_multi_task_independent_switch_status", z);
    }

    @JvmStatic
    public static final void LIZJ(String msg, Throwable e) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        Intrinsics.checkNotNullParameter(e, "e");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IndependentTaskManager");
        sb.append(", ");
        sb.append(msg);
        C1EWD.LIZLLL("IndependentTaskManager", StringBuilderCache.release(sb), e);
    }

    @JvmStatic
    public static final void LIZLLL(String tag, String msg) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(tag);
        sb.append(", ");
        sb.append(msg);
        C1EWD.LIZJ(4, "IndependentTaskManager", StringBuilderCache.release(sb));
    }

    @JvmStatic
    public static final boolean LIZIZ(Intent intent, String from) {
        boolean booleanExtra;
        boolean booleanExtra2;
        Intrinsics.checkNotNullParameter(from, "from");
        if (!LIZ.isMultiTaskOpen()) {
            return false;
        }
        if (intent != null) {
            booleanExtra = intent.getBooleanExtra("live_independent_task_click_model_flag", false);
            booleanExtra2 = intent.getBooleanExtra("live_start_from_normal_model_flag", false);
        } else {
            booleanExtra = false;
            booleanExtra2 = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isFromRecentClick clickTask:");
        sb.append(booleanExtra);
        sb.append(", normal: ");
        sb.append(booleanExtra2);
        sb.append(", from: ");
        sb.append(from);
        LIZLLL("IndependentTaskManager", StringBuilderCache.release(sb));
        if (!booleanExtra && booleanExtra2) {
            return false;
        }
        return true;
    }
}
