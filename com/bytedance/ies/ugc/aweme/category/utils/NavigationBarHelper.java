package com.bytedance.ies.ugc.aweme.category.utils;

import X.C395500FVx;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.setting.TiktokSkinHelper;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class NavigationBarHelper extends ViewModel {
    public static final /* synthetic */ int b = 0;
    public final C395500FVx<ColorInfo> a = new C395500FVx<>();

    public static final class ColorInfo {
        public final int LIZ;
        public final Boolean LIZIZ;

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ColorInfo)) {
                return false;
            }
            ColorInfo colorInfo = (ColorInfo) obj;
            return this.LIZ == colorInfo.LIZ && Intrinsics.areEqual(this.LIZIZ, colorInfo.LIZIZ);
        }

        public final int hashCode() {
            int i = this.LIZ * 31;
            Boolean bool = this.LIZIZ;
            return i + (bool == null ? 0 : bool.hashCode());
        }

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ColorInfo(color=");
            sb.append(this.LIZ);
            sb.append(", isLight=");
            sb.append(this.LIZIZ);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        public final int getColor() {
            return this.LIZ;
        }

        public final Boolean isLight() {
            return this.LIZIZ;
        }

        public /* synthetic */ ColorInfo(int i) {
            this(i, Boolean.valueOf(!TiktokSkinHelper.isNightMode()));
        }

        public ColorInfo(int i, Boolean bool) {
            this.LIZ = i;
            this.LIZIZ = bool;
        }
    }

    public final void Zk1(ColorInfo info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.a.setValue(info);
    }

    public final void Yk1(LifecycleOwner owner, Observer<ColorInfo> observer) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.a.observe(owner, observer);
    }
}
