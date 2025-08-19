package com.ss.android.ugc.aweme.experiment;

import X.C343501Ew;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;

@ABKey("small_screen_device_scale_limit")
/* loaded from: classes.dex */
public final class LargeFontSmallScreenOptExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C343501Ew LIZ = new C343501Ew(0, 360, -1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy((LargeFontSmallScreenOptExp$config$2) new Function0<C343501Ew>() { // from class: com.ss.android.ugc.aweme.experiment.LargeFontSmallScreenOptExp$config$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ C343501Ew invoke() {
            ABManager aBManager = ABManager.getInstance();
            C343501Ew c343501Ew = LargeFontSmallScreenOptExp.LIZ;
            C343501Ew c343501Ew2 = (C343501Ew) aBManager.getValueSafely(true, "small_screen_device_scale_limit", 31744, C343501Ew.class, c343501Ew);
            if (c343501Ew2 == null) {
                C343501Ew c343501Ew3 = LargeFontSmallScreenOptExp.LIZ;
                return c343501Ew;
            }
            return c343501Ew2;
        }
    });
}
