package com.bytedance.live.artist.render;

import X.C1601910rgA;
import X.C1606840ro7;
import com.bytedance.live.artist.render.EntityState;
import com.bytedance.live.artist.render.RenderEntity$prepareAsync$1;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;

/* loaded from: classes27.dex */
public final class RenderEntity$prepareAsync$1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ RenderEntity a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Function0 c;

    public RenderEntity$prepareAsync$1(RenderEntity renderEntity, boolean z, Function0 function0) {
        this.a = renderEntity;
        this.b = z;
        this.c = function0;
    }

    /* renamed from: com.bytedance.live.artist.render.RenderEntity$prepareAsync$1$1, reason: invalid class name */
    public static final class AnonymousClass1 implements Runnable {
        public CallbackRunnable _d_p;

        public AnonymousClass1() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            RenderEntity$prepareAsync$1.this.a.LIZLLL(AFLambdaS390S0000000_32.get$arr$(324));
            C1606840ro7 c1606840ro7 = RenderEntity$prepareAsync$1.this.a.LJIIIZ;
            c1606840ro7.LIZIZ.LIZIZ(new Runnable() { // from class: X.0rg6
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    RenderEntity$prepareAsync$1.this.a.LJI(EntityState.Prepared);
                    Function0 function0 = RenderEntity$prepareAsync$1.this.c;
                    if (function0 != null) {
                        function0.invoke();
                    }
                }
            });
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i = C1601910rgA.LIZ[this.a.LJII.ordinal()];
        if (i != 1) {
            if (i == 2 || i == 3) {
                return;
            }
        } else if (this.b) {
            this.a.LJI(EntityState.Init);
        }
        this.a.LJIIIZ.LIZ(new AnonymousClass1());
    }
}
