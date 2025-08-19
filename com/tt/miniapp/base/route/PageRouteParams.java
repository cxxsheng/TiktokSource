package com.tt.miniapp.base.route;

import com.bytedance.bdp.app.miniapp.pkg.app.MiniAppMetaInfo;
import com.bytedance.bdp.app.miniapp.render.renderer.base.constant.RenderType;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.report.pagetimeline.PageTimeline;
import com.tt.miniapp.report.pagetimeline.RouteType;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PageRouteParams {
    public static final Companion Companion = new Companion();
    public final int delta;
    public boolean forceHalfToFullScreen;
    public boolean hasAttachRenderView;
    public final Lazy path$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 508));
    public final Lazy query$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 509));
    public final RenderType renderType;
    public Integer renderViewId;
    public final String routeId;
    public final RouteType routeType;
    public final String transformedUrl;
    public final String url;

    @JvmStatic
    public static final PageRouteParams create(RouteType routeType, int i) {
        return Companion.create(routeType, i);
    }

    @JvmStatic
    public static final PageRouteParams create(RouteType routeType, String str, MiniAppMetaInfo miniAppMetaInfo, boolean z) {
        return Companion.create(routeType, str, miniAppMetaInfo, z);
    }

    @JvmStatic
    public static final PageRouteParams create(RouteType routeType, String str, String str2, MiniAppMetaInfo miniAppMetaInfo) {
        return Companion.create(routeType, str, str2, miniAppMetaInfo);
    }

    @Deprecated(message = "仅用作测试场景，schema 中直接携带lynx_schema")
    @JvmStatic
    public static final PageRouteParams create(RouteType routeType, String str, String str2, String str3) {
        return Companion.create(routeType, str, str2, str3);
    }

    public final boolean getHasAttachRenderView() {
        return this.hasAttachRenderView;
    }

    public final Integer getRenderViewId() {
        return this.renderViewId;
    }

    public final String getPath() {
        return (String) this.path$delegate.getValue();
    }

    public final String getQuery() {
        return (String) this.query$delegate.getValue();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PageRouteParams{ url=");
        sb.append(this.url);
        sb.append(" delta=");
        sb.append(this.delta);
        sb.append(" path=");
        sb.append(getPath());
        sb.append(" routeId=");
        sb.append(this.routeId);
        sb.append(" renderType=");
        sb.append(this.routeType);
        sb.append(" realUrl=");
        sb.append(this.transformedUrl);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void setHasAttachRenderView(boolean z) {
        this.hasAttachRenderView = z;
    }

    public final void setRenderViewId(Integer num) {
        this.renderViewId = num;
    }

    public static final class Companion {
        @JvmStatic
        public final PageRouteParams create(RouteType routeType, int i) {
            Intrinsics.checkNotNullParameter(routeType, "routeType");
            return new PageRouteParams(routeType, "", PageTimeline.Companion.createRouteId(), i, RenderType.WEB, "", false);
        }

        @Deprecated(message = "仅用作测试场景，schema 中直接携带lynx_schema")
        @JvmStatic
        public final PageRouteParams create(RouteType routeType, String url, String str, String lynxSchema) {
            String strCreateRouteId = str;
            Intrinsics.checkNotNullParameter(routeType, "routeType");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(lynxSchema, "lynxSchema");
            if (strCreateRouteId == null) {
                strCreateRouteId = PageTimeline.Companion.createRouteId();
            }
            return new PageRouteParams(routeType, url, strCreateRouteId, 0, RenderType.ANNIE, lynxSchema, false);
        }

        @JvmStatic
        public final PageRouteParams create(RouteType routeType, String url, MiniAppMetaInfo metaInfo, boolean z) {
            Intrinsics.checkNotNullParameter(routeType, "routeType");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
            boolean zLJIIL = metaInfo.LJIIL(url);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("routeType: ");
            sb.append(routeType);
            sb.append(", url: ");
            sb.append(url);
            sb.append(", isAnniePage: ");
            sb.append(zLJIIL);
            BdpLogger.i("PageRouteParams", StringBuilderCache.release(sb));
            if (zLJIIL) {
                String strCreateRouteId = PageTimeline.Companion.createRouteId();
                RenderType renderType = RenderType.ANNIE;
                String strLJFF = metaInfo.LJFF(url);
                if (strLJFF == null) {
                    strLJFF = "";
                }
                return new PageRouteParams(routeType, url, strCreateRouteId, 0, renderType, strLJFF, z);
            }
            return new PageRouteParams(routeType, url, PageTimeline.Companion.createRouteId(), 0, RenderType.WEB, "", z);
        }

        @JvmStatic
        public final PageRouteParams create(RouteType routeType, String url, String str, MiniAppMetaInfo metaInfo) {
            String strCreateRouteId = str;
            Intrinsics.checkNotNullParameter(routeType, "routeType");
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(metaInfo, "metaInfo");
            boolean zLJIIL = metaInfo.LJIIL(url);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("routeType: ");
            sb.append(routeType);
            sb.append(", isAnniePage: ");
            sb.append(zLJIIL);
            sb.append(" meta=");
            sb.append(System.identityHashCode(metaInfo));
            sb.append(" url=");
            sb.append(url);
            BdpLogger.i("PageRouteParams", StringBuilderCache.release(sb));
            if (zLJIIL) {
                if (strCreateRouteId == null) {
                    strCreateRouteId = PageTimeline.Companion.createRouteId();
                }
                RenderType renderType = RenderType.ANNIE;
                String strLJFF = metaInfo.LJFF(url);
                if (strLJFF == null) {
                    strLJFF = "";
                }
                return new PageRouteParams(routeType, url, strCreateRouteId, 0, renderType, strLJFF, false);
            }
            if (strCreateRouteId == null) {
                strCreateRouteId = PageTimeline.Companion.createRouteId();
            }
            return new PageRouteParams(routeType, url, strCreateRouteId, 0, RenderType.WEB, "", false);
        }
    }

    public PageRouteParams(RouteType routeType, String str, String str2, int i, RenderType renderType, String str3, boolean z) {
        this.routeType = routeType;
        this.url = str;
        this.routeId = str2;
        this.delta = i;
        this.renderType = renderType;
        this.transformedUrl = str3;
        this.forceHalfToFullScreen = z;
    }
}
