package kotlin.jvm.internal;

import X.AbstractC21117617dj;
import X.C1148740ftF;
import X.C14RS;
import X.C1621630sBy;
import X.C1635710sYg;
import X.C1646760sqV;
import X.C1650070svq;
import X.C1650210sw4;
import X.C1650220sw5;
import X.C17L5;
import X.C17L8;
import X.C17ZJ;
import X.C17ZK;
import X.C21065417Ov;
import X.C21075617St;
import X.C21075717Su;
import X.C21108217cD;
import X.C21108317cE;
import X.C21109417cP;
import X.C21113817d7;
import X.C21114817dH;
import X.C21116117dU;
import X.C21117817dl;
import X.C21118917dw;
import X.C21198317qk;
import X.C21223317um;
import X.C21231917wA;
import X.C21232017wB;
import X.C21232117wC;
import X.C21232317wE;
import X.C21233017wL;
import X.C21239417xN;
import X.C21239517xO;
import X.C21241917xm;
import X.C21282418Ah;
import X.C289910BHu;
import X.InterfaceC1605870rmY;
import X.InterfaceC1614080rzn;
import X.InterfaceC21108417cF;
import X.InterfaceC21108517cG;
import X.InterfaceC21117017dd;
import X.InterfaceC289520BGh;
import X.InterfaceC957220auL;
import Y.ACallableS136S0200000_43;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.anya.BaseMVIDataStore;
import com.bytedance.android.anya.BaseMVIViewModel;
import com.bytedance.android.anya.internal.SubStatePropertyImpl;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.broadcast.dialog.AnnounceSettingDialog;
import com.bytedance.android.live.broadcast.viewmodel.AnnounceSettingViewModel;
import com.bytedance.android.live.commonui.LivePluginProperties;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.profit.fansclub.FansClubEntranceParams;
import com.bytedance.android.live.profit.format.voicechat.fragment.FormatVoiceChatFragment;
import com.bytedance.android.live.profit.format.voicechat.trace.VoiceChatTraceStep;
import com.bytedance.android.live.profit.redpacket.RedPacketHybridService;
import com.bytedance.android.livesdk.calendar.CalendarManager;
import com.bytedance.android.livesdk.chatroom.roommanage.LiveRoomManageAppLogger;
import com.bytedance.android.livesdk.chatroom.roommanage.common.RoomManageButton;
import com.bytedance.android.livesdk.gift.framework.base.GiftMVITraceListener;
import com.bytedance.android.livesdk.gift.framework.base.TraceExclude;
import com.bytedance.android.livesdk.gift.framework.base.tracejsonhelper.StringEscapeUtils;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.datastore.GiftPanelAssetDownloadDataStore;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVIComboView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVISearchComboView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.GiftMVIVerticalListView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.preload.GiftPanelViewPreloadService;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftPanelEffect;
import com.bytedance.android.livesdk.gift.platform.core.preview.viewmodel.PanelOperationState;
import com.bytedance.android.livesdk.gift.platform.core.preview.viewmodel.UgcGiftDialogViewModel;
import com.bytedance.android.livesdk.gift.platform.core.preview.viewmodel.UgcGiftPoolViewModel;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftPanelScope;
import com.bytedance.android.livesdk.interactivity.medialink.widget.presenter.MediaMultiLinkAudienceControlPresenter;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.LinkerMessage;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.announcement.OpenAnnounceSettingConfig;
import com.bytedance.android.livesdkapi.calendar.ICalendarManager;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.calendar.EventRecord;
import com.bytedance.timon.calendar.ICalendarEventCallback;
import com.bytedance.timon.calendar.ResultCode;
import com.bytedance.timon.calendar.TimonCalendarManager;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import com.ss.ugc.live.sdk.message.data.IMessage;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.TuplesKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public class ALambdaS568S0200000_43 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS568S0200000_43(InterfaceC1605870rmY interfaceC1605870rmY, FansClubEntranceParams fansClubEntranceParams, int i) {
        super(0);
        this.$t = i;
        this.l0 = interfaceC1605870rmY;
        this.l1 = fansClubEntranceParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS568S0200000_43(InterfaceC21108417cF interfaceC21108417cF, Function1 function1, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC21108417cF;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS568S0200000_43(InterfaceC21108517cG interfaceC21108517cG, Function1 function1, int i) {
        super(0);
        this.$t = i;
        this.l1 = interfaceC21108517cG;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS568S0200000_43(C21239417xN c21239417xN, User user, int i) {
        super(0);
        this.$t = i;
        this.l1 = c21239417xN;
        this.l0 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS568S0200000_43(C21239517xO c21239517xO, User user, int i) {
        super(0);
        this.$t = i;
        this.l1 = c21239517xO;
        this.l0 = user;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS568S0200000_43(Context context, GiftMVIComboView giftMVIComboView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = giftMVIComboView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS568S0200000_43(Context context, GiftMVISearchComboView giftMVISearchComboView, int i) {
        super(0);
        this.$t = i;
        this.l0 = context;
        this.l1 = giftMVISearchComboView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS568S0200000_43(BaseMVIDataStore baseMVIDataStore, BaseMVIViewModel baseMVIViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = baseMVIDataStore;
        this.l1 = baseMVIViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS568S0200000_43(AnnounceSettingDialog announceSettingDialog, OpenAnnounceSettingConfig openAnnounceSettingConfig, int i) {
        super(0);
        this.$t = i;
        this.l1 = announceSettingDialog;
        this.l0 = openAnnounceSettingConfig;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS568S0200000_43(FormatVoiceChatFragment formatVoiceChatFragment, C21241917xm c21241917xm, int i) {
        super(0);
        this.$t = i;
        this.l1 = formatVoiceChatFragment;
        this.l0 = c21241917xm;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS568S0200000_43(CalendarManager calendarManager, ICalendarManager.EventParams eventParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = calendarManager;
        this.l0 = eventParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS568S0200000_43(GiftMVITraceListener giftMVITraceListener, InterfaceC289520BGh interfaceC289520BGh, int i) {
        super(0);
        this.$t = i;
        this.l1 = giftMVITraceListener;
        this.l0 = interfaceC289520BGh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS568S0200000_43(GiftPanelAssetDownloadDataStore giftPanelAssetDownloadDataStore, GiftPanelAssetDownloadDataStore giftPanelAssetDownloadDataStore2, List<Long> list) {
        super(0);
        this.$t = list;
        this.l1 = giftPanelAssetDownloadDataStore;
        this.l0 = giftPanelAssetDownloadDataStore2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS568S0200000_43(GiftMVIVerticalListView giftMVIVerticalListView, ViewGroup viewGroup, int i) {
        super(0);
        this.$t = i;
        this.l1 = giftMVIVerticalListView;
        this.l0 = viewGroup;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS568S0200000_43(PanelOperationState panelOperationState, UgcGiftDialogViewModel ugcGiftDialogViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = panelOperationState;
        this.l1 = ugcGiftDialogViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS568S0200000_43(PanelOperationState panelOperationState, UgcGiftPoolViewModel ugcGiftPoolViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = panelOperationState;
        this.l1 = ugcGiftPoolViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS568S0200000_43(MediaMultiLinkAudienceControlPresenter mediaMultiLinkAudienceControlPresenter, IMessage iMessage, int i) {
        super(0);
        this.$t = i;
        this.l1 = mediaMultiLinkAudienceControlPresenter;
        this.l0 = iMessage;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS568S0200000_43 aLambdaS568S0200000_43) {
        ((BaseMVIViewModel) aLambdaS568S0200000_43.l1).LJJIIZI((C21113817d7) aLambdaS568S0200000_43.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS568S0200000_43 aLambdaS568S0200000_43) {
        ((Function1) aLambdaS568S0200000_43.l0).invoke((SubStatePropertyImpl) aLambdaS568S0200000_43.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS568S0200000_43 aLambdaS568S0200000_43) {
        C21118917dw c21118917dwLJIIIZ = ((BaseMVIViewModel) aLambdaS568S0200000_43.l1).LJIIIZ();
        ALambdaS874S0100000_43 aLambdaS874S0100000_43 = new ALambdaS874S0100000_43(aLambdaS568S0200000_43, 5);
        if (!c21118917dwLJIIIZ.i && !c21118917dwLJIIIZ.j) {
            c21118917dwLJIIIZ.LJIIJJI(aLambdaS874S0100000_43, true);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS568S0200000_43 aLambdaS568S0200000_43) {
        InterfaceC957220auL interfaceC957220auLSD;
        InterfaceC1614080rzn interfaceC1614080rznLIZ = C1635710sYg.LIZ((InterfaceC1605870rmY) aLambdaS568S0200000_43.l0).LIZ();
        if (interfaceC1614080rznLIZ != null && (interfaceC957220auLSD = interfaceC1614080rznLIZ.SD((FansClubEntranceParams) aLambdaS568S0200000_43.l1)) != null) {
            interfaceC957220auLSD.show();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS568S0200000_43 aLambdaS568S0200000_43) {
        ((RedPacketHybridService) aLambdaS568S0200000_43.l1).LIZIZ().dismissAllowingStateLoss();
        ((Function0) aLambdaS568S0200000_43.l0).invoke();
        return Boolean.TRUE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS568S0200000_43 aLambdaS568S0200000_43) {
        ((BaseMVIViewModel) aLambdaS568S0200000_43.l1).LJIL("notify diff after batch reduce");
        ((BaseMVIViewModel) aLambdaS568S0200000_43.l1).LJJIIZI((C21113817d7) aLambdaS568S0200000_43.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS568S0200000_43 aLambdaS568S0200000_43) {
        MediaMultiLinkAudienceControlPresenter mediaMultiLinkAudienceControlPresenter = (MediaMultiLinkAudienceControlPresenter) aLambdaS568S0200000_43.l1;
        LinkerMessage linkerMessage = (LinkerMessage) ((IMessage) aLambdaS568S0200000_43.l0);
        C17L8 c17l8 = (C17L8) mediaMultiLinkAudienceControlPresenter.getViewInterface();
        if (c17l8 != null) {
            c17l8.Pu(linkerMessage.mLinkerId, new C17L5() { // from class: X.17L6
            });
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS568S0200000_43 aLambdaS568S0200000_43) {
        Object objInvoke = ((C21108317cE) ((InterfaceC21108517cG) aLambdaS568S0200000_43.l1)).LIZ.invoke();
        if (objInvoke != null) {
            return (InterfaceC21117017dd) ((Function1) aLambdaS568S0200000_43.l0).invoke(objInvoke);
        }
        return null;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS568S0200000_43 aLambdaS568S0200000_43) {
        C21117817dl c21117817dl = (C21117817dl) aLambdaS568S0200000_43.l1;
        c21117817dl.d.invoke(c21117817dl);
        c21117817dl.c++;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS568S0200000_43 aLambdaS568S0200000_43) {
        return new AnnounceSettingViewModel(((AnnounceSettingDialog) aLambdaS568S0200000_43.l1).getContext(), (AnnounceSettingDialog) aLambdaS568S0200000_43.l1, (OpenAnnounceSettingConfig) aLambdaS568S0200000_43.l0);
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS568S0200000_43 aLambdaS568S0200000_43) throws JSONException {
        Disposable disposable = ((FormatVoiceChatFragment) aLambdaS568S0200000_43.l1).y;
        if (disposable != null) {
            disposable.dispose();
        }
        ((FormatVoiceChatFragment) aLambdaS568S0200000_43.l1).BV(((C21241917xm) aLambdaS568S0200000_43.l0).LJ - FormatVoiceChatFragment.z);
        C21233017wL.LIZIZ(VoiceChatTraceStep.GIFT_ANIM_START, UtilityKotlinExtentionsKt.json(), UtilityKotlinExtentionsKt.json(), 0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS568S0200000_43 aLambdaS568S0200000_43) {
        long j = C21075717Su.LIZIZ().LIZJ((C21075617St) aLambdaS568S0200000_43.l1).a;
        C21065417Ov c21065417Ov = (C21065417Ov) aLambdaS568S0200000_43.l0;
        long j2 = c21065417Ov.LIZ;
        String str = c21065417Ov.LIZIZ;
        if (str == null) {
            str = "";
        }
        C1148740ftF.LIZ(j2, j, str, "", true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS568S0200000_43 aLambdaS568S0200000_43) {
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LJIJJ;
        Boolean bool = Boolean.FALSE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        return Single.fromCallable(new ACallableS136S0200000_43((CalendarManager) aLambdaS568S0200000_43.l1, (ICalendarManager.EventParams) aLambdaS568S0200000_43.l0, 2)).subscribeOn(Schedulers.io());
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS568S0200000_43 aLambdaS568S0200000_43) {
        boolean zLJ = ((C21239417xN) aLambdaS568S0200000_43.l1).a.LJ();
        String idStr = ((User) aLambdaS568S0200000_43.l0).getIdStr();
        Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
        LiveRoomManageAppLogger.LJIILIIL(idStr, "cancel", zLJ);
        RoomManageButton roomManageButton = ((C21239417xN) aLambdaS568S0200000_43.l1).e;
        roomManageButton.c = 1;
        roomManageButton.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS568S0200000_43 aLambdaS568S0200000_43) {
        boolean zLJ = ((C21239417xN) aLambdaS568S0200000_43.l1).a.LJ();
        String idStr = ((User) aLambdaS568S0200000_43.l0).getIdStr();
        Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
        LiveRoomManageAppLogger.LJIILIIL(idStr, "mute", zLJ);
        RoomManageButton roomManageButton = ((C21239417xN) aLambdaS568S0200000_43.l1).e;
        roomManageButton.c = 0;
        roomManageButton.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS568S0200000_43 aLambdaS568S0200000_43) {
        boolean zLJ = ((C21239517xO) aLambdaS568S0200000_43.l1).a.LJ();
        String idStr = ((User) aLambdaS568S0200000_43.l0).getIdStr();
        Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
        LiveRoomManageAppLogger.LJIIJJI(idStr, "cancel", zLJ);
        RoomManageButton roomManageButton = ((C21239517xO) aLambdaS568S0200000_43.l1).e;
        roomManageButton.c = 1;
        roomManageButton.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS568S0200000_43 aLambdaS568S0200000_43) {
        boolean zLJ = ((C21239517xO) aLambdaS568S0200000_43.l1).a.LJ();
        String idStr = ((User) aLambdaS568S0200000_43.l0).getIdStr();
        Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
        LiveRoomManageAppLogger.LJIIJJI(idStr, "blocklist", zLJ);
        RoomManageButton roomManageButton = ((C21239517xO) aLambdaS568S0200000_43.l1).e;
        roomManageButton.c = 0;
        roomManageButton.LIZ();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS568S0200000_43 aLambdaS568S0200000_43) {
        ((ArrayList) ((GiftPanelAssetDownloadDataStore) aLambdaS568S0200000_43.l1).c).clear();
        ((ArrayList) ((GiftPanelAssetDownloadDataStore) aLambdaS568S0200000_43.l1).c).addAll((List) aLambdaS568S0200000_43.l0);
        GiftPanelAssetDownloadDataStore giftPanelAssetDownloadDataStore = (GiftPanelAssetDownloadDataStore) aLambdaS568S0200000_43.l1;
        giftPanelAssetDownloadDataStore.b.LIZ(giftPanelAssetDownloadDataStore.c);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS568S0200000_43 aLambdaS568S0200000_43) {
        ((ArrayList) ((GiftPanelAssetDownloadDataStore) aLambdaS568S0200000_43.l1).c).clear();
        ((ArrayList) ((GiftPanelAssetDownloadDataStore) aLambdaS568S0200000_43.l1).c).addAll((List) aLambdaS568S0200000_43.l0);
        GiftPanelAssetDownloadDataStore giftPanelAssetDownloadDataStore = (GiftPanelAssetDownloadDataStore) aLambdaS568S0200000_43.l1;
        giftPanelAssetDownloadDataStore.b.LIZ(giftPanelAssetDownloadDataStore.c);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS568S0200000_43 aLambdaS568S0200000_43) {
        Function0 function0 = ((C21108217cD) ((InterfaceC21108417cF) aLambdaS568S0200000_43.l1)).LIZ;
        if (function0 != null) {
            TypeIntrinsics.beforeCheckcastToFunctionOfArity(function0, 0);
            AbstractC21117617dj abstractC21117617dj = (AbstractC21117617dj) function0.invoke();
            if (abstractC21117617dj != null) {
                return (InterfaceC21117017dd) ((Function1) aLambdaS568S0200000_43.l0).invoke(abstractC21117617dj.LIZJ());
            }
            return null;
        }
        throw new TypeCastException("null cannot be cast to non-null type () -> com.bytedance.android.anya.internal.SubStatePropertyImpl<P, PE>?");
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS568S0200000_43 aLambdaS568S0200000_43) {
        JSONObject jSONObject;
        Object objLJFF;
        C14RS c14rs;
        if (!((GiftMVITraceListener) aLambdaS568S0200000_43.l1).LIZ) {
            Boolean boolValueOf = Boolean.valueOf(((GiftMVITraceListener) aLambdaS568S0200000_43.l1).LIZ);
            GiftMVITraceListener giftMVITraceListener = (GiftMVITraceListener) aLambdaS568S0200000_43.l1;
            C21114817dH c21114817dH = (C21114817dH) aLambdaS568S0200000_43.l0;
            synchronized (boolValueOf) {
                if (!giftMVITraceListener.LIZ) {
                    try {
                        jSONObject = new JSONObject();
                        giftMVITraceListener.LIZ(c21114817dH, jSONObject);
                        C17ZK.j4.getClass();
                        GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
                        if (giftPanelScopeLIZ != null) {
                            ScopeManager.LIZ.getClass();
                            objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, C14RS.class);
                        } else {
                            objLJFF = null;
                        }
                        c14rs = (C14RS) objLJFF;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.li.gi.fra1.ba.GiftMVITraceListener$onBind$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
                        C21223317um.LIZIZ("GiftMVITraceListener", "json parse error", e);
                    }
                    if (c14rs != null) {
                        c14rs.LIZIZ(jSONObject);
                        giftMVITraceListener.LIZ = true;
                    } else {
                        giftMVITraceListener.LIZ = true;
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS568S0200000_43 aLambdaS568S0200000_43) {
        ViewGroup viewGroup;
        final LottieAnimationView lottieAnimationView = new LottieAnimationView((Context) aLambdaS568S0200000_43.l0);
        View viewLJIIZILJ = ((GiftMVIComboView) aLambdaS568S0200000_43.l1).LJIIZILJ();
        if ((viewLJIIZILJ instanceof ViewGroup) && (viewGroup = (ViewGroup) viewLJIIZILJ) != null) {
            viewGroup.addView(lottieAnimationView, new FrameLayout.LayoutParams(UtilityKotlinExtentionsKt.LJIIJ(80), UtilityKotlinExtentionsKt.LJIIJ(BalanceExecutionNormalLow.ID)));
        }
        lottieAnimationView.setImageAssetsFolder("images");
        lottieAnimationView.setAnimation("ttlive_gift_group_guide.json");
        lottieAnimationView.setRepeatCount(2);
        lottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.03kf
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationCancel(animation);
                lottieAnimationView.setVisibility(8);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                lottieAnimationView.setVisibility(8);
            }
        });
        return lottieAnimationView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS568S0200000_43 aLambdaS568S0200000_43) {
        ViewGroup viewGroup;
        final LottieAnimationView lottieAnimationView = new LottieAnimationView((Context) aLambdaS568S0200000_43.l0);
        View viewLJIIZILJ = ((GiftMVISearchComboView) aLambdaS568S0200000_43.l1).LJIIZILJ();
        if ((viewLJIIZILJ instanceof ViewGroup) && (viewGroup = (ViewGroup) viewLJIIZILJ) != null) {
            viewGroup.addView(lottieAnimationView, new FrameLayout.LayoutParams(UtilityKotlinExtentionsKt.LJIIJ(80), UtilityKotlinExtentionsKt.LJIIJ(BalanceExecutionNormalLow.ID)));
        }
        lottieAnimationView.setImageAssetsFolder("images");
        lottieAnimationView.setAnimation("ttlive_gift_group_guide.json");
        lottieAnimationView.setRepeatCount(2);
        lottieAnimationView.addAnimatorListener(new AnimatorListenerAdapter() { // from class: X.03kg
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationCancel(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationCancel(animation);
                lottieAnimationView.setVisibility(8);
            }

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                Intrinsics.checkNotNullParameter(animation, "animation");
                super.onAnimationEnd(animation);
                lottieAnimationView.setVisibility(8);
            }
        });
        return lottieAnimationView;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS568S0200000_43 aLambdaS568S0200000_43) throws Throwable {
        int i;
        C1650210sw4.LIZ.getClass();
        boolean zLIZ = C1650210sw4.LIZ();
        int i2 = R.layout.__res_0x7f0d3fb4;
        if (zLIZ) {
            C1650070svq c1650070svq = GiftPanelViewPreloadService.j;
            ((GiftMVIVerticalListView) aLambdaS568S0200000_43.l1).getClass();
            if (C1646760sqV.LIZLLL()) {
                i = R.layout.__res_0x7f0d3fb4;
            } else {
                i = R.layout.__res_0x7f0d3fb3;
            }
            View viewLIZ = C1650220sw5.LIZ(i);
            if (viewLIZ != null) {
                ((ViewGroup) aLambdaS568S0200000_43.l0).addView(viewLIZ);
                return viewLIZ;
            }
        }
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(((GiftMVIVerticalListView) aLambdaS568S0200000_43.l1).LJIIJ);
        ((GiftMVIVerticalListView) aLambdaS568S0200000_43.l1).getClass();
        if (!C1646760sqV.LIZLLL()) {
            i2 = R.layout.__res_0x7f0d3fb3;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(layoutInflaterFrom, i2, (ViewGroup) aLambdaS568S0200000_43.l0, false);
        ((ViewGroup) aLambdaS568S0200000_43.l0).addView(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS568S0200000_43 aLambdaS568S0200000_43) {
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) ((BaseMVIDataStore) aLambdaS568S0200000_43.l0).d;
        LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(concurrentHashMap.size()));
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            linkedHashMap.put(entry.getKey(), new C21109417cP(null, entry.getValue(), true));
        }
        BaseMVIViewModel baseMVIViewModel = (BaseMVIViewModel) aLambdaS568S0200000_43.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("postInit_");
        sb.append(((BaseMVIDataStore) aLambdaS568S0200000_43.l0).getClass().getSimpleName());
        baseMVIViewModel.LJFF(new C21116117dU(StringBuilderCache.release(sb)), linkedHashMap);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS568S0200000_43 aLambdaS568S0200000_43) {
        Object objLJFF;
        try {
            Object value = ((GiftMVITraceListener) aLambdaS568S0200000_43.l1).LIZLLL.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            String json = ((Gson) value).toJson((InterfaceC289520BGh) aLambdaS568S0200000_43.l0);
            String strValueOf = String.valueOf(Reflection.getOrCreateKotlinClass(((InterfaceC289520BGh) aLambdaS568S0200000_43.l0).getClass()).getSimpleName());
            if (((InterfaceC289520BGh) aLambdaS568S0200000_43.l0).getClass().getAnnotation(TraceExclude.class) == null) {
                C17ZK.j4.getClass();
                GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
                if (giftPanelScopeLIZ != null) {
                    ScopeManager.LIZ.getClass();
                    objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, C14RS.class);
                } else {
                    objLJFF = null;
                }
                C14RS c14rs = (C14RS) objLJFF;
                if (c14rs != null) {
                    GiftMVITraceListener giftMVITraceListener = (GiftMVITraceListener) aLambdaS568S0200000_43.l1;
                    Intrinsics.checkNotNull(json);
                    giftMVITraceListener.getClass();
                    String strLIZIZ = StringEscapeUtils.LIZIZ(json);
                    if (strLIZIZ.length() < 114514) {
                        Intrinsics.checkNotNull(strLIZIZ);
                    } else {
                        strLIZIZ = "";
                    }
                    c14rs.LIZ(strValueOf, strLIZIZ);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.fra1.ba.GiftMVITraceListener$onFlow$2$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C21223317um.LIZIZ("GiftMVITraceListener", "json parse error", e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS568S0200000_43 aLambdaS568S0200000_43) {
        Object objLJFF;
        try {
            Object value = ((GiftMVITraceListener) aLambdaS568S0200000_43.l1).LIZLLL.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
            String json = ((Gson) value).toJson((GiftPanelEffect) aLambdaS568S0200000_43.l0);
            Intrinsics.checkNotNullExpressionValue(json, "toJson(...)");
            String strLIZIZ = StringEscapeUtils.LIZIZ(json);
            if (strLIZIZ.length() < 114514) {
                Intrinsics.checkNotNull(strLIZIZ);
            } else {
                strLIZIZ = "";
            }
            String strValueOf = String.valueOf(Reflection.getOrCreateKotlinClass(((GiftPanelEffect) aLambdaS568S0200000_43.l0).getClass()).getSimpleName());
            if (((GiftPanelEffect) aLambdaS568S0200000_43.l0).getClass().getAnnotation(TraceExclude.class) == null) {
                C17ZK.j4.getClass();
                GiftPanelScope giftPanelScopeLIZ = C17ZJ.LIZ();
                if (giftPanelScopeLIZ != null) {
                    ScopeManager.LIZ.getClass();
                    objLJFF = ScopeManager.LJFF(giftPanelScopeLIZ, C14RS.class);
                } else {
                    objLJFF = null;
                }
                C14RS c14rs = (C14RS) objLJFF;
                if (c14rs != null) {
                    c14rs.LIZ(strValueOf, strLIZIZ);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.gi.fra1.ba.GiftMVITraceListener$onViewEffect$1$1", "inv1", "java/lang/Exception", ProfileManager.VERSION);
            C21223317um.LIZIZ("GiftMVITraceListener", "json parse error", e);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS568S0200000_43 aLambdaS568S0200000_43) {
        int i = C21232117wC.LIZ[((PanelOperationState) aLambdaS568S0200000_43.l0).ordinal()];
        if (i != 1) {
            if (i == 2) {
                C21232317wE.LIZ().LIZ();
                UgcGiftDialogViewModel ugcGiftDialogViewModel = (UgcGiftDialogViewModel) aLambdaS568S0200000_43.l1;
                ugcGiftDialogViewModel.b.LIZJ(new C21231917wA(ugcGiftDialogViewModel.LIZJ().LIZ, ((UgcGiftDialogViewModel) aLambdaS568S0200000_43.l1).LIZJ().LIZIZ, ((UgcGiftDialogViewModel) aLambdaS568S0200000_43.l1).LIZJ().LIZJ, ((UgcGiftDialogViewModel) aLambdaS568S0200000_43.l1).LIZJ().LIZLLL));
                C21198317qk.LIZIZ(C1621630sBy.LJJIII(R.string.__res_0x7f119b46), 0);
            }
        } else {
            UgcGiftDialogViewModel ugcGiftDialogViewModel2 = (UgcGiftDialogViewModel) aLambdaS568S0200000_43.l1;
            ugcGiftDialogViewModel2.b.LIZJ(new C21231917wA(ugcGiftDialogViewModel2.LIZJ().LIZ, ((UgcGiftDialogViewModel) aLambdaS568S0200000_43.l1).LIZJ().LIZIZ, ((UgcGiftDialogViewModel) aLambdaS568S0200000_43.l1).LIZJ().LIZJ, ((UgcGiftDialogViewModel) aLambdaS568S0200000_43.l1).LIZJ().LIZLLL));
            C21198317qk.LIZIZ(C1621630sBy.LJJIII(R.string.__res_0x7f119b4b), 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS568S0200000_43 aLambdaS568S0200000_43) {
        int i = C21232017wB.LIZ[((PanelOperationState) aLambdaS568S0200000_43.l0).ordinal()];
        if (i != 1) {
            if (i == 2) {
                UgcGiftPoolViewModel ugcGiftPoolViewModel = (UgcGiftPoolViewModel) aLambdaS568S0200000_43.l1;
                ugcGiftPoolViewModel.b.LIZJ(new C21231917wA(ugcGiftPoolViewModel.LIZIZ().LIZ, ((UgcGiftPoolViewModel) aLambdaS568S0200000_43.l1).LIZIZ().LIZIZ, ((UgcGiftPoolViewModel) aLambdaS568S0200000_43.l1).LIZIZ().LIZJ, ((UgcGiftPoolViewModel) aLambdaS568S0200000_43.l1).LIZIZ().LIZLLL));
                C21198317qk.LIZIZ(C1621630sBy.LJJIII(R.string.__res_0x7f119b46), 0);
            }
        } else {
            UgcGiftPoolViewModel ugcGiftPoolViewModel2 = (UgcGiftPoolViewModel) aLambdaS568S0200000_43.l1;
            ugcGiftPoolViewModel2.b.LIZJ(new C21231917wA(ugcGiftPoolViewModel2.LIZIZ().LIZ, ((UgcGiftPoolViewModel) aLambdaS568S0200000_43.l1).LIZIZ().LIZIZ, ((UgcGiftPoolViewModel) aLambdaS568S0200000_43.l1).LIZIZ().LIZJ, ((UgcGiftPoolViewModel) aLambdaS568S0200000_43.l1).LIZIZ().LIZLLL));
            C21198317qk.LIZIZ(C1621630sBy.LJJIII(R.string.__res_0x7f11b1a8), 0);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS568S0200000_43 aLambdaS568S0200000_43) {
        Single singleFromCallable;
        String title;
        PluginProperty<Boolean> pluginProperty = LivePluginProperties.LJIJJLI;
        Boolean bool = Boolean.FALSE;
        pluginProperty.getClass();
        C289910BHu.LJ(pluginProperty, bool);
        final C21282418Ah c21282418Ah = (C21282418Ah) aLambdaS568S0200000_43.l1;
        final ICalendarManager.EventParams eventParams = (ICalendarManager.EventParams) aLambdaS568S0200000_43.l0;
        c21282418Ah.getClass();
        try {
            if (eventParams.getEventId() == null) {
                singleFromCallable = Single.fromCallable(new Callable() { // from class: X.18AP
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return ICalendarManager.ErrorCode.ArgumentError;
                    }
                });
                Intrinsics.checkNotNullExpressionValue(singleFromCallable, "fromCallable(...)");
            } else {
                String eventId = eventParams.getEventId();
                if (eventId != null && eventId.length() != 0 && (title = eventParams.getTitle()) != null && title.length() != 0 && eventParams.getStartTime() > 0 && eventParams.getEndTime() > 0 && eventParams.getStartTime() <= eventParams.getEndTime()) {
                    if (!c21282418Ah.LIZ()) {
                        ALogger.e("CalendarManager", "no calendar permission: write=" + c21282418Ah.LIZ());
                        singleFromCallable = Single.fromCallable(new Callable() { // from class: X.18AR
                            @Override // java.util.concurrent.Callable
                            public final Object call() {
                                return ICalendarManager.ErrorCode.NoPermission;
                            }
                        });
                        Intrinsics.checkNotNullExpressionValue(singleFromCallable, "fromCallable(...)");
                    } else {
                        String eventId2 = eventParams.getEventId();
                        if (eventId2 != null && TimonCalendarManager.INSTANCE.readEventByEventId(eventId2) != null) {
                            ALogger.i("CalendarManager", "eventId already exists: " + eventParams);
                            singleFromCallable = Single.fromCallable(new Callable() { // from class: X.18AT
                                @Override // java.util.concurrent.Callable
                                public final Object call() {
                                    return ICalendarManager.ErrorCode.AlreadyExists;
                                }
                            });
                            Intrinsics.checkNotNullExpressionValue(singleFromCallable, "fromCallable(...)");
                        } else {
                            singleFromCallable = Single.create(new SingleOnSubscribe() { // from class: X.18Am
                                @Override // io.reactivex.SingleOnSubscribe
                                public final void subscribe(final SingleEmitter<ICalendarManager.ErrorCode> it) {
                                    Intrinsics.checkNotNullParameter(it, "it");
                                    TimonCalendarManager timonCalendarManager = TimonCalendarManager.INSTANCE;
                                    C21282418Ah c21282418Ah2 = c21282418Ah;
                                    Context context = c21282418Ah2.LIZ;
                                    ICalendarManager.EventParams eventParams2 = eventParams;
                                    c21282418Ah2.getClass();
                                    EventRecord eventRecord = new EventRecord();
                                    long j = 1000;
                                    eventRecord.setStartTime(eventParams2.getStartTime() * j);
                                    eventRecord.setEndTime(eventParams2.getEndTime() * j);
                                    eventRecord.setTitle(eventParams2.getTitle());
                                    eventRecord.setDescription(eventParams2.getDescription());
                                    eventRecord.setAlarmMinutes(eventParams2.getAlarmMinutes());
                                    String eventId3 = eventParams2.getEventId();
                                    if (eventId3 == null) {
                                        eventId3 = "";
                                    }
                                    eventRecord.setEventId(eventId3);
                                    eventRecord.setScheduledWeekDays(eventParams2.getScheduledWeekDays());
                                    eventRecord.setAppUrl(eventParams2.getAppUrl());
                                    final ICalendarManager.EventParams eventParams3 = eventParams;
                                    timonCalendarManager.insertOrUpdate(context, eventRecord, new ICalendarEventCallback() { // from class: X.18Ak
                                        @Override // com.bytedance.timon.calendar.ICalendarEventCallback
                                        public final void onResult(boolean z, ResultCode errorCode, String msg) {
                                            Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                                            Intrinsics.checkNotNullParameter(msg, "msg");
                                            if (z) {
                                                MiddlewareLiveLogger.inst().sendLog("livesdk_system_calendar_build", MapsKt__MapsKt.mapOf(TuplesKt.to("event_id", eventParams3.getEventId()), TuplesKt.to("anchor_id", eventParams3.LIZ())), new Object[0]);
                                                it.onSuccess(ICalendarManager.ErrorCode.Success);
                                                return;
                                            }
                                            int i = C21283518As.LIZ[errorCode.ordinal()];
                                            if (i != 1) {
                                                if (i != 2) {
                                                    if (i != 3) {
                                                        it.onSuccess(ICalendarManager.ErrorCode.Unknown);
                                                        return;
                                                    } else {
                                                        it.onSuccess(ICalendarManager.ErrorCode.NoAccount);
                                                        return;
                                                    }
                                                }
                                                it.onSuccess(ICalendarManager.ErrorCode.NoPermission);
                                                return;
                                            }
                                            it.onSuccess(ICalendarManager.ErrorCode.ArgumentError);
                                        }
                                    });
                                }
                            });
                            Intrinsics.checkNotNullExpressionValue(singleFromCallable, "create(...)");
                        }
                    }
                } else {
                    ALogger.e("CalendarManager", "invalid event params: " + eventParams);
                    singleFromCallable = Single.fromCallable(new Callable() { // from class: X.18AQ
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            return ICalendarManager.ErrorCode.ArgumentError;
                        }
                    });
                    Intrinsics.checkNotNullExpressionValue(singleFromCallable, "fromCallable(...)");
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.j.new.liv151", "asin", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.throwable(5, "CalendarManager", "failed to add calendar event", th);
            singleFromCallable = Single.fromCallable(new Callable() { // from class: X.18AS
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return ICalendarManager.ErrorCode.Unknown;
                }
            });
            Intrinsics.checkNotNullExpressionValue(singleFromCallable, "fromCallable(...)");
        }
        return singleFromCallable.subscribeOn(Schedulers.io());
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS568S0200000_43(GiftMVITraceListener giftMVITraceListener, GiftPanelEffect giftPanelEffect, int i) {
        super(0);
        this.$t = i;
        this.l1 = giftMVITraceListener;
        this.l0 = giftPanelEffect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS568S0200000_43(C21117817dl c21117817dl, List list, int i) {
        super(0);
        this.$t = i;
        this.l1 = c21117817dl;
        this.l0 = list;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS568S0200000_43(C21282418Ah c21282418Ah, ICalendarManager.EventParams eventParams, int i) {
        super(0);
        this.$t = i;
        this.l1 = c21282418Ah;
        this.l0 = eventParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS568S0200000_43(BaseMVIViewModel baseMVIViewModel, C21113817d7 c21113817d7, int i) {
        super(0);
        this.$t = i;
        this.l1 = baseMVIViewModel;
        this.l0 = c21113817d7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS568S0200000_43(GiftMVITraceListener giftMVITraceListener, C21114817dH c21114817dH, int i) {
        super(0);
        this.$t = i;
        this.l1 = giftMVITraceListener;
        this.l0 = c21114817dH;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS568S0200000_43(SubStatePropertyImpl subStatePropertyImpl, Function1 function1, int i) {
        super(0);
        this.$t = i;
        this.l1 = subStatePropertyImpl;
        this.l0 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS568S0200000_43(C21075617St c21075617St, C21065417Ov c21065417Ov, int i) {
        super(0);
        this.$t = i;
        this.l1 = c21075617St;
        this.l0 = c21065417Ov;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS568S0200000_43(RedPacketHybridService redPacketHybridService, RedPacketHybridService redPacketHybridService2, Function0<Unit> function0) {
        super(0);
        this.$t = function0;
        this.l1 = redPacketHybridService;
        this.l0 = redPacketHybridService2;
    }
}
