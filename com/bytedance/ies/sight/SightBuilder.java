package com.bytedance.ies.sight;

import X.C1BE4;
import X.C1BFL;
import X.C1BFM;
import X.C1BGL;
import X.InterfaceC2206161BFz;
import X.InterfaceC2206251BGi;
import X.InterfaceC2206281BGl;
import android.view.View;
import android.widget.TabHost;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.app.ComponentActivity;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager.widget.ViewPager;
import androidx.viewpager2.widget.ViewPager2;
import com.bytedance.ies.sight.SightBuilder;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class SightBuilder {
    public ComponentActivity LIZ;
    public boolean LIZIZ;
    public long LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public long LJFF;
    public long LJI;
    public float LJII;
    public float LJIIIIZZ;
    public long LJIIJ;
    public InterfaceC2206281BGl LJIIL;
    public String LJIILIIL;
    public InterfaceC2206251BGi LJIILJJIL;
    public long LJIIZILJ;
    public boolean LJIJ;
    public boolean LJIJI;
    public boolean LJIJJ;
    public View LJIJJLI;
    public final long LJIIIZ = C1BFM.LJI;
    public C1BFL LJIIJJI = new C1BFL() { // from class: X.1BFK
        @Override // X.C1BFL
        public final C1BE4 LIZ(View view) {
            return SightBuilder.m417canDetectCheck$lambda0(view);
        }
    };
    public boolean LJIILL = true;
    public final List<InterfaceC2206161BFz> LJIILLIIL = new ArrayList();

    public final View getView$sight_release() {
        View view = this.LJIJJLI;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("view");
        return null;
    }

    public final SightBuilder delay(long j) {
        this.LJIIJ = j;
        return this;
    }

    public final SightBuilder delayMust(long j) {
        this.LJIIZILJ = j;
        return this;
    }

    public final SightBuilder ignoreDetectorDefaultPostOnAnimation(boolean z) {
        this.LJIJ = z;
        return this;
    }

    public final SightBuilder minDuration(long j) {
        this.LJI = j;
        return this;
    }

    public final SightBuilder minInvisiblePercent(float f) {
        this.LJIIIIZZ = f;
        return this;
    }

    public final SightBuilder minVisiblePercent(float f) {
        this.LJII = f;
        return this;
    }

    public final SightBuilder notifyPercentDuringVisible(boolean z) {
        this.LJIJJ = z;
        return this;
    }

    public final SightBuilder notifyPercentWhenVisible(boolean z) {
        this.LJIJI = z;
        return this;
    }

    public final SightBuilder optimize(boolean z) {
        this.LJIILL = z;
        return this;
    }

    public final SightBuilder canDetect(C1BFL check) {
        Intrinsics.checkNotNullParameter(check, "check");
        this.LJIIJJI = check;
        return this;
    }

    public final SightBuilder groupId(String groupId) {
        Intrinsics.checkNotNullParameter(groupId, "groupId");
        this.LJIILIIL = groupId;
        return this;
    }

    public final SightBuilder repeatId(InterfaceC2206281BGl idProvider) {
        Intrinsics.checkNotNullParameter(idProvider, "idProvider");
        this.LJIIL = idProvider;
        return this;
    }

    public final void setView$sight_release(View view) {
        Intrinsics.checkNotNullParameter(view, "<set-?>");
        this.LJIJJLI = view;
    }

    public final SightBuilder sightLog(InterfaceC2206251BGi log) {
        Intrinsics.checkNotNullParameter(log, "log");
        this.LJIILJJIL = log;
        return this;
    }

    public final C1BGL build(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        setView$sight_release(view);
        return new C1BGL(this);
    }

    public final SightBuilder registerDetectorFactory(InterfaceC2206161BFz factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        ((ArrayList) this.LJIILLIIL).add(0, factory);
        return this;
    }

    /* renamed from: canDetectCheck$lambda-0, reason: not valid java name */
    public static final C1BE4 m417canDetectCheck$lambda0(View ancestor) {
        boolean z;
        boolean z2;
        Intrinsics.checkNotNullParameter(ancestor, "ancestor");
        if (!(ancestor instanceof ViewPager) && !(ancestor instanceof ViewPager2)) {
            z = ancestor instanceof TabHost;
        } else {
            z = true;
        }
        if (z) {
            return new C1BE4(true, true, 4);
        }
        if (ancestor instanceof RecyclerView) {
            z2 = true;
        } else {
            z2 = ancestor instanceof CoordinatorLayout;
        }
        if (z2) {
            return new C1BE4(true, false, 4);
        }
        return new C1BE4(false, false, 6);
    }

    public final SightBuilder sightAppState(long j, boolean z, boolean z2) {
        this.LIZLLL = z;
        this.LJ = z2;
        this.LJFF = j;
        return this;
    }

    public final SightBuilder sightActivityState(ComponentActivity activity, boolean z, long j) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = z;
        this.LIZJ = j;
        return this;
    }
}
