package kotlin.jvm.internal;

import X.C0A26;
import X.C0G04;
import X.C0HPG;
import X.C0ZPO;
import X.C0ZQE;
import X.C0ZQF;
import X.C0ZQS;
import X.C0ZQV;
import X.C499840JcB;
import X.C522860KVt;
import X.C534060KqH;
import X.C902420ZLp;
import X.C904080ZRz;
import X.C905480ZXj;
import X.C930420aD7;
import X.C932890aH6;
import X.C933160aHX;
import X.C947180ae9;
import X.C947190aeA;
import X.C947280aeJ;
import X.C947290aeK;
import X.C947310aeM;
import X.C947380aeT;
import X.C947410aeW;
import X.C947540aej;
import X.C947640aet;
import X.C947730af2;
import X.C947740af3;
import X.C947760af5;
import X.C947770af6;
import X.C947820afB;
import X.C947860afF;
import X.C947890afI;
import X.C947900afJ;
import X.C947910afK;
import X.C947920afL;
import X.C947930afM;
import X.C948000afT;
import X.C948070afa;
import X.C948100afd;
import X.C948110afe;
import X.C948120aff;
import X.C948130afg;
import X.C948250afs;
import X.C948320afz;
import X.C948390ag6;
import X.C948420ag9;
import X.C948440agB;
import X.C948470agE;
import X.C948490agG;
import X.C948500agH;
import X.C948570agO;
import X.C948600agR;
import X.C948670agY;
import X.C948680agZ;
import X.C948740agf;
import X.C948770agi;
import X.C948820agn;
import X.C948840agp;
import X.C948850agq;
import X.C948880agt;
import X.C948900agv;
import X.C948920agx;
import X.C948980ah3;
import X.C949120ahH;
import X.C949160ahL;
import X.C949190ahO;
import X.C949210ahQ;
import X.C949440ahn;
import X.C950330ajE;
import X.C950530ajY;
import X.C956400at1;
import X.InterfaceC500170Jci;
import X.InterfaceC947260aeH;
import X.InterfaceC948580agP;
import X.InterfaceC949680aiB;
import X.InterfaceC949960aid;
import X.InterfaceC956410at2;
import Y.ACListenerS35S0200000_22;
import Y.AObjectS78S0200000_22;
import android.content.Context;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.dynamic.ComponentsAlertModalAlertModalKt;
import com.bytedance.android.dynamic.ComponentsFansFansKt;
import com.bytedance.android.dynamic.ComponentsHistoryListIndexKt;
import com.bytedance.android.dynamic.ComponentsImageViewLiveImageViewKt;
import com.bytedance.android.dynamic.ComponentsRecentVideoListIndexKt;
import com.bytedance.android.dynamic.LiveDynamicActivity;
import com.bytedance.android.dynamic.LiveDynamicPageFetchType;
import com.bytedance.android.dynamic.TabItemKey;
import com.bytedance.android.dynamic.UtilsReportKt;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData;
import com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAudienceData;
import com.bytedance.android.dynamic.model.HTSLivePaidLiveContainer;
import com.bytedance.android.gamecp.common.utils.AnimationStatus;
import com.bytedance.android.gamecp_business_impl.service.anchor.GamePromoteFeedAnchorImpl;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.platformplayer.effect.IPlayerEffectHelper;
import com.bytedance.android.live.platformplayer.service.ILivePlatformPlayerService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.helper.LiveRoomEnvProvider;
import com.bytedance.android.livesdk.chatroom.model.LiveEndInfo;
import com.bytedance.android.livesdk.chatroom.model.RecommendedRooms;
import com.bytedance.android.livesdk.dsl.api.IDSLManagerService;
import com.bytedance.android.livesdk.feedback.condition.observer.PublicScreenEmojiObserver;
import com.bytedance.android.livesdk.feedback.service.RoomPublicScreenEmojiFeedbackConfig;
import com.bytedance.android.livesdk.player.LivePlayerService;
import com.bytedance.android.livesdk.player.PlayerLoggerNextLiveData;
import com.bytedance.android.livesdk.player.extrarender.RevenueExtraRenderController;
import com.bytedance.android.livesdk.player.statehandler.PlayingStateHandler;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerEventObserver;
import com.bytedance.android.livesdkapi.roomplayer.LiveRequest;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.livesdk.impl.VrPerviewEffectInitilizer;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.base.VHWidgetManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.salamander.endlive.ComponentsCloseKt;
import com.bytedance.salamander.endlive.ComponentsRankKt;
import com.bytedance.salamander.endlive.EndLiveDynamicTag;
import com.bytedance.salamander.endlive.FOLLOW_ANIMATION;
import com.bytedance.salamander.endlive.UrgeState;
import com.bytedance.sdk.xbridge.cn.registry.core.IDLXBridgeMethod;
import com.relax.relaxframework.AlignItems;
import com.relax.relaxframework.AttributeNumberValuePattern;
import com.relax.relaxframework.CSSModifierProperty;
import com.relax.relaxframework.ElementAttribute;
import com.relax.relaxframework.EventKey;
import com.relax.relaxframework.FlexDirection;
import com.relax.relaxframework.ImageMode;
import com.relax.relaxframework.JustifyContent;
import com.relax.relaxframework.LinearCrossGravity;
import com.relax.relaxframework.LinearOrientation;
import com.relax.relaxframework.ModifierEngine;
import com.relax.relaxframework.ModifierValuePattern;
import com.relax.relaxframework.ModifierValue_FontWeight;
import com.relax.relaxframework.ModifierValue_Overflow;
import com.relax.relaxframework.ModifierValue_TextOverflow;
import com.relax.relaxframework.ModifierValue_WhiteSpace;
import com.relax.relaxframework.PositionOffset_Type___;
import com.relax.relaxframework.RelaxFrameworkKt;
import com.relax.relaxframework.RxAttributedElementImpl;
import com.relax.relaxframework.RxElementImpl;
import com.relax.relaxframework.RxTextImpl;
import com.relax.relaxframework.TapEvent;
import com.relax.runtime.gen.CommonCallback;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.playlet.commonfeed.AWEShowRelaxComponentsCountDownContentKt;
import com.ss.android.ugc.aweme.playlet.commonfeed.AWEShowRelaxComponentsDotSeparatorKt;
import com.ss.android.ugc.aweme.playlet.commonfeed.AWEShowRelaxComponentsIconKt;
import com.ss.android.ugc.aweme.playlet.commonfeed.AWEShowRelaxComponentsMainContentKt;
import com.ss.android.ugc.aweme.playlet.commonfeed.AWEShowRelaxComponentsRightButtonKt;
import com.ss.android.ugc.aweme.playlet.commonfeed.AWEShowRelaxComponentsTagKt;
import com.ss.android.ugc.aweme.playlet.commonfeed.AWEShowRelaxComponentsTitleKt;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.xtab.newtab.component.LiveSkyLightComponent;
import com.ss.android.ugc.aweme.xtab.newtab.util.LiveChannelLogger;
import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshType;
import com.xiaomi.camera.sdk.BuildConfig;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public class ALambdaS296S0300000_22 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(C522860KVt c522860KVt, C522860KVt c522860KVt2, Map<String, ? extends Object> map, IDLXBridgeMethod.Callback callback) {
        super(0);
        this.$t = callback;
        this.l0 = c522860KVt;
        this.l2 = c522860KVt2;
        this.l1 = map;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS296S0300000_22(C902420ZLp c902420ZLp, VrPerviewEffectInitilizer vrPerviewEffectInitilizer, ILivePlayerClient iLivePlayerClient, int i) {
        super(0);
        this.$t = i;
        this.l0 = c902420ZLp;
        this.l2 = vrPerviewEffectInitilizer;
        this.l1 = iLivePlayerClient;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS296S0300000_22(C0ZQE c0zqe, C0ZQF c0zqf, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l2 = c0zqe;
        this.l1 = c0zqf;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS296S0300000_22(C0ZQS c0zqs, C0ZQV c0zqv, Boolean bool, int i) {
        super(0);
        this.$t = i;
        this.l2 = c0zqs;
        this.l1 = c0zqv;
        this.l0 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS296S0300000_22(C933160aHX c933160aHX, LiveSkyLightComponent liveSkyLightComponent, C932890aH6 c932890aH6, int i) {
        super(0);
        this.$t = i;
        this.l1 = c933160aHX;
        this.l2 = liveSkyLightComponent;
        this.l0 = c932890aH6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(C947180ae9 c947180ae9, C947180ae9 c947180ae92, C947190aeA c947190aeA, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = c947180ae9;
        this.l2 = c947180ae92;
        this.l0 = c947190aeA;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(C947190aeA c947190aeA, C947190aeA c947190aeA2, Ref.ObjectRef<String> objectRef, Function1<? super Function1<? super String, String>, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l0 = c947190aeA;
        this.l2 = c947190aeA2;
        this.l1 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(C947280aeJ c947280aeJ, C947280aeJ c947280aeJ2, WeakReference<C947280aeJ> weakReference, Function0<Boolean> function0) {
        super(0);
        this.$t = function0;
        this.l1 = c947280aeJ;
        this.l2 = c947280aeJ2;
        this.l0 = weakReference;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(C947730af2 c947730af2, C947730af2 c947730af22, Function0<Boolean> function0, WeakReference<C947730af2> weakReference) {
        super(0);
        this.$t = weakReference;
        this.l1 = c947730af2;
        this.l0 = c947730af22;
        this.l2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(C948000afT c948000afT, C948000afT c948000afT2, Ref.BooleanRef booleanRef, Ref.ObjectRef<C947920afL> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l2 = c948000afT;
        this.l0 = c948000afT2;
        this.l1 = booleanRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(C948070afa c948070afa, C948070afa c948070afa2, Function0<Long> function0, Function0<String> function02) {
        super(0);
        this.$t = function02;
        this.l0 = c948070afa;
        this.l2 = c948070afa2;
        this.l1 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(C948110afe c948110afe, C948110afe c948110afe2, Function0<Long> function0, Function0<String> function02) {
        super(0);
        this.$t = function02;
        this.l1 = c948110afe;
        this.l0 = c948110afe2;
        this.l2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(InterfaceC948580agP interfaceC948580agP, InterfaceC948580agP interfaceC948580agP2, Function0<String> function0, Function0<String> function02) {
        super(0);
        this.$t = function02;
        this.l2 = interfaceC948580agP;
        this.l0 = interfaceC948580agP2;
        this.l1 = function0;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS296S0300000_22(X.C948600agR r3, X.C948600agR r4, kotlin.jvm.functions.Function0<? extends com.bytedance.android.dynamic.TabItemKey> r5, kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function1<? super java.lang.Boolean, java.lang.Boolean>, kotlin.Unit> r6) {
        /*
            r2 = this;
            r2.$t = r6
            int r6 = 30 - r6
            if (r6 == 0) goto L12
            r1 = r2
            r1.l1 = r3
            r1.l2 = r4
            r1.l0 = r5
            r0 = 0
        Le:
            r1.<init>(r0)
            return
        L12:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r1.l2 = r5
            r0 = 0
            goto Le
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS296S0300000_22.<init>(X.0agR, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(C948840agp c948840agp, C948840agp<Object> c948840agp2, ArrayList<Object> arrayList, C948820agn<Object> c948820agn) {
        super(0);
        this.$t = c948820agn;
        this.l1 = c948840agp;
        this.l0 = c948840agp2;
        this.l2 = arrayList;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(C948850agq c948850agq, C948850agq<Object> c948850agq2, Function0<Object> function0, Function0<Integer> function02) {
        super(0);
        this.$t = function02;
        this.l2 = c948850agq;
        this.l1 = c948850agq2;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(C949190ahO c949190ahO, C949190ahO c949190ahO2, Function0<HTSLivePaidLiveContainer> function0, Function0<Boolean> function02) {
        super(0);
        this.$t = function02;
        this.l2 = c949190ahO;
        this.l0 = c949190ahO2;
        this.l1 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS296S0300000_22(GamePromoteFeedAnchorImpl gamePromoteFeedAnchorImpl, VideoItemParams videoItemParams, QUIModuleBusinessScene qUIModuleBusinessScene, int i) {
        super(0);
        this.$t = i;
        this.l2 = gamePromoteFeedAnchorImpl;
        this.l1 = videoItemParams;
        this.l0 = qUIModuleBusinessScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS296S0300000_22(RoomPublicScreenEmojiFeedbackConfig roomPublicScreenEmojiFeedbackConfig, C904080ZRz c904080ZRz, DataCenter dataCenter, int i) {
        super(0);
        this.$t = i;
        this.l2 = roomPublicScreenEmojiFeedbackConfig;
        this.l1 = c904080ZRz;
        this.l0 = dataCenter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS296S0300000_22(PlayingStateHandler playingStateHandler, LiveRequest liveRequest, C905480ZXj c905480ZXj, int i) {
        super(0);
        this.$t = i;
        this.l2 = playingStateHandler;
        this.l0 = liveRequest;
        this.l1 = c905480ZXj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS296S0300000_22(VHWidget vHWidget, VHWidgetManager vHWidgetManager, Room room, int i) {
        super(0);
        this.$t = i;
        this.l1 = vHWidget;
        this.l2 = vHWidgetManager;
        this.l0 = room;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(Function0 function0, Function0<LiveEndInfo> function02, C947180ae9 c947180ae9, Function0<? extends ArrayList<String>> function03) {
        super(0);
        this.$t = function03;
        this.l1 = function0;
        this.l2 = function02;
        this.l0 = c947180ae9;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(Function0 function0, Function0<Boolean> function02, C947190aeA c947190aeA, C947180ae9 c947180ae9) {
        super(0);
        this.$t = c947180ae9;
        this.l2 = function0;
        this.l1 = function02;
        this.l0 = c947190aeA;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(Function0 function0, Function0<Boolean> function02, C947740af3 c947740af3, WeakReference<C947740af3> weakReference) {
        super(0);
        this.$t = weakReference;
        this.l0 = function0;
        this.l1 = function02;
        this.l2 = c947740af3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(Function0 function0, Function0<? extends FOLLOW_ANIMATION> function02, C947920afL c947920afL, C947920afL c947920afL2) {
        super(0);
        this.$t = c947920afL2;
        this.l0 = function0;
        this.l2 = function02;
        this.l1 = c947920afL;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(Function0 function0, Function0<Integer> function02, C948490agG c948490agG, Function0<Integer> function03) {
        super(0);
        this.$t = function03;
        this.l0 = function0;
        this.l2 = function02;
        this.l1 = c948490agG;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(Function0 function0, Function0<C948570agO> function02, InterfaceC948580agP interfaceC948580agP, Function0<Boolean> function03) {
        super(0);
        this.$t = function03;
        this.l2 = function0;
        this.l0 = function02;
        this.l1 = interfaceC948580agP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(Function0 function0, Function0<? extends TabItemKey> function02, C948600agR c948600agR, Function1<? super Function1<? super TabItemKey, ? extends TabItemKey>, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = function0;
        this.l0 = function02;
        this.l2 = c948600agR;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(Function0 function0, Function0<Object> function02, C948670agY c948670agY, Function1<Object, String> function1) {
        super(0);
        this.$t = function1;
        this.l0 = function0;
        this.l2 = function02;
        this.l1 = c948670agY;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(Function0 function0, Function0<Boolean> function02, InterfaceC949680aiB interfaceC949680aiB, Function0<Long> function03) {
        super(0);
        this.$t = function03;
        this.l1 = function0;
        this.l0 = function02;
        this.l2 = interfaceC949680aiB;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(Function0 function0, Function0<Double> function02, RxAttributedElementImpl rxAttributedElementImpl, ElementAttribute elementAttribute) {
        super(0);
        this.$t = elementAttribute;
        this.l1 = function0;
        this.l2 = function02;
        this.l0 = rxAttributedElementImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(Function0 function0, Function0<Boolean> function02, Function0<Boolean> function03, C947290aeK c947290aeK) {
        super(0);
        this.$t = c947290aeK;
        this.l0 = function0;
        this.l2 = function02;
        this.l1 = function03;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(Function0 function0, Function0<Boolean> function02, Function0<C948570agO> function03, InterfaceC948580agP interfaceC948580agP) {
        super(0);
        this.$t = interfaceC948580agP;
        this.l1 = function0;
        this.l2 = function02;
        this.l0 = function03;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(Function0 function0, Function0<? extends ArrayList<C949160ahL>> function02, Function0<? extends ArrayList<ArrayList<C949160ahL>>> function03, C948820agn<C949160ahL> c948820agn) {
        super(0);
        this.$t = c948820agn;
        this.l1 = function0;
        this.l0 = function02;
        this.l2 = function03;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS296S0300000_22(kotlin.jvm.functions.Function0 r3, kotlin.jvm.functions.Function0<java.lang.Boolean> r4, kotlin.jvm.functions.Function0<java.lang.Boolean> r5, kotlin.jvm.functions.Function0<java.lang.Boolean> r6) {
        /*
            r2 = this;
            r2.$t = r6
            switch(r6) {
                case 4: goto L2c;
                case 5: goto L2c;
                case 11: goto L23;
                case 33: goto L1a;
                case 34: goto L1a;
                case 36: goto L1a;
                case 37: goto L1a;
                case 54: goto L1a;
                case 55: goto L1a;
                case 61: goto L11;
                case 66: goto L1a;
                case 77: goto L1a;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.l0 = r3
            r1.l2 = r4
            r1.l1 = r5
            r0 = 0
        Ld:
            r1.<init>(r0)
            return
        L11:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r1.l2 = r5
            r0 = 0
            goto Ld
        L1a:
            r1 = r2
            r1.l2 = r3
            r1.l1 = r4
            r1.l0 = r5
            r0 = 0
            goto Ld
        L23:
            r1 = r2
            r1.l1 = r3
            r1.l0 = r4
            r1.l2 = r5
            r0 = 0
            goto Ld
        L2c:
            r1 = r2
            r1.l2 = r3
            r1.l0 = r4
            r1.l1 = r5
            r0 = 0
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS296S0300000_22.<init>(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(Function0 function0, Function0<Integer> function02, Function0<String> function03, Function1<? super TapEvent, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l2 = function0;
        this.l1 = function02;
        this.l0 = function03;
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public ALambdaS296S0300000_22(kotlin.jvm.functions.Function0 r3, kotlin.jvm.functions.Function0<java.lang.Boolean> r4, kotlin.jvm.functions.Function1<? super java.lang.Long, kotlin.Unit> r5, kotlin.jvm.functions.Function0<com.bytedance.android.dynamic.model.HTSLiveLiveDynamicDetailsForAnchorData> r6) {
        /*
            r2 = this;
            r2.$t = r6
            switch(r6) {
                case 0: goto L2c;
                case 1: goto L23;
                case 9: goto L1a;
                case 16: goto L1a;
                case 17: goto L23;
                case 23: goto L11;
                case 51: goto L2c;
                default: goto L5;
            }
        L5:
            r1 = r2
            r1.l0 = r3
            r1.l1 = r4
            r1.l2 = r5
            r0 = 0
        Ld:
            r1.<init>(r0)
            return
        L11:
            r1 = r2
            r1.l1 = r3
            r1.l2 = r4
            r1.l0 = r5
            r0 = 0
            goto Ld
        L1a:
            r1 = r2
            r1.l2 = r3
            r1.l0 = r4
            r1.l1 = r5
            r0 = 0
            goto Ld
        L23:
            r1 = r2
            r1.l0 = r3
            r1.l2 = r4
            r1.l1 = r5
            r0 = 0
            goto Ld
        L2c:
            r1 = r2
            r1.l2 = r3
            r1.l1 = r4
            r1.l0 = r5
            r0 = 0
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS296S0300000_22.<init>(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function0, int):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(Function0 function0, Function0<Boolean> function02, Function1<? super Function1<? super Boolean, Boolean>, Unit> function1, Function1<? super Boolean, Unit> function12) {
        super(0);
        this.$t = function12;
        this.l1 = function0;
        this.l2 = function02;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(Function0 function0, Function0<Integer> function02, Ref.ObjectRef<ArrayList<Integer>> objectRef, Function0<Integer> function03) {
        super(0);
        this.$t = function03;
        this.l1 = function0;
        this.l0 = function02;
        this.l2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(Function0 function0, Function0<HTSLivePaidLiveContainer> function02, Ref.ObjectRef<String> objectRef, Ref.LongRef longRef) {
        super(0);
        this.$t = longRef;
        this.l1 = function0;
        this.l0 = function02;
        this.l2 = objectRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(Function1 function1, Function1<? super Long, String> function12, Function0<C948570agO> function0, Function0<Boolean> function02) {
        super(0);
        this.$t = function02;
        this.l2 = function1;
        this.l1 = function12;
        this.l0 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(Function1 function1, Function1<? super TapEvent, Unit> function12, Function1<? super TapEvent, Unit> function13, Function0<HTSLiveLiveDynamicDetailsForAnchorData> function0) {
        super(0);
        this.$t = function0;
        this.l2 = function1;
        this.l1 = function12;
        this.l0 = function13;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(Function2 function2, Function2<? super T, ? super Function0<? extends ArrayList<InterfaceC500170Jci>>, ? extends InterfaceC500170Jci> function22, T t2, Function0<? extends ArrayList<InterfaceC500170Jci>> function0) {
        super(0);
        this.$t = function0;
        this.l0 = function2;
        this.l2 = function22;
        this.l1 = t2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Function1<? super Function1<? super UrgeState, ? extends UrgeState>, Unit> function1, Ref.ObjectRef<C947290aeK> objectRef) {
        super(0);
        this.$t = objectRef;
        this.l0 = booleanRef;
        this.l2 = booleanRef2;
        this.l1 = function1;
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
            case 14:
                return invoke$14(this);
            case 15:
                return invoke$15(this);
            case 16:
                return invoke$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this);
            case 18:
                return invoke$18(this);
            case 19:
                return invoke$19(this);
            case 20:
                return invoke$20(this);
            case 21:
                return invoke$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this);
            case 24:
                return invoke$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this);
            case 26:
                return invoke$26(this);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this);
            case 28:
                return invoke$28(this);
            case 29:
                return invoke$29(this);
            case 30:
                return invoke$30(this);
            case 31:
                return invoke$31(this);
            case 32:
                return invoke$32(this);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this);
            case 40:
                return invoke$40(this);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this);
            case 48:
                return invoke$48(this);
            case 49:
                return invoke$49(this);
            case 50:
                return invoke$50(this);
            case 51:
                return invoke$51(this);
            case 52:
                return invoke$52(this);
            case 53:
                return invoke$53(this);
            case 54:
                return invoke$54(this);
            case 55:
                return invoke$55(this);
            case 56:
                return invoke$56(this);
            case 57:
                return invoke$57(this);
            case 58:
                return invoke$58(this);
            case GsonReflectExperiment.GSON_LAUNCH_TYPE_ALL /* 59 */:
                return invoke$59(this);
            case 60:
                return invoke$60(this);
            case 61:
                return invoke$61(this);
            case BaseNotice.CREATOR /* 62 */:
                return invoke$62(this);
            case IMOptSubThreadExperiment.ALL_OPEN /* 63 */:
                return invoke$63(this);
            case 64:
                return invoke$64(this);
            case 65:
                return invoke$65(this);
            case 66:
                return invoke$66(this);
            case 67:
                return invoke$67(this);
            case 68:
                return invoke$68(this);
            case 69:
                return invoke$69(this);
            case 70:
                return invoke$70(this);
            case 71:
                return invoke$71(this);
            case 72:
                return invoke$72(this);
            case 73:
                return invoke$73(this);
            case 74:
                return invoke$74(this);
            case 75:
                return invoke$75(this);
            case 76:
                return invoke$76(this);
            case 77:
                return invoke$77(this);
            case 78:
                return invoke$78(this);
            case 79:
                return invoke$79(this);
            case 80:
                return invoke$80(this);
            case 81:
                return invoke$81(this);
            case 82:
                return invoke$82(this);
            case 83:
                return invoke$83(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        GamePromoteFeedAnchorImpl gamePromoteFeedAnchorImpl = (GamePromoteFeedAnchorImpl) aLambdaS296S0300000_22.l2;
        gamePromoteFeedAnchorImpl.f = true;
        if (gamePromoteFeedAnchorImpl.g) {
            gamePromoteFeedAnchorImpl.LJJIJIIJI((VideoItemParams) aLambdaS296S0300000_22.l1, (QUIModuleBusinessScene) aLambdaS296S0300000_22.l0, "anchor_entrance_real_show");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        C0ZQE.LJ((C0ZQE) aLambdaS296S0300000_22.l2, (C0ZQF) aLambdaS296S0300000_22.l1, true, false, (JSONObject) aLambdaS296S0300000_22.l0, 4);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        new C534060KqH().realHandle((C522860KVt) aLambdaS296S0300000_22.l0, (Map) aLambdaS296S0300000_22.l2, (IDLXBridgeMethod.Callback) aLambdaS296S0300000_22.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        if (((Function0) aLambdaS296S0300000_22.l0).invoke() == FOLLOW_ANIMATION.FOLLOWING) {
            return (C947920afL) aLambdaS296S0300000_22.l2;
        }
        return (C947920afL) aLambdaS296S0300000_22.l1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        if (!((Boolean) ((Function0) aLambdaS296S0300000_22.l0).invoke()).booleanValue()) {
            return (C947920afL) aLambdaS296S0300000_22.l2;
        }
        return (C947920afL) aLambdaS296S0300000_22.l1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$59(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ((C947190aeA) aLambdaS296S0300000_22.l0).LIZLLL.LJIIIZ(new ALambdaS492S0200000_19((Ref.ObjectRef) aLambdaS296S0300000_22.l2, (Ref.ObjectRef<AnimationStatus>) aLambdaS296S0300000_22.l1, (Function1<? super String, Unit>) 13));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$67(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        Object objInvoke = ((C948850agq) aLambdaS296S0300000_22.l2).LIZIZ.invoke((Function0) aLambdaS296S0300000_22.l1, (Function0) aLambdaS296S0300000_22.l0);
        Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type com.relax.relaxframework.RxElementImpl");
        return (RxElementImpl) objInvoke;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        return (InterfaceC500170Jci) ((Function2) aLambdaS296S0300000_22.l0).invoke(aLambdaS296S0300000_22.l2, (Function0) aLambdaS296S0300000_22.l1);
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ((RxAttributedElementImpl) aLambdaS296S0300000_22.l2).LJIJJ((ElementAttribute) aLambdaS296S0300000_22.l0, ((Number) ((Function0) aLambdaS296S0300000_22.l1).invoke()).doubleValue(), AttributeNumberValuePattern.DOUBLE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ((RxAttributedElementImpl) aLambdaS296S0300000_22.l2).LJIJJ((ElementAttribute) aLambdaS296S0300000_22.l0, ((Number) ((Function0) aLambdaS296S0300000_22.l1).invoke()).intValue(), AttributeNumberValuePattern.INT);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ((RxAttributedElementImpl) aLambdaS296S0300000_22.l2).LJIJJLI((ElementAttribute) aLambdaS296S0300000_22.l0, (String) ((Function0) aLambdaS296S0300000_22.l1).invoke());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ((C948670agY) aLambdaS296S0300000_22.l2).LJIL((String) ((Function1) aLambdaS296S0300000_22.l1).invoke(((Function0) aLambdaS296S0300000_22.l0).invoke()));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        InterfaceC500170Jci interfaceC500170JciLJIIL = RelaxFrameworkKt.LJIIL(AWEShowRelaxComponentsRightButtonKt.LIZ, new C948000afT((Function0) aLambdaS296S0300000_22.l2, (Function0) aLambdaS296S0300000_22.l1, (Function0) aLambdaS296S0300000_22.l0), null);
        Intrinsics.checkNotNull(interfaceC500170JciLJIIL, "null cannot be cast to non-null type com.relax.relaxframework.RxElement");
        return interfaceC500170JciLJIIL;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ((Function0) aLambdaS296S0300000_22.l2, new ALambdaS547S0200000_22((Function1) aLambdaS296S0300000_22.l1, (Function1<? super Long, Unit>) aLambdaS296S0300000_22.l0, (Function0<HTSLiveLiveDynamicDetailsForAnchorData>) 7)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ(RelaxFrameworkKt.LJIIJJI(new ALambdaS853S0100000_22((Function0) aLambdaS296S0300000_22.l0, (Function0<Boolean>) 15)), new ALambdaS547S0200000_22((Function1) aLambdaS296S0300000_22.l2, (Function1<? super Long, Unit>) aLambdaS296S0300000_22.l1, (Function0<HTSLiveLiveDynamicDetailsForAnchorData>) 8)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        boolean z;
        if (((Boolean) ((Function0) aLambdaS296S0300000_22.l1).invoke()).booleanValue()) {
            if (C948920agx.LJ((ArrayList) ((Function0) aLambdaS296S0300000_22.l0).invoke()) == 0 && !((Boolean) ((Function0) aLambdaS296S0300000_22.l2).invoke()).booleanValue()) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
        return Boolean.FALSE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIL(ComponentsAlertModalAlertModalKt.LIZ, new C499840JcB(((Boolean) ((Function0) aLambdaS296S0300000_22.l1).invoke()).booleanValue(), (Function1) aLambdaS296S0300000_22.l2, (Function1) aLambdaS296S0300000_22.l0), null));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ((Function0) aLambdaS296S0300000_22.l2, new ALambdaS547S0200000_22((Function1) aLambdaS296S0300000_22.l0, (Function1<? super Long, Unit>) aLambdaS296S0300000_22.l1, (Function0<HTSLiveLiveDynamicDetailsForAnchorData>) 54)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ((Function0) aLambdaS296S0300000_22.l0, new ALambdaS547S0200000_22((Function1) aLambdaS296S0300000_22.l2, (Function1<? super Long, Unit>) aLambdaS296S0300000_22.l1, (Function0<HTSLiveLiveDynamicDetailsForAnchorData>) 59)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ((Function0) aLambdaS296S0300000_22.l0, new ALambdaS547S0200000_22((C947740af3) aLambdaS296S0300000_22.l1, (C947740af3) aLambdaS296S0300000_22.l2, (WeakReference<C947740af3>) 12)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ((Function0) aLambdaS296S0300000_22.l1, new ALambdaS547S0200000_22((Function0) aLambdaS296S0300000_22.l2, (Function0<C948570agO>) aLambdaS296S0300000_22.l0, (InterfaceC948580agP) 60)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ(new ALambdaS853S0100000_22((Function0) aLambdaS296S0300000_22.l1, (Function0<Boolean>) 217), new ALambdaS547S0200000_22((Function0) aLambdaS296S0300000_22.l0, (Function0<Boolean>) aLambdaS296S0300000_22.l2, (C948820agn<Integer>) 64)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ(new ALambdaS835S0100000_4((Function0) aLambdaS296S0300000_22.l1, (Function0<? extends JSONObject>) 15), new ALambdaS547S0200000_22((InterfaceC949680aiB) aLambdaS296S0300000_22.l0, (InterfaceC949680aiB) aLambdaS296S0300000_22.l2, (Function0<Long>) 71)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        if (((TabItemKey) ((Function0) aLambdaS296S0300000_22.l1).invoke()).getValue() == TabItemKey.None.getValue() && C948920agx.LJ(((C948600agR) aLambdaS296S0300000_22.l0).LIZ.invoke()) > 0) {
            ((Function1) aLambdaS296S0300000_22.l2).invoke(new ALambdaS906S0100000_22((C948600agR) aLambdaS296S0300000_22.l0, 34));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIILLIIL(((C948600agR) aLambdaS296S0300000_22.l1).LIZ, new ALambdaS598S0200000_22((Function0) aLambdaS296S0300000_22.l2, (Function0<? extends TabItemKey>) aLambdaS296S0300000_22.l0, (Function1<? super C948390ag6, Unit>) 3)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIL(ComponentsFansFansKt.LIZ, new C948420ag9((Function0) aLambdaS296S0300000_22.l2, (Function0) aLambdaS296S0300000_22.l1, (Function0) aLambdaS296S0300000_22.l0), null));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        if (((RoomPublicScreenEmojiFeedbackConfig) aLambdaS296S0300000_22.l2).LIZLLL(((C904080ZRz) aLambdaS296S0300000_22.l1).LIZ) != null) {
            return new PublicScreenEmojiObserver((RoomPublicScreenEmojiFeedbackConfig) aLambdaS296S0300000_22.l2, (C904080ZRz) aLambdaS296S0300000_22.l1, (DataCenter) aLambdaS296S0300000_22.l0);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        IPlayerEffectHelper iPlayerEffectHelperEffectHelper;
        ALogger.d("LiveVrEffect", "plugin load success");
        ILivePlatformPlayerService iLivePlatformPlayerService = (ILivePlatformPlayerService) ServiceManager.getService(ILivePlatformPlayerService.class);
        if (iLivePlatformPlayerService != null && (iPlayerEffectHelperEffectHelper = iLivePlatformPlayerService.effectHelper()) != null) {
            iPlayerEffectHelperEffectHelper.prepare();
        }
        long j = ((C902420ZLp) aLambdaS296S0300000_22.l0).LIZJ;
        if (j > 0) {
            VrPerviewEffectInitilizer vrPerviewEffectInitilizer = (VrPerviewEffectInitilizer) aLambdaS296S0300000_22.l2;
            ILivePlayerClient iLivePlayerClient = (ILivePlayerClient) aLambdaS296S0300000_22.l1;
            String strValueOf = String.valueOf(j);
            vrPerviewEffectInitilizer.getClass();
            VrPerviewEffectInitilizer.LIZIZ(iLivePlayerClient, strValueOf);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        VHWidget vHWidget = (VHWidget) aLambdaS296S0300000_22.l1;
        ALambdaS245S0300000_22 aLambdaS245S0300000_22 = new ALambdaS245S0300000_22((VHWidgetManager) aLambdaS296S0300000_22.l2, (Room) aLambdaS296S0300000_22.l0, vHWidget, 23);
        vHWidget.getClass();
        vHWidget.li(new ALambdaS495S0200000_22(vHWidget, (VHWidget) aLambdaS245S0300000_22, (Function1<? super Class<? extends VHWidget>, ? extends VHWidget>) 57));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIL(RelaxFrameworkKt.LJII, new C949210ahQ(null), new ALambdaS296S0300000_22((Function0) aLambdaS296S0300000_22.l2, (Function0<Boolean>) aLambdaS296S0300000_22.l0, (Function0<Boolean>) aLambdaS296S0300000_22.l1, (Function0<Boolean>) 4)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ((Function0) aLambdaS296S0300000_22.l0, new ALambdaS547S0200000_22((Function1) aLambdaS296S0300000_22.l1, (Function1<? super Long, Unit>) aLambdaS296S0300000_22.l2, (Function0<HTSLiveLiveDynamicDetailsForAnchorData>) BuildConfig.VERSION_CODE)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ((Function0) aLambdaS296S0300000_22.l2, new ALambdaS547S0200000_22((Function1) aLambdaS296S0300000_22.l1, (Function1<? super Long, Unit>) aLambdaS296S0300000_22.l0, (Function0<HTSLiveLiveDynamicDetailsForAnchorData>) 128)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        boolean z;
        if (!((Boolean) ((Function0) aLambdaS296S0300000_22.l0).invoke()).booleanValue() && !((Boolean) ((Function0) aLambdaS296S0300000_22.l2).invoke()).booleanValue() && !C948920agx.LJFF(((C947290aeK) aLambdaS296S0300000_22.l1).LIZIZ.invoke(), EndLiveDynamicTag.APPOINTMENT_V2.getValue())) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$53(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ((Ref.BooleanRef) aLambdaS296S0300000_22.l0).element = true;
        ((Function1) aLambdaS296S0300000_22.l2).invoke(AFLambdaS377S0000000_19.get$arr$(119));
        T t2 = ((Ref.ObjectRef) aLambdaS296S0300000_22.l1).element;
        Intrinsics.checkNotNull(t2);
        C947180ae9 c947180ae9 = ((C947290aeK) t2).LJFF;
        if (c947180ae9 != null) {
            c947180ae9.LJII("livesdk_update_reward_button_show");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ((Function0) aLambdaS296S0300000_22.l0, new ALambdaS547S0200000_22((C947730af2) aLambdaS296S0300000_22.l1, (C947730af2) aLambdaS296S0300000_22.l2, (WeakReference<C947730af2>) 19)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ(RelaxFrameworkKt.LJIIJJI(new ALambdaS853S0100000_22((Function0) aLambdaS296S0300000_22.l0, (Function0<Boolean>) 584)), new ALambdaS547S0200000_22((Function0) aLambdaS296S0300000_22.l1, (Function0<HTSLiveLiveDynamicDetailsForAnchorData>) aLambdaS296S0300000_22.l2, (Function0<HTSLiveLiveDynamicDetailsForAudienceData>) 149)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIL(ComponentsRankKt.LIZ, new C947410aeW((Function0) aLambdaS296S0300000_22.l1, (Function0) aLambdaS296S0300000_22.l0), null));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ(RelaxFrameworkKt.LJIIJJI(new ALambdaS853S0100000_22((Function0) aLambdaS296S0300000_22.l0, (Function0<Boolean>) 587)), new ALambdaS296S0300000_22((Function0) aLambdaS296S0300000_22.l1, (Function0<LiveEndInfo>) aLambdaS296S0300000_22.l2, (C947180ae9) aLambdaS296S0300000_22.l0, (Function0<? extends ArrayList<String>>) 63)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        boolean z;
        if (((Boolean) ((Function0) aLambdaS296S0300000_22.l2).invoke()).booleanValue() && !((Boolean) ((Function0) aLambdaS296S0300000_22.l1).invoke()).booleanValue() && !C948920agx.LJFF((ArrayList) ((Function0) aLambdaS296S0300000_22.l0).invoke(), EndLiveDynamicTag.LIVE_TAB.getValue())) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        C948070afa c948070afa = (C948070afa) aLambdaS296S0300000_22.l0;
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ(c948070afa.LIZ, new ALambdaS296S0300000_22(c948070afa, (C948070afa) aLambdaS296S0300000_22.l2, (Function0<Long>) aLambdaS296S0300000_22.l1, (Function0<String>) 81)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        rxTextImplInvoke.LJIJI(C948920agx.LJIIJJI((C947890afI) aLambdaS296S0300000_22.l0, C948980ah3.LIZ(new ALambdaS853S0100000_22((Function0) aLambdaS296S0300000_22.l1, (Function0<Boolean>) 126))));
        rxTextImplInvoke.LJJIFFI(RelaxFrameworkKt.LJIIJJI(new ALambdaS853S0100000_22((C948120aff) aLambdaS296S0300000_22.l2, NitaOptAB.OPEN_ALL)));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(rxTextImplInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        boolean z = true;
        if (((Number) ((Function0) aLambdaS296S0300000_22.l0).invoke()).intValue() != C948920agx.LJ(((C948490agG) aLambdaS296S0300000_22.l2).LIZJ.invoke()) - 1 && ((Number) ((Function0) aLambdaS296S0300000_22.l0).invoke()).intValue() + 1 != ((Number) ((Function0) aLambdaS296S0300000_22.l1).invoke()).intValue()) {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        C949120ahH c949120ahHInvoke = RelaxFrameworkKt.LJIIJJI.invoke();
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.FlexDirection, FlexDirection.Row.getValue());
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.JustifyContent, JustifyContent.Start.getValue());
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.AlignItems, AlignItems.End.getValue());
        c949120ahHInvoke.LJIIIZ(new ALambdaS296S0300000_22((Function1) aLambdaS296S0300000_22.l2, (Function1<? super Long, String>) aLambdaS296S0300000_22.l1, (Function0<C948570agO>) aLambdaS296S0300000_22.l0, (Function0<Boolean>) 18));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c949120ahHInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        C949120ahH c949120ahHInvoke = RelaxFrameworkKt.LJIIJJI.invoke();
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.FlexDirection, FlexDirection.Row.getValue());
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.JustifyContent, JustifyContent.Start.getValue());
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.AlignItems, AlignItems.End.getValue());
        c949120ahHInvoke.LJIIIZ(new ALambdaS296S0300000_22((Function0) aLambdaS296S0300000_22.l2, (Function0<C948570agO>) aLambdaS296S0300000_22.l0, (InterfaceC948580agP) aLambdaS296S0300000_22.l1, (Function0<Boolean>) 21));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c949120ahHInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        int size;
        HTSLivePaidLiveContainer hTSLivePaidLiveContainer;
        HTSLivePaidLiveContainer hTSLivePaidLiveContainer2;
        ArrayList<C948680agZ> paidLive;
        ArrayList<C948680agZ> paidLive2;
        int i = ((C949190ahO) aLambdaS296S0300000_22.l2).LIZIZ;
        IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
        HTSLivePaidLiveContainer hTSLivePaidLiveContainer3 = (HTSLivePaidLiveContainer) ((Function0) aLambdaS296S0300000_22.l0).invoke();
        boolean z = false;
        if (hTSLivePaidLiveContainer3 != null && (paidLive2 = hTSLivePaidLiveContainer3.getPaidLive()) != null) {
            size = paidLive2.size();
        } else {
            size = 0;
        }
        Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
        if (i == size - 1 && (((hTSLivePaidLiveContainer = (HTSLivePaidLiveContainer) ((Function0) aLambdaS296S0300000_22.l0).invoke()) != null && Intrinsics.areEqual(hTSLivePaidLiveContainer.getHasMore(), Boolean.TRUE)) || (((Boolean) ((Function0) aLambdaS296S0300000_22.l1).invoke()).booleanValue() && (hTSLivePaidLiveContainer2 = (HTSLivePaidLiveContainer) ((Function0) aLambdaS296S0300000_22.l0).invoke()) != null && (paidLive = hTSLivePaidLiveContainer2.getPaidLive()) != null && paidLive.size() == 2))) {
            z = true;
        }
        return Boolean.valueOf(z);
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        InterfaceC500170Jci interfaceC500170JciLJIIL = RelaxFrameworkKt.LJIIL(ComponentsImageViewLiveImageViewKt.LIZ, new C948320afz(C947760af5.LJJIII, null, (ArrayList) aLambdaS296S0300000_22.l0, null, null, null, null, 1018), null);
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        rxTextImplInvoke.LJIJI((ArrayList) aLambdaS296S0300000_22.l1);
        rxTextImplInvoke.LJJIFFI(new ALambdaS853S0100000_22((C948440agB) aLambdaS296S0300000_22.l2, 242));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(interfaceC500170JciLJIIL, rxTextImplInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS296S0300000_22 aLambdaS296S0300000_22) throws NumberFormatException {
        LiveDynamicActivity context;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String strLJFF = ((C948740agf) aLambdaS296S0300000_22.l0).LJFF();
        if (strLJFF == null) {
            strLJFF = "";
        }
        linkedHashMap.put("announcement_id", strLJFF);
        C0G04 c0g04 = new C0G04(1, 0, "setting_opt", 5, linkedHashMap);
        ALambdaS850S0100000_19 aLambdaS850S0100000_19 = new ALambdaS850S0100000_19((Function2) aLambdaS296S0300000_22.l2, (Function2<? super LiveDynamicPageFetchType, ? super Function0<Unit>, Unit>) 10);
        InterfaceC948580agP interfaceC948580agP = (InterfaceC948580agP) aLambdaS296S0300000_22.l1;
        if (interfaceC948580agP != null) {
            context = interfaceC948580agP.getContext();
        } else {
            context = null;
        }
        C950530ajY.LJ(c0g04, aLambdaS850S0100000_19, context);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        if (C948920agx.LJ(((C948600agR) aLambdaS296S0300000_22.l0).LIZ.invoke()) > 1 && ((TabItemKey) ((Function0) aLambdaS296S0300000_22.l1).invoke()).getValue() == ((C948600agR) aLambdaS296S0300000_22.l0).LIZ.invoke().get(1).LIZ.getValue()) {
            ((Function1) aLambdaS296S0300000_22.l2).invoke(AFLambdaS377S0000000_19.get$arr$(16));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$32(kotlin.jvm.internal.ALambdaS296S0300000_22 r3) {
        /*
            java.lang.Object r0 = r3.l0
            X.0ag6 r0 = (X.C948390ag6) r0
            com.bytedance.android.dynamic.TabItemKey r1 = r0.LIZ
            com.bytedance.android.dynamic.TabItemKey r0 = com.bytedance.android.dynamic.TabItemKey.Fans
            if (r1 != r0) goto L4f
            java.lang.Object r0 = r3.l1
            X.0agR r0 = (X.C948600agR) r0
            kotlin.jvm.functions.Function0<? extends java.util.ArrayList<X.0ag6>> r0 = r0.LIZ
            java.lang.Object r0 = r0.invoke()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = X.C948920agx.LJ(r0)
            r0 = 2
            r2 = 1
            if (r1 < r0) goto L4a
            java.lang.Object r0 = r3.l1
            X.0agR r0 = (X.C948600agR) r0
            kotlin.jvm.functions.Function0<? extends java.util.ArrayList<X.0ag6>> r0 = r0.LIZ
            java.lang.Object r0 = r0.invoke()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r2)
            X.0ag6 r0 = (X.C948390ag6) r0
            com.bytedance.android.dynamic.TabItemKey r1 = r0.LIZ
            java.lang.Object r0 = r3.l0
            X.0ag6 r0 = (X.C948390ag6) r0
            com.bytedance.android.dynamic.TabItemKey r0 = r0.LIZ
            if (r1 != r0) goto L4a
            java.lang.Object r0 = r3.l2
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L4f
        L4a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        L4f:
            r2 = 0
            goto L4a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS296S0300000_22.invoke$32(kotlin.jvm.internal.ALambdaS296S0300000_22):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        C948900agv c948900agvInvoke = RelaxFrameworkKt.LJIIL.invoke();
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJIFFI(100));
        c947920afL.LJIILL(RelaxFrameworkKt.LJJIFFI(100));
        c947920afL.LJJIIJ(RelaxFrameworkKt.LJJIII(16));
        c947920afL.LJJIIZ(RelaxFrameworkKt.LJJIII(16));
        c948900agvInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL));
        c948900agvInvoke.LJIIIZ(new ALambdaS296S0300000_22((Function0) aLambdaS296S0300000_22.l2, (Function0<Boolean>) aLambdaS296S0300000_22.l1, (Function0<Boolean>) aLambdaS296S0300000_22.l0, (Function0<Boolean>) 33));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c948900agvInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$35(kotlin.jvm.internal.ALambdaS296S0300000_22 r3) {
        /*
            java.lang.Object r0 = r3.l0
            X.0ag6 r0 = (X.C948390ag6) r0
            com.bytedance.android.dynamic.TabItemKey r1 = r0.LIZ
            com.bytedance.android.dynamic.TabItemKey r0 = com.bytedance.android.dynamic.TabItemKey.History
            if (r1 != r0) goto L4f
            java.lang.Object r0 = r3.l1
            X.0agR r0 = (X.C948600agR) r0
            kotlin.jvm.functions.Function0<? extends java.util.ArrayList<X.0ag6>> r0 = r0.LIZ
            java.lang.Object r0 = r0.invoke()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            int r1 = X.C948920agx.LJ(r0)
            r0 = 2
            r2 = 1
            if (r1 < r0) goto L4a
            java.lang.Object r0 = r3.l1
            X.0agR r0 = (X.C948600agR) r0
            kotlin.jvm.functions.Function0<? extends java.util.ArrayList<X.0ag6>> r0 = r0.LIZ
            java.lang.Object r0 = r0.invoke()
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            java.lang.Object r0 = r0.get(r2)
            X.0ag6 r0 = (X.C948390ag6) r0
            com.bytedance.android.dynamic.TabItemKey r1 = r0.LIZ
            java.lang.Object r0 = r3.l0
            X.0ag6 r0 = (X.C948390ag6) r0
            com.bytedance.android.dynamic.TabItemKey r0 = r0.LIZ
            if (r1 != r0) goto L4a
            java.lang.Object r0 = r3.l2
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L4f
        L4a:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r2)
            return r0
        L4f:
            r2 = 0
            goto L4a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS296S0300000_22.invoke$35(kotlin.jvm.internal.ALambdaS296S0300000_22):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIL(ComponentsRecentVideoListIndexKt.LIZ, new C948500agH((Function0) aLambdaS296S0300000_22.l2), null), RelaxFrameworkKt.LJIIL(ComponentsHistoryListIndexKt.LIZ, new C948490agG(new ALambdaS853S0100000_22((Function0) aLambdaS296S0300000_22.l2, (Function0<Boolean>) 259), (Function0) aLambdaS296S0300000_22.l1, (Function0) aLambdaS296S0300000_22.l0), null));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        C948900agv c948900agvInvoke = RelaxFrameworkKt.LJIIL.invoke();
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJIFFI(100));
        c947920afL.LJJIIZI(RelaxFrameworkKt.LJJIII(4));
        c948900agvInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL));
        c948900agvInvoke.LJIILJJIL(ElementAttribute.FlexDirection, FlexDirection.Column.getValue());
        c948900agvInvoke.LJIIIZ(new ALambdaS296S0300000_22((Function0) aLambdaS296S0300000_22.l2, (Function0<Boolean>) aLambdaS296S0300000_22.l1, (Function0<Boolean>) aLambdaS296S0300000_22.l0, (Function0<Boolean>) 36));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c948900agvInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        InterfaceC956410at2 interfaceC956410at2CreateDSLManager;
        ALogger.i("SecurityDynamicGenerator", "TriangleManagerInit");
        IDSLManagerService iDSLManagerService = (IDSLManagerService) ServiceManager.getService(IDSLManagerService.class);
        if (iDSLManagerService == null || (interfaceC956410at2CreateDSLManager = iDSLManagerService.createDSLManager((Context) aLambdaS296S0300000_22.l0, (DataCenter) aLambdaS296S0300000_22.l1)) == null) {
            return null;
        }
        Context context = (Context) aLambdaS296S0300000_22.l0;
        DataCenter dataCenter = (DataCenter) aLambdaS296S0300000_22.l1;
        Long l = (Long) aLambdaS296S0300000_22.l2;
        if (C956400at1.LIZ.getValue().booleanValue()) {
            interfaceC956410at2CreateDSLManager.LIZIZ(context, new LiveRoomEnvProvider(l, dataCenter), null);
            return interfaceC956410at2CreateDSLManager;
        }
        interfaceC956410at2CreateDSLManager.LIZIZ(context, null, null);
        return interfaceC956410at2CreateDSLManager;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ((Function0) aLambdaS296S0300000_22.l2, AFLambdaS320S0000000_22.get$arr$(15)), RelaxFrameworkKt.LJIIZILJ((Function0) aLambdaS296S0300000_22.l0, AFLambdaS320S0000000_22.get$arr$(16)), RelaxFrameworkKt.LJIIZILJ((Function0) aLambdaS296S0300000_22.l1, AFLambdaS320S0000000_22.get$arr$(17)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        C0ZQS c0zqs = (C0ZQS) aLambdaS296S0300000_22.l2;
        C0ZQV c0zqv = (C0ZQV) aLambdaS296S0300000_22.l1;
        Boolean bool = (Boolean) aLambdaS296S0300000_22.l0;
        RevenueExtraRenderController revenueExtraRenderController = c0zqs.LIZ;
        if (revenueExtraRenderController.LIZJ && !revenueExtraRenderController.LIZIZ.multiRenderController().isEnable() && c0zqv != null) {
            C0ZPO c0zpo = c0zqv.LIZ;
            if (c0zpo != null && (c0zqs.LIZJ(c0zqs.LIZ.LJFF, c0zpo) || Intrinsics.areEqual(bool, Boolean.TRUE))) {
                RevenueExtraRenderController revenueExtraRenderController2 = c0zqs.LIZ;
                revenueExtraRenderController2.LJFF = c0zpo;
                revenueExtraRenderController2.LJJII(c0zpo, 0);
            }
            C0ZPO c0zpo2 = c0zqv.LIZIZ;
            if (c0zpo2 != null && (c0zqs.LIZJ(c0zqs.LIZ.LJI, c0zpo2) || Intrinsics.areEqual(bool, Boolean.TRUE))) {
                RevenueExtraRenderController revenueExtraRenderController3 = c0zqs.LIZ;
                revenueExtraRenderController3.LJI = c0zpo2;
                revenueExtraRenderController3.LJJII(c0zpo2, 1);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        String idStr;
        C947380aeT c947380aeT;
        InterfaceC947260aeH interfaceC947260aeH;
        String idStr2;
        User userInvoke = ((C947380aeT) aLambdaS296S0300000_22.l0).LIZJ.invoke();
        String str = "";
        if (userInvoke == null || (idStr = userInvoke.getIdStr()) == null) {
            idStr = "";
        }
        if (idStr.length() > 0 && (interfaceC947260aeH = (c947380aeT = (C947380aeT) aLambdaS296S0300000_22.l0).LJ) != null) {
            User userInvoke2 = c947380aeT.LIZJ.invoke();
            if (userInvoke2 != null && (idStr2 = userInvoke2.getIdStr()) != null) {
                str = idStr2;
            }
            Room room = ((C947380aeT) aLambdaS296S0300000_22.l0).LJFF;
            Intrinsics.checkNotNull(room);
            interfaceC947260aeH.LJIIIIZZ(str, room, ((C947380aeT) aLambdaS296S0300000_22.l0).LIZJ.invoke(), new ALambdaS485S0200000_12((Function1) aLambdaS296S0300000_22.l1, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) aLambdaS296S0300000_22.l2, (Function1<? super Function1<? super FOLLOW_ANIMATION, ? extends FOLLOW_ANIMATION>, Unit>) 17));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        C947890afI c947890afI = new C947890afI();
        c947890afI.LIZIZ(new C948470agE(2164260863L));
        c947890afI.LJ(new C948470agE(13L));
        rxTextImplInvoke.LJIJI(C948920agx.LJIIJJI(c947890afI));
        AFLambdaS320S0000000_22 children = AFLambdaS320S0000000_22.get$arr$(639);
        Intrinsics.checkNotNullParameter(children, "children");
        rxTextImplInvoke.LJII((ArrayList) children.invoke());
        rxTextImplInvoke.LJJI((Function0) aLambdaS296S0300000_22.l2);
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(rxTextImplInvoke, RelaxFrameworkKt.LJIIL(RelaxFrameworkKt.LJII, new C949210ahQ(null), new ALambdaS547S0200000_22((Function0) aLambdaS296S0300000_22.l1, (Function0<HTSLiveLiveDynamicDetailsForAnchorData>) aLambdaS296S0300000_22.l0, (Function0<HTSLiveLiveDynamicDetailsForAudienceData>) 135)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        C948900agv c948900agvInvoke = RelaxFrameworkKt.LJIIL.invoke();
        c948900agvInvoke.LJIILJJIL(ElementAttribute.LinearOrientation, LinearOrientation.Horizontal.getValue());
        c948900agvInvoke.LJIILJJIL(ElementAttribute.LinearCrossGravity, LinearCrossGravity.Center.getValue());
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIJJ(RelaxFrameworkKt.LJJIII(16));
        C947820afB c947820afB = new C947820afB();
        c947820afB.LIZLLL(0);
        c948900agvInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL, c947820afB));
        c948900agvInvoke.LJIIIZ(new ALambdaS296S0300000_22((Function0) aLambdaS296S0300000_22.l2, (Function0<Boolean>) aLambdaS296S0300000_22.l1, (Function0<Boolean>) aLambdaS296S0300000_22.l0, (Function0<Boolean>) 54));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c948900agvInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIZILJ(RelaxFrameworkKt.LJIIJJI(new ALambdaS850S0100000_19((Function0) aLambdaS296S0300000_22.l2, (Function0<? extends ArrayList<C0A26>>) 85)), new ALambdaS853S0100000_22((Function0) aLambdaS296S0300000_22.l1, (Function0<Boolean>) 570)), RelaxFrameworkKt.LJIIZILJ(RelaxFrameworkKt.LJIIJJI(new ALambdaS850S0100000_19((Function0) aLambdaS296S0300000_22.l2, (Function0<? extends ArrayList<C0A26>>) 86)), new ALambdaS853S0100000_22((Function1) aLambdaS296S0300000_22.l0, (Function1<? super Long, Unit>) 571)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$58(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        C948900agv c948900agvInvoke = RelaxFrameworkKt.LJIIL.invoke();
        c948900agvInvoke.LJIILJJIL(ElementAttribute.LinearOrientation, LinearOrientation.Horizontal.getValue());
        c948900agvInvoke.LJIILJJIL(ElementAttribute.LinearCrossGravity, LinearCrossGravity.Center.getValue());
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIJJ(RelaxFrameworkKt.LJJIII(4));
        C947820afB c947820afB = new C947820afB();
        c947820afB.LIZLLL(0);
        c948900agvInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL, c947820afB));
        c948900agvInvoke.LJIIIZ(new ALambdaS296S0300000_22((C947280aeJ) aLambdaS296S0300000_22.l1, (C947280aeJ) aLambdaS296S0300000_22.l2, (WeakReference<C947280aeJ>) aLambdaS296S0300000_22.l0, (Function0<Boolean>) 57));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c948900agvInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        Function2<C947540aej, Function0<? extends ArrayList<InterfaceC500170Jci>>, InterfaceC500170Jci> function2 = ComponentsCloseKt.LIZ;
        InterfaceC947260aeH interfaceC947260aeH = ((C947190aeA) aLambdaS296S0300000_22.l2).LIZLLL;
        Function0 function0 = (Function0) aLambdaS296S0300000_22.l0;
        C947930afM c947930afM = new C947930afM();
        c947930afM.LIZJ(RelaxFrameworkKt.LJ(RelaxFrameworkKt.LJJIII(2), RelaxFrameworkKt.LJJIII(25)));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIL(function2, new C947540aej(interfaceC947260aeH, function0, C948920agx.LJIIJJI(c947930afM)), null));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        Function2<C947540aej, Function0<? extends ArrayList<InterfaceC500170Jci>>, InterfaceC500170Jci> function2 = ComponentsCloseKt.LIZ;
        InterfaceC947260aeH interfaceC947260aeH = ((C947190aeA) aLambdaS296S0300000_22.l2).LIZLLL;
        Function0 function0 = (Function0) aLambdaS296S0300000_22.l0;
        C947930afM c947930afM = new C947930afM();
        c947930afM.LIZJ(RelaxFrameworkKt.LJ(RelaxFrameworkKt.LJJIII(50), RelaxFrameworkKt.LJJIII(50)));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIL(function2, new C947540aej(interfaceC947260aeH, function0, C948920agx.LJIIJJI(c947930afM)), null));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        List<IRoom> rooms;
        RecommendedRooms recommendedRooms;
        if (!((Boolean) ((Function0) aLambdaS296S0300000_22.l2).invoke()).booleanValue()) {
            C947190aeA c947190aeA = (C947190aeA) aLambdaS296S0300000_22.l1;
            Intrinsics.checkNotNull(c947190aeA);
            Boolean bool = (Boolean) c947190aeA.LIZIZ.getSettings().get("live_end_recommend_log_live_show_new");
            if (bool != null && bool.booleanValue()) {
                LiveEndInfo liveEndInfo = ((C947180ae9) aLambdaS296S0300000_22.l0).LJ;
                if (liveEndInfo != null && (recommendedRooms = liveEndInfo.getRecommendedRooms()) != null) {
                    rooms = recommendedRooms.getRooms();
                } else {
                    rooms = null;
                }
                ArrayList arrayListLIZIZ = C947310aeM.LIZIZ(rooms);
                C947180ae9 c947180ae9 = (C947180ae9) aLambdaS296S0300000_22.l0;
                for (int i = 0; i < C948920agx.LJ(arrayListLIZIZ) && i < 2; i++) {
                    Object obj = arrayListLIZIZ.get(i);
                    Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                    c947180ae9.LJI((Room) obj, i);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(new Object[0][]);
        ArrayList arrayList = (ArrayList) aLambdaS296S0300000_22.l0;
        C948820agn c948820agn = (C948820agn) aLambdaS296S0300000_22.l2;
        int i = 0;
        while (true) {
            IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
            int iLJ = C948920agx.LJ(arrayList);
            Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
            if (i < iLJ) {
                Object obj = arrayList.get(i);
                Intrinsics.checkNotNullExpressionValue(obj, "data[Int32.toInt(i)]");
                C948920agx.LJIIJ(new Object[]{obj, Integer.valueOf(i), c948820agn.LJIIJJI.invoke(obj, Integer.valueOf(i))}, arrayListLJIIJJI);
                i++;
            } else {
                ((C948840agp) aLambdaS296S0300000_22.l1).LIZJ.invoke(arrayListLJIIJJI);
                return Unit.INSTANCE;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ((Function0) aLambdaS296S0300000_22.l1).invoke();
        ArrayList arrayList = (ArrayList) ((Ref.ObjectRef) aLambdaS296S0300000_22.l0).element;
        IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
        int iLJ = C948920agx.LJ(arrayList);
        Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
        int iIntValue = ((Number) ((Function0) aLambdaS296S0300000_22.l2).invoke()).intValue();
        InterfaceC949960aid interfaceC949960aid = RelaxFrameworkKt.LIZ;
        if (iIntValue < iLJ) {
            iLJ = iIntValue;
        }
        int iIntValue2 = 0;
        for (int i = 0; i < iLJ; i++) {
            Object obj = arrayList.get(i);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            iIntValue2 += ((Integer) obj).intValue();
        }
        return Double.valueOf(iIntValue2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ((Function0) aLambdaS296S0300000_22.l1).invoke();
        ArrayList arrayList = (ArrayList) ((Ref.ObjectRef) aLambdaS296S0300000_22.l0).element;
        IntCompanionObject intCompanionObject = IntCompanionObject.INSTANCE;
        int iLJ = C948920agx.LJ(arrayList);
        Intrinsics.checkNotNullParameter(intCompanionObject, "<this>");
        int iIntValue = iLJ - ((Number) ((Function0) aLambdaS296S0300000_22.l2).invoke()).intValue();
        InterfaceC949960aid interfaceC949960aid = RelaxFrameworkKt.LIZ;
        int iIntValue2 = 0;
        if (iIntValue <= 0) {
            iIntValue = 0;
        }
        for (int i = iLJ - 1; i >= iIntValue; i--) {
            Object obj = arrayList.get(i);
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
            iIntValue2 += ((Integer) obj).intValue();
        }
        return Double.valueOf(iIntValue2);
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(RelaxFrameworkKt.LJIIL(AWEShowRelaxComponentsIconKt.LIZ, new Object() { // from class: X.0aft
        }, null), RelaxFrameworkKt.LJIIL(AWEShowRelaxComponentsTitleKt.LIZ, new C948130afg((Function0) aLambdaS296S0300000_22.l0), null), RelaxFrameworkKt.LJIIL(AWEShowRelaxComponentsDotSeparatorKt.LIZ, new Object() { // from class: X.0ael
        }, null), RelaxFrameworkKt.LJIIL(AWEShowRelaxComponentsMainContentKt.LIZ, new C947900afJ((Function0) aLambdaS296S0300000_22.l0), null), RelaxFrameworkKt.LJIIL(AWEShowRelaxComponentsTagKt.LIZ, new C947640aet((Function0) aLambdaS296S0300000_22.l2), null), RelaxFrameworkKt.LJIIL(AWEShowRelaxComponentsCountDownContentKt.LIZ, new C947910afK((Function0) aLambdaS296S0300000_22.l1, (Function0) aLambdaS296S0300000_22.l0), null));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        C947890afI c947890afI = new C947890afI();
        c947890afI.LJI(((C948110afe) aLambdaS296S0300000_22.l1).LIZIZ);
        c947890afI.LJIIIIZZ(ModifierValue_FontWeight.Normal);
        c947890afI.LJIILIIL(ModifierValue_WhiteSpace.Nowrap);
        Function0 value = (Function0) aLambdaS296S0300000_22.l0;
        Intrinsics.checkNotNullParameter(value, "value");
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i = c947890afI.LIZ;
        C948250afs c948250afs = new C948250afs(CSSModifierProperty.Color.getValue());
        ModifierValuePattern modifierValuePattern = ModifierValuePattern.NUMBER;
        companion.getClass();
        ModifierEngine.Companion.LIZLLL(i, c948250afs, value, modifierValuePattern);
        rxTextImplInvoke.LJIJI(C948920agx.LJIIJJI(c947890afI));
        rxTextImplInvoke.LJJIFFI((Function0) aLambdaS296S0300000_22.l2);
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(rxTextImplInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        C949440ahn c949440ahnInvoke = RelaxFrameworkKt.LJIJJLI.invoke();
        c949440ahnInvoke.LJIJ(ElementAttribute.Src, ((C948000afT) aLambdaS296S0300000_22.l2).LIZ);
        c949440ahnInvoke.LJIILL(ElementAttribute.Mode, ImageMode.AspectFit.getValue());
        c949440ahnInvoke.LJIILLIIL(ElementAttribute.AutoSize, ((Ref.BooleanRef) aLambdaS296S0300000_22.l0).element);
        c949440ahnInvoke.LJIJI(C948920agx.LJIIJJI(((Ref.ObjectRef) aLambdaS296S0300000_22.l1).element));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c949440ahnInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        C947890afI c947890afI = new C947890afI();
        c947890afI.LJI(((C948070afa) aLambdaS296S0300000_22.l0).LIZIZ);
        Function0 value = (Function0) aLambdaS296S0300000_22.l2;
        Intrinsics.checkNotNullParameter(value, "value");
        ModifierEngine.Companion companion = ModifierEngine.LIZ;
        int i = c947890afI.LIZ;
        C948250afs c948250afs = new C948250afs(CSSModifierProperty.Color.getValue());
        ModifierValuePattern modifierValuePattern = ModifierValuePattern.NUMBER;
        companion.getClass();
        ModifierEngine.Companion.LIZLLL(i, c948250afs, value, modifierValuePattern);
        c947890afI.LJIILIIL(ModifierValue_WhiteSpace.Nowrap);
        rxTextImplInvoke.LJIJI(C948920agx.LJIIJJI(c947890afI));
        rxTextImplInvoke.LJJIFFI((Function0) aLambdaS296S0300000_22.l1);
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(rxTextImplInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        C949120ahH c949120ahHInvoke = RelaxFrameworkKt.LJIIJJI.invoke();
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.AlignContent, AlignItems.Center.getValue());
        C947820afB c947820afB = new C947820afB();
        c947820afB.LIZLLL(0);
        c949120ahHInvoke.LJIJI(C948920agx.LJIIJJI(c947820afB));
        c949120ahHInvoke.LJIIIZ(new ALambdaS296S0300000_22((C948070afa) aLambdaS296S0300000_22.l0, (C948070afa) aLambdaS296S0300000_22.l2, (Function0<Long>) aLambdaS296S0300000_22.l1, (Function0<String>) 80));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c949120ahHInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$83(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        String strLIZJ;
        if (((C933160aHX) aLambdaS296S0300000_22.l1).LJIIJ.LIZIZ != RefreshType.LOCAL_UPDATE) {
            LiveSkyLightComponent liveSkyLightComponent = (LiveSkyLightComponent) aLambdaS296S0300000_22.l2;
            C932890aH6 c932890aH6 = (C932890aH6) aLambdaS296S0300000_22.l0;
            FrameLayout frameLayout = liveSkyLightComponent.e;
            if (frameLayout != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id._0yl_res_0x7f0aaf57);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
            UIUtils.setViewVisibility(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, 0);
            DuxTextView duxTextView = liveSkyLightComponent.r;
            if (duxTextView != null) {
                C930420aD7 c930420aD7 = c932890aH6.LJI;
                if (c930420aD7 == null || (strLIZJ = c930420aD7.LIZJ()) == null) {
                    strLIZJ = "观看记录";
                }
                duxTextView.setText(strLIZJ);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS35S0200000_22(liveSkyLightComponent, c932890aH6, 40));
            }
            LiveChannelLogger liveChannelLogger = LiveChannelLogger.LIZ;
            LiveChannelLogger.LJIIIIZZ("my_history_live_top");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        String anchorId;
        String enterFromMerge;
        String anchorId2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC948580agP interfaceC948580agP = (InterfaceC948580agP) aLambdaS296S0300000_22.l2;
        String str = "";
        if (interfaceC948580agP == null || (anchorId = interfaceC948580agP.getAnchorId()) == null) {
            anchorId = "";
        }
        linkedHashMap.put("anchor_id", anchorId);
        Object objInvoke = ((Function0) aLambdaS296S0300000_22.l0).invoke();
        if (objInvoke == null) {
            objInvoke = "";
        }
        linkedHashMap.put("topic_name", objInvoke);
        Object objInvoke2 = ((Function0) aLambdaS296S0300000_22.l1).invoke();
        if (objInvoke2 == null) {
            objInvoke2 = "";
        }
        linkedHashMap.put("topic_id", objInvoke2);
        UtilsReportKt.LIZIZ("livesdk_anchor_fans_selected_add_video_click", linkedHashMap, (InterfaceC948580agP) aLambdaS296S0300000_22.l2);
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("ch_id", ((Function0) aLambdaS296S0300000_22.l1).invoke()));
        Intrinsics.checkNotNull(mapMutableMapOf, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        String strLIZLLL = C950530ajY.LIZLLL(TypeIntrinsics.asMutableMap(mapMutableMapOf));
        InterfaceC948580agP interfaceC948580agP2 = (InterfaceC948580agP) aLambdaS296S0300000_22.l2;
        if (interfaceC948580agP2 == null || (enterFromMerge = interfaceC948580agP2.getEnterFromMerge()) == null) {
            enterFromMerge = "";
        }
        InterfaceC948580agP interfaceC948580agP3 = (InterfaceC948580agP) aLambdaS296S0300000_22.l2;
        if (interfaceC948580agP3 != null && (anchorId2 = interfaceC948580agP3.getAnchorId()) != null) {
            str = anchorId2;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initial_data=");
        sb.append(strLIZLLL);
        sb.append("&enter_from_merge=");
        sb.append(enterFromMerge);
        sb.append("&enter_method=");
        sb.append("fans_selected");
        sb.append("&anchor_id=");
        sb.append(str);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("sslocal://webcast_redirect?entry=dynamic_fans_select_page&scheme_query=");
        sb2.append(C0HPG.LIZ(strRelease));
        sb2.append("&decode_query_value=1");
        Map mapMutableMapOf2 = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("schema", StringBuilderCache.release(sb2)));
        Intrinsics.checkNotNull(mapMutableMapOf2, "null cannot be cast to non-null type kotlin.collections.MutableMap<kotlin.String, kotlin.Any>");
        C950330ajE.LIZ(TypeIntrinsics.asMutableMap(mapMutableMapOf2), AFLambdaS356S0000000_4.get$arr$(28));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        long jLongValue;
        Long lLIZ;
        Function0<RxTextImpl> function0 = RelaxFrameworkKt.LJJI;
        RxTextImpl rxTextImplInvoke = function0.invoke();
        C947890afI c947890afI = new C947890afI();
        c947890afI.LJFF(RelaxFrameworkKt.LJJIII(13));
        ModifierValue_FontWeight modifierValue_FontWeight = ModifierValue_FontWeight.k500;
        c947890afI.LJIIIIZZ(modifierValue_FontWeight);
        c947890afI.LIZIZ(new C948470agE(4294847573L));
        c947890afI.LJIIIZ(RelaxFrameworkKt.LJJIII(24));
        rxTextImplInvoke.LJIJI(C948920agx.LJIIJJI(c947890afI));
        rxTextImplInvoke.LJIIIZ(AFLambdaS320S0000000_22.get$arr$(108));
        RxTextImpl rxTextImplInvoke2 = function0.invoke();
        C947890afI c947890afI2 = new C947890afI();
        c947890afI2.LJFF(RelaxFrameworkKt.LJJIII(13));
        c947890afI2.LJIIIIZZ(modifierValue_FontWeight);
        c947890afI2.LIZIZ(new C948470agE(4294847573L));
        c947890afI2.LJIIIZ(RelaxFrameworkKt.LJJIII(24));
        rxTextImplInvoke2.LJIJI(C948920agx.LJIIJJI(c947890afI2));
        Function1 function1 = (Function1) aLambdaS296S0300000_22.l2;
        C948770agi c948770agi = ((C948570agO) ((Function0) aLambdaS296S0300000_22.l1).invoke()).LIZ;
        if (c948770agi != null && (lLIZ = c948770agi.LIZ()) != null) {
            jLongValue = lLIZ.longValue();
        } else {
            jLongValue = 0;
        }
        rxTextImplInvoke2.LJJ((String) function1.invoke(Long.valueOf(jLongValue)));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(rxTextImplInvoke, rxTextImplInvoke2, RelaxFrameworkKt.LJIIL(RelaxFrameworkKt.LJII, new C949210ahQ(null), new ALambdaS296S0300000_22((Function0) aLambdaS296S0300000_22.l0, (Function0<Boolean>) aLambdaS296S0300000_22.l2, (Function1<? super Long, Unit>) aLambdaS296S0300000_22.l1, (Function0<HTSLiveLiveDynamicDetailsForAnchorData>) 17)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        long jLongValue;
        String currencyName;
        Long lLIZ;
        Function0<RxTextImpl> function0 = RelaxFrameworkKt.LJJI;
        RxTextImpl rxTextImplInvoke = function0.invoke();
        C947890afI c947890afI = new C947890afI();
        c947890afI.LJFF(RelaxFrameworkKt.LJJIII(17));
        ModifierValue_FontWeight modifierValue_FontWeight = ModifierValue_FontWeight.k500;
        c947890afI.LJIIIIZZ(modifierValue_FontWeight);
        c947890afI.LIZIZ(new C948470agE(4294847573L));
        c947890afI.LJIIIZ(RelaxFrameworkKt.LJJIII(24));
        rxTextImplInvoke.LJIJI(C948920agx.LJIIJJI(c947890afI));
        C948770agi c948770agi = ((C948570agO) ((Function0) aLambdaS296S0300000_22.l2).invoke()).LIZ;
        if (c948770agi != null && (lLIZ = c948770agi.LIZ()) != null) {
            jLongValue = lLIZ.longValue();
        } else {
            jLongValue = 0;
        }
        rxTextImplInvoke.LJIL(Long.valueOf(jLongValue));
        RxTextImpl rxTextImplInvoke2 = function0.invoke();
        C947890afI c947890afI2 = new C947890afI();
        c947890afI2.LJFF(RelaxFrameworkKt.LJJIII(13));
        c947890afI2.LJIIIIZZ(modifierValue_FontWeight);
        c947890afI2.LIZIZ(new C948470agE(4294847573L));
        c947890afI2.LJIIIZ(RelaxFrameworkKt.LJJIII(24));
        rxTextImplInvoke2.LJIJI(C948920agx.LJIIJJI(c947890afI2));
        InterfaceC948580agP interfaceC948580agP = (InterfaceC948580agP) aLambdaS296S0300000_22.l0;
        if (interfaceC948580agP == null || (currencyName = interfaceC948580agP.getCurrencyName()) == null) {
            currencyName = "";
        }
        rxTextImplInvoke2.LJJ(currencyName);
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(rxTextImplInvoke, rxTextImplInvoke2, RelaxFrameworkKt.LJIIL(RelaxFrameworkKt.LJII, new C949210ahQ(null), new ALambdaS296S0300000_22((Function0) aLambdaS296S0300000_22.l1, (Function0<Boolean>) aLambdaS296S0300000_22.l2, (Function0<C948570agO>) aLambdaS296S0300000_22.l0, (InterfaceC948580agP) 20)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        C949120ahH c949120ahHInvoke = RelaxFrameworkKt.LJIIJJI.invoke();
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.AlignItems, AlignItems.Center.getValue());
        c949120ahHInvoke.LJIILJJIL(ElementAttribute.JustifyContent, JustifyContent.Center.getValue());
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJIII(80));
        c947920afL.LJIILL(RelaxFrameworkKt.LJJIII(28));
        c947920afL.LJII(RelaxFrameworkKt.LJJIII(4));
        C947890afI c947890afI = new C947890afI();
        c947890afI.LJIIIIZZ(ModifierValue_FontWeight.k500);
        c947890afI.LJFF(RelaxFrameworkKt.LJJIII(13));
        C947930afM c947930afM = new C947930afM();
        c947930afM.LIZLLL(new C948100afd(PositionOffset_Type___.BottomRight, 0));
        c949120ahHInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL, c947890afI, c947930afM, C948980ah3.LIZ(new ALambdaS853S0100000_22((Function0) aLambdaS296S0300000_22.l1, (Function0<Boolean>) 198))));
        C948880agt.LIZ(c949120ahHInvoke.LIZ, RelaxFrameworkKt.LJIIJ, EventKey.Tap.getValue(), new C947770af6(new ALambdaS903S0100000_19((Function1) aLambdaS296S0300000_22.l2, (Function1<? super Function1<? super Boolean, Boolean>, Unit>) 9)), "{\"type\":\"class\",\"class\":\"com.relax.relaxframework.TapEvent\",\"fields\":{\"changedTouches\":{\"type\":\"array\",\"dim\":1,\"class\":\"com.relax.relaxframework.TouchEventDetailTouches\",\"fields\":{\"identifier\":{\"type\":\"primitive\",\"class\":\"int32\",\"name\":\"identifier\",\"index\":0},\"x\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"x\",\"index\":1},\"y\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"y\",\"index\":2},\"clientX\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"clientX\",\"index\":3},\"clientY\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"clientY\",\"index\":4},\"pageX\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"pageX\",\"index\":5},\"pageY\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"pageY\",\"index\":6}},\"index\":0},\"touches\":{\"type\":\"array\",\"dim\":1,\"class\":\"com.relax.relaxframework.TouchEventDetailTouches\",\"fields\":{\"identifier\":{\"type\":\"primitive\",\"class\":\"int32\",\"name\":\"identifier\",\"index\":0},\"x\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"x\",\"index\":1},\"y\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"y\",\"index\":2},\"clientX\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"clientX\",\"index\":3},\"clientY\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"clientY\",\"index\":4},\"pageX\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"pageX\",\"index\":5},\"pageY\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"pageY\",\"index\":6}},\"index\":1},\"detail\":{\"type\":\"class\",\"class\":\"com.relax.relaxframework.TouchEventDetail\",\"fields\":{\"x\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"x\",\"index\":0},\"y\":{\"type\":\"primitive\",\"class\":\"float64\",\"name\":\"y\",\"index\":1}},\"index\":2},\"type\":{\"type\":\"primitive\",\"class\":\"string\",\"name\":\"type\",\"index\":3},\"timestamp\":{\"type\":\"primitive\",\"class\":\"int64\",\"name\":\"timestamp\",\"index\":4},\"target\":{\"type\":\"primitive\",\"class\":\"rptr\",\"name\":\"target\",\"index\":5},\"currentTarget\":{\"type\":\"primitive\",\"class\":\"rptr\",\"name\":\"currentTarget\",\"index\":6}}}");
        c949120ahHInvoke.LJIIIZ(new ALambdaS547S0200000_22((Function0) aLambdaS296S0300000_22.l0, (Function0<HTSLiveLiveDynamicDetailsForAnchorData>) aLambdaS296S0300000_22.l1, (Function0<HTSLiveLiveDynamicDetailsForAudienceData>) 61));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c949120ahHInvoke);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0076  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$28(kotlin.jvm.internal.ALambdaS296S0300000_22 r4) {
        /*
            java.lang.Object r0 = r4.l1
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            java.lang.Object r0 = r0.invoke()
            com.bytedance.android.dynamic.model.HTSLivePaidLiveContainer r0 = (com.bytedance.android.dynamic.model.HTSLivePaidLiveContainer) r0
            if (r0 == 0) goto L8a
            java.util.ArrayList r0 = r0.getPaidLive()
            if (r0 == 0) goto L8a
            int r1 = r0.size()
            r0 = 2
            if (r1 != r0) goto L8a
            java.lang.Object r0 = r4.l1
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            java.lang.Object r0 = r0.invoke()
            com.bytedance.android.dynamic.model.HTSLivePaidLiveContainer r0 = (com.bytedance.android.dynamic.model.HTSLivePaidLiveContainer) r0
            if (r0 == 0) goto L88
            java.util.ArrayList r1 = r0.getPaidLive()
            if (r1 == 0) goto L88
            r0 = 1
            java.lang.Object r3 = r1.get(r0)
            X.0agZ r3 = (X.C948680agZ) r3
        L32:
            java.lang.String r2 = ""
            if (r3 == 0) goto L3c
            java.lang.String r0 = r3.LJIILIIL()
            if (r0 != 0) goto L3d
        L3c:
            r0 = r2
        L3d:
            int r0 = r0.length()
            if (r0 <= 0) goto L8a
            java.lang.Object r0 = r4.l0
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            T r1 = r0.element
            if (r3 == 0) goto L52
            java.lang.String r0 = r3.LJIILIIL()
            if (r0 == 0) goto L52
            r2 = r0
        L52:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r2)
            if (r0 != 0) goto L8a
            java.lang.Object r2 = r4.l2
            kotlin.jvm.internal.Ref$LongRef r2 = (kotlin.jvm.internal.Ref.LongRef) r2
            if (r3 == 0) goto L81
            java.lang.Long r0 = r3.LJIIJJI()
            if (r0 == 0) goto L81
            long r0 = r0.longValue()
        L68:
            r2.element = r0
            java.lang.Object r1 = r4.l0
            kotlin.jvm.internal.Ref$ObjectRef r1 = (kotlin.jvm.internal.Ref.ObjectRef) r1
            if (r3 == 0) goto L76
            java.lang.String r0 = r3.LJIILIIL()
            if (r0 != 0) goto L7c
        L76:
            java.lang.Object r0 = r4.l0
            kotlin.jvm.internal.Ref$ObjectRef r0 = (kotlin.jvm.internal.Ref.ObjectRef) r0
            T r0 = r0.element
        L7c:
            r1.element = r0
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            return r0
        L81:
            java.lang.Object r0 = r4.l2
            kotlin.jvm.internal.Ref$LongRef r0 = (kotlin.jvm.internal.Ref.LongRef) r0
            long r0 = r0.element
            goto L68
        L88:
            r3 = 0
            goto L32
        L8a:
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS296S0300000_22.invoke$28(kotlin.jvm.internal.ALambdaS296S0300000_22):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        PlayingStateHandler playingStateHandler = (PlayingStateHandler) aLambdaS296S0300000_22.l2;
        LiveRequest liveRequest = (LiveRequest) aLambdaS296S0300000_22.l0;
        playingStateHandler.getClass();
        liveRequest.LJIJ.observe(playingStateHandler.LIZ, new AObjectS78S0200000_22(playingStateHandler, liveRequest, 5));
        PlayerLoggerNextLiveData<Boolean> playerLoggerNextLiveData = ((C905480ZXj) aLambdaS296S0300000_22.l1).f.LIZJ;
        Boolean value = playerLoggerNextLiveData.getValue();
        Boolean bool = Boolean.TRUE;
        if (!(!Intrinsics.areEqual(value, bool))) {
            playerLoggerNextLiveData = null;
        }
        if (playerLoggerNextLiveData != null) {
            playerLoggerNextLiveData.LIZ(bool, "PlayingStateHandler handle");
        }
        PlayerLoggerNextLiveData<Boolean> playerLoggerNextLiveData2 = ((C905480ZXj) aLambdaS296S0300000_22.l1).f.LJIIJ;
        if (!Intrinsics.areEqual(playerLoggerNextLiveData2.getValue(), bool)) {
            playerLoggerNextLiveData2.LIZ(bool, "PlayingStateHandler handle");
        }
        PlayerLoggerNextLiveData<Boolean> playerLoggerNextLiveData3 = ((C905480ZXj) aLambdaS296S0300000_22.l1).f.LJIIJJI;
        Boolean value2 = playerLoggerNextLiveData3.getValue();
        Boolean bool2 = Boolean.FALSE;
        if (!Intrinsics.areEqual(value2, bool2)) {
            playerLoggerNextLiveData3.LIZ(bool2, "PlayingStateHandler handle");
        }
        ((C905480ZXj) aLambdaS296S0300000_22.l1).f.LJJIJL.setValue(bool);
        CopyOnWriteArraySet<ILivePlayerEventObserver> eventObserver = LivePlayerService.INSTANCE.getEventObserver();
        C905480ZXj c905480ZXj = (C905480ZXj) aLambdaS296S0300000_22.l1;
        Iterator<ILivePlayerEventObserver> it = eventObserver.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL(c905480ZXj.g);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        Function0<RxTextImpl> function0 = RelaxFrameworkKt.LJJI;
        RxTextImpl rxTextImplInvoke = function0.invoke();
        C947890afI c947890afI = new C947890afI();
        c947890afI.LIZIZ(new C948470agE(2164260863L));
        c947890afI.LJ(new C948470agE(13L));
        ArrayList<InterfaceC949680aiB> arrayListLJIIJJI = C948920agx.LJIIJJI(c947890afI);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxModifier>");
        rxTextImplInvoke.LJIJI(arrayListLJIIJJI);
        rxTextImplInvoke.LJJIFFI(RelaxFrameworkKt.LJIIJJI(new ALambdaS853S0100000_22((WeakReference) aLambdaS296S0300000_22.l2, (WeakReference<C947860afF>) 574)));
        RxTextImpl rxTextImplInvoke2 = function0.invoke();
        C947890afI c947890afI2 = new C947890afI();
        c947890afI2.LIZIZ(new C948470agE(4294626837L));
        c947890afI2.LJ(new C948470agE(13L));
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIJ(RelaxFrameworkKt.LJJIII(8));
        ArrayList<InterfaceC949680aiB> arrayListLJIIJJI2 = C948920agx.LJIIJJI(c947890afI2, c947920afL);
        Intrinsics.checkNotNull(arrayListLJIIJJI2, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxModifier>");
        rxTextImplInvoke2.LJIJI(arrayListLJIIJJI2);
        Function1<? super TapEvent, Unit> function1 = ((C947280aeJ) aLambdaS296S0300000_22.l1).LJII;
        Intrinsics.checkNotNull(function1);
        rxTextImplInvoke2.LJIILIIL(function1);
        rxTextImplInvoke2.LJJIFFI(RelaxFrameworkKt.LJIIJJI(new ALambdaS853S0100000_22((Function0) aLambdaS296S0300000_22.l0, (Function0<Boolean>) 575)));
        ArrayList arrayListLJIIJJI3 = C948920agx.LJIIJJI(rxTextImplInvoke, rxTextImplInvoke2);
        Intrinsics.checkNotNull(arrayListLJIIJJI3, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI3;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIJJLI(RelaxFrameworkKt.LJJIII(250));
        c947920afL.LJJ(ModifierValue_Overflow.Hidden);
        C947890afI c947890afI = new C947890afI();
        c947890afI.LJFF(RelaxFrameworkKt.LJJIII(15));
        c947890afI.LIZIZ(new C948470agE(4279638051L));
        c947890afI.LJIIIIZZ(ModifierValue_FontWeight.k500);
        c947890afI.LJIIL(ModifierValue_TextOverflow.Ellipsis);
        c947890afI.LJIILIIL(ModifierValue_WhiteSpace.Nowrap);
        rxTextImplInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL, c947890afI));
        String strLJIIJJI = ((C947730af2) aLambdaS296S0300000_22.l1).LIZ.LJIIJJI();
        if (strLJIIJJI == null) {
            strLJIIJJI = "";
        }
        rxTextImplInvoke.LJJ(strLJIIJJI);
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(rxTextImplInvoke, RelaxFrameworkKt.LJIIL(RelaxFrameworkKt.LJII, new C949210ahQ(null), new ALambdaS296S0300000_22((Function0) aLambdaS296S0300000_22.l0, (Function0<Boolean>) aLambdaS296S0300000_22.l1, (C947730af2) aLambdaS296S0300000_22.l2, (WeakReference<C947730af2>) 6)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        C948900agv c948900agvInvoke = RelaxFrameworkKt.LJIIL.invoke();
        c948900agvInvoke.LJIILJJIL(ElementAttribute.LinearOrientation, LinearOrientation.Horizontal.getValue());
        c948900agvInvoke.LJIILJJIL(ElementAttribute.LinearCrossGravity, LinearCrossGravity.Center.getValue());
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIILL(RelaxFrameworkKt.LJJIII(20));
        c948900agvInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL));
        c948900agvInvoke.LJIIIZ(new ALambdaS296S0300000_22((C947730af2) aLambdaS296S0300000_22.l1, (C947730af2) aLambdaS296S0300000_22.l0, (Function0<Boolean>) aLambdaS296S0300000_22.l2, (WeakReference<C947730af2>) 7));
        Function2<C949210ahQ, Function0<? extends ArrayList<InterfaceC500170Jci>>, InterfaceC500170Jci> function2 = RelaxFrameworkKt.LJII;
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c948900agvInvoke, RelaxFrameworkKt.LJIIL(function2, new C949210ahQ(null), new ALambdaS853S0100000_22((C947730af2) aLambdaS296S0300000_22.l1, 61)), RelaxFrameworkKt.LJIIL(function2, new C949210ahQ(null), new ALambdaS853S0100000_22((C947730af2) aLambdaS296S0300000_22.l1, 64)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        C949440ahn c949440ahnInvoke = RelaxFrameworkKt.LJIJJLI.invoke();
        c949440ahnInvoke.LJIJ(ElementAttribute.Src, (Function0) aLambdaS296S0300000_22.l2);
        c949440ahnInvoke.LJIILL(ElementAttribute.Mode, ImageMode.AspectFill.getValue());
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIILL(RelaxFrameworkKt.LJJIII(CameraPositionSearchWaitTime.DEFAULT));
        c947920afL.LJJIJL(RelaxFrameworkKt.LJJIII(150));
        c947920afL.LJII(RelaxFrameworkKt.LJJIII(4));
        c949440ahnInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL));
        c949440ahnInvoke.LJIILLIIL(ElementAttribute.AutoSize, true);
        final Function1 handler = (Function1) aLambdaS296S0300000_22.l0;
        Intrinsics.checkNotNullParameter(handler, "handler");
        C948880agt.LIZ(c949440ahnInvoke.LIZ, "bindEvent", EventKey.ImageLoadSuccess.getValue(), new CommonCallback() { // from class: X.0af4
            @Override // com.relax.runtime.gen.CommonCallback
            public final void invoke(Object obj) {
                Function1 function1 = handler;
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.relax.relaxframework.ImageEventLoad{ com.relax.relaxframework.RelaxFrameworkKt.ImageEvent_Load }");
                function1.invoke(obj);
            }
        }, "{\"type\":\"class\",\"class\":\"com.relax.relaxframework.ImageEventLoad\",\"fields\":{\"detail\":{\"type\":\"class\",\"class\":\"com.relax.relaxframework.ImageEventLoadDetail\",\"fields\":{\"width\":{\"type\":\"primitive\",\"class\":\"int32\",\"name\":\"width\",\"index\":0},\"height\":{\"type\":\"primitive\",\"class\":\"int32\",\"name\":\"height\",\"index\":1}},\"index\":0},\"type\":{\"type\":\"primitive\",\"class\":\"string\",\"name\":\"type\",\"index\":1},\"timestamp\":{\"type\":\"primitive\",\"class\":\"int64\",\"name\":\"timestamp\",\"index\":2},\"target\":{\"type\":\"primitive\",\"class\":\"rptr\",\"name\":\"target\",\"index\":3},\"currentTarget\":{\"type\":\"primitive\",\"class\":\"rptr\",\"name\":\"currentTarget\",\"index\":4}}}");
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(c949440ahnInvoke, RelaxFrameworkKt.LJIIL(RelaxFrameworkKt.LJII, new C949210ahQ(null), new ALambdaS853S0100000_22((Function0) aLambdaS296S0300000_22.l1, (Function0<Boolean>) 90)));
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS296S0300000_22 aLambdaS296S0300000_22) {
        RxTextImpl rxTextImplInvoke = RelaxFrameworkKt.LJJI.invoke();
        C947920afL c947920afL = new C947920afL();
        c947920afL.LJIJJ(RelaxFrameworkKt.LJJIII(18));
        C947890afI c947890afI = new C947890afI();
        c947890afI.LJFF(RelaxFrameworkKt.LJJIII(17));
        c947890afI.LJIIIIZZ(ModifierValue_FontWeight.k500);
        c947890afI.LIZIZ(new C948470agE(4279638051L));
        rxTextImplInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL, c947890afI));
        rxTextImplInvoke.LJIIIZ(AFLambdaS320S0000000_22.get$arr$(87));
        Function0<C948900agv> function0 = RelaxFrameworkKt.LJIIL;
        C948900agv c948900agvInvoke = function0.invoke();
        ElementAttribute elementAttribute = ElementAttribute.LinearOrientation;
        LinearOrientation linearOrientation = LinearOrientation.Horizontal;
        c948900agvInvoke.LJIILJJIL(elementAttribute, linearOrientation.getValue());
        ElementAttribute elementAttribute2 = ElementAttribute.LinearCrossGravity;
        LinearCrossGravity linearCrossGravity = LinearCrossGravity.Center;
        c948900agvInvoke.LJIILJJIL(elementAttribute2, linearCrossGravity.getValue());
        C947920afL c947920afL2 = new C947920afL();
        c947920afL2.LJIJJ(RelaxFrameworkKt.LJJIII(25));
        c947920afL2.LJII(RelaxFrameworkKt.LJJIII(8));
        c947920afL2.LJJIJL(RelaxFrameworkKt.LJJIFFI(100));
        c947920afL2.LJIILL(RelaxFrameworkKt.LJJIII(51));
        c947920afL2.LIZIZ(new C948470agE(4294967295L));
        c948900agvInvoke.LJIJI(C948920agx.LJIIJJI(c947920afL2));
        c948900agvInvoke.LJIILIIL((Function1) aLambdaS296S0300000_22.l2);
        c948900agvInvoke.LJIIIZ(AFLambdaS320S0000000_22.get$arr$(89));
        C948900agv c948900agvInvoke2 = function0.invoke();
        c948900agvInvoke2.LJIILJJIL(elementAttribute, linearOrientation.getValue());
        c948900agvInvoke2.LJIILJJIL(elementAttribute2, linearCrossGravity.getValue());
        C947920afL c947920afL3 = new C947920afL();
        c947920afL3.LJIJJ(RelaxFrameworkKt.LJJIII(12));
        c947920afL3.LJII(RelaxFrameworkKt.LJJIII(8));
        c947920afL3.LJJIJL(RelaxFrameworkKt.LJJIFFI(100));
        c947920afL3.LJIILL(RelaxFrameworkKt.LJJIII(51));
        c947920afL3.LIZIZ(new C948470agE(4294967295L));
        c948900agvInvoke2.LJIJI(C948920agx.LJIIJJI(c947920afL3));
        c948900agvInvoke2.LJIILIIL((Function1) aLambdaS296S0300000_22.l1);
        c948900agvInvoke2.LJIIIZ(new ALambdaS853S0100000_22((Function0) aLambdaS296S0300000_22.l0, (Function0<Boolean>) 171));
        ArrayList arrayListLJIIJJI = C948920agx.LJIIJJI(rxTextImplInvoke, c948900agvInvoke, c948900agvInvoke2);
        Intrinsics.checkNotNull(arrayListLJIIJJI, "null cannot be cast to non-null type java.util.ArrayList<com.relax.relaxframework.RxElement>");
        return arrayListLJIIJJI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(C947890afI c947890afI, C947890afI c947890afI2, Function0<Boolean> function0, C948120aff c948120aff) {
        super(0);
        this.$t = c948120aff;
        this.l0 = c947890afI;
        this.l1 = c947890afI2;
        this.l2 = function0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(ArrayList arrayList, ArrayList<InterfaceC949680aiB> arrayList2, ArrayList<InterfaceC949680aiB> arrayList3, C948440agB c948440agB) {
        super(0);
        this.$t = c948440agB;
        this.l0 = arrayList;
        this.l1 = arrayList2;
        this.l2 = arrayList3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(C947380aeT c947380aeT, C947380aeT c947380aeT2, Function1<? super Function1<? super Boolean, Boolean>, Unit> function1, Function1<? super Function1<? super FOLLOW_ANIMATION, ? extends FOLLOW_ANIMATION>, Unit> function12) {
        super(0);
        this.$t = function12;
        this.l0 = c947380aeT;
        this.l1 = c947380aeT2;
        this.l2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(Function0 function0, Function0<? extends ArrayList<String>> function02, Function0<LiveEndInfo> function03, C947180ae9 c947180ae9) {
        super(0);
        this.$t = c947180ae9;
        this.l0 = function0;
        this.l1 = function02;
        this.l2 = function03;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(C948390ag6 c948390ag6, C948390ag6 c948390ag62, C948600agR c948600agR, Function0<Boolean> function0) {
        super(0);
        this.$t = function0;
        this.l0 = c948390ag6;
        this.l1 = c948390ag62;
        this.l2 = c948600agR;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS296S0300000_22(Context context, DataCenter dataCenter, Long l, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = dataCenter;
        this.l2 = l;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(C948740agf c948740agf, C948740agf c948740agf2, InterfaceC948580agP interfaceC948580agP, Function2<? super LiveDynamicPageFetchType, ? super Function0<Unit>, Unit> function2) {
        super(0);
        this.$t = function2;
        this.l0 = c948740agf;
        this.l1 = c948740agf2;
        this.l2 = interfaceC948580agP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS296S0300000_22(Function0 function0, Function0<Boolean> function02, C947730af2 c947730af2, WeakReference<C947730af2> weakReference) {
        super(0);
        this.$t = weakReference;
        this.l0 = function0;
        this.l1 = function02;
        this.l2 = c947730af2;
    }
}
