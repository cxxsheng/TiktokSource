package com.ss.android.ugc.aweme.pile;

import X.C1295110jhK;
import X.C20174213px;
import X.C20174313py;
import X.C20278214Gb;
import X.C20278914Gi;
import X.InterfaceC20278614Gf;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.juggle.ability.cloudpile.OcrPileAvoidAB;
import com.ss.android.ugc.aweme.juggle.ability.cloudpile.VideoAreaAdjustActionInfo;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.ALambdaS871S0100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public final class CloudStrategyCreator {
    public final Aweme LIZ;

    public CloudStrategyCreator(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        this.LIZ = aweme;
    }

    public static VideoAreaAdjustActionInfo LIZ(int i, int i2) {
        if (!OcrPileAvoidAB.LIZ().getVideoAreaEnable()) {
            return new VideoAreaAdjustActionInfo(VideoAreaAdjustActionInfo.AdjustType.NO_ACTION);
        }
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return new VideoAreaAdjustActionInfo(VideoAreaAdjustActionInfo.AdjustType.NO_ACTION);
                }
                return new VideoAreaAdjustActionInfo(VideoAreaAdjustActionInfo.AdjustType.UP);
            }
            return new VideoAreaAdjustActionInfo(VideoAreaAdjustActionInfo.AdjustType.DOWN);
        }
        return new VideoAreaAdjustActionInfo(VideoAreaAdjustActionInfo.AdjustType.MID);
    }

    public final int LIZIZ(String str, C20278914Gi c20278914Gi) throws NumberFormatException {
        try {
            JSONObject jSONObjectLIZIZ = C20278214Gb.LIZIZ(this.LIZ);
            if (jSONObjectLIZIZ == null) {
                return 0;
            }
            String strOptString = jSONObjectLIZIZ.optString(str);
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() == 0 || strOptString.length() < 6) {
                return 0;
            }
            String strSubstring = strOptString.substring(0, 2);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            int i = Integer.parseInt(strSubstring);
            String strSubstring2 = strOptString.substring(2, 3);
            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
            int i2 = Integer.parseInt(strSubstring2);
            String strSubstring3 = strOptString.substring(3, 6);
            Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
            LIZJ(c20278914Gi, i, i2, Integer.parseInt(strSubstring3));
            C1295110jhK.LIZ(new ALambdaS871S0100000_40(c20278914Gi, 215));
            return i;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pil.clo66", "pastr3", "java/lang/Exception", ProfileManager.VERSION);
            C1295110jhK.LIZ(new ALambdaS843S0100000_12(e, 279));
            return 0;
        }
    }

    public static void LIZJ(InterfaceC20278614Gf interfaceC20278614Gf, int i, int i2, int i3) {
        switch (i) {
            case 1:
                interfaceC20278614Gf.LIZ(LIZ(i2, i3));
                break;
            case 2:
                interfaceC20278614Gf.LIZ(C20174313py.LIZ);
                break;
            case 3:
                interfaceC20278614Gf.LIZ(LIZ(i2, i3));
                interfaceC20278614Gf.LIZ(C20174313py.LIZ);
                break;
            case 4:
                interfaceC20278614Gf.LIZ(C20174213px.LIZ);
                break;
            case 5:
                interfaceC20278614Gf.LIZ(LIZ(i2, i3));
                interfaceC20278614Gf.LIZ(C20174213px.LIZ);
                break;
            case 6:
                interfaceC20278614Gf.LIZ(C20174313py.LIZ);
                interfaceC20278614Gf.LIZ(C20174213px.LIZ);
                break;
            case 7:
                interfaceC20278614Gf.LIZ(LIZ(i2, i3));
                interfaceC20278614Gf.LIZ(C20174313py.LIZ);
                interfaceC20278614Gf.LIZ(C20174213px.LIZ);
                break;
        }
    }
}
