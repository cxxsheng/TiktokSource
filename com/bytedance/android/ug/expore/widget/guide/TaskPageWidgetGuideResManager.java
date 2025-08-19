package com.bytedance.android.ug.expore.widget.guide;

import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;

/* loaded from: classes19.dex */
public final class TaskPageWidgetGuideResManager {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(59));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(60));

    public static String LIZIZ() {
        if (DeviceUtils.isEmui()) {
            return "huawei";
        }
        if (DeviceUtils.isMiui()) {
            return "xiaomi";
        }
        if (DeviceUtils.isVivo()) {
            return "vivo";
        }
        if (DeviceUtils.isOppo()) {
            return "oppo";
        }
        return "default";
    }

    public static String LIZ(boolean z) {
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("coin_widget_guide_android");
            sb.append("_default");
            return StringBuilderCache.release(sb);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("coin_widget_guide_android");
        sb2.append('_');
        sb2.append(LIZIZ());
        return StringBuilderCache.release(sb2);
    }

    public static String LIZJ(int i, String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(i);
        return StringBuilderCache.release(sb);
    }
}
