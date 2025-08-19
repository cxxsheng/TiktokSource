package com.ss.android.ugc.aweme.setting.ab;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@SettingsKey("search_app_home_rec_switch")
/* loaded from: classes36.dex */
public final class SearchSuggestWordsSwitchSetting {

    @Group(isDefault = true, value = "默认值")
    public static final LabelConfig LIZ;
    public static final Lazy LIZIZ;

    static {
        LabelConfig labelConfig = new LabelConfig();
        labelConfig.setSwitchLabel("首页搜索框下方展示推荐词");
        labelConfig.setDialogLabel("关闭后，将不再展示搜索推荐词");
        LIZ = labelConfig;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(830));
    }
}
