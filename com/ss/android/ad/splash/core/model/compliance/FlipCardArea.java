package com.ss.android.ad.splash.core.model.compliance;

import X.C1147780frh;
import X.C20315714Um;
import X.C21342218Xh;
import X.C21342518Xk;
import X.C21342618Xl;
import X.C21368718d8;
import X.C21371518da;
import X.InterfaceC21371018dV;
import X.InterfaceC21372518dk;
import com.ss.android.ad.splash.core.model.SplashAdLiveParam;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class FlipCardArea implements InterfaceC21371018dV, InterfaceC21372518dk {
    public static final /* synthetic */ int LJIIIZ = 0;
    public String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final C21342218Xh LJFF;
    public final C21342218Xh LJI;
    public final List<C21368718d8> LJII;
    public final List<C21371518da> LJIIIIZZ;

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
        C21342218Xh c21342218Xh = this.LJFF;
        if (c21342218Xh != null) {
            arrayList.add(c21342218Xh);
        }
        C21342218Xh c21342218Xh2 = this.LJI;
        if (c21342218Xh2 != null) {
            arrayList.add(c21342218Xh2);
        }
        Iterator<C21368718d8> it = this.LJII.iterator();
        while (it.hasNext()) {
            arrayList.addAll(it.next().LIZ());
        }
        return arrayList;
    }

    @Override // X.InterfaceC21372518dk
    public final void LIZLLL(SplashAdLiveParam splashAdLiveParam) {
        String strLIZ;
        if (splashAdLiveParam == null || (strLIZ = splashAdLiveParam.LIZ()) == null) {
            strLIZ = this.LIZ;
        }
        this.LIZ = strLIZ;
    }

    public static final class Companion {
        @JvmStatic
        public static FlipCardArea LIZ(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            String firstTitle = jSONObject.optString("first_title");
            String secondTitle = jSONObject.optString("second_title");
            int iOptInt = jSONObject.optInt("slide_strategy");
            float fOptDouble = (float) jSONObject.optDouble("track_slide_distance");
            float fOptDouble2 = (float) jSONObject.optDouble("slide_distance", 0.0d);
            C21342218Xh c21342218XhLIZ = C21342218Xh.LIZ(jSONObject.optJSONObject("guide_icon"));
            C21342218Xh c21342218XhLIZ2 = C21342218Xh.LIZ(jSONObject.optJSONObject("image_info"));
            List listLIZIZ = C1147780frh.LIZIZ(jSONObject, "flip_info", AFLambdaS403S0000000_44.get$arr$(18));
            List listLIZIZ2 = C1147780frh.LIZIZ(jSONObject, "full_periods", AFLambdaS403S0000000_44.get$arr$(19));
            Intrinsics.checkNotNullExpressionValue(firstTitle, "firstTitle");
            Intrinsics.checkNotNullExpressionValue(secondTitle, "secondTitle");
            return new FlipCardArea(firstTitle, secondTitle, iOptInt, fOptDouble, fOptDouble2, c21342218XhLIZ, c21342218XhLIZ2, listLIZIZ, listLIZIZ2);
        }
    }

    public FlipCardArea(String firstTitle, String secondTitle, int i, float f, float f2, C21342218Xh c21342218Xh, C21342218Xh c21342218Xh2, List<C21368718d8> flipInfo, List<C21371518da> fullPeriods) {
        Intrinsics.checkNotNullParameter(firstTitle, "firstTitle");
        Intrinsics.checkNotNullParameter(secondTitle, "secondTitle");
        Intrinsics.checkNotNullParameter(flipInfo, "flipInfo");
        Intrinsics.checkNotNullParameter(fullPeriods, "fullPeriods");
        this.LIZ = firstTitle;
        this.LIZIZ = secondTitle;
        this.LIZJ = i;
        this.LIZLLL = f;
        this.LJ = f2;
        this.LJFF = c21342218Xh;
        this.LJI = c21342218Xh2;
        this.LJII = flipInfo;
        this.LJIIIIZZ = fullPeriods;
    }
}
