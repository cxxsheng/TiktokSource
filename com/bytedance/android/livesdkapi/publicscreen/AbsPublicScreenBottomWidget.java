package com.bytedance.android.livesdkapi.publicscreen;

import X.AbstractC1617620s5V;
import android.view.View;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public abstract class AbsPublicScreenBottomWidget extends AbstractC1617620s5V {
    public String a;
    public IPublicScreenBottomListener b;

    public abstract String getBusinessName();

    @Override // X.InterfaceC1447650nfM
    public abstract /* synthetic */ View getView();

    public void onInit() {
    }

    public final String getBiz() {
        return this.a;
    }

    public final IPublicScreenBottomListener getCallback() {
        return this.b;
    }

    public final void onInit(String str, IPublicScreenBottomListener callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.a = str;
        this.b = callback;
        onInit();
    }
}
