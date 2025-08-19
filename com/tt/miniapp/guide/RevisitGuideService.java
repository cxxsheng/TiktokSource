package com.tt.miniapp.guide;

import X.C2227361Bzn;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.bdp.appbase.BdpBaseApp;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.appbase.context.service.ContextService;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.tt.miniapp.guide.RevisitGuideConstant;
import com.tt.miniapphost.util.TimeMeter;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS878S0100000_47;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes43.dex */
public final class RevisitGuideService extends ContextService<BdpAppContext> {
    public static final Companion Companion = new Companion();
    public TimeMeter mOnActivityStartTime;
    public final Lazy revisitGuideHandlerV2$delegate;
    public final Lazy sideBarRevisitAnimGuideHandler$delegate;

    public static final class Companion {
    }

    public final TimeMeter getStartTime() {
        return this.mOnActivityStartTime;
    }

    public final void clearSnapshotBitmap() {
        getSideBarRevisitAnimGuideHandler().clearSnapshotBitmap();
    }

    public final void preSaveSnapshotBitmap() {
        getSideBarRevisitAnimGuideHandler().saveSnapshotBitmap();
    }

    public final void recordAdShow() {
        getRevisitGuideHandlerV2().updateShowAdTimes();
    }

    public final void recordCollectSuccess() {
        getRevisitGuideHandlerV2().updateCollectSuccess();
    }

    public final void recordPaySuccess() {
        getRevisitGuideHandlerV2().updatePaySuccessTimes();
    }

    public final void updateGuideCondition() {
        getRevisitGuideHandlerV2().updateGuideCondition();
    }

    private final RevisitGuideHandlerV2 getRevisitGuideHandlerV2() {
        return (RevisitGuideHandlerV2) this.revisitGuideHandlerV2$delegate.getValue();
    }

    private final SideBarRevisitAnimGuideHandler getSideBarRevisitAnimGuideHandler() {
        return (SideBarRevisitAnimGuideHandler) this.sideBarRevisitAnimGuideHandler$delegate.getValue();
    }

    public final void stopTime() {
        TimeMeter timeMeter = this.mOnActivityStartTime;
        if (timeMeter != null) {
            recordUseDuration(TimeMeter.stop(timeMeter));
        }
        this.mOnActivityStartTime = null;
    }

    public final void startTime() {
        if (this.mOnActivityStartTime == null) {
            this.mOnActivityStartTime = new TimeMeter();
        }
        TimeMeter timeMeter = this.mOnActivityStartTime;
        if (timeMeter != null) {
            timeMeter.start();
        }
    }

    public final void recordUseDuration(long j) {
        getRevisitGuideHandlerV2().updateUseDuration(j);
    }

    public final void recordUseMiniApp(boolean z) {
        getRevisitGuideHandlerV2().onLaunch(z);
        clearSnapshotBitmap();
    }

    public final boolean beforeCloseCheck(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        stopTime();
        if (DebugUtil.LIZIZ(BdpBaseApp.getApplication())) {
            return false;
        }
        return getRevisitGuideHandlerV2().shouldInterceptExit(runnable);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RevisitGuideService(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.revisitGuideHandlerV2$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 300));
        this.sideBarRevisitAnimGuideHandler$delegate = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS878S0100000_47(this, 301));
    }

    public final boolean tryShowSideBarRevisitAnimGuide(int i, String dialogName) {
        Intrinsics.checkNotNullParameter(dialogName, "dialogName");
        return getSideBarRevisitAnimGuideHandler().tryShowSideBarRevisitAnimGuide(i, dialogName);
    }

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void stateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        getRevisitGuideHandlerV2().stateChanged(source);
    }

    public final void uploadUseInfoAfterWindowClose(boolean z, String str, C2227361Bzn windowInfo) {
        Intrinsics.checkNotNullParameter(windowInfo, "windowInfo");
        getRevisitGuideHandlerV2().uploadUseInfo(z, str, 1, windowInfo);
        if (z) {
            String str2 = windowInfo.LIZ;
            if (str2 == null) {
                str2 = "";
            }
            tryShowSideBarRevisitAnimGuide(2, str2);
        }
    }

    public final void updateWindowInfo(String windowType, String imageUrl, String title, String subTitle, Function1<? super String, Unit> onSuccess, Function4<? super RevisitGuideConstant.UpdateWindowError, ? super String, ? super String, ? super String, Unit> onFail) {
        Intrinsics.checkNotNullParameter(windowType, "windowType");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(subTitle, "subTitle");
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onFail, "onFail");
        getRevisitGuideHandlerV2().updateWindowInfo(windowType, imageUrl, title, subTitle, onSuccess, onFail);
    }
}
