package com.ss.android.ugc.aweme.pad_api.experiment;

import X.C942540aWf;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;

@ABKey("pad_long_press_speed_experiment")
/* loaded from: classes16.dex */
public final class PadLongPressSpeedExperiment {

    @Group(isDefault = true, value = "默认值")
    public static final C942540aWf LIZ = new C942540aWf(false, false, "FeedStickerPresenter#handleLongPress", 0, false, false, 0, "当前场景不支持长按面板", -1, true);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(965));

    public static C942540aWf LIZ() {
        return (C942540aWf) LIZIZ.getValue();
    }
}
