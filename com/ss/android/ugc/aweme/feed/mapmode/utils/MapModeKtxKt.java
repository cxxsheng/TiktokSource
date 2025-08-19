package com.ss.android.ugc.aweme.feed.mapmode.utils;

import X.C840820Wrt;
import com.bytedance.common.utility.UIUtils;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class MapModeKtxKt {
    public static final int LIZ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return (int) UIUtils.dip2Px(C840820Wrt.LIZJ(), number.floatValue());
    }

    public static final <T> T runOnUiThread(T t2, long j, final Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(block, "block");
        if (j <= 0) {
            ThreadUtils.runOnUiThread(new Runnable(block) { // from class: X.0JgY
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(block, "function");
                    this.a = block;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
            return t2;
        }
        ThreadUtils.LIZJ(j, new Runnable(block) { // from class: X.0JgY
            public CallbackRunnable _d_p;
            public final /* synthetic */ Function0 a;

            {
                Intrinsics.checkNotNullParameter(block, "function");
                this.a = block;
            }

            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                this.a.invoke();
            }
        });
        return t2;
    }
}
