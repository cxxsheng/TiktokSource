package com.ss.android.ugc.aweme.playlet.center.widget;

import com.bytedance.android.ug.legacy.api.desktopguide.DesktopAppManager;
import com.bytedance.android.ug.legacy.api.desktopguide.DesktopRequestData;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import io.reactivex.disposables.Disposable;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS127S0101000_25;
import kotlin.jvm.internal.ALambdaS582S0200000_4;

/* loaded from: classes19.dex */
public final class PlayletCenterAppWidgetGuideHolder {
    public final String LIZ = "playlet_center_page";
    public final String LIZIZ = "PlayletCenterAppWidgetGuideHolder";
    public Disposable LIZJ;

    public final void LIZIZ() {
        ALog.i(this.LIZIZ, "tryShowGuideReal: ");
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Default_");
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "empty";
        }
        sb.append(strTryGetDeviceId);
        sb.append('_');
        sb.append(System.currentTimeMillis());
        DesktopRequestData desktopRequestData = new DesktopRequestData("playlet_desktop_business", str, "none_guide", LiveAudienceAvatarConfig.DEFAULT, "0", StringBuilderCache.release(sb), null);
        DesktopAppManager.INSTANCE.getClass();
        DesktopAppManager.LJIIZILJ(true, desktopRequestData);
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [T, kotlin.Unit] */
    public final void LIZ(boolean z) {
        int iIntValue;
        if (z) {
            iIntValue = 5;
        } else {
            iIntValue = ((Number) PlayletCenterAppWidgetGuideStyle.LIZIZ.getValue()).intValue();
            if (iIntValue <= 0) {
                return;
            }
        }
        Disposable disposable = this.LIZJ;
        if (disposable != null) {
            disposable.dispose();
        }
        this.LIZJ = null;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        CallResult callResult = callScope.getCallResult();
        ALambdaS127S0101000_25 aLambdaS127S0101000_25 = new ALambdaS127S0101000_25(this, iIntValue, 0);
        ALog.i(this.LIZIZ, "checkCanShowDesktopGuide: ");
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Default_");
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "empty";
        }
        sb.append(strTryGetDeviceId);
        sb.append('_');
        sb.append(System.currentTimeMillis());
        DesktopRequestData desktopRequestData = new DesktopRequestData("playlet_desktop_business", str, "none_guide", LiveAudienceAvatarConfig.DEFAULT, "0", StringBuilderCache.release(sb), null);
        DesktopAppManager desktopAppManager = DesktopAppManager.INSTANCE;
        ALambdaS582S0200000_4 aLambdaS582S0200000_4 = new ALambdaS582S0200000_4(this, (PlayletCenterAppWidgetGuideHolder) aLambdaS127S0101000_25, (Function1<? super Boolean, Unit>) 7);
        desktopAppManager.getClass();
        DesktopAppManager.LIZ(desktopRequestData, null, true, null, aLambdaS582S0200000_4);
        ?? r1 = Unit.INSTANCE;
        callResult.value = r1;
        callScope.setHasMatched(true);
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = r1;
        }
        callScope.getCallResult();
    }
}
