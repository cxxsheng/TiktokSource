package com.bytedance.android.monitorV2.standard;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class ContainerType {
    public final String LIZ;
    public final WeakReference<View> LIZIZ;

    public final View getContainer() {
        return this.LIZIZ.get();
    }

    public ContainerType(View container, String type) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = new WeakReference<>(container);
    }
}
