package kotlin.jvm.internal;

import android.content.Context;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.tools.infini.memories.MemoriesEditMob;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes49.dex */
public class ALambdaS5S1220000_52 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;
    public boolean z3;
    public boolean z4;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS5S1220000_52 aLambdaS5S1220000_52, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MemoriesEditMob.LIZ(creativeMobEvent, (CreationData) aLambdaS5S1220000_52.l2, (Context) aLambdaS5S1220000_52.l1);
        creativeMobEvent.appendParam("is_edit", Boolean.valueOf(aLambdaS5S1220000_52.z3));
        if (aLambdaS5S1220000_52.z4) {
            creativeMobEvent.appendParam("sync_mode", "sync_on");
        } else {
            creativeMobEvent.appendParam("sync_mode", "sync_off");
        }
        String str = aLambdaS5S1220000_52.s0;
        if (str != null) {
            creativeMobEvent.appendParam("mv_id", str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS5S1220000_52 aLambdaS5S1220000_52, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MemoriesEditMob.LIZ(creativeMobEvent, (CreationData) aLambdaS5S1220000_52.l2, (Context) aLambdaS5S1220000_52.l1);
        if (aLambdaS5S1220000_52.z4) {
            str = "play";
        } else {
            str = "stop";
        }
        creativeMobEvent.appendParam("to_status", str);
        if (aLambdaS5S1220000_52.z3) {
            creativeMobEvent.appendParam("sync_mode", "sync_on");
        } else {
            creativeMobEvent.appendParam("sync_mode", "sync_off");
        }
        String str2 = aLambdaS5S1220000_52.s0;
        if (str2 != null) {
            creativeMobEvent.appendParam("mv_id", str2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS5S1220000_52 aLambdaS5S1220000_52, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        MemoriesEditMob.LIZ(creativeMobEvent, (CreationData) aLambdaS5S1220000_52.l2, (Context) aLambdaS5S1220000_52.l1);
        if (aLambdaS5S1220000_52.z3) {
            str = "confirm";
        } else {
            str = "cancel";
        }
        creativeMobEvent.appendParam("action_type", str);
        if (aLambdaS5S1220000_52.z4) {
            creativeMobEvent.appendParam("sync_mode", "sync_on");
        } else {
            creativeMobEvent.appendParam("sync_mode", "sync_off");
        }
        String str2 = aLambdaS5S1220000_52.s0;
        if (str2 != null) {
            creativeMobEvent.appendParam("mv_id", str2);
        }
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS5S1220000_52(com.ss.android.ugc.aweme.shortvideo.infini.CreationData r3, android.content.Context r4, boolean r5, boolean r6, java.lang.String r7, int r8) {
        /*
            r2 = this;
            r2.$t = r8
            switch(r8) {
                case 0: goto L15;
                case 1: goto L5;
                case 2: goto L15;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.l2 = r3
            r1.l1 = r4
            r1.z4 = r5
            r1.z3 = r6
            r1.s0 = r7
            r0 = 1
        L11:
            r1.<init>(r0)
            return
        L15:
            r1 = r2
            r1.l2 = r3
            r1.l1 = r4
            r1.z3 = r5
            r1.z4 = r6
            r1.s0 = r7
            r0 = 1
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS5S1220000_52.<init>(com.ss.android.ugc.aweme.shortvideo.infini.CreationData, android.content.Context, boolean, boolean, java.lang.String, int):void");
    }
}
