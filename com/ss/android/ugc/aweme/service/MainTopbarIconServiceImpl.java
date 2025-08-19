package com.ss.android.ugc.aweme.service;

import X.C20640115iu;
import X.C20640215iv;
import android.widget.ImageView;
import com.ss.android.ugc.MonsterSingleTon;
import java.lang.ref.WeakReference;
import java.util.HashSet;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class MainTopbarIconServiceImpl implements MainTopbarIconService {
    public static volatile MainTopbarIconServiceImpl LIZLLL;
    public final HashSet<C20640115iu> LIZ = new HashSet<>();
    public final HashSet<C20640215iv> LIZIZ = new HashSet<>();
    public boolean LIZJ = true;

    public static MainTopbarIconServiceImpl LJI() {
        if (LIZLLL == null) {
            synchronized (MainTopbarIconServiceImpl.class) {
                if (LIZLLL == null) {
                    LIZLLL = new MainTopbarIconServiceImpl();
                }
            }
        }
        return LIZLLL;
    }

    @Override // com.ss.android.ugc.aweme.service.MainTopbarIconService
    public final boolean isDarkMode() {
        return this.LIZJ;
    }

    public static MainTopbarIconService LJFF() {
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(MainTopbarIconService.class, false);
        if (serviceFromMap != null) {
            return (MainTopbarIconService) serviceFromMap;
        }
        return LJI();
    }

    @Override // com.ss.android.ugc.aweme.service.MainTopbarIconService
    public final void LIZIZ(ImageView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Iterator<C20640115iu> it = this.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C20640115iu next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C20640115iu c20640115iu = next;
            if (Intrinsics.areEqual(c20640115iu.LIZ.get(), view)) {
                if (c20640115iu.LJ) {
                    view.setAlpha(1.0f * c20640115iu.LJFF);
                    return;
                }
                return;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.service.MainTopbarIconService
    public final void LIZJ(ImageView view, float f) {
        Intrinsics.checkNotNullParameter(view, "view");
        Iterator<C20640115iu> it = this.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C20640115iu next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C20640115iu c20640115iu = next;
            if (Intrinsics.areEqual(c20640115iu.LIZ.get(), view)) {
                c20640115iu.LJFF = f;
                return;
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.service.MainTopbarIconService
    public final void LJ(float f, boolean z) {
        this.LIZJ = z;
        Iterator<C20640115iu> it = this.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C20640115iu next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C20640115iu c20640115iu = next;
            ImageView imageView = c20640115iu.LIZ.get();
            if (imageView != null && (imageView.getVisibility() == 0 || c20640115iu.LIZLLL)) {
                if (z) {
                    imageView.setImageResource(c20640115iu.LIZIZ);
                } else {
                    imageView.setImageResource(c20640115iu.LIZJ);
                }
                if (c20640115iu.LJ) {
                    imageView.setAlpha(c20640115iu.LJFF * f);
                }
            }
        }
        Iterator<C20640215iv> it2 = this.LIZIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
        if (!it2.hasNext()) {
            return;
        }
        C20640215iv next2 = it2.next();
        Intrinsics.checkNotNullExpressionValue(next2, "next(...)");
        next2.getClass();
        throw null;
    }

    @Override // com.ss.android.ugc.aweme.service.MainTopbarIconService
    public final void LIZ(ImageView view, int i, int i2) {
        Intrinsics.checkNotNullParameter(view, "view");
        LIZLLL(view, i, i2, true, true);
    }

    @Override // com.ss.android.ugc.aweme.service.MainTopbarIconService
    public final void LIZLLL(ImageView view, int i, int i2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(view, "view");
        Iterator<C20640115iu> it = this.LIZ.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            C20640115iu next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            C20640115iu c20640115iu = next;
            if (Intrinsics.areEqual(c20640115iu.LIZ.get(), view)) {
                c20640115iu.LIZ = new WeakReference<>(view);
                c20640115iu.LIZIZ = i;
                c20640115iu.LIZJ = i2;
                c20640115iu.LIZLLL = z;
                c20640115iu.LJ = z2;
                return;
            }
        }
        this.LIZ.add(new C20640115iu(new WeakReference(view), i, i2, z, z2));
    }
}
