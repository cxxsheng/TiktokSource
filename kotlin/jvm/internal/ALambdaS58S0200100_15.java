package kotlin.jvm.internal;

import X.AbstractC653280Pd5;
import X.C0P1K;
import X.C0P1M;
import X.C0P2A;
import X.C0P31;
import X.C0P33;
import X.C642490P1w;
import X.C652600Pbz;
import X.C653220Pcz;
import X.C653240Pd1;
import X.C653310Pd8;
import X.C653500PdR;
import X.C668970Q5s;
import com.bytedance.android.live.soloktv.controller.PlayRecordHandler;
import com.bytedance.android.live.soloktv.controller.PlayRecordHandler$initFuntionView$2$1$1$1;
import com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController;
import com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController$bgmProgressListener$1;
import com.bytedance.live.livelink.kmp.impl.extend.chorus.ClientMixChorusManager;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.utils.TimeUtils;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public class ALambdaS58S0200100_15 extends Lambda implements Function0 {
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
            case 2:
                return invoke$2(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS58S0200100_15 aLambdaS58S0200100_15) {
        AbstractC653280Pd5 abstractC653280Pd5;
        C653240Pd1 value = ((PlayRecordHandler) aLambdaS58S0200100_15.l0).getPageUiState().getValue();
        AbstractC653280Pd5 abstractC653280Pd52 = null;
        if (value != null) {
            abstractC653280Pd5 = value.LIZ;
        } else {
            abstractC653280Pd5 = null;
        }
        if (abstractC653280Pd5 instanceof C653500PdR) {
            ((PlayRecordHandler) aLambdaS58S0200100_15.l0).sendAction(new C653310Pd8(false, true));
        }
        int iIntValue = ((Number) C668970Q5s.LLZILL.getValue(null, C668970Q5s.LIZ[222])).intValue();
        C653240Pd1 value2 = ((PlayRecordHandler) aLambdaS58S0200100_15.l0).getPageUiState().getValue();
        if (value2 != null) {
            abstractC653280Pd52 = value2.LIZ;
        }
        if (abstractC653280Pd52 instanceof C653220Pcz) {
            long j = ((PlayRecordHandler$initFuntionView$2$1$1$1) aLambdaS58S0200100_15.l1).LIZ;
            long j2 = aLambdaS58S0200100_15.j2;
            if (j > j2 || j2 - j <= iIntValue) {
                PlayRecordHandler playRecordHandler = (PlayRecordHandler) aLambdaS58S0200100_15.l0;
                playRecordHandler.isStoped = true;
                playRecordHandler.sendAction(new C652600Pbz(true));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS58S0200100_15 aLambdaS58S0200100_15) {
        int iLIZ;
        C0P1K c0p1k;
        C0P1K c0p1k2;
        ClientMixChorusManager clientMixChorusManager = (ClientMixChorusManager) aLambdaS58S0200100_15.l1;
        if (clientMixChorusManager.LIZJ) {
            long j = clientMixChorusManager.LJI;
            if (j == 0) {
                clientMixChorusManager.LJI = TimeUtils.nanoTime() / 1000000;
                ((ClientMixChorusManager) aLambdaS58S0200100_15.l1).LJII = aLambdaS58S0200100_15.j2;
            } else {
                clientMixChorusManager.LJI = j + 10;
            }
            C0P2A bufferProxy = C0P31.LIZ((byte[]) aLambdaS58S0200100_15.l0);
            C0P1M c0p1mLIZIZ = C642490P1w.LIZIZ((ClientMixChorusManager) aLambdaS58S0200100_15.l1);
            int i = 0;
            if (c0p1mLIZIZ != null && (c0p1k2 = c0p1mLIZIZ.LJJIJL) != null) {
                iLIZ = c0p1k2.LIZ();
            } else {
                iLIZ = 0;
            }
            C0P1M c0p1mLIZIZ2 = C642490P1w.LIZIZ((ClientMixChorusManager) aLambdaS58S0200100_15.l1);
            if (c0p1mLIZIZ2 != null && (c0p1k = c0p1mLIZIZ2.LJJIJL) != null) {
                i = c0p1k.LJIIJ;
            }
            C0P33 c0p33LIZJ = C642490P1w.LIZJ((ClientMixChorusManager) aLambdaS58S0200100_15.l1);
            int i2 = iLIZ / 100;
            long j2 = ((ClientMixChorusManager) aLambdaS58S0200100_15.l1).LJII;
            long j3 = (aLambdaS58S0200100_15.j2 + j2) - j2;
            c0p33LIZJ.getClass();
            Intrinsics.checkNotNullParameter(bufferProxy, "bufferProxy");
            AudioDeviceModule.AudioRenderSink audioRenderSink = c0p33LIZJ.LIZIZ;
            if (audioRenderSink != null) {
                audioRenderSink.onData(bufferProxy.LIZ, i2, iLIZ, i, j3);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS58S0200100_15 r11) {
        /*
            java.lang.Object r0 = r11.l0
            com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController r0 = (com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController) r0
            java.lang.Long r0 = r0.LJII()
            if (r0 == 0) goto L65
            long r2 = r11.j2
            java.lang.Object r8 = r11.l0
            com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController r8 = (com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController) r8
            java.lang.Object r7 = r11.l1
            com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController$bgmProgressListener$1 r7 = (com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController$bgmProgressListener$1) r7
            long r9 = r0.longValue()
            r5 = 0
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            java.lang.String r4 = "KtvCoreController"
            if (r0 != 0) goto L3e
            int r0 = (r9 > r5 ? 1 : (r9 == r5 ? 0 : -1))
            if (r0 <= 0) goto L3e
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onProgress: Progress == 0, startTimeMs: "
            r1.append(r0)
            java.lang.Long r0 = r8.LJII()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.i(r4, r0)
        L3b:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3e:
            int r0 = (r2 > r9 ? 1 : (r2 == r9 ? 0 : -1))
            if (r0 >= 0) goto L65
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "onProgress: "
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = ", startTimeMs: "
            r1.append(r0)
            java.lang.Long r0 = r8.LJII()
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.android.live.core.log.ALogger.i(r4, r0)
            r7.stop()
            goto L3b
        L65:
            java.lang.Object r0 = r11.l0
            com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController r0 = (com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController) r0
            r0.getClass()
            X.0PWu r1 = com.bytedance.android.livesdk.ktvimpl.base.tuningpanel.util.KSongTuningPanelHelperKt.LIZLLL()
            boolean r0 = r1 instanceof X.C0PQY
            if (r0 == 0) goto L7c
            X.0PQY r1 = (X.C0PQY) r1
            if (r1 == 0) goto L7c
            r0 = 1
            r1.LJJ(r0)
        L7c:
            java.lang.Object r2 = r11.l0
            com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController r2 = (com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController) r2
            long r0 = r11.j2
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            r2.LJIIJ = r0
            java.lang.Object r0 = r11.l0
            com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController r0 = (com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController) r0
            io.reactivex.subjects.PublishSubject<X.0PQ6> r3 = r0.LJIIIZ
            X.0PQ7 r2 = new X.0PQ7
            long r0 = r11.j2
            r2.<init>(r0)
            r3.onNext(r2)
            java.lang.Object r0 = r11.l0
            com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController r0 = (com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController) r0
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = r0.LJIILIIL
            boolean r0 = r0.isCleared()
            if (r0 != 0) goto Lc9
            java.lang.Object r0 = r11.l0
            com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController r0 = (com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController) r0
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = r0.LJIILIIL
            X.04Zt r0 = r0.gl1()
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto Lc9
            java.lang.Object r0 = r11.l0
            com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController r0 = (com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController) r0
            com.bytedance.android.livesdk.ktvimpl.base.KtvContext r0 = r0.LJIILIIL
            X.04Zt r1 = r0.gl1()
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r1.setValue(r0)
        Lc9:
            java.lang.Object r0 = r11.l0
            com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController r0 = (com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController) r0
            java.lang.Long r1 = r0.LJFF()
            if (r1 == 0) goto L3b
            java.lang.Object r0 = r11.l0
            com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController r0 = (com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController) r0
            java.lang.Object r5 = r11.l1
            com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController$bgmProgressListener$1 r5 = (com.bytedance.android.livesdk.ktvimpl.base.KtvCoreController$bgmProgressListener$1) r5
            long r2 = r1.longValue()
            long r0 = r0.LIZIZ()
            long r0 = r0 - r2
            long r3 = java.lang.Math.abs(r0)
            r1 = 1000(0x3e8, double:4.94E-321)
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 >= 0) goto L3b
            r5.stop()
            goto L3b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS58S0200100_15.invoke$1(kotlin.jvm.internal.ALambdaS58S0200100_15):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0200100_15(ClientMixChorusManager clientMixChorusManager, long j, byte[] bArr, int i) {
        super(0);
        this.$t = i;
        this.l1 = clientMixChorusManager;
        this.j2 = j;
        this.l0 = bArr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0200100_15(PlayRecordHandler playRecordHandler, PlayRecordHandler$initFuntionView$2$1$1$1 playRecordHandler$initFuntionView$2$1$1$1, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = playRecordHandler;
        this.l1 = playRecordHandler$initFuntionView$2$1$1$1;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS58S0200100_15(KtvCoreController ktvCoreController, long j, KtvCoreController$bgmProgressListener$1 ktvCoreController$bgmProgressListener$1, int i) {
        super(0);
        this.$t = i;
        this.l0 = ktvCoreController;
        this.j2 = j;
        this.l1 = ktvCoreController$bgmProgressListener$1;
    }
}
