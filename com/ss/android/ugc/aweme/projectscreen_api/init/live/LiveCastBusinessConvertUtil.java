package com.ss.android.ugc.aweme.projectscreen_api.init.live;

import X.C2362471HTe;
import X.C940060aSf;
import com.bytedance.android.livehostapi.business.castscreen.bean.ILiveCastSourceUIDevice;
import com.bytedance.android.livehostapi.business.castscreen.bean.LiveCastResolutionInfo;
import com.bytedance.ott.cast.entity.play.ResolutionInfo;
import com.bytedance.ott.sourceui.api.common.interfaces.ICastSourceUIDevice;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.ALambdaS932S0100000_48;

/* loaded from: classes44.dex */
public final class LiveCastBusinessConvertUtil {
    public static final C940060aSf LIZ = new C940060aSf();

    public static LiveCastResolutionInfo LIZ(ResolutionInfo resolutionInfo) {
        if (resolutionInfo == null) {
            return null;
        }
        return (LiveCastResolutionInfo) LIZ.LIZ(resolutionInfo, AFLambdaS299S0000000_3.get$arr$(439), new ALambdaS887S0100000_3(resolutionInfo, 1023));
    }

    public static ILiveCastSourceUIDevice LIZIZ(ICastSourceUIDevice iCastSourceUIDevice) {
        C2362471HTe c2362471HTe;
        ILiveCastSourceUIDevice iLiveCastSourceUIDevice;
        if (iCastSourceUIDevice == null) {
            return null;
        }
        if ((iCastSourceUIDevice instanceof C2362471HTe) && (c2362471HTe = (C2362471HTe) iCastSourceUIDevice) != null && (iLiveCastSourceUIDevice = c2362471HTe.LIZ) != null) {
            return iLiveCastSourceUIDevice;
        }
        return (ILiveCastSourceUIDevice) LIZ.LIZ(iCastSourceUIDevice, new ALambdaS879S0100000_48(iCastSourceUIDevice, 491), new ALambdaS932S0100000_48(iCastSourceUIDevice, 394));
    }
}
