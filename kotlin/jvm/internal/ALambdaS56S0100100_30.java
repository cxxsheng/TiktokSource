package kotlin.jvm.internal;

import X.C04YG;
import X.C05GY;
import X.C0PAZ;
import X.C0PBD;
import X.C0PDI;
import X.C1162004Zr;
import X.C12M5;
import X.C1428350nAE;
import X.C1430760nE7;
import X.C1449190nhq;
import X.C1458040nw7;
import X.C1460160nzX;
import X.C1460190nza;
import X.C1461840o2F;
import X.C1464410o6O;
import X.C1465630o8M;
import X.C1467230oAw;
import X.C1467260oAz;
import X.C1468070oCI;
import X.C1468090oCK;
import X.C1474060oLx;
import X.C1476950oQc;
import X.C1480830oWs;
import X.C1480840oWt;
import X.C1484770odE;
import X.C1621630sBy;
import X.C189F;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C289910BHu;
import X.C302980BnR;
import X.C639220OvV;
import X.C644610PAa;
import X.C828130WTw;
import X.C936910aNa;
import X.C941030aUE;
import X.C944660aa5;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1162704Zy;
import X.InterfaceC1477200oR1;
import X.InterfaceC1478430oT0;
import X.InterfaceC1616790s4A;
import X.InterfaceC1702306eo;
import X.InterfaceC1702406ep;
import X.InterfaceC639290Ovc;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import android.os.SystemClock;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.BroadcastCastManager;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcast.bgbroadcast.game.floatwindow.observer.NewLinkMicMessgeObserver;
import com.bytedance.android.live.broadcast.cast.view.CastFloatDialog;
import com.bytedance.android.live.broadcast.model.AudioInteractMode;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModelHelper;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.broadcast.preview.container.PreviewVisibilityServiceWidget;
import com.bytedance.android.live.broadcast.preview.ui.replay.ReplayToolbarVisibilitySettingBehavior;
import com.bytedance.android.live.broadcast.toolbar.item.PreviewVideoTalkRoomToolbarItem;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceBottomFuncViewModel;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceChooseViewModel;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceSettingViewModel;
import com.bytedance.android.live.broadcast.viewmodel.PreviewAudioInteractModeViewModel;
import com.bytedance.android.live.broadcast.widget.PreviewAudioRoomLayoutWidget;
import com.bytedance.android.live.broadcastgame.AudienceInteractPlayBehavior;
import com.bytedance.android.live.broadcastgame.AudienceMagicBoxBehavior;
import com.bytedance.android.live.broadcastgame.api.InteractGameContext;
import com.bytedance.android.live.broadcastgame.api.interactgame.InteractGameLocalStatusUtils;
import com.bytedance.android.live.broadcastgame.api.openplatform.OpenPlatformMonitorUtils;
import com.bytedance.android.live.broadcastgame.api.xplay.XplayScene;
import com.bytedance.android.live.broadcastgame.opengame.dialog.control.OpenControlCenterDialog;
import com.bytedance.android.live.broadcastgame.opengame.openapi.CloudCallContainerMethod;
import com.bytedance.android.live.broadcastgame.opengame.service.AudienceMiniGameIntroCardService;
import com.bytedance.android.live.broadcastgame.openplatform.miniapp.card.IntroduceCardWidget;
import com.bytedance.android.live.broadcastgame.xplay.IXplayCoreService;
import com.bytedance.android.live.broadcastgame.xplay.XplayErrorCode;
import com.bytedance.android.live.broadcastgame.xplay.XplayException;
import com.bytedance.android.live.broadcastgame.xplay.XplayMonitorSession;
import com.bytedance.android.live.broadcastgame.xplay.XplayPanelService;
import com.bytedance.android.live.broadcastgame.xplay.screendetect.XplayAudienceScreenDetector;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.core.network.CustomApiServerException;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.miniappaudience.explaincard.atmosphere.hot.MiniAppHotAtmosphereView;
import com.bytedance.android.live.openplatform.impl.minigameanchor.applog.AnchorMiniGameAppLogContextService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.interact.model.ILinkmicSetting;
import com.bytedance.android.livesdk.chatroom.model.interact.IAudienceSetting;
import com.bytedance.android.livesdk.chatroom.model.interact.IInitInfoSetting;
import com.bytedance.android.livesdk.chatroom.model.interact.ILinkmicInitInfoContent;
import com.bytedance.android.livesdk.chatroom.model.interact.ISettingContent;
import com.bytedance.android.livesdk.chatroom.ui.RoomCenterDialog;
import com.bytedance.android.livesdk.chatroom.viewmodule.welfare.WelfareAnchorServiceWidget;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.utils.ErrorUtilsKt;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class ALambdaS56S0100100_30 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0100100_30(long j, C1468070oCI c1468070oCI, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = c1468070oCI;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0100100_30(long j, NewLinkMicMessgeObserver newLinkMicMessgeObserver, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = newLinkMicMessgeObserver;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0100100_30(long j, StartLiveViewModelHelper startLiveViewModelHelper, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = startLiveViewModelHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0100100_30(long j, PreviewAudioRoomLayoutWidget previewAudioRoomLayoutWidget, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = previewAudioRoomLayoutWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0100100_30(long j, AudienceMagicBoxBehavior audienceMagicBoxBehavior, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = audienceMagicBoxBehavior;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0100100_30(long j, CloudCallContainerMethod cloudCallContainerMethod, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = cloudCallContainerMethod;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0100100_30(C1458040nw7 c1458040nw7, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1458040nw7;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0100100_30(C1480830oWs c1480830oWs, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1480830oWs;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0100100_30(BroadcastCastManager broadcastCastManager, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = broadcastCastManager;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0100100_30(StartLiveViewModelHelper startLiveViewModelHelper, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = startLiveViewModelHelper;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0100100_30(PreviewVisibilityServiceWidget previewVisibilityServiceWidget, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = previewVisibilityServiceWidget;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0100100_30(ReplayToolbarVisibilitySettingBehavior replayToolbarVisibilitySettingBehavior, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = replayToolbarVisibilitySettingBehavior;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0100100_30(PreviewVideoTalkRoomToolbarItem previewVideoTalkRoomToolbarItem, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = previewVideoTalkRoomToolbarItem;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0100100_30(AnnounceSettingViewModel announceSettingViewModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = announceSettingViewModel;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0100100_30(PreviewAudioRoomLayoutWidget previewAudioRoomLayoutWidget, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = previewAudioRoomLayoutWidget;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0100100_30(AudienceMiniGameIntroCardService audienceMiniGameIntroCardService, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = audienceMiniGameIntroCardService;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0000: IPUT (r6 I:int), (r2 I:kotlin.jvm.internal.ALambdaS56S0100100_30) kotlin.jvm.internal.ALambdaS56S0100100_30.$t int, block:B:2:0x0000 */
    public ALambdaS56S0100100_30(IntroduceCardWidget introduceCardWidget, IntroduceCardWidget<C828130WTw> introduceCardWidget2, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = introduceCardWidget;
        this.j1 = introduceCardWidget2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0100100_30(MiniAppHotAtmosphereView miniAppHotAtmosphereView, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = miniAppHotAtmosphereView;
        this.j1 = j;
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
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return invoke$17(this, obj);
            case 18:
                return invoke$18(this, obj);
            case 19:
                return invoke$19(this, obj);
            case 20:
                return invoke$20(this, obj);
            case 21:
                return invoke$21(this, obj);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return invoke$22(this, obj);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return invoke$23(this, obj);
            case 24:
                return invoke$24(this, obj);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return invoke$25(this, obj);
            case 26:
                return invoke$26(this, obj);
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return invoke$27(this, obj);
            case 28:
                return invoke$28(this, obj);
            case 29:
                return invoke$29(this, obj);
            case 30:
                return invoke$30(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS56S0100100_30 aLambdaS56S0100100_30, Object obj) {
        if (((Long) obj).longValue() > aLambdaS56S0100100_30.j1) {
            ((NewLinkMicMessgeObserver) aLambdaS56S0100100_30.l0).LJFF(5);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS56S0100100_30 aLambdaS56S0100100_30, Object obj) {
        Throwable th = (Throwable) obj;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long j = aLambdaS56S0100100_30.j1;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJJIJL(j, th);
        ALogger.e(((PreviewAudioRoomLayoutWidget) aLambdaS56S0100100_30.l0).q, th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS56S0100100_30 aLambdaS56S0100100_30, Object obj) {
        C1476950oQc addTask = (C1476950oQc) obj;
        Intrinsics.checkNotNullParameter(addTask, "$this$addTask");
        IntroduceCardWidget introduceCardWidget = (IntroduceCardWidget) aLambdaS56S0100100_30.l0;
        introduceCardWidget.LIZLLL(aLambdaS56S0100100_30.j1, new ALambdaS555S0200000_30(introduceCardWidget, (IntroduceCardWidget<C828130WTw>) addTask, (C1476950oQc) 45));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS56S0100100_30 aLambdaS56S0100100_30, Object obj) {
        Long l = (Long) obj;
        C05GY c05gy = ((C1458040nw7) aLambdaS56S0100100_30.l0).c;
        if (c05gy != null) {
            long j = aLambdaS56S0100100_30.j1;
            Intrinsics.checkNotNull(l);
            c05gy.D1((int) (j - l.longValue()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS56S0100100_30 aLambdaS56S0100100_30, Object obj) {
        InterfaceC1478430oT0 italic = (InterfaceC1478430oT0) obj;
        Intrinsics.checkNotNullParameter(italic, "$this$italic");
        MiniAppHotAtmosphereView miniAppHotAtmosphereView = (MiniAppHotAtmosphereView) aLambdaS56S0100100_30.l0;
        long j = aLambdaS56S0100100_30.j1;
        miniAppHotAtmosphereView.getClass();
        italic.append(MiniAppHotAtmosphereView.LIZIZ(j));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS56S0100100_30 aLambdaS56S0100100_30, Object obj) {
        InterfaceC1478430oT0 size = (InterfaceC1478430oT0) obj;
        Intrinsics.checkNotNullParameter(size, "$this$size");
        size.LIZ(new ALambdaS56S0100100_30((MiniAppHotAtmosphereView) aLambdaS56S0100100_30.l0, aLambdaS56S0100100_30.j1, 24));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS56S0100100_30 aLambdaS56S0100100_30, Object obj) {
        if (((C941030aUE) obj).statusCode == 0) {
            ((WelfareAnchorServiceWidget) aLambdaS56S0100100_30.l0).c = aLambdaS56S0100100_30.j1;
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11a781);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS56S0100100_30 aLambdaS56S0100100_30, Object obj) {
        Throwable th = (Throwable) obj;
        AudienceInteractPlayBehavior audienceInteractPlayBehavior = (AudienceInteractPlayBehavior) aLambdaS56S0100100_30.l0;
        C1464410o6O c1464410o6OLIZJ = audienceInteractPlayBehavior.LIZJ(audienceInteractPlayBehavior.d);
        C1465630o8M c1465630o8MLIZLLL = ((AudienceInteractPlayBehavior) aLambdaS56S0100100_30.l0).LIZLLL();
        long jElapsedRealtime = SystemClock.elapsedRealtime() - aLambdaS56S0100100_30.j1;
        Intrinsics.checkNotNull(th);
        OpenPlatformMonitorUtils.LJFF(c1464410o6OLIZJ, c1465630o8MLIZLLL, 1, true, true, jElapsedRealtime, Integer.valueOf(C1428350nAE.LIZ(th)), "入口可见性请求失败，不展示入口", null, 256);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS56S0100100_30 aLambdaS56S0100100_30, Object obj) {
        String strRelease;
        Long l = (Long) obj;
        OpenControlCenterDialog openControlCenterDialog = (OpenControlCenterDialog) aLambdaS56S0100100_30.l0;
        RoomCenterDialog roomCenterDialog = openControlCenterDialog.a;
        String str = openControlCenterDialog.d;
        if (str != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append(' ');
            long j = aLambdaS56S0100100_30.j1;
            Intrinsics.checkNotNull(l);
            sb.append((j - l.longValue()) - 1);
            sb.append('s');
            strRelease = StringBuilderCache.release(sb);
        } else {
            strRelease = null;
        }
        roomCenterDialog.updateCenterButton(strRelease);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS56S0100100_30 aLambdaS56S0100100_30, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("call container error, duration = ");
        sb.append(System.currentTimeMillis() - aLambdaS56S0100100_30.j1);
        ALogger.i("CloudCallContainerMethod_realCall", StringBuilderCache.release(sb));
        ((CloudCallContainerMethod) aLambdaS56S0100100_30.l0).LJIJ(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS56S0100100_30 aLambdaS56S0100100_30, Object obj) {
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        if (c1430760nE7.statusCode == 0) {
            Context context = ((C1480830oWs) aLambdaS56S0100100_30.l0).context;
            long j = aLambdaS56S0100100_30.j1;
            SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(context);
            sharedPrefHelperLIZIZ.LJIIIZ(Long.valueOf(j), "live.pref.PREF_ANNOUNCEMENT_ID_SHOW_IN_HIGHLIGHT");
            sharedPrefHelperLIZIZ.LIZ();
            C1449190nhq.LIZJ(c1430760nE7.statusCode);
        } else {
            C1480840oWt.LIZ(((C1480830oWs) aLambdaS56S0100100_30.l0).context);
            C1449190nhq.LIZJ(c1430760nE7.statusCode);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS56S0100100_30 aLambdaS56S0100100_30, Object obj) {
        if (((C941030aUE) obj).statusCode == 0) {
            WelfareAnchorServiceWidget welfareAnchorServiceWidget = (WelfareAnchorServiceWidget) aLambdaS56S0100100_30.l0;
            welfareAnchorServiceWidget.c = aLambdaS56S0100100_30.j1;
            C1460190nza c1460190nzaLIZ = C1460160nzX.LIZ(welfareAnchorServiceWidget.dataCenter);
            c1460190nzaLIZ.LJIIL = true;
            DataCenter dataCenter = ((WelfareAnchorServiceWidget) aLambdaS56S0100100_30.l0).dataCenter;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("data_live_mini_app_commerce_status", c1460190nzaLIZ);
            }
            ((WelfareAnchorServiceWidget) aLambdaS56S0100100_30.l0).Jg(c1460190nzaLIZ);
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f11a781);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS56S0100100_30 aLambdaS56S0100100_30, Object obj) {
        Throwable th = (Throwable) obj;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ToastUtil.centerToast(R.string.__res_0x7f11b026);
        String strLLIZ = ((PreviewVisibilityServiceWidget) aLambdaS56S0100100_30.l0).LLIZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshSecretUser failed, cost [");
        sb.append(jCurrentTimeMillis - aLambdaS56S0100100_30.j1);
        sb.append("]ms ");
        sb.append(th);
        ALogger.e(strLLIZ, StringBuilderCache.release(sb), th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS56S0100100_30 aLambdaS56S0100100_30, Object obj) {
        Throwable th = (Throwable) obj;
        long jCurrentTimeMillis = System.currentTimeMillis();
        ToastUtil.centerToast(R.string.__res_0x7f11b026);
        String str = ((ReplayToolbarVisibilitySettingBehavior) aLambdaS56S0100100_30.l0).c;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("refreshSecretUser failed, cost [");
        sb.append(jCurrentTimeMillis - aLambdaS56S0100100_30.j1);
        sb.append("]ms ");
        sb.append(th);
        ALogger.e(str, StringBuilderCache.release(sb), th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS56S0100100_30 aLambdaS56S0100100_30, Object obj) {
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        ((AnnounceSettingViewModel) aLambdaS56S0100100_30.l0).ol1().setValue(Boolean.FALSE);
        Disposable disposable = ((AnnounceSettingViewModel) aLambdaS56S0100100_30.l0).F;
        if (disposable != null) {
            disposable.isDisposed();
            disposable.dispose();
        }
        int i = c1430760nE7.statusCode;
        ((AnnounceSettingViewModel) aLambdaS56S0100100_30.l0).getClass();
        if (i == 0) {
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_ANCHOR_HAS_PUBLISHED_ANNOUNCEMENT_HIGHHLIGHT;
            Boolean bool = Boolean.TRUE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
            C1484770odE.LIZ(((AnnounceSettingViewModel) aLambdaS56S0100100_30.l0).b);
            ((AnnounceSettingViewModel) aLambdaS56S0100100_30.l0).jl1(aLambdaS56S0100100_30.j1);
        } else {
            InterfaceC1616790s4A<String> interfaceC1616790s4AZk1 = ((AnnounceSettingViewModel) aLambdaS56S0100100_30.l0).Zk1();
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118feb);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            interfaceC1616790s4AZk1.LIZ(strLJJIII);
        }
        C1449190nhq.LIZJ(c1430760nE7.statusCode);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$14(kotlin.jvm.internal.ALambdaS56S0100100_30 r11, java.lang.Object r12) {
        /*
            X.12M5 r12 = (X.C12M5) r12
            java.lang.String r0 = "resp"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            long r7 = android.os.SystemClock.elapsedRealtime()
            long r0 = r11.j1
            long r7 = r7 - r0
            DATA r0 = r12.LIZJ
            X.0ADi r0 = (X.C263270ADi) r0
            java.util.List<X.0ADk> r1 = r0.LIZ
            java.lang.String r0 = "entranceInfoList"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.lang.Object r2 = kotlin.collections.CollectionsKt.firstOrNull(r1)
            X.0ADk r2 = (X.C263290ADk) r2
            r3 = 0
            if (r2 == 0) goto L37
            com.bytedance.android.livesdk.message.model.AudienceEntranceInfo r1 = r2.LIZ
            if (r1 == 0) goto L64
            r0 = 1
            X.0o8g r1 = X.C1468340oCj.LIZ(r1, r0)
        L2b:
            boolean r0 = r2.LIZIZ
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            kotlin.Pair r2 = kotlin.TuplesKt.to(r1, r0)
            if (r2 != 0) goto L3d
        L37:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            kotlin.Pair r2 = kotlin.TuplesKt.to(r3, r0)
        L3d:
            java.lang.Object r1 = r11.l0
            com.bytedance.android.live.broadcastgame.AudienceMagicBoxBehavior r1 = (com.bytedance.android.live.broadcastgame.AudienceMagicBoxBehavior) r1
            X.0o8g r0 = r1.e
            X.0o6O r3 = r1.LIZIZ(r0)
            java.lang.Object r0 = r11.l0
            com.bytedance.android.live.broadcastgame.AudienceMagicBoxBehavior r0 = (com.bytedance.android.live.broadcastgame.AudienceMagicBoxBehavior) r0
            X.0o8M r4 = r0.LIZJ()
            r5 = 0
            java.lang.Object r0 = r2.getSecond()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            r9 = 0
            java.lang.String r11 = r12.logId
            r12 = 96
            r10 = r9
            com.bytedance.android.live.broadcastgame.api.openplatform.OpenPlatformMonitorUtils.LJIIIIZZ(r3, r4, r5, r6, r7, r9, r10, r11, r12)
            return r2
        L64:
            r1 = r3
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS56S0100100_30.invoke$14(kotlin.jvm.internal.ALambdaS56S0100100_30, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS56S0100100_30 aLambdaS56S0100100_30, Object obj) {
        C1476950oQc addTask = (C1476950oQc) obj;
        Intrinsics.checkNotNullParameter(addTask, "$this$addTask");
        ((AudienceMiniGameIntroCardService) aLambdaS56S0100100_30.l0).d.add(Single.timer(aLambdaS56S0100100_30.j1, TimeUnit.SECONDS).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30((AudienceMiniGameIntroCardService) aLambdaS56S0100100_30.l0, 635), 291), new AConsumerS117S0100000_30((Function1) AFLambdaS383S0000000_25.get$arr$(65), 291)));
        addTask.LIZIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS56S0100100_30 aLambdaS56S0100100_30, Object obj) throws JSONException {
        boolean z;
        String prompt;
        IInteractService iInteractService;
        C0PBD linkMicGameFullLinkMonitor;
        Throwable t2 = (Throwable) obj;
        Intrinsics.checkNotNullParameter(t2, "t");
        if (C1428350nAE.LIZ(t2) != 4014033 && C1428350nAE.LIZ(t2) != 4014047) {
            z = true;
        } else {
            z = false;
        }
        ApiServerException apiServerException = null;
        C1467230oAw c1467230oAwLIZ = C1467260oAz.LIZ(XplayErrorCode.REQUEST_APP_START_FAILED, null, null, t2);
        if (t2 instanceof CustomApiServerException) {
            apiServerException = (ApiServerException) t2;
        }
        String str = "";
        if (apiServerException == null || (prompt = apiServerException.getPrompt()) == null) {
            prompt = "";
        }
        XplayException xplayException = new XplayException(c1467230oAwLIZ, z, prompt);
        XplayMonitorSession xplayMonitorSession = ((XplayPanelService) aLambdaS56S0100100_30.l0).g;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS56S0100100_30.j1;
        xplayMonitorSession.getClass();
        int iLIZ = C1428350nAE.LIZ(t2);
        String strErrorMsg = ErrorUtilsKt.errorMsg(t2);
        if (strErrorMsg != null) {
            str = strErrorMsg;
        }
        xplayMonitorSession.LJII(0, iLIZ, str);
        if (xplayMonitorSession.a.LJFF == XplayScene.TalkRoom && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (linkMicGameFullLinkMonitor = iInteractService.getLinkMicGameFullLinkMonitor()) != null) {
            linkMicGameFullLinkMonitor.LIZJ(LinkMonitorData.OpenApiAppStart, jCurrentTimeMillis, t2, null);
        }
        return Single.error(xplayException);
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS56S0100100_30 aLambdaS56S0100100_30, Object obj) {
        IInteractService iInteractService;
        C0PBD linkMicGameFullLinkMonitor;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C1467230oAw c1467230oAwLIZ = C1467260oAz.LIZ(XplayErrorCode.REQUEST_APP_TOKEN_FAILED, null, null, it);
        XplayMonitorSession xplayMonitorSession = ((XplayPanelService) aLambdaS56S0100100_30.l0).g;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS56S0100100_30.j1;
        xplayMonitorSession.getClass();
        if (xplayMonitorSession.a.LJFF == XplayScene.TalkRoom && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (linkMicGameFullLinkMonitor = iInteractService.getLinkMicGameFullLinkMonitor()) != null) {
            linkMicGameFullLinkMonitor.LIZJ(LinkMonitorData.OpenApiRequestToken, jCurrentTimeMillis, it, null);
        }
        return Single.error(new XplayException(c1467230oAwLIZ, true, ""));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS56S0100100_30 aLambdaS56S0100100_30, Object obj) {
        String strLIZJ;
        IInteractService iInteractService;
        C0PBD linkMicGameFullLinkMonitor;
        C644610PAa c644610PAaLIZIZ;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        ((XplayPanelService) aLambdaS56S0100100_30.l0).h = ((C0PDI) extraResponse.LIZJ).LIZIZ();
        ((XplayPanelService) aLambdaS56S0100100_30.l0).i = ((C0PDI) extraResponse.LIZJ).LIZ();
        IXplayCoreService iXplayCoreService = ((XplayPanelService) aLambdaS56S0100100_30.l0).c;
        C0PAZ c0pazLIZ = ((C0PDI) extraResponse.LIZJ).LIZ();
        if (c0pazLIZ != null && (c644610PAaLIZIZ = c0pazLIZ.LIZIZ()) != null) {
            strLIZJ = c644610PAaLIZIZ.LIZJ();
        } else {
            strLIZJ = null;
        }
        iXplayCoreService.setRtcExtInfo(strLIZJ);
        XplayMonitorSession xplayMonitorSession = ((XplayPanelService) aLambdaS56S0100100_30.l0).g;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS56S0100100_30.j1;
        String logId = extraResponse.logId;
        xplayMonitorSession.getClass();
        Intrinsics.checkNotNullParameter(logId, "logId");
        if (xplayMonitorSession.a.LJFF == XplayScene.TalkRoom && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (linkMicGameFullLinkMonitor = iInteractService.getLinkMicGameFullLinkMonitor()) != null) {
            linkMicGameFullLinkMonitor.LIZIZ(LinkMonitorData.OpenApiRequestToken, jCurrentTimeMillis, logId, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS56S0100100_30 aLambdaS56S0100100_30, Object obj) {
        C1468090oCK it = (C1468090oCK) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((C1468070oCI) aLambdaS56S0100100_30.l0).g.postValue(it);
        long jCurrentTimeMillis = (System.currentTimeMillis() - aLambdaS56S0100100_30.j1) / 1000;
        OpenPlatformContext openPlatformContext = ((C1468070oCI) aLambdaS56S0100100_30.l0).k;
        if (openPlatformContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("openPlatformContext");
            openPlatformContext = null;
        }
        AnchorMiniGameAppLogContextService anchorMiniGameAppLogContextService = (AnchorMiniGameAppLogContextService) openPlatformContext.LIZIZ(AnchorMiniGameAppLogContextService.class);
        HashMap<String, String> map = new HashMap<>();
        map.put("screen_split_rate", "0.3");
        map.put("result", "success");
        map.put("duration", String.valueOf(jCurrentTimeMillis));
        anchorMiniGameAppLogContextService.reportLiveRoomMgAppLog("livesdk_anchor_mg_landingpage_load_result", map);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS56S0100100_30 aLambdaS56S0100100_30, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        long jCurrentTimeMillis = (System.currentTimeMillis() - aLambdaS56S0100100_30.j1) / 1000;
        OpenPlatformContext openPlatformContext = ((C1468070oCI) aLambdaS56S0100100_30.l0).k;
        if (openPlatformContext == null) {
            Intrinsics.throwUninitializedPropertyAccessException("openPlatformContext");
            openPlatformContext = null;
        }
        AnchorMiniGameAppLogContextService anchorMiniGameAppLogContextService = (AnchorMiniGameAppLogContextService) openPlatformContext.LIZIZ(AnchorMiniGameAppLogContextService.class);
        HashMap<String, String> map = new HashMap<>();
        map.put("screen_split_rate", "0.3");
        map.put("result", "fail");
        map.put("duration", String.valueOf(jCurrentTimeMillis));
        map.put(PushMessageHelper.ERROR_TYPE, "data");
        anchorMiniGameAppLogContextService.reportLiveRoomMgAppLog("livesdk_anchor_mg_landingpage_load_result", map);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS56S0100100_30 aLambdaS56S0100100_30, Object obj) throws JSONException {
        C12M5 c12m5 = (C12M5) obj;
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_FETCH_ROOM_CONTINUE, null, null, null);
        c944660aa5LIZJ.LJIILIIL(0);
        c944660aa5LIZJ.LJIIIIZZ(String.valueOf(((Room) c12m5.LIZJ).getId()), "room_id");
        c944660aa5LIZJ.LJII(System.currentTimeMillis() - aLambdaS56S0100100_30.j1);
        c944660aa5LIZJ.LIZ().LIZ();
        ((StartLiveViewModelHelper) aLambdaS56S0100100_30.l0).e.el1().setValue("success");
        StartLiveViewModel startLiveViewModel = ((StartLiveViewModelHelper) aLambdaS56S0100100_30.l0).e;
        C951570alE c951570alE = startLiveViewModel.W;
        KProperty<?>[] kPropertyArr = StartLiveViewModel.B4;
        InterfaceC1162304Zu interfaceC1162304Zu = (InterfaceC1162304Zu) c951570alE.LIZ(startLiveViewModel, kPropertyArr[43]);
        DATA data = c12m5.LIZJ;
        Intrinsics.checkNotNullExpressionValue(data, "data");
        interfaceC1162304Zu.setValue(data);
        StartLiveViewModel startLiveViewModel2 = ((StartLiveViewModelHelper) aLambdaS56S0100100_30.l0).e;
        ((InterfaceC1162304Zu) startLiveViewModel2.f5616X.LIZ(startLiveViewModel2, kPropertyArr[44])).setValue(Boolean.TRUE);
        C936910aNa.LJIIIIZZ("ttlive_create_room_route_all", 40, null);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS56S0100100_30 aLambdaS56S0100100_30, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        StartLiveViewModel startLiveViewModel = ((StartLiveViewModelHelper) aLambdaS56S0100100_30.l0).e;
        ((InterfaceC1162304Zu) startLiveViewModel.f5616X.LIZ(startLiveViewModel, StartLiveViewModel.B4[44])).setValue(Boolean.TRUE);
        JSONObject jSONObject = new JSONObject();
        if (th instanceof ApiServerException) {
            ApiException apiException = (ApiException) th;
            apiException.getErrorCode();
            BaseMonitor.LJIILJJIL(jSONObject, "error_code", String.valueOf(apiException.getErrorCode()));
        }
        ((StartLiveViewModelHelper) aLambdaS56S0100100_30.l0).e.el1().setValue("no");
        C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_FETCH_ROOM_CONTINUE, null, null, null);
        c944660aa5LIZJ.LJIILL(th);
        c944660aa5LIZJ.LJII(System.currentTimeMillis() - aLambdaS56S0100100_30.j1);
        c944660aa5LIZJ.LIZ().LIZ();
        BaseMonitor.LJIILJJIL(jSONObject, "error_msg", th.toString());
        C936910aNa.LJIIIIZZ("ttlive_create_room_route_all", 41, jSONObject);
        C936910aNa.LJIIIIZZ("ttlive_create_room_route_error", 41, jSONObject);
        ALogger.e("StartLiveViewModelHelper", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS56S0100100_30 aLambdaS56S0100100_30, Object obj) {
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        int i = c1430760nE7.statusCode;
        ((AnnounceChooseViewModel) aLambdaS56S0100100_30.l0).getClass();
        if (i == 0) {
            ALogger.i("ClickStickBtnAction", "it.statusCode == SUCCESS_CODE");
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_ANCHOR_HAS_PUBLISHED_ANNOUNCEMENT_HIGHHLIGHT;
            Boolean bool = Boolean.TRUE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
            Context context = ((AnnounceChooseViewModel) aLambdaS56S0100100_30.l0).b;
            long j = aLambdaS56S0100100_30.j1;
            if (context != null) {
                SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(context);
                sharedPrefHelperLIZIZ.LJIIIZ(Long.valueOf(j), "live.pref.PREF_ANNOUNCEMENT_ID_SHOW_IN_HIGHLIGHT");
                sharedPrefHelperLIZIZ.LIZ();
            }
            AnnounceChooseViewModel announceChooseViewModel = (AnnounceChooseViewModel) aLambdaS56S0100100_30.l0;
            C189F.LJIIIIZZ(announceChooseViewModel.i, announceChooseViewModel.G, new LinkedHashMap());
        } else {
            InterfaceC1616790s4A<String> interfaceC1616790s4AZk1 = ((AnnounceChooseViewModel) aLambdaS56S0100100_30.l0).Zk1();
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118feb);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            interfaceC1616790s4AZk1.LIZ(strLJJIII);
        }
        C1449190nhq.LIZJ(c1430760nE7.statusCode);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS56S0100100_30 aLambdaS56S0100100_30, Object obj) throws JSONException {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHl1;
        IInteractService iInteractService;
        C0PBD linkMicGameFullLinkMonitor;
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        C1461840o2F c1461840o2F = ((XplayPanelService) aLambdaS56S0100100_30.l0).b;
        C951570alE c951570alE = c1461840o2F.g;
        KProperty<?>[] kPropertyArr = C1461840o2F.j;
        ((InterfaceC1162304Zu) c951570alE.LIZ(c1461840o2F, kPropertyArr[5])).setValue(Integer.valueOf(((C1474060oLx) c1430760nE7.data).LIZIZ));
        C1461840o2F c1461840o2F2 = ((XplayPanelService) aLambdaS56S0100100_30.l0).b;
        InterfaceC1162304Zu interfaceC1162304Zu = (InterfaceC1162304Zu) c1461840o2F2.c.LIZ(c1461840o2F2, kPropertyArr[1]);
        String startId = ((C1474060oLx) c1430760nE7.data).LIZ;
        Intrinsics.checkNotNullExpressionValue(startId, "startId");
        interfaceC1162304Zu.setValue(startId);
        String startId2 = ((C1474060oLx) c1430760nE7.data).LIZ;
        Intrinsics.checkNotNullExpressionValue(startId2, "startId");
        InteractGameLocalStatusUtils.LIZJ("start_id", startId2);
        InteractGameLocalStatusUtils.LIZJ("open_conn_id", String.valueOf(((XplayPanelService) aLambdaS56S0100100_30.l0).k.LIZ));
        XplayMonitorSession xplayMonitorSession = ((XplayPanelService) aLambdaS56S0100100_30.l0).g;
        long jCurrentTimeMillis = System.currentTimeMillis() - aLambdaS56S0100100_30.j1;
        String logId = c1430760nE7.logId;
        Intrinsics.checkNotNullExpressionValue(logId, "logId");
        xplayMonitorSession.getClass();
        xplayMonitorSession.LJII(1, 0, "");
        if (xplayMonitorSession.a.LJFF == XplayScene.TalkRoom && (iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class)) != null && (linkMicGameFullLinkMonitor = iInteractService.getLinkMicGameFullLinkMonitor()) != null) {
            linkMicGameFullLinkMonitor.LIZIZ(LinkMonitorData.OpenApiAppStart, jCurrentTimeMillis, logId, null);
        }
        InteractGameContext.o.getClass();
        InteractGameContext interactGameContextLIZJ = InteractGameContext.Companion.LIZJ();
        if (interactGameContextLIZJ != null && (interfaceC1162204ZtHl1 = interactGameContextLIZJ.hl1()) != null) {
            interfaceC1162204ZtHl1.setValue(Boolean.TRUE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS56S0100100_30 aLambdaS56S0100100_30, Object obj) {
        C1430760nE7 c1430760nE7 = (C1430760nE7) obj;
        int i = c1430760nE7.statusCode;
        ((AnnounceBottomFuncViewModel) aLambdaS56S0100100_30.l0).getClass();
        if (i == 0) {
            ALogger.i("ClickStickBtnAction", "it.statusCode == SUCCESS_CODE");
            PluginProperty<Boolean> pluginProperty = LivePluginProperties.LIVE_ANCHOR_HAS_PUBLISHED_ANNOUNCEMENT_HIGHHLIGHT;
            Boolean bool = Boolean.TRUE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
            Context context = ((AnnounceBottomFuncViewModel) aLambdaS56S0100100_30.l0).b;
            long j = aLambdaS56S0100100_30.j1;
            if (context != null) {
                SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(context);
                sharedPrefHelperLIZIZ.LJIIIZ(Long.valueOf(j), "live.pref.PREF_ANNOUNCEMENT_ID_SHOW_IN_HIGHLIGHT");
                sharedPrefHelperLIZIZ.LIZ();
            }
            AnnounceBottomFuncViewModel announceBottomFuncViewModel = (AnnounceBottomFuncViewModel) aLambdaS56S0100100_30.l0;
            C189F.LJIIIIZZ(announceBottomFuncViewModel.j, announceBottomFuncViewModel.p, new LinkedHashMap());
            ((AnnounceBottomFuncViewModel) aLambdaS56S0100100_30.l0).bl1().LIZ("已设置在直播间、直播动态等优先展示");
            ((AnnounceBottomFuncViewModel) aLambdaS56S0100100_30.l0).Zk1().LIZ(bool);
        } else {
            InterfaceC1616790s4A<String> interfaceC1616790s4AAl1 = ((AnnounceBottomFuncViewModel) aLambdaS56S0100100_30.l0).al1();
            String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f118feb);
            Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
            interfaceC1616790s4AAl1.LIZ(strLJJIII);
        }
        C1449190nhq.LIZJ(c1430760nE7.statusCode);
        ((AnnounceBottomFuncViewModel) aLambdaS56S0100100_30.l0).Zk1().LIZ(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS56S0100100_30 aLambdaS56S0100100_30, Object obj) throws JSONException {
        Object obj2;
        int i;
        boolean z;
        String idString;
        String idStr;
        String str;
        int i2;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        String str2;
        User owner;
        InterfaceC1162204Zt<Room> room;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtAn1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIsCasting;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl12;
        BroadcastCastManager broadcastCastManager = (BroadcastCastManager) aLambdaS56S0100100_30.l0;
        C639220OvV c639220OvV = broadcastCastManager.b;
        if (c639220OvV != null) {
            long j = aLambdaS56S0100100_30.j1;
            int currentScene = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
            IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.LJIIJ(IPerformanceManager.class);
            Pair[] pairArr = new Pair[3];
            C04YG c04yg = RoomContext.R9;
            LiveMode value = null;
            RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL != null && (interfaceC1702306eoYl12 = roomContextLIZLLL.Yl1()) != null) {
                value = interfaceC1702306eoYl12.getValue();
            }
            pairArr[0] = TuplesKt.to("live_type", C1162004Zr.LIZ(value));
            String str3 = "single";
            if (currentScene == 0) {
                obj2 = "single";
            } else {
                obj2 = "multi";
            }
            pairArr[1] = TuplesKt.to("cast_scene", obj2);
            C639220OvV c639220OvV2 = broadcastCastManager.b;
            if (c639220OvV2 != null) {
                i = c639220OvV2.LIZ;
            } else {
                i = 0;
            }
            pairArr[2] = TuplesKt.to("cast_biz_value", C1162004Zr.LIZIZ(i));
            iPerformanceManager.onModuleStart("anchor_cast", MapsKt__MapsKt.mapOf(pairArr));
            InterfaceC1477200oR1 interfaceC1477200oR1 = c639220OvV.LJ;
            if (interfaceC1477200oR1 != null) {
                interfaceC1477200oR1.LIZIZ(c639220OvV);
            }
            C639220OvV c639220OvV3 = broadcastCastManager.b;
            if (c639220OvV3 != null && c639220OvV3.LIZ == 2) {
                z = true;
            } else {
                z = false;
            }
            broadcastCastManager.LJFF(true, z);
            broadcastCastManager.LIZIZ();
            CastFloatDialog.Companion.getClass();
            CastFloatDialog.shouldReportAreaShowWhenInit = true;
            broadcastCastManager.LIZ(c639220OvV);
            Room value2 = null;
            RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL2 != null && (interfaceC1162204ZtIsCasting = roomContextLIZLLL2.isCasting()) != null) {
                interfaceC1162204ZtIsCasting.setValue(Boolean.TRUE);
            }
            RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL3 != null && (interfaceC1162204ZtAn1 = roomContextLIZLLL3.An1()) != null) {
                interfaceC1162204ZtAn1.setValue(Boolean.TRUE);
            }
            ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).setLinkEverCast(j);
            InterfaceC639290Ovc interfaceC639290Ovc = c639220OvV.LJIIIZ;
            if (interfaceC639290Ovc != null) {
                interfaceC639290Ovc.LIZIZ();
            }
            C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_CAST_START_SUCCESS, "room", null, null);
            c944660aa5LIZJ.LIZJ(C1162004Zr.LIZIZ(c639220OvV.LIZ));
            c944660aa5LIZJ.LJIIIIZZ(c639220OvV, "castOptions");
            c944660aa5LIZJ.LIZ().LIZ();
            RoomContext roomContextLIZLLL4 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL4 != null && (room = roomContextLIZLLL4.getRoom()) != null) {
                value2 = room.getValue();
            }
            int currentScene2 = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene();
            ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
            Pair[] pairArr2 = new Pair[7];
            if (value2 != null && (owner = value2.getOwner()) != null) {
                idString = owner.getIdString();
            } else {
                idString = null;
            }
            pairArr2[0] = TuplesKt.to("anchor_id", String.valueOf(idString));
            if (value2 != null) {
                idStr = value2.getIdStr();
            } else {
                idStr = null;
            }
            pairArr2[1] = TuplesKt.to("room_id", String.valueOf(idStr));
            C639220OvV c639220OvV4 = broadcastCastManager.b;
            String str4 = "";
            if (c639220OvV4 == null || (str = c639220OvV4.LIZJ) == null) {
                str = "";
            }
            pairArr2[2] = TuplesKt.to("content_id", str);
            C639220OvV c639220OvV5 = broadcastCastManager.b;
            if (c639220OvV5 != null && (str2 = c639220OvV5.LIZLLL) != null) {
                str4 = str2;
            }
            pairArr2[3] = TuplesKt.to("content_name", str4);
            LiveMode value3 = null;
            RoomContext roomContextLIZLLL5 = C04YG.LIZLLL(c04yg, null, 0L, 3);
            if (roomContextLIZLLL5 != null && (interfaceC1702306eoYl1 = roomContextLIZLLL5.Yl1()) != null) {
                value3 = interfaceC1702306eoYl1.getValue();
            }
            pairArr2[4] = TuplesKt.to("live_type", C1162004Zr.LIZ(value3));
            if (currentScene2 != 0) {
                str3 = "multi";
            }
            pairArr2[5] = TuplesKt.to("cast_scene", str3);
            C639220OvV c639220OvV6 = broadcastCastManager.b;
            if (c639220OvV6 != null) {
                i2 = c639220OvV6.LIZ;
            } else {
                i2 = 0;
            }
            pairArr2[6] = TuplesKt.to("cast_biz_value", C1162004Zr.LIZIZ(i2));
            iLiveLoggerLIZLLL.sendLog("livesdk_anchor_screenprojection_screenpack_show", MapsKt__MapsKt.mapOf(pairArr2), C274780Aj3.class, Room.class);
            broadcastCastManager.c = SystemClock.elapsedRealtime();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS56S0100100_30 aLambdaS56S0100100_30, Object obj) {
        IAudienceSetting iAudienceSetting;
        List<ILinkmicSetting> settings;
        Object next;
        ISettingContent content;
        ILinkmicInitInfoContent linkmicInitInfoContent;
        IInitInfoSetting audioChatInitInfo;
        PropertyOwner propertyOwner;
        AudioInteractMode audioInteractMode;
        InterfaceC1702406ep<PreviewSourceParam> interfaceC1702406epVl1;
        PreviewSourceParam value;
        IInitInfoSetting iInitInfoSetting;
        Integer numValueOf;
        Integer checkFirstChatGroupLive;
        IInitInfoSetting iInitInfoSetting2;
        Integer numValueOf2;
        InterfaceC1162704Zy<Pair<Integer, Integer>> interfaceC1162704ZyRl1;
        Pair<Integer, Integer> value2;
        C12M5 c12m5 = (C12M5) obj;
        ((PreviewAudioRoomLayoutWidget) aLambdaS56S0100100_30.l0).getClass();
        PreviewDataContext.c.getClass();
        StartLiveViewModel startLiveViewModel = (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
        if (startLiveViewModel != null && (interfaceC1162704ZyRl1 = startLiveViewModel.rl1()) != null && (value2 = interfaceC1162704ZyRl1.getValue()) != null && value2.getFirst().intValue() > 0) {
            ALogger.i(((PreviewAudioRoomLayoutWidget) aLambdaS56S0100100_30.l0).q, "vlanscape intercept getSettings");
        } else {
            if (c12m5 != null && (iAudienceSetting = (IAudienceSetting) c12m5.LIZJ) != null && (settings = iAudienceSetting.getSettings()) != null) {
                Iterator<T> it = settings.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (((ILinkmicSetting) next).getKey() == 59) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                ILinkmicSetting iLinkmicSetting = (ILinkmicSetting) next;
                if (iLinkmicSetting != null && (content = iLinkmicSetting.getContent()) != null && (linkmicInitInfoContent = content.getLinkmicInitInfoContent()) != null && (audioChatInitInfo = linkmicInitInfoContent.getAudioChatInitInfo()) != null) {
                    PreviewAudioRoomLayoutWidget previewAudioRoomLayoutWidget = (PreviewAudioRoomLayoutWidget) aLambdaS56S0100100_30.l0;
                    previewAudioRoomLayoutWidget.z = audioChatInitInfo;
                    PreviewDataContext.c.getClass();
                    StartLiveViewModel startLiveViewModel2 = (StartLiveViewModel) C302980BnR.LIZ(StartLiveViewModel.class);
                    if (startLiveViewModel2 != null && (interfaceC1702406epVl1 = startLiveViewModel2.Vl1()) != null && (value = interfaceC1702406epVl1.getValue()) != null) {
                        int iIntValue = 21;
                        if (Intrinsics.areEqual(value.getEnterFrom(), "chat_group_live") && (checkFirstChatGroupLive = value.getCheckFirstChatGroupLive()) != null && checkFirstChatGroupLive.intValue() == 1) {
                            PluginProperty<Boolean> pluginProperty = LiveInfraPluginProperties.LJIIL;
                            if (!pluginProperty.LIZ().booleanValue()) {
                                C289910BHu.LJ(pluginProperty, Boolean.TRUE);
                                if (PreviewAudioRoomLayoutWidget.zh(value) && (iInitInfoSetting2 = previewAudioRoomLayoutWidget.z) != null) {
                                    Integer uiLayout = value.getUiLayout();
                                    if (uiLayout != null) {
                                        iIntValue = uiLayout.intValue();
                                    } else {
                                        IInitInfoSetting iInitInfoSetting3 = previewAudioRoomLayoutWidget.z;
                                        if (iInitInfoSetting3 != null && (numValueOf2 = Integer.valueOf(iInitInfoSetting3.getUiLayout())) != null) {
                                            iIntValue = numValueOf2.intValue();
                                        }
                                    }
                                    iInitInfoSetting2.setUiLayout(iIntValue);
                                }
                            }
                        } else if (PreviewAudioRoomLayoutWidget.zh(value) && (iInitInfoSetting = previewAudioRoomLayoutWidget.z) != null) {
                            Integer uiLayout2 = value.getUiLayout();
                            if (uiLayout2 != null) {
                                iIntValue = uiLayout2.intValue();
                            } else {
                                IInitInfoSetting iInitInfoSetting4 = previewAudioRoomLayoutWidget.z;
                                if (iInitInfoSetting4 != null && (numValueOf = Integer.valueOf(iInitInfoSetting4.getUiLayout())) != null) {
                                    iIntValue = numValueOf.intValue();
                                }
                            }
                            iInitInfoSetting.setUiLayout(iIntValue);
                        }
                    }
                    PreviewAudioInteractModeViewModel value3 = ((StartLiveViewModel) IPreviewWidget.DefaultImpls.LIZIZ(previewAudioRoomLayoutWidget, StartLiveViewModel.class).getValue()).al1().getValue();
                    if (value3 != null && (propertyOwner = value3.b) != null && (audioInteractMode = (AudioInteractMode) propertyOwner.c) != null) {
                        previewAudioRoomLayoutWidget.Ah(audioInteractMode, false);
                    }
                }
            }
            TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
            long j = aLambdaS56S0100100_30.j1;
            String str = c12m5.logId;
            talkRoomBusinessFullLinkMonitor.getClass();
            TalkRoomBusinessFullLinkMonitor.LJJIJLIJ(j, str);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:103:0x0197  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x019d  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x013b  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x013d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$7(kotlin.jvm.internal.ALambdaS56S0100100_30 r7, java.lang.Object r8) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS56S0100100_30.invoke$7(kotlin.jvm.internal.ALambdaS56S0100100_30, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x00f3  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0157  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x01cf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$23(kotlin.jvm.internal.ALambdaS56S0100100_30 r18, java.lang.Object r19) {
        /*
            Method dump skipped, instructions count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS56S0100100_30.invoke$23(kotlin.jvm.internal.ALambdaS56S0100100_30, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0100100_30(AnnounceChooseViewModel announceChooseViewModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = announceChooseViewModel;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0100100_30(AnnounceBottomFuncViewModel announceBottomFuncViewModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = announceBottomFuncViewModel;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0100100_30(OpenControlCenterDialog openControlCenterDialog, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = openControlCenterDialog;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0100100_30(XplayAudienceScreenDetector xplayAudienceScreenDetector, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = xplayAudienceScreenDetector;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0100100_30(WelfareAnchorServiceWidget welfareAnchorServiceWidget, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = welfareAnchorServiceWidget;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0100100_30(AudienceInteractPlayBehavior audienceInteractPlayBehavior, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = audienceInteractPlayBehavior;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0100100_30(C1468070oCI c1468070oCI, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c1468070oCI;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS56S0100100_30(XplayPanelService xplayPanelService, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = xplayPanelService;
        this.j1 = j;
    }
}
