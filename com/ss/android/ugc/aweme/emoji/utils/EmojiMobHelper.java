package com.ss.android.ugc.aweme.emoji.utils;

import X.C1849320y7D;
import X.C1862420ySL;
import X.C1863790yUY;
import X.C1866710yZG;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class EmojiMobHelper {
    public static final int LIZ;
    public static final C1863790yUY LIZIZ;

    static {
        int i = C1862420ySL.LIZLLL;
        LIZ = i;
        LIZIZ = new C1863790yUY(i);
    }

    @JvmStatic
    public static final void LIZ(final int i, final long j, final String enterMethod, final String enterFrom) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (LIZ == -1) {
            return;
        }
        C1863790yUY c1863790yUY = LIZIZ;
        Function0<Unit> function0 = new Function0<Unit>() { // from class: com.ss.android.ugc.aweme.emoji.utils.EmojiMobHelper$mobCheckEmoji$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                int i2 = EmojiMobHelper.LIZ;
                C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                c1849320y7D.LJIL(i, "count");
                c1849320y7D.LJIJJLI(j, "duration");
                c1849320y7D.LJJIFFI("enter_method", enterMethod);
                c1849320y7D.LJJIFFI("enter_from", enterFrom);
                C1866710yZG.LJFF("check_emoji_event", c1849320y7D.builder());
                return Unit.INSTANCE;
            }
        };
        c1863790yUY.getClass();
        if (c1863790yUY.LIZIZ.getAndIncrement() == c1863790yUY.LIZ) {
            function0.invoke();
            c1863790yUY.LIZIZ.set(0);
        }
    }
}
