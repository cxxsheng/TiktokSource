package kotlin.jvm.internal;

import X.C12QL;
import X.C1614140rzt;
import X.C20047613Pj;
import X.C461690Hwq;
import X.C464670I3y;
import X.C467220IDt;
import X.C928320a9j;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.logsdk.format.Spm;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.log.BdpLogService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.LocalABCache;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.ies.ugc.statisticlogger.config.ConfigUpdateEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.client.Header;
import com.example.ug.explore.api.widget.utils.AppWidgetUpdateManager$startPolling$1;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.api.AwemeStatsGroupMananger;
import com.ss.android.ugc.aweme.feed.cache.experiment.FeedCacheVideoDownloadSizeLimit;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicReferenceArray;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function1;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Job;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes3.dex */
public class AFLambdaS363S0000000_10 extends Lambda implements Function1 {
    public static final /* synthetic */ AtomicReferenceArray arr$ = new AtomicReferenceArray(47);
    public final int $t;

    public static AFLambdaS363S0000000_10 get$arr$(int i) {
        AFLambdaS363S0000000_10 aFLambdaS363S0000000_10 = (AFLambdaS363S0000000_10) arr$.get(i);
        if (aFLambdaS363S0000000_10 != null) {
            return aFLambdaS363S0000000_10;
        }
        arr$.compareAndSet(i, null, new AFLambdaS363S0000000_10(i));
        return (AFLambdaS363S0000000_10) arr$.get(i);
    }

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AFLambdaS363S0000000_10(int i) {
        super(1);
        this.$t = i;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        String str = (String) obj;
        if (str == null) {
            return "";
        }
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        String str = (String) obj;
        Intrinsics.checkNotNull(str);
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        String str = (String) obj;
        Intrinsics.checkNotNull(str);
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        AwemeStatsGroupMananger.LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        String string = ((StackTraceElement) obj).toString();
        Intrinsics.checkNotNullExpressionValue(string, "it.toString()");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        String string = ((StackTraceElement) obj).toString();
        Intrinsics.checkNotNullExpressionValue(string, "it.toString()");
        return string;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        ALogger.e("ContentValues", "showRankDialogError");
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        if (Intrinsics.areEqual(((C467220IDt) obj).LJI, "aliyun_uuid")) {
            return "aliyun_uuid";
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        if (Intrinsics.areEqual(((C467220IDt) obj).LJI, "aliyun_uuid")) {
            return "aliyun_uuid";
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        File it = (File) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        Aweme it = (Aweme) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return C20047613Pj.LIZIZ(it.getVideo());
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return new File(it);
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        CopyOnWriteArrayList copyOnWriteArrayList = (CopyOnWriteArrayList) obj;
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        File it = (File) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName();
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        return Long.valueOf(((File) obj).length());
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        return Boolean.valueOf(!ArraysKt___ArraysKt.contains(LocalABCache.UN_DELETE_PATHS, ((File) obj).getName()));
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strOptString = it.optString("err_msg");
        Intrinsics.checkNotNullExpressionValue(strOptString, "it.optString(\"err_msg\")");
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(format, *args)");
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        JSONObject it = (JSONObject) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strOptString = it.optString("err_msg");
        Intrinsics.checkNotNullExpressionValue(strOptString, "it.optString(\"err_msg\")");
        return strOptString;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        boolean z;
        ConfigUpdateEvent it = (ConfigUpdateEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it == ConfigUpdateEvent.Local) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        ConfigUpdateEvent it = (ConfigUpdateEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(ConfigUpdateEvent.Local.equals(it));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        File it = (File) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(!it.isDirectory());
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        Map res = (Map) obj;
        Intrinsics.checkNotNullParameter(res, "res");
        C12QL.LIZ("onIncubateDaysUpdate", res, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$37(kotlin.jvm.internal.AFLambdaS363S0000000_10 r1, java.lang.Object r2) {
        /*
            android.database.Cursor r2 = (android.database.Cursor) r2
            r1 = 1
            if (r2 == 0) goto L19
            boolean r0 = r2.isClosed()
            if (r0 != 0) goto L19
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            int r0 = r2.getCount()
            if (r0 <= 0) goto L19
        L14:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r1)
            return r0
        L19:
            r1 = 0
            goto L14
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS363S0000000_10.invoke$37(kotlin.jvm.internal.AFLambdaS363S0000000_10, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        StackTraceElement stackTraceElement = (StackTraceElement) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(stackTraceElement.getFileName());
        sb.append(':');
        sb.append(stackTraceElement.getMethodName());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        return Boolean.valueOf(StringsKt__StringsJVMKt.equals("x-tt-logid", ((Header) obj).getName(), true));
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        String str = String.format("%02x", Arrays.copyOf(new Object[]{Byte.valueOf(((Number) obj).byteValue())}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "java.lang.String.format(this, *args)");
        return str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        if (Intrinsics.areEqual(C461690Hwq.LIZ, "enter_room")) {
            C461690Hwq.LIZ = "";
            C461690Hwq.LIZIZ = "";
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        StackTraceElement value = (StackTraceElement) obj;
        StringBuilder sb = StringBuilderCache.get();
        Intrinsics.checkExpressionValueIsNotNull(value, "value");
        sb.append(value.getClassName());
        sb.append(':');
        sb.append(value.getMethodName());
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            C464670I3y.LIZIZ = BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new AppWidgetUpdateManager$startPolling$1(null), 3, null);
        } else {
            Job job = C464670I3y.LIZIZ;
            if (job != null) {
                Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        boolean z;
        ConfigUpdateEvent it = (ConfigUpdateEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (!TextUtils.isEmpty(DeviceidManager.INSTANCE.tryGetDeviceId()) && ConfigUpdateEvent.Local.equals(it)) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        boolean z;
        long jLongValue = ((Number) obj).longValue();
        if (((Number) FeedCacheVideoDownloadSizeLimit.LIZ.getValue()).intValue() != -1 && jLongValue > ((Number) r2.getValue()).intValue() * 1024 * 1024) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        File it = (File) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String name = it.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        boolean z = false;
        if (StringsKt__StringsJVMKt.endsWith$default(name, ".so", false, 2, null) && it.isFile()) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        Spm.Companion.getClass();
        Spm spmLIZ = C1614140rzt.LIZ("a100.b7000");
        spmLIZ.result(101);
        spmLIZ.addArg("error_msg", ((Throwable) obj).getMessage());
        C928320a9j.LIZ(spmLIZ, "crash");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        Spm.Companion.getClass();
        Spm spmLIZ = C1614140rzt.LIZ("a100.b7000");
        spmLIZ.result(101);
        spmLIZ.addArg("error_msg", ((Throwable) obj).getMessage());
        C928320a9j.LIZ(spmLIZ, "crash");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$10(kotlin.jvm.internal.AFLambdaS363S0000000_10 r9, java.lang.Object r10) {
        /*
            android.net.LinkAddress r10 = (android.net.LinkAddress) r10
            java.net.InetAddress r6 = r10.getAddress()
            if (r6 == 0) goto L69
            r2 = 102400(0x19000, float:1.43493E-40)
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6)
            if (r0 != 0) goto L64
            r1 = 0
            java.lang.Object[] r7 = new java.lang.Object[r1]
            boolean r0 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r2, r6, r7)
            if (r0 != 0) goto L64
            com.bytedance.helios.statichook.api.HeliosApiHook r2 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r2.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r9 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r0 = "()Ljava/lang/String;"
            r9.<init>(r1, r0)
            r0 = 1693841058(0x64f5f6a2, float:3.6297793E22)
            r9.setHashTokenValue(r0)
            r0 = 1
            r9.psm = r0
            r3 = 102400(0x19000, float:1.43493E-40)
            java.lang.String r4 = "java/net/InetAddress"
            java.lang.String r5 = "getHostAddress"
            java.lang.String r8 = "java.lang.String"
            com.bytedance.helios.statichook.api.Result r1 = r2.preInvoke(r3, r4, r5, r6, r7, r8, r9)
            boolean r0 = r1.isIntercept()
            if (r0 == 0) goto L57
            java.lang.String r4 = "java/net/InetAddress"
            java.lang.String r5 = "getHostAddress"
            java.lang.Object r8 = r1.getReturnValue()
            r10 = 0
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            java.lang.Object r8 = r1.getReturnValue()
            java.lang.String r8 = (java.lang.String) r8
        L54:
            if (r8 == 0) goto L69
            return r8
        L57:
            java.lang.String r8 = r6.getHostAddress()
            java.lang.String r4 = "java/net/InetAddress"
            java.lang.String r5 = "getHostAddress"
            r10 = 1
            r2.postInvoke(r3, r4, r5, r6, r7, r8, r9, r10)
            goto L54
        L64:
            java.lang.String r8 = r6.getHostAddress()
            goto L54
        L69:
            java.lang.String r8 = ""
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS363S0000000_10.invoke$10(kotlin.jvm.internal.AFLambdaS363S0000000_10, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) throws UnsupportedEncodingException {
        String s = (String) obj;
        Intrinsics.checkNotNullParameter(s, "s");
        try {
            Charset charset = Charsets.UTF_8;
            String strEncode = URLEncoder.encode(URLDecoder.decode(s, charset.name()), charset.name());
            Intrinsics.checkNotNullExpressionValue(strEncode, "{\n                val de…F_8.name())\n            }");
            return strEncode;
        } catch (UnsupportedEncodingException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.net18.ba.AbsNetRequester$postMapToBytes$stringCode$1", "inv1", "java/io/UnsupportedEncodingException", ProfileManager.VERSION);
            ((BdpLogService) BdpManager.getInst().getService(BdpLogService.class)).e("AbsNetContextService", "encode post k,v error");
            return s;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        C467220IDt c467220IDt = (C467220IDt) obj;
        if (!Intrinsics.areEqual(c467220IDt.LJII, "com.samsung.android.deviceidservice") || !Intrinsics.areEqual(c467220IDt.LIZLLL, "com.samsung.android.deviceidservice.DeviceIdService")) {
            if (!Intrinsics.areEqual(c467220IDt.LJII, "com.zui.deviceidservice") || !Intrinsics.areEqual(c467220IDt.LIZLLL, "com.zui.deviceidservice.DeviceidService")) {
                if ((!Intrinsics.areEqual(c467220IDt.LIZIZ, "com.asus.msa.action.ACCESS_DID") || !Intrinsics.areEqual(c467220IDt.LJII, "com.asus.msa.SupplementaryDID") || !Intrinsics.areEqual(c467220IDt.LIZLLL, "com.asus.msa.SupplementaryDID.SupplementaryDIDService")) && !Intrinsics.areEqual(c467220IDt.LIZIZ, "com.uodis.opendevice.OPENIDS_SERVICE")) {
                    if (!Intrinsics.areEqual(c467220IDt.LIZIZ, "com.bun.msa.action.bindto.service") || !Intrinsics.areEqual(c467220IDt.LJII, "com.mdid.msa") || !Intrinsics.areEqual(c467220IDt.LIZLLL, "com.mdid.msa.service.MsaIdService")) {
                        if (!Intrinsics.areEqual(c467220IDt.LJII, "com.coolpad.deviceidsupport") || !Intrinsics.areEqual(c467220IDt.LIZLLL, "com.coolpad.deviceidsupport.DeviceIdService")) {
                            if (Intrinsics.areEqual(c467220IDt.LJII, "com.heytap.openid") && Intrinsics.areEqual(c467220IDt.LIZLLL, "com.heytap.openid.IdentifyService")) {
                                return "bindservice_oaid";
                            }
                            return null;
                        }
                        return "bindservice_oaid";
                    }
                    return "bindservice_oaid";
                }
                return "bindservice_oaid";
            }
            return "bindservice_oaid";
        }
        return "bindservice_oaid";
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) {
        C467220IDt c467220IDt = (C467220IDt) obj;
        if (!Intrinsics.areEqual(c467220IDt.LJII, "com.zui.deviceidservice") || !Intrinsics.areEqual(c467220IDt.LIZLLL, "com.zui.deviceidservice.DeviceidService")) {
            if ((!Intrinsics.areEqual(c467220IDt.LJII, "com.asus.msa.SupplementaryDID") || !Intrinsics.areEqual(c467220IDt.LIZLLL, "com.asus.msa.SupplementaryDID.SupplementaryDIDService")) && !Intrinsics.areEqual(c467220IDt.LIZIZ, "com.uodis.opendevice.OPENIDS_SERVICE")) {
                if (!Intrinsics.areEqual(c467220IDt.LIZLLL, "com.heytap.openid.IdentifyService") || !Intrinsics.areEqual(c467220IDt.LJII, "com.heytap.openid")) {
                    if (!Intrinsics.areEqual(c467220IDt.LIZIZ, "com.bun.msa.action.bindto.service") || !Intrinsics.areEqual(c467220IDt.LJII, "com.mdid.msa") || !Intrinsics.areEqual(c467220IDt.LIZLLL, "com.mdid.msa.service.MsaIdService")) {
                        if (!Intrinsics.areEqual(c467220IDt.LJII, "com.coolpad.deviceidsupport") || !Intrinsics.areEqual(c467220IDt.LIZLLL, "com.coolpad.deviceidsupport.DeviceIdService")) {
                            if (Intrinsics.areEqual(c467220IDt.LIZLLL, "com.samsung.android.deviceidservice.DeviceIdService") && Intrinsics.areEqual(c467220IDt.LJII, "com.samsung.android.deviceidservice")) {
                                return "bindservice_oaid";
                            }
                            return null;
                        }
                        return "bindservice_oaid";
                    }
                    return "bindservice_oaid";
                }
                return "bindservice_oaid";
            }
            return "bindservice_oaid";
        }
        return "bindservice_oaid";
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(AFLambdaS363S0000000_10 aFLambdaS363S0000000_10, Object obj) throws JSONException, NoSuchAlgorithmException, IOException {
        File it = (File) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strReplace = null;
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("MD5");
            try {
                FileInputStream fileInputStream = new FileInputStream(it);
                byte[] bArr = new byte[8192];
                while (true) {
                    try {
                        try {
                            try {
                                int i = fileInputStream.read(bArr);
                                if (i <= 0) {
                                    break;
                                }
                                messageDigest.update(bArr, 0, i);
                            } catch (IOException e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.l.pus1.ut.FileUtils", "cal2md5", "java/io/IOException", ProfileManager.VERSION);
                            }
                        } catch (Throwable th) {
                            try {
                                fileInputStream.close();
                                throw th;
                            } catch (IOException e2) {
                                CatcherTrace.reportThrowable(e2, "c.b.a.l.pus1.ut.FileUtils", "cal2md5", "java/io/IOException", ProfileManager.VERSION);
                                throw th;
                            }
                        }
                    } catch (IOException e3) {
                        CatcherTrace.reportThrowable(e3, "c.b.a.l.pus1.ut.FileUtils", "cal2md5", "java/io/IOException", ProfileManager.VERSION);
                        strReplace = "";
                        fileInputStream.close();
                    }
                }
                strReplace = String.format("%32s", new BigInteger(1, messageDigest.digest()).toString(16)).replace(' ', '0');
                fileInputStream.close();
            } catch (FileNotFoundException e4) {
                CatcherTrace.reportThrowable(e4, "c.b.a.l.pus1.ut.FileUtils", "cal2md5", "java/io/FileNotFoundException", ProfileManager.VERSION);
            }
        } catch (NoSuchAlgorithmException e5) {
            CatcherTrace.reportThrowable(e5, "c.b.a.l.pus1.ut.FileUtils", "cal2md5", "java/security/NoSuchAlgorithmException", ProfileManager.VERSION);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("name:");
        sb.append(it.getName());
        sb.append(" md5:");
        sb.append(strReplace);
        ALogger.e("LiveStream", StringBuilderCache.release(sb));
        JSONObject jSONObject = new JSONObject();
        BaseMonitor.LJIILJJIL(jSONObject, "so_name", it.getName());
        BaseMonitor.LJIILJJIL(jSONObject, "so_md5", strReplace);
        return jSONObject;
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0102  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$15(kotlin.jvm.internal.AFLambdaS363S0000000_10 r6, java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 317
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS363S0000000_10.invoke$15(kotlin.jvm.internal.AFLambdaS363S0000000_10, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00ee  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$16(kotlin.jvm.internal.AFLambdaS363S0000000_10 r6, java.lang.Object r7) {
        /*
            Method dump skipped, instructions count: 297
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.AFLambdaS363S0000000_10.invoke$16(kotlin.jvm.internal.AFLambdaS363S0000000_10, java.lang.Object):java.lang.Object");
    }
}
