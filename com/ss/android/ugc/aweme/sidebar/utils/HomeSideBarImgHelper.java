package com.ss.android.ugc.aweme.sidebar.utils;

import X.C1BQX;
import X.C2395621IjV;
import X.InterfaceC829820Wa9;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS884S0100000_53;

/* loaded from: classes50.dex */
public final class HomeSideBarImgHelper {
    public final InterfaceC829820Wa9 LIZ;
    public final LifecycleOwner LIZIZ;
    public LightenImageRequestBuilder LIZJ;
    public ImageDisplayListener LIZLLL;
    public boolean LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    public final void LIZIZ() {
        this.LIZLLL = null;
        this.LIZJ = null;
        InterfaceC829820Wa9 interfaceC829820Wa9 = this.LIZ;
        if (interfaceC829820Wa9 != null) {
            interfaceC829820Wa9.LJJJJZ((C2395621IjV) this.LJI.getValue());
        }
    }

    public HomeSideBarImgHelper(InterfaceC829820Wa9 interfaceC829820Wa9, LifecycleOwner lifecycleOwner) {
        this.LIZ = interfaceC829820Wa9;
        this.LIZIZ = lifecycleOwner;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS884S0100000_53(this, 67));
        this.LJI = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS884S0100000_53(this, 68));
    }

    public final void LIZ(LightenImageRequestBuilder lightenImageRequestBuilder, ImageDisplayListener imageDisplayListener) {
        this.LJ = false;
        this.LIZLLL = imageDisplayListener;
        this.LIZJ = lightenImageRequestBuilder;
        String str = null;
        if (lightenImageRequestBuilder != null && lightenImageRequestBuilder.LJJIJIIJI != null) {
            if (lightenImageRequestBuilder != null) {
                lightenImageRequestBuilder.display((ImageDisplayListener) this.LJFF.getValue());
                return;
            }
            return;
        }
        C1BQX c1bqx = C1BQX.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("display view null. calledId:");
        if (lightenImageRequestBuilder != null) {
            str = lightenImageRequestBuilder.LJJIIZ;
        }
        sb.append(str);
        c1bqx.LIZ("HomeSideBarImgHelper", StringBuilderCache.release(sb));
    }
}
