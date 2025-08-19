package kotlin.jvm.internal;

import X.C746710TAs;
import X.C763840Tr1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS1S0020000_18 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;
    public boolean z1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS1S0020000_18 aLambdaS1S0020000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("status", C746710TAs.LIZ(aLambdaS1S0020000_18.z1, aLambdaS1S0020000_18.z0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS1S0020000_18 aLambdaS1S0020000_18, Object obj) {
        C763840Tr1 setState = (C763840Tr1) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C763840Tr1.LIZ(setState, aLambdaS1S0020000_18.z0, aLambdaS1S0020000_18.z1, null, 505);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS1S0020000_18 aLambdaS1S0020000_18, Object obj) {
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        if (aLambdaS1S0020000_18.z1) {
            str = "on";
        } else {
            str = "off";
        }
        creativeMobEvent.appendParam("beautyme_status", str);
        if (aLambdaS1S0020000_18.z0) {
            str2 = "2";
        } else {
            str2 = ProfileManager.VERSION;
        }
        creativeMobEvent.appendParam("synchro_mode_page_level", str2);
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS1S0020000_18(boolean r3, boolean r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 0: goto Lf;
                case 1: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.z0 = r3
            r1.z1 = r4
            r0 = 1
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.z1 = r3
            r1.z0 = r4
            r0 = 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS1S0020000_18.<init>(boolean, boolean, int):void");
    }
}
