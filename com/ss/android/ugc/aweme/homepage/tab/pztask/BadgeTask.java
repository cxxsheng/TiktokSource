package com.ss.android.ugc.aweme.homepage.tab.pztask;

import X.AbstractC1790870waw;
import X.C1790480waJ;
import X.C1791600wc7;
import X.C1791610wc8;
import X.C1BUJ;
import X.C1BXY;
import X.C2210601BXb;
import X.C853280XSp;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS268S0300000_46;
import kotlin.jvm.internal.ALambdaS518S0200000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class BadgeTask {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final List<String> LJ;
    public final C853280XSp LJFF;
    public final List<C1790480waJ> LJI;
    public int LJII;
    public int LJIIIIZZ;
    public String LJIIIZ;
    public long LJIIJ;
    public long LJIIJJI;

    public final boolean LIZIZ() {
        if (this.LJII != 3) {
            return true;
        }
        return false;
    }

    public final void LIZJ(Function1<? super C1791600wc7, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJII = 1;
        C1BXY homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility();
        if (homeTabPzAbility != null) {
            homeTabPzAbility.um(this.LIZ, this.LIZIZ, this.LJ, this.LIZLLL, this.LJI, new ALambdaS518S0200000_46(this, (BadgeTask) callback, (Function1<? super C1791600wc7, Unit>) 109));
        }
    }

    public final void LIZLLL(Function1<? super C1791600wc7, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJII = 1;
        C1BXY homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility();
        if (homeTabPzAbility != null) {
            homeTabPzAbility.no0(this.LIZ, this.LIZIZ, this.LJ, this.LIZLLL, new ALambdaS518S0200000_46(this, (BadgeTask) callback, (Function1<? super C1791600wc7, Unit>) 110));
        }
    }

    public final void LIZ(String from) {
        Intrinsics.checkNotNullParameter(from, "from");
        if (this.LJII != 1) {
            return;
        }
        this.LJIIIZ = from;
        C1BUJ c1buj = C1BUJ.LIZIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("cancel badge task from:");
        sb.append(from);
        sb.append(". current state:");
        sb.append(this.LJII);
        sb.append(", type:");
        sb.append(this.LIZLLL);
        sb.append(" tabId:");
        sb.append(this.LIZ);
        sb.append(" componentId: ");
        sb.append(this.LIZIZ);
        c1buj.LIZLLL("BadgeTask", StringBuilderCache.release(sb));
        this.LJII = 3;
    }

    public final void LJ(AbstractC1790870waw callFrom, Function2<? super C2210601BXb, ? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callFrom, "callFrom");
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LJII = 1;
        C1BXY homeTabPzAbility = EzHomePage.INSTANCE.getHomeTabPzAbility();
        if (homeTabPzAbility == null) {
            callback.invoke(new C2210601BXb(C1791610wc8.LIZJ("getHomeTabPzAbility null"), null, null), Boolean.FALSE);
        } else {
            homeTabPzAbility.a20(new ALambdaS268S0300000_46(this, (BadgeTask) callFrom, (AbstractC1790870waw) callback, (Function2<? super C2210601BXb, ? super Boolean, Unit>) 22));
        }
    }

    public BadgeTask(String tabId, String componentId, String str, String badgeType, List<String> locs, C853280XSp c853280XSp, List<C1790480waJ> list) {
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        Intrinsics.checkNotNullParameter(componentId, "componentId");
        Intrinsics.checkNotNullParameter(badgeType, "badgeType");
        Intrinsics.checkNotNullParameter(locs, "locs");
        this.LIZ = tabId;
        this.LIZIZ = componentId;
        this.LIZJ = str;
        this.LIZLLL = badgeType;
        this.LJ = locs;
        this.LJFF = c853280XSp;
        this.LJI = list;
        this.LJIIIZ = "";
    }
}
