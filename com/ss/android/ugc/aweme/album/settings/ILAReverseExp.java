package com.ss.android.ugc.aweme.album.settings;

import X.C2317371Fga;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.setting.services.SettingServiceImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS327S0000000_29;

@ABKey("creative_tools_reverse_ila")
/* loaded from: classes24.dex */
public final class ILAReverseExp {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS327S0000000_29.get$arr$(166));

    public static boolean LIZ() {
        if (C2317371Fga.LJIJI.isOverSeaUser()) {
            return ((Boolean) ILAReverseExpOS.LIZ.getValue()).booleanValue();
        }
        if ((((Number) LIZ.getValue()).intValue() & 1) != 0 || !SettingServiceImpl.LIZ().getAlbumScanPermissionEnable()) {
            return true;
        }
        return false;
    }
}
