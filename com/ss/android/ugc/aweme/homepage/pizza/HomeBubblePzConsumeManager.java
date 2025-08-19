package com.ss.android.ugc.aweme.homepage.pizza;

import X.C1BUJ;
import X.C1BXY;
import X.C1BYF;
import android.os.SystemClock;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.homepage.experiment.HomeBubbleConsumeInterval;
import com.ss.android.ugc.aweme.homepage.log.PLog;
import com.ss.android.ugc.aweme.log.ab.HpHomeLogPerformanceOptExp;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS877S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class HomeBubblePzConsumeManager {
    public final FragmentActivity LIZ;
    public final Map<String, C1BYF> LIZIZ;
    public boolean LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    public HomeBubblePzConsumeManager(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
        this.LIZIZ = new LinkedHashMap();
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.PUBLICATION;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 762));
        this.LJ = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 764));
        this.LJFF = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS877S0100000_46(this, 763));
    }

    public final void LIZ(String str) {
        C1BYF c1byf = (C1BYF) ((LinkedHashMap) this.LIZIZ).get(str);
        if (c1byf != null && !Intrinsics.areEqual(c1byf.LIZ.state(), "none") && !Intrinsics.areEqual(c1byf.LIZ.state(), "consume")) {
            long jElapsedRealtime = (SystemClock.elapsedRealtime() - c1byf.LIZIZ) / 1000;
            if (jElapsedRealtime <= ((Number) HomeBubbleConsumeInterval.LIZ.getValue()).intValue() || Intrinsics.areEqual(c1byf.LIZ.state(), "show")) {
                C1BUJ c1buj = C1BUJ.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("HomeBubblePzConsumeManager checkConsumeBubble, showTime:");
                sb.append(c1byf.LIZIZ);
                sb.append(" passedTime:");
                sb.append(jElapsedRealtime);
                sb.append(" componentState:");
                sb.append(c1byf.LIZ.state());
                String strRelease = StringBuilderCache.release(sb);
                if (!HpHomeLogPerformanceOptExp.LIZ()) {
                    c1buj.getClass();
                    PLog.LJFF("Bubble", strRelease);
                }
                C1BXY homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility();
                if (homeTabPzAbility != null) {
                    homeTabPzAbility.Tg0(false, c1byf.LIZ, str);
                }
            }
        }
    }
}
