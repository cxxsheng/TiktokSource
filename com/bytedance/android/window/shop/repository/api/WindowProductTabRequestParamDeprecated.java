package com.bytedance.android.window.shop.repository.api;

import X.C607110Nko;
import X.C607310Nl8;
import X.InterfaceC607160Nkt;
import com.bytedance.android.window.shop.home.tab.tabplugin.TabNavigationParams;
import com.bytedance.android.window.shop.home.tab.tabplugin.WindowNavigationParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class WindowProductTabRequestParamDeprecated extends WindowTabRequestParam implements InterfaceC607160Nkt {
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

    @Override // com.bytedance.android.window.shop.repository.api.WindowTabRequestParam, X.InterfaceC607050Nki
    public void fillWithNaviParams(TabNavigationParams naviParams) {
        String str;
        Intrinsics.checkNotNullParameter(naviParams, "naviParams");
        super.fillWithNaviParams(naviParams);
        WindowNavigationParam<String> forceInsertInfo = naviParams.getForceInsertInfo();
        String str2 = null;
        if (forceInsertInfo != null) {
            C607310Nl8 c607310Nl8 = WindowNavigationParam.Companion;
            String forceInsertInfo2 = getForceInsertInfo();
            c607310Nl8.getClass();
            str = (String) C607310Nl8.LIZ(forceInsertInfo, forceInsertInfo2);
        } else {
            str = null;
        }
        setForceInsertInfo(str);
        WindowNavigationParam<String> categoryId = naviParams.getCategoryId();
        if (categoryId != null) {
            C607310Nl8 c607310Nl82 = WindowNavigationParam.Companion;
            String targetCategory = getTargetCategory();
            c607310Nl82.getClass();
            str2 = (String) C607310Nl8.LIZ(categoryId, targetCategory);
        }
        setTargetCategory(str2);
        if (naviParams.getSortType() != null) {
            setSortType(naviParams.getSortType());
        }
    }
}
