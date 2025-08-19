package com.ss.android.ugc.aweme.comment.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@SettingsKey("comment_screenshot_publish_guide_setting")
/* loaded from: classes18.dex */
public final class CommentScreenshotSettings {

    @Group(isDefault = true, value = "默认配置")
    public static final ScreenshotGuideConfig LIZ = new ScreenshotGuideConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(157));
}
