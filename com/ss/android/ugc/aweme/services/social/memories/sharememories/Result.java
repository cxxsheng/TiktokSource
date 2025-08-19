package com.ss.android.ugc.aweme.services.social.memories.sharememories;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public abstract class Result {

    public static final class UnKnown extends Result {
        public static final UnKnown INSTANCE = new UnKnown();

        public String toString() {
            return "UnKnown";
        }
    }

    public static final class Known extends Result {
        public final LocalMemoryInfo info;

        public final Known copy(LocalMemoryInfo localMemoryInfo) {
            return new Known(localMemoryInfo);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Known) && Intrinsics.areEqual(this.info, ((Known) obj).info);
        }

        public int hashCode() {
            LocalMemoryInfo localMemoryInfo = this.info;
            if (localMemoryInfo == null) {
                return 0;
            }
            return localMemoryInfo.hashCode();
        }

        public final LocalMemoryInfo getInfo() {
            return this.info;
        }

        public String toString() {
            String cover;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Known: info cover:");
            LocalMemoryInfo localMemoryInfo = this.info;
            if (localMemoryInfo != null) {
                cover = localMemoryInfo.getCover();
            } else {
                cover = null;
            }
            sb.append(cover);
            return StringBuilderCache.release(sb);
        }

        public Known(LocalMemoryInfo localMemoryInfo) {
            this.info = localMemoryInfo;
        }
    }
}
