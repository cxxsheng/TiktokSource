package kotlin.jvm.internal;

import X.AnonymousClass1283;
import X.C0A9T;
import X.C122U;
import X.C124M;
import X.C124W;
import X.C12BK;
import X.C12BL;
import X.C1627510sLS;
import X.C1753206n1;
import X.C1758930vlQ;
import X.C183P;
import X.C19545211Sd;
import X.C19602411fv;
import X.C19619511ig;
import X.C19619911ik;
import X.C19624511jU;
import X.C19628411k7;
import X.C19642811mR;
import X.C19642911mS;
import X.C19647111n8;
import X.C19647211n9;
import X.C19647311nA;
import X.C19647911nG;
import X.C19650011nb;
import X.C19650211nd;
import X.C19654111oG;
import X.C19688311tm;
import X.C19698511vQ;
import X.C19698711vS;
import X.C19699211vX;
import X.C19705811wb;
import X.C19706211wf;
import X.C19707711wu;
import X.C19707811wv;
import X.C19708211wz;
import X.C19708611x3;
import X.C19708711x4;
import X.C19720211yv;
import X.C197347123a;
import X.C197348123b;
import X.C197349123c;
import X.C197407125i;
import X.C19758012Bz;
import X.C1EWE;
import X.C1F0T;
import X.C2537209qB;
import X.C645860PEv;
import X.C646030PFm;
import X.InterfaceC19606011gV;
import X.InterfaceC19618211iT;
import X.InterfaceC19626311jm;
import X.InterfaceC197421125w;
import X.InterfaceC2316021FeP;
import X.RunnableC19795112Qg;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.NinePatch;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.NinePatchDrawable;
import android.net.Uri;
import android.os.Looper;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.gamecp.base.core.service.IGameCPService;
import com.bytedance.android.gamecp.base.core.service.ITrackService;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.gamedetail.UniversalBtnConfig;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.GameCpInfo;
import com.bytedance.android.gamecp.business.GamePromoteManager;
import com.bytedance.android.gamecp.business.GamePromoteTrack;
import com.bytedance.android.gamecp.business.comment.CommentReplyListView;
import com.bytedance.android.gamecp.business.comment.adapter.CommentReplyListAdapter;
import com.bytedance.android.gamecp.business.comment.data.CommentDetail;
import com.bytedance.android.gamecp.business.comment.data.CommentReplyDetail;
import com.bytedance.android.gamecp.business.comment.data.EvaluationInfo;
import com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel;
import com.bytedance.android.gamecp.business.comment.data.ReplyInfo;
import com.bytedance.android.gamecp.business.gamedetail.base.track.GameDetailTrackV2;
import com.bytedance.android.gamecp.business.gamedetail.base.track.ViewExposureHelper;
import com.bytedance.android.gamecp.business.gamedetail.component.BaseGameDetailWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV6;
import com.bytedance.android.gamecp.business.gamedetail.component.comment.GameDetailCommentWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.betadownload.NewBetaDownloadPCWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.commentbutton.NewCommentComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.reservebutton.NewReserveComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.lynx.GameDetailLynxWidget;
import com.bytedance.android.gamecp.business.gamedetail.component.teamplayentrance.TeamPlayEntranceLayerComponent;
import com.bytedance.android.gamecp.business.gamedetail.component.titlebar.info.TitleBarInfoComponent;
import com.bytedance.android.gamecp.business.gamedetail.view.comment.GamePromoteCommentDetailAdapterV2;
import com.bytedance.android.gamecp.business.hybrid.uielement.GameDetailLynxCard;
import com.bytedance.android.gamecp.business.props.PropAccountListDialog;
import com.bytedance.android.gamecp.business.props.PropDetailPresenter;
import com.bytedance.android.gamecp.business.props.info.PropDetailInfo;
import com.bytedance.android.gamecp.common.collection.ObservableList;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GamePromoteStrategyContentAdapterV2;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.adapter.GameStrategyVideoViewHolder;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.component.AudienceGameDetailStrategyWidget;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyListDialog;
import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.page.GameStrategyTabWidgetV4;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceShowType;
import com.bytedance.android.gamecp.host_api.service.hybrid.IBrowserService;
import com.bytedance.android.gamecp.host_api.strategy.IFeedPlayerController;
import com.bytedance.android.gamecp.host_api.strategy.card.IAwemeCard;
import com.bytedance.android.gamecp.hybrid_impl.jsb.GameGetUserProfileMethod;
import com.bytedance.android.gamecp.live_impl.RoomContext;
import com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView;
import com.bytedance.android.gamecp.live_impl.timer.GameCardShowTimer;
import com.bytedance.android.gamecp.live_impl.toolbar.AnchorToolbarView;
import com.bytedance.android.gamecp.live_impl.toolbar.AudienceToolbarView;
import com.bytedance.android.gamecp.live_impl.utils.GamePromoteCardMonitor;
import com.bytedance.android.gamecp.live_impl.utils.PromoteCardLoadOpt;
import com.bytedance.android.live.browser.jsbridge.base.GameGetUserProfileResultModel;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.bussiness.txlogin.LoginFailErrorType;
import com.bytedance.gamecp.cloudgame_impl.dialog.TxLoginDialog;
import com.bytedance.gamecp.cloudgame_impl.helper.CGTXLoginBusiness;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameFloatViewHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.DownloadProvider;
import com.bytedance.gamecp.cloudgame_impl.jsb.CgQueryEnjoyCardInfoResultModel;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGCoreProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.track.TraceTxLoginStepEvent;
import com.bytedance.ies.sve_core.ReducerCombineContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.scx.engine.sc.SCGameEngineProxy;
import com.bytedance.scx.engine.sc.ipc.impl.SCXRenderProcessIpcProviderImpl;
import com.bytedance.scx.engine.sc.unity.channel.UnityMsgChannel;
import com.bytedance.scx.utils.SCXMonitor;
import com.bytedance.scx.utils.ScxPool;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerGameTimeOverNativeMask;
import com.ss.android.ugc.aweme.ad_xplayer_impl.views.AdXPlayerGameTimeOverWebMask;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.hamlet.api.IHamletRtcWrapper;
import com.ss.android.ugc.aweme.hamlet.impl.rtc.HamletWorldRtcMgr;
import com.ss.android.ugc.aweme.hamlet.impl.util.HamletPool;
import com.ss.android.ugc.aweme.hamlet.impl.util.LogUtil;
import com.ss.android.ugc.aweme.hamlet.impl.world.WorldTechMonitor;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.gamora.editor.sticker.read.categorypanel.ReadTextPageRecyclerViewAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.reflect.KProperty;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS976S0100000_39 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(C19619511ig c19619511ig, int i) {
        super(2);
        this.$t = i;
        this.l0 = c19619511ig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(C19698511vQ c19698511vQ, int i) {
        super(2);
        this.$t = i;
        this.l0 = c19698511vQ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(C19707811wv c19707811wv, int i) {
        super(2);
        this.$t = i;
        this.l0 = c19707811wv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(C19708211wz c19708211wz, int i) {
        super(2);
        this.$t = i;
        this.l0 = c19708211wz;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(C122U c122u, int i) {
        super(2);
        this.$t = i;
        this.l0 = c122u;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(InterfaceC2316021FeP interfaceC2316021FeP, int i) {
        super(2);
        this.$t = i;
        this.l0 = interfaceC2316021FeP;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS976S0100000_39(ViewExposureHelper viewExposureHelper, ViewExposureHelper<T> viewExposureHelper2) {
        super(2);
        this.$t = viewExposureHelper2;
        this.l0 = viewExposureHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS976S0100000_39(BaseGameDetailWidget baseGameDetailWidget, BaseGameDetailWidget<T> baseGameDetailWidget2) {
        super(2);
        this.$t = baseGameDetailWidget2;
        this.l0 = baseGameDetailWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(GameDetailCommentWidget gameDetailCommentWidget, int i) {
        super(2);
        this.$t = i;
        this.l0 = gameDetailCommentWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(NewBetaDownloadPCWidget newBetaDownloadPCWidget, int i) {
        super(2);
        this.$t = i;
        this.l0 = newBetaDownloadPCWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(NewCommentComponent newCommentComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = newCommentComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(NewReserveComponent newReserveComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = newReserveComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS976S0100000_39(GameDetailLynxWidget gameDetailLynxWidget, GameDetailLynxWidget<C19654111oG> gameDetailLynxWidget2) {
        super(2);
        this.$t = gameDetailLynxWidget2;
        this.l0 = gameDetailLynxWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(TeamPlayEntranceLayerComponent teamPlayEntranceLayerComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = teamPlayEntranceLayerComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(TitleBarInfoComponent titleBarInfoComponent, int i) {
        super(2);
        this.$t = i;
        this.l0 = titleBarInfoComponent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV2, int i) {
        super(2);
        this.$t = i;
        this.l0 = gamePromoteCommentDetailAdapterV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(PropAccountListDialog propAccountListDialog, int i) {
        super(2);
        this.$t = i;
        this.l0 = propAccountListDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(GameStrategyVideoViewHolder gameStrategyVideoViewHolder, int i) {
        super(2);
        this.$t = i;
        this.l0 = gameStrategyVideoViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(AudienceGameDetailStrategyWidget audienceGameDetailStrategyWidget, int i) {
        super(2);
        this.$t = i;
        this.l0 = audienceGameDetailStrategyWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(GameStrategyListDialog gameStrategyListDialog, int i) {
        super(2);
        this.$t = i;
        this.l0 = gameStrategyListDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(GameStrategyTabWidgetV4 gameStrategyTabWidgetV4, int i) {
        super(2);
        this.$t = i;
        this.l0 = gameStrategyTabWidgetV4;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(AnchorToolbarView anchorToolbarView, int i) {
        super(2);
        this.$t = i;
        this.l0 = anchorToolbarView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(AudienceToolbarView audienceToolbarView, int i) {
        super(2);
        this.$t = i;
        this.l0 = audienceToolbarView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(PromoteCardLoadOpt promoteCardLoadOpt, int i) {
        super(2);
        this.$t = i;
        this.l0 = promoteCardLoadOpt;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(CGTXLoginBusiness cGTXLoginBusiness, int i) {
        super(2);
        this.$t = i;
        this.l0 = cGTXLoginBusiness;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(CloudGameFloatViewHelper cloudGameFloatViewHelper, int i) {
        super(2);
        this.$t = i;
        this.l0 = cloudGameFloatViewHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(CGRuntimeProvider cGRuntimeProvider, int i) {
        super(2);
        this.$t = i;
        this.l0 = cGRuntimeProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(ReducerCombineContext reducerCombineContext, int i) {
        super(2);
        this.$t = i;
        this.l0 = reducerCombineContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(SCGameEngineProxy sCGameEngineProxy, int i) {
        super(2);
        this.$t = i;
        this.l0 = sCGameEngineProxy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(SCXRenderProcessIpcProviderImpl sCXRenderProcessIpcProviderImpl, int i) {
        super(2);
        this.$t = i;
        this.l0 = sCXRenderProcessIpcProviderImpl;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(AdXPlayerGameTimeOverWebMask adXPlayerGameTimeOverWebMask, int i) {
        super(2);
        this.$t = i;
        this.l0 = adXPlayerGameTimeOverWebMask;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(ReadTextPageRecyclerViewAdapter readTextPageRecyclerViewAdapter, int i) {
        super(2);
        this.$t = i;
        this.l0 = readTextPageRecyclerViewAdapter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS976S0100000_39(List list, List<C19545211Sd> list2) {
        super(2);
        this.$t = list2;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS976S0100000_39(Function0 function0, Function0<Unit> function02) {
        super(2);
        this.$t = function02;
        this.l0 = function0;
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
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj, obj2);
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return invoke$47(this, obj, obj2);
            case 48:
                return invoke$48(this, obj, obj2);
            case 49:
                return invoke$49(this, obj, obj2);
            case 50:
                return invoke$50(this, obj, obj2);
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(TxLoginDialog txLoginDialog, int i) {
        super(2);
        this.$t = i;
        this.l0 = txLoginDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS976S0100000_39(Function2 function2, Function2<? super LoginFailErrorType, ? super String, Unit> function22) {
        super(2);
        this.$t = function22;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(GameGetUserProfileMethod gameGetUserProfileMethod, int i) {
        super(2);
        this.$t = i;
        this.l0 = gameGetUserProfileMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(CommentReplyListView commentReplyListView, int i) {
        super(2);
        this.$t = i;
        this.l0 = commentReplyListView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(GameCardShowTimer gameCardShowTimer, int i) {
        super(2);
        this.$t = i;
        this.l0 = gameCardShowTimer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(AudienceGameDetailInfoWidgetV6 audienceGameDetailInfoWidgetV6, int i) {
        super(2);
        this.$t = i;
        this.l0 = audienceGameDetailInfoWidgetV6;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(C1F0T c1f0t, int i) {
        super(2);
        this.$t = i;
        this.l0 = c1f0t;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS976S0100000_39(DownloadProvider downloadProvider, int i) {
        super(2);
        this.$t = i;
        this.l0 = downloadProvider;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) throws JSONException {
        ((JSONObject) obj).put("page_tree", ((C1F0T) aLambdaS976S0100000_39.l0).toString());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object data) {
        String name = (String) obj;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        GameDetailLynxCard gameDetailLynxCard = ((GameDetailLynxWidget) aLambdaS976S0100000_39.l0).q;
        if (gameDetailLynxCard != null) {
            gameDetailLynxCard.LJI(name, data);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        IFeedPlayerController iFeedPlayerController;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Number) obj2).floatValue();
        GameStrategyVideoViewHolder gameStrategyVideoViewHolder = (GameStrategyVideoViewHolder) aLambdaS976S0100000_39.l0;
        IAwemeCard iAwemeCard = gameStrategyVideoViewHolder.e;
        if (iAwemeCard != null && (iFeedPlayerController = gameStrategyVideoViewHolder.y) != null) {
            iFeedPlayerController.LJI(zBooleanValue, iAwemeCard);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        String tabId = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        ((GameStrategyListDialog) aLambdaS976S0100000_39.l0).requestStrategyFeedList(true, false, tabId, iIntValue, 10);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        ((Number) obj).intValue();
        GameCardShowTimer gameCardShowTimer = ((C19698511vQ) aLambdaS976S0100000_39.l0).LJIIIZ.LJI;
        if (gameCardShowTimer.LIZIZ) {
            gameCardShowTimer.LJI();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        LoginFailErrorType failType = (LoginFailErrorType) obj;
        String toastMsg = (String) obj2;
        Intrinsics.checkNotNullParameter(failType, "failType");
        Intrinsics.checkNotNullParameter(toastMsg, "toastMsg");
        ((Function2) aLambdaS976S0100000_39.l0).invoke(failType, toastMsg);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        LoginFailErrorType failType = (LoginFailErrorType) obj;
        String msg = (String) obj2;
        Intrinsics.checkNotNullParameter(failType, "failType");
        Intrinsics.checkNotNullParameter(msg, "msg");
        ((Function2) aLambdaS976S0100000_39.l0).invoke(failType, msg);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        DetailPageViewItemProps data = (DetailPageViewItemProps) obj2;
        Intrinsics.checkNotNullParameter(data, "data");
        ((BaseGameDetailWidget) aLambdaS976S0100000_39.l0).Ih(zBooleanValue, data);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        IHamletRtcWrapper loadServiceByUser = (IHamletRtcWrapper) obj;
        String it = (String) obj2;
        Intrinsics.checkNotNullParameter(loadServiceByUser, "$this$loadServiceByUser");
        Intrinsics.checkNotNullParameter(it, "it");
        Lazy lazy = HamletPool.LIZ;
        final Function0 function0 = (Function0) aLambdaS976S0100000_39.l0;
        HamletPool.LIZJ(new Runnable() { // from class: X.12Sf
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                String str;
                boolean zLJIIJ = HamletWorldRtcMgr.LJIIJ();
                Lazy lazy2 = LogUtil.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("loadRtcPlugin result: ");
                sb.append(zLJIIJ);
                LogUtil.LIZ("HamletWorldRtcImpl", StringBuilderCache.release(sb));
                function0.invoke();
                C405550FoU.LIZJ("hamlet_plugin_load", null);
                if (zLJIIJ) {
                    str = "Success";
                } else {
                    str = "Failed";
                }
                WorldTechMonitor.containerFlow(0L, "LoadHamletPlugin", str, null);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        long jLongValue = ((Number) obj2).longValue();
        InterfaceC2316021FeP interfaceC2316021FeP = (InterfaceC2316021FeP) aLambdaS976S0100000_39.l0;
        if (interfaceC2316021FeP != null) {
            interfaceC2316021FeP.onProgress(iIntValue, jLongValue);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        String label = (String) obj;
        String refer = (String) obj2;
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(refer, "refer");
        ((GameDetailCommentWidget) aLambdaS976S0100000_39.l0).sendIntent(new C19619911ik(label, refer));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        C1758930vlQ state = (C1758930vlQ) obj;
        C19650011nb c19650011nb = (C19650011nb) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        JSONObject jSONObject = state.LIZ;
        if (jSONObject != null) {
            return ((NewCommentComponent) aLambdaS976S0100000_39.l0).LJI(jSONObject);
        }
        return c19650011nb;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        String a = (String) obj;
        String b = (String) obj2;
        Intrinsics.checkNotNullParameter(a, "a");
        Intrinsics.checkNotNullParameter(b, "b");
        C19654111oG c19654111oG = (C19654111oG) ((GameDetailLynxWidget) aLambdaS976S0100000_39.l0).props();
        boolean zAreEqual = false;
        if (c19654111oG == null || !c19654111oG.LJIILJJIL) {
            zAreEqual = Intrinsics.areEqual(a, b);
        }
        return Boolean.valueOf(zAreEqual);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$14(kotlin.jvm.internal.ALambdaS976S0100000_39 r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            X.11pt r6 = (X.C19664211pt) r6
            X.11s7 r7 = (X.C19678011s7) r7
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.11pm r0 = r6.LIZ
            int r4 = r0.LIZJ
            r3 = 0
            r1 = 1
            if (r4 == r1) goto L3d
            r2 = 2
            if (r4 == r2) goto L2d
            r0 = 3
            if (r4 == r0) goto L2e
            r0 = 5
            if (r4 == r0) goto L2e
            r0 = 6
            if (r4 == r0) goto L2d
            java.lang.Object r0 = r5.l0
            com.bytedance.android.gamecp.business.gamedetail.component.titlebar.info.TitleBarInfoComponent r0 = (com.bytedance.android.gamecp.business.gamedetail.component.titlebar.info.TitleBarInfoComponent) r0
            P extends X.0QPa r0 = r0.LJ
            X.11s7 r0 = (X.C19678011s7) r0
            if (r0 == 0) goto L3b
            X.11ig r0 = r0.LIZJ
        L29:
            int r1 = X.C19666311qE.LIZ(r0)
        L2d:
            r2 = r1
        L2e:
            X.11pm r0 = r6.LIZ
            X.11pu r1 = r0.LJ
            if (r7 == 0) goto L3a
            r0 = 45
            X.11s7 r3 = X.C19678011s7.LIZJ(r7, r2, r1, r0)
        L3a:
            return r3
        L3b:
            r0 = r3
            goto L29
        L3d:
            r1 = 0
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS976S0100000_39.invoke$14(kotlin.jvm.internal.ALambdaS976S0100000_39, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:22:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$15(kotlin.jvm.internal.ALambdaS976S0100000_39 r5, java.lang.Object r6, java.lang.Object r7) {
        /*
            X.11pt r6 = (X.C19664211pt) r6
            X.11s7 r7 = (X.C19678011s7) r7
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            X.11pm r0 = r6.LIZ
            int r4 = r0.LIZJ
            r3 = 0
            r2 = 1
            if (r4 == r2) goto L39
            r1 = 2
            if (r4 == r1) goto L2d
            r0 = 3
            if (r4 == r0) goto L2e
            r0 = 5
            if (r4 == r0) goto L2e
            r0 = 6
            if (r4 == r0) goto L2d
            java.lang.Object r0 = r5.l0
            com.bytedance.android.gamecp.business.gamedetail.component.titlebar.info.TitleBarInfoComponent r0 = (com.bytedance.android.gamecp.business.gamedetail.component.titlebar.info.TitleBarInfoComponent) r0
            P extends X.0QPa r0 = r0.LJ
            X.11s7 r0 = (X.C19678011s7) r0
            if (r0 == 0) goto L37
            X.11ig r0 = r0.LIZJ
        L29:
            int r2 = X.C19666311qE.LIZ(r0)
        L2d:
            r1 = r2
        L2e:
            if (r7 == 0) goto L36
            r0 = 61
            X.11s7 r3 = X.C19678011s7.LIZJ(r7, r1, r3, r0)
        L36:
            return r3
        L37:
            r0 = r3
            goto L29
        L39:
            r2 = 0
            goto L2d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS976S0100000_39.invoke$15(kotlin.jvm.internal.ALambdaS976S0100000_39, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        String str;
        String tabId = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        ((AudienceGameDetailStrategyWidget) aLambdaS976S0100000_39.l0).sendIntent(new C19706211wf(tabId));
        AudienceGameDetailStrategyWidget audienceGameDetailStrategyWidget = (AudienceGameDetailStrategyWidget) aLambdaS976S0100000_39.l0;
        GamePromoteStrategyContentAdapterV2 gamePromoteStrategyContentAdapterV2 = audienceGameDetailStrategyWidget.r;
        if (gamePromoteStrategyContentAdapterV2 != null) {
            str = gamePromoteStrategyContentAdapterV2.j;
        } else {
            str = null;
        }
        audienceGameDetailStrategyWidget.sendIntent(new C19705811wb(tabId, str, iIntValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String tabId = (String) obj2;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        ((C19708211wz) aLambdaS976S0100000_39.l0).sendIntent(new C19707711wu(false, tabId));
        ((C19708211wz) aLambdaS976S0100000_39.l0).sendIntent(new C19708711x4(iIntValue, tabId));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        String tabId = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        ((C19707811wv) aLambdaS976S0100000_39.l0).sendIntent(new C19707711wu(false, tabId));
        ((C19707811wv) aLambdaS976S0100000_39.l0).sendIntent(new C19708611x3(tabId, iIntValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String tabId = (String) obj2;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        ((C19707811wv) aLambdaS976S0100000_39.l0).sendIntent(new C19707711wu(false, tabId));
        ((C19707811wv) aLambdaS976S0100000_39.l0).sendIntent(new C19708711x4(iIntValue, tabId));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        String tabId = (String) obj;
        int iIntValue = ((Number) obj2).intValue();
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        ((GameStrategyTabWidgetV4) aLambdaS976S0100000_39.l0).sendIntent(new C19707711wu(false, tabId));
        ((GameStrategyTabWidgetV4) aLambdaS976S0100000_39.l0).sendIntent(new C19708611x3(tabId, iIntValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        String tabId = (String) obj2;
        Intrinsics.checkNotNullParameter(tabId, "tabId");
        ((GameStrategyTabWidgetV4) aLambdaS976S0100000_39.l0).sendIntent(new C19707711wu(false, tabId));
        ((GameStrategyTabWidgetV4) aLambdaS976S0100000_39.l0).sendIntent(new C19708711x4(iIntValue, tabId));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        ((Number) obj).intValue();
        GameGetUserProfileMethod gameGetUserProfileMethod = (GameGetUserProfileMethod) aLambdaS976S0100000_39.l0;
        GameGetUserProfileResultModel gameGetUserProfileResultModel = new GameGetUserProfileResultModel();
        gameGetUserProfileResultModel.LIZ(GameGetUserProfileResultModel.Code.Failed);
        gameGetUserProfileResultModel.LIZJ((String) obj2);
        gameGetUserProfileResultModel.LIZIZ(new C19720211yv());
        gameGetUserProfileMethod.finishWithResult(gameGetUserProfileResultModel);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        float fFloatValue = ((Number) obj2).floatValue();
        if (((AudienceToolbarView) aLambdaS976S0100000_39.l0).getSource() != ILiveRoomControllerProvider.ProviderSource.PREVIEW) {
            ((AudienceToolbarView) aLambdaS976S0100000_39.l0).LJII(fFloatValue, zBooleanValue, false);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        Function2<? super Boolean, ? super T, Unit> function2;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Number) obj2).floatValue();
        ViewExposureHelper viewExposureHelper = (ViewExposureHelper) aLambdaS976S0100000_39.l0;
        T t2 = viewExposureHelper.b;
        if (t2 != 0 && (function2 = viewExposureHelper.d) != 0) {
            function2.invoke(Boolean.valueOf(zBooleanValue), t2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        ObservableList.DataChangeType type = (ObservableList.DataChangeType) obj;
        C19545211Sd data = (C19545211Sd) obj2;
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(data, "data");
        if (type == ObservableList.DataChangeType.ADD && Intrinsics.areEqual(data.LJIIJ, ((DownloadProvider) aLambdaS976S0100000_39.l0).n.LIZ)) {
            ((DownloadProvider) aLambdaS976S0100000_39.l0).LJJJZ(data);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        CGCoreProvider cGCoreProvider;
        IXPlayApiForLive iXPlayApiForLive;
        String str = (String) obj;
        Function2<? super Boolean, ? super String, Unit> sendListener = (Function2) obj2;
        Intrinsics.checkNotNullParameter(sendListener, "sendListener");
        C19758012Bz c19758012Bz = ((CGRuntimeProvider) aLambdaS976S0100000_39.l0).a;
        if (c19758012Bz != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz.LIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null && (iXPlayApiForLive = cGCoreProvider.c) != null) {
            iXPlayApiForLive.sendCustomMessage(str, sendListener);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        InterfaceC19626311jm interfaceC19626311jm;
        InterfaceC19626311jm interfaceC19626311jm2 = (InterfaceC19626311jm) obj;
        InterfaceC19618211iT interfaceC19618211iT = (InterfaceC19618211iT) obj2;
        Function2 function2 = (Function2) ((LinkedHashMap) ((ReducerCombineContext) aLambdaS976S0100000_39.l0).LIZ).get(Reflection.getOrCreateKotlinClass(interfaceC19618211iT.getClass()));
        if (function2 != null && (interfaceC19626311jm = (InterfaceC19626311jm) function2.invoke(interfaceC19626311jm2, interfaceC19618211iT)) != null) {
            return interfaceC19626311jm;
        }
        return interfaceC19626311jm2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        JSONObject msg = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (num != null && num.intValue() == 1) {
            SCGameEngineProxy sCGameEngineProxy = (SCGameEngineProxy) aLambdaS976S0100000_39.l0;
            sCGameEngineProxy.getClass();
            ScxPool.LIZIZ(new RunnableC19795112Qg(sCGameEngineProxy, "", null, msg));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        Integer num = (Integer) obj;
        JSONObject msg = (JSONObject) obj2;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if (num != null) {
            if (num.intValue() == 1) {
                try {
                    UnityMsgChannel unityMsgChannel = ((SCXRenderProcessIpcProviderImpl) aLambdaS976S0100000_39.l0).LJIIIIZZ;
                    if (unityMsgChannel != null) {
                        unityMsgChannel.sendMsgToGame(msg);
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.scx.eng.sc.ip.im.SCXRenderProcessIpcProviderImpl$startMsgServer$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    SCXMonitor.LIZIZ("unityMsgChannel_sendMsg_messenger", th);
                }
            } else if (num.intValue() == 2) {
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        String str = (String) obj;
        String str2 = (String) obj2;
        int i = 1;
        if (str != null) {
            if (Intrinsics.areEqual(str, ((ReadTextPageRecyclerViewAdapter) aLambdaS976S0100000_39.l0).p)) {
                i = 4;
            } else {
                Function2<? super String, ? super String, Boolean> function2 = ((ReadTextPageRecyclerViewAdapter) aLambdaS976S0100000_39.l0).c;
                if (function2 == null || !function2.invoke(str, str2).booleanValue()) {
                    i = 0;
                }
            }
        }
        return Integer.valueOf(i);
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$12(kotlin.jvm.internal.ALambdaS976S0100000_39 r13, java.lang.Object r14, java.lang.Object r15) {
        /*
            X.11pt r14 = (X.C19664211pt) r14
            X.11pn r15 = (X.C19663611pn) r15
            java.lang.String r0 = "state"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            X.11pm r0 = r14.LIZ
            int r1 = r0.LIZJ
            r0 = 5
            r5 = 3
            r3 = 0
            r4 = 2
            r2 = 1
            if (r1 == r2) goto L6d
            if (r1 == r4) goto L6b
            if (r1 == r5) goto L69
            if (r1 == r0) goto L69
            r0 = 6
            if (r1 == r0) goto L6b
            java.lang.Object r0 = r13.l0
            X.11ig r0 = (X.C19619511ig) r0
            int r1 = X.C19666311qE.LIZ(r0)
        L25:
            X.11pp r9 = new X.11pp
            r6 = 0
            if (r15 == 0) goto L67
            X.11pp r0 = r15.LIZLLL
            if (r0 == 0) goto L67
            com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps r0 = r0.LIZIZ
        L30:
            r9.<init>(r1, r0)
            X.11pm r1 = r14.LIZ
            int r0 = r1.LIZJ
            if (r0 == r2) goto L65
            if (r0 == r4) goto L3e
            if (r0 != r5) goto L3e
            r3 = 1
        L3e:
            java.lang.Float r0 = r1.LIZLLL
            X.11ps r12 = new X.11ps
            r12.<init>(r3, r0)
            X.11pm r0 = r14.LIZ
            X.11pu r14 = r0.LJ
            if (r15 == 0) goto L64
            X.11ii r7 = r15.LIZIZ
            int r8 = r15.LIZJ
            X.11pq r10 = r15.LJ
            X.11pr r11 = r15.LJFF
            java.util.List<com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps> r13 = r15.LJII
            java.lang.String r0 = "itemList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "outerRVScrollData"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            X.11pn r6 = new X.11pn
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14)
        L64:
            return r6
        L65:
            r3 = 2
            goto L3e
        L67:
            r0 = r6
            goto L30
        L69:
            r1 = 2
            goto L25
        L6b:
            r1 = 1
            goto L25
        L6d:
            r1 = 0
            goto L25
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS976S0100000_39.invoke$12(kotlin.jvm.internal.ALambdaS976S0100000_39, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        boolean z;
        String str;
        C19642911mS state = (C19642911mS) obj;
        C19642811mR c19642811mR = (C19642811mR) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        if (c19642811mR != null) {
            String str2 = state.LIZJ;
            String str3 = state.LIZLLL;
            String str4 = state.LIZ;
            String str5 = state.LIZIZ;
            String str6 = state.LJ;
            String str7 = state.LJFF;
            boolean zAreEqual = Intrinsics.areEqual(state.LJI, Boolean.TRUE);
            TeamPlayEntranceLayerComponent teamPlayEntranceLayerComponent = (TeamPlayEntranceLayerComponent) aLambdaS976S0100000_39.l0;
            String str8 = state.LJII;
            teamPlayEntranceLayerComponent.getClass();
            String strLJI = TeamPlayEntranceLayerComponent.LJI(str8, "if_need_apply");
            TeamPlayEntranceLayerComponent teamPlayEntranceLayerComponent2 = (TeamPlayEntranceLayerComponent) aLambdaS976S0100000_39.l0;
            String str9 = state.LJII;
            teamPlayEntranceLayerComponent2.getClass();
            String strLJI2 = TeamPlayEntranceLayerComponent.LJI(str9, "team_condition");
            TeamPlayEntranceLayerComponent teamPlayEntranceLayerComponent3 = (TeamPlayEntranceLayerComponent) aLambdaS976S0100000_39.l0;
            String str10 = state.LJII;
            teamPlayEntranceLayerComponent3.getClass();
            String strLJI3 = TeamPlayEntranceLayerComponent.LJI(str10, "btn_status");
            Boolean bool = state.LJIIIIZZ;
            if (bool != null && bool.booleanValue() && (str = state.LJ) != null && str.length() != 0) {
                z = true;
            } else {
                z = false;
            }
            return C19642811mR.LIZJ(c19642811mR, str2, str7, str4, str5, str3, str6, zAreEqual, 0.0f, strLJI, strLJI2, strLJI3, z, 257);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        ((Number) obj).intValue();
        C0A9T itemData = (C0A9T) obj2;
        Intrinsics.checkNotNullParameter(itemData, "itemData");
        boolean z = !itemData.h;
        PropDetailPresenter propDetailPresenter = ((PropAccountListDialog) aLambdaS976S0100000_39.l0).mPresenter;
        String str = "2";
        if (propDetailPresenter != null) {
            propDetailPresenter.LIZ(itemData, Boolean.FALSE, "2");
        }
        PropAccountListDialog propAccountListDialog = (PropAccountListDialog) aLambdaS976S0100000_39.l0;
        PropDetailPresenter propDetailPresenter2 = propAccountListDialog.mPresenter;
        PropDetailInfo propDetailInfo = null;
        if (propDetailPresenter2 != null) {
            propDetailInfo = propDetailPresenter2.LJIIIIZZ;
        }
        Map<String, Object> params = propAccountListDialog.params;
        String str2 = itemData.b;
        Intrinsics.checkNotNullParameter(params, "params");
        Map mapLJIIIIZZ = GamePromoteTrack.LJIIIIZZ(propDetailInfo, params);
        if (z) {
            str = ProfileManager.VERSION;
        }
        mapLJIIIIZZ.put("is_change", str);
        if (str2 != null && str2.length() > 0) {
            mapLJIIIIZZ.put("user_game_id", str2);
        }
        C19602411fv.LIZIZ(false, GamePromoteTrack.LJII(), "livesdk_gcom_user_confirm_game_role", mapLJIIIIZZ, null);
        ((PropAccountListDialog) aLambdaS976S0100000_39.l0).dismiss();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        if (zBooleanValue) {
            ((AudienceToolbarView) aLambdaS976S0100000_39.l0).s = System.currentTimeMillis();
            ((AudienceToolbarView) aLambdaS976S0100000_39.l0).LJII(0.0f, true, zBooleanValue2);
        } else if (((AudienceToolbarView) aLambdaS976S0100000_39.l0).s > 0) {
            long jCurrentTimeMillis = System.currentTimeMillis();
            AudienceToolbarView audienceToolbarView = (AudienceToolbarView) aLambdaS976S0100000_39.l0;
            float f = jCurrentTimeMillis - audienceToolbarView.s;
            audienceToolbarView.s = -1L;
            if (f > 0.0f) {
                ((AudienceToolbarView) aLambdaS976S0100000_39.l0).LJII(f, false, zBooleanValue2);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        String strLIZ;
        final GameIntroduceCardItem gameIntroduceCardItem = (GameIntroduceCardItem) obj;
        final boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        final PromoteCardLoadOpt promoteCardLoadOpt = (PromoteCardLoadOpt) aLambdaS976S0100000_39.l0;
        promoteCardLoadOpt.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("roomEnter onSuccess ");
        if (gameIntroduceCardItem != null) {
            strLIZ = C19698711vS.LIZ(gameIntroduceCardItem);
        } else {
            strLIZ = null;
        }
        sb.append(strLIZ);
        C1EWE.LIZIZ(6, "game-promote-backend", StringBuilderCache.release(sb));
        promoteCardLoadOpt.LIZLLL = gameIntroduceCardItem;
        promoteCardLoadOpt.LJ = Boolean.valueOf(zBooleanValue);
        promoteCardLoadOpt.LIZ = false;
        promoteCardLoadOpt.LIZIZ = true;
        promoteCardLoadOpt.LJI = SystemClock.elapsedRealtime();
        final Function3<? super GameIntroduceCardItem, ? super Boolean, ? super Pair<Long, Long>, Unit> function3 = promoteCardLoadOpt.LJII;
        if (function3 != null) {
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                function3.invoke(gameIntroduceCardItem, Boolean.valueOf(zBooleanValue), new Pair(Long.valueOf(promoteCardLoadOpt.LJFF), Long.valueOf(promoteCardLoadOpt.LJI)));
            } else {
                AsyncStackHandler.postAtFrontOfQueue(UtilityKotlinExtentionsKt.LIZ, new Runnable() { // from class: X.11vk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        function3.invoke(gameIntroduceCardItem, Boolean.valueOf(zBooleanValue), new Pair<>(Long.valueOf(promoteCardLoadOpt.LJFF), Long.valueOf(promoteCardLoadOpt.LJI)));
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        final PromoteCardLoadOpt promoteCardLoadOpt = (PromoteCardLoadOpt) aLambdaS976S0100000_39.l0;
        promoteCardLoadOpt.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("roomEnter onFail code=");
        sb.append(iIntValue);
        sb.append(",msg=");
        sb.append((String) obj2);
        C1EWE.LIZIZ(6, "game-promote-backend", StringBuilderCache.release(sb));
        promoteCardLoadOpt.LIZ = false;
        promoteCardLoadOpt.LIZIZ = false;
        final Function3<? super GameIntroduceCardItem, ? super Boolean, ? super Pair<Long, Long>, Unit> function3 = promoteCardLoadOpt.LJII;
        if (function3 != null) {
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                function3.invoke(null, Boolean.FALSE, new Pair(Long.valueOf(promoteCardLoadOpt.LJFF), Long.valueOf(promoteCardLoadOpt.LJI)));
            } else {
                AsyncStackHandler.postAtFrontOfQueue(UtilityKotlinExtentionsKt.LIZ, new Runnable() { // from class: X.11vm
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        function3.invoke(null, Boolean.FALSE, new Pair<>(Long.valueOf(promoteCardLoadOpt.LJFF), Long.valueOf(promoteCardLoadOpt.LJI)));
                    }
                });
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.12B8] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.12B9] */
    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        C2537209qB c2537209qB = (C2537209qB) obj2;
        C122U c122u = (C122U) aLambdaS976S0100000_39.l0;
        CgQueryEnjoyCardInfoResultModel cgQueryEnjoyCardInfoResultModel = new CgQueryEnjoyCardInfoResultModel();
        cgQueryEnjoyCardInfoResultModel.LIZ(CgQueryEnjoyCardInfoResultModel.Code.Success);
        ?? r2 = new Object() { // from class: X.12B9

            @SerializedName("result")
            public Boolean LIZ;

            @SerializedName("enjoyCardInfo")
            public C12B8 LIZIZ;

            public final void LIZ(C12B8 c12b8) {
                this.LIZIZ = c12b8;
            }

            public final void LIZIZ(Boolean bool) {
                this.LIZ = bool;
            }
        };
        r2.LIZIZ(Boolean.valueOf(zBooleanValue));
        if (c2537209qB != null) {
            ?? r1 = new Object() { // from class: X.12B8

                @SerializedName("hasBought")
                public Boolean LIZ;

                @SerializedName("availableDays")
                public Number LIZIZ;

                @SerializedName("expireTime")
                public Number LIZJ;

                public final void LIZ(Number number) {
                    this.LIZIZ = number;
                }

                public final void LIZIZ(Number number) {
                    this.LIZJ = number;
                }

                public final void LIZJ(Boolean bool) {
                    this.LIZ = bool;
                }
            };
            r1.LIZJ(c2537209qB.a);
            r1.LIZ(c2537209qB.b);
            r1.LIZIZ(c2537209qB.c);
            r2.LIZ(r1);
        }
        cgQueryEnjoyCardInfoResultModel.LIZIZ(r2);
        c122u.finishWithResult(cgQueryEnjoyCardInfoResultModel);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$47(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        Intrinsics.checkNotNullParameter((Uri) obj, "<unused var>");
        Intrinsics.checkNotNullParameter((Throwable) obj2, "<unused var>");
        View view = ((AdXPlayerGameTimeOverWebMask) aLambdaS976S0100000_39.l0).a;
        if (view != null) {
            view.setVisibility(8);
        }
        AdXPlayerGameTimeOverWebMask adXPlayerGameTimeOverWebMask = (AdXPlayerGameTimeOverWebMask) aLambdaS976S0100000_39.l0;
        Context context = ((AdXPlayerGameTimeOverWebMask) aLambdaS976S0100000_39.l0).getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        AdXPlayerGameTimeOverNativeMask adXPlayerGameTimeOverNativeMask = new AdXPlayerGameTimeOverNativeMask(context, null, 6);
        adXPlayerGameTimeOverNativeMask.setExitCloudGame(((AdXPlayerGameTimeOverWebMask) aLambdaS976S0100000_39.l0).getExitCloudGame());
        adXPlayerGameTimeOverWebMask.addView(adXPlayerGameTimeOverNativeMask);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        Bitmap bitmap = (Bitmap) obj;
        Rect rect = (Rect) obj2;
        if (((AudienceGameDetailInfoWidgetV6) aLambdaS976S0100000_39.l0).context != null && bitmap != null) {
            byte[] ninePatchChunk = bitmap.getNinePatchChunk();
            if (NinePatch.isNinePatchChunk(ninePatchChunk)) {
                View view = ((AudienceGameDetailInfoWidgetV6) aLambdaS976S0100000_39.l0).f5420J;
                if (view != null) {
                    view.setBackground(new NinePatchDrawable(((AudienceGameDetailInfoWidgetV6) aLambdaS976S0100000_39.l0).context.getResources(), bitmap, ninePatchChunk, rect, null));
                }
            } else {
                View view2 = ((AudienceGameDetailInfoWidgetV6) aLambdaS976S0100000_39.l0).f5420J;
                if (view2 != null) {
                    view2.setBackground(new BitmapDrawable(((AudienceGameDetailInfoWidgetV6) aLambdaS976S0100000_39.l0).context.getResources(), bitmap));
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) throws JSONException {
        String str;
        JSONObject jSONObjectOptJSONObject;
        C19628411k7 state = (C19628411k7) obj;
        C19624511jU c19624511jU = (C19624511jU) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        String str2 = state.LIZIZ;
        if (c19624511jU != null) {
            str = c19624511jU.LIZLLL;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str2, str)) {
            NewBetaDownloadPCWidget newBetaDownloadPCWidget = (NewBetaDownloadPCWidget) aLambdaS976S0100000_39.l0;
            boolean z = state.LIZLLL;
            newBetaDownloadPCWidget.getClass();
            JSONObject jSONObjectLIZ = C645860PEv.LIZ("beta_download_button_v4");
            if (jSONObjectLIZ != null && (jSONObjectOptJSONObject = jSONObjectLIZ.optJSONObject("data")) != null) {
                jSONObjectOptJSONObject.put("is_qualified", z);
            }
            if (c19624511jU == null) {
                return null;
            }
            return C19624511jU.LIZJ(c19624511jU, state.LIZLLL, state.LIZJ, null, state.LIZ, false, 113661);
        }
        return c19624511jU;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        String str;
        Long l;
        int i;
        JSONObject jSONObjectPut;
        JSONObject jSONObjectOptJSONObject;
        C19647911nG state = (C19647911nG) obj;
        C19647311nA c19647311nA = (C19647311nA) obj2;
        Intrinsics.checkNotNullParameter(state, "state");
        String str2 = null;
        if (c19647311nA != null) {
            boolean z = c19647311nA.LIZIZ;
            boolean z2 = state.LIZIZ;
            if (z != z2) {
                ((NewReserveComponent) aLambdaS976S0100000_39.l0).getClass();
                try {
                    JSONObject jSONObjectLIZ = C645860PEv.LIZ("reserve_button_v4");
                    if (jSONObjectLIZ != null && (jSONObjectOptJSONObject = jSONObjectLIZ.optJSONObject("data")) != null) {
                        jSONObjectPut = jSONObjectOptJSONObject.put("reserved_status", z2 ? 1 : 0);
                    } else {
                        jSONObjectPut = null;
                    }
                    Result.m1866constructorimpl(jSONObjectPut);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.com3.con31.reservebutton.NewReserveComponent", "updateReserveData", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
        if (c19647311nA == null || (str = c19647311nA.LIZ) == null) {
            str = "";
        }
        boolean z3 = state.LIZIZ;
        boolean z4 = state.LIZ.LIZ;
        if (c19647311nA != null) {
            l = c19647311nA.LIZLLL;
            i = c19647311nA.LJ;
        } else {
            l = null;
            i = 0;
        }
        NewReserveComponent newReserveComponent = (NewReserveComponent) aLambdaS976S0100000_39.l0;
        UniversalBtnConfig universalBtnConfig = newReserveComponent.LJIIJ;
        UniversalBtnConfig universalBtnConfig2 = newReserveComponent.LJIIJJI;
        UniversalBtnConfig universalBtnConfig3 = newReserveComponent.LJIIL;
        UniversalBtnConfig universalBtnConfig4 = newReserveComponent.LJIILIIL;
        if (c19647311nA != null) {
            str2 = c19647311nA.LJIIIZ;
        }
        return new C19647311nA(str, z3, z4, l, i, universalBtnConfig, universalBtnConfig2, universalBtnConfig3, universalBtnConfig4, str2, newReserveComponent.LJIILJJIL);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        Object next;
        boolean z;
        String str;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        String str2 = (String) obj2;
        Iterator it = ((List) aLambdaS976S0100000_39.l0).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (Intrinsics.areEqual(((C19545211Sd) next).LJIIJ, str2)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C19545211Sd c19545211Sd = (C19545211Sd) next;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Ai push 收到回调 result=");
        sb.append(zBooleanValue);
        sb.append(",gameID =");
        sb.append(str2);
        sb.append(",是否存在匹配的结果:");
        if (c19545211Sd != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        GameCPLogger.LIZJ("GamePromoteManager", StringBuilderCache.release(sb));
        if (zBooleanValue && c19545211Sd != null) {
            if (TextUtils.isEmpty(c19545211Sd.LJII)) {
                str = "0";
            } else {
                str = c19545211Sd.LJII;
            }
            Lambda lambda = GamePromoteManager.LIZ;
            String str3 = c19545211Sd.LJIIJ;
            if (str3 == null) {
                str3 = "";
            }
            long j = c19545211Sd.LJIIL;
            String str4 = c19545211Sd.LJIIIIZZ;
            String str5 = c19545211Sd.LJIIZILJ;
            Intrinsics.checkNotNull(str);
            GamePromoteManager.LIZ(str3, str4, str5, j, Long.parseLong(str), c19545211Sd.LJJLIIIJJIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        int i;
        boolean z;
        String str;
        String str2;
        String str3;
        GameCpInfo gameCpInfo;
        String tagName = (String) obj;
        long jLongValue = ((Number) obj2).longValue();
        Intrinsics.checkNotNullParameter(tagName, "tagName");
        GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV2 = (GamePromoteCommentDetailAdapterV2) aLambdaS976S0100000_39.l0;
        GamePromoteCommentViewModel gamePromoteCommentViewModel = gamePromoteCommentDetailAdapterV2.f5481m;
        if (gamePromoteCommentViewModel != null) {
            i = gamePromoteCommentViewModel.e;
            z = gamePromoteCommentViewModel.f;
        } else {
            i = 0;
            z = false;
        }
        String strLJFF = C19688311tm.LJFF("livesdk_game_promote_user_comment_keyword_show", z);
        Pair[] pairArr = new Pair[7];
        pairArr[0] = TuplesKt.to("user_id", GameDetailTrackV2.LIZ());
        GamePromoteCommentViewModel gamePromoteCommentViewModel2 = gamePromoteCommentDetailAdapterV2.f5481m;
        String str4 = null;
        if (gamePromoteCommentViewModel2 != null) {
            str = gamePromoteCommentViewModel2.l;
        } else {
            str = null;
        }
        pairArr[1] = TuplesKt.to("anchor_id", str);
        GamePromoteCommentViewModel gamePromoteCommentViewModel3 = gamePromoteCommentDetailAdapterV2.f5481m;
        if (gamePromoteCommentViewModel3 != null) {
            str2 = gamePromoteCommentViewModel3.f5385m;
        } else {
            str2 = null;
        }
        pairArr[2] = TuplesKt.to("room_id", str2);
        GamePromoteCommentViewModel gamePromoteCommentViewModel4 = gamePromoteCommentDetailAdapterV2.f5481m;
        if (gamePromoteCommentViewModel4 != null) {
            str3 = gamePromoteCommentViewModel4.h;
        } else {
            str3 = null;
        }
        pairArr[3] = TuplesKt.to("game_id", str3);
        GamePromoteCommentViewModel gamePromoteCommentViewModel5 = gamePromoteCommentDetailAdapterV2.f5481m;
        if (gamePromoteCommentViewModel5 != null && (gameCpInfo = gamePromoteCommentViewModel5.g) != null) {
            str4 = gameCpInfo.b;
        }
        pairArr[4] = TuplesKt.to("game_name", str4);
        pairArr[5] = TuplesKt.to("comment_keyword", tagName);
        pairArr[6] = TuplesKt.to("comment_count", String.valueOf(jLongValue));
        C19602411fv.LIZIZ(z, i, strLJFF, MapsKt__MapsKt.mutableMapOf(pairArr), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) throws JSONException {
        GameIntroduceCardItem gameIntroduceCardItem = (GameIntroduceCardItem) obj;
        ((Boolean) obj2).booleanValue();
        if (gameIntroduceCardItem != null) {
            GameCardShowTimer gameCardShowTimer = (GameCardShowTimer) aLambdaS976S0100000_39.l0;
            RoomContext roomContextLIZIZ = gameCardShowTimer.LIZIZ();
            if (roomContextLIZIZ != null) {
                roomContextLIZIZ.y++;
            }
            C19647211n9 c19647211n9 = C19699211vX.P0;
            CardAnimationControllerPreView cardAnimationControllerPreView = gameCardShowTimer.LIZ;
            String str = cardAnimationControllerPreView.LIZ;
            String str2 = cardAnimationControllerPreView.LIZIZ;
            c19647211n9.getClass();
            C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19647211n9.LIZ(str, str2));
            if (!(c1627510sLSLJFF instanceof C19699211vX)) {
                c1627510sLSLJFF = null;
            }
            C19699211vX c19699211vX = (C19699211vX) c1627510sLSLJFF;
            if (c19699211vX != null && !c19699211vX.isCleared() && !c19699211vX.gl1().getValue().booleanValue()) {
                IntroduceShowType introduceShowType = IntroduceShowType.TIMER;
                Intrinsics.checkNotNullParameter(introduceShowType, "<set-?>");
                gameIntroduceCardItem.g = introduceShowType;
                GameCardShowTimer.LIZJ(gameCardShowTimer, "explain_card_timer_show", gameIntroduceCardItem, null, null, 12);
                gameCardShowTimer.LIZLLL(1605, gameIntroduceCardItem, null);
                String str3 = gameIntroduceCardItem.z;
                if (str3 == null) {
                    str3 = "";
                }
                GamePromoteCardMonitor.LIZ(str3, gameIntroduceCardItem.e, "live", introduceShowType.getType(), GamePromoteCardMonitor.Status.START, "", -1, "", "", "", gameCardShowTimer.LIZ.LIZJ, "", "");
                InterfaceC19606011gV interfaceC19606011gV = (InterfaceC19606011gV) C646030PFm.LIZ(InterfaceC19606011gV.class);
                if (interfaceC19606011gV != null) {
                    HashMap map = new HashMap();
                    map.put("status", "tech start");
                    map.put("from", "android");
                    map.put("show_type", introduceShowType.getType());
                    map.put("introduce_type", String.valueOf(gameIntroduceCardItem.e));
                    interfaceC19606011gV.reportFullLinkEvent(map);
                }
                CardAnimationControllerPreView.LJIJJ(gameCardShowTimer.LIZ, gameIntroduceCardItem, "card_update_from_timer", null, null, 28);
            } else {
                GameCardShowTimer.TimerIntroFailReason timerIntroFailReason = GameCardShowTimer.TimerIntroFailReason.CARD_SHOWING;
                gameCardShowTimer.LIZLLL(1604, gameIntroduceCardItem, timerIntroFailReason);
                GameCardShowTimer.LIZJ(gameCardShowTimer, "explain_card_timer_show_failed", gameIntroduceCardItem, timerIntroFailReason, null, 8);
                GameCardShowTimer.LJ(gameIntroduceCardItem, timerIntroFailReason);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        C124M c124mLIZJ;
        LoginFailErrorType error = (LoginFailErrorType) obj;
        String msg = (String) obj2;
        Intrinsics.checkNotNullParameter(error, "error");
        Intrinsics.checkNotNullParameter(msg, "msg");
        String str = ((TxLoginDialog) aLambdaS976S0100000_39.l0).mGameId;
        if (str == null) {
            str = "";
        }
        C124W c124wLIZ = C197349123c.LIZ(str);
        if (c124wLIZ != null) {
            TraceTxLoginStepEvent traceTxLoginStepEvent = TraceTxLoginStepEvent.LOGIN_REFRESH_FAIL;
            c124wLIZ.LJL("dygame_tech_cg_txlogin_event", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("event_type", String.valueOf(traceTxLoginStepEvent.getEventType())), TuplesKt.to("msg", traceTxLoginStepEvent.getDesc()), TuplesKt.to(Scene.SCENE_SERVICE, "outer"), TuplesKt.to("login_type", ((TxLoginDialog) aLambdaS976S0100000_39.l0).lastLoginType.getTypeName()), TuplesKt.to("error_code", String.valueOf(error.getErrorCode())), TuplesKt.to("error_msg", error.getErrorMsg())));
        }
        int i = C12BK.LIZ[error.ordinal()];
        if (i != 1) {
            if (i != 2) {
                ToastUtil.LIZIZ(msg, 0);
            } else {
                ((TxLoginDialog) aLambdaS976S0100000_39.l0).hideLoading();
                ((TxLoginDialog) aLambdaS976S0100000_39.l0).showLoading();
            }
        } else {
            Function2<? super LoginFailErrorType, ? super String, Unit> function2 = ((TxLoginDialog) aLambdaS976S0100000_39.l0).onLoginStopBlock;
            if (function2 != null) {
                function2.invoke(error, msg);
            }
            ((TxLoginDialog) aLambdaS976S0100000_39.l0).dismiss();
        }
        TxLoginDialog txLoginDialog = (TxLoginDialog) aLambdaS976S0100000_39.l0;
        txLoginDialog.lastLoginErrorType = error;
        String str2 = txLoginDialog.mGameId;
        if (str2 != null && (c124mLIZJ = C197348123b.LIZJ(str2)) != null) {
            c124mLIZJ.LJJIII("refresh_login_status_result", MapsKt__MapsKt.mutableMapOf(new Pair("login_status_extra_msg", error.toString()), new Pair("login_from", "outer")), msg, -1);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        C197407125i c197407125iLIZ;
        C124W c124wLIZJ;
        LoginFailErrorType errorType = (LoginFailErrorType) obj;
        String toastMsg = (String) obj2;
        Intrinsics.checkNotNullParameter(errorType, "errorType");
        Intrinsics.checkNotNullParameter(toastMsg, "toastMsg");
        C197347123a.LIZLLL("CGTXLoginBusiness", "jumpLogin fail");
        ((CGTXLoginBusiness) aLambdaS976S0100000_39.l0).LJIIJJI();
        ((CGTXLoginBusiness) aLambdaS976S0100000_39.l0).a.LJIJJLI.LJIIL(PageSessionHandleDelay.DEFAULT, toastMsg);
        InterfaceC197421125w interfaceC197421125w = ((CGTXLoginBusiness) aLambdaS976S0100000_39.l0).a.LIZ;
        if (interfaceC197421125w != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(errorType.getErrorMsg());
            sb.append("code: ");
            sb.append(errorType.getErrorCode());
            c124wLIZJ.LJL("dygame_tech_cg_txlogin_auth_fail", MapsKt__MapsKt.mutableMapOf(TuplesKt.to(Scene.SCENE_SERVICE, "inner"), TuplesKt.to("login_type", ((CGTXLoginBusiness) aLambdaS976S0100000_39.l0).e.toString()), TuplesKt.to("error_code", String.valueOf(errorType.getErrorCode())), TuplesKt.to("error_msg", StringBuilderCache.release(sb))));
        }
        InterfaceC197421125w interfaceC197421125w2 = ((CGTXLoginBusiness) aLambdaS976S0100000_39.l0).a.LIZ;
        if (interfaceC197421125w2 != null && (c197407125iLIZ = C197348123b.LIZ(interfaceC197421125w2)) != null) {
            c197407125iLIZ.LJJIII("data_channel_login", MapsKt__MapsKt.mutableMapOf(new Pair("login_type", ((CGTXLoginBusiness) aLambdaS976S0100000_39.l0).e.toString())), errorType.getErrorMsg(), -1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) throws JSONException {
        Object objCreateFailure;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        boolean zBooleanValue2 = ((Boolean) obj2).booleanValue();
        AnonymousClass1283 anonymousClass1283 = ((CloudGameFloatViewHelper) aLambdaS976S0100000_39.l0).j;
        KProperty<Object>[] kPropertyArr = CloudGameFloatViewHelper.z;
        KProperty<Object> property = kPropertyArr[0];
        ?? ValueOf = Boolean.valueOf(zBooleanValue);
        anonymousClass1283.getClass();
        Intrinsics.checkNotNullParameter(property, "property");
        anonymousClass1283.LIZIZ = ValueOf;
        AnonymousClass1283 anonymousClass12832 = ((CloudGameFloatViewHelper) aLambdaS976S0100000_39.l0).k;
        KProperty<Object> property2 = kPropertyArr[1];
        ?? ValueOf2 = Boolean.valueOf(zBooleanValue2);
        anonymousClass12832.getClass();
        Intrinsics.checkNotNullParameter(property2, "property");
        anonymousClass12832.LIZIZ = ValueOf2;
        ((CloudGameFloatViewHelper) aLambdaS976S0100000_39.l0).getClass();
        JSONArray jSONArray = new JSONArray();
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("buttonType", "live_window");
            jSONObject.put("isSelected", zBooleanValue);
            jSONArray.put(jSONObject);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("buttonType", "live_voice");
            jSONObject2.put("isSelected", zBooleanValue2);
            jSONArray.put(jSONObject2);
            objCreateFailure = jSONArray.toString();
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.g.cl.h.clo7", "senupansta1jse", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = "";
        }
        Intrinsics.checkNotNullExpressionValue(objCreateFailure, "getOrDefault(...)");
        IBrowserService browserService = HostProxy.getHostService().getBrowserService();
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("data", objCreateFailure);
        browserService.sendEventToAllJsBridges("xplayUpdatePanelButtonState", jSONObject3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        CommentDetail commentDetail;
        CommentDetail commentDetail2;
        CommentDetail commentDetail3;
        int iIntValue = ((Number) obj).intValue();
        Integer num = (Integer) obj2;
        CommentReplyListAdapter commentReplyListAdapter = ((CommentReplyListView) aLambdaS976S0100000_39.l0).d;
        if (commentReplyListAdapter != null) {
            ArrayList<CommentReplyDetail> arrayList = commentReplyListAdapter.c;
            if (arrayList != null) {
                CommentReplyDetail commentReplyDetail = arrayList.get(iIntValue);
                Intrinsics.checkNotNullExpressionValue(commentReplyDetail, "get(...)");
                CommentReplyDetail commentReplyDetail2 = commentReplyDetail;
                CommentReplyDetail commentReplyDetailLLLLIL = commentReplyListAdapter.LLLLIL(iIntValue);
                CommentDetail commentDetail4 = commentReplyDetail2.b;
                if (commentDetail4 != null && num != null) {
                    if (num.intValue() == 1) {
                        EvaluationInfo evaluationInfo = commentDetail4.h;
                        if (evaluationInfo != null && (evaluationInfo.k & 2) == 2 && (commentDetail3 = commentReplyDetailLLLLIL.b) != null) {
                            EvaluationInfo evaluationInfo2 = commentDetail3.h;
                            if (evaluationInfo2 != null) {
                                evaluationInfo2.j--;
                            }
                            EvaluationInfo evaluationInfo3 = commentDetail3.h;
                            if (evaluationInfo3 != null) {
                                evaluationInfo3.k = 0L;
                            }
                        }
                        CommentDetail commentDetail5 = commentReplyDetailLLLLIL.b;
                        if (commentDetail5 != null) {
                            EvaluationInfo evaluationInfo4 = commentDetail5.h;
                            if (evaluationInfo4 != null) {
                                evaluationInfo4.i++;
                            }
                            EvaluationInfo evaluationInfo5 = commentDetail5.h;
                            if (evaluationInfo5 != null) {
                                evaluationInfo5.k = 1L;
                            }
                        }
                    } else if (num.intValue() == 2) {
                        CommentDetail commentDetail6 = commentReplyDetailLLLLIL.b;
                        if (commentDetail6 != null) {
                            EvaluationInfo evaluationInfo6 = commentDetail6.h;
                            if (evaluationInfo6 != null) {
                                evaluationInfo6.i--;
                            }
                            EvaluationInfo evaluationInfo7 = commentDetail6.h;
                            if (evaluationInfo7 != null) {
                                evaluationInfo7.k = 0L;
                            }
                        }
                    } else if (num.intValue() == 3) {
                        EvaluationInfo evaluationInfo8 = commentDetail4.h;
                        if (evaluationInfo8 != null && (evaluationInfo8.k & 1) == 1 && (commentDetail2 = commentReplyDetailLLLLIL.b) != null) {
                            EvaluationInfo evaluationInfo9 = commentDetail2.h;
                            if (evaluationInfo9 != null) {
                                evaluationInfo9.i--;
                            }
                            EvaluationInfo evaluationInfo10 = commentDetail2.h;
                            if (evaluationInfo10 != null) {
                                evaluationInfo10.k = 0L;
                            }
                        }
                        CommentDetail commentDetail7 = commentReplyDetailLLLLIL.b;
                        if (commentDetail7 != null) {
                            EvaluationInfo evaluationInfo11 = commentDetail7.h;
                            if (evaluationInfo11 != null) {
                                evaluationInfo11.j++;
                            }
                            EvaluationInfo evaluationInfo12 = commentDetail7.h;
                            if (evaluationInfo12 != null) {
                                evaluationInfo12.k = 2L;
                            }
                        }
                    } else if (num.intValue() == 4 && (commentDetail = commentReplyDetailLLLLIL.b) != null) {
                        EvaluationInfo evaluationInfo13 = commentDetail.h;
                        if (evaluationInfo13 != null) {
                            evaluationInfo13.j--;
                        }
                        EvaluationInfo evaluationInfo14 = commentDetail.h;
                        if (evaluationInfo14 != null) {
                            evaluationInfo14.k = 0L;
                        }
                    }
                }
                ReplyInfo replyInfo = commentReplyDetail2.k;
                if (replyInfo != null) {
                    long j = replyInfo.f5387m ^ 1;
                    ReplyInfo replyInfo2 = commentReplyDetailLLLLIL.k;
                    if (replyInfo2 != null) {
                        replyInfo2.f5387m = j;
                        if ((replyInfo2.f5387m & 1) == 1) {
                            replyInfo2.k++;
                        } else {
                            replyInfo2.k--;
                        }
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                arrayList2.addAll(arrayList);
                arrayList2.remove(iIntValue);
                arrayList2.add(iIntValue, commentReplyDetailLLLLIL);
                commentReplyListAdapter.LLLLLJIL(arrayList2);
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) throws JSONException {
        View rootView;
        boolean z;
        ITrackService iTrackServiceLLLILZ;
        Object obj3;
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((Number) obj2).floatValue();
        if (zBooleanValue) {
            AnchorToolbarView anchorToolbarView = (AnchorToolbarView) aLambdaS976S0100000_39.l0;
            View view = anchorToolbarView.f;
            if (view == null || Intrinsics.areEqual(view, anchorToolbarView.e)) {
                AnchorToolbarView anchorToolbarView2 = (AnchorToolbarView) aLambdaS976S0100000_39.l0;
                View view2 = anchorToolbarView2.e;
                if (view2 != null) {
                    rootView = view2.getRootView();
                } else {
                    rootView = null;
                }
                anchorToolbarView2.f = rootView;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            String uniqueKey = ((AnchorToolbarView) aLambdaS976S0100000_39.l0).getUniqueKey();
            if (((AnchorToolbarView) aLambdaS976S0100000_39.l0).getSource() == ILiveRoomControllerProvider.ProviderSource.PREVIEW) {
                z = true;
            } else {
                z = false;
            }
            C19650211nd.LIZ(uniqueKey, linkedHashMap, z);
            AnchorToolbarView anchorToolbarView3 = (AnchorToolbarView) aLambdaS976S0100000_39.l0;
            View view3 = anchorToolbarView3.f;
            if (view3 != null) {
                C19647111n8.LIZ(view3, anchorToolbarView3.p, true, anchorToolbarView3.getRoomId(), anchorToolbarView3.getUniqueKey(), anchorToolbarView3.getSource());
            }
            IGameCPService iGameCPService = (IGameCPService) C646030PFm.LIZ(IGameCPService.class);
            String str = "live_detail";
            if (iGameCPService != null && (iTrackServiceLLLILZ = iGameCPService.LLLILZ()) != null) {
                AnchorToolbarView anchorToolbarView4 = (AnchorToolbarView) aLambdaS976S0100000_39.l0;
                View view4 = anchorToolbarView4.e;
                Pair[] pairArr = new Pair[3];
                Pair[] pairArr2 = new Pair[1];
                if (Intrinsics.areEqual(anchorToolbarView4.g, Boolean.FALSE)) {
                    obj3 = "live_detail";
                } else {
                    obj3 = "more";
                }
                pairArr2[0] = TuplesKt.to("current_page", obj3);
                pairArr[0] = TuplesKt.to("location", C1753206n1.LIZ(MapsKt__MapsKt.mutableMapOf(pairArr2)));
                pairArr[1] = TuplesKt.to("module_name", "promote_icon");
                pairArr[2] = TuplesKt.to("attr", C1753206n1.LIZ(linkedHashMap));
                iTrackServiceLLLILZ.LJIIL(view4, "dygame_module_show", MapsKt__MapsKt.mutableMapOf(pairArr));
            }
            AnchorToolbarView anchorToolbarView5 = (AnchorToolbarView) aLambdaS976S0100000_39.l0;
            Pair[] pairArr3 = new Pair[2];
            pairArr3[0] = TuplesKt.to("attr", C1753206n1.LIZ(linkedHashMap));
            if (!Intrinsics.areEqual(((AnchorToolbarView) aLambdaS976S0100000_39.l0).g, Boolean.FALSE)) {
                str = "more";
            }
            pairArr3[1] = TuplesKt.to("current_page", str);
            AnchorToolbarView.LIZLLL(anchorToolbarView5, "label_show", null, null, null, MapsKt__MapsKt.mapOf(pairArr3), 14);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0164  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$31(kotlin.jvm.internal.ALambdaS976S0100000_39 r21, java.lang.Object r22, java.lang.Object r23) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 388
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS976S0100000_39.invoke$31(kotlin.jvm.internal.ALambdaS976S0100000_39, java.lang.Object, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS976S0100000_39 aLambdaS976S0100000_39, Object obj, Object obj2) {
        C124W c124wLIZJ;
        LoginFailErrorType loginErrorType = (LoginFailErrorType) obj;
        String msg = (String) obj2;
        Intrinsics.checkNotNullParameter(loginErrorType, "loginErrorType");
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onResume check login fail ");
        sb.append(msg);
        C197347123a.LIZLLL("CGTXLoginBusiness", StringBuilderCache.release(sb));
        ((CGTXLoginBusiness) aLambdaS976S0100000_39.l0).LJIIJJI();
        int i = C12BL.LIZ[loginErrorType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                ((CGTXLoginBusiness) aLambdaS976S0100000_39.l0).a.LJIJJLI.LJIIL(PageSessionHandleDelay.DEFAULT, msg);
            } else {
                ((CGTXLoginBusiness) aLambdaS976S0100000_39.l0).a.LJ.LJIJ();
            }
        } else {
            ((CGTXLoginBusiness) aLambdaS976S0100000_39.l0).a.LJIJJLI.LJIIL(PageSessionHandleDelay.DEFAULT, msg);
            CGTXLoginBusiness cGTXLoginBusiness = (CGTXLoginBusiness) aLambdaS976S0100000_39.l0;
            if (cGTXLoginBusiness.f != LoginFailErrorType.NO_REAL_NAME) {
                cGTXLoginBusiness.LJIILL();
            }
        }
        CGTXLoginBusiness cGTXLoginBusiness2 = (CGTXLoginBusiness) aLambdaS976S0100000_39.l0;
        cGTXLoginBusiness2.f = loginErrorType;
        C124M c124mLIZJ = C197348123b.LIZJ(cGTXLoginBusiness2.a.LJJII);
        String str = "inner";
        if (c124mLIZJ != null) {
            c124mLIZJ.LJJIII("refresh_login_status_result", MapsKt__MapsKt.mutableMapOf(new Pair("login_status_extra_msg", loginErrorType.toString()), new Pair("login_from", "inner")), msg, -1);
        }
        InterfaceC197421125w interfaceC197421125w = ((CGTXLoginBusiness) aLambdaS976S0100000_39.l0).a.LIZ;
        if (interfaceC197421125w != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w)) != null) {
            Pair[] pairArr = new Pair[4];
            if (((CGTXLoginBusiness) aLambdaS976S0100000_39.l0).h) {
                str = "outer";
            }
            pairArr[0] = TuplesKt.to(Scene.SCENE_SERVICE, str);
            pairArr[1] = TuplesKt.to("login_type", ((CGTXLoginBusiness) aLambdaS976S0100000_39.l0).e.getTypeName());
            pairArr[2] = TuplesKt.to("error_code", String.valueOf(loginErrorType.getErrorCode()));
            pairArr[3] = TuplesKt.to("error_msg", loginErrorType.getErrorMsg());
            c124wLIZJ.LJL("dygame_tech_cg_txlogin_auth_fail", MapsKt__MapsKt.mutableMapOf(pairArr));
        }
        return Unit.INSTANCE;
    }
}
