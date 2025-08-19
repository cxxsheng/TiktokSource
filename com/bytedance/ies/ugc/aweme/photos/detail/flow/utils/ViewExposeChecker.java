package com.bytedance.ies.ugc.aweme.photos.detail.flow.utils;

import X.AbstractC2206101BFt;
import X.C1071660dsv;
import X.C1BFI;
import X.C1BFL;
import X.C1BFM;
import X.C1BGL;
import X.C506820JnR;
import X.InterfaceC1074520dxX;
import X.InterfaceC2206021BFl;
import X.InterfaceC2206161BFz;
import X.InterfaceC2206251BGi;
import X.InterfaceC2206261BGj;
import X.InterfaceC2206281BGl;
import android.view.View;
import com.bytedance.ies.sight.SightBuilder;
import com.bytedance.ies.ugc.aweme.category.utils.CommonUtilsKt;
import com.bytedance.ies.ugc.aweme.photos.detail.slides.ui.CustomCoordinatorLayout;
import com.bytedance.ies.ugc.aweme.photos.detail.slides.ui.PadDetailScrollableViewPager;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class ViewExposeChecker implements InterfaceC1074520dxX {
    public C1BGL LIZ;
    public final Lazy LIZIZ = CommonUtilsKt.LJJIIZ(new ALambdaS877S0100000_46(this, 91));
    public boolean LIZJ;

    @Override // X.InterfaceC1074520dxX
    public final void cancel() {
        C1BGL c1bgl = this.LIZ;
        if (c1bgl != null) {
            c1bgl.LJIIIZ();
            this.LIZ = null;
            List<InterfaceC2206161BFz> list = C1BFM.LIZ;
            Object value = this.LIZIZ.getValue();
            List<C1BFI> list2 = C1BFM.LIZIZ;
            if (value != null) {
                ((ArrayList) list2).remove(value);
            }
        }
    }

    public static final class CustomDetectorFactory implements InterfaceC2206161BFz {
        public final InterfaceC2206021BFl LIZ;

        public CustomDetectorFactory(InterfaceC2206021BFl target) {
            Intrinsics.checkNotNullParameter(target, "target");
            this.LIZ = target;
        }

        @Override // X.InterfaceC2206161BFz
        public final AbstractC2206101BFt LIZ(View view) {
            Intrinsics.checkNotNullParameter(view, "view");
            if (!(view instanceof PadDetailScrollableViewPager)) {
                return null;
            }
            return new ViewExposeChecker$CustomDetectorFactory$createDetector$1(this, view);
        }
    }

    @Override // X.InterfaceC1074520dxX
    public final void LIZ(final InterfaceC2206021BFl subscriber) {
        Intrinsics.checkNotNullParameter(subscriber, "subscriber");
        SightBuilder sightBuilder = new SightBuilder();
        sightBuilder.groupId(subscriber.getGroupId());
        sightBuilder.repeatId(new InterfaceC2206281BGl() { // from class: X.1BFq
            @Override // X.InterfaceC2206281BGl
            public final Object provide() {
                return subscriber.LJIIZILJ();
            }
        });
        sightBuilder.canDetect(new C1BFL() { // from class: X.1BFn
            @Override // X.C1BFL
            public final C1BE4 LIZ(View ancestor) {
                Intrinsics.checkNotNullParameter(ancestor, "ancestor");
                if (ancestor instanceof PadDetailScrollableViewPager) {
                    return new C1BE4(true, true, 4);
                }
                if (ancestor instanceof CustomCoordinatorLayout) {
                    return new C1BE4(true, false, 4);
                }
                return new C1BE4(false, false, 4);
            }
        });
        sightBuilder.registerDetectorFactory(new CustomDetectorFactory(subscriber));
        sightBuilder.delay(100L);
        sightBuilder.optimize(false);
        sightBuilder.minVisiblePercent(subscriber.LJIIL());
        sightBuilder.sightLog(new InterfaceC2206251BGi() { // from class: X.1BFs
            @Override // X.InterfaceC2206251BGi
            public final void log(String it) {
                Intrinsics.checkNotNullParameter(it, "it");
            }
        });
        C1BGL c1bglBuild = sightBuilder.build(subscriber.LJI());
        View viewLJIIJ = subscriber.LJIIJ();
        if (viewLJIIJ != null) {
            c1bglBuild.LIZ(viewLJIIJ);
        }
        c1bglBuild.LIZIZ(new InterfaceC2206261BGj() { // from class: X.1BFm
            @Override // X.InterfaceC2206261BGj
            public final void LIZ(boolean z) {
                if (z) {
                    subscriber.LJJIIZI();
                } else {
                    subscriber.onHidden();
                }
            }
        });
        this.LIZ = c1bglBuild;
        List<InterfaceC2206161BFz> list = C1BFM.LIZ;
        C1BFM.LIZ((C1BFI) this.LIZIZ.getValue());
        if (!this.LIZJ) {
            ((C1071660dsv) CommonUtilsKt.LJJIJ(subscriber.LJI().getContext(), C1071660dsv.class)).g.LJFF(subscriber.getOwner(), new C506820JnR(new ALambdaS908S0100000_24(this, 93)));
            this.LIZJ = true;
        }
    }
}
