package com.ss.android.ugc.aweme.im.share.abtest;

import X.C1087460eIP;
import X.C1089980eMT;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS322S0000000_24;

@ABKey("im_share_contact_list_vertical_layout")
/* loaded from: classes18.dex */
public final class IMAbSharePanelVerticalExp {

    @Group(isDefault = true, value = "线上对照")
    public static final C1089980eMT LIZ = new C1089980eMT(0, 3, 1);
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS322S0000000_24.get$arr$(516));

    public static int LIZ(String str) {
        if (IMAbSharePanelVerticalSettings.LIZ(str)) {
            return -1;
        }
        return ((C1089980eMT) LIZIZ.getValue()).LIZ();
    }

    public static boolean LIZJ(String str, boolean z) {
        if (!z && !IMAbSharePanelVerticalSettings.LIZ(str)) {
            return true;
        }
        return false;
    }

    public static int LIZIZ(int i, String str) {
        int iIntValue;
        Integer num;
        Integer num2;
        int iLIZ = LIZ(str);
        if (iLIZ <= 0) {
            return 25;
        }
        C1087460eIP c1087460eIP = IMAbSharePanelVerticalSettings.LIZ;
        if (iLIZ == 4) {
            Map<String, Integer> mapLIZ = ((C1087460eIP) IMAbSharePanelVerticalSettings.LIZIZ.getValue()).LIZ();
            if (mapLIZ != null && (num2 = mapLIZ.get(String.valueOf(iLIZ))) != null) {
                iIntValue = num2.intValue();
            } else {
                iIntValue = 7;
            }
        } else {
            Map<String, Integer> mapLIZ2 = ((C1087460eIP) IMAbSharePanelVerticalSettings.LIZIZ.getValue()).LIZ();
            if (mapLIZ2 != null && (num = mapLIZ2.get(String.valueOf(iLIZ))) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = 9;
            }
        }
        return (iIntValue * iLIZ) - i;
    }
}
