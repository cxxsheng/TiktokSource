package com.bytedance.locallife.aweme.groupon.guesslike.contain.play;

import X.C991040bmt;
import X.C991070bmw;
import X.InterfaceC972570bJ6;
import X.InterfaceC979830bUo;
import X.InterfaceC991150bn4;
import android.util.Range;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.play.IGuessLikePlayStateListener;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import kotlin.jvm.internal.AFLambdaS381S0000000_23;
import kotlin.jvm.internal.ALambdaS93S0110000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes17.dex */
public final class GuessLikeFeedPlayStrategy implements InterfaceC979830bUo {
    public CoroutineScope LIZLLL;
    public InterfaceC991150bn4 LJ;
    public int LJFF;
    public final Queue<C991040bmt> LIZ = new PriorityQueue();
    public final Set<C991040bmt> LIZIZ = new HashSet();
    public final List<InterfaceC972570bJ6> LIZJ = new ArrayList();
    public CardPlayStrategy LJI = CardPlayStrategy.ALL;

    @Override // X.InterfaceC979830bUo
    public final void stopPlay() {
        this.LJ = null;
        LJIIIIZZ(AFLambdaS381S0000000_23.get$arr$(92));
    }

    public final void LJII() {
        CoroutineScope coroutineScopeMainScope = CoroutineScopeKt.MainScope();
        BuildersKt__Builders_commonKt.launch$default(coroutineScopeMainScope, null, null, new GuessLikeFeedPlayStrategy$onResume$1$1(this, null), 3, null);
        this.LIZLLL = coroutineScopeMainScope;
    }

    @Override // X.InterfaceC979830bUo
    public final void LIZIZ(CardPlayStrategy strategy) {
        Intrinsics.checkNotNullParameter(strategy, "strategy");
        this.LJI = strategy;
    }

    @Override // X.InterfaceC979830bUo
    public final void LIZ(InterfaceC972570bJ6 controller) {
        Intrinsics.checkNotNullParameter(controller, "controller");
        ((ArrayList) this.LIZJ).add(controller);
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.contain.play.IGuessLikePlayStateListener
    public final void LIZJ(InterfaceC991150bn4 player) {
        Intrinsics.checkNotNullParameter(player, "player");
        this.LJ = null;
        C991040bmt c991040bmt = new C991040bmt(player);
        ((PriorityQueue) this.LIZ).remove(c991040bmt);
        ((HashSet) this.LIZIZ).add(c991040bmt);
        LIZLLL(false);
        this.LJFF = 0;
    }

    @Override // X.InterfaceC979830bUo
    public final void LIZLLL(boolean z) {
        Iterator it = ((ArrayList) this.LIZJ).iterator();
        while (it.hasNext()) {
            if (!((InterfaceC972570bJ6) it.next()).LIZIZ()) {
                return;
            }
        }
        InterfaceC991150bn4 interfaceC991150bn4 = this.LJ;
        if (interfaceC991150bn4 != null) {
            if (((PriorityQueue) this.LIZ).contains(new C991040bmt(interfaceC991150bn4)) && interfaceC991150bn4.isPlaying()) {
                return;
            }
        }
        LJIIIIZZ(new ALambdaS93S0110000_23(this, z, 2));
    }

    public final void LJFF(InterfaceC991150bn4 player) {
        Intrinsics.checkNotNullParameter(player, "player");
        if (Intrinsics.areEqual(this.LJ, player)) {
            InterfaceC991150bn4 interfaceC991150bn4 = this.LJ;
            if (interfaceC991150bn4 != null) {
                interfaceC991150bn4.stop();
            }
            this.LJ = null;
        }
        LJIIIZ(player, new Range<>(Float.valueOf(0.0f), Float.valueOf(0.0f)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0062  */
    /* JADX WARN: Type inference failed for: r2v2 */
    /* JADX WARN: Type inference failed for: r2v3, types: [T, X.0bmt] */
    /* JADX WARN: Type inference failed for: r2v5 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ(kotlin.jvm.functions.Function1<? super X.InterfaceC991150bn4, kotlin.Unit> r7) {
        /*
            r6 = this;
            kotlin.jvm.internal.Ref$ObjectRef r4 = new kotlin.jvm.internal.Ref$ObjectRef
            r4.<init>()
        L5:
            java.util.Queue<X.0bmt> r0 = r6.LIZ
            java.util.PriorityQueue r0 = (java.util.PriorityQueue) r0
            java.lang.Object r2 = r0.peek()
            X.0bmt r2 = (X.C991040bmt) r2
            r5 = 0
            if (r2 == 0) goto L96
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "peek ; uniqueId : "
            r1.append(r0)
            java.lang.String r0 = r2.b
            r1.append(r0)
            java.lang.String r0 = " ; playUniqueId : "
            r1.append(r0)
            X.0bn4 r0 = r2.a
            java.lang.String r0 = r0.getUniqueId()
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "GUESS_LIKE_PLAY"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r1)
        L37:
            r4.element = r2
            if (r2 == 0) goto L93
            java.lang.String r1 = r2.b
            X.0bn4 r0 = r2.a
            if (r0 == 0) goto L94
            java.lang.String r0 = r0.getUniqueId()
        L45:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            r3 = r0 ^ 1
            java.util.Set<X.0bmt> r1 = r6.LIZIZ
            T r0 = r4.element
            boolean r2 = kotlin.collections.CollectionsKt.contains(r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "banPlay "
            r1.append(r0)
            T r0 = r4.element
            X.0bmt r0 = (X.C991040bmt) r0
            if (r0 == 0) goto L64
            java.lang.String r5 = r0.b
        L64:
            r1.append(r5)
            java.lang.String r0 = ": hasplay "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = " iserror "
            r1.append(r0)
            r1.append(r3)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            if (r3 != 0) goto L8c
            if (r2 != 0) goto L8c
            T r0 = r4.element
            X.0bmt r0 = (X.C991040bmt) r0
            if (r0 == 0) goto L8b
            X.0bn4 r0 = r0.a
            if (r0 == 0) goto L8b
            r7.invoke(r0)
        L8b:
            return
        L8c:
            java.util.Queue<X.0bmt> r0 = r6.LIZ
            r0.remove()
            goto L5
        L93:
            r1 = r5
        L94:
            r0 = r5
            goto L45
        L96:
            r2 = r5
            goto L37
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.aweme.groupon.guesslike.contain.play.GuessLikeFeedPlayStrategy.LJIIIIZZ(kotlin.jvm.functions.Function1):void");
    }

    public final void LJIIIZ(InterfaceC991150bn4 player, Range<Float> range) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(range, "range");
        C991040bmt c991040bmt = new C991040bmt(player);
        ((PriorityQueue) this.LIZ).remove(c991040bmt);
        float fFloatValue = ((Number) range.getUpper()).floatValue();
        Object lower = range.getLower();
        Intrinsics.checkNotNullExpressionValue(lower, "getLower(...)");
        if (fFloatValue - ((Number) lower).floatValue() <= 0.0f) {
            ((HashSet) this.LIZIZ).remove(c991040bmt);
        }
    }

    @Override // com.bytedance.locallife.aweme.groupon.guesslike.contain.play.IGuessLikePlayStateListener
    public final void LJ(InterfaceC991150bn4 player, IGuessLikePlayStateListener.FailedReason reason) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LJ = null;
        if (C991070bmw.LIZ[reason.ordinal()] == 1) {
            CoroutineScope coroutineScopeMainScope = CoroutineScopeKt.MainScope();
            BuildersKt__Builders_commonKt.launch$default(coroutineScopeMainScope, null, null, new GuessLikeFeedPlayStrategy$onFailed$1$1(this, player, null), 3, null);
            this.LIZLLL = coroutineScopeMainScope;
        } else {
            ((PriorityQueue) this.LIZ).remove(new C991040bmt(player));
            LIZLLL(false);
            LJIIIZ(player, new Range<>(Float.valueOf(0.0f), Float.valueOf(0.0f)));
        }
    }

    public final void LJI(InterfaceC991150bn4 player, Range<Float> range) {
        Intrinsics.checkNotNullParameter(player, "player");
        Intrinsics.checkNotNullParameter(range, "range");
        if (range.contains(player.LJIJJLI(range)) && player.LJ() != -1) {
            C991040bmt c991040bmt = new C991040bmt(player);
            if (!((PriorityQueue) this.LIZ).contains(c991040bmt) && player.LJIIL() && (((PriorityQueue) this.LIZ).peek() == null || ((C991040bmt) ((PriorityQueue) this.LIZ).peek()).a.priority() >= c991040bmt.a.priority() || ((C991040bmt) ((PriorityQueue) this.LIZ).peek()).c != c991040bmt.c + 1 || c991040bmt.a.priority() != 1000)) {
                if (((PriorityQueue) this.LIZ).peek() != null && ((C991040bmt) ((PriorityQueue) this.LIZ).peek()).a.priority() > c991040bmt.a.priority() && ((C991040bmt) ((PriorityQueue) this.LIZ).peek()).c + 1 == c991040bmt.c && !((C991040bmt) ((PriorityQueue) this.LIZ).peek()).d && ((C991040bmt) ((PriorityQueue) this.LIZ).peek()).a.priority() == 1000) {
                    this.LIZ.remove();
                }
                ((PriorityQueue) this.LIZ).offer(c991040bmt);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDisplayRange addPlayer: ");
            sb.append(player.getUniqueId());
            StringBuilderCache.release(sb);
            return;
        }
        LJIIIZ(player, range);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onDisplayRange removePlayer: ");
        sb2.append(player.getUniqueId());
        StringBuilderCache.release(sb2);
    }
}
