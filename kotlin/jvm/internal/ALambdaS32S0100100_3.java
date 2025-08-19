package kotlin.jvm.internal;

import X.AnonymousClass0701;
import X.C068J;
import X.C06JH;
import X.C07JV;
import X.C07Z8;
import X.C07ZT;
import X.C07ZU;
import X.C07ZW;
import X.C0IJT;
import X.C1140104Rg;
import X.C12M5;
import X.C1428360nAF;
import X.C1621630sBy;
import X.C1704906fE;
import X.C1721806hx;
import X.C1767706pM;
import X.C1819006xd;
import X.C274780Aj3;
import X.C913030Zl4;
import X.C941030aUE;
import X.C944720aaB;
import X.C951570alE;
import X.InterfaceC1162304Zu;
import X.InterfaceC1692906dI;
import X.InterfaceC1693806dR;
import X.InterfaceC1767806pN;
import X.InterfaceC1818206xV;
import X.InterfaceC18484075r;
import X.InterfaceC913090ZlA;
import Y.AFunctionS439S0100000_3;
import android.graphics.Bitmap;
import android.os.SystemClock;
import android.text.TextUtils;
import android.widget.TextView;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.broadcast.datalayer.AnchorBizPanelData;
import com.bytedance.android.live.broadcast.datalayer.AnchorBizPanelDataSource;
import com.bytedance.android.live.broadcast.viewmodel.AnchorBizPanelViewModel;
import com.bytedance.android.live.broadcast.widget.InteractToolsServiceWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.room.api.userinfo.INavigationProxyService;
import com.bytedance.android.live.room.navi.userinfo_p.mvi.UserInfoDataSource;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.replay.player.ReplayPreRequestService;
import com.bytedance.android.livesdk.chatroom.replay.toolbar.behavior.ReplayToolbarDeleteBehavior;
import com.bytedance.android.livesdk.chatroom.tetris.service.HybridBottomPanelManagerWidget;
import com.bytedance.android.livesdk.chatroom.ui.QuickShotPresenter;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control.MorePanelDynamicControllerViewModel;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control.MorePanelInfoData;
import com.bytedance.android.livesdk.chatroom.vs_base.base.api.ReplayVideoInfoApi;
import com.bytedance.android.livesdk.chatroom.vs_base.util.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveAnnieXHelper;
import com.bytedance.android.livesdk.interactivity.interactive.LiveInteractiveHelper;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.LiveTabsWidget;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.IEpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import io.reactivex.SingleEmitter;
import io.reactivex.functions.BiFunction;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes34.dex */
public class ALambdaS32S0100100_3 extends Lambda implements Function1 {
    public final int $t;
    public long j1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0100100_3(long j, InteractToolsServiceWidget interactToolsServiceWidget, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = interactToolsServiceWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0100100_3(long j, LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = liveInteractiveAnnieXHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0100100_3(long j, LiveInteractiveHelper liveInteractiveHelper, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = liveInteractiveHelper;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0100100_3(long j, LiveTabsWidget liveTabsWidget, int i) {
        super(1);
        this.$t = i;
        this.j1 = j;
        this.l0 = liveTabsWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0100100_3(C913030Zl4 c913030Zl4, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = c913030Zl4;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0100100_3(HybridBottomPanelManagerWidget hybridBottomPanelManagerWidget, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = hybridBottomPanelManagerWidget;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0100100_3(LiveInteractiveHelper liveInteractiveHelper, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = liveInteractiveHelper;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS32S0100100_3 aLambdaS32S0100100_3, Object obj) {
        Throwable th = (Throwable) obj;
        InterfaceC1767806pN interfaceC1767806pN = ((QuickShotPresenter) aLambdaS32S0100100_3.l0).LIZLLL;
        long j = aLambdaS32S0100100_3.j1;
        Intrinsics.checkNotNull(th);
        int iLIZ = C1428360nAF.LIZ(th);
        String message = th.getMessage();
        if (message == null) {
            message = "";
        }
        interfaceC1767806pN.i0(iLIZ, j, message);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS32S0100100_3 aLambdaS32S0100100_3, Object obj) {
        Episode episode;
        ReplayVideoInfoApi.EpisodeInfoResponseData episodeInfoResponseData;
        C941030aUE c941030aUE = (C941030aUE) obj;
        ReplayPreRequestService replayPreRequestService = (ReplayPreRequestService) aLambdaS32S0100100_3.l0;
        long j = aLambdaS32S0100100_3.j1;
        if (c941030aUE != null && (episodeInfoResponseData = (ReplayVideoInfoApi.EpisodeInfoResponseData) c941030aUE.data) != null) {
            episode = episodeInfoResponseData.b;
        } else {
            episode = null;
        }
        replayPreRequestService.LIZLLL(j, episode);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS32S0100100_3 aLambdaS32S0100100_3, Object obj) {
        Episode episode;
        C941030aUE c941030aUE = (C941030aUE) obj;
        ReplayPreRequestService replayPreRequestService = (ReplayPreRequestService) aLambdaS32S0100100_3.l0;
        long j = aLambdaS32S0100100_3.j1;
        if (c941030aUE != null) {
            episode = (Episode) c941030aUE.data;
        } else {
            episode = null;
        }
        replayPreRequestService.LIZLLL(j, episode);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS32S0100100_3 aLambdaS32S0100100_3, Object obj) {
        Bitmap it = (Bitmap) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        QuickShotPresenter quickShotPresenter = (QuickShotPresenter) aLambdaS32S0100100_3.l0;
        return new C1767706pM(it, quickShotPresenter.LIZLLL.Ga(aLambdaS32S0100100_3.j1, it, quickShotPresenter.LJ));
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS32S0100100_3 aLambdaS32S0100100_3, Object obj) {
        Pair pair = (Pair) obj;
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        Object first = pair.getFirst();
        Intrinsics.checkNotNullExpressionValue(first, "component1(...)");
        final Throwable th = (Throwable) first;
        Object second = pair.getSecond();
        Intrinsics.checkNotNullExpressionValue(second, "component2(...)");
        final Integer num = (Integer) second;
        final long j = aLambdaS32S0100100_3.j1;
        final InteractToolsServiceWidget interactToolsServiceWidget = (InteractToolsServiceWidget) aLambdaS32S0100100_3.l0;
        return Observable.defer(new Callable() { // from class: X.068L
            @Override // java.util.concurrent.Callable
            public final Object call() {
                if (j >= interactToolsServiceWidget.b && num.intValue() < 10) {
                    return Observable.timer(C068J.LIZ.getValue().LIZJ, TimeUnit.MILLISECONDS);
                }
                return Observable.error(th);
            }
        });
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS32S0100100_3 aLambdaS32S0100100_3, Object obj) {
        SingleEmitter singleEmitter = (SingleEmitter) aLambdaS32S0100100_3.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("failed to download assets, id=");
        sb.append(aLambdaS32S0100100_3.j1);
        singleEmitter.tryOnError(new Exception(StringBuilderCache.release(sb), (Throwable) obj));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS32S0100100_3 aLambdaS32S0100100_3, Object obj) {
        Observable errors = (Observable) obj;
        Intrinsics.checkNotNullParameter(errors, "errors");
        Observable<Integer> observableRange = Observable.range(1, C068J.LIZ.getValue().LIZIZ);
        final AFLambdaS415S0000000_2 aFLambdaS415S0000000_2 = AFLambdaS415S0000000_2.get$arr$(7);
        return errors.zipWith(observableRange, new BiFunction(aFLambdaS415S0000000_2) { // from class: X.06yr
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aFLambdaS415S0000000_2, "function");
                this.LIZ = aFLambdaS415S0000000_2;
            }

            @Override // io.reactivex.functions.BiFunction
            public final /* synthetic */ Object apply(Object obj2, Object obj3) {
                return this.LIZ.invoke(obj2, obj3);
            }
        }).flatMap(new AFunctionS439S0100000_3((Function1) new ALambdaS32S0100100_3(aLambdaS32S0100100_3.j1, (InteractToolsServiceWidget) aLambdaS32S0100100_3.l0, 1), 3));
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS32S0100100_3 aLambdaS32S0100100_3, Object obj) {
        InterfaceC1693806dR roomMessageHelper;
        C1140104Rg c1140104Rg = (C1140104Rg) obj;
        Intrinsics.checkNotNullParameter(c1140104Rg, "<destruct>");
        String str = c1140104Rg.LIZ;
        String str2 = c1140104Rg.LIZIZ;
        UserInfoDataSource userInfoDataSource = (UserInfoDataSource) aLambdaS32S0100100_3.l0;
        long j = aLambdaS32S0100100_3.j1;
        if (TextUtils.isEmpty(str2)) {
            str2 = "join_fans_club";
        }
        userInfoDataSource.getClass();
        INavigationProxyService iNavigationProxyService = (INavigationProxyService) ServiceManager.getService(INavigationProxyService.class);
        if (iNavigationProxyService != null && (roomMessageHelper = iNavigationProxyService.getRoomMessageHelper()) != null) {
            roomMessageHelper.LIZ(userInfoDataSource.a.getRoomContext(), j, str, str2);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS32S0100100_3 aLambdaS32S0100100_3, Object obj) {
        IMainEpisode iMainEpisodeLIZ;
        ALogger.e(((ReplayToolbarDeleteBehavior) aLambdaS32S0100100_3.l0).c, "deleteReplay success");
        C1819006xd c1819006xdLIZ = C06JH.LIZ();
        if (c1819006xdLIZ != null && (iMainEpisodeLIZ = c1819006xdLIZ.LIZ()) != null && iMainEpisodeLIZ.subscribeReplayInfo() != null) {
            C1721806hx.LIZ(((ReplayToolbarDeleteBehavior) aLambdaS32S0100100_3.l0).b).LIZLLL("livesdk_livevip_replay_delete_success", null, new Object[0]);
        }
        InterfaceC1818206xV interfaceC1818206xVLIZLLL = C1704906fE.LIZLLL();
        if (interfaceC1818206xVLIZLLL != null) {
            interfaceC1818206xVLIZLLL.LLLZL(aLambdaS32S0100100_3.j1);
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS32S0100100_3 aLambdaS32S0100100_3, Object obj) {
        final C12M5 c12m5 = (C12M5) obj;
        final long jUptimeMillis = SystemClock.uptimeMillis();
        MorePanelDynamicControllerViewModel morePanelDynamicControllerViewModel = (MorePanelDynamicControllerViewModel) aLambdaS32S0100100_3.l0;
        final long j = aLambdaS32S0100100_3.j1;
        morePanelDynamicControllerViewModel.Yk1(new Function0<String>() { // from class: com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.control.MorePanelDynamicControllerViewModel$requestData$3$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ String invoke() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("logid： ");
                sb.append(c12m5.logId);
                sb.append("  ");
                sb.append(jUptimeMillis - j);
                return StringBuilderCache.release(sb);
            }
        });
        MorePanelDynamicControllerViewModel morePanelDynamicControllerViewModel2 = (MorePanelDynamicControllerViewModel) aLambdaS32S0100100_3.l0;
        long j2 = jUptimeMillis - aLambdaS32S0100100_3.j1;
        morePanelDynamicControllerViewModel2.getClass();
        C944720aaB c944720aaB = new C944720aaB("ttlive_request_more_panel_info_time", LiveTracingMonitor.EventModule.common);
        c944720aaB.LJIIIZ(j2);
        c944720aaB.LJIILIIL(0);
        c944720aaB.LIZJ("live");
        c944720aaB.LIZ().LIZ();
        MorePanelDynamicControllerViewModel morePanelDynamicControllerViewModel3 = (MorePanelDynamicControllerViewModel) aLambdaS32S0100100_3.l0;
        morePanelDynamicControllerViewModel3.f = false;
        MorePanelInfoData morePanelInfoData = (MorePanelInfoData) c12m5.LIZJ;
        if (morePanelInfoData != null) {
            boolean zZk1 = morePanelDynamicControllerViewModel3.Zk1(morePanelInfoData);
            morePanelDynamicControllerViewModel3.Yk1(new ALambdaS54S0010000_3(zZk1, 0));
            morePanelDynamicControllerViewModel3.g = false;
            Function1<? super Boolean, Unit> function1 = morePanelDynamicControllerViewModel3.h;
            if (function1 != null) {
                function1.invoke(Boolean.valueOf(zZk1));
            }
            morePanelDynamicControllerViewModel3.h = null;
            morePanelDynamicControllerViewModel3.i = null;
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS32S0100100_3 aLambdaS32S0100100_3, Object obj) {
        InterfaceC913090ZlA interfaceC913090ZlA;
        Long l = (Long) obj;
        TextView textView = ((C913030Zl4) aLambdaS32S0100100_3.l0).n;
        if (textView != null) {
            long j = aLambdaS32S0100100_3.j1;
            Intrinsics.checkNotNull(l);
            textView.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11971f, Long.valueOf((j - l.longValue()) - 1)));
        }
        long j2 = aLambdaS32S0100100_3.j1;
        Intrinsics.checkNotNull(l);
        if ((j2 - l.longValue()) - 1 == 0 && (interfaceC913090ZlA = ((C913030Zl4) aLambdaS32S0100100_3.l0).x) != null) {
            interfaceC913090ZlA.LIZJ();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS32S0100100_3 aLambdaS32S0100100_3, Object obj) throws JSONException {
        Object objValueOf;
        Room roomLJIJI;
        IEpisodeExtraInfo episodeComponentData;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "change_camera_id");
        JSONObject jSONObject2 = new JSONObject();
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(((LiveInteractiveAnnieXHelper) aLambdaS32S0100100_3.l0).b, null);
        if (c07jvLJIJI != null && (roomLJIJI = c07jvLJIJI.LJIJI()) != null && (episodeComponentData = roomLJIJI.getEpisodeComponentData()) != null && aLambdaS32S0100100_3.j1 == episodeComponentData.getDefaultCameraId()) {
            objValueOf = 0L;
        } else {
            objValueOf = String.valueOf(aLambdaS32S0100100_3.j1);
        }
        jSONObject2.put("cameraId", objValueOf);
        jSONObject.put("data", jSONObject2);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS32S0100100_3 aLambdaS32S0100100_3, Object obj) throws JSONException {
        Object objValueOf;
        Room roomLJIJI;
        IEpisodeExtraInfo episodeComponentData;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "change_camera_id");
        JSONObject jSONObject2 = new JSONObject();
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(((LiveInteractiveHelper) aLambdaS32S0100100_3.l0).b, null);
        if (c07jvLJIJI != null && (roomLJIJI = c07jvLJIJI.LJIJI()) != null && (episodeComponentData = roomLJIJI.getEpisodeComponentData()) != null && aLambdaS32S0100100_3.j1 == episodeComponentData.getDefaultCameraId()) {
            objValueOf = 0L;
        } else {
            objValueOf = String.valueOf(aLambdaS32S0100100_3.j1);
        }
        jSONObject2.put("cameraId", objValueOf);
        jSONObject.put("data", jSONObject2);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS32S0100100_3 aLambdaS32S0100100_3, Object obj) throws JSONException {
        Object objValueOf;
        IRoom iRoomLJ;
        IEpisodeExtraInfo episodeComponentData;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "change_camera_id");
        JSONObject jSONObject2 = new JSONObject();
        DataCenter dataCenter = ((LiveTabsWidget) aLambdaS32S0100100_3.l0).dataCenter;
        if (dataCenter != null && (iRoomLJ = DataCenterExtensionsKt.LJ(dataCenter)) != null && (episodeComponentData = iRoomLJ.getEpisodeComponentData()) != null && aLambdaS32S0100100_3.j1 == episodeComponentData.getDefaultCameraId()) {
            objValueOf = 0L;
        } else {
            objValueOf = String.valueOf(aLambdaS32S0100100_3.j1);
        }
        jSONObject2.put("cameraId", objValueOf);
        jSONObject.put("data", jSONObject2);
        return jSONObject;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS32S0100100_3 aLambdaS32S0100100_3, Object obj) throws JSONException {
        InterfaceC1692906dI interfaceC1692906dIVsCompatRoomSafety;
        String string;
        String string2;
        Long lLJIILIIL;
        JSONObject jSONObject = (JSONObject) obj;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", "sei");
        JSONObject jSONObject3 = new JSONObject();
        DataCenter dataCenter = ((HybridBottomPanelManagerWidget) aLambdaS32S0100100_3.l0).dataCenter;
        if (dataCenter != null) {
            interfaceC1692906dIVsCompatRoomSafety = com.bytedance.android.live.core.utils.DataCenterExtensionsKt.vsCompatRoomSafety(dataCenter);
        } else {
            interfaceC1692906dIVsCompatRoomSafety = null;
        }
        String str = "";
        if (interfaceC1692906dIVsCompatRoomSafety == null || (lLJIILIIL = interfaceC1692906dIVsCompatRoomSafety.LJIILIIL()) == null || (string = lLJIILIIL.toString()) == null) {
            string = "";
        }
        jSONObject3.put("episode_id", string);
        if (interfaceC1692906dIVsCompatRoomSafety != null && (string2 = Long.valueOf(interfaceC1692906dIVsCompatRoomSafety.getId()).toString()) != null) {
            str = string2;
        }
        jSONObject3.put("room_id", str);
        jSONObject3.put("time_point", 0);
        jSONObject3.put("speed", 1.0d);
        jSONObject3.put("sei_ts", aLambdaS32S0100100_3.j1);
        jSONObject3.put(MiPushMessage.KEY_EXTRA, jSONObject);
        return jSONObject2.put("data", jSONObject3);
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS32S0100100_3 aLambdaS32S0100100_3, Object obj) {
        Long lValueOf;
        AnchorBizPanelData anchorBizPanelData = (AnchorBizPanelData) obj;
        if (anchorBizPanelData != null) {
            AnchorBizPanelDataSource anchorBizPanelDataSourceZk1 = ((AnchorBizPanelViewModel) aLambdaS32S0100100_3.l0).Zk1();
            if (anchorBizPanelDataSourceZk1 != null) {
                anchorBizPanelDataSourceZk1.LIZ = anchorBizPanelData;
            }
            AnchorBizPanelViewModel anchorBizPanelViewModel = (AnchorBizPanelViewModel) aLambdaS32S0100100_3.l0;
            InterfaceC1162304Zu interfaceC1162304Zu = (InterfaceC1162304Zu) anchorBizPanelViewModel.h.LIZ(anchorBizPanelViewModel, AnchorBizPanelViewModel.f5652m[3]);
            Long interval = anchorBizPanelData.getInterval();
            if (interval != null) {
                long j = aLambdaS32S0100100_3.j1;
                long jLongValue = interval.longValue();
                if (jLongValue <= 30) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("illegal interval time: ");
                    sb.append(jLongValue);
                    sb.append(", roomId is ");
                    sb.append(j);
                    C07ZU.LIZ(StringBuilderCache.release(sb));
                }
                lValueOf = Long.valueOf(Math.max(jLongValue, 30L));
            } else {
                lValueOf = null;
            }
            interfaceC1162304Zu.setValue(lValueOf);
        }
        AnchorBizPanelDataSource anchorBizPanelDataSourceZk12 = ((AnchorBizPanelViewModel) aLambdaS32S0100100_3.l0).Zk1();
        if (anchorBizPanelDataSourceZk12 != null) {
            Triple<C07ZW, C07Z8, C07ZT> tripleLIZLLL = anchorBizPanelDataSourceZk12.LIZLLL();
            AnchorBizPanelViewModel anchorBizPanelViewModel2 = (AnchorBizPanelViewModel) aLambdaS32S0100100_3.l0;
            C07ZW first = tripleLIZLLL.getFirst();
            C07Z8 second = tripleLIZLLL.getSecond();
            C07ZT third = tripleLIZLLL.getThird();
            anchorBizPanelViewModel2.al1().setValue(first);
            C951570alE c951570alE = anchorBizPanelViewModel2.f;
            KProperty<?>[] kPropertyArr = AnchorBizPanelViewModel.f5652m;
            ((InterfaceC1162304Zu) c951570alE.LIZ(anchorBizPanelViewModel2, kPropertyArr[1])).setValue(second);
            ((InterfaceC1162304Zu) anchorBizPanelViewModel2.g.LIZ(anchorBizPanelViewModel2, kPropertyArr[2])).setValue(third);
        }
        AnchorBizPanelViewModel anchorBizPanelViewModel3 = (AnchorBizPanelViewModel) aLambdaS32S0100100_3.l0;
        ((InterfaceC1162304Zu) anchorBizPanelViewModel3.i.LIZ(anchorBizPanelViewModel3, AnchorBizPanelViewModel.f5652m[4])).setValue(Boolean.TRUE);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS32S0100100_3 aLambdaS32S0100100_3, Object obj) throws JSONException {
        long jLJJJLIIL;
        JSONObject jSONObject = (JSONObject) obj;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", "sei");
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("room_id", String.valueOf(((LiveInteractiveAnnieXHelper) aLambdaS32S0100100_3.l0).LJIIIIZZ()));
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(((LiveInteractiveAnnieXHelper) aLambdaS32S0100100_3.l0).b, null);
        if (c07jvLJIJI != null) {
            jLJJJLIIL = c07jvLJIJI.LJJJLIIL();
        } else {
            jLJJJLIIL = 0;
        }
        jSONObject3.put("time_point", jLJJJLIIL / 1000);
        jSONObject3.put("speed", 1.0d);
        jSONObject3.put("sei_ts", aLambdaS32S0100100_3.j1);
        jSONObject3.put(MiPushMessage.KEY_EXTRA, jSONObject);
        jSONObject2.put("data", jSONObject3);
        jSONObject2.put("log", ((LiveInteractiveAnnieXHelper) aLambdaS32S0100100_3.l0).LJ());
        for (Map.Entry<String, String> entry : ((LiveInteractiveAnnieXHelper) aLambdaS32S0100100_3.l0).LJI().entrySet()) {
            jSONObject2.put(entry.getKey(), entry.getValue());
        }
        return jSONObject2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS32S0100100_3 aLambdaS32S0100100_3, Object obj) throws JSONException {
        long jLJJJLIIL;
        JSONObject jSONObject = (JSONObject) obj;
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("type", "sei");
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("room_id", String.valueOf(((LiveInteractiveHelper) aLambdaS32S0100100_3.l0).LJIIIIZZ()));
        C07JV c07jvLJIJI = AnonymousClass0701.LJIJI(((LiveInteractiveHelper) aLambdaS32S0100100_3.l0).b, null);
        if (c07jvLJIJI != null) {
            jLJJJLIIL = c07jvLJIJI.LJJJLIIL();
        } else {
            jLJJJLIIL = 0;
        }
        jSONObject3.put("time_point", jLJJJLIIL / 1000);
        jSONObject3.put("speed", 1.0d);
        jSONObject3.put("sei_ts", aLambdaS32S0100100_3.j1);
        jSONObject3.put(MiPushMessage.KEY_EXTRA, jSONObject);
        jSONObject2.put("data", jSONObject3);
        jSONObject2.put("log", ((LiveInteractiveHelper) aLambdaS32S0100100_3.l0).LJ());
        for (Map.Entry<String, String> entry : ((LiveInteractiveHelper) aLambdaS32S0100100_3.l0).LJI().entrySet()) {
            jSONObject2.put(entry.getKey(), entry.getValue());
        }
        return jSONObject2;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS32S0100100_3 aLambdaS32S0100100_3, Object obj) {
        String str;
        C1767706pM c1767706pM = (C1767706pM) obj;
        long jCurrentTimeMillis = System.currentTimeMillis();
        String strLIZ = C0IJT.LIZ(((QuickShotPresenter) aLambdaS32S0100100_3.l0).LIZ, c1767706pM.LIZ, "douyin_quick_screenshot");
        long jCurrentTimeMillis2 = System.currentTimeMillis();
        DataCenter dataCenter = ((QuickShotPresenter) aLambdaS32S0100100_3.l0).LIZIZ;
        if (dataCenter != null && DataCenterExtensionsKt.LIZLLL(dataCenter, true)) {
            ToastUtil.centerToast("快拍海报保存成功");
        }
        QuickShotPresenter quickShotPresenter = (QuickShotPresenter) aLambdaS32S0100100_3.l0;
        quickShotPresenter.LIZLLL.r9(strLIZ, aLambdaS32S0100100_3.j1, c1767706pM.LIZ, quickShotPresenter.LJ);
        long j = aLambdaS32S0100100_3.j1;
        boolean z = !TextUtils.isEmpty(strLIZ);
        long j2 = jCurrentTimeMillis2 - jCurrentTimeMillis;
        InterfaceC18484075r interfaceC18484075rLJIIJJI = AnonymousClass0701.LJIIJJI();
        Pair[] pairArr = new Pair[3];
        if (z) {
            str = ProfileManager.VERSION;
        } else {
            str = "2";
        }
        pairArr[0] = TuplesKt.to("status", str);
        pairArr[1] = TuplesKt.to("sessionId", String.valueOf(j));
        pairArr[2] = TuplesKt.to("duration", String.valueOf(j2));
        Map<String, String> mapMapOf = MapsKt__MapsKt.mapOf(pairArr);
        C274780Aj3 c274780Aj3 = new C274780Aj3();
        c274780Aj3.LIZ = "live";
        c274780Aj3.LJFF = "other";
        c274780Aj3.LIZIZ = "live_detail";
        interfaceC18484075rLJIIJJI.sendLog("livesdk_quick_shot_save_frame", mapMapOf, c274780Aj3, IRoom.class);
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0000: IPUT (r6 I:int), (r2 I:kotlin.jvm.internal.ALambdaS32S0100100_3) (LINE:50462720) kotlin.jvm.internal.ALambdaS32S0100100_3.$t int, block:B:2:0x0000 */
    public ALambdaS32S0100100_3(SingleEmitter singleEmitter, SingleEmitter<String> singleEmitter2, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = singleEmitter;
        this.j1 = singleEmitter2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0100100_3(AnchorBizPanelViewModel anchorBizPanelViewModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = anchorBizPanelViewModel;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0100100_3(MorePanelDynamicControllerViewModel morePanelDynamicControllerViewModel, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = morePanelDynamicControllerViewModel;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0100100_3(LiveInteractiveAnnieXHelper liveInteractiveAnnieXHelper, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = liveInteractiveAnnieXHelper;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0100100_3(UserInfoDataSource userInfoDataSource, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = userInfoDataSource;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0100100_3(QuickShotPresenter quickShotPresenter, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = quickShotPresenter;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0100100_3(ReplayToolbarDeleteBehavior replayToolbarDeleteBehavior, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = replayToolbarDeleteBehavior;
        this.j1 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS32S0100100_3(ReplayPreRequestService replayPreRequestService, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = replayPreRequestService;
        this.j1 = j;
    }
}
