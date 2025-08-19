package kotlin.jvm.internal;

import android.app.Activity;
import androidx.core.view.MotionEventCompat;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.ec.core.monitor.ECProcessMonitor;
import com.bytedance.android.ec.core.monitor.listener.ActionRateListener;
import com.bytedance.android.ec.core.monitor.param.ECParamTracker;
import com.bytedance.android.ec.core.monitor.param.ECParamTrackerCenter;
import com.bytedance.android.ec.core.utils.BtmUtilsKt;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ui.ec.widget.tools.ECToastUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalHighType0;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public class ALambdaS105S1000000_7 extends Lambda implements Function0 {
    public final int $t;
    public String s0;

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
            case 4:
                return invoke$4(this);
            case 5:
                return invoke$5(this);
            case 6:
                return invoke$6(this);
            case 7:
                return invoke$7(this);
            case 8:
                return invoke$8(this);
            case 9:
                return invoke$9(this);
            case 10:
                return invoke$10(this);
            case 11:
                return invoke$11(this);
            case 12:
                return invoke$12(this);
            case 13:
                return invoke$13(this);
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            case 53:
                return invoke$53(this);
            case 54:
                return invoke$54(this);
            case 55:
                return invoke$55(this);
            case 56:
                return this.s0;
            case 57:
                return this.s0;
            case 58:
                return this.s0;
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return this.s0;
            case 60:
                return this.s0;
            case 61:
                return invoke$61(this);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this);
            case 64:
                return invoke$64(this);
            case 65:
                return invoke$65(this);
            case 66:
                return invoke$66(this);
            case 67:
                return invoke$67(this);
            case 68:
                return invoke$68(this);
            case 69:
                return invoke$69(this);
            case 70:
                return invoke$70(this);
            case 71:
                return invoke$71(this);
            case 72:
                return invoke$72(this);
            case 73:
                return invoke$73(this);
            case 74:
                return invoke$74(this);
            case 75:
                return invoke$75(this);
            case 76:
                return invoke$76(this);
            case 77:
                return invoke$77(this);
            case 78:
                return invoke$78(this);
            case 79:
                return invoke$79(this);
            case 80:
                return invoke$80(this);
            case 81:
                return invoke$81(this);
            case 82:
                return invoke$82(this);
            case 83:
                return invoke$83(this);
            case 84:
                return invoke$84(this);
            case 85:
                return invoke$85(this);
            case 86:
                return invoke$86(this);
            case 87:
                return invoke$87(this);
            case 88:
                return invoke$88(this);
            case 89:
                return invoke$89(this);
            case 90:
                return invoke$90(this);
            case 91:
                return invoke$91(this);
            case 92:
                return invoke$92(this);
            case 93:
                return invoke$93(this);
            case 94:
                return invoke$94(this);
            case 95:
                return invoke$95(this);
            case BalanceExecutionNormalHighType0.ID /* 96 */:
                return invoke$96(this);
            case 97:
                return invoke$97(this);
            case 98:
                return invoke$98(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        String str = aLambdaS105S1000000_7.s0;
        if (!(str instanceof String)) {
            return null;
        }
        return str;
    }

    public static final Object invoke$84(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        String str = aLambdaS105S1000000_7.s0;
        if (!(str instanceof String)) {
            return null;
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        JSONObject jSONObject = new JSONObject();
        KtSafeMethodExtensionKt.safePut(jSONObject, "log_id", aLambdaS105S1000000_7.s0);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        JSONObject jSONObject = new JSONObject();
        KtSafeMethodExtensionKt.safePut(jSONObject, "log_id", aLambdaS105S1000000_7.s0);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("settings(");
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append(") parse error");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("source_btm_token=");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fina page from FragmentListener: ");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append(" has no pageInfo");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pageInfoStack: ");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append(" not FragmentActivity");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append(", pageState is not resumed");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append(" has resumed");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append(" isAppBackground");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append(" not in topActivity");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append(" has filtered");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append(", result = false");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Not support key: ");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append(", result is true by super");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append(" is not showing, result is true");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append(", pageInfoStack is null, result is true");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append(", view has created");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append(", start observe");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append(" has created");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append(" is not Page");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append(" is not Container");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append(", isAppBackground");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append(", bufferBtm is null");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("page find by btmPageId: ");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append(" is the first btmPage");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("btm is ");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSchemaLoadSucceed = ");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("clear btm_page_show cache ");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        HashMap<String, ActionRateListener> map = ECProcessMonitor.LIZJ;
        ECProcessMonitor eCProcessMonitor = ECProcessMonitor.LIZ;
        String str = aLambdaS105S1000000_7.s0;
        eCProcessMonitor.getClass();
        map.remove(ECProcessMonitor.LJFF(str, "add_2_cart"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        HashMap<String, ActionRateListener> map = ECProcessMonitor.LIZJ;
        ECProcessMonitor eCProcessMonitor = ECProcessMonitor.LIZ;
        String str = aLambdaS105S1000000_7.s0;
        eCProcessMonitor.getClass();
        map.remove(ECProcessMonitor.LJFF(str, "buy_now"));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onEnsureNotReachHere, onError  msg:");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("================================【");
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append("】=============================");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setScene  scene=");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("page find by fragment: ");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateValue  节点");
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append("对应的nodeData==null");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("nodeKey:");
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append(" 执行operations失败，返回false，adjust失败");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AutoExposure拦截 之前已经上报过 key=");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AutoExposure不拦截 之前没有上报过 记录key=");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("数据尚未提交，");
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append(" 不触发检查");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("animateAdd(false) nodeKey=");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("animateRemove(false) nodeKey=");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EmptyView to render  cause=");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Uri.parse happen error. url:");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("origin url: ");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("page find by activity: ");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("try event run, name: ");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGetFeatureSequence: roomId is ");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append(" is NaN or Infinitely");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshFeature: ");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeFeature: ");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("上传策略变更：");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("find by view ");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prefetchImageToCache， specPic= ");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addStrategy  key:");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onceKey:");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("selfSetStatusBar  theme:");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dispatchScrollY  ");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("开始执行任务:");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("launch sessionId:");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append(" is page");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkQueryWhenAppear eventName:");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("上报：");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("x.publishEvent  eventName:");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("gulUrl:");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("x.publishEvent  eventName:");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trigger（");
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append("）拦截");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trigger（");
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append("）拦截");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("trigger（");
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append("）不拦截");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("firstAvailableSku:");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("执行");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fina page: ");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
        if (eCAppInfoService.isDebugOrLocalTest()) {
            ECToastUtils eCToastUtils = ECToastUtils.INSTANCE;
            Activity currentActivity = eCAppInfoService.getCurrentActivity();
            String str = aLambdaS105S1000000_7.s0;
            if (str == null) {
                str = "";
            }
            eCToastUtils.showToast(currentActivity, str, Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("toastMsg:");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("======== save ");
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append(" =======");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        String str = aLambdaS105S1000000_7.s0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("<h1>");
        sb.append(str);
        sb.append("</h1>\n");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("redirected to ");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mobTaskEnd failed，id ");
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append(" can not find registryWrapper");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Dynamic PopView config of ");
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append(" convert succeed");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomPopViewTask onDismissed check is ignored for ");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fina page from viewPager: ");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(aLambdaS105S1000000_7.s0);
        sb.append(" show failed because showPopView() call failed.");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("api-control: status=-301, msg=");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openURL调用过程日志，Url被拦截了：");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openURL调用过程日志，Url匹配上了：");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openURL调用过程日志，Url没有匹配上");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$95(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("content isDirty ");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$96(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("On Publish Success ");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$97(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardLifecycleReceiver, unknown type: ");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$98(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CardProjectStatusReceiver:");
        sb.append(aLambdaS105S1000000_7.s0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS105S1000000_7 aLambdaS105S1000000_7) {
        String strJoinToString$default;
        JSONObject json;
        BcmRawChain bcmChainByToken = BtmSDK.INSTANCE.getBcmChainByToken((String) null, 5, false);
        ECParamTracker eCParamTracker = (ECParamTracker) ((ConcurrentHashMap) ECParamTrackerCenter.LIZ).get(aLambdaS105S1000000_7.s0);
        if (eCParamTracker != null) {
            eCParamTracker.LJIIIZ("quit_page", AFLambdaS303S0000000_7.get$arr$(154));
            Pair[] pairArr = new Pair[3];
            List<String> listLJI = BtmUtilsKt.LJI(bcmChainByToken);
            String strJoinToString$default2 = null;
            if (listLJI != null) {
                ArrayList arrayList = new ArrayList();
                for (String str : listLJI) {
                    List<String> tradeBtmList = ECParamTrackerCenter.LIZIZ().getTradeBtmList();
                    if (tradeBtmList == null || !tradeBtmList.contains(str) || arrayList.size() > 0) {
                        arrayList.add(str);
                    }
                }
                strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS359S0000000_7.get$arr$(24), 30, null);
            } else {
                strJoinToString$default = null;
            }
            pairArr[0] = TuplesKt.to("btm_list", strJoinToString$default);
            if (bcmChainByToken != null) {
                json = bcmChainByToken.toJSON();
            } else {
                json = null;
            }
            pairArr[1] = TuplesKt.to("bcm_chain", String.valueOf(json));
            List<String> listLJI2 = BtmUtilsKt.LJI(bcmChainByToken);
            if (listLJI2 != null) {
                strJoinToString$default2 = CollectionsKt___CollectionsKt.joinToString$default(listLJI2, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS359S0000000_7.get$arr$(25), 30, null);
            }
            pairArr[2] = TuplesKt.to("origin_btm_list", strJoinToString$default2);
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) eCParamTracker.d;
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(concurrentHashMap.size()));
            for (Map.Entry entry : concurrentHashMap.entrySet()) {
                linkedHashMap.put(entry.getKey(), String.valueOf(entry.getValue()));
            }
            eCParamTracker.appendEventParams(linkedHashMap);
            eCParamTracker.doEventAction("ec_param_report", (Pair[]) Arrays.copyOf(pairArr, 3));
            eCParamTracker.e = new ArrayList();
        }
        ((ConcurrentHashMap) ECParamTrackerCenter.LIZ).remove(aLambdaS105S1000000_7.s0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS105S1000000_7(String str, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
    }
}
