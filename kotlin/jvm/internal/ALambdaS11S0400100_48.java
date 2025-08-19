package kotlin.jvm.internal;

import X.C1745560vPr;
import X.C2246251CpA;
import X.C2246261CpB;
import X.C2246851Cq8;
import X.C2262581DaP;
import X.C2262601DaR;
import X.InterfaceC2246311CpG;
import com.bytedance.im.core.model.metrics.TraceLog;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.im.sdk.notification.legacy.NotificationContent;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.innerpush.api.IInnerPushService;
import com.ss.android.ugc.aweme.innerpush.api.ab.InnerPushIntensifyActionAreaExperiment;
import com.ss.android.ugc.aweme.innerpush.api.banner.BannerWindowConfig;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMessage;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushPriority;
import com.ss.android.ugc.aweme.innerpush.api.request.InnerPushRequest;
import com.ss.android.ugc.aweme.innerpush.api.request.KickInnerPushPolicy;
import com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;

/* loaded from: classes44.dex */
public class ALambdaS11S0400100_48 extends Lambda implements Function1 {
    public final int $t;
    public long j4;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS11S0400100_48 aLambdaS11S0400100_48, Object obj) {
        long j;
        String str;
        BannerWindowConfig config = (BannerWindowConfig) obj;
        Intrinsics.checkNotNullParameter(config, "config");
        config.setCanSlidePullDown(InnerPushIntensifyActionAreaExperiment.canSlidePullDown());
        InterfaceC2246311CpG interfaceC2246311CpG = ((C2246261CpB) aLambdaS11S0400100_48.l3).LIZ;
        NotificationContent notificationContent = (NotificationContent) aLambdaS11S0400100_48.l0;
        if (notificationContent.isGroupChat()) {
            j = 17546;
        } else {
            j = 17545;
        }
        if (((NotificationContent) aLambdaS11S0400100_48.l0).isGroupChat()) {
            str = "group_chat";
        } else {
            str = "private_chat";
        }
        InnerPushMessage innerPushMessageLJII = interfaceC2246311CpG.LJII(notificationContent, j, str);
        innerPushMessageLJII.setTraceLog((TraceLog) aLambdaS11S0400100_48.l2);
        C2246251CpA.a.getClass();
        InnerPushRequest innerPushRequest = new InnerPushRequest("im_banner_id", InnerPushPriority.PriorityMax, config, KickInnerPushPolicy.ReplaceOwn, innerPushMessageLJII, new ALambdaS573S0200000_48((C2246261CpB) aLambdaS11S0400100_48.l3, (C1745560vPr) aLambdaS11S0400100_48.l1, 45));
        TraceLog traceLog = (TraceLog) aLambdaS11S0400100_48.l2;
        innerPushRequest.setMaxOverTime(120000);
        innerPushRequest.setAdaptOldPush(true);
        innerPushRequest.setTraceLog(traceLog);
        IInnerPushService.DefaultImpls.reportImChatPushPerformance$default(((C2246261CpB) aLambdaS11S0400100_48.l3).LIZIZ, ((C1745560vPr) aLambdaS11S0400100_48.l1).LIZ, "stage_build_request", System.currentTimeMillis() - aLambdaS11S0400100_48.j4, null, innerPushMessageLJII, 8, null);
        String strLIZIZ = ((C2246261CpB) aLambdaS11S0400100_48.l3).LIZ.LIZIZ(innerPushRequest);
        C2246851Cq8.LIZ.LIZ(((C1745560vPr) aLambdaS11S0400100_48.l1).LIZ);
        IMLog2.LJIIJ(IMModuleTag.INNER_PUSH, "ImInnerPushManagerNew_addImInnerPushRequest success", MapsKt__MapsKt.mapOf(TuplesKt.to("opID", Long.valueOf(((TraceLog) aLambdaS11S0400100_48.l2).LIZ)), TuplesKt.to("isGroupChat", Boolean.valueOf(((NotificationContent) aLambdaS11S0400100_48.l0).isGroupChat())), TuplesKt.to("addBannerRequest", strLIZIZ)));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$1(kotlin.jvm.internal.ALambdaS11S0400100_48 r7, java.lang.Object r8) throws org.json.JSONException {
        /*
            org.json.JSONObject r8 = (org.json.JSONObject) r8
            java.lang.String r0 = "$this$mobLocateResMonitor"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.Object r0 = r7.l3
            com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel r0 = (com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel) r0
            java.lang.String r1 = r0.h
            if (r1 != 0) goto L11
            java.lang.String r1 = ""
        L11:
            java.lang.String r0 = "previous_page"
            r8.put(r0, r1)
            java.lang.Object r0 = r7.l0
            X.1DaP r0 = (X.C2262581DaP) r0
            boolean r0 = r0.LJIIIIZZ
            java.lang.String r5 = "1"
            if (r0 == 0) goto Lbd
            r1 = r5
        L21:
            java.lang.String r0 = "is_preload"
            r8.put(r0, r1)
            java.lang.String r2 = "req_duration"
            long r0 = r7.j4
            r8.put(r2, r0)
            java.lang.Object r0 = r7.l0
            X.1DaP r0 = (X.C2262581DaP) r0
            int r1 = r0.LJIIIZ
            java.lang.String r0 = "magic_number"
            r8.put(r0, r1)
            java.lang.Object r0 = r7.l2
            com.ss.android.ugc.aweme.feed.model.FeedItemList r0 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r0
            r6 = -1
            if (r0 == 0) goto Lbb
            int r1 = r0.getLocateFrom()
        L43:
            java.lang.String r0 = "strategy"
            r8.put(r0, r1)
            java.lang.Object r0 = r7.l2
            com.ss.android.ugc.aweme.feed.model.FeedItemList r0 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r0
            if (r0 == 0) goto Lb9
            java.util.List r0 = r0.getItems()
            if (r0 == 0) goto Lb9
            int r1 = r0.size()
        L58:
            java.lang.String r0 = "aweme_count"
            r8.put(r0, r1)
            java.lang.Object r0 = r7.l2
            com.ss.android.ugc.aweme.feed.model.FeedItemList r0 = (com.ss.android.ugc.aweme.feed.model.FeedItemList) r0
            if (r0 == 0) goto Lae
            int r0 = r0.getLocateFrom()
            if (r0 != 0) goto Lae
            java.lang.Object r0 = r7.l3
            com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel r0 = (com.ss.android.ugc.aweme.profile.tab.model.PostAwemeModel) r0
            com.ss.android.ugc.aweme.feed.model.FeedItemList r0 = r0.k
            if (r0 == 0) goto La7
            java.util.List r0 = r0.getItems()
            if (r0 == 0) goto La7
            java.lang.Object r4 = r7.l1
            X.1DaR r4 = (X.C2262601DaR) r4
            java.util.Iterator r3 = r0.iterator()
            r2 = 0
        L80:
            boolean r0 = r3.hasNext()
            if (r0 == 0) goto La1
            java.lang.Object r0 = r3.next()
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = (com.ss.android.ugc.aweme.feed.model.Aweme) r0
            java.lang.String r1 = r0.getAid()
            java.lang.String r0 = r4.LJI
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto Lb6
            java.lang.String r0 = r4.LJI
            boolean r0 = com.ss.android.ugc.aweme.utils.StringExtKt.isNotNullOrEmpty(r0)
            if (r0 == 0) goto Lb6
            r6 = r2
        La1:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r6)
            if (r1 != 0) goto La9
        La7:
            java.lang.String r1 = "-1"
        La9:
            java.lang.String r0 = "index"
            r8.put(r0, r1)
        Lae:
            java.lang.String r0 = "is_success"
            r8.put(r0, r5)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lb6:
            int r2 = r2 + 1
            goto L80
        Lb9:
            r1 = -1
            goto L58
        Lbb:
            r1 = -1
            goto L43
        Lbd:
            java.lang.String r1 = "0"
            goto L21
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS11S0400100_48.invoke$1(kotlin.jvm.internal.ALambdaS11S0400100_48, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0400100_48(C2246261CpB c2246261CpB, NotificationContent notificationContent, long j, C1745560vPr c1745560vPr, TraceLog traceLog, int i) {
        super(1);
        this.$t = i;
        this.l3 = c2246261CpB;
        this.l0 = notificationContent;
        this.j4 = j;
        this.l1 = c1745560vPr;
        this.l2 = traceLog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS11S0400100_48(PostAwemeModel postAwemeModel, C2262581DaP c2262581DaP, long j, FeedItemList feedItemList, C2262601DaR c2262601DaR, int i) {
        super(1);
        this.$t = i;
        this.l3 = postAwemeModel;
        this.l0 = c2262581DaP;
        this.j4 = j;
        this.l2 = feedItemList;
        this.l1 = c2262601DaR;
    }
}
