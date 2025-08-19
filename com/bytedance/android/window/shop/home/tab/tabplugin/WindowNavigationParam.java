package com.bytedance.android.window.shop.home.tab.tabplugin;

import X.C607310Nl8;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class WindowNavigationParam<T extends Serializable> implements Serializable {
    public static final C607310Nl8 Companion = new C607310Nl8();
    public static final WindowNavigationParam useLastParam = new WindowNavigationParam(null, true);
    public final T param;
    public final boolean useLast;

    public final T getParam() {
        return this.param;
    }

    public WindowNavigationParam(T t2, boolean z) {
        this.param = t2;
        this.useLast = z;
    }
}
