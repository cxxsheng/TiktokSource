package kotlin.jvm.internal;

import X.AbstractC911030Zhq;
import X.C599802Fl;
import X.C907010ZbM;
import X.C911390ZiQ;
import X.C943490aYC;
import X.C947480aed;
import X.C947700aez;
import X.C947920afL;
import X.C947930afM;
import X.C948290afw;
import X.C948920agx;
import X.C948980ah3;
import X.C949120ahH;
import X.C949440ahn;
import X.InterfaceC905600ZXv;
import X.InterfaceC942950aXK;
import X.InterfaceC944310aZW;
import X.InterfaceC949680aiB;
import com.bytedance.android.live.ai.api.InferResponse;
import com.bytedance.android.live.ai.impl.algomanage.core.CoreStrategy;
import com.bytedance.android.live.ai.impl.services.AlgorithmServiceRegistry;
import com.bytedance.android.live.ai.impl.services.previewShowScorePredict.PreviewShowScorePredictManager;
import com.bytedance.android.live.ai.impl.utils.FeatureUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.impl.logInterceptor.PreviewWormholePredictInterceptor;
import com.bytedance.android.livesdk.player.Event;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.PlayerEventHub;
import com.bytedance.android.livesdk.player.api.ITTLivePlayer;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.PlayerConfig;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.relax.relaxframework.ElementAttribute;
import com.relax.relaxframework.FlexDirection;
import com.relax.relaxframework.ImageMode;
import com.relax.relaxframework.ModifierValuePattern;
import com.relax.relaxframework.RelaxFrameworkKt;
import com.relax.relaxframework.RelaxInstance;
import com.relax.runtime.gen.GlobalEventCallback;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedComponent;
import com.ss.android.ugc.aweme.ad.base.component.BaseAdFeedLifecycleDispatcher;
import com.ss.android.ugc.aweme.ad.base.log.AdALogHelper;
import com.ss.android.ugc.aweme.ad.base.trace.ComponentTraceHelper;
import com.ss.android.ugc.aweme.discover.mixfeed.player.program.SearchVSStatusListenerDelegate;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.viewholder.FormatLivePlayerViewHolder;
import com.ss.android.ugc.aweme.xsearch.longvideo.LynxSearchEntMixVideoForLynx;
import com.ss.ttm.player.MediaPlayer;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS198S1100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ALambdaS198S1100000_22 extends Lambda implements Function0 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S1100000_22(FormatLivePlayerViewHolder formatLivePlayerViewHolder, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = formatLivePlayerViewHolder;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S1100000_22(LynxSearchEntMixVideoForLynx lynxSearchEntMixVideoForLynx, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = lynxSearchEntMixVideoForLynx;
        this.s0 = str;
    }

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS198S1100000_22 aLambdaS198S1100000_22) {
        PreviewWormholePredictInterceptor.a.LJ((JSONObject) aLambdaS198S1100000_22.l1, aLambdaS198S1100000_22.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS198S1100000_22 aLambdaS198S1100000_22) {
        PreviewWormholePredictInterceptor.a.LJ((Map) aLambdaS198S1100000_22.l1, aLambdaS198S1100000_22.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS198S1100000_22 aLambdaS198S1100000_22) {
        ((C943490aYC) ((LynxSearchEntMixVideoForLynx) aLambdaS198S1100000_22.l1).mView).setSessionId(Integer.parseInt(aLambdaS198S1100000_22.s0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS198S1100000_22 aLambdaS198S1100000_22) {
        String str = aLambdaS198S1100000_22.s0;
        Object obj = aLambdaS198S1100000_22.l1;
        RelaxInstance.Companion.getClass();
        RelaxInstance.currentInstance.getGlobalEventEmitter().LIZJ(str, obj);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS198S1100000_22 aLambdaS198S1100000_22) {
        String str = aLambdaS198S1100000_22.s0;
        final Function1 function1 = (Function1) aLambdaS198S1100000_22.l1;
        GlobalEventCallback globalEventCallback = new GlobalEventCallback() { // from class: X.0ai5
            @Override // com.relax.runtime.gen.GlobalEventCallback
            public final void invoke(Object obj) {
                ALambdaS198S1100000_22.lambda$semisugar$invoke$lambda$0$0$0(function1, obj);
            }
        };
        RelaxInstance.Companion.getClass();
        RelaxInstance.currentInstance.getGlobalEventEmitter().LIZIZ(str, globalEventCallback);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS198S1100000_22 aLambdaS198S1100000_22) {
        Set<InterfaceC942950aXK> setLJI = ((SearchVSStatusListenerDelegate) aLambdaS198S1100000_22.l1).LJI();
        String str = aLambdaS198S1100000_22.s0;
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(setLJI, 10));
        Iterator<T> it = setLJI.iterator();
        while (it.hasNext()) {
            ((InterfaceC942950aXK) it.next()).onError(str);
            arrayList.add(Unit.INSTANCE);
        }
        return arrayList;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS198S1100000_22 aLambdaS198S1100000_22) {
        String aid;
        Aweme aweme = ((FormatLivePlayerViewHolder) aLambdaS198S1100000_22.l1).e;
        if (aweme != null && (aid = aweme.getAid()) != null && aid.length() > 0) {
            ((FormatLivePlayerViewHolder) aLambdaS198S1100000_22.l1).a.LIZLLL.feedDataContext().LJIIJ(aid, "none");
        }
        if (Intrinsics.areEqual(aLambdaS198S1100000_22.s0, "timeout")) {
            ToastUtil.centerToast("内容已失效");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS198S1100000_22 aLambdaS198S1100000_22) {
        LivePlayerClient livePlayerClient = (LivePlayerClient) aLambdaS198S1100000_22.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResolutionDegrade resolution : ");
        sb.append(aLambdaS198S1100000_22.s0);
        LivePlayerClient.log$default(livePlayerClient, StringBuilderCache.release(sb), null, false, 6, null);
        ((LivePlayerClient) aLambdaS198S1100000_22.l1).getPlayerContext().f.LJJIJIL.setValue(aLambdaS198S1100000_22.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS198S1100000_22 aLambdaS198S1100000_22) {
        PlayerEventHub playerEventHub = ((LivePlayerClient) aLambdaS198S1100000_22.l1).getPlayerContext().f;
        LivePlayerClient livePlayerClient = (LivePlayerClient) aLambdaS198S1100000_22.l1;
        String str = aLambdaS198S1100000_22.s0;
        InterfaceC905600ZXv spmLogger = livePlayerClient.getSpmLogger();
        if (spmLogger != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onError() error : ");
            sb.append(str);
            spmLogger.logPlayerClient(StringBuilderCache.release(sb), null, true, "");
        }
        playerEventHub.LJIILIIL.LIZ(Boolean.TRUE, "LivePlayerClient onError()");
        if (Intrinsics.areEqual(playerEventHub.LJIIJ.getValue(), Boolean.FALSE)) {
            playerEventHub.LJIIIZ.setValue(str);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS198S1100000_22 aLambdaS198S1100000_22) throws JSONException {
        List list;
        Room room;
        Reference reference;
        final PreviewShowScorePredictManager previewShowScorePredictManager = PreviewShowScorePredictManager.a;
        final String str = aLambdaS198S1100000_22.s0;
        final JSONObject jSONObject = (JSONObject) aLambdaS198S1100000_22.l1;
        previewShowScorePredictManager.getClass();
        if (!PreviewShowScorePredictManager.LIZJ(jSONObject)) {
            try {
                jSONObject.putOpt("user_params", FeatureUtils.LJ()).putOpt("start_predict_timestamp", Long.valueOf(System.currentTimeMillis()));
                Object objOpt = jSONObject.opt("predict_params");
                List list2 = null;
                if ((objOpt instanceof List) && (list = (List) objOpt) != null) {
                    int size = list.size();
                    for (int i = 0; i < size; i++) {
                        JSONObject jSONObject2 = (JSONObject) list.get(i);
                        if (jSONObject2 != null) {
                            PreviewShowScorePredictManager.a.getClass();
                            Object objOpt2 = jSONObject2.opt("weak_room");
                            if ((objOpt2 instanceof WeakReference) && (reference = (Reference) objOpt2) != null) {
                                room = (Room) reference.get();
                            } else {
                                room = null;
                            }
                            jSONObject2.putOpt("room_params", FeatureUtils.LIZLLL(room));
                            jSONObject2.remove("weak_room");
                        }
                    }
                    if (list instanceof List) {
                        list2 = list;
                    }
                    JSONArray jSONArrayLIZ = C599802Fl.LIZ(list2);
                    jSONObject.remove("predict_params");
                    jSONObject.putOpt("predict_params", jSONArrayLIZ);
                } else {
                    jSONObject = new JSONObject();
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.ai.im.ser.pre55.pre119", "gpre7p", "org/json/JSONException", ProfileManager.VERSION);
                boolean z = C911390ZiQ.LIZ;
                C911390ZiQ.LIZIZ("LAI-PreviewShowScorePredict", "get params failed");
            }
        }
        Map<Class<? extends AbstractC911030Zhq>, CoreStrategy<? extends AbstractC911030Zhq, ? extends InferResponse>> map = AlgorithmServiceRegistry.LIZ;
        AlgorithmServiceRegistry.LIZ(new AbstractC911030Zhq(str, jSONObject, previewShowScorePredictManager) { // from class: X.0Zgs
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(str, previewShowScorePredictManager, "aweme_live_preview_show_score_predict", jSONObject, true);
                Intrinsics.checkNotNullParameter(str, "token");
                Intrinsics.checkNotNullParameter(jSONObject, "params");
                Intrinsics.checkNotNullParameter(previewShowScorePredictManager, "callback");
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS198S1100000_22 aLambdaS198S1100000_22) {
        BaseAdFeedComponent baseAdFeedComponent;
        InterfaceC944310aZW interfaceC944310aZWLJJL;
        AwemeRawAd awemeRawAdLIZIZ;
        String aid;
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(((BaseAdFeedLifecycleDispatcher) aLambdaS198S1100000_22.l1).LJJIJL());
        sb.append("] 开始执行Bind+Select+FirstFrame callable");
        AdALogHelper.LIZIZ("BaseAdFeedComponent", StringBuilderCache.release(sb));
        StringBuilder sb2 = new StringBuilder("FF-1");
        BaseAdFeedLifecycleDispatcher baseAdFeedLifecycleDispatcher = (BaseAdFeedLifecycleDispatcher) aLambdaS198S1100000_22.l1;
        if (baseAdFeedLifecycleDispatcher.g) {
            Aweme aweme = baseAdFeedLifecycleDispatcher.a.getAweme();
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            if (Intrinsics.areEqual(aid, aLambdaS198S1100000_22.s0)) {
                sb2.append("FF-2");
                if (((BaseAdFeedLifecycleDispatcher) aLambdaS198S1100000_22.l1).LJJJLL() && !((BaseAdFeedLifecycleDispatcher) aLambdaS198S1100000_22.l1).f) {
                    sb2.append("FF-3");
                    ((BaseAdFeedLifecycleDispatcher) aLambdaS198S1100000_22.l1).LJJJJZ(true);
                }
                sb2.append("FF-4");
                ((BaseAdFeedLifecycleDispatcher) aLambdaS198S1100000_22.l1).LJJJJI(aLambdaS198S1100000_22.s0);
            }
        }
        BaseAdFeedLifecycleDispatcher baseAdFeedLifecycleDispatcher2 = (BaseAdFeedLifecycleDispatcher) aLambdaS198S1100000_22.l1;
        if ((baseAdFeedLifecycleDispatcher2 instanceof BaseAdFeedComponent) && (baseAdFeedComponent = (BaseAdFeedComponent) baseAdFeedLifecycleDispatcher2) != null && (interfaceC944310aZWLJJL = baseAdFeedComponent.LJJL()) != null && interfaceC944310aZWLJJL.shouldRecordTrace()) {
            Lazy lazy = ComponentTraceHelper.LIZ;
            Aweme aweme2 = ((BaseAdFeedLifecycleDispatcher) aLambdaS198S1100000_22.l1).a.getAweme();
            if (aweme2 != null) {
                awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2);
            } else {
                awemeRawAdLIZIZ = null;
            }
            ComponentTraceHelper.LJIIIZ(awemeRawAdLIZIZ, ((BaseAdFeedLifecycleDispatcher) aLambdaS198S1100000_22.l1).LJJIJL(), sb2.toString(), null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS198S1100000_22 aLambdaS198S1100000_22) throws JSONException {
        boolean zAreEqual = Intrinsics.areEqual(((LivePlayerClient) aLambdaS198S1100000_22.l1).getPlayerContext().f.LJIILL.getValue(), Boolean.FALSE);
        C907010ZbM<Boolean> c907010ZbM = ((LivePlayerClient) aLambdaS198S1100000_22.l1).getPlayerContext().f.LJIILL;
        Boolean bool = Boolean.TRUE;
        c907010ZbM.LIZ(bool, "LivePlayerClient mute()");
        if (Intrinsics.areEqual(((LivePlayerClient) aLambdaS198S1100000_22.l1).getPlayerContext().f.LJIILL.getValue(), bool)) {
            LiveRequest liveRequest = ((LivePlayerClient) aLambdaS198S1100000_22.l1).getPlayerContext().i;
            if (liveRequest != null) {
                liveRequest.LJIIIZ = true;
            }
            if (!((PlayerConfig) LivePlayerService.INSTANCE.getConfig(PlayerConfig.class)).getAudioFocusRefactor()) {
                ((LivePlayerClient) aLambdaS198S1100000_22.l1).getStateMachine().LJ(Event.Mute.INSTANCE);
            } else {
                ITTLivePlayer iTTLivePlayer = ((LivePlayerClient) aLambdaS198S1100000_22.l1).getPlayerContext().f2671m;
                if (iTTLivePlayer != null) {
                    iTTLivePlayer.setMute(true);
                }
            }
            InterfaceC905600ZXv spmLogger = ((LivePlayerClient) aLambdaS198S1100000_22.l1).getSpmLogger();
            if (spmLogger != null) {
                spmLogger.logPlayerMute("mute()", null);
            }
            ((LivePlayerClient) aLambdaS198S1100000_22.l1).reportMuteChangeToTrace(true, zAreEqual);
            ((LivePlayerClient) aLambdaS198S1100000_22.l1).reportMuteCallStack(1, aLambdaS198S1100000_22.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS198S1100000_22 aLambdaS198S1100000_22) throws JSONException {
        boolean zAreEqual = Intrinsics.areEqual(((LivePlayerClient) aLambdaS198S1100000_22.l1).getPlayerContext().f.LJIILL.getValue(), Boolean.TRUE);
        C907010ZbM<Boolean> c907010ZbM = ((LivePlayerClient) aLambdaS198S1100000_22.l1).getPlayerContext().f.LJIILL;
        Boolean bool = Boolean.FALSE;
        c907010ZbM.LIZ(bool, "LivePlayerClient unmute()");
        if (Intrinsics.areEqual(((LivePlayerClient) aLambdaS198S1100000_22.l1).getPlayerContext().f.LJIILL.getValue(), bool)) {
            LiveRequest liveRequest = ((LivePlayerClient) aLambdaS198S1100000_22.l1).getPlayerContext().i;
            if (liveRequest != null) {
                liveRequest.LJIIIZ = false;
            }
            if (!((PlayerConfig) LivePlayerService.INSTANCE.getConfig(PlayerConfig.class)).getAudioFocusRefactor()) {
                ((LivePlayerClient) aLambdaS198S1100000_22.l1).getStateMachine().LJ(Event.UnMute.INSTANCE);
            } else {
                ITTLivePlayer iTTLivePlayer = ((LivePlayerClient) aLambdaS198S1100000_22.l1).getPlayerContext().f2671m;
                if (iTTLivePlayer != null) {
                    iTTLivePlayer.setMute(false);
                }
            }
            InterfaceC905600ZXv spmLogger = ((LivePlayerClient) aLambdaS198S1100000_22.l1).getSpmLogger();
            if (spmLogger != null) {
                spmLogger.logPlayerMute("unmute", null);
            }
            ((LivePlayerClient) aLambdaS198S1100000_22.l1).reportMuteChangeToTrace(false, zAreEqual);
            ((LivePlayerClient) aLambdaS198S1100000_22.l1).reportMuteCallStack(0, aLambdaS198S1100000_22.s0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS198S1100000_22 aLambdaS198S1100000_22) {
        C949440ahn c949440ahnInvoke = RelaxFrameworkKt.LJIJJLI.invoke();
        ElementAttribute elementAttribute = ElementAttribute.AccessibilityElement;
        c949440ahnInvoke.LJIILLIIL(elementAttribute, false);
        c949440ahnInvoke.LJIILL(ElementAttribute.BlurRadius, aLambdaS198S1100000_22.s0);
        c949440ahnInvoke.LJIILL(ElementAttribute.Mode, ImageMode.AspectFill.getValue());
        c949440ahnInvoke.LJIJ(ElementAttribute.Src, RelaxFrameworkKt.LJIIJJI(new ALambdaS853S0100000_22((C947480aed) aLambdaS198S1100000_22.l1, 509)));
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJIFFI(100));
        c947920afL.LJIILL(new C948290afw((750 / 750.0d) * C947700aez.LIZ().getScreenWidth(), ModifierValuePattern.PX));
        C947930afM c947930afM = new C947930afM();
        c947930afM.LIZLLL(RelaxFrameworkKt.LIZLLL(0));
        ArrayList<InterfaceC949680aiB> arrayListLJIIJJI = C948920agx.LJIIJJI(c947920afL, c947930afM, C948980ah3.LIZ(new ALambdaS853S0100000_22((C947480aed) aLambdaS198S1100000_22.l1, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_DIR)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxModifier>");
        c949440ahnInvoke.LJIJI(arrayListLJIIJJI);
        C949120ahH c949120ahHInvoke = RelaxFrameworkKt.LJIIJJI.invoke();
        c949120ahHInvoke.LJIILLIIL(elementAttribute, false);
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.FlexDirection, FlexDirection.Column.getValue());
        C947920afL c947920afL2 = new C947920afL();
        c947920afL2.LJJIJL(RelaxFrameworkKt.LJJIFFI(100));
        c947920afL2.LJIILL(RelaxFrameworkKt.LJJIFFI(100));
        C947930afM c947930afM2 = new C947930afM();
        c947930afM2.LIZLLL(RelaxFrameworkKt.LIZLLL(0));
        ArrayList<InterfaceC949680aiB> arrayListLJIIJJI2 = C948920agx.LJIIJJI(c947920afL2, c947930afM2);
        Intrinsics.checkNotNull(arrayListLJIIJJI2, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxModifier>");
        c949120ahHInvoke.LJIJI(arrayListLJIIJJI2);
        c949120ahHInvoke.LJIIIZ(AFLambdaS320S0000000_22.get$arr$(637));
        ArrayList arrayListLJIIJJI3 = C948920agx.LJIIJJI(c949440ahnInvoke, c949120ahHInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI3, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI3;
    }

    public static void lambda$semisugar$invoke$lambda$0$0$0(Function1 tmp0, Object obj) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS198S1100000_22(String str, String str2, Map<String, Object> map) {
        super(0);
        this.$t = map;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S1100000_22(String str, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S1100000_22(String str, C947480aed c947480aed, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = c947480aed;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS198S1100000_22(String str, String str2, Function1<Object, Unit> function1) {
        super(0);
        this.$t = function1;
        this.s0 = str;
        this.l1 = str2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S1100000_22(String str, Object obj, int i) {
        super(0);
        this.$t = i;
        this.s0 = str;
        this.l1 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S1100000_22(SearchVSStatusListenerDelegate searchVSStatusListenerDelegate, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = searchVSStatusListenerDelegate;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S1100000_22(LivePlayerClient livePlayerClient, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = livePlayerClient;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS198S1100000_22(BaseAdFeedLifecycleDispatcher baseAdFeedLifecycleDispatcher, String str, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseAdFeedLifecycleDispatcher;
        this.s0 = str;
    }
}
