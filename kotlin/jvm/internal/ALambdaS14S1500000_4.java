package kotlin.jvm.internal;

import X.C083V;
import X.C08E3;
import X.C1972707hK;
import X.C21629519e6;
import X.C882420Ycn;
import X.InterfaceC1659530tB6;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.adapter.FeedRecallHelper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.ugc.aweme.VideoSafetyControl;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Ref;

/* loaded from: classes45.dex */
public class ALambdaS14S1500000_4 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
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
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS14S1500000_4 aLambdaS14S1500000_4) {
        String aid;
        String requestId;
        int awemeType;
        boolean zIsAd;
        boolean zIsLive;
        FeedRecallHelper feedRecallHelper = FeedRecallHelper.LIZ;
        String str = (String) ((Ref.ObjectRef) aLambdaS14S1500000_4.l3).element;
        feedRecallHelper.getClass();
        FeedRecallHelper.LJIIIIZZ(str);
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme aweme = (Aweme) aLambdaS14S1500000_4.l5;
        String imprId = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("type", "recall");
        int i = -1;
        eventMapBuilderNewBuilder.appendParam("delete_result", -1);
        eventMapBuilderNewBuilder.appendParam("enter_from", aLambdaS14S1500000_4.s0);
        Aweme aweme2 = (Aweme) aLambdaS14S1500000_4.l1;
        if (aweme2 != null && aweme2.videoSafetyCheckControl != null) {
            VideoSafetyControl videoSafetyControl = aweme2.videoSafetyCheckControl;
            Intrinsics.checkNotNull(videoSafetyControl);
            i = videoSafetyControl.potentialRiskLevel;
        }
        eventMapBuilderNewBuilder.appendParam("risk_level", i);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        Aweme aweme3 = (Aweme) aLambdaS14S1500000_4.l1;
        if (aweme3 != null) {
            requestId = aweme3.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        Aweme aweme4 = (Aweme) aLambdaS14S1500000_4.l5;
        int iIsFromFamiliarCache = 0;
        if (aweme4 != null) {
            awemeType = aweme4.getAwemeType();
        } else {
            awemeType = 0;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
        Aweme aweme5 = (Aweme) aLambdaS14S1500000_4.l5;
        if (aweme5 != null) {
            zIsAd = aweme5.isAd();
        } else {
            zIsAd = false;
        }
        eventMapBuilderNewBuilder.appendParam("is_ad", Boolean.valueOf(zIsAd));
        Aweme aweme6 = (Aweme) aLambdaS14S1500000_4.l5;
        if (aweme6 != null) {
            zIsLive = aweme6.isLive();
        } else {
            zIsLive = false;
        }
        eventMapBuilderNewBuilder.appendParam("is_live", Boolean.valueOf(zIsLive));
        eventMapBuilderNewBuilder.appendParam("is_story", Boolean.valueOf(C21629519e6.LJJLIIIJLJLI((Aweme) aLambdaS14S1500000_4.l5)));
        Aweme aweme7 = (Aweme) aLambdaS14S1500000_4.l1;
        if (aweme7 != null) {
            iIsFromFamiliarCache = aweme7.isFromFamiliarCache();
        }
        eventMapBuilderNewBuilder.appendParam("familiar_cache_type", iIsFromFamiliarCache);
        eventMapBuilderNewBuilder.appendParam("dyq_live", ((Ref.LongRef) aLambdaS14S1500000_4.l2).element);
        LogPbBean logPbBeanLIZ = ((C08E3) aLambdaS14S1500000_4.l4).LIZ();
        if (logPbBeanLIZ != null) {
            imprId = logPbBeanLIZ.getImprId();
        }
        eventMapBuilderNewBuilder.appendParam("log_id", imprId);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("safety_check_recall", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.helper.SafetyControlManager", "com.ss.android.ugc.aweme.feed.helper.SafetyControlManager$videoPlaySafetyCheck$1$onNeedRecallAid$1", "invoke", "()V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS14S1500000_4 aLambdaS14S1500000_4) {
        String aid;
        int i;
        String requestId;
        int awemeType;
        boolean zIsAd;
        boolean zIsLive;
        C083V c083vLJIIJ = ((InterfaceC1659530tB6) aLambdaS14S1500000_4.l2).feedDataContext().LJIIJ((String) ((Ref.ObjectRef) aLambdaS14S1500000_4.l3).element, "none");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        Aweme aweme = (Aweme) aLambdaS14S1500000_4.l5;
        String imprId = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        eventMapBuilderNewBuilder.appendParam("group_id", aid);
        eventMapBuilderNewBuilder.appendParam("type", "delete");
        int i2 = -1;
        if (c083vLJIIJ != null) {
            i = c083vLJIIJ.LIZJ;
        } else {
            i = -1;
        }
        eventMapBuilderNewBuilder.appendParam("delete_result", i);
        eventMapBuilderNewBuilder.appendParam("enter_from", aLambdaS14S1500000_4.s0);
        Aweme aweme2 = (Aweme) aLambdaS14S1500000_4.l1;
        if (aweme2 != null && aweme2.videoSafetyCheckControl != null) {
            VideoSafetyControl videoSafetyControl = aweme2.videoSafetyCheckControl;
            Intrinsics.checkNotNull(videoSafetyControl);
            i2 = videoSafetyControl.potentialRiskLevel;
        }
        eventMapBuilderNewBuilder.appendParam("risk_level", i2);
        C882420Ycn c882420Ycn = C1972707hK.LIZ;
        Aweme aweme3 = (Aweme) aLambdaS14S1500000_4.l1;
        if (aweme3 != null) {
            requestId = aweme3.getRequestId();
        } else {
            requestId = null;
        }
        eventMapBuilderNewBuilder.appendParam("log_pb", c882420Ycn.LIZIZ(requestId));
        Aweme aweme4 = (Aweme) aLambdaS14S1500000_4.l5;
        int iIsFromFamiliarCache = 0;
        if (aweme4 != null) {
            awemeType = aweme4.getAwemeType();
        } else {
            awemeType = 0;
        }
        eventMapBuilderNewBuilder.appendParam("aweme_type", awemeType);
        Aweme aweme5 = (Aweme) aLambdaS14S1500000_4.l5;
        if (aweme5 != null) {
            zIsAd = aweme5.isAd();
        } else {
            zIsAd = false;
        }
        eventMapBuilderNewBuilder.appendParam("is_ad", Boolean.valueOf(zIsAd));
        Aweme aweme6 = (Aweme) aLambdaS14S1500000_4.l5;
        if (aweme6 != null) {
            zIsLive = aweme6.isLive();
        } else {
            zIsLive = false;
        }
        eventMapBuilderNewBuilder.appendParam("is_live", Boolean.valueOf(zIsLive));
        LogPbBean logPbBeanLIZ = ((C08E3) aLambdaS14S1500000_4.l4).LIZ();
        if (logPbBeanLIZ != null) {
            imprId = logPbBeanLIZ.getImprId();
        }
        eventMapBuilderNewBuilder.appendParam("logid", imprId);
        eventMapBuilderNewBuilder.appendParam("is_story", Boolean.valueOf(C21629519e6.LJJLIIIJLJLI((Aweme) aLambdaS14S1500000_4.l5)));
        Aweme aweme7 = (Aweme) aLambdaS14S1500000_4.l1;
        if (aweme7 != null) {
            iIsFromFamiliarCache = aweme7.isFromFamiliarCache();
        }
        eventMapBuilderNewBuilder.appendParam("familiar_cache_type", iIsFromFamiliarCache);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("safety_check_recall", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.helper.SafetyControlManager", "com.ss.android.ugc.aweme.feed.helper.SafetyControlManager$videoPlaySafetyCheck$2$onNeedRecallAid$2", "invoke", "()V", "0");
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS14S1500000_4(Ref.ObjectRef objectRef, Ref.ObjectRef<String> objectRef2, Aweme aweme, String str, Aweme aweme2, Ref.LongRef longRef, C08E3 c08e3) {
        super(0);
        this.$t = c08e3;
        this.l3 = objectRef;
        this.l5 = objectRef2;
        this.s0 = aweme;
        this.l1 = str;
        this.l2 = aweme2;
        this.l4 = longRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS14S1500000_4(InterfaceC1659530tB6 interfaceC1659530tB6, InterfaceC1659530tB6 interfaceC1659530tB62, Ref.ObjectRef<String> objectRef, Aweme aweme, String str, Aweme aweme2, C08E3 c08e3) {
        super(0);
        this.$t = c08e3;
        this.l2 = interfaceC1659530tB6;
        this.l3 = interfaceC1659530tB62;
        this.l5 = objectRef;
        this.s0 = aweme;
        this.l1 = str;
        this.l4 = aweme2;
    }
}
