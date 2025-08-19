package kotlin.jvm.internal;

import X.C122J;
import X.C124W;
import X.C19619511ig;
import X.C197349123c;
import X.C1F0T;
import android.content.Context;
import android.os.Bundle;
import com.bytedance.android.btm.impl.page.model.ActivityResumeOrigin;
import com.bytedance.android.gamecp.business.comment.edit.help.CommentRouterHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.activity.CGAheadInitActivity;
import com.bytedance.gamecp.cloudgame_impl.dialog.CloudGameSimpleDialog;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS47S2200000_39 extends Lambda implements Function0 {
    public final int $t;
    public Object l2;
    public Object l3;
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
            case 3:
                return invoke$3(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS47S2200000_39 aLambdaS47S2200000_39) {
        CommentRouterHelper.LIZJ((Context) aLambdaS47S2200000_39.l2, aLambdaS47S2200000_39.s1, aLambdaS47S2200000_39.s0, new ALambdaS870S0100000_39((Function0) aLambdaS47S2200000_39.l3, (Function0<Unit>) 46));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS47S2200000_39 aLambdaS47S2200000_39) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("activity", aLambdaS47S2200000_39.s0);
            jSONObject.put("activityResumeOrigin", (ActivityResumeOrigin) aLambdaS47S2200000_39.l2);
            jSONObject.put("activityResumeOriginV2", aLambdaS47S2200000_39.s1);
            jSONObject.put("pageTree", String.valueOf((C1F0T) aLambdaS47S2200000_39.l3));
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.bt.im.pag.lif.layer1_outer.BtmActivityLifecycleCallbackV2$onPostResumed$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            return jSONObject;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS47S2200000_39 aLambdaS47S2200000_39) {
        C124W c124wLIZ = C197349123c.LIZ(aLambdaS47S2200000_39.s0);
        if (c124wLIZ != null) {
            c124wLIZ.LJLJJL("restart");
        }
        C122J.LIZIZ((CloudGameSimpleDialog) aLambdaS47S2200000_39.l2);
        CGAheadInitActivity cGAheadInitActivity = (CGAheadInitActivity) aLambdaS47S2200000_39.l3;
        String str = aLambdaS47S2200000_39.s1;
        if (str == null) {
            str = "";
        }
        cGAheadInitActivity.LLLLLLLLLL(str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x0183  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS47S2200000_39 r21) {
        /*
            Method dump skipped, instructions count: 418
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS47S2200000_39.invoke$2(kotlin.jvm.internal.ALambdaS47S2200000_39):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS47S2200000_39(String str, String str2, Bundle bundle, Function1<? super C19619511ig, Unit> function1, String str3) {
        super(0);
        this.$t = str3;
        this.s1 = str;
        this.l2 = str2;
        this.l3 = bundle;
        this.s0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS47S2200000_39(Context context, Context context2, String str, String str2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l2 = context;
        this.s1 = context2;
        this.s0 = str;
        this.l3 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS47S2200000_39(String str, CloudGameSimpleDialog cloudGameSimpleDialog, CGAheadInitActivity cGAheadInitActivity, String str2, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = cloudGameSimpleDialog;
        this.l3 = cGAheadInitActivity;
        this.s1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS47S2200000_39(String str, ActivityResumeOrigin activityResumeOrigin, String str2, C1F0T c1f0t, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l2 = activityResumeOrigin;
        this.s1 = str2;
        this.l3 = c1f0t;
    }
}
