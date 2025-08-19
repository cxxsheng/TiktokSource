package kotlin.jvm.internal;

import X.AbstractC19783912Ly;
import X.C04YE;
import X.C0A68;
import X.C0AED;
import X.C0AQP;
import X.C0AZG;
import X.C0B9E;
import X.C0C07;
import X.C0C7H;
import X.C0PQC;
import X.C0PQD;
import X.C0PRG;
import X.C0PS0;
import X.C0PWP;
import X.C0PZY;
import X.C1295704vQ;
import X.C12M5;
import X.C1621630sBy;
import X.C21248617yr;
import X.C2466709eo;
import X.C2567509v4;
import X.C2570509vY;
import X.C264810AJg;
import X.C265080AKh;
import X.C268680AYd;
import X.C268820AYr;
import X.C268840AYt;
import X.C269190Aa2;
import X.C269520AaZ;
import X.C269700Aar;
import X.C269730Aau;
import X.C269830Ab4;
import X.C269880Ab9;
import X.C270210Abg;
import X.C270270Abm;
import X.C270480Ac7;
import X.C270760AcZ;
import X.C270770Aca;
import X.C270860Acj;
import X.C271120Ad9;
import X.C271160AdD;
import X.C271170AdE;
import X.C271180AdF;
import X.C274780Aj3;
import X.C279670Aqw;
import X.C288100BAv;
import X.C289910BHu;
import X.C297850BfA;
import X.C298690BgW;
import X.C309360Bxj;
import X.C309490Bxw;
import X.C311420C2n;
import X.C648770PQa;
import X.C648850PQi;
import X.C648970PQu;
import X.C650040PUx;
import X.C650330PWa;
import X.C652010Pb2;
import X.C936650aNA;
import X.InterfaceC1591810rPs;
import X.InterfaceC1616790s4A;
import X.InterfaceC269820Ab3;
import X.InterfaceC270600AcJ;
import X.InterfaceC271390Ada;
import X.InterfaceC648780PQb;
import X.InterfaceC655010Pfs;
import X.InterfaceC924290a3E;
import Y.ACListenerS16S0200000_2;
import Y.ACListenerS534S0100000_5;
import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.broadcast.api.model.ToolbarPermissionAlertResponse;
import com.bytedance.android.live.broadcastgame.view.InteractGameFeedbackDialog;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.ktv.common.karaokestation.model.UpdateTabType;
import com.bytedance.android.live.ktv.common.model.OpusMvModel;
import com.bytedance.android.live.ktv.common.model.api.GetAtmosphereVideoResponse;
import com.bytedance.android.live.ktv.common.model.api.GetRealTimeChorusSettingResponse;
import com.bytedance.android.live.ktv.common.search.viewmodel.CommonSearchViewModel;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness;
import com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent;
import com.bytedance.android.live.soloktv.karaokestation.viewmodel.SoloKtvOrderSongViewModel;
import com.bytedance.android.live.soloktv.model.PersonalKaraokeKtvLiveRoomRecommendResponse;
import com.bytedance.android.live.soloktv.model.RecommendItem;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IMiddlewareHostSocial;
import com.bytedance.android.livesdk.chatroom.model.IApplyResult;
import com.bytedance.android.livesdk.interactivity.publicscreen.plugin.RoomIntroV2PublicScreenPlugin;
import com.bytedance.android.livesdk.ktvapi.model.mv.GetOfficialMVListResponse;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.ktvimpl.base.controlnode.AddMusicControlNode;
import com.bytedance.android.livesdk.ktvimpl.base.controlnode.CutMusicControlNode;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.viewmodel.KtvComponentOrderSongViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.firstleveltab.MineFirstLevelTabFragment;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.model.CloseOrderSongDialogSource;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.util.KSongOrderSongUtilKt;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.SettingEntranceView;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.setting.KSongSettingDialog;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.dialog.common.topcontrolbar.view.KtvComponentTopBarControlContainer;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.subwidget.KtvRoomContainerBaseWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.dialog.selected.KtvRoomSelectedMusicViewHolder;
import com.bytedance.android.livesdk.ktvimpl.multichorus.MultiChorusViewModel;
import com.bytedance.android.livesdk.ktvimpl.mv.KtvMvModel;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.anchor.RealTimeChorusAnchorWidget;
import com.bytedance.android.livesdk.live.data.DrawRoomListModel;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.message.model.KtvMVInfo;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.message.model.PersonalSongInfo;
import com.bytedance.android.livesdk.schema.FastMatchRoomActionHandler;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.message.wrds.PreviewPromotionSyncData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.PortraitData;
import com.bytedance.android.livesdkapi.depend.model.live.PreviewExposeData;
import com.bytedance.android.livesdkapi.depend.model.live.RevenueData;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.model.ModeType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.widget.activities.pk.PreviewActivitiesPkController;
import com.ss.android.ugc.aweme.live.response.Response;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes51.dex */
public class ALambdaS478S0200000_5 extends Lambda implements Function1 {
    public final int $t;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS478S0200000_5(C04YE c04ye, C04YE<Boolean> c04ye2, C270480Ac7 c270480Ac7) {
        super(1);
        this.$t = c270480Ac7;
        this.l0 = c04ye;
        this.l1 = c04ye2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS478S0200000_5(C265080AKh c265080AKh, RoomIntroV2PublicScreenPlugin roomIntroV2PublicScreenPlugin, int i) {
        super(1);
        this.$t = i;
        this.l0 = c265080AKh;
        this.l1 = roomIntroV2PublicScreenPlugin;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS478S0200000_5(C268820AYr c268820AYr, C268820AYr c268820AYr2, Function1<? super C268840AYt, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = c268820AYr;
        this.l0 = c268820AYr2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS478S0200000_5(InterfaceC269820Ab3 interfaceC269820Ab3, Context context, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC269820Ab3;
        this.l1 = context;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS478S0200000_5(InterfaceC270600AcJ interfaceC270600AcJ, C270480Ac7 c270480Ac7, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC270600AcJ;
        this.l1 = c270480Ac7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS478S0200000_5(C279670Aqw c279670Aqw, DrawRoomListModel drawRoomListModel, int i) {
        super(1);
        this.$t = i;
        this.l0 = c279670Aqw;
        this.l1 = drawRoomListModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS478S0200000_5(Context context, SettingEntranceView settingEntranceView, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = settingEntranceView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS478S0200000_5(Context context, FastMatchRoomActionHandler fastMatchRoomActionHandler, int i) {
        super(1);
        this.$t = i;
        this.l0 = context;
        this.l1 = fastMatchRoomActionHandler;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS478S0200000_5(CommonSearchViewModel commonSearchViewModel, CommonSearchViewModel commonSearchViewModel2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = commonSearchViewModel;
        this.l0 = commonSearchViewModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS478S0200000_5(SoloKtvOrderSongViewModel soloKtvOrderSongViewModel, SoloKtvOrderSongViewModel soloKtvOrderSongViewModel2, Function1<? super List<RecommendItem>, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = soloKtvOrderSongViewModel;
        this.l0 = soloKtvOrderSongViewModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS478S0200000_5(RoomIntroV2PublicScreenPlugin roomIntroV2PublicScreenPlugin, C265080AKh c265080AKh, int i) {
        super(1);
        this.$t = i;
        this.l1 = roomIntroV2PublicScreenPlugin;
        this.l0 = c265080AKh;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS478S0200000_5(BaseOrderSongViewModel baseOrderSongViewModel, MusicPanel musicPanel, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseOrderSongViewModel;
        this.l0 = musicPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS478S0200000_5(BaseOrderSongViewModel baseOrderSongViewModel, BaseOrderSongViewModel baseOrderSongViewModel2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = baseOrderSongViewModel;
        this.l0 = baseOrderSongViewModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS478S0200000_5(MineFirstLevelTabFragment mineFirstLevelTabFragment, C270860Acj c270860Acj, int i) {
        super(1);
        this.$t = i;
        this.l1 = mineFirstLevelTabFragment;
        this.l0 = c270860Acj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS478S0200000_5(KtvComponentTopBarControlContainer ktvComponentTopBarControlContainer, MusicPanel musicPanel, int i) {
        super(1);
        this.$t = i;
        this.l1 = ktvComponentTopBarControlContainer;
        this.l0 = musicPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS478S0200000_5(KtvRoomSelectedMusicViewHolder ktvRoomSelectedMusicViewHolder, MusicPanel musicPanel, int i) {
        super(1);
        this.$t = i;
        this.l1 = ktvRoomSelectedMusicViewHolder;
        this.l0 = musicPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS478S0200000_5(MultiChorusViewModel multiChorusViewModel, MusicPanel musicPanel, int i) {
        super(1);
        this.$t = i;
        this.l1 = multiChorusViewModel;
        this.l0 = musicPanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS478S0200000_5(KtvMvModel ktvMvModel, C268820AYr c268820AYr, int i) {
        super(1);
        this.$t = i;
        this.l1 = ktvMvModel;
        this.l0 = c268820AYr;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS478S0200000_5(RealTimeChorusAnchorWidget realTimeChorusAnchorWidget, Ref.LongRef longRef, int i) {
        super(1);
        this.$t = i;
        this.l1 = realTimeChorusAnchorWidget;
        this.l0 = longRef;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS478S0200000_5(MusicPanel musicPanel, C0PZY c0pzy, int i) {
        super(1);
        this.$t = i;
        this.l0 = musicPanel;
        this.l1 = c0pzy;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS478S0200000_5(MusicPanel musicPanel, AddMusicControlNode addMusicControlNode, int i) {
        super(1);
        this.$t = i;
        this.l0 = musicPanel;
        this.l1 = addMusicControlNode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS478S0200000_5(MusicPanel musicPanel, CutMusicControlNode cutMusicControlNode, int i) {
        super(1);
        this.$t = i;
        this.l0 = musicPanel;
        this.l1 = cutMusicControlNode;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS478S0200000_5(Room room, PreviewActivitiesPkController previewActivitiesPkController, int i) {
        super(1);
        this.$t = i;
        this.l0 = room;
        this.l1 = previewActivitiesPkController;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS478S0200000_5(List list, List<MusicPanel> list2, BaseOrderSongViewModel baseOrderSongViewModel) {
        super(1);
        this.$t = baseOrderSongViewModel;
        this.l0 = list;
        this.l1 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS478S0200000_5(Map map, Map<String, String> map2, Map<String, String> map3) {
        super(1);
        this.$t = map3;
        this.l0 = map;
        this.l1 = map2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS478S0200000_5(Function0 function0, Function0<Unit> function02, LiveDialog liveDialog) {
        super(1);
        this.$t = liveDialog;
        this.l1 = function0;
        this.l0 = function02;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS478S0200000_5(Function1 function1, Function1<? super Integer, Unit> function12, Function2<? super Integer, ? super Long, Unit> function2) {
        super(1);
        this.$t = function2;
        this.l0 = function1;
        this.l1 = function12;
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
            case 31:
                return invoke$31(this, obj);
            case 32:
                return invoke$32(this, obj);
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return invoke$33(this, obj);
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return invoke$34(this, obj);
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return invoke$35(this, obj);
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return invoke$36(this, obj);
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return invoke$37(this, obj);
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return invoke$38(this, obj);
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return invoke$39(this, obj);
            case 40:
                return invoke$40(this, obj);
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return invoke$41(this, obj);
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return invoke$42(this, obj);
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return invoke$43(this, obj);
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return invoke$44(this, obj);
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return invoke$45(this, obj);
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return invoke$46(this, obj);
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        Map map = (Map) aLambdaS478S0200000_5.l0;
        if (map != null) {
            sendEvent.putAll(map);
        }
        Map map2 = (Map) aLambdaS478S0200000_5.l1;
        if (map2 != null) {
            sendEvent.putAll(map2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        HashMap sendEvent = (HashMap) obj;
        Intrinsics.checkNotNullParameter(sendEvent, "$this$sendEvent");
        Map map = (Map) aLambdaS478S0200000_5.l0;
        if (map != null) {
            sendEvent.putAll(map);
        }
        Map map2 = (Map) aLambdaS478S0200000_5.l1;
        if (map2 != null) {
            sendEvent.putAll(map2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        ((C265080AKh) aLambdaS478S0200000_5.l0).f1345m = Boolean.valueOf(zBooleanValue);
        ((RoomIntroV2PublicScreenPlugin) aLambdaS478S0200000_5.l1).LJIIZILJ((C265080AKh) aLambdaS478S0200000_5.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ALogger.e("RoomIntroV2PublicScreenPlugin", "announcement query error");
        ALogger.e("RoomIntroV2PublicScreenPlugin", it);
        ((RoomIntroV2PublicScreenPlugin) aLambdaS478S0200000_5.l1).LJIIZILJ((C265080AKh) aLambdaS478S0200000_5.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((AddMusicControlNode) aLambdaS478S0200000_5.l1).LJII((MusicPanel) aLambdaS478S0200000_5.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        AbstractC19783912Ly it = (AbstractC19783912Ly) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((KtvComponentOrderSongViewModel) aLambdaS478S0200000_5.l1).ul1((KtvMusic) aLambdaS478S0200000_5.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        ((KtvComponentOrderSongViewModel) aLambdaS478S0200000_5.l1).W.LIZ = false;
        Function1 function1 = (Function1) aLambdaS478S0200000_5.l0;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$39(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        C268840AYt it = (C268840AYt) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((KtvMvModel) aLambdaS478S0200000_5.l1).k = it;
        ((Function1) aLambdaS478S0200000_5.l0).invoke(it);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$45(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        ToastUtil.systemToast((Context) aLambdaS478S0200000_5.l0, R.string.__res_0x7f11963d);
        Disposable disposable = ((FastMatchRoomActionHandler) aLambdaS478S0200000_5.l1).mDisposable;
        if (disposable != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        ((OpusMvModel) aLambdaS478S0200000_5.l1).LJIIL = false;
        ALogger.i("OpusMvModel", "getMVList error");
        Function1 function1 = (Function1) aLambdaS478S0200000_5.l0;
        if (function1 != null) {
            function1.invoke(null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        ((Function0) aLambdaS478S0200000_5.l1).invoke();
        ((LiveDialog) aLambdaS478S0200000_5.l0).dismiss();
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        String string;
        C0AQP c0aqp;
        C12M5 c12m5 = (C12M5) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request poi address success, resp: ");
        C0AQP c0aqp2 = null;
        if (c12m5 != null && (c0aqp = (C0AQP) c12m5.LIZJ) != null) {
            string = c0aqp.toString();
        } else {
            string = null;
        }
        sb.append(string);
        ALogger.i("RoomIntroV2PublicScreenPlugin", StringBuilderCache.release(sb));
        if (c12m5 != null) {
            c0aqp2 = (C0AQP) c12m5.LIZJ;
        }
        C265080AKh c265080AKh = (C265080AKh) aLambdaS478S0200000_5.l0;
        c265080AKh.n = c0aqp2;
        ((RoomIntroV2PublicScreenPlugin) aLambdaS478S0200000_5.l1).LJIIZILJ(c265080AKh);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        String message;
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request poi store info error: ");
        if (th != null) {
            message = th.getMessage();
        } else {
            message = null;
        }
        sb.append(message);
        ALogger.e("RoomIntroV2PublicScreenPlugin", StringBuilderCache.release(sb));
        ((RoomIntroV2PublicScreenPlugin) aLambdaS478S0200000_5.l1).LJIIZILJ((C265080AKh) aLambdaS478S0200000_5.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((KtvComponentOrderSongViewModel) aLambdaS478S0200000_5.l1).V.LIZ = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseOrderSongViewModel: getSongWaitingList, failure, logId=");
        sb.append(C269830Ab4.LIZJ(it));
        ALogger.w("BaseOrderSongViewModel", StringBuilderCache.release(sb));
        Function1 function1 = (Function1) aLambdaS478S0200000_5.l0;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        Map<String, C271120Ad9> map;
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        KtvComponentTopBarControlContainer ktvComponentTopBarControlContainer = (KtvComponentTopBarControlContainer) aLambdaS478S0200000_5.l1;
        KtvContext.L1.getClass();
        ktvComponentTopBarControlContainer.LJIIIIZZ(C0PWP.LJI().Fl1());
        C298690BgW.f.getClass();
        C298690BgW c298690BgWLIZ = C271160AdD.LIZ();
        if (c298690BgWLIZ != null && (map = c298690BgWLIZ.c) != null) {
            map.remove(String.valueOf(((MusicPanel) aLambdaS478S0200000_5.l0).getMusic().hashCode()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$32(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        IService service = ServiceManager.getService(IMiddlewareHostSocial.class);
        Intrinsics.checkNotNull(service);
        Context context = ((KtvRoomContainerBaseWidget) aLambdaS478S0200000_5.l1).context;
        Intrinsics.checkNotNullExpressionValue(context, "context");
        ((IMiddlewareHostSocial) service).inviteFriendByIM(context, (IBaseUser) aLambdaS478S0200000_5.l0, new ALambdaS889S0100000_5((KtvRoomContainerBaseWidget) aLambdaS478S0200000_5.l1, 188));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$33(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        Map<String, C271120Ad9> map;
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((KtvRoomSelectedMusicViewHolder) aLambdaS478S0200000_5.l1).u2(false);
        C298690BgW.f.getClass();
        C298690BgW c298690BgWLIZ = C271160AdD.LIZ();
        if (c298690BgWLIZ != null && (map = c298690BgWLIZ.c) != null) {
            map.remove(String.valueOf(((MusicPanel) aLambdaS478S0200000_5.l0).getMusic().hashCode()));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$36(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        if (C0C7H.LJIIJ().LJIIJJI()) {
            ((MultiChorusViewModel) aLambdaS478S0200000_5.l1).cl1((MusicPanel) aLambdaS478S0200000_5.l0, AFLambdaS357S0000000_5.get$arr$(113), AFLambdaS357S0000000_5.get$arr$(114));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$37(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        C0A68.LIZ("SingleBroadcastMultiChorusStrategy", "multiChorusPrepareApply success");
        C0C7H.LJIIJ().LJIILL(1);
        ((InterfaceC270600AcJ) aLambdaS478S0200000_5.l0).LIZ((IApplyResult) C21248617yr.LIZLLL(IApplyResult.class));
        ((C270480Ac7) aLambdaS478S0200000_5.l1).LIZLLL = true;
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$38(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        ((C04YE) aLambdaS478S0200000_5.l0).accept(Boolean.TRUE);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("multiChorusPrepareApplyPermit, success, ");
        sb.append(((C12M5) obj).logId);
        ALogger.w("SingleBroadcastMultiChorusStrategy", StringBuilderCache.release(sb));
        ((C270480Ac7) aLambdaS478S0200000_5.l1).LIZIZ.lambda$put$1("cmd_ktv_component_init_link", new C269700Aar(8, 6));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        Throwable th = (Throwable) obj;
        C288100BAv c288100BAv = ((InteractGameFeedbackDialog) aLambdaS478S0200000_5.l1).adapter;
        if (c288100BAv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adapter");
            c288100BAv = null;
        }
        c288100BAv.b = (List) aLambdaS478S0200000_5.l0;
        c288100BAv.notifyDataSetChanged();
        ((InteractGameFeedbackDialog) aLambdaS478S0200000_5.l1).logError("从server获取游戏反馈tag列表失败", th);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$40(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        boolean z;
        C268840AYt it = (C268840AYt) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C268820AYr c268820AYr = (C268820AYr) aLambdaS478S0200000_5.l1;
        if (c268820AYr.LIZ == it.LIZJ && Intrinsics.areEqual(c268820AYr.LIZJ, it.LIZLLL)) {
            ((Function1) aLambdaS478S0200000_5.l0).invoke(it);
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        NextLiveData<List<KtvMVInfo>> nextLiveData = ((OpusMvModel) aLambdaS478S0200000_5.l1).LJII;
        List<KtvMVInfo> list = ((GetOfficialMVListResponse) c12m5.LIZJ).b;
        if (list != null && (!list.isEmpty())) {
            nextLiveData.setValue(list);
            ((OpusMvModel) aLambdaS478S0200000_5.l1).LJIIJ = Long.valueOf(System.currentTimeMillis());
            Function1 function1 = (Function1) aLambdaS478S0200000_5.l0;
            if (function1 != null) {
                function1.invoke(c12m5.LIZJ);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        CommonSearchViewModel commonSearchViewModel = (CommonSearchViewModel) aLambdaS478S0200000_5.l1;
        commonSearchViewModel.p = false;
        commonSearchViewModel.Zk1().setValue(new ArrayList());
        ((Function1) aLambdaS478S0200000_5.l0).invoke(Boolean.FALSE);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        List<RecommendItem> listLIZ = ((PersonalKaraokeKtvLiveRoomRecommendResponse) ((C12M5) obj).LIZJ).LIZ();
        if (listLIZ != null && (!listLIZ.isEmpty())) {
            SoloKtvOrderSongViewModel soloKtvOrderSongViewModel = (SoloKtvOrderSongViewModel) aLambdaS478S0200000_5.l1;
            Function1 function1 = (Function1) aLambdaS478S0200000_5.l0;
            soloKtvOrderSongViewModel.h = listLIZ;
            function1.invoke(listLIZ);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        List<C0AED> list = (List) obj;
        if (list != null) {
            List list2 = (List) aLambdaS478S0200000_5.l1;
            Map map = (Map) aLambdaS478S0200000_5.l0;
            for (C0AED c0aed : list) {
                String str = c0aed.a;
                if (Intrinsics.areEqual(str, "net")) {
                    list2.add(c0aed);
                } else if (Intrinsics.areEqual(str, "local")) {
                    String str2 = c0aed.c;
                    if (str2 == null) {
                        str2 = "";
                    }
                    map.put(str2, c0aed);
                } else {
                    throw new IllegalArgumentException("SimpleGameInfo 没有指定 from 参数");
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        List<C0AED> list = (List) obj;
        if (list != null) {
            List list2 = (List) aLambdaS478S0200000_5.l1;
            Map map = (Map) aLambdaS478S0200000_5.l0;
            for (C0AED c0aed : list) {
                String str = c0aed.a;
                if (Intrinsics.areEqual(str, "net")) {
                    list2.add(c0aed);
                } else if (Intrinsics.areEqual(str, "local")) {
                    String str2 = c0aed.c;
                    if (str2 == null) {
                        str2 = "";
                    }
                    map.put(str2, c0aed);
                } else {
                    throw new IllegalArgumentException("SimpleGameInfo 没有指定 from 参数");
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) throws JSONException {
        boolean z;
        AbstractC19783912Ly it = (AbstractC19783912Ly) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0PRG.LJJIJIIJI(((MusicPanel) aLambdaS478S0200000_5.l0).getMusic().LJIILIIL(), "cut_api_success");
        MusicPanel musicPanel = (MusicPanel) aLambdaS478S0200000_5.l0;
        String str = it.logId;
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null && num.intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        C0PQD.LJIIJJI(musicPanel, str, z);
        ((CutMusicControlNode) aLambdaS478S0200000_5.l1).LJI((MusicPanel) aLambdaS478S0200000_5.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) throws JSONException {
        boolean z;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0PRG.LJJIJIIJI(((MusicPanel) aLambdaS478S0200000_5.l0).getMusic().LJIILIIL(), "cut_api_fail");
        MusicPanel musicPanel = (MusicPanel) aLambdaS478S0200000_5.l0;
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null && num.intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        C0PQD.LJIIJ(musicPanel, it, z);
        ((CutMusicControlNode) aLambdaS478S0200000_5.l1).LJFF((MusicPanel) aLambdaS478S0200000_5.l0);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) throws JSONException {
        boolean z;
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0PRG.LJJIJIIJI(((MusicPanel) aLambdaS478S0200000_5.l0).getMusic().LJIILIIL(), "cut_api_fail");
        MusicPanel musicPanel = (MusicPanel) aLambdaS478S0200000_5.l0;
        Integer num = (Integer) C0C7H.LJIIJ().LIZIZ;
        if (num != null && num.intValue() == 2) {
            z = true;
        } else {
            z = false;
        }
        C0PQD.LJIIJ(musicPanel, it, z);
        ((CutMusicControlNode) aLambdaS478S0200000_5.l1).LJFF((MusicPanel) aLambdaS478S0200000_5.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        List<MusicPanel> arrayList;
        AbstractC19783912Ly it = (AbstractC19783912Ly) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0PS0 c0ps0 = ((BaseOrderSongViewModel) aLambdaS478S0200000_5.l1).c;
        if (c0ps0 == null || (arrayList = c0ps0.al1()) == null) {
            arrayList = new ArrayList<>();
        }
        List<MusicPanel> mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList);
        if (mutableList.indexOf((MusicPanel) aLambdaS478S0200000_5.l0) >= 2) {
            mutableList.remove((MusicPanel) aLambdaS478S0200000_5.l0);
            mutableList.add(1, (MusicPanel) aLambdaS478S0200000_5.l0);
        }
        ToastUtil.centerToast(R.string.__res_0x7f119f31);
        ((BaseOrderSongViewModel) aLambdaS478S0200000_5.l1).ol1(mutableList);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        Throwable error = (Throwable) obj;
        Intrinsics.checkNotNullParameter(error, "error");
        ((BaseOrderSongViewModel) aLambdaS478S0200000_5.l1).f6685m.LIZ = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getSungSongList fail,");
        sb.append(error.getMessage());
        String strRelease = StringBuilderCache.release(sb);
        String strLIZIZ = C269880Ab9.LIZIZ();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(strRelease);
        sb2.append(", invoke class :");
        sb2.append(BaseOrderSongViewModel.class.getSimpleName());
        ALogger.i(strLIZIZ, StringBuilderCache.release(sb2));
        Function1 function1 = (Function1) aLambdaS478S0200000_5.l0;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((KtvComponentOrderSongViewModel) aLambdaS478S0200000_5.l1).U.LIZ = false;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" getMultiChorusWaitingList, failure, logId=");
        sb.append(C269830Ab4.LIZJ(it));
        sb.append(" msg: ");
        sb.append(it.getMessage());
        C0A68.LIZ("BaseOrderSongViewModel", StringBuilderCache.release(sb));
        Function1 function1 = (Function1) aLambdaS478S0200000_5.l0;
        if (function1 != null) {
            function1.invoke(Boolean.FALSE);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        DATA data = c12m5.LIZJ;
        if (data == 0) {
            ((Function1) aLambdaS478S0200000_5.l0).invoke(1);
        } else if (((C2466709eo) data).c) {
            ((Function1) aLambdaS478S0200000_5.l0).invoke(Integer.valueOf(((C2466709eo) data).a));
        } else {
            ((Function2) aLambdaS478S0200000_5.l1).invoke(Integer.valueOf(((C2466709eo) data).a), Long.valueOf(((C2466709eo) c12m5.LIZJ).b));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object it) {
        Map<String, C271120Ad9> map;
        Intrinsics.checkNotNullParameter(it, "it");
        KtvComponentTopBarControlContainer ktvComponentTopBarControlContainer = (KtvComponentTopBarControlContainer) aLambdaS478S0200000_5.l1;
        KtvContext.L1.getClass();
        ktvComponentTopBarControlContainer.LJIIIIZZ(C0PWP.LJI().Fl1());
        if (C0C7H.LJIIJ().LJIIL()) {
            C271170AdE.LJFF((MusicPanel) aLambdaS478S0200000_5.l0, "request_tab", "join_chorus");
        } else {
            C298690BgW.f.getClass();
            C298690BgW c298690BgWLIZ = C271160AdD.LIZ();
            if (c298690BgWLIZ != null && (map = c298690BgWLIZ.c) != null) {
                MusicPanel musicPanel = (MusicPanel) aLambdaS478S0200000_5.l0;
                map.put(String.valueOf(musicPanel.getMusic().hashCode()), new C271120Ad9(musicPanel, "request_tab", "join_chorus"));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$34(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object it) {
        Map<String, C271120Ad9> map;
        Intrinsics.checkNotNullParameter(it, "it");
        ((KtvRoomSelectedMusicViewHolder) aLambdaS478S0200000_5.l1).u2(true);
        if (C0C7H.LJIIJ().LJIIL()) {
            C271170AdE.LJFF((MusicPanel) aLambdaS478S0200000_5.l0, "order_list", "join_chorus");
        } else {
            C298690BgW.f.getClass();
            C298690BgW c298690BgWLIZ = C271160AdD.LIZ();
            if (c298690BgWLIZ != null && (map = c298690BgWLIZ.c) != null) {
                MusicPanel musicPanel = (MusicPanel) aLambdaS478S0200000_5.l0;
                map.put(String.valueOf(musicPanel.getMusic().hashCode()), new C271120Ad9(musicPanel, "order_list", "join_chorus"));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$41(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        Throwable th = (Throwable) obj;
        ((KtvMvModel) aLambdaS478S0200000_5.l1).j.remove((C268820AYr) aLambdaS478S0200000_5.l0);
        int iLIZ = C0B9E.LIZ(th);
        String strLIZIZ = C0B9E.LIZIZ(th);
        ArrayList<Function3<C268840AYt, Integer, String, Unit>> arrayList = ((C268820AYr) aLambdaS478S0200000_5.l0).LJFF;
        if (arrayList != null) {
            Iterator<Function3<C268840AYt, Integer, String, Unit>> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().invoke(null, Integer.valueOf(iLIZ), strLIZIZ);
            }
        }
        Function3<? super String, ? super Long, ? super String, Unit> function3 = ((KtvMvModel) aLambdaS478S0200000_5.l1).h;
        if (function3 != null) {
            function3.invoke(null, Long.valueOf(((C268820AYr) aLambdaS478S0200000_5.l0).LIZ), ((C268820AYr) aLambdaS478S0200000_5.l0).LIZJ);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("requestAndNotifyAllMvInfoBySong error ");
        sb.append(th.getMessage());
        C652010Pb2.LJ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$44(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        Object obj2;
        JsonObject jsonObjectLIZ;
        int i;
        Pair pair = (Pair) obj;
        if (pair != null && pair.first != null && !((List) pair.first).isEmpty() && (obj2 = pair.second) != null && (jsonObjectLIZ = ((FeedExtra) obj2).LIZ()) != null) {
            C279670Aqw c279670Aqw = (C279670Aqw) aLambdaS478S0200000_5.l0;
            DrawRoomListModel drawRoomListModel = (DrawRoomListModel) aLambdaS478S0200000_5.l1;
            Object first = pair.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            for (FeedItem feedItem : (Iterable) first) {
                feedItem.logPb = jsonObjectLIZ.toString();
                if (c279670Aqw.LIZIZ == 0) {
                    i = 1;
                } else {
                    i = 2;
                }
                feedItem.pullType = i;
                drawRoomListModel.getClass();
                DrawRoomListModel.LJIIIIZZ(feedItem);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$46(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        PreviewExposeData previewExposeData;
        PortraitData portraitData;
        Long exhibitionPaid;
        String exhibitionPaidTipText;
        Room room = (Room) ((Response) obj).data;
        if (room != null && (previewExposeData = room.exposeData) != null) {
            PreviewExposeData previewExposeData2 = ((Room) aLambdaS478S0200000_5.l0).exposeData;
            if (previewExposeData2 != null) {
                previewExposeData2.setRevenueData(previewExposeData.getRevenueData());
            }
            PreviewExposeData previewExposeData3 = ((Room) aLambdaS478S0200000_5.l0).exposeData;
            if (previewExposeData3 != null && (portraitData = previewExposeData3.getPortraitData()) != null && (exhibitionPaid = portraitData.getExhibitionPaid()) != null && exhibitionPaid.longValue() == 1) {
                InterfaceC924290a3E interfaceC924290a3E = ((PreviewActivitiesPkController) aLambdaS478S0200000_5.l1).LIZLLL;
                PreviewPromotionSyncData previewPromotionSyncData = new PreviewPromotionSyncData();
                previewPromotionSyncData.setType(998);
                RevenueData revenueData = previewExposeData.getRevenueData();
                if (revenueData != null) {
                    exhibitionPaidTipText = revenueData.getExhibitionPaidTipText();
                } else {
                    exhibitionPaidTipText = null;
                }
                previewPromotionSyncData.setText(exhibitionPaidTipText);
                interfaceC924290a3E.Nc(previewPromotionSyncData);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0094  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$17(kotlin.jvm.internal.ALambdaS478S0200000_5 r7, java.lang.Object r8) throws org.json.JSONException {
        /*
            X.12M5 r8 = (X.C12M5) r8
            java.lang.String r0 = "it"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.0PRG r2 = X.C0PRG.LIZIZ
            java.lang.Object r1 = r7.l0
            com.bytedance.android.livesdk.message.model.MusicPanel r1 = (com.bytedance.android.livesdk.message.model.MusicPanel) r1
            java.lang.String r0 = "choose_api_success"
            r4 = 0
            r2.LIZLLL(r1, r0, r4)
            java.lang.Object r0 = r7.l1
            com.bytedance.android.livesdk.ktvimpl.base.controlnode.AddMusicControlNode r0 = (com.bytedance.android.livesdk.ktvimpl.base.controlnode.AddMusicControlNode) r0
            com.bytedance.android.livesdk.message.model.MusicPanel r2 = r0.LIZ
            java.lang.String r1 = r8.logId
            java.lang.String r0 = "musicPanel"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r0)
            java.lang.String r0 = "logId"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            X.C0PQD.LIZIZ(r2, r5)
            r5.put(r0, r1)
            com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness r0 = com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceBusiness.KTV
            com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent r1 = com.bytedance.android.live.liveinteract.api.trace.MultiTraceData$TraceEvent.AddSongChain
            java.lang.String r2 = "addSong"
            r3 = 0
            r6 = 88
            X.C936650aNA.LIZIZ(r0, r1, r2, r3, r4, r5, r6)
            X.0rPs r0 = X.C309360Bxj.LJIIJ()
            if (r0 == 0) goto L94
            X.04Zt r0 = r0.Ua()
            if (r0 == 0) goto L94
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L94
            X.0rPs r0 = X.C309360Bxj.LJIIJ()
            if (r0 == 0) goto L64
            X.06eo r0 = r0.getLiveMode()
            if (r0 == 0) goto L64
            java.lang.Object r4 = r0.getValue()
        L64:
            com.bytedance.android.livesdkapi.depend.model.live.LiveMode r0 = com.bytedance.android.livesdkapi.depend.model.live.LiveMode.SCREEN_RECORD
            if (r4 == r0) goto L94
            DATA r0 = r8.LIZJ
            com.bytedance.android.live.ktv.common.model.api.PromptsResult r0 = (com.bytedance.android.live.ktv.common.model.api.PromptsResult) r0
            java.lang.String r0 = r0.getPromptWithEarphone()
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            DATA r0 = r8.LIZJ
            com.bytedance.android.live.ktv.common.model.api.PromptsResult r0 = (com.bytedance.android.live.ktv.common.model.api.PromptsResult) r0
            if (r1 != 0) goto L8f
            java.lang.String r0 = r0.getPromptWithEarphone()
        L7e:
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
        L81:
            java.lang.Object r1 = r7.l1
            com.bytedance.android.livesdk.ktvimpl.base.controlnode.AddMusicControlNode r1 = (com.bytedance.android.livesdk.ktvimpl.base.controlnode.AddMusicControlNode) r1
            java.lang.Object r0 = r7.l0
            com.bytedance.android.livesdk.message.model.MusicPanel r0 = (com.bytedance.android.livesdk.message.model.MusicPanel) r0
            r1.LJII(r0)
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L8f:
            java.lang.String r0 = r0.getPrompt()
            goto L7e
        L94:
            DATA r0 = r8.LIZJ
            com.bytedance.android.live.ktv.common.model.api.PromptsResult r0 = (com.bytedance.android.live.ktv.common.model.api.PromptsResult) r0
            java.lang.String r0 = r0.getPrompt()
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            goto L81
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS478S0200000_5.invoke$17(kotlin.jvm.internal.ALambdaS478S0200000_5, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        ToolbarPermissionAlertResponse toolbarPermissionAlertResponse;
        boolean zBooleanValue;
        String str;
        String str2;
        C12M5 c12m5 = (C12M5) obj;
        if (c12m5 != null && (toolbarPermissionAlertResponse = (ToolbarPermissionAlertResponse) c12m5.LIZJ) != null) {
            InterfaceC269820Ab3 interfaceC269820Ab3 = (InterfaceC269820Ab3) aLambdaS478S0200000_5.l0;
            Context context = (Context) aLambdaS478S0200000_5.l1;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onPermissionCheckResult: ");
            sb.append(toolbarPermissionAlertResponse.a);
            ALogger.i("LiveToolbarPermissionCheckHelper", StringBuilderCache.release(sb));
            Boolean bool = toolbarPermissionAlertResponse.a;
            if (bool != null) {
                zBooleanValue = bool.booleanValue();
            } else {
                zBooleanValue = false;
            }
            interfaceC269820Ab3.LIZ(zBooleanValue);
            if (Intrinsics.areEqual(toolbarPermissionAlertResponse.a, Boolean.FALSE) && context != null) {
                LiveDialog.Builder builder = new LiveDialog.Builder(context, 12);
                C297850BfA c297850BfA = builder.LIZ;
                c297850BfA.LJIIJJI = false;
                C2570509vY c2570509vY = toolbarPermissionAlertResponse.b;
                String str3 = "";
                if (c2570509vY == null || (str = c2570509vY.a) == null) {
                    str = "";
                }
                c297850BfA.LIZJ = str;
                if (c2570509vY != null && (str2 = c2570509vY.b) != null) {
                    str3 = str2;
                }
                c297850BfA.LIZLLL = str3;
                c297850BfA.LJIILLIIL = true;
                c297850BfA.LJIIZILJ = new ACListenerS16S0200000_2(context, toolbarPermissionAlertResponse, 64);
                builder.LIZJ(2, "我知道了", new ACListenerS534S0100000_5(toolbarPermissionAlertResponse, 0));
                builder.LJII();
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        String str;
        String str2;
        C270770Aca c270770AcaFC;
        C270860Acj c270860AcjTj;
        kotlin.Pair<Integer, UpdateTabType> pairGX;
        String sortType = (String) obj;
        Intrinsics.checkNotNullParameter(sortType, "sortType");
        InterfaceC655010Pfs interfaceC655010Pfs = ((MineFirstLevelTabFragment) aLambdaS478S0200000_5.l1).baseOrderSongViewModel;
        if (interfaceC655010Pfs != null) {
            interfaceC655010Pfs.TT0(sortType, (C270860Acj) aLambdaS478S0200000_5.l0);
        }
        InterfaceC271390Ada commonOrderSongViewModel = ((MineFirstLevelTabFragment) aLambdaS478S0200000_5.l1).getCommonOrderSongViewModel();
        boolean z = false;
        if (commonOrderSongViewModel != null && (pairGX = commonOrderSongViewModel.GX()) != null && pairGX.getFirst().intValue() == ((C270860Acj) aLambdaS478S0200000_5.l0).LJIIIIZZ) {
            z = true;
        }
        InterfaceC271390Ada commonOrderSongViewModel2 = ((MineFirstLevelTabFragment) aLambdaS478S0200000_5.l1).getCommonOrderSongViewModel();
        ModeType modeTypeN41 = null;
        if (commonOrderSongViewModel2 != null && (c270860AcjTj = commonOrderSongViewModel2.Tj(((C270860Acj) aLambdaS478S0200000_5.l0).LJIIIIZZ)) != null) {
            str = c270860AcjTj.LIZ;
        } else {
            str = null;
        }
        boolean zAreEqual = Intrinsics.areEqual(str, ((C270860Acj) aLambdaS478S0200000_5.l0).LIZ);
        if (z && zAreEqual) {
            C270860Acj c270860Acj = (C270860Acj) aLambdaS478S0200000_5.l0;
            int i = c270860Acj.LJIIIIZZ;
            String str3 = c270860Acj.LIZIZ;
            InterfaceC655010Pfs interfaceC655010Pfs2 = ((MineFirstLevelTabFragment) aLambdaS478S0200000_5.l1).baseOrderSongViewModel;
            if (interfaceC655010Pfs2 == null || (c270770AcaFC = interfaceC655010Pfs2.FC()) == null || (str2 = c270770AcaFC.LIZ) == null) {
                str2 = "";
            }
            InterfaceC655010Pfs interfaceC655010Pfs3 = ((MineFirstLevelTabFragment) aLambdaS478S0200000_5.l1).baseOrderSongViewModel;
            if (interfaceC655010Pfs3 != null) {
                modeTypeN41 = interfaceC655010Pfs3.n41();
            }
            KSongOrderSongUtilKt.LJIIL(sortType, i, str3, str2, modeTypeN41);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$42(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        String str;
        C12M5 c12m5 = (C12M5) obj;
        GetAtmosphereVideoResponse getAtmosphereVideoResponse = (GetAtmosphereVideoResponse) c12m5.LIZJ;
        C264810AJg videoInfo = getAtmosphereVideoResponse.getVideoInfo();
        C264810AJg videoInfo2 = getAtmosphereVideoResponse.getVideoInfo();
        String str2 = null;
        if (videoInfo2 != null) {
            str = videoInfo2.b;
            if (str != null && videoInfo != null) {
                C268840AYt c268840AYt = new C268840AYt(new C268820AYr(-1L, null, "", null, null, 24), str, videoInfo.c, videoInfo.e, videoInfo.d);
                Function1 function1 = (Function1) aLambdaS478S0200000_5.l0;
                List<String> list = videoInfo.f;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (!TextUtils.isEmpty((String) next)) {
                            str2 = next;
                            break;
                        }
                    }
                    str2 = str2;
                }
                c268840AYt.LJIIL = str2;
                if (function1 != null) {
                    function1.invoke(c268840AYt);
                }
            }
            return Unit.INSTANCE;
        }
        str = null;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("vId/videoInfo is null, ");
        sb.append(c12m5.logId);
        ALogger.e("KtvMvModel", StringBuilderCache.release(sb));
        Function3<? super String, ? super Long, ? super String, Unit> function3 = ((KtvMvModel) aLambdaS478S0200000_5.l1).h;
        if (function3 != null) {
            function3.invoke(str, null, null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        String str;
        boolean zContains;
        Object obj2;
        PersonalSongInfo personalSongInfoLJJII;
        C12M5 it = (C12M5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        List<MusicPanel> list = (List) aLambdaS478S0200000_5.l0;
        BaseOrderSongViewModel baseOrderSongViewModel = (BaseOrderSongViewModel) aLambdaS478S0200000_5.l1;
        for (MusicPanel musicPanel : list) {
            String fromRequestType = musicPanel.getFromRequestType();
            C270770Aca c270770Aca = baseOrderSongViewModel.u;
            if (c270770Aca == null || (str = c270770Aca.LIZ) == null) {
                str = "bottom";
            }
            String userType = C270760AcZ.LJI();
            String strLJIJJ = musicPanel.getMusic().LJIJJ();
            String str2 = "";
            if (strLJIJJ == null) {
                strLJIJJ = "";
            }
            long jLJIILIIL = musicPanel.getMusic().LJIILIIL();
            boolean zIsKtvModeDuringSinging = musicPanel.isKtvModeDuringSinging();
            List<String> tags = musicPanel.getMusic().getTags();
            if (tags != null) {
                zContains = tags.contains("原唱");
            } else {
                zContains = false;
            }
            Intrinsics.checkNotNullParameter(fromRequestType, "fromRequestType");
            Intrinsics.checkNotNullParameter(userType, "userType");
            kotlin.Pair[] pairArr = new kotlin.Pair[12];
            pairArr[0] = TuplesKt.to("from_request_type", fromRequestType);
            pairArr[1] = TuplesKt.to("enter_from", str);
            pairArr[2] = TuplesKt.to("user_type", userType);
            pairArr[3] = TuplesKt.to("song_name", strLJIJJ);
            pairArr[4] = TuplesKt.to("function_type", "ktv");
            pairArr[5] = TuplesKt.to("song_id", String.valueOf(jLJIILIIL));
            pairArr[6] = TuplesKt.to("is_priority_sing", "0");
            String str3 = ProfileManager.VERSION;
            if (!zIsKtvModeDuringSinging) {
                obj2 = "0";
            } else {
                obj2 = ProfileManager.VERSION;
            }
            pairArr[7] = TuplesKt.to("is_original", obj2);
            if (!zContains) {
                str3 = "0";
            }
            pairArr[8] = TuplesKt.to("is_original_flag", str3);
            pairArr[9] = TuplesKt.to("is_play_all", "0");
            pairArr[10] = TuplesKt.to("is_sing_match", String.valueOf(1));
            pairArr[11] = TuplesKt.to("live_type", KtvLoggerHelper.LJJIIZI());
            HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
            KtvLoggerHelper.LJJLIIIJL(mapHashMapOf);
            C269520AaZ.LIZIZ(mapHashMapOf);
            mapHashMapOf.put("midi_score", "");
            KtvMusic music = musicPanel.getMusic();
            if (music != null && (personalSongInfoLJJII = music.LJJII()) != null) {
                double midiScore = personalSongInfoLJJII.getMidiScore();
                if (midiScore > 0.0d) {
                    mapHashMapOf.put("midi_score", String.valueOf(midiScore));
                }
            }
            KtvLoggerHelper.LJJLIIIJLJLI(musicPanel, mapHashMapOf);
            String topUserIdString = musicPanel.getTopUserIdString();
            if (topUserIdString != null) {
                str2 = topUserIdString;
            }
            C269520AaZ.LIZJ(str2, mapHashMapOf);
            if (Intrinsics.areEqual(fromRequestType, "recommend") || Intrinsics.areEqual(fromRequestType, "推荐")) {
                C270210Abg.LIZ(musicPanel, mapHashMapOf, true);
            }
            C648850PQi.LIZIZ(mapHashMapOf);
            MiddlewareLiveLogger.inst().sendLogAsync("livesdk_ksong_request_song_success", mapHashMapOf, IRoom.class, C274780Aj3.class);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) {
        FragmentManager supportFragmentManager;
        int height;
        String str;
        MutableLiveData mutableLiveDataLIZIZ;
        C269730Aau c269730Aau;
        MutableLiveData mutableLiveDataLIZIZ2;
        C269730Aau c269730Aau2;
        DialogFragment dialogFragment;
        C269730Aau c269730Aau3;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C650330PWa.n.getClass();
        MutableLiveData mutableLiveDataLIZIZ3 = C268680AYd.LIZIZ();
        if (mutableLiveDataLIZIZ3 != null && (c269730Aau3 = (C269730Aau) mutableLiveDataLIZIZ3.getValue()) != null && c269730Aau3.LJ) {
            KSongOrderSongUtilKt.LIZIZ((Context) aLambdaS478S0200000_5.l0, CloseOrderSongDialogSource.AUTO);
            C648970PQu.LIZJ("video_chorus");
        } else {
            FragmentActivity fragmentActivityLIZIZ = C1295704vQ.LIZIZ((Context) aLambdaS478S0200000_5.l0);
            if (fragmentActivityLIZIZ != null && (supportFragmentManager = fragmentActivityLIZIZ.getSupportFragmentManager()) != null) {
                Fragment fragmentFindFragmentByTag = supportFragmentManager.findFragmentByTag("KSongSettingDialog");
                if ((fragmentFindFragmentByTag instanceof DialogFragment) && (dialogFragment = (DialogFragment) fragmentFindFragmentByTag) != null) {
                    dialogFragment.dismissAllowingStateLoss();
                }
                KSongSettingDialog.Companion.getClass();
                KSongSettingDialog kSongSettingDialog = new KSongSettingDialog();
                FrameLayout frameLayout = ((SettingEntranceView) aLambdaS478S0200000_5.l1).b;
                if (frameLayout != null) {
                    height = frameLayout.getHeight();
                } else {
                    height = -1;
                }
                kSongSettingDialog.injectKtvTopControlBarHeight(height);
                kSongSettingDialog.show(supportFragmentManager, "KSongSettingDialog");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C271170AdE.LIZ(linkedHashMap);
                C271170AdE.LIZJ(linkedHashMap);
                C271180AdF.LJIILIIL(linkedHashMap);
                C298690BgW.f.getClass();
                if (C271160AdD.LJ() && (mutableLiveDataLIZIZ2 = C268680AYd.LIZIZ()) != null && (c269730Aau2 = (C269730Aau) mutableLiveDataLIZIZ2.getValue()) != null && c269730Aau2.LIZ && C0C07.LJLIIL.LIZ().booleanValue()) {
                    str = ProfileManager.VERSION;
                } else {
                    str = "0";
                }
                linkedHashMap.put("is_yellow_dot", str);
                linkedHashMap.put("play_mode", KtvLoggerHelper.LJJIIZ());
                linkedHashMap.put("function_type2", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionTypeForLog());
                MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_playmode_ksong_setting_click", linkedHashMap, IRoom.class, C274780Aj3.class);
                if (C271160AdD.LJ() && (mutableLiveDataLIZIZ = C268680AYd.LIZIZ()) != null && (c269730Aau = (C269730Aau) mutableLiveDataLIZIZ.getValue()) != null && c269730Aau.LIZ) {
                    View view = ((SettingEntranceView) aLambdaS478S0200000_5.l1).a;
                    if (view != null) {
                        view.setVisibility(8);
                    }
                    PluginProperty<Boolean> pluginProperty = C0C07.LJLIIL;
                    Boolean bool = Boolean.FALSE;
                    pluginProperty.getClass();
                    C289910BHu.LJ(pluginProperty, bool);
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$35(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) throws JSONException {
        String str;
        String strLJIJJLI;
        boolean z;
        InterfaceC1616790s4A interfaceC1616790s4A;
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        C0PRG c0prg = C0PRG.LIZIZ;
        MusicPanel musicPanel = (MusicPanel) aLambdaS478S0200000_5.l0;
        c0prg.getClass();
        Boolean boolValueOf = null;
        C0PRG.LJJIJIL(musicPanel, "start_choose", null);
        MusicPanel musicPanel2 = (MusicPanel) aLambdaS478S0200000_5.l0;
        Intrinsics.checkNotNullParameter(musicPanel2, "musicPanel");
        JSONObject jSONObjectLJJ = C0PQC.LJJ(musicPanel2.getMusic().LJIILIIL(), new JSONObject());
        String strLJIJJ = musicPanel2.getMusic().LJIJJ();
        String str2 = "";
        if (strLJIJJ == null) {
            strLJIJJ = "";
        }
        C0PRG.LJJIIZI(LinkMonitorData.BusinessColdPreviewOrderSong, C0PQC.LJJI(strLJIJJ, jSONObjectLJJ));
        C650040PUx.o.getClass();
        C650040PUx c650040PUxLIZ = C269190Aa2.LIZ();
        if (c650040PUxLIZ != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) c650040PUxLIZ.d.LIZ(c650040PUxLIZ, C650040PUx.p[2])) != null) {
            Context context = it.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            interfaceC1616790s4A.LIZ(new C270270Abm(context, new AddMusicControlNode((MusicPanel) aLambdaS478S0200000_5.l0, (C0PZY) aLambdaS478S0200000_5.l1, 4)));
        }
        InterfaceC1591810rPs interfaceC1591810rPsLJIIJ = C309360Bxj.LJIIJ();
        if (interfaceC1591810rPsLJIIJ != null) {
            KtvLoggerHelper ktvLoggerHelper = KtvLoggerHelper.LIZ;
            String strLJII = C270760AcZ.LJII(interfaceC1591810rPsLJIIJ);
            String strLJIJJ2 = ((MusicPanel) aLambdaS478S0200000_5.l0).getMusic().LJIJJ();
            if (strLJIJJ2 == null) {
                strLJIJJ2 = "";
            }
            long jLJIILIIL = ((MusicPanel) aLambdaS478S0200000_5.l0).getMusic().LJIILIIL();
            String fromRequestType = ((MusicPanel) aLambdaS478S0200000_5.l0).getFromRequestType();
            String artistIdsString = ((MusicPanel) aLambdaS478S0200000_5.l0).getArtistIdsString();
            String strLJIIJ = ((MusicPanel) aLambdaS478S0200000_5.l0).getMusic().LJIIJ();
            if (strLJIIJ != null) {
                str2 = strLJIIJ;
            }
            KtvMusic music = ((MusicPanel) aLambdaS478S0200000_5.l0).getMusic();
            if (music != null && (strLJIJJLI = music.LJIJJLI()) != null) {
                if (strLJIJJLI.length() > 0) {
                    z = true;
                } else {
                    z = false;
                }
                boolValueOf = Boolean.valueOf(z);
            }
            C0PZY c0pzy = (C0PZY) aLambdaS478S0200000_5.l1;
            MusicPanel musicPanel3 = (MusicPanel) aLambdaS478S0200000_5.l0;
            c0pzy.getClass();
            kotlin.Pair[] pairArr = new kotlin.Pair[2];
            pairArr[0] = TuplesKt.to("song_type", C309490Bxw.LIZIZ(musicPanel3.getMusic()));
            List<String> tags = musicPanel3.getMusic().getTags();
            if (tags != null && tags.contains("原唱")) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            pairArr[1] = TuplesKt.to("is_original_flag", str);
            ktvLoggerHelper.LJIIJJI((MusicPanel) aLambdaS478S0200000_5.l0, "", strLJII, strLJIJJ2, jLJIILIIL, fromRequestType, false, artistIdsString, str2, MapsKt__MapsKt.hashMapOf(pairArr), null, null, null, null, null, boolValueOf);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$43(ALambdaS478S0200000_5 aLambdaS478S0200000_5, Object obj) throws JSONException {
        String str;
        boolean z;
        String str2;
        String str3;
        Boolean boolValueOf;
        String strRelease;
        C2567509v4 c2567509v4;
        String str4;
        C12M5 c12m5 = (C12M5) obj;
        if (((GetRealTimeChorusSettingResponse) c12m5.LIZJ).j) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11ae69));
        }
        if (((GetRealTimeChorusSettingResponse) c12m5.LIZJ).k) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11ae6d));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getChorusSetting success ");
        sb.append(((GetRealTimeChorusSettingResponse) c12m5.LIZJ).b);
        sb.append(' ');
        sb.append(((GetRealTimeChorusSettingResponse) c12m5.LIZJ).c);
        sb.append(" taskId ");
        C2567509v4 c2567509v42 = ((GetRealTimeChorusSettingResponse) c12m5.LIZJ).l;
        if (c2567509v42 != null) {
            str = c2567509v42.c;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append("  service : ");
        C311420C2n.c.getClass();
        sb.append(C648770PQa.LIZJ());
        C0AZG.LIZ("RealTimeChorusAnchorWidget", StringBuilderCache.release(sb));
        C2567509v4 c2567509v43 = ((GetRealTimeChorusSettingResponse) c12m5.LIZJ).l;
        boolean z2 = true;
        boolean z3 = false;
        if (C648770PQa.LIZJ() == null) {
            z = true;
        } else {
            z = false;
        }
        JSONObject jSONObject = new JSONObject();
        if (c2567509v43 != null) {
            str2 = c2567509v43.b;
        } else {
            str2 = null;
        }
        jSONObject.put("stream", str2);
        if (c2567509v43 != null) {
            str3 = c2567509v43.c;
        } else {
            str3 = null;
        }
        jSONObject.put("taskId", str3);
        if (c2567509v43 != null) {
            boolValueOf = Boolean.valueOf(c2567509v43.d);
        } else {
            boolValueOf = null;
        }
        jSONObject.put("isStarPush", boolValueOf);
        jSONObject.put("serverNotNull", z);
        C936650aNA.LIZIZ(MultiTraceData$TraceBusiness.RTChorus, MultiTraceData$TraceEvent.ChorusCDNStream, "GetChorusSettingSuccess", 0, null, jSONObject, 88);
        RealTimeChorusAnchorWidget realTimeChorusAnchorWidget = (RealTimeChorusAnchorWidget) aLambdaS478S0200000_5.l1;
        realTimeChorusAnchorWidget.F = realTimeChorusAnchorWidget.Li();
        GetRealTimeChorusSettingResponse getRealTimeChorusSettingResponse = (GetRealTimeChorusSettingResponse) c12m5.LIZJ;
        C648850PQi.LIZLLL = getRealTimeChorusSettingResponse.c;
        C648850PQi.LIZJ = getRealTimeChorusSettingResponse.b;
        C2567509v4 c2567509v44 = getRealTimeChorusSettingResponse.l;
        if (c2567509v44 != null && (str4 = c2567509v44.c) != null && str4.length() != 0) {
            z2 = false;
        }
        if (z2 && ((Boolean) KtvSettingHelper.LJJLIIIIJ.getValue()).booleanValue() && (c2567509v4 = ((GetRealTimeChorusSettingResponse) c12m5.LIZJ).l) != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("mass_chorus-");
            sb2.append(((Ref.LongRef) aLambdaS478S0200000_5.l0).element);
            c2567509v4.c = StringBuilderCache.release(sb2);
        }
        InterfaceC648780PQb interfaceC648780PQbLIZJ = C648770PQa.LIZJ();
        if (interfaceC648780PQbLIZJ != null) {
            C2567509v4 c2567509v45 = ((GetRealTimeChorusSettingResponse) c12m5.LIZJ).l;
            if (c2567509v45 == null || (strRelease = c2567509v45.c) == null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("mass_chorus-");
                sb3.append(((Ref.LongRef) aLambdaS478S0200000_5.l0).element);
                strRelease = StringBuilderCache.release(sb3);
            }
            C2567509v4 c2567509v46 = ((GetRealTimeChorusSettingResponse) c12m5.LIZJ).l;
            if (c2567509v46 != null) {
                z3 = c2567509v46.d;
            }
            interfaceC648780PQbLIZJ.L4(strRelease, z3);
        }
        GetRealTimeChorusSettingResponse getRealTimeChorusSettingResponse2 = (GetRealTimeChorusSettingResponse) c12m5.LIZJ;
        C648850PQi.LJIIIIZZ(getRealTimeChorusSettingResponse2.b, getRealTimeChorusSettingResponse2.c, getRealTimeChorusSettingResponse2.d, ((RealTimeChorusAnchorWidget) aLambdaS478S0200000_5.l1).F);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS478S0200000_5(InteractGameFeedbackDialog interactGameFeedbackDialog, InteractGameFeedbackDialog interactGameFeedbackDialog2, List<String> list) {
        super(1);
        this.$t = list;
        this.l1 = interactGameFeedbackDialog;
        this.l0 = interactGameFeedbackDialog2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS478S0200000_5(OpusMvModel opusMvModel, OpusMvModel opusMvModel2, Function1<? super GetOfficialMVListResponse, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = opusMvModel;
        this.l0 = opusMvModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS478S0200000_5(List list, List<C0AED> list2, Map<String, C0AED> map) {
        super(1);
        this.$t = map;
        this.l1 = list;
        this.l0 = list2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS478S0200000_5(KtvComponentOrderSongViewModel ktvComponentOrderSongViewModel, KtvComponentOrderSongViewModel ktvComponentOrderSongViewModel2, Function1<? super Boolean, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = ktvComponentOrderSongViewModel;
        this.l0 = ktvComponentOrderSongViewModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS478S0200000_5(KtvRoomContainerBaseWidget ktvRoomContainerBaseWidget, IBaseUser iBaseUser, int i) {
        super(1);
        this.$t = i;
        this.l1 = ktvRoomContainerBaseWidget;
        this.l0 = iBaseUser;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS478S0200000_5(KtvMvModel ktvMvModel, KtvMvModel ktvMvModel2, Function1<? super C268840AYt, Unit> function1) {
        super(1);
        this.$t = function1;
        this.l1 = ktvMvModel;
        this.l0 = ktvMvModel2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS478S0200000_5(KtvComponentOrderSongViewModel ktvComponentOrderSongViewModel, KtvMusic ktvMusic, int i) {
        super(1);
        this.$t = i;
        this.l1 = ktvComponentOrderSongViewModel;
        this.l0 = ktvMusic;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS478S0200000_5(AddMusicControlNode addMusicControlNode, MusicPanel musicPanel, int i) {
        super(1);
        this.$t = i;
        this.l1 = addMusicControlNode;
        this.l0 = musicPanel;
    }
}
