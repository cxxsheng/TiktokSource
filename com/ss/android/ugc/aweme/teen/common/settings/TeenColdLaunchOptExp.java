package com.ss.android.ugc.aweme.teen.common.settings;

import bolts.Task;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.TeenModeServiceProxy;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

@ABKey(preciseExperiment = true, value = "teen_launch_opt")
/* loaded from: classes.dex */
public final class TeenColdLaunchOptExp {
    public static final TeenColdLaunchOptExp INSTANCE = new TeenColdLaunchOptExp();
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy((TeenColdLaunchOptExp$enable$2) new Function0<Boolean>() { // from class: com.ss.android.ugc.aweme.teen.common.settings.TeenColdLaunchOptExp$enable$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Boolean invoke() {
            boolean z = false;
            if (TeenModeServiceProxy.INSTANCE.isTeenModeON() && ABManager.getInstance().getIntValue(true, "teen_launch_opt", 31744, 0) != 0) {
                z = true;
            }
            return Boolean.valueOf(z);
        }
    });

    public final boolean getEnable() {
        return ((Boolean) LIZ.getValue()).booleanValue();
    }

    public final void LIZ(final Function0<Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (getEnable()) {
            Intrinsics.checkNotNullExpressionValue(Task.call(new Callable() { // from class: X.01Ta
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return callback.invoke();
                }
            }, ThreadPoolHelper.getIOExecutor()), "call(...)");
        } else {
            callback.invoke();
        }
    }
}
