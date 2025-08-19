package com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS324S0000000_26;

@SettingsKey("scroll_page_hint_config")
/* loaded from: classes20.dex */
public final class ScrollPageTextConfig {

    @Group(isDefault = true, value = "默认")
    public static final HintConfig LIZ = new HintConfig(new Config("继续下拉，加载上个问题", "松手加载上一个问题", null, null), new Config("继续上拉，加载下个问题", "松手加载下一个问题", null, null));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS324S0000000_26.get$arr$(244));

    public static HintConfig LIZ() {
        return (HintConfig) LIZIZ.getValue();
    }
}
