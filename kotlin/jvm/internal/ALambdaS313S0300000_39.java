package kotlin.jvm.internal;

import X.AbstractC197420125v;
import X.AnonymousClass1258;
import X.C0QSS;
import X.C11PW;
import X.C11PX;
import X.C11QV;
import X.C11U6;
import X.C124N;
import X.C124W;
import X.C126C;
import X.C126I;
import X.C126T;
import X.C126U;
import X.C126V;
import X.C12AB;
import X.C12AZ;
import X.C12F1;
import X.C12FB;
import X.C12XM;
import X.C19542011Qx;
import X.C19545211Sd;
import X.C19626811jr;
import X.C19643711ma;
import X.C19644011md;
import X.C19674411rX;
import X.C19687111ta;
import X.C19699311vY;
import X.C19699811vd;
import X.C19704111wK;
import X.C197347123a;
import X.C197348123b;
import X.C197349123c;
import X.C197402125d;
import X.C197407125i;
import X.C197454127d;
import X.C19752912Aa;
import X.C19758012Bz;
import X.C19765312Eu;
import X.C777260UUf;
import X.C847040X4p;
import X.InterfaceC197421125w;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.animation.Animation;
import android.view.animation.ScaleAnimation;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BufferBtm;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseReason;
import com.bytedance.android.gamecp.base.core.service.depend.CloudGameCloseStatus;
import com.bytedance.android.gamecp.base.core.service.depend.GameOrientation;
import com.bytedance.android.gamecp.base.core.service.depend.IGameDownloadListener;
import com.bytedance.android.gamecp.base.core.service.depend.ProgressData;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.business.downloadopt.localinfo.DownloadLocalInfoManager;
import com.bytedance.android.gamecp.business.gamedetail.base.track.GameDetailTrackV2;
import com.bytedance.android.gamecp.business.gamedetail.component.downloadbutton.DownloadButtonAnimation;
import com.bytedance.android.gamecp.business.gamedetail.component.intro.GameDetailIntroItemWidget;
import com.bytedance.android.gamecp.common.track.GamecpTracker;
import com.bytedance.android.gamecp.common.track.TrackRegisterStrategy;
import com.bytedance.android.gamecp.common.track.filter.GPViewFilter;
import com.bytedance.android.gamecp.common.track.model.GPTrackAction;
import com.bytedance.android.gamecp.common.track.model.GPViewTrackData;
import com.bytedance.android.gamecp.common.ui.HSImageView;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.HostProxy;
import com.bytedance.android.gamecp.host_api.model.PushInfo;
import com.bytedance.android.gamecp.host_api.service.depend.GameDownloadInfo;
import com.bytedance.android.gamecp.hybrid_impl.jsb.CreateGameRoomMethod;
import com.bytedance.android.gamecp.live_impl.animation.CardAnimationEvent;
import com.bytedance.android.gamecp_business_impl.service.HostAppServiceImpl;
import com.bytedance.android.gamecp_business_impl.service.anchor.GamePromoteFeedAnchorImpl;
import com.bytedance.android.gamecp_business_impl.service.model.GameCpInnerPushInfo;
import com.bytedance.android.gamecp_business_impl.service.ui.GameCpInnerPushView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.gamecp.cloudgame_impl.float_view.CloudGameDefaultFloatContainer;
import com.bytedance.gamecp.cloudgame_impl.float_view.FloatViewAdsorbState;
import com.bytedance.gamecp.cloudgame_impl.float_view.ICloudGameFloatLayout;
import com.bytedance.gamecp.cloudgame_impl.float_view.LynxFloatContainerAniType;
import com.bytedance.gamecp.cloudgame_impl.helper.CGMapJumpEditorTool;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameFloatViewHelper;
import com.bytedance.gamecp.cloudgame_impl.helper.ViewContainerType;
import com.bytedance.gamecp.cloudgame_impl.jsb.CgXplayFloatViewEventResultModel;
import com.bytedance.gamecp.cloudgame_impl.jsb.FloatViewEventType;
import com.bytedance.gamecp.cloudgame_impl.model.CloudGameStartParam;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGCoreProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGLauncherProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.CGQueueProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.monitor.CGCoreMonitor;
import com.bytedance.gamecp.cloudgame_impl.providerv2.monitor.CGQueueMonitor;
import com.bytedance.gamecp.cloudgame_impl.view.DownloadProgressDialog;
import com.bytedance.ies.sve_list.ListWidget;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.common.UnslidableTaskExecutor;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.unslidablevideo.utils.UnslidableAppUtilsKt;
import com.ss.android.ugc.aweme.feed.quick.uimodule.QUIModuleBusinessScene;
import com.ss.android.ugc.aweme.innerpush.api.model.InnerPushMobParams;
import com.ss.android.ugc.aweme.innerpush.services.InnerPushService;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public class ALambdaS313S0300000_39 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS313S0300000_39(C19545211Sd c19545211Sd, C11QV c11qv, GameDownloadInfo gameDownloadInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = c19545211Sd;
        this.l2 = c11qv;
        this.l1 = gameDownloadInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS313S0300000_39(C19545211Sd c19545211Sd, IGameDownloadListener iGameDownloadListener, C11PW c11pw, int i) {
        super(0);
        this.$t = i;
        this.l0 = c19545211Sd;
        this.l1 = iGameDownloadListener;
        this.l2 = c11pw;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS313S0300000_39(C19545211Sd c19545211Sd, GameDownloadInfo gameDownloadInfo, C11QV c11qv, int i) {
        super(0);
        this.$t = i;
        this.l0 = c19545211Sd;
        this.l1 = gameDownloadInfo;
        this.l2 = c11qv;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS313S0300000_39(C19643711ma c19643711ma, C19644011md c19644011md, CallContext callContext, int i) {
        super(0);
        this.$t = i;
        this.l2 = c19643711ma;
        this.l1 = c19644011md;
        this.l0 = callContext;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS313S0300000_39(C19699811vd c19699811vd, HSImageView hSImageView, ImageView imageView, int i) {
        super(0);
        this.$t = i;
        this.l2 = c19699811vd;
        this.l1 = hSImageView;
        this.l0 = imageView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS313S0300000_39(AnonymousClass1258 anonymousClass1258, C197454127d c197454127d, C126V c126v, int i) {
        super(0);
        this.$t = i;
        this.l0 = anonymousClass1258;
        this.l1 = c197454127d;
        this.l2 = c126v;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS313S0300000_39(C19765312Eu c19765312Eu, C12F1 c12f1, C12FB c12fb, int i) {
        super(0);
        this.$t = i;
        this.l2 = c19765312Eu;
        this.l1 = c12f1;
        this.l0 = c12fb;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS313S0300000_39(View view, GPViewTrackData gPViewTrackData, GPViewFilter gPViewFilter, int i) {
        super(0);
        this.$t = i;
        this.l1 = view;
        this.l0 = gPViewTrackData;
        this.l2 = gPViewFilter;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS313S0300000_39(PageInfo pageInfo, PageInfo pageInfo2, BufferBtm bufferBtm, int i) {
        super(0);
        this.$t = i;
        this.l2 = pageInfo;
        this.l1 = pageInfo2;
        this.l0 = bufferBtm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS313S0300000_39(GameDetailIntroItemWidget gameDetailIntroItemWidget, C19687111ta c19687111ta, C19626811jr c19626811jr, int i) {
        super(0);
        this.$t = i;
        this.l2 = gameDetailIntroItemWidget;
        this.l1 = c19687111ta;
        this.l0 = c19626811jr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS313S0300000_39(GameCpInnerPushInfo gameCpInnerPushInfo, HostAppServiceImpl hostAppServiceImpl, PushInfo pushInfo, int i) {
        super(0);
        this.$t = i;
        this.l0 = gameCpInnerPushInfo;
        this.l2 = hostAppServiceImpl;
        this.l1 = pushInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS313S0300000_39(ListWidget listWidget, C19674411rX c19674411rX, Function1 function1, int i) {
        super(0);
        this.$t = i;
        this.l2 = listWidget;
        this.l1 = c19674411rX;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS313S0300000_39(VideoItemParams videoItemParams, GamePromoteFeedAnchorImpl gamePromoteFeedAnchorImpl, QUIModuleBusinessScene qUIModuleBusinessScene, int i) {
        super(0);
        this.$t = i;
        this.l1 = videoItemParams;
        this.l2 = gamePromoteFeedAnchorImpl;
        this.l0 = qUIModuleBusinessScene;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS313S0300000_39(Ref.BooleanRef booleanRef, CloudGameStartParam cloudGameStartParam, CGQueueProvider cGQueueProvider, int i) {
        super(0);
        this.$t = i;
        this.l1 = booleanRef;
        this.l0 = cloudGameStartParam;
        this.l2 = cGQueueProvider;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS313S0300000_39(Ref.ObjectRef objectRef, Ref.ObjectRef<Dialog> objectRef2, CreateGameRoomMethod createGameRoomMethod, Context context) {
        super(0);
        this.$t = context;
        this.l1 = objectRef;
        this.l2 = objectRef2;
        this.l0 = createGameRoomMethod;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS313S0300000_39 aLambdaS313S0300000_39) {
        ((ListWidget) aLambdaS313S0300000_39.l2).getClass();
        throw null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS313S0300000_39 aLambdaS313S0300000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((PageInfo) aLambdaS313S0300000_39.l1);
        sb.append('\n');
        sb.append("isFirstPage, not set source");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS313S0300000_39 aLambdaS313S0300000_39) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append((PageInfo) aLambdaS313S0300000_39.l1);
        sb.append('\n');
        sb.append("has pre_btm， not set source");
        return StringBuilderCache.release(sb);
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS313S0300000_39 aLambdaS313S0300000_39) {
        ((C19545211Sd) aLambdaS313S0300000_39.l0).LJJZZIII = ((GameDownloadInfo) aLambdaS313S0300000_39.l1).getStatus();
        ((C11QV) aLambdaS313S0300000_39.l2).onUpdate();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS313S0300000_39 aLambdaS313S0300000_39) {
        int i;
        C19542011Qx c19542011Qx = ((C19545211Sd) aLambdaS313S0300000_39.l0).LJLJJLL;
        c19542011Qx.LIZLLL = 0L;
        c19542011Qx.LJ = 0L;
        IGameDownloadListener iGameDownloadListener = (IGameDownloadListener) aLambdaS313S0300000_39.l1;
        C11PW c11pw = (C11PW) aLambdaS313S0300000_39.l2;
        if (c11pw != null) {
            i = c11pw.LJFF;
        } else {
            i = 0;
        }
        iGameDownloadListener.onError(i);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS313S0300000_39 aLambdaS313S0300000_39) {
        View view = (View) aLambdaS313S0300000_39.l1;
        if (view != null) {
            view.setTag(R.id.jwp, (GPViewTrackData) aLambdaS313S0300000_39.l0);
        }
        ((GPViewFilter) aLambdaS313S0300000_39.l2).getClass();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS313S0300000_39 aLambdaS313S0300000_39) {
        ((C19545211Sd) aLambdaS313S0300000_39.l0).LJJZZIII = ((GameDownloadInfo) aLambdaS313S0300000_39.l1).getStatus();
        ((C11QV) aLambdaS313S0300000_39.l2).onCancel();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS313S0300000_39 aLambdaS313S0300000_39) {
        ((C19545211Sd) aLambdaS313S0300000_39.l0).LJJZZIII = ((GameDownloadInfo) aLambdaS313S0300000_39.l1).getStatus();
        ((C11QV) aLambdaS313S0300000_39.l2).LJJI(((GameDownloadInfo) aLambdaS313S0300000_39.l1).getFileName());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS313S0300000_39 aLambdaS313S0300000_39) {
        ((C19545211Sd) aLambdaS313S0300000_39.l0).LJJZZIII = 3;
        ((C11QV) aLambdaS313S0300000_39.l2).LJJI(((GameDownloadInfo) aLambdaS313S0300000_39.l1).getFileName());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS313S0300000_39 aLambdaS313S0300000_39) {
        int i;
        int i2;
        C11PX.LIZ((C19545211Sd) aLambdaS313S0300000_39.l0, (C11PW) aLambdaS313S0300000_39.l2, 5);
        C19542011Qx c19542011Qx = ((C19545211Sd) aLambdaS313S0300000_39.l0).LJLJJLL;
        C11PW c11pw = (C11PW) aLambdaS313S0300000_39.l2;
        if (c11pw != null) {
            i = c11pw.LJFF;
        } else {
            i = 0;
        }
        c19542011Qx.LJFF = i;
        c19542011Qx.LIZLLL = 0L;
        c19542011Qx.LJ = 0L;
        if (c11pw != null) {
            i2 = c11pw.LJFF;
        } else {
            i2 = 0;
        }
        c19542011Qx.LJFF = i2;
        ((IGameDownloadListener) aLambdaS313S0300000_39.l1).onError(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS313S0300000_39 aLambdaS313S0300000_39) {
        String str;
        C11PX.LIZ((C19545211Sd) aLambdaS313S0300000_39.l0, (C11PW) aLambdaS313S0300000_39.l2, 3);
        IGameDownloadListener iGameDownloadListener = (IGameDownloadListener) aLambdaS313S0300000_39.l1;
        C11PW c11pw = (C11PW) aLambdaS313S0300000_39.l2;
        if (c11pw != null) {
            str = c11pw.LJ;
        } else {
            str = null;
        }
        iGameDownloadListener.LJJI(str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS313S0300000_39 aLambdaS313S0300000_39) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window;
        Dialog dialog = (Dialog) ((Ref.ObjectRef) aLambdaS313S0300000_39.l1).element;
        if (dialog != null) {
            dialog.dismiss();
        }
        CreateGameRoomMethod createGameRoomMethod = (CreateGameRoomMethod) aLambdaS313S0300000_39.l2;
        Context context = (Context) aLambdaS313S0300000_39.l0;
        Dialog dialog2 = (Dialog) ((Ref.ObjectRef) aLambdaS313S0300000_39.l1).element;
        if (dialog2 != null && (window = dialog2.getWindow()) != null) {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
        }
        createGameRoomMethod.LJIIIIZZ(context, viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS313S0300000_39 aLambdaS313S0300000_39) {
        try {
            ((C19643711ma) aLambdaS313S0300000_39.l2).LJIILIIL((C19644011md) aLambdaS313S0300000_39.l1, (CallContext) aLambdaS313S0300000_39.l0);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.g.hyb.js.RegisterGamePromoteDownloadMethod$invoke$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS313S0300000_39 aLambdaS313S0300000_39) throws JSONException {
        CGMapJumpEditorTool cGMapJumpEditorTool = (CGMapJumpEditorTool) aLambdaS313S0300000_39.l2;
        Context context = (Context) aLambdaS313S0300000_39.l0;
        String absolutePath = ((File) aLambdaS313S0300000_39.l1).getAbsolutePath();
        Intrinsics.checkNotNullExpressionValue(absolutePath, "getAbsolutePath(...)");
        cGMapJumpEditorTool.LJIL(3, context, absolutePath);
        DownloadProgressDialog downloadProgressDialog = ((CGMapJumpEditorTool) aLambdaS313S0300000_39.l2).j;
        if (downloadProgressDialog != null) {
            downloadProgressDialog.dismiss();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS313S0300000_39 aLambdaS313S0300000_39) throws JSONException {
        C197407125i c197407125iLIZ = C124N.LIZ((CGLauncherProvider) aLambdaS313S0300000_39.l2);
        if (c197407125iLIZ != null) {
            c197407125iLIZ.LJJLIIIJLLLLLLLZ(CGCoreMonitor.LaunchStage.XPLAY_PLUGIN_READY);
        }
        ((CGLauncherProvider) aLambdaS313S0300000_39.l2).LJJJLZIJ((Context) aLambdaS313S0300000_39.l0, (CloudGameStartParam) aLambdaS313S0300000_39.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS313S0300000_39 aLambdaS313S0300000_39) {
        ((C19545211Sd) aLambdaS313S0300000_39.l0).LJJZZIII = ((GameDownloadInfo) aLambdaS313S0300000_39.l1).getStatus();
        C19542011Qx c19542011Qx = ((C19545211Sd) aLambdaS313S0300000_39.l0).LJLJJLL;
        c19542011Qx.LIZLLL = 0L;
        c19542011Qx.LJ = 0L;
        ((C11QV) aLambdaS313S0300000_39.l2).onReady();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS313S0300000_39 aLambdaS313S0300000_39) {
        if (!((Ref.BooleanRef) aLambdaS313S0300000_39.l0).element) {
            Map<Integer, Runnable> map = UnslidableTaskExecutor.LIZ;
            Runnable runnable = (Runnable) aLambdaS313S0300000_39.l2;
            Intrinsics.checkNotNullParameter(runnable, "runnable");
            ((HashMap) UnslidableTaskExecutor.LIZ).remove(Integer.valueOf(UnslidableAppUtilsKt.identityCode(runnable)));
            ((Function0) aLambdaS313S0300000_39.l1).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS313S0300000_39 aLambdaS313S0300000_39) {
        ((C19545211Sd) aLambdaS313S0300000_39.l0).LJJZZIII = ((GameDownloadInfo) aLambdaS313S0300000_39.l1).getStatus();
        C19542011Qx c19542011Qx = ((C19545211Sd) aLambdaS313S0300000_39.l0).LJLJJLL;
        c19542011Qx.LIZLLL = 0L;
        c19542011Qx.LJ = 0L;
        ((C11QV) aLambdaS313S0300000_39.l2).onReady();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS313S0300000_39 aLambdaS313S0300000_39) {
        C19545211Sd c19545211Sd = (C19545211Sd) aLambdaS313S0300000_39.l0;
        c19545211Sd.LJJZZIII = 5;
        C19542011Qx c19542011Qx = c19545211Sd.LJLJJLL;
        c19542011Qx.LIZLLL = 0L;
        c19542011Qx.LJ = 0L;
        c19542011Qx.LJFF = ((GameDownloadInfo) aLambdaS313S0300000_39.l1).getFailStatus();
        ((C11QV) aLambdaS313S0300000_39.l2).onError(0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS313S0300000_39 aLambdaS313S0300000_39) {
        ((C19545211Sd) aLambdaS313S0300000_39.l0).LJJZZIII = ((GameDownloadInfo) aLambdaS313S0300000_39.l1).getStatus();
        C19542011Qx c19542011Qx = ((C19545211Sd) aLambdaS313S0300000_39.l0).LJLJJLL;
        c19542011Qx.LIZLLL = 0L;
        c19542011Qx.LJ = 0L;
        c19542011Qx.LJFF = ((GameDownloadInfo) aLambdaS313S0300000_39.l1).getFailStatus();
        ((C11QV) aLambdaS313S0300000_39.l2).onError(((GameDownloadInfo) aLambdaS313S0300000_39.l1).getFailStatus());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS313S0300000_39 aLambdaS313S0300000_39) {
        long j;
        long j2;
        long j3;
        JSONObject jSONObject;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C11PW c11pw = (C11PW) aLambdaS313S0300000_39.l2;
        long j4 = -1;
        if (c11pw != null) {
            j = c11pw.LIZLLL;
            j2 = c11pw.LJIIIZ;
            j3 = c11pw.LIZJ;
        } else {
            j = -1;
            j2 = -1;
            j3 = -1;
        }
        C19545211Sd c19545211Sd = (C19545211Sd) aLambdaS313S0300000_39.l0;
        if (c11pw != null) {
            jSONObject = c11pw.LJIIJJI;
        } else {
            jSONObject = null;
        }
        ProgressData progressDataLIZLLL = C11U6.LIZLLL(j, j2, j3, c19545211Sd, jSONObject);
        C19542011Qx c19542011Qx = ((C19545211Sd) aLambdaS313S0300000_39.l0).LJLJJLL;
        C11PW c11pw2 = (C11PW) aLambdaS313S0300000_39.l2;
        if (c11pw2 != null) {
            j4 = c11pw2.LJIIIZ;
        }
        c19542011Qx.LIZLLL = j4;
        c19542011Qx.LJ = jCurrentTimeMillis;
        c19542011Qx.LJIIJ = progressDataLIZLLL;
        ((IGameDownloadListener) aLambdaS313S0300000_39.l1).LJJLIIIJJI(progressDataLIZLLL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS313S0300000_39 aLambdaS313S0300000_39) {
        String str;
        JSONObject jSONObjectLIZLLL;
        C11PX.LIZ((C19545211Sd) aLambdaS313S0300000_39.l0, (C11PW) aLambdaS313S0300000_39.l2, 3);
        IGameDownloadListener iGameDownloadListener = (IGameDownloadListener) aLambdaS313S0300000_39.l1;
        C11PW c11pw = (C11PW) aLambdaS313S0300000_39.l2;
        String str2 = null;
        if (c11pw != null) {
            str2 = c11pw.LJ;
        }
        iGameDownloadListener.LJJI(str2);
        DownloadLocalInfoManager downloadLocalInfoManager = DownloadLocalInfoManager.LIZ;
        C11PW c11pw2 = (C11PW) aLambdaS313S0300000_39.l2;
        if (c11pw2 != null && (str = c11pw2.LJIIL) != null && (jSONObjectLIZLLL = DownloadLocalInfoManager.LIZLLL(str)) != null) {
            JSONObject jSONObjectOptJSONObject = jSONObjectLIZLLL.optJSONObject("raw_data");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            String strOptString = jSONObjectOptJSONObject.optString("biz_type", "");
            Intrinsics.checkNotNullExpressionValue(strOptString, "optString(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('#');
            sb.append(strOptString);
            DownloadLocalInfoManager.LJIIIIZZ.edit().putLong(StringBuilderCache.release(sb), System.currentTimeMillis()).apply();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS313S0300000_39 aLambdaS313S0300000_39) {
        long j;
        long j2;
        JSONObject jSONObject;
        long j3;
        long jCurrentTimeMillis = System.currentTimeMillis();
        C11PW c11pw = (C11PW) aLambdaS313S0300000_39.l2;
        long j4 = -1;
        if (c11pw != null) {
            j = c11pw.LIZLLL;
            j2 = c11pw.LJIIIZ;
            j4 = c11pw.LIZJ;
        } else {
            j = -1;
            j2 = -1;
        }
        C19545211Sd c19545211Sd = (C19545211Sd) aLambdaS313S0300000_39.l0;
        if (c11pw != null) {
            jSONObject = c11pw.LJIIJJI;
        } else {
            jSONObject = null;
        }
        ProgressData progressDataLIZLLL = C11U6.LIZLLL(j, j2, j4, c19545211Sd, jSONObject);
        C19542011Qx c19542011Qx = ((C19545211Sd) aLambdaS313S0300000_39.l0).LJLJJLL;
        C11PW c11pw2 = (C11PW) aLambdaS313S0300000_39.l2;
        if (c11pw2 != null) {
            j3 = c11pw2.LJIIIZ;
        } else {
            j3 = 0;
        }
        c19542011Qx.LIZLLL = j3;
        c19542011Qx.LJ = jCurrentTimeMillis;
        c19542011Qx.LJIIJ = progressDataLIZLLL;
        ((IGameDownloadListener) aLambdaS313S0300000_39.l1).LJJLIIIIJ(progressDataLIZLLL);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS313S0300000_39 aLambdaS313S0300000_39) {
        View view;
        DownloadButtonAnimation downloadButtonAnimation = (DownloadButtonAnimation) aLambdaS313S0300000_39.l2;
        if (downloadButtonAnimation.LIZJ != null && (view = downloadButtonAnimation.LIZLLL) != null && view.getVisibility() == 0) {
            DownloadButtonAnimation downloadButtonAnimation2 = (DownloadButtonAnimation) aLambdaS313S0300000_39.l2;
            if (downloadButtonAnimation2.LJ != null && downloadButtonAnimation2.LJFF != null) {
                ObjectAnimator objectAnimator = (ObjectAnimator) aLambdaS313S0300000_39.l0;
                if (objectAnimator != null) {
                    objectAnimator.start();
                }
                View view2 = ((DownloadButtonAnimation) aLambdaS313S0300000_39.l2).LIZJ;
                if (view2 != null) {
                    view2.setAlpha(0.0f);
                }
                View view3 = ((DownloadButtonAnimation) aLambdaS313S0300000_39.l2).LIZJ;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
                TransmitHandler transmitHandler = ((DownloadButtonAnimation) aLambdaS313S0300000_39.l2).LJIILIIL;
                final AnimatorSet animatorSet = (AnimatorSet) aLambdaS313S0300000_39.l1;
                transmitHandler.postDelayed(new Runnable() { // from class: X.0lAu
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        animatorSet.start();
                    }
                }, 500L);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS313S0300000_39 aLambdaS313S0300000_39) {
        C12XM c12xm = GameCpInnerPushView.Companion;
        GameCpInnerPushInfo gameCpInnerPushInfo = (GameCpInnerPushInfo) aLambdaS313S0300000_39.l0;
        c12xm.getClass();
        C12XM.LIZ(gameCpInnerPushInfo);
        Intent intent = new Intent("android.settings.INTERNAL_STORAGE_SETTINGS");
        Activity currentActivity = ((HostAppServiceImpl) aLambdaS313S0300000_39.l2).getCurrentActivity();
        if (currentActivity != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(currentActivity, intent);
        }
        PushInfo pushInfo = (PushInfo) aLambdaS313S0300000_39.l1;
        String str = pushInfo.LJ;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        String str3 = pushInfo.LJFF;
        if (str3 != null) {
            str2 = str3;
        }
        InnerPushService.createIInnerPushServicebyMonsterPlugin(false).logInnerPush(new InnerPushMobParams("click", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("game_id", str), TuplesKt.to("game_name", str2), TuplesKt.to("copy_writing", "clean_cache")), ""), null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS313S0300000_39 aLambdaS313S0300000_39) {
        ViewGroup.LayoutParams layoutParams;
        View view = (View) aLambdaS313S0300000_39.l0;
        FrameLayout.LayoutParams layoutParams2 = null;
        if (view != null) {
            layoutParams = view.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof FrameLayout.LayoutParams) && (layoutParams2 = (FrameLayout.LayoutParams) layoutParams) != null) {
            CloudGameDefaultFloatContainer cloudGameDefaultFloatContainer = (CloudGameDefaultFloatContainer) aLambdaS313S0300000_39.l2;
            GameOrientation gameOrientation = (GameOrientation) aLambdaS313S0300000_39.l1;
            cloudGameDefaultFloatContainer.getClass();
            layoutParams2.topMargin = ICloudGameFloatLayout.LIZIZ(gameOrientation);
            layoutParams2.leftMargin = ((CloudGameDefaultFloatContainer) aLambdaS313S0300000_39.l2).getOffset();
        }
        View view2 = (View) aLambdaS313S0300000_39.l0;
        if (view2 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams2);
        }
        ((CloudGameDefaultFloatContainer) aLambdaS313S0300000_39.l2).setFloatViewAdsorbState(FloatViewAdsorbState.ADSORB_LEFT);
        CloudGameDefaultFloatContainer cloudGameDefaultFloatContainer2 = (CloudGameDefaultFloatContainer) aLambdaS313S0300000_39.l2;
        cloudGameDefaultFloatContainer2.LJ(cloudGameDefaultFloatContainer2.getFloatViewAdsorbState());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS313S0300000_39 aLambdaS313S0300000_39) {
        InterfaceC197421125w interfaceC197421125w;
        AnonymousClass1258 anonymousClass1258LJJJLIIL = ((CGRuntimeProvider) aLambdaS313S0300000_39.l2).LJJJLIIL();
        if (anonymousClass1258LJJJLIIL != null && (interfaceC197421125w = anonymousClass1258LJJJLIIL.LIZ) != null) {
            C197348123b.LIZ(interfaceC197421125w);
        }
        AnonymousClass1258 anonymousClass1258LJJJLIIL2 = ((CGRuntimeProvider) aLambdaS313S0300000_39.l2).LJJJLIIL();
        if (anonymousClass1258LJJJLIIL2 != null) {
            anonymousClass1258LJJJLIIL2.LJJJJI = false;
            Iterator it = ((ArrayList) anonymousClass1258LJJJLIIL2.LIZIZ).iterator();
            while (it.hasNext()) {
                ((AbstractC197420125v) it.next()).LJIIIZ();
            }
        }
        ((CGRuntimeProvider) aLambdaS313S0300000_39.l2).LJJLI(true, ((C12AB) aLambdaS313S0300000_39.l1).LIZIZ);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$33(kotlin.jvm.internal.ALambdaS313S0300000_39 r7) {
        /*
            com.bytedance.ies.ugc.appcontext.AppMonitor r0 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
            android.app.Activity r3 = r0.getCurrentActivity()
            if (r3 == 0) goto L40
            boolean r0 = r3 instanceof androidx.lifecycle.LifecycleOwner
            if (r0 == 0) goto L40
            X.112K r1 = X.C112J.LIZJ
            r0 = r3
            androidx.lifecycle.LifecycleOwner r0 = (androidx.lifecycle.LifecycleOwner) r0
            X.112J r1 = X.C112K.LIZ(r1, r3, r0)
            com.ss.android.ugc.aweme.update.dialog.ui.UpdateDialogTrigger r2 = new com.ss.android.ugc.aweme.update.dialog.ui.UpdateDialogTrigger
            java.lang.Object r0 = r7.l2
            X.12Eu r0 = (X.C19765312Eu) r0
            if (r0 == 0) goto L43
            java.lang.Integer r0 = r0.LJ()
            if (r0 == 0) goto L43
            int r0 = r0.intValue()
            r4 = 1
            if (r0 != r4) goto L43
        L2a:
            java.lang.Object r0 = r7.l1
            X.12F1 r0 = (X.C12F1) r0
            java.lang.String r5 = r0.getSceneId()
            java.lang.Object r6 = r7.l2
            X.12Eu r6 = (X.C19765312Eu) r6
            java.lang.Object r7 = r7.l0
            X.12FB r7 = (X.C12FB) r7
            r2.<init>(r3, r4, r5, r6, r7)
            com.bytedance.ies.popviewmanager.PopViewManager.LJIILIIL(r1, r2)
        L40:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L43:
            r4 = 0
            goto L2a
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS313S0300000_39.invoke$33(kotlin.jvm.internal.ALambdaS313S0300000_39):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS313S0300000_39 aLambdaS313S0300000_39) {
        String str;
        Long lLIZIZ;
        if (((GameDetailIntroItemWidget) aLambdaS313S0300000_39.l2).Oh().getVisibility() == 8) {
            ((GameDetailIntroItemWidget) aLambdaS313S0300000_39.l2).Oh().setVisibility(0);
            C19687111ta c19687111ta = (C19687111ta) aLambdaS313S0300000_39.l1;
            if (c19687111ta != null) {
                ((GameDetailIntroItemWidget) aLambdaS313S0300000_39.l2).Sh(c19687111ta, (C19626811jr) aLambdaS313S0300000_39.l0);
            }
        }
        ((GameDetailIntroItemWidget) aLambdaS313S0300000_39.l2).sendIntent(new C0QSS(Reflection.getOrCreateKotlinClass(((GameDetailIntroItemWidget) aLambdaS313S0300000_39.l2).getClass()).getSimpleName(), 0));
        C19687111ta c19687111ta2 = (C19687111ta) aLambdaS313S0300000_39.l1;
        if (c19687111ta2 != null && (lLIZIZ = c19687111ta2.LIZIZ()) != null && ((int) lLIZIZ.longValue()) == 3) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        GameDetailTrackV2.LJII("livesdk_game_promote_user_promote_detail_more_click", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_active", str)), null);
        GamecpTracker gamecpTracker = GamecpTracker.LIZ;
        GamecpTracker.LIZ.LJIIL(((GameDetailIntroItemWidget) aLambdaS313S0300000_39.l2).Mh(), GPTrackAction.CLICK, MapsKt__MapsKt.emptyMap(), new HashMap(), false, 0.0f);
        GamecpTracker.LJIIZILJ(((GameDetailIntroItemWidget) aLambdaS313S0300000_39.l2).Mh(), "intro_more", MapsKt__MapsKt.emptyMap(), new TrackRegisterStrategy() { // from class: X.11sP
            @Override // com.bytedance.android.gamecp.common.track.TrackRegisterStrategy
            public final int getAutoReportStrategy() {
                return 0;
            }
        }, false, 48);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS313S0300000_39 aLambdaS313S0300000_39) {
        C19699811vd c19699811vd = (C19699811vd) aLambdaS313S0300000_39.l2;
        HSImageView hSImageView = (HSImageView) aLambdaS313S0300000_39.l1;
        CardAnimationEvent cardAnimationEvent = c19699811vd.LIZJ.LJIILJJIL;
        ImageRequest[] imageRequestArr = {ImageRequestBuilder.newBuilderWithSource(Uri.parse("https://lf3-static.bytednsdoc.com/obj/eden-cn/uhkpozpbn/eclive/cart/ec_live_cart_small_card_anim_hide.webp")).build(), ImageRequestBuilder.newBuilderWithSource(Uri.parse("https://lf9-static.bytednsdoc.com/obj/eden-cn/uhkpozpbn/eclive/cart/ec_live_cart_small_card_anim_hide.webp")).build()};
        hSImageView.setVisibility(0);
        hSImageView.setController(null);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArr);
        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(C19704111wK.LIZ(AFLambdaS337S0000000_39.get$arr$(159), new ALambdaS870S0100000_39(c19699811vd, 159), null, AFLambdaS337S0000000_39.get$arr$(BalanceExecutionNormalLow.ID), hSImageView, c19699811vd.LJ, new ALambdaS923S0100000_39(cardAnimationEvent, 347)));
        hSImageView.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
        if (C19699311vY.LIZJ()) {
            final C19699811vd c19699811vd2 = (C19699811vd) aLambdaS313S0300000_39.l2;
            ImageView imageView = (ImageView) aLambdaS313S0300000_39.l0;
            c19699811vd2.getClass();
            ScaleAnimation scaleAnimation = new ScaleAnimation(1.0f, 1.1f, 1.0f, 1.1f, 1, 0.5f, 1, 0.5f);
            c19699811vd2.LJIIIIZZ = scaleAnimation;
            scaleAnimation.setDuration(250L);
            Animation animation = c19699811vd2.LJIIIIZZ;
            if (animation != null) {
                animation.setRepeatCount(1);
            }
            Animation animation2 = c19699811vd2.LJIIIIZZ;
            if (animation2 != null) {
                animation2.setRepeatMode(2);
            }
            Animation animation3 = c19699811vd2.LJIIIIZZ;
            if (animation3 != null) {
                animation3.setStartOffset(200L);
            }
            Animation animation4 = c19699811vd2.LJIIIIZZ;
            if (animation4 != null) {
                animation4.setAnimationListener(new Animation.AnimationListener() { // from class: X.11w0
                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationRepeat(Animation animation5) {
                        Intrinsics.checkNotNullParameter(animation5, "animation");
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationStart(Animation animation5) {
                        Intrinsics.checkNotNullParameter(animation5, "animation");
                    }

                    @Override // android.view.animation.Animation.AnimationListener
                    public final void onAnimationEnd(Animation animation5) {
                        Intrinsics.checkNotNullParameter(animation5, "animation");
                        c19699811vd2.LIZIZ();
                    }
                });
            }
            Animation animation5 = c19699811vd2.LJIIIIZZ;
            if (animation5 != null) {
                imageView.startAnimation(animation5);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS313S0300000_39 aLambdaS313S0300000_39) throws JSONException {
        CGCoreProvider cGCoreProvider;
        ((Ref.BooleanRef) aLambdaS313S0300000_39.l1).element = true;
        C197347123a.LIZLLL("CGQueueProviderV2", "queue banner, click banner");
        C124W c124wLIZ = C197349123c.LIZ(((CloudGameStartParam) aLambdaS313S0300000_39.l0).LIZLLL);
        if (c124wLIZ != null) {
            c124wLIZ.n.LIZ.LJL("livesdk_cg_queue_message_click", MapsKt__MapsKt.emptyMap());
        }
        C197407125i c197407125iLIZ = C124N.LIZ((CGQueueProvider) aLambdaS313S0300000_39.l2);
        if (c197407125iLIZ != null) {
            c197407125iLIZ.LJJJLL(CGQueueMonitor.QueueAction.SUCCESS_QUEUE);
        }
        Context contextLIZIZ = C847040X4p.LIZIZ();
        if (contextLIZIZ == null) {
            contextLIZIZ = HostProxy.getHostService().getHostContext().getAppContext();
        }
        CloudGameStartParam cloudGameStartParam = (CloudGameStartParam) aLambdaS313S0300000_39.l0;
        cloudGameStartParam.getClass();
        cloudGameStartParam.LJJ = "message_aweme_in";
        C124W c124wLIZ2 = C197349123c.LIZ(((CloudGameStartParam) aLambdaS313S0300000_39.l0).LIZLLL);
        if (c124wLIZ2 != null) {
            c124wLIZ2.LJJLIIIJLLLLLLLZ("enter_method", "message_aweme_in");
        }
        C197407125i c197407125iLIZ2 = C124N.LIZ((CGQueueProvider) aLambdaS313S0300000_39.l2);
        if (c197407125iLIZ2 != null) {
            c197407125iLIZ2.LJJJJJL("message_aweme_in", "enter_method");
        }
        C19758012Bz c19758012Bz = ((CGQueueProvider) aLambdaS313S0300000_39.l2).a;
        if (c19758012Bz != null && (cGCoreProvider = (CGCoreProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGCoreProvider.class))) != null) {
            cGCoreProvider.LJJLIIIIJ(contextLIZIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS313S0300000_39 aLambdaS313S0300000_39) {
        ((C19545211Sd) aLambdaS313S0300000_39.l0).LJJZZIII = ((GameDownloadInfo) aLambdaS313S0300000_39.l1).getStatus();
        long jCurrentTimeMillis = System.currentTimeMillis();
        ProgressData progressDataLIZLLL = C11U6.LIZLLL(((GameDownloadInfo) aLambdaS313S0300000_39.l1).getCurrentBytes(), ((GameDownloadInfo) aLambdaS313S0300000_39.l1).getRealCurrentBytes(), ((GameDownloadInfo) aLambdaS313S0300000_39.l1).getTotalBytes(), (C19545211Sd) aLambdaS313S0300000_39.l0, ((GameDownloadInfo) aLambdaS313S0300000_39.l1).getExtra());
        ((C19545211Sd) aLambdaS313S0300000_39.l0).LJLJJLL.LIZLLL = ((GameDownloadInfo) aLambdaS313S0300000_39.l1).getRealCurrentBytes();
        C19542011Qx c19542011Qx = ((C19545211Sd) aLambdaS313S0300000_39.l0).LJLJJLL;
        c19542011Qx.LJ = jCurrentTimeMillis;
        c19542011Qx.LJIIJ = progressDataLIZLLL;
        ((C11QV) aLambdaS313S0300000_39.l2).LJJLIIIJJI(progressDataLIZLLL);
        if (HostProxy.getHostService().getHostContext().isLocalTest()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onProgress - p1:");
            sb.append(progressDataLIZLLL.getProgress());
            sb.append(", p2:");
            sb.append(C11U6.LJI(progressDataLIZLLL));
            GameCPLogger.LIZIZ("GameCenterStrategy", StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01e9  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0200 A[Catch: all -> 0x02e3, TryCatch #4 {all -> 0x02e3, blocks: (B:30:0x0096, B:32:0x00ad, B:34:0x00b1, B:36:0x00b5, B:37:0x00b7, B:39:0x00bd, B:41:0x00d5, B:44:0x00dd, B:45:0x00e7, B:51:0x00ff, B:56:0x010e, B:58:0x0114, B:59:0x0119, B:60:0x011d, B:61:0x0122, B:63:0x0146, B:66:0x014d, B:68:0x015b, B:71:0x0162, B:73:0x0169, B:76:0x0170, B:78:0x018a, B:81:0x0194, B:86:0x01af, B:87:0x01b3, B:91:0x01bc, B:96:0x01c9, B:99:0x01d3, B:101:0x01df, B:106:0x01ea, B:108:0x0200, B:109:0x0207, B:111:0x021c, B:113:0x0222, B:118:0x022d, B:122:0x0237, B:124:0x023e, B:126:0x0244, B:127:0x0248, B:129:0x0253, B:135:0x0261, B:137:0x0268, B:138:0x026c, B:140:0x0277, B:141:0x027b, B:146:0x028e, B:149:0x0295), top: B:189:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0228 A[PHI: r19
      0x0228: PHI (r19v1 com.ss.android.ugc.aweme.feed.model.AwemeRawAd) = 
      (r19v0 com.ss.android.ugc.aweme.feed.model.AwemeRawAd)
      (r19v3 com.ss.android.ugc.aweme.feed.model.AwemeRawAd)
      (r19v3 com.ss.android.ugc.aweme.feed.model.AwemeRawAd)
     binds: [B:110:0x021a, B:112:0x0220, B:114:0x0226] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0236  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x025b  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0260  */
    /* JADX WARN: Removed duplicated region for block: B:137:0x0268 A[Catch: all -> 0x02e3, TryCatch #4 {all -> 0x02e3, blocks: (B:30:0x0096, B:32:0x00ad, B:34:0x00b1, B:36:0x00b5, B:37:0x00b7, B:39:0x00bd, B:41:0x00d5, B:44:0x00dd, B:45:0x00e7, B:51:0x00ff, B:56:0x010e, B:58:0x0114, B:59:0x0119, B:60:0x011d, B:61:0x0122, B:63:0x0146, B:66:0x014d, B:68:0x015b, B:71:0x0162, B:73:0x0169, B:76:0x0170, B:78:0x018a, B:81:0x0194, B:86:0x01af, B:87:0x01b3, B:91:0x01bc, B:96:0x01c9, B:99:0x01d3, B:101:0x01df, B:106:0x01ea, B:108:0x0200, B:109:0x0207, B:111:0x021c, B:113:0x0222, B:118:0x022d, B:122:0x0237, B:124:0x023e, B:126:0x0244, B:127:0x0248, B:129:0x0253, B:135:0x0261, B:137:0x0268, B:138:0x026c, B:140:0x0277, B:141:0x027b, B:146:0x028e, B:149:0x0295), top: B:189:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:140:0x0277 A[Catch: all -> 0x02e3, TryCatch #4 {all -> 0x02e3, blocks: (B:30:0x0096, B:32:0x00ad, B:34:0x00b1, B:36:0x00b5, B:37:0x00b7, B:39:0x00bd, B:41:0x00d5, B:44:0x00dd, B:45:0x00e7, B:51:0x00ff, B:56:0x010e, B:58:0x0114, B:59:0x0119, B:60:0x011d, B:61:0x0122, B:63:0x0146, B:66:0x014d, B:68:0x015b, B:71:0x0162, B:73:0x0169, B:76:0x0170, B:78:0x018a, B:81:0x0194, B:86:0x01af, B:87:0x01b3, B:91:0x01bc, B:96:0x01c9, B:99:0x01d3, B:101:0x01df, B:106:0x01ea, B:108:0x0200, B:109:0x0207, B:111:0x021c, B:113:0x0222, B:118:0x022d, B:122:0x0237, B:124:0x023e, B:126:0x0244, B:127:0x0248, B:129:0x0253, B:135:0x0261, B:137:0x0268, B:138:0x026c, B:140:0x0277, B:141:0x027b, B:146:0x028e, B:149:0x0295), top: B:189:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x028a  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x028b  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x0295 A[Catch: all -> 0x02e3, TRY_ENTER, TryCatch #4 {all -> 0x02e3, blocks: (B:30:0x0096, B:32:0x00ad, B:34:0x00b1, B:36:0x00b5, B:37:0x00b7, B:39:0x00bd, B:41:0x00d5, B:44:0x00dd, B:45:0x00e7, B:51:0x00ff, B:56:0x010e, B:58:0x0114, B:59:0x0119, B:60:0x011d, B:61:0x0122, B:63:0x0146, B:66:0x014d, B:68:0x015b, B:71:0x0162, B:73:0x0169, B:76:0x0170, B:78:0x018a, B:81:0x0194, B:86:0x01af, B:87:0x01b3, B:91:0x01bc, B:96:0x01c9, B:99:0x01d3, B:101:0x01df, B:106:0x01ea, B:108:0x0200, B:109:0x0207, B:111:0x021c, B:113:0x0222, B:118:0x022d, B:122:0x0237, B:124:0x023e, B:126:0x0244, B:127:0x0248, B:129:0x0253, B:135:0x0261, B:137:0x0268, B:138:0x026c, B:140:0x0277, B:141:0x027b, B:146:0x028e, B:149:0x0295), top: B:189:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0300  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0348  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x007f A[Catch: all -> 0x02e5, PHI: r20
      0x007f: PHI (r20v2 org.json.JSONArray) = 
      (r20v0 org.json.JSONArray)
      (r20v0 org.json.JSONArray)
      (r20v0 org.json.JSONArray)
      (r20v0 org.json.JSONArray)
      (r20v0 org.json.JSONArray)
      (r20v1 org.json.JSONArray)
     binds: [B:8:0x0050, B:10:0x0054, B:12:0x0058, B:14:0x005c, B:16:0x0062, B:23:0x0074] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #5 {all -> 0x02e5, blocks: (B:23:0x0074, B:24:0x007f, B:27:0x0089), top: B:191:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0089 A[Catch: all -> 0x02e5, TRY_ENTER, TRY_LEAVE, TryCatch #5 {all -> 0x02e5, blocks: (B:23:0x0074, B:24:0x007f, B:27:0x0089), top: B:191:0x0074 }] */
    /* JADX WARN: Removed duplicated region for block: B:65:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01bc A[Catch: all -> 0x02e3, TRY_ENTER, TryCatch #4 {all -> 0x02e3, blocks: (B:30:0x0096, B:32:0x00ad, B:34:0x00b1, B:36:0x00b5, B:37:0x00b7, B:39:0x00bd, B:41:0x00d5, B:44:0x00dd, B:45:0x00e7, B:51:0x00ff, B:56:0x010e, B:58:0x0114, B:59:0x0119, B:60:0x011d, B:61:0x0122, B:63:0x0146, B:66:0x014d, B:68:0x015b, B:71:0x0162, B:73:0x0169, B:76:0x0170, B:78:0x018a, B:81:0x0194, B:86:0x01af, B:87:0x01b3, B:91:0x01bc, B:96:0x01c9, B:99:0x01d3, B:101:0x01df, B:106:0x01ea, B:108:0x0200, B:109:0x0207, B:111:0x021c, B:113:0x0222, B:118:0x022d, B:122:0x0237, B:124:0x023e, B:126:0x0244, B:127:0x0248, B:129:0x0253, B:135:0x0261, B:137:0x0268, B:138:0x026c, B:140:0x0277, B:141:0x027b, B:146:0x028e, B:149:0x0295), top: B:189:0x0096 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c7  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01d1  */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$24(kotlin.jvm.internal.ALambdaS313S0300000_39 r27) {
        /*
            Method dump skipped, instructions count: 862
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS313S0300000_39.invoke$24(kotlin.jvm.internal.ALambdaS313S0300000_39):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.Integer] */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.bytedance.gamecp.cloudgame_impl.float_view.ICloudGameFloatLayout, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v12 */
    /* JADX WARN: Type inference failed for: r7v16 */
    /* JADX WARN: Type inference failed for: r7v17 */
    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS313S0300000_39 aLambdaS313S0300000_39) {
        C126U c126u;
        int i;
        Object objCreateFailure;
        Object objCreateFailure2;
        Object objCreateFailure3;
        Object objCreateFailure4;
        final Integer numValueOf;
        final Integer numValueOf2;
        final Integer numValueOf3;
        final Integer numValueOf4;
        Context context;
        InterfaceC197421125w interfaceC197421125w;
        FrameLayout frameLayoutRootView;
        GameOrientation gameOrientation;
        Activity activity;
        int iLIZIZ;
        C197402125d c197402125d;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        JsonElement jsonElement4;
        Object objCreateFailure5;
        Object objCreateFailure6;
        final Integer numValueOf5;
        final Integer numValueOf6;
        JsonElement jsonElement5;
        JsonElement jsonElement6;
        Object objCreateFailure7;
        JsonElement jsonElement7;
        Object objCreateFailure8;
        JsonElement jsonElement8;
        Object objCreateFailure9;
        JsonElement jsonElement9;
        Object objCreateFailure10;
        Object objCreateFailure11;
        JsonElement jsonElement10;
        JsonElement jsonElement11;
        Object objCreateFailure12;
        Object objCreateFailure13;
        Object objCreateFailure14;
        Object objCreateFailure15;
        final Integer numValueOf7;
        final Integer numValueOf8;
        final Integer numValueOf9;
        final Integer numValueOf10;
        ViewGroup.LayoutParams layoutParams;
        FrameLayout.LayoutParams layoutParams2;
        JsonElement jsonElement12;
        JsonElement jsonElement13;
        JsonElement jsonElement14;
        JsonElement jsonElement15;
        ICloudGameFloatLayout iCloudGameFloatLayout = ((AnonymousClass1258) aLambdaS313S0300000_39.l0).LIZJ.q;
        final ?? r7 = 0;
        Integer numValueOf11 = null;
        Object obj = null;
        FrameLayout.LayoutParams layoutParams3 = null;
        r7 = 0;
        if (iCloudGameFloatLayout instanceof C126U) {
            c126u = (C126U) iCloudGameFloatLayout;
        } else {
            c126u = null;
        }
        C12AZ c12az = FloatViewEventType.Companion;
        String strLIZ = ((C197454127d) aLambdaS313S0300000_39.l1).LIZ();
        c12az.getClass();
        FloatViewEventType[] floatViewEventTypeArrValues = FloatViewEventType.values();
        int length = floatViewEventTypeArrValues.length;
        int i2 = 0;
        while (true) {
            if (i2 < length) {
                FloatViewEventType floatViewEventType = floatViewEventTypeArrValues[i2];
                if (Intrinsics.areEqual(floatViewEventType.getValue(), strLIZ)) {
                    i = C19752912Aa.LIZ[floatViewEventType.ordinal()];
                    break;
                }
                i2++;
            } else {
                i = -1;
                break;
            }
        }
        switch (i) {
            case 1:
                try {
                    JsonObject jsonObjectLIZIZ = ((C197454127d) aLambdaS313S0300000_39.l1).LIZIZ();
                    if (jsonObjectLIZIZ != null && (jsonElement4 = jsonObjectLIZIZ.get("width")) != null) {
                        objCreateFailure = Float.valueOf(jsonElement4.getAsFloat());
                    } else {
                        objCreateFailure = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.g.cl.js.CgXplayFloatViewEventMethod$invoke$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                if (Result.m1872isFailureimpl(objCreateFailure)) {
                    objCreateFailure = null;
                }
                Float f = (Float) objCreateFailure;
                try {
                    JsonObject jsonObjectLIZIZ2 = ((C197454127d) aLambdaS313S0300000_39.l1).LIZIZ();
                    if (jsonObjectLIZIZ2 != null && (jsonElement3 = jsonObjectLIZIZ2.get("height")) != null) {
                        objCreateFailure2 = Float.valueOf(jsonElement3.getAsFloat());
                    } else {
                        objCreateFailure2 = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure2);
                } catch (Throwable th2) {
                    CatcherTrace.reportThrowable(th2, "c.b.g.cl.js.CgXplayFloatViewEventMethod$invoke$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure2 = ResultKt.createFailure(th2);
                    Result.m1866constructorimpl(objCreateFailure2);
                }
                if (Result.m1872isFailureimpl(objCreateFailure2)) {
                    objCreateFailure2 = null;
                }
                Float f2 = (Float) objCreateFailure2;
                try {
                    JsonObject jsonObjectLIZIZ3 = ((C197454127d) aLambdaS313S0300000_39.l1).LIZIZ();
                    if (jsonObjectLIZIZ3 != null && (jsonElement2 = jsonObjectLIZIZ3.get("marginX")) != null) {
                        objCreateFailure3 = Float.valueOf(jsonElement2.getAsFloat());
                    } else {
                        objCreateFailure3 = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure3);
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.b.g.cl.js.CgXplayFloatViewEventMethod$invoke$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure3 = ResultKt.createFailure(th3);
                    Result.m1866constructorimpl(objCreateFailure3);
                }
                if (Result.m1872isFailureimpl(objCreateFailure3)) {
                    objCreateFailure3 = null;
                }
                Float f3 = (Float) objCreateFailure3;
                try {
                    JsonObject jsonObjectLIZIZ4 = ((C197454127d) aLambdaS313S0300000_39.l1).LIZIZ();
                    if (jsonObjectLIZIZ4 != null && (jsonElement = jsonObjectLIZIZ4.get("marginY")) != null) {
                        objCreateFailure4 = Float.valueOf(jsonElement.getAsFloat());
                    } else {
                        objCreateFailure4 = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure4);
                } catch (Throwable th4) {
                    CatcherTrace.reportThrowable(th4, "c.b.g.cl.js.CgXplayFloatViewEventMethod$invoke$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure4 = ResultKt.createFailure(th4);
                    Result.m1866constructorimpl(objCreateFailure4);
                }
                if (Result.m1872isFailureimpl(objCreateFailure4)) {
                    objCreateFailure4 = null;
                }
                Float f4 = (Float) objCreateFailure4;
                CloudGameFloatViewHelper cloudGameFloatViewHelper = ((AnonymousClass1258) aLambdaS313S0300000_39.l0).LIZJ;
                if (f != null) {
                    numValueOf = Integer.valueOf((int) UtilityKotlinExtentionsKt.LIZIZ(f.floatValue()));
                } else {
                    numValueOf = null;
                }
                if (f2 != null) {
                    numValueOf2 = Integer.valueOf((int) UtilityKotlinExtentionsKt.LIZIZ(f2.floatValue()));
                } else {
                    numValueOf2 = null;
                }
                if (f3 != null) {
                    numValueOf3 = Integer.valueOf((int) UtilityKotlinExtentionsKt.LIZIZ(f3.floatValue()));
                } else {
                    numValueOf3 = null;
                }
                if (f4 != null) {
                    numValueOf4 = Integer.valueOf((int) UtilityKotlinExtentionsKt.LIZIZ(f4.floatValue()));
                } else {
                    numValueOf4 = null;
                }
                new Object(numValueOf, numValueOf2, numValueOf3, numValueOf4) { // from class: X.0CVi
                    public final Integer LIZ;
                    public final Integer LIZIZ;
                    public final Integer LIZJ;
                    public final Integer LIZLLL;

                    public final boolean equals(Object obj2) {
                        if (this == obj2) {
                            return true;
                        }
                        if (!(obj2 instanceof C318910CVi)) {
                            return false;
                        }
                        C318910CVi c318910CVi = (C318910CVi) obj2;
                        return Intrinsics.areEqual(this.LIZ, c318910CVi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c318910CVi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c318910CVi.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c318910CVi.LIZLLL);
                    }

                    public final int hashCode() {
                        Integer num = this.LIZ;
                        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                        Integer num2 = this.LIZIZ;
                        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
                        Integer num3 = this.LIZJ;
                        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
                        Integer num4 = this.LIZLLL;
                        return iHashCode3 + (num4 != null ? num4.hashCode() : 0);
                    }

                    public final String toString() {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("FloatViewLayoutParams(width=");
                        sb.append(this.LIZ);
                        sb.append(", height=");
                        sb.append(this.LIZIZ);
                        sb.append(", leftMargin=");
                        sb.append(this.LIZJ);
                        sb.append(", topMargin=");
                        sb.append(this.LIZLLL);
                        sb.append(')');
                        return StringBuilderCache.release(sb);
                    }

                    {
                        this.LIZ = numValueOf;
                        this.LIZIZ = numValueOf2;
                        this.LIZJ = numValueOf3;
                        this.LIZLLL = numValueOf4;
                    }
                };
                cloudGameFloatViewHelper.getClass();
                C126C c126c = cloudGameFloatViewHelper.p;
                if (c126c == null) {
                    C197347123a.LIZ(cloudGameFloatViewHelper.d, "lynxview is null, fail to attach lynx float view");
                } else {
                    InterfaceC197421125w interfaceC197421125w2 = cloudGameFloatViewHelper.a.LIZ;
                    if (interfaceC197421125w2 != null && (context = interfaceC197421125w2.context()) != null && (interfaceC197421125w = cloudGameFloatViewHelper.a.LIZ) != null && (frameLayoutRootView = interfaceC197421125w.rootView()) != null) {
                        InterfaceC197421125w interfaceC197421125w3 = cloudGameFloatViewHelper.a.LIZ;
                        if (interfaceC197421125w3 != null && (c197402125d = (C197402125d) interfaceC197421125w3.LJIJ(C197402125d.class)) != null) {
                            gameOrientation = c197402125d.b;
                        } else {
                            gameOrientation = null;
                        }
                        if (gameOrientation == null) {
                            gameOrientation = GameOrientation.LANDSCAPE;
                        }
                        Function1<FloatViewAdsorbState, Unit> onAdsorbStateChange = cloudGameFloatViewHelper.l;
                        Intrinsics.checkNotNullParameter(gameOrientation, "gameOrientation");
                        Intrinsics.checkNotNullParameter(onAdsorbStateChange, "onAdsorbStateChange");
                        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                            ICloudGameFloatLayout iCloudGameFloatLayoutLIZIZ = C126T.LIZIZ(activity);
                            boolean z = iCloudGameFloatLayoutLIZIZ instanceof C126U;
                            r7 = iCloudGameFloatLayoutLIZIZ;
                            if (!z || iCloudGameFloatLayoutLIZIZ == null) {
                                C126U c126u2 = new C126U(activity);
                                c126u2.setFloatViewAdsorbStateChangeListener(onAdsorbStateChange);
                                c126u2.f4003m = c126c;
                                c126u2.LIZJ(gameOrientation);
                                if (numValueOf4 != null) {
                                    iLIZIZ = numValueOf4.intValue();
                                } else {
                                    iLIZIZ = ICloudGameFloatLayout.LIZIZ(gameOrientation);
                                }
                                if (numValueOf != null && numValueOf.intValue() >= 0) {
                                    c126u2.l = numValueOf.intValue();
                                }
                                if (numValueOf2 != null && numValueOf2.intValue() >= 0) {
                                    c126u2.k = numValueOf2.intValue();
                                }
                                if (numValueOf3 != null) {
                                    c126u2.setOffset(numValueOf3.intValue());
                                }
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(c126u2);
                                C126C c126c2 = c126u2.f4003m;
                                if (c126c2 != null) {
                                    FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(c126u2.l, c126u2.k);
                                    layoutParams4.topMargin = iLIZIZ;
                                    layoutParams4.leftMargin = c126u2.getOffset();
                                    c126c2.LIZIZ(c126u2, layoutParams4);
                                }
                                c126u2.setFloatViewAdsorbState(FloatViewAdsorbState.ADSORB_LEFT);
                                c126u2.LJ(c126u2.getFloatViewAdsorbState());
                                frameLayoutRootView.addView(c126u2, new FrameLayout.LayoutParams(-1, -1));
                                r7 = c126u2;
                            }
                        }
                        cloudGameFloatViewHelper.q = r7;
                        C126I c126i = cloudGameFloatViewHelper.a.LJIIIIZZ;
                        ViewContainerType type = ViewContainerType.DRAGGABLE_VIEW;
                        c126i.getClass();
                        Intrinsics.checkNotNullParameter(type, "type");
                        c126i.d.put(type, r7);
                    }
                }
                C126V c126v = (C126V) aLambdaS313S0300000_39.l2;
                CgXplayFloatViewEventResultModel cgXplayFloatViewEventResultModel = new CgXplayFloatViewEventResultModel();
                cgXplayFloatViewEventResultModel.LIZ(CgXplayFloatViewEventResultModel.Code.Success);
                c126v.finishWithResult(cgXplayFloatViewEventResultModel);
                break;
            case 2:
                try {
                    JsonObject jsonObjectLIZIZ5 = ((C197454127d) aLambdaS313S0300000_39.l1).LIZIZ();
                    if (jsonObjectLIZIZ5 != null && (jsonElement6 = jsonObjectLIZIZ5.get("width")) != null) {
                        objCreateFailure5 = Float.valueOf(jsonElement6.getAsFloat());
                    } else {
                        objCreateFailure5 = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure5);
                } catch (Throwable th5) {
                    CatcherTrace.reportThrowable(th5, "c.b.g.cl.js.CgXplayFloatViewEventMethod$invoke$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure5 = ResultKt.createFailure(th5);
                    Result.m1866constructorimpl(objCreateFailure5);
                }
                if (Result.m1872isFailureimpl(objCreateFailure5)) {
                    objCreateFailure5 = null;
                }
                Float f5 = (Float) objCreateFailure5;
                try {
                    JsonObject jsonObjectLIZIZ6 = ((C197454127d) aLambdaS313S0300000_39.l1).LIZIZ();
                    if (jsonObjectLIZIZ6 != null && (jsonElement5 = jsonObjectLIZIZ6.get("height")) != null) {
                        objCreateFailure6 = Float.valueOf(jsonElement5.getAsFloat());
                    } else {
                        objCreateFailure6 = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure6);
                } catch (Throwable th6) {
                    CatcherTrace.reportThrowable(th6, "c.b.g.cl.js.CgXplayFloatViewEventMethod$invoke$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure6 = ResultKt.createFailure(th6);
                    Result.m1866constructorimpl(objCreateFailure6);
                }
                if (Result.m1872isFailureimpl(objCreateFailure6)) {
                    objCreateFailure6 = null;
                }
                Float f6 = (Float) objCreateFailure6;
                if (c126u != null) {
                    if (f5 != null) {
                        numValueOf5 = Integer.valueOf((int) UtilityKotlinExtentionsKt.LIZIZ(f5.floatValue()));
                    } else {
                        numValueOf5 = null;
                    }
                    if (f6 != null) {
                        numValueOf6 = Integer.valueOf((int) UtilityKotlinExtentionsKt.LIZIZ(f6.floatValue()));
                    } else {
                        numValueOf6 = null;
                    }
                    new Object(numValueOf5, numValueOf6, r7, r7) { // from class: X.0CVi
                        public final Integer LIZ;
                        public final Integer LIZIZ;
                        public final Integer LIZJ;
                        public final Integer LIZLLL;

                        public final boolean equals(Object obj2) {
                            if (this == obj2) {
                                return true;
                            }
                            if (!(obj2 instanceof C318910CVi)) {
                                return false;
                            }
                            C318910CVi c318910CVi = (C318910CVi) obj2;
                            return Intrinsics.areEqual(this.LIZ, c318910CVi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c318910CVi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c318910CVi.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c318910CVi.LIZLLL);
                        }

                        public final int hashCode() {
                            Integer num = this.LIZ;
                            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                            Integer num2 = this.LIZIZ;
                            int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
                            Integer num3 = this.LIZJ;
                            int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
                            Integer num4 = this.LIZLLL;
                            return iHashCode3 + (num4 != null ? num4.hashCode() : 0);
                        }

                        public final String toString() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("FloatViewLayoutParams(width=");
                            sb.append(this.LIZ);
                            sb.append(", height=");
                            sb.append(this.LIZIZ);
                            sb.append(", leftMargin=");
                            sb.append(this.LIZJ);
                            sb.append(", topMargin=");
                            sb.append(this.LIZLLL);
                            sb.append(')');
                            return StringBuilderCache.release(sb);
                        }

                        {
                            this.LIZ = numValueOf5;
                            this.LIZIZ = numValueOf6;
                            this.LIZJ = r7;
                            this.LIZLLL = r7;
                        }
                    };
                    C126C c126c3 = c126u.f4003m;
                    if (c126c3 != null) {
                        ViewGroup.LayoutParams layoutParams5 = c126c3.getLayoutParams();
                        if (layoutParams5 instanceof FrameLayout.LayoutParams) {
                            layoutParams3 = (FrameLayout.LayoutParams) layoutParams5;
                        }
                        if (numValueOf5 != null) {
                            if (c126u.getFloatViewAdsorbState() == FloatViewAdsorbState.ADSORB_RIGHT && layoutParams3 != null) {
                                layoutParams3.leftMargin = (layoutParams3.leftMargin - numValueOf5.intValue()) + c126u.l;
                            }
                            c126u.l = numValueOf5.intValue();
                        }
                        if (numValueOf6 != null) {
                            c126u.k = numValueOf6.intValue();
                        }
                        if (layoutParams3 != null) {
                            layoutParams3.height = c126u.k;
                            layoutParams3.width = c126u.l;
                        }
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c126c3, layoutParams3);
                    }
                }
                C126V c126v2 = (C126V) aLambdaS313S0300000_39.l2;
                CgXplayFloatViewEventResultModel cgXplayFloatViewEventResultModel2 = new CgXplayFloatViewEventResultModel();
                cgXplayFloatViewEventResultModel2.LIZ(CgXplayFloatViewEventResultModel.Code.Success);
                c126v2.finishWithResult(cgXplayFloatViewEventResultModel2);
                break;
            case 3:
                try {
                    JsonObject jsonObjectLIZIZ7 = ((C197454127d) aLambdaS313S0300000_39.l1).LIZIZ();
                    if (jsonObjectLIZIZ7 != null && (jsonElement7 = jsonObjectLIZIZ7.get("enableDrag")) != null) {
                        objCreateFailure7 = Boolean.valueOf(jsonElement7.getAsBoolean());
                    } else {
                        objCreateFailure7 = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure7);
                } catch (Throwable th7) {
                    CatcherTrace.reportThrowable(th7, "c.b.g.cl.js.CgXplayFloatViewEventMethod$invoke$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure7 = ResultKt.createFailure(th7);
                    Result.m1866constructorimpl(objCreateFailure7);
                }
                if (!Result.m1872isFailureimpl(objCreateFailure7)) {
                    obj = objCreateFailure7;
                }
                Boolean bool = (Boolean) obj;
                if (bool != null) {
                    bool.booleanValue();
                    if (c126u != null) {
                        c126u.setDragState(bool.booleanValue());
                    }
                }
                C126V c126v22 = (C126V) aLambdaS313S0300000_39.l2;
                CgXplayFloatViewEventResultModel cgXplayFloatViewEventResultModel22 = new CgXplayFloatViewEventResultModel();
                cgXplayFloatViewEventResultModel22.LIZ(CgXplayFloatViewEventResultModel.Code.Success);
                c126v22.finishWithResult(cgXplayFloatViewEventResultModel22);
                break;
            case 4:
                if (c126u != null) {
                    c126u.setVisibility(true);
                }
                C126V c126v222 = (C126V) aLambdaS313S0300000_39.l2;
                CgXplayFloatViewEventResultModel cgXplayFloatViewEventResultModel222 = new CgXplayFloatViewEventResultModel();
                cgXplayFloatViewEventResultModel222.LIZ(CgXplayFloatViewEventResultModel.Code.Success);
                c126v222.finishWithResult(cgXplayFloatViewEventResultModel222);
                break;
            case 5:
                if (c126u != null) {
                    c126u.setVisibility(false);
                }
                C126V c126v2222 = (C126V) aLambdaS313S0300000_39.l2;
                CgXplayFloatViewEventResultModel cgXplayFloatViewEventResultModel2222 = new CgXplayFloatViewEventResultModel();
                cgXplayFloatViewEventResultModel2222.LIZ(CgXplayFloatViewEventResultModel.Code.Success);
                c126v2222.finishWithResult(cgXplayFloatViewEventResultModel2222);
                break;
            case 6:
                ((AnonymousClass1258) aLambdaS313S0300000_39.l0).LIZJ.LJJII(null);
                C126V c126v22222 = (C126V) aLambdaS313S0300000_39.l2;
                CgXplayFloatViewEventResultModel cgXplayFloatViewEventResultModel22222 = new CgXplayFloatViewEventResultModel();
                cgXplayFloatViewEventResultModel22222.LIZ(CgXplayFloatViewEventResultModel.Code.Success);
                c126v22222.finishWithResult(cgXplayFloatViewEventResultModel22222);
                break;
            case 7:
                ((AnonymousClass1258) aLambdaS313S0300000_39.l0).LIZJ.LJIIL();
                C126V c126v222222 = (C126V) aLambdaS313S0300000_39.l2;
                CgXplayFloatViewEventResultModel cgXplayFloatViewEventResultModel222222 = new CgXplayFloatViewEventResultModel();
                cgXplayFloatViewEventResultModel222222.LIZ(CgXplayFloatViewEventResultModel.Code.Success);
                c126v222222.finishWithResult(cgXplayFloatViewEventResultModel222222);
                break;
            case 8:
                try {
                    JsonObject jsonObjectLIZIZ8 = ((C197454127d) aLambdaS313S0300000_39.l1).LIZIZ();
                    if (jsonObjectLIZIZ8 != null && (jsonElement8 = jsonObjectLIZIZ8.get("animationDuration")) != null) {
                        objCreateFailure8 = Long.valueOf((long) (jsonElement8.getAsFloat() * 1000));
                    } else {
                        objCreateFailure8 = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure8);
                } catch (Throwable th8) {
                    CatcherTrace.reportThrowable(th8, "c.b.g.cl.js.CgXplayFloatViewEventMethod$invoke$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure8 = ResultKt.createFailure(th8);
                    Result.m1866constructorimpl(objCreateFailure8);
                }
                if (Result.m1872isFailureimpl(objCreateFailure8)) {
                    objCreateFailure8 = null;
                }
                Long l = (Long) objCreateFailure8;
                if (c126u != null) {
                    c126u.LJIIIZ(new C777260UUf(LynxFloatContainerAniType.EXPAND, l, null), new ALambdaS846S0100000_15((C126V) aLambdaS313S0300000_39.l2, 505));
                    break;
                }
                break;
            case 9:
                try {
                    JsonObject jsonObjectLIZIZ9 = ((C197454127d) aLambdaS313S0300000_39.l1).LIZIZ();
                    if (jsonObjectLIZIZ9 != null && (jsonElement9 = jsonObjectLIZIZ9.get("showConfirmDialog")) != null) {
                        objCreateFailure9 = Boolean.valueOf(jsonElement9.getAsBoolean());
                    } else {
                        objCreateFailure9 = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure9);
                } catch (Throwable th9) {
                    CatcherTrace.reportThrowable(th9, "c.b.g.cl.js.CgXplayFloatViewEventMethod$invoke$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure9 = ResultKt.createFailure(th9);
                    Result.m1866constructorimpl(objCreateFailure9);
                }
                if (Result.m1872isFailureimpl(objCreateFailure9)) {
                    objCreateFailure9 = null;
                }
                if (Intrinsics.areEqual(objCreateFailure9, Boolean.TRUE)) {
                    ((AnonymousClass1258) aLambdaS313S0300000_39.l0).LJ.LJIJJ("panel_quit");
                } else {
                    InterfaceC197421125w interfaceC197421125w4 = ((AnonymousClass1258) aLambdaS313S0300000_39.l0).LIZ;
                    if (interfaceC197421125w4 != null) {
                        interfaceC197421125w4.LJJIIZ(CloudGameCloseReason.Companion.fromSuc("xplay_float_view", CloudGameCloseStatus.USER_STOP));
                    }
                }
                C126V c126v2222222 = (C126V) aLambdaS313S0300000_39.l2;
                CgXplayFloatViewEventResultModel cgXplayFloatViewEventResultModel2222222 = new CgXplayFloatViewEventResultModel();
                cgXplayFloatViewEventResultModel2222222.LIZ(CgXplayFloatViewEventResultModel.Code.Success);
                c126v2222222.finishWithResult(cgXplayFloatViewEventResultModel2222222);
                break;
            case 10:
                C126V c126v3 = (C126V) aLambdaS313S0300000_39.l2;
                CgXplayFloatViewEventResultModel cgXplayFloatViewEventResultModel3 = new CgXplayFloatViewEventResultModel();
                AnonymousClass1258 anonymousClass1258 = (AnonymousClass1258) aLambdaS313S0300000_39.l0;
                cgXplayFloatViewEventResultModel3.LIZ(CgXplayFloatViewEventResultModel.Code.Success);
                JsonObject jsonObject = new JsonObject();
                jsonObject.addProperty("isShow", Boolean.valueOf(anonymousClass1258.LJIL.LJIIJ()));
                cgXplayFloatViewEventResultModel3.LIZIZ(jsonObject);
                c126v3.finishWithResult(cgXplayFloatViewEventResultModel3);
                break;
            case 11:
                try {
                    JsonObject jsonObjectLIZIZ10 = ((C197454127d) aLambdaS313S0300000_39.l1).LIZIZ();
                    if (jsonObjectLIZIZ10 != null && (jsonElement11 = jsonObjectLIZIZ10.get("animationDuration")) != null) {
                        objCreateFailure10 = Long.valueOf((long) (jsonElement11.getAsFloat() * 1000));
                    } else {
                        objCreateFailure10 = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure10);
                } catch (Throwable th10) {
                    CatcherTrace.reportThrowable(th10, "c.b.g.cl.js.CgXplayFloatViewEventMethod$invoke$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure10 = ResultKt.createFailure(th10);
                    Result.m1866constructorimpl(objCreateFailure10);
                }
                if (Result.m1872isFailureimpl(objCreateFailure10)) {
                    objCreateFailure10 = null;
                }
                Long l2 = (Long) objCreateFailure10;
                try {
                    JsonObject jsonObjectLIZIZ11 = ((C197454127d) aLambdaS313S0300000_39.l1).LIZIZ();
                    if (jsonObjectLIZIZ11 != null && (jsonElement10 = jsonObjectLIZIZ11.get("foldWidth")) != null) {
                        objCreateFailure11 = Float.valueOf(jsonElement10.getAsFloat());
                    } else {
                        objCreateFailure11 = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure11);
                } catch (Throwable th11) {
                    CatcherTrace.reportThrowable(th11, "c.b.g.cl.js.CgXplayFloatViewEventMethod$invoke$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure11 = ResultKt.createFailure(th11);
                    Result.m1866constructorimpl(objCreateFailure11);
                }
                if (Result.m1872isFailureimpl(objCreateFailure11)) {
                    objCreateFailure11 = null;
                }
                Float f7 = (Float) objCreateFailure11;
                if (c126u != null) {
                    LynxFloatContainerAniType lynxFloatContainerAniType = LynxFloatContainerAniType.HALF_COLLAPSE;
                    if (f7 != null) {
                        numValueOf11 = Integer.valueOf((int) UtilityKotlinExtentionsKt.LIZIZ(f7.floatValue()));
                    }
                    c126u.LJIIIZ(new C777260UUf(lynxFloatContainerAniType, l2, numValueOf11), new ALambdaS846S0100000_15((C126V) aLambdaS313S0300000_39.l2, 506));
                    break;
                }
                break;
            case 12:
                try {
                    JsonObject jsonObjectLIZIZ12 = ((C197454127d) aLambdaS313S0300000_39.l1).LIZIZ();
                    if (jsonObjectLIZIZ12 != null && (jsonElement15 = jsonObjectLIZIZ12.get("width")) != null) {
                        objCreateFailure12 = Float.valueOf(jsonElement15.getAsFloat());
                    } else {
                        objCreateFailure12 = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure12);
                } catch (Throwable th12) {
                    CatcherTrace.reportThrowable(th12, "c.b.g.cl.js.CgXplayFloatViewEventMethod$invoke$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure12 = ResultKt.createFailure(th12);
                    Result.m1866constructorimpl(objCreateFailure12);
                }
                if (Result.m1872isFailureimpl(objCreateFailure12)) {
                    objCreateFailure12 = null;
                }
                Float f8 = (Float) objCreateFailure12;
                try {
                    JsonObject jsonObjectLIZIZ13 = ((C197454127d) aLambdaS313S0300000_39.l1).LIZIZ();
                    if (jsonObjectLIZIZ13 != null && (jsonElement14 = jsonObjectLIZIZ13.get("height")) != null) {
                        objCreateFailure13 = Float.valueOf(jsonElement14.getAsFloat());
                    } else {
                        objCreateFailure13 = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure13);
                } catch (Throwable th13) {
                    CatcherTrace.reportThrowable(th13, "c.b.g.cl.js.CgXplayFloatViewEventMethod$invoke$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure13 = ResultKt.createFailure(th13);
                    Result.m1866constructorimpl(objCreateFailure13);
                }
                if (Result.m1872isFailureimpl(objCreateFailure13)) {
                    objCreateFailure13 = null;
                }
                Float f9 = (Float) objCreateFailure13;
                try {
                    JsonObject jsonObjectLIZIZ14 = ((C197454127d) aLambdaS313S0300000_39.l1).LIZIZ();
                    if (jsonObjectLIZIZ14 != null && (jsonElement13 = jsonObjectLIZIZ14.get("marginX")) != null) {
                        objCreateFailure14 = Float.valueOf(jsonElement13.getAsFloat());
                    } else {
                        objCreateFailure14 = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure14);
                } catch (Throwable th14) {
                    CatcherTrace.reportThrowable(th14, "c.b.g.cl.js.CgXplayFloatViewEventMethod$invoke$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure14 = ResultKt.createFailure(th14);
                    Result.m1866constructorimpl(objCreateFailure14);
                }
                if (Result.m1872isFailureimpl(objCreateFailure14)) {
                    objCreateFailure14 = null;
                }
                Float f10 = (Float) objCreateFailure14;
                try {
                    JsonObject jsonObjectLIZIZ15 = ((C197454127d) aLambdaS313S0300000_39.l1).LIZIZ();
                    if (jsonObjectLIZIZ15 != null && (jsonElement12 = jsonObjectLIZIZ15.get("marginY")) != null) {
                        objCreateFailure15 = Float.valueOf(jsonElement12.getAsFloat());
                    } else {
                        objCreateFailure15 = null;
                    }
                    Result.m1866constructorimpl(objCreateFailure15);
                } catch (Throwable th15) {
                    CatcherTrace.reportThrowable(th15, "c.b.g.cl.js.CgXplayFloatViewEventMethod$invoke$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure15 = ResultKt.createFailure(th15);
                    Result.m1866constructorimpl(objCreateFailure15);
                }
                if (Result.m1872isFailureimpl(objCreateFailure15)) {
                    objCreateFailure15 = null;
                }
                Float f11 = (Float) objCreateFailure15;
                if (c126u != null) {
                    if (f8 != null) {
                        numValueOf7 = Integer.valueOf((int) UtilityKotlinExtentionsKt.LIZIZ(f8.floatValue()));
                    } else {
                        numValueOf7 = null;
                    }
                    if (f9 != null) {
                        numValueOf8 = Integer.valueOf((int) UtilityKotlinExtentionsKt.LIZIZ(f9.floatValue()));
                    } else {
                        numValueOf8 = null;
                    }
                    if (f10 != null) {
                        numValueOf9 = Integer.valueOf((int) UtilityKotlinExtentionsKt.LIZIZ(f10.floatValue()));
                    } else {
                        numValueOf9 = null;
                    }
                    if (f11 != null) {
                        numValueOf10 = Integer.valueOf((int) UtilityKotlinExtentionsKt.LIZIZ(f11.floatValue()));
                    } else {
                        numValueOf10 = null;
                    }
                    new Object(numValueOf7, numValueOf8, numValueOf9, numValueOf10) { // from class: X.0CVi
                        public final Integer LIZ;
                        public final Integer LIZIZ;
                        public final Integer LIZJ;
                        public final Integer LIZLLL;

                        public final boolean equals(Object obj2) {
                            if (this == obj2) {
                                return true;
                            }
                            if (!(obj2 instanceof C318910CVi)) {
                                return false;
                            }
                            C318910CVi c318910CVi = (C318910CVi) obj2;
                            return Intrinsics.areEqual(this.LIZ, c318910CVi.LIZ) && Intrinsics.areEqual(this.LIZIZ, c318910CVi.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c318910CVi.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c318910CVi.LIZLLL);
                        }

                        public final int hashCode() {
                            Integer num = this.LIZ;
                            int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
                            Integer num2 = this.LIZIZ;
                            int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
                            Integer num3 = this.LIZJ;
                            int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
                            Integer num4 = this.LIZLLL;
                            return iHashCode3 + (num4 != null ? num4.hashCode() : 0);
                        }

                        public final String toString() {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("FloatViewLayoutParams(width=");
                            sb.append(this.LIZ);
                            sb.append(", height=");
                            sb.append(this.LIZIZ);
                            sb.append(", leftMargin=");
                            sb.append(this.LIZJ);
                            sb.append(", topMargin=");
                            sb.append(this.LIZLLL);
                            sb.append(')');
                            return StringBuilderCache.release(sb);
                        }

                        {
                            this.LIZ = numValueOf7;
                            this.LIZIZ = numValueOf8;
                            this.LIZJ = numValueOf9;
                            this.LIZLLL = numValueOf10;
                        }
                    };
                    Animator animator = c126u.o;
                    if (animator != null) {
                        animator.end();
                    }
                    c126u.o = null;
                    C126C c126c4 = c126u.f4003m;
                    if (c126c4 != null) {
                        layoutParams = c126c4.getLayoutParams();
                    } else {
                        layoutParams = null;
                    }
                    if (layoutParams instanceof FrameLayout.LayoutParams) {
                        layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
                    } else {
                        layoutParams2 = null;
                    }
                    if (numValueOf7 != null && numValueOf7.intValue() >= 0) {
                        int iIntValue = numValueOf7.intValue();
                        c126u.l = iIntValue;
                        if (layoutParams2 != null) {
                            layoutParams2.width = iIntValue;
                        }
                    }
                    if (numValueOf8 != null && numValueOf8.intValue() >= 0) {
                        int iIntValue2 = numValueOf8.intValue();
                        c126u.k = iIntValue2;
                        if (layoutParams2 != null) {
                            layoutParams2.height = iIntValue2;
                        }
                    }
                    if (numValueOf10 != null) {
                        int iIntValue3 = numValueOf10.intValue();
                        if (layoutParams2 != null) {
                            layoutParams2.topMargin = iIntValue3;
                        }
                    }
                    if (numValueOf9 != null) {
                        int iIntValue4 = numValueOf9.intValue();
                        c126u.setOffset(iIntValue4);
                        if (layoutParams2 != null) {
                            layoutParams2.leftMargin = iIntValue4;
                        }
                    }
                    C126C c126c5 = c126u.f4003m;
                    if (c126c5 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c126c5, layoutParams2);
                    }
                    c126u.setFloatViewAdsorbState(FloatViewAdsorbState.ADSORB_LEFT);
                    c126u.LJ(c126u.getFloatViewAdsorbState());
                }
                C126V c126v22222222 = (C126V) aLambdaS313S0300000_39.l2;
                CgXplayFloatViewEventResultModel cgXplayFloatViewEventResultModel22222222 = new CgXplayFloatViewEventResultModel();
                cgXplayFloatViewEventResultModel22222222.LIZ(CgXplayFloatViewEventResultModel.Code.Success);
                c126v22222222.finishWithResult(cgXplayFloatViewEventResultModel22222222);
                break;
            default:
                C197347123a.LIZ("GameXplayFloatViewEventMethod", "error event type");
                C126V c126v4 = (C126V) aLambdaS313S0300000_39.l2;
                CgXplayFloatViewEventResultModel cgXplayFloatViewEventResultModel4 = new CgXplayFloatViewEventResultModel();
                cgXplayFloatViewEventResultModel4.LIZ(CgXplayFloatViewEventResultModel.Code.Failed);
                c126v4.finishWithResult(cgXplayFloatViewEventResultModel4);
                break;
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS313S0300000_39(CGRuntimeProvider cGRuntimeProvider, CloudGameStartParam cloudGameStartParam, C12AB c12ab, int i) {
        super(0);
        this.$t = i;
        this.l2 = cGRuntimeProvider;
        this.l0 = cloudGameStartParam;
        this.l1 = c12ab;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS313S0300000_39(CGMapJumpEditorTool cGMapJumpEditorTool, Context context, File file, int i) {
        super(0);
        this.$t = i;
        this.l2 = cGMapJumpEditorTool;
        this.l0 = context;
        this.l1 = file;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS313S0300000_39(DownloadButtonAnimation downloadButtonAnimation, ObjectAnimator objectAnimator, AnimatorSet animatorSet, int i) {
        super(0);
        this.$t = i;
        this.l2 = downloadButtonAnimation;
        this.l0 = objectAnimator;
        this.l1 = animatorSet;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS313S0300000_39(C11PW c11pw, C19545211Sd c19545211Sd, IGameDownloadListener iGameDownloadListener, int i) {
        super(0);
        this.$t = i;
        this.l2 = c11pw;
        this.l0 = c19545211Sd;
        this.l1 = iGameDownloadListener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS313S0300000_39(CGLauncherProvider cGLauncherProvider, Context context, CloudGameStartParam cloudGameStartParam, int i) {
        super(0);
        this.$t = i;
        this.l2 = cGLauncherProvider;
        this.l0 = context;
        this.l1 = cloudGameStartParam;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS313S0300000_39(View view, CloudGameDefaultFloatContainer cloudGameDefaultFloatContainer, GameOrientation gameOrientation, int i) {
        super(0);
        this.$t = i;
        this.l0 = view;
        this.l2 = cloudGameDefaultFloatContainer;
        this.l1 = gameOrientation;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS313S0300000_39(Ref.BooleanRef booleanRef, Ref.BooleanRef booleanRef2, Runnable runnable, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l0 = booleanRef;
        this.l2 = booleanRef2;
        this.l1 = runnable;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS313S0300000_39(C19545211Sd c19545211Sd, C11PW c11pw, IGameDownloadListener iGameDownloadListener, int i) {
        super(0);
        this.$t = i;
        this.l0 = c19545211Sd;
        this.l2 = c11pw;
        this.l1 = iGameDownloadListener;
    }
}
