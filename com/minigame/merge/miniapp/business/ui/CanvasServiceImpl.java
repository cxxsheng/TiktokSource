package com.minigame.merge.miniapp.business.ui;

import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Typeface;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.appbase.service.protocol.ui.CanvasService;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes14.dex */
public final class CanvasServiceImpl extends CanvasService {
    public Paint a;

    @Override // com.bytedance.bdp.appbase.context.service.ContextService
    public void onDestroy() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CanvasServiceImpl(BdpAppContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.minigame.merge.appbase.service.protocol.ui.CanvasService
    public String measureText(int i, JSONArray jSONArray, String text) throws JSONException {
        float f;
        Intrinsics.checkNotNullParameter(text, "text");
        String[] strArr = new String[0];
        if (jSONArray != null && jSONArray.length() > 0) {
            strArr = new String[jSONArray.length()];
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                strArr[i2] = jSONArray.optString(i2);
            }
        }
        float f2 = i;
        float f3 = 0.0f;
        if (!TextUtils.isEmpty(text)) {
            f3 = 0.0f;
            for (String str : (String[]) new Regex("\n").split(text, 0).toArray(new String[0])) {
                if (TextUtils.isEmpty(str)) {
                    f = 0.0f;
                } else {
                    if (this.a == null) {
                        this.a = new Paint();
                    }
                    Paint paint = this.a;
                    Intrinsics.checkNotNull(paint, "null cannot be cast to non-null type android.graphics.Paint");
                    paint.setTextSize(f2);
                    paint.setLinearText(true);
                    paint.setTypeface(Typeface.DEFAULT);
                    for (String str2 : strArr) {
                        if (str2 != null) {
                            Locale locale = Locale.getDefault();
                            Intrinsics.checkNotNullExpressionValue(locale, "getDefault()");
                            String lowerCase = str2.toLowerCase(locale);
                            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                            int iHashCode = lowerCase.hashCode();
                            if (iHashCode != -1536685117) {
                                if (iHashCode != -1431958525) {
                                    if (iHashCode == 109326717 && lowerCase.equals("serif")) {
                                        paint.setTypeface(Typeface.SERIF);
                                    }
                                } else if (lowerCase.equals("monospace")) {
                                    paint.setTypeface(Typeface.MONOSPACE);
                                }
                            } else if (lowerCase.equals("sans-serif")) {
                                paint.setTypeface(Typeface.SANS_SERIF);
                            }
                        }
                    }
                    paint.getTextBounds(str, 0, str.length(), new Rect());
                    int length2 = str.length();
                    float[] fArr = new float[length2];
                    paint.getTextWidths(str, fArr);
                    f = 0.0f;
                    for (int i3 = 0; i3 < length2; i3++) {
                        f += fArr[i3];
                    }
                }
                if (f > f3) {
                    f3 = f;
                }
            }
        }
        JSONObject jSONObject = new JSONObject();
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("width", Float.valueOf(f3));
        jSONObject.put("data", jSONObject2);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "resObject.toString()");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
