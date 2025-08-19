package com.ss.android.ugc.aweme.service;

import X.C1676560tcZ;
import X.InterfaceC1270100j2z;
import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.interfaces.IBootInfo;
import com.ss.android.ugc.aweme.interfaces.IConfigManager;
import com.ss.android.ugc.aweme.interfaces.IDeviceTypeInfo;
import com.ss.android.ugc.aweme.interfaces.IDexImageManager;
import com.ss.android.ugc.aweme.interfaces.IPreloadHelperFactory;
import com.ss.android.ugc.aweme.interfaces.IPushProcessLaunch;
import com.ss.android.ugc.aweme.interfaces.IRoutePageReportHelper;
import com.ss.android.ugc.aweme.lego.LegoTask;
import com.ss.android.ugc.aweme.tetris.BaseComponentGroup;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS325S0000000_27;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes21.dex */
public interface IPerfService {
    public static final Companion Companion = Companion.LIZ;

    /* renamed from: com.ss.android.ugc.aweme.service.IPerfService$-CC, reason: invalid class name */
    /* loaded from: classes3.dex */
    public final /* synthetic */ class CC {
        static {
            Companion companion = IPerfService.Companion;
        }

        @JvmStatic
        public static IPerfService get() {
            IPerfService.Companion.getClass();
            return Companion.LIZ();
        }
    }

    void addPageStackExtraData(Activity activity, String str, String str2);

    boolean checkPreloadValid(boolean z);

    IRoutePageReportHelper createOrGetRoutePageReport(String str, Activity activity);

    void emitEvent(C1676560tcZ c1676560tcZ);

    Executor getBDXPermissionRequestExecutor();

    IBootInfo getBootInfo();

    IConfigManager getConfigManger();

    Object getDetailPreloadTaskMatcher();

    IDeviceTypeInfo getDeviceTypeInfo();

    IDexImageManager getDexImageManager();

    LegoTask getFeedPreloadCheckTask();

    InterfaceC1270100j2z getLoadManager();

    BaseComponentGroup<? extends ViewModel> getMFOptimizeGroup();

    BaseComponentGroup<? extends ViewModel> getMPFPerfOptimizeGroup();

    LegoTask getOptFirstFrameTask();

    IPreloadHelperFactory getPreloadHelperFactory();

    IPushProcessLaunch getPushProcessLaunch();

    IRoutePageReportHelper getRoutePageReportHelper(String str, Activity activity);

    boolean hasAvailableLaunchCache();

    void imTrigger(int i);

    boolean isAppAttachCostOptEnable(Context context);

    boolean isLowDeviceOpt(int i);

    boolean isMainProcess();

    void markPreloadHit(boolean z);

    boolean newUserFirstLaunchOptEnable();

    Disposable observe(Consumer<C1676560tcZ> consumer);

    void preloadDeepLinkLaunchClasses();

    public static final class Companion {
        public static final /* synthetic */ Companion LIZ = new Companion();
        public static final Lazy<IPerfService> LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS325S0000000_27.get$arr$(1363));

        @JvmStatic
        public static IPerfService LIZ() {
            IPerfService value = LIZIZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-instance>(...)");
            return value;
        }
    }
}
