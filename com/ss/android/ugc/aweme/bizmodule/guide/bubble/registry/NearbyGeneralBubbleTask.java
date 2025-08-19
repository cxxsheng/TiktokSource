package com.ss.android.ugc.aweme.bizmodule.guide.bubble.registry;

import X.C01YG;
import X.C1004420c8T;
import X.C1005410cA4;
import X.C112J;
import X.C2401111IsM;
import X.C412170FzA;
import X.C835710Wje;
import X.RunnableC1005400cA3;
import Y.AConsumerS110S0100000_23;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import com.bytedance.android.livesdk.chatroom.room.preload.ILiveSplitEnterRoomUtils;
import com.bytedance.ies.bullet.prefetchv2.PrefetchConfigKt;
import com.bytedance.locallife.aweme.groupon.basicmodule.bytesync.msgupload.api.PoiCollectPollingApi;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBubbleStructBaseTask;
import com.ss.android.ugc.aweme.collect.util.PollingServiceImpl;
import com.ss.android.ugc.aweme.feed.struct.BubbleAutoRefreshFeedInfo;
import com.ss.android.ugc.aweme.homepage.api.data.BubbleDotOnShowAction;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleOnShowAction;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStruct;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralBubbleStyle;
import com.ss.android.ugc.aweme.homepage.api.data.NearbyGeneralDotStyle;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.GuideSceneInfo;
import com.ss.ugc.aweme.NearbyBubbleStruct;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS907S0100000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;
import org.json.JSONObject;

/* loaded from: classes17.dex */
public final class NearbyGeneralBubbleTask extends NearbyBubbleStructBaseTask {
    public static final /* synthetic */ int g = 0;
    public NearbyGeneralBubbleStruct f;

    @Override // com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBubbleStructBaseTask
    public final int LJIILL() {
        return 8;
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBubbleStructBaseTask, com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBaseBubbleTask
    public final void LJIIL(C112J context) {
        BubbleDotOnShowAction onShowAction;
        String actionApiUrl;
        int iIntValue;
        Intrinsics.checkNotNullParameter(context, "context");
        super.LJIIL(context);
        C2401111IsM c2401111IsM = C2401111IsM.LIZIZ;
        c2401111IsM.LJJ(LJIIIZ(), LJII(), new BubbleAutoRefreshFeedInfo(LJII(), false, -1L));
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = this.f;
        if (nearbyGeneralBubbleStruct != null && (onShowAction = nearbyGeneralBubbleStruct.getOnShowAction()) != null && (actionApiUrl = onShowAction.getActionApiUrl()) != null && actionApiUrl.length() != 0 && onShowAction.getActionType() == NearbyGeneralBubbleOnShowAction.ACTION_POLLING.getValue()) {
            long pollingInterval = c2401111IsM.getPollingInterval();
            int iCoerceAtLeast = RangesKt___RangesKt.coerceAtLeast(onShowAction.getPollingInterval(), 0);
            if (iCoerceAtLeast > 0) {
                pollingInterval = iCoerceAtLeast;
            }
            if (pollingInterval > 0) {
                String bubbleId = nearbyGeneralBubbleStruct.getBubbleId();
                if (bubbleId == null) {
                    bubbleId = "";
                }
                Integer pollingLimit = onShowAction.getPollingLimit();
                if (pollingLimit != null) {
                    iIntValue = pollingLimit.intValue();
                } else {
                    iIntValue = 1000;
                }
                Companion.LIZ(new C1005410cA4(bubbleId, pollingInterval, Integer.valueOf(iIntValue), true), nearbyGeneralBubbleStruct);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.bizmodule.guide.bubble.base.NearbyBubbleStructBaseTask
    public final boolean LJIJ(FragmentActivity activity) {
        int value;
        String dotText;
        int i;
        Intrinsics.checkNotNullParameter(activity, "activity");
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct = ((C1004420c8T) ViewModelProviders.of(activity).get(C1004420c8T.class)).g;
        this.f = nearbyGeneralBubbleStruct;
        NearbyBubbleStruct nearbyBubbleStruct = null;
        Integer dotStyle = null;
        if (nearbyGeneralBubbleStruct != null) {
            NearbyBubbleStruct nearbyBubbleStruct2 = new NearbyBubbleStruct();
            nearbyBubbleStruct2.nearbyTabBubbleText = nearbyGeneralBubbleStruct.getBubbleText();
            nearbyBubbleStruct2.nearbyTabBubbleType = nearbyGeneralBubbleStruct.getType();
            Integer style = nearbyGeneralBubbleStruct.getStyle();
            if (style != null) {
                value = style.intValue();
            } else {
                value = NearbyGeneralBubbleStyle.STYLE_DEFAULT.getValue();
            }
            nearbyBubbleStruct2.style = value;
            NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct2 = this.f;
            nearbyBubbleStruct2.nearbyGeneralBubbleStruct = nearbyGeneralBubbleStruct2;
            if (nearbyGeneralBubbleStruct2 != null) {
                dotText = nearbyGeneralBubbleStruct2.getDotText();
            } else {
                dotText = null;
            }
            nearbyBubbleStruct2.dotText = dotText;
            NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct3 = this.f;
            if (nearbyGeneralBubbleStruct3 != null) {
                dotStyle = nearbyGeneralBubbleStruct3.getDotStyle();
            }
            int value2 = NearbyGeneralDotStyle.STYLE_COUNT.getValue();
            if (dotStyle != null && dotStyle.intValue() == value2) {
                i = 1;
            } else {
                int value3 = NearbyGeneralDotStyle.STYLE_TEXT.getValue();
                if (dotStyle != null && dotStyle.intValue() == value3) {
                    i = 2;
                } else {
                    i = 0;
                }
            }
            nearbyBubbleStruct2.dotStyle = i;
            nearbyBubbleStruct = nearbyBubbleStruct2;
        }
        this.d = nearbyBubbleStruct;
        NearbyGeneralBubbleStruct nearbyGeneralBubbleStruct4 = this.f;
        if (nearbyGeneralBubbleStruct4 != null) {
            new GuideSceneInfo();
            nearbyGeneralBubbleStruct4.getFeedGidInfo();
            nearbyGeneralBubbleStruct4.getDiamondTransInfo();
        }
        if (this.d != null) {
            return true;
        }
        return false;
    }

    public static final class Companion {
        public static void LIZ(C1005410cA4 taskConfig, final NearbyGeneralBubbleStruct generalBubble) {
            String actionParam;
            BubbleDotOnShowAction onShowAction;
            String actionApiUrl;
            Intrinsics.checkNotNullParameter(taskConfig, "taskConfig");
            Intrinsics.checkNotNullParameter(generalBubble, "generalBubble");
            BubbleDotOnShowAction onShowAction2 = generalBubble.getOnShowAction();
            if (onShowAction2 != null && (actionParam = onShowAction2.getActionParam()) != null && actionParam.length() != 0 && (onShowAction = generalBubble.getOnShowAction()) != null && (actionApiUrl = onShowAction.getActionApiUrl()) != null && actionApiUrl.length() != 0) {
                PollingServiceImpl.LIZJ().LIZIZ(new RunnableC1005400cA3(taskConfig) { // from class: com.ss.android.ugc.aweme.bizmodule.guide.bubble.registry.NearbyGeneralBubbleTask$Companion$createPollingTask$pollingTask$1
                    public CallbackRunnable _d_p;
                    public final Function1<C01YG, Unit> b = new ALambdaS907S0100000_23(this, 297);

                    @Override // X.RunnableC1005400cA3
                    public final void LIZ() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("polling task[");
                        sb.append(this.a.LIZLLL());
                        sb.append("] cancelled [reason:");
                        sb.append("manually cancelled");
                        sb.append(']');
                        C835710Wje.LIZ(StringBuilderCache.release(sb));
                    }

                    @Override // X.RunnableC1005400cA3, java.lang.Runnable
                    public final void run() {
                        String actionApiUrl2;
                        String actionParam2;
                        C835710Wje.LIZ("running polling task");
                        BubbleDotOnShowAction onShowAction3 = generalBubble.getOnShowAction();
                        JSONObject jSONObjectOrNull = null;
                        if (onShowAction3 == null || (actionApiUrl2 = onShowAction3.getActionApiUrl()) == null) {
                            actionApiUrl2 = "";
                        }
                        BubbleDotOnShowAction onShowAction4 = generalBubble.getOnShowAction();
                        if (onShowAction4 != null && (actionParam2 = onShowAction4.getActionParam()) != null) {
                            jSONObjectOrNull = ILiveSplitEnterRoomUtils.Utils.INSTANCE.toJSONObjectOrNull(actionParam2);
                        }
                        Map<String, String> actionParam3 = PrefetchConfigKt.toStringMap(jSONObjectOrNull);
                        Function1<C01YG, Unit> callback = this.b;
                        Intrinsics.checkNotNullParameter(actionParam3, "actionParam");
                        Intrinsics.checkNotNullParameter(callback, "callback");
                        if (actionApiUrl2.length() != 0 && !actionParam3.isEmpty()) {
                            PoiCollectPollingApi.LIZ.getClass();
                            C412170FzA.LIZ().requestCollectPolling(actionApiUrl2, actionParam3).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS110S0100000_23((Function1) new ALambdaS907S0100000_23(callback, (Function1<Object, ? extends Object>) 298), 40), new AConsumerS110S0100000_23((Function1) AFLambdaS356S0000000_4.get$arr$(189), 40));
                        }
                    }
                }, false);
            } else {
                C835710Wje.LIZ("createPollingTask failed! actionParam or actionApiUrl is null");
            }
        }
    }
}
