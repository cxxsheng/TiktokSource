package com.ss.android.ugc.aweme.shortvideo.publish;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@SettingsKey("quick_story_show_anchor_shoot_way_list")
/* loaded from: classes11.dex */
public final class QuickPublishShowAnchorShootWays {

    @Group(isDefault = true, value = "default")
    public static final String[] LIZ = new String[0];
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(448));

    public static boolean LIZ(String str) {
        if (str != null && ArraysKt___ArraysKt.contains((String[]) LIZIZ.getValue(), str)) {
            return true;
        }
        return false;
    }
}
