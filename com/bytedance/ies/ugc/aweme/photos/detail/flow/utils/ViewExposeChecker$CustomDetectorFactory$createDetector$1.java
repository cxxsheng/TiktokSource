package com.bytedance.ies.ugc.aweme.photos.detail.flow.utils;

import X.AbstractC2206101BFt;
import X.C2206051BFo;
import X.C515870K4w;
import Y.ARunnableS45S1200000_46;
import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.utils.ViewExposeChecker;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ViewExposeChecker$CustomDetectorFactory$createDetector$1 extends AbstractC2206101BFt {
    public final Lazy LJFF;
    public final FragmentActivity LJI;
    public final Application LJII;
    public C2206051BFo LJIIIIZZ;
    public final /* synthetic */ ViewExposeChecker.CustomDetectorFactory LJIIIZ;

    @Override // X.AbstractC2206101BFt
    public final void LJFF() {
        ((AbstractC2206101BFt) this.LJFF.getValue()).LJFF();
    }

    @Override // X.AbstractC2206101BFt
    public final void LJ() {
        this.LJFF.getValue().getClass();
        C2206051BFo c2206051BFo = this.LJIIIIZZ;
        if (c2206051BFo != null) {
            this.LJII.unregisterActivityLifecycleCallbacks(c2206051BFo);
            this.LJIIIIZZ = null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.1BFo, android.app.Application$ActivityLifecycleCallbacks] */
    @Override // X.AbstractC2206101BFt
    public final void LIZJ(final ARunnableS45S1200000_46 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJFF.getValue().getClass();
        Application application = this.LJII;
        final ViewExposeChecker.CustomDetectorFactory customDetectorFactory = this.LJIIIZ;
        ?? r1 = new C515870K4w() { // from class: X.1BFo
            public final Set<Integer> a = new LinkedHashSet();

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityDestroyed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (activity instanceof InterfaceC848903Dg) {
                    return;
                }
                this.a.remove(Integer.valueOf(activity.hashCode()));
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityResumed(Activity activity) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (this.a.size() > 0) {
                    if (Intrinsics.areEqual(this.b.LJI, activity)) {
                        callback.run();
                    } else {
                        C1703300uJh.LIZIZ(customDetectorFactory.LIZ.getGroupId());
                        this.b.LIZ().LJI();
                    }
                }
            }

            @Override // android.app.Application.ActivityLifecycleCallbacks
            public final void onActivityCreated(Activity activity, Bundle bundle) {
                Intrinsics.checkNotNullParameter(activity, "activity");
                if (activity instanceof InterfaceC848903Dg) {
                    return;
                }
                this.a.add(Integer.valueOf(activity.hashCode()));
            }
        };
        this.LJIIIIZZ = r1;
        application.registerActivityLifecycleCallbacks(r1);
    }

    @Override // X.AbstractC2206101BFt
    public final void LIZLLL(ARunnableS45S1200000_46 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        ((AbstractC2206101BFt) this.LJFF.getValue()).LIZLLL(callback);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewExposeChecker$CustomDetectorFactory$createDetector$1(ViewExposeChecker.CustomDetectorFactory customDetectorFactory, View view) {
        super(view);
        this.LJIIIZ = customDetectorFactory;
        this.LJFF = CommonUtilsKt.LJJIIZ(new ALambdaS571S0200000_46(view, this, 18));
        FragmentActivity fragmentActivityLJIIJ = CommonUtilsKt.LJIIJ(customDetectorFactory.LIZ.LJI().getContext());
        this.LJI = fragmentActivityLJIIJ;
        this.LJII = fragmentActivityLJIIJ.getApplication();
    }
}
