package kotlin.jvm.internal;

import X.C21453918qs;
import X.C2351041Gtn;
import X.InterfaceC2351151Gty;
import com.ss.android.ugc.aweme.im.sdk.videofileplay.TTVideoPlayerManager;
import com.ss.android.ugc.aweme.live.goodsshelves.adapter.LiveLocalLifePagedGoodsAdapter;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes48.dex */
public class ALambdaS24S0102000_51 extends Lambda implements Function0 {
    public final int $t;
    public int i1;
    public int i2;
    public Object l0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            case 2:
                return invoke$2(this);
            case 3:
                return invoke$3(this);
            case 4:
                return invoke$4(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS24S0102000_51 aLambdaS24S0102000_51) {
        C2351041Gtn c2351041Gtn = ((C21453918qs) aLambdaS24S0102000_51.l0).LIZJ;
        if (c2351041Gtn != null) {
            c2351041Gtn.onABRPredictBitrate(aLambdaS24S0102000_51.i2, aLambdaS24S0102000_51.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS24S0102000_51 aLambdaS24S0102000_51) {
        C2351041Gtn c2351041Gtn = ((C21453918qs) aLambdaS24S0102000_51.l0).LIZJ;
        if (c2351041Gtn != null) {
            c2351041Gtn.onSARChanged(aLambdaS24S0102000_51.i2, aLambdaS24S0102000_51.i1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS24S0102000_51 aLambdaS24S0102000_51) {
        InterfaceC2351151Gty interfaceC2351151Gty = ((TTVideoPlayerManager) aLambdaS24S0102000_51.l0).d;
        if (interfaceC2351151Gty != null) {
            interfaceC2351151Gty.onVideoSizeChanged(aLambdaS24S0102000_51.i2, aLambdaS24S0102000_51.i1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0031, code lost:
    
        r0 = r5.LLLLIL();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0035, code lost:
    
        if (r0 == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0037, code lost:
    
        r0 = r0.size();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        r0 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        r1 = r0 - 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS24S0102000_51 r7) {
        /*
            int r6 = r7.i1
            java.lang.Object r5 = r7.l0
            com.bytedance.locallife.live.goodsshelves.adapter.LiveLocalLifePagedGoodsAdapter r5 = (com.bytedance.locallife.live.goodsshelves.adapter.LiveLocalLifePagedGoodsAdapter) r5
            int r4 = r7.i2
            if (r6 <= 0) goto L46
            androidx.paging.PagedList r0 = r5.LLLLIL()     // Catch: java.lang.Throwable -> L4c
            r3 = -1
            r1 = 0
            if (r0 == 0) goto L3f
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L4c
            r1 = 0
        L17:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L4c
            if (r0 == 0) goto L31
            java.lang.Object r0 = r2.next()     // Catch: java.lang.Throwable -> L4c
            X.1Gfy r0 = (X.C2342471Gfy) r0     // Catch: java.lang.Throwable -> L4c
            com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard r0 = r0.LIZ     // Catch: java.lang.Throwable -> L4c
            int r0 = r0.getLocalOrder()     // Catch: java.lang.Throwable -> L4c
            if (r0 != r6) goto L2c
            goto L2f
        L2c:
            int r1 = r1 + 1
            goto L17
        L2f:
            if (r1 != r3) goto L3f
        L31:
            androidx.paging.PagedList r0 = r5.LLLLIL()     // Catch: java.lang.Throwable -> L4c
            if (r0 == 0) goto L3c
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L4c
            goto L3d
        L3c:
            r0 = 1
        L3d:
            int r1 = r0 + (-1)
        L3f:
            androidx.recyclerview.widget.LinearLayoutManager r0 = r5.LLLLLL()     // Catch: java.lang.Throwable -> L4c
            r0.scrollToPositionWithOffset(r1, r4)     // Catch: java.lang.Throwable -> L4c
        L46:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L4c
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L4c
            goto L5f
        L4c:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.b.lo.l.goo1.ada.LiveLocalLifePagedGoodsAdapter$setListData$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L5f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS24S0102000_51.invoke$0(kotlin.jvm.internal.ALambdaS24S0102000_51):java.lang.Object");
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0031, code lost:
    
        r0 = r5.LLLLIL();
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0035, code lost:
    
        if (r0 == null) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0037, code lost:
    
        r0 = r0.size();
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x003c, code lost:
    
        r0 = 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:18:0x003d, code lost:
    
        r1 = r0 - 1;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$4(kotlin.jvm.internal.ALambdaS24S0102000_51 r7) {
        /*
            int r6 = r7.i1
            java.lang.Object r5 = r7.l0
            com.ss.android.ugc.aweme.live.goodsshelves.adapter.LiveLocalLifePagedGoodsAdapter r5 = (com.ss.android.ugc.aweme.live.goodsshelves.adapter.LiveLocalLifePagedGoodsAdapter) r5
            int r4 = r7.i2
            if (r6 <= 0) goto L46
            androidx.paging.PagedList r0 = r5.LLLLIL()     // Catch: java.lang.Throwable -> L4c
            r3 = -1
            r1 = 0
            if (r0 == 0) goto L3f
            java.util.Iterator r2 = r0.iterator()     // Catch: java.lang.Throwable -> L4c
            r1 = 0
        L17:
            boolean r0 = r2.hasNext()     // Catch: java.lang.Throwable -> L4c
            if (r0 == 0) goto L31
            java.lang.Object r0 = r2.next()     // Catch: java.lang.Throwable -> L4c
            X.1Gfz r0 = (X.C2342481Gfz) r0     // Catch: java.lang.Throwable -> L4c
            com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard r0 = r0.LIZ     // Catch: java.lang.Throwable -> L4c
            int r0 = r0.getLocalOrder()     // Catch: java.lang.Throwable -> L4c
            if (r0 != r6) goto L2c
            goto L2f
        L2c:
            int r1 = r1 + 1
            goto L17
        L2f:
            if (r1 != r3) goto L3f
        L31:
            androidx.paging.PagedList r0 = r5.LLLLIL()     // Catch: java.lang.Throwable -> L4c
            if (r0 == 0) goto L3c
            int r0 = r0.size()     // Catch: java.lang.Throwable -> L4c
            goto L3d
        L3c:
            r0 = 1
        L3d:
            int r1 = r0 + (-1)
        L3f:
            androidx.recyclerview.widget.LinearLayoutManager r0 = r5.LLLLLL()     // Catch: java.lang.Throwable -> L4c
            r0.scrollToPositionWithOffset(r1, r4)     // Catch: java.lang.Throwable -> L4c
        L46:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L4c
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L4c
            goto L5f
        L4c:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Throwable"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.l.goo1.ada.LiveLocalLifePagedGoodsAdapter$setListData$1"
            java.lang.String r0 = "inv1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L5f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS24S0102000_51.invoke$4(kotlin.jvm.internal.ALambdaS24S0102000_51):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0102000_51(C21453918qs c21453918qs, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = c21453918qs;
        this.i2 = i;
        this.i1 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0102000_51(TTVideoPlayerManager tTVideoPlayerManager, int i, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.l0 = tTVideoPlayerManager;
        this.i2 = i;
        this.i1 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0102000_51(int i, LiveLocalLifePagedGoodsAdapter liveLocalLifePagedGoodsAdapter, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.i1 = i;
        this.l0 = liveLocalLifePagedGoodsAdapter;
        this.i2 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS24S0102000_51(int i, com.bytedance.locallife.live.goodsshelves.adapter.LiveLocalLifePagedGoodsAdapter liveLocalLifePagedGoodsAdapter, int i2, int i3) {
        super(0);
        this.$t = i3;
        this.i1 = i;
        this.l0 = liveLocalLifePagedGoodsAdapter;
        this.i2 = i2;
    }
}
