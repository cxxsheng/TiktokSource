package com.bytedance.bdp.app.miniapp.business.smartclient;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class PageFeatures {
    public final ConcurrentHashMap<PageKey, PageFeature> LIZ = new ConcurrentHashMap<>();

    public static final class PageFeature {
        public final boolean LIZ;
        public final boolean LIZIZ;
        public final boolean LIZJ;
        public final boolean LIZLLL;

        public PageFeature() {
            this(false, false, false, false);
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PageFeature{ad: ");
            sb.append(this.LIZ);
            sb.append(", chat: ");
            sb.append(this.LIZIZ);
            sb.append(", img: ");
            sb.append(this.LIZJ);
            sb.append(", video: ");
            sb.append(this.LIZLLL);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public PageFeature(boolean z, boolean z2, boolean z3, boolean z4) {
            this.LIZ = z;
            this.LIZIZ = z2;
            this.LIZJ = z3;
            this.LIZLLL = z4;
        }
    }

    public final String toString() {
        String string = this.LIZ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "features.toString()");
        return string;
    }

    public static final class PageKey {
        public final String LIZ;
        public final int LIZIZ;

        public final int hashCode() {
            return Objects.hash(this.LIZ, Integer.valueOf(this.LIZIZ));
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("PageKey(");
            sb.append(this.LIZ);
            sb.append(", ");
            sb.append(this.LIZIZ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PageKey)) {
                return false;
            }
            PageKey pageKey = (PageKey) obj;
            if (Intrinsics.areEqual(pageKey.LIZ, this.LIZ) && pageKey.LIZIZ == this.LIZIZ) {
                return true;
            }
            return false;
        }

        public PageKey(String appId, int i) {
            Intrinsics.checkNotNullParameter(appId, "appId");
            this.LIZ = appId;
            this.LIZIZ = i;
        }
    }
}
