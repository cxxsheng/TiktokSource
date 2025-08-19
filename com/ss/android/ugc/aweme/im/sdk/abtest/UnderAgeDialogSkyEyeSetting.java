package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C1GMS;
import X.C205067155y;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS349S0000000_51;

@SettingsKey("im_under_age_dialog_style_skyeye")
/* loaded from: classes48.dex */
public final class UnderAgeDialogSkyEyeSetting {

    @Group(isDefault = true)
    public static final C1GMS LIZ = new C1GMS(null, null, null, null, null, null);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS349S0000000_51.get$arr$(183));

    public static final C1GMS LIZIZ() {
        return (C1GMS) LIZIZ.getValue();
    }

    @JvmStatic
    public static final C205067155y LIZ(int i, boolean z) {
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 5) {
                        return null;
                    }
                    return LIZIZ().LIZ();
                }
                return LIZIZ().LIZIZ();
            }
            return LIZIZ().LJ();
        }
        C1GMS c1gmsLIZIZ = LIZIZ();
        if (z) {
            return c1gmsLIZIZ.LIZJ();
        }
        return c1gmsLIZIZ.LIZLLL();
    }
}
