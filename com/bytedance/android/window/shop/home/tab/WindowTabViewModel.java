package com.bytedance.android.window.shop.home.tab;

import X.C606750NkE;
import X.InterfaceC607170Nku;
import com.bytedance.android.window.shop.home.BaseWindowTabViewModel;
import com.bytedance.android.window.shop.home.tab.common.CategoryRequestParamKey;
import com.bytedance.android.window.shop.home.tab.tabplugin.WindowNavigationParam;
import com.bytedance.android.window.shop.repository.tab.entity.WindowLayoutType;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.ALambdaS27S0500000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowTabViewModel extends BaseWindowTabViewModel {
    public Long n;
    public Boolean o;
    public String p;
    public Integer q;
    public final CompositeDisposable r = new CompositeDisposable();
    public C606750NkE s;

    /* renamed from: t, reason: collision with root package name */
    public long f7337t;

    @Override // com.bytedance.android.window.shop.home.tab.BaseTabViewModel
    public final void al1() {
        this.s.LJ();
    }

    @Override // com.bytedance.android.window.shop.home.BaseWindowTabViewModel, com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel, com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public final void onCleared() {
        super.onCleared();
        this.r.clear();
    }

    public WindowTabViewModel() {
        C606750NkE c606750NkE = new C606750NkE();
        c606750NkE.LIZ(Yk1());
        this.s = c606750NkE;
        new ConcurrentHashMap();
    }

    @Override // com.bytedance.android.window.shop.home.BaseWindowTabViewModel
    public final void dl1(String categoryId) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        this.f = categoryId;
        this.s.LIZLLL(new CategoryRequestParamKey(categoryId, this.q), null);
    }

    public final void el1(Integer num, String categoryId) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        this.q = num;
        if (num == null) {
            dl1(categoryId);
        } else {
            this.f = categoryId;
            this.s.LIZLLL(new CategoryRequestParamKey(categoryId, num), null);
        }
    }

    public final void fl1(Long l, Boolean bool, String str, WindowLayoutType layoutType, WindowNavigationParam<String> windowNavigationParam) {
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        this.n = l;
        this.o = bool;
        if (str == null) {
            str = "";
        }
        this.g = str;
        this.s.LIZIZ();
        C606750NkE c606750NkE = this.s;
        InterfaceC607170Nku interfaceC607170Nku = c606750NkE.c;
        c606750NkE.c = null;
        String str2 = c606750NkE.a;
        String str3 = c606750NkE.b;
        C606750NkE c606750NkE2 = new C606750NkE();
        c606750NkE2.a = str2;
        c606750NkE2.b = str3;
        c606750NkE2.c = interfaceC607170Nku;
        c606750NkE2.LIZLLL(new CategoryRequestParamKey(this.f, this.q), new ALambdaS27S0500000_14(this, (WindowTabViewModel) l, (Long) bool, (Boolean) layoutType, (WindowLayoutType) windowNavigationParam, (WindowNavigationParam<String>) 2));
        c606750NkE2.LIZ(Yk1());
        this.s = c606750NkE2;
        al1();
    }
}
