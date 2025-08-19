package com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo;

import X.C534330Kqi;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS843S0100000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class CKTemplatePOIInfoHandler extends BasePhotoStringValueInfoHandler {
    public final CKTemplateBaseCustomInfoProvider LIZ;
    public final String LIZIZ;
    public final Lazy LIZJ;

    @Override // X.InterfaceC534590Kr8
    public final String getType() {
        return this.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.tools.infini.applytemplate.business.custominfo.BaseStringValueInfoHandler
    public final List<C534330Kqi> LIZJ() {
        return (List) this.LIZJ.getValue();
    }

    public CKTemplatePOIInfoHandler(CKTemplateBaseCustomInfoProvider provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.LIZ = provider;
        this.LIZIZ = "POI";
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS843S0100000_12(this, 343));
    }

    public static String LJI(boolean z, double d, boolean z2) throws NumberFormatException {
        String str;
        int iRound;
        double d2;
        if (z) {
            if (d >= 0.0d) {
                str = "N";
            } else {
                str = "S";
            }
        } else if (d >= 0.0d) {
            str = "E";
        } else {
            str = "W";
        }
        double dAbs = Math.abs(d);
        int i = (int) dAbs;
        double d3 = 60;
        double d4 = (dAbs - i) * d3;
        if (z2) {
            iRound = (int) d4;
            String str2 = String.format(Locale.US, "%.2f", Arrays.copyOf(new Object[]{Double.valueOf((d4 - iRound) * d3)}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            d2 = Double.parseDouble(str2);
            if (d2 >= 60.0d) {
                d2 -= d3;
                iRound++;
            }
            if (iRound >= 60) {
                iRound -= 60;
                i++;
            }
        } else {
            iRound = (int) Math.round(d4);
            if (iRound >= 60) {
                iRound -= 60;
                i++;
            }
            d2 = 0.0d;
        }
        StringBuilder sb = new StringBuilder();
        if (z2) {
            sb.append(str);
        }
        sb.append(i);
        sb.append((char) 176);
        Locale locale = Locale.US;
        String str3 = String.format(locale, "%02d", Arrays.copyOf(new Object[]{Integer.valueOf(iRound)}, 1));
        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
        sb.append(str3);
        sb.append((char) 8242);
        if (z2) {
            String str4 = String.format(locale, "%05.2f", Arrays.copyOf(new Object[]{Double.valueOf(d2)}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            sb.append(str4);
            sb.append((char) 8243);
        } else {
            sb.append(str);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
