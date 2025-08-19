package com.bytedance.ies.cutsame.veadapter;

import O.O;
import android.graphics.Color;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;

/* loaded from: classes53.dex */
public final class ColorValue {
    public final transient Regex rgbRegex;
    public final transient Regex rgbaRegex;
    public final List<Float> value;

    public final List<Float> getValue() {
        return this.value;
    }

    public ColorValue(List<Float> value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.value = value;
        this.rgbRegex = new Regex("^#[0-9A-Fa-f]{6}$");
        this.rgbaRegex = new Regex("^#[0-9A-Fa-f]{8}$");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ColorValue(String color, double d) {
        this(new ArrayList());
        Intrinsics.checkNotNullParameter(color, "color");
        this.value.clear();
        this.value.addAll(toRGBAList(color, Float.valueOf((float) d)));
    }

    private final List<Float> toRGBAList(String str, Float f) {
        String strC;
        float fFloatValue;
        Float fValueOf = Float.valueOf(0.0f);
        List<Float> listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new Float[]{fValueOf, fValueOf, fValueOf, fValueOf});
        try {
            if (this.rgbRegex.matches(str)) {
                String strSubstring = str.substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
                strC = Intrinsics.stringPlus("#FF", strSubstring);
            } else if (this.rgbaRegex.matches(str)) {
                String strSubstring2 = str.substring(7, 9);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "this as java.lang.String…ing(startIndex, endIndex)");
                String strSubstring3 = str.substring(1, 7);
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "this as java.lang.String…ing(startIndex, endIndex)");
                strC = O.C("#", strSubstring2, strSubstring3);
            } else {
                return listListOf;
            }
            if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strC) == 0) {
                return listListOf;
            }
            Float[] fArr = new Float[4];
            fArr[0] = Float.valueOf(Color.red(r4) / 255.0f);
            fArr[1] = Float.valueOf(Color.green(r4) / 255.0f);
            fArr[2] = Float.valueOf(Color.blue(r4) / 255.0f);
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = Color.alpha(r4) / 255.0f;
            }
            fArr[3] = Float.valueOf(fFloatValue);
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) fArr);
            return listListOf;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.cut1.veadapter.ColorValue", "toRGBAList", "java/lang/Exception", ProfileManager.VERSION);
            return listListOf;
        }
    }
}
