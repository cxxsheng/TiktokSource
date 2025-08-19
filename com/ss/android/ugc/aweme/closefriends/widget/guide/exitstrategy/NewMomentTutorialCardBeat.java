package com.ss.android.ugc.aweme.closefriends.widget.guide.exitstrategy;

import X.C1D5L;
import X.C1D5O;
import X.C1D69;
import com.bytedance.ies.beat.api.BeatId;
import com.bytedance.ies.beat.core.AbsBeat;
import kotlin.Lazy;

@BeatId("new_moment_tutorial_video_manager")
/* loaded from: classes44.dex */
public final class NewMomentTutorialCardBeat extends AbsBeat {
    public final String LJ;
    public final Lazy LJFF;
    public final Lazy LJI;

    @Override // com.bytedance.ies.beat.core.AbsBeat, X.InterfaceC2254491D5w
    public final String getId() {
        return this.LJ;
    }

    @Override // com.bytedance.ies.beat.core.AbsBeat
    public final C1D69 LIZ() {
        return C1D5O.LIZ((C1D69) this.LJFF.getValue(), (C1D5L) this.LJI.getValue());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0072  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public NewMomentTutorialCardBeat(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "ruleId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            r1 = 1
            X.1D6S r0 = X.C1D6T.LIZ(r1)
            r5.<init>(r0)
            r5.LJ = r6
            X.1D5N r2 = new X.1D5N
            r2.<init>(r1)
            kotlin.jvm.internal.ALambdaS932S0100000_48 r1 = new kotlin.jvm.internal.ALambdaS932S0100000_48
            r0 = 76
            r1.<init>(r5, r0)
            java.lang.String r0 = "frequency_rule_id"
            kotlin.Lazy r0 = com.bytedance.ies.beat.core.RuleFactoryKt.LIZ(r5, r0, r2, r1)
            r5.LJFF = r0
            X.1D5N r4 = new X.1D5N
            java.util.List r0 = X.C1401140mSL.LIZIZ()
            if (r0 == 0) goto L72
            java.util.Iterator r3 = r0.iterator()
        L2f:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto L70
            java.lang.Object r2 = r3.next()
            r0 = r2
            X.0mRg r0 = (X.C1400730mRg) r0
            java.lang.String r1 = r0.LJI()
            java.lang.String r0 = r5.LJ
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L2f
        L48:
            X.0mRg r2 = (X.C1400730mRg) r2
            if (r2 == 0) goto L72
            X.0aya r0 = r2.LIZJ()
            if (r0 == 0) goto L72
            java.lang.Integer r0 = r0.LIZ()
            if (r0 == 0) goto L72
            int r0 = r0.intValue()
        L5c:
            r4.<init>(r0)
            r0 = 11
            kotlin.jvm.internal.AFLambdaS407S0000000_48 r1 = kotlin.jvm.internal.AFLambdaS407S0000000_48.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS407S0000000_48 r1 = (kotlin.jvm.internal.AFLambdaS407S0000000_48) r1
            java.lang.String r0 = "forever_exit_rule_id"
            kotlin.Lazy r0 = com.bytedance.ies.beat.core.RuleFactoryKt.LIZ(r5, r0, r4, r1)
            r5.LJI = r0
            return
        L70:
            r2 = 0
            goto L48
        L72:
            r0 = -1
            goto L5c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.widget.guide.exitstrategy.NewMomentTutorialCardBeat.<init>(java.lang.String):void");
    }
}
