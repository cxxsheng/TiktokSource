package kotlin.jvm.internal;

import X.C746710TAs;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes11.dex */
public class ALambdaS0S0030000_18 extends Lambda implements Function1 {
    public final int $t;
    public boolean z0;
    public boolean z1;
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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0030000_18 aLambdaS0S0030000_18, Object obj) {
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        creativeMobEvent.appendParam("is_fold", aLambdaS0S0030000_18.z1 ? 1 : 0);
        creativeMobEvent.appendParam("status", C746710TAs.LIZ(aLambdaS0S0030000_18.z2, aLambdaS0S0030000_18.z0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0030000_18 aLambdaS0S0030000_18, Object obj) {
        String str;
        String str2;
        EventMapBuilder creativeMobEvent = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(creativeMobEvent, "$this$creativeMobEvent");
        String str3 = "on";
        if (aLambdaS0S0030000_18.z0) {
            str = "on";
        } else {
            str = "off";
        }
        creativeMobEvent.appendParam("beautyme_status", str);
        if (!aLambdaS0S0030000_18.z2) {
            str3 = "off";
        }
        creativeMobEvent.appendParam("change_status", str3);
        if (aLambdaS0S0030000_18.z1) {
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
    public ALambdaS0S0030000_18(boolean r3, boolean r4, boolean r5, int r6) {
        /*
            r2 = this;
            r2.$t = r6
            if (r6 == 0) goto L10
            r1 = r2
            r1.z0 = r3
            r1.z2 = r4
            r1.z1 = r5
            r0 = 1
        Lc:
            r1.<init>(r0)
            return
        L10:
            r1 = r2
            r1.z1 = r3
            r1.z2 = r4
            r1.z0 = r5
            r0 = 1
            goto Lc
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS0S0030000_18.<init>(boolean, boolean, boolean, int):void");
    }
}
