package com.ss.android.ugc.aweme.detail.ultra.component.business;

import X.C0LMU;
import X.C0LNQ;
import X.C0LOB;
import X.InterfaceC551290Lcy;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.detail.ultra.component.base.lifecycle.LifecycleOwnerType;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.refactor.douyin.share.impl.ShareUtilImpl;
import kotlin.jvm.internal.ALambdaS950S0100000_13;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes6.dex */
public final class UGComponent extends C0LOB implements InterfaceC551290Lcy {
    public String b = "";
    public int c;
    public boolean d;

    @Override // X.C0LOB
    public final boolean LJIILJJIL() {
        return true;
    }

    @Override // X.InterfaceC551290Lcy
    public final void onDestroyView() {
    }

    @Override // X.InterfaceC551290Lcy
    public final void setUserVisibleHint(boolean z) {
    }

    @Override // X.C0LOB
    public final void LJIIZILJ() {
        LJIILL().Fu0().LJJI(new ALambdaS950S0100000_13(this, 16));
    }

    @Override // X.InterfaceC551290Lcy
    public final void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LIZJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJI(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIIZZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIIZ(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.InterfaceC551500LdJ
    public final void LJIIL(LifecycleOwnerType type) {
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Subscribe
    public final void onVideoProgressEvent(C0LMU event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Aweme aweme = event.LIZ;
        if (aweme != null) {
            if (!C0LNQ.LIZ.LIZIZ(aweme.getAid()) && event.LIZIZ > 33.3d && ShareUtilImpl.LJJJLIIL().LJJIJLIJ(0)) {
                LJIILL().R90().showShareGuide(0);
            }
        }
    }

    @Override // X.InterfaceC551290Lcy
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
    }
}
