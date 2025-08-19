package kotlin.jvm.internal;

import X.C1428350nAE;
import X.C1464410o6O;
import X.C1465630o8M;
import X.C1468430oCs;
import com.bytedance.android.live.broadcast.preview.viewmodel.StartLiveVisibilityContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ALambdaS2S2301000_30 extends Lambda implements Function1 {
    public final int $t;
    public int i5;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;
    public String s1;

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

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS2S2301000_30 aLambdaS2S2301000_30, Object obj) {
        C1468430oCs params = (C1468430oCs) obj;
        Intrinsics.checkNotNullParameter(params, "$this$params");
        params.LIZ(new ALambdaS503S0200000_30((C1464410o6O) aLambdaS2S2301000_30.l2, (C1465630o8M) aLambdaS2S2301000_30.l4, 57));
        final int i = aLambdaS2S2301000_30.i5;
        final Integer num = (Integer) aLambdaS2S2301000_30.l3;
        final String str = aLambdaS2S2301000_30.s0;
        final String str2 = aLambdaS2S2301000_30.s1;
        new Function1<JSONObject, Unit>() { // from class: com.bytedance.android.live.broadcastgame.api.openplatform.OpenPlatformMonitorUtils$audienceEvent$1$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
                JSONObject extra = jSONObject;
                Intrinsics.checkNotNullParameter(extra, "$this$extra");
                int i2 = i;
                Integer num2 = num;
                String str3 = str;
                String str4 = str2;
                if (i2 == 1) {
                    try {
                        extra.put("error_code", num2);
                        extra.put("error_msg", str3);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.l.bro2.api.o.OpenPlatformMonitorUtils$audienceEvent$1$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
                Result.m1866constructorimpl(extra.put("log_id", str4));
                return Unit.INSTANCE;
            }
        }.invoke(params.LJFF);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS2S2301000_30 aLambdaS2S2301000_30, Object obj) {
        Throwable th = (Throwable) obj;
        int i = aLambdaS2S2301000_30.i5;
        if (i != 77) {
            if (i != 79) {
                if (i == 127) {
                    ((StartLiveVisibilityContext) aLambdaS2S2301000_30.l4).El1();
                }
            } else {
                ((StartLiveVisibilityContext) aLambdaS2S2301000_30.l4).Dl1();
            }
        } else {
            ((StartLiveVisibilityContext) aLambdaS2S2301000_30.l4).Cl1();
        }
        ((Function1) aLambdaS2S2301000_30.l2).invoke(null);
        StartLiveVisibilityContext startLiveVisibilityContext = (StartLiveVisibilityContext) aLambdaS2S2301000_30.l4;
        Intrinsics.checkNotNull(th);
        int iLIZ = C1428350nAE.LIZ(th);
        String str = aLambdaS2S2301000_30.s0;
        String str2 = (String) ((Ref.ObjectRef) aLambdaS2S2301000_30.l3).element;
        String str3 = aLambdaS2S2301000_30.s1;
        if (str3 == null) {
            str3 = "";
        }
        startLiveVisibilityContext.getClass();
        StartLiveVisibilityContext.Il1(iLIZ, str, str2, str3, "", "", -1);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS2S2301000_30(C1464410o6O c1464410o6O, C1465630o8M c1465630o8M, int i, Integer num, String str, String str2, int i2) {
        super(1);
        this.$t = i2;
        this.l2 = c1464410o6O;
        this.l4 = c1465630o8M;
        this.i5 = i;
        this.l3 = num;
        this.s0 = str;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS2S2301000_30(int i, int i2, StartLiveVisibilityContext startLiveVisibilityContext, Function1<? super String, Unit> function1, String str, Ref.ObjectRef<String> objectRef, String str2) {
        super(1);
        this.$t = str2;
        this.i5 = i;
        this.l4 = i2;
        this.l2 = startLiveVisibilityContext;
        this.s0 = function1;
        this.l3 = str;
        this.s1 = objectRef;
    }
}
