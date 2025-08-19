package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes2.dex */
public class ALambdaS0S4010000_9 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public String s1;
    public String s2;
    public String s3;
    public boolean z4;

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S4010000_9 aLambdaS0S4010000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = aLambdaS0S4010000_9.s1;
        if (str == null) {
            str = "video_edit_page";
        }
        creativeMobEvent.appendParam("enter_from", str);
        creativeMobEvent.appendParam("is_note", aLambdaS0S4010000_9.z4 ? 1 : 0);
        creativeMobEvent.appendParam("shoot_way", aLambdaS0S4010000_9.s3);
        creativeMobEvent.appendParam("content_type", aLambdaS0S4010000_9.s0);
        creativeMobEvent.appendParam("font", aLambdaS0S4010000_9.s2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S4010000_9 aLambdaS0S4010000_9, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str = aLambdaS0S4010000_9.s1;
        if (str == null) {
            str = "video_edit_page";
        }
        creativeMobEvent.appendParam("enter_from", str);
        creativeMobEvent.appendParam("is_note", aLambdaS0S4010000_9.z4 ? 1 : 0);
        String str2 = aLambdaS0S4010000_9.s3;
        if (str2 == null) {
            str2 = "";
        }
        creativeMobEvent.appendParam("text_style", str2);
        creativeMobEvent.appendParam("shoot_way", aLambdaS0S4010000_9.s2);
        creativeMobEvent.appendParam("content_type", aLambdaS0S4010000_9.s0);
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS0S4010000_9(java.lang.String r3, boolean r4, java.lang.String r5, java.lang.String r6, java.lang.String r7, int r8) {
        /*
            r2 = this;
            r2.$t = r8
            if (r8 == 0) goto L14
            r1 = r2
            r1.s1 = r3
            r1.z4 = r4
            r1.s3 = r5
            r1.s2 = r6
            r1.s0 = r7
            r0 = 1
        L10:
            r1.<init>(r0)
            return
        L14:
            r1 = r2
            r1.s1 = r3
            r1.z4 = r4
            r1.s3 = r5
            r1.s0 = r6
            r1.s2 = r7
            r0 = 1
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS0S4010000_9.<init>(java.lang.String, boolean, java.lang.String, java.lang.String, java.lang.String, int):void");
    }
}
