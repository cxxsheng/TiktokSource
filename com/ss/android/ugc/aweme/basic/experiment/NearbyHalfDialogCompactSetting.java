package com.ss.android.ugc.aweme.basic.experiment;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS321S0000000_23;

@SettingsKey("nearby_half_dialog_compact_setting")
/* loaded from: classes17.dex */
public final class NearbyHalfDialogCompactSetting {
    public static final NearbyHalfDialogCompactSetting LIZ = new NearbyHalfDialogCompactSetting();

    @Group(isDefault = true)
    public static final DialogCompactConfig LIZIZ;
    public static final Lazy LIZJ;
    public static final Lazy LIZLLL;
    public static final boolean LJ;

    static {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new DeviceConfigWrapper("PBEM00", "oppo", 29));
        arrayList.add(new DeviceConfigWrapper("V2057A", "vivo", 29));
        arrayList.add(new DeviceConfigWrapper("SEA-AL10", "huawei", 29));
        arrayList.add(new DeviceConfigWrapper("SHARK KLE-A0", "blackshark", 29));
        arrayList.add(new DeviceConfigWrapper("PDBM00", "oppo", 29));
        arrayList.add(new DeviceConfigWrapper("V2002A", "vivo", 29));
        arrayList.add(new DeviceConfigWrapper("X20A", "vivo", 29));
        arrayList.add(new DeviceConfigWrapper("DUK-AL20", "huawei", 29));
        LIZIZ = new DialogCompactConfig(arrayList, true);
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(172));
        LIZJ = lazy;
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS321S0000000_23.get$arr$(171));
        LJ = ((DialogCompactConfig) lazy.getValue()).getHeightCheck();
    }
}
