package com.ss.android.ugc.aweme.closefriends.widget.guide.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;

@SettingsKey("close_friends_widget_optimize_config")
/* loaded from: classes44.dex */
public final class CloseFriendsWidgetOptimizeSettings {

    @Group(isDefault = true, value = "默认值")
    public static final CloseFriendsWidgetOptimizeConfig LIZ = new CloseFriendsWidgetOptimizeConfig(3, 2, 2, 2, 5, 2, 5, 5, 5, 1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(79));

    public static CloseFriendsWidgetOptimizeConfig LIZ() {
        return (CloseFriendsWidgetOptimizeConfig) LIZIZ.getValue();
    }
}
