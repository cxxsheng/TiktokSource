package com.bytedance.ies.ugc.aweme.photos.model;

import X.C0WV3;
import X.C1BHL;
import X.C1BHM;
import X.C1BHO;
import X.C1BHR;
import X.C841900Wtd;
import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.util.LruCache;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.photos.model.SlidesStaggerScaleAnimStore;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS344S0000000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SlidesStaggerScaleAnimStore {
    public static boolean LIZLLL;
    public static final LruCache<String, C841900Wtd> LIZ = new LruCache<>(5);
    public static final Set<String> LIZIZ = new LinkedHashSet();
    public static final CopyOnWriteArrayList<String> LIZJ = new CopyOnWriteArrayList<>();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS344S0000000_46.get$arr$(39));

    public static C1BHO LIZJ() {
        return (C1BHO) LJ.getValue();
    }

    public static void LIZ(String str) {
        if (str == null) {
            return;
        }
        LIZ.remove(str);
        if (LIZLLL && LIZJ().LIZIZ(str)) {
            LIZJ().LIZLLL(str);
            LIZJ.remove(str);
        }
        LIZIZ.clear();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static C841900Wtd LIZIZ(String str) {
        if (str == null) {
            return null;
        }
        LIZIZ.remove(str);
        LruCache<String, C841900Wtd> lruCache = LIZ;
        if (lruCache.get(str) != null) {
            return lruCache.get(str);
        }
        if (!LIZLLL || !LIZJ().LIZIZ(str)) {
            return null;
        }
        C1BHL c1bhlLIZJ = LIZJ().LIZJ(0L, str);
        if (c1bhlLIZJ.LIZIZ != 0) {
            return null;
        }
        return (C841900Wtd) c1bhlLIZJ.LIZ;
    }

    public static void LJIIJ(String str, boolean z) {
        C1BHR c1bhr;
        C841900Wtd c841900WtdLIZIZ = LIZIZ(str);
        if (c841900WtdLIZIZ == null || (c1bhr = c841900WtdLIZIZ.LIZIZ) == null) {
            return;
        }
        LJIIIIZZ(str, str, c1bhr, false, z);
    }

    public static void LJI(C841900Wtd c841900Wtd, boolean z, boolean z2) {
        Activity activity;
        Bitmap bitmapLIZJ;
        Bitmap bitmapLJFF;
        int width;
        int height;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2;
        C1BHR c1bhr = c841900Wtd.LIZIZ;
        if (c1bhr == null || !c1bhr.LIZ() || (activity = c1bhr.getActivity()) == null) {
            return;
        }
        System.currentTimeMillis();
        try {
            Rect rectLJ = c1bhr.LJ();
            if (z) {
                bitmapLIZJ = c1bhr.LIZJ();
            } else {
                bitmapLIZJ = c841900Wtd.LJFF;
            }
            if (!z2) {
                bitmapLJFF = c841900Wtd.LJ;
            } else {
                bitmapLJFF = c1bhr.LJFF();
            }
            Window window = activity.getWindow();
            if (window != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null) {
                width = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2.getWidth();
            } else {
                width = 0;
            }
            Window window2 = activity.getWindow();
            if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null) {
                height = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.getHeight();
            } else {
                height = 0;
            }
            Rect rect = new Rect(0, 0, width, height);
            c841900Wtd.LIZJ = rectLJ;
            c841900Wtd.LIZLLL = rect;
            c841900Wtd.LJ = bitmapLJFF;
            c841900Wtd.LJFF = bitmapLIZJ;
        } finally {
            try {
            } finally {
            }
        }
    }

    public static void LJ(final String str, final C1BHR provider, final boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        if (str == null) {
            return;
        }
        if (provider.LIZIZ()) {
            LIZLLL = true;
            LIZJ.add(str);
            provider.LJI();
            LIZJ().LIZ(new C1BHM<C841900Wtd>() { // from class: X.1BHQ
                @Override // X.C1BHM
                public final C841900Wtd LIZ() {
                    C841900Wtd c841900Wtd = new C841900Wtd(str, provider);
                    SlidesStaggerScaleAnimStore.LJI(c841900Wtd, z, true);
                    SlidesStaggerScaleAnimStore.LIZ.put(str, c841900Wtd);
                    return c841900Wtd;
                }
            }, str);
            return;
        }
        C841900Wtd c841900Wtd = new C841900Wtd(str, provider);
        if (z2) {
            LJI(c841900Wtd, z, true);
        }
        LIZ.put(str, c841900Wtd);
    }

    public static void LIZLLL(String str, View shareView, boolean z, boolean z2, C1BHR c1bhr) {
        Intrinsics.checkNotNullParameter(shareView, "shareView");
        if (c1bhr == null) {
            c1bhr = new C0WV3(shareView);
        }
        LJ(str, c1bhr, z, z2);
    }

    public static void LJIIIIZZ(final String str, final String str2, final C1BHR c1bhr, boolean z, final boolean z2) {
        if (str == null || str2 == null) {
            return;
        }
        LIZIZ.add(str);
        if (c1bhr.LIZIZ()) {
            LIZLLL = true;
            if (!z) {
                LIZ.remove(str);
            }
            LIZJ().LIZLLL(str);
            LIZJ.add(str);
            c1bhr.LJI();
            final boolean z3 = true;
            LIZJ().LIZ(new C1BHM<C841900Wtd>() { // from class: X.1BHP
                @Override // X.C1BHM
                public final C841900Wtd LIZ() {
                    C841900Wtd c841900Wtd = new C841900Wtd(str2, c1bhr);
                    boolean z4 = z2;
                    boolean z5 = z3;
                    LruCache<String, C841900Wtd> lruCache = SlidesStaggerScaleAnimStore.LIZ;
                    SlidesStaggerScaleAnimStore.LJI(c841900Wtd, z4, z5);
                    SlidesStaggerScaleAnimStore.LIZ.put(str, c841900Wtd);
                    SlidesStaggerScaleAnimStore.LIZJ.remove(str);
                    return c841900Wtd;
                }
            }, str);
            return;
        }
        C841900Wtd c841900Wtd = new C841900Wtd(str2, c1bhr);
        LJI(c841900Wtd, z2, true);
        LIZ.put(str, c841900Wtd);
    }

    public static void LJII(String str, String str2, View shareView, boolean z, boolean z2, C1BHR c1bhr) {
        Intrinsics.checkNotNullParameter(shareView, "shareView");
        if (c1bhr == null) {
            c1bhr = new C0WV3(shareView);
        }
        LJIIIIZZ(str, str2, c1bhr, z, z2);
    }
}
