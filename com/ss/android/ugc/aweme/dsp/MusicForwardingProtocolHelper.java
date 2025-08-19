package com.ss.android.ugc.aweme.dsp;

import O.O;
import X.C02HA;
import X.C0LEF;
import X.C21712719rW;
import X.InterpolatorC699110RNq;
import android.graphics.Color;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONArray;

/* loaded from: classes42.dex */
public final class MusicForwardingProtocolHelper implements C0LEF {
    public static final /* synthetic */ int LIZJ = 0;
    public final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(207));
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(208));

    @Override // X.C0LEF
    public final String LIZ(Map<String, String> map) {
        String str;
        if (map == null || (str = map.get("100")) == null) {
            str = "ADADAD";
        }
        String strLJII = LJII(str);
        if (strLJII == null) {
            return "#FFADADAD";
        }
        return strLJII;
    }

    @Override // X.C0LEF
    public final String LIZLLL(Map<String, String> map) {
        String str;
        if (map == null || (str = map.get("90")) == null) {
            str = "404040";
        }
        String strLJII = LJII(str);
        if (strLJII == null) {
            return "#FF404040";
        }
        return strLJII;
    }

    @Override // X.C0LEF
    public final String LJ(Map<String, String> map) {
        String str;
        if (map == null || (str = map.get("110")) == null) {
            str = "F2F2F2";
        }
        String strLJII = LJII(str);
        if (strLJII == null) {
            return "#FFF2F2F2";
        }
        return strLJII;
    }

    @Override // X.C0LEF
    public final String LJI(Map<String, String> map) {
        String str;
        if (map == null || (str = map.get("80")) == null) {
            str = "666666";
        }
        String strLJII = LJII(str);
        if (strLJII == null) {
            return "#FF666666";
        }
        return strLJII;
    }

    public static String LJII(String str) {
        String strC = null;
        try {
            int length = str.length();
            if (length != 6) {
                if (length != 8) {
                    return null;
                }
            } else {
                str = "FF".concat(str);
            }
            Locale ENGLISH = Locale.ENGLISH;
            Intrinsics.checkNotNullExpressionValue(ENGLISH, "ENGLISH");
            String upperCase = str.toUpperCase(ENGLISH);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            strC = O.C("#", upperCase);
            return strC;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.mus18", "ada1tfucol", "java/lang/Exception", ProfileManager.VERSION);
            return strC;
        }
    }

    public final float LJIIIZ(float f) {
        if (f > 0.5d) {
            return ((InterpolatorC699110RNq) this.LIZIZ.getValue()).getInterpolation((1.0f - f) / 0.5f);
        }
        return ((InterpolatorC699110RNq) this.LIZ.getValue()).getInterpolation(f / 0.5f);
    }

    @Override // X.C0LEF
    public final String LIZIZ(C02HA[] parts) {
        Intrinsics.checkNotNullParameter(parts, "parts");
        try {
            JSONArray jSONArray = new JSONArray();
            ArrayList arrayList = new ArrayList(parts.length);
            for (C02HA c02ha : parts) {
                arrayList.add(jSONArray.put(GsonUtil.toJson(c02ha)));
            }
            if (jSONArray.length() == 0) {
                EnsureManager.ensureNotReachHere("MusicForwardingProtocolHelper generateProtocolString params is empty");
                return null;
            }
            return jSONArray.toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.mus18", "gepro21str", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere("MusicForwardingProtocolHelper generateProtocolString failed");
            return null;
        }
    }

    @Override // X.C0LEF
    public final String[] LIZJ(String protocolString) {
        Intrinsics.checkNotNullParameter(protocolString, "protocolString");
        try {
            JSONArray jSONArray = new JSONArray(protocolString);
            int length = jSONArray.length();
            String[] strArr = new String[length];
            for (int i = 0; i < length; i++) {
                strArr[i] = "";
            }
            int length2 = jSONArray.length();
            for (int i2 = 0; i2 < length2; i2++) {
                String strOptString = jSONArray.optString(i2);
                Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
                strArr[i2] = strOptString;
            }
            return strArr;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.mus18", "gsep1strpar20", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere("MusicForwardingProtocolHelper getSeparatedStringParts failed");
            return null;
        }
    }

    @Override // X.C0LEF
    public final String[] LJFF(int i) {
        float f;
        try {
            float[] fArr = new float[3];
            int iAlpha = Color.alpha(i);
            Color.colorToHSV(i, fArr);
            C21712719rW c21712719rW = new C21712719rW("MusicForwardingProtocolHelper");
            StringBuilder sb = new StringBuilder();
            sb.append("getCardBackGroundColorForUgc:");
            sb.append(i);
            sb.append(" to ");
            for (int i2 = 0; i2 < 3; i2++) {
                String.valueOf(fArr[i2]);
            }
            sb.append(Unit.INSTANCE);
            c21712719rW.d(sb.toString(), null);
            float f2 = fArr[2];
            if (f2 < 0.3f) {
                fArr[2] = 0.3f;
                fArr[1] = LJIIIIZZ(fArr[1], f2, 0.3f);
            }
            if (fArr[1] > 0.8f) {
                fArr[1] = 0.8f;
            }
            int iHSVToColor = Color.HSVToColor(fArr);
            float fRed = (((Color.red(iHSVToColor) * 0.299f) + (Color.green(iHSVToColor) * 0.587f)) + (Color.blue(iHSVToColor) * 0.114f)) / 255.0f;
            if (fRed > 0.5f) {
                f = ((fRed - 0.5f) / 0.5f) * 0.25f * fArr[2];
            } else {
                f = 0.0f;
            }
            float f3 = fArr[2];
            float f4 = (f3 - 0.05f) - f;
            float f5 = f4 - 0.15f;
            float fLJIIIIZZ = LJIIIIZZ(fArr[1], f3, f4);
            float fLJIIIIZZ2 = LJIIIIZZ(fArr[1], fArr[2], f5);
            String str = String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(Color.HSVToColor(iAlpha, new float[]{fArr[0], fLJIIIIZZ, f4}))}, 1));
            Intrinsics.checkNotNullExpressionValue(str, "format(...)");
            String str2 = String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(Color.HSVToColor(iAlpha, new float[]{fArr[0], fLJIIIIZZ2, f5}))}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            return new String[]{str, str2};
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ds.mus18", "gcarbacgrocolfoug", "java/lang/Exception", ProfileManager.VERSION);
            String str3 = String.format("#%08X", Arrays.copyOf(new Object[]{Integer.valueOf(i)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            return new String[]{str3, "#FF404040"};
        }
    }

    public final float LJIIIIZZ(float f, float f2, float f3) {
        float fLJIIIZ = LJIIIZ(f2);
        float fLJIIIZ2 = LJIIIZ(f3);
        if (fLJIIIZ2 > 0.0f) {
            f *= fLJIIIZ / fLJIIIZ2;
        }
        return RangesKt___RangesKt.coerceAtMost(f, 1.0f);
    }
}
