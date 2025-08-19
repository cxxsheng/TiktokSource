package com.bytedance.android.shopping.anchorv4.voavhs.headv2.ability;

import X.InterfaceC330490Cqi;
import X.InterfaceC330720Cr5;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.camera.sdk.BuildConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;
import kotlin.jvm.internal.ALambdaS112S0101000_7;
import kotlin.jvm.internal.ALambdaS18S0010000_7;
import kotlin.jvm.internal.ALambdaS22S0001000_7;
import kotlin.jvm.internal.ALambdaS58S1000000_7;
import kotlin.jvm.internal.ALambdaS5S0000001_7;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class EventDispatcher implements InterfaceC330720Cr5, InterfaceC330490Cqi {
    public volatile boolean a;
    public final List<InterfaceC330490Cqi> b = new ArrayList();

    @Override // X.InterfaceC330490Cqi
    public final void LJIIIIZZ() {
        LIZ(AFLambdaS359S0000000_7.get$arr$(BuildConfig.VERSION_CODE));
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIILJJIL() {
        LIZ(AFLambdaS359S0000000_7.get$arr$(NitaOptAB.OPEN_ALL));
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIILL() {
        LIZ(AFLambdaS359S0000000_7.get$arr$(124));
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIJ() {
        LIZ(AFLambdaS359S0000000_7.get$arr$(125));
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIJJLI() {
        LIZ(AFLambdaS359S0000000_7.get$arr$(122));
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJJ() {
        LIZ(AFLambdaS359S0000000_7.get$arr$(126));
    }

    @Override // X.InterfaceC330490Cqi
    public final void onDestroy() {
        LIZ(AFLambdaS359S0000000_7.get$arr$(123));
    }

    @Override // X.InterfaceC330490Cqi
    public final void onPause() {
        LIZ(AFLambdaS359S0000000_7.get$arr$(128));
    }

    @Override // X.InterfaceC330490Cqi
    public final void onResume() {
        LIZ(AFLambdaS359S0000000_7.get$arr$(129));
    }

    @Override // X.InterfaceC330490Cqi
    public final void LIZLLL(boolean z) {
        LIZ(new ALambdaS18S0010000_7(z, 0));
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJFF(float f) {
        LIZ(new ALambdaS5S0000001_7(f, 0));
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJI(boolean z) {
        LIZ(new ALambdaS18S0010000_7(z, 3));
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIIJ(boolean z) {
        LIZ(new ALambdaS18S0010000_7(z, 2));
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIJJ(String str) {
        LIZ(new ALambdaS58S1000000_7(str, 6));
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJJI(int i) {
        LIZ(new ALambdaS22S0001000_7(i, 1));
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJJIFFI(boolean z) {
        LIZ(new ALambdaS18S0010000_7(z, 1));
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJJIJL(int i) {
        LIZ(new ALambdaS22S0001000_7(i, 3));
    }

    @Override // X.InterfaceC330490Cqi
    public final void onPageSelected(int i) {
        LIZ(new ALambdaS22S0001000_7(i, 2));
    }

    public final void LIZ(Function1<? super InterfaceC330490Cqi, Unit> function1) {
        this.a = true;
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            function1.invoke(it.next());
        }
        this.a = false;
    }

    @Override // X.InterfaceC330720Cr5
    public final void LJIILLIIL(final InterfaceC330490Cqi listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Runnable runnable = new Runnable() { // from class: X.0Cr2
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (!((ArrayList) this.a.b).contains(listener)) {
                    ((ArrayList) this.a.b).add(listener);
                }
            }
        };
        if (this.a) {
            Lazy lazy = UIUtils.LIZ;
            UIUtils.LIZIZ().post(runnable);
        } else {
            runnable.run();
        }
    }

    @Override // X.InterfaceC330720Cr5
    public final boolean LJIIL(final InterfaceC330490Cqi listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.a) {
            boolean zContains = ((ArrayList) this.b).contains(listener);
            Lazy lazy = UIUtils.LIZ;
            UIUtils.LIZIZ().post(new Runnable() { // from class: X.0Cr3
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((ArrayList) this.a.b).remove(listener);
                }
            });
            return zContains;
        }
        return ((ArrayList) this.b).remove(listener);
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJ(final int i, final boolean z) {
        LIZ(new Function1<InterfaceC330490Cqi, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.headv2.ability.EventDispatcher$onFoldableTabStatusUpdate$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC330490Cqi interfaceC330490Cqi) {
                InterfaceC330490Cqi it = interfaceC330490Cqi;
                Intrinsics.checkNotNullParameter(it, "it");
                it.LJ(i, z);
                return Unit.INSTANCE;
            }
        });
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIJI(int i, Boolean bool) {
        LIZ(new ALambdaS112S0101000_7(i, bool, 3));
    }

    @Override // X.InterfaceC330490Cqi
    public final void LJIIZILJ(final int i, final ImageInfo imageInfo, final boolean z, final int i2) {
        LIZ(new Function1<InterfaceC330490Cqi, Unit>() { // from class: com.bytedance.android.shopping.anchorv4.voavhs.headv2.ability.EventDispatcher$onBitmapLoaded$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC330490Cqi interfaceC330490Cqi) {
                InterfaceC330490Cqi it = interfaceC330490Cqi;
                Intrinsics.checkNotNullParameter(it, "it");
                it.LJIIZILJ(i, imageInfo, z, i2);
                return Unit.INSTANCE;
            }
        });
    }
}
