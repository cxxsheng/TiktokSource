package com.ss.android.ugc.aweme.bizmodule.diamond.refresh.experiment;

import X.C2052907uG;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;

@SettingsKey("nearby_diamond_auto_refresh_flag")
/* loaded from: classes45.dex */
public final class NearbyByteSyncRefreshSettings {
    public static final NearbyByteSyncRefreshSettings LIZ = new NearbyByteSyncRefreshSettings();

    @Group(isDefault = true, value = "长链刷新配置")
    public static final C2052907uG LIZIZ = new C2052907uG(0, LivePhotoEditExperiments.DEFAULT);
    public static final Lazy LIZJ;
    public static final boolean LIZLLL;
    public static final int LJ;

    static {
        boolean z = false;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(196));
        LIZJ = lazy;
        if (((C2052907uG) lazy.getValue()).LIZ() == 1) {
            z = true;
        }
        LIZLLL = z;
        LJ = ((C2052907uG) lazy.getValue()).LIZIZ();
    }
}
