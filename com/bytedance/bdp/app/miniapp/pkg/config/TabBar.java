package com.bytedance.bdp.app.miniapp.pkg.config;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS842S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class TabBar {
    public final JSONObject LIZ;
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 167));
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 166));
    public final Lazy LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 168));
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 165));
    public final Lazy LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 164));
    public final Lazy LJI = LazyKt__LazyJVMKt.lazy(new ALambdaS842S0100000_11(this, 169));

    public final boolean LIZ() {
        return ((Boolean) this.LIZIZ.getValue()).booleanValue();
    }

    public final int getBackgroundColor() {
        return ((Number) this.LJFF.getValue()).intValue();
    }

    public final String getBorderStyle() {
        return (String) this.LJ.getValue();
    }

    public final int getColor() {
        return ((Number) this.LIZJ.getValue()).intValue();
    }

    public final int getSelectedColor() {
        return ((Number) this.LIZLLL.getValue()).intValue();
    }

    public final List<TabContent> getTabs() {
        Object value = this.LJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "<get-tabs>(...)");
        return (List) value;
    }

    public static final class TabContent {
        public final String iconPath;
        public final String pagePath;
        public final String selectedIconPath;
        public final String text;

        public final String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("{pagePath: ");
            sb.append(this.pagePath);
            sb.append(", iconPath: ");
            sb.append(this.iconPath);
            sb.append(", selectedIconPath: ");
            sb.append(this.selectedIconPath);
            sb.append(", text: ");
            sb.append(this.text);
            sb.append('}');
            return StringBuilderCache.release(sb);
        }

        public TabContent(String pagePath, String iconPath, String selectedIconPath, String text) {
            Intrinsics.checkNotNullParameter(pagePath, "pagePath");
            Intrinsics.checkNotNullParameter(iconPath, "iconPath");
            Intrinsics.checkNotNullParameter(selectedIconPath, "selectedIconPath");
            Intrinsics.checkNotNullParameter(text, "text");
            this.pagePath = pagePath;
            this.iconPath = iconPath;
            this.selectedIconPath = selectedIconPath;
            this.text = text;
        }
    }

    public TabBar(JSONObject jSONObject) {
        this.LIZ = jSONObject;
    }
}
