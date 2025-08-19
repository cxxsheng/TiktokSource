package com.bytedance.ies.ugc.aweme.dito.utils;

import X.C1909840zgp;
import X.C1910030zh8;
import X.InterfaceC1910110zhG;
import X.InterfaceC1911780zjx;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.Dito;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoStyle;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS510S0200000_37;
import kotlin.jvm.internal.ALambdaS972S0100000_35;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class DitoStyleParser {
    public static final /* synthetic */ int LIZ = 0;

    public static Integer LJ(String str) {
        boolean z;
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (!z) {
            try {
                return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(str));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.ut.dit11", "par5col", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
        return null;
    }

    public static float[] LIZIZ(float[] fArr, float[] fArr2) {
        if (fArr2 != null && fArr2.length != 0) {
            List list = ArraysKt___ArraysKt.toList(fArr2);
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Float.valueOf(RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtMost(((Number) it.next()).floatValue() / 100, 1.0f), 0.0f)));
            }
            return CollectionsKt___CollectionsKt.toFloatArray(arrayList);
        }
        if (fArr != null && fArr.length != 0) {
            return new float[fArr.length];
        }
        return null;
    }

    public static LayerDrawable LIZ(Drawable drawable, Drawable drawable2, Drawable drawable3) {
        ArrayList arrayList = new ArrayList();
        if (drawable != null) {
            arrayList.add(drawable);
        }
        if (drawable2 != null) {
            arrayList.add(drawable2);
        }
        if (drawable3 != null) {
            arrayList.add(drawable3);
        }
        if (!arrayList.isEmpty()) {
            return new LayerDrawable((Drawable[]) arrayList.toArray(new Drawable[0]));
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0031 A[PHI: r3
      0x0031: PHI (r3v1 java.lang.Integer) = (r3v0 java.lang.Integer), (r3v2 java.lang.Integer) binds: [B:14:0x002f, B:10:0x0018] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.Bitmap LIZJ(android.graphics.Bitmap r4, float r5, com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel r6) {
        /*
            r2 = 0
            if (r4 != 0) goto L4
            return r2
        L4:
            com.bytedance.ies.ugc.aweme.dito.core.DitoFragment r0 = r6.a
            androidx.recyclerview.widget.RecyclerView r0 = r0.l
            if (r0 == 0) goto L1a
            int r0 = r0.getWidth()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            if (r3 == 0) goto L1a
            int r0 = r3.intValue()
            if (r0 != 0) goto L31
        L1a:
            com.bytedance.ies.ugc.aweme.dito.core.DitoFragment r1 = r6.a
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout r0 = r1.YV()
            if (r0 == 0) goto L57
            int r0 = r0.getWidth()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            if (r3 == 0) goto L57
        L31:
            int r0 = r3.intValue()
            if (r0 == 0) goto L57
            int r1 = r4.getWidth()
            int r0 = r3.intValue()
            if (r1 == r0) goto L56
            r0 = 0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            r2 = 1
            if (r0 == 0) goto L56
            int r0 = r3.intValue()
            float r0 = (float) r0
            float r0 = r0 / r5
            int r1 = (int) r0
            int r0 = r3.intValue()
            android.graphics.Bitmap r4 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createScaledBitmap(r4, r0, r1, r2)
        L56:
            return r4
        L57:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.dito.utils.DitoStyleParser.LIZJ(android.graphics.Bitmap, float, com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel):android.graphics.Bitmap");
    }

    public static C1910030zh8 LJII(DitoStyle ditoStyle, DitoViewModel viewModel, C1910030zh8 c1910030zh8) {
        boolean z;
        float[] fArr;
        Bitmap bitmap;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        final C1910030zh8 c1910030zh82 = new C1910030zh8();
        Integer numLJ = LJ(C1909840zgp.LIZLLL(viewModel.a.getContext(), ditoStyle.getNodeBackgroundColor(), viewModel.LIZIZ()));
        if (numLJ != null) {
            int iIntValue = numLJ.intValue();
            Paint paint = new Paint();
            paint.setColor(iIntValue);
            paint.setAntiAlias(true);
            c1910030zh82.LIZ = paint;
        }
        String imageUrl = ditoStyle.getImageUrl();
        c1910030zh82.LIZIZ = imageUrl;
        Context context = viewModel.a.getContext();
        final ALambdaS510S0200000_37 aLambdaS510S0200000_37 = new ALambdaS510S0200000_37(c1910030zh82, viewModel, 28);
        if (imageUrl != null && imageUrl.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        ArrayList arrayList = null;
        if (!z && context != null) {
            if (c1910030zh8 != null && Intrinsics.areEqual(imageUrl, c1910030zh8.LIZIZ) && (bitmap = c1910030zh8.LIZJ) != null) {
                aLambdaS510S0200000_37.invoke(bitmap);
            } else {
                Dito dito = Dito.LIZ;
                InterfaceC1910110zhG interfaceC1910110zhG = (InterfaceC1910110zhG) Dito.LIZ().LIZ(InterfaceC1910110zhG.class);
                if (interfaceC1910110zhG != null) {
                    interfaceC1910110zhG.LIZIZ(imageUrl, context, new InterfaceC1911780zjx() { // from class: X.0zhE
                        @Override // X.InterfaceC1911780zjx
                        public final void onFail() {
                        }

                        @Override // X.InterfaceC1911780zjx
                        public final void onCompleted(Bitmap bitmap2) {
                            aLambdaS510S0200000_37.invoke(bitmap2);
                        }
                    });
                }
            }
        } else {
            aLambdaS510S0200000_37.invoke(null);
        }
        LJI(ditoStyle.getLinearGradient(), viewModel.a.getContext(), viewModel.LIZIZ(), new Function4<LinearOrientation, int[], float[], float[], Unit>() { // from class: com.bytedance.ies.ugc.aweme.dito.utils.DitoStyleParser$toGroupBackgroundData$1$1$3
            {
                super(4);
            }

            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LinearOrientation linearOrientation, int[] iArr, float[] fArr2, float[] fArr3) {
                float[] fArr4 = fArr2;
                C1910030zh8 c1910030zh83 = c1910030zh82;
                c1910030zh83.LJII = linearOrientation;
                c1910030zh83.LJIIIIZZ = iArr;
                c1910030zh83.LJIIIZ = fArr4;
                c1910030zh83.LJIIJ = DitoStyleParser.LIZIZ(fArr4, fArr3);
                return Unit.INSTANCE;
            }
        });
        List<Float> cornerRadius = ditoStyle.getCornerRadius();
        if (cornerRadius != null && cornerRadius.size() == 4) {
            fArr = new float[]{DimensUtilKt.LIZ(cornerRadius.get(0)), DimensUtilKt.LIZ(cornerRadius.get(0)), DimensUtilKt.LIZ(cornerRadius.get(1)), DimensUtilKt.LIZ(cornerRadius.get(1)), DimensUtilKt.LIZ(cornerRadius.get(2)), DimensUtilKt.LIZ(cornerRadius.get(2)), DimensUtilKt.LIZ(cornerRadius.get(3)), DimensUtilKt.LIZ(cornerRadius.get(3))};
        } else {
            fArr = null;
        }
        c1910030zh82.LJIILL = fArr;
        LJFF(viewModel.a.getContext(), ditoStyle.getBorder(), viewModel.LIZIZ(), new ALambdaS972S0100000_35(c1910030zh82, 25));
        List<Float> margin = ditoStyle.getMargin();
        if (margin != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(margin, 10));
            Iterator<T> it = margin.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(DimensUtilKt.LIZ(Float.valueOf(((Number) it.next()).floatValue()))));
            }
        }
        c1910030zh82.LJIJI = arrayList;
        return c1910030zh82;
    }

    public static void LJFF(Context context, String str, Map map, Function2 result) {
        String string;
        String strReplace;
        List listSplit$default;
        Float fValueOf;
        String strRemoveSuffix;
        Float floatOrNull;
        Intrinsics.checkNotNullParameter(result, "result");
        if (str != null && (string = StringsKt__StringsKt.trim((CharSequence) str).toString()) != null && (strReplace = new Regex("\\s+").replace(string, " ")) != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) strReplace, new String[]{" "}, false, 0, 6, (Object) null)) != null && listSplit$default.size() == 2) {
            String str2 = (String) listSplit$default.get(0);
            if (str2 != null && (strRemoveSuffix = StringsKt__StringsKt.removeSuffix(str2, (CharSequence) "px")) != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strRemoveSuffix)) != null) {
                fValueOf = Float.valueOf(DimensUtilKt.LIZ(floatOrNull));
            } else {
                fValueOf = null;
            }
            result.invoke(LJ(C1909840zgp.LIZLLL(context, (String) listSplit$default.get(1), map)), fValueOf);
        }
    }

    public static void LJI(String str, Context context, Map map, Function4 result) {
        float[] floatArray;
        String strRemoveSuffix;
        Float floatOrNull;
        String strRemoveSuffix2;
        Float floatOrNull2;
        Float fValueOf;
        Intrinsics.checkNotNullParameter(result, "result");
        int i = 1;
        if (str == null || str.length() == 0 || !StringsKt__StringsJVMKt.startsWith(str, "linear-gradient", true)) {
            return;
        }
        LinearOrientation linearOrientation = LinearOrientation.ORIENTATION_BOTTOM;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        float[] floatArray2 = null;
        try {
            String strSubstring = str.substring(StringsKt__StringsKt.indexOf$default((CharSequence) str, "(", 0, false, 6, (Object) null) + 1, StringsKt__StringsKt.indexOf$default((CharSequence) str, ")", 0, false, 6, (Object) null));
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsKt.trim((CharSequence) strSubstring).toString(), new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null);
            ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listSplit$default, 10));
            Iterator it = listSplit$default.iterator();
            while (it.hasNext()) {
                arrayList4.add(StringsKt__StringsKt.trim((CharSequence) new Regex("\\s+").replace((String) it.next(), " ")).toString());
            }
            String[] strArr = (String[]) arrayList4.toArray(new String[0]);
            if (strArr != null) {
                int length = strArr.length;
                int i2 = 0;
                int i3 = 0;
                while (i2 < length) {
                    String str2 = strArr[i2];
                    int i4 = i3 + 1;
                    if (i3 == 0 && StringsKt__StringsJVMKt.startsWith$default(str2, "to", false, 2, floatArray2)) {
                        LinearOrientation[] linearOrientationArrValues = LinearOrientation.values();
                        int length2 = linearOrientationArrValues.length;
                        int i5 = 0;
                        while (true) {
                            if (i5 < length2) {
                                linearOrientation = linearOrientationArrValues[i5];
                                if (Intrinsics.areEqual(linearOrientation.getOrientation(), str2)) {
                                    break;
                                } else {
                                    i5++;
                                }
                            } else {
                                linearOrientation = LinearOrientation.ORIENTATION_BOTTOM;
                                break;
                            }
                        }
                    } else {
                        List listSplit$default2 = StringsKt__StringsKt.split$default((CharSequence) str2, new String[]{" "}, false, 0, 6, (Object) floatArray2);
                        if (!listSplit$default2.isEmpty()) {
                            Integer numLJ = LJ(C1909840zgp.LIZLLL(context, (String) listSplit$default2.get(0), map));
                            if (numLJ != null) {
                                arrayList.add(Integer.valueOf(numLJ.intValue()));
                            }
                            if (listSplit$default2.size() > i) {
                                String str3 = (String) listSplit$default2.get(i);
                                floatArray2 = null;
                                if (StringsKt__StringsJVMKt.endsWith$default(str3, "px", false, 2, null)) {
                                    if (str3 != null && (strRemoveSuffix2 = StringsKt__StringsKt.removeSuffix(str3, (CharSequence) "px")) != null && (floatOrNull2 = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strRemoveSuffix2)) != null && (fValueOf = Float.valueOf(DimensUtilKt.LIZ(floatOrNull2))) != null) {
                                        arrayList2.add(Float.valueOf(fValueOf.floatValue()));
                                    }
                                } else if (StringsKt__StringsJVMKt.endsWith$default(str3, "%", false, 2, null) && str3 != null && (strRemoveSuffix = StringsKt__StringsKt.removeSuffix(str3, (CharSequence) "%")) != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(strRemoveSuffix)) != null) {
                                    arrayList3.add(Float.valueOf(floatOrNull.floatValue()));
                                }
                            }
                        }
                        i2++;
                        i3 = i4;
                        i = 1;
                    }
                    floatArray2 = null;
                    i2++;
                    i3 = i4;
                    i = 1;
                }
            }
        } catch (IndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.ut.dit11", "par5tar", "java/lang/IndexOutOfBoundsException", ProfileManager.VERSION);
        }
        int[] intArray = CollectionsKt___CollectionsKt.toIntArray(arrayList);
        if (arrayList.size() != arrayList2.size()) {
            floatArray = floatArray2;
        } else {
            floatArray = CollectionsKt___CollectionsKt.toFloatArray(arrayList2);
        }
        if (arrayList.size() == arrayList3.size()) {
            floatArray2 = CollectionsKt___CollectionsKt.toFloatArray(arrayList3);
        }
        result.invoke(linearOrientation, intArray, floatArray, floatArray2);
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:5:0x0022. Please report as an issue. */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:6:0x0025  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static android.graphics.LinearGradient LIZLLL(final android.graphics.Rect r11, final com.bytedance.ies.ugc.aweme.dito.utils.LinearOrientation r12, final float[] r13, final float[] r14, final int[] r15) {
        /*
            java.lang.String r0 = "boundsRect"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.lang.String r0 = "colors"
            r7 = r15
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            kotlin.jvm.internal.Ref$ObjectRef r6 = new kotlin.jvm.internal.Ref$ObjectRef
            r6.<init>()
            com.bytedance.ies.ugc.aweme.dito.utils.DitoStyleParser$getLinearGradient$1 r5 = new com.bytedance.ies.ugc.aweme.dito.utils.DitoStyleParser$getLinearGradient$1
            r10 = r14
            r9 = r13
            r8 = r12
            r5.<init>()
            if (r8 == 0) goto L25
            int[] r1 = X.C1910010zh6.LIZ
            int r0 = r8.ordinal()
            r0 = r1[r0]
            switch(r0) {
                case 1: goto L95;
                case 2: goto L8c;
                case 3: goto L81;
                case 4: goto L78;
                case 5: goto L6b;
                case 6: goto L5f;
                case 7: goto L53;
                case 8: goto L47;
                default: goto L25;
            }
        L25:
            int r0 = r11.left
            float r1 = (float) r0
            int r0 = r11.top
            float r2 = (float) r0
            int r0 = r11.bottom
        L2d:
            float r0 = (float) r0
            r4 = r1
        L2f:
            java.lang.Float r3 = java.lang.Float.valueOf(r1)
            java.lang.Float r2 = java.lang.Float.valueOf(r2)
            java.lang.Float r1 = java.lang.Float.valueOf(r4)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            r5.invoke(r3, r2, r1, r0)
            T r0 = r6.element
            android.graphics.LinearGradient r0 = (android.graphics.LinearGradient) r0
            return r0
        L47:
            int r0 = r11.right
            float r1 = (float) r0
            int r0 = r11.bottom
            float r2 = (float) r0
            int r0 = r11.left
            float r4 = (float) r0
            int r0 = r11.top
            goto L76
        L53:
            int r0 = r11.right
            float r1 = (float) r0
            int r0 = r11.top
            float r2 = (float) r0
            int r0 = r11.left
            float r4 = (float) r0
            int r0 = r11.bottom
            goto L76
        L5f:
            int r0 = r11.left
            float r1 = (float) r0
            int r0 = r11.bottom
            float r2 = (float) r0
            int r0 = r11.right
            float r4 = (float) r0
            int r0 = r11.top
            goto L76
        L6b:
            int r0 = r11.left
            float r1 = (float) r0
            int r0 = r11.top
            float r2 = (float) r0
            int r0 = r11.right
            float r4 = (float) r0
            int r0 = r11.bottom
        L76:
            float r0 = (float) r0
            goto L2f
        L78:
            int r0 = r11.right
            float r1 = (float) r0
            int r0 = r11.top
            float r2 = (float) r0
            int r0 = r11.left
            goto L89
        L81:
            int r0 = r11.left
            float r1 = (float) r0
            int r0 = r11.top
            float r2 = (float) r0
            int r0 = r11.right
        L89:
            float r4 = (float) r0
            r0 = r2
            goto L2f
        L8c:
            int r0 = r11.left
            float r1 = (float) r0
            int r0 = r11.bottom
            float r2 = (float) r0
            int r0 = r11.top
            goto L2d
        L95:
            int r0 = r11.left
            float r1 = (float) r0
            int r0 = r11.top
            float r2 = (float) r0
            int r0 = r11.bottom
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.ies.ugc.aweme.dito.utils.DitoStyleParser.LIZLLL(android.graphics.Rect, com.bytedance.ies.ugc.aweme.dito.utils.LinearOrientation, float[], float[], int[]):android.graphics.LinearGradient");
    }
}
