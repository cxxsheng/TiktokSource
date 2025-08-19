package com.ss.android.ugc.aweme.videoquality.model;

import O.O;
import X.C622502Oe;
import X.C756600TfL;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* loaded from: classes49.dex */
public abstract class BaseVideoQualityParams {
    public abstract String getProcessorName();

    public abstract String getStrategyName();

    public abstract void setProcessorName(String str);

    public abstract void setStrategyName(String str);

    public final /* synthetic */ <T> void logInfo(KProperty<?> property, T t2, T t3) {
        String json;
        String json2 = "";
        Intrinsics.checkNotNullParameter(property, "property");
        String processorName = getProcessorName();
        String strategyName = getStrategyName();
        String name = property.getName();
        try {
            Intrinsics.reifiedOperationMarker(4, "T?");
            if (C622502Oe.LIZ(Object.class)) {
                json = String.valueOf(t2);
            } else {
                json = CukaieManifest.LJ().toJson(t2);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.vid11.mo.bas77", "li", "java/lang/Exception", ProfileManager.VERSION);
            C756600TfL.LIZJ(e.getMessage());
            json = "";
        }
        try {
            Intrinsics.reifiedOperationMarker(4, "T?");
            if (C622502Oe.LIZ(Object.class)) {
                json2 = String.valueOf(t3);
            } else {
                json2 = CukaieManifest.LJ().toJson(t3);
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.vid11.mo.bas77", "li", "java/lang/Exception", ProfileManager.VERSION);
            C756600TfL.LIZJ(e2.getMessage());
        }
        C756600TfL.LIZLLL(O.C("[", processorName, ':', strategyName, "], property: ", name, ", oldValue: ", json, ", newValue: ", json2));
    }
}
