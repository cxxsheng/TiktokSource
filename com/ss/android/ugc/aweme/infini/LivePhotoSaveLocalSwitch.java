package com.ss.android.ugc.aweme.infini;

import com.bytedance.ies.abmock.annotations.ABKey;
import com.xiaomi.camera.sdk.BuildConfig;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;

@ABKey("studio_live_photo_save_switch")
/* loaded from: classes11.dex */
public final class LivePhotoSaveLocalSwitch {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS316S0000000_18.get$arr$(BuildConfig.VERSION_CODE));

    public static int LIZ() {
        return ((Number) LIZ.getValue()).intValue();
    }
}
