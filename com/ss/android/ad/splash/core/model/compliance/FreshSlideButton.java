package com.ss.android.ad.splash.core.model.compliance;

import X.C1147780frh;
import X.C20315714Um;
import X.C21342218Xh;
import X.C21342518Xk;
import X.C21342618Xl;
import X.C21351718aO;
import X.C21351818aP;
import X.C21371518da;
import X.InterfaceC21371018dV;
import X.InterfaceC21372518dk;
import com.ss.android.ad.splash.core.model.SplashAdLiveParam;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class FreshSlideButton implements InterfaceC21371018dV, InterfaceC21372518dk {
    public static final /* synthetic */ int LJI = 0;
    public final C21351818aP LIZ;
    public final C21342218Xh LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final List<C21371518da> LJFF;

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
        C21342218Xh c21342218Xh = this.LIZIZ;
        if (c21342218Xh == null) {
            return null;
        }
        return CollectionsKt__CollectionsJVMKt.listOf(c21342218Xh);
    }

    @Override // X.InterfaceC21372518dk
    public final void LIZLLL(SplashAdLiveParam splashAdLiveParam) {
        C21351818aP c21351818aP = this.LIZ;
        if (c21351818aP != null) {
            c21351818aP.LJIILLIIL = splashAdLiveParam;
        }
    }

    public static final class Companion {
        public static FreshSlideButton LIZ(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            return new FreshSlideButton(C21351718aO.LIZ(jSONObject.optJSONObject("button_area")), C21342218Xh.LIZ(jSONObject.optJSONObject("guide_icon")), jSONObject.optInt("slide_strategy"), (float) jSONObject.optDouble("track_slide_distance"), (float) jSONObject.optDouble("slide_distance", 0.0d), C1147780frh.LIZIZ(jSONObject, "full_periods", AFLambdaS403S0000000_44.get$arr$(21)));
        }
    }

    public FreshSlideButton(C21351818aP c21351818aP, C21342218Xh c21342218Xh, int i, float f, float f2, List<C21371518da> fullPeriod) {
        Intrinsics.checkNotNullParameter(fullPeriod, "fullPeriod");
        this.LIZ = c21351818aP;
        this.LIZIZ = c21342218Xh;
        this.LIZJ = i;
        this.LIZLLL = f;
        this.LJ = f2;
        this.LJFF = fullPeriod;
    }
}
