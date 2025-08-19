package kotlin.jvm.internal;

import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.services.composer.publish.PublishComposerDsl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes5.dex */
public class ALambdaS2S2010000_12 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public String s1;
    public boolean z2;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S2010000_12 aLambdaS2S2010000_12, Object obj) {
        String str;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (aLambdaS2S2010000_12.z2) {
            str = "agree";
        } else {
            str = "notnow";
        }
        creativeMobEvent.appendParam("choose_agreement", str);
        creativeMobEvent.appendParam("enter_from", aLambdaS2S2010000_12.s1);
        creativeMobEvent.appendParam("agree_status", aLambdaS2S2010000_12.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S2010000_12 aLambdaS2S2010000_12, Object obj) {
        PublishComposerDsl publish = (PublishComposerDsl) obj;
        Intrinsics.checkNotNullParameter(publish, "$this$publish");
        if (aLambdaS2S2010000_12.z2) {
            publish.anchor(new ALambdaS22S2000000_12(aLambdaS2S2010000_12.s0, aLambdaS2S2010000_12.s1, 16));
        }
        publish.landingStrategy(AFLambdaS365S0000000_12.get$arr$(520));
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS2S2010000_12(boolean r3, java.lang.String r4, java.lang.String r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            if (r6 == 0) goto L10
            r1 = r2
            r1.z2 = r3
            r1.s0 = r4
            r1.s1 = r5
            r0 = 1
        Lc:
            r1.<init>(r0)
            return
        L10:
            r1 = r2
            r1.z2 = r3
            r1.s1 = r4
            r1.s0 = r5
            r0 = 1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS2S2010000_12.<init>(boolean, java.lang.String, java.lang.String, int):void");
    }
}
