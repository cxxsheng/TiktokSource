package com.ss.android.ugc.aweme.experiment;

import X.C854360XWt;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS318S0000000_20;

@ABKey("bottom_tab_long_press_config")
/* loaded from: classes14.dex */
public final class HomeBottomTabLongPressExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C854360XWt LIZ = new C854360XWt(CameraPositionSearchWaitTime.DEFAULT, LivePhotoEditExperiments.DEFAULT);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS318S0000000_20.get$arr$(213));
}
