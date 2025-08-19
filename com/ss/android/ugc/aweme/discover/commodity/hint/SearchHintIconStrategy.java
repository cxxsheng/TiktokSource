package com.ss.android.ugc.aweme.discover.commodity.hint;

import X.C0WI0;
import X.C0WI1;
import X.C0Z1B;
import X.C1166810gMO;
import X.C2146908Mm;
import X.C502480JgR;
import X.C825010WHw;
import X.C825020WHx;
import X.C825030WHy;
import X.C825040WHz;
import X.C828280WUl;
import X.C938603ev;
import Y.AConsumerS107S0100000_20;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ReplacementSpan;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.ImageView;
import androidx.core.graphics.ColorUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.discover.commodity.hint.BorderStatus;
import com.ss.android.ugc.aweme.discover.commodity.hint.SearchHintIconStrategy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS378S0000000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONArray;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes14.dex */
public final class SearchHintIconStrategy {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"hybrid", "icon"});

    public static String LIZ(C1166810gMO c1166810gMO) {
        String str;
        if (c1166810gMO == null || (str = c1166810gMO.LJIIJ) == null) {
            return "";
        }
        return str;
    }

    public static String LIZIZ(C1166810gMO c1166810gMO) {
        String str;
        if (c1166810gMO == null || (str = c1166810gMO.LJI) == null) {
            return "";
        }
        return str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [T, java.lang.StringBuilder] */
    public static String LIZJ(C1166810gMO c1166810gMO) {
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObject;
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = new StringBuilder();
        if (c1166810gMO != null && (jSONObject = c1166810gMO.LJII) != null) {
            jSONArrayOptJSONArray = jSONObject.optJSONArray("segments");
        } else {
            jSONArrayOptJSONArray = null;
        }
        if (jSONArrayOptJSONArray == null) {
            String string = ((StringBuilder) objectRef.element).toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }
        C0Z1B.LIZ(jSONArrayOptJSONArray, new Function1<JSONObject, Unit>() { // from class: com.ss.android.ugc.aweme.discover.commodity.hint.SearchHintIconStrategy$getHintIconText$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject2) {
                JSONObject it = jSONObject2;
                Intrinsics.checkNotNullParameter(it, "it");
                objectRef.element.append(it.optString("words", ""));
                return Unit.INSTANCE;
            }
        });
        String string2 = ((StringBuilder) objectRef.element).toString();
        Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
        return string2;
    }

    @JvmStatic
    public static final String LIZLLL(C1166810gMO c1166810gMO) {
        String str;
        String strOptString = null;
        if (c1166810gMO == null) {
            str = null;
        } else {
            try {
                str = c1166810gMO.LJIILJJIL;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hin.sea76", "gsugtartabty", "java/lang/Exception", ProfileManager.VERSION);
                return strOptString;
            }
        }
        JSONObject jSONObjectLJII = LJII(str);
        if (jSONObjectLJII == null) {
            return null;
        }
        strOptString = jSONObjectLJII.optString("target_tab_type");
        return strOptString;
    }

    public static void LJ(EditText editText) {
        ViewGroup viewGroupLIZ;
        if (editText != null && (viewGroupLIZ = C2146908Mm.LIZ(editText)) != null) {
            Iterator<View> it = new C825020WHx(viewGroupLIZ).iterator();
            while (true) {
                C825010WHw c825010WHw = (C825010WHw) it;
                if (c825010WHw.hasNext()) {
                    View view = (View) c825010WHw.next();
                    if (CollectionsKt___CollectionsKt.contains(LIZ, view.getTag())) {
                        view.setVisibility(8);
                    }
                } else {
                    return;
                }
            }
        }
    }

    public static void LJI(EditText editText) {
        ViewGroup viewGroupLIZ;
        if (editText != null && (viewGroupLIZ = C2146908Mm.LIZ(editText)) != null) {
            Iterator<View> it = new C0WI1(viewGroupLIZ).iterator();
            while (true) {
                C0WI0 c0wi0 = (C0WI0) it;
                if (c0wi0.hasNext()) {
                    View view = (View) c0wi0.next();
                    if (CollectionsKt___CollectionsKt.contains(LIZ, view.getTag())) {
                        view.setVisibility(0);
                    }
                } else {
                    return;
                }
            }
        }
    }

    public static JSONObject LJII(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            try {
                return new JSONObject(str);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hin.sea76", "strtj", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public static void LJFF(final EditText editText, final C1166810gMO c1166810gMO, final Boolean bool) {
        ViewGroup viewGroupLIZ;
        if (editText == null) {
            return;
        }
        final CharSequence hint = editText.getHint();
        ViewGroup viewGroupLIZ2 = C2146908Mm.LIZ(editText);
        if (viewGroupLIZ2 != null) {
            Iterator<View> it = new C825040WHz(viewGroupLIZ2).iterator();
            while (true) {
                C825030WHy c825030WHy = (C825030WHy) it;
                if (!c825030WHy.hasNext()) {
                    break;
                }
                View view = (View) c825030WHy.next();
                if (CollectionsKt___CollectionsKt.contains(LIZ, view.getTag()) && (viewGroupLIZ = C2146908Mm.LIZ(editText)) != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLIZ, view);
                }
            }
        }
        if (hint != null && c1166810gMO != null && c1166810gMO.LIZ != null) {
            String str = c1166810gMO.LJI;
            int iHashCode = str.hashCode();
            if (iHashCode != -1202757124) {
                if (iHashCode != 3226745) {
                    if (iHashCode == 3556653 && str.equals("text")) {
                        TimonTransmit.android_view_View_post(editText, new Runnable() { // from class: X.0WUk
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                JSONObject jSONObject;
                                final JSONArray jSONArrayOptJSONArray;
                                final String strOptString;
                                final int iOptInt;
                                String strOptString2;
                                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(hint);
                                C828280WUl c828280WUl = C828280WUl.LIZ;
                                C1166810gMO c1166810gMO2 = c1166810gMO;
                                EditText editText2 = editText;
                                c828280WUl.getClass();
                                Intrinsics.checkNotNullParameter(editText2, "editText");
                                final SpannableStringBuilder spannableStringBuilder2 = new SpannableStringBuilder(" ");
                                if (c1166810gMO2 != null && (jSONObject = c1166810gMO2.LJII) != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("segments")) != null) {
                                    JSONObject jSONObject2 = c1166810gMO2.LJII;
                                    final String str2 = "";
                                    if (jSONObject2 == null || (strOptString = jSONObject2.optString("frame_argb")) == null) {
                                        strOptString = "";
                                    }
                                    JSONObject jSONObject3 = c1166810gMO2.LJII;
                                    if (jSONObject3 != null && (strOptString2 = jSONObject3.optString("bg_argb")) != null) {
                                        str2 = strOptString2;
                                    }
                                    JSONObject jSONObject4 = c1166810gMO2.LJII;
                                    if (jSONObject4 != null) {
                                        iOptInt = jSONObject4.optInt("tag_transparency", -1);
                                    } else {
                                        iOptInt = -1;
                                    }
                                    final Ref.IntRef intRef = new Ref.IntRef();
                                    intRef.element = 1;
                                    C0Z1B.LIZ(jSONArrayOptJSONArray, new Function1<JSONObject, Unit>() { // from class: com.ss.android.ugc.aweme.discover.commodity.hint.SearchHintIconHelper$getHintIconTextWithUI$1
                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(1);
                                        }

                                        @Override // kotlin.jvm.functions.Function1
                                        public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject5) {
                                            JSONObject it2 = jSONObject5;
                                            Intrinsics.checkNotNullParameter(it2, "it");
                                            int length = spannableStringBuilder2.length();
                                            String strOptString3 = it2.optString("words");
                                            String str3 = "";
                                            if (strOptString3 == null) {
                                                strOptString3 = "";
                                            }
                                            String strOptString4 = it2.optString("argb");
                                            if (strOptString4 != null) {
                                                str3 = strOptString4;
                                            }
                                            spannableStringBuilder2.append((CharSequence) strOptString3);
                                            spannableStringBuilder2.setSpan(new ReplacementSpan(UGFileUtilsKt.getContext(), strOptString, jSONArrayOptJSONArray.length(), intRef.element, str3, str2, iOptInt) { // from class: X.0Wmb
                                                public final float a;
                                                public final float b;
                                                public final float c;
                                                public int d;
                                                public final boolean e;
                                                public final int f;
                                                public final float g;
                                                public final int h;
                                                public final int i;
                                                public final BorderStatus j;

                                                public static int LIZJ(int i, int i2) {
                                                    String strSubstring;
                                                    String hexString = Integer.toHexString(i);
                                                    if (hexString.length() == 8) {
                                                        Intrinsics.checkNotNull(hexString);
                                                        strSubstring = hexString.substring(0, 2);
                                                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                                    } else {
                                                        strSubstring = "FF";
                                                    }
                                                    return ColorUtils.setAlphaComponent(i, (Integer.parseInt(strSubstring, 16) * i2) / 100);
                                                }

                                                @Override // android.text.style.ReplacementSpan
                                                public final int getSize(Paint paint, CharSequence charSequence, int i, int i2, Paint.FontMetricsInt fontMetricsInt) {
                                                    float fMeasureText;
                                                    float f;
                                                    float f2;
                                                    Intrinsics.checkNotNullParameter(paint, "paint");
                                                    int i3 = C837550Wmc.LIZ[this.j.ordinal()];
                                                    if (i3 != 1) {
                                                        if (i3 != 2) {
                                                            if (i3 != 3) {
                                                                if (i3 == 4) {
                                                                    fMeasureText = (int) paint.measureText(charSequence, i, i2);
                                                                    f = this.b;
                                                                } else {
                                                                    throw new NoWhenBranchMatchedException();
                                                                }
                                                            } else {
                                                                fMeasureText = (int) paint.measureText(charSequence, i, i2);
                                                                f = this.b;
                                                                f2 = 0;
                                                            }
                                                        } else {
                                                            fMeasureText = (int) paint.measureText(charSequence, i, i2);
                                                            f = this.b;
                                                        }
                                                        f2 = 1;
                                                    } else {
                                                        fMeasureText = (int) paint.measureText(charSequence, i, i2);
                                                        f = this.b;
                                                        f2 = 2;
                                                    }
                                                    int i4 = (int) (fMeasureText + (f * f2));
                                                    this.d = i4;
                                                    return i4;
                                                }

                                                public final void LIZ(Canvas canvas, float f, int i, Paint paint, boolean z, Float f2) {
                                                    float fFloatValue;
                                                    Path path;
                                                    if (f2 != null) {
                                                        fFloatValue = f2.floatValue();
                                                    } else {
                                                        fFloatValue = this.a;
                                                    }
                                                    if (z) {
                                                        paint.setColor(this.i);
                                                        paint.setStyle(Paint.Style.FILL);
                                                        paint.setStrokeWidth(0.0f);
                                                    } else {
                                                        paint.setColor(this.f);
                                                        paint.setStyle(Paint.Style.STROKE);
                                                        paint.setStrokeWidth(this.g);
                                                    }
                                                    if (this.j == BorderStatus.MIDDLE) {
                                                        float f3 = i;
                                                        float fAscent = (f3 - this.c) + paint.ascent();
                                                        float f4 = this.c;
                                                        float fDescent = (f3 - f4) + paint.descent();
                                                        float f5 = this.c;
                                                        canvas.drawRect(new Rect((int) f, (int) (fAscent - f4), (int) (f + this.d), (int) (((fDescent + f5) + f5) - f5)), paint);
                                                        return;
                                                    }
                                                    Float fValueOf = Float.valueOf(fFloatValue);
                                                    float f6 = i;
                                                    float fAscent2 = (f6 - this.c) + paint.ascent();
                                                    float f7 = this.c;
                                                    float f8 = fAscent2 - f7;
                                                    float f9 = this.d + f;
                                                    float fDescent2 = (f6 - f7) + paint.descent();
                                                    float f10 = this.c;
                                                    float f11 = ((fDescent2 + f10) + f10) - f10;
                                                    if (fValueOf != null) {
                                                        fValueOf.floatValue();
                                                        int i2 = C837550Wmc.LIZ[this.j.ordinal()];
                                                        if (i2 != 2) {
                                                            if (i2 != 4) {
                                                                path = new Path();
                                                                path.moveTo(f9 - fValueOf.floatValue(), f8);
                                                                path.lineTo(fValueOf.floatValue() + f, f8);
                                                                float f12 = 2;
                                                                path.arcTo(new RectF(f, f8, (fValueOf.floatValue() * f12) + f, (fValueOf.floatValue() * f12) + f8), -90.0f, -90.0f);
                                                                path.lineTo(f, f11 - fValueOf.floatValue());
                                                                path.arcTo(new RectF(f, f11 - (fValueOf.floatValue() * f12), (fValueOf.floatValue() * f12) + f, f11), 180.0f, -90.0f);
                                                                path.lineTo(f9 - fValueOf.floatValue(), f11);
                                                                path.moveTo(f9 - fValueOf.floatValue(), f8);
                                                                path.arcTo(new RectF(f9 - (fValueOf.floatValue() * f12), f8, f9, (fValueOf.floatValue() * f12) + f8), -90.0f, 90.0f);
                                                                path.lineTo(f9, f11 - fValueOf.floatValue());
                                                                path.arcTo(new RectF(f9 - (fValueOf.floatValue() * f12), f11 - (fValueOf.floatValue() * f12), f9, f11), 0.0f, 90.0f);
                                                            } else {
                                                                path = new Path();
                                                                path.moveTo(f, f8);
                                                                path.lineTo(f9 - fValueOf.floatValue(), f8);
                                                                float f13 = 2;
                                                                path.arcTo(new RectF(f9 - (fValueOf.floatValue() * f13), f8, f9, (fValueOf.floatValue() * f13) + f8), -90.0f, 90.0f);
                                                                path.lineTo(f9, f11 - (fValueOf.floatValue() * f13));
                                                                path.arcTo(new RectF(f9 - (fValueOf.floatValue() * f13), f11 - (fValueOf.floatValue() * f13), f9, f11), 0.0f, 90.0f);
                                                                path.lineTo(f, f11);
                                                            }
                                                        } else {
                                                            path = new Path();
                                                            path.moveTo(f9, f8);
                                                            path.lineTo(fValueOf.floatValue() + f, f8);
                                                            float f14 = 2;
                                                            path.arcTo(new RectF(f, f8, (fValueOf.floatValue() * f14) + f, (fValueOf.floatValue() * f14) + f8), -90.0f, -90.0f);
                                                            path.lineTo(f, f11 - fValueOf.floatValue());
                                                            path.arcTo(new RectF(f, f11 - (fValueOf.floatValue() * f14), (fValueOf.floatValue() * f14) + f, f11), 180.0f, -90.0f);
                                                            path.lineTo(f9, f11);
                                                        }
                                                    } else {
                                                        path = new Path();
                                                    }
                                                    canvas.drawPath(path, paint);
                                                }

                                                /* JADX WARN: Removed duplicated region for block: B:24:0x00b6  */
                                                {
                                                    /*
                                                        r5 = this;
                                                        java.lang.String r0 = "context"
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                                                        java.lang.String r0 = "borderColor"
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
                                                        java.lang.String r0 = "textColor"
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                                                        java.lang.String r0 = "backgroundColor"
                                                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                                                        r5.<init>()
                                                        r4 = 2
                                                        float r0 = X.C938603ev.LIZ(r4)
                                                        r5.a = r0
                                                        java.lang.String r0 = "#7FFF3B52"
                                                        int r3 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
                                                        int r2 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
                                                        java.lang.String r0 = "#0D161823"
                                                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r0)
                                                        android.content.res.Resources r0 = r6.getResources()
                                                        android.util.DisplayMetrics r1 = r0.getDisplayMetrics()
                                                        r0 = 1065353216(0x3f800000, float:1.0)
                                                        android.util.TypedValue.applyDimension(r4, r0, r1)
                                                        float r0 = X.C938603ev.LIZ(r4)
                                                        r5.b = r0
                                                        float r0 = X.C938603ev.LIZ(r4)
                                                        r5.c = r0
                                                        r5.f = r3
                                                        r0 = 1056964608(0x3f000000, float:0.5)
                                                        r5.g = r0
                                                        r5.h = r2
                                                        r0 = -1
                                                        r5.i = r0
                                                        com.ss.android.ugc.aweme.discover.commodity.hint.BorderStatus r2 = com.ss.android.ugc.aweme.discover.commodity.hint.BorderStatus.FULL
                                                        r5.j = r2
                                                        int r0 = r7.length()
                                                        r1 = 1
                                                        if (r0 <= 0) goto Lbe
                                                        int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r7)
                                                        r5.f = r0
                                                    L62:
                                                        int r0 = r10.length()
                                                        if (r0 <= 0) goto L6e
                                                        int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r10)
                                                        r5.h = r0
                                                    L6e:
                                                        int r0 = r11.length()
                                                        if (r0 <= 0) goto L7c
                                                        r5.e = r1
                                                        int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r11)
                                                        r5.i = r0
                                                    L7c:
                                                        com.bytedance.ies.abmock.ABManager r4 = com.bytedance.ies.abmock.ABManager.getInstance()
                                                        java.lang.String r3 = "search_hint_icon_alpha_settings"
                                                        r0 = 31744(0x7c00, float:4.4483E-41)
                                                        int r0 = r4.getIntValue(r1, r3, r0, r1)
                                                        if (r0 != r1) goto La8
                                                        if (r12 < 0) goto La8
                                                        r0 = 101(0x65, float:1.42E-43)
                                                        if (r12 >= r0) goto La8
                                                        int r0 = r5.f
                                                        int r0 = LIZJ(r0, r12)
                                                        r5.f = r0
                                                        int r0 = r5.h
                                                        int r0 = LIZJ(r0, r12)
                                                        r5.h = r0
                                                        int r0 = r5.i
                                                        int r0 = LIZJ(r0, r12)
                                                        r5.i = r0
                                                    La8:
                                                        if (r9 != r1) goto Laf
                                                        if (r9 != r8) goto Lb1
                                                    Lac:
                                                        r5.j = r2
                                                        return
                                                    Laf:
                                                        if (r9 != r1) goto Lb6
                                                    Lb1:
                                                        if (r8 <= r9) goto Lb6
                                                        com.ss.android.ugc.aweme.discover.commodity.hint.BorderStatus r2 = com.ss.android.ugc.aweme.discover.commodity.hint.BorderStatus.START
                                                        goto Lac
                                                    Lb6:
                                                        if (r9 != r8) goto Lbb
                                                        com.ss.android.ugc.aweme.discover.commodity.hint.BorderStatus r2 = com.ss.android.ugc.aweme.discover.commodity.hint.BorderStatus.END
                                                        goto Lac
                                                    Lbb:
                                                        com.ss.android.ugc.aweme.discover.commodity.hint.BorderStatus r2 = com.ss.android.ugc.aweme.discover.commodity.hint.BorderStatus.MIDDLE
                                                        goto Lac
                                                    Lbe:
                                                        r0 = 0
                                                        r5.g = r0
                                                        goto L62
                                                    */
                                                    throw new UnsupportedOperationException("Method not decompiled: X.C837540Wmb.<init>(android.content.Context, java.lang.String, int, int, java.lang.String, java.lang.String, int):void");
                                                }

                                                @Override // android.text.style.ReplacementSpan
                                                public final void draw(Canvas canvas, CharSequence charSequence, int i, int i2, float f, int i3, int i4, int i5, Paint paint) {
                                                    float f2;
                                                    CharSequence charSequence2 = charSequence;
                                                    Canvas canvas2 = canvas;
                                                    Intrinsics.checkNotNullParameter(canvas2, "canvas");
                                                    Intrinsics.checkNotNullParameter(paint, "paint");
                                                    int color = paint.getColor();
                                                    float strokeWidth = paint.getStrokeWidth();
                                                    paint.setColor(this.h);
                                                    paint.setStyle(Paint.Style.FILL);
                                                    paint.setStrokeWidth(strokeWidth);
                                                    if (charSequence2 == null) {
                                                        charSequence2 = "";
                                                    }
                                                    BorderStatus borderStatus = this.j;
                                                    int[] iArr = C837550Wmc.LIZ;
                                                    int i6 = iArr[borderStatus.ordinal()];
                                                    if (i6 != 1 && i6 != 2) {
                                                        if (i6 != 3 && i6 != 4) {
                                                            throw new NoWhenBranchMatchedException();
                                                        }
                                                        f2 = f;
                                                    } else {
                                                        f2 = this.b + f;
                                                    }
                                                    float f3 = i4;
                                                    canvas2.drawText(charSequence2, i, i2, f2, ((f3 - this.c) + paint.descent()) - this.c, paint);
                                                    paint.setColor(color);
                                                    paint.setStyle(Paint.Style.STROKE);
                                                    paint.setStrokeWidth(this.g);
                                                    paint.setAntiAlias(true);
                                                    int i7 = iArr[this.j.ordinal()];
                                                    if (i7 != 1) {
                                                        if (i7 != 2) {
                                                            if (i7 != 3) {
                                                                if (i7 == 4) {
                                                                    if (this.e) {
                                                                        canvas2 = canvas2;
                                                                        LIZ(canvas2, f, i4, paint, true, Float.valueOf(this.a));
                                                                    }
                                                                    if (this.g != 0.0f) {
                                                                        LIZ(canvas2, f, i4, paint, false, Float.valueOf(this.a));
                                                                        return;
                                                                    }
                                                                    return;
                                                                }
                                                                throw new NoWhenBranchMatchedException();
                                                            }
                                                            if (this.e) {
                                                                canvas2 = canvas2;
                                                                LIZ(canvas2, f, i4, paint, true, Float.valueOf(C938603ev.LIZ(0)));
                                                            }
                                                            if (this.g == 0.0f) {
                                                                return;
                                                            }
                                                            paint.setColor(this.f);
                                                            paint.setStyle(Paint.Style.STROKE);
                                                            paint.setStrokeWidth(this.g);
                                                            Path path = new Path();
                                                            path.moveTo(f, ((f3 - this.c) + paint.ascent()) - this.c);
                                                            path.lineTo(this.d + f, ((f3 - this.c) + paint.ascent()) - this.c);
                                                            canvas2.drawPath(path, paint);
                                                            Path path2 = new Path();
                                                            float fDescent = (f3 - this.c) + paint.descent();
                                                            float f4 = this.c;
                                                            path2.moveTo(f, ((fDescent + f4) + f4) - f4);
                                                            float fDescent2 = (f3 - this.c) + paint.descent();
                                                            float f5 = this.c;
                                                            path2.lineTo(this.d + f, ((fDescent2 + f5) + f5) - f5);
                                                            canvas2.drawPath(path2, paint);
                                                            return;
                                                        }
                                                        if (this.e) {
                                                            canvas2 = canvas2;
                                                            LIZ(canvas2, f, i4, paint, true, Float.valueOf(this.a));
                                                        }
                                                        if (this.g == 0.0f) {
                                                            return;
                                                        }
                                                        LIZ(canvas2, f, i4, paint, false, Float.valueOf(this.a));
                                                        return;
                                                    }
                                                    if (this.e) {
                                                        canvas2 = canvas2;
                                                        LIZ(canvas2, f, i4, paint, true, Float.valueOf(this.a));
                                                    }
                                                    if (this.g == 0.0f) {
                                                        return;
                                                    }
                                                    LIZ(canvas2, f, i4, paint, false, Float.valueOf(this.a));
                                                }
                                            }, length, spannableStringBuilder2.length(), 33);
                                            intRef.element++;
                                            return Unit.INSTANCE;
                                        }
                                    });
                                    spannableStringBuilder2.setSpan(new AbsoluteSizeSpan(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(2, 10, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 0, spannableStringBuilder2.length(), 33);
                                    if (C828280WUl.LIZIZ((int) editText2.getPaint().measureText(spannableStringBuilder2.toString()), editText2)) {
                                        spannableStringBuilder2 = new SpannableStringBuilder();
                                    }
                                }
                                SpannableStringBuilder spannableStringBuilderAppend = spannableStringBuilder.append((CharSequence) spannableStringBuilder2);
                                editText.setGravity(16);
                                editText.setHint(new SpannedString(SpannableString.valueOf(spannableStringBuilderAppend)));
                            }
                        });
                        return;
                    }
                    return;
                }
                if (!str.equals("icon")) {
                    return;
                }
                TimonTransmit.android_view_View_post(editText, new Runnable() { // from class: X.0WUh
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        String strOptString;
                        final int iOptInt;
                        final int iOptInt2;
                        JSONObject jSONObject;
                        JSONObject jSONObject2;
                        JSONObject jSONObject3;
                        JSONObject jSONObject4;
                        C828280WUl c828280WUl = C828280WUl.LIZ;
                        List<String> list = SearchHintIconStrategy.LIZ;
                        C1166810gMO c1166810gMO2 = c1166810gMO;
                        final int iOptInt3 = -1;
                        if (c1166810gMO2 != null && (jSONObject4 = c1166810gMO2.LJIIIIZZ) != null) {
                            iOptInt3 = jSONObject4.optInt("tag_transparency", -1);
                        }
                        C1166810gMO c1166810gMO3 = c1166810gMO;
                        if (c1166810gMO3 == null || (jSONObject3 = c1166810gMO3.LJIIIIZZ) == null || (strOptString = jSONObject3.optString("uri")) == null) {
                            strOptString = "";
                        }
                        final ViewGroup viewGroupLIZ3 = C2146908Mm.LIZ(editText);
                        final String string = hint.toString();
                        C1166810gMO c1166810gMO4 = c1166810gMO;
                        if (c1166810gMO4 != null && (jSONObject2 = c1166810gMO4.LJIIIIZZ) != null) {
                            iOptInt = jSONObject2.optInt("height");
                        } else {
                            iOptInt = 0;
                        }
                        C1166810gMO c1166810gMO5 = c1166810gMO;
                        if (c1166810gMO5 != null && (jSONObject = c1166810gMO5.LJIIIIZZ) != null) {
                            iOptInt2 = jSONObject.optInt("width");
                        } else {
                            iOptInt2 = 0;
                        }
                        final EditText tv = editText;
                        final int i = 3;
                        final Boolean bool2 = bool;
                        c828280WUl.getClass();
                        Intrinsics.checkNotNullParameter(tv, "tv");
                        if (strOptString.length() != 0) {
                            UrlModel urlModel = new UrlModel();
                            urlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(strOptString));
                            C834990WiU.LIZJ(0, urlModel).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS107S0100000_20((Function1) new Function1<C502480JgR, Unit>() { // from class: com.ss.android.ugc.aweme.discover.commodity.hint.SearchHintIconHelper$buildIconTag$2
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(1);
                                }

                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(C502480JgR c502480JgR) {
                                    int iLIZ = (int) C938603ev.LIZ(14);
                                    int i2 = (iOptInt2 * iLIZ) / iOptInt;
                                    Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(c502480JgR.LIZIZ, i2, iLIZ, true);
                                    Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap, "createScaledBitmap(...)");
                                    ImageView imageView = new ImageView(UGFileUtilsKt.getContext());
                                    imageView.setImageBitmap(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap);
                                    imageView.setTag("icon");
                                    C828280WUl c828280WUl2 = C828280WUl.LIZ;
                                    int i3 = iOptInt3;
                                    String str2 = string;
                                    EditText editText2 = tv;
                                    int i4 = i;
                                    ViewGroup viewGroup = viewGroupLIZ3;
                                    Boolean bool3 = bool2;
                                    Integer numValueOf = Integer.valueOf(i2);
                                    c828280WUl2.getClass();
                                    C828280WUl.LIZ(i3, str2, editText2, i4, viewGroup, bool3, imageView, numValueOf);
                                    return Unit.INSTANCE;
                                }
                            }, 15), new AConsumerS107S0100000_20((Function1) AFLambdaS378S0000000_20.get$arr$(78), 15));
                        }
                    }
                });
                return;
            }
            if (!str.equals("hybrid")) {
                return;
            }
            TimonTransmit.android_view_View_post(editText, new Runnable() { // from class: X.0WUi
                public CallbackRunnable _d_p;

                /* JADX WARN: Removed duplicated region for block: B:46:0x00d9  */
                @Override // java.lang.Runnable
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void run() {
                    /*
                        r15 = this;
                        X.0WUl r2 = X.C828280WUl.LIZ
                        java.util.List<java.lang.String> r0 = com.ss.android.ugc.aweme.discover.commodity.hint.SearchHintIconStrategy.LIZ
                        X.0gMO r0 = r2
                        r9 = -1
                        if (r0 == 0) goto L13
                        org.json.JSONObject r1 = r0.LJIIIIZZ
                        if (r1 == 0) goto L13
                        java.lang.String r0 = "tag_transparency"
                        int r9 = r1.optInt(r0, r9)
                    L13:
                        X.0gMO r8 = r2
                        if (r8 == 0) goto L23
                        org.json.JSONObject r1 = r8.LJIIIIZZ
                        if (r1 == 0) goto L23
                        java.lang.String r0 = "uri"
                        java.lang.String r6 = r1.optString(r0)
                        if (r6 != 0) goto L25
                    L23:
                        java.lang.String r6 = ""
                    L25:
                        java.lang.CharSequence r0 = r4
                        java.lang.String r10 = r0.toString()
                        android.widget.EditText r11 = r1
                        android.view.ViewGroup r12 = X.C2146908Mm.LIZ(r11)
                        java.lang.Boolean r13 = r3
                        r2.getClass()
                        java.lang.String r0 = "tv"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
                        java.lang.String r7 = com.ss.android.ugc.aweme.discover.commodity.hint.SearchHintIconStrategy.LIZJ(r8)
                        java.lang.String r5 = "#FFFFFF"
                        java.lang.String r4 = "segments"
                        r2 = 0
                        if (r8 == 0) goto Ldd
                        org.json.JSONObject r0 = r8.LJII
                        if (r0 == 0) goto Ldd
                        org.json.JSONArray r0 = r0.optJSONArray(r4)
                    L4e:
                        r3 = 0
                        if (r0 == 0) goto L64
                        org.json.JSONObject r1 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getJSONObject(r0, r3)
                        if (r1 == 0) goto Ldb
                        java.lang.String r0 = "argb"
                        java.lang.String r1 = r1.optString(r0, r5)
                    L5d:
                        boolean r0 = r1 instanceof java.lang.String
                        if (r0 == 0) goto L64
                        if (r1 == 0) goto L64
                        r5 = r1
                    L64:
                        if (r8 == 0) goto Ld9
                        org.json.JSONObject r0 = r8.LJII
                        if (r0 == 0) goto Ld9
                        org.json.JSONArray r0 = r0.optJSONArray(r4)
                        if (r0 == 0) goto Ld9
                        org.json.JSONObject r1 = com.bytedance.mt.protector.impl.JSONArrayProtectorUtils.getJSONObject(r0, r3)
                        if (r1 == 0) goto L80
                        java.lang.String r0 = "is_bold"
                        boolean r0 = r1.optBoolean(r0, r3)
                        java.lang.Boolean r2 = java.lang.Boolean.valueOf(r0)
                    L80:
                        boolean r0 = r2 instanceof java.lang.Boolean
                        if (r0 == 0) goto Ld9
                        if (r2 == 0) goto Ld9
                        boolean r1 = r2.booleanValue()
                    L8a:
                        com.bytedance.ies.dmt.ui.widget.DmtTextView r14 = new com.bytedance.ies.dmt.ui.widget.DmtTextView
                        android.content.Context r0 = com.bytedance.android.ug.UGFileUtilsKt.getContext()
                        r14.<init>(r0)
                        r14.setText(r7)
                        int r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(r5)
                        r14.setTextColor(r0)
                        r0 = 1092616192(0x41200000, float:10.0)
                        r14.setTextSize(r0)
                        if (r1 == 0) goto Ld6
                        android.graphics.Typeface r0 = android.graphics.Typeface.DEFAULT_BOLD
                    La6:
                        r14.setTypeface(r0)
                        int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r3)
                        int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r3, r3)
                        r14.measure(r1, r0)
                        int r1 = r14.getMeasuredWidth()
                        int r0 = r14.getMeasuredHeight()
                        r14.layout(r3, r3, r1, r0)
                        r0 = 1
                        r14.setDrawingCacheEnabled(r0)
                        r0 = 16
                        r14.setGravity(r0)
                        java.lang.String r0 = "hybrid"
                        r14.setTag(r0)
                        X.0WUj r8 = new X.0WUj
                        r8.<init>()
                        X.C1606740rnx.LIZ(r14, r6, r8)
                        return
                    Ld6:
                        android.graphics.Typeface r0 = android.graphics.Typeface.DEFAULT
                        goto La6
                    Ld9:
                        r1 = 0
                        goto L8a
                    Ldb:
                        r1 = r2
                        goto L5d
                    Ldd:
                        r0 = r2
                        goto L4e
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.RunnableC828250WUi.run():void");
                }
            });
        }
    }
}
