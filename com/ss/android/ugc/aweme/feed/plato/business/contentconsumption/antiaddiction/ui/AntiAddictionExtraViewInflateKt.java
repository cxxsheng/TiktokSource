package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.antiaddiction.ui;

import X.C0B94;
import X.C0BN6;
import X.C0BN9;
import android.view.ViewGroup;
import com.ss.android.ugc.aweme.feed.model.AntiAddictionMask;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class AntiAddictionExtraViewInflateKt {
    public static final C0BN9 LIZ(ViewGroup container, AntiAddictionMask mask, C0B94 c0b94) {
        Function3 function3;
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(mask, "mask");
        int i = C0BN6.LIZ[mask.getType().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    function3 = AntiAddictionExtraViewInflateKt$inflateExtraView$3.INSTANCE;
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                function3 = AntiAddictionExtraViewInflateKt$inflateExtraView$2.INSTANCE;
            }
        } else {
            function3 = AntiAddictionExtraViewInflateKt$inflateExtraView$1.INSTANCE;
        }
        return (C0BN9) function3.invoke(container, mask, c0b94);
    }
}
