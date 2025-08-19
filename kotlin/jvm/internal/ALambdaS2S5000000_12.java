package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.composer.common.Creation;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS2S5000000_12 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public String s1;
    public String s2;
    public String s3;
    public String s4;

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

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS2S5000000_12 aLambdaS2S5000000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("activity_id", aLambdaS2S5000000_12.s0);
        creativeMobEvent.appendParam("shoot_way", aLambdaS2S5000000_12.s4);
        creativeMobEvent.appendParam("enter_from", aLambdaS2S5000000_12.s1);
        creativeMobEvent.appendParam("poi_id", aLambdaS2S5000000_12.s3);
        creativeMobEvent.appendParam("activity_anchor_itemid", aLambdaS2S5000000_12.s2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS2S5000000_12 aLambdaS2S5000000_12, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("activity_id", aLambdaS2S5000000_12.s0);
        creativeMobEvent.appendParam("shoot_way", aLambdaS2S5000000_12.s4);
        creativeMobEvent.appendParam("enter_from", aLambdaS2S5000000_12.s1);
        creativeMobEvent.appendParam("poi_id", aLambdaS2S5000000_12.s3);
        creativeMobEvent.appendParam("activity_anchor_itemid", aLambdaS2S5000000_12.s2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S5000000_12 aLambdaS2S5000000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS63S1000000_12(aLambdaS2S5000000_12.s2, 73)));
        creation.setPublish(CreationDslKt.publish(new ALambdaS22S2000000_12(aLambdaS2S5000000_12.s0, aLambdaS2S5000000_12.s4, 7)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS22S2000000_12(aLambdaS2S5000000_12.s3, aLambdaS2S5000000_12.s1, 8)));
        creation.setCallback(CreationDslKt.callback(AFLambdaS365S0000000_12.get$arr$(296)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S5000000_12 aLambdaS2S5000000_12, Object obj) {
        Creation creation = (Creation) obj;
        Intrinsics.checkNotNullParameter(creation, "$this$creation");
        creation.setInfiniEditor(CreationDslKt.infiniEditor(new ALambdaS63S1000000_12(aLambdaS2S5000000_12.s2, 76)));
        creation.setPublish(CreationDslKt.publish(new ALambdaS22S2000000_12(aLambdaS2S5000000_12.s0, aLambdaS2S5000000_12.s4, 10)));
        creation.setBizData(CreationDslKt.bizData(new ALambdaS22S2000000_12(aLambdaS2S5000000_12.s3, aLambdaS2S5000000_12.s1, 11)));
        creation.setCallback(CreationDslKt.callback(AFLambdaS365S0000000_12.get$arr$(300)));
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS2S5000000_12(java.lang.String r3, java.lang.String r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, int r8) {
        /*
            r2 = this;
            r2.$t = r8
            switch(r8) {
                case 0: goto L15;
                case 1: goto L15;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.s0 = r3
            r1.s4 = r4
            r1.s1 = r5
            r1.s3 = r6
            r1.s2 = r7
            r0 = 1
        L11:
            r1.<init>(r0)
            return
        L15:
            r1 = r2
            r1.s2 = r3
            r1.s0 = r4
            r1.s4 = r5
            r1.s3 = r6
            r1.s1 = r7
            r0 = 1
            goto L11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS2S5000000_12.<init>(java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, int):void");
    }
}
