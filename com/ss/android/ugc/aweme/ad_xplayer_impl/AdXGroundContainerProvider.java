package com.ss.android.ugc.aweme.ad_xplayer_impl;

import X.InterfaceC19767012Fl;
import androidx.fragment.app.Fragment;
import com.bytedance.ies.abmock.ABManager;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS337S0000000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class AdXGroundContainerProvider {
    public static final Lazy<AdXGroundContainerProvider> LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS337S0000000_39.get$arr$(345));
    public Fragment LIZ;
    public final boolean LIZIZ = ABManager.getInstance().getBooleanValue(true, "show_refactor_container", 31744, false);

    /* JADX WARN: Type inference failed for: r0v1, types: [X.12Fl, androidx.fragment.app.Fragment, java.lang.Object] */
    public final InterfaceC19767012Fl LIZ() {
        Fragment adXGroundContainer;
        if (this.LIZ == null) {
            if (this.LIZIZ) {
                adXGroundContainer = new AdXPlayerContainerV2();
            } else {
                adXGroundContainer = new AdXGroundContainer();
            }
            this.LIZ = adXGroundContainer;
        }
        ?? r0 = this.LIZ;
        Intrinsics.checkNotNull(r0);
        return r0;
    }
}
