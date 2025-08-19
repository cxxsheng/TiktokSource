package com.bytedance.ies.ugc.aweme.dito.utils;

import X.C1910320zhb;
import X.InterfaceC1910530zhw;
import X.InterfaceC1910550zhy;
import android.R;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.util.DisplayMetrics;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.dito.core.viewmodel.DitoViewModel;
import com.bytedance.ies.ugc.aweme.dito.data.DitoNode;
import com.bytedance.ies.ugc.aweme.dito.data.DitoStyle;
import com.bytedance.ies.ugc.aweme.dito.exception.DitoWarnThrowable;
import com.bytedance.ies.ugc.aweme.dito.log.error.CONFIG_SCREEN_SIZE_ERROR;
import com.bytedance.ies.ugc.aweme.dito.log.error.STYLE_IMAGE_DRAW_ERROR;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes32.dex */
public final class DitoUIUtils {
    public static final DitoUIUtils INSTANCE = new DitoUIUtils();
    public static int LIZ = -1;
    public static int LIZIZ = -1;

    public static int LJFF(DitoViewModel ditoViewModel) {
        if (LIZ == -1) {
            LJII(ditoViewModel);
        }
        return LIZ;
    }

    public static Integer LJI(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        if (ViewCompat.isAttachedToWindow(view)) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
            return Integer.valueOf(iArr[1] + view.getHeight());
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static ViewGroup LIZLLL(ViewParent viewParent) {
        if (viewParent == 0) {
            return null;
        }
        ViewParent parent = viewParent.getParent();
        if (parent != null && parent.getParent() != null) {
            return LIZLLL(viewParent.getParent());
        }
        return (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById((View) viewParent, R.id.content);
    }

    public static void LJII(DitoViewModel ditoViewModel) {
        WindowManager windowManager;
        Application applicationLIZ = ApplicationUtil.LIZ();
        try {
            Object systemService = applicationLIZ.getSystemService("window");
            if ((systemService instanceof WindowManager) && (windowManager = (WindowManager) systemService) != null) {
                Display defaultDisplay = windowManager.getDefaultDisplay();
                if (defaultDisplay == null) {
                    return;
                }
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                LIZ = point.y;
                LIZIZ = point.x;
                return;
            }
            DisplayMetrics displayMetrics = applicationLIZ.getResources().getDisplayMetrics();
            LIZ = displayMetrics.heightPixels;
            LIZIZ = displayMetrics.widthPixels;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.ut.dit1", "inscrsi", "java/lang/Exception", ProfileManager.VERSION);
            if (ditoViewModel != null) {
                DitoExtUtilsKt.LJIIJ(ditoViewModel, CONFIG_SCREEN_SIZE_ERROR.LIZ, Log.getStackTraceString(e), new LinkedHashMap(), e, null);
            }
        }
    }

    public final List<View> getChildren(View view) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            IntRange intRangeUntil = RangesKt___RangesKt.until(0, viewGroup.getChildCount());
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                arrayList.add(viewGroup.getChildAt(((IntIterator) it).nextInt()));
            }
            return CollectionsKt___CollectionsKt.toList(arrayList);
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public static Integer LJ(DitoUIUtils ditoUIUtils, String color) {
        ditoUIUtils.getClass();
        Intrinsics.checkNotNullParameter(color, "color");
        char[] charArray = color.toCharArray();
        Intrinsics.checkNotNullExpressionValue(charArray, "toCharArray(...)");
        if (charArray[0] == '#') {
            try {
                return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(color));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.ut.dit1", "gcol", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(ApplicationUtil.LIZ().getResources(), color, "color", ApplicationUtil.LIZ().getPackageName());
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier != 0) {
            return Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(ApplicationUtil.LIZ().getResources(), iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier));
        }
        return null;
    }

    public static void LIZJ(Canvas c, Bitmap bitmap, Rect rect, Rect dest, DitoViewModel ditoViewModel) {
        Intrinsics.checkNotNullParameter(c, "c");
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        Intrinsics.checkNotNullParameter(dest, "dest");
        try {
            c.drawBitmap(bitmap, rect, dest, (Paint) null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.ut.dit1", "drabit", "java/lang/Throwable", ProfileManager.VERSION);
            if (ditoViewModel != null) {
                DitoExtUtilsKt.LJIIJ(ditoViewModel, STYLE_IMAGE_DRAW_ERROR.LIZ, null, new LinkedHashMap(), th, null);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZIZ(View view, C1910320zhb c1910320zhb, Map map, DitoViewModel ditoViewModel, Function1 function1) {
        DitoStyle style;
        String floatGravity;
        FrameLayout.LayoutParams layoutParams;
        DitoStyle style2;
        DitoStyle style3;
        InterfaceC1910530zhw interfaceC1910530zhw;
        DitoNode ditoNode;
        DitoStyle style4;
        DitoStyle style5;
        Drawable background;
        DitoStyle style6;
        InterfaceC1910550zhy interfaceC1910550zhy;
        if (view == 0 || c1910320zhb == null) {
            return;
        }
        DitoNode ditoNode2 = c1910320zhb.LIZ;
        DitoStyle style7 = null;
        if (ditoNode2 != null && (style6 = ditoNode2.getStyle()) != null && (view instanceof InterfaceC1910550zhy) && (interfaceC1910550zhy = (InterfaceC1910550zhy) view) != null) {
            style6.setPresetSize(interfaceC1910550zhy);
        }
        try {
            DitoNode ditoNode3 = c1910320zhb.LIZ;
            if (ditoNode3 != null && (style5 = ditoNode3.getStyle()) != null && (background = style5.getBackground(view, map, c1910320zhb.LIZIZ, ditoViewModel)) != null) {
                view.setBackground(background);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.dit.ut.dit1", "biditsty", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("node tag:");
            sb.append(c1910320zhb.LIZIZ);
            sb.append(",errorMsg:");
            sb.append(e.getMessage());
            sb.append(",style:");
            DitoNode ditoNode4 = c1910320zhb.LIZ;
            if (ditoNode4 != null) {
                style7 = ditoNode4.getStyle();
            }
            sb.append(style7);
            function1.invoke(new DitoWarnThrowable(StringBuilderCache.release(sb), e));
        }
        if ((view instanceof InterfaceC1910530zhw) && (interfaceC1910530zhw = (InterfaceC1910530zhw) view) != null && (ditoNode = c1910320zhb.LIZ) != null && (style4 = ditoNode.getStyle()) != null) {
            style4.setRadius(interfaceC1910530zhw);
            style4.setBorder(interfaceC1910530zhw, view.getContext(), map);
        }
        DitoNode ditoNode5 = c1910320zhb.LIZ;
        if (ditoNode5 != null && (style3 = ditoNode5.getStyle()) != null) {
            style3.setPadding(view);
        }
        DitoNode ditoNode6 = c1910320zhb.LIZ;
        if (ditoNode6 != null && (style2 = ditoNode6.getStyle()) != null) {
            style2.setMargin(view);
        }
        DitoNode ditoNode7 = c1910320zhb.LIZ;
        if (ditoNode7 != null && (style = ditoNode7.getStyle()) != null && (floatGravity = style.getFloatGravity()) != null) {
            ViewGroup.LayoutParams layoutParams2 = view.getLayoutParams();
            if ((layoutParams2 instanceof FrameLayout.LayoutParams) && (layoutParams = (FrameLayout.LayoutParams) layoutParams2) != null) {
                List<String> listSplit$default = StringsKt__StringsKt.split$default((CharSequence) floatGravity, new String[]{"|"}, false, 0, 6, (Object) null);
                ArrayList arrayList = new ArrayList();
                for (String str : listSplit$default) {
                    switch (str.hashCode()) {
                        case -1383228885:
                            if (str.equals("bottom")) {
                                arrayList.add(80);
                                break;
                            } else {
                                break;
                            }
                        case -1364013995:
                            if (str.equals("center")) {
                                arrayList.add(17);
                                break;
                            } else {
                                break;
                            }
                        case 100571:
                            if (str.equals("end")) {
                                arrayList.add(8388613);
                                break;
                            } else {
                                break;
                            }
                        case 115029:
                            if (str.equals("top")) {
                                arrayList.add(48);
                                break;
                            } else {
                                break;
                            }
                        case 109757538:
                            if (str.equals("start")) {
                                arrayList.add(8388611);
                                break;
                            } else {
                                break;
                            }
                    }
                }
                int size = arrayList.size();
                int iIntValue = -1;
                for (int i = 0; i < size; i++) {
                    if (i == 0) {
                        iIntValue = ((Number) arrayList.get(i)).intValue();
                    } else {
                        iIntValue |= ((Number) arrayList.get(i)).intValue();
                    }
                }
                layoutParams.gravity = iIntValue;
                layoutParams.width = -2;
                layoutParams.height = -2;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C1910320zhb LIZ(View view, C1910320zhb c1910320zhb, int i, int i2, Map map, boolean z, Function1 function1) {
        DitoStyle style;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Boolean boolValueOf;
        C1910320zhb c1910320zhb2;
        int i3;
        int i4;
        int i5;
        Object next;
        Object next2;
        C1910320zhb c1910320zhbLJIILIIL;
        DitoStyle style2;
        List<Float> cornerRadius;
        InterfaceC1910530zhw interfaceC1910530zhw;
        DitoNode ditoNode;
        DitoStyle style3 = null;
        if (view == 0 || c1910320zhb == null) {
            return null;
        }
        C1910320zhb c1910320zhbLJIIL = c1910320zhb.LJIIL();
        if (c1910320zhbLJIIL != null) {
            try {
                DitoNode ditoNode2 = c1910320zhbLJIIL.LIZ;
                if (ditoNode2 != null && (style = ditoNode2.getStyle()) != null) {
                    Context context = view.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    Drawable groupBackground = style.getGroupBackground(context, map);
                    if (groupBackground != null) {
                        view.setBackground(groupBackground);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.dit.ut.dit1", "biditgrsty", "java/lang/Throwable", ProfileManager.VERSION);
                if (function1 != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("node tag:");
                    sb.append(c1910320zhb.LIZIZ);
                    sb.append(".errorMsg:");
                    sb.append(th.getMessage());
                    sb.append(",style:");
                    DitoNode ditoNode3 = c1910320zhbLJIIL.LIZ;
                    if (ditoNode3 != null) {
                        style3 = ditoNode3.getStyle();
                    }
                    sb.append(style3);
                    function1.invoke(new DitoWarnThrowable(StringBuilderCache.release(sb), th));
                }
            }
        }
        C1910320zhb c1910320zhb3 = c1910320zhb.LIZJ;
        if (c1910320zhb3 != null) {
            if (c1910320zhbLJIIL == null) {
                c1910320zhbLJIILIIL = c1910320zhb.LJIILIIL();
                if (c1910320zhbLJIILIIL != null) {
                }
            } else {
                c1910320zhbLJIILIIL = c1910320zhbLJIIL;
            }
            DitoNode ditoNode4 = c1910320zhbLJIILIIL.LIZ;
            if (ditoNode4 != null && (style2 = ditoNode4.getStyle()) != null && (cornerRadius = style2.getCornerRadius()) != null && cornerRadius.size() == 4) {
                int iLJII = c1910320zhbLJIILIIL.LJII();
                List<Float> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f));
                int iLJIIIIZZ = c1910320zhbLJIILIIL.LJIIIIZZ(c1910320zhb);
                int iLJIIIIZZ2 = c1910320zhb.LIZJ.LJIIIIZZ(c1910320zhb);
                if (iLJIIIIZZ != -1) {
                    if (i == 1 || ((ditoNode = c1910320zhb3.LIZ) != null && !ditoNode.getMultiColumn())) {
                        if (iLJIIIIZZ == 0) {
                            listMutableListOf.set(0, cornerRadius.get(0));
                            listMutableListOf.set(1, cornerRadius.get(1));
                        }
                        if (iLJIIIIZZ == iLJII - 1) {
                            listMutableListOf.set(2, cornerRadius.get(2));
                            listMutableListOf.set(3, cornerRadius.get(3));
                        }
                    } else {
                        if (iLJIIIIZZ == 0 && iLJIIIIZZ2 == 0) {
                            listMutableListOf.set(0, cornerRadius.get(0));
                        }
                        int i6 = i - 1;
                        if (iLJIIIIZZ == i6 && iLJIIIIZZ2 == i6) {
                            listMutableListOf.set(1, cornerRadius.get(1));
                        }
                    }
                    if ((view instanceof InterfaceC1910530zhw) && (interfaceC1910530zhw = (InterfaceC1910530zhw) view) != null) {
                        interfaceC1910530zhw.setRadius(listMutableListOf);
                    }
                    c1910320zhbLJIIL = c1910320zhbLJIILIIL;
                }
            }
        }
        if (c1910320zhb.LIZJ != null) {
            List listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f));
            List listMutableListOf3 = CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f));
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                List<Float> listMutableListOf4 = CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f));
                List<Float> listMutableListOf5 = CollectionsKt__CollectionsKt.mutableListOf(Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f), Float.valueOf(0.0f));
                DitoNode ditoNode5 = c1910320zhb.LIZJ.LIZ;
                if (ditoNode5 != null) {
                    boolValueOf = Boolean.valueOf(ditoNode5.getMultiColumn());
                } else {
                    boolValueOf = null;
                }
                C1910320zhb c1910320zhb4 = c1910320zhb.LIZJ;
                c1910320zhb4.LJIILJJIL(c1910320zhb, i, boolValueOf, listMutableListOf5, listMutableListOf4, c1910320zhbLJIIL, Intrinsics.areEqual(c1910320zhbLJIIL, c1910320zhb4), z);
                if (c1910320zhbLJIIL == null) {
                    c1910320zhb2 = c1910320zhb.LIZJ;
                } else {
                    c1910320zhb2 = c1910320zhbLJIIL;
                }
                int iLJIIIIZZ3 = c1910320zhb2.LJIIIIZZ(c1910320zhb);
                int iLJIIIIZZ4 = c1910320zhb.LIZJ.LJIIIIZZ(c1910320zhb);
                if (i != 1 && !Intrinsics.areEqual(boolValueOf, Boolean.FALSE)) {
                    if (iLJIIIIZZ4 == 0) {
                        i4 = 0;
                        listMutableListOf2.set(0, listMutableListOf5.get(0));
                        listMutableListOf3.set(0, listMutableListOf4.get(0));
                        listMutableListOf3.set(1, listMutableListOf4.get(1));
                        if (iLJIIIIZZ3 == 0) {
                            listMutableListOf2.set(1, listMutableListOf5.get(1));
                        }
                        i3 = 2;
                    } else {
                        i4 = 0;
                        int i7 = (-1) + i;
                        if (iLJIIIIZZ4 == i7) {
                            i3 = 2;
                            listMutableListOf2.set(2, listMutableListOf5.get(2));
                            listMutableListOf3.set(2, listMutableListOf4.get(2));
                            listMutableListOf3.set(1, listMutableListOf4.get(1));
                            if (iLJIIIIZZ3 == i7) {
                                listMutableListOf2.set(1, listMutableListOf5.get(1));
                            }
                        } else {
                            i3 = 2;
                            if (i2 == 0) {
                                listMutableListOf2.set(0, listMutableListOf5.get(0));
                                i5 = 3;
                                listMutableListOf2.set(3, listMutableListOf5.get(3));
                                listMutableListOf3.set(0, listMutableListOf4.get(0));
                                listMutableListOf3.set(3, listMutableListOf4.get(3));
                            } else {
                                i5 = 3;
                                listMutableListOf2.set(2, listMutableListOf5.get(2));
                                listMutableListOf2.set(3, listMutableListOf5.get(3));
                                listMutableListOf3.set(2, listMutableListOf4.get(2));
                                listMutableListOf3.set(3, listMutableListOf4.get(3));
                            }
                        }
                    }
                    i5 = 3;
                } else {
                    i3 = 2;
                    i4 = 0;
                    i5 = 3;
                    if (iLJIIIIZZ3 == 0) {
                        listMutableListOf2.set(0, listMutableListOf5.get(0));
                        listMutableListOf2.set(1, listMutableListOf5.get(1));
                        listMutableListOf2.set(2, listMutableListOf5.get(2));
                        listMutableListOf3.set(0, listMutableListOf4.get(0));
                        listMutableListOf3.set(1, listMutableListOf4.get(1));
                        listMutableListOf3.set(2, listMutableListOf4.get(2));
                    } else if (iLJIIIIZZ3 == CollectionsKt__CollectionsKt.getLastIndex(c1910320zhb.LIZJ.LIZLLL)) {
                        listMutableListOf2.set(2, listMutableListOf5.get(2));
                        listMutableListOf2.set(3, listMutableListOf5.get(3));
                        listMutableListOf2.set(0, listMutableListOf5.get(0));
                        listMutableListOf3.set(2, listMutableListOf4.get(2));
                        listMutableListOf3.set(3, listMutableListOf4.get(3));
                        listMutableListOf3.set(0, listMutableListOf4.get(0));
                    } else {
                        listMutableListOf2.set(0, listMutableListOf5.get(0));
                        listMutableListOf2.set(2, listMutableListOf5.get(2));
                        listMutableListOf3.set(0, listMutableListOf4.get(0));
                        listMutableListOf3.set(2, listMutableListOf4.get(2));
                    }
                }
                Iterator it = listMutableListOf3.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((Number) next).floatValue() != 0.0f) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                Float f = (Float) next;
                if (f != null) {
                    f.floatValue();
                    view.setPadding(DimensUtilKt.LIZ((Number) listMutableListOf3.get(i4)), DimensUtilKt.LIZ((Number) listMutableListOf3.get(1)), DimensUtilKt.LIZ((Number) listMutableListOf3.get(i3)), DimensUtilKt.LIZ((Number) listMutableListOf3.get(i5)));
                }
                Iterator it2 = listMutableListOf2.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        next2 = it2.next();
                        if (((Number) next2).floatValue() != 0.0f) {
                            break;
                        }
                    } else {
                        next2 = null;
                        break;
                    }
                }
                Float f2 = (Float) next2;
                if (f2 != null) {
                    f2.floatValue();
                    marginLayoutParams.setMargins(DimensUtilKt.LIZ((Number) listMutableListOf2.get(i4)), DimensUtilKt.LIZ((Number) listMutableListOf2.get(1)), DimensUtilKt.LIZ((Number) listMutableListOf2.get(i3)), DimensUtilKt.LIZ((Number) listMutableListOf2.get(i5)));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                }
            }
        }
        return c1910320zhbLJIIL;
    }
}
