package com.ss.android.ad.splash.core.model.compliance;

import X.C1147780frh;
import X.C20315714Um;
import X.C21342218Xh;
import X.C21342518Xk;
import X.C21342618Xl;
import X.C21371518da;
import X.InterfaceC21371018dV;
import X.InterfaceC21372518dk;
import com.ss.android.ad.splash.core.model.SplashAdLiveParam;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class FreshSlideArea implements InterfaceC21371018dV, InterfaceC21372518dk {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final String LIZ;
    public String LIZIZ;
    public final C21342218Xh LIZJ;
    public final int LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final List<C21371518da> LJI;
    public final C21342218Xh LJII;

    @Override // X.InterfaceC21371018dV
    public final List<C20315714Um> LIZIZ() {
        return null;
    }

    @Override // X.InterfaceC21371018dV
    public final List<C21342618Xl> LIZJ() {
        return null;
    }

    @Override // X.InterfaceC21371018dV
    public final List<C21342518Xk> getVideoInfoList() {
        return null;
    }

    @Override // X.InterfaceC21371018dV
    public final List<C21342218Xh> LIZ() {
        ArrayList arrayList = new ArrayList();
        C21342218Xh c21342218Xh = this.LIZJ;
        if (c21342218Xh != null) {
            arrayList.add(c21342218Xh);
        }
        C21342218Xh c21342218Xh2 = this.LJII;
        if (c21342218Xh2 != null) {
            arrayList.add(c21342218Xh2);
        }
        return arrayList;
    }

    @Override // X.InterfaceC21372518dk
    public final void LIZLLL(SplashAdLiveParam splashAdLiveParam) {
        String strLIZ;
        if (splashAdLiveParam == null || (strLIZ = splashAdLiveParam.LIZ()) == null) {
            strLIZ = this.LIZIZ;
        }
        this.LIZIZ = strLIZ;
    }

    public static final class Companion {
        public static FreshSlideArea LIZ(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            String buttonText = jSONObject.optString("button_text");
            String subButtonText = jSONObject.optString("sub_button_text");
            C21342218Xh c21342218XhLIZ = C21342218Xh.LIZ(jSONObject.optJSONObject("guide_icon"));
            int iOptInt = jSONObject.optInt("slide_strategy");
            float fOptDouble = (float) jSONObject.optDouble("track_slide_distance");
            float fOptDouble2 = (float) jSONObject.optDouble("slide_distance", 0.0d);
            List listLIZIZ = C1147780frh.LIZIZ(jSONObject, "full_periods", AFLambdaS403S0000000_44.get$arr$(20));
            C21342218Xh c21342218XhLIZ2 = C21342218Xh.LIZ(jSONObject.optJSONObject("effect_icon"));
            Intrinsics.checkNotNullExpressionValue(buttonText, "buttonText");
            Intrinsics.checkNotNullExpressionValue(subButtonText, "subButtonText");
            return new FreshSlideArea(buttonText, subButtonText, c21342218XhLIZ, iOptInt, fOptDouble, fOptDouble2, listLIZIZ, c21342218XhLIZ2);
        }
    }

    public FreshSlideArea(String buttonText, String subButtonText, C21342218Xh c21342218Xh, int i, float f, float f2, List<C21371518da> fullPeriod, C21342218Xh c21342218Xh2) {
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(subButtonText, "subButtonText");
        Intrinsics.checkNotNullParameter(fullPeriod, "fullPeriod");
        this.LIZ = buttonText;
        this.LIZIZ = subButtonText;
        this.LIZJ = c21342218Xh;
        this.LIZLLL = i;
        this.LJ = f;
        this.LJFF = f2;
        this.LJI = fullPeriod;
        this.LJII = c21342218Xh2;
    }
}
