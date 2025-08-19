package com.ss.android.ugc.aweme.pad_impl.common;

import X.C0IIG;
import X.C1024200ceN;
import X.C109X;
import X.C20577115Xa;
import X.C21561419Jp;
import X.InterfaceC21561519Jq;
import android.R;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Point;
import android.view.View;
import android.view.Window;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.OpenResultCallback;
import com.bytedance.router.SmartRoute;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.base.utils.KeyboardUtils;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonService;
import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_api.experiment.ContinuedBroadcastGuideExperiment;
import com.ss.android.ugc.aweme.pad_api.experiment.DisableContinuedBroadcastSettings;
import com.ss.android.ugc.aweme.pad_api.experiment.PadDeviceScanExperiment;
import com.ss.android.ugc.aweme.pad_impl.experiment.IsDYPadMultiAppsExperiment;
import com.ss.android.ugc.aweme.pad_impl.experiment.IsHSPadMultiAppsExperiment;
import com.ss.android.ugc.aweme.pad_impl.experiment.LargeScreenBlackListExperiment;
import com.ss.android.ugc.aweme.pad_impl.experiment.LargeScreenWhiteListExperiment;
import com.ss.android.ugc.aweme.pad_impl.experiment.MultiTabUpdateExperiment;
import com.ss.android.ugc.aweme.pad_impl.experiment.PadExecuteOperationInDYPadModeExperiment;
import com.ss.android.ugc.aweme.pad_impl.fold.utils.FoldUtils;
import com.ss.android.ugc.aweme.pad_impl.homepage.PadMainPageComponent;
import com.ss.android.ugc.aweme.pad_impl.init.PadBootFinishTask;
import com.ss.android.ugc.aweme.pad_impl.init.PadIdleTask;
import com.ss.android.ugc.aweme.pad_impl.init.PadInitTask;
import com.ss.android.ugc.aweme.pad_impl.landing_task.PadLandingTaskHelper;
import com.ss.android.ugc.aweme.pad_impl.utils.PadIdentifyUtils;
import com.ss.android.ugc.aweme.pad_impl.utils.PadUiUtil;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import java.util.ArrayList;
import java.util.Calendar;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS111S0201000_19;
import kotlin.jvm.internal.ALambdaS187S0101000_44;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

/* loaded from: classes40.dex */
public final class PadCommonServiceImpl implements IPadCommonService {
    public static final /* synthetic */ KProperty<Object>[] LIZLLL;
    public static volatile PadCommonServiceImpl LJ;
    public final C1024200ceN LIZ = new C1024200ceN(14, "pad_app_last_boot_start_time", (String) null, false);
    public Boolean LIZIZ;
    public int LIZJ;

    public static PadCommonServiceImpl LIZLLL() {
        if (LJ == null) {
            synchronized (PadCommonServiceImpl.class) {
                if (LJ == null) {
                    LJ = new PadCommonServiceImpl();
                }
            }
        }
        return LJ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final int LJIIJ() {
        return 600;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final boolean LJJIII() {
        return true;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final int LJJII() {
        return this.LIZJ;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final LegoTask LIZ() {
        return new PadInitTask();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final boolean LJIIL() {
        return PadIdentifyUtils.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final void LJIILL() {
        PadLandingTaskHelper.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final LegoTask LJIILLIIL() {
        return new PadBootFinishTask();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final Object LJIJ() {
        return new PadMainPageComponent();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final LegoTask LJJIIZI() {
        return new PadIdleTask();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final int LJJIJ() {
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        return 4;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final boolean isPad() {
        return C0IIG.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final boolean LIZIZ() {
        Lazy lazy = PadUiUtil.LIZ;
        return PadUiUtil.LIZJ(AppContextManager.INSTANCE.getApplicationContext());
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final boolean LJIIZILJ() {
        if (!C0IIG.LIZ() && !FoldUtils.LJI()) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final int LJJIIJZLJL() {
        Lazy lazy = PadUiUtil.LIZ;
        AppContextManager.INSTANCE.getApplicationContext();
        return PadUiUtil.LIZIZ() ? 1 : 0;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final boolean LJJIJIIJIL() {
        Lazy lazy = MultiTabUpdateExperiment.LIZ;
        return ((Boolean) MultiTabUpdateExperiment.LIZ.getValue()).booleanValue();
    }

    static {
        MutablePropertyReference1Impl mutablePropertyReference1Impl = new MutablePropertyReference1Impl(PadCommonServiceImpl.class, "lastBootTime", "getLastBootTime()J", 0);
        Reflection.mutableProperty1(mutablePropertyReference1Impl);
        LIZLLL = new KProperty[]{mutablePropertyReference1Impl};
    }

    public static IPadCommonService LIZJ() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPadCommonService.class, false);
        if (serviceFromMap != null) {
            return (IPadCommonService) serviceFromMap;
        }
        return LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    @Deprecated(message = "抖音特有判断请通过实验配置，便于后续功能快速迁移", replaceWith = @ReplaceWith(expression = "IPadCommonServiceDelegate.isPad()", imports = {"com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate"}))
    public final boolean LJII() {
        if (!C0IIG.LIZ() || ((Number) IsDYPadMultiAppsExperiment.LIZ.getValue()).intValue() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final boolean LJIILIIL() {
        if (this.LIZIZ == null) {
            LJ();
        }
        Boolean bool = this.LIZIZ;
        if (bool != null) {
            return bool.booleanValue();
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    @Deprecated(message = "火山特有判断请通过实验配置，便于后续功能快速迁移", replaceWith = @ReplaceWith(expression = "IPadCommonServiceDelegate.isPad()", imports = {"com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate"}))
    public final boolean LJIILJJIL() {
        if (!C0IIG.LIZ() || ((Number) IsHSPadMultiAppsExperiment.LIZ.getValue()).intValue() != 1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final void LJJ() {
        if (C0IIG.LIZ()) {
            C109X.LIZ("PadCommonServiceImpl", "in pad mode,dismissSoftKeyBoard");
            Lazy lazy = PadUiUtil.LIZ;
            ThreadUtils.LIZJ(100L, new Runnable() { // from class: X.04qV
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Window window;
                    View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                    Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                    if (currentActivity != null && (window = currentActivity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                        KeyboardUtils.dismissKeyboard(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
                    }
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final boolean isInPadLandscapeMode() {
        if (C0IIG.LIZ()) {
            Lazy lazy = PadUiUtil.LIZ;
            if (PadUiUtil.LIZJ(AppContextManager.INSTANCE.getApplicationContext())) {
                return true;
            }
            return false;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final boolean LJFF() {
        if (((Boolean) LargeScreenWhiteListExperiment.LIZ.getValue()).booleanValue()) {
            return true;
        }
        if (((Boolean) LargeScreenBlackListExperiment.LIZ.getValue()).booleanValue()) {
            return false;
        }
        if (C0IIG.LIZ() || (FoldUtils.LJI() && FoldUtils.LIZLLL() != 2)) {
            return true;
        }
        return false;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final void LJJIIZ() {
        C20577115Xa c20577115Xa;
        if (ContinuedBroadcastGuideExperiment.LIZJ() || ((c20577115Xa = (C20577115Xa) PadDeviceScanExperiment.LIZJ.getValue()) != null && c20577115Xa.LIZ() == 1 && !((Boolean) DisableContinuedBroadcastSettings.LIZ.getValue()).booleanValue() && !IPadCommonServiceDelegate.INSTANCE.isPad())) {
            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new PadCommonServiceImpl$initBootFinish$1(null), 2, null);
        }
        LJ();
    }

    public final void LJ() {
        boolean z;
        this.LIZIZ = Boolean.FALSE;
        C1024200ceN c1024200ceN = this.LIZ;
        KProperty<?>[] kPropertyArr = LIZLLL;
        long jLIZ = c1024200ceN.LIZ(this, kPropertyArr[0]);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("lastBootTime=");
        sb.append(this.LIZ.LIZ(this, kPropertyArr[0]));
        sb.append(", ");
        sb.append(System.currentTimeMillis());
        ALog.i("PadCommonServiceImpl", StringBuilderCache.release(sb));
        if (System.currentTimeMillis() - jLIZ >= 86400000) {
            ALog.i("PadCommonServiceImpl", "isFirstLaunchToday");
            this.LIZIZ = Boolean.TRUE;
        } else {
            Calendar calendar = Calendar.getInstance();
            calendar.setTimeInMillis(jLIZ);
            Calendar calendar2 = Calendar.getInstance();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("lastBootTime=");
            sb2.append(calendar.get(5));
            sb2.append(", ");
            sb2.append(calendar2.get(5));
            ALog.i("PadCommonServiceImpl", StringBuilderCache.release(sb2));
            if (calendar.get(5) != calendar2.get(5)) {
                z = true;
            } else {
                z = false;
            }
            this.LIZIZ = Boolean.valueOf(z);
        }
        ALog.i("PadCommonServiceImpl", "isFirstLaunchToday=" + this.LIZIZ);
        this.LIZ.LIZIZ(this, kPropertyArr[0], System.currentTimeMillis());
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final void LJIIIZ(int i) {
        this.LIZJ = i;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final void executeOperationInPadMode(Function0<Unit> operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (C0IIG.LIZ()) {
            operation.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final void LJIIIIZZ(Function0<Unit> operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        if (C0IIG.LIZ() && PadExecuteOperationInDYPadModeExperiment.LIZ()) {
            operation.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final void LJIIJJI(InterfaceC21561519Jq orientationChangeListener) {
        Intrinsics.checkNotNullParameter(orientationChangeListener, "orientationChangeListener");
        if (C0IIG.LIZ()) {
            C21561419Jp.LIZIZ.remove(orientationChangeListener);
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final void LJIJJ(InterfaceC21561519Jq orientationChangeListener) {
        Intrinsics.checkNotNullParameter(orientationChangeListener, "orientationChangeListener");
        if (C0IIG.LIZ()) {
            ArrayList<InterfaceC21561519Jq> arrayList = C21561419Jp.LIZIZ;
            if (!arrayList.contains(orientationChangeListener)) {
                arrayList.add(orientationChangeListener);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final String LJJI(Activity activity) {
        DuxWindowAdaptManager.INSTANCE.getClass();
        int iLJIIL = DuxWindowAdaptManager.LJIIL(activity);
        if (iLJIIL != 1) {
            if (iLJIIL != 2) {
                if (iLJIIL != 3) {
                    return "";
                }
                return "floating";
            }
            return "split_screen";
        }
        if (FoldUtils.LJI()) {
            if (activity == null) {
                activity = ActivityStack.getTopActivity();
            }
            Intrinsics.checkNotNull(activity);
            int iLIZJ = FoldUtils.LIZJ(activity);
            if (iLIZJ != 3 && iLIZJ != 4) {
                return "fold_screen";
            }
            return "full_screen";
        }
        return "full_screen";
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final int LJIJI(Context context) {
        WindowInsetsCompat rootWindowInsets;
        Insets insets;
        Integer numValueOf;
        Intrinsics.checkNotNullParameter(context, "context");
        Ref.IntRef intRef = new Ref.IntRef();
        int statusBarHeight = UIUtils.getStatusBarHeight(context);
        if (IPadCommonServiceDelegate.INSTANCE.isPad()) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            if (DuxWindowAdaptManager.LJIILL()) {
                if (DuxWindowAdaptManager.LJIILJJIL()) {
                    View viewFindViewById = ActivityStack.getTopActivity().findViewById(R.id.content);
                    statusBarHeight = (viewFindViewById == null || (rootWindowInsets = ViewCompat.getRootWindowInsets(viewFindViewById)) == null || (insets = rootWindowInsets.getInsets(WindowInsetsCompat.Type.statusBars())) == null || (numValueOf = Integer.valueOf(insets.top)) == null) ? 0 : numValueOf.intValue();
                } else {
                    DuxWindowAdaptManager.LJIIZILJ();
                }
            }
            intRef.element = statusBarHeight;
        } else {
            intRef.element = statusBarHeight;
        }
        return intRef.element;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final <T> T LJJIFFI(Function0<? extends T> phoneOperation, Function0<? extends T> padOperation) {
        Intrinsics.checkNotNullParameter(phoneOperation, "phoneOperation");
        Intrinsics.checkNotNullParameter(padOperation, "padOperation");
        if (C0IIG.LIZ()) {
            return padOperation.invoke();
        }
        return phoneOperation.invoke();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final <T> T LJJIIJ(Function0<? extends T> phoneOperation, Function0<? extends T> padOperation) {
        Intrinsics.checkNotNullParameter(phoneOperation, "phoneOperation");
        Intrinsics.checkNotNullParameter(padOperation, "padOperation");
        if (C0IIG.LIZ() && PadExecuteOperationInDYPadModeExperiment.LIZ()) {
            return padOperation.invoke();
        }
        return phoneOperation.invoke();
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final void LJJIJIIJI(Function0<Unit> phoneOperation, Function0<Unit> padOperation) {
        Intrinsics.checkNotNullParameter(phoneOperation, "phoneOperation");
        Intrinsics.checkNotNullParameter(padOperation, "padOperation");
        if (C0IIG.LIZ() && PadExecuteOperationInDYPadModeExperiment.LIZ()) {
            padOperation.invoke();
        } else {
            phoneOperation.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final void executeOperationInDifferentMode(Function0<Unit> phoneOperation, Function0<Unit> padOperation) {
        Intrinsics.checkNotNullParameter(phoneOperation, "phoneOperation");
        Intrinsics.checkNotNullParameter(padOperation, "padOperation");
        if (C0IIG.LIZ()) {
            padOperation.invoke();
        } else {
            phoneOperation.invoke();
        }
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final void setOrientationForBehind(Activity activity, Configuration configuration) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        int iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation(activity);
        executeOperationInDifferentMode(new ALambdaS111S0201000_19(configuration, iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation, activity, 7), new ALambdaS187S0101000_44(iCom_ss_android_ugc_aweme_lancet_ipc_OrientationLancet_getRequestedOrientation, activity, 7));
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final int LJIL(int i, Context context) {
        if (C0IIG.LIZ()) {
            int screenWidth = UIUtils.getScreenWidth(context);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("in pad mode,screenWidth = ");
            sb.append(screenWidth);
            sb.append(",normalWidth = ");
            sb.append(i);
            C109X.LIZ("PadCommonServiceImpl", StringBuilderCache.release(sb));
            return screenWidth;
        }
        return i;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final Point getScreenSize(Context context, Point layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        if (C0IIG.LIZ()) {
            C109X.LIZ("PadCommonServiceImpl", "in pad mode,getScreenSize again");
            if (context != null) {
                ScreenUtils.initScreenSize(context);
                layoutParams.x = ScreenUtils.getScreenWidth(context);
                layoutParams.y = ScreenUtils.getScreenHeight(context);
            } else {
                C109X.LJ("PadCommonServiceImpl", "context is null !!");
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("screenSize : width = ");
        sb.append(layoutParams.x);
        sb.append(",height = ");
        sb.append(layoutParams.y);
        C109X.LIZ("PadCommonServiceImpl", StringBuilderCache.release(sb));
        return layoutParams;
    }

    @Override // com.ss.android.ugc.aweme.pad_api.common.IPadCommonService
    public final void LJIJJLI(String str, SmartRoute smartRoute, OpenResultCallback openResultCallback) {
        Intrinsics.checkNotNullParameter(smartRoute, "smartRoute");
        C0IIG.LIZIZ("pad_navigation", "recently_watch_history", str, smartRoute, openResultCallback);
    }
}
