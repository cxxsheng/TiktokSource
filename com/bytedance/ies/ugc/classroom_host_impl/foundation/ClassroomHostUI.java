package com.bytedance.ies.ugc.classroom_host_impl.foundation;

import X.C853520XTn;
import android.app.Activity;
import com.bytedance.classroom.hostapi.foundation.IHostUI;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class ClassroomHostUI implements IHostUI {
    @Override // com.bytedance.classroom.hostapi.foundation.IHostUI
    public void setStatusBarLightMode(Activity activity, boolean z) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C853520XTn.LJIIIZ(activity, z);
    }
}
