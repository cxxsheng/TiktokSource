package com.ss.android.ugc.aweme.notification.ab;

import X.C963870b54;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("im_official_notice_enable_filter_exp")
/* loaded from: classes17.dex */
public final class GeneralNoticeFilterOptimizeSettings {

    @Group(isDefault = true, value = "default")
    public static final C963870b54 LIZ = new C963870b54(Boolean.FALSE, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(760));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(759));

    public static final boolean LIZ() {
        return ((Boolean) LIZJ.getValue()).booleanValue();
    }
}
