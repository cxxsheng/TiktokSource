package com.bytedance.android.window.shop.home.tab;

import X.C606760NkF;
import X.C606820NkL;
import X.C611000Nr5;
import X.InterfaceC607170Nku;
import com.bytedance.android.window.shop.home.tab.common.TabTypeRequestParamKey;
import com.bytedance.android.window.shop.home.tab.tabplugin.WindowNavigationParam;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS237S0300000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowTabViewModelDeprecated extends BaseTabViewModel {
    public Long e;
    public Boolean f;
    public String g;
    public String h;
    public C611000Nr5 i;
    public TabTypeRequestParamKey j;
    public C606820NkL k;
    public C606760NkF l;

    @Override // com.bytedance.android.window.shop.home.tab.BaseTabViewModel
    public final void al1() {
        this.l.LJ();
    }

    public WindowTabViewModelDeprecated() {
        ConcurrentHashMap<Integer, C606820NkL> concurrentHashMap = C606820NkL.LIZIZ;
        C606820NkL c606820NkL = C606820NkL.LIZJ;
        this.j = new TabTypeRequestParamKey(c606820NkL.LIZ);
        this.k = c606820NkL;
        C606760NkF c606760NkF = new C606760NkF();
        c606760NkF.LIZ(Yk1());
        this.l = c606760NkF;
    }

    public final void dl1(Long l, Boolean bool, String str, WindowLayoutType layoutType, WindowNavigationParam<String> windowNavigationParam) {
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        if (l != null) {
            this.e = l;
        }
        if (bool != null) {
            this.f = bool;
        }
        if (str != null) {
            this.g = str;
        }
        this.l.LIZIZ();
        C606760NkF c606760NkF = this.l;
        InterfaceC607170Nku interfaceC607170Nku = c606760NkF.c;
        c606760NkF.c = null;
        String str2 = c606760NkF.a;
        String str3 = c606760NkF.b;
        C606760NkF c606760NkF2 = new C606760NkF();
        c606760NkF2.a = str2;
        c606760NkF2.b = str3;
        c606760NkF2.c = interfaceC607170Nku;
        c606760NkF2.LIZLLL(this.j, new ALambdaS237S0300000_14(this, (WindowTabViewModelDeprecated) layoutType, (WindowLayoutType) windowNavigationParam, (WindowNavigationParam<String>) 49));
        c606760NkF2.LIZ(Yk1());
        this.l = c606760NkF2;
        al1();
    }
}
