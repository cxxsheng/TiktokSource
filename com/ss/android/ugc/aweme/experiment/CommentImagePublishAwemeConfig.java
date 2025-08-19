package com.ss.android.ugc.aweme.experiment;

import X.C1040070d3y;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@SettingsKey("comment_image_publish_aweme_config")
/* loaded from: classes18.dex */
public final class CommentImagePublishAwemeConfig {

    @Group(isDefault = true, value = "对照组")
    public static final C1040070d3y LIZ = C1040070d3y.LJIIJJI;
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(325));

    public static C1040070d3y LIZ() {
        return (C1040070d3y) LIZIZ.getValue();
    }
}
