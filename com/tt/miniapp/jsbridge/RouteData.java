package com.tt.miniapp.jsbridge;

import com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class RouteData {
    public final String containerId;
    public final long eventTs;
    public final boolean needLineUp;
    public final String pageUrl;
    public final Lazy path$delegate;
    public final RenderType renderType;
    public final int renderViewId;
    public final String routeId;
    public final String routeType;

    public final int component1() {
        return this.renderViewId;
    }

    public final String component2() {
        return this.pageUrl;
    }

    public final String component3() {
        return this.routeType;
    }

    public final RenderType component4() {
        return this.renderType;
    }

    public final String component5() {
        return this.routeId;
    }

    public final boolean component6() {
        return this.needLineUp;
    }

    public final long component7() {
        return this.eventTs;
    }

    public final String component8() {
        return this.containerId;
    }

    public final RouteData copy(int i, String pageUrl, String routeType, RenderType renderType, String routeId, boolean z, long j, String str) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(routeType, "routeType");
        Intrinsics.checkNotNullParameter(renderType, "renderType");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        return new RouteData(i, pageUrl, routeType, renderType, routeId, z, j, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RouteData)) {
            return false;
        }
        RouteData routeData = (RouteData) obj;
        return this.renderViewId == routeData.renderViewId && Intrinsics.areEqual(this.pageUrl, routeData.pageUrl) && Intrinsics.areEqual(this.routeType, routeData.routeType) && this.renderType == routeData.renderType && Intrinsics.areEqual(this.routeId, routeData.routeId) && this.needLineUp == routeData.needLineUp && this.eventTs == routeData.eventTs && Intrinsics.areEqual(this.containerId, routeData.containerId);
    }

    public int hashCode() {
        int iHashCode = ((((((((this.renderViewId * 31) + this.pageUrl.hashCode()) * 31) + this.routeType.hashCode()) * 31) + this.renderType.hashCode()) * 31) + this.routeId.hashCode()) * 31;
        int i = this.needLineUp ? 1231 : 1237;
        long j = this.eventTs;
        int i2 = (((iHashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str = this.containerId;
        return i2 + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RouteData(renderViewId=");
        sb.append(this.renderViewId);
        sb.append(", pageUrl=");
        sb.append(this.pageUrl);
        sb.append(", routeType=");
        sb.append(this.routeType);
        sb.append(", renderType=");
        sb.append(this.renderType);
        sb.append(", routeId=");
        sb.append(this.routeId);
        sb.append(", needLineUp=");
        sb.append(this.needLineUp);
        sb.append(", eventTs=");
        sb.append(this.eventTs);
        sb.append(", containerId=");
        sb.append(this.containerId);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getPath() {
        return (String) this.path$delegate.getValue();
    }

    public RouteData(int i, String pageUrl, String routeType, RenderType renderType, String routeId, boolean z, long j, String str) {
        Intrinsics.checkNotNullParameter(pageUrl, "pageUrl");
        Intrinsics.checkNotNullParameter(routeType, "routeType");
        Intrinsics.checkNotNullParameter(renderType, "renderType");
        Intrinsics.checkNotNullParameter(routeId, "routeId");
        this.renderViewId = i;
        this.pageUrl = pageUrl;
        this.routeType = routeType;
        this.renderType = renderType;
        this.routeId = routeId;
        this.needLineUp = z;
        this.eventTs = j;
        this.containerId = str;
        this.path$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 566));
    }
}
