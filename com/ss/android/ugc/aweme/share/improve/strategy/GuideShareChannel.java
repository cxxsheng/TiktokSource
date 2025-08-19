package com.ss.android.ugc.aweme.share.improve.strategy;

import X.AbstractC1082920eB5;
import X.C1082940eB7;
import X.C1085760eFf;
import X.InterfaceC1094210eTI;
import com.ss.android.ugc.aweme.sharer.ForwardChannel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class GuideShareChannel extends ForwardChannel {
    public final AbstractC1082920eB5 b;
    public final String c;

    public final boolean LJ() {
        C1082940eB7 c1082940eB7;
        AbstractC1082920eB5 abstractC1082920eB5 = this.b;
        if ((abstractC1082920eB5 instanceof C1082940eB7) && (c1082940eB7 = (C1082940eB7) abstractC1082920eB5) != null) {
            if (!c1082940eB7.LJIIIIZZ().isAwemeFromXiGua() || C1085760eFf.LIZ()) {
                return true;
            }
            return false;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x0120  */
    @Override // com.ss.android.ugc.aweme.sharer.AbstractChannel, X.InterfaceC1094210eTI
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJI(android.content.Context r16, X.AbstractC20673315oG r17) {
        /*
            Method dump skipped, instructions count: 291
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.share.improve.strategy.GuideShareChannel.LJI(android.content.Context, X.15oG):boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GuideShareChannel(InterfaceC1094210eTI channel, AbstractC1082920eB5 commonModel, String enterFrom) {
        super(channel);
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(commonModel, "commonModel");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.b = commonModel;
        this.c = enterFrom;
    }
}
