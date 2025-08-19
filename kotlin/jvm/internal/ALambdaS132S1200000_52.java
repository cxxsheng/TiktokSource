package kotlin.jvm.internal;

import X.C0T5O;
import X.C1DSY;
import X.C2385751IKs;
import X.C2385801IKx;
import X.C705910Rfm;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.salamander.anniex.AccessLayerStringField;
import com.bytedance.salamander.anniex.SLAnnieXMonitor;
import com.bytedance.wave.core.WaveNode;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes49.dex */
public class ALambdaS132S1200000_52 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            case 2:
                return invoke$2(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS132S1200000_52 aLambdaS132S1200000_52, Object obj) {
        C0T5O it = (C0T5O) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        try {
            ((Function1) aLambdaS132S1200000_52.l1).invoke(it);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.wave.co.WaveNode$work$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            ((WaveNode) aLambdaS132S1200000_52.l2).LIZ.LIZ(new ALambdaS524S0200000_52(aLambdaS132S1200000_52, th, 14));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS132S1200000_52 aLambdaS132S1200000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        List<C705910Rfm> list = ((C2385751IKs) aLambdaS132S1200000_52.l2).LIZLLL;
        C2385801IKx c2385801IKx = (C2385801IKx) aLambdaS132S1200000_52.l1;
        for (C705910Rfm c705910Rfm : list) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(c2385801IKx.LIZ);
            sb.append(" errorInfo type:");
            sb.append(c705910Rfm.LIZ);
            sb.append(" msg:");
            sb.append(c705910Rfm.LIZIZ);
            C1DSY.LIZIZ(StringBuilderCache.release(sb));
            creativeMobEvent.appendParam(c705910Rfm.LIZ, c705910Rfm.LIZIZ);
        }
        List<C705910Rfm> list2 = ((C2385751IKs) aLambdaS132S1200000_52.l2).LIZIZ;
        C2385801IKx c2385801IKx2 = (C2385801IKx) aLambdaS132S1200000_52.l1;
        for (C705910Rfm c705910Rfm2 : list2) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(c2385801IKx2.LIZ);
            sb2.append(" params key:");
            sb2.append(c705910Rfm2.LIZ);
            sb2.append(" value:");
            sb2.append(c705910Rfm2.LIZIZ);
            C1DSY.LIZ(StringBuilderCache.release(sb2));
            creativeMobEvent.appendParam(c705910Rfm2.LIZ, c705910Rfm2.LIZIZ);
        }
        Map<String, Integer> map = ((C2385751IKs) aLambdaS132S1200000_52.l2).LIZJ;
        C2385801IKx c2385801IKx3 = (C2385801IKx) aLambdaS132S1200000_52.l1;
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(c2385801IKx3.LIZ);
            sb3.append(" counters key:");
            sb3.append(entry.getKey());
            sb3.append(" value:");
            sb3.append(entry.getValue().intValue());
            C1DSY.LIZ(StringBuilderCache.release(sb3));
            creativeMobEvent.appendParam(entry.getKey(), entry.getValue().intValue());
        }
        creativeMobEvent.appendParam("ipm_mob_type", "interaction");
        creativeMobEvent.appendParam("ipm_event_type", "start");
        creativeMobEvent.appendParam("ipm_start_point_name", aLambdaS132S1200000_52.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0122  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS132S1200000_52 r8, java.lang.Object r9) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 810
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS132S1200000_52.invoke$0(kotlin.jvm.internal.ALambdaS132S1200000_52, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S1200000_52(C2385751IKs c2385751IKs, String str, C2385801IKx c2385801IKx, int i) {
        super(1);
        this.$t = i;
        this.l2 = c2385751IKs;
        this.s0 = str;
        this.l1 = c2385801IKx;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S1200000_52(WaveNode waveNode, Function1 function1, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = waveNode;
        this.l1 = function1;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS132S1200000_52(SLAnnieXMonitor sLAnnieXMonitor, AccessLayerStringField accessLayerStringField, String str, int i) {
        super(1);
        this.$t = i;
        this.l2 = sLAnnieXMonitor;
        this.l1 = accessLayerStringField;
        this.s0 = str;
    }
}
