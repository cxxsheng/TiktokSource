package kotlin.jvm.internal;

import X.C0UYW;
import X.C0VUT;
import X.C197347123a;
import X.C784920Ujv;
import X.C797620VAn;
import X.C797630VAo;
import X.C812910Vny;
import android.database.SQLException;
import android.database.sqlite.SQLiteDatabase;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.sdk.bdticketguard.TicketGuardEventHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.account.business.common.BaseLoginMethod;
import com.ss.android.ugc.aweme.account.business.ui.PrivacyDialogShowScene;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feedback.FeedbackServiceProxy;
import com.ss.android.ugc.aweme.flux.component.FluxComponentWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.poi.widget.RatingBar;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes13.dex */
public class ALambdaS70S1000000_19 extends Lambda implements Function1 {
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
            case 10:
                return invoke$10(this, obj);
            case 11:
                return invoke$11(this, obj);
            case 12:
                return invoke$12(this, obj);
            case 13:
                return invoke$13(this, obj);
            case 14:
                return invoke$14(this, obj);
            case 15:
                return invoke$15(this, obj);
            case 16:
                return invoke$16(this, obj);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj);
            case 48:
                return invoke$48(this, obj);
            case 49:
                return invoke$49(this, obj);
            default:
                return null;
        }
    }

    public final void invoke$1(long j) throws JSONException {
        C812910Vny.LIZ("ReeKeyHelper", "ree 签名成功");
        TicketGuardEventHelper.LJIILLIIL(j, null, this.s0, true);
    }

    public final void invoke$2(String str) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ree 签名失败, ");
        sb.append(str);
        C812910Vny.LIZ("ReeKeyHelper", StringBuilderCache.release(sb));
        TicketGuardEventHelper.LJIILLIIL(0L, str, this.s0, false);
    }

    public final void invoke$0(String str) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ree 加载 Key pair 失败, ");
        sb.append(str);
        C812910Vny.LIZ("ReeKeyHelper", StringBuilderCache.release(sb));
        TicketGuardEventHelper.LJIIIIZZ(0L, 0L, 0L, str, this.s0, -1, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) throws JSONException {
        aLambdaS70S1000000_19.invoke$0((String) obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) throws JSONException {
        aLambdaS70S1000000_19.invoke$2((String) obj);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS70S1000000_19(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        return Boolean.valueOf(Intrinsics.areEqual(((FluxComponentWrapper) obj).LIZIZ, aLambdaS70S1000000_19.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        return Boolean.valueOf(Intrinsics.areEqual(((FluxComponentWrapper) obj).LIZIZ, aLambdaS70S1000000_19.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) throws JSONException {
        ((JSONObject) obj).put("resume_page_btm", aLambdaS70S1000000_19.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        log.LIZIZ = aLambdaS70S1000000_19.s0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) throws JSONException {
        aLambdaS70S1000000_19.invoke$1(((Number) obj).longValue());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) throws SQLException {
        SQLiteDatabase it = (SQLiteDatabase) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.execSQL(aLambdaS70S1000000_19.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) throws JSONException {
        ((JSONObject) obj).put(aLambdaS70S1000000_19.s0, (Object) null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) throws JSONException {
        ((JSONObject) obj).put("unknown_page", aLambdaS70S1000000_19.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        String title = (String) obj;
        Intrinsics.checkNotNullParameter(title, "title");
        return aLambdaS70S1000000_19.s0;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        String prev = (String) obj;
        Intrinsics.checkNotNullParameter(prev, "prev");
        String str = aLambdaS70S1000000_19.s0;
        Intrinsics.checkNotNull(str);
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        String prev = (String) obj;
        Intrinsics.checkNotNullParameter(prev, "prev");
        String str = aLambdaS70S1000000_19.s0;
        Intrinsics.checkNotNull(str);
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        String prev = (String) obj;
        Intrinsics.checkNotNullParameter(prev, "prev");
        String str = aLambdaS70S1000000_19.s0;
        Intrinsics.checkNotNull(str);
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        String prev = (String) obj;
        Intrinsics.checkNotNullParameter(prev, "prev");
        String str = aLambdaS70S1000000_19.s0;
        Intrinsics.checkNotNull(str);
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        String prev = (String) obj;
        Intrinsics.checkNotNullParameter(prev, "prev");
        String str = aLambdaS70S1000000_19.s0;
        Intrinsics.checkNotNull(str);
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        String prev = (String) obj;
        Intrinsics.checkNotNullParameter(prev, "prev");
        String str = aLambdaS70S1000000_19.s0;
        Intrinsics.checkNotNull(str);
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        String prev = (String) obj;
        Intrinsics.checkNotNullParameter(prev, "prev");
        String str = aLambdaS70S1000000_19.s0;
        Intrinsics.checkNotNull(str);
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        String prev = (String) obj;
        Intrinsics.checkNotNullParameter(prev, "prev");
        String str = aLambdaS70S1000000_19.s0;
        Intrinsics.checkNotNull(str);
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load success = ");
        sb.append(aLambdaS70S1000000_19.s0);
        log.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS70S1000000_19.s0);
        sb.append(", not found handler.");
        log.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        C784920Ujv debug = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(debug, "$this$debug");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS70S1000000_19.s0);
        sb.append(" handleLayout");
        debug.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        C784920Ujv debug = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(debug, "$this$debug");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS70S1000000_19.s0);
        sb.append(" handleLayout");
        debug.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        C784920Ujv debug = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(debug, "$this$debug");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS70S1000000_19.s0);
        sb.append(" handleLayout");
        debug.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("flushDeviceInfo ");
        sb.append(aLambdaS70S1000000_19.s0);
        C197347123a.LIZLLL("CGTXLoginBusiness", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        C0UYW setState = (C0UYW) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0UYW.LIZ(setState, null, aLambdaS70S1000000_19.s0, false, false, false, 29);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        C0UYW setState = (C0UYW) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        return C0UYW.LIZ(setState, aLambdaS70S1000000_19.s0, null, false, false, false, 30);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        BaseLoginMethod it = (BaseLoginMethod) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.getUid(), aLambdaS70S1000000_19.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        C797630VAo it = (C797630VAo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String errorMsg = aLambdaS70S1000000_19.s0;
        it.getClass();
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        return new C797630VAo(errorMsg, 0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        C797620VAn it = (C797620VAn) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C797620VAn.LIZ(it, false, PrivacyDialogShowScene.THIRD_PARTY_BUTTON, aLambdaS70S1000000_19.s0, 39);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        C797620VAn it = (C797620VAn) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C797620VAn.LIZ(it, false, PrivacyDialogShowScene.THIRD_PARTY_BUTTON, aLambdaS70S1000000_19.s0, 39);
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        C797620VAn it = (C797620VAn) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C797620VAn.LIZ(it, false, PrivacyDialogShowScene.THIRD_PARTY_BUTTON, aLambdaS70S1000000_19.s0, 39);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        C0VUT it = (C0VUT) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        AccountLog.LIZJ("AccountWriterHelper", "Adding username to AccountManager");
        it.LIZIZ(aLambdaS70S1000000_19.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        float fFloatValue;
        Float floatOrNull;
        RatingBar ratingBar = (RatingBar) obj;
        Intrinsics.checkNotNullParameter(ratingBar, "ratingBar");
        String str = aLambdaS70S1000000_19.s0;
        if (str != null && (floatOrNull = StringsKt__StringNumberConversionsJVMKt.toFloatOrNull(str)) != null) {
            fFloatValue = floatOrNull.floatValue();
        } else {
            fFloatValue = 0.0f;
        }
        ratingBar.setStar(fFloatValue);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDataUpdated ");
        sb.append(aLambdaS70S1000000_19.s0);
        log.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        EventJsonBuilder builder = (EventJsonBuilder) obj;
        Intrinsics.checkNotNullParameter(builder, "builder");
        builder.addValuePair("risk_type", (Integer) 2);
        String str = aLambdaS70S1000000_19.s0;
        if (str != null) {
            builder.addValuePair("click_position", str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        String line = (String) obj;
        Intrinsics.checkNotNullParameter(line, "line");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS70S1000000_19.s0);
        sb.append(line);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFirstScreen ");
        sb.append(aLambdaS70S1000000_19.s0);
        log.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadUriSuccess ");
        sb.append(aLambdaS70S1000000_19.s0);
        log.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDataUpdated ");
        sb.append(aLambdaS70S1000000_19.s0);
        log.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFirstScreen ");
        sb.append(aLambdaS70S1000000_19.s0);
        log.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onLoadUriSuccess ");
        sb.append(aLambdaS70S1000000_19.s0);
        log.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("rebind ");
        sb.append(aLambdaS70S1000000_19.s0);
        sb.append(" finish.");
        log.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invoke click ");
        sb.append(aLambdaS70S1000000_19.s0);
        sb.append('.');
        log.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load [");
        sb.append(aLambdaS70S1000000_19.s0);
        sb.append("] by NodeElement cache.");
        log.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load [");
        sb.append(aLambdaS70S1000000_19.s0);
        sb.append("] by view cache.");
        log.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load [");
        sb.append(aLambdaS70S1000000_19.s0);
        sb.append("] by raw StringData.");
        log.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load [");
        sb.append(aLambdaS70S1000000_19.s0);
        sb.append("] By gecko started.");
        log.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        C784920Ujv log = (C784920Ujv) obj;
        Intrinsics.checkNotNullParameter(log, "$this$log");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invoke ");
        sb.append(aLambdaS70S1000000_19.s0);
        sb.append(" jsb  callback");
        log.LIZIZ = StringBuilderCache.release(sb);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS70S1000000_19 aLambdaS70S1000000_19, Object obj) {
        String string;
        Throwable th = (Throwable) obj;
        try {
            if (th instanceof ApiServerException) {
                string = "code:" + ((ApiServerException) th).getErrorCode() + ",msg:" + ((ApiServerException) th).getErrorMsg();
            } else {
                string = th.toString();
            }
            CrashlyticsWrapper.log(5, "AwemeTwiceVerifyManager", "verify fail:" + aLambdaS70S1000000_19.s0 + " ,and exception:" + string);
            FeedbackServiceProxy.INSTANCE.getFeedbackRuntimeBehaviorService().event("twice_verify", string);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.bu.cer.AwemeTwiceVerifyManager$doVerify$2", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.logException(e);
        }
        return Unit.INSTANCE;
    }
}
