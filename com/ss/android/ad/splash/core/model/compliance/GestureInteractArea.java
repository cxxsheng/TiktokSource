package com.ss.android.ad.splash.core.model.compliance;

import X.C1147780frh;
import X.C20315714Um;
import X.C21342218Xh;
import X.C21342518Xk;
import X.C21342618Xl;
import X.C21351718aO;
import X.C21351818aP;
import X.InterfaceC21371018dV;
import X.InterfaceC21372518dk;
import android.graphics.Point;
import android.graphics.PointF;
import com.ss.android.ad.splash.core.model.SplashAdLiveParam;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class GestureInteractArea implements InterfaceC21371018dV, InterfaceC21372518dk {
    public static final /* synthetic */ int LJIILIIL = 0;
    public final int LIZ;
    public final C21342218Xh LIZIZ;
    public final Point LIZJ;
    public final List<Point> LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final int LJIIIIZZ;
    public final C21342218Xh LJIIIZ;
    public final C21342518Xk LJIIJ;
    public final C21351818aP LJIIJJI;
    public List<? extends PointF> LJIIL;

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
        C21342518Xk c21342518Xk = this.LJIIJ;
        if (c21342518Xk != null) {
            return CollectionsKt__CollectionsJVMKt.listOf(c21342518Xk);
        }
        return null;
    }

    @Override // X.InterfaceC21371018dV
    public final List<C21342218Xh> LIZ() {
        ArrayList arrayList = new ArrayList();
        C21342218Xh c21342218Xh = this.LIZIZ;
        if (c21342218Xh != null) {
            arrayList.add(c21342218Xh);
        }
        C21342218Xh c21342218Xh2 = this.LJIIIZ;
        if (c21342218Xh2 != null) {
            arrayList.add(c21342218Xh2);
        }
        return arrayList;
    }

    @Override // X.InterfaceC21372518dk
    public final void LIZLLL(SplashAdLiveParam splashAdLiveParam) {
        C21351818aP c21351818aP = this.LJIIJJI;
        if (c21351818aP != null) {
            c21351818aP.LJIILLIIL = splashAdLiveParam;
        }
    }

    public static final class Companion {
        @JvmStatic
        public static GestureInteractArea LIZ(JSONObject jSONObject) {
            Point point;
            C21342218Xh c21342218XhLIZ;
            C21342518Xk c21342518Xk = null;
            if (jSONObject == null) {
                return null;
            }
            int iOptInt = jSONObject.optInt("style_edition");
            C21342218Xh c21342218XhLIZ2 = C21342218Xh.LIZ(jSONObject.optJSONObject("image_info"));
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("image_position");
            if (jSONObjectOptJSONObject == null) {
                point = new Point();
            } else {
                point = new Point(jSONObjectOptJSONObject.optInt("center_x"), jSONObjectOptJSONObject.optInt("center_y"));
            }
            List listLIZIZ = C1147780frh.LIZIZ(jSONObject, "key_point_list", AFLambdaS383S0000000_25.get$arr$(ReportExperiment.MASK_REPORT));
            String guideText = jSONObject.optString("guide_text");
            int iOptInt2 = jSONObject.optInt("point_offset");
            jSONObject.optInt("slide_strategy");
            jSONObject.optDouble("track_slide_distance");
            int iOptInt3 = jSONObject.optInt("slide_distance");
            int iOptInt4 = jSONObject.optInt("slide_angle");
            int iOptInt5 = jSONObject.optInt("eggs_type");
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("eggs_image_info");
            if (jSONObjectOptJSONObject2 != null) {
                c21342218XhLIZ = C21342218Xh.LIZ(jSONObjectOptJSONObject2);
            } else {
                c21342218XhLIZ = null;
            }
            JSONObject jSONObjectOptJSONObject3 = jSONObject.optJSONObject("eggs_video_info");
            if (jSONObjectOptJSONObject3 != null) {
                c21342518Xk = new C21342518Xk();
                c21342518Xk.LIZ(jSONObjectOptJSONObject3);
            }
            C21351818aP c21351818aPLIZ = C21351718aO.LIZ(jSONObject.optJSONObject("click_area"));
            Intrinsics.checkNotNullExpressionValue(guideText, "guideText");
            return new GestureInteractArea(iOptInt, c21342218XhLIZ2, point, listLIZIZ, guideText, iOptInt2, iOptInt3, iOptInt4, iOptInt5, c21342218XhLIZ, c21342518Xk, c21351818aPLIZ);
        }
    }

    public GestureInteractArea(int i, C21342218Xh c21342218Xh, Point guidePosition, List keyPointList, String guideText, int i2, int i3, int i4, int i5, C21342218Xh c21342218Xh2, C21342518Xk c21342518Xk, C21351818aP c21351818aP) {
        Intrinsics.checkNotNullParameter(guidePosition, "guidePosition");
        Intrinsics.checkNotNullParameter(keyPointList, "keyPointList");
        Intrinsics.checkNotNullParameter(guideText, "guideText");
        this.LIZ = i;
        this.LIZIZ = c21342218Xh;
        this.LIZJ = guidePosition;
        this.LIZLLL = keyPointList;
        this.LJ = guideText;
        this.LJFF = i2;
        this.LJI = i3;
        this.LJII = i4;
        this.LJIIIIZZ = i5;
        this.LJIIIZ = c21342218Xh2;
        this.LJIIJ = c21342518Xk;
        this.LJIIJJI = c21351818aP;
    }
}
