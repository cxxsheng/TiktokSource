package com.bytedance.locallife.host.poi.view.tempo.widget;

import X.C1111104Gc;
import X.C1345910l1G;
import X.C1878450ysC;
import android.content.Context;
import android.graphics.Typeface;
import android.os.Build;
import android.view.View;
import android.widget.TextView;
import com.bytedance.locallife.tempo2.view.text.TempoTextViewV2;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes12.dex */
public final class WidgetUtils {
    public static final WidgetUtils$parseColorCache$1 LIZ = new WidgetUtils$parseColorCache$1();
    public static final WidgetUtils$toFontPxCache$1 LIZIZ = new WidgetUtils$toFontPxCache$1();
    public static final WidgetUtils$dpToPxFloatCacheWithoutContext$1 LIZJ = new WidgetUtils$dpToPxFloatCacheWithoutContext$1();
    public static final WidgetUtils$dpToPxIntCacheWithoutContext$1 LIZLLL = new WidgetUtils$dpToPxIntCacheWithoutContext$1();
    public static final WidgetUtils$pxToDpIntCacheWithoutContext$1 LJ = new WidgetUtils$pxToDpIntCacheWithoutContext$1();
    public static final WidgetUtils$pxToDpFloatCacheWithoutContext$1 LJFF = new WidgetUtils$pxToDpFloatCacheWithoutContext$1();
    public static final WidgetUtils$parsePxStringToIntCache$1 LJI = new WidgetUtils$parsePxStringToIntCache$1();

    public static Integer LIZLLL(String str) {
        String strReplace$default;
        WidgetUtils$parsePxStringToIntCache$1 widgetUtils$parsePxStringToIntCache$1 = LJI;
        Object intOrNull = widgetUtils$parsePxStringToIntCache$1.get((Object) str);
        if (intOrNull == null) {
            intOrNull = null;
            if (str != null && (strReplace$default = StringsKt__StringsJVMKt.replace$default(str, "px", "", false, 4, (Object) null)) != null) {
                intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(strReplace$default);
            }
            widgetUtils$parsePxStringToIntCache$1.put(str, intOrNull);
        }
        return (Integer) intOrNull;
    }

    public static float LJI(float f) {
        WidgetUtils$toFontPxCache$1 widgetUtils$toFontPxCache$1 = LIZIZ;
        Float fValueOf = Float.valueOf(f);
        Object objValueOf = widgetUtils$toFontPxCache$1.get((Object) fValueOf);
        if (objValueOf == null) {
            objValueOf = Float.valueOf(C1111104Gc.LIZIZ(Float.valueOf(f)));
            widgetUtils$toFontPxCache$1.put(fValueOf, objValueOf);
        }
        return ((Number) objValueOf).floatValue();
    }

    public static int LIZJ(String str) {
        String str2;
        int iLIZ;
        WidgetUtils$parseColorCache$1 widgetUtils$parseColorCache$1 = LIZ;
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        Object objValueOf = widgetUtils$parseColorCache$1.get((Object) str2);
        if (objValueOf == null) {
            if (str != null && str.length() == 9 && StringsKt__StringsJVMKt.startsWith$default(str, "#", false, 2, null)) {
                Regex regex = C1345910l1G.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append('#');
                sb.append((Object) str.subSequence(7, 9));
                sb.append((Object) str.subSequence(1, 7));
                iLIZ = C1345910l1G.LIZ(StringBuilderCache.release(sb));
            } else {
                iLIZ = C1345910l1G.LIZ(str);
            }
            objValueOf = Integer.valueOf(iLIZ);
            widgetUtils$parseColorCache$1.put(str2, objValueOf);
        }
        return ((Number) objValueOf).intValue();
    }

    public static float LIZ(float f, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        WidgetUtils$dpToPxFloatCacheWithoutContext$1 widgetUtils$dpToPxFloatCacheWithoutContext$1 = LIZJ;
        Float fValueOf = Float.valueOf(f);
        Object objValueOf = widgetUtils$dpToPxFloatCacheWithoutContext$1.get((Object) fValueOf);
        if (objValueOf == null) {
            objValueOf = Float.valueOf(C1878450ysC.LIZ(context, f));
            widgetUtils$dpToPxFloatCacheWithoutContext$1.put(fValueOf, objValueOf);
        }
        return ((Number) objValueOf).floatValue();
    }

    public static int LIZIZ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        WidgetUtils$dpToPxIntCacheWithoutContext$1 widgetUtils$dpToPxIntCacheWithoutContext$1 = LIZLLL;
        Integer numValueOf = Integer.valueOf(i);
        Object objValueOf = widgetUtils$dpToPxIntCacheWithoutContext$1.get((Object) numValueOf);
        if (objValueOf == null) {
            objValueOf = Integer.valueOf((int) C1878450ysC.LIZ(context, i));
            widgetUtils$dpToPxIntCacheWithoutContext$1.put(numValueOf, objValueOf);
        }
        return ((Number) objValueOf).intValue();
    }

    public static int LJ(int i, Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        WidgetUtils$pxToDpIntCacheWithoutContext$1 widgetUtils$pxToDpIntCacheWithoutContext$1 = LJ;
        Integer numValueOf = Integer.valueOf(i);
        Object objValueOf = widgetUtils$pxToDpIntCacheWithoutContext$1.get((Object) numValueOf);
        if (objValueOf == null) {
            objValueOf = Integer.valueOf(C1878450ysC.LIZJ(context, i));
            widgetUtils$pxToDpIntCacheWithoutContext$1.put(numValueOf, objValueOf);
        }
        return ((Number) objValueOf).intValue();
    }

    public static void LJFF(int i, int i2, int i3, View mTextView) {
        Intrinsics.checkNotNullParameter(mTextView, "mTextView");
        if (mTextView instanceof TempoTextViewV2) {
            TempoTextViewV2 tempoTextViewV2 = (TempoTextViewV2) mTextView;
            tempoTextViewV2.setFontSize(i);
            tempoTextViewV2.setFontWeight(String.valueOf(i3));
            tempoTextViewV2.setTextColor(i2);
            return;
        }
        if (!(mTextView instanceof TextView)) {
            return;
        }
        TextView textView = (TextView) mTextView;
        textView.setTextSize(0, LJI(i));
        textView.setTextColor(i2);
        if (Build.VERSION.SDK_INT < 28) {
            return;
        }
        textView.setTypeface(Typeface.create(Typeface.DEFAULT, i3, false));
    }
}
