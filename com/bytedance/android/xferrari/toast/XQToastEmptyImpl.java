package com.bytedance.android.xferrari.toast;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class XQToastEmptyImpl implements IXQToast {
    @Override // com.bytedance.android.xferrari.toast.IXQToast
    public final void LIZ(String text, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // com.bytedance.android.xferrari.toast.IXQToast
    public final void LIZIZ(Integer num, String text, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // com.bytedance.android.xferrari.toast.IXQToast
    public final void LIZJ() {
    }

    @Override // com.bytedance.android.xferrari.toast.IXQToast
    public final void LIZLLL(String text, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
    }

    @Override // com.bytedance.android.xferrari.toast.IXQToast
    public final void onDestory() {
    }
}
