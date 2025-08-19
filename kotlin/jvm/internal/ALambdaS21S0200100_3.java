package kotlin.jvm.internal;

import X.AbstractC212611182c;
import X.AnonymousClass0710;
import X.C18379071q;
import X.C18380071r;
import X.C913030Zl4;
import X.InterfaceC18381071s;
import android.os.Bundle;
import android.view.View;
import com.bytedance.android.livesdk.chatroom.replay.player.ReplayInnerPreloadService;
import com.bytedance.android.livesdk.floatview.VideoFloatWindowView;
import com.bytedance.android.livesdk.log.LiveTraceLogger;
import com.bytedance.android.livesdk.utils.ManyAnimator;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.SingleEmitter;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes34.dex */
public class ALambdaS21S0200100_3 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            case 3:
                return invoke$3(this, obj);
            case 4:
                return invoke$4(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS21S0200100_3 aLambdaS21S0200100_3, Object obj) {
        ManyAnimator sequence = (ManyAnimator) obj;
        Intrinsics.checkNotNullParameter(sequence, "$this$sequence");
        sequence.together(new ALambdaS476S0200000_3((View) aLambdaS21S0200100_3.l1, aLambdaS21S0200100_3.l0, (Object) 16));
        sequence.delay(aLambdaS21S0200100_3.j2);
        sequence.together(new ALambdaS476S0200000_3((View) aLambdaS21S0200100_3.l1, aLambdaS21S0200100_3.l0, (Object) 17));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS21S0200100_3 aLambdaS21S0200100_3, Object obj) {
        C18379071q doAsync = (C18379071q) obj;
        Intrinsics.checkNotNullParameter(doAsync, "$this$doAsync");
        AnonymousClass0710 anonymousClass0710 = (AnonymousClass0710) ((ReplayInnerPreloadService) aLambdaS21S0200100_3.l1).a.getValue();
        if (anonymousClass0710 != null) {
            long j = aLambdaS21S0200100_3.j2;
            Bundle bundle = (Bundle) aLambdaS21S0200100_3.l0;
            InterfaceC18381071s.LIZ.getClass();
            anonymousClass0710.LJIIIZ(j, bundle, new C18380071r());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS21S0200100_3 aLambdaS21S0200100_3, Object obj) {
        String str = (String) obj;
        LiveTraceLogger liveTraceLoggerInst = LiveTraceLogger.inst();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("assets downloaded, id=");
        sb.append(aLambdaS21S0200100_3.j2);
        sb.append(", path=");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        liveTraceLoggerInst.getClass();
        AbstractC212611182c.LJIIJ("ttlive_gift", strRelease);
        AtomicReference atomicReference = (AtomicReference) aLambdaS21S0200100_3.l1;
        while (!atomicReference.compareAndSet(null, str) && atomicReference.get() == null) {
        }
        ((SingleEmitter) aLambdaS21S0200100_3.l0).onSuccess(str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS21S0200100_3 r12, java.lang.Object r13) {
        /*
            X.0BVR r13 = (X.C0BVR) r13
            java.util.List r0 = r13.LIZ()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r6 = r0.iterator()
        Lf:
            boolean r0 = r6.hasNext()
            r5 = 1
            r4 = 0
            if (r0 == 0) goto L2e
            java.lang.Object r5 = r6.next()
            r0 = r5
            X.06N6 r0 = (X.C06N6) r0
            if (r0 == 0) goto Lf
            long r3 = r0.LIZ()
            r1 = 1
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto Lf
            r7.add(r5)
            goto Lf
        L2e:
            int r0 = r7.size()
            if (r0 <= 0) goto L68
            java.lang.Object r0 = r7.get(r4)
        L38:
            X.06N6 r0 = (X.C06N6) r0
            r10 = 0
            if (r0 == 0) goto Lb1
            java.util.List r0 = r0.LIZIZ()
            if (r0 == 0) goto Lb1
            long r6 = r12.j2
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.Iterator r8 = r0.iterator()
        L4f:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L6a
            java.lang.Object r3 = r8.next()
            r0 = r3
            X.0AlW r0 = (X.C276310AlW) r0
            long r1 = r0.LIZLLL()
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 != 0) goto L4f
            r9.add(r3)
            goto L4f
        L68:
            r0 = 0
            goto L38
        L6a:
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r9, r0)
            r3.<init>(r0)
            java.util.Iterator r2 = r9.iterator()
        L79:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L91
            java.lang.Object r0 = r2.next()
            X.0AlW r0 = (X.C276310AlW) r0
            long r0 = r0.LIZJ()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r3.add(r0)
            goto L79
        L91:
            int r0 = r3.size()
            if (r0 <= 0) goto Lc6
            java.lang.Object r0 = r3.get(r4)
        L9b:
            java.lang.Number r0 = (java.lang.Number) r0
            long r3 = r0.longValue()
            int r0 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r0 == 0) goto Lb1
            java.lang.Object r0 = r12.l0
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            long r1 = r0.getId()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto Lbd
        Lb1:
            r5 = 0
            java.lang.Object r1 = r12.l1
            com.bytedance.android.livesdk.floatview.VideoFloatWindowView r1 = (com.bytedance.android.livesdk.floatview.VideoFloatWindowView) r1
            boolean r0 = r1.r
            if (r0 == r5) goto Lbd
            r1.LJIIJ()
        Lbd:
            java.lang.Object r0 = r12.l1
            com.bytedance.android.livesdk.floatview.VideoFloatWindowView r0 = (com.bytedance.android.livesdk.floatview.VideoFloatWindowView) r0
            r0.r = r5
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lc6:
            java.lang.Long r0 = java.lang.Long.valueOf(r10)
            goto L9b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS21S0200100_3.invoke$2(kotlin.jvm.internal.ALambdaS21S0200100_3, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00b1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS21S0200100_3 r12, java.lang.Object r13) {
        /*
            X.0BVR r13 = (X.C0BVR) r13
            java.util.List r0 = r13.LIZ()
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r6 = r0.iterator()
        Lf:
            boolean r0 = r6.hasNext()
            r5 = 1
            r4 = 0
            if (r0 == 0) goto L2e
            java.lang.Object r5 = r6.next()
            r0 = r5
            X.06N6 r0 = (X.C06N6) r0
            if (r0 == 0) goto Lf
            long r3 = r0.LIZ()
            r1 = 1
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto Lf
            r7.add(r5)
            goto Lf
        L2e:
            int r0 = r7.size()
            if (r0 <= 0) goto L68
            java.lang.Object r0 = r7.get(r4)
        L38:
            X.06N6 r0 = (X.C06N6) r0
            r10 = 0
            if (r0 == 0) goto Lb1
            java.util.List r0 = r0.LIZIZ()
            if (r0 == 0) goto Lb1
            long r6 = r12.j2
            java.util.ArrayList r9 = new java.util.ArrayList
            r9.<init>()
            java.util.Iterator r8 = r0.iterator()
        L4f:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto L6a
            java.lang.Object r3 = r8.next()
            r0 = r3
            X.0AlW r0 = (X.C276310AlW) r0
            long r1 = r0.LIZLLL()
            int r0 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r0 != 0) goto L4f
            r9.add(r3)
            goto L4f
        L68:
            r0 = 0
            goto L38
        L6a:
            java.util.ArrayList r3 = new java.util.ArrayList
            r0 = 10
            int r0 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r9, r0)
            r3.<init>(r0)
            java.util.Iterator r2 = r9.iterator()
        L79:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto L91
            java.lang.Object r0 = r2.next()
            X.0AlW r0 = (X.C276310AlW) r0
            long r0 = r0.LIZJ()
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r3.add(r0)
            goto L79
        L91:
            int r0 = r3.size()
            if (r0 <= 0) goto Lc6
            java.lang.Object r0 = r3.get(r4)
        L9b:
            java.lang.Number r0 = (java.lang.Number) r0
            long r3 = r0.longValue()
            int r0 = (r3 > r10 ? 1 : (r3 == r10 ? 0 : -1))
            if (r0 == 0) goto Lb1
            java.lang.Object r0 = r12.l0
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = (com.bytedance.android.livesdkapi.depend.model.live.Room) r0
            long r1 = r0.getId()
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 == 0) goto Lbd
        Lb1:
            r5 = 0
            java.lang.Object r1 = r12.l1
            X.0Zl4 r1 = (X.C913030Zl4) r1
            boolean r0 = r1.j
            if (r0 == r5) goto Lbd
            r1.LJIIIIZZ()
        Lbd:
            java.lang.Object r0 = r12.l1
            X.0Zl4 r0 = (X.C913030Zl4) r0
            r0.j = r5
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lc6:
            java.lang.Long r0 = java.lang.Long.valueOf(r10)
            goto L9b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS21S0200100_3.invoke$3(kotlin.jvm.internal.ALambdaS21S0200100_3, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0200100_3(Room room, VideoFloatWindowView videoFloatWindowView, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = room;
        this.l1 = videoFloatWindowView;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0200100_3(ReplayInnerPreloadService replayInnerPreloadService, long j, Bundle bundle, int i) {
        super(1);
        this.$t = i;
        this.l1 = replayInnerPreloadService;
        this.j2 = j;
        this.l0 = bundle;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS21S0200100_3(Room room, C913030Zl4 c913030Zl4, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = room;
        this.l1 = c913030Zl4;
        this.j2 = j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS21S0200100_3) (LINE:67436547) kotlin.jvm.internal.ALambdaS21S0200100_3.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS21S0200100_3) (LINE:67436549) kotlin.jvm.internal.ALambdaS21S0200100_3.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS21S0200100_3, kotlin.jvm.internal.Lambda] */
    public ALambdaS21S0200100_3(long j, long j2, AtomicReference<String> atomicReference, SingleEmitter<String> singleEmitter) {
        long j3;
        Object obj;
        lambda.$t = singleEmitter;
        lambda.j2 = j3;
        lambda.l1 = obj;
        lambda.l0 = atomicReference;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS21S0200100_3) (LINE:67502083) kotlin.jvm.internal.ALambdaS21S0200100_3.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS21S0200100_3) (LINE:67502085) kotlin.jvm.internal.ALambdaS21S0200100_3.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS21S0200100_3, kotlin.jvm.internal.Lambda] */
    public ALambdaS21S0200100_3(long j, long j2, Object obj, Object obj2) {
        long j3;
        Object obj3;
        lambda.$t = obj2;
        lambda.j2 = j3;
        lambda.l1 = obj3;
        lambda.l0 = obj;
        ?? lambda = new Lambda(1);
    }
}
