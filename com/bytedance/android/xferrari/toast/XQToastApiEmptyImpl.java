package com.bytedance.android.xferrari.toast;

import android.app.Activity;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XQToastApiEmptyImpl implements IXQToastApi {
    @Override // com.bytedance.android.xferrari.toast.IXQToastApi
    public final void LIZ(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // com.bytedance.android.xferrari.toast.IXQToastApi
    public final IXQToast LIZIZ(Activity activity) {
        return null;
    }
}
