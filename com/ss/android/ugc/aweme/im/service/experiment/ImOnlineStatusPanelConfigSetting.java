package com.ss.android.ugc.aweme.im.service.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;

@SettingsKey("im_online_status_panel_item_setting_order")
/* loaded from: classes53.dex */
public final class ImOnlineStatusPanelConfigSetting {

    @Group(isDefault = true)
    public static final ConfigData LIZ = new ConfigData(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 5, 3, 4}), "我的密友", "本次编辑将同步修改密友名单");
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(750));

    public static ConfigData LIZ() {
        return (ConfigData) LIZIZ.getValue();
    }
}
