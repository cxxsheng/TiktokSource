package kotlin.jvm.internal;

import X.C1B6H;
import X.InterfaceC2199161AvP;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.player.player.MusicPlayerService;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes42.dex */
public class ALambdaS72S0200100_46 extends Lambda implements Function0 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS72S0200100_46 aLambdaS72S0200100_46) {
        ((MusicPlayerService) aLambdaS72S0200100_46.l1).a.LIZIZ(aLambdaS72S0200100_46.j2, (InterfaceC2199161AvP) aLambdaS72S0200100_46.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS72S0200100_46 r6) {
        /*
            kotlin.Lazy r0 = com.ss.android.ugc.aweme.ml.video.channel.mob.business.FirstScreenCoverDisplayManager.LIZ
            java.lang.Object r1 = r6.l0
            com.ss.android.ugc.aweme.feed.model.Aweme r1 = (com.ss.android.ugc.aweme.feed.model.Aweme) r1
            boolean r0 = X.C1688430tvi.LJ(r1)
            if (r0 != 0) goto L21
            boolean r0 = X.C1688430tvi.LIZIZ(r1)
            if (r0 != 0) goto L21
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            boolean r0 = X.C1688430tvi.LIZJ(r1)
            if (r0 == 0) goto L82
            com.ss.ugc.aweme.LVideoBriefStruct r0 = r1.lvideoBrief
            if (r0 == 0) goto L82
        L21:
            X.1B6I r5 = new X.1B6I
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            r5.<init>(r0)
            long r1 = r5.LJII
            r3 = 0
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 >= 0) goto L36
            long r0 = r6.j2
            r5.LJII = r0
        L36:
            java.lang.Object r0 = r6.l1
            X.1B6H r0 = (X.C1B6H) r0
            java.util.Map<com.ss.android.ugc.aweme.feed.model.Aweme, X.1B6I> r1 = r0.LJ
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            r1.put(r0, r5)
            java.lang.Object r0 = r6.l1
            X.1B6H r0 = (X.C1B6H) r0
            java.util.Set<com.ss.android.ugc.aweme.feed.model.Aweme> r1 = r0.LIZLLL
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            r1.add(r0)
            java.lang.Object r5 = r6.l1
            X.1B6H r5 = (X.C1B6H) r5
            long r1 = r5.LJIIIZ
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 >= 0) goto L5e
            long r0 = r6.j2
            r5.LJIIIZ = r0
        L5e:
            long r3 = r6.j2
            long r1 = r5.LJIIJ
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L68
            r5.LJIIJ = r3
        L68:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "notifyBindViewHolder aweme desc: "
            r1.append(r0)
            java.lang.Object r0 = r6.l0
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r0 = r0.getDesc()
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
        L7f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L82:
            boolean r0 = X.C1688430tvi.LIZ(r1)
            if (r0 != 0) goto L21
            boolean r0 = X.C1688430tvi.LIZLLL(r1)
            if (r0 == 0) goto L7f
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS72S0200100_46.invoke$0(kotlin.jvm.internal.ALambdaS72S0200100_46):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS72S0200100_46(MusicPlayerService musicPlayerService, long j, InterfaceC2199161AvP interfaceC2199161AvP, int i) {
        super(0);
        this.$t = i;
        this.l1 = musicPlayerService;
        this.j2 = j;
        this.l0 = interfaceC2199161AvP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS72S0200100_46(Aweme aweme, long j, C1B6H c1b6h, int i) {
        super(0);
        this.$t = i;
        this.l0 = aweme;
        this.j2 = j;
        this.l1 = c1b6h;
    }
}
