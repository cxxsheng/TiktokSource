package kotlin.jvm.internal;

import X.C03AO;
import X.C0BO1;
import X.C0ZYG;
import X.C1673830tYA;
import X.C905660ZYb;
import X.C909480ZfL;
import X.C909520ZfP;
import X.C909700Zfh;
import X.C909730Zfk;
import X.C909920Zg3;
import X.C921600Zyt;
import X.C947730af2;
import X.C947740af3;
import X.C947920afL;
import X.C948440agB;
import X.C948730age;
import X.C948740agf;
import X.C948820agn;
import X.C948900agv;
import X.C948920agx;
import X.C949160ahL;
import X.C949280ahX;
import X.C950220aj3;
import X.C950240aj5;
import X.C950340ajF;
import X.C950360ajH;
import X.C950390ajK;
import X.C951700alR;
import X.InterfaceC500170Jci;
import X.InterfaceC912780Zkf;
import X.InterfaceC944300aZV;
import X.InterfaceC944310aZW;
import Y.AConsumerS109S0100000_22;
import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.annie.api.bridge.IJSBridgeManager;
import com.bytedance.android.dynamic.ComponentsAnnounceAnnounceAnchorCardKt;
import com.bytedance.android.dynamic.ComponentsAnnounceAnnounceUserCardKt;
import com.bytedance.android.dynamic.ComponentsVideoCardIndexKt;
import com.bytedance.android.dynamic.model.HTSLiveHistoryPrecipitationDetail;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.impl.service.FeatureManager;
import com.bytedance.android.livesdk.feedback.condition.observer.BaseFeedbackConditionObserver;
import com.bytedance.android.livesdk.feedback.condition.trigger.base.TriggerId;
import com.bytedance.android.livesdk.feedback.service.RoomLightFeedbackConfig;
import com.bytedance.android.livesdk.message.model.FeedbackActionMessage;
import com.bytedance.android.livesdk.message.model.FeedbackCardMessage;
import com.bytedance.android.livesdk.player.Event;
import com.bytedance.android.livesdk.player.PlayerStateMachine;
import com.bytedance.android.livesdk.player.State;
import com.bytedance.android.livesdkapi.depend.model.live.MetricTrackerData;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewEtData;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.enterparam.PreviewEtDataManager;
import com.bytedance.android.livesdkapi.paramtransfer.model.RoomBundleParams;
import com.bytedance.android.livesdkapi.paramtransfer.produce.BaseRoomParamsProducer;
import com.bytedance.android.livesdkapi.paramtransfer.produce.RoomParamsProduceManager;
import com.bytedance.android.livesdkapi.paramtransfer.utils.BusinessParamsType;
import com.bytedance.android.livesdkapi.paramtransfer.utils.RoomParamTransferUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.locallife.host.search.Word;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.pitaya.api.bean.PTYCvMat;
import com.relax.relaxframework.RelaxFrameworkKt;
import com.relax.relaxframework.RelaxInstance;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceConfig;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.ad.feed.egg.FeedCNYLikeEggComponent;
import com.ss.android.ugc.aweme.commercialize.bottombar.AdFeedBottomBarComponent;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.discover.model.suggest.SuggestWordResponse;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.adapter.playable.InteractivePlayableVideoViewHolder;
import com.ss.android.ugc.aweme.feed.adapter.playable.PlayableVideoViewHolder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.Extra;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.im.sdk.feed.familiar.greet.view.AbsFeedIMGreetPagerView;
import com.ss.android.ugc.aweme.live.cache.LiveCachePoolHelper;
import com.ss.android.ugc.aweme.live.feedpage.LiveFeedHelper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.xtab.newtab.component.LiveCapsuleComponent;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.LiveTabFeedCommonViewModel;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ALambdaS959S0100000_22 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS959S0100000_22(C948730age c948730age, int i) {
        super(2);
        this.$t = i;
        this.l0 = c948730age;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS959S0100000_22(IJSBridgeManager iJSBridgeManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = iJSBridgeManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS959S0100000_22(BaseFeedbackConditionObserver baseFeedbackConditionObserver, int i) {
        super(2);
        this.$t = i;
        this.l0 = baseFeedbackConditionObserver;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS959S0100000_22(RoomLightFeedbackConfig roomLightFeedbackConfig, int i) {
        super(2);
        this.$t = i;
        this.l0 = roomLightFeedbackConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS959S0100000_22(PlayerStateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder, PlayerStateMachine.GraphBuilder<State, Event, C0ZYG>.StateDefinitionBuilder<State.Background> stateDefinitionBuilder2) {
        super(2);
        this.$t = stateDefinitionBuilder2;
        this.l0 = stateDefinitionBuilder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS959S0100000_22(BaseAdFeedComponent baseAdFeedComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = baseAdFeedComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS959S0100000_22(FeedCNYLikeEggComponent feedCNYLikeEggComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = feedCNYLikeEggComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS959S0100000_22(AdFeedBottomBarComponent adFeedBottomBarComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = adFeedBottomBarComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS959S0100000_22(InteractivePlayableVideoViewHolder interactivePlayableVideoViewHolder, int i) {
        super(2);
        this.$t = i;
        this.l0 = interactivePlayableVideoViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS959S0100000_22(PlayableVideoViewHolder playableVideoViewHolder, int i) {
        super(2);
        this.$t = i;
        this.l0 = playableVideoViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS959S0100000_22(AbsFeedIMGreetPagerView absFeedIMGreetPagerView, int i) {
        super(2);
        this.$t = i;
        this.l0 = absFeedIMGreetPagerView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS959S0100000_22(LiveFeedHelper liveFeedHelper, int i) {
        super(2);
        this.$t = i;
        this.l0 = liveFeedHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS959S0100000_22(LiveCapsuleComponent liveCapsuleComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = liveCapsuleComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS959S0100000_22(ArrayList arrayList, ArrayList<String> arrayList2) {
        super(2);
        this.$t = arrayList2;
        this.l0 = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS959S0100000_22(Function0 function0, Function0<Boolean> function02) {
        super(2);
        this.$t = function02;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS959S0100000_22(Function1 function1, Function1<? super C948740agf, Unit> function12) {
        super(2);
        this.$t = function12;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS959S0100000_22(Function2 function2, Function2<? super S, ? super E, ? extends C909920Zg3<? extends STATE, ? extends SIDE_EFFECT>> function22) {
        super(2);
        this.$t = function22;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS959S0100000_22(Ref.ObjectRef objectRef, Ref.ObjectRef<Map<String, Object>> objectRef2) {
        super(2);
        this.$t = objectRef2;
        this.l0 = objectRef;
    }

    @Override // kotlin.jvm.functions.Function2
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2);
            case 1:
                return invoke$1(this, obj, obj2);
            case 2:
                return invoke$2(this, obj, obj2);
            case 3:
                return invoke$3(this, obj, obj2);
            case 4:
                return invoke$4(this, obj, obj2);
            case 5:
                return invoke$5(this, obj, obj2);
            case 6:
                return invoke$6(this, obj, obj2);
            case 7:
                return invoke$7(this, obj, obj2);
            case 8:
                return invoke$8(this, obj, obj2);
            case 9:
                return invoke$9(this, obj, obj2);
            case 10:
                return invoke$10(this, obj, obj2);
            case 11:
                return invoke$11(this, obj, obj2);
            case 12:
                return invoke$12(this, obj, obj2);
            case 13:
                return invoke$13(this, obj, obj2);
            case 14:
                return invoke$14(this, obj, obj2);
            case 15:
                return invoke$15(this, obj, obj2);
            case 16:
                return invoke$16(this, obj, obj2);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj, obj2);
            case 18:
                return invoke$18(this, obj, obj2);
            case 19:
                return invoke$19(this, obj, obj2);
            case 20:
                return invoke$20(this, obj, obj2);
            case 21:
                return invoke$21(this, obj, obj2);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj, obj2);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj, obj2);
            case 24:
                return invoke$24(this, obj, obj2);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj, obj2);
            case 26:
                return invoke$26(this, obj, obj2);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj, obj2);
            case 28:
                return invoke$28(this, obj, obj2);
            case 29:
                return invoke$29(this, obj, obj2);
            case 30:
                return invoke$30(this, obj, obj2);
            case 31:
                return invoke$31(this, obj, obj2);
            case 32:
                return invoke$32(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj, obj2);
            case 40:
                return invoke$40(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS959S0100000_22(C950390ajK c950390ajK, int i) {
        super(2);
        this.$t = i;
        this.l0 = c950390ajK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS959S0100000_22(Object obj, int i) {
        super(2);
        this.$t = i;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS959S0100000_22(C949280ahX c949280ahX, int i) {
        super(2);
        this.$t = i;
        this.l0 = c949280ahX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS959S0100000_22(RoomParamsProduceManager roomParamsProduceManager, int i) {
        super(2);
        this.$t = i;
        this.l0 = roomParamsProduceManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS959S0100000_22(RelaxInstance relaxInstance, int i) {
        super(2);
        this.$t = i;
        this.l0 = relaxInstance;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS959S0100000_22(C948820agn c948820agn, C948820agn<C949160ahL> c948820agn2) {
        super(2);
        this.$t = c948820agn2;
        this.l0 = c948820agn;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS959S0100000_22(Map map, Map<String, Object> map2) {
        super(2);
        this.$t = map2;
        this.l0 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS959S0100000_22(JSONObject jSONObject, int i) {
        super(2);
        this.$t = i;
        this.l0 = jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) {
        Function1 resolve = (Function1) obj;
        Function1 reject = (Function1) obj2;
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        C950340ajF.LIZ((C950390ajK) aLambdaS959S0100000_22.l0, new ALambdaS906S0100000_22(resolve, (Function1<? super String, Unit>) 132));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object value, Object obj) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(key, "key");
        C950360ajH.LJ((Map) aLambdaS959S0100000_22.l0, key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) {
        C950220aj3 value = (C950220aj3) obj;
        String key = (String) obj2;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(key, "key");
        if (value.LIZJ > 0) {
            C948920agx.LJIIJ(key, (ArrayList) aLambdaS959S0100000_22.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) {
        C950240aj5 value = (C950240aj5) obj;
        String key = (String) obj2;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(key, "key");
        if (value.LIZIZ) {
            C948920agx.LJIIJ(key, (ArrayList) aLambdaS959S0100000_22.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) {
        Function1 resolve = (Function1) obj;
        Function1 reject = (Function1) obj2;
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        resolve.invoke(aLambdaS959S0100000_22.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) {
        TriggerId id = (TriggerId) obj;
        Intrinsics.checkNotNullParameter(id, "id");
        ((Function1) aLambdaS959S0100000_22.l0).invoke(obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) {
        TriggerId id = (TriggerId) obj;
        Intrinsics.checkNotNullParameter(id, "id");
        ((BaseFeedbackConditionObserver) aLambdaS959S0100000_22.l0).handleFeedbackActionMsg((FeedbackActionMessage) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) {
        State.Background on = (State.Background) obj;
        Event.Prepare.RenderViewBound it = (Event.Prepare.RenderViewBound) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PlayerStateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (PlayerStateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS959S0100000_22.l0;
        C905660ZYb c905660ZYb = new C905660ZYb();
        stateDefinitionBuilder.getClass();
        return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZJ(on, on, c905660ZYb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) {
        State.Playing on = (State.Playing) obj;
        Event.Prepare.RenderViewBound it = (Event.Prepare.RenderViewBound) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PlayerStateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (PlayerStateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS959S0100000_22.l0;
        C905660ZYb c905660ZYb = new C905660ZYb();
        stateDefinitionBuilder.getClass();
        return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZJ(on, on, c905660ZYb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) {
        State.Playing on = (State.Playing) obj;
        Event.ChangeRenderView it = (Event.ChangeRenderView) obj2;
        Intrinsics.checkNotNullParameter(on, "$this$on");
        Intrinsics.checkNotNullParameter(it, "it");
        PlayerStateMachine.GraphBuilder.StateDefinitionBuilder stateDefinitionBuilder = (PlayerStateMachine.GraphBuilder.StateDefinitionBuilder) aLambdaS959S0100000_22.l0;
        C905660ZYb c905660ZYb = new C905660ZYb();
        stateDefinitionBuilder.getClass();
        return PlayerStateMachine.GraphBuilder.StateDefinitionBuilder.LIZJ(on, on, c905660ZYb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object state, Object event) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(event, "event");
        return (C909480ZfL) ((Function2) aLambdaS959S0100000_22.l0).invoke(state, event);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object value, Object obj) {
        int iIntValue = ((Number) obj).intValue();
        Intrinsics.checkNotNullParameter(value, "value");
        C950360ajH.LJ((Map) aLambdaS959S0100000_22.l0, Integer.valueOf(iIntValue), value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object params) {
        String eventName = (String) obj;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        RelaxFrameworkKt.LJJIIZ((RelaxInstance) aLambdaS959S0100000_22.l0, new ALambdaS198S1100000_22(eventName, params, 8));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) {
        ((Number) obj2).longValue();
        FeedCNYLikeEggComponent feedCNYLikeEggComponent = (FeedCNYLikeEggComponent) aLambdaS959S0100000_22.l0;
        if (!feedCNYLikeEggComponent.R) {
            feedCNYLikeEggComponent.LJJLIIIJLLLLLLLZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) {
        C1673830tYA<Object> c1673830tYA;
        ((Number) obj2).longValue();
        C951700alR c951700alR = ((AdFeedBottomBarComponent) aLambdaS959S0100000_22.l0).B;
        if (c951700alR != null && (c1673830tYA = c951700alR.d) != null) {
            c1673830tYA.setValue(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) {
        ((AbsFeedIMGreetPagerView) aLambdaS959S0100000_22.l0).LJI(((Number) obj).intValue(), (String) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) throws JSONException {
        String k = (String) obj;
        Bitmap v = (Bitmap) obj2;
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(v, "v");
        ((JSONObject) aLambdaS959S0100000_22.l0).put(k, new PTYCvMat(v, null));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object state, Object event) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(event, "event");
        return (C909700Zfh) ((Function2) aLambdaS959S0100000_22.l0).invoke(state, event);
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) {
        List sugWords = (List) obj;
        Intrinsics.checkNotNullParameter(sugWords, "sugWords");
        ((Function2) aLambdaS959S0100000_22.l0).invoke(sugWords, (SuggestWordResponse) obj2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object state, Object event) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(event, "event");
        return (C909730Zfk) ((Function2) aLambdaS959S0100000_22.l0).invoke(state, event);
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object value, Object obj) {
        String key = (String) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(key, "key");
        C950360ajH.LJ((Map) ((Ref.ObjectRef) aLambdaS959S0100000_22.l0).element, key, value);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object state, Object event) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(event, "event");
        return (C909920Zg3) ((Function2) aLambdaS959S0100000_22.l0).invoke(state, event);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) {
        String name = (String) obj;
        BaseStatelessMethod method = (BaseStatelessMethod) obj2;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        ((IJSBridgeManager) aLambdaS959S0100000_22.l0).registerMethod(name, method);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object state, Object event) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(event, "event");
        return (C909520ZfP) ((Function2) aLambdaS959S0100000_22.l0).invoke(state, event);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) {
        C948740agf item = (C948740agf) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC500170Jci interfaceC500170JciLJIIL = RelaxFrameworkKt.LJIIL(ComponentsAnnounceAnnounceUserCardKt.LIZ, new C947730af2(item, (Function1) aLambdaS959S0100000_22.l0), null);
        Intrinsics.checkNotNull(interfaceC500170JciLJIIL, "null cannot be cast to non-null type com.relax.relaxframework.RxElement");
        return interfaceC500170JciLJIIL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) {
        C948740agf item = (C948740agf) obj;
        ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(item, "item");
        InterfaceC500170Jci interfaceC500170JciLJIIL = RelaxFrameworkKt.LJIIL(ComponentsAnnounceAnnounceAnchorCardKt.LIZ, new C947740af3(item, (Function1) aLambdaS959S0100000_22.l0), null);
        Intrinsics.checkNotNull(interfaceC500170JciLJIIL, "null cannot be cast to non-null type com.relax.relaxframework.RxElement");
        return interfaceC500170JciLJIIL;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, kotlin.jvm.functions.Function0, kotlin.jvm.internal.ALambdaS141S0400000_22] */
    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) {
        Function1 resolve = (Function1) obj;
        Function1 reject = (Function1) obj2;
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = 3;
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? aLambdaS141S0400000_22 = new ALambdaS141S0400000_22(intRef, (Ref.IntRef) resolve, (Function1<? super String, Unit>) aLambdaS959S0100000_22.l0, (C950390ajK) objectRef, (Ref.ObjectRef<Function0<Unit>>) 26);
        objectRef.element = aLambdaS141S0400000_22;
        aLambdaS141S0400000_22.invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) {
        HTSLiveHistoryPrecipitationDetail data = (HTSLiveHistoryPrecipitationDetail) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(data, "data");
        C948730age c948730age = (C948730age) aLambdaS959S0100000_22.l0;
        if (c948730age != null) {
            c948730age.LJI.invoke(new ALambdaS92S0110000_22(zBooleanValue, data, 1));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) {
        AwemeRawAd awemeRawAdLIZIZ;
        String label = (String) obj;
        JSONObject jSONObject = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(label, "label");
        Aweme aweme = ((InteractivePlayableVideoViewHolder) aLambdaS959S0100000_22.l0).getVideoItemParams().getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && jSONObject != null) {
            FeedRawAdLogServiceImpl.LJLLI().onV1AdEvent(((InteractivePlayableVideoViewHolder) aLambdaS959S0100000_22.l0).I, "draw_ad", label, jSONObject, awemeRawAdLIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) {
        AwemeRawAd awemeRawAdLIZIZ;
        String label = (String) obj;
        JSONObject jSONObject = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(label, "label");
        Aweme aweme = ((PlayableVideoViewHolder) aLambdaS959S0100000_22.l0).getVideoItemParams().getAweme();
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && jSONObject != null) {
            FeedRawAdLogServiceImpl.LJLLI().onV1AdEvent(((PlayableVideoViewHolder) aLambdaS959S0100000_22.l0).I, "draw_ad", label, jSONObject, awemeRawAdLIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) throws JSONException {
        ((Number) obj2).intValue();
        LiveFeedHelper liveFeedHelper = (LiveFeedHelper) aLambdaS959S0100000_22.l0;
        Lazy lazy = LiveCachePoolHelper.LIZ;
        FeedItemList feedItemList = new FeedItemList();
        feedItemList.setItems((List) obj);
        Extra extra = new Extra();
        extra.LJ(System.currentTimeMillis());
        feedItemList.setExtra(extra);
        liveFeedHelper.LJIIJJI("interval", feedItemList, 2, true, "data_from_client_cache_pool");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) {
        LiveTabFeedCommonViewModel liveTabFeedCommonViewModelLIZLLL;
        MutableLiveData<Boolean> mutableLiveData;
        float fFloatValue = ((Number) obj).floatValue();
        float fFloatValue2 = ((Number) obj2).floatValue();
        boolean z = false;
        if (Math.abs(fFloatValue2) > Math.abs(fFloatValue) && (fFloatValue2 < 0.0f || ((liveTabFeedCommonViewModelLIZLLL = ((LiveCapsuleComponent) aLambdaS959S0100000_22.l0).LIZLLL()) != null && (mutableLiveData = liveTabFeedCommonViewModelLIZLLL.k) != null && Intrinsics.areEqual(mutableLiveData.getValue(), Boolean.FALSE)))) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) {
        InterfaceC912780Zkf key;
        String name = (String) obj;
        Intrinsics.checkNotNullParameter(name, "name");
        if (StringsKt__StringsJVMKt.startsWith$default(name, "player_monitor_features_", false, 2, null)) {
            Object objOpt = ((JSONObject) aLambdaS959S0100000_22.l0).opt(StringsKt__StringsKt.removePrefix(name, (CharSequence) "player_monitor_features_"));
            if (!Intrinsics.areEqual(obj2, objOpt) && objOpt != null) {
                InterfaceC912780Zkf interfaceC912780Zkf = FeatureManager.LJIIJJI;
                if (interfaceC912780Zkf != null) {
                    interfaceC912780Zkf.LIZJ(objOpt, name);
                }
                for (Map.Entry<InterfaceC912780Zkf, List<String>> entry : FeatureManager.LJIIIZ.entrySet()) {
                    if (entry.getValue().contains(name) && (key = entry.getKey()) != null) {
                        key.LIZJ(objOpt, name);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) {
        Room room;
        Long lValueOf;
        TriggerId id = (TriggerId) obj;
        FeedbackCardMessage feedbackCardMessage = (FeedbackCardMessage) obj2;
        Intrinsics.checkNotNullParameter(id, "id");
        RoomLightFeedbackConfig roomLightFeedbackConfig = (RoomLightFeedbackConfig) aLambdaS959S0100000_22.l0;
        if (feedbackCardMessage == null) {
            roomLightFeedbackConfig.getClass();
        } else {
            DataCenter dataCenter = roomLightFeedbackConfig.LIZJ;
            if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null && (lValueOf = Long.valueOf(room.getRoomId())) != null) {
                lValueOf.longValue();
                roomLightFeedbackConfig.LJ.add(Observable.timer(feedbackCardMessage.getDelayDispatchMs(), TimeUnit.MILLISECONDS).subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS245S0300000_22(roomLightFeedbackConfig, feedbackCardMessage, lValueOf, 19), 92)));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) {
        String strLIZJ;
        List sugWords = (List) obj;
        SuggestWordResponse suggestWordResponse = (SuggestWordResponse) obj2;
        Intrinsics.checkNotNullParameter(sugWords, "sugWords");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(sugWords, 10));
        Iterator it = sugWords.iterator();
        while (it.hasNext()) {
            arrayList.add(GsonProtectorUtils.fromJson(GsonHelper.get(), FormatExtensionKtKt.toJSONString(it.next()), Word.class));
        }
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        Function2 function2 = (Function2) aLambdaS959S0100000_22.l0;
        if (suggestWordResponse != null) {
            strLIZJ = suggestWordResponse.LIZJ();
        } else {
            strLIZJ = null;
        }
        function2.invoke(mutableList, strLIZJ);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) {
        InterfaceC944300aZV interfaceC944300aZV;
        AwemeRawAd awemeRawAdLIZIZ;
        ComponentTraceHelper.CommonProcess status = (ComponentTraceHelper.CommonProcess) obj;
        long jLongValue = ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter(status, "status");
        if (((BaseAdFeedComponent) aLambdaS959S0100000_22.l0).LJJL().shouldRecordTrace() && ComponentTraceConfig.LIZ().LIZIZ()) {
            Lazy lazy = ComponentTraceHelper.LIZ;
            Aweme aweme = ((BaseAdFeedComponent) aLambdaS959S0100000_22.l0).a.getAweme();
            InterfaceC944310aZW component = ((BaseAdFeedComponent) aLambdaS959S0100000_22.l0).LJJL();
            ALambdaS49S0100100_22 aLambdaS49S0100100_22 = new ALambdaS49S0100100_22(status, jLongValue, 5);
            Intrinsics.checkNotNullParameter(component, "component");
            if (component.shouldRecordTrace()) {
                if (aweme != null) {
                    awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
                } else {
                    awemeRawAdLIZIZ = null;
                }
                ComponentTraceHelper.LJIIIZ(awemeRawAdLIZIZ, component.toString(), null, aLambdaS49S0100100_22);
            }
        }
        if (status == ComponentTraceHelper.CommonProcess.UN_BIND) {
            ((BaseAdFeedComponent) aLambdaS959S0100000_22.l0).LJJLIIIJ();
        }
        if (status == ComponentTraceHelper.CommonProcess.BIND && (interfaceC944300aZV = (InterfaceC944300aZV) ((BaseAdFeedComponent) aLambdaS959S0100000_22.l0).z.getValue()) != null) {
            interfaceC944300aZV.LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) {
        Function0 item = (Function0) obj;
        Function0 index = (Function0) obj2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(index, "index");
        C948900agv c948900agvInvoke = RelaxFrameworkKt.LJIIL.invoke();
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJIFFI(100));
        c947920afL.LJIILL(RelaxFrameworkKt.LJJIII(152));
        c947920afL.LJIJJ(RelaxFrameworkKt.LJJIII(12));
        c947920afL.LJIILLIIL(RelaxFrameworkKt.LJJIII(24));
        c948900agvInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL));
        c948900agvInvoke.LJI(RelaxFrameworkKt.LJIIIIZZ((C948820agn) aLambdaS959S0100000_22.l0));
        Intrinsics.checkNotNull(c948900agvInvoke, "null cannot be cast to non-null type com.relax.relaxframework.RxElement");
        return c948900agvInvoke;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) throws JSONException {
        List<Aweme> list = (List) obj;
        ((Number) obj2).intValue();
        if (list != null && !list.isEmpty()) {
            LiveFeedHelper liveFeedHelper = (LiveFeedHelper) aLambdaS959S0100000_22.l0;
            Lazy lazy = LiveCachePoolHelper.LIZ;
            FeedItemList feedItemList = new FeedItemList();
            feedItemList.setItems(list);
            Extra extra = new Extra();
            extra.LJ(System.currentTimeMillis());
            feedItemList.setExtra(extra);
            liveFeedHelper.LJIIJJI("stop", feedItemList, 2, true, "");
        } else {
            ((LiveFeedHelper) aLambdaS959S0100000_22.l0).LJIILJJIL(new C03AO("stop", null));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) {
        Function1 resolve = (Function1) obj;
        Function1 reject = (Function1) obj2;
        Intrinsics.checkNotNullParameter(resolve, "resolve");
        Intrinsics.checkNotNullParameter(reject, "reject");
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("anchor_id", ((C949280ahX) aLambdaS959S0100000_22.l0).LIZ.getAnchorId()));
        Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        C950340ajF.LIZ(new C950390ajK(Boolean.TRUE, "https://webcast.amemv.com/webcast/user/moment_profile/", "GET", null, TypeIntrinsics.asMutableMap(mapMutableMapOf), null, 8168), new ALambdaS495S0200000_22(reject, (Function1<Object, Unit>) resolve, (Function1<Object, Unit>) 12));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) {
        Function0 item = (Function0) obj;
        final Function0 index = (Function0) obj2;
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(index, "index");
        Function2<C948440agB, Function0<? extends ArrayList<InterfaceC500170Jci>>, InterfaceC500170Jci> function2 = ComponentsVideoCardIndexKt.LIZ;
        Function0 function0LJIIJJI = RelaxFrameworkKt.LJIIJJI(new ALambdaS853S0100000_22(item, (Function0<Boolean>) 222));
        Function0 function0LJIIJJI2 = RelaxFrameworkKt.LJIIJJI(new ALambdaS853S0100000_22(item, (Function0<Boolean>) 223));
        Function0 function0LJIIJJI3 = RelaxFrameworkKt.LJIIJJI(new ALambdaS853S0100000_22(item, (Function0<Boolean>) 224));
        Function0 function0LJIIJJI4 = RelaxFrameworkKt.LJIIJJI(new ALambdaS853S0100000_22(item, (Function0<Boolean>) 225));
        Function0 function0LJIIJJI5 = RelaxFrameworkKt.LJIIJJI(new ALambdaS853S0100000_22(item, (Function0<Boolean>) 226));
        Function0 function0LJIIJJI6 = RelaxFrameworkKt.LJIIJJI(new ALambdaS853S0100000_22(item, (Function0<Boolean>) 227));
        InterfaceC500170Jci interfaceC500170JciLJIIL = RelaxFrameworkKt.LJIIL(function2, new C948440agB(new Function0<Boolean>() { // from class: com.bytedance.android.dynamic.ComponentsRecentVideoListIndexKt$RecentVideoList$1$virtualListProps$1$1$VideoCard__0$9
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Boolean invoke() {
                boolean z;
                if (index.invoke().intValue() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        }, function0LJIIJJI2, function0LJIIJJI, function0LJIIJJI3, function0LJIIJJI4, (Function0) aLambdaS959S0100000_22.l0, null, RelaxFrameworkKt.LJIIJJI(new ALambdaS853S0100000_22(item, (Function0<Boolean>) 228)), function0LJIIJJI5, function0LJIIJJI6, Boolean.TRUE, RelaxFrameworkKt.LJIIJJI(new ALambdaS853S0100000_22(item, (Function0<Boolean>) 229)), 64), null);
        Intrinsics.checkNotNull(interfaceC500170JciLJIIL, "null cannot be cast to non-null type com.relax.relaxframework.RxElement");
        return interfaceC500170JciLJIIL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS959S0100000_22 aLambdaS959S0100000_22, Object obj, Object obj2) throws JSONException {
        RoomBundleParams roomBundleParamsCreateRoomBundleParams;
        JSONObject jSONObject;
        PreviewExposeData previewExposeData;
        List<PreviewEtData> etDataList;
        JSONObject jSONObjectOptJSONObject;
        JSONObject jSONObjectOptJSONObject2;
        JSONObject jSONObjectOptJSONObject3;
        JSONObject jSONObjectOptJSONObject4;
        JSONObject jSONObjectOptJSONObject5;
        JSONObject jSONObjectOptJSONObject6;
        JSONObject jSONObjectOptJSONObject7;
        JSONObject jSONObjectOptJSONObject8;
        JSONObject jSONObjectOptJSONObject9;
        JSONObject jSONObjectOptJSONObject10;
        List<BaseRoomParamsProducer> list;
        Set set = (Set) obj;
        Bundle bundle = (Bundle) obj2;
        RoomParamsProduceManager roomParamsProduceManager = (RoomParamsProduceManager) aLambdaS959S0100000_22.l0;
        roomParamsProduceManager.getClass();
        if ((set instanceof Collection) && set != null && (list = roomParamsProduceManager.LIZLLL) != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                BaseRoomParamsProducer baseRoomParamsProducer = (BaseRoomParamsProducer) it.next();
                HashSet<Object> hashSet = baseRoomParamsProducer.LIZLLL;
                if (hashSet != null) {
                    hashSet.addAll(set);
                }
                baseRoomParamsProducer.LJ = bundle;
            }
        }
        RoomParamsProduceManager roomParamsProduceManager2 = (RoomParamsProduceManager) aLambdaS959S0100000_22.l0;
        List<BaseRoomParamsProducer> list2 = roomParamsProduceManager2.LIZLLL;
        if (list2 != null) {
            Iterator it2 = ((ArrayList) list2).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                BaseRoomParamsProducer baseRoomParamsProducer2 = (BaseRoomParamsProducer) it2.next();
                if (Intrinsics.areEqual(baseRoomParamsProducer2.LIZJ(), "feed_common_params")) {
                    Room roomLIZLLL = baseRoomParamsProducer2.LIZLLL();
                    if (roomLIZLLL != null && (previewExposeData = roomLIZLLL.exposeData) != null && (etDataList = previewExposeData.getEtDataList()) != null) {
                        Iterator<PreviewEtData> it3 = etDataList.iterator();
                        while (it3.hasNext()) {
                            C921600Zyt c921600ZytLIZ = PreviewEtDataManager.LIZ(it3.next());
                            if (c921600ZytLIZ != null) {
                                JSONObject jSONObject2 = roomParamsProduceManager2.LIZ;
                                if (jSONObject2 != null && (jSONObjectOptJSONObject10 = jSONObject2.optJSONObject(C0BO1.LIZ(BusinessParamsType.ROOM_ENTER_PARAMS))) != null) {
                                    jSONObjectOptJSONObject = jSONObjectOptJSONObject10.optJSONObject("click");
                                } else {
                                    jSONObjectOptJSONObject = null;
                                }
                                JSONObject jSONObject3 = roomParamsProduceManager2.LIZIZ;
                                if (jSONObject3 != null) {
                                    jSONObjectOptJSONObject2 = jSONObject3.optJSONObject("common");
                                } else {
                                    jSONObjectOptJSONObject2 = null;
                                }
                                JSONObject jSONObject4 = roomParamsProduceManager2.LIZ;
                                if (jSONObject4 != null && (jSONObjectOptJSONObject9 = jSONObject4.optJSONObject(C0BO1.LIZ(BusinessParamsType.LIVE_EXTRA_PARAMS))) != null) {
                                    jSONObjectOptJSONObject3 = jSONObjectOptJSONObject9.optJSONObject("common");
                                } else {
                                    jSONObjectOptJSONObject3 = null;
                                }
                                JSONObject jSONObject5 = roomParamsProduceManager2.LIZ;
                                if (jSONObject5 != null && (jSONObjectOptJSONObject8 = jSONObject5.optJSONObject(C0BO1.LIZ(BusinessParamsType.LIVE_EXTRA_PARAMS))) != null) {
                                    jSONObjectOptJSONObject4 = jSONObjectOptJSONObject8.optJSONObject("click");
                                } else {
                                    jSONObjectOptJSONObject4 = null;
                                }
                                JSONObject jSONObject6 = roomParamsProduceManager2.LIZIZ;
                                if (jSONObject6 != null) {
                                    jSONObjectOptJSONObject5 = jSONObject6.optJSONObject("click");
                                } else {
                                    jSONObjectOptJSONObject5 = null;
                                }
                                JSONObject jSONObject7 = roomParamsProduceManager2.LIZ;
                                if (jSONObject7 != null && (jSONObjectOptJSONObject7 = jSONObject7.optJSONObject(C0BO1.LIZ(BusinessParamsType.LIVE_EXTRA_PARAMS))) != null) {
                                    jSONObjectOptJSONObject6 = jSONObjectOptJSONObject7.optJSONObject("first_show");
                                } else {
                                    jSONObjectOptJSONObject6 = null;
                                }
                                Map<String, String> map = c921600ZytLIZ.LIZ;
                                if (map != null) {
                                    for (Map.Entry<String, String> entry : map.entrySet()) {
                                        if (jSONObjectOptJSONObject != null) {
                                            jSONObjectOptJSONObject.put(entry.getKey(), entry.getValue());
                                        }
                                    }
                                }
                                Map<String, String> map2 = c921600ZytLIZ.LIZIZ;
                                if (map2 != null) {
                                    for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                                        if (jSONObjectOptJSONObject2 != null) {
                                            jSONObjectOptJSONObject2.put(entry2.getKey(), entry2.getValue());
                                        }
                                    }
                                }
                                Map<String, String> map3 = c921600ZytLIZ.LIZJ;
                                if (map3 != null) {
                                    for (Map.Entry<String, String> entry3 : map3.entrySet()) {
                                        if (jSONObjectOptJSONObject3 != null) {
                                            jSONObjectOptJSONObject3.put(entry3.getKey(), entry3.getValue());
                                        }
                                    }
                                }
                                Map<String, String> map4 = c921600ZytLIZ.LIZLLL;
                                if (map4 != null) {
                                    for (Map.Entry<String, String> entry4 : map4.entrySet()) {
                                        if (jSONObjectOptJSONObject4 != null) {
                                            jSONObjectOptJSONObject4.put(entry4.getKey(), entry4.getValue());
                                        }
                                    }
                                }
                                Map<String, String> map5 = c921600ZytLIZ.LJ;
                                if (map5 != null) {
                                    for (Map.Entry<String, String> entry5 : map5.entrySet()) {
                                        if (jSONObjectOptJSONObject5 != null) {
                                            jSONObjectOptJSONObject5.put(entry5.getKey(), entry5.getValue());
                                        }
                                    }
                                }
                                Map<String, String> map6 = c921600ZytLIZ.LJFF;
                                if (map6 != null) {
                                    for (Map.Entry<String, String> entry6 : map6.entrySet()) {
                                        if (jSONObjectOptJSONObject6 != null) {
                                            jSONObjectOptJSONObject6.put(entry6.getKey(), entry6.getValue());
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        List<BaseRoomParamsProducer> list3 = roomParamsProduceManager2.LIZLLL;
        if (list3 != null) {
            Iterator it4 = ((ArrayList) list3).iterator();
            while (it4.hasNext()) {
                BaseRoomParamsProducer baseRoomParamsProducer3 = (BaseRoomParamsProducer) it4.next();
                baseRoomParamsProducer3.LJ();
                if (baseRoomParamsProducer3.LIZIZ("TAG_FEED_PREVIEW")) {
                    baseRoomParamsProducer3.LJIIJ();
                }
                if (baseRoomParamsProducer3.LIZIZ("TAG_FEED_HEADER")) {
                    baseRoomParamsProducer3.LJIIIIZZ();
                }
                baseRoomParamsProducer3.LIZIZ("TAG_VIDEO_FEED_COVER_HEADER");
                baseRoomParamsProducer3.LIZIZ("TAG_LIVE_MERGE");
                baseRoomParamsProducer3.LIZIZ("TAG_HOMEPAGE_SQUARE");
                if (baseRoomParamsProducer3.LIZIZ("TAG_PROFILE_HEADER")) {
                    baseRoomParamsProducer3.LJIIJJI();
                }
                if (baseRoomParamsProducer3.LIZIZ("TAG_PROFILE_RELATION_HEADER")) {
                    baseRoomParamsProducer3.LJIIL();
                }
                if (baseRoomParamsProducer3.LIZIZ("TAG_FOLLOW_SKYLIGHT")) {
                    baseRoomParamsProducer3.LJI();
                }
                baseRoomParamsProducer3.LIZIZ("TAG_SEARCH_MIX_HEADER");
                baseRoomParamsProducer3.LIZIZ("TAG_FEED_EXTEND");
                baseRoomParamsProducer3.LIZIZ("TAG_DETAIL_SEARCH_CLICK");
                if (baseRoomParamsProducer3.LIZIZ("TAG_DETAIL_SEARCH_DRAW")) {
                    baseRoomParamsProducer3.LJFF();
                }
                baseRoomParamsProducer3.LIZIZ("TAG_JUMP_IN_ROOM");
                baseRoomParamsProducer3.LIZIZ("TAG_DRAWER_IN_ROOM");
                if (baseRoomParamsProducer3.LIZIZ("TAG_IM_LIST")) {
                    baseRoomParamsProducer3.LJII();
                }
                if (baseRoomParamsProducer3.LIZIZ("TAG_LIVE_CHANNEL_SKYLIGHT")) {
                    baseRoomParamsProducer3.LJIIIZ();
                }
                if (Intrinsics.areEqual(baseRoomParamsProducer3.LIZJ(), "live_event_params")) {
                    roomParamsProduceManager2.LIZIZ = baseRoomParamsProducer3.LIZIZ;
                    roomParamsProduceManager2.LIZJ = baseRoomParamsProducer3.LIZJ;
                } else {
                    JSONObject jSONObject8 = baseRoomParamsProducer3.LIZIZ;
                    if (jSONObject8 != null && (jSONObject = roomParamsProduceManager2.LIZ) != null) {
                        jSONObject.put(baseRoomParamsProducer3.LIZJ(), jSONObject8);
                    }
                }
            }
        }
        RoomParamsProduceManager roomParamsProduceManager3 = (RoomParamsProduceManager) aLambdaS959S0100000_22.l0;
        JSONObject jSONObject9 = roomParamsProduceManager3.LIZIZ;
        if (jSONObject9 != null && roomParamsProduceManager3.LIZ != null && bundle != null && (roomBundleParamsCreateRoomBundleParams = RoomParamTransferUtils.createRoomBundleParams(String.valueOf(jSONObject9), String.valueOf(roomParamsProduceManager3.LIZ), null)) != null) {
            List<MetricTrackerData> arrayList = roomParamsProduceManager3.LIZJ;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            roomBundleParamsCreateRoomBundleParams.e = arrayList;
            RoomParamTransferUtils.putRoomBundleParamsData(bundle, roomBundleParamsCreateRoomBundleParams);
        }
        return Unit.INSTANCE;
    }
}
