package com.ss.android.ugc.pendant_base.manager;

import X.C0CXJ;
import X.C1131470fRO;
import X.C1131480fRP;
import X.InterfaceC1129490fOC;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.goldbooster.GoldBoosterDowngradeImpl;
import com.ss.android.ugc.aweme.growth_shopping_api.DefaultTaskPanelServiceImpl;
import com.ss.android.ugc.aweme.growth_shopping_api.ITaskPanelService;
import com.ss.android.ugc.pendant_base.experiment.ShoppingScmVersionSettings;
import com.ss.android.ugc.pendant_base.impl.PendantFactoryImpl;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS323S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class GiftPendantStatusManager {
    public static C1131470fRO LIZ;
    public static C1131470fRO LIZIZ;
    public static C1131480fRP LIZJ;
    public static int LIZLLL;
    public static boolean LJ;
    public static boolean LJFF;
    public static boolean LJI;
    public static int LJII;
    public static C0CXJ LJIIIIZZ;
    public static boolean LJIIIZ;
    public static Drawable LJIIJ;
    public static Drawable LJIIJJI;
    public static final Lazy LJIIL;
    public static final Lazy LJIILIIL;
    public static String LJIILJJIL;

    public static int LIZ() {
        return 0;
    }

    public static Drawable LIZIZ() {
        if (GoldBoosterDowngradeImpl.LIZ().isShoppingPendantPerformanceOptExp() && LJIIJ == null) {
            LJIIJ = ContextCompat.getDrawable(UGFileUtilsKt.getContext(), R.drawable.__res_0x7f081709);
        }
        return LJIIJ;
    }

    public static String LIZJ() {
        String curShowScene;
        InterfaceC1129490fOC interfaceC1129490fOCLJ = PendantFactoryImpl.LJII().LJ();
        if (interfaceC1129490fOCLJ != null) {
            curShowScene = interfaceC1129490fOCLJ.getCurShowScene();
        } else {
            curShowScene = null;
        }
        if (Intrinsics.areEqual(curShowScene, "ecom_tab_follow")) {
            return "homepage_ecom_follow";
        }
        return "homepage_ecom_merge";
    }

    public static int LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getGiftPendantVersion :");
        sb.append(LIZLLL);
        ALog.i("NewGiftPendantStatusManager", StringBuilderCache.release(sb));
        return LIZLLL;
    }

    public static Drawable LJ() {
        if (GoldBoosterDowngradeImpl.LIZ().isShoppingPendantPerformanceOptExp() && LJIIJJI == null) {
            LJIIJJI = ContextCompat.getDrawable(UGFileUtilsKt.getContext(), R.drawable.__res_0x7f087409);
        }
        return LJIIJJI;
    }

    public static boolean LJFF() {
        String strLJIIIZ;
        C1131470fRO c1131470fRO = LIZIZ;
        String strLJIIIZ2 = null;
        if (c1131470fRO != null) {
            strLJIIIZ = c1131470fRO.LJIIIZ();
        } else {
            strLJIIIZ = null;
        }
        if (!Intrinsics.areEqual(strLJIIIZ, "allowance_coin_normal")) {
            C1131470fRO c1131470fRO2 = LIZIZ;
            if (c1131470fRO2 != null) {
                strLJIIIZ2 = c1131470fRO2.LJIIIZ();
            }
            if (!Intrinsics.areEqual(strLJIIIZ2, "allowance_coin_landing")) {
                return false;
            }
            return true;
        }
        return true;
    }

    static {
        Drawable drawable;
        String string;
        Drawable drawable2 = null;
        if (GoldBoosterDowngradeImpl.LIZ().isShoppingPendantPerformanceOptExp()) {
            drawable = null;
        } else {
            drawable = ContextCompat.getDrawable(UGFileUtilsKt.getContext(), R.drawable.__res_0x7f081709);
        }
        LJIIJ = drawable;
        if (!GoldBoosterDowngradeImpl.LIZ().isShoppingPendantPerformanceOptExp()) {
            drawable2 = ContextCompat.getDrawable(UGFileUtilsKt.getContext(), R.drawable.__res_0x7f087409);
        }
        LJIIJJI = drawable2;
        Lazy lazy = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(602));
        LJIIL = lazy;
        Lazy lazy2 = LazyKt__LazyJVMKt.lazy(AFLambdaS323S0000000_25.get$arr$(601));
        LJIILIIL = lazy2;
        if (GoldBoosterDowngradeImpl.LIZ().isShoppingPendantPerformanceOptExp()) {
            Object value = lazy2.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            string = (String) value;
        } else {
            Object value2 = lazy.getValue();
            Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
            string = ((Keva) value2).getString("scm_version", "");
            Intrinsics.checkNotNull(string);
        }
        LJIILJJIL = string;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0071  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJI() {
        /*
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = " isNewGiftSupportChangeSkin:"
            r2.append(r0)
            int r0 = com.ss.android.ugc.pendant_base.manager.GiftPendantStatusManager.LIZLLL
            r2.append(r0)
            java.lang.String r0 = " && "
            r2.append(r0)
            android.graphics.drawable.Drawable r0 = LIZIZ()
            r2.append(r0)
            r0 = 32
            r2.append(r0)
            X.0fRO r1 = com.ss.android.ugc.pendant_base.manager.GiftPendantStatusManager.LIZ
            r0 = 0
            if (r1 == 0) goto L28
            X.0fRr r0 = r1.LJII()
        L28:
            r2.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r3 = "NewGiftPendantStatusManager"
            com.ss.android.agilelogger.ALog.i(r3, r0)
            boolean r0 = com.ss.android.ugc.pendant_base.manager.GiftPendantStatusManager.LJ
            if (r0 == 0) goto L71
            int r0 = com.ss.android.ugc.pendant_base.manager.GiftPendantStatusManager.LIZLLL
            r2 = 1
            if (r0 <= r2) goto L71
            X.0fRO r0 = com.ss.android.ugc.pendant_base.manager.GiftPendantStatusManager.LIZ
            if (r0 == 0) goto L71
            android.graphics.drawable.Drawable r0 = LIZIZ()
            if (r0 == 0) goto L71
            X.0fRO r0 = com.ss.android.ugc.pendant_base.manager.GiftPendantStatusManager.LIZ
            if (r0 == 0) goto L71
            X.0fRr r0 = r0.LJII()
            if (r0 == 0) goto L71
            android.graphics.drawable.Drawable r0 = LJ()
            if (r0 == 0) goto L71
            boolean r0 = LJII()
            if (r0 == 0) goto L71
        L5d:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = " isNewGiftSupportChangeSkin: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.agilelogger.ALog.i(r3, r0)
            return r2
        L71:
            r2 = 0
            goto L5d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.pendant_base.manager.GiftPendantStatusManager.LJI():boolean");
    }

    public static boolean LJII() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isScmVersionFit: curSCMVersion:");
        sb.append(LJIILJJIL);
        sb.append("  targetScmVersion:");
        Lazy lazy = ShoppingScmVersionSettings.LIZ;
        sb.append((String) lazy.getValue());
        ALog.i("NewGiftPendantStatusManager", StringBuilderCache.release(sb));
        if (((String) lazy.getValue()).length() == 0 || (LJIILJJIL.length() != 0 && LJIILJJIL.compareTo((String) lazy.getValue()) >= 0)) {
            return true;
        }
        return false;
    }

    public static void LJIIIIZZ(C0CXJ c0cxj) {
        ITaskPanelService iTaskPanelServiceLIZJ;
        LJIIIIZZ = c0cxj;
        if (c0cxj == null) {
            return;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ITaskPanelService.class, false);
        if (serviceFromMap != null) {
            iTaskPanelServiceLIZJ = (ITaskPanelService) serviceFromMap;
        } else {
            iTaskPanelServiceLIZJ = DefaultTaskPanelServiceImpl.LIZJ();
        }
        if (iTaskPanelServiceLIZJ != null) {
            iTaskPanelServiceLIZJ.LIZIZ("shoppingTab");
        }
    }
}
