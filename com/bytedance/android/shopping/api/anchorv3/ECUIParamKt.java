package com.bytedance.android.shopping.api.anchorv3;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ECUIParamKt {
    public static final <T> T toObjectOrNull(String str, Class<T> classOfT) {
        Intrinsics.checkNotNullParameter(classOfT, "classOfT");
        try {
            return (T) new Gson().fromJson(str, (Class) classOfT);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.api.anc.ecu5", "tobornu", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }
}
