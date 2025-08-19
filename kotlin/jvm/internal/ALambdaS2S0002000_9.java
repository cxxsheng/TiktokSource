package kotlin.jvm.internal;

import X.C1370950lfe;
import X.C693630R2o;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS2S0002000_9 extends Lambda implements Function1 {
    public final int $t;
    public int i0;
    public int i1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S0002000_9 aLambdaS2S0002000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("upload_cnt", aLambdaS2S0002000_9.i1);
        creativeMobEvent.appendParam("shoot_cnt", aLambdaS2S0002000_9.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS2S0002000_9 aLambdaS2S0002000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("step", aLambdaS2S0002000_9.i1);
        creativeMobEvent.appendParam("error_code", aLambdaS2S0002000_9.i0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S0002000_9 aLambdaS2S0002000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "draft_box");
        eventMapBuilderNewBuilder.appendParam("download_cnt", aLambdaS2S0002000_9.i0);
        eventMapBuilderNewBuilder.appendParam("success_cnt", aLambdaS2S0002000_9.i1);
        creativeMobEvent.appendParam(eventMapBuilderNewBuilder.builder());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS2S0002000_9 aLambdaS2S0002000_9, Object obj) {
        C1370950lfe setState = (C1370950lfe) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C1370950lfe.LIZ(setState, new C693630R2o(new Pair(Integer.valueOf(aLambdaS2S0002000_9.i1), Integer.valueOf(aLambdaS2S0002000_9.i0))), null, null, null, null, null, null, null, null, null, 4094);
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS2S0002000_9(int r3, int r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 0: goto Lf;
                case 1: goto L5;
                case 2: goto Lf;
                case 3: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.i0 = r3
            r1.i1 = r4
            r0 = 1
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.i1 = r3
            r1.i0 = r4
            r0 = 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS2S0002000_9.<init>(int, int, int):void");
    }
}
