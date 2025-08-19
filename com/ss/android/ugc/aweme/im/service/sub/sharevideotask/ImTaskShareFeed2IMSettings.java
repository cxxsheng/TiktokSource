package com.ss.android.ugc.aweme.im.service.sub.sharevideotask;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;

@SettingsKey("im_task_share_feed2im_settings")
/* loaded from: classes29.dex */
public final class ImTaskShareFeed2IMSettings {

    @Group(isDefault = true, value = "线上对照")
    public static final ImTaskShareFeed2IMConfig LIZ = new ImTaskShareFeed2IMConfig();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(711));

    public static ImTaskShareFeed2IMConfig LIZ() {
        return (ImTaskShareFeed2IMConfig) LIZIZ.getValue();
    }
}
