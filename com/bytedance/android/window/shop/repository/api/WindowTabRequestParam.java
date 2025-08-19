package com.bytedance.android.window.shop.repository.api;

import X.C607770Nls;
import X.InterfaceC607050Nki;
import com.bytedance.android.window.shop.home.tab.tabplugin.TabNavigationParams;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public class WindowTabRequestParam implements Serializable, InterfaceC607050Nki {
    public final /* synthetic */ C607770Nls $$delegate_0 = new C607770Nls();

    public void fillWithNaviParams(TabNavigationParams naviParams) {
        Intrinsics.checkNotNullParameter(naviParams, "naviParams");
        this.$$delegate_0.fillWithNaviParams(naviParams);
    }

    @Override // X.InterfaceC607050Nki
    public String getCommonPassThroughParam() {
        return this.$$delegate_0.f;
    }

    @Override // X.InterfaceC607050Nki
    public String getEcExtra() {
        return this.$$delegate_0.l;
    }

    @Override // X.InterfaceC607050Nki
    public String getExtensionCardParam() {
        return this.$$delegate_0.g;
    }

    @Override // X.InterfaceC607050Nki
    public String getForceInsertInfo() {
        return this.$$delegate_0.j;
    }

    @Override // X.InterfaceC607050Nki
    public int getPageNum() {
        return this.$$delegate_0.c;
    }

    @Override // X.InterfaceC607050Nki
    public int getPageSize() {
        return this.$$delegate_0.d;
    }

    @Override // X.InterfaceC607050Nki
    public String getPassThroughApi() {
        return this.$$delegate_0.e;
    }

    @Override // X.InterfaceC607050Nki
    public String getPath() {
        return this.$$delegate_0.h;
    }

    @Override // X.InterfaceC607050Nki
    public String getSecAuthorId() {
        return this.$$delegate_0.a;
    }

    @Override // X.InterfaceC607050Nki
    public int getTabType() {
        return this.$$delegate_0.b;
    }

    @Override // X.InterfaceC607050Nki
    public Integer getUpgradeVersion() {
        return this.$$delegate_0.i;
    }

    @Override // X.InterfaceC607050Nki
    public boolean isFirstEnter() {
        return this.$$delegate_0.k;
    }

    @Override // X.InterfaceC607050Nki
    public int isPrefetch() {
        return this.$$delegate_0.f1884m;
    }

    @Override // X.InterfaceC607050Nki
    public void setCommonPassThroughParam(String str) {
        this.$$delegate_0.f = str;
    }

    public void setEcExtra(String str) {
        this.$$delegate_0.l = str;
    }

    @Override // X.InterfaceC607050Nki
    public void setExtensionCardParam(String str) {
        this.$$delegate_0.g = str;
    }

    @Override // X.InterfaceC607050Nki
    public void setFirstEnter(boolean z) {
        this.$$delegate_0.k = z;
    }

    @Override // X.InterfaceC607050Nki
    public void setForceInsertInfo(String str) {
        this.$$delegate_0.j = str;
    }

    @Override // X.InterfaceC607050Nki
    public void setPageNum(int i) {
        this.$$delegate_0.c = i;
    }

    public void setPageSize(int i) {
        this.$$delegate_0.d = i;
    }

    @Override // X.InterfaceC607050Nki
    public void setPassThroughApi(String str) {
        this.$$delegate_0.e = str;
    }

    @Override // X.InterfaceC607050Nki
    public void setPath(String str) {
        this.$$delegate_0.h = str;
    }

    public void setPrefetch(int i) {
        this.$$delegate_0.f1884m = i;
    }

    @Override // X.InterfaceC607050Nki
    public void setTabType(int i) {
        this.$$delegate_0.b = i;
    }

    @Override // X.InterfaceC607050Nki
    public void setSecAuthorId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        C607770Nls c607770Nls = this.$$delegate_0;
        c607770Nls.getClass();
        c607770Nls.a = str;
    }
}
