package com.bytedance.android.shopping.sameproduct.viewmodel;

import X.C0DE8;
import com.bytedance.jedi.arch.State;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SameProductState implements State {
    public final boolean hasMoreSameProduct;
    public final List<Object> headerList;
    public final boolean isMainProductApiError;
    public final boolean isMainProductLoading;
    public final boolean isProductListApiError;
    public final boolean isProductListLoading;
    public final boolean loadedProductListApi;
    public final List<C0DE8> sameProductList;

    private Object[] getObjects() {
        return new Object[]{this.headerList, this.sameProductList, Boolean.valueOf(this.isMainProductLoading), Boolean.valueOf(this.isProductListLoading), Boolean.valueOf(this.hasMoreSameProduct), Boolean.valueOf(this.isMainProductApiError), Boolean.valueOf(this.isProductListApiError), Boolean.valueOf(this.loadedProductListApi)};
    }

    public final SameProductState copy(List<? extends Object> headerList, List<C0DE8> sameProductList, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        Intrinsics.checkNotNullParameter(headerList, "headerList");
        Intrinsics.checkNotNullParameter(sameProductList, "sameProductList");
        return new SameProductState(headerList, sameProductList, z, z2, z3, z4, z5, z6);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SameProductState) {
            return CheckNpe.checkEqual(((SameProductState) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("SameProductState:%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final boolean getHasMoreSameProduct() {
        return this.hasMoreSameProduct;
    }

    public final List<Object> getHeaderList() {
        return this.headerList;
    }

    public final boolean getLoadedProductListApi() {
        return this.loadedProductListApi;
    }

    public final List<C0DE8> getSameProductList() {
        return this.sameProductList;
    }

    public final boolean isMainProductApiError() {
        return this.isMainProductApiError;
    }

    public final boolean isMainProductLoading() {
        return this.isMainProductLoading;
    }

    public final boolean isProductListApiError() {
        return this.isProductListApiError;
    }

    public final boolean isProductListLoading() {
        return this.isProductListLoading;
    }

    public SameProductState() {
        this(CollectionsKt__CollectionsKt.emptyList(), new ArrayList(), false, false, true, false, false, false);
    }

    public SameProductState(List<? extends Object> headerList, List<C0DE8> sameProductList, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        Intrinsics.checkNotNullParameter(headerList, "headerList");
        Intrinsics.checkNotNullParameter(sameProductList, "sameProductList");
        this.headerList = headerList;
        this.sameProductList = sameProductList;
        this.isMainProductLoading = z;
        this.isProductListLoading = z2;
        this.hasMoreSameProduct = z3;
        this.isMainProductApiError = z4;
        this.isProductListApiError = z5;
        this.loadedProductListApi = z6;
    }
}
