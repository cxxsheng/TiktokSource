package com.minigame.merge.miniapp.util;

import X.C472780IZd;
import X.C473820IbJ;
import X.C473910IbS;
import android.graphics.Bitmap;
import com.bytedance.bdp.appbase.chain.Chain;
import com.bytedance.bdp.appbase.chain.Event;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.util.SafetyUtil;
import com.bytedance.bdp.bdpbase.util.TTCode;
import com.minigame.merge.miniapp.service.AbsImageXRequester;
import com.minigame.merge.miniapp.settings.keys.GameSettings;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS307S0000000_11;
import kotlin.jvm.internal.ALambdaS587S0200000_11;
import kotlin.jvm.internal.ALambdaS75S0200100_11;
import kotlin.jvm.internal.ALambdaS80S0200100_11;
import kotlin.jvm.internal.ALambdaS948S0100000_11;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class BlankScreenUtil {
    public static final AbsImageXRequester LIZ = new AbsImageXRequester();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS307S0000000_11.get$arr$(371));

    public static final class StopEvent extends Event {
        public final C473820IbJ detectResult;

        public final C473820IbJ getDetectResult() {
            return this.detectResult;
        }

        public StopEvent(C473820IbJ detectResult) {
            Intrinsics.checkNotNullParameter(detectResult, "detectResult");
            this.detectResult = detectResult;
        }
    }

    public static C473910IbS LIZJ() {
        return (C473910IbS) LIZIZ.getValue();
    }

    public static boolean LIZLLL() {
        if (LIZJ().LJ == 1 || LJ()) {
            return true;
        }
        return false;
    }

    public static boolean LJ() {
        boolean zOptBoolean;
        JSONObject jSONObjectLIZ = C472780IZd.LIZ(GameSettings.MGL_HOST_AB_CONFIG.toString());
        if (jSONObjectLIZ != null) {
            zOptBoolean = jSONObjectLIZ.optBoolean("enable_abnormal_render_detect", false);
        } else {
            zOptBoolean = false;
        }
        if (LIZJ().LJFF != 1 && !zOptBoolean) {
            return false;
        }
        return true;
    }

    public static String LIZ(TTCode tTCode, String str) {
        String strAESDecrypt;
        if (str == null || (strAESDecrypt = SafetyUtil.AESDecrypt(tTCode.i, tTCode.v, str)) == null) {
            return "";
        }
        return strAESDecrypt;
    }

    @JvmStatic
    public static final Chain<C473820IbJ> LIZIZ(BdpAppContext appContext, Bitmap bitmap, long j, C473820IbJ detectResult) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(detectResult, "detectResult");
        Chain<N> map = Chain.Companion.create().map(new ALambdaS587S0200000_11(bitmap, detectResult, CameraPositionSearchWaitTime.DEFAULT));
        map.runOnIO();
        return map.map(new ALambdaS948S0100000_11(detectResult, 478)).map(new ALambdaS587S0200000_11(appContext, detectResult, 201)).map(new ALambdaS948S0100000_11(detectResult, 479)).map(new ALambdaS75S0200100_11(appContext, detectResult, j, 9)).certain(new ALambdaS80S0200100_11(detectResult, j, appContext, 3)).join(new ALambdaS948S0100000_11(detectResult, 480));
    }
}
