package com.ss.android.ugc.aweme.im.sdk.abtest;

import X.C19903712nQ;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.setting.OpenOptimizeTakePhotoMaxW;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;

@SettingsKey("im_video_upload_cycle_clean")
/* loaded from: classes36.dex */
public final class ImVideoCycleCleanSettings {

    @Group(isDefault = true, value = "清理间隔")
    public static final C19903712nQ LIZ = new C19903712nQ(true, false, 24, 168, OpenOptimizeTakePhotoMaxW.OPTION_W);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(575));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(574));

    public static C19903712nQ LIZIZ() {
        return (C19903712nQ) LIZIZ.getValue();
    }

    public static boolean LIZ(long j, boolean z) {
        if (z) {
            if (LIZIZ().LJ() && j >= LIZIZ().LJFF() * 3600000) {
                return true;
            }
            return false;
        }
        if (LIZIZ().LIZ() && j >= LIZIZ().LIZIZ() * 3600000) {
            return true;
        }
        return false;
    }
}
