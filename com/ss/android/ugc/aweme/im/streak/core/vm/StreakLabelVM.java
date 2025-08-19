package com.ss.android.ugc.aweme.im.streak.core.vm;

import X.C1101240eed;
import X.C15NB;
import X.C15NF;
import X.C15NM;
import X.C15NW;
import X.C15NY;
import X.C15NZ;
import X.C1747810vTU;
import X.C1747820vTV;
import X.C395970FXs;
import android.graphics.drawable.Drawable;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.relations.ChatMilestoneUIManager;
import com.ss.android.ugc.aweme.im.streak.constant.StreakLevel;
import com.ss.android.ugc.aweme.im.streak.constant.StreakState;
import com.ss.android.ugc.aweme.im.streak.core.model.repo.StreakDataRepository;
import com.ss.android.ugc.aweme.im.streak.settings.StreakFpsOpt;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS515S0200000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class StreakLabelVM extends C15NW<C15NZ> {
    public static boolean LJFF;
    public C15NB LIZLLL;
    public Integer LJ;

    public final C15NZ LJ() {
        boolean z;
        C15NB c15nbLIZLLL = StreakDataRepository.LIZLLL(this.LIZ.LIZIZ);
        if (c15nbLIZLLL == null) {
            c15nbLIZLLL = new C15NB(null, 0, null, 0, 0, null, null, null, null, null, null, null, null, null, null, 262143);
        }
        int state = c15nbLIZLLL.a.getState();
        int i = c15nbLIZLLL.b;
        Integer num = this.LJ;
        if (num != null && num.intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str = c15nbLIZLLL.c;
        String strLIZ = C15NM.LIZ(c15nbLIZLLL);
        Drawable drawableLIZJ = LIZJ(c15nbLIZLLL);
        C15NY c15ny = this.LIZ;
        String strLIZIZ = C15NM.LIZIZ(c15nbLIZLLL, c15ny.LJ, c15ny.LIZJ);
        C15NY c15ny2 = this.LIZ;
        int iLIZJ = C15NM.LIZJ(c15nbLIZLLL, c15ny2.LJ, c15ny2.LIZ());
        boolean zLJFF = LJFF(c15nbLIZLLL);
        boolean zLJI = LJI(c15nbLIZLLL);
        C15NY c15ny3 = this.LIZ;
        C15NZ c15nz = new C15NZ(state, str, z, i, strLIZIZ, iLIZJ, strLIZ, drawableLIZJ, zLJFF, zLJI, (List<String>) C15NM.LIZLLL(c15nbLIZLLL, c15ny3.LJ, c15ny3.LIZJ), c15nbLIZLLL.p);
        this.LIZLLL = c15nbLIZLLL;
        return c15nz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public StreakLabelVM(C15NY context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        if (!LJFF) {
            LJFF = true;
            C395970FXs.LIZ();
        }
    }

    public final void LJII(int i) {
        this.LJ = Integer.valueOf(i);
        if (this.LIZIZ.getValue() != null) {
            LIZ(new ALambdaS926S0100000_42(this, 297));
        }
    }

    public static Drawable LIZJ(C15NB c15nb) {
        String strLIZIZ;
        String strLIZJ;
        C1747810vTU c1747810vTU;
        C1747810vTU c1747810vTU2;
        if (StreakFpsOpt.LIZLLL && c15nb.a == StreakState.LIGHT_DOWN) {
            return null;
        }
        C1747820vTV c1747820vTV = c15nb.i;
        if (c1747820vTV != null && (c1747810vTU2 = c1747820vTV.LIZ) != null) {
            strLIZIZ = c1747810vTU2.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        C1747820vTV c1747820vTV2 = c15nb.i;
        if (c1747820vTV2 != null && (c1747810vTU = c1747820vTV2.LIZ) != null) {
            strLIZJ = c1747810vTU.LIZJ();
        } else {
            strLIZJ = null;
        }
        if (strLIZIZ == null || strLIZIZ.length() == 0 || strLIZJ == null || strLIZJ.length() == 0) {
            return null;
        }
        String str = c15nb.c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZIZ);
        sb.append(':');
        sb.append(strLIZJ);
        return ChatMilestoneUIManager.LIZLLL(str, StringBuilderCache.release(sb));
    }

    public final C15NZ LIZIZ(C15NB data) {
        boolean z;
        Intrinsics.checkNotNullParameter(data, "data");
        int state = data.a.getState();
        String str = data.c;
        int i = data.b;
        String strLIZ = C15NM.LIZ(data);
        Integer num = this.LJ;
        if (num != null && num.intValue() == 0) {
            z = true;
        } else {
            z = false;
        }
        Drawable drawableLIZJ = LIZJ(data);
        C15NY c15ny = this.LIZ;
        String strLIZIZ = C15NM.LIZIZ(data, c15ny.LJ, c15ny.LIZJ);
        C15NY c15ny2 = this.LIZ;
        int iLIZJ = C15NM.LIZJ(data, c15ny2.LJ, c15ny2.LIZ());
        boolean zLJFF = LJFF(data);
        boolean zLJI = LJI(data);
        C15NY c15ny3 = this.LIZ;
        return new C15NZ(state, str, z, i, strLIZIZ, iLIZJ, strLIZ, drawableLIZJ, zLJFF, zLJI, C15NM.LIZLLL(data, c15ny3.LJ, c15ny3.LIZJ), 2048);
    }

    public final boolean LJFF(C15NB c15nb) {
        C15NB c15nb2;
        StreakState streakState;
        boolean zLIZ = C1101240eed.LIZ(this.LIZ.LIZJ);
        if (this.LIZ.LIZLLL && (c15nb2 = this.LIZLLL) != null) {
            String str = null;
            if (Intrinsics.areEqual(c15nb2.c, StreakLevel.LEVEL_NO_LEVEL.getLevel())) {
                if (!c15nb.s) {
                    C15NB c15nb3 = this.LIZLLL;
                    if (c15nb3 != null) {
                        streakState = c15nb3.a;
                    } else {
                        streakState = null;
                    }
                    if (streakState != StreakState.LIGHT_DOWN || c15nb.a != StreakState.LIGHT || !zLIZ) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
            C15NB c15nb4 = this.LIZLLL;
            if (c15nb4 != null) {
                str = c15nb4.c;
            }
            if (!Intrinsics.areEqual(str, c15nb.c)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJI(C15NB c15nb) {
        C15NB c15nb2;
        int i;
        int i2;
        StreakState streakState;
        boolean zLIZ = C1101240eed.LIZ(this.LIZ.LIZJ);
        if (!this.LIZ.LIZLLL || (c15nb2 = this.LIZLLL) == null || c15nb.a != StreakState.LIGHT || (i = c15nb.b) <= 0 || (i2 = c15nb2.b) == i) {
            return false;
        }
        Integer numValueOf = Integer.valueOf(i2);
        if ((numValueOf == null || numValueOf.intValue() < 1) && (c15nb.s || !zLIZ)) {
            return false;
        }
        C15NB c15nb3 = this.LIZLLL;
        if (c15nb3 != null) {
            streakState = c15nb3.a;
        } else {
            streakState = null;
        }
        if (streakState == StreakState.RECOVER && (c15nb.s || !zLIZ)) {
            return false;
        }
        return true;
    }

    public final void LIZLLL(String conversationId, Function1<? super C15NZ, Unit> function1) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        ConcurrentHashMap<String, ConcurrentHashSet<C15NF>> concurrentHashMap = StreakDataRepository.LIZ;
        StreakDataRepository.LJ(conversationId, new ALambdaS515S0200000_42((Function1) function1, (Function1<? super C15NZ, Unit>) this, (StreakLabelVM) 59));
    }
}
