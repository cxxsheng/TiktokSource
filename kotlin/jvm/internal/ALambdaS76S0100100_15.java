package kotlin.jvm.internal;

import X.C0P1M;
import X.InterfaceC642480P1v;
import com.bytedance.android.live.soloktv.record.SoloKtvRecordManager;
import com.bytedance.live.livelink.kmp.impl.base.statistic.InteractLogStatics;
import com.google.gson.JsonObject;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* loaded from: classes8.dex */
public class ALambdaS76S0100100_15 extends Lambda implements Function0 {
    public final int $t;
    public long j1;
    public Object l0;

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

    /* JADX WARN: Removed duplicated region for block: B:15:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS76S0100100_15 r8) {
        /*
            java.lang.Object r6 = r8.l0
            com.bytedance.android.live.soloktv.record.SoloKtvRecordManager r6 = (com.bytedance.android.live.soloktv.record.SoloKtvRecordManager) r6
            long r4 = r8.j1
            java.lang.Long r1 = r6.LJIILIIL
            java.lang.Long r0 = r6.LJIIL
            if (r1 == 0) goto L28
            if (r0 == 0) goto L28
            long r7 = r0.longValue()
            long r1 = r1.longValue()
            int r0 = (r1 > r7 ? 1 : (r1 == r7 ? 0 : -1))
            if (r0 <= 0) goto L21
            int r0 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r0 >= 0) goto L28
        L1e:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L21:
            if (r0 >= 0) goto L28
            int r0 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r0 <= 0) goto L28
            goto L1e
        L28:
            boolean r0 = r6.LJJIJ
            if (r0 != 0) goto L1e
            r0 = 0
            r6.LJIILIIL = r0
            r6.LJIIL = r0
            long r7 = r6.LJJIJIIJI
            r1 = -1
            int r0 = (r7 > r1 ? 1 : (r7 == r1 ? 0 : -1))
            r2 = 0
            if (r0 != 0) goto L43
            long r7 = r6.LJIILL
            int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r0 != 0) goto L43
            r6.LJJIJIIJI = r4
        L43:
            long r0 = r6.LJJIJIIJI
            long r7 = r4 - r0
            int r0 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r0 < 0) goto L4f
            long r0 = r6.LJJIJIIJI
            long r2 = r4 - r0
        L4f:
            boolean r0 = r6.LJJIJ
            if (r0 != 0) goto L55
            r6.LJIL = r4
        L55:
            java.lang.Long r0 = r6.LJIIIIZZ
            if (r0 == 0) goto L68
            long r4 = r0.longValue()
            int r0 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r0 < 0) goto L68
            com.ss.bytedance.ies.audiorecord.api.IAudioRecorder r0 = r6.LJJIII
            if (r0 == 0) goto L68
            r0.startWriteFile()
        L68:
            java.util.List<com.ss.bytedance.ies.audiorecord.api.BGMProgressListener> r0 = r6.LJJIIJZLJL
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.util.Iterator r1 = r0.iterator()
        L70:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L1e
            java.lang.Object r0 = r1.next()
            com.ss.bytedance.ies.audiorecord.api.BGMProgressListener r0 = (com.ss.bytedance.ies.audiorecord.api.BGMProgressListener) r0
            r0.onProgress(r2)
            goto L70
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS76S0100100_15.invoke$0(kotlin.jvm.internal.ALambdaS76S0100100_15):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS76S0100100_15 aLambdaS76S0100100_15) {
        String strLIZ;
        JsonObject jsonObjectLJIIIZ = ((InteractLogStatics) aLambdaS76S0100100_15.l0).LJIIIZ(Long.valueOf(aLambdaS76S0100100_15.j1), "rtc_push_stream");
        if (jsonObjectLJIIIZ != null) {
            InterfaceC642480P1v interfaceC642480P1vLJIIJ = ((InteractLogStatics) aLambdaS76S0100100_15.l0).LIZ.LJIIJ();
            if (interfaceC642480P1vLJIIJ != null) {
                strLIZ = interfaceC642480P1vLJIIJ.LIZ();
            } else {
                strLIZ = null;
            }
            jsonObjectLJIIIZ.addProperty("audio_metrics_info", strLIZ);
            C0P1M c0p1mLIZ = ((InteractLogStatics) aLambdaS76S0100100_15.l0).LIZ.LIZ();
            if (c0p1mLIZ != null) {
                jsonObjectLJIIIZ.addProperty("video_codec", c0p1mLIZ.LJJIJL.LJFF.name());
                jsonObjectLJIIIZ.addProperty("rtc_deliver_type", Integer.valueOf(c0p1mLIZ.LJIIIZ()));
            }
            ((InteractLogStatics) aLambdaS76S0100100_15.l0).LJIIJJI(jsonObjectLJIIIZ);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S0100100_15(InteractLogStatics interactLogStatics, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = interactLogStatics;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S0100100_15(SoloKtvRecordManager soloKtvRecordManager, long j, int i) {
        super(0);
        this.$t = i;
        this.l0 = soloKtvRecordManager;
        this.j1 = j;
    }
}
