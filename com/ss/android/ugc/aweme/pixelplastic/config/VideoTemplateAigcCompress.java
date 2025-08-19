package com.ss.android.ugc.aweme.pixelplastic.config;

import X.C428590GkY;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;

@SettingsKey("tools_aigc_video_template_compress_resource")
/* loaded from: classes2.dex */
public final class VideoTemplateAigcCompress {

    @Group(isDefault = true, value = "default")
    public static final C428590GkY LIZ = new C428590GkY(false, false, 1024, 80, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(344));

    public static C428590GkY LIZ() {
        return (C428590GkY) LIZIZ.getValue();
    }
}
