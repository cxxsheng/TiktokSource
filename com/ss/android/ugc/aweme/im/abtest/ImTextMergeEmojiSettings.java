package com.ss.android.ugc.aweme.im.abtest;

import X.C766120Tuh;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS336S0000000_38;

@SettingsKey("im_emoji_merge_text_config")
/* loaded from: classes33.dex */
public final class ImTextMergeEmojiSettings {

    @Group(isDefault = true, value = "默认拼装")
    public static final C766120Tuh LIZ = new C766120Tuh(Float.valueOf(25.5f), Long.valueOf(EnvExperiment.NORMAL_THREAD_COUNT_MASK), Boolean.TRUE, Float.valueOf(0.1f), 4294967295L, Float.valueOf(0.0f), Float.valueOf(-0.76f));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS336S0000000_38.get$arr$(367));
}
