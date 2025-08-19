package kotlin.jvm.internal;

import X.C124W;
import X.C1680970tjg;
import X.C1904840zYl;
import X.C19616111i8;
import X.C197349123c;
import X.C1EWE;
import android.content.Context;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.service.hybrid.GamecpSubscriberJsEvent;
import com.bytedance.gamecp.cloudgame_impl.api.SubscriptionReportOperation;
import com.bytedance.gamecp.cloudgame_impl.api.SubscriptionReportSource;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameSubscriptionHelper;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Triple;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS3S2301000_39 extends Lambda implements Function1 {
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

    /* JADX WARN: Removed duplicated region for block: B:11:0x0024 A[PHI: r9
      0x0024: PHI (r9v2 java.lang.String) = (r9v0 java.lang.String), (r9v3 java.lang.String) binds: [B:10:0x0022, B:8:0x001f] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$0(kotlin.jvm.internal.ALambdaS3S2301000_39 r12, java.lang.Object r13) {
        /*
            X.09qx r13 = (X.C2542009qx) r13
            java.lang.Object r5 = r12.l2
            android.content.Context r5 = (android.content.Context) r5
            java.lang.String r4 = r12.s1
            int r6 = r12.i5
            java.lang.String r7 = r12.s0
            r8 = 0
            if (r13 == 0) goto L11
            java.lang.String r8 = r13.b
        L11:
            java.lang.Object r1 = r12.l3
            X.11i8 r1 = (X.C19616111i8) r1
            com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel r0 = r1.LIZLLL
            X.09r2 r0 = r0.B
            java.lang.String r10 = ""
            if (r0 == 0) goto L21
            java.lang.String r9 = r0.a
            if (r9 != 0) goto L24
        L21:
            r9 = r10
            if (r0 == 0) goto L29
        L24:
            java.lang.String r0 = r0.b
            if (r0 == 0) goto L29
            r10 = r0
        L29:
            kotlin.jvm.internal.ALambdaS870S0100000_39 r11 = new kotlin.jvm.internal.ALambdaS870S0100000_39
            r0 = 45
            r11.<init>(r1, r0)
            android.content.SharedPreferences r1 = X.C826890WPc.LIZIZ()
            java.util.Set r0 = kotlin.collections.SetsKt__SetsKt.emptySet()
            java.lang.String r3 = "live.key.POPUP_SCORE_GUIDE_DIALOG"
            java.util.Set r0 = r1.getStringSet(r3, r0)
            if (r0 == 0) goto L95
            java.util.Set r1 = kotlin.collections.CollectionsKt.toMutableSet(r0)
            if (r1 == 0) goto L95
        L46:
            boolean r0 = kotlin.text.StringsKt.isBlank(r4)
            r2 = 0
            if (r0 != 0) goto L72
            boolean r0 = r1.contains(r4)
            if (r0 != 0) goto L72
            r1.add(r4)
            android.content.SharedPreferences r0 = X.C826890WPc.LIZIZ()
            android.content.SharedPreferences$Editor r0 = r0.edit()
            android.content.SharedPreferences$Editor r0 = r0.putStringSet(r3, r1)
            r0.apply()
            r0 = 0
            com.bytedance.android.gamecp.business.comment.edit.help.ScoreCommitHelper$shouldShowCommentGuide$1 r4 = new com.bytedance.android.gamecp.business.comment.edit.help.ScoreCommitHelper$shouldShowCommentGuide$1
            r4.<init>()
            com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt.LJI(r0, r2, r2, r4)
        L6f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L72:
            r0 = 2131859699(0x7f1198f3, float:1.9353222E38)
            java.lang.String r3 = X.C826900WPd.LJIIJ(r0)
            if (r13 == 0) goto L88
            java.lang.String r1 = r13.c
            if (r1 == 0) goto L88
            boolean r0 = kotlin.text.StringsKt.isBlank(r1)
            r0 = r0 ^ 1
            if (r0 == 0) goto L88
            r3 = r1
        L88:
            com.bytedance.android.gamecp.common.utils.ToastUtil.LIZIZ(r3, r2)
            java.lang.Object r0 = r12.l4
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L6f
            r0.invoke()
            goto L6f
        L95:
            java.util.LinkedHashSet r1 = new java.util.LinkedHashSet
            r1.<init>()
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS3S2301000_39.invoke$0(kotlin.jvm.internal.ALambdaS3S2301000_39, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS3S2301000_39 aLambdaS3S2301000_39, Object obj) {
        Map<String, Object> map;
        Map map2;
        String strOptString;
        GamecpSubscriberJsEvent it = (GamecpSubscriberJsEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (Intrinsics.areEqual(it.LIZ, "mainArch.commonSubscribeNotification") && (map = it.LIZIZ) != null && (map2 = MapsKt__MapsKt.toMap(map)) != null) {
            JSONObject jSONObject = new JSONObject(map2);
            String strOptString2 = jSONObject.optString("event");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("params");
            String str = "";
            if (Intrinsics.areEqual(strOptString2, "subscribe_pop_show")) {
                CloudGameSubscriptionHelper cloudGameSubscriptionHelper = (CloudGameSubscriptionHelper) aLambdaS3S2301000_39.l4;
                cloudGameSubscriptionHelper.e = aLambdaS3S2301000_39.s0;
                cloudGameSubscriptionHelper.LJIIJJI(SubscriptionReportOperation.EXPOSE.ordinal(), aLambdaS3S2301000_39.i5, ((SubscriptionReportSource) aLambdaS3S2301000_39.l3).getValue());
                C124W c124wLIZ = C197349123c.LIZ(((CloudGameSubscriptionHelper) aLambdaS3S2301000_39.l4).a.LJJII);
                if (c124wLIZ != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    SubscriptionReportSource subscriptionReportSource = (SubscriptionReportSource) aLambdaS3S2301000_39.l3;
                    String str2 = aLambdaS3S2301000_39.s1;
                    linkedHashMap.put("card_source", subscriptionReportSource.getReportName());
                    linkedHashMap.put("show_result", "success");
                    if (str2 != null) {
                        str = str2;
                    }
                    linkedHashMap.put("card_name", str);
                    c124wLIZ.LJL("livesdk_cg_subscribe_card_show_request_result", linkedHashMap);
                }
            } else if (Intrinsics.areEqual(strOptString2, "subscribe_pop_close")) {
                if (jSONObjectOptJSONObject != null && (strOptString = jSONObjectOptJSONObject.optString("exit_method", "")) != null) {
                    str = strOptString;
                }
                Triple triple = new Triple(Integer.valueOf(aLambdaS3S2301000_39.i5), (SubscriptionReportSource) aLambdaS3S2301000_39.l3, aLambdaS3S2301000_39.s1);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("eventSubscribe Pop Close ->>> exitMethod = ");
                sb.append(str);
                C1EWE.LIZIZ(4, "CloudGameSubscriptionHelper", StringBuilderCache.release(sb));
                CloudGameSubscriptionHelper cloudGameSubscriptionHelper2 = (CloudGameSubscriptionHelper) aLambdaS3S2301000_39.l4;
                cloudGameSubscriptionHelper2.getClass();
                int iIntValue = ((Number) triple.getFirst()).intValue();
                SubscriptionReportSource subscriptionReportSource2 = (SubscriptionReportSource) triple.getSecond();
                ALambdaS120S1200000_39 aLambdaS120S1200000_39 = new ALambdaS120S1200000_39(cloudGameSubscriptionHelper2, subscriptionReportSource2, (String) triple.getThird(), 12);
                if (Intrinsics.areEqual(str, "click_positive_btn")) {
                    CloudGameSubscriptionHelper.LJIIL(iIntValue, true);
                    HostProxy.getHostService().getHostAction().LLF(new C1680970tjg());
                    cloudGameSubscriptionHelper2.LJIIJJI(SubscriptionReportOperation.APPROVE.ordinal(), iIntValue, subscriptionReportSource2.getValue());
                    aLambdaS120S1200000_39.invoke("allow");
                    Disposable disposable = cloudGameSubscriptionHelper2.g;
                    if (disposable != null) {
                        C1904840zYl c1904840zYl = cloudGameSubscriptionHelper2.c;
                        c1904840zYl.getClass();
                        c1904840zYl.LIZ.remove(disposable);
                    }
                } else if (Intrinsics.areEqual(str, "click_negative_btn")) {
                    CloudGameSubscriptionHelper.LJIIL(iIntValue, false);
                    cloudGameSubscriptionHelper2.LJIIJJI(SubscriptionReportOperation.REJECT.ordinal(), iIntValue, subscriptionReportSource2.getValue());
                    aLambdaS120S1200000_39.invoke("refuse");
                    Disposable disposable2 = cloudGameSubscriptionHelper2.g;
                    if (disposable2 != null) {
                        C1904840zYl c1904840zYl2 = cloudGameSubscriptionHelper2.c;
                        c1904840zYl2.getClass();
                        c1904840zYl2.LIZ.remove(disposable2);
                    }
                } else {
                    cloudGameSubscriptionHelper2.LJIIJJI(SubscriptionReportOperation.CANCEL.ordinal(), iIntValue, subscriptionReportSource2.getValue());
                    aLambdaS120S1200000_39.invoke("close");
                    Disposable disposable3 = cloudGameSubscriptionHelper2.g;
                    if (disposable3 != null) {
                        C1904840zYl c1904840zYl3 = cloudGameSubscriptionHelper2.c;
                        c1904840zYl3.getClass();
                        c1904840zYl3.LIZ.remove(disposable3);
                    }
                }
                ((CloudGameSubscriptionHelper) aLambdaS3S2301000_39.l4).e = null;
                ((Function0) aLambdaS3S2301000_39.l2).invoke();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S2301000_39(CloudGameSubscriptionHelper cloudGameSubscriptionHelper, CloudGameSubscriptionHelper cloudGameSubscriptionHelper2, String str, int i, SubscriptionReportSource subscriptionReportSource, String str2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l4 = cloudGameSubscriptionHelper;
        this.s0 = cloudGameSubscriptionHelper2;
        this.i5 = str;
        this.l3 = i;
        this.s1 = subscriptionReportSource;
        this.l2 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS3S2301000_39(Context context, Context context2, String str, int i, String str2, C19616111i8 c19616111i8, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l2 = context;
        this.s1 = context2;
        this.i5 = str;
        this.s0 = i;
        this.l3 = str2;
        this.l4 = c19616111i8;
    }
}
