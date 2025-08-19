package com.ss.android.ad.splash.core.model.compliance;

import X.C1147780frh;
import X.C20315714Um;
import X.C21342218Xh;
import X.C21342518Xk;
import X.C21342618Xl;
import X.C21365218cZ;
import X.InterfaceC21371018dV;
import X.InterfaceC21372518dk;
import com.ss.android.ad.splash.core.model.SplashAdLiveParam;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class GoodsCardStyle implements InterfaceC21371018dV, InterfaceC21372518dk {
    public static final /* synthetic */ int LJFF = 0;
    public String LIZ;
    public final C21342218Xh LIZIZ;
    public final C21342218Xh LIZJ;
    public final List<C21365218cZ> LIZLLL;
    public final String LJ;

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
        C21342218Xh c21342218Xh = this.LIZIZ;
        if (c21342218Xh != null) {
            arrayList.add(c21342218Xh);
        }
        C21342218Xh c21342218Xh2 = this.LIZJ;
        if (c21342218Xh2 != null) {
            arrayList.add(c21342218Xh2);
        }
        Iterator<C21365218cZ> it = this.LIZLLL.iterator();
        while (it.hasNext()) {
            List<C21342218Xh> listLIZ = it.next().LIZ();
            if (listLIZ != null) {
                arrayList.addAll(listLIZ);
            }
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
        public static GoodsCardStyle LIZ(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            String title = jSONObject.optString(MiPushMessage.KEY_TITLE);
            C21342218Xh c21342218XhLIZ = C21342218Xh.LIZ(jSONObject.optJSONObject("background_image_info"));
            C21342218Xh c21342218XhLIZ2 = C21342218Xh.LIZ(jSONObject.optJSONObject("goods_guide_arrow"));
            List listLIZIZ = C1147780frh.LIZIZ(jSONObject, "goods_cards", AFLambdaS403S0000000_44.get$arr$(22));
            String guideText = jSONObject.optString("guide_text");
            Intrinsics.checkNotNullExpressionValue(title, "title");
            Intrinsics.checkNotNullExpressionValue(guideText, "guideText");
            return new GoodsCardStyle(title, c21342218XhLIZ, c21342218XhLIZ2, listLIZIZ, guideText);
        }
    }

    public GoodsCardStyle(String title, C21342218Xh c21342218Xh, C21342218Xh c21342218Xh2, List<C21365218cZ> goodsCardsList, String guideText) {
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(goodsCardsList, "goodsCardsList");
        Intrinsics.checkNotNullParameter(guideText, "guideText");
        this.LIZ = title;
        this.LIZIZ = c21342218Xh;
        this.LIZJ = c21342218Xh2;
        this.LIZLLL = goodsCardsList;
        this.LJ = guideText;
    }
}
