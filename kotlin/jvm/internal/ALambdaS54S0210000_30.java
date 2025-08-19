package kotlin.jvm.internal;

import X.AbstractC1461890o2K;
import X.C04QB;
import X.C04YG;
import X.C06KA;
import X.C0ACJ;
import X.C12M5;
import X.C1408090mdY;
import X.C1426940n7x;
import X.C1430760nE7;
import X.C1443890nZI;
import X.C1446170ncy;
import X.C1447420nez;
import X.C1460560o0B;
import X.C1461930o2O;
import X.C1461940o2P;
import X.C1462200o2p;
import X.C1463590o54;
import X.C1465310o7q;
import X.C1467150oAo;
import X.C1469960oFL;
import X.C1470350oFy;
import X.C1470520oGF;
import X.C1471910oIU;
import X.C1472360oJD;
import X.C1473370oKq;
import X.C1473510oL4;
import X.C1476950oQc;
import X.C1486070ofK;
import X.C1488240oip;
import X.C1566205xx;
import X.C1578450r4K;
import X.C1949407dZ;
import X.C2359291HGy;
import X.C2489509iU;
import X.C2537909qI;
import X.C268930AZc;
import X.C274780Aj3;
import X.C279740Ar3;
import X.C280670AsY;
import X.C289910BHu;
import X.C639440Ovr;
import X.C828130WTw;
import X.C930600aDP;
import X.C936910aNa;
import X.C941030aUE;
import X.C944660aa5;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1445080nbD;
import X.InterfaceC1445140nbJ;
import X.InterfaceC1445150nbK;
import X.InterfaceC1449330ni4;
import X.InterfaceC1449370ni8;
import X.InterfaceC1473450oKy;
import X.InterfaceC1485280oe3;
import X.InterfaceC1488050oiW;
import X.InterfaceC1585630rFu;
import X.InterfaceC1702406ep;
import X.InterfaceC2344361Gj1;
import X.InterfaceC912590ZkM;
import X.ViewOnTouchListenerC1449290ni0;
import Y.AConsumerS117S0100000_30;
import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Handler;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.view.inputmethod.InputMethodManager;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.broadcast.BroadcastCommonService;
import com.bytedance.android.live.broadcast.api.model.AnchorVideoResolutionManager;
import com.bytedance.android.live.broadcast.api.model.IMiddlewareAnchorVideoResolutionManager;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.dialog.AdvanceAnnouncementPushDialog;
import com.bytedance.android.live.broadcast.model.PreInitState;
import com.bytedance.android.live.broadcast.monitor.LiveBroadcastBaseMonitor;
import com.bytedance.android.live.broadcast.preview.PreviewTouchEventDelegate;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.v2.component.comp.afterview.pre.PreviewExitMode;
import com.bytedance.android.live.broadcast.preview.v2.component.comp.afterview.pre.StartLiveGestureWidget;
import com.bytedance.android.live.broadcast.preview.v2.mediacore.VideoAudioEffectCoreManager;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.broadcast.viewmodel.PreInitFragmentContext;
import com.bytedance.android.live.broadcastgame.opengame.panel.PanelType;
import com.bytedance.android.live.broadcastgame.opengame.service.AudienceMiniGameIntroCardService;
import com.bytedance.android.live.broadcastgame.opengame.service.TrackMiniGameCardService;
import com.bytedance.android.live.broadcastgame.opengame.view.OPPluginMoreDialog;
import com.bytedance.android.live.broadcastgame.openplatform.miniapp.card.IntroduceCardWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.utils.BaseAnimatorListener;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.effect.view.EffectLivePreviewActivityProxy;
import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.openplatform.api.IOpenPlatformAudienceService;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.live.openplatform.impl.base.perf.PerformanceScene;
import com.bytedance.android.live.openplatform.impl.miniappaudience.applog.AudienceMiniAppAppLogContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.AudienceExplainCardContextService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.AudienceExplainCardWidget;
import com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.ExplainCardAnimType;
import com.bytedance.android.live.openplatform.impl.miniappaudience.shelf.AudienceShelfInfoService;
import com.bytedance.android.live.openplatform.impl.miniappaudience.toolbar.SnowToolbarContextService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdk.announce.AnnouncementInfo;
import com.bytedance.android.livesdk.announcement.AnnouncementSettingDialog2;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.ui.ProbeState;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.command.IconBubbleCommand;
import com.bytedance.android.livesdk.interactivity.api.entity.PSMessageAction;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.PublicScreenConfig$MessageModelType;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.user.UserCenter;
import com.bytedance.android.livesdk.utils.DeviceScoreHelper;
import com.bytedance.android.livesdk.utils.SPHelper;
import com.bytedance.android.livesdk.widget.GestureDetectLayout;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.livetrace.ILiveGameTraceMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.ies.xelement.LynxVideoManagerKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.lang.reflect.Type;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* loaded from: classes25.dex */
public class ALambdaS54S0210000_30 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;
    public boolean z2;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S0210000_30(C1460560o0B c1460560o0B, C1426940n7x c1426940n7x, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1460560o0B;
        this.l1 = c1426940n7x;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S0210000_30(C1467150oAo c1467150oAo, PanelType panelType, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = c1467150oAo;
        this.l0 = panelType;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S0210000_30(StartLiveGestureWidget startLiveGestureWidget, ViewGroup viewGroup, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = startLiveGestureWidget;
        this.l0 = viewGroup;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS54S0210000_30(IntroduceCardWidget introduceCardWidget, IntroduceCardWidget<C828130WTw> introduceCardWidget2, AudienceMiniGameIntroCardService audienceMiniGameIntroCardService, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = introduceCardWidget;
        this.l1 = introduceCardWidget2;
        this.z2 = audienceMiniGameIntroCardService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS54S0210000_30(AudienceExplainCardWidget audienceExplainCardWidget, AudienceExplainCardWidget<C1470520oGF> audienceExplainCardWidget2, AudienceExplainCardContextService audienceExplainCardContextService, boolean z) {
        super(1);
        this.$t = z ? 1 : 0;
        this.l0 = audienceExplainCardWidget;
        this.l1 = audienceExplainCardWidget2;
        this.z2 = audienceExplainCardContextService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S0210000_30(boolean z, Context context, BroadcastCommonService broadcastCommonService, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l0 = context;
        this.l1 = broadcastCommonService;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S0210000_30(boolean z, AudienceShelfInfoService audienceShelfInfoService, C1470350oFy c1470350oFy, int i) {
        super(1);
        this.$t = i;
        this.z2 = z;
        this.l1 = audienceShelfInfoService;
        this.l0 = c1470350oFy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS54S0210000_30(boolean z, boolean z2, Function0<Unit> function0, Function0<Unit> function02) {
        super(1);
        this.$t = function02;
        this.z2 = z;
        this.l1 = z2;
        this.l0 = function0;
    }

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS54S0210000_30 aLambdaS54S0210000_30, Object obj) {
        C1471910oIU addTask = (C1471910oIU) obj;
        Intrinsics.checkNotNullParameter(addTask, "$this$addTask");
        ((AudienceExplainCardContextService) aLambdaS54S0210000_30.l1).LJIIIIZZ((ShelfInfo) aLambdaS54S0210000_30.l0, aLambdaS54S0210000_30.z2);
        addTask.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS54S0210000_30 aLambdaS54S0210000_30, Object obj) {
        ShelfInfo it = (ShelfInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AudienceShelfInfoService) aLambdaS54S0210000_30.l1).LJIIL(it);
        AudienceShelfInfoService audienceShelfInfoService = (AudienceShelfInfoService) aLambdaS54S0210000_30.l1;
        audienceShelfInfoService.LJIILIIL(audienceShelfInfoService.d, it, aLambdaS54S0210000_30.z2, (Function0) aLambdaS54S0210000_30.l0);
        AudienceShelfInfoService audienceShelfInfoService2 = (AudienceShelfInfoService) aLambdaS54S0210000_30.l1;
        audienceShelfInfoService2.LJIIJJI(audienceShelfInfoService2.d, it, aLambdaS54S0210000_30.z2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS54S0210000_30 aLambdaS54S0210000_30, Object obj) {
        ShelfInfo it = (ShelfInfo) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (aLambdaS54S0210000_30.z2) {
            AudienceShelfInfoService audienceShelfInfoService = (AudienceShelfInfoService) aLambdaS54S0210000_30.l1;
            audienceShelfInfoService.LJIILIIL(audienceShelfInfoService.d, it, false, ((C1470350oFy) aLambdaS54S0210000_30.l0).LIZIZ);
        } else {
            ((AudienceShelfInfoService) aLambdaS54S0210000_30.l1).LJIIL(it);
            AudienceShelfInfoService audienceShelfInfoService2 = (AudienceShelfInfoService) aLambdaS54S0210000_30.l1;
            audienceShelfInfoService2.LJIILIIL(audienceShelfInfoService2.d, it, false, ((C1470350oFy) aLambdaS54S0210000_30.l0).LIZIZ);
            AudienceShelfInfoService audienceShelfInfoService3 = (AudienceShelfInfoService) aLambdaS54S0210000_30.l1;
            audienceShelfInfoService3.LJIIJJI(audienceShelfInfoService3.d, it, false);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS54S0210000_30 aLambdaS54S0210000_30, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1465310o7q.LJFF("GameCastAbility", "get snapshot failed", it);
        final C1467150oAo c1467150oAo = (C1467150oAo) aLambdaS54S0210000_30.l1;
        Handler handler = c1467150oAo.d;
        final PanelType panelType = (PanelType) aLambdaS54S0210000_30.l0;
        final boolean z = aLambdaS54S0210000_30.z2;
        handler.post(new Runnable() { // from class: X.0oAx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(panelType.getWidth(), panelType.getHeight(), Bitmap.Config.ARGB_8888);
                Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
                new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap).drawColor(ViewCompat.MEASURED_STATE_MASK);
                c1467150oAo.LIZLLL(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, z);
            }
        });
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS54S0210000_30 aLambdaS54S0210000_30, Object obj) {
        ((OPPluginMoreDialog) aLambdaS54S0210000_30.l1).handleGameCollectSuccess((OPPluginMoreDialog) aLambdaS54S0210000_30.l0, aLambdaS54S0210000_30.z2);
        SPHelper.getSp().edit().putBoolean("live.key.AUDIENCE_HAS_COLLECTED_V2", true).apply();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS54S0210000_30 aLambdaS54S0210000_30, Object obj) {
        AnnouncementInfo announcementInfo = (AnnouncementInfo) ((C1430760nE7) obj).data;
        if (!announcementInfo.isValidForPushDialog()) {
            if (aLambdaS54S0210000_30.z2) {
                C1488240oip c1488240oip = AnnouncementSettingDialog2.Companion;
                Context context = (Context) aLambdaS54S0210000_30.l0;
                boolean needShowFanGroupEntry = ((IAnnouncementService) ServiceManager.LJIIJ(IAnnouncementService.class)).getNeedShowFanGroupEntry();
                final BroadcastCommonService broadcastCommonService = (BroadcastCommonService) aLambdaS54S0210000_30.l1;
                final Context context2 = (Context) aLambdaS54S0210000_30.l0;
                InterfaceC1488050oiW interfaceC1488050oiW = new InterfaceC1488050oiW() { // from class: X.0o0J
                    @Override // X.InterfaceC1488050oiW
                    public final void LIZ(boolean z, AnnouncementInfo announcementInfo2, C182W c182w) {
                    }

                    @Override // X.InterfaceC1488050oiW
                    public final void LIZIZ() {
                    }

                    @Override // X.InterfaceC1488050oiW
                    public final void onDismiss() {
                        broadcastCommonService.LJFF(context2, false);
                    }
                };
                c1488240oip.getClass();
                C1488240oip.LIZ(context, true, "", "live_more", "", false, needShowFanGroupEntry, false, false, interfaceC1488050oiW);
            }
        } else {
            AdvanceAnnouncementPushDialog advanceAnnouncementPushDialog = new AdvanceAnnouncementPushDialog();
            Context context3 = (Context) aLambdaS54S0210000_30.l0;
            advanceAnnouncementPushDialog.setAnnouncementInfo(announcementInfo);
            C1408090mdY.LIZ(context3, advanceAnnouncementPushDialog);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS54S0210000_30 aLambdaS54S0210000_30, Object obj) {
        InterfaceC1702406ep<InterfaceC1473450oKy<IconBubbleCommand>> interfaceC1702406epBn1;
        C1471910oIU addTask = (C1471910oIU) obj;
        Intrinsics.checkNotNullParameter(addTask, "$this$addTask");
        C268930AZc.LIZJ("AudienceExplainCardContextService", "hide explain card");
        AudienceExplainCardWidget audienceExplainCardWidget = (AudienceExplainCardWidget) aLambdaS54S0210000_30.l0;
        if (audienceExplainCardWidget.e) {
            addTask.LIZ("hide explain card", new ALambdaS54S0210000_30(audienceExplainCardWidget, (AudienceExplainCardWidget<C1470520oGF>) aLambdaS54S0210000_30.z2, (boolean) aLambdaS54S0210000_30.l1, (AudienceExplainCardContextService) 9));
            addTask.LIZ("dismiss widget", new ALambdaS914S0100000_30((AudienceExplainCardWidget) aLambdaS54S0210000_30.l0, (AudienceExplainCardWidget<C1470520oGF>) 939));
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3);
            if (roomContextLIZLLL != null && (interfaceC1702406epBn1 = roomContextLIZLLL.bn1()) != null) {
                interfaceC1702406epBn1.LIZ(new ALambdaS914S0100000_30(addTask, 940));
            }
        }
        addTask.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS54S0210000_30 aLambdaS54S0210000_30, Object obj) {
        String str;
        C1471910oIU addTask = (C1471910oIU) obj;
        Intrinsics.checkNotNullParameter(addTask, "$this$addTask");
        C1473370oKq.LIZIZ(PerformanceScene.EXPLAIN_CARD).LJIIL(null, "card_show_start");
        AudienceMiniAppAppLogContextService audienceMiniAppAppLogContextService = (AudienceMiniAppAppLogContextService) ((AudienceExplainCardContextService) aLambdaS54S0210000_30.l1).getOpenPlatformContext().LIZIZ(AudienceMiniAppAppLogContextService.class);
        if (aLambdaS54S0210000_30.z2) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        audienceMiniAppAppLogContextService.reportMpLivePopupCardShow(MapsKt__MapsJVMKt.mapOf(TuplesKt.to("if_high_intention_trigger", str)));
        AudienceExplainCardWidget audienceExplainCardWidget = (AudienceExplainCardWidget) aLambdaS54S0210000_30.l0;
        audienceExplainCardWidget.e = true;
        InterfaceC2344361Gj1 interfaceC2344361Gj1 = audienceExplainCardWidget.c;
        if (interfaceC2344361Gj1 != null) {
            interfaceC2344361Gj1.requestShow(audienceExplainCardWidget);
        }
        TimonTransmit.android_view_View_post(audienceExplainCardWidget.b, new Runnable() { // from class: X.0oFV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1473370oKq.LIZIZ(PerformanceScene.EXPLAIN_CARD).LJIIL(null, "card_show_finish");
            }
        });
        if (C06KA.LIZ.getValue().LJI()) {
            addTask.LIZIZ();
        } else {
            ((AudienceExplainCardWidget) aLambdaS54S0210000_30.l0).LJIIZILJ(0L, new ALambdaS861S0100000_30(addTask, 620));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS54S0210000_30 aLambdaS54S0210000_30, Object obj) {
        C1471910oIU addTask = (C1471910oIU) obj;
        Intrinsics.checkNotNullParameter(addTask, "$this$addTask");
        C1473370oKq.LIZIZ(PerformanceScene.EXPLAIN_CARD).LJIIL(null, "toolbar_anim_start");
        ((AudienceMiniAppAppLogContextService) ((AudienceExplainCardContextService) aLambdaS54S0210000_30.l1).getOpenPlatformContext().LIZIZ(AudienceMiniAppAppLogContextService.class)).reportMpLivePopupCardShowAnimStart(aLambdaS54S0210000_30.z2, false, ExplainCardAnimType.SMALL_CARD);
        ((AudienceExplainCardContextService) aLambdaS54S0210000_30.l1).getOpenPlatformContext().LIZIZ(SnowToolbarContextService.class);
        SnowToolbarContextService.LJIIJ(new ALambdaS89S0210000_30((AudienceExplainCardContextService) aLambdaS54S0210000_30.l1, aLambdaS54S0210000_30.z2, addTask, 1), aLambdaS54S0210000_30.z2, C1469960oFL.LIZJ((ShelfInfo) aLambdaS54S0210000_30.l0));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS54S0210000_30 aLambdaS54S0210000_30, Object obj) {
        final C1471910oIU addTask = (C1471910oIU) obj;
        Intrinsics.checkNotNullParameter(addTask, "$this$addTask");
        final AudienceExplainCardContextService audienceExplainCardContextService = (AudienceExplainCardContextService) aLambdaS54S0210000_30.l1;
        final boolean z = aLambdaS54S0210000_30.z2;
        final AudienceExplainCardWidget audienceExplainCardWidget = (AudienceExplainCardWidget) aLambdaS54S0210000_30.l0;
        Runnable runnable = new Runnable() { // from class: com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.AudienceExplainCardContextService$realShowExplainCard$2$5$runnable$1
            public CallbackRunnable _d_p;

            /* JADX WARN: Type inference failed for: r4v0, types: [com.bytedance.android.live.core.utils.BaseAnimatorListener, com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.AudienceExplainCardContextService$realShowExplainCard$2$5$runnable$1$1] */
            @Override // java.lang.Runnable
            public final void run() {
                final boolean z2;
                AudienceExplainCardContextService audienceExplainCardContextService2 = audienceExplainCardContextService;
                boolean z3 = z;
                audienceExplainCardContextService2.getClass();
                float score = DeviceScoreHelper.getScore(false);
                if (z3 && score <= C06KA.LIZ.getValue().LIZ()) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                ((AudienceMiniAppAppLogContextService) audienceExplainCardContextService.getOpenPlatformContext().LIZIZ(AudienceMiniAppAppLogContextService.class)).reportMpLivePopupCardShowAnimStart(z, false, ExplainCardAnimType.SELF_CARD);
                final AudienceExplainCardWidget<C1470520oGF> audienceExplainCardWidget2 = audienceExplainCardWidget;
                final AudienceExplainCardContextService audienceExplainCardContextService3 = audienceExplainCardContextService;
                final boolean z4 = z;
                final C1471910oIU c1471910oIU = addTask;
                final ?? r4 = new BaseAnimatorListener() { // from class: com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.AudienceExplainCardContextService$realShowExplainCard$2$5$runnable$1.1
                    public DelegateAnimatorListener _d_p;

                    @Override // com.bytedance.android.live.core.utils.BaseAnimatorListener, android.animation.Animator.AnimatorListener
                    public final void onAnimationEnd(Animator animation) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        ((AudienceMiniAppAppLogContextService) audienceExplainCardContextService3.getOpenPlatformContext().LIZIZ(AudienceMiniAppAppLogContextService.class)).reportMpLivePopupCardShowAnimEnd(z4, false, ExplainCardAnimType.SELF_CARD);
                        if (z2) {
                            AudienceExplainCardWidget<C1470520oGF> audienceExplainCardWidget3 = audienceExplainCardWidget2;
                            audienceExplainCardWidget3.LJIIZILJ(160L, new ALambdaS555S0200000_30((AudienceExplainCardWidget) audienceExplainCardWidget3, (AudienceExplainCardWidget<C1470520oGF>) c1471910oIU, (C1471910oIU) 83));
                        } else {
                            audienceExplainCardWidget2.b.LJFF();
                            c1471910oIU.LIZIZ();
                        }
                    }
                };
                audienceExplainCardWidget2.getClass();
                C1473370oKq.LIZIZ(PerformanceScene.EXPLAIN_CARD).LJIIL(null, "card_anim_start");
                audienceExplainCardWidget2.LIZJ();
                if (!z2) {
                    audienceExplainCardWidget2.b.setScaleX(1.0f);
                    audienceExplainCardWidget2.b.setScaleY(1.0f);
                    audienceExplainCardWidget2.b.setAlpha(1.0f);
                    TimonTransmit.android_view_View_post(audienceExplainCardWidget2.b, new Runnable() { // from class: X.0oGN
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            audienceExplainCardWidget2.getClass();
                            ((IOpenPlatformAudienceService) ServiceManager.LJIIJ(IOpenPlatformAudienceService.class)).reportExplainCardShown(LiveAudienceAvatarConfig.DEFAULT);
                        }
                    });
                    r4.onAnimationEnd(new AnimatorSet());
                    return;
                }
                Animator animatorLJII = audienceExplainCardWidget2.LJII(250L, TuplesKt.to(Float.valueOf(0.0f), Float.valueOf(1.03f)), 140L, TuplesKt.to(Float.valueOf(1.03f), Float.valueOf(1.0f)));
                ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(audienceExplainCardWidget2.b, "alpha", 0.0f, 1.0f);
                objectAnimatorOfFloat.setDuration(250L);
                AnimatorSet animatorSet = new AnimatorSet();
                animatorSet.play(animatorLJII).with(objectAnimatorOfFloat);
                animatorSet.setInterpolator(new AccelerateInterpolator());
                audienceExplainCardWidget2.f = animatorSet;
                if (C06KA.LIZ.getValue().LJI()) {
                    audienceExplainCardWidget2.LJIJ(r4);
                } else {
                    TimonTransmit.android_view_View_post(audienceExplainCardWidget2.b, new Runnable() { // from class: X.0oKu
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            audienceExplainCardWidget2.LJIJ(r4);
                        }
                    });
                }
            }
        };
        if (C06KA.LIZ.getValue().LJI()) {
            runnable.run();
        } else if (((AudienceExplainCardWidget) aLambdaS54S0210000_30.l0).b.getWidth() != 0 && ((AudienceExplainCardWidget) aLambdaS54S0210000_30.l0).b.getHeight() != 0) {
            runnable.run();
        } else {
            ((AudienceExplainCardWidget) aLambdaS54S0210000_30.l0).LJIIZILJ(0L, new ALambdaS861S0100000_30(runnable, 621));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS54S0210000_30 aLambdaS54S0210000_30, Object obj) {
        C280670AsY c280670AsYLIZIZ;
        StartLiveScene startLiveScene;
        VideoAudioEffectCoreManager videoAudioEffectCoreManager;
        InterfaceC1445140nbJ effectProxy = (InterfaceC1445140nbJ) obj;
        Intrinsics.checkNotNullParameter(effectProxy, "effectProxy");
        final StartLiveGestureWidget startLiveGestureWidget = (StartLiveGestureWidget) aLambdaS54S0210000_30.l1;
        Context context = startLiveGestureWidget.context;
        if (context != null) {
            ViewGroup viewGroup = (ViewGroup) aLambdaS54S0210000_30.l0;
            final boolean z = aLambdaS54S0210000_30.z2;
            InterfaceC1449330ni4 interfaceC1449330ni4S1 = effectProxy.s1();
            if (interfaceC1449330ni4S1 == null) {
                interfaceC1449330ni4S1 = new PreviewTouchEventDelegate();
            }
            PreviewWidgetContext previewWidgetContextJg = startLiveGestureWidget.Jg();
            C639440Ovr c639440Ovr = (C639440Ovr) IPreviewWidget.DefaultImpls.LIZLLL(startLiveGestureWidget.f5627t, startLiveGestureWidget, StartLiveGestureWidget.x[0]);
            InterfaceC1445080nbD interfaceC1445080nbD = startLiveGestureWidget.f;
            EffectLivePreviewActivityProxy effectLivePreviewActivityProxyLIZJ = null;
            if ((interfaceC1445080nbD instanceof StartLiveScene) && (startLiveScene = (StartLiveScene) interfaceC1445080nbD) != null && (videoAudioEffectCoreManager = startLiveScene.g) != null) {
                effectLivePreviewActivityProxyLIZJ = videoAudioEffectCoreManager.LIZJ();
            }
            ViewOnTouchListenerC1449290ni0 viewOnTouchListenerC1449290ni0 = new ViewOnTouchListenerC1449290ni0(context, viewGroup, interfaceC1449330ni4S1, previewWidgetContextJg, c639440Ovr, effectLivePreviewActivityProxyLIZJ, (InputMethodManager) startLiveGestureWidget.s.getValue(), new InterfaceC1449370ni8() { // from class: X.0nep
                @Override // X.InterfaceC1449370ni8
                public final void LIZ(boolean z2) {
                    if (z2) {
                        startLiveGestureWidget.Ah(PreviewExitMode.RIGHT_SLIDE);
                    } else {
                        if (z) {
                            return;
                        }
                        startLiveGestureWidget.zh();
                    }
                }
            });
            startLiveGestureWidget.q = viewOnTouchListenerC1449290ni0;
            viewOnTouchListenerC1449290ni0.LIZ();
        }
        StartLiveGestureWidget startLiveGestureWidget2 = (StartLiveGestureWidget) aLambdaS54S0210000_30.l1;
        ViewOnTouchListenerC1449290ni0 viewOnTouchListenerC1449290ni02 = startLiveGestureWidget2.q;
        if (viewOnTouchListenerC1449290ni02 != null) {
            GestureDetectLayout gestureDetectLayout = startLiveGestureWidget2.r;
            if (gestureDetectLayout != null) {
                gestureDetectLayout.LIZIZ(viewOnTouchListenerC1449290ni02);
            }
            InterfaceC1445080nbD interfaceC1445080nbD2 = startLiveGestureWidget2.f;
            if (interfaceC1445080nbD2 != null && (c280670AsYLIZIZ = interfaceC1445080nbD2.LIZIZ()) != null) {
                c280670AsYLIZIZ.LIZ(InterfaceC1445150nbK.class, viewOnTouchListenerC1449290ni02);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS54S0210000_30 aLambdaS54S0210000_30, Object obj) {
        C1472360oJD value;
        InterfaceC1162704Zy<C1472360oJD> interfaceC1162704ZyCl1;
        InterfaceC1162704Zy<C1472360oJD> interfaceC1162704ZyCl12;
        C2489509iU c2489509iU = (C2489509iU) ((C12M5) obj).LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request /webcast/microapp/private_msg_tab/update/ success, data = ");
        sb.append(c2489509iU);
        C268930AZc.LIZJ("AnchorPrivateMsgContextService", StringBuilderCache.release(sb));
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        C1472360oJD c1472360oJD = null;
        if (c1462200o2pLIZ != null && (interfaceC1162704ZyCl12 = c1462200o2pLIZ.cl1()) != null) {
            value = interfaceC1162704ZyCl12.getValue();
        } else {
            value = null;
        }
        if (c2489509iU.getStatusCode() == 0) {
            C1462200o2p c1462200o2pLIZ2 = C1461930o2O.LIZ();
            if (c1462200o2pLIZ2 != null && (interfaceC1162704ZyCl1 = c1462200o2pLIZ2.cl1()) != null) {
                if (value != null) {
                    c1472360oJD = new C1472360oJD(value.LIZ, aLambdaS54S0210000_30.z2, value.LIZJ, value.LIZLLL);
                }
                interfaceC1162704ZyCl1.setValue(c1472360oJD);
            }
            ((Function0) aLambdaS54S0210000_30.l1).invoke();
        } else {
            ((Function0) aLambdaS54S0210000_30.l0).invoke();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS54S0210000_30 aLambdaS54S0210000_30, Object obj) {
        final C1471910oIU addTask = (C1471910oIU) obj;
        Intrinsics.checkNotNullParameter(addTask, "$this$addTask");
        final AudienceExplainCardWidget audienceExplainCardWidget = (AudienceExplainCardWidget) aLambdaS54S0210000_30.l0;
        final boolean z = aLambdaS54S0210000_30.z2;
        final AudienceExplainCardContextService audienceExplainCardContextService = (AudienceExplainCardContextService) aLambdaS54S0210000_30.l1;
        BaseAnimatorListener baseAnimatorListener = new BaseAnimatorListener() { // from class: com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.AudienceExplainCardContextService$hideExplainCard$1$1$1
            public DelegateAnimatorListener _d_p;

            @Override // com.bytedance.android.live.core.utils.BaseAnimatorListener, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (z) {
                    ((C1473510oL4) audienceExplainCardContextService.getOpenPlatformContext().LIZIZ(C1473510oL4.class)).LJI();
                }
                audienceExplainCardWidget.b.LJ(false);
                audienceExplainCardWidget.setSupplementInfo(null);
                audienceExplainCardContextService.getOpenPlatformContext().LIZIZ(SnowToolbarContextService.class);
                AbstractC1461890o2K.d.getClass();
                SnowToolbarContextService.LJIIIZ(new ALambdaS861S0100000_30(addTask, 617), C1469960oFL.LIZJ(C1461940o2P.LIZIZ()));
            }
        };
        audienceExplainCardWidget.LIZJ();
        if (audienceExplainCardWidget.b.getParent() == null) {
            baseAnimatorListener.onAnimationEnd(new AnimatorSet());
        } else {
            Animator animatorLJII = audienceExplainCardWidget.LJII(120L, TuplesKt.to(Float.valueOf(1.0f), Float.valueOf(1.03f)), 160L, TuplesKt.to(Float.valueOf(1.03f), Float.valueOf(0.0f)));
            animatorLJII.setInterpolator(new AccelerateInterpolator());
            audienceExplainCardWidget.g = animatorLJII;
            audienceExplainCardWidget.LJIIZILJ(0L, new ALambdaS555S0200000_30(audienceExplainCardWidget, (AudienceExplainCardWidget<Object>) baseAnimatorListener, (BaseAnimatorListener) 86));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS54S0210000_30 aLambdaS54S0210000_30, Object obj) {
        boolean zBooleanValue;
        boolean zBooleanValue2;
        InterfaceC1585630rFu it = (InterfaceC1585630rFu) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String strLIZIZ = ((C1460560o0B) aLambdaS54S0210000_30.l0).LIZIZ();
        boolean zBooleanValue3 = false;
        if (strLIZIZ != null && LynxVideoManagerKt.isNotNullOrEmpty(strLIZIZ)) {
            String strLIZIZ2 = ((C1460560o0B) aLambdaS54S0210000_30.l0).LIZIZ();
            if (strLIZIZ2 != null) {
                C1460560o0B c1460560o0B = (C1460560o0B) aLambdaS54S0210000_30.l0;
                C1426940n7x c1426940n7x = (C1426940n7x) aLambdaS54S0210000_30.l1;
                String strLIZ = c1460560o0B.LIZ();
                if (LynxVideoManagerKt.isNotNullOrEmpty(strLIZ)) {
                    PublicScreenConfig$MessageModelType publicScreenConfig$MessageModelType = PublicScreenConfig$MessageModelType.JSB_CUSTOM_VIEW;
                    Integer numValueOf = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strLIZ));
                    Boolean boolLIZJ = c1460560o0B.LIZJ();
                    if (boolLIZJ != null) {
                        zBooleanValue2 = boolLIZJ.booleanValue();
                    } else {
                        zBooleanValue2 = false;
                    }
                    Boolean boolLIZLLL = c1460560o0B.LIZLLL();
                    if (boolLIZLLL != null) {
                        zBooleanValue3 = boolLIZLLL.booleanValue();
                    }
                    it.Y8(C1578450r4K.LIZ(null, PSMessageAction.UNKNOW, publicScreenConfig$MessageModelType, null, numValueOf, strLIZIZ2, zBooleanValue2, zBooleanValue3, false));
                } else {
                    PublicScreenConfig$MessageModelType publicScreenConfig$MessageModelType2 = PublicScreenConfig$MessageModelType.JSB_CUSTOM_VIEW;
                    Boolean boolLIZJ2 = c1460560o0B.LIZJ();
                    if (boolLIZJ2 != null) {
                        zBooleanValue = boolLIZJ2.booleanValue();
                    } else {
                        zBooleanValue = false;
                    }
                    Boolean boolLIZLLL2 = c1460560o0B.LIZLLL();
                    if (boolLIZLLL2 != null) {
                        zBooleanValue3 = boolLIZLLL2.booleanValue();
                    }
                    it.Y8(C1578450r4K.LIZ(null, PSMessageAction.UNKNOW, publicScreenConfig$MessageModelType2, null, null, strLIZIZ2, zBooleanValue, zBooleanValue3, false));
                }
                c1426940n7x.finishWithSuccess();
            }
        } else {
            ((C1426940n7x) aLambdaS54S0210000_30.l1).finishWithFailure();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS54S0210000_30 aLambdaS54S0210000_30, Object obj) {
        String str;
        boolean z;
        Object obj2;
        boolean z2;
        String str2;
        String str3;
        C1476950oQc addTask = (C1476950oQc) obj;
        Intrinsics.checkNotNullParameter(addTask, "$this$addTask");
        IntroduceCardWidget introduceCardWidget = (IntroduceCardWidget) aLambdaS54S0210000_30.l0;
        introduceCardWidget.d = false;
        InterfaceC2344361Gj1 interfaceC2344361Gj1 = (InterfaceC2344361Gj1) introduceCardWidget.f.getValue();
        if (interfaceC2344361Gj1 != null) {
            interfaceC2344361Gj1.requestDismiss(introduceCardWidget);
        }
        TrackMiniGameCardService trackMiniGameCardService = (TrackMiniGameCardService) ((AudienceMiniGameIntroCardService) aLambdaS54S0210000_30.l1).a.getService(TrackMiniGameCardService.class);
        C828130WTw c828130WTw = ((AudienceMiniGameIntroCardService) aLambdaS54S0210000_30.l1).f;
        if (c828130WTw != null) {
            str = c828130WTw.LIZJ;
        } else {
            str = null;
        }
        if (str != null && str.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        trackMiniGameCardService.getClass();
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(trackMiniGameCardService.LIZIZ());
        trackMiniGameCardService.LIZ(linkedHashMap);
        String str4 = "type1";
        if (z) {
            obj2 = "type1";
        } else {
            obj2 = "type2";
        }
        linkedHashMap.put("ad_show_type", obj2);
        iLiveLoggerLIZLLL.sendLog("livesdk_audience_ad_close", linkedHashMap, Room.class, C274780Aj3.class);
        long jCurrentTimeMillis = System.currentTimeMillis();
        AudienceMiniGameIntroCardService audienceMiniGameIntroCardService = (AudienceMiniGameIntroCardService) aLambdaS54S0210000_30.l1;
        long j = (jCurrentTimeMillis - audienceMiniGameIntroCardService.e) / 1000;
        TrackMiniGameCardService trackMiniGameCardService2 = (TrackMiniGameCardService) audienceMiniGameIntroCardService.a.getService(TrackMiniGameCardService.class);
        C828130WTw c828130WTw2 = ((AudienceMiniGameIntroCardService) aLambdaS54S0210000_30.l1).f;
        if (c828130WTw2 != null && (str3 = c828130WTw2.LIZJ) != null && str3.length() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        String duration = String.valueOf(j);
        boolean z3 = aLambdaS54S0210000_30.z2;
        trackMiniGameCardService2.getClass();
        Intrinsics.checkNotNullParameter(duration, "duration");
        ILiveLogger iLiveLoggerLIZLLL2 = C2359291HGy.LIZLLL();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.putAll(trackMiniGameCardService2.LIZIZ());
        trackMiniGameCardService2.LIZ(linkedHashMap2);
        if (!z2) {
            str4 = "type2";
        }
        linkedHashMap2.put("ad_show_type", str4);
        linkedHashMap2.put("duration", duration);
        if (z3) {
            str2 = "audience_close";
        } else {
            str2 = "show_end";
        }
        linkedHashMap2.put("close_type", str2);
        iLiveLoggerLIZLLL2.sendLog("livesdk_audience_ad_duration", linkedHashMap2, Room.class, C274780Aj3.class);
        AudienceMiniGameIntroCardService audienceMiniGameIntroCardService2 = (AudienceMiniGameIntroCardService) aLambdaS54S0210000_30.l1;
        audienceMiniGameIntroCardService2.f = null;
        audienceMiniGameIntroCardService2.e = 0L;
        ((IntroduceCardWidget) aLambdaS54S0210000_30.l0).LIZLLL(0L, new ALambdaS861S0100000_30(addTask, 395));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS54S0210000_30 aLambdaS54S0210000_30, Object obj) {
        Object next;
        boolean z;
        String str;
        InterfaceC912590ZkM featureManager;
        InterfaceC912590ZkM featureManager2;
        Disposable disposable;
        String selectedItem = (String) obj;
        Intrinsics.checkNotNullParameter(selectedItem, "selectedItem");
        NextLiveData<String> nextLiveDataLLILII = ((IMiddlewareAnchorVideoResolutionManager) C1566205xx.LIZ.LIZIZ(IMiddlewareAnchorVideoResolutionManager.class)).LLILII();
        if (Intrinsics.areEqual(nextLiveDataLLILII.getValue(), selectedItem)) {
            AnchorVideoResolutionManager.LIZ.getClass();
            AnchorVideoResolutionManager.LJIIZILJ("selected same resolution");
        } else {
            AnchorVideoResolutionManager.LIZ.getClass();
            Iterator it = AnchorVideoResolutionManager.LIZIZ().iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((C0ACJ) next).a, selectedItem)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            C0ACJ c0acj = (C0ACJ) next;
            AnchorVideoResolutionManager.LIZ.getClass();
            LiveMode liveModeLJIIJ = AnchorVideoResolutionManager.LJIIJ();
            LiveMode liveMode = LiveMode.VIDEO;
            if (liveModeLJIIJ == liveMode) {
                z = true;
            } else {
                z = false;
            }
            String str2 = "";
            if (!z || !C1446170ncy.LIZIZ()) {
                if (c0acj == null || !C1949407dZ.LIZ.getValue().getEnable()) {
                    str = "";
                } else {
                    ProbeState state = AnchorVideoResolutionManager.LIZJ().getState();
                    ProbeState probeState = ProbeState.SUCCESS;
                    String str3 = ProfileManager.VERSION;
                    str = "0";
                    if (state == probeState) {
                        boolean zAreEqual = Intrinsics.areEqual(AnchorVideoResolutionManager.LIZJ().getProbeRecommendResolution(), c0acj.b);
                        C1447420nez c1447420nez = C1447420nez.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("is select probe resolution ");
                        sb.append(zAreEqual);
                        c1447420nez.LJFF(StringBuilderCache.release(sb));
                        if (!zAreEqual) {
                            str3 = "0";
                        }
                    } else if (C279740Ar3.LIZ(AnchorVideoResolutionManager.LIZJ().getState(), ProbeState.ERROR, ProbeState.START, ProbeState.NONE)) {
                        boolean zAreEqual2 = Intrinsics.areEqual(AnchorVideoResolutionManager.LJIILLIIL(), c0acj.b);
                        if (!zAreEqual2) {
                            str3 = "0";
                        }
                        C1447420nez c1447420nez2 = C1447420nez.LIZ;
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("is select default resolution ");
                        sb2.append(zAreEqual2);
                        c1447420nez2.LJFF(StringBuilderCache.release(sb2));
                    }
                    str = str3;
                }
                AnchorVideoResolutionManager.LJIJI((Room) aLambdaS54S0210000_30.l1, "livesdk_anchor_definition_setting", selectedItem, str);
            }
            if (c0acj != null && !Intrinsics.areEqual(c0acj.b, AnchorVideoResolutionManager.LJII)) {
                if (aLambdaS54S0210000_30.z2) {
                    Room room = (Room) aLambdaS54S0210000_30.l1;
                    if (((Context) aLambdaS54S0210000_30.l0) != null && room != null) {
                        HashMap map = new HashMap();
                        map.put("resolution_key", c0acj.b);
                        String idStr = room.getIdStr();
                        if (idStr != null) {
                            str2 = idStr;
                        }
                        map.put("room_id", str2);
                        map.put("stream_id", room.getStreamIdStr());
                        Disposable disposable2 = AnchorVideoResolutionManager.LJFF;
                        if (disposable2 != null && !disposable2.isDisposed() && (disposable = AnchorVideoResolutionManager.LJFF) != null) {
                            disposable.dispose();
                        }
                        AnchorVideoResolutionManager.LJFF = ((AnchorVideoResolutionManager.ResolutionApi) LiveClient.get().getService(AnchorVideoResolutionManager.ResolutionApi.class)).changeResolution(map).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS488S0200000_15(c0acj, room, 1), 21), new AConsumerS117S0100000_30((Function1) new ALambdaS899S0100000_15(room, 5), 21));
                    }
                } else {
                    AnchorVideoResolutionManager.LJIL(c0acj.b);
                    if (C1446170ncy.LIZIZ() && AnchorVideoResolutionManager.LJIIJ() == liveMode) {
                        ToastUtil.centerToast("开播清晰度已设为".concat(AnchorVideoResolutionManager.LJIILIIL(AnchorVideoResolutionManager.LJII)));
                        AnchorVideoResolutionManager.LJIIIIZZ = true;
                        AnchorVideoResolutionManager.LJIIIZ = c0acj.b;
                        String str4 = AnchorVideoResolutionManager.LJII;
                        if (str4.length() == 0) {
                            str4 = "empty";
                        }
                        IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                        if (iFeatureService != null && (featureManager = iFeatureService.getFeatureManager()) != null) {
                            featureManager.LJIILL("memory_broadcast_resolution_key", str4, FeatureType.MONITOR);
                        }
                    } else {
                        AnchorVideoResolutionManager.LJIJJLI(AnchorVideoResolutionManager.LJII);
                    }
                    AnchorVideoResolutionManager.LJIJ((Room) aLambdaS54S0210000_30.l1, "anchor_change");
                    if (((Room) aLambdaS54S0210000_30.l1) != null && !Intrinsics.areEqual(nextLiveDataLLILII.getValue(), c0acj.a)) {
                        ToastUtil.centerToast("已切换到" + ((String) CollectionsKt___CollectionsKt.firstOrNull(StringsKt__StringsKt.split$default((CharSequence) c0acj.a, new String[]{" "}, false, 0, 6, (Object) null))));
                    }
                }
                IFeatureService iFeatureService2 = (IFeatureService) ServiceManager.getService(IFeatureService.class);
                if (iFeatureService2 != null && (featureManager2 = iFeatureService2.getFeatureManager()) != null) {
                    featureManager2.LJIILL("anchor_push_resolution", AnchorVideoResolutionManager.LJII, FeatureType.MONITOR);
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS54S0210000_30 aLambdaS54S0210000_30, Object obj) throws JSONException {
        boolean z;
        String json;
        boolean z2;
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ;
        RoomCreateInfo.CreatePageConfig createPageConfig;
        Map<String, RoomCreateInfo.TabConfig> map;
        RoomCreateInfo.TabConfig tabConfig;
        List<RoomCreateInfo.ConfigItem> list;
        RoomCreateInfo.GroupConfig groupConfig;
        List<RoomCreateInfo.ConfigItem> list2;
        InterfaceC1162304Zu interfaceC1162304Zu;
        R r;
        C941030aUE c941030aUE = (C941030aUE) obj;
        if (c941030aUE != null && (r = c941030aUE.extra) != 0) {
            long j = r.now;
            RoomCreateInfo roomCreateInfo = (RoomCreateInfo) c941030aUE.data;
            if (roomCreateInfo != null) {
                roomCreateInfo.p1 = Long.valueOf(j - System.currentTimeMillis());
            }
        }
        Boolean bool = null;
        if (c941030aUE.data != 0) {
            PreviewWidgetContext previewWidgetContext = ((PreInitFragmentContext) aLambdaS54S0210000_30.l1).g;
            boolean z3 = false;
            boolean z4 = true;
            if (previewWidgetContext != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) previewWidgetContext.k.LIZ(previewWidgetContext, PreviewWidgetContext.I[7])) != null && ((Boolean) interfaceC1162304Zu.getValue()).booleanValue()) {
                C2359291HGy.LIZLLL().sendLog("livesdk_get_create_info_after_fragment_started");
            }
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_BROADCAST_IS_MEDIA;
            if (((RoomCreateInfo) c941030aUE.data).D && (ServiceManager.getService(IHostBusiness.class) == null || !((IHostBusiness) ServiceManager.getService(IHostBusiness.class)).isHotsoonR())) {
                z = true;
            } else {
                z = false;
            }
            Boolean boolValueOf = Boolean.valueOf(z);
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, boolValueOf);
            PreInitFragmentContext preInitFragmentContext = (PreInitFragmentContext) aLambdaS54S0210000_30.l1;
            InterfaceC1162304Zu interfaceC1162304Zu2 = (InterfaceC1162304Zu) preInitFragmentContext.k.LIZ(preInitFragmentContext, PreInitFragmentContext.s[1]);
            T data = c941030aUE.data;
            Intrinsics.checkNotNullExpressionValue(data, "data");
            interfaceC1162304Zu2.setValue(data);
            ((PreInitFragmentContext) aLambdaS54S0210000_30.l1).ll1().setValue(PreInitState.COMPLETE);
            Type type = new TypeToken<HashMap<String, RoomCreateInfo.PushStreamInfo>>() { // from class: X.0ndd
            }.getType();
            Map<Long, RoomCreateInfo.PushStreamInfo> map2 = ((RoomCreateInfo) c941030aUE.data).r;
            if (map2 != null) {
                json = GsonProtectorUtils.toJson(GsonHelper.get(), map2, type);
                Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            } else {
                json = "";
            }
            long jCurrentTimeMillis = System.currentTimeMillis() - ((Ref.LongRef) aLambdaS54S0210000_30.l0).element;
            String logId = String.valueOf(c941030aUE.logId);
            Intrinsics.checkNotNullParameter(logId, "logId");
            LiveBroadcastBaseMonitor.LJII("room_create_info_end");
            C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_FETCH_PREVIEW_CREATE_INFO, null, null, "preview");
            c944660aa5LIZJ.LJIILIIL(0);
            c944660aa5LIZJ.LJIIIIZZ(logId, "log_id");
            c944660aa5LIZJ.LJIIIIZZ(json, "push_stream_info");
            c944660aa5LIZJ.LJII(jCurrentTimeMillis);
            c944660aa5LIZJ.LIZ().LIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetch roomCreateInfo success: ");
            sb.append(c941030aUE.logId);
            ALogger.d("PreInitFragmentContext", StringBuilderCache.release(sb));
            ((PreInitFragmentContext) aLambdaS54S0210000_30.l1).getClass();
            RoomCreateInfo roomCreateInfo2 = (RoomCreateInfo) c941030aUE.data;
            if (roomCreateInfo2 != null && (createPageConfig = roomCreateInfo2.H1) != null && (map = createPageConfig.a) != null && (tabConfig = map.get("mobile_game")) != null && (list = tabConfig.a) != null) {
                z2 = false;
                for (RoomCreateInfo.ConfigItem configItem : list) {
                    if (!Intrinsics.areEqual(configItem.c, "游戏")) {
                        List<RoomCreateInfo.GroupConfig> list3 = configItem.n;
                        if (list3 != null && (groupConfig = (RoomCreateInfo.GroupConfig) CollectionsKt___CollectionsKt.getOrNull(list3, 0)) != null && (list2 = groupConfig.b) != null) {
                            Iterator<T> it = list2.iterator();
                            while (it.hasNext()) {
                                if (Intrinsics.areEqual(((RoomCreateInfo.ConfigItem) it.next()).c, "游戏")) {
                                }
                            }
                        }
                    }
                    z2 = true;
                }
            } else {
                z2 = false;
            }
            JSONObject jSONObject = new JSONObject();
            try {
                Result.m1866constructorimpl(jSONObject.put("has_game_icon", z2));
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.bro.vie1.pre184", "mogatra1e", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
            ILiveGameTraceMonitor gameTraceMonitor = TTLiveSDKContext.getLiveService().getGameTraceMonitor();
            if (gameTraceMonitor != null) {
                gameTraceMonitor.reportTraceEvent("live_promote", "promote_before_live", "preview_toolbar_request", null, null, String.valueOf(c941030aUE.logId), null, null, jSONObject);
            }
            if (aLambdaS54S0210000_30.z2) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("force set roomCreateInfo:");
                if (((PreInitFragmentContext) aLambdaS54S0210000_30.l1).g != null) {
                    z4 = false;
                }
                sb2.append(z4);
                ALogger.d("PreInitFragmentContext", StringBuilderCache.release(sb2));
            }
            PreInitFragmentContext preInitFragmentContext2 = (PreInitFragmentContext) aLambdaS54S0210000_30.l1;
            C1463590o54 c1463590o54 = ((RoomCreateInfo) c941030aUE.data).f5573Y;
            preInitFragmentContext2.getClass();
            if (c1463590o54 != null) {
                PluginProperty<Boolean> pluginProperty2 = LivePluginProperties.LIVE_GEN_PLAY_OPEN;
                Boolean boolValueOf2 = Boolean.valueOf(c1463590o54.a);
                pluginProperty2.getClass();
                C289910BHu.LJ(pluginProperty2, boolValueOf2);
                PluginProperty<Boolean> pluginProperty3 = LivePluginProperties.LIVE_PLAY_AUTO_PUBLISH;
                Boolean boolValueOf3 = Boolean.valueOf(c1463590o54.b);
                pluginProperty3.getClass();
                C289910BHu.LJ(pluginProperty3, boolValueOf3);
                PluginProperty<Boolean> pluginProperty4 = LivePluginProperties.LIVE_PLAY_AUTO_SYNC_TO_XT;
                Boolean boolValueOf4 = Boolean.valueOf(c1463590o54.c);
                pluginProperty4.getClass();
                C289910BHu.LJ(pluginProperty4, boolValueOf4);
                PluginProperty<Boolean> pluginProperty5 = LivePluginProperties.LIVE_COMMERCE_REPLAY_SWITCH_ENABLE;
                Boolean boolValueOf5 = Boolean.valueOf(c1463590o54.d);
                pluginProperty5.getClass();
                C289910BHu.LJ(pluginProperty5, boolValueOf5);
                PluginProperty<Boolean> pluginProperty6 = LivePluginProperties.LIVE_REPLAY_PRODUCT_EXPOSIT_SWITCH_ENABLE;
                Boolean boolValueOf6 = Boolean.valueOf(c1463590o54.e);
                pluginProperty6.getClass();
                C289910BHu.LJ(pluginProperty6, boolValueOf6);
                PluginProperty<Boolean> pluginProperty7 = LivePluginProperties.LIVE_GEN_PLAY_BACKUP_REAL_TIME_PLAYBACK_IS_OPEN;
                Boolean boolValueOf7 = Boolean.valueOf(c1463590o54.f);
                pluginProperty7.getClass();
                C289910BHu.LJ(pluginProperty7, boolValueOf7);
            }
            C04QB hostService = TTLiveSDKContext.getHostService();
            if (hostService != null && (interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) hostService).LJIIIIZZ()) != null) {
                C2537909qI c2537909qI = ((RoomCreateInfo) c941030aUE.data).L1;
                if (c2537909qI != null) {
                    z3 = c2537909qI.a;
                }
                ((UserCenter) interfaceC1485280oe3LJIIIIZZ).LJI = new C930600aDP(z3);
            }
            C936910aNa.LJIIIIZZ("ttlive_create_room_route_all", 20, null);
        } else {
            ((PreInitFragmentContext) aLambdaS54S0210000_30.l1).ll1().setValue(PreInitState.ERROR);
            LiveBroadcastBaseMonitor.LJI(-999, "fatal network error: roomCreateInfo null", String.valueOf(c941030aUE.logId), null);
            ALogger.e("PreInitFragmentContext", "fatal network error: roomCreateInfo null");
        }
        RoomCreateInfo roomCreateInfo3 = (RoomCreateInfo) c941030aUE.data;
        if (roomCreateInfo3 != null) {
            bool = roomCreateInfo3.l;
        }
        C1443890nZI.LIZIZ(bool);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S0210000_30(AudienceExplainCardContextService audienceExplainCardContextService, boolean z, ShelfInfo shelfInfo, int i) {
        super(1);
        this.$t = i;
        this.l1 = audienceExplainCardContextService;
        this.z2 = z;
        this.l0 = shelfInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS54S0210000_30(AudienceExplainCardContextService audienceExplainCardContextService, AudienceExplainCardContextService audienceExplainCardContextService2, boolean z, AudienceExplainCardWidget<C1470520oGF> audienceExplainCardWidget) {
        super(1);
        this.$t = audienceExplainCardWidget;
        this.l1 = audienceExplainCardContextService;
        this.z2 = audienceExplainCardContextService2;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S0210000_30(Room room, boolean z, Context context, int i) {
        super(1);
        this.$t = i;
        this.l1 = room;
        this.z2 = z;
        this.l0 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS54S0210000_30(AudienceShelfInfoService audienceShelfInfoService, AudienceShelfInfoService audienceShelfInfoService2, boolean z, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.l1 = audienceShelfInfoService;
        this.z2 = audienceShelfInfoService2;
        this.l0 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS54S0210000_30(AudienceExplainCardWidget audienceExplainCardWidget, AudienceExplainCardWidget<C1470520oGF> audienceExplainCardWidget2, boolean z, AudienceExplainCardContextService audienceExplainCardContextService) {
        super(1);
        this.$t = audienceExplainCardContextService;
        this.l0 = audienceExplainCardWidget;
        this.z2 = audienceExplainCardWidget2;
        this.l1 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S0210000_30(OPPluginMoreDialog oPPluginMoreDialog, OPPluginMoreDialog oPPluginMoreDialog2, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = oPPluginMoreDialog;
        this.l0 = oPPluginMoreDialog2;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S0210000_30(PreInitFragmentContext preInitFragmentContext, Ref.LongRef longRef, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = preInitFragmentContext;
        this.l0 = longRef;
        this.z2 = z;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS54S0210000_30(AudienceExplainCardContextService audienceExplainCardContextService, ShelfInfo shelfInfo, boolean z, int i) {
        super(1);
        this.$t = i;
        this.l1 = audienceExplainCardContextService;
        this.l0 = shelfInfo;
        this.z2 = z;
    }
}
