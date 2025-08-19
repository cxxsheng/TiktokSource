package com.ss.android.ugc.aweme.comment.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("recommend_gif_panel_show_config")
/* loaded from: classes13.dex */
public final class RecommendGifPanelShowConfigSettings {

    @Group(isDefault = true, value = "默认值")
    public static final RecommendGifPanelShowConfig LIZ = new RecommendGifPanelShowConfig(8, 3, 5, 3, 5, true, true, 2, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(412));
}
