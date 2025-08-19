package com.ss.android.ugc.aweme.homepage.tab.pztask;

import X.C1BUJ;
import X.C1BXY;
import X.InterfaceC2210841BXz;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import java.util.List;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class LottieTask {
    public final String LIZ;
    public final String LIZIZ;
    public final List<String> LIZJ;
    public int LIZLLL;
    public int LJ;
    public String LJFF;

    public final void LIZIZ(InterfaceC2210841BXz callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZLLL = 1;
        C1BXY homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility();
        if (homeTabPzAbility != null) {
            homeTabPzAbility.xK(this.LIZ, this.LIZJ, this.LIZIZ, new ALambdaS518S0200000_46(this, callback, 112));
        }
    }

    public final void LIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (this.LIZLLL != 1) {
            return;
        }
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancel Lottie task from:");
        sb.append(from);
        sb.append(". current state:");
        sb.append(this.LIZLLL);
        sb.append(", tabId:");
        sb.append(this.LIZ);
        sb.append(" componentId: ");
        sb.append(this.LIZIZ);
        c1buj.LIZLLL("LottieTask", StringBuilderCache.release(sb));
        this.LJFF = from;
        this.LIZLLL = 3;
    }

    public LottieTask(String tabId, String componentId, List<String> locs) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(locs, "locs");
        this.LIZ = tabId;
        this.LIZIZ = componentId;
        this.LIZJ = locs;
        this.LJFF = "unknown";
    }
}
