package com.ss.android.ugc.aweme.im.business.chat.feature.tickle.config.settings;

import X.C1725480utT;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

@SettingsKey("im_pet_ai_tickle_config")
/* loaded from: classes29.dex */
public final class IMPetAITickleSettings {

    @Group(isDefault = true)
    public static final C1725480utT LIZ = new C1725480utT();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(358));

    public static C1725480utT LIZ() {
        return (C1725480utT) LIZIZ.getValue();
    }

    public static String LIZIZ() {
        boolean z;
        List<String> listLIZIZ = LIZ().LIZIZ();
        if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            return null;
        }
        Random.Default r2 = Random.Default;
        List<String> listLIZIZ2 = LIZ().LIZIZ();
        Intrinsics.checkNotNull(listLIZIZ2);
        int iNextInt = r2.nextInt(0, listLIZIZ2.size());
        List<String> listLIZIZ3 = LIZ().LIZIZ();
        if (listLIZIZ3 == null) {
            return null;
        }
        return listLIZIZ3.get(iNextInt);
    }
}
