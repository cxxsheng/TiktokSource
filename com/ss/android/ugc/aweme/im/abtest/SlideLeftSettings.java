package com.ss.android.ugc.aweme.im.abtest;

import X.C1730670v1q;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_slide_left_config")
/* loaded from: classes29.dex */
public final class SlideLeftSettings {

    @Group(isDefault = true, value = "默认配置")
    public static final C1730670v1q LIZ = new C1730670v1q(25.0f, 50.0f, LivePhotoEditExperiments.DEFAULT, 30);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(285));
}
