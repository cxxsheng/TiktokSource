package defpackage;

import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class n2 {
    public static final List<Double> LIZIZ(String hex) {
        Intrinsics.checkNotNullParameter(hex, "hex");
        String strRemovePrefix = StringsKt__StringsKt.removePrefix(hex, (CharSequence) "#");
        Intrinsics.checkNotNullExpressionValue(strRemovePrefix.substring(0, 2), "substring(...)");
        CharsKt.checkRadix(16);
        Intrinsics.checkNotNullExpressionValue(strRemovePrefix.substring(2, 4), "substring(...)");
        CharsKt.checkRadix(16);
        Intrinsics.checkNotNullExpressionValue(strRemovePrefix.substring(4, 6), "substring(...)");
        CharsKt.checkRadix(16);
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Double[]{Double.valueOf(Integer.parseInt(r1, 16) / 255.0d), Double.valueOf(Integer.parseInt(r1, 16) / 255.0d), Double.valueOf(Integer.parseInt(r1, 16) / 255.0d)});
    }

    public static final TextStyle LIZ(Integer num, String fontKey, String textColor, String str, Double d, boolean z, String str2, Integer num2, Integer num3) {
        int iIntValue;
        List listListOf;
        int iIntValue2;
        int iIntValue3;
        Intrinsics.checkNotNullParameter(fontKey, "fontKey");
        Intrinsics.checkNotNullParameter(textColor, "textColor");
        Fill fill = new Fill(new Content(new Solid(LIZIZ(textColor))));
        List listListOf2 = null;
        Font font = new Font(fontKey, "");
        List listListOf3 = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{3, 6});
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 20;
        }
        if (str != null) {
            Content content = new Content(new Solid(LIZIZ(str)));
            Comparable comparable = d;
            if (d == null) {
                comparable = 0;
            }
            listListOf = CollectionsKt__CollectionsJVMKt.listOf(new Stroke(content, ((Double) comparable).doubleValue()));
        } else {
            listListOf = null;
        }
        if (z && str2 != null) {
            if (num2 != null) {
                iIntValue2 = num2.intValue();
            } else {
                iIntValue2 = 0;
            }
            Content content2 = new Content(new Solid(LIZIZ(str2)));
            if (num3 != null) {
                iIntValue3 = num3.intValue();
            } else {
                iIntValue3 = 0;
            }
            listListOf2 = CollectionsKt__CollectionsJVMKt.listOf(new Shadow(iIntValue2, content2, 0, iIntValue3));
        }
        return new TextStyle(fill, font, listListOf3, iIntValue, listListOf, listListOf2);
    }
}
