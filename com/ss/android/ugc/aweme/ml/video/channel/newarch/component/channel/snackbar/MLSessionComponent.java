package com.ss.android.ugc.aweme.ml.video.channel.newarch.component.channel.snackbar;

import X.C1B77;
import X.C1B8J;
import X.InterfaceC1231840i3H;
import X.InterfaceC534800KrT;
import android.os.Bundle;
import android.view.View;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.dispatcher.IDispatcher;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MLSessionComponent extends C1B8J implements InterfaceC1231840i3H {
    public static boolean b;

    @Override // X.InterfaceC1231840i3H
    public final void handlePageResume(boolean z) {
    }

    @Override // X.InterfaceC1231840i3H
    public final void handlePageStop(boolean z) {
    }

    @Override // X.C1B8J
    public final void LJJIIJ(boolean z) {
        if (z) {
            LJIILIIL().M70(new InterfaceC534800KrT() { // from class: X.1B75
            }, IDispatcher.EventType.NONE);
        } else {
            LJIILIIL().M70(new InterfaceC534800KrT() { // from class: X.1B74
            }, IDispatcher.EventType.NONE);
        }
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIIIZZ(Integer num) {
        if (num != null) {
            if (num.intValue() == 3 || num.intValue() == 4) {
                b = false;
                LJIILIIL().M70(new InterfaceC534800KrT() { // from class: X.1B76
                }, IDispatcher.EventType.NONE);
            }
        }
    }

    @Override // X.InterfaceC1231840i3H
    public final void LJIIJ(Integer num) {
        if (num != null) {
            if (num.intValue() == 3 || num.intValue() == 4) {
                b = true;
                LJIILIIL().M70(new C1B77(), IDispatcher.EventType.NONE);
            }
        }
    }

    @Override // X.C1B8J
    public final void LJJIII(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        LJIILIIL().M70(new C1B77(), IDispatcher.EventType.NONE);
        b = true;
    }
}
