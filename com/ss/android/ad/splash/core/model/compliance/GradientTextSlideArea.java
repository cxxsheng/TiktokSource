package com.ss.android.ad.splash.core.model.compliance;

import X.C1147780frh;
import X.C21371518da;
import X.InterfaceC21372518dk;
import com.ss.android.ad.splash.core.model.SplashAdLiveParam;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class GradientTextSlideArea implements InterfaceC21372518dk {
    public static final /* synthetic */ int LJII = 0;
    public final String LIZ;
    public String LIZIZ;
    public final List<String> LIZJ;
    public final int LIZLLL;
    public final float LJ;
    public final float LJFF;
    public final List<C21371518da> LJI;

    @Override // X.InterfaceC21372518dk
    public final void LIZLLL(SplashAdLiveParam splashAdLiveParam) {
        String strLIZ;
        if (splashAdLiveParam == null || (strLIZ = splashAdLiveParam.LIZ()) == null) {
            strLIZ = this.LIZIZ;
        }
        this.LIZIZ = strLIZ;
    }

    public static final class Companion {
        public static GradientTextSlideArea LIZ(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            String slideTitle = jSONObject.optString("slide_title");
            String subSlideTitle = jSONObject.optString("sub_slide_title");
            List listLIZLLL = C1147780frh.LIZLLL("gradient_colors", jSONObject);
            int iOptInt = jSONObject.optInt("slide_strategy");
            float fOptDouble = (float) jSONObject.optDouble("track_slide_distance");
            float fOptDouble2 = (float) jSONObject.optDouble("slide_distance", 0.0d);
            List listLIZIZ = C1147780frh.LIZIZ(jSONObject, "full_periods", AFLambdaS403S0000000_44.get$arr$(23));
            Intrinsics.checkNotNullExpressionValue(slideTitle, "slideTitle");
            Intrinsics.checkNotNullExpressionValue(subSlideTitle, "subSlideTitle");
            return new GradientTextSlideArea(slideTitle, subSlideTitle, listLIZLLL, iOptInt, fOptDouble, fOptDouble2, listLIZIZ);
        }
    }

    public GradientTextSlideArea(String slideTitle, String subSlideTitle, List<String> gradientColors, int i, float f, float f2, List<C21371518da> fullPeriod) {
        Intrinsics.checkNotNullParameter(slideTitle, "slideTitle");
        Intrinsics.checkNotNullParameter(subSlideTitle, "subSlideTitle");
        Intrinsics.checkNotNullParameter(gradientColors, "gradientColors");
        Intrinsics.checkNotNullParameter(fullPeriod, "fullPeriod");
        this.LIZ = slideTitle;
        this.LIZIZ = subSlideTitle;
        this.LIZJ = gradientColors;
        this.LIZLLL = i;
        this.LJ = f;
        this.LJFF = f2;
        this.LJI = fullPeriod;
    }
}
