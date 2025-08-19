package com.bytedance.kmp.live.ug.livetab.skylight.appointment.ui;

import X.C0F5S;
import X.C1IOV;
import androidx.compose.animation.core.Animatable;
import androidx.compose.runtime.ComposerImpl;
import com.bytedance.kmp.live.ug.livetab.skylight.LiveRoomAvatarItemComponentKt;
import com.bytedance.kmp.live.ug.livetab.skylight.appointment.vm.SkyLightAppointmentViewModel;
import kotlin.jvm.internal.ALambdaS140S0201000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class SkyLightAppointmentComponentKt {
    public static final void LIZ(SkyLightAppointmentViewModel viewModel, Animatable<Float, ?> scale, C0F5S c0f5s, int i) {
        int i2;
        int i3;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(scale, "scale");
        ComposerImpl composerImplLJIJJLI = c0f5s.LJIJJLI(-2128116639);
        if ((i & 6) == 0) {
            if (composerImplLJIJJLI.LIZLLL(viewModel)) {
                i3 = 4;
            } else {
                i3 = 2;
            }
            i2 = i3 | i;
        } else {
            i2 = i;
        }
        if ((i2 & 3) == 2 && composerImplLJIJJLI.LJIIZILJ()) {
            composerImplLJIJJLI.LJIJ();
        } else {
            LiveRoomAvatarItemComponentKt.LIZ(viewModel, composerImplLJIJJLI, i2 & 14);
        }
        C1IOV c1iovLJJJJJL = composerImplLJIJJLI.LJJJJJL();
        if (c1iovLJJJJJL != null) {
            c1iovLJJJJJL.LIZLLL = new ALambdaS140S0201000_8(viewModel, (SkyLightAppointmentViewModel) scale, (Animatable<Float, ?>) i, 21);
        }
    }
}
