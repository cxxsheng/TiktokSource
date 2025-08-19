package com.bytedance.android.window.shop.home;

import X.C560030Lr4;
import X.C606080Nj9;
import X.C606820NkL;
import X.InterfaceC606680Nk7;
import com.bytedance.android.window.shop.home.tab.BaseTabViewModel;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS845S0100000_14;

/* loaded from: classes7.dex */
public abstract class BaseWindowTabViewModel extends BaseTabViewModel {
    public String e;
    public String f = GeckoXAdapter.INVALID_BUCKET_ID;
    public String g = "";
    public final C606820NkL h;
    public String i;
    public final Lazy j;
    public final C606080Nj9 k;
    public final C606080Nj9 l;

    /* renamed from: m, reason: collision with root package name */
    public final C560030Lr4<InterfaceC606680Nk7> f7325m;

    public abstract void dl1(String str);

    @Override // com.bytedance.android.ec.core.arch.viewmodel.BaseViewModel, com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel, androidx.lifecycle.ViewModel
    public void onCleared() {
        super.onCleared();
        C606080Nj9 c606080Nj9 = this.l;
        c606080Nj9.LIZIZ.clear();
        c606080Nj9.LIZ.clear();
        this.f7325m.a.clear();
    }

    public BaseWindowTabViewModel() {
        ConcurrentHashMap<Integer, C606820NkL> concurrentHashMap = C606820NkL.LIZIZ;
        this.h = C606820NkL.LIZJ;
        this.i = "";
        this.j = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 619));
        this.k = new C606080Nj9();
        this.l = new C606080Nj9();
        this.f7325m = new C560030Lr4<>();
    }
}
