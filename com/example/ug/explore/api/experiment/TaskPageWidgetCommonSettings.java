package com.example.ug.explore.api.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;

@SettingsKey("task_page_widget_common_settings")
/* loaded from: classes5.dex */
public final class TaskPageWidgetCommonSettings {

    @Group(isDefault = true)
    public static final TaskPageWidgetCommonConfig LIZ = new TaskPageWidgetCommonConfig(CollectionsKt__CollectionsKt.listOf((Object[]) new CantAutoExpandScreenSpaceDevice[]{new CantAutoExpandScreenSpaceDevice("huawei", 26, -1), new CantAutoExpandScreenSpaceDevice("honor", 26, -1)}));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(40));
}
