package com.bytedance.sweep.tools.model;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* loaded from: classes21.dex */
public final class ObjectsInfo {

    @SerializedName("activity")
    public long activityCount;

    @SerializedName("app_context")
    public long appContextCount;

    @SerializedName("asset")
    public int assetCount;

    @SerializedName("asset_manager")
    public int assetManagerCount;

    @SerializedName("death_binder")
    public int deathBinderCount;

    @SerializedName("fragment")
    public long fragmentCount;

    @SerializedName("leak_activity")
    public long leakActivityCount;

    @SerializedName("leak_fragment")
    public long leakFragmentCount;

    @SerializedName("leak_view")
    public long leakViewCount;

    @SerializedName("local_binder")
    public int localBinderCount;

    @SerializedName("parcel")
    public long parcelCount;

    @SerializedName("parcel_memory")
    public long parcelMemorySize;

    @SerializedName("proxy_binder")
    public int proxyBinderCount;

    @SerializedName("view")
    public long viewCount;

    @SerializedName("view_root_impl")
    public long viewRootImplCount;

    @SerializedName("webview")
    public long webViewCount;

    private Object[] getObjects() {
        return new Object[]{Long.valueOf(this.viewCount), Long.valueOf(this.leakViewCount), Long.valueOf(this.viewRootImplCount), Long.valueOf(this.appContextCount), Long.valueOf(this.webViewCount), Long.valueOf(this.activityCount), Long.valueOf(this.leakActivityCount), Long.valueOf(this.fragmentCount), Long.valueOf(this.leakFragmentCount), Integer.valueOf(this.assetCount), Integer.valueOf(this.assetManagerCount), Integer.valueOf(this.localBinderCount), Integer.valueOf(this.proxyBinderCount), Integer.valueOf(this.deathBinderCount), Long.valueOf(this.parcelCount), Long.valueOf(this.parcelMemorySize)};
    }

    public final ObjectsInfo copy(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, int i, int i2, int i3, int i4, int i5, long j10, long j11) {
        return new ObjectsInfo(j, j2, j3, j4, j5, j6, j7, j8, j9, i, i2, i3, i4, i5, j10, j11);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ObjectsInfo) {
            return CheckNpe.checkEqual(((ObjectsInfo) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("ObjectsInfo:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    public final long getActivityCount() {
        return this.activityCount;
    }

    public final long getAppContextCount() {
        return this.appContextCount;
    }

    public final int getAssetCount() {
        return this.assetCount;
    }

    public final int getAssetManagerCount() {
        return this.assetManagerCount;
    }

    public final int getDeathBinderCount() {
        return this.deathBinderCount;
    }

    public final long getFragmentCount() {
        return this.fragmentCount;
    }

    public final long getLeakActivityCount() {
        return this.leakActivityCount;
    }

    public final long getLeakFragmentCount() {
        return this.leakFragmentCount;
    }

    public final long getLeakViewCount() {
        return this.leakViewCount;
    }

    public final int getLocalBinderCount() {
        return this.localBinderCount;
    }

    public final long getParcelCount() {
        return this.parcelCount;
    }

    public final long getParcelMemorySize() {
        return this.parcelMemorySize;
    }

    public final int getProxyBinderCount() {
        return this.proxyBinderCount;
    }

    public final long getViewCount() {
        return this.viewCount;
    }

    public final long getViewRootImplCount() {
        return this.viewRootImplCount;
    }

    public final long getWebViewCount() {
        return this.webViewCount;
    }

    public ObjectsInfo() {
        this(-1L, -1L, -1L, -1L, -1L, -1L, -1L, -1L, -1L, -1, -1, -1, -1, -1, -1L, -1L);
    }

    public final void setActivityCount(long j) {
        this.activityCount = j;
    }

    public final void setAppContextCount(long j) {
        this.appContextCount = j;
    }

    public final void setAssetCount(int i) {
        this.assetCount = i;
    }

    public final void setAssetManagerCount(int i) {
        this.assetManagerCount = i;
    }

    public final void setDeathBinderCount(int i) {
        this.deathBinderCount = i;
    }

    public final void setFragmentCount(long j) {
        this.fragmentCount = j;
    }

    public final void setLeakActivityCount(long j) {
        this.leakActivityCount = j;
    }

    public final void setLeakFragmentCount(long j) {
        this.leakFragmentCount = j;
    }

    public final void setLeakViewCount(long j) {
        this.leakViewCount = j;
    }

    public final void setLocalBinderCount(int i) {
        this.localBinderCount = i;
    }

    public final void setParcelCount(long j) {
        this.parcelCount = j;
    }

    public final void setParcelMemorySize(long j) {
        this.parcelMemorySize = j;
    }

    public final void setProxyBinderCount(int i) {
        this.proxyBinderCount = i;
    }

    public final void setViewCount(long j) {
        this.viewCount = j;
    }

    public final void setViewRootImplCount(long j) {
        this.viewRootImplCount = j;
    }

    public final void setWebViewCount(long j) {
        this.webViewCount = j;
    }

    public ObjectsInfo(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, int i, int i2, int i3, int i4, int i5, long j10, long j11) {
        this.viewCount = j;
        this.leakViewCount = j2;
        this.viewRootImplCount = j3;
        this.appContextCount = j4;
        this.webViewCount = j5;
        this.activityCount = j6;
        this.leakActivityCount = j7;
        this.fragmentCount = j8;
        this.leakFragmentCount = j9;
        this.assetCount = i;
        this.assetManagerCount = i2;
        this.localBinderCount = i3;
        this.proxyBinderCount = i4;
        this.deathBinderCount = i5;
        this.parcelCount = j10;
        this.parcelMemorySize = j11;
    }
}
