package kotlin.jvm.internal;

import X.C1105500elV;
import X.C1105530elY;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.goldbooster.red_packet.RedPacketForLoginManager;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import org.json.JSONException;

/* loaded from: classes19.dex */
public class ALambdaS44S2000000_25 extends Lambda implements Function0 {
    public final int $t;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS44S2000000_25 aLambdaS44S2000000_25) {
        Keva keva = RedPacketForLoginManager.LIZ;
        RedPacketForLoginManager.LJII(aLambdaS44S2000000_25.s0, aLambdaS44S2000000_25.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS44S2000000_25 aLambdaS44S2000000_25) {
        ALog.i("CommonPushNotification", "show");
        C1105530elY.LIZIZ(0, 0, "snackbar", aLambdaS44S2000000_25.s1, aLambdaS44S2000000_25.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS44S2000000_25 aLambdaS44S2000000_25) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("schema is ");
        sb.append(aLambdaS44S2000000_25.s0);
        ALog.i("BasePushNotification", StringBuilderCache.release(sb));
        SmartRouter.buildRoute(UGFileUtilsKt.getContext(), aLambdaS44S2000000_25.s0).open();
        C1105500elV.LIZ(aLambdaS44S2000000_25.s1, "main_btn");
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS44S2000000_25(java.lang.String r3, java.lang.String r4, int r5) {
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
            r1.s1 = r3
            r1.s0 = r4
            r0 = 0
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.s0 = r3
            r1.s1 = r4
            r0 = 0
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS44S2000000_25.<init>(java.lang.String, java.lang.String, int):void");
    }
}
