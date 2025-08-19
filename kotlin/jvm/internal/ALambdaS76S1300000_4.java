package kotlin.jvm.internal;

import X.C08E3;
import X.C1972707hK;
import X.C21629519e6;
import X.C882420Ycn;
import android.text.TextUtils;
import com.bytedance.android.livesdk.interactivity.service.textrender.utils.UserDslBadgeUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.ugc.aweme.VideoSafetyControl;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;

/* loaded from: classes45.dex */
public class ALambdaS76S1300000_4 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public String s0;

    @Override // kotlin.jvm.functions.Function0
    public /* bridge */ /* synthetic */ Object invoke() {
        switch (this.$t) {
            case 0:
                return invoke$0(this);
            case 1:
                return invoke$1(this);
            default:
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList] */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS76S1300000_4 aLambdaS76S1300000_4) {
        ?? EmptyList;
        StringBuilder sb = new StringBuilder();
        sb.append(aLambdaS76S1300000_4.s0);
        sb.append(" rule match success:\nappIdRule: ");
        sb.append(UserDslBadgeUtils.LJII((List) aLambdaS76S1300000_4.l2));
        sb.append(", appId: ");
        sb.append(UserDslBadgeUtils.LIZIZ());
        sb.append("\nversionRule: ");
        sb.append(UserDslBadgeUtils.LJII((List) aLambdaS76S1300000_4.l3));
        sb.append(", version: ");
        sb.append(UserDslBadgeUtils.LIZJ());
        sb.append("\nabParams: [");
        Map map = (Map) aLambdaS76S1300000_4.l1;
        if (map != null) {
            EmptyList = new ArrayList(map.size());
            for (Map.Entry entry : map.entrySet()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((String) entry.getKey());
                sb2.append(": (need: ");
                sb2.append((String) entry.getValue());
                sb2.append(", local: ");
                sb2.append(UserDslBadgeUtils.LJFF((String) entry.getKey()));
                sb2.append(')');
                EmptyList.add(StringBuilderCache.release(sb2));
            }
        } else {
            EmptyList = CollectionsKt__CollectionsKt.emptyList();
        }
        sb.append(TextUtils.join("\n", (Iterable) EmptyList));
        sb.append(']');
        return sb.toString();
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS76S1300000_4 aLambdaS76S1300000_4) {
        String aid;
        String aid2;
        String requestId;
        int awemeType;
        boolean zIsAd;
        boolean zIsLive;
        FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
        Aweme aweme = (Aweme) aLambdaS76S1300000_4.l3;
        String imprId = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        feedRecallHelper.getClass();
        FeedRecallHelper.LJIIIIZZ(aid);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme aweme2 = (Aweme) aLambdaS76S1300000_4.l3;
        if (aweme2 != null) {
            aid2 = aweme2.getAid();
        } else {
            aid2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid2);
        eventMapBuilderNewBuilder.appendParam("type", "recall");
        int i = -1;
        eventMapBuilderNewBuilder.appendParam("delete_result", -1);
        eventMapBuilderNewBuilder.appendParam("enter_from", aLambdaS76S1300000_4.s0);
        Aweme aweme3 = (Aweme) aLambdaS76S1300000_4.l1;
        if (aweme3 != null && aweme3.videoSafetyCheckControl != null) {
            VideoSafetyControl videoSafetyControl = aweme3.videoSafetyCheckControl;
            Intrinsics.checkNotNull(videoSafetyControl);
            i = videoSafetyControl.potentialRiskLevel;
        }
        eventMapBuilderNewBuilder.appendParam("risk_level", i);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        Aweme aweme4 = (Aweme) aLambdaS76S1300000_4.l1;
        if (aweme4 != null) {
            requestId = aweme4.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        Aweme aweme5 = (Aweme) aLambdaS76S1300000_4.l3;
        int iIsFromFamiliarCache = 0;
        if (aweme5 != null) {
            awemeType = aweme5.getAwemeType();
        } else {
            awemeType = 0;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
        Aweme aweme6 = (Aweme) aLambdaS76S1300000_4.l3;
        if (aweme6 != null) {
            zIsAd = aweme6.isAd();
        } else {
            zIsAd = false;
        }
        eventMapBuilderNewBuilder.appendParam("is_ad", Boolean.valueOf(zIsAd));
        Aweme aweme7 = (Aweme) aLambdaS76S1300000_4.l3;
        if (aweme7 != null) {
            zIsLive = aweme7.isLive();
        } else {
            zIsLive = false;
        }
        eventMapBuilderNewBuilder.appendParam("is_live", Boolean.valueOf(zIsLive));
        eventMapBuilderNewBuilder.appendParam("is_story", Boolean.valueOf(C21629519e6.LJJLIIIJLJLI((Aweme) aLambdaS76S1300000_4.l3)));
        Aweme aweme8 = (Aweme) aLambdaS76S1300000_4.l1;
        if (aweme8 != null) {
            iIsFromFamiliarCache = aweme8.isFromFamiliarCache();
        }
        eventMapBuilderNewBuilder.appendParam("familiar_cache_type", iIsFromFamiliarCache);
        LogPbBean logPbBeanLIZ = ((C08E3) aLambdaS76S1300000_4.l2).LIZ();
        if (logPbBeanLIZ != null) {
            imprId = logPbBeanLIZ.getImprId();
        }
        eventMapBuilderNewBuilder.appendParam("logid", imprId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("safety_check_recall", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.helper.SafetyControlManager", "com.ss.android.ugc.aweme.feed.helper.SafetyControlManager$videoPlaySafetyCheck$2$onNeedRecallAid$1", "invoke", "()V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS76S1300000_4(Aweme aweme, String str, Aweme aweme2, C08E3 c08e3, int i) {
        super(0);
        this.$t = i;
        this.l3 = aweme;
        this.s0 = str;
        this.l1 = aweme2;
        this.l2 = c08e3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS76S1300000_4(String str, String str2, List<Long> list, List<Long> list2, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.s0 = str;
        this.l2 = str2;
        this.l3 = list;
        this.l1 = list2;
    }
}
