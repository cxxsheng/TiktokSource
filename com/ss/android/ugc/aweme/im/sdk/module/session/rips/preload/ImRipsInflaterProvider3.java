package com.ss.android.ugc.aweme.im.sdk.module.session.rips.preload;

import X.C0WP6;
import X.C1867020yZl;
import X.InterfaceC1728110uxi;
import X.InterfaceC1867010yZk;
import X.InterfaceC834820WiD;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import kotlin.jvm.internal.ALambdaS867S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class ImRipsInflaterProvider3 implements InterfaceC1867010yZk {
    public final InterfaceC1728110uxi LIZ;
    public final Context LIZIZ;

    @Override // X.InterfaceC1867010yZk
    public final InterfaceC834820WiD LIZ() {
        final C0WP6 c0wp6 = new C0WP6(new ALambdaS867S0100000_36(this, 626));
        return new C1867020yZl(new InterfaceC834820WiD(c0wp6) { // from class: X.0WiC
            public static final /* synthetic */ int LIZIZ = 0;
            public final InterfaceC834820WiD LIZ;

            {
                Intrinsics.checkNotNullParameter(c0wp6, "delegate");
                this.LIZ = c0wp6;
            }

            @Override // X.InterfaceC834820WiD
            public final View LIZ(Context context, int i, ViewGroup viewGroup, String scene) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(scene, "scene");
                if (context instanceof Activity) {
                    View viewLIZ = C1865870yXu.LIZ((Activity) context, i, C829040WXj.LIZ(i));
                    if (viewLIZ != null) {
                        return viewLIZ;
                    }
                }
                System.currentTimeMillis();
                View viewLIZ2 = this.LIZ.LIZ(context, i, viewGroup, scene);
                System.currentTimeMillis();
                return viewLIZ2;
            }
        }, this.LIZ.LJ());
    }

    public ImRipsInflaterProvider3(Context hostContext, InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(hostContext, "hostContext");
        this.LIZ = ripsContext;
        this.LIZIZ = hostContext;
    }
}
