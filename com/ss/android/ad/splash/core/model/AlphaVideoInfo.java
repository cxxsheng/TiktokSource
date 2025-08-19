package com.ss.android.ad.splash.core.model;

import X.C1147780frh;
import X.C21342618Xl;
import X.C21353118ac;
import X.C21353618ah;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS403S0000000_44;
import kotlin.jvm.internal.ALambdaS875S0100000_44;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class AlphaVideoInfo {
    public static final /* synthetic */ int LJIIIIZZ = 0;
    public final String LIZ;
    public final String LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final int LJ;
    public final C21353118ac LJFF;
    public final List<C21353618ah> LJI;
    public final Lazy LJII;

    public final C21342618Xl LIZ() {
        return (C21342618Xl) this.LJII.getValue();
    }

    public static final class Companion {
        public static AlphaVideoInfo LIZ(JSONObject jSONObject) {
            C21353118ac c21353118ac = null;
            if (jSONObject == null) {
                return null;
            }
            String uri = jSONObject.optString("uri");
            String url = jSONObject.optString("url");
            float fOptDouble = (float) jSONObject.optDouble("width", 0.0d);
            float fOptDouble2 = (float) jSONObject.optDouble("height", 0.0d);
            int iOptInt = jSONObject.optInt("click_area_shape");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("click_area");
            if (jSONObjectOptJSONObject != null) {
                c21353118ac = new C21353118ac((float) jSONObjectOptJSONObject.optDouble("width", 0.0d), (float) jSONObjectOptJSONObject.optDouble("height", 0.0d), (float) jSONObjectOptJSONObject.optDouble("start_x", 0.0d), (float) jSONObjectOptJSONObject.optDouble("start_y", 0.0d));
            }
            List listLIZIZ = C1147780frh.LIZIZ(jSONObject, "mask_info", AFLambdaS403S0000000_44.get$arr$(16));
            Intrinsics.checkNotNullExpressionValue(uri, "uri");
            Intrinsics.checkNotNullExpressionValue(url, "url");
            return new AlphaVideoInfo(uri, url, fOptDouble, fOptDouble2, iOptInt, c21353118ac, listLIZIZ);
        }
    }

    public AlphaVideoInfo(String uri, String url, float f, float f2, int i, C21353118ac c21353118ac, List<C21353618ah> maskInfoList) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(maskInfoList, "maskInfoList");
        this.LIZ = uri;
        this.LIZIZ = url;
        this.LIZJ = f;
        this.LIZLLL = f2;
        this.LJ = i;
        this.LJFF = c21353118ac;
        this.LJI = maskInfoList;
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS875S0100000_44(this, 44));
    }
}
