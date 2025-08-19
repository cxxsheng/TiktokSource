package com.ss.android.ugc.aweme.adaptation;

import X.C0LLV;
import X.C1G59;
import X.C2268221DjV;
import X.C429830GmY;
import X.C530450KkS;
import X.C542520L9j;
import X.C542540L9l;
import X.C706770RhA;
import X.C706860RhJ;
import X.InterfaceC726820SWf;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Insets;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.view.WindowMetrics;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.ToolSurfaceSizeCalculate;
import com.ss.android.ugc.aweme.utils.RecordCacheType;
import com.ss.android.ugc.aweme.utils.StartRecordProcessCache;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS314S0000000_16;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes9.dex */
public final class AVScreenAdaptPresenter implements InterfaceC726820SWf {
    public static final AVScreenAdaptPresenter LIZ = new AVScreenAdaptPresenter();
    public static final Keva LIZIZ;
    public static final Application LIZJ;
    public static boolean LIZLLL;
    public static final Lazy LJ;

    @ABKey("fix_pad_screen_orientation")
    public static final class FixPadScreenOrientation {
        public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(50));
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AdaptMODE {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AdaptMODE[] $VALUES;
        public static final AdaptMODE NEW_MOMENT;
        public static final AdaptMODE NONE;
        public static final AdaptMODE SINGLE_IMAGE;

        public static EnumEntries<AdaptMODE> getEntries() {
            return $ENTRIES;
        }

        public static AdaptMODE[] values() {
            return (AdaptMODE[]) $VALUES.clone();
        }

        static {
            AdaptMODE adaptMODE = new AdaptMODE("SINGLE_IMAGE", 0);
            SINGLE_IMAGE = adaptMODE;
            AdaptMODE adaptMODE2 = new AdaptMODE("NEW_MOMENT", 1);
            NEW_MOMENT = adaptMODE2;
            AdaptMODE adaptMODE3 = new AdaptMODE("NONE", 2);
            NONE = adaptMODE3;
            AdaptMODE[] adaptMODEArr = {adaptMODE, adaptMODE2, adaptMODE3};
            $VALUES = adaptMODEArr;
            $ENTRIES = EnumEntriesKt.enumEntries(adaptMODEArr);
        }

        public static AdaptMODE valueOf(String str) {
            return (AdaptMODE) Enum.valueOf(AdaptMODE.class, str);
        }

        public AdaptMODE(String str, int i) {
        }
    }

    public final synchronized int LJIIIIZZ() {
        return LIZIZ.getInt("key_navibar_height", -1);
    }

    public final synchronized int LJIIIZ() {
        return LIZIZ.getInt("key_adapt_plan", 0);
    }

    public static void LJI() {
        if (!ToolSurfaceSizeCalculate.LIZ()) {
            return;
        }
        ((Map) LJ.getValue()).clear();
    }

    public static boolean LJIIZILJ() {
        if (Build.VERSION.SDK_INT >= 30 && ((Boolean) ScreenAdaptUseWindowMetrics.LIZJ.getValue()).booleanValue()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC726820SWf
    public final int LIZ() {
        int iLJIILJJIL = LJIILJJIL(null);
        Application context = LIZJ;
        Display displayLIZIZ = C706770RhA.LIZIZ(context);
        Intrinsics.checkNotNull(displayLIZIZ);
        Intrinsics.checkNotNullExpressionValue(context, "context");
        return LJII(context, displayLIZIZ, iLJIILJJIL);
    }

    @Override // X.InterfaceC726820SWf
    public final int LIZIZ() {
        int iLJIILJJIL = LJIILJJIL(null);
        int iLJIIIZ = LJIIIZ();
        if (iLJIIIZ != 1 && iLJIIIZ != 2 && iLJIIIZ != 4 && iLJIIIZ != 5) {
            return 0;
        }
        return iLJIILJJIL;
    }

    @Override // X.InterfaceC726820SWf
    public final boolean LJ() {
        if (LJIIIZ() == 1 || LJIIIZ() == 3 || LJIIIZ() == 4 || LJIIIZ() == 6) {
            return true;
        }
        return false;
    }

    static {
        Keva repo = Keva.getRepo("screen_adapt_repo");
        Intrinsics.checkNotNullExpressionValue(repo, "getRepo(...)");
        LIZIZ = repo;
        LIZJ = C2268221DjV.LIZIZ();
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS314S0000000_16.get$arr$(51));
    }

    @Override // X.InterfaceC726820SWf
    public final int LIZLLL() {
        Lazy lazy = StartRecordProcessCache.LIZIZ;
        int iIntValue = ((Number) StartRecordProcessCache.LIZIZ(RecordCacheType.TOP_MARGIN, AFLambdaS314S0000000_16.get$arr$(52), true)).intValue();
        int iLJIIIZ = LJIIIZ();
        if (iLJIIIZ != 1 && iLJIIIZ != 6 && iLJIIIZ != 3 && iLJIIIZ != 4) {
            return 0;
        }
        return iIntValue;
    }

    @Override // X.InterfaceC726820SWf
    public final int getBottomMargin() {
        int iLJIILJJIL = LJIILJJIL(null);
        int iLJIIIZ = LJIIIZ();
        if (iLJIIIZ != 1 && iLJIIIZ != 2) {
            if (iLJIIIZ != 4 && iLJIIIZ != 5) {
                if (iLJIIIZ != 6 && iLJIIIZ != 7) {
                    return 0;
                }
                return LJIIIIZZ();
            }
            return iLJIILJJIL + LJIIIIZZ();
        }
        return iLJIILJJIL;
    }

    public static int LJIIJ(final Context context) {
        Lazy lazy = StartRecordProcessCache.LIZIZ;
        return ((Number) StartRecordProcessCache.LIZIZ(RecordCacheType.STATUS_BAR, new Function0<Integer>() { // from class: com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter$getStatusBarHeightByWindowMetrics$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Integer invoke() {
                WindowMetrics windowMetricsLJIILJJIL = C706770RhA.LJIILJJIL(context);
                if (windowMetricsLJIILJJIL == null) {
                    return 0;
                }
                Insets insetsIgnoringVisibility = windowMetricsLJIILJJIL.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.statusBars() | WindowInsets.Type.displayCutout());
                Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
                return Integer.valueOf(insetsIgnoringVisibility.top);
            }
        }, true)).intValue();
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0028, code lost:
    
        if (r0 != false) goto L12;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x003d, code lost:
    
        return kotlin.math.MathKt__MathJVMKt.roundToInt(android.util.TypedValue.applyDimension(1, 49, com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x005b, code lost:
    
        if (X.C706770RhA.LJFF(r4) > 0) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIILJJIL(android.content.Context r4) {
        /*
            r3 = this;
            if (r4 != 0) goto L4
            android.app.Application r4 = com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter.LIZJ
        L4:
            boolean r0 = com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord.LIZ()
            if (r0 != 0) goto L18
            android.app.Application r0 = com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter.LIZJ
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131165755(0x7f07023b, float:1.7945736E38)
            int r0 = r1.getDimensionPixelSize(r0)
            return r0
        L18:
            boolean r0 = com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsNewNavigationBar.LIZ()
            r2 = 1
            if (r0 == 0) goto L3e
            int r0 = X.C2276541Dwv.LIZ
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            boolean r0 = X.C2276541Dwv.LJ(r4)
        L28:
            if (r0 == 0) goto L5e
        L2a:
            r0 = 49
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            return r0
        L3e:
            int r1 = android.os.Build.VERSION.SDK_INT
            r0 = 30
            if (r1 < r0) goto L57
            android.view.WindowMetrics r0 = X.C706770RhA.LJIILJJIL(r4)
            if (r0 == 0) goto L5e
            android.view.WindowInsets r1 = r0.getWindowInsets()
            int r0 = androidx.core.view.WindowInsetsCompat.Type.navigationBars()
            boolean r0 = r1.isVisible(r0)
            goto L28
        L57:
            int r0 = X.C706770RhA.LJFF(r4)
            if (r0 <= 0) goto L5e
            goto L2a
        L5e:
            r0 = 60
            float r1 = (float) r0
            android.content.res.Resources r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem()
            android.util.DisplayMetrics r0 = r0.getDisplayMetrics()
            float r0 = android.util.TypedValue.applyDimension(r2, r1, r0)
            int r0 = kotlin.math.MathKt__MathJVMKt.roundToInt(r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter.LJIILJJIL(android.content.Context):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0090  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void LJFF(int r12) {
        /*
            Method dump skipped, instructions count: 256
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter.LJFF(int):void");
    }

    @Override // X.InterfaceC726820SWf
    public final void LIZJ(int i, int i2, View view) {
        if (view != null && i != 0 && i2 != 0) {
            Context context = view.getContext();
            if (context == null) {
                context = LIZJ;
            }
            Display displayLIZIZ = C706770RhA.LIZIZ(context);
            ViewGroup.MarginLayoutParams marginLayoutParamsLJIIJJI = LJIIJJI(i, i2, displayLIZIZ, context, true);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            marginLayoutParamsLJIIJJI.setMarginStart(marginLayoutParamsLJIIJJI.leftMargin);
            displayLIZIZ.getRealMetrics(displayMetrics);
            C530450KkS c530450KkS = C530450KkS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ScreenSizeCompat: surfaceView height:");
            sb.append(marginLayoutParamsLJIIJJI.height);
            sb.append(", width:");
            sb.append(marginLayoutParamsLJIIJJI.width);
            sb.append(",plan=");
            sb.append(LJIIIZ());
            sb.append(" videoWidth：");
            sb.append(i);
            sb.append(" x ");
            sb.append(i2);
            sb.append(", topMargin=");
            sb.append(marginLayoutParamsLJIIJJI.topMargin);
            sb.append(" leftMargin=");
            sb.append(marginLayoutParamsLJIIJJI.leftMargin);
            sb.append(" yDesi=");
            sb.append(displayMetrics.densityDpi);
            C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(marginLayoutParamsLJIIJJI));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final int LJII(Context context, Display display, int i) {
        int iLJIILIIL;
        Pair pair;
        if (Build.VERSION.SDK_INT >= 30) {
            iLJIILIIL = LJIIJ(context);
        } else {
            iLJIILIIL = C706770RhA.LJIILIIL(context);
        }
        if (LJIIZILJ()) {
            WindowMetrics windowMetricsLJIILJJIL = C706770RhA.LJIILJJIL(context);
            pair = TuplesKt.to(Integer.valueOf(C706770RhA.LJ(windowMetricsLJIILJJIL)), Integer.valueOf(C706770RhA.LJIIL(windowMetricsLJIILJJIL)));
        } else {
            pair = TuplesKt.to(Integer.valueOf(C706770RhA.LIZLLL(display)), Integer.valueOf(C706770RhA.LJIIJJI(display)));
        }
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        int iLJIIIIZZ = C706770RhA.LJIIIIZZ(iIntValue, iIntValue2, context, display);
        if (iLJIIIIZZ == 1 || iLJIIIIZZ == 3) {
            iIntValue = iIntValue2;
        }
        switch (LJIIIZ()) {
            case 1:
                iIntValue -= iLJIILIIL;
                return iIntValue - i;
            case 2:
                return iIntValue - i;
            case 3:
                return iIntValue - iLJIILIIL;
            case 4:
                iIntValue -= LJIIIIZZ();
                iIntValue -= iLJIILIIL;
                return iIntValue - i;
            case 5:
                iIntValue -= LJIIIIZZ();
                return iIntValue - i;
            case 6:
                iIntValue -= LJIIIIZZ();
                return iIntValue - iLJIILIIL;
            case 7:
                if (iIntValue * 9 > C706770RhA.LJIIJJI(display) * 16) {
                    return iIntValue - LJIIIIZZ();
                }
                return iIntValue;
            default:
                return iIntValue;
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final ViewGroup.MarginLayoutParams LJIILIIL(int i, int i2, Context context) {
        Pair pair;
        int i3;
        int iLIZLLL;
        int iLJIILIIL;
        int iLJIIIIZZ;
        int iLJIIIIZZ2;
        int iLJIIIIZZ3;
        if (context == null) {
            context = LIZJ;
        }
        Display displayLIZIZ = C706770RhA.LIZIZ(context);
        Intrinsics.checkNotNull(context);
        if (LJIIZILJ()) {
            WindowMetrics windowMetricsLJIILJJIL = C706770RhA.LJIILJJIL(context);
            pair = TuplesKt.to(Integer.valueOf(C706770RhA.LJ(windowMetricsLJIILJJIL)), Integer.valueOf(C706770RhA.LJIIL(windowMetricsLJIILJJIL)));
        } else {
            pair = TuplesKt.to(Integer.valueOf(C706770RhA.LIZLLL(displayLIZIZ)), Integer.valueOf(C706770RhA.LJIIJJI(displayLIZIZ)));
        }
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        int iLJIIIIZZ4 = C706770RhA.LJIIIIZZ(iIntValue, iIntValue2, context, displayLIZIZ);
        if (iLJIIIIZZ4 != 1 && iLJIIIIZZ4 != 3) {
            iIntValue = iIntValue2;
            iIntValue2 = iIntValue;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        if (iIntValue2 * 9 > iIntValue * 16) {
            iLIZLLL = LIZLLL();
            int iLJIILJJIL = LJIILJJIL(null);
            if (Build.VERSION.SDK_INT >= 30) {
                Application context2 = LIZJ;
                Intrinsics.checkNotNullExpressionValue(context2, "context");
                iLJIILIIL = LJIIJ(context2);
            } else {
                iLJIILIIL = C706770RhA.LJIILIIL(LIZJ);
            }
            switch (LJIIIZ()) {
                case 1:
                    iLJIIIIZZ = iIntValue2;
                    iLJIIIIZZ3 = iLJIIIIZZ - iLJIILIIL;
                    i3 = iLJIIIIZZ3 - iLJIILJJIL;
                    break;
                case 2:
                    iLJIIIIZZ3 = iIntValue2;
                    i3 = iLJIIIIZZ3 - iLJIILJJIL;
                    break;
                case 3:
                    iLJIIIIZZ2 = iIntValue2;
                    i3 = iLJIIIIZZ2 - iLJIILIIL;
                    break;
                case 4:
                    iLJIIIIZZ = iIntValue2 - LJIIIIZZ();
                    iLJIIIIZZ3 = iLJIIIIZZ - iLJIILIIL;
                    i3 = iLJIIIIZZ3 - iLJIILJJIL;
                    break;
                case 5:
                    iLJIIIIZZ3 = iIntValue2 - LJIIIIZZ();
                    i3 = iLJIIIIZZ3 - iLJIILJJIL;
                    break;
                case 6:
                    iLJIIIIZZ2 = iIntValue2 - LJIIIIZZ();
                    i3 = iLJIIIIZZ2 - iLJIILIIL;
                    break;
                case 7:
                    iLJIILJJIL = LJIIIIZZ();
                    iLJIIIIZZ3 = iIntValue2;
                    i3 = iLJIIIIZZ3 - iLJIILJJIL;
                    break;
                default:
                    i3 = iIntValue2;
                    break;
            }
        } else {
            i3 = iIntValue2;
            iLIZLLL = 0;
        }
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSurfaceSizeV2 ScreenSizeCompat: screen: ");
        sb.append(iIntValue);
        sb.append(", ");
        sb.append(iIntValue2);
        sb.append(",rotation:");
        sb.append(iLJIIIIZZ4);
        sb.append(", video: ");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        sb.append(", display: ");
        sb.append(i3);
        C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb));
        if (C542540L9l.LIZIZ(i, i2)) {
            marginLayoutParams.height = i3;
            marginLayoutParams.topMargin = iLIZLLL;
            int i4 = (i * i3) / i2;
            marginLayoutParams.width = i4;
            marginLayoutParams.leftMargin = (iIntValue - i4) / 2;
            return marginLayoutParams;
        }
        marginLayoutParams.width = iIntValue;
        int i5 = (i2 * iIntValue) / i;
        marginLayoutParams.height = i5;
        int i6 = iLIZLLL + ((i3 - i5) / 2);
        marginLayoutParams.topMargin = i6;
        if (i6 < 0) {
            i6 = 0;
        }
        marginLayoutParams.topMargin = i6;
        marginLayoutParams.leftMargin = 0;
        return marginLayoutParams;
    }

    public final void LJIILLIIL(int i, int i2, int i3, View view) {
        Pair pair;
        if (view != null && i != 0 && i2 != 0) {
            Context context = view.getContext();
            if (context == null) {
                context = LIZJ;
            }
            Display displayLIZIZ = C706770RhA.LIZIZ(context);
            Intrinsics.checkNotNull(context);
            if (LJIIZILJ()) {
                WindowMetrics windowMetricsLJIILJJIL = C706770RhA.LJIILJJIL(context);
                pair = TuplesKt.to(Integer.valueOf(C706770RhA.LJ(windowMetricsLJIILJJIL)), Integer.valueOf(C706770RhA.LJIIL(windowMetricsLJIILJJIL)));
            } else {
                pair = TuplesKt.to(Integer.valueOf(C706770RhA.LIZLLL(displayLIZIZ)), Integer.valueOf(C706770RhA.LJIIJJI(displayLIZIZ)));
            }
            int iIntValue = ((Number) pair.getFirst()).intValue();
            int iIntValue2 = ((Number) pair.getSecond()).intValue();
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            int iLIZLLL = LIZLLL();
            Intrinsics.checkNotNull(displayLIZIZ);
            int iLJII = LJII(context, displayLIZIZ, i3);
            int iLJIIIIZZ = C706770RhA.LJIIIIZZ(iIntValue, iIntValue2, context, displayLIZIZ);
            if (iLJIIIIZZ != 1 && iLJIIIIZZ != 3) {
                iIntValue = iIntValue2;
            }
            if (i2 * 9 >= i * 16) {
                layoutParams.height = iLJII;
                layoutParams.topMargin = iLIZLLL;
                int i4 = (i * iLJII) / i2;
                layoutParams.width = i4;
                layoutParams.leftMargin = (iIntValue - i4) / 2;
            } else {
                layoutParams.width = iIntValue;
                int i5 = (i2 * iIntValue) / i;
                layoutParams.height = i5;
                int i6 = iLIZLLL + ((iLJII - i5) / 2);
                layoutParams.topMargin = i6;
                if (i6 < 0) {
                    i6 = 0;
                }
                layoutParams.topMargin = i6;
                layoutParams.leftMargin = 0;
            }
            layoutParams.setMarginStart(layoutParams.leftMargin);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    public final void LJIILL(View view, int i, int i2, AdaptMODE mode, boolean z) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        int iLJIILJJIL;
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (mode == AdaptMODE.SINGLE_IMAGE) {
            if (view != null && i != 0 && i2 != 0) {
                boolean zLIZ = C542540L9l.LIZ(i, i2);
                ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
                if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                    C542520L9j c542520L9jLIZ = C0LLV.LIZ(zLIZ, TuplesKt.to(Integer.valueOf(i), Integer.valueOf(i2)), C0LLV.LIZIZ(), z);
                    int iLJIIIZ = C706770RhA.LJIIIZ(view.getContext());
                    int i3 = c542520L9jLIZ.LIZ;
                    marginLayoutParams.width = i3;
                    marginLayoutParams.height = c542520L9jLIZ.LIZIZ;
                    marginLayoutParams.leftMargin = (iLJIIIZ - i3) / 2;
                    marginLayoutParams.topMargin = LIZLLL();
                    int iLJIIIZ2 = LJIIIZ();
                    if (iLJIIIZ2 != 1 && iLJIIIZ2 != 2 && iLJIIIZ2 != 4 && iLJIIIZ2 != 5) {
                        iLJIILJJIL = 0;
                    } else {
                        iLJIILJJIL = LJIILJJIL(null);
                    }
                    marginLayoutParams.bottomMargin = iLJIILJJIL;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, marginLayoutParams);
                    return;
                }
                return;
            }
            return;
        }
        if (mode == AdaptMODE.NEW_MOMENT) {
            if (view == null || i == 0 || i2 == 0) {
                return;
            }
            Context context = view.getContext();
            if (context == null) {
                context = LIZJ;
            }
            Display displayLIZIZ = C706770RhA.LIZIZ(context);
            ViewGroup.MarginLayoutParams marginLayoutParamsLJIIJJI = LJIIJJI(i, i2, displayLIZIZ, context, false);
            DisplayMetrics displayMetrics = new DisplayMetrics();
            displayLIZIZ.getRealMetrics(displayMetrics);
            C530450KkS c530450KkS = C530450KkS.LIZIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ScreenSizeCompat: surfaceView height:");
            sb.append(marginLayoutParamsLJIIJJI.height);
            sb.append(", width:");
            sb.append(marginLayoutParamsLJIIJJI.width);
            sb.append(",plan=");
            sb.append(LJIIIZ());
            sb.append(" videoWidth：");
            sb.append(i);
            sb.append(" x ");
            sb.append(i2);
            sb.append(", topMargin=");
            sb.append(marginLayoutParamsLJIIJJI.topMargin);
            sb.append(" leftMargin=");
            sb.append(marginLayoutParamsLJIIJJI.leftMargin);
            sb.append(" yDesi=");
            sb.append(displayMetrics.densityDpi);
            C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(marginLayoutParamsLJIIJJI));
            return;
        }
        LIZJ(i, i2, view);
    }

    public final ViewGroup.MarginLayoutParams LJIIJJI(int i, int i2, Display display, Context context, boolean z) {
        Pair pair;
        int iLJIIIIZZ;
        int iLIZLLL;
        int iLJII;
        Activity currentActivity;
        Display displayLIZIZ = display;
        Context context2 = context;
        C706860RhJ c706860RhJ = new C706860RhJ(i, i2, z);
        if (ToolSurfaceSizeCalculate.LIZ() && ((((context2 instanceof Activity) && (currentActivity = (Activity) context2) != null) || (currentActivity = AppMonitor.INSTANCE.getCurrentActivity()) != null) && C429830GmY.LIZ(currentActivity) != null)) {
            for (Map.Entry entry : ((Map) LJ.getValue()).entrySet()) {
                if (c706860RhJ.LIZ / c706860RhJ.LIZIZ == ((C706860RhJ) entry.getKey()).LIZ / ((C706860RhJ) entry.getKey()).LIZIZ && c706860RhJ.LIZJ == ((C706860RhJ) entry.getKey()).LIZJ) {
                    return (ViewGroup.MarginLayoutParams) entry.getValue();
                }
            }
        }
        if (context2 == null) {
            context2 = LIZJ;
        }
        if (displayLIZIZ == null) {
            displayLIZIZ = C706770RhA.LIZIZ(context2);
        }
        Intrinsics.checkNotNull(context2);
        if (LJIIZILJ()) {
            WindowMetrics windowMetricsLJIILJJIL = C706770RhA.LJIILJJIL(context2);
            pair = TuplesKt.to(Integer.valueOf(C706770RhA.LJ(windowMetricsLJIILJJIL)), Integer.valueOf(C706770RhA.LJIIL(windowMetricsLJIILJJIL)));
        } else {
            pair = TuplesKt.to(Integer.valueOf(C706770RhA.LIZLLL(displayLIZIZ)), Integer.valueOf(C706770RhA.LJIIJJI(displayLIZIZ)));
        }
        int iIntValue = ((Number) pair.getFirst()).intValue();
        int iIntValue2 = ((Number) pair.getSecond()).intValue();
        if (((Boolean) FixPadScreenOrientation.LIZ.getValue()).booleanValue()) {
            if (iIntValue2 > iIntValue) {
                iLJIIIIZZ = 1;
            } else {
                iLJIIIIZZ = 0;
                iIntValue = iIntValue2;
                iIntValue2 = iIntValue;
            }
        } else {
            iLJIIIIZZ = C706770RhA.LJIIIIZZ(iIntValue, iIntValue2, context2, displayLIZIZ);
            if (iLJIIIIZZ != 1 && iLJIIIIZZ != 3) {
                iIntValue = iIntValue2;
                iIntValue2 = iIntValue;
            }
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-1, -1);
        if (iIntValue2 * 9 > iIntValue * 16) {
            iLIZLLL = LIZLLL();
            Intrinsics.checkNotNull(displayLIZIZ);
            iLJII = LJII(context2, displayLIZIZ, LJIILJJIL(null));
        } else {
            iLIZLLL = 0;
            iLJII = iIntValue2;
        }
        C530450KkS c530450KkS = C530450KkS.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScreenSizeCompat: screen: ");
        sb.append(iIntValue);
        sb.append(", ");
        sb.append(iIntValue2);
        sb.append(",rotation:");
        sb.append(iLJIIIIZZ);
        sb.append(", video: ");
        sb.append(i);
        sb.append(", ");
        sb.append(i2);
        sb.append(", display: ");
        sb.append(iLJII);
        C1G59.LJIILIIL(c530450KkS, StringBuilderCache.release(sb));
        if (C542540L9l.LIZIZ(i, i2) && z) {
            marginLayoutParams.height = iLJII;
            marginLayoutParams.topMargin = iLIZLLL;
            int i3 = (int) ((i * iLJII) / i2);
            marginLayoutParams.width = i3;
            marginLayoutParams.leftMargin = (iIntValue - i3) / 2;
        } else if (C542540L9l.LIZIZ(i, i2) && !z) {
            marginLayoutParams.height = iLJII;
            marginLayoutParams.topMargin = iLIZLLL;
            int iMin = Math.min((int) ((i * iLJII) / i2), iIntValue);
            marginLayoutParams.width = iMin;
            marginLayoutParams.leftMargin = Math.max(0, (iIntValue - iMin) / 2);
        } else {
            marginLayoutParams.width = iIntValue;
            int i4 = (int) ((i2 * iIntValue) / i);
            marginLayoutParams.height = i4;
            int i5 = ((iLJII - i4) / 2) + iLIZLLL;
            marginLayoutParams.topMargin = i5;
            if (i5 < 0) {
                i5 = 0;
            }
            marginLayoutParams.topMargin = i5;
            marginLayoutParams.leftMargin = 0;
        }
        if (ToolSurfaceSizeCalculate.LIZ() && iLIZLLL > 0 && LIZLLL) {
            ((Map) LJ.getValue()).put(c706860RhJ, marginLayoutParams);
        }
        return marginLayoutParams;
    }
}
