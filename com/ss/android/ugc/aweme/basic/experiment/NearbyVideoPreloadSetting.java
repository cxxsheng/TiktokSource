package com.ss.android.ugc.aweme.basic.experiment;

import X.C994640bsh;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.vcloud.vctrace.BuildConfig;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("nearby_video_preload_setting")
/* loaded from: classes17.dex */
public final class NearbyVideoPreloadSetting {

    @Group(isDefault = true)
    public static final C994640bsh LIZ;
    public static final Lazy LIZIZ;

    public static C994640bsh LIZ() {
        return (C994640bsh) LIZIZ.getValue();
    }

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add(0);
        arrayList.add(55);
        arrayList.add(68);
        arrayList.add(53);
        arrayList.add(61);
        arrayList.add(110);
        LIZ = new C994640bsh(86400000, 21600000, arrayList, 1, 0, 0, 1, 0, 0);
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(BuildConfig.VERSION_CODE));
    }
}
