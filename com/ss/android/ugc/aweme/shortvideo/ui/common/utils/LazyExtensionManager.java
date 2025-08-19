package com.ss.android.ugc.aweme.shortvideo.ui.common.utils;

import android.os.Bundle;
import android.widget.LinearLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.extension.PublishExtensionManager;
import com.ss.android.ugc.aweme.services.composer.feature.publish.features.PublishExtensionConfig;
import com.ss.android.ugc.aweme.services.publish.AVPublishContentType;
import com.ss.android.ugc.aweme.services.publish.ExtensionMisc;
import com.ss.android.ugc.aweme.services.publish.IAVPublishExtension;
import com.ss.android.ugc.aweme.services.publish.PublishOutput;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS849S0100000_18;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class LazyExtensionManager {
    public final AVPublishContentType LIZ;
    public final PublishExtensionConfig LIZIZ;
    public final Lazy LIZJ;

    public final PublishExtensionManager LIZ() {
        return (PublishExtensionManager) this.LIZJ.getValue();
    }

    public final void LIZJ() {
        Object objCreateFailure;
        try {
            if (LIZ().LIZJ) {
                LIZ().LJ();
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.ut.laz", "odes", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
    }

    public LazyExtensionManager(AVPublishContentType contentType, PublishExtensionConfig publishExtensionConfig) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        this.LIZ = contentType;
        this.LIZIZ = publishExtensionConfig;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS849S0100000_18(this, 288));
    }

    public final void LIZIZ(PublishExtensionComponent component, LinearLayout extensionWidgetContainer, Bundle bundle, PublishOutput publishOutput, ExtensionMisc extensionMisc, IAVPublishExtension.Callback callback) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(extensionWidgetContainer, "extensionWidgetContainer");
        Intrinsics.checkNotNullParameter(publishOutput, "publishOutput");
        Intrinsics.checkNotNullParameter(extensionMisc, "extensionMisc");
        Intrinsics.checkNotNullParameter(callback, "callback");
        try {
            if (!LIZ().LIZJ) {
                LIZ().LIZJ(component, extensionWidgetContainer, bundle, publishOutput, extensionMisc, callback);
            }
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.sho.ui.com.ut.laz", "infext5", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
    }
}
