package com.bytedance.android.window.shop.repository.api;

import X.C607110Nko;
import X.InterfaceC607160Nkt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowProductTabRequestParam extends WindowTabRequestParam implements InterfaceC607160Nkt {
    public final /* synthetic */ C607110Nko $$delegate_0 = new C607110Nko();

    @Override // X.InterfaceC607160Nkt
    public String getClickedProducts() {
        return this.$$delegate_0.getClickedProducts();
    }

    @Override // X.InterfaceC607160Nkt
    public String getChildCategory() {
        return this.$$delegate_0.f;
    }

    @Override // X.InterfaceC607160Nkt
    public Integer getSort() {
        return this.$$delegate_0.b;
    }

    @Override // X.InterfaceC607160Nkt
    public Long getSortType() {
        return this.$$delegate_0.a;
    }

    @Override // X.InterfaceC607160Nkt
    public String getTargetCategory() {
        return this.$$delegate_0.d;
    }

    @Override // X.InterfaceC607160Nkt
    public String getTargetFilterType() {
        return this.$$delegate_0.c;
    }

    @Override // X.InterfaceC607160Nkt
    public String getTargetSubCategory() {
        return this.$$delegate_0.e;
    }

    public void setChildCategory(String str) {
        this.$$delegate_0.f = str;
    }

    public void setSort(Integer num) {
        this.$$delegate_0.b = num;
    }

    public void setSortType(Long l) {
        this.$$delegate_0.a = l;
    }

    public void setTargetCategory(String str) {
        this.$$delegate_0.d = str;
    }

    public void setTargetSubCategory(String str) {
        this.$$delegate_0.e = str;
    }

    public void setTargetFilterType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        C607110Nko c607110Nko = this.$$delegate_0;
        c607110Nko.getClass();
        c607110Nko.c = str;
    }
}
