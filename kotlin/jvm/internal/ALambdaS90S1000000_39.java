package kotlin.jvm.internal;

import X.C11V9;
import X.C124M;
import X.C19713611xr;
import X.C197347123a;
import X.C197348123b;
import X.C19759412Cn;
import com.bytedance.android.gamecp.base.network.response.RequestError;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.utils.TrueViewPlayRecorder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS90S1000000_39 extends Lambda implements Function1 {
    public final int $t;
    public String s0;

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
            case 6:
                return invoke$6(this, obj);
            case 7:
                return invoke$7(this, obj);
            case 8:
                return invoke$8(this, obj);
            case 9:
                return invoke$9(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS90S1000000_39(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS90S1000000_39 aLambdaS90S1000000_39, Object obj) throws JSONException {
        ((JSONObject) obj).put("fe_jump_page_btm", aLambdaS90S1000000_39.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS90S1000000_39 aLambdaS90S1000000_39, Object obj) throws JSONException {
        ((JSONObject) obj).put("fe_jump_page_btm", aLambdaS90S1000000_39.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS90S1000000_39 aLambdaS90S1000000_39, Object obj) throws JSONException {
        ((JSONObject) obj).put("fe_jump_page_btm", aLambdaS90S1000000_39.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS90S1000000_39 aLambdaS90S1000000_39, Object obj) throws JSONException {
        ((JSONObject) obj).put("fe_jump_page_btm", aLambdaS90S1000000_39.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS90S1000000_39 aLambdaS90S1000000_39, Object obj) {
        Throwable th = (Throwable) obj;
        String str = aLambdaS90S1000000_39.s0;
        Intrinsics.checkNotNull(th);
        C11V9.LJII(str, th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS90S1000000_39 aLambdaS90S1000000_39, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.appendParam("button_location", aLambdaS90S1000000_39.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS90S1000000_39 aLambdaS90S1000000_39, Object obj) {
        EventMapBuilder it = (EventMapBuilder) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.appendParam("button_location", aLambdaS90S1000000_39.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS90S1000000_39 aLambdaS90S1000000_39, Object obj) {
        String creativeIdStr;
        Aweme aweme = (Aweme) obj;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
        if (awemeRawAdLIZIZ != null) {
            creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
        } else {
            creativeIdStr = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(creativeIdStr, aLambdaS90S1000000_39.s0);
        boolean z = false;
        if (zAreEqual) {
            TrueViewPlayRecorder trueViewPlayRecorder = TrueViewPlayRecorder.LIZ;
            Intrinsics.checkNotNull(aweme);
            if ((TrueViewPlayRecorder.LIZLLL(trueViewPlayRecorder, aweme) & 2) == 0) {
                z = true;
            }
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS90S1000000_39 aLambdaS90S1000000_39, Object obj) {
        String str;
        C19759412Cn c19759412Cn = (C19759412Cn) obj;
        C197347123a.LIZLLL("login_session_sp", "setIsAuthorized suc");
        C124M c124mLIZJ = C197348123b.LIZJ(aLambdaS90S1000000_39.s0);
        if (c124mLIZJ != null) {
            Integer numValueOf = Integer.valueOf(c19759412Cn.LIZ);
            RequestError requestError = c19759412Cn.LJ;
            if (requestError != null) {
                str = requestError.message;
            } else {
                str = null;
            }
            boolean z = true;
            Pair[] pairArr = new Pair[1];
            if (c19759412Cn.LIZ != 0) {
                z = false;
            }
            pairArr[0] = new Pair("success", String.valueOf(z));
            c124mLIZJ.LJJIII("report_auth", MapsKt__MapsKt.mutableMapOf(pairArr), str, numValueOf);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS90S1000000_39 aLambdaS90S1000000_39, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setIsAuthorized fail ");
        Intrinsics.checkNotNull(th);
        sb.append(C19713611xr.LIZJ(th));
        C197347123a.LIZLLL("login_session_sp", StringBuilderCache.release(sb));
        C124M c124mLIZJ = C197348123b.LIZJ(aLambdaS90S1000000_39.s0);
        if (c124mLIZJ != null) {
            c124mLIZJ.LJJIII("report_auth", MapsKt__MapsKt.mutableMapOf(new Pair("success", "false"), new Pair("log_id", C19713611xr.LIZJ(th))), C19713611xr.LIZIZ(th), Integer.valueOf(C19713611xr.LIZ(th)));
        }
        return Unit.INSTANCE;
    }
}
