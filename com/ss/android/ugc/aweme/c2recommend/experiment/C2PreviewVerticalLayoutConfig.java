package com.ss.android.ugc.aweme.c2recommend.experiment;

import X.C1921660zzt;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@ABKey("c2_preview_vertical_layout_config")
/* loaded from: classes33.dex */
public final class C2PreviewVerticalLayoutConfig {

    @Group(isDefault = true, value = "上下视图布局配置")
    public static final C1921660zzt LIZ = new C1921660zzt("去「双列」探索更多", "去「单列」探索更多", Float.valueOf(0.0f), Float.valueOf(0.0f));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(BuildConfig.VERSION_CODE));
}
