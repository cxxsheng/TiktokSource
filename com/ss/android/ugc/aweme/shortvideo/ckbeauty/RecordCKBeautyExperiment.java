package com.ss.android.ugc.aweme.shortvideo.ckbeauty;

import X.C0RE4;
import X.C700890RUm;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.shortvideo.ShortVideoContext;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;

@SettingsKey("record_ck_beauty_refactoring")
/* loaded from: classes9.dex */
public final class RecordCKBeautyExperiment {

    @Group(isDefault = true, value = "default")
    public static final C700890RUm LIZ = new C700890RUm(false, false, true, false, true, true, false, false);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(489));

    public static C700890RUm LIZIZ() {
        return (C700890RUm) LIZIZ.getValue();
    }

    @JvmStatic
    public static final boolean LIZ(ShortVideoContext shortVideoContext) {
        if (shortVideoContext != null && !LIZIZ().LIZJ() && !C0RE4.LJIILJJIL(shortVideoContext, false)) {
            return false;
        }
        return true;
    }
}
