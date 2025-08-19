package kotlin.jvm.internal;

import X.AbstractC792370Uvw;
import X.AnonymousClass1258;
import X.AnonymousClass1268;
import X.C09YQ;
import X.C0AED;
import X.C0UXV;
import X.C0WPQ;
import X.C0WPS;
import X.C1081320e8V;
import X.C11QV;
import X.C122J;
import X.C124V;
import X.C124W;
import X.C125J;
import X.C125U;
import X.C125V;
import X.C126B;
import X.C126C;
import X.C126I;
import X.C126M;
import X.C126Q;
import X.C126T;
import X.C127B;
import X.C127N;
import X.C128Z;
import X.C129D;
import X.C129G;
import X.C129H;
import X.C129J;
import X.C12A6;
import X.C12AB;
import X.C12CK;
import X.C1627510sLS;
import X.C1631580sS1;
import X.C1753206n1;
import X.C183P;
import X.C1921200zz9;
import X.C19545111Sc;
import X.C19547411Sz;
import X.C19549011Tp;
import X.C19602411fv;
import X.C19613911hm;
import X.C19614011hn;
import X.C19616211i9;
import X.C19617511iM;
import X.C19619511ig;
import X.C19621411iz;
import X.C19621911j4;
import X.C19622411j9;
import X.C19622511jA;
import X.C19625211jb;
import X.C19625411jd;
import X.C19626811jr;
import X.C19627511jy;
import X.C19627611jz;
import X.C19627711k0;
import X.C19627811k1;
import X.C19628111k4;
import X.C19628611k9;
import X.C19628811kB;
import X.C19632511km;
import X.C19632911kq;
import X.C19633011kr;
import X.C19633311ku;
import X.C19633411kv;
import X.C19634111l2;
import X.C19634211l3;
import X.C19640611m5;
import X.C19650211nd;
import X.C19650511ng;
import X.C19650711ni;
import X.C19657011oj;
import X.C19674411rX;
import X.C19694311uk;
import X.C19698711vS;
import X.C197347123a;
import X.C197348123b;
import X.C197349123c;
import X.C197388124p;
import X.C197402125d;
import X.C197407125i;
import X.C197412125n;
import X.C197415125q;
import X.C197422125x;
import X.C197444126t;
import X.C19756012Bf;
import X.C19758012Bz;
import X.C19776212Iz;
import X.C19820912a4;
import X.C1EWE;
import X.C1F0T;
import X.C2324781FsX;
import X.C2535109pq;
import X.C403101ak;
import X.C652702Zu;
import X.C674000QPb;
import X.C826900WPd;
import X.C856290Xbk;
import X.C963810b4y;
import X.C967880bBX;
import X.InterfaceC1162204Zt;
import X.InterfaceC1271790j5i;
import X.InterfaceC19618211iT;
import X.InterfaceC19636111lM;
import X.InterfaceC197322122b;
import X.InterfaceC197421125w;
import X.InterfaceC197468127r;
import X.InterfaceC197516129n;
import X.InterfaceC19822512aK;
import X.InterfaceC20108313fK;
import X.InterfaceC20110013fb;
import X.InterfaceC2303931F0a;
import Y.ACListenerS561S0100000_39;
import Y.ACListenerS63S1200000_39;
import Y.AConsumerS126S0100000_39;
import Y.AConsumerS191S0000000_39;
import Y.AFunctionS471S0100000_39;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.SystemClock;
import android.text.Spannable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.impl.model.BcmPageInfo;
import com.bytedance.android.bst.impl.click.ClickCatchTask;
import com.bytedance.android.bst.impl.pipeline.Pipeline;
import com.bytedance.android.btm.api.model.BufferBtm;
import com.bytedance.android.btm.impl.ShowIdUpdateReason;
import com.bytedance.android.btm.impl.page.lifecycle.ResumeFuncOrigin;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.page.unknown.UnionData;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseStatus;
import com.bytedance.android.gamecp.base.core.service.depend.GameOrientation;
import com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener;
import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import com.bytedance.android.gamecp.base.gamedetail.DetailPageViewItemProps;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.GameCpInfo;
import com.bytedance.android.gamecp.business.comment.adapter.GamePromoteCommentDetailBarViewHolder;
import com.bytedance.android.gamecp.business.comment.adapter.GamePromoteCommentDetailViewHolder;
import com.bytedance.android.gamecp.business.comment.data.CommentDetail;
import com.bytedance.android.gamecp.business.comment.data.EvaluationInfo;
import com.bytedance.android.gamecp.business.comment.data.GamePromoteCommentViewModel;
import com.bytedance.android.gamecp.business.comment.data.ReplyInfo;
import com.bytedance.android.gamecp.business.comment.edit.help.CommentRouterHelper;
import com.bytedance.android.gamecp.business.gamedetail.GamePromoteDetailDialogManager;
import com.bytedance.android.gamecp.business.gamedetail.base.AudienceGamePromoteDetailApi;
import com.bytedance.android.gamecp.business.gamedetail.base.model.AcquireBetaTestQualificationResponse;
import com.bytedance.android.gamecp.business.gamedetail.base.track.GameDetailTrackV2;
import com.bytedance.android.gamecp.business.gamedetail.component.basicinfo.AudienceGameDetailInfoWidgetV6;
import com.bytedance.android.gamecp.business.gamedetail.component.betaapply.download.BetaApplyDownloadEffect;
import com.bytedance.android.gamecp.business.gamedetail.component.betaapply.signup.BetaApplySignUpEffect;
import com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.betadownload.NewBetaDownloadPcEffect;
import com.bytedance.android.gamecp.business.gamedetail.component.minigameplay.MiniGamePlayLauncher;
import com.bytedance.android.gamecp.business.gamedetail.component.orderbutton.AudienceOrderEffect;
import com.bytedance.android.gamecp.business.gamedetail.component.titlebar.miniplay.TitleMiniPlayButtonWidget;
import com.bytedance.android.gamecp.business.gamedetail.legacy.viewmodel.AudienceGameViewModelCompatEffect;
import com.bytedance.android.gamecp.business.gamedetail.legacy.viewmodel.BaseGamePromoteDetailViewModel;
import com.bytedance.android.gamecp.business.gamedetail.page.root.GameDetailPageRequestEffect;
import com.bytedance.android.gamecp.business.gamedetail.page.root.GameDetailPreRequestTriggerFrom;
import com.bytedance.android.gamecp.business.gamedetail.page.root.GameDetailPreRequestUtil;
import com.bytedance.android.gamecp.business.gamedetail.view.BaseGamePromoteDetailDialogFragment;
import com.bytedance.android.gamecp.business.gamedetail.view.comment.GamePromoteCommentDetailAdapterV2;
import com.bytedance.android.gamecp.business.hybrid.GameDetailHybridCardPool;
import com.bytedance.android.gamecp.business.patch.GameApkMd5Manager;
import com.bytedance.android.gamecp.business.view.GamePromoteCommonRatingBar;
import com.bytedance.android.gamecp.common.monitor.LiveTracingMonitor;
import com.bytedance.android.gamecp.common.monitor_v1.FMPMonitorTracker;
import com.bytedance.android.gamecp.common.setting.SettingKey;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.model.GPTrackAction;
import com.bytedance.android.gamecp.common.track.model.GPViewTrackData;
import com.bytedance.android.gamecp.common.utils.ToastUtil;
import com.bytedance.android.gamecp.common.utils.UtilsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.business.IHostBusiness;
import com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive;
import com.bytedance.android.gamecp.host_api.model.Room;
import com.bytedance.android.gamecp.host_api.model.introducecard.AtmosphereContent;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.IGamePromoteCard;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceCardType;
import com.bytedance.android.gamecp.host_api.service.depend.GameDownloadInfo;
import com.bytedance.android.gamecp.host_api.service.depend.ILiveMultiLinkService;
import com.bytedance.android.gamecp.hybrid_impl.jsb.CreateGameRoomMethod;
import com.bytedance.android.gamecp.live_impl.RoomContext;
import com.bytedance.android.gamecp.live_impl.animation.CardAnimationEvent;
import com.bytedance.android.gamecp.live_impl.animation.task.ShowCardAnimationActionTask;
import com.bytedance.android.gamecp.live_impl.card.GamePromoteCardWidget;
import com.bytedance.android.gamecp.live_impl.card.GamePromoteCardWidgetV2;
import com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView;
import com.bytedance.android.livesdkapi.minigame.AudienceListCallback;
import com.bytedance.android.livesdkapi.minigame.CurrentRankListResponse;
import com.bytedance.android.livesdkapi.minigame.IAudienceModule;
import com.bytedance.android.livesdkapi.minigame.IMessage;
import com.bytedance.android.livesdkapi.minigame.IMessageModule;
import com.bytedance.android.livesdkapi.minigame.LiveRoomData;
import com.bytedance.android.livesdkapi.minigame.MessageClickListener;
import com.bytedance.android.livesdkapi.minigame.RoomDataCallback;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.network.mime.MultipartRequestBody;
import com.bytedance.bdp.serviceapi.defaults.network.BdpRequestBody;
import com.bytedance.caijing.sdk.infra.base.api.env.IDidCheckControl;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.CloudGameLaunchCommon;
import com.bytedance.gamecp.cloudgame_impl.api.BootConfigResponse;
import com.bytedance.gamecp.cloudgame_impl.api.LoginType;
import com.bytedance.gamecp.cloudgame_impl.desktop.DesktopHelper;
import com.bytedance.gamecp.cloudgame_impl.dialog.CloudGameSimpleDialog;
import com.bytedance.gamecp.cloudgame_impl.float_view.ICloudGameFloatLayout;
import com.bytedance.gamecp.cloudgame_impl.helper.CGTXLoginBusiness;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameFeedbackHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameFloatViewHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGamePlayEventHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.DownloadProvider;
import com.bytedance.gamecp.cloudgame_impl.helper.ViewContainerType;
import com.bytedance.gamecp.cloudgame_impl.helper.data.CommonWsMsgType;
import com.bytedance.gamecp.cloudgame_impl.helper.performance.DynamicConfigHelper;
import com.bytedance.gamecp.cloudgame_impl.instance.CGInstanceManagerV2;
import com.bytedance.gamecp.cloudgame_impl.jsb.GetXplayResolutionInfoResultModel;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.model.LiveCloudGameState;
import com.bytedance.gamecp.cloudgame_impl.provider.CloudGameInternalDataProvider;
import com.bytedance.gamecp.cloudgame_impl.provider.LiveEnvProvider;
import com.bytedance.gamecp.cloudgame_impl.provider.RtcConfigProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGAlbumSaveProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGBootConfigProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGLauncherProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGLynxProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeContextProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.dispatcher.CGRuntimeProviderDispatcher;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.InitFailType;
import com.bytedance.gamecp.cloudgame_impl.providerv2.monitor.CGCoreMonitor;
import com.bytedance.gamecp.cloudgame_impl.view.GameViewContainer;
import com.bytedance.ies.bullet.service.schema.utils.SchemaUtilsKt;
import com.bytedance.ies.popviewmanager.force.CForcePopViewManagerTask;
import com.bytedance.ies.sve_core.Store;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.app.minigame.live.module.util.GLiveUIUtil;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.mime.TypedInput;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import com.ss.android.common.applog.AppLog;
import com.ss.android.deviceregister.DeviceRegisterManager;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.anchor.OtherAnchor;
import com.ss.android.ugc.aweme.cjpay.DidCheckControl;
import com.ss.android.ugc.aweme.commerce.sdk.aiguide.jsb.ECAIGuideRequestBridgeMethod;
import com.ss.android.ugc.aweme.ecg.BBoxEcgDialog;
import com.ss.android.ugc.aweme.ecg.EcgFileItemAdapter;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.service.IIMService;
import com.ss.android.ugc.aweme.im.service.experiment.IMOptSubThreadExperiment;
import com.ss.android.ugc.aweme.im.service.service.IExternalContactSelectPanelService;
import com.ss.android.ugc.aweme.minigame.merge.bdp.service.live.LiveAudienceProxyImpl;
import com.ss.android.ugc.aweme.minigame.merge.bdp.service.live.LiveMessageProxyImpl;
import com.ss.android.ugc.aweme.payment.trace.TraceEventSenderImpl;
import com.ss.android.ugc.aweme.player.sdk.psmv3.PlaySessionManagerV3;
import com.ss.android.ugc.aweme.player.sdk.psmv3.session.PlaySessionV3;
import com.ss.android.ugc.aweme.share.ShareDependService;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.utils.NetworkUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.BiConsumer;
import io.reactivex.schedulers.Schedulers;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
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
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.concurrent.ThreadsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS183S0101000_39;
import kotlin.jvm.internal.ALambdaS215S1100000_39;
import kotlin.jvm.internal.ALambdaS576S0200000_51;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.ALambdaS923S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.GlobalScope;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS564S0200000_39 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(C11QV c11qv, ProgressData progressData, int i) {
        super(0);
        this.$t = i;
        this.l0 = c11qv;
        this.l1 = progressData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(C19614011hn c19614011hn, TitleMiniPlayButtonWidget titleMiniPlayButtonWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = c19614011hn;
        this.l1 = titleMiniPlayButtonWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(InterfaceC19618211iT interfaceC19618211iT, BetaApplySignUpEffect betaApplySignUpEffect, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC19618211iT;
        this.l1 = betaApplySignUpEffect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(InterfaceC19618211iT interfaceC19618211iT, NewBetaDownloadPcEffect newBetaDownloadPcEffect, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC19618211iT;
        this.l1 = newBetaDownloadPcEffect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(C19619511ig c19619511ig, GameDetailPreRequestTriggerFrom gameDetailPreRequestTriggerFrom, int i) {
        super(0);
        this.$t = i;
        this.l1 = c19619511ig;
        this.l0 = gameDetailPreRequestTriggerFrom;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(C19627511jy c19627511jy, C19627711k0 c19627711k0, int i) {
        super(0);
        this.$t = i;
        this.l1 = c19627511jy;
        this.l0 = c19627711k0;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(C19627511jy c19627511jy, C19627811k1 c19627811k1, int i) {
        super(0);
        this.$t = i;
        this.l1 = c19627511jy;
        this.l0 = c19627811k1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(C19627611jz c19627611jz, C19627511jy c19627511jy, int i) {
        super(0);
        this.$t = i;
        this.l0 = c19627611jz;
        this.l1 = c19627511jy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS564S0200000_39(C19633011kr c19633011kr, C19633011kr c19633011kr2, InterfaceC19636111lM<Pair<JSONObject, C19626811jr>> interfaceC19636111lM) {
        super(0);
        this.$t = interfaceC19636111lM;
        this.l1 = c19633011kr;
        this.l0 = c19633011kr2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(C19633411kv c19633411kv, C19633311ku c19633311ku, int i) {
        super(0);
        this.$t = i;
        this.l1 = c19633411kv;
        this.l0 = c19633311ku;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(C19657011oj c19657011oj, DetailPageViewItemProps detailPageViewItemProps, int i) {
        super(0);
        this.$t = i;
        this.l1 = c19657011oj;
        this.l0 = detailPageViewItemProps;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(AnonymousClass1258 anonymousClass1258, C127N c127n, int i) {
        super(0);
        this.$t = i;
        this.l0 = anonymousClass1258;
        this.l1 = c127n;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(AnonymousClass1258 anonymousClass1258, C128Z c128z, int i) {
        super(0);
        this.$t = i;
        this.l0 = anonymousClass1258;
        this.l1 = c128z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(C125U c125u, AnonymousClass1258 anonymousClass1258, int i) {
        super(0);
        this.$t = i;
        this.l1 = c125u;
        this.l0 = anonymousClass1258;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS564S0200000_39(C197422125x c197422125x, C197422125x c197422125x2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l0 = c197422125x;
        this.l1 = c197422125x2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(C19820912a4 c19820912a4, InterfaceC1271790j5i interfaceC1271790j5i, int i) {
        super(0);
        this.$t = i;
        this.l1 = c19820912a4;
        this.l0 = interfaceC1271790j5i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(Context context, IDidCheckControl.DidCheckCallback didCheckCallback, int i) {
        super(0);
        this.$t = i;
        this.l1 = context;
        this.l0 = didCheckCallback;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS564S0200000_39(Context context, Context context2, Map<String, String> map) {
        super(0);
        this.$t = map;
        this.l0 = context;
        this.l1 = context2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(View view, C19694311uk c19694311uk, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l0 = c19694311uk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS564S0200000_39(View view, View view2, List<GPViewTrackData> list) {
        super(0);
        this.$t = list;
        this.l1 = view;
        this.l0 = view2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(ClickCatchTask clickCatchTask, Pipeline pipeline, int i) {
        super(0);
        this.$t = i;
        this.l1 = clickCatchTask;
        this.l0 = pipeline;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(BufferBtm bufferBtm, PageInfo pageInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = bufferBtm;
        this.l1 = pageInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(ResumeFuncOrigin resumeFuncOrigin, PageInfo pageInfo, int i) {
        super(0);
        this.$t = i;
        this.l1 = resumeFuncOrigin;
        this.l0 = pageInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(PageInfo pageInfo, BcmParams bcmParams, int i) {
        super(0);
        this.$t = i;
        this.l0 = pageInfo;
        this.l1 = bcmParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(UnionData unionData, BufferBtm bufferBtm, int i) {
        super(0);
        this.$t = i;
        this.l1 = unionData;
        this.l0 = bufferBtm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(IGameDownloadListener iGameDownloadListener, ProgressData progressData, int i) {
        super(0);
        this.$t = i;
        this.l0 = iGameDownloadListener;
        this.l1 = progressData;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(GamePromoteCommentDetailBarViewHolder gamePromoteCommentDetailBarViewHolder, FragmentManager fragmentManager, int i) {
        super(0);
        this.$t = i;
        this.l1 = gamePromoteCommentDetailBarViewHolder;
        this.l0 = fragmentManager;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(GamePromoteCommentDetailViewHolder gamePromoteCommentDetailViewHolder, GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = gamePromoteCommentDetailViewHolder;
        this.l1 = gamePromoteCommentDetailAdapterV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(AudienceGameDetailInfoWidgetV6 audienceGameDetailInfoWidgetV6, C963810b4y c963810b4y, int i) {
        super(0);
        this.$t = i;
        this.l1 = audienceGameDetailInfoWidgetV6;
        this.l0 = c963810b4y;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(BetaApplyDownloadEffect betaApplyDownloadEffect, InterfaceC19618211iT interfaceC19618211iT, int i) {
        super(0);
        this.$t = i;
        this.l1 = betaApplyDownloadEffect;
        this.l0 = interfaceC19618211iT;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS564S0200000_39(AudienceGameViewModelCompatEffect audienceGameViewModelCompatEffect, AudienceGameViewModelCompatEffect audienceGameViewModelCompatEffect2, Class<BaseGamePromoteDetailViewModel> cls) {
        super(0);
        this.$t = cls;
        this.l1 = audienceGameViewModelCompatEffect;
        this.l0 = audienceGameViewModelCompatEffect2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(GameDetailPageRequestEffect gameDetailPageRequestEffect, Runnable runnable, int i) {
        super(0);
        this.$t = i;
        this.l1 = gameDetailPageRequestEffect;
        this.l0 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS564S0200000_39(BaseGamePromoteDetailDialogFragment baseGamePromoteDetailDialogFragment, BaseGamePromoteDetailDialogFragment baseGamePromoteDetailDialogFragment2, Class<T> cls) {
        super(0);
        this.$t = cls;
        this.l1 = baseGamePromoteDetailDialogFragment;
        this.l0 = baseGamePromoteDetailDialogFragment2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV2, GamePromoteCommentDetailViewHolder gamePromoteCommentDetailViewHolder, int i) {
        super(0);
        this.$t = i;
        this.l1 = gamePromoteCommentDetailAdapterV2;
        this.l0 = gamePromoteCommentDetailViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(GamePromoteCommonRatingBar gamePromoteCommonRatingBar, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = gamePromoteCommonRatingBar;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(IXPlayApiForLive.PlayerEvent playerEvent, CGLynxProvider cGLynxProvider, int i) {
        super(0);
        this.$t = i;
        this.l0 = playerEvent;
        this.l1 = cGLynxProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(GameIntroduceCardItem gameIntroduceCardItem, GamePromoteCardWidget gamePromoteCardWidget, int i) {
        super(0);
        this.$t = i;
        this.l0 = gameIntroduceCardItem;
        this.l1 = gamePromoteCardWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(GameIntroduceCardItem gameIntroduceCardItem, GamePromoteCardWidgetV2 gamePromoteCardWidgetV2, int i) {
        super(0);
        this.$t = i;
        this.l0 = gameIntroduceCardItem;
        this.l1 = gamePromoteCardWidgetV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(CreateGameRoomMethod createGameRoomMethod, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = createGameRoomMethod;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(GamePromoteCardWidget gamePromoteCardWidget, AtmosphereContent atmosphereContent, int i) {
        super(0);
        this.$t = i;
        this.l1 = gamePromoteCardWidget;
        this.l0 = atmosphereContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(GamePromoteCardWidget gamePromoteCardWidget, GameIntroduceCardItem gameIntroduceCardItem, int i) {
        super(0);
        this.$t = i;
        this.l1 = gamePromoteCardWidget;
        this.l0 = gameIntroduceCardItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(GamePromoteCardWidgetV2 gamePromoteCardWidgetV2, AtmosphereContent atmosphereContent, int i) {
        super(0);
        this.$t = i;
        this.l1 = gamePromoteCardWidgetV2;
        this.l0 = atmosphereContent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(GamePromoteCardWidgetV2 gamePromoteCardWidgetV2, GameIntroduceCardItem gameIntroduceCardItem, int i) {
        super(0);
        this.$t = i;
        this.l1 = gamePromoteCardWidgetV2;
        this.l0 = gameIntroduceCardItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(CardAnimationControllerPreView cardAnimationControllerPreView, GameIntroduceCardItem gameIntroduceCardItem, int i) {
        super(0);
        this.$t = i;
        this.l1 = cardAnimationControllerPreView;
        this.l0 = gameIntroduceCardItem;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(CardAnimationControllerPreView cardAnimationControllerPreView, CardAnimationEvent cardAnimationEvent, int i) {
        super(0);
        this.$t = i;
        this.l1 = cardAnimationControllerPreView;
        this.l0 = cardAnimationEvent;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(MultipartRequestBody multipartRequestBody, MultipartRequestBody.MimePart mimePart, int i) {
        super(0);
        this.$t = i;
        this.l0 = multipartRequestBody;
        this.l1 = mimePart;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(DesktopHelper desktopHelper, Bitmap bitmap, int i) {
        super(0);
        this.$t = i;
        this.l1 = desktopHelper;
        this.l0 = bitmap;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(CGTXLoginBusiness cGTXLoginBusiness, LoginType loginType, int i) {
        super(0);
        this.$t = i;
        this.l1 = cGTXLoginBusiness;
        this.l0 = loginType;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(CloudGameDialogHelper cloudGameDialogHelper, CloudGameSimpleDialog cloudGameSimpleDialog, int i) {
        super(0);
        this.$t = i;
        this.l1 = cloudGameDialogHelper;
        this.l0 = cloudGameSimpleDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS564S0200000_39(CloudGameFeedbackHelper cloudGameFeedbackHelper, CloudGameFeedbackHelper cloudGameFeedbackHelper2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = cloudGameFeedbackHelper;
        this.l0 = cloudGameFeedbackHelper2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(CloudGameFloatViewHelper cloudGameFloatViewHelper, InterfaceC197421125w interfaceC197421125w, int i) {
        super(0);
        this.$t = i;
        this.l1 = cloudGameFloatViewHelper;
        this.l0 = interfaceC197421125w;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(DownloadProvider downloadProvider, Context context, int i) {
        super(0);
        this.$t = i;
        this.l1 = downloadProvider;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(DynamicConfigHelper dynamicConfigHelper, AnonymousClass1258 anonymousClass1258, int i) {
        super(0);
        this.$t = i;
        this.l1 = dynamicConfigHelper;
        this.l0 = anonymousClass1258;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(CGAlbumSaveProvider cGAlbumSaveProvider, InterfaceC197322122b interfaceC197322122b, int i) {
        super(0);
        this.$t = i;
        this.l1 = cGAlbumSaveProvider;
        this.l0 = interfaceC197322122b;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(CGLauncherProvider cGLauncherProvider, CloudGameStartParam cloudGameStartParam, int i) {
        super(0);
        this.$t = i;
        this.l1 = cGLauncherProvider;
        this.l0 = cloudGameStartParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(CGRuntimeProvider cGRuntimeProvider, CloudGameStartParam cloudGameStartParam, int i) {
        super(0);
        this.$t = i;
        this.l1 = cGRuntimeProvider;
        this.l0 = cloudGameStartParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(CForcePopViewManagerTask cForcePopViewManagerTask, AbstractC792370Uvw abstractC792370Uvw, int i) {
        super(0);
        this.$t = i;
        this.l1 = cForcePopViewManagerTask;
        this.l0 = abstractC792370Uvw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(CForcePopViewManagerTask cForcePopViewManagerTask, C856290Xbk c856290Xbk, int i) {
        super(0);
        this.$t = i;
        this.l1 = cForcePopViewManagerTask;
        this.l0 = c856290Xbk;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(CForcePopViewManagerTask cForcePopViewManagerTask, InterfaceC19822512aK interfaceC19822512aK, int i) {
        super(0);
        this.$t = i;
        this.l1 = cForcePopViewManagerTask;
        this.l0 = interfaceC19822512aK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(ECAIGuideRequestBridgeMethod eCAIGuideRequestBridgeMethod, C967880bBX c967880bBX, int i) {
        super(0);
        this.$t = i;
        this.l1 = eCAIGuideRequestBridgeMethod;
        this.l0 = c967880bBX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(EcgFileItemAdapter ecgFileItemAdapter, BBoxEcgDialog bBoxEcgDialog, int i) {
        super(0);
        this.$t = i;
        this.l0 = ecgFileItemAdapter;
        this.l1 = bBoxEcgDialog;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(Aweme aweme, OtherAnchor otherAnchor, int i) {
        super(0);
        this.$t = i;
        this.l0 = aweme;
        this.l1 = otherAnchor;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS564S0200000_39(LiveAudienceProxyImpl liveAudienceProxyImpl, LiveAudienceProxyImpl liveAudienceProxyImpl2, Function1<? super JSONObject, Unit> function1) {
        super(0);
        this.$t = function1;
        this.l1 = liveAudienceProxyImpl;
        this.l0 = liveAudienceProxyImpl2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(LiveMessageProxyImpl liveMessageProxyImpl, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l1 = liveMessageProxyImpl;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(TraceEventSenderImpl traceEventSenderImpl, JSONObject jSONObject, int i) {
        super(0);
        this.$t = i;
        this.l1 = traceEventSenderImpl;
        this.l0 = jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(PlaySessionManagerV3 playSessionManagerV3, PlaySessionV3 playSessionV3, int i) {
        super(0);
        this.$t = i;
        this.l1 = playSessionManagerV3;
        this.l0 = playSessionV3;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(PlaySessionV3 playSessionV3, InterfaceC20108313fK interfaceC20108313fK, int i) {
        super(0);
        this.$t = i;
        this.l1 = playSessionV3;
        this.l0 = interfaceC20108313fK;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(PlaySessionV3 playSessionV3, InterfaceC20110013fb interfaceC20110013fb, int i) {
        super(0);
        this.$t = i;
        this.l1 = playSessionV3;
        this.l0 = interfaceC20110013fb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(Object obj, InterfaceC2303931F0a interfaceC2303931F0a, int i) {
        super(0);
        this.$t = i;
        this.l1 = obj;
        this.l0 = interfaceC2303931F0a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS564S0200000_39(Function1 function1, Function1<? super C19619511ig, Unit> function12, C19619511ig c19619511ig) {
        super(0);
        this.$t = c19619511ig;
        this.l1 = function1;
        this.l0 = function12;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(Ref.BooleanRef booleanRef, ShowCardAnimationActionTask showCardAnimationActionTask, int i) {
        super(0);
        this.$t = i;
        this.l0 = booleanRef;
        this.l1 = showCardAnimationActionTask;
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
            case 84:
                return invoke$84(this);
            case 85:
                return invoke$85(this);
            case 86:
                return invoke$86(this);
            case 87:
                return invoke$87(this);
            case 88:
                return invoke$88(this);
            case 89:
                return invoke$89(this);
            case 90:
                return invoke$90(this);
            case 91:
                return invoke$91(this);
            case 92:
                return invoke$92(this);
            case 93:
                return invoke$93(this);
            case 94:
                return invoke$94(this);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        ((C11QV) aLambdaS564S0200000_39.l0).LJJLIIIJJI((ProgressData) aLambdaS564S0200000_39.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        ((IGameDownloadListener) aLambdaS564S0200000_39.l0).LJJLIIIJJI((ProgressData) aLambdaS564S0200000_39.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        ((C19657011oj) aLambdaS564S0200000_39.l1).Ch((DetailPageViewItemProps) aLambdaS564S0200000_39.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        ((Function1) aLambdaS564S0200000_39.l1).invoke((C19619511ig) aLambdaS564S0200000_39.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        return ((BaseGamePromoteDetailDialogFragment) aLambdaS564S0200000_39.l1).getDataContextInternal((Class) aLambdaS564S0200000_39.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$48(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        ((CardAnimationControllerPreView) aLambdaS564S0200000_39.l1).LJI.LJFF((GameIntroduceCardItem) aLambdaS564S0200000_39.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$51(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        ((DesktopHelper) aLambdaS564S0200000_39.l1).LJIIL((Bitmap) aLambdaS564S0200000_39.l0, "quit_window");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$54(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        ((CloudGameDialogHelper) aLambdaS564S0200000_39.l1).LJIIJ((CloudGameSimpleDialog) aLambdaS564S0200000_39.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$76(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        ((CGRuntimeProvider) aLambdaS564S0200000_39.l1).LJJLI(false, false);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((ClickCatchTask) aLambdaS564S0200000_39.l1);
        sb.append(" submitClickTask find pipeline: ");
        sb.append((Pipeline) aLambdaS564S0200000_39.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        C19547411Sz.LJIILIIL((GameDownloadInfo) aLambdaS564S0200000_39.l0);
        ((C11QV) aLambdaS564S0200000_39.l1).LLJJ(((GameDownloadInfo) aLambdaS564S0200000_39.l0).getFailStatus());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS564S0200000_39 aLambdaS564S0200000_39) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("bufferBtm", (BufferBtm) aLambdaS564S0200000_39.l0);
        jSONObject.put("resumedPageInfo", (PageInfo) aLambdaS564S0200000_39.l1);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        C674000QPb c674000QPb = (C674000QPb) ((InterfaceC19618211iT) aLambdaS564S0200000_39.l0);
        C19640611m5.LIZLLL(c674000QPb.LIZ, c674000QPb.LIZIZ, ((NewBetaDownloadPcEffect) aLambdaS564S0200000_39.l1).LJFF());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        GameCPLogger.LIZJ("GameOrder-AudienceGameDetailRequest", "dispatch page2 result");
        if (!((GameDetailPageRequestEffect) aLambdaS564S0200000_39.l1).p) {
            ((Runnable) aLambdaS564S0200000_39.l0).run();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        C19633411kv c19633411kv = (C19633411kv) aLambdaS564S0200000_39.l1;
        if (c19633411kv != null) {
            ((C19633311ku) aLambdaS564S0200000_39.l0).LIZ(c19633411kv);
        } else {
            ((C19633311ku) aLambdaS564S0200000_39.l0).LIZIZ("not have cache data");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        View view = (View) aLambdaS564S0200000_39.l1;
        if (view != null) {
            view.setTag(R.id.jwn, (List) aLambdaS564S0200000_39.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        IGamePromoteCard iGamePromoteCardLJI = ((GamePromoteCardWidget) aLambdaS564S0200000_39.l1).LJI();
        if (iGamePromoteCardLJI != null) {
            iGamePromoteCardLJI.updateAtmosphereContent((AtmosphereContent) aLambdaS564S0200000_39.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        IGamePromoteCard iGamePromoteCardLJI = ((GamePromoteCardWidget) aLambdaS564S0200000_39.l1).LJI();
        if (iGamePromoteCardLJI != null) {
            iGamePromoteCardLJI.LIZIZ((GameIntroduceCardItem) aLambdaS564S0200000_39.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        IGamePromoteCard iGamePromoteCardLJI = ((GamePromoteCardWidgetV2) aLambdaS564S0200000_39.l1).LJI();
        if (iGamePromoteCardLJI != null) {
            iGamePromoteCardLJI.updateAtmosphereContent((AtmosphereContent) aLambdaS564S0200000_39.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        IGamePromoteCard iGamePromoteCardLJI = ((GamePromoteCardWidgetV2) aLambdaS564S0200000_39.l1).LJI();
        if (iGamePromoteCardLJI != null) {
            iGamePromoteCardLJI.LIZIZ((GameIntroduceCardItem) aLambdaS564S0200000_39.l0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$49(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        MultipartRequestBody multipartRequestBody = (MultipartRequestBody) aLambdaS564S0200000_39.l0;
        MultipartRequestBody.MimePart mimePart = (MultipartRequestBody.MimePart) aLambdaS564S0200000_39.l1;
        String str = mimePart.LIZLLL;
        boolean z = mimePart.LJ;
        multipartRequestBody.getClass();
        return MultipartRequestBody.LIZ(str, z, false);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS564S0200000_39 aLambdaS564S0200000_39) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("resumeFuncOrigin", (ResumeFuncOrigin) aLambdaS564S0200000_39.l1);
        jSONObject.put("pageInfo", (PageInfo) aLambdaS564S0200000_39.l0);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$55(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        InterfaceC197421125w interfaceC197421125w = ((CloudGameFeedbackHelper) aLambdaS564S0200000_39.l1).a.LIZ;
        if (interfaceC197421125w != null && (iXPlayApiForLiveLJFF = interfaceC197421125w.LJFF()) != null) {
            final Function0 function0 = (Function0) aLambdaS564S0200000_39.l0;
            iXPlayApiForLiveLJFF.pureDetect(new BiConsumer() { // from class: X.127T
                @Override // io.reactivex.functions.BiConsumer
                public final void accept(Object obj, Object obj2) {
                    Integer num = (Integer) obj;
                    if (num != null && num.intValue() == 1) {
                        C197347123a.LIZLLL("CloudGameFeedbackHelper", "再次检测到黑屏");
                        function0.invoke();
                    }
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS564S0200000_39 aLambdaS564S0200000_39) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pageInfo", ((PageInfo) aLambdaS564S0200000_39.l0).toString());
        jSONObject.put("resumeFuncOrigin", (ResumeFuncOrigin) aLambdaS564S0200000_39.l1);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$66(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        final C19758012Bz c19758012BzLJJJJLI;
        InterfaceC197421125w interfaceC197421125w = ((AnonymousClass1258) aLambdaS564S0200000_39.l0).LIZ;
        if (interfaceC197421125w != null) {
            c19758012BzLJJJJLI = interfaceC197421125w.LJJJJLI();
        } else {
            c19758012BzLJJJJLI = null;
        }
        final CloudGamePlayEventHelper cloudGamePlayEventHelper = (CloudGamePlayEventHelper) aLambdaS564S0200000_39.l1;
        final AnonymousClass1258 anonymousClass1258 = (AnonymousClass1258) aLambdaS564S0200000_39.l0;
        return new C197412125n(c19758012BzLJJJJLI) { // from class: com.bytedance.gamecp.cloudgame_impl.helper.CloudGamePlayEventHelper$playerListener$2$1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:43:0x0099  */
            /* JADX WARN: Removed duplicated region for block: B:55:0x00cb  */
            @Override // X.C197412125n, com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onPlayEvent(com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerEvent r20) throws org.json.JSONException, java.lang.IllegalAccessException, java.lang.NoSuchMethodException, android.content.res.Resources.NotFoundException, java.lang.InstantiationException, java.lang.SecurityException {
                /*
                    Method dump skipped, instructions count: 2518
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.helper.CloudGamePlayEventHelper$playerListener$2$1.onPlayEvent(com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive$PlayerEvent):void");
            }

            @Override // X.C197412125n, com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
            public final void onLogin() {
                C197347123a.LIZLLL("PlayEvent", "onLogin");
            }

            @Override // X.C197412125n, com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
            public final void onReceiveExitGameRequest() {
                C197347123a.LIZLLL("PlayEvent", "onReceiveExitGameRequest");
                cloudGamePlayEventHelper.LJIILJJIL(new ALambdaS870S0100000_39(anonymousClass1258, 237));
            }

            @Override // X.C197412125n, com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
            public final void onPlaySuccess() {
                C124W c124wLIZJ;
                IXPlayApiForLive iXPlayApiForLiveLJFF;
                IXPlayApiForLive.IResolutionInfo currentResolutionInfo;
                C124V c124vLIZ;
                InterfaceC197421125w interfaceC197421125w2 = anonymousClass1258.LIZ;
                if (interfaceC197421125w2 != null && (c124vLIZ = C127B.LIZ(interfaceC197421125w2)) != null) {
                    c124vLIZ.LIZJ(LiveCloudGameState.START_SUCCESS);
                }
                cloudGamePlayEventHelper.getClass();
                cloudGamePlayEventHelper.g = true;
                InterfaceC197421125w interfaceC197421125w3 = anonymousClass1258.LIZ;
                if (interfaceC197421125w3 != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w3)) != null) {
                    InterfaceC197421125w interfaceC197421125w4 = anonymousClass1258.LIZ;
                    if (interfaceC197421125w4 != null && (iXPlayApiForLiveLJFF = interfaceC197421125w4.LJFF()) != null && (currentResolutionInfo = iXPlayApiForLiveLJFF.getCurrentResolutionInfo()) != null) {
                        currentResolutionInfo.getName();
                    }
                    c124wLIZJ.f.LIZ.LJL("livesdk_cg_loading_success", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("definition", "高清")));
                }
            }

            @Override // X.C197412125n, com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
            public final void onInitSuccess() {
                IXPlayApiForLive iXPlayApiForLiveLJFF;
                C124W c124wLIZJ;
                C197407125i c197407125iLIZ;
                LoginType loginType;
                C197407125i c197407125iLIZ2;
                C19758012Bz c19758012BzLJJJJLI2;
                CGBootConfigProvider cGBootConfigProvider;
                CloudGameInternalDataProvider cloudGameInternalDataProvider;
                cloudGamePlayEventHelper.LJIILIIL();
                InterfaceC197421125w interfaceC197421125w2 = anonymousClass1258.LIZ;
                if (interfaceC197421125w2 != null && (cloudGameInternalDataProvider = (CloudGameInternalDataProvider) interfaceC197421125w2.LJIJ(CloudGameInternalDataProvider.class)) != null) {
                    CloudGameInternalDataProvider.LJIJJLI(cloudGameInternalDataProvider, null, null, anonymousClass1258, 3);
                }
                anonymousClass1258.LIZIZ(null, null, true);
                InterfaceC197421125w interfaceC197421125w3 = anonymousClass1258.LIZ;
                if (interfaceC197421125w3 != null && (c19758012BzLJJJJLI2 = interfaceC197421125w3.LJJJJLI()) != null && (cGBootConfigProvider = (CGBootConfigProvider) c19758012BzLJJJJLI2.LIZIZ(Reflection.getOrCreateKotlinClass(CGBootConfigProvider.class))) != null) {
                    ThreadUtils.LIZ().post(new C125J(cGBootConfigProvider));
                }
                InterfaceC197421125w interfaceC197421125w4 = anonymousClass1258.LIZ;
                if (interfaceC197421125w4 != null) {
                    iXPlayApiForLiveLJFF = interfaceC197421125w4.LJFF();
                } else {
                    iXPlayApiForLiveLJFF = null;
                }
                InterfaceC197421125w interfaceC197421125w5 = anonymousClass1258.LIZ;
                if (interfaceC197421125w5 != null) {
                    c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w5);
                } else {
                    c124wLIZJ = null;
                }
                InterfaceC197421125w interfaceC197421125w6 = anonymousClass1258.LIZ;
                if (interfaceC197421125w6 != null) {
                    c197407125iLIZ = C197348123b.LIZ(interfaceC197421125w6);
                } else {
                    c197407125iLIZ = null;
                }
                CloudGameLaunchCommon.LIZJ(iXPlayApiForLiveLJFF, c124wLIZJ, c197407125iLIZ);
                Function0<Unit> function0 = cloudGamePlayEventHelper.e;
                if (function0 != null) {
                    function0.invoke();
                }
                InterfaceC197421125w interfaceC197421125w7 = anonymousClass1258.LIZ;
                if (interfaceC197421125w7 != null && (c197407125iLIZ2 = C197348123b.LIZ(interfaceC197421125w7)) != null) {
                    c197407125iLIZ2.LJJLIIIJLLLLLLLZ(CGCoreMonitor.LaunchStage.CLOUDGAME_INIT);
                }
                AnonymousClass1258 anonymousClass12582 = anonymousClass1258;
                CGTXLoginBusiness cGTXLoginBusiness = anonymousClass12582.LJJ;
                if (cGTXLoginBusiness != null) {
                    CloudGameStartParam cloudGameStartParam = anonymousClass12582.LJJJJ;
                    if (cloudGameStartParam != null) {
                        loginType = cloudGameStartParam.LJJIJL;
                    } else {
                        loginType = null;
                    }
                    CGTXLoginBusiness.LJIIJ(cGTXLoginBusiness, true, loginType, null, 4);
                }
                cloudGamePlayEventHelper.h.onNext(Boolean.TRUE);
            }

            @Override // X.C197412125n, com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
            public final void onReceiveCustomMsg(String str) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceiveCustomMsg ");
                sb.append(str);
                C197347123a.LIZLLL("PlayEvent", StringBuilderCache.release(sb));
                Function1<? super String, Unit> function1 = cloudGamePlayEventHelper.f;
                if (function1 != null) {
                    function1.invoke(str);
                }
            }

            @Override // X.C197412125n, com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
            public final void onCommonNotify(Map<String, ? extends Object> map) {
                Integer numValueOf;
                String str;
                Object obj;
                String string;
                Double doubleOrNull;
                C12A6 c12a6 = CommonWsMsgType.Companion;
                String str2 = null;
                if (map != null && (obj = map.get("type")) != null && (string = obj.toString()) != null && (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(string)) != null) {
                    numValueOf = Integer.valueOf((int) doubleOrNull.doubleValue());
                } else {
                    numValueOf = null;
                }
                c12a6.getClass();
                CommonWsMsgType[] commonWsMsgTypeArrValues = CommonWsMsgType.values();
                int length = commonWsMsgTypeArrValues.length;
                int i = 0;
                while (true) {
                    if (i >= length) {
                        break;
                    }
                    CommonWsMsgType commonWsMsgType = commonWsMsgTypeArrValues[i];
                    int type = commonWsMsgType.getType();
                    if (numValueOf != null && type == numValueOf.intValue()) {
                        if (C197444126t.LIZ[commonWsMsgType.ordinal()] == 1) {
                            anonymousClass1258.LJ.LJIJ();
                            return;
                        }
                    } else {
                        i++;
                    }
                }
                if (map == null) {
                    return;
                }
                Object obj2 = map.get("biz");
                if (obj2 instanceof String) {
                    str = (String) obj2;
                } else {
                    str = null;
                }
                Object obj3 = map.get("type");
                if (obj3 instanceof String) {
                    str2 = (String) obj3;
                }
                C125U c125u = new C125U(str, str2, map.get("data"));
                Iterator it = ((ArrayList) ((C125V) cloudGamePlayEventHelper.d.getValue()).LIZ).iterator();
                while (it.hasNext()) {
                    C129H c129h = (C129H) it.next();
                    if (c129h.LIZ(c125u)) {
                        c129h.LIZIZ(c125u);
                    }
                }
            }

            @Override // X.C197412125n, com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
            public final void onReceivePodInfo(JSONObject jSONObject) throws JSONException {
                C197407125i c197407125iLIZ;
                C197407125i c197407125iLIZ2;
                Unit unit;
                C197407125i c197407125iLIZ3;
                C124W c124wLIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("pod info: ");
                sb.append(jSONObject);
                C197347123a.LIZLLL("PlayEvent", StringBuilderCache.release(sb));
                Map<String, String> mapLJ = UtilsKt.LJ(jSONObject);
                LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(mapLJ.size()));
                Iterator<T> it = mapLJ.entrySet().iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("pod_");
                    sb2.append((String) entry.getKey());
                    linkedHashMap.put(StringBuilderCache.release(sb2), entry.getValue());
                }
                InterfaceC197421125w interfaceC197421125w2 = anonymousClass1258.LIZ;
                if (interfaceC197421125w2 != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w2)) != null) {
                    c124wLIZJ.LJJLIIIJLJLI(linkedHashMap);
                }
                AnonymousClass1258 anonymousClass12582 = anonymousClass1258;
                ArrayList arrayList = new ArrayList(linkedHashMap.size());
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    InterfaceC197421125w interfaceC197421125w3 = anonymousClass12582.LIZ;
                    if (interfaceC197421125w3 != null && (c197407125iLIZ3 = C197348123b.LIZ(interfaceC197421125w3)) != null) {
                        c197407125iLIZ3.LJJJJJL(entry2.getValue(), (String) entry2.getKey());
                        unit = Unit.INSTANCE;
                    } else {
                        unit = null;
                    }
                    arrayList.add(unit);
                }
                InterfaceC197421125w interfaceC197421125w4 = anonymousClass1258.LIZ;
                if (interfaceC197421125w4 != null && (c197407125iLIZ2 = C197348123b.LIZ(interfaceC197421125w4)) != null) {
                    CGCoreMonitor cGCoreMonitor = c197407125iLIZ2.d;
                    JSONObject jSONObjectLJJJJZI = cGCoreMonitor.a.LJJJJZI();
                    JSONObject jSONObject2 = new JSONObject();
                    if (cGCoreMonitor.g != 0) {
                        try {
                            jSONObject2.put("duration", System.currentTimeMillis() - cGCoreMonitor.g);
                            jSONObjectLJJJJZI.put("enter_queue", cGCoreMonitor.LJFF());
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.g.cl.pro6.mon.cgc", "mopodi", "org/json/JSONException", ProfileManager.VERSION);
                        }
                        LiveTracingMonitor.LIZ("ttlive_cg_pod_info", C197407125i.f4001m, C197407125i.n, jSONObjectLJJJJZI, jSONObject2, new JSONObject());
                    }
                }
                InterfaceC197421125w interfaceC197421125w5 = anonymousClass1258.LIZ;
                if (interfaceC197421125w5 != null && (c197407125iLIZ = C197348123b.LIZ(interfaceC197421125w5)) != null) {
                    c197407125iLIZ.LJJLIIIJLJLI();
                }
            }

            @Override // X.C197412125n, com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
            public final void onSwitchResolution(Integer num, String str) throws JSONException {
                CloudGameFloatViewHelper cloudGameFloatViewHelper = anonymousClass1258.LIZJ;
                KProperty<Object>[] kPropertyArr = CloudGameFloatViewHelper.z;
                cloudGameFloatViewHelper.LJIJJ(num, true);
            }

            @Override // X.C197412125n, com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
            public final void onFirstFrameCancel(int i, String error) {
                boolean z;
                C197407125i c197407125iLIZ;
                Intrinsics.checkNotNullParameter(error, "error");
                C197347123a.LIZLLL("PlayEvent", "onFirstFrameCancel");
                InterfaceC197421125w interfaceC197421125w2 = anonymousClass1258.LIZ;
                if (interfaceC197421125w2 != null && !interfaceC197421125w2.LJJLIIIJL()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean z2 = !z;
                InterfaceC197421125w interfaceC197421125w3 = anonymousClass1258.LIZ;
                if (interfaceC197421125w3 != null && (c197407125iLIZ = C197348123b.LIZ(interfaceC197421125w3)) != null) {
                    c197407125iLIZ.LJJII(i, Boolean.valueOf(z2), error);
                }
                CloudGameLaunchCommon.LJI(anonymousClass1258.LJJJJ, i, error);
            }

            @Override // X.C197412125n, com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
            public final void onInitFail(int i, String str) {
                C19758012Bz c19758012BzLJJJJLI2;
                CGRuntimeProviderDispatcher cGRuntimeProviderDispatcher;
                InterfaceC197468127r interfaceC197468127rLIZIZ;
                cloudGamePlayEventHelper.LJIIL(i, str, InitFailType.ENGINE_INIT);
                InterfaceC197421125w interfaceC197421125w2 = anonymousClass1258.LIZ;
                if (interfaceC197421125w2 != null && (c19758012BzLJJJJLI2 = interfaceC197421125w2.LJJJJLI()) != null && (cGRuntimeProviderDispatcher = c19758012BzLJJJJLI2.LIZJ) != null && (interfaceC197468127rLIZIZ = cGRuntimeProviderDispatcher.LIZIZ()) != null) {
                    interfaceC197468127rLIZIZ.LJJIJIL(i, str);
                }
            }

            @Override // X.C197412125n, com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
            public final void onError(String str, String str2) throws JSONException {
                C124W c124wLIZJ;
                C197407125i c197407125iLIZ;
                String str3;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onError ");
                sb.append(str);
                sb.append(' ');
                sb.append(str2);
                C197347123a.LIZLLL("PlayEvent", StringBuilderCache.release(sb));
                InterfaceC197421125w interfaceC197421125w2 = anonymousClass1258.LIZ;
                if (interfaceC197421125w2 != null && (c197407125iLIZ = C197348123b.LIZ(interfaceC197421125w2)) != null) {
                    if (str == null) {
                        str3 = "";
                    } else {
                        str3 = str;
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    C126Q c126q = c197407125iLIZ.e;
                    c126q.getClass();
                    c126q.a.LJJJ("ttlive_cg_net_status", MapsKt__MapsKt.mapOf(TuplesKt.to("error_code", str3), TuplesKt.to("error_msg", str2)));
                    c126q.LJFF(str3);
                }
                InterfaceC197421125w interfaceC197421125w3 = anonymousClass1258.LIZ;
                if (interfaceC197421125w3 != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w3)) != null) {
                    c124wLIZJ.f.LJ();
                }
                cloudGamePlayEventHelper.LJIILJJIL(new ALambdaS215S1100000_39(anonymousClass1258, str, 26));
            }

            @Override // X.C197412125n, com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
            public final void onPlayFail(int i, String str) {
                boolean z;
                C197407125i c197407125iLIZ;
                C19756012Bf c19756012BfLIZ;
                C124V c124vLIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPlayFail ");
                sb.append(i);
                sb.append(' ');
                sb.append(str);
                C197347123a.LIZLLL("PlayEvent", StringBuilderCache.release(sb));
                InterfaceC197421125w interfaceC197421125w2 = anonymousClass1258.LIZ;
                if (interfaceC197421125w2 != null && (c124vLIZ = C127B.LIZ(interfaceC197421125w2)) != null) {
                    c124vLIZ.LIZJ(LiveCloudGameState.START_FAIL);
                }
                InterfaceC197421125w interfaceC197421125w3 = anonymousClass1258.LIZ;
                if (interfaceC197421125w3 != null && (c19756012BfLIZ = interfaceC197421125w3.LIZ()) != null) {
                    c19756012BfLIZ.E1();
                }
                cloudGamePlayEventHelper.LJIILJJIL(new ALambdaS183S0101000_39(anonymousClass1258, i, 7));
                InterfaceC197421125w interfaceC197421125w4 = anonymousClass1258.LIZ;
                if (interfaceC197421125w4 != null && !interfaceC197421125w4.LJJLIIIJL()) {
                    z = true;
                } else {
                    z = false;
                }
                boolean z2 = !z;
                InterfaceC197421125w interfaceC197421125w5 = anonymousClass1258.LIZ;
                if (interfaceC197421125w5 != null && (c197407125iLIZ = C197348123b.LIZ(interfaceC197421125w5)) != null) {
                    c197407125iLIZ.LJJII(i, Boolean.valueOf(z2), "play_error");
                }
                CloudGameFeedbackHelper cloudGameFeedbackHelper = anonymousClass1258.LJIJI;
                cloudGameFeedbackHelper.o = true;
                cloudGameFeedbackHelper.p = i;
            }

            @Override // X.C197412125n, com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
            public final void onReceiveLoginResult(int i, String str) {
                InterfaceC197421125w interfaceC197421125w2;
                C124W c124wLIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onReceiveLoginResult -> code: ");
                sb.append(i);
                sb.append(", message: ");
                sb.append(str);
                C197347123a.LIZLLL("PlayEvent", StringBuilderCache.release(sb));
                if (i != -7) {
                    if (i == 0 && (interfaceC197421125w2 = anonymousClass1258.LIZ) != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w2)) != null) {
                        c124wLIZJ.h.LIZ.LJL("livesdk_cg_register_login", MapsKt__MapsKt.emptyMap());
                        return;
                    }
                    return;
                }
                InterfaceC197421125w interfaceC197421125w3 = anonymousClass1258.LIZ;
                if (interfaceC197421125w3 == null) {
                    return;
                }
                interfaceC197421125w3.LJJIIZ(new CloudGameCloseReason(CloudGameCloseStatus.SUCCESS.getStatus(), "reject authorization", "", false, true));
            }

            @Override // X.C197412125n, com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
            public final void showShareImageDialog(final String imagePath, boolean z) {
                Context context;
                C124W c124wLIZJ;
                Intrinsics.checkNotNullParameter(imagePath, "imagePath");
                final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
                booleanRef.element = z;
                IHostBusiness hostBusiness = HostProxy.getHostService().getHostBusiness();
                InterfaceC197421125w interfaceC197421125w2 = anonymousClass1258.LIZ;
                if (interfaceC197421125w2 != null) {
                    context = interfaceC197421125w2.context();
                } else {
                    context = null;
                }
                Dialog dialogLJIIJJI = hostBusiness.LJIIJJI(context, C826900WPd.LJIIJ(R.string.__res_0x7f1134fe), "", C826900WPd.LJIIJ(R.string.__res_0x7f1134fd), new ACListenerS63S1200000_39(booleanRef, imagePath, anonymousClass1258, 1), C826900WPd.LJIIJ(R.string.__res_0x7f1134fc), new ACListenerS561S0100000_39(anonymousClass1258, 5));
                if (dialogLJIIJJI != null) {
                    dialogLJIIJJI.setCanceledOnTouchOutside(true);
                    GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_setOnDismissListener(dialogLJIIJJI, new DialogInterface.OnDismissListener() { // from class: com.bytedance.gamecp.cloudgame_impl.helper.CloudGamePlayEventHelper$playerListener$2$1$showShareImageDialog$3$1
                        @Override // android.content.DialogInterface.OnDismissListener
                        public final void onDismiss(DialogInterface dialogInterface) {
                            if (!booleanRef.element) {
                                return;
                            }
                            BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new AnonymousClass1(imagePath, null), 2, null);
                        }

                        @DebugMetadata(c = "com.bytedance.gamecp.cloudgame_impl.helper.CloudGamePlayEventHelper$playerListener$2$1$showShareImageDialog$3$1$1", f = "CloudGamePlayEventHelper.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                        /* renamed from: com.bytedance.gamecp.cloudgame_impl.helper.CloudGamePlayEventHelper$playerListener$2$1$showShareImageDialog$3$1$1, reason: invalid class name */
                        public static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
                            public final /* synthetic */ String $imagePath;
                            public int label;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public AnonymousClass1(String str, Continuation<? super AnonymousClass1> continuation) {
                                super(2, continuation);
                                this.$imagePath = str;
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                                return new AnonymousClass1(this.$imagePath, continuation);
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                                return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
                            }

                            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                            public final Object invokeSuspend(Object obj) {
                                IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                if (this.label == 0) {
                                    ResultKt.throwOnFailure(obj);
                                    try {
                                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(this.$imagePath));
                                    } catch (Exception e) {
                                        CatcherTrace.reportThrowable(e, "c.b.g.cl.h.CloudGamePlayEventHelper$playerListener$2$1$showShareImageDialog$3$1$1", "invokeSuspend", "java/lang/Exception", ProfileManager.VERSION);
                                        C197347123a.LIZLLL("PlayEvent", "delete fail: " + e);
                                    }
                                    return Unit.INSTANCE;
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
                        }
                    });
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show(dialogLJIIJJI);
                }
                InterfaceC197421125w interfaceC197421125w3 = anonymousClass1258.LIZ;
                if (interfaceC197421125w3 != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w3)) != null) {
                    c124wLIZJ.LJL("livesdk_cg_screenshot_window_show", MapsKt__MapsKt.emptyMap());
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:217:0x03fa A[PHI: r9
              0x03fa: PHI (r9v5 java.lang.String) = (r9v2 java.lang.String), (r9v6 java.lang.String) binds: [B:216:0x03f8, B:214:0x03f5] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:219:0x0400 A[PHI: r9
              0x0400: PHI (r9v4 java.lang.String) = (r9v2 java.lang.String), (r9v5 java.lang.String) binds: [B:216:0x03f8, B:218:0x03fe] A[DONT_GENERATE, DONT_INLINE]] */
            /* JADX WARN: Removed duplicated region for block: B:81:0x01a0  */
            @Override // X.C197412125n, com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public void onCommonBizEvent(int r28, java.util.Map<java.lang.String, java.lang.String> r29) {
                /*
                    Method dump skipped, instructions count: 1520
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.bytedance.gamecp.cloudgame_impl.helper.CloudGamePlayEventHelper$playerListener$2$1.onCommonBizEvent(int, java.util.Map):void");
            }

            @Override // X.C197412125n, com.bytedance.android.gamecp.host_api.cloudgame.IXPlayApiForLive.PlayerListener
            public final void onAudioFrame(ByteBuffer byteBuffer, int i, int i2, int i3) {
                C129G c129g;
                InterfaceC197421125w interfaceC197421125w2;
                LiveEnvProvider liveEnvProvider;
                InterfaceC197421125w interfaceC197421125w3;
                LiveEnvProvider liveEnvProvider2;
                String str;
                ILiveMultiLinkService liveMultiLinkService;
                InterfaceC197421125w interfaceC197421125w4 = anonymousClass1258.LIZ;
                if (interfaceC197421125w4 != null && (c129g = (C129G) interfaceC197421125w4.LJJJJIZL(RtcConfigProvider.class)) != null && (interfaceC197421125w2 = c129g.a) != null && (liveEnvProvider = (LiveEnvProvider) interfaceC197421125w2.LJIJ(LiveEnvProvider.class)) != null && liveEnvProvider.LIZJ() && (interfaceC197421125w3 = c129g.a) != null && (liveEnvProvider2 = (LiveEnvProvider) interfaceC197421125w3.LJIJ(LiveEnvProvider.class)) != null && (str = liveEnvProvider2.d) != null && (liveMultiLinkService = HostProxy.getHostService().getLiveService().getLiveMultiLinkService()) != null) {
                    liveMultiLinkService.onAudioData(str, byteBuffer, i, i2, i3, HostProxy.getHostService().getLiveService().isAnchor());
                }
            }
        };
    }

    public static /* bridge */ /* synthetic */ Object invoke$68(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        return (C126M) C197388124p.LIZ(((DynamicConfigHelper) aLambdaS564S0200000_39.l1).c, ((AnonymousClass1258) aLambdaS564S0200000_39.l0).LJJII);
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS564S0200000_39 aLambdaS564S0200000_39) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("pageInfo", (PageInfo) aLambdaS564S0200000_39.l0);
        jSONObject.put("updateReason", (ShowIdUpdateReason) aLambdaS564S0200000_39.l1);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$72(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        Dialog dialog = (Dialog) ((LinkedHashMap) ((CGAlbumSaveProvider) aLambdaS564S0200000_39.l1).c).get((InterfaceC197322122b) aLambdaS564S0200000_39.l0);
        if (dialog != null) {
            C122J.LIZJ(dialog);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$73(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        C197347123a.LIZLLL(((CGLauncherProvider) aLambdaS564S0200000_39.l1).b, "liveAudienceCheck cancel");
        CGInstanceManagerV2.LJFF(((CloudGameStartParam) aLambdaS564S0200000_39.l0).LIZLLL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$77(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        ((C197422125x) aLambdaS564S0200000_39.l0).LIZ();
        CGInstanceManagerV2.LJ();
        ((Function0) aLambdaS564S0200000_39.l1).invoke();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$81(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        ((CForcePopViewManagerTask) aLambdaS564S0200000_39.l1).b.LIZIZ.getLifecycle().removeObserver((AbstractC792370Uvw) aLambdaS564S0200000_39.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$88(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        IAudienceModule iAudienceModule = ((LiveAudienceProxyImpl) aLambdaS564S0200000_39.l1).LIZ;
        final Function1 function1 = (Function1) aLambdaS564S0200000_39.l0;
        iAudienceModule.fetchAudienceList(new AudienceListCallback() { // from class: com.ss.android.ugc.aweme.minigame.merge.bdp.service.live.LiveAudienceProxyImpl$fetchAudienceList$1$1
            @Override // com.bytedance.android.livesdkapi.minigame.AudienceListCallback
            public final void onResult(CurrentRankListResponse result) {
                Intrinsics.checkNotNullParameter(result, "result");
                BdpPool.runOnAsyncIfMain(new ALambdaS576S0200000_51(result, (CurrentRankListResponse) function1, (Function1<? super JSONObject, Unit>) 60));
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$89(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        final LiveAudienceProxyImpl liveAudienceProxyImpl = (LiveAudienceProxyImpl) aLambdaS564S0200000_39.l1;
        IAudienceModule iAudienceModule = liveAudienceProxyImpl.LIZ;
        final Function1 function1 = (Function1) aLambdaS564S0200000_39.l0;
        iAudienceModule.fetchRoomData(new RoomDataCallback() { // from class: X.11Iw
            @Override // com.bytedance.android.livesdkapi.minigame.RoomDataCallback
            public final void onResult(LiveRoomData result) {
                Intrinsics.checkNotNullParameter(result, "result");
                function1.invoke(new SandboxJsonObject(GsonProtectorUtils.toJson(liveAudienceProxyImpl.LIZIZ, result)).toJson());
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS564S0200000_39 aLambdaS564S0200000_39) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.putOpt("resume_func_origin", (ResumeFuncOrigin) aLambdaS564S0200000_39.l1);
        jSONObject.putOpt("page_info", ((PageInfo) aLambdaS564S0200000_39.l0).toString());
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$90(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        MessageClickListener messageClickListener;
        IMessageModule iMessageModule = ((LiveMessageProxyImpl) aLambdaS564S0200000_39.l1).LIZ;
        if (iMessageModule != null && (messageClickListener = iMessageModule.getMessageClickListener()) != null) {
            final JSONObject jSONObject = (JSONObject) aLambdaS564S0200000_39.l0;
            messageClickListener.onMessageClick(new IMessage(jSONObject) { // from class: X.11It
                public final JSONObject a;

                @Override // com.bytedance.android.livesdkapi.minigame.IMessage
                public final String getButtonText() {
                    return this.a.optString("button");
                }

                @Override // com.bytedance.android.livesdkapi.minigame.IMessage
                public final int getMessageSubType() {
                    return this.a.optInt("subtype");
                }

                @Override // com.bytedance.android.livesdkapi.minigame.IMessage
                public final int getMessageType() {
                    return this.a.optInt("type");
                }

                @Override // com.bytedance.android.livesdkapi.minigame.IMessage
                public final Spannable getMessageSpannable() {
                    String strOptString = this.a.optString(MiPushMessage.KEY_CONTENT);
                    Spannable.Factory factory = Spannable.Factory.getInstance();
                    GLiveUIUtil gLiveUIUtil = GLiveUIUtil.INSTANCE;
                    Intrinsics.checkNotNull(strOptString);
                    Spannable spannableNewSpannable = factory.newSpannable(gLiveUIUtil.fromHtml(null, null, strOptString));
                    Intrinsics.checkNotNullExpressionValue(spannableNewSpannable, "newSpannable(...)");
                    return spannableNewSpannable;
                }

                {
                    Intrinsics.checkNotNullParameter(jSONObject, "mJson");
                    this.a = jSONObject;
                }
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        if (((PageInfo) aLambdaS564S0200000_39.l0) == null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        sb.append(' ');
        sb.append(((PageInfo) aLambdaS564S0200000_39.l0) instanceof BcmPageInfo);
        sb.append(' ');
        sb.append((BcmParams) aLambdaS564S0200000_39.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        C19627611jz c19627611jz = (C19627611jz) aLambdaS564S0200000_39.l0;
        if (c19627611jz.LJFF == 1) {
            C19627511jy c19627511jy = (C19627511jy) aLambdaS564S0200000_39.l1;
            Context context = c19627611jz.LIZ;
            String str = c19627611jz.LJ;
            String strValueOf = String.valueOf(c19627611jz.LJII);
            C19627611jz c19627611jz2 = (C19627611jz) aLambdaS564S0200000_39.l0;
            c19627511jy.LJII(context, str, false, strValueOf, c19627611jz2.LIZIZ, c19627611jz2.LIZJ, c19627611jz2.LJFF, c19627611jz2.LJI, c19627611jz2.LJIIIIZZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        C2535109pq c2535109pq = ((C19614011hn) aLambdaS564S0200000_39.l0).LIZIZ;
        if (c2535109pq != null) {
            TitleMiniPlayButtonWidget titleMiniPlayButtonWidget = (TitleMiniPlayButtonWidget) aLambdaS564S0200000_39.l1;
            GamePromoteDetailDialogManager.LIZ.getClass();
            GamePromoteDetailDialogManager.LIZIZ(true);
            if (C19549011Tp.LIZ()) {
                HostProxy.getHostService().getBrowserService().closeWebDialog();
            }
            MiniGamePlayLauncher miniGamePlayLauncher = MiniGamePlayLauncher.LIZ;
            Context context = titleMiniPlayButtonWidget.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            miniGamePlayLauncher.LIZJ(context, c2535109pq);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("not reset pre, bufferBtm: ");
        sb.append((BufferBtm) aLambdaS564S0200000_39.l0);
        sb.append(", resumedPageInfo: ");
        sb.append((PageInfo) aLambdaS564S0200000_39.l1);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        Context context = (Context) aLambdaS564S0200000_39.l0;
        if (GameDetailHybridCardPool.LIZ) {
            GameCPLogger.LIZJ("GameDetailHybridCardPool", "preInitAndLoadOnce failure, hasCreateLynx");
        } else if (!C19650711ni.LIZ.getValue().LIZ()) {
            GameCPLogger.LIZJ("GameDetailHybridCardPool", "preInitAndLoadOnce failure, enableAnnieX = false");
        } else {
            ThreadsKt.thread$default(false, false, null, null, 0, new ALambdaS870S0100000_39(context, 134), 31, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        int i = ((GamePromoteCommonRatingBar) aLambdaS564S0200000_39.l1).c;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Drawable drawable = ContextCompat.getDrawable((Context) aLambdaS564S0200000_39.l0, ((GamePromoteCommonRatingBar) aLambdaS564S0200000_39.l1).e);
        if (drawable != null) {
            int i2 = ((GamePromoteCommonRatingBar) aLambdaS564S0200000_39.l1).c;
            drawable.setBounds(0, 0, i2, i2);
            drawable.draw(canvas);
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        GamePromoteCommonRatingBar gamePromoteCommonRatingBar = (GamePromoteCommonRatingBar) aLambdaS564S0200000_39.l1;
        int i = gamePromoteCommonRatingBar.c;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(((int) gamePromoteCommonRatingBar.b) + i, i, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        Drawable drawable = ContextCompat.getDrawable((Context) aLambdaS564S0200000_39.l0, ((GamePromoteCommonRatingBar) aLambdaS564S0200000_39.l1).d);
        if (drawable != null) {
            int i2 = ((GamePromoteCommonRatingBar) aLambdaS564S0200000_39.l1).c;
            drawable.setBounds(0, 0, i2, i2);
            drawable.draw(canvas);
        }
        return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        try {
            View view = (View) aLambdaS564S0200000_39.l1;
            if (view != null) {
                view.setTag(R.id.jwq, (C19694311uk) aLambdaS564S0200000_39.l0);
            }
        } catch (ArrayIndexOutOfBoundsException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.tr.PageCommonParamManager$setPageParamInView$1", "inv1", "java/lang/ArrayIndexOutOfBoundsException", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "setPageParamInView ArrayIndexOutOfBoundsException";
            }
            GameCPLogger.LIZLLL(e, message);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS564S0200000_39 aLambdaS564S0200000_39) throws JSONException {
        String string;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("page", aLambdaS564S0200000_39.l1.getClass().getName());
        InterfaceC2303931F0a interfaceC2303931F0a = (InterfaceC2303931F0a) aLambdaS564S0200000_39.l0;
        if (interfaceC2303931F0a != null) {
            jSONObject.put("node", interfaceC2303931F0a.toString());
            C1F0T c1f0tLIZIZ = interfaceC2303931F0a.LIZIZ();
            if (c1f0tLIZIZ != null) {
                string = c1f0tLIZIZ.toString();
            } else {
                string = null;
            }
            jSONObject.put("tree", string);
        }
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        if (!((Ref.BooleanRef) aLambdaS564S0200000_39.l0).element) {
            ((ShowCardAnimationActionTask) aLambdaS564S0200000_39.l1).LJ();
            CardAnimationControllerPreView.LJIILLIIL(((ShowCardAnimationActionTask) aLambdaS564S0200000_39.l1).LIZJ.LJIILJJIL, "explain_card_queue_call_show_when_fail", "");
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$52(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        C124W c124wLIZJ;
        ((DesktopHelper) aLambdaS564S0200000_39.l1).a.LJIIJ.LJIILIIL("quit_window", (Bitmap) aLambdaS564S0200000_39.l0, true);
        InterfaceC197421125w interfaceC197421125w = ((DesktopHelper) aLambdaS564S0200000_39.l1).a.LIZ;
        if (interfaceC197421125w != null && (c124wLIZJ = C197349123c.LIZJ(interfaceC197421125w)) != null) {
            c124wLIZJ.LJLJI("quit_window");
            return Unit.INSTANCE;
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$60(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        CloudGameStartParam cloudGameStartParamLJIJJ;
        InterfaceC197421125w interfaceC197421125w = ((AnonymousClass1258) aLambdaS564S0200000_39.l0).LIZ;
        if (interfaceC197421125w != null && (cloudGameStartParamLJIJJ = interfaceC197421125w.LJIJJ()) != null) {
            AnonymousClass1258 anonymousClass1258 = (AnonymousClass1258) aLambdaS564S0200000_39.l0;
            Integer num = (Integer) aLambdaS564S0200000_39.l1;
            InterfaceC197421125w interfaceC197421125w2 = anonymousClass1258.LIZ;
            if (interfaceC197421125w2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("lost_connection_");
                sb.append(num);
                interfaceC197421125w2.LJIIIIZZ(cloudGameStartParamLJIJJ, StringBuilderCache.release(sb), new C12AB());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$61(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        Context context;
        AnonymousClass1258 anonymousClass1258 = (AnonymousClass1258) aLambdaS564S0200000_39.l0;
        CloudGameDialogHelper cloudGameDialogHelper = anonymousClass1258.LJ;
        InterfaceC197421125w interfaceC197421125w = anonymousClass1258.LIZ;
        if (interfaceC197421125w != null) {
            context = interfaceC197421125w.context();
        } else {
            context = null;
        }
        cloudGameDialogHelper.LJIILLIIL(context, new ALambdaS564S0200000_39((AnonymousClass1258) aLambdaS564S0200000_39.l0, (Integer) aLambdaS564S0200000_39.l1, 60));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$62(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        CloudGameStartParam cloudGameStartParamLJIJJ;
        InterfaceC197421125w interfaceC197421125w = ((AnonymousClass1258) aLambdaS564S0200000_39.l0).LIZ;
        if (interfaceC197421125w != null && (cloudGameStartParamLJIJJ = interfaceC197421125w.LJIJJ()) != null) {
            AnonymousClass1258 anonymousClass1258 = (AnonymousClass1258) aLambdaS564S0200000_39.l0;
            Integer num = (Integer) aLambdaS564S0200000_39.l1;
            InterfaceC197421125w interfaceC197421125w2 = anonymousClass1258.LIZ;
            if (interfaceC197421125w2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("eror reson: ");
                sb.append(num);
                interfaceC197421125w2.LJIIIIZZ(cloudGameStartParamLJIJJ, StringBuilderCache.release(sb), new C12AB());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$63(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        Context context;
        AnonymousClass1258 anonymousClass1258 = (AnonymousClass1258) aLambdaS564S0200000_39.l0;
        CloudGameDialogHelper cloudGameDialogHelper = anonymousClass1258.LJ;
        InterfaceC197421125w interfaceC197421125w = anonymousClass1258.LIZ;
        if (interfaceC197421125w != null) {
            context = interfaceC197421125w.context();
        } else {
            context = null;
        }
        cloudGameDialogHelper.LJIJI(context, "64", new ALambdaS564S0200000_39((AnonymousClass1258) aLambdaS564S0200000_39.l0, (Integer) aLambdaS564S0200000_39.l1, 62));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$64(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        CloudGameStartParam cloudGameStartParamLJIJJ;
        InterfaceC197421125w interfaceC197421125w = ((AnonymousClass1258) aLambdaS564S0200000_39.l0).LIZ;
        if (interfaceC197421125w != null && (cloudGameStartParamLJIJJ = interfaceC197421125w.LJIJJ()) != null) {
            AnonymousClass1258 anonymousClass1258 = (AnonymousClass1258) aLambdaS564S0200000_39.l0;
            Integer num = (Integer) aLambdaS564S0200000_39.l1;
            InterfaceC197421125w interfaceC197421125w2 = anonymousClass1258.LIZ;
            if (interfaceC197421125w2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("eror reson: ");
                sb.append(num);
                interfaceC197421125w2.LJIIIIZZ(cloudGameStartParamLJIJJ, StringBuilderCache.release(sb), new C12AB());
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$65(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        Context context;
        AnonymousClass1258 anonymousClass1258 = (AnonymousClass1258) aLambdaS564S0200000_39.l0;
        CloudGameDialogHelper cloudGameDialogHelper = anonymousClass1258.LJ;
        InterfaceC197421125w interfaceC197421125w = anonymousClass1258.LIZ;
        if (interfaceC197421125w != null) {
            context = interfaceC197421125w.context();
        } else {
            context = null;
        }
        cloudGameDialogHelper.LJIJI(context, "17", new ALambdaS564S0200000_39((AnonymousClass1258) aLambdaS564S0200000_39.l0, (Integer) aLambdaS564S0200000_39.l1, 64));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$69(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        IXPlayApiForLive iXPlayApiForLiveLJFF;
        CloudGameFloatViewHelper cloudGameFloatViewHelper = ((AnonymousClass1258) aLambdaS564S0200000_39.l0).LIZJ;
        ALambdaS923S0100000_39 aLambdaS923S0100000_39 = new ALambdaS923S0100000_39((C127N) aLambdaS564S0200000_39.l1, 419);
        cloudGameFloatViewHelper.getClass();
        InterfaceC197421125w interfaceC197421125w = cloudGameFloatViewHelper.a.LIZ;
        if (interfaceC197421125w != null && (iXPlayApiForLiveLJFF = interfaceC197421125w.LJFF()) != null) {
            iXPlayApiForLiveLJFF.isCollected(new C0UXV(cloudGameFloatViewHelper, aLambdaS923S0100000_39));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$71(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        Dialog dialog = (Dialog) ((LinkedHashMap) ((CGAlbumSaveProvider) aLambdaS564S0200000_39.l1).c).get((InterfaceC197322122b) aLambdaS564S0200000_39.l0);
        if (dialog != null) {
            C122J.LIZIZ(dialog);
        }
        ((CGAlbumSaveProvider) aLambdaS564S0200000_39.l1).c.remove((InterfaceC197322122b) aLambdaS564S0200000_39.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$78(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((C19820912a4) aLambdaS564S0200000_39.l1).LIZIZ);
        sb.append(" is ignored before show because of the interceptor: ");
        sb.append(((InterfaceC1271790j5i) aLambdaS564S0200000_39.l0).getId());
        sb.append('.');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$79(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((C19820912a4) aLambdaS564S0200000_39.l1).LIZIZ);
        sb.append(" is ignored because of the interceptor: ");
        sb.append(((InterfaceC1271790j5i) aLambdaS564S0200000_39.l0).getId());
        sb.append('.');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unionData = ");
        sb.append((UnionData) aLambdaS564S0200000_39.l1);
        sb.append(", bufferBtm = ");
        sb.append((BufferBtm) aLambdaS564S0200000_39.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$80(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(((CForcePopViewManagerTask) aLambdaS564S0200000_39.l1).i);
        sb.append(" is ignored because of the interceptor: ");
        sb.append(((InterfaceC19822512aK) aLambdaS564S0200000_39.l0).getId());
        sb.append('.');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$82(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tryCloseShowingPopView success, closer = ");
        sb.append(((CForcePopViewManagerTask) aLambdaS564S0200000_39.l1).i);
        sb.append(", beClosed = ");
        sb.append(((C856290Xbk) aLambdaS564S0200000_39.l0).LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$86(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        IExternalContactSelectPanelService contactSelectPanelService;
        ShareDependService.LIZ.getClass();
        IIMService iIMServiceLJIILLIIL = C1081320e8V.LIZ().LJIILLIIL();
        if (iIMServiceLJIILLIIL != null && (contactSelectPanelService = iIMServiceLJIILLIIL.getContactSelectPanelService()) != null) {
            contactSelectPanelService.enterChooseContactForParentalWithOutGroup((Activity) aLambdaS564S0200000_39.l0, (SharePackage) aLambdaS564S0200000_39.l1, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$87(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        EcgFileItemAdapter ecgFileItemAdapter = (EcgFileItemAdapter) aLambdaS564S0200000_39.l0;
        List<C652702Zu> files = ((BBoxEcgDialog) aLambdaS564S0200000_39.l1).beans;
        ecgFileItemAdapter.getClass();
        Intrinsics.checkNotNullParameter(files, "files");
        ((ArrayList) ecgFileItemAdapter.c).clear();
        ((ArrayList) ecgFileItemAdapter.c).addAll(files);
        ecgFileItemAdapter.notifyDataSetChanged();
        ((BBoxEcgDialog) aLambdaS564S0200000_39.l1).refreshSendButton();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$92(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("prepareSession | next: ");
        sb.append((PlaySessionV3) aLambdaS564S0200000_39.l1);
        sb.append(" | action: ");
        sb.append((InterfaceC20110013fb) aLambdaS564S0200000_39.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$93(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startSession | data : recycleType(");
        sb.append(((PlaySessionManagerV3) aLambdaS564S0200000_39.l1).LJI);
        sb.append(") ; sessionStatus(");
        sb.append(((PlaySessionV3) aLambdaS564S0200000_39.l0).LJIL.ordinal());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$94(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startSession | current : ");
        sb.append((PlaySessionV3) aLambdaS564S0200000_39.l1);
        sb.append(" | action: ");
        sb.append((InterfaceC20108313fK) aLambdaS564S0200000_39.l0);
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        Uri uri = Uri.parse(((C19621911j4) ((InterfaceC19618211iT) aLambdaS564S0200000_39.l0)).LIZIZ);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        HostProxy.getHostService().getBrowserService().registerJsEventSubscriber("new_game_beta_test_survey_submit").observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39((BetaApplySignUpEffect) aLambdaS564S0200000_39.l1, 97), 30));
        HostProxy.getHostService().getActionHandleService().handle(((C19621911j4) ((InterfaceC19618211iT) aLambdaS564S0200000_39.l0)).LIZ, uri);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        C19627511jy c19627511jy = (C19627511jy) aLambdaS564S0200000_39.l1;
        C19627711k0 c19627711k0 = (C19627711k0) aLambdaS564S0200000_39.l0;
        Observable<Pair<Boolean, String>> observableLJI = c19627511jy.LJI(c19627711k0.LIZ, c19627711k0.LJFF, c19627711k0.LIZLLL);
        AConsumerS191S0000000_39 aConsumerS191S0000000_39 = C19613911hm.LIZ;
        observableLJI.compose(new C1631580sS1()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39((C19627511jy) aLambdaS564S0200000_39.l1, (C19627711k0) aLambdaS564S0200000_39.l0, 37), 38), new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(107), 38));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        C19633411kv c19633411kv;
        C19633011kr c19633011kr = (C19633011kr) aLambdaS564S0200000_39.l1;
        InterfaceC19636111lM interfaceC19636111lM = (InterfaceC19636111lM) aLambdaS564S0200000_39.l0;
        try {
            if (c19633011kr.LIZ != null && (c19633411kv = c19633011kr.LIZLLL) != null && !c19633011kr.LJ) {
                Intrinsics.checkNotNull(c19633411kv);
                JSONObject jSONObject = c19633411kv.LJ;
                if (jSONObject != null) {
                    C19619511ig c19619511ig = c19633011kr.LIZ;
                    Intrinsics.checkNotNull(c19619511ig);
                    C19632911kq c19632911kq = new C19632911kq(c19619511ig, ProfileManager.VERSION, null, 4);
                    C19626811jr c19626811jrLIZ = C19632511km.LIZ(c19632911kq, jSONObject);
                    if (c19626811jrLIZ != null) {
                        c19626811jrLIZ.LJI = true;
                    }
                    GameCPLogger.LIZJ("AudienceGameDetailRequest", "获取到缓存数据");
                    interfaceC19636111lM.LJFF(c19632911kq, new Pair(jSONObject, c19626811jrLIZ));
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.pag.roo.GameDetailRequestUtil2$fetchCacheGamePromoteDetailPage1$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0069  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$53(kotlin.jvm.internal.ALambdaS564S0200000_39 r9) {
        /*
            java.lang.Object r7 = r9.l1
            com.bytedance.gamecp.cloudgame_impl.helper.CGTXLoginBusiness r7 = (com.bytedance.gamecp.cloudgame_impl.helper.CGTXLoginBusiness) r7
            java.lang.Object r1 = r9.l0
            com.bytedance.gamecp.cloudgame_impl.api.LoginType r1 = (com.bytedance.gamecp.cloudgame_impl.api.LoginType) r1
            X.1258 r0 = r7.a
            X.125w r0 = r0.LIZ
            if (r0 == 0) goto L63
            android.content.Context r2 = r0.context()
            if (r2 == 0) goto L63
            r7.e = r1
            X.1258 r1 = r7.a
            java.lang.Class<X.125d> r0 = X.C197402125d.class
            X.129V r0 = X.AnonymousClass1263.LIZ(r1, r0)
            X.125d r0 = (X.C197402125d) r0
            if (r0 == 0) goto L69
            com.bytedance.android.gamecp.base.core.service.depend.GameOrientation r0 = r0.e
            int[] r1 = X.C0X51.LIZ
            int r0 = r0.ordinal()
            r1 = r1[r0]
            r0 = 1
            if (r1 == r0) goto L66
            r0 = 2
            if (r1 != r0) goto L69
            java.lang.Boolean r6 = java.lang.Boolean.TRUE
        L34:
            X.1258 r0 = r7.a
            X.125w r0 = r0.LIZ
            if (r0 == 0) goto L4a
            X.124W r0 = X.C197349123c.LIZJ(r0)
            if (r0 == 0) goto L4a
            com.bytedance.gamecp.cloudgame_impl.provider.CloudGameInternalDataProvider r0 = r0.d
            if (r0 == 0) goto L4a
            java.lang.String r4 = r0.LJIJI()
            if (r4 != 0) goto L4c
        L4a:
            java.lang.String r4 = ""
        L4c:
            X.1258 r0 = r7.a
            java.lang.String r3 = r0.LJJII
            com.bytedance.gamecp.cloudgame_impl.api.LoginType r5 = r7.e
            kotlin.jvm.internal.ALambdaS870S0100000_39 r8 = new kotlin.jvm.internal.ALambdaS870S0100000_39
            r0 = 196(0xc4, float:2.75E-43)
            r8.<init>(r7, r0)
            kotlin.jvm.internal.ALambdaS976S0100000_39 r9 = new kotlin.jvm.internal.ALambdaS976S0100000_39
            r0 = 39
            r9.<init>(r7, r0)
            com.bytedance.gamecp.cloudgame_impl.bussiness.txlogin.TxLoginInstance.LJI(r2, r3, r4, r5, r6, r7, r8, r9)
        L63:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L66:
            java.lang.Boolean r6 = java.lang.Boolean.FALSE
            goto L34
        L69:
            r6 = 0
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS564S0200000_39.invoke$53(kotlin.jvm.internal.ALambdaS564S0200000_39):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$57(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        Map map;
        Object obj;
        Object objCreateFailure;
        boolean zBooleanValue;
        C19758012Bz c19758012BzLJJJJLI;
        CGRuntimeContextProvider cGRuntimeContextProvider;
        CloudGameStartParam cloudGameStartParam;
        Object obj2 = ((C125U) aLambdaS564S0200000_39.l1).LIZJ;
        String str = null;
        if (obj2 instanceof Map) {
            map = (Map) obj2;
        } else {
            map = null;
        }
        if (map == null) {
            obj = null;
        } else {
            try {
                obj = map.get("is_downgrade");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.h.CloudGamePlayEventHelper$linkMessageDispatcher$2$1$handle$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        if (obj instanceof Boolean) {
            objCreateFailure = (Boolean) obj;
        } else {
            objCreateFailure = null;
        }
        Result.m1866constructorimpl(objCreateFailure);
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Boolean bool = (Boolean) objCreateFailure;
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        InterfaceC197421125w interfaceC197421125w = ((AnonymousClass1258) aLambdaS564S0200000_39.l0).LIZ;
        if (interfaceC197421125w != null && (c19758012BzLJJJJLI = interfaceC197421125w.LJJJJLI()) != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012BzLJJJJLI.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (cloudGameStartParam = cGRuntimeContextProvider.b) != null) {
            str = cloudGameStartParam.LJIJJLI;
        }
        ((AnonymousClass1258) aLambdaS564S0200000_39.l0).LJIILIIL.LJIIJJI(Boolean.valueOf(zBooleanValue), str);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$74(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        JSONObject data = ((IXPlayApiForLive.PlayerEvent) aLambdaS564S0200000_39.l0).getData();
        if (data != null) {
            CGLynxProvider cGLynxProvider = (CGLynxProvider) aLambdaS564S0200000_39.l1;
            try {
                Object objFromJson = C19776212Iz.LIZJ.fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(data), C197415125q.class);
                Intrinsics.checkNotNullExpressionValue(objFromJson, "fromJson(...)");
                return cGLynxProvider.LJJJJZI((C197415125q) objFromJson);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.g.cl.pro6.CGLynxProvider$onPlayEvent$6", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                C197347123a.LIZ("CGLynxContainerProvider", "EVENT_PERFORMANCE_STATS fail " + data);
                return null;
            }
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$84(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        DidCheckControl didCheckControl = DidCheckControl.LIZ;
        Context context = (Context) aLambdaS564S0200000_39.l1;
        DidCheckControl.LIZIZ = new DidCheckControl.DidControlStatus(context, (IDidCheckControl.DidCheckCallback) aLambdaS564S0200000_39.l0);
        if (didCheckControl.hasDid()) {
            DidCheckControl.LIZ(1);
        } else if (!NetworkUtils.isNetworkAvailable(context)) {
            DidCheckControl.LIZ(2);
        } else if (AppLog.getSwitchToBdtracker()) {
            DidCheckControl.LIZIZ("fetchDid: AppLog.resetAndReInstall");
            com.bytedance.applog.AppLog.resetAndReInstall(2000L, DidCheckControl.LJI);
        } else {
            DidCheckControl.LIZIZ("DeviceRegisterManager.updateDidAndIid");
            DeviceRegisterManager.updateDidAndIid();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$91(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        TraceEventSenderImpl traceEventSenderImpl = (TraceEventSenderImpl) aLambdaS564S0200000_39.l1;
        JSONObject jSONObject = (JSONObject) aLambdaS564S0200000_39.l0;
        traceEventSenderImpl.getClass();
        JSONObject jSONObject2 = new JSONObject();
        C403101ak.LIZ(jSONObject2, "device_id", DeviceRegisterManager.getDeviceId());
        C403101ak.LIZ(jSONObject2, "aid", Integer.valueOf(AppContextManager.INSTANCE.getAppId()));
        C403101ak.LIZ(jSONObject2, "device_platform", "android");
        C403101ak.LIZ(jSONObject2, "device_brand", Build.BRAND);
        C403101ak.LIZ(jSONObject2, "os_version", Build.VERSION.RELEASE);
        JSONObject jSONObject3 = new JSONObject();
        C403101ak.LIZ(jSONObject3, "payload", jSONObject);
        C403101ak.LIZ(jSONObject3, "queryParams", jSONObject2);
        C403101ak.LIZ(new JSONObject(), MiPushMessage.KEY_EXTRA, jSONObject3);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        String str;
        GamePromoteCommentViewModel gamePromoteCommentViewModel;
        GameCpInfo gameCpInfo;
        String str2;
        Room roomLIZJ;
        String str3;
        GamePromoteCommentDetailBarViewHolder gamePromoteCommentDetailBarViewHolder = (GamePromoteCommentDetailBarViewHolder) aLambdaS564S0200000_39.l1;
        FragmentManager fragmentManager = (FragmentManager) aLambdaS564S0200000_39.l0;
        if (fragmentManager != null) {
            if (gamePromoteCommentDetailBarViewHolder.f != null) {
                boolean z = !C0WPS.LIZ();
                C1627510sLS c1627510sLSLJFF = C183P.LJFF(C19617511iM.class);
                if (!(c1627510sLSLJFF instanceof C19617511iM)) {
                    c1627510sLSLJFF = null;
                }
                C19617511iM c19617511iM = (C19617511iM) c1627510sLSLJFF;
                String str4 = "";
                if (!z) {
                    str3 = "";
                } else if (c19617511iM != null && c19617511iM.n) {
                    str3 = ProfileManager.VERSION;
                } else {
                    str3 = "0";
                }
                String str5 = gamePromoteCommentDetailBarViewHolder.g;
                if (str5 != null) {
                    str4 = str5;
                }
                GameDetailTrackV2.LJII("livesdk_game_promote_user_write_comment_botton_click", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("enter_from", str4), TuplesKt.to("identity", "user"), TuplesKt.to("is_fullscreen", str3)), null);
            }
            if (C1921200zz9.LIZ.getValue().booleanValue() && (gamePromoteCommentViewModel = gamePromoteCommentDetailBarViewHolder.f) != null && (gameCpInfo = gamePromoteCommentViewModel.g) != null && (str2 = gameCpInfo.s) != null && (roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ()) != null && roomLIZJ.getIdStr() != null && !HostProxy.getHostService().getLiveService().isAnchor() && !C19545111Sc.LIZIZ(str2)) {
                ToastUtil.LIZIZ(C826900WPd.LJIIJ(R.string.__res_0x7f11983d), 0);
            } else {
                C19616211i9 c19616211i9 = new C19616211i9();
                c19616211i9.LIZ = gamePromoteCommentDetailBarViewHolder.itemView.getContext();
                GamePromoteCommentViewModel gamePromoteCommentViewModel2 = gamePromoteCommentDetailBarViewHolder.f;
                if (gamePromoteCommentViewModel2 != null) {
                    str = gamePromoteCommentViewModel2.h;
                } else {
                    str = null;
                }
                c19616211i9.LIZIZ = str;
                c19616211i9.LIZJ = fragmentManager;
                c19616211i9.LIZLLL = gamePromoteCommentViewModel2;
                c19616211i9.LJ = gamePromoteCommentDetailBarViewHolder.d.getProgress();
                c19616211i9.LJFF = "floating_window";
                CommentRouterHelper.LIZIZ(c19616211i9.LIZ(), null);
            }
        } else {
            gamePromoteCommentDetailBarViewHolder.getClass();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        String strLIZ;
        View view = ((AudienceGameDetailInfoWidgetV6) aLambdaS564S0200000_39.l1).P0;
        if (view != null) {
            GamecpTracker gamecpTracker = GamecpTracker.LIZ;
            GamecpTracker.LIZ.LJIIL(view, GPTrackAction.CLICK, MapsKt__MapsKt.emptyMap(), new HashMap(), false, 0.0f);
        }
        AudienceGameDetailInfoWidgetV6 audienceGameDetailInfoWidgetV6 = (AudienceGameDetailInfoWidgetV6) aLambdaS564S0200000_39.l1;
        String strLIZ2 = ((C963810b4y) aLambdaS564S0200000_39.l0).LIZ();
        audienceGameDetailInfoWidgetV6.getClass();
        if (UtilsKt.LIZIZ(strLIZ2) && !C0WPQ.LIZJ("OfficialSameAccount")) {
            Context context = audienceGameDetailInfoWidgetV6.context;
            Intrinsics.checkNotNullExpressionValue(context, "context");
            Intrinsics.checkNotNull(strLIZ2);
            C19619511ig c19619511ig = (C19619511ig) audienceGameDetailInfoWidgetV6.useConstant(C19634211l3.LIZIZ);
            String string = Uri.parse(Uri.parse(strLIZ2).getQueryParameter("url")).buildUpon().appendQueryParameter(Scene.SCENE_SERVICE, String.valueOf(c19619511ig.LJIIJ)).appendQueryParameter("enter_from", c19619511ig.LIZIZ).build().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            C19626811jr c19626811jr = (C19626811jr) C19622511jA.LIZ(audienceGameDetailInfoWidgetV6, C19634111l2.LIZIZ);
            Uri uri = Uri.parse(strLIZ2);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            Uri.Builder builderBuildUpon = SchemaUtilsKt.removeQueryParameterSafely(uri, "url").buildUpon();
            C19622411j9.LIZ.getClass();
            Uri.Builder builderAppendQueryParameter = builderBuildUpon.appendQueryParameter("detailPageInitialData", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(C19622411j9.LIZ(audienceGameDetailInfoWidgetV6)));
            if (c19626811jr != null) {
                strLIZ = c19626811jr.LJFF;
                if (strLIZ == null) {
                    strLIZ = C1753206n1.LIZ(c19626811jr);
                }
            } else {
                strLIZ = null;
            }
            String string2 = builderAppendQueryParameter.appendQueryParameter("gameDetailCommonParams", strLIZ).appendQueryParameter("url", string).build().toString();
            Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
            C19640611m5.LIZLLL(context, string2, MapsKt__MapsKt.emptyMap());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        Store store = ((C19627511jy) aLambdaS564S0200000_39.l1).c;
        C19674411rX<?> c19674411rXLIZ = C19625411jd.LIZ();
        C19627811k1 c19627811k1 = (C19627811k1) aLambdaS564S0200000_39.l0;
        store.Yk1(c19674411rXLIZ, new C19625211jb(c19627811k1.LIZIZ, c19627811k1.LJFF, c19627811k1.LJI, false, c19627811k1.LJIIIIZZ, c19627811k1.LJII));
        final C19627511jy c19627511jy = (C19627511jy) aLambdaS564S0200000_39.l1;
        final C19627811k1 c19627811k12 = (C19627811k1) aLambdaS564S0200000_39.l0;
        c19627511jy.getClass();
        Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.betadownload.NewBetaDownloadEffect$acquireBetaTestQualification$1
            @Override // io.reactivex.ObservableOnSubscribe
            public final void subscribe(ObservableEmitter<AcquireBetaTestQualificationResponse> emitter) {
                Intrinsics.checkNotNullParameter(emitter, "emitter");
                if (c19627811k12.LJI) {
                    AcquireBetaTestQualificationResponse acquireBetaTestQualificationResponse = new AcquireBetaTestQualificationResponse();
                    acquireBetaTestQualificationResponse.hasTestingQualification = Boolean.TRUE;
                    acquireBetaTestQualificationResponse.activationCode = c19627811k12.LJIIIIZZ;
                    emitter.onNext(acquireBetaTestQualificationResponse);
                    return;
                }
                c19627511jy.d.add(((AudienceGamePromoteDetailApi) C12CK.LIZ().LIZIZ(AudienceGamePromoteDetailApi.class)).acquireBetaTestQualification(((C19619511ig) c19627511jy.useConstant(C19634211l3.LIZIZ)).LIZ, c19627811k12.LIZIZ).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(emitter, (ObservableEmitter<AcquireBetaTestQualificationResponse>) 105), 38), new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(c19627511jy, 106), 38)));
            }
        });
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
        Observable observableFlatMap = observableCreate.flatMap(new AFunctionS471S0100000_39((Function1) new ALambdaS512S0200000_39((C19627511jy) aLambdaS564S0200000_39.l1, (C19627811k1) aLambdaS564S0200000_39.l0, 35), 4));
        AConsumerS191S0000000_39 aConsumerS191S0000000_39 = C19613911hm.LIZ;
        ((C19627511jy) aLambdaS564S0200000_39.l1).d.add(observableFlatMap.compose(new C1631580sS1()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39((C19627811k1) aLambdaS564S0200000_39.l0, (C19627511jy) aLambdaS564S0200000_39.l1, 36), 38), new AConsumerS126S0100000_39((Function1) AFLambdaS397S0000000_39.get$arr$(106), 38)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        C19628111k4 c19628111k4 = (C19628111k4) aLambdaS564S0200000_39.l0;
        if (c19628111k4.LJFF) {
            C19640611m5.LIZLLL(c19628111k4.LIZ, c19628111k4.LIZLLL, ((NewBetaDownloadPcEffect) aLambdaS564S0200000_39.l1).LJFF());
        } else {
            Store store = ((NewBetaDownloadPcEffect) aLambdaS564S0200000_39.l1).c;
            C19674411rX<?> c19674411rXLIZ = C19628811kB.LIZ();
            C19628111k4 c19628111k42 = (C19628111k4) aLambdaS564S0200000_39.l0;
            store.Yk1(c19674411rXLIZ, new C19628611k9(c19628111k42.LIZIZ, c19628111k42.LJ, c19628111k42.LJFF));
            final NewBetaDownloadPcEffect newBetaDownloadPcEffect = (NewBetaDownloadPcEffect) aLambdaS564S0200000_39.l1;
            final C19628111k4 c19628111k43 = (C19628111k4) aLambdaS564S0200000_39.l0;
            newBetaDownloadPcEffect.getClass();
            Observable observableCreate = Observable.create(new ObservableOnSubscribe() { // from class: com.bytedance.android.gamecp.business.gamedetail.component.convertbtn.betadownload.NewBetaDownloadPcEffect$acquireBetaTestQualification$1
                @Override // io.reactivex.ObservableOnSubscribe
                public final void subscribe(ObservableEmitter<AcquireBetaTestQualificationResponse> emitter) {
                    Intrinsics.checkNotNullParameter(emitter, "emitter");
                    if (c19628111k43.LJFF) {
                        AcquireBetaTestQualificationResponse acquireBetaTestQualificationResponse = new AcquireBetaTestQualificationResponse();
                        acquireBetaTestQualificationResponse.hasTestingQualification = Boolean.TRUE;
                        emitter.onNext(acquireBetaTestQualificationResponse);
                    } else {
                        newBetaDownloadPcEffect.d.add(((AudienceGamePromoteDetailApi) C12CK.LIZ().LIZIZ(AudienceGamePromoteDetailApi.class)).acquireBetaTestQualification(((C19619511ig) newBetaDownloadPcEffect.useConstant(C19634211l3.LIZIZ)).LIZ, c19628111k43.LIZIZ).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(emitter, (ObservableEmitter<AcquireBetaTestQualificationResponse>) 109), 36), new AConsumerS126S0100000_39((Function1) new ALambdaS923S0100000_39(newBetaDownloadPcEffect, 110), 36)));
                    }
                }
            });
            Intrinsics.checkNotNullExpressionValue(observableCreate, "create(...)");
            Observable observableFlatMap = observableCreate.flatMap(new AFunctionS471S0100000_39((Function1) new ALambdaS512S0200000_39((NewBetaDownloadPcEffect) aLambdaS564S0200000_39.l1, (C19628111k4) aLambdaS564S0200000_39.l0, 39), 3));
            AConsumerS191S0000000_39 aConsumerS191S0000000_39 = C19613911hm.LIZ;
            ((NewBetaDownloadPcEffect) aLambdaS564S0200000_39.l1).d.add(observableFlatMap.compose(new C1631580sS1()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39((C19628111k4) aLambdaS564S0200000_39.l0, (NewBetaDownloadPcEffect) aLambdaS564S0200000_39.l1, 40), 36), new AConsumerS126S0100000_39((Function1) AFLambdaS395S0000000_37.get$arr$(16), 36)));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        AudienceGameViewModelCompatEffect audienceGameViewModelCompatEffect = (AudienceGameViewModelCompatEffect) aLambdaS564S0200000_39.l1;
        Class clazz = (Class) aLambdaS564S0200000_39.l0;
        audienceGameViewModelCompatEffect.getClass();
        if (!BaseGamePromoteDetailViewModel.class.isAssignableFrom(clazz)) {
            C1EWE.LIZIZ(6, "GamePromoteBaseViewModel", "try to getDataContext which is not GamePromoteBaseViewModel");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get default context for ");
            sb.append(clazz.getName());
            C1EWE.LIZIZ(6, "GamePromoteBaseViewModel", StringBuilderCache.release(sb));
            BaseGamePromoteDetailViewModel baseGamePromoteDetailViewModel = (BaseGamePromoteDetailViewModel) C183P.LIZ(new ALambdaS870S0100000_39(clazz, (Class<Object>) 120)).getFirst();
            Intrinsics.checkNotNull(baseGamePromoteDetailViewModel);
            return baseGamePromoteDetailViewModel;
        }
        BaseGamePromoteDetailViewModel.c.getClass();
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("com.bytedance.android.gamecp.broadcast.gamedetail");
        sb2.append(clazz.getName());
        BaseGamePromoteDetailViewModel baseGamePromoteDetailViewModel2 = (BaseGamePromoteDetailViewModel) C183P.LJ(clazz, StringBuilderCache.release(sb2));
        if (baseGamePromoteDetailViewModel2 != null) {
            return baseGamePromoteDetailViewModel2;
        }
        BaseGamePromoteDetailViewModel baseGamePromoteDetailViewModel3 = (BaseGamePromoteDetailViewModel) C183P.LJ(clazz, clazz);
        if (baseGamePromoteDetailViewModel3 != null) {
            return baseGamePromoteDetailViewModel3;
        }
        BaseGamePromoteDetailViewModel baseGamePromoteDetailViewModel4 = (BaseGamePromoteDetailViewModel) C183P.LIZIZ(audienceGameViewModelCompatEffect.e, null).LIZ(clazz);
        baseGamePromoteDetailViewModel4.share();
        return baseGamePromoteDetailViewModel4;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        CommentDetail commentDetail;
        int i;
        boolean z;
        String str;
        String str2;
        String str3;
        Double dValueOf;
        String str4;
        GameCpInfo gameCpInfo;
        GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV2 = (GamePromoteCommentDetailAdapterV2) aLambdaS564S0200000_39.l1;
        Object tag = ((GamePromoteCommentDetailViewHolder) aLambdaS564S0200000_39.l0).itemView.getTag();
        Long lValueOf = null;
        if ((tag instanceof CommentDetail) && (commentDetail = (CommentDetail) tag) != null) {
            GamePromoteCommentViewModel gamePromoteCommentViewModel = gamePromoteCommentDetailAdapterV2.f5481m;
            if (gamePromoteCommentViewModel != null) {
                i = gamePromoteCommentViewModel.e;
                z = gamePromoteCommentViewModel.f;
            } else {
                i = 0;
                z = false;
            }
            Pair[] pairArr = new Pair[7];
            pairArr[0] = TuplesKt.to("user_id", GameDetailTrackV2.LIZ());
            GamePromoteCommentViewModel gamePromoteCommentViewModel2 = gamePromoteCommentDetailAdapterV2.f5481m;
            if (gamePromoteCommentViewModel2 != null) {
                str = gamePromoteCommentViewModel2.f5385m;
            } else {
                str = null;
            }
            pairArr[1] = TuplesKt.to("room_id", str);
            GamePromoteCommentViewModel gamePromoteCommentViewModel3 = gamePromoteCommentDetailAdapterV2.f5481m;
            if (gamePromoteCommentViewModel3 != null) {
                str2 = gamePromoteCommentViewModel3.h;
            } else {
                str2 = null;
            }
            pairArr[2] = TuplesKt.to("game_id", str2);
            GamePromoteCommentViewModel gamePromoteCommentViewModel4 = gamePromoteCommentDetailAdapterV2.f5481m;
            if (gamePromoteCommentViewModel4 != null && (gameCpInfo = gamePromoteCommentViewModel4.g) != null) {
                str3 = gameCpInfo.b;
            } else {
                str3 = null;
            }
            pairArr[3] = TuplesKt.to("game_name", str3);
            EvaluationInfo evaluationInfo = commentDetail.h;
            if (evaluationInfo != null) {
                dValueOf = Double.valueOf(evaluationInfo.e);
            } else {
                dValueOf = null;
            }
            pairArr[4] = TuplesKt.to("game_rating_from_comment", String.valueOf(dValueOf));
            if (Intrinsics.areEqual(gamePromoteCommentDetailAdapterV2.d, Boolean.TRUE)) {
                str4 = "anchor";
            } else {
                str4 = "user";
            }
            pairArr[5] = TuplesKt.to("identity", str4);
            EvaluationInfo evaluationInfo2 = commentDetail.h;
            if (evaluationInfo2 != null) {
                lValueOf = Long.valueOf(evaluationInfo2.a);
            }
            pairArr[6] = TuplesKt.to("evaluation_id", String.valueOf(lValueOf));
            C19602411fv.LIZIZ(z, i, "livesdk_game_promote_full_comment_explore", MapsKt__MapsKt.mutableMapOf(pairArr), null);
        } else {
            gamePromoteCommentDetailAdapterV2.getClass();
        }
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LIZ.LJIIL(((GamePromoteCommentDetailViewHolder) aLambdaS564S0200000_39.l0).d, GPTrackAction.CLICK, MapsKt__MapsKt.emptyMap(), new HashMap(), false, 0.0f);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        CommentDetail commentDetail;
        int i;
        boolean z;
        String str;
        String str2;
        String str3;
        Double dValueOf;
        String str4;
        Long lValueOf;
        ReplyInfo replyInfo;
        GameCpInfo gameCpInfo;
        GamePromoteCommentDetailAdapterV2 gamePromoteCommentDetailAdapterV2 = (GamePromoteCommentDetailAdapterV2) aLambdaS564S0200000_39.l1;
        Object tag = ((GamePromoteCommentDetailViewHolder) aLambdaS564S0200000_39.l0).itemView.getTag();
        String str5 = null;
        if ((tag instanceof CommentDetail) && (commentDetail = (CommentDetail) tag) != null) {
            GamePromoteCommentViewModel gamePromoteCommentViewModel = gamePromoteCommentDetailAdapterV2.f5481m;
            if (gamePromoteCommentViewModel != null) {
                i = gamePromoteCommentViewModel.e;
                z = gamePromoteCommentViewModel.f;
            } else {
                i = 0;
                z = false;
            }
            Pair[] pairArr = new Pair[8];
            pairArr[0] = TuplesKt.to("user_id", GameDetailTrackV2.LIZ());
            GamePromoteCommentViewModel gamePromoteCommentViewModel2 = gamePromoteCommentDetailAdapterV2.f5481m;
            if (gamePromoteCommentViewModel2 != null) {
                str = gamePromoteCommentViewModel2.f5385m;
            } else {
                str = null;
            }
            pairArr[1] = TuplesKt.to("room_id", str);
            GamePromoteCommentViewModel gamePromoteCommentViewModel3 = gamePromoteCommentDetailAdapterV2.f5481m;
            if (gamePromoteCommentViewModel3 != null) {
                str2 = gamePromoteCommentViewModel3.h;
            } else {
                str2 = null;
            }
            pairArr[2] = TuplesKt.to("game_id", str2);
            GamePromoteCommentViewModel gamePromoteCommentViewModel4 = gamePromoteCommentDetailAdapterV2.f5481m;
            if (gamePromoteCommentViewModel4 != null && (gameCpInfo = gamePromoteCommentViewModel4.g) != null) {
                str3 = gameCpInfo.b;
            } else {
                str3 = null;
            }
            pairArr[3] = TuplesKt.to("game_name", str3);
            EvaluationInfo evaluationInfo = commentDetail.h;
            if (evaluationInfo != null) {
                dValueOf = Double.valueOf(evaluationInfo.e);
            } else {
                dValueOf = null;
            }
            pairArr[4] = TuplesKt.to("game_rating_from_comment", String.valueOf(dValueOf));
            if (Intrinsics.areEqual(gamePromoteCommentDetailAdapterV2.d, Boolean.TRUE)) {
                str4 = "anchor";
            } else {
                str4 = "user";
            }
            pairArr[5] = TuplesKt.to("identity", str4);
            EvaluationInfo evaluationInfo2 = commentDetail.h;
            if (evaluationInfo2 != null) {
                lValueOf = Long.valueOf(evaluationInfo2.a);
            } else {
                lValueOf = null;
            }
            pairArr[6] = TuplesKt.to("evaluation_id", String.valueOf(lValueOf));
            List<ReplyInfo> list = commentDetail.j;
            if (list != null && list.size() > 0 && (replyInfo = list.get(0)) != null) {
                str5 = replyInfo.a;
            }
            pairArr[7] = TuplesKt.to("reply_id", str5);
            C19602411fv.LIZIZ(z, i, "livesdk_game_promote_detail_sub_comment_rating_show", MapsKt__MapsKt.mutableMapOf(pairArr), null);
        } else {
            gamePromoteCommentDetailAdapterV2.getClass();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        InterfaceC1162204Zt<ArrayList<C0AED>> interfaceC1162204ZtCl1;
        InterfaceC1162204Zt<Map<String, C09YQ>> interfaceC1162204ZtDl1;
        Map<String, C09YQ> value;
        ((GameIntroduceCardItem) aLambdaS564S0200000_39.l0).setAutoDownload(((GamePromoteCardWidget) aLambdaS564S0200000_39.l1).d);
        GamePromoteCardWidget gamePromoteCardWidget = (GamePromoteCardWidget) aLambdaS564S0200000_39.l1;
        GameIntroduceCardItem gameIntroduceCardItem = (GameIntroduceCardItem) aLambdaS564S0200000_39.l0;
        gamePromoteCardWidget.getClass();
        if (gameIntroduceCardItem.e == IntroduceCardType.GAME.getType()) {
            C19650511ng c19650511ng = RoomContext.g1;
            String str = gamePromoteCardWidget.e;
            String str2 = gamePromoteCardWidget.f;
            String strName = gamePromoteCardWidget.g.name();
            c19650511ng.getClass();
            RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str, str2, strName);
            ArrayList<C0AED> value2 = null;
            if (roomContextLIZIZ != null && (interfaceC1162204ZtDl1 = roomContextLIZIZ.dl1()) != null && (value = interfaceC1162204ZtDl1.getValue()) != null) {
                value.get(C19698711vS.LIZ(gameIntroduceCardItem));
            }
            RoomContext roomContextLIZIZ2 = C19650511ng.LIZIZ(gamePromoteCardWidget.e, gamePromoteCardWidget.f, gamePromoteCardWidget.g.name());
            if (roomContextLIZIZ2 != null && (interfaceC1162204ZtCl1 = roomContextLIZIZ2.cl1()) != null) {
                value2 = interfaceC1162204ZtCl1.getValue();
            }
            C19650211nd.LIZLLL(gameIntroduceCardItem.z, value2);
        }
        ((GamePromoteCardWidget) aLambdaS564S0200000_39.l1).b.K = SystemClock.elapsedRealtime();
        FMPMonitorTracker.LJIIIZ(SystemClock.elapsedRealtime(), FMPMonitorTracker.LJI, "custom_bind_begin", "custom_bind_duration", true);
        IGamePromoteCard iGamePromoteCardLJI = ((GamePromoteCardWidget) aLambdaS564S0200000_39.l1).LJI();
        if (iGamePromoteCardLJI != null) {
            View view = ((GamePromoteCardWidget) aLambdaS564S0200000_39.l1).getView();
            GameIntroduceCardItem gameIntroduceCardItem2 = (GameIntroduceCardItem) aLambdaS564S0200000_39.l0;
            GamePromoteCardWidget gamePromoteCardWidget2 = (GamePromoteCardWidget) aLambdaS564S0200000_39.l1;
            iGamePromoteCardLJI.LIZLLL(view, gameIntroduceCardItem2, gamePromoteCardWidget2.r, gamePromoteCardWidget2.s);
        }
        ((GamePromoteCardWidget) aLambdaS564S0200000_39.l1).b.L = SystemClock.elapsedRealtime();
        FMPMonitorTracker.LJII(SystemClock.elapsedRealtime(), FMPMonitorTracker.LJI, "custom_bind_begin");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        InterfaceC1162204Zt<ArrayList<C0AED>> interfaceC1162204ZtCl1;
        InterfaceC1162204Zt<Map<String, C09YQ>> interfaceC1162204ZtDl1;
        Map<String, C09YQ> value;
        ((GameIntroduceCardItem) aLambdaS564S0200000_39.l0).setAutoDownload(((GamePromoteCardWidgetV2) aLambdaS564S0200000_39.l1).d);
        GamePromoteCardWidgetV2 gamePromoteCardWidgetV2 = (GamePromoteCardWidgetV2) aLambdaS564S0200000_39.l1;
        GameIntroduceCardItem gameIntroduceCardItem = (GameIntroduceCardItem) aLambdaS564S0200000_39.l0;
        gamePromoteCardWidgetV2.getClass();
        if (gameIntroduceCardItem.e == IntroduceCardType.GAME.getType()) {
            C19650511ng c19650511ng = RoomContext.g1;
            String str = gamePromoteCardWidgetV2.e;
            String str2 = gamePromoteCardWidgetV2.f;
            String strName = gamePromoteCardWidgetV2.g.name();
            c19650511ng.getClass();
            RoomContext roomContextLIZIZ = C19650511ng.LIZIZ(str, str2, strName);
            ArrayList<C0AED> value2 = null;
            if (roomContextLIZIZ != null && (interfaceC1162204ZtDl1 = roomContextLIZIZ.dl1()) != null && (value = interfaceC1162204ZtDl1.getValue()) != null) {
                value.get(C19698711vS.LIZ(gameIntroduceCardItem));
            }
            RoomContext roomContextLIZIZ2 = C19650511ng.LIZIZ(gamePromoteCardWidgetV2.e, gamePromoteCardWidgetV2.f, gamePromoteCardWidgetV2.g.name());
            if (roomContextLIZIZ2 != null && (interfaceC1162204ZtCl1 = roomContextLIZIZ2.cl1()) != null) {
                value2 = interfaceC1162204ZtCl1.getValue();
            }
            C19650211nd.LIZLLL(gameIntroduceCardItem.z, value2);
        }
        ((GamePromoteCardWidgetV2) aLambdaS564S0200000_39.l1).b.K = SystemClock.elapsedRealtime();
        FMPMonitorTracker.LJIIIZ(SystemClock.elapsedRealtime(), FMPMonitorTracker.LJI, "custom_bind_begin", "custom_bind_duration", true);
        IGamePromoteCard iGamePromoteCardLJI = ((GamePromoteCardWidgetV2) aLambdaS564S0200000_39.l1).LJI();
        if (iGamePromoteCardLJI != null) {
            View view = ((GamePromoteCardWidgetV2) aLambdaS564S0200000_39.l1).getView();
            GameIntroduceCardItem gameIntroduceCardItem2 = (GameIntroduceCardItem) aLambdaS564S0200000_39.l0;
            GamePromoteCardWidgetV2 gamePromoteCardWidgetV22 = (GamePromoteCardWidgetV2) aLambdaS564S0200000_39.l1;
            iGamePromoteCardLJI.LIZLLL(view, gameIntroduceCardItem2, gamePromoteCardWidgetV22.o, gamePromoteCardWidgetV22.p);
        }
        ((GamePromoteCardWidgetV2) aLambdaS564S0200000_39.l1).b.L = SystemClock.elapsedRealtime();
        FMPMonitorTracker.LJII(SystemClock.elapsedRealtime(), FMPMonitorTracker.LJI, "custom_bind_begin");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$47(kotlin.jvm.internal.ALambdaS564S0200000_39 r5) {
        /*
            java.lang.Object r0 = r5.l1
            com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView r0 = (com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView) r0
            boolean r0 = r0.LJFF()
            if (r0 == 0) goto L34
            java.lang.Object r3 = r5.l1
            com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView r3 = (com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView) r3
            java.lang.Object r1 = r5.l0
            com.bytedance.android.gamecp.live_impl.animation.CardAnimationEvent r1 = (com.bytedance.android.gamecp.live_impl.animation.CardAnimationEvent) r1
            r3.getClass()
            boolean r0 = r1.LJ
            r2 = 1
            if (r0 == 0) goto L47
            com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem r0 = r1.LJI
            if (r0 == 0) goto L34
            com.bytedance.android.gamecp.common.model.ShowCardResult r1 = r3.LIZ(r0)
            com.bytedance.android.gamecp.common.model.ShowCardResult r0 = com.bytedance.android.gamecp.common.model.ShowCardResult.SUCCESS
            if (r1 != r0) goto L34
            java.lang.Boolean r0 = r3.LJIJ
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L40
            boolean r0 = X.C11TX.LIZ()
            if (r0 != 0) goto L40
        L34:
            java.lang.Object r1 = r5.l0
            com.bytedance.android.gamecp.live_impl.animation.CardAnimationEvent r1 = (com.bytedance.android.gamecp.live_impl.animation.CardAnimationEvent) r1
            com.bytedance.android.gamecp.live_impl.animation.CardAnimationEvent$State r0 = com.bytedance.android.gamecp.live_impl.animation.CardAnimationEvent.State.EVENT_END
            r1.LIZJ(r0)
        L3d:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L40:
            boolean r0 = r3.LJIIIZ()
            if (r0 == 0) goto L47
            goto L34
        L47:
            java.lang.Object r0 = r5.l1
            com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView r0 = (com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView) r0
            java.lang.Object r3 = r5.l0
            com.bytedance.android.gamecp.live_impl.animation.CardAnimationEvent r3 = (com.bytedance.android.gamecp.live_impl.animation.CardAnimationEvent) r3
            boolean r0 = r0.LJII()
            if (r0 == 0) goto L58
            r3.LJIJ = r2
            goto L34
        L58:
            com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem r4 = r3.LJI
            if (r4 == 0) goto L98
            com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView r0 = r3.LIZ
            java.lang.String r1 = r0.LIZ
            java.lang.String r0 = r4.getRoomID()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L98
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "房间信息发生改变,不展示讲解卡："
            r1.append(r0)
            com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView r0 = r3.LIZ
            java.lang.String r0 = r0.LIZ
            r1.append(r0)
            java.lang.String r0 = " and "
            r1.append(r0)
            com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem r0 = r3.LJI
            if (r0 == 0) goto L96
            java.lang.String r0 = r0.getRoomID()
        L87:
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "game-promote"
            com.bytedance.common.utility.Logger.i(r0, r1)
            r3.LJIJI = r2
            goto L34
        L96:
            r0 = 0
            goto L87
        L98:
            java.lang.Object r1 = r5.l0
            com.bytedance.android.gamecp.live_impl.animation.CardAnimationEvent r1 = (com.bytedance.android.gamecp.live_impl.animation.CardAnimationEvent) r1
            java.lang.Object r0 = r5.l1
            com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView r0 = (com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView) r0
            java.util.LinkedList<com.bytedance.android.gamecp.live_impl.animation.CardAnimationEvent> r0 = r0.LJIILIIL
            r0.offerLast(r1)
            java.lang.Object r1 = r5.l0
            com.bytedance.android.gamecp.live_impl.animation.CardAnimationEvent r1 = (com.bytedance.android.gamecp.live_impl.animation.CardAnimationEvent) r1
            com.bytedance.android.gamecp.live_impl.animation.CardAnimationEvent$State r0 = com.bytedance.android.gamecp.live_impl.animation.CardAnimationEvent.State.ENQUEUE
            r1.LIZJ(r0)
            java.lang.Object r0 = r5.l1
            com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView r0 = (com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView) r0
            java.lang.String r2 = "explain_card_queue_enter"
            java.lang.Object r1 = r5.l0
            com.bytedance.android.gamecp.live_impl.animation.CardAnimationEvent r1 = (com.bytedance.android.gamecp.live_impl.animation.CardAnimationEvent) r1
            r0.getClass()
            java.lang.String r0 = ""
            com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView.LJIILLIIL(r1, r2, r0)
            java.lang.Object r0 = r5.l1
            com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView r0 = (com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView) r0
            r0.LJIJJLI()
            goto L3d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS564S0200000_39.invoke$47(kotlin.jvm.internal.ALambdaS564S0200000_39):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$50(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        boolean z;
        MultipartRequestBody multipartRequestBody = (MultipartRequestBody) aLambdaS564S0200000_39.l0;
        MultipartRequestBody.MimePart mimePart = (MultipartRequestBody.MimePart) aLambdaS564S0200000_39.l1;
        String str = mimePart.LIZ;
        String str2 = mimePart.LIZIZ;
        BdpRequestBody bdpRequestBody = mimePart.LIZJ;
        multipartRequestBody.getClass();
        try {
            StringBuilder sb = new StringBuilder(128);
            sb.append("Content-Disposition: form-data; name=\"");
            sb.append(str);
            sb.append("\"");
            String strFileName = bdpRequestBody.fileName();
            if (strFileName != null) {
                sb.append("; filename=\"");
                sb.append(strFileName);
                sb.append("\"");
            }
            if (bdpRequestBody.contentType().length() <= 0) {
                z = false;
            } else {
                z = true;
            }
            if (z) {
                sb.append("\r\nContent-Type: ");
                sb.append(bdpRequestBody.contentType());
            }
            long length = bdpRequestBody.length();
            if (length > 0) {
                sb.append("\r\nContent-Length: ");
                sb.append(length);
            }
            sb.append("\r\nContent-Transfer-Encoding: ");
            sb.append(str2);
            sb.append("\r\n\r\n");
            String string = sb.toString();
            Intrinsics.checkNotNullExpressionValue(string, "headers.toString()");
            Charset charsetForName = Charset.forName("UTF-8");
            Intrinsics.checkNotNullExpressionValue(charsetForName, "forName(...)");
            byte[] bytes = string.getBytes(charsetForName);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            return bytes;
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.app.n.mim.mul28", "buhea", "java/io/IOException", ProfileManager.VERSION);
            throw new RuntimeException("Unable to write multipart header", e);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v9, types: [X.12BY] */
    /* JADX WARN: Type inference failed for: r1v1, types: [X.12Ba, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.12BZ] */
    public static /* bridge */ /* synthetic */ Object invoke$70(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        List<IXPlayApiForLive.IResolutionInfo> listLIZ;
        String name;
        String name2;
        C129J c129j = ((AnonymousClass1258) aLambdaS564S0200000_39.l0).LIZJ.f;
        if (c129j != null) {
            listLIZ = c129j.LIZ();
        } else {
            listLIZ = null;
        }
        String strLJIILL = ((AnonymousClass1258) aLambdaS564S0200000_39.l0).LIZJ.LJIILL();
        int i = 0;
        int i2 = -1;
        if (listLIZ != null) {
            Iterator<IXPlayApiForLive.IResolutionInfo> it = listLIZ.iterator();
            int i3 = 0;
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                IXPlayApiForLive.IResolutionInfo next = it.next();
                if (next != null) {
                    name2 = next.getName();
                } else {
                    name2 = null;
                }
                if (Intrinsics.areEqual(name2, strLJIILL)) {
                    i2 = i3;
                    break;
                }
                i3++;
            }
        }
        ArrayList arrayList = new ArrayList();
        if (listLIZ != null) {
            for (Object obj : listLIZ) {
                int i4 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                IXPlayApiForLive.IResolutionInfo iResolutionInfo = (IXPlayApiForLive.IResolutionInfo) obj;
                ?? r1 = new Object() { // from class: X.12Ba

                    @SerializedName("index")
                    public String LIZ;

                    @SerializedName("name")
                    public String LIZIZ;

                    public final void LIZ(String str) {
                        this.LIZ = str;
                    }

                    public final void LIZIZ(String str) {
                        this.LIZIZ = str;
                    }
                };
                r1.LIZ(String.valueOf(i));
                if (iResolutionInfo == null || (name = iResolutionInfo.getName()) == null) {
                    name = "";
                }
                r1.LIZIZ(name);
                arrayList.add(r1);
                i = i4;
            }
        }
        ?? r3 = new Object() { // from class: X.12BZ

            @SerializedName("index")
            public String LIZ;

            @SerializedName("name")
            public String LIZIZ;

            public final void LIZ(String str) {
                this.LIZ = str;
            }

            public final void LIZIZ(String str) {
                this.LIZIZ = str;
            }
        };
        r3.LIZ(String.valueOf(i2));
        r3.LIZIZ(strLJIILL);
        C128Z c128z = (C128Z) aLambdaS564S0200000_39.l1;
        GetXplayResolutionInfoResultModel getXplayResolutionInfoResultModel = new GetXplayResolutionInfoResultModel();
        getXplayResolutionInfoResultModel.LIZ(GetXplayResolutionInfoResultModel.Code.Success);
        ?? r0 = new Object() { // from class: X.12BY

            @SerializedName("resolutionList")
            public List<C19755512Ba> LIZ;

            @SerializedName("curResolution")
            public C12BZ LIZIZ;

            public final void LIZ(C12BZ c12bz) {
                this.LIZIZ = c12bz;
            }

            public final void LIZIZ(List<C19755512Ba> list) {
                this.LIZ = list;
            }
        };
        r0.LIZIZ(arrayList);
        r0.LIZ(r3);
        getXplayResolutionInfoResultModel.LIZIZ(r0);
        c128z.finishWithResult(getXplayResolutionInfoResultModel);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$75(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        CGRuntimeContextProvider cGRuntimeContextProvider;
        C124V c124vLJJJLIIL;
        C126I c126i;
        View view;
        ViewParent parent;
        ViewGroup viewGroup;
        IXPlayApiForLive iXPlayApiForLive = (IXPlayApiForLive) aLambdaS564S0200000_39.l0;
        View view2 = null;
        if (iXPlayApiForLive != null && (view = iXPlayApiForLive.getView()) != null && (parent = view.getParent()) != null) {
            IXPlayApiForLive iXPlayApiForLive2 = (IXPlayApiForLive) aLambdaS564S0200000_39.l0;
            if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, iXPlayApiForLive2.getView());
            }
        }
        ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
        AnonymousClass1258 anonymousClass1258LJJJLIIL = ((CGRuntimeProvider) aLambdaS564S0200000_39.l1).LJJJLIIL();
        if (anonymousClass1258LJJJLIIL != null && (c126i = anonymousClass1258LJJJLIIL.LJIIIIZZ) != null) {
            IXPlayApiForLive iXPlayApiForLive3 = (IXPlayApiForLive) aLambdaS564S0200000_39.l0;
            if (iXPlayApiForLive3 != null) {
                view2 = iXPlayApiForLive3.getView();
            }
            if (view2 != null) {
                c126i.LJIIJ();
                c126i.e = view2;
                GameViewContainer gameViewContainerLJIIJJI = c126i.LJIIJJI(ViewContainerType.GAME_PLAYER);
                if (gameViewContainerLJIIJJI != null) {
                    gameViewContainerLJIIJJI.addView(view2, 0, layoutParams);
                }
            }
        }
        IXPlayApiForLive iXPlayApiForLive4 = (IXPlayApiForLive) aLambdaS564S0200000_39.l0;
        if (iXPlayApiForLive4 != null) {
            iXPlayApiForLive4.play();
        }
        C19758012Bz c19758012Bz = ((CGRuntimeProvider) aLambdaS564S0200000_39.l1).a;
        if (c19758012Bz != null && (cGRuntimeContextProvider = (CGRuntimeContextProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeContextProvider.class))) != null && (c124vLJJJLIIL = cGRuntimeContextProvider.LJJJLIIL()) != null) {
            c124vLJJJLIIL.LIZJ(LiveCloudGameState.START);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        Long roomId;
        String str;
        String string;
        String strOptString;
        String str2 = "";
        JSONObject jSONObject = null;
        C19619511ig c19619511ig = (C19619511ig) ((BetaApplyDownloadEffect) aLambdaS564S0200000_39.l1).c.bl1(C19634211l3.LIZIZ, null);
        String str3 = c19619511ig.LJJLIIIJILLIZJL;
        try {
            if (TextUtils.isEmpty(str3) && !TextUtils.isEmpty(c19619511ig.LJI)) {
                String str4 = c19619511ig.LJI;
                if (str4 != null) {
                    jSONObject = new JSONObject(str4);
                }
                if (jSONObject == null || (strOptString = jSONObject.optString("dygame_track_context")) == null) {
                    strOptString = "";
                }
                String strOptString2 = new JSONObject(strOptString).optString("promote_scene_sub", "");
                Intrinsics.checkNotNullExpressionValue(strOptString2, "optString(...)");
                str3 = strOptString2;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.bu.gam2.com3.bet.do.bet1", "gcomp", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        int i = c19619511ig.LJIIJ;
        long jLongValue = 0;
        if (i != 0) {
            if (i == 1) {
                jLongValue = AudienceOrderEffect.Companion.LJIIJJI(c19619511ig.LJIIL);
            }
        } else {
            Long lValueOf = Long.valueOf(AudienceOrderEffect.Companion.LJIIJJI(c19619511ig.LJ));
            if (lValueOf.longValue() != 0) {
                jLongValue = lValueOf.longValue();
            } else {
                Room roomLIZJ = HostProxy.getHostService().getLiveService().LIZJ();
                if (roomLIZJ != null && (roomId = roomLIZJ.getRoomId()) != null) {
                    jLongValue = roomId.longValue();
                }
            }
        }
        linkedHashMap.put("content_id", String.valueOf(jLongValue));
        String str5 = c19619511ig.LIZ;
        if (str5 == null) {
            str5 = "";
        }
        linkedHashMap.put("game_id", str5);
        linkedHashMap.put(Scene.SCENE_SERVICE, String.valueOf(c19619511ig.LJIIJ));
        if (c19619511ig.LJIIJJI.length() > 0) {
            str = c19619511ig.LJIIJJI;
        } else {
            String str6 = c19619511ig.LIZLLL;
            if (str6 == null || str6.length() <= 0) {
                str = "";
            } else {
                str = c19619511ig.LIZLLL;
            }
        }
        linkedHashMap.put("author_id", str);
        linkedHashMap.put("start_time", String.valueOf(System.currentTimeMillis() / 1000));
        String str7 = c19619511ig.LJ;
        if (str7 == null) {
            str7 = "";
        }
        linkedHashMap.put("room_id", str7);
        String str8 = c19619511ig.LJIIL;
        if (str8 == null) {
            str8 = "";
        }
        linkedHashMap.put("video_id", str8);
        String str9 = c19619511ig.LJJLIL;
        if (str9 == null) {
            str9 = "";
        }
        linkedHashMap.put("game_name", str9);
        String str10 = c19619511ig.LJIIIZ;
        if (str10 == null) {
            str10 = "";
        }
        linkedHashMap.put("start_page", str10);
        String str11 = c19619511ig.LJJIIZ;
        if (str11 == null) {
            str11 = "";
        }
        linkedHashMap.put("promote_instance_id", str11);
        linkedHashMap.put("biz_id", c19619511ig.LJIL);
        linkedHashMap.put("biz_type", String.valueOf(c19619511ig.LJIJJLI));
        Integer num = c19619511ig.LJJII;
        if (num != null && (string = num.toString()) != null) {
            str2 = string;
        }
        linkedHashMap.put("biz_mode", str2);
        linkedHashMap.put("promote_scene_sub", str3);
        linkedHashMap.put("is_auto_download", String.valueOf(((C19621411iz) ((InterfaceC19618211iT) aLambdaS564S0200000_39.l0)).LIZJ));
        C19621411iz c19621411iz = (C19621411iz) ((InterfaceC19618211iT) aLambdaS564S0200000_39.l0);
        C19640611m5.LIZIZ(c19621411iz.LIZ, c19621411iz.LIZIZ, linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        boolean z;
        int iIntValue;
        String str;
        String str2;
        String str3;
        Integer intOrNull;
        boolean z2 = GameDetailPreRequestUtil.LIZ;
        C19619511ig c19619511ig = (C19619511ig) aLambdaS564S0200000_39.l1;
        String strLJ = GameDetailPreRequestUtil.LJ(c19619511ig);
        GameDetailPreRequestTriggerFrom gameDetailPreRequestTriggerFrom = (GameDetailPreRequestTriggerFrom) aLambdaS564S0200000_39.l0;
        GameDetailPreRequestUtil.LJIIIZ("发起网络预请求");
        String str4 = c19619511ig.LJJJJLI;
        if (str4.length() > 0) {
            z = true;
        } else {
            z = false;
        }
        Long longOrNull = null;
        if (z && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str4)) != null) {
            iIntValue = intOrNull.intValue();
        } else {
            iIntValue = 0;
        }
        int i = c19619511ig.LJIIJ;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        str = "";
                    } else {
                        str = "official_saas";
                    }
                } else {
                    str = "official";
                }
            } else {
                str = UGCMonitor.TYPE_VIDEO;
            }
        } else {
            str = "live";
        }
        if (c19619511ig.LJIIJJI.length() > 0) {
            str2 = c19619511ig.LJIIJJI;
        } else {
            String str5 = c19619511ig.LIZLLL;
            if (str5 == null || str5.length() <= 0) {
                str2 = "";
            } else {
                str2 = c19619511ig.LIZLLL;
            }
        }
        Lazy lazy = GameApkMd5Manager.LIZ;
        Pair pairLIZLLL = GameApkMd5Manager.LIZLLL(c19619511ig.LIZ, "GameDetailPreRequestUtil.netRequest");
        if (pairLIZLLL == null || (str3 = (String) pairLIZLLL.getFirst()) == null) {
            str3 = "";
        }
        c19619511ig.LJJLL = str3;
        AudienceGamePromoteDetailApi audienceGamePromoteDetailApi = (AudienceGamePromoteDetailApi) C12CK.LIZ().LIZIZ(AudienceGamePromoteDetailApi.class);
        String str6 = c19619511ig.LIZ;
        String str7 = c19619511ig.LJ;
        String str8 = c19619511ig.LJIIL;
        if (str8 != null) {
            longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str8);
        }
        audienceGamePromoteDetailApi.fetchGamePromoteDetail(str6, str, str2, str7, longOrNull, c19619511ig.LIZIZ, c19619511ig.LJJJJJL, Integer.valueOf(iIntValue), c19619511ig.LJJJJL, null, null, c19619511ig.LJIJJ, Integer.valueOf(c19619511ig.LJIJJLI), c19619511ig.LJIL, c19619511ig.LJJII, null, c19619511ig.LJJIIZ, c19619511ig.LJJJ, ProfileManager.VERSION, ProfileManager.VERSION, str3).map(new AFunctionS471S0100000_39((Function1) new ALambdaS120S1200000_39(c19619511ig, gameDetailPreRequestTriggerFrom, strLJ, 3), 9)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(c19619511ig, gameDetailPreRequestTriggerFrom, 101), 59), new AConsumerS126S0100000_39((Function1) new ALambdaS512S0200000_39(c19619511ig, gameDetailPreRequestTriggerFrom, 102), 59));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:31:0x00f4  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0125  */
    /* JADX WARN: Type inference failed for: r0v28, types: [T, com.bytedance.android.gamecp.common.ui.LiveDialog] */
    /* JADX WARN: Type inference failed for: r3v0, types: [T, android.app.Dialog, com.bytedance.android.gamecp.hybrid_impl.jsb.TeamPlaySingleTitleDialog] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$39(kotlin.jvm.internal.ALambdaS564S0200000_39 r15) {
        /*
            Method dump skipped, instructions count: 409
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS564S0200000_39.invoke$39(kotlin.jvm.internal.ALambdaS564S0200000_39):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$56(ALambdaS564S0200000_39 aLambdaS564S0200000_39) {
        AnonymousClass1268 anonymousClass1268LJJJLL;
        BootConfigResponse bootConfigResponse;
        Object obj;
        Object obj2;
        String str;
        List<Object> list;
        String strLIZ;
        C19758012Bz c19758012BzLJJJJLI;
        CGBootConfigProvider cGBootConfigProvider;
        C19758012Bz c19758012BzLJJJJLI2;
        CGLynxProvider cGLynxProvider;
        final CloudGameFloatViewHelper cloudGameFloatViewHelper = (CloudGameFloatViewHelper) aLambdaS564S0200000_39.l1;
        final Context context = ((InterfaceC197421125w) aLambdaS564S0200000_39.l0).context();
        cloudGameFloatViewHelper.getClass();
        if (context != null) {
            C126C c126cLIZJ = null;
            if (C129D.LIZ.getValue().LIZLLL()) {
                InterfaceC197421125w interfaceC197421125w = cloudGameFloatViewHelper.a.LIZ;
                if (interfaceC197421125w != null && (c19758012BzLJJJJLI2 = interfaceC197421125w.LJJJJLI()) != null && (cGLynxProvider = (CGLynxProvider) c19758012BzLJJJJLI2.LIZ(Reflection.getOrCreateKotlinClass(CGLynxProvider.class))) != null) {
                    anonymousClass1268LJJJLL = cGLynxProvider.LJJJLL();
                } else {
                    anonymousClass1268LJJJLL = null;
                }
            } else {
                anonymousClass1268LJJJLL = cloudGameFloatViewHelper.a.LJIILJJIL.d;
            }
            InterfaceC197421125w interfaceC197421125w2 = cloudGameFloatViewHelper.a.LIZ;
            if (interfaceC197421125w2 != null && (c19758012BzLJJJJLI = interfaceC197421125w2.LJJJJLI()) != null && (cGBootConfigProvider = (CGBootConfigProvider) c19758012BzLJJJJLI.LIZIZ(Reflection.getOrCreateKotlinClass(CGBootConfigProvider.class))) != null) {
                bootConfigResponse = cGBootConfigProvider.b;
            } else {
                bootConfigResponse = null;
            }
            if (anonymousClass1268LJJJLL != null) {
                String value = new SettingKey<String>() { // from class: X.0zzK
                }.getValue();
                Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                String str2 = value;
                Pair[] pairArr = new Pair[5];
                boolean zIsSideBarPageInMain = HostProxy.getHostService().getHostBusiness().isSideBarPageInMain();
                String str3 = ProfileManager.VERSION;
                if (!zIsSideBarPageInMain) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                pairArr[0] = TuplesKt.to("is_left_sidebar_entrance_exist", obj);
                CloudGameStartParam cloudGameStartParam = cloudGameFloatViewHelper.a.LJJJJ;
                if (cloudGameStartParam == null || !Intrinsics.areEqual(cloudGameStartParam.LJJIZ, Boolean.TRUE)) {
                    obj2 = "0";
                } else {
                    obj2 = ProfileManager.VERSION;
                }
                pairArr[1] = TuplesKt.to("is_sidebar_guide_shown", obj2);
                CloudGameStartParam cloudGameStartParam2 = cloudGameFloatViewHelper.a.LJJJJ;
                String str4 = "";
                if (cloudGameStartParam2 == null || (str = cloudGameStartParam2.LJJJJ) == null) {
                    str = "";
                }
                pairArr[2] = TuplesKt.to("target_panel_tab", str);
                if (bootConfigResponse == null || !bootConfigResponse.f7529t) {
                    str3 = "0";
                }
                pairArr[3] = TuplesKt.to("have_new_gift", str3);
                if (bootConfigResponse != null && (list = bootConfigResponse.u) != null && (strLIZ = C1753206n1.LIZ(list)) != null) {
                    str4 = strLIZ;
                }
                pairArr[4] = TuplesKt.to("welfare_reminder", str4);
                c126cLIZJ = anonymousClass1268LJJJLL.LIZJ(context, new C126B(str2, null, false, MapsKt__MapsKt.mapOf(pairArr), null, null, null, true, null, false, true, false, null, 7030), new InterfaceC197516129n() { // from class: com.bytedance.gamecp.cloudgame_impl.helper.CloudGameFloatViewHelper$preloadFloatLynxView$1
                    @Override // X.InterfaceC197516129n
                    public final String getTag() {
                        return null;
                    }

                    @Override // X.InterfaceC197516129n
                    public final void onLoadSuccess() {
                    }

                    @Override // X.InterfaceC197516129n
                    public final void LIZIZ(Integer num, String str5) {
                        FrameLayout frameLayoutRootView;
                        GameOrientation gameOrientation;
                        C197402125d c197402125d;
                        InterfaceC197421125w interfaceC197421125w3 = cloudGameFloatViewHelper.a.LIZ;
                        if (interfaceC197421125w3 != null && (frameLayoutRootView = interfaceC197421125w3.rootView()) != null) {
                            InterfaceC197421125w interfaceC197421125w4 = cloudGameFloatViewHelper.a.LIZ;
                            if (interfaceC197421125w4 != null && (c197402125d = (C197402125d) interfaceC197421125w4.LJIJ(C197402125d.class)) != null) {
                                gameOrientation = c197402125d.b;
                            } else {
                                gameOrientation = null;
                            }
                            CloudGameFloatViewHelper cloudGameFloatViewHelper2 = cloudGameFloatViewHelper;
                            Context context2 = context;
                            if (gameOrientation == null) {
                                gameOrientation = GameOrientation.LANDSCAPE;
                            }
                            cloudGameFloatViewHelper2.q = C126T.LIZ(context2, frameLayoutRootView, gameOrientation, cloudGameFloatViewHelper2.l, new ALambdaS870S0100000_39(cloudGameFloatViewHelper2, 222), new ALambdaS870S0100000_39(cloudGameFloatViewHelper, 223));
                            CloudGameFloatViewHelper cloudGameFloatViewHelper3 = cloudGameFloatViewHelper;
                            C126I c126i = cloudGameFloatViewHelper3.a.LJIIIIZZ;
                            ViewContainerType type = ViewContainerType.DRAGGABLE_VIEW;
                            ICloudGameFloatLayout iCloudGameFloatLayout = cloudGameFloatViewHelper3.q;
                            c126i.getClass();
                            Intrinsics.checkNotNullParameter(type, "type");
                            c126i.d.put(type, iCloudGameFloatLayout);
                        }
                    }
                });
            }
            cloudGameFloatViewHelper.p = c126cLIZJ;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0064  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x006e  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x014d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0150  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0159  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x015c  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$58(kotlin.jvm.internal.ALambdaS564S0200000_39 r12) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS564S0200000_39.invoke$58(kotlin.jvm.internal.ALambdaS564S0200000_39):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:50:0x011a A[Catch: all -> 0x0149, TryCatch #1 {all -> 0x0149, blocks: (B:7:0x0022, B:9:0x002a, B:11:0x002e, B:13:0x0034, B:15:0x003a, B:17:0x0048, B:19:0x004c, B:21:0x0050, B:22:0x0054, B:24:0x005a, B:26:0x0069, B:28:0x006d, B:30:0x0073, B:31:0x009a, B:37:0x00f0, B:40:0x00f7, B:42:0x00fb, B:45:0x0108, B:53:0x0132, B:36:0x00e6, B:32:0x00a8, B:50:0x011a, B:52:0x0124, B:54:0x0143, B:34:0x00cf), top: B:61:0x0022, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$59(kotlin.jvm.internal.ALambdaS564S0200000_39 r14) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS564S0200000_39.invoke$59(kotlin.jvm.internal.ALambdaS564S0200000_39):java.lang.Object");
    }

    /* JADX WARN: Type inference failed for: r0v29, types: [T, java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v48, types: [T, java.lang.String] */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    public static /* bridge */ /* synthetic */ Object invoke$85(ALambdaS564S0200000_39 aLambdaS564S0200000_39) throws Throwable {
        int i;
        InputStream inputStreamIn;
        JSONObject jSONObject;
        TypedInput typedInput;
        ECAIGuideRequestBridgeMethod eCAIGuideRequestBridgeMethod = (ECAIGuideRequestBridgeMethod) aLambdaS564S0200000_39.l1;
        C967880bBX c967880bBX = (C967880bBX) aLambdaS564S0200000_39.l0;
        Call call = (Call) ((LinkedHashMap) eCAIGuideRequestBridgeMethod.b).get(c967880bBX.LIZLLL());
        if (call == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("executeStream call is null, streamSessionId: ");
            sb.append(c967880bBX.LIZLLL());
            C2324781FsX.LIZ("MessageNetImpl", StringBuilderCache.release(sb));
        } else {
            try {
                SsResponse ssResponseExecute = call.execute();
                if (ssResponseExecute != null && (typedInput = (TypedInput) ssResponseExecute.body()) != null) {
                    inputStreamIn = typedInput.in();
                } else {
                    inputStreamIn = null;
                }
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStreamIn));
                Ref.ObjectRef objectRef = new Ref.ObjectRef();
                objectRef.element = bufferedReader.readLine();
                while (true) {
                    T t2 = objectRef.element;
                    if (t2 != 0) {
                        try {
                            if (!Intrinsics.areEqual(t2, "0")) {
                                JSONObject jSONObject2 = new JSONObject();
                                jSONObject2.put("data", objectRef.element);
                                jSONObject2.put("streamSessionId", c967880bBX.LIZLLL());
                                jSONObject2.put("streamLoadType", 1);
                                jSONObject2.put("stage", "inProgress");
                                jSONObject2.put("errorCode", 0);
                                jSONObject2.put("errorMsg", "");
                                eCAIGuideRequestBridgeMethod.sendEvent("ec.ai.guide.requestChunkData", jSONObject2);
                                objectRef.element = bufferedReader.readLine();
                            } else {
                                TypeIntrinsics.asMutableMap(eCAIGuideRequestBridgeMethod.b).remove(c967880bBX.LIZLLL());
                                jSONObject = new JSONObject();
                                break;
                            }
                        } catch (Throwable th) {
                            th = th;
                            try {
                                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.com2.sd.aiguide.js.ECAIGuideRequestBridgeMethod", "executeStream", "java/lang/Throwable", ProfileManager.VERSION);
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append("error: ");
                                sb2.append(th.getMessage());
                                C2324781FsX.LIZ("MessageNetImpl", StringBuilderCache.release(sb2));
                                EnsureManager.ensureNotReachHere(th);
                                i = 1000;
                                try {
                                    String strValueOf = String.valueOf(th.getMessage());
                                    TypeIntrinsics.asMutableMap(eCAIGuideRequestBridgeMethod.b).remove(c967880bBX.LIZLLL());
                                    JSONObject jSONObject3 = new JSONObject();
                                    jSONObject3.put("data", "");
                                    jSONObject3.put("streamSessionId", c967880bBX.LIZLLL());
                                    jSONObject3.put("streamLoadType", 1);
                                    jSONObject3.put("stage", "complete");
                                    jSONObject3.put("msg", strValueOf);
                                    jSONObject3.put("errorCode", 1000);
                                    jSONObject3.put("errorMsg", strValueOf);
                                    eCAIGuideRequestBridgeMethod.sendEvent("ec.ai.guide.requestChunkData", jSONObject3);
                                    return Unit.INSTANCE;
                                } catch (Throwable th2) {
                                    th = th2;
                                    TypeIntrinsics.asMutableMap(eCAIGuideRequestBridgeMethod.b).remove(c967880bBX.LIZLLL());
                                    JSONObject jSONObject4 = new JSONObject();
                                    jSONObject4.put("data", "");
                                    jSONObject4.put("streamSessionId", c967880bBX.LIZLLL());
                                    jSONObject4.put("streamLoadType", 1);
                                    jSONObject4.put("stage", "complete");
                                    jSONObject4.put("msg", "");
                                    jSONObject4.put("errorCode", i);
                                    jSONObject4.put("errorMsg", "");
                                    eCAIGuideRequestBridgeMethod.sendEvent("ec.ai.guide.requestChunkData", jSONObject4);
                                    throw th;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                i = 0;
                            }
                        }
                    } else {
                        TypeIntrinsics.asMutableMap(eCAIGuideRequestBridgeMethod.b).remove(c967880bBX.LIZLLL());
                        jSONObject = new JSONObject();
                        break;
                    }
                }
                jSONObject.put("data", "");
                jSONObject.put("streamSessionId", c967880bBX.LIZLLL());
                jSONObject.put("streamLoadType", 1);
                jSONObject.put("stage", "complete");
                jSONObject.put("msg", "");
                jSONObject.put("errorCode", 0);
                jSONObject.put("errorMsg", "");
                eCAIGuideRequestBridgeMethod.sendEvent("ec.ai.guide.requestChunkData", jSONObject);
            } catch (Throwable th4) {
                th = th4;
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x0248 A[PHI: r13
      0x0248: PHI (r13v2 java.lang.String) = (r13v0 java.lang.String), (r13v3 java.lang.String) binds: [B:115:0x0246, B:113:0x0242] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$31(kotlin.jvm.internal.ALambdaS564S0200000_39 r38) {
        /*
            Method dump skipped, instructions count: 779
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS564S0200000_39.invoke$31(kotlin.jvm.internal.ALambdaS564S0200000_39):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x023f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$67(kotlin.jvm.internal.ALambdaS564S0200000_39 r19) {
        /*
            Method dump skipped, instructions count: 833
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS564S0200000_39.invoke$67(kotlin.jvm.internal.ALambdaS564S0200000_39):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:130:0x02d2  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x02df  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0317  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$83(kotlin.jvm.internal.ALambdaS564S0200000_39 r26) {
        /*
            Method dump skipped, instructions count: 803
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS564S0200000_39.invoke$83(kotlin.jvm.internal.ALambdaS564S0200000_39):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(PageInfo pageInfo, ShowIdUpdateReason showIdUpdateReason, int i) {
        super(0);
        this.$t = i;
        this.l0 = pageInfo;
        this.l1 = showIdUpdateReason;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(Activity activity, SharePackage sharePackage, int i) {
        super(0);
        this.$t = i;
        this.l0 = activity;
        this.l1 = sharePackage;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(C19628111k4 c19628111k4, NewBetaDownloadPcEffect newBetaDownloadPcEffect, int i) {
        super(0);
        this.$t = i;
        this.l0 = c19628111k4;
        this.l1 = newBetaDownloadPcEffect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(IXPlayApiForLive iXPlayApiForLive, CGRuntimeProvider cGRuntimeProvider, int i) {
        super(0);
        this.$t = i;
        this.l0 = iXPlayApiForLive;
        this.l1 = cGRuntimeProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(GameDownloadInfo gameDownloadInfo, C11QV c11qv, int i) {
        super(0);
        this.$t = i;
        this.l0 = gameDownloadInfo;
        this.l1 = c11qv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(AnonymousClass1258 anonymousClass1258, Integer num, int i) {
        super(0);
        this.$t = i;
        this.l0 = anonymousClass1258;
        this.l1 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(PageInfo pageInfo, ResumeFuncOrigin resumeFuncOrigin, int i) {
        super(0);
        this.$t = i;
        this.l0 = pageInfo;
        this.l1 = resumeFuncOrigin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS564S0200000_39(AnonymousClass1258 anonymousClass1258, CloudGamePlayEventHelper cloudGamePlayEventHelper, int i) {
        super(0);
        this.$t = i;
        this.l0 = anonymousClass1258;
        this.l1 = cloudGamePlayEventHelper;
    }
}
