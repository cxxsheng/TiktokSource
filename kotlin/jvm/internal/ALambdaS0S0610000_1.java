package kotlin.jvm.internal;

import X.C1034103uK;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ug_common.capsule.PendantCapsuleView;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfNextAction;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfText;
import com.ss.android.ugc.campaign.coin.alienation.first_cycle.FirstCycleVideoExperienceAnimatorHandler;
import com.ss.android.ugc.campaign.coin.alienation.first_cycle.FirstCycleVideoExperienceUIHandler;
import com.ss.android.ugc.campaign.coin.alienation.watch_video_experience.WatchVideoExperienceUIHandler;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* loaded from: classes12.dex */
public class ALambdaS0S0610000_1 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public boolean z6;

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

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS0S0610000_1 aLambdaS0S0610000_1, Object obj) {
        String bubbleUrl;
        CoinPendantConfText bubbleSubTitle;
        if (((Boolean) obj).booleanValue()) {
            CoinPendantConfNextAction nextAction = ((CoinPendantConf) aLambdaS0S0610000_1.l4).getNextAction();
            String content = null;
            if (nextAction != null && nextAction.getBubble() != null) {
                FirstCycleVideoExperienceUIHandler firstCycleVideoExperienceUIHandler = (FirstCycleVideoExperienceUIHandler) aLambdaS0S0610000_1.l5;
                CoinPendantConfBubble bubble = nextAction.getBubble();
                if (bubble != null) {
                    bubbleUrl = bubble.getBubbleUrl();
                } else {
                    bubbleUrl = null;
                }
                firstCycleVideoExperienceUIHandler.LJIIIIZZ = bubbleUrl;
                FirstCycleVideoExperienceUIHandler firstCycleVideoExperienceUIHandler2 = (FirstCycleVideoExperienceUIHandler) aLambdaS0S0610000_1.l5;
                CoinPendantConfBubble bubble2 = nextAction.getBubble();
                if (bubble2 != null && (bubbleSubTitle = bubble2.getBubbleSubTitle()) != null) {
                    content = bubbleSubTitle.getContent();
                }
                firstCycleVideoExperienceUIHandler2.LJIIIZ = content;
                HashMap map = new HashMap();
                try {
                    Map<String, Object> logExtra = ((CoinPendantConf) aLambdaS0S0610000_1.l4).getLogExtra();
                    if (logExtra != null) {
                        for (Map.Entry<String, Object> entry : logExtra.entrySet()) {
                            if (entry.getValue() instanceof String) {
                                String key = entry.getKey();
                                Object value = entry.getValue();
                                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
                                map.put(key, (String) value);
                            } else {
                                map.put(entry.getKey(), String.valueOf(entry.getValue()));
                            }
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.ali1.first_cycle.FirstCycleVideoExperienceUIHandler$showBubbleAndCenter$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("build map event e:");
                    sb.append(th);
                    campaignLogger.e("FirstCycleVideoExperienceUIHandler", StringBuilderCache.release(sb));
                }
                map.put("content_type", "count_time_pre");
                FirstCycleVideoExperienceAnimatorHandler firstCycleVideoExperienceAnimatorHandlerLJI = ((FirstCycleVideoExperienceUIHandler) aLambdaS0S0610000_1.l5).LJI();
                View view = (View) aLambdaS0S0610000_1.l2;
                C1034103uK c1034103uK = (C1034103uK) aLambdaS0S0610000_1.l3;
                CoinPendantConf coinPendantConf = new CoinPendantConf(null, null, null, nextAction.getBubble(), ((CoinPendantConf) aLambdaS0S0610000_1.l4).getAmount(), null, ((CoinPendantConf) aLambdaS0S0610000_1.l4).getCenterText(), null, null, null, null, null, null, false, null, null, map, null, null, null, null, false, "");
                FirstCycleVideoExperienceUIHandler firstCycleVideoExperienceUIHandler3 = (FirstCycleVideoExperienceUIHandler) aLambdaS0S0610000_1.l5;
                firstCycleVideoExperienceAnimatorHandlerLJI.LJI(null, view, c1034103uK, coinPendantConf, firstCycleVideoExperienceUIHandler3.LIZJ, new ALambdaS5S0410000_1(firstCycleVideoExperienceUIHandler3, (PendantCapsuleView) aLambdaS0S0610000_1.l0, aLambdaS0S0610000_1.z6, (CoinPendantConf) aLambdaS0S0610000_1.l4, (View) aLambdaS0S0610000_1.l1, 0));
            } else {
                ((FirstCycleVideoExperienceUIHandler) aLambdaS0S0610000_1.l5).LJIIIZ((PendantCapsuleView) aLambdaS0S0610000_1.l0, aLambdaS0S0610000_1.z6, (CoinPendantConf) aLambdaS0S0610000_1.l4);
                FirstCycleVideoExperienceUIHandler firstCycleVideoExperienceUIHandler4 = (FirstCycleVideoExperienceUIHandler) aLambdaS0S0610000_1.l5;
                CoinPendantConf coinPendantConf2 = (CoinPendantConf) aLambdaS0S0610000_1.l4;
                View view2 = (View) aLambdaS0S0610000_1.l1;
                firstCycleVideoExperienceUIHandler4.getClass();
                FirstCycleVideoExperienceUIHandler.LJIILIIL(view2, coinPendantConf2);
                ((FirstCycleVideoExperienceUIHandler) aLambdaS0S0610000_1.l5).LJ();
            }
        } else {
            ((FirstCycleVideoExperienceUIHandler) aLambdaS0S0610000_1.l5).LJIIIZ((PendantCapsuleView) aLambdaS0S0610000_1.l0, aLambdaS0S0610000_1.z6, (CoinPendantConf) aLambdaS0S0610000_1.l4);
            FirstCycleVideoExperienceUIHandler firstCycleVideoExperienceUIHandler5 = (FirstCycleVideoExperienceUIHandler) aLambdaS0S0610000_1.l5;
            CoinPendantConf coinPendantConf3 = (CoinPendantConf) aLambdaS0S0610000_1.l4;
            View view3 = (View) aLambdaS0S0610000_1.l1;
            firstCycleVideoExperienceUIHandler5.getClass();
            FirstCycleVideoExperienceUIHandler.LJIILIIL(view3, coinPendantConf3);
            ((FirstCycleVideoExperienceUIHandler) aLambdaS0S0610000_1.l5).LJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS0S0610000_1 aLambdaS0S0610000_1, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            CoinPendantConfNextAction nextAction = ((CoinPendantConf) aLambdaS0S0610000_1.l4).getNextAction();
            String bubbleUrl = null;
            if (nextAction != null && nextAction.getBubble() != null) {
                WatchVideoExperienceUIHandler watchVideoExperienceUIHandler = (WatchVideoExperienceUIHandler) aLambdaS0S0610000_1.l5;
                CoinPendantConfBubble bubble = nextAction.getBubble();
                if (bubble != null) {
                    bubbleUrl = bubble.getBubbleUrl();
                }
                watchVideoExperienceUIHandler.LJIIL = bubbleUrl;
                HashMap map = new HashMap();
                try {
                    Map<String, Object> logExtra = ((CoinPendantConf) aLambdaS0S0610000_1.l4).getLogExtra();
                    if (logExtra != null) {
                        for (Map.Entry<String, Object> entry : logExtra.entrySet()) {
                            if (entry.getValue() instanceof String) {
                                String key = entry.getKey();
                                Object value = entry.getValue();
                                Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
                                map.put(key, (String) value);
                            } else {
                                map.put(entry.getKey(), String.valueOf(entry.getValue()));
                            }
                        }
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.cam.coi.ali1.watch_video_experience.WatchVideoExperienceUIHandler$showBubbleAndCenter$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("build map event e:");
                    sb.append(th);
                    campaignLogger.e("WatchVideoExperienceUIHandler", StringBuilderCache.release(sb));
                }
                map.put("content_type", "count_time_pre");
                ((WatchVideoExperienceUIHandler) aLambdaS0S0610000_1.l5).LJII().LJII((View) aLambdaS0S0610000_1.l2, (C1034103uK) aLambdaS0S0610000_1.l3, new CoinPendantConf(null, null, null, nextAction.getBubble(), ((CoinPendantConf) aLambdaS0S0610000_1.l4).getAmount(), null, ((CoinPendantConf) aLambdaS0S0610000_1.l4).getCenterText(), null, null, null, null, null, null, false, null, null, map, null, null, null, null, false, ""), new ALambdaS5S0410000_1((WatchVideoExperienceUIHandler) aLambdaS0S0610000_1.l5, (PendantCapsuleView) aLambdaS0S0610000_1.l0, aLambdaS0S0610000_1.z6, (CoinPendantConf) aLambdaS0S0610000_1.l4, (View) aLambdaS0S0610000_1.l1, 1));
            } else {
                ((WatchVideoExperienceUIHandler) aLambdaS0S0610000_1.l5).LJIIIZ((PendantCapsuleView) aLambdaS0S0610000_1.l0, aLambdaS0S0610000_1.z6, (CoinPendantConf) aLambdaS0S0610000_1.l4);
                ((WatchVideoExperienceUIHandler) aLambdaS0S0610000_1.l5).LJIIL((View) aLambdaS0S0610000_1.l1);
                ((WatchVideoExperienceUIHandler) aLambdaS0S0610000_1.l5).LJ(true);
            }
        } else {
            ((WatchVideoExperienceUIHandler) aLambdaS0S0610000_1.l5).LJIIIZ((PendantCapsuleView) aLambdaS0S0610000_1.l0, aLambdaS0S0610000_1.z6, (CoinPendantConf) aLambdaS0S0610000_1.l4);
            ((WatchVideoExperienceUIHandler) aLambdaS0S0610000_1.l5).LJIIL((View) aLambdaS0S0610000_1.l1);
            ((WatchVideoExperienceUIHandler) aLambdaS0S0610000_1.l5).LJ(true);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0610000_1(CoinPendantConf coinPendantConf, WatchVideoExperienceUIHandler watchVideoExperienceUIHandler, View view, C1034103uK c1034103uK, PendantCapsuleView pendantCapsuleView, boolean z, View view2, int i) {
        super(1);
        this.$t = i;
        this.l4 = coinPendantConf;
        this.l5 = watchVideoExperienceUIHandler;
        this.l2 = view;
        this.l3 = c1034103uK;
        this.l0 = pendantCapsuleView;
        this.z6 = z;
        this.l1 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS0S0610000_1(CoinPendantConf coinPendantConf, FirstCycleVideoExperienceUIHandler firstCycleVideoExperienceUIHandler, View view, C1034103uK c1034103uK, PendantCapsuleView pendantCapsuleView, boolean z, View view2, int i) {
        super(1);
        this.$t = i;
        this.l4 = coinPendantConf;
        this.l5 = firstCycleVideoExperienceUIHandler;
        this.l2 = view;
        this.l3 = c1034103uK;
        this.l0 = pendantCapsuleView;
        this.z6 = z;
        this.l1 = view2;
    }
}
