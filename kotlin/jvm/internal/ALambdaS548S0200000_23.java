package kotlin.jvm.internal;

import X.C1001740c49;
import X.C1001780c4D;
import X.C1001870c4M;
import X.C1002130c4m;
import X.C1002310c54;
import X.C1002510c5O;
import X.C1006140cBF;
import X.C1007020cCf;
import X.C1015870cQw;
import X.C1017960cUJ;
import X.C1466205hp;
import X.C359050Dvg;
import X.C399901aE;
import X.C780320UcV;
import X.C787880Uoh;
import X.C964800b6Z;
import X.C970260bFN;
import X.C979750bUg;
import X.C980760bWJ;
import X.C983690bb2;
import X.C984030bba;
import X.C984700bcf;
import X.C986250bfA;
import X.C986360bfL;
import X.C987640bhP;
import X.C987930bhs;
import X.C988020bi1;
import X.C990600bmB;
import X.C990610bmC;
import X.C990640bmF;
import X.C990660bmH;
import X.C990750bmQ;
import X.C991430bnW;
import X.C997300bwz;
import X.C999630c0k;
import X.InterfaceC1007060cCj;
import X.InterfaceC1022260cbF;
import X.InterfaceC973680bKt;
import X.InterfaceC979920bUx;
import X.InterfaceC980900bWX;
import X.InterfaceC985750beM;
import X.InterfaceC986940bgH;
import X.InterfaceC990770bmS;
import X.InterfaceC996750bw6;
import Y.ACListenerS16S0200000_2;
import Y.ARunnableS146S0200000_4;
import Y.AUListenerS208S0100000_23;
import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.content.res.ResourcesCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.ug.UGFileUtilsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.keva.Keva;
import com.bytedance.locallife.aweme.groupon.basicmodule.commonapi.model.RefreshType;
import com.bytedance.locallife.aweme.groupon.basicmodule.location.dialog.NearbyLocationDialog;
import com.bytedance.locallife.aweme.groupon.bizmodule.common.changecity.CityChangeHandler;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.LifeGrouponStayRecognition;
import com.bytedance.locallife.aweme.groupon.bizmodule.guide.pin.NearbyC2WatchFeedRecognition;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.action.ShowLiveWindowAction;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.dismissanimation.HalfDismissAnimType;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.dismissanimation.animator.HalfToEntranceDismissAnimator;
import com.bytedance.locallife.aweme.groupon.bizmodule.search.NearbyC2Search;
import com.bytedance.locallife.aweme.groupon.bizmodule.search.view.NearbyC2FixedContainer$showNormalAnim$exposeAnim$1$2$1;
import com.bytedance.locallife.aweme.groupon.bizmodule.undertake.handler.fullpage.NearbyFullPageAbilityImpl;
import com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2CitySelectorComponent;
import com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2LiveWindowComponent;
import com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2PageStateComponent;
import com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2ResourceComponent;
import com.bytedance.locallife.aweme.groupon.container.viewmodel.NearbyContainerViewModel;
import com.bytedance.locallife.aweme.groupon.guesslike.contain.GuessLikeContainer;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.GuessLikePageViewModel;
import com.bytedance.locallife.aweme.groupon.guesslike.view.viewmodel.LiveViewModel;
import com.bytedance.locallife.aweme.groupon.struct.CloseAnimationConfig;
import com.bytedance.locallife.aweme.groupon.struct.HalfCloseAction;
import com.bytedance.locallife.aweme.groupon.struct.NearbyOpenSubPageStruct;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.cloudcontrol.library.utils.Worker;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.basic.experiment.GrouponTopToolEntranceExp;
import com.ss.android.ugc.aweme.basic.experiment.TopToolConfig;
import com.ss.android.ugc.aweme.basic.utils.NLynxShotHelper;
import com.ss.android.ugc.aweme.basic.utils.NLynxShotScene;
import com.ss.android.ugc.aweme.bizmodule.c2feed.experiment.FeedLiveCardAutoRefreshTagExp;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.holder.NearbyC2CardMobUtils;
import com.ss.android.ugc.aweme.bizmodule.c2feed.feed.presenter.NearbyC2LynxPresenter;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.CommonResourceAbility;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.ResourceType;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.activityentrance.NearbyC2ActivityEntranceHandler;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.activityentrance.NearbyC2ActivityEntranceView;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.commondialog.ClickThroughDialogDataStruct;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.commondialog.ClickThroughDialogHandler;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.model.CommonDataStruct;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.model.CommonResourceDataStruct;
import com.ss.android.ugc.aweme.bizmodule.common.commonresource.popup.NearbyCommonPopupHandler;
import com.ss.android.ugc.aweme.bizmodule.common.moving.reminder.GrouponTabMovingReminder;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbyPendantStruct;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.feedCard.utils.NearbyVideoMobHelper;
import com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleAnimEvent;
import com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleGuideKeva;
import com.ss.android.ugc.aweme.container.common.feedstyle.NearbyFeedStyleInitConfig;
import com.ss.android.ugc.aweme.container.full.NearbyFullScreenFragmentPanel;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.NearbyCities;
import com.ss.android.ugc.aweme.feed.model.nearby.GrouponTransStruct;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.fence.GuideTypeModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.live.utils.AwemeUtilsKt;
import com.ss.android.ugc.aweme.nearby.NearbyFeedStyle;
import com.ss.android.ugc.aweme.o.c2feed.core.model.C2Model;
import com.ss.android.ugc.aweme.poi.dcard.DCardLynxLayer;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.tab2.item_show.ItemVisibleObserver;
import com.ss.android.ugc.aweme.profile.tab2.item_show.OtherEventObserver;
import com.ss.android.ugc.aweme.profile.util.extensions.LayoutParamExtensionsKt;
import com.ss.android.ugc.aweme.service.BootHomeStyleService;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS548S0200000_23;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes17.dex */
public class ALambdaS548S0200000_23 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS548S0200000_23(C1466205hp c1466205hp, C984030bba c984030bba, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1466205hp;
        this.l1 = c984030bba;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS548S0200000_23(InterfaceC973680bKt interfaceC973680bKt, NearbyC2CitySelectorComponent nearbyC2CitySelectorComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC973680bKt;
        this.l1 = nearbyC2CitySelectorComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS548S0200000_23(InterfaceC973680bKt interfaceC973680bKt, NearbyC2ResourceComponent nearbyC2ResourceComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC973680bKt;
        this.l1 = nearbyC2ResourceComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS548S0200000_23(C1002510c5O c1002510c5O, InterfaceC996750bw6 interfaceC996750bw6, int i) {
        super(0);
        this.$t = i;
        this.l0 = c1002510c5O;
        this.l1 = interfaceC996750bw6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS548S0200000_23(InterfaceC1022260cbF interfaceC1022260cbF, C964800b6Z c964800b6Z, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1022260cbF;
        this.l1 = c964800b6Z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS548S0200000_23(AbsFragment absFragment, View view, int i) {
        super(0);
        this.$t = i;
        this.l0 = absFragment;
        this.l1 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS548S0200000_23(CityChangeHandler cityChangeHandler, NearbyCities.CityBean cityBean, int i) {
        super(0);
        this.$t = i;
        this.l1 = cityChangeHandler;
        this.l0 = cityBean;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS548S0200000_23(ShowLiveWindowAction showLiveWindowAction, FrameLayout frameLayout, int i) {
        super(0);
        this.$t = i;
        this.l1 = showLiveWindowAction;
        this.l0 = frameLayout;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS548S0200000_23(NearbyFullPageAbilityImpl nearbyFullPageAbilityImpl, C1002130c4m c1002130c4m, int i) {
        super(0);
        this.$t = i;
        this.l1 = nearbyFullPageAbilityImpl;
        this.l0 = c1002130c4m;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS548S0200000_23(GuessLikeContainer guessLikeContainer, GuessLikePageViewModel guessLikePageViewModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = guessLikeContainer;
        this.l0 = guessLikePageViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS548S0200000_23(LiveViewModel liveViewModel, C991430bnW c991430bnW, int i) {
        super(0);
        this.$t = i;
        this.l1 = liveViewModel;
        this.l0 = c991430bnW;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS548S0200000_23(NearbyC2LynxPresenter nearbyC2LynxPresenter, View view, int i) {
        super(0);
        this.$t = i;
        this.l1 = nearbyC2LynxPresenter;
        this.l0 = view;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS548S0200000_23(NearbyC2ActivityEntranceView nearbyC2ActivityEntranceView, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = nearbyC2ActivityEntranceView;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS548S0200000_23(NearbyFeedStyleAnimEvent nearbyFeedStyleAnimEvent, NearbyC2Search nearbyC2Search, int i) {
        super(0);
        this.$t = i;
        this.l0 = nearbyFeedStyleAnimEvent;
        this.l1 = nearbyC2Search;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS548S0200000_23(NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel, C999630c0k c999630c0k, int i) {
        super(0);
        this.$t = i;
        this.l1 = nearbyFullScreenFragmentPanel;
        this.l0 = c999630c0k;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS548S0200000_23(NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel, NearbyFeedStyleAnimEvent nearbyFeedStyleAnimEvent, int i) {
        super(0);
        this.$t = i;
        this.l1 = nearbyFullScreenFragmentPanel;
        this.l0 = nearbyFeedStyleAnimEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS548S0200000_23(Aweme aweme, NearbyC2LiveWindowComponent nearbyC2LiveWindowComponent, int i) {
        super(0);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = nearbyC2LiveWindowComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS548S0200000_23(OtherEventObserver otherEventObserver, ItemVisibleObserver.VisibleReason visibleReason, int i) {
        super(0);
        this.$t = i;
        this.l1 = otherEventObserver;
        this.l0 = visibleReason;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS548S0200000_23(Function0 function0, Function0<Unit> function02, NearbyPageType nearbyPageType) {
        super(0);
        this.$t = nearbyPageType;
        this.l0 = function0;
        this.l1 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS548S0200000_23(Function1 function1, Function1<? super C970260bFN, Unit> function12, C970260bFN c970260bFN) {
        super(0);
        this.$t = c970260bFN;
        this.l0 = function1;
        this.l1 = function12;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS548S0200000_23 aLambdaS548S0200000_23) {
        ((GuessLikeContainer) aLambdaS548S0200000_23.l1).LJIJ((GuessLikePageViewModel) aLambdaS548S0200000_23.l0, null, true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS548S0200000_23 aLambdaS548S0200000_23) {
        NearbyC2ActivityEntranceView nearbyC2ActivityEntranceView = (NearbyC2ActivityEntranceView) aLambdaS548S0200000_23.l1;
        return new C990750bmQ(nearbyC2ActivityEntranceView.b, (Context) aLambdaS548S0200000_23.l0, nearbyC2ActivityEntranceView);
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS548S0200000_23 aLambdaS548S0200000_23) {
        ((Function1) aLambdaS548S0200000_23.l0).invoke((C970260bFN) aLambdaS548S0200000_23.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS548S0200000_23 aLambdaS548S0200000_23) {
        ((Function1) aLambdaS548S0200000_23.l0).invoke((C970260bFN) aLambdaS548S0200000_23.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS548S0200000_23 aLambdaS548S0200000_23) {
        ((HalfToEntranceDismissAnimator) aLambdaS548S0200000_23.l1).LJ((C1001870c4M) aLambdaS548S0200000_23.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS548S0200000_23 aLambdaS548S0200000_23) {
        ((C1007020cCf) aLambdaS548S0200000_23.l1).c = (InterfaceC1007060cCj) aLambdaS548S0200000_23.l0;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS548S0200000_23 aLambdaS548S0200000_23) {
        ((Function0) aLambdaS548S0200000_23.l0).invoke();
        NearbyLocationDialog.LIZLLL.LIZJ((NearbyPageType) aLambdaS548S0200000_23.l1, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS548S0200000_23 aLambdaS548S0200000_23) {
        ((C990600bmB) aLambdaS548S0200000_23.l1).r = null;
        ((ValueAnimator) aLambdaS548S0200000_23.l0).start();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS548S0200000_23 aLambdaS548S0200000_23) {
        NearbyC2PageStateComponent nearbyC2PageStateComponent = (NearbyC2PageStateComponent) aLambdaS548S0200000_23.l1;
        return new LifeGrouponStayRecognition(nearbyC2PageStateComponent.e, nearbyC2PageStateComponent.c, ((InterfaceC973680bKt) aLambdaS548S0200000_23.l0).LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS548S0200000_23 aLambdaS548S0200000_23) {
        NearbyC2PageStateComponent nearbyC2PageStateComponent = (NearbyC2PageStateComponent) aLambdaS548S0200000_23.l1;
        return new NearbyC2WatchFeedRecognition(nearbyC2PageStateComponent.e, nearbyC2PageStateComponent.c, ((InterfaceC973680bKt) aLambdaS548S0200000_23.l0).LJII());
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS548S0200000_23 aLambdaS548S0200000_23) {
        C990610bmC c990610bmCLLLZZIL = ((NearbyFullScreenFragmentPanel) aLambdaS548S0200000_23.l1).LLLZZIL();
        NearbyFeedStyleAnimEvent event = (NearbyFeedStyleAnimEvent) aLambdaS548S0200000_23.l0;
        c990610bmCLLLZZIL.getClass();
        Intrinsics.checkNotNullParameter(event, "event");
        c990610bmCLLLZZIL.d.setValue(event);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS548S0200000_23 aLambdaS548S0200000_23) {
        Long l;
        InterfaceC1022260cbF interfaceC1022260cbF = (InterfaceC1022260cbF) aLambdaS548S0200000_23.l0;
        C964800b6Z c964800b6Z = (C964800b6Z) aLambdaS548S0200000_23.l1;
        if (c964800b6Z != null) {
            l = c964800b6Z.LIZIZ;
        } else {
            l = null;
        }
        interfaceC1022260cbF.LIZ(l);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS548S0200000_23 aLambdaS548S0200000_23) {
        final DCardLynxLayer dCardLynxLayer = (DCardLynxLayer) aLambdaS548S0200000_23.l1;
        final Uri uri = (Uri) aLambdaS548S0200000_23.l0;
        ThreadUtils.LIZIZ(new Runnable() { // from class: X.0cL9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                dCardLynxLayer.LJFF(uri);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS548S0200000_23 aLambdaS548S0200000_23) {
        C1466205hp c1466205hp = (C1466205hp) aLambdaS548S0200000_23.l0;
        c1466205hp.getView();
        TimonTransmit.android_view_View_post(c1466205hp, ((C984030bba) aLambdaS548S0200000_23.l1).LJFF);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS548S0200000_23 aLambdaS548S0200000_23) {
        ((Uri.Builder) aLambdaS548S0200000_23.l1).appendQueryParameter("life_homepage_fresh_type", C997300bwz.LIZIZ((NearbyPageType) aLambdaS548S0200000_23.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS548S0200000_23 aLambdaS548S0200000_23) {
        String name;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        CityChangeHandler cityChangeHandler = (CityChangeHandler) aLambdaS548S0200000_23.l1;
        NearbyCities.CityBean cityBean = (NearbyCities.CityBean) aLambdaS548S0200000_23.l0;
        linkedHashMap.put("life_homepage_fresh_type", C997300bwz.LIZIZ(cityChangeHandler.LIZJ));
        NearbyCities.CityBean cityBeanLIZ = C1006140cBF.LIZ();
        String str = "";
        if (cityBeanLIZ == null || (name = cityBeanLIZ.getName()) == null) {
            name = "";
        }
        linkedHashMap.put("from_city_name", name);
        String name2 = cityBean.getName();
        if (name2 != null) {
            str = name2;
        }
        linkedHashMap.put("to_city_name", str);
        C1002310c54.LIZJ("life_window_city_change_show", linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS548S0200000_23 aLambdaS548S0200000_23) {
        FrameLayout frameLayout;
        TopToolConfig topToolConfig = GrouponTopToolEntranceExp.LIZ;
        if (GrouponTopToolEntranceExp.LIZ(((InterfaceC973680bKt) aLambdaS548S0200000_23.l0).getPageType())) {
            return new FrameLayout(ApplicationHolder.getApplication());
        }
        View view = ((NearbyC2CitySelectorComponent) aLambdaS548S0200000_23.l1).h;
        if (view != null && (frameLayout = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.i24)) != null) {
            frameLayout.setVisibility(0);
            return frameLayout;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS548S0200000_23 aLambdaS548S0200000_23) {
        HashMap<NLynxShotScene, HashSet<String>> map = NLynxShotHelper.LJ;
        HashSet<String> hashSet = map.get(((C1002510c5O) aLambdaS548S0200000_23.l0).LIZ);
        if (hashSet == null) {
            C1002510c5O c1002510c5O = (C1002510c5O) aLambdaS548S0200000_23.l0;
            map.put(c1002510c5O.LIZ, SetsKt__SetsKt.hashSetOf(c1002510c5O.LIZJ));
        } else {
            hashSet.add(((C1002510c5O) aLambdaS548S0200000_23.l0).LIZJ);
        }
        NLynxShotHelper.LIZ.LIZ++;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS548S0200000_23 aLambdaS548S0200000_23) {
        String name;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        CityChangeHandler cityChangeHandler = (CityChangeHandler) aLambdaS548S0200000_23.l1;
        NearbyCities.CityBean cityBean = (NearbyCities.CityBean) aLambdaS548S0200000_23.l0;
        linkedHashMap.put("life_homepage_fresh_type", C997300bwz.LIZIZ(cityChangeHandler.LIZJ));
        NearbyCities.CityBean cityBeanLIZ = C1006140cBF.LIZ();
        String str = "";
        if (cityBeanLIZ == null || (name = cityBeanLIZ.getName()) == null) {
            name = "";
        }
        linkedHashMap.put("from_city_name", name);
        String name2 = cityBean.getName();
        if (name2 != null) {
            str = name2;
        }
        linkedHashMap.put("to_city_name", str);
        C1002310c54.LIZJ("life_window_city_change_show", linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS548S0200000_23 aLambdaS548S0200000_23) {
        String schema;
        if (((GrouponTabMovingReminder) aLambdaS548S0200000_23.l1).LJFF()) {
            schema = ((GuideTypeModel) aLambdaS548S0200000_23.l0).getBannerSchema();
        } else {
            schema = ((GuideTypeModel) aLambdaS548S0200000_23.l0).getSchema();
        }
        SmartRouter.buildRoute(((GrouponTabMovingReminder) aLambdaS548S0200000_23.l1).LIZ, schema).open();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS548S0200000_23 aLambdaS548S0200000_23) {
        NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel = (NearbyFullScreenFragmentPanel) aLambdaS548S0200000_23.l1;
        C999630c0k c999630c0k = (C999630c0k) aLambdaS548S0200000_23.l0;
        C990610bmC c990610bmCLLLZZIL = nearbyFullScreenFragmentPanel.LLLZZIL();
        C988020bi1 c988020bi1 = c990610bmCLLLZZIL.a;
        if (c988020bi1 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("guideManager");
            c988020bi1 = null;
        }
        c988020bi1.LIZ(NearbyFeedStyle.FULL);
        c990610bmCLLLZZIL.d.setValue(new NearbyFeedStyleAnimEvent(NearbyFeedStyleAnimEvent.AnimStyle.DIALOG, NearbyFeedStyleAnimEvent.Action.HIDE, false, true, 4));
        nearbyFullScreenFragmentPanel.LLZLLLL(c999630c0k);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS548S0200000_23 aLambdaS548S0200000_23) {
        final View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        AbsFragment fragment = (AbsFragment) aLambdaS548S0200000_23.l0;
        View view = (View) aLambdaS548S0200000_23.l1;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.b_e_res_0x7f0a12fd);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (fragment.isViewValid()) {
            BootHomeStyleService.LIZ.getClass();
            BootHomeStyleService.Companion.LIZ().LJIILIIL(new Runnable() { // from class: X.07ta
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    int i = C14HE.LJIIL;
                    C14HE c14he = C920003bv.LIZ;
                    View viewLJII = C2209831BUc.LJII();
                    View view2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                    c14he.getClass();
                    if (C14HE.LJIILIIL && viewLJII != null && view2 != null) {
                        Worker.postMain(new ARunnableS146S0200000_4(view2, viewLJII, 1));
                    }
                }
            }, "bottom_tab");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS548S0200000_23 aLambdaS548S0200000_23) {
        Integer numValueOf;
        T t2;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("预渲染池子淘汰了");
        sb.append((C986250bfA) aLambdaS548S0200000_23.l1);
        sb.append("[数据为");
        C986360bfL c986360bfL = (C986360bfL) aLambdaS548S0200000_23.l0;
        if (c986360bfL != null && (t2 = c986360bfL.LIZIZ) != 0) {
            numValueOf = Integer.valueOf(t2.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS548S0200000_23 aLambdaS548S0200000_23) {
        CloseAnimationConfig closeAnimation;
        HalfCloseAction halfClosedAction;
        NearbyOpenSubPageStruct nearbyOpenSubPageStruct = ((NearbyFullPageAbilityImpl) aLambdaS548S0200000_23.l1).LIZIZ;
        if (nearbyOpenSubPageStruct != null && (halfClosedAction = nearbyOpenSubPageStruct.getHalfClosedAction()) != null) {
            closeAnimation = halfClosedAction.getCloseAnimation();
            if (closeAnimation != null) {
                closeAnimation.setAnimControlInfo(new Pair<>(Boolean.TRUE, null));
            }
        } else {
            closeAnimation = null;
        }
        NearbyPageType pageType = ((NearbyFullPageAbilityImpl) aLambdaS548S0200000_23.l1).LIZ;
        C1001780c4D c1001780c4D = new C1001780c4D((C1002130c4m) aLambdaS548S0200000_23.l0, HalfDismissAnimType.TO_ENTRANCE_WITH_MASK, closeAnimation);
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        new C1001740c49(pageType, c1001780c4D).LIZJ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS548S0200000_23 aLambdaS548S0200000_23) {
        final InterfaceC973680bKt interfaceC973680bKt = (InterfaceC973680bKt) aLambdaS548S0200000_23.l0;
        final CommonResourceAbility commonResourceAbility = (CommonResourceAbility) ((NearbyC2ResourceComponent) aLambdaS548S0200000_23.l1).l.getValue();
        final InterfaceC973680bKt interfaceC973680bKt2 = (InterfaceC973680bKt) aLambdaS548S0200000_23.l0;
        return CollectionsKt__CollectionsKt.listOf((Object[]) new InterfaceC979920bUx[]{new InterfaceC979920bUx(interfaceC973680bKt) { // from class: X.0bWd
            public final InterfaceC973680bKt a;

            @Override // X.InterfaceC979920bUx
            public final void LIZ() {
            }

            @Override // X.InterfaceC979920bUx
            public final void LIZJ() {
            }

            @Override // X.InterfaceC979920bUx
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC979920bUx
            public final void LJIIL(InterfaceC973680bKt context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC979920bUx
            public final Map<String, String> LJIILIIL() {
                return null;
            }

            @Override // X.InterfaceC979920bUx
            public final void onRequestFail() {
            }

            @Override // X.InterfaceC979920bUx
            public final void onDestroy() {
                CrashlyticsWrapper.log("TopGuideTabPinTop", "TopGuideTabGuideHandler onDestroy");
            }

            @Override // X.InterfaceC979920bUx
            public final ResourceType[] getResourceType() {
                return new ResourceType[]{ResourceType.GUIDE_TOP};
            }

            @Override // X.InterfaceC979920bUx
            public final void handlePageResume() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("TopGuideTabGuideHandler handlePageResume:");
                sb.append((Object) null);
                CrashlyticsWrapper.log("TopGuideTabPinTop", StringBuilderCache.release(sb));
            }

            @Override // X.InterfaceC979920bUx
            public final List<RefreshType> LJIJ() {
                return CollectionsKt__CollectionsKt.listOf((Object[]) new RefreshType[]{RefreshType.INIT, RefreshType.PULL_DOWN, RefreshType.CLICK_BOTTOM_NAV, RefreshType.REFRESH_FULL_AND_DUAL, RefreshType.UNDERTAKE_AUTO_REFRESH, RefreshType.RETRY});
            }

            {
                Intrinsics.checkNotNullParameter(interfaceC973680bKt, "nearbyChildContext");
                this.a = interfaceC973680bKt;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:122:0x0218  */
            /* JADX WARN: Type inference failed for: r1v11, types: [T, java.lang.Object] */
            /* JADX WARN: Type inference failed for: r2v0 */
            /* JADX WARN: Type inference failed for: r2v3, types: [kotlin.Unit] */
            /* JADX WARN: Type inference failed for: r2v4 */
            @Override // X.InterfaceC979920bUx
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LLILZ(com.ss.android.ugc.aweme.bizmodule.common.commonresource.model.CommonResourceDataStruct r19) {
                /*
                    Method dump skipped, instructions count: 617
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C980960bWd.LLILZ(com.ss.android.ugc.aweme.bizmodule.common.commonresource.model.CommonResourceDataStruct):void");
            }
        }, new NearbyCommonPopupHandler((CommonResourceAbility) ((NearbyC2ResourceComponent) aLambdaS548S0200000_23.l1).l.getValue(), (InterfaceC973680bKt) aLambdaS548S0200000_23.l0, ((NearbyC2ResourceComponent) aLambdaS548S0200000_23.l1).k), new ClickThroughDialogHandler(), new InterfaceC979920bUx(commonResourceAbility, interfaceC973680bKt2) { // from class: X.0bV1
            public final InterfaceC973680bKt a;

            @Override // X.InterfaceC979920bUx
            public final void LIZ() {
            }

            @Override // X.InterfaceC979920bUx
            public final void LIZJ() {
            }

            @Override // X.InterfaceC979920bUx
            public final void LIZLLL() {
            }

            @Override // X.InterfaceC979920bUx
            public final void LJIIL(InterfaceC973680bKt context) {
                Intrinsics.checkNotNullParameter(context, "context");
            }

            @Override // X.InterfaceC979920bUx
            public final Map<String, String> LJIILIIL() {
                return null;
            }

            @Override // X.InterfaceC979920bUx
            public final void handlePageResume() {
            }

            @Override // X.InterfaceC979920bUx
            public final void onDestroy() {
            }

            @Override // X.InterfaceC979920bUx
            public final void onRequestFail() {
            }

            @Override // X.InterfaceC979920bUx
            public final ResourceType[] getResourceType() {
                return new ResourceType[]{ResourceType.PENDANT};
            }

            @Override // X.InterfaceC979920bUx
            public final List<RefreshType> LJIJ() {
                return CollectionsKt__CollectionsKt.listOf((Object[]) new RefreshType[]{RefreshType.INIT, RefreshType.PULL_DOWN, RefreshType.CLICK_BOTTOM_NAV, RefreshType.REFRESH_FULL_AND_DUAL, RefreshType.UNDERTAKE_AUTO_REFRESH, RefreshType.RETRY, RefreshType.TRIGGER_RESOURCE, RefreshType.JSB_TRIGGER_FEED_RESOURCE, RefreshType.JSB_TRIGGER_RESOURCE, RefreshType.JSB_TRIGGER_FEED_RESOURCE_SETTING, RefreshType.JSB_TRIGGER_RESOURCE_SETTING});
            }

            @Override // X.InterfaceC979920bUx
            public final void LLILZ(CommonResourceDataStruct commonResourceDataStruct) {
                List<ClickThroughDialogDataStruct> throughPopUpListData;
                CommonDataStruct commonData;
                Integer loadType;
                String rawExposeData;
                if (commonResourceDataStruct != null && (throughPopUpListData = commonResourceDataStruct.getThroughPopUpListData()) != null) {
                    boolean z = false;
                    for (ClickThroughDialogDataStruct clickThroughDialogDataStruct : throughPopUpListData) {
                        if (clickThroughDialogDataStruct != null && (commonData = clickThroughDialogDataStruct.getCommonData()) != null && (loadType = commonData.getLoadType()) != null && loadType.intValue() == 1) {
                            try {
                                CommonDataStruct commonData2 = clickThroughDialogDataStruct.getCommonData();
                                if (commonData2 != null && commonData2.getRawExposeData() != null) {
                                    CommonDataStruct commonData3 = clickThroughDialogDataStruct.getCommonData();
                                    if (commonData3 != null) {
                                        rawExposeData = commonData3.getRawExposeData();
                                    } else {
                                        rawExposeData = null;
                                    }
                                    NearbyPendantStruct nearbyPendantStruct = (NearbyPendantStruct) GsonUtil.fromJson(rawExposeData, NearbyPendantStruct.class);
                                    NearbyContainerViewModel nearbyContainerViewModelLJII = this.a.LJII();
                                    if (nearbyContainerViewModelLJII != null) {
                                        nearbyContainerViewModelLJII.setNearbyPendantStruct(nearbyPendantStruct);
                                    }
                                    z = true;
                                }
                            } catch (JSONException e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.bi.com.com16.pen1.nea101", "uv", "org/json/JSONException", ProfileManager.VERSION);
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            }
                        }
                    }
                    if (z) {
                        return;
                    }
                }
                NearbyContainerViewModel nearbyContainerViewModelLJII2 = this.a.LJII();
                if (nearbyContainerViewModelLJII2 != null) {
                    nearbyContainerViewModelLJII2.setNearbyPendantStruct(null);
                }
            }

            {
                Intrinsics.checkNotNullParameter(interfaceC973680bKt2, "nearbyContext");
                this.a = interfaceC973680bKt2;
            }
        }, new NearbyC2ActivityEntranceHandler((InterfaceC973680bKt) aLambdaS548S0200000_23.l0)});
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS548S0200000_23 aLambdaS548S0200000_23) {
        NearbyPageType pageType;
        ((LiveViewModel) aLambdaS548S0200000_23.l1).LJJJJ();
        ResourcesCompat.getDrawable(((C991430bnW) aLambdaS548S0200000_23.l0).a.getContext().getResources(), R.drawable.__res_0x7f0849ed, ((C991430bnW) aLambdaS548S0200000_23.l0).a.getContext().getTheme());
        InterfaceC985750beM interfaceC985750beM = ((C991430bnW) aLambdaS548S0200000_23.l0).h;
        if (interfaceC985750beM != null) {
            pageType = interfaceC985750beM.getPageType();
        } else {
            pageType = null;
        }
        if (pageType == NearbyPageType.TAB_GROUP_BUY || pageType == NearbyPageType.PAGE_GROUP_BUY) {
            ((C780320UcV) FeedLiveCardAutoRefreshTagExp.LIZIZ.getValue()).LIZ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS548S0200000_23 aLambdaS548S0200000_23) {
        int iLIZ;
        RecyclerView.LayoutManager layoutManager = ((OtherEventObserver) aLambdaS548S0200000_23.l1).LIZ.getLayoutManager();
        if (layoutManager != null) {
            InterfaceC986940bgH interfaceC986940bgH = ((OtherEventObserver) aLambdaS548S0200000_23.l1).LIZIZ.LJFF;
            if (interfaceC986940bgH != null) {
                iLIZ = interfaceC986940bgH.LIZ();
            } else {
                iLIZ = 0;
            }
            int[] iArr = C359050Dvg.LIZ;
            int[] iArrLIZ = C359050Dvg.LIZ(((OtherEventObserver) aLambdaS548S0200000_23.l1).LIZ, iLIZ);
            OtherEventObserver otherEventObserver = (OtherEventObserver) aLambdaS548S0200000_23.l1;
            int i = iArrLIZ[0];
            int i2 = iArrLIZ[1];
            ItemVisibleObserver.VisibleReason visibleReason = (ItemVisibleObserver.VisibleReason) aLambdaS548S0200000_23.l0;
            otherEventObserver.getClass();
            if (i >= 0 && i2 >= 0) {
                int i3 = i2 + 1;
                while (i < i3) {
                    View viewFindViewByPosition = layoutManager.findViewByPosition(i);
                    if (viewFindViewByPosition != null) {
                        RecyclerView.ViewHolder childViewHolder = otherEventObserver.LIZ.getChildViewHolder(viewFindViewByPosition);
                        ItemVisibleObserver itemVisibleObserver = otherEventObserver.LIZIZ;
                        Intrinsics.checkNotNull(childViewHolder);
                        itemVisibleObserver.LIZ(childViewHolder, i, visibleReason);
                    }
                    i++;
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS548S0200000_23 aLambdaS548S0200000_23) throws JSONException {
        String nickname;
        String str;
        String str2;
        String str3;
        String string;
        HashMap map = new HashMap();
        Aweme aweme = (Aweme) aLambdaS548S0200000_23.l0;
        NearbyC2LiveWindowComponent nearbyC2LiveWindowComponent = (NearbyC2LiveWindowComponent) aLambdaS548S0200000_23.l1;
        final Map mapLJFF = NearbyC2CardMobUtils.LJFF(aweme, nearbyC2LiveWindowComponent.e, nearbyC2LiveWindowComponent.i);
        String str4 = "";
        NearbyVideoMobHelper.LIZ.LIZIZ(aweme, C979750bUg.LJIIJ(nearbyC2LiveWindowComponent.e), "", new Function2<String, String, Unit>() { // from class: com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2LiveWindowComponent$showLiveWindow$getLiveWindowParam$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str5, String str6) {
                String key = str5;
                String str7 = str6;
                Intrinsics.checkNotNullParameter(key, "key");
                Map<String, String> map2 = mapLJFF;
                if (str7 == null) {
                    str7 = "";
                }
                map2.put(key, str7);
                return Unit.INSTANCE;
            }
        });
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mob show(");
        User author = aweme.getAuthor();
        String str5 = null;
        if (author != null) {
            nickname = author.getNickname();
        } else {
            nickname = null;
        }
        sb.append(nickname);
        sb.append(')');
        StringBuilderCache.release(sb);
        HashMap<String, String> nearbyTrackParam = aweme.getNearbyTrackParam();
        if (nearbyTrackParam != null) {
            for (Map.Entry<String, String> entry : nearbyTrackParam.entrySet()) {
                mapLJFF.put(entry.getKey(), entry.getValue());
            }
        }
        HashMap map2 = new HashMap();
        GrouponTransStruct grouponTransStruct = aweme.getGrouponTransStruct();
        if (grouponTransStruct != null) {
            map2.put("recommend_info", grouponTransStruct.LIZJ());
            map2.put("brand_id", grouponTransStruct.LIZ());
        }
        JSONObject jSONObject = new JSONObject();
        NearbyPageType pageType = nearbyC2LiveWindowComponent.e;
        C980760bWJ c980760bWJ = nearbyC2LiveWindowComponent.i;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        JSONObject jSONObjectLIZ = C997300bwz.LIZ(aweme, pageType);
        JSONObject jSONObjectLIZ2 = C997300bwz.LIZ(aweme, pageType);
        if (aweme.nearbyIsRight) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        jSONObjectLIZ2.put("is_right", str);
        jSONObjectLIZ2.put("outer_card_id", aweme.nearbyOuterCardId);
        jSONObjectLIZ2.put("outer_card_order", aweme.nearbyOuterCardOrder);
        jSONObjectLIZ2.put("initial_group_id", aweme.getAid());
        jSONObjectLIZ2.put("initial_item_id", aweme.getAid());
        if (c980760bWJ != null) {
            str2 = c980760bWJ.c;
        } else {
            str2 = null;
        }
        jSONObjectLIZ2.put("groupon_session_id", str2);
        if (c980760bWJ != null) {
            str3 = c980760bWJ.a;
        } else {
            str3 = null;
        }
        jSONObjectLIZ2.put("feed_list_id", str3);
        if (c980760bWJ != null) {
            str5 = c980760bWJ.b;
        }
        jSONObjectLIZ2.put("fresh_session_id", str5);
        Room roomLIZ = AwemeUtilsKt.LIZ(aweme);
        if (roomLIZ != null && (string = Long.valueOf(roomLIZ.getRoomId()).toString()) != null) {
            str4 = string;
        }
        jSONObjectLIZ2.put("outer_card_room_id", str4);
        jSONObjectLIZ2.put("life_fresh_action_type", "fresh_dual_outer");
        jSONObjectLIZ2.put("live_entrance", "dual_outer");
        for (Map.Entry entry2 : map2.entrySet()) {
            jSONObjectLIZ2.put((String) entry2.getKey(), entry2.getValue());
        }
        jSONObjectLIZ.put("life_extra_info", jSONObjectLIZ2);
        jSONObject.put("log_info", jSONObjectLIZ);
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        mapLJFF.put("locallife_live_env_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        map.putAll(mapLJFF);
        map.put("is_life_mini_window", ProfileManager.VERSION);
        map.put("enter_from_merge", nearbyC2LiveWindowComponent.e.getEnterFrom());
        map.put("life_homepage_fresh_type", C997300bwz.LIZIZ(nearbyC2LiveWindowComponent.e));
        return map;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$20(kotlin.jvm.internal.ALambdaS548S0200000_23 r12) {
        /*
            Method dump skipped, instructions count: 259
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS548S0200000_23.invoke$20(kotlin.jvm.internal.ALambdaS548S0200000_23):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS548S0200000_23 aLambdaS548S0200000_23) {
        String name;
        String strRelease;
        InterfaceC980900bWX interfaceC980900bWXLIZIZ;
        Map<String, String> mapJe;
        LifecycleOwner viewLifecycleOwner;
        Context context = UGFileUtilsKt.getContext();
        ShowLiveWindowAction showLiveWindowAction = (ShowLiveWindowAction) aLambdaS548S0200000_23.l1;
        String jumpUrl = showLiveWindowAction.LIZ.getJumpUrl();
        CrashlyticsWrapper.log("ShowLiveWindowAction", "appendParamTo...old uri = " + jumpUrl);
        try {
            C1017960cUJ c1017960cUJ = C1017960cUJ.LIZ;
            JSONObject jSONObjectLIZJ = C1017960cUJ.LIZJ(showLiveWindowAction.LIZIZ);
            Uri.Builder builderBuildUpon = Uri.parse(jumpUrl).buildUpon();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("previous_enter_from", "project_confirm_page");
            jSONObject.put("previous_enter_method", "finish_payment_auto_landing");
            jSONObject.put("life_homepage_fresh_type", C997300bwz.LIZIZ(showLiveWindowAction.LIZIZ));
            jSONObject.put("is_life_mini_window", ProfileManager.VERSION);
            jSONObject.put("life_extra_info", jSONObjectLIZJ);
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("extra_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            JSONObject jSONObject2 = new JSONObject();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("life_extra_info", jSONObjectLIZJ);
            jSONObject2.put("log_info", jSONObject3);
            jumpUrl = builderAppendQueryParameter.appendQueryParameter("locallife_live_env_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2)).build().toString();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bi.hal.act1.sho112", "appart", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        CrashlyticsWrapper.log("ShowLiveWindowAction", "appendParamTo...new uri = " + jumpUrl);
        SmartRouter.buildRoute(context, jumpUrl).open();
        ShowLiveWindowAction showLiveWindowAction2 = (ShowLiveWindowAction) aLambdaS548S0200000_23.l1;
        FrameLayout frameLayout = (FrameLayout) aLambdaS548S0200000_23.l0;
        showLiveWindowAction2.getClass();
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC980900bWX interfaceC980900bWXLIZIZ2 = null;
        linkedHashMap.putAll(C399901aE.LIZ(C997300bwz.LIZ(null, showLiveWindowAction2.LIZIZ)));
        String strLJI = NearbyC2CardMobUtils.LJI();
        if (strLJI == null) {
            strLJI = "";
        }
        linkedHashMap.put("tab_city", strLJI);
        linkedHashMap.put("room_id", String.valueOf(showLiveWindowAction2.LIZ.getRoomId()));
        NearbyCities.CityBean cityBeanLIZIZ = C1006140cBF.LIZIZ(showLiveWindowAction2.LIZIZ);
        if (cityBeanLIZIZ == null || (name = cityBeanLIZIZ.getName()) == null) {
            name = "";
        }
        linkedHashMap.put("device_city", name);
        linkedHashMap.put("enter_from", C979750bUg.LJIIJ(showLiveWindowAction2.LIZIZ));
        NearbyVideoMobHelper.LIZ.LIZIZ(null, C979750bUg.LJIIJ(showLiveWindowAction2.LIZIZ), "", new Function2<String, String, Unit>() { // from class: com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.action.ShowLiveWindowAction$mobClick$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(2);
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(String str, String str2) {
                String key = str;
                String str3 = str2;
                Intrinsics.checkNotNullParameter(key, "key");
                Map<String, String> map = linkedHashMap;
                if (str3 == null) {
                    str3 = "";
                }
                map.put(key, str3);
                return Unit.INSTANCE;
            }
        });
        linkedHashMap.put("feed_type", "live");
        linkedHashMap.putAll((Map) ((Function0) showLiveWindowAction2.LJFF.getValue()).invoke());
        C1017960cUJ c1017960cUJ2 = C1017960cUJ.LIZ;
        JSONObject jSONObjectLIZJ2 = C1017960cUJ.LIZJ(showLiveWindowAction2.LIZIZ);
        if (jSONObjectLIZJ2 != null) {
            linkedHashMap.put("life_extra_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZJ2));
        }
        linkedHashMap.put("life_feed_live_window", ProfileManager.VERSION);
        linkedHashMap.put("life_is_ad", GeckoXAdapter.INVALID_BUCKET_ID);
        Fragment fragment = showLiveWindowAction2.LIZLLL;
        if (fragment != null && (viewLifecycleOwner = fragment.getViewLifecycleOwner()) != null) {
            interfaceC980900bWXLIZIZ2 = C984700bcf.LIZIZ.LIZIZ(viewLifecycleOwner);
        }
        String strLIZ = C983690bb2.LIZ(interfaceC980900bWXLIZIZ2);
        if (strLIZ == null) {
            strRelease = "c50067.d286381";
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(strLIZ);
            sb.append(".d286381");
            strRelease = StringBuilderCache.release(sb);
        }
        C1015870cQw.LIZIZ(linkedHashMap, frameLayout, strRelease, true, true, 10);
        LifecycleOwner lifecycleOwnerLIZ = C787880Uoh.LIZ(showLiveWindowAction2.LIZIZ);
        if (lifecycleOwnerLIZ != null && (interfaceC980900bWXLIZIZ = C984700bcf.LIZIZ.LIZIZ(lifecycleOwnerLIZ)) != null && (mapJe = interfaceC980900bWXLIZIZ.Je()) != null) {
            linkedHashMap.putAll(mapJe);
        }
        C1002310c54.LIZJ("fresh_client_click", linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS548S0200000_23 aLambdaS548S0200000_23) {
        int i = C990660bmH.LIZ[((NearbyFeedStyleAnimEvent) aLambdaS548S0200000_23.l0).LIZ.ordinal()];
        C988020bi1 c988020bi1 = null;
        if (i != 1) {
            if (i == 2) {
                final C990600bmB c990600bmB = ((NearbyC2Search) aLambdaS548S0200000_23.l1).h;
                if (c990600bmB == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("searchContainer");
                    c990600bmB = null;
                }
                if (c990600bmB.x && c990600bmB.k != null && c990600bmB.l != null && c990600bmB.j != null) {
                    InterfaceC990770bmS interfaceC990770bmS = c990600bmB.c;
                    if (interfaceC990770bmS != null) {
                        interfaceC990770bmS.onShow();
                    }
                    LayoutParamExtensionsKt.setLayoutGravity(c990600bmB.k, 8388613);
                    c990600bmB.k.setSelected(true);
                    c990600bmB.k.setVisibility(0);
                    c990600bmB.k.measure(-2, -2);
                    c990600bmB.l.setShowGradientBorder(true);
                    c990600bmB.l.setActivityEnable(c990600bmB.y);
                    float f = -(c990600bmB.k.getMeasuredWidth() - c990600bmB.j.getWidth());
                    float f2 = -C987640bhP.LIZ(30);
                    final ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(f2, f);
                    c990600bmB.u = valueAnimatorOfFloat;
                    valueAnimatorOfFloat.addUpdateListener(new AUListenerS208S0100000_23(c990600bmB, 4));
                    Intrinsics.checkNotNull(valueAnimatorOfFloat);
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat, new Animator.AnimatorListener() { // from class: X.0bmJ
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            C990600bmB c990600bmB2 = c990600bmB;
                            c990600bmB2.u = null;
                            c990600bmB2.k.setVisibility(8);
                            InterfaceC990770bmS interfaceC990770bmS2 = c990600bmB.c;
                            if (interfaceC990770bmS2 != null) {
                                interfaceC990770bmS2.onHide();
                            }
                        }
                    });
                    valueAnimatorOfFloat.setDuration(333L);
                    ValueAnimator valueAnimatorOfFloat2 = ValueAnimator.ofFloat(f, f2);
                    c990600bmB.s = valueAnimatorOfFloat2;
                    valueAnimatorOfFloat2.addUpdateListener(new AUListenerS208S0100000_23(c990600bmB, 3));
                    Intrinsics.checkNotNull(valueAnimatorOfFloat2);
                    TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat2, new Animator.AnimatorListener() { // from class: X.08wJ
                        public DelegateAnimatorListener _d_p;

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationCancel(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationRepeat(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationStart(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                        }

                        @Override // android.animation.Animator.AnimatorListener
                        public final void onAnimationEnd(Animator animator) {
                            Intrinsics.checkNotNullParameter(animator, "animator");
                            C990600bmB c990600bmB2 = c990600bmB;
                            c990600bmB2.s = null;
                            c990600bmB2.f2770t = BuildersKt__Builders_commonKt.launch$default(c990600bmB2.v, null, null, new NearbyC2FixedContainer$showNormalAnim$exposeAnim$1$2$1(valueAnimatorOfFloat, c990600bmB2, null), 3, null);
                        }
                    });
                    valueAnimatorOfFloat2.setDuration(420L);
                    valueAnimatorOfFloat2.start();
                }
            }
        } else {
            final C990600bmB c990600bmB2 = ((NearbyC2Search) aLambdaS548S0200000_23.l1).h;
            if (c990600bmB2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("searchContainer");
                c990600bmB2 = null;
            }
            if (c990600bmB2.x && c990600bmB2.f2769m != null && c990600bmB2.l != null && c990600bmB2.o != null && c990600bmB2.j != null) {
                InterfaceC990770bmS interfaceC990770bmS2 = c990600bmB2.c;
                if (interfaceC990770bmS2 != null) {
                    interfaceC990770bmS2.onShow();
                }
                LayoutParamExtensionsKt.setLayoutGravity(c990600bmB2.f2769m, 8388613);
                c990600bmB2.f2769m.setSelected(false);
                c990600bmB2.f2769m.setVisibility(0);
                c990600bmB2.l.setShowGradientBorder(false);
                c990600bmB2.l.setActivityEnable(c990600bmB2.y);
                c990600bmB2.f2769m.measure(-2, -2);
                FrameLayout frameLayout = c990600bmB2.f2769m;
                frameLayout.layout(0, 0, frameLayout.getMeasuredWidth(), c990600bmB2.f2769m.getMeasuredHeight());
                float f3 = -(c990600bmB2.f2769m.getMeasuredWidth() - c990600bmB2.j.getWidth());
                float f4 = -(c990600bmB2.f2769m.getMeasuredWidth() - c990600bmB2.o.getLeft());
                final ValueAnimator valueAnimatorOfFloat3 = ValueAnimator.ofFloat(f4, f3);
                c990600bmB2.q = valueAnimatorOfFloat3;
                valueAnimatorOfFloat3.addUpdateListener(new AUListenerS208S0100000_23(c990600bmB2, 2));
                valueAnimatorOfFloat3.setDuration(333L);
                Intrinsics.checkNotNull(valueAnimatorOfFloat3);
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat3, new Animator.AnimatorListener() { // from class: X.0bmI
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        C990600bmB c990600bmB3 = c990600bmB2;
                        c990600bmB3.q = null;
                        c990600bmB3.f2769m.setVisibility(8);
                        InterfaceC990770bmS interfaceC990770bmS3 = c990600bmB2.c;
                        if (interfaceC990770bmS3 != null) {
                            interfaceC990770bmS3.onHide();
                        }
                    }
                });
                ValueAnimator valueAnimatorOfFloat4 = ValueAnimator.ofFloat(f3, f4);
                c990600bmB2.p = valueAnimatorOfFloat4;
                valueAnimatorOfFloat4.addUpdateListener(new AUListenerS208S0100000_23(c990600bmB2, 1));
                valueAnimatorOfFloat4.setDuration(333L);
                Intrinsics.checkNotNull(valueAnimatorOfFloat4);
                TimonTransmit.android_animation_Animator_addListener(valueAnimatorOfFloat4, new Animator.AnimatorListener() { // from class: X.0bz1
                    public DelegateAnimatorListener _d_p;

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationCancel(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationRepeat(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationStart(Animator animator) {
                        Intrinsics.checkNotNullParameter(animator, "animator");
                    }

                    @Override // android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animator) throws Throwable {
                        Activity activity;
                        String strLIZ;
                        String strLJ;
                        Intrinsics.checkNotNullParameter(animator, "animator");
                        C990600bmB c990600bmB3 = c990600bmB2;
                        C990710bmM c990710bmMLIZ = null;
                        c990600bmB3.p = null;
                        Context context = c990600bmB3.getContext();
                        if ((context instanceof FragmentActivity) && (activity = (Activity) context) != null) {
                            int iLIZ = C987640bhP.LIZ(198);
                            int left = c990600bmB2.o.getLeft() - ((c990600bmB2.f2769m.getMeasuredWidth() - C987640bhP.LIZ(174)) / 2);
                            int left2 = c990600bmB2.o.getLeft() / 2;
                            int iLIZ2 = C987640bhP.LIZ(111);
                            C990600bmB c990600bmB4 = c990600bmB2;
                            C998590bz4 c998590bz4 = C998590bz4.LIZ;
                            NearbyPageType pageType = c990600bmB4.a.getPageType();
                            FrameLayout anchorView = c990600bmB2.f2769m;
                            int i2 = left - iLIZ;
                            int iLIZ3 = C987640bhP.LIZ(8);
                            float f5 = iLIZ2 - left2;
                            final ALambdaS548S0200000_23 aLambdaS548S0200000_232 = new ALambdaS548S0200000_23(c990600bmB2, valueAnimatorOfFloat3, 10);
                            Function0<Unit> onSwitchAnimConfirmClick = c990600bmB2.getOnSwitchAnimConfirmClick();
                            c998590bz4.getClass();
                            Intrinsics.checkNotNullParameter(pageType, "pageType");
                            Intrinsics.checkNotNullParameter(anchorView, "anchorView");
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(activity), R.layout.__res_0x7f0d26b6, null, false);
                            NearbyFeedStyleInitConfig nearbyFeedStyleInitConfigLIZ = NearbyFeedStyleInitConfig.LJIIIIZZ.LIZ(pageType, true);
                            if (nearbyFeedStyleInitConfigLIZ != null && (c990710bmMLIZ = nearbyFeedStyleInitConfigLIZ.LIZ()) != null && (strLJ = c990710bmMLIZ.LJ()) != null && strLJ.length() != 0) {
                                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id._2q__res_0x7f0abac3)).setText(strLJ);
                            }
                            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.ck__res_0x7f0a1553);
                            if (c990710bmMLIZ != null && (strLIZ = c990710bmMLIZ.LIZ()) != null && strLIZ.length() != 0 && strLIZ != null) {
                                textView.setText(strLIZ);
                            }
                            DuxPopover.Builder builder = new DuxPopover.Builder(activity);
                            builder.setUseDefaultView(false);
                            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            builder.setView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                            builder.setBgColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#393B44"));
                            builder.setAutoDismissDelayMillis(999000L);
                            builder.setNeedArrow(true);
                            builder.setOutSideTouchable(false);
                            builder.setOnDismissListener(new DuxPopover.OnBubbleDismissListener() { // from class: X.0bz3
                                @Override // com.bytedance.dux.popover.DuxPopover.OnBubbleDismissListener
                                public final void bubbleDismiss() {
                                    aLambdaS548S0200000_232.invoke();
                                }
                            });
                            builder.setXOffset(i2);
                            builder.setYOffset(iLIZ3);
                            builder.setArrowOffset(f5);
                            DuxPopover duxPopoverBuild = builder.build();
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, new ACListenerS16S0200000_2(duxPopoverBuild, onSwitchAnimConfirmClick, 236));
                            duxPopoverBuild.show(anchorView, 80, true);
                            c990600bmB4.r = duxPopoverBuild;
                            return;
                        }
                        C990600bmB c990600bmB5 = c990600bmB2;
                        final ValueAnimator valueAnimator = valueAnimatorOfFloat3;
                        TimonTransmit.android_view_View_postDelayed(c990600bmB5, new Runnable() { // from class: X.0bz2
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                valueAnimator.start();
                            }
                        }, 5000L);
                    }
                });
                valueAnimatorOfFloat4.start();
            }
        }
        C987930bhs c987930bhsLLJJJIL = ((NearbyC2Search) aLambdaS548S0200000_23.l1).LLJJJIL();
        NearbyFeedStyleAnimEvent.AnimStyle animStyle = ((NearbyFeedStyleAnimEvent) aLambdaS548S0200000_23.l0).LIZ;
        c987930bhsLLJJJIL.getClass();
        Intrinsics.checkNotNullParameter(animStyle, "animStyle");
        int i2 = C990640bmF.LIZ[animStyle.ordinal()];
        if (i2 != 1) {
            if (i2 == 2) {
                C988020bi1 c988020bi12 = c987930bhsLLJJJIL.d;
                if (c988020bi12 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("guideManager");
                } else {
                    c988020bi1 = c988020bi12;
                }
                NearbyFeedStyleGuideKeva nearbyFeedStyleGuideKeva = c988020bi1.LIZIZ;
                NearbyFeedStyle feedStyle = NearbyFeedStyle.DUAL;
                nearbyFeedStyleGuideKeva.getClass();
                Intrinsics.checkNotNullParameter(feedStyle, "feedStyle");
                Keva keva = nearbyFeedStyleGuideKeva.LIZ;
                String strName = feedStyle.name();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(nearbyFeedStyleGuideKeva.LIZLLL());
                sb.append("_has_done_first_guide_");
                sb.append(strName);
                keva.storeBoolean(StringBuilderCache.release(sb), true);
            }
        } else {
            C988020bi1 c988020bi13 = c987930bhsLLJJJIL.d;
            if (c988020bi13 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("guideManager");
            } else {
                c988020bi1 = c988020bi13;
            }
            c988020bi1.LIZIZ.LJFF(NearbyFeedStyle.DUAL, NearbyFeedStyleAnimEvent.AnimStyle.DIALOG);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS548S0200000_23(HalfToEntranceDismissAnimator halfToEntranceDismissAnimator, C1001870c4M c1001870c4M, int i) {
        super(0);
        this.$t = i;
        this.l1 = halfToEntranceDismissAnimator;
        this.l0 = c1001870c4M;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS548S0200000_23(C990600bmB c990600bmB, ValueAnimator valueAnimator, int i) {
        super(0);
        this.$t = i;
        this.l1 = c990600bmB;
        this.l0 = valueAnimator;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS548S0200000_23(Uri.Builder builder, NearbyPageType nearbyPageType, int i) {
        super(0);
        this.$t = i;
        this.l1 = builder;
        this.l0 = nearbyPageType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS548S0200000_23(GrouponTabMovingReminder grouponTabMovingReminder, GuideTypeModel guideTypeModel, int i) {
        super(0);
        this.$t = i;
        this.l1 = grouponTabMovingReminder;
        this.l0 = guideTypeModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS548S0200000_23(C986250bfA c986250bfA, C986250bfA c986250bfA2, C986360bfL<C2Model> c986360bfL) {
        super(0);
        this.$t = c986360bfL;
        this.l1 = c986250bfA;
        this.l0 = c986250bfA2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS548S0200000_23(C1007020cCf c1007020cCf, C1007020cCf c1007020cCf2, InterfaceC1007060cCj<?> interfaceC1007060cCj) {
        super(0);
        this.$t = interfaceC1007060cCj;
        this.l1 = c1007020cCf;
        this.l0 = c1007020cCf2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS548S0200000_23(DCardLynxLayer dCardLynxLayer, Uri uri, int i) {
        super(0);
        this.$t = i;
        this.l1 = dCardLynxLayer;
        this.l0 = uri;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS548S0200000_23(NearbyC2PageStateComponent nearbyC2PageStateComponent, InterfaceC973680bKt interfaceC973680bKt, int i) {
        super(0);
        this.$t = i;
        this.l1 = nearbyC2PageStateComponent;
        this.l0 = interfaceC973680bKt;
    }
}
