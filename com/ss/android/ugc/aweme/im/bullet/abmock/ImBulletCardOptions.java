package com.ss.android.ugc.aweme.im.bullet.abmock;

import X.C1745910vQQ;
import X.C967700bBF;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.Collection;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS332S0000000_34;
import kotlin.jvm.internal.Intrinsics;

@SettingsKey("im_bullet_card_load_optimization")
/* loaded from: classes29.dex */
public final class ImBulletCardOptions {
    public static final ImBulletCardOptions LIZ = new ImBulletCardOptions();

    @Group(isDefault = true, value = "默认")
    public static final C1745910vQQ LIZIZ = new C1745910vQQ();
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS332S0000000_34.get$arr$(291));

    public static C1745910vQQ LIZ() {
        return (C1745910vQQ) LIZJ.getValue();
    }

    public static boolean LIZIZ(String channel, String bundle) {
        List<C967700bBF> listLIZ;
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        C1745910vQQ c1745910vQQLIZ = LIZ();
        if (c1745910vQQLIZ != null && (listLIZ = c1745910vQQLIZ.LIZ()) != null && (!(listLIZ instanceof Collection) || !listLIZ.isEmpty())) {
            for (C967700bBF c967700bBF : listLIZ) {
                if (Intrinsics.areEqual(c967700bBF.LIZIZ(), channel) && Intrinsics.areEqual(c967700bBF.LIZ(), bundle)) {
                    return true;
                }
            }
        }
        return false;
    }
}
