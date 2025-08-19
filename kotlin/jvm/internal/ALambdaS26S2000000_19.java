package kotlin.jvm.internal;

import X.C784920Ujv;
import X.C786620Umf;
import X.C786640Umh;
import android.content.Context;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.follower.FollowerNoticeHelper;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class ALambdaS26S2000000_19 extends Lambda implements Function1 {
    public final int $t;
    public String s0;
    public String s1;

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
            case 4:
                return invoke$4(this, obj);
            case 5:
                return invoke$5(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS26S2000000_19 aLambdaS26S2000000_19, Object obj) throws JSONException {
        ((JSONObject) obj).put(aLambdaS26S2000000_19.s0, aLambdaS26S2000000_19.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS26S2000000_19 aLambdaS26S2000000_19, Object obj) {
        FollowerNoticeHelper.LIZ = true;
        FollowerNoticeHelper.LJ(aLambdaS26S2000000_19.s0, aLambdaS26S2000000_19.s1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS26S2000000_19 aLambdaS26S2000000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        log.LIZ = aLambdaS26S2000000_19.s1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load ");
        sb.append(aLambdaS26S2000000_19.s0);
        sb.append(" failed filepath is null");
        log.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS26S2000000_19 aLambdaS26S2000000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadFailed ");
        sb.append(aLambdaS26S2000000_19.s1);
        sb.append(" : ");
        sb.append(aLambdaS26S2000000_19.s0);
        log.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS26S2000000_19 aLambdaS26S2000000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadFailed ");
        sb.append(aLambdaS26S2000000_19.s1);
        sb.append(" : ");
        sb.append(aLambdaS26S2000000_19.s0);
        log.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS26S2000000_19 aLambdaS26S2000000_19, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS26S2000000_19.s0);
        sb.append(" setTipsBackground ");
        sb.append(aLambdaS26S2000000_19.s1);
        sb.append(" fail e:");
        sb.append((Throwable) obj);
        ALog.i("gold_entrance", StringBuilderCache.release(sb));
        if (Intrinsics.areEqual(aLambdaS26S2000000_19.s0, "cold_recover")) {
            BehaviorSubject<C786640Umh> behaviorSubject = C786620Umf.LJ;
            AppContextManager appContextManager = AppContextManager.INSTANCE;
            Context context = appContextManager.getApplicationContext();
            Intrinsics.checkNotNullParameter(context, "context");
            int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060d5f);
            Context context2 = appContextManager.getApplicationContext();
            Intrinsics.checkNotNullParameter(context2, "context");
            behaviorSubject.onNext(new C786640Umh(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, ContextCompat.getDrawable(context2, R.drawable.__res_0x7f08230e), -9));
        }
        return Unit.INSTANCE;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS26S2000000_19(java.lang.String r3, java.lang.String r4, int r5) {
        /*
            r2 = this;
            r2.$t = r5
            switch(r5) {
                case 0: goto Lf;
                case 1: goto Lf;
                case 2: goto Lf;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.s0 = r3
            r1.s1 = r4
            r0 = 1
        Lb:
            r1.<init>(r0)
            return
        Lf:
            r1 = r2
            r1.s1 = r3
            r1.s0 = r4
            r0 = 1
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS26S2000000_19.<init>(java.lang.String, java.lang.String, int):void");
    }
}
