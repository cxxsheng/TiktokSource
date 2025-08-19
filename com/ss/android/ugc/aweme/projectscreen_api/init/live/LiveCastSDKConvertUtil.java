package com.ss.android.ugc.aweme.projectscreen_api.init.live;

import X.C2400671Ire;
import X.C940060aSf;
import com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastDanmakuSetting;
import com.bytedance.android.livehostapi.business.castscreen.interfaces.ILiveCastSourceUIDepend;
import com.bytedance.ott.cast.entity.play.DanmakuSetting;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice;
import com.bytedance.ott.sourceui.api.interfaces.ICastSourceUIDepend;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS932S0100000_48;

/* loaded from: classes44.dex */
public final class LiveCastSDKConvertUtil {
    public static final C940060aSf LIZ = new C940060aSf();

    public static ICastSourceUIDepend LIZ(ILiveCastSourceUIDepend iLiveCastSourceUIDepend) {
        if (iLiveCastSourceUIDepend == null) {
            return null;
        }
        return (ICastSourceUIDepend) LIZ.LIZ(iLiveCastSourceUIDepend, new ALambdaS879S0100000_48(iLiveCastSourceUIDepend, 492), new ALambdaS932S0100000_48(iLiveCastSourceUIDepend, 395));
    }

    public static DanmakuSetting LIZIZ(LiveCastDanmakuSetting liveCastDanmakuSetting) {
        if (liveCastDanmakuSetting == null) {
            return null;
        }
        return (DanmakuSetting) LIZ.LIZ(liveCastDanmakuSetting, AFLambdaS330S0000000_32.get$arr$(435), new ALambdaS916S0100000_32(liveCastDanmakuSetting, 998));
    }

    public static ICastSourceUIDevice LIZJ(ILiveCastSourceUIDevice iLiveCastSourceUIDevice) {
        C2400671Ire c2400671Ire;
        ICastSourceUIDevice iCastSourceUIDevice;
        if (iLiveCastSourceUIDevice == null) {
            return null;
        }
        if ((iLiveCastSourceUIDevice instanceof C2400671Ire) && (c2400671Ire = (C2400671Ire) iLiveCastSourceUIDevice) != null && (iCastSourceUIDevice = c2400671Ire.LIZ) != null) {
            return iCastSourceUIDevice;
        }
        return (ICastSourceUIDevice) LIZ.LIZ(iLiveCastSourceUIDevice, new ALambdaS879S0100000_48(iLiveCastSourceUIDevice, 494), new ALambdaS932S0100000_48(iLiveCastSourceUIDevice, 398));
    }
}
