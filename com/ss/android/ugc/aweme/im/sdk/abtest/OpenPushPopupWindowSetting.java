package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C787700UoP;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;

@SettingsKey("im_daily_push_guide_dialog_config")
/* loaded from: classes13.dex */
public final class OpenPushPopupWindowSetting {

    @Group(isDefault = true)
    public static final C787700UoP LIZ = new C787700UoP(1, 12, new Integer[]{3, 4});
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(706));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(705));

    public static Integer[] LIZ() {
        Integer[] numArrLIZJ = ((C787700UoP) LIZIZ.getValue()).LIZJ();
        if (numArrLIZJ == null) {
            return new Integer[]{3, 4};
        }
        return numArrLIZJ;
    }
}
