package com.ss.android.ugc.aweme.im.sdk.module.session.rips.titlebar;

import X.AbstractC1864240yVH;
import X.C1864890yWK;
import X.RunnableC788370UpU;
import android.content.Context;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.rips.NestedRipsLogic;
import kotlin.jvm.internal.AFLambdaS334S0000000_36;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class TitleBarLogic extends NestedRipsLogic<C1864890yWK> {

    public static final class TitleBarPreloader extends AbstractC1864240yVH {
        public static final TitleBarPreloader LJ = new TitleBarPreloader();

        public TitleBarPreloader() {
            super("title_bar_preload");
        }

        @Override // X.AbstractC1864240yVH
        public final void LIZJ(Context activity, RunnableC788370UpU taskCollector) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            Intrinsics.checkNotNullParameter(taskCollector, "taskCollector");
            taskCollector.LIZ(AFLambdaS334S0000000_36.get$arr$(594));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TitleBarLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
    }
}
