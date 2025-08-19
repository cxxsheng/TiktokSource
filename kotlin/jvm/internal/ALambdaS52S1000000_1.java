package kotlin.jvm.internal;

import X.C01O7;
import X.C01O8;
import X.C950080aip;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.photos.detail.flow.event.PlayStateEvent;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.feed.bean.FamiliarFeed;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.coin.alienation.crowd_incentive.service.CrowdIncentiveService;
import com.ss.android.ugc.campaign.coin.task.AssistantGuideResponse;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes12.dex */
public class ALambdaS52S1000000_1 extends Lambda implements Function1 {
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS52S1000000_1 aLambdaS52S1000000_1, Object obj) {
        ((Number) obj).floatValue();
        return aLambdaS52S1000000_1.s0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS52S1000000_1(String str, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS52S1000000_1 aLambdaS52S1000000_1, Object obj) {
        TextView textView = (TextView) obj;
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setText(aLambdaS52S1000000_1.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS52S1000000_1 aLambdaS52S1000000_1, Object obj) {
        Pair it = (Pair) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.getFirst(), aLambdaS52S1000000_1.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS52S1000000_1 aLambdaS52S1000000_1, Object obj) {
        PlayStateEvent it = (PlayStateEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.LIZ, aLambdaS52S1000000_1.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS52S1000000_1 aLambdaS52S1000000_1, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.valueOf(Intrinsics.areEqual(aLambdaS52S1000000_1.s0, ProfileManager.VERSION));
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS52S1000000_1 aLambdaS52S1000000_1, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.valueOf(Intrinsics.areEqual(aLambdaS52S1000000_1.s0, ProfileManager.VERSION));
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS52S1000000_1 aLambdaS52S1000000_1, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.valueOf(Intrinsics.areEqual(aLambdaS52S1000000_1.s0, ProfileManager.VERSION));
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS52S1000000_1 aLambdaS52S1000000_1, Object obj) {
        ((Boolean) obj).booleanValue();
        return Boolean.valueOf(Intrinsics.areEqual(aLambdaS52S1000000_1.s0, ProfileManager.VERSION));
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS52S1000000_1 aLambdaS52S1000000_1, Object obj) {
        ((Number) obj).intValue();
        String str = aLambdaS52S1000000_1.s0;
        Intrinsics.checkNotNull(str);
        return Integer.valueOf(C950080aip.LIZ(str));
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS52S1000000_1 aLambdaS52S1000000_1, Object obj) {
        ((Number) obj).intValue();
        String str = aLambdaS52S1000000_1.s0;
        Intrinsics.checkNotNull(str);
        return Integer.valueOf(C950080aip.LIZ(str));
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS52S1000000_1 aLambdaS52S1000000_1, Object obj) {
        PlayStateEvent it = (PlayStateEvent) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.LIZ, aLambdaS52S1000000_1.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS52S1000000_1 aLambdaS52S1000000_1, Object obj) {
        Comment it = (Comment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.getCid(), aLambdaS52S1000000_1.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS52S1000000_1 aLambdaS52S1000000_1, Object obj) {
        Comment it = (Comment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it.getCid(), aLambdaS52S1000000_1.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS52S1000000_1 aLambdaS52S1000000_1, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        return Boolean.valueOf(Intrinsics.areEqual(it, aLambdaS52S1000000_1.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS52S1000000_1 aLambdaS52S1000000_1, Object obj) {
        String aid;
        FamiliarFeed it = (FamiliarFeed) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.getAweme();
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        return Boolean.valueOf(!Intrinsics.areEqual(aid, aLambdaS52S1000000_1.s0));
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS52S1000000_1 aLambdaS52S1000000_1, Object obj) {
        int width;
        SmartImageView smartImageView = (SmartImageView) obj;
        LightenImageRequestBuilder lightenImageRequestBuilderLIZJ = Lighten.LIZJ(Uri.parse(aLambdaS52S1000000_1.s0));
        lightenImageRequestBuilderLIZJ.into(smartImageView);
        int height = 0;
        if (smartImageView != null) {
            width = smartImageView.getWidth();
            height = smartImageView.getHeight();
        } else {
            width = 0;
        }
        lightenImageRequestBuilderLIZJ.resize(width, height);
        lightenImageRequestBuilderLIZJ.callerId("RelevantLiveTitleView");
        lightenImageRequestBuilderLIZJ.display();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS52S1000000_1 aLambdaS52S1000000_1, Object obj) throws JSONException {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("search_id", aLambdaS52S1000000_1.s0);
        jSONObject.put("status", "0");
        EventCenter.enqueueEvent(new Event("search_ai_audio_sdk_change_status", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS52S1000000_1 aLambdaS52S1000000_1, Object obj) throws JSONException {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("search_id", aLambdaS52S1000000_1.s0);
        jSONObject.put("status", ProfileManager.VERSION);
        EventCenter.enqueueEvent(new Event("search_ai_audio_sdk_change_status", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS52S1000000_1 aLambdaS52S1000000_1, Object obj) {
        boolean zLIZIZ = ((C01O8) obj).LIZIZ();
        if (zLIZIZ) {
            CoinPendantConf coinPendantConf = CrowdIncentiveService.LIZ;
            CrowdIncentiveService.LJ = true;
        }
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("crowdTaskExit enterType:");
        sb.append(aLambdaS52S1000000_1.s0);
        sb.append(" success:");
        sb.append(zLIZIZ);
        campaignLogger.i("CrowdIncentiveService", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS52S1000000_1 aLambdaS52S1000000_1, Object obj) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("crowdTaskExit enterType:");
        sb.append(aLambdaS52S1000000_1.s0);
        sb.append(" fail:");
        sb.append((Throwable) obj);
        campaignLogger.e("CrowdIncentiveService", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS52S1000000_1 aLambdaS52S1000000_1, Object obj) {
        boolean zLIZIZ = ((C01O7) obj).LIZIZ();
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportCrowdToRed enterType:");
        sb.append(aLambdaS52S1000000_1.s0);
        sb.append(" success:");
        sb.append(zLIZIZ);
        campaignLogger.i("CrowdIncentiveService", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS52S1000000_1 aLambdaS52S1000000_1, Object obj) {
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportCrowdToRed enterType:");
        sb.append(aLambdaS52S1000000_1.s0);
        sb.append(" fail:");
        sb.append((Throwable) obj);
        campaignLogger.e("CrowdIncentiveService", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS52S1000000_1 aLambdaS52S1000000_1, Object obj) {
        Map<String, Object> mapEmptyMap;
        AssistantGuideResponse it = (AssistantGuideResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("trigger_guide_type", aLambdaS52S1000000_1.s0);
        CoinPendantConf data = it.getData();
        if (data == null || (mapEmptyMap = data.getLogExtra()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        linkedHashMap.putAll(mapEmptyMap);
        CoinPendantConf data2 = it.getData();
        if (data2 != null) {
            data2.setLogExtra(linkedHashMap);
        }
        return it;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS52S1000000_1 aLambdaS52S1000000_1, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("reportAwemeRead aweme/stats fail as ");
        sb.append((Throwable) obj);
        sb.append(", aid = ");
        sb.append(aLambdaS52S1000000_1.s0);
        ALog.i("MomentNotesReadPresenter", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS52S1000000_1 aLambdaS52S1000000_1, Object obj) {
        String authorUid;
        boolean z;
        FamiliarFeed it = (FamiliarFeed) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        Aweme aweme = it.getAweme();
        if (aweme != null) {
            authorUid = aweme.getAuthorUid();
        } else {
            authorUid = null;
        }
        if (Intrinsics.areEqual(authorUid, aLambdaS52S1000000_1.s0) && !RelationService.INSTANCE.isRecUserBigCard(it.getAweme())) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }
}
