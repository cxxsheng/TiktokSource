package com.ss.android.ugc.aweme.goldbooster.taskpage;

import X.C1139270fdy;
import X.C1157360g79;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.widget.Toast;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.account.model.AccountListenerParam;
import com.ss.android.ugc.aweme.account.service.IAccountService;
import com.ss.android.ugc.aweme.commercialize.utils.AwemeAdRankUtilsKt;
import com.ss.android.ugc.aweme.experiment.TaskPagePreCreateExperiment;
import com.ss.android.ugc.aweme.experiment.TaskPagePreLoadExperiment;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.goldbooster_api.taskpage.ITaskPage;
import com.ss.android.ugc.aweme.nunki.NunkiDegradeV5ExpKt;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes19.dex */
public final class TaskPageOptimize implements IAccountService.ILoginOrLogoutListener {
    public static final TaskPageOptimize a = new TaskPageOptimize();
    public static final Lazy b = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(309));
    public static final Lazy c = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(308));
    public static boolean d;

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final /* synthetic */ AccountListenerParam getListenerParam() {
        return IAccountService.ILoginOrLogoutListener.CC.$default$getListenerParam(this);
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final String getListenerTag() {
        return "TaskPageOptimize";
    }

    public static void LIZ() throws Throwable {
        String strLIZLLL = C1139270fdy.LIZLLL(false, false, false);
        try {
            String queryParameter = Uri.parse(strLIZLLL).getQueryParameter("surl");
            if (!TextUtils.isEmpty(queryParameter)) {
                ALog.e("TaskPageOptimize", "realPreLoad tryForestPreload, surl=" + queryParameter + ' ');
                C1157360g79.LJ(queryParameter, new ArrayList());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.go.tas1.tas57", "realPreLoad", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("TaskPageOptimize", "realPreLoad Exception: " + e.getMessage());
        }
        d = true;
        ALog.d("TaskPageOptimize", "触发任务页的预加载" + strLIZLLL);
        if (AwemeAdRankUtilsKt.isLocalTest()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_toastShow_com_ss_android_ugc_aweme_lancet_DesignBugFixLancet_show(Toast.makeText(AppContextManager.INSTANCE.getApplicationContext(), "local_test:触发任务页的预加载" + strLIZLLL, 1));
        }
    }

    public static void LIZIZ(final View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (NunkiDegradeV5ExpKt.LIZ().getString("right_top_lucky_bag_location", null) != null) {
            ALog.i("TaskPageOptimize", "已经存储右上角位置数据");
        } else {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0flf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int[] iArr = new int[2];
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("右上角福袋位置：");
                    sb.append(iArr[0]);
                    sb.append('_');
                    sb.append(iArr[1]);
                    ALog.i("TaskPageOptimize", StringBuilderCache.release(sb));
                    Keva kevaLIZ = NunkiDegradeV5ExpKt.LIZ();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(iArr[0]);
                    sb2.append('_');
                    sb2.append(iArr[1]);
                    kevaLIZ.storeString("right_top_lucky_bag_location", StringBuilderCache.release(sb2));
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.account.service.IAccountService.ILoginOrLogoutListener
    public final void onAccountResult(int i, boolean z, int i2, User user) throws Throwable {
        if (i == 1 && z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("用户首次触发登陆成功后:: 登陆预渲染开关：");
            Lazy lazy = TaskPagePreCreateExperiment.LIZ;
            sb.append(((Boolean) lazy.getValue()).booleanValue());
            sb.append("登陆预加载开关：");
            Lazy lazy2 = TaskPagePreLoadExperiment.LIZ;
            sb.append(((Boolean) lazy2.getValue()).booleanValue());
            ALog.d("TaskPageOptimize", StringBuilderCache.release(sb));
            if (((Boolean) lazy.getValue()).booleanValue() || ((Boolean) lazy2.getValue()).booleanValue()) {
                Lazy lazy3 = c;
                if (((Keva) lazy3.getValue()).getBoolean("is_new_user", true)) {
                    ALog.d("TaskPageOptimize", "登陆成功触发任务页预渲染");
                    ((Keva) lazy3.getValue()).storeBoolean("is_new_user", false);
                    if (((Boolean) lazy2.getValue()).booleanValue()) {
                        ALog.d("TaskPageOptimize", "用户首次触发登陆成功后任务页预加载");
                        LIZ();
                        AccountProxyService.get().removeLoginOrLogoutListener(this);
                    }
                    if (((Boolean) lazy.getValue()).booleanValue()) {
                        ALog.d("TaskPageOptimize", "用户首次触发登陆成功后任务页预加载+预渲染");
                        LIZ();
                        ITaskPage taskPage = GoldBoosterDowngradeImpl.LIZ().getTaskPage();
                        if (taskPage != null) {
                            taskPage.preCreateMoneyGrowthFragment(true);
                        }
                        AccountProxyService.get().removeLoginOrLogoutListener(this);
                    }
                }
            }
        }
    }
}
