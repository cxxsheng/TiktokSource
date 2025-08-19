package kotlin.jvm.internal;

import X.InterfaceC1345130l00;
import com.ss.android.ugc.aweme.experiment.FeedAnimDelayHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.metrics.ClickMoreButtonEvent;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes22.dex */
public class ALambdaS23S2300000_28 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS23S2300000_28 aLambdaS23S2300000_28) {
        ((InterfaceC1345130l00) aLambdaS23S2300000_28.l4).LIZIZ((Aweme) aLambdaS23S2300000_28.l2, (ClickMoreButtonEvent) aLambdaS23S2300000_28.l3, aLambdaS23S2300000_28.s0, aLambdaS23S2300000_28.s1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS23S2300000_28 r3) {
        /*
            boolean r0 = com.ss.android.ugc.aweme.experiment.FYPAnimationDelayExperiment.LIZIZ()
            if (r0 == 0) goto L18
            java.util.Map<java.lang.Object, java.lang.Runnable> r0 = com.ss.android.ugc.aweme.experiment.FYPAnimationDelayExperiment.LIZ
            boolean r0 = com.ss.android.ugc.aweme.experiment.FYPAnimationDelayExperiment.LIZJ
            if (r0 != 0) goto L18
            java.lang.String r1 = r3.s0
            java.lang.Object r0 = r3.l3
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            com.ss.android.ugc.aweme.experiment.FYPAnimationDelayExperiment.LIZ(r0, r1)
        L15:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L18:
            java.lang.Object r0 = r3.l2
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            if (r0 == 0) goto L7d
            java.lang.String r0 = r0.getAid()
            if (r0 == 0) goto L7d
            java.lang.String r2 = r3.s1
            if (r2 != 0) goto L2a
            java.lang.String r2 = r3.s0
        L2a:
            int r0 = com.ss.android.ugc.aweme.experiment.FirstFrameAnimationDelayTime.LIZ()
            if (r0 == 0) goto L4c
            java.lang.Object r0 = r3.l4
            com.ss.android.ugc.aweme.experiment.FeedAnimDelayHelper r0 = (com.ss.android.ugc.aweme.experiment.FeedAnimDelayHelper) r0
            boolean r0 = r0.LIZJ
            if (r0 == 0) goto L5d
            java.lang.Object r0 = r3.l2
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r1 = r0.getAid()
            java.lang.Object r0 = r3.l4
            com.ss.android.ugc.aweme.experiment.FeedAnimDelayHelper r0 = (com.ss.android.ugc.aweme.experiment.FeedAnimDelayHelper) r0
            java.lang.String r0 = r0.LIZLLL
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L5d
        L4c:
            java.lang.Object r0 = r3.l4
            com.ss.android.ugc.aweme.experiment.FeedAnimDelayHelper r0 = (com.ss.android.ugc.aweme.experiment.FeedAnimDelayHelper) r0
            java.util.Map<java.lang.Object, java.lang.Runnable> r0 = r0.LIZIZ
            r0.remove(r2)
            java.lang.Object r0 = r3.l3
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r0.run()
            goto L15
        L5d:
            int r0 = com.ss.android.ugc.aweme.experiment.FirstFrameAnimationDelayTime.LIZ()
            if (r0 <= 0) goto L15
            java.lang.Object r0 = r3.l4
            com.ss.android.ugc.aweme.experiment.FeedAnimDelayHelper r0 = (com.ss.android.ugc.aweme.experiment.FeedAnimDelayHelper) r0
            java.util.Map<java.lang.Object, java.lang.Runnable> r0 = r0.LIZIZ
            boolean r0 = r0.containsKey(r2)
            if (r0 != 0) goto L15
            java.lang.Object r0 = r3.l4
            com.ss.android.ugc.aweme.experiment.FeedAnimDelayHelper r0 = (com.ss.android.ugc.aweme.experiment.FeedAnimDelayHelper) r0
            java.util.Map<java.lang.Object, java.lang.Runnable> r1 = r0.LIZIZ
            java.lang.Object r0 = r3.l3
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r1.put(r2, r0)
            goto L15
        L7d:
            java.lang.Object r0 = r3.l3
            java.lang.Runnable r0 = (java.lang.Runnable) r0
            r0.run()
            goto L15
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS23S2300000_28.invoke$0(kotlin.jvm.internal.ALambdaS23S2300000_28):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S2300000_28(String str, Runnable runnable, Aweme aweme, String str2, FeedAnimDelayHelper feedAnimDelayHelper, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l3 = runnable;
        this.l2 = aweme;
        this.s1 = str2;
        this.l4 = feedAnimDelayHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS23S2300000_28(InterfaceC1345130l00 interfaceC1345130l00, Aweme aweme, ClickMoreButtonEvent clickMoreButtonEvent, String str, String str2, int i) {
        super(0);
        this.$t = i;
        this.l4 = interfaceC1345130l00;
        this.l2 = aweme;
        this.l3 = clickMoreButtonEvent;
        this.s0 = str;
        this.s1 = str2;
    }
}
