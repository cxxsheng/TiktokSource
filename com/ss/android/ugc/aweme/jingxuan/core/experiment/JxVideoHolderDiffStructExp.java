package com.ss.android.ugc.aweme.jingxuan.core.experiment;

import X.C1671930tV6;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.jingxuan.core.settings.JXVideoHolderDiffStructSceneSettings;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS300S0000000_4;
import kotlin.jvm.internal.Intrinsics;

@ABKey("jx_video_holder_diff_struct")
/* loaded from: classes45.dex */
public final class JxVideoHolderDiffStructExp {
    public static final int LIZ = ABManager.getInstance().getIntValue(true, "jx_video_holder_diff_struct", 31744, -1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(639));
    public static final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS300S0000000_4.get$arr$(638));
    public static final Set<String> LIZLLL;
    public static final Map<String, String[]> LJ;
    public static final Set<String> LJFF;

    static {
        Lazy lazy = JXVideoHolderDiffStructSceneSettings.LIZIZ;
        LIZLLL = ((C1671930tV6) lazy.getValue()).LIZJ();
        LJ = ((C1671930tV6) lazy.getValue()).LIZIZ();
        LJFF = ((C1671930tV6) lazy.getValue()).LIZ();
    }

    @JvmStatic
    public static final boolean LIZ(Boolean bool, String str, String str2, String str3) {
        String[] strArr;
        if (!((Boolean) LIZJ.getValue()).booleanValue() || Intrinsics.areEqual(bool, Boolean.TRUE) || ComplianceServiceProvider.businessService().isGuestMode() || ComplianceServiceProvider.teenModeService().isTeenModeON()) {
            return false;
        }
        Map<String, String[]> map = LJ;
        if (map.containsKey(str)) {
            if (str2 == null || str2.length() == 0 || (strArr = map.get(str)) == null || ArraysKt___ArraysKt.contains(strArr, str2)) {
                return false;
            }
            return true;
        }
        if ((LIZLLL.contains(str) || str == null || str.length() == 0) && str3 == null) {
            return false;
        }
        return true;
    }
}
