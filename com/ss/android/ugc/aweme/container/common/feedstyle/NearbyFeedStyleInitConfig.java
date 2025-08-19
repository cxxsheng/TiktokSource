package com.ss.android.ugc.aweme.container.common.feedstyle;

import X.C972830bJW;
import X.C990710bmM;
import X.C990720bmN;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS854S0100000_23;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class NearbyFeedStyleInitConfig {
    public static final C972830bJW<NearbyFeedStyleInitConfig> LJIIIIZZ = new C972830bJW<>(AFLambdaS381S0000000_23.get$arr$(194));
    public final NearbyPageType LIZ;
    public final Lazy LIZIZ;
    public volatile boolean LIZJ;
    public volatile boolean LIZLLL;
    public volatile boolean LJ;
    public Boolean LJFF;
    public C990710bmM LJI;
    public C990720bmN LJII;

    public final Keva LIZLLL() {
        return (Keva) this.LIZIZ.getValue();
    }

    public final C990710bmM LIZ() {
        C990710bmM c990710bmM;
        if (this.LIZLLL) {
            return this.LJI;
        }
        try {
            c990710bmM = (C990710bmM) GsonUtil.getGson().fromJson(LIZLLL().getString("dual_switch_guide_rule", ""), C990710bmM.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con.com.fee41.nea66", "gduaswgurul", "java/lang/Exception", ProfileManager.VERSION);
            c990710bmM = null;
        }
        this.LJI = c990710bmM;
        this.LIZLLL = true;
        return this.LJI;
    }

    public final Boolean LIZIZ() {
        Boolean boolValueOf;
        if (this.LIZJ) {
            return this.LJFF;
        }
        if (LIZLLL().contains("enable_switch_feed_style")) {
            boolValueOf = Boolean.valueOf(LIZLLL().getBoolean("enable_switch_feed_style", false));
        } else {
            boolValueOf = null;
        }
        this.LJFF = boolValueOf;
        this.LIZJ = true;
        return this.LJFF;
    }

    public final C990720bmN LIZJ() {
        C990720bmN c990720bmN;
        if (this.LJ) {
            return this.LJII;
        }
        try {
            c990720bmN = (C990720bmN) GsonUtil.getGson().fromJson(LIZLLL().getString("full_switch_guide_rule", ""), C990720bmN.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con.com.fee41.nea66", "gfuswgurul", "java/lang/Exception", ProfileManager.VERSION);
            c990720bmN = null;
        }
        this.LJII = c990720bmN;
        this.LJ = true;
        return this.LJII;
    }

    public NearbyFeedStyleInitConfig(NearbyPageType pageType) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        this.LIZ = pageType;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS854S0100000_23(this, 324));
    }
}
