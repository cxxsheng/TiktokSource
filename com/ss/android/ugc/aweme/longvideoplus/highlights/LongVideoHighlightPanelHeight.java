package com.ss.android.ugc.aweme.longvideoplus.highlights;

import X.C1700090uEW;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS331S0000000_33;

@SettingsKey("long_video_highlight_panel_height")
/* loaded from: classes28.dex */
public final class LongVideoHighlightPanelHeight {

    @Group(isDefault = true, value = "默认值")
    public static final C1700090uEW LIZ = new C1700090uEW();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS331S0000000_33.get$arr$(491));

    public static C1700090uEW LIZ() {
        return (C1700090uEW) LIZIZ.getValue();
    }
}
