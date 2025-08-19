package kotlin.jvm.internal;

import X.C0C07;
import X.C0E5W;
import X.C0PWE;
import X.C12M5;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C2585809y1;
import X.C262010A8m;
import X.C268660AYb;
import X.C268780AYn;
import X.C269530Aaa;
import X.C269690Aaq;
import X.C289910BHu;
import X.C307620Buv;
import X.C309490Bxw;
import X.C945080aal;
import X.InterfaceC311570C3c;
import Y.AConsumerS93S0100000_5;
import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.ktv.common.model.api.KtvUserWeeklyHotRankResponse;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.soloktv.karaokestation.model.PersonalKaraokeStationMode;
import com.bytedance.android.live.soloktv.karaokestation.viewmodel.SoloKtvOrderSongViewModel;
import com.bytedance.android.live.soloktv.model.JumpRealTimeChorusRoomParams;
import com.bytedance.android.live.soloktv.model.JumpRoomInfo;
import com.bytedance.android.live.soloktv.model.JumpScene;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.api.KtvRoomApi;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.model.KtvModeModel;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.anchor.KtvComponentAnchorLogicWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.api.KtvComponentApi;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.audience.KtvComponentAudienceLogicWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.ui.KtvComponentUIWidget;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvRoomViewModel;
import com.bytedance.android.livesdk.link.model.ILinkerDetail;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;
import kotlin.jvm.internal.ALambdaS889S0100000_5;

/* loaded from: classes51.dex */
public class ALambdaS530S0200000_5 extends Lambda implements Function0 {
    public final int $t;
    public Object l0;
    public Object l1;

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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS530S0200000_5 aLambdaS530S0200000_5) {
        final MusicPanel musicPanel = (MusicPanel) aLambdaS530S0200000_5.l0;
        final SoloKtvOrderSongViewModel soloKtvOrderSongViewModel = (SoloKtvOrderSongViewModel) aLambdaS530S0200000_5.l1;
        InterfaceC311570C3c interfaceC311570C3c = new InterfaceC311570C3c() { // from class: com.bytedance.android.live.soloktv.karaokestation.viewmodel.SoloKtvOrderSongViewModel$jumpToChorusRoom$2$disconnectCallback$1
            @Override // X.InterfaceC311570C3c
            public final void LIZ() {
                ToastUtil.centerToast(R.string.__res_0x7f11a231);
            }

            @Override // X.InterfaceC311570C3c
            public final void LIZIZ() {
                String string;
                KtvMusic music;
                List<C262010A8m> listLJJIIJ;
                C262010A8m c262010A8m;
                Long l;
                PersonalKaraokeStationMode personalKaraokeStationMode = C268780AYn.LIZ;
                long jCurrentTimeMillis = System.currentTimeMillis();
                Integer numValueOf = Integer.valueOf(JumpScene.KTV.getValue());
                Gson gson = C0E5W.LIZJ;
                MusicPanel musicPanel2 = musicPanel;
                String string2 = null;
                if (musicPanel2 != null && (music = musicPanel2.getMusic()) != null && (listLJJIIJ = music.LJJIIJ()) != null && (c262010A8m = (C262010A8m) CollectionsKt___CollectionsKt.getOrNull(listLJJIIJ, 0)) != null && (l = c262010A8m.b) != null) {
                    string = l.toString();
                } else {
                    string = null;
                }
                MusicPanel musicPanel3 = musicPanel;
                if (musicPanel3 != null) {
                    string2 = Long.valueOf(musicPanel3.getMusicId()).toString();
                }
                Disposable disposableLIZIZ = personalKaraokeStationMode.LIZIZ(jCurrentTimeMillis, new JumpRealTimeChorusRoomParams(numValueOf, GsonProtectorUtils.toJson(gson, CollectionsKt__CollectionsJVMKt.listOf(new JumpRoomInfo(string, string2, "")))), new ALambdaS889S0100000_5(soloKtvOrderSongViewModel, 81), AFLambdaS357S0000000_5.get$arr$(43));
                if (disposableLIZIZ != null) {
                    RxUtilKt.LIZIZ(disposableLIZIZ, soloKtvOrderSongViewModel.getCompositeDisposable());
                }
            }
        };
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            iInteractService.guestDisconnect(CameraPositionSearchWaitTime.DEFAULT, interfaceC311570C3c);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS530S0200000_5 aLambdaS530S0200000_5) {
        final MusicPanel musicPanel = (MusicPanel) aLambdaS530S0200000_5.l0;
        final BaseOrderSongViewModel baseOrderSongViewModel = (BaseOrderSongViewModel) aLambdaS530S0200000_5.l1;
        InterfaceC311570C3c interfaceC311570C3c = new InterfaceC311570C3c() { // from class: com.bytedance.android.livesdk.ktvimpl.base.karaokestation.BaseOrderSongViewModel$jumpToChorusRoom$4$disconnectCallback$1
            @Override // X.InterfaceC311570C3c
            public final void LIZ() {
                ToastUtil.centerToast(R.string.__res_0x7f11a231);
            }

            @Override // X.InterfaceC311570C3c
            public final void LIZIZ() {
                String string;
                KtvMusic music;
                List<C262010A8m> listLJJIIJ;
                C262010A8m c262010A8m;
                Long l;
                KtvModeModel ktvModeModel = C268660AYb.LIZ;
                long jCurrentTimeMillis = System.currentTimeMillis();
                Integer numValueOf = Integer.valueOf(JumpScene.KTV.getValue());
                Gson gson = C0E5W.LIZJ;
                MusicPanel musicPanel2 = musicPanel;
                String string2 = null;
                if (musicPanel2 != null && (music = musicPanel2.getMusic()) != null && (listLJJIIJ = music.LJJIIJ()) != null && (c262010A8m = (C262010A8m) CollectionsKt___CollectionsKt.getOrNull(listLJJIIJ, 0)) != null && (l = c262010A8m.b) != null) {
                    string = l.toString();
                } else {
                    string = null;
                }
                MusicPanel musicPanel3 = musicPanel;
                if (musicPanel3 != null) {
                    string2 = Long.valueOf(musicPanel3.getMusicId()).toString();
                }
                Disposable disposableLJ = ktvModeModel.LJ(jCurrentTimeMillis, new JumpRealTimeChorusRoomParams(numValueOf, GsonProtectorUtils.toJson(gson, CollectionsKt__CollectionsJVMKt.listOf(new JumpRoomInfo(string, string2, "")))), new ALambdaS889S0100000_5(baseOrderSongViewModel, 128), AFLambdaS357S0000000_5.get$arr$(68));
                if (disposableLJ != null) {
                    RxUtilKt.LIZIZ(disposableLJ, baseOrderSongViewModel.B);
                }
            }
        };
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            iInteractService.guestDisconnect(CameraPositionSearchWaitTime.DEFAULT, interfaceC311570C3c);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS530S0200000_5 aLambdaS530S0200000_5) {
        Observable<C12M5<C2585809y1>> observableUpdateRealTimeChorusSwitch = ((KtvComponentApi) LiveClient.get().getService(KtvComponentApi.class)).updateRealTimeChorusSwitch(C309490Bxw.LIZ().getRoomId(), false);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableUpdateRealTimeChorusSwitch.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5((C269690Aaq) aLambdaS530S0200000_5.l0, 151), 35), new AConsumerS93S0100000_5((Function1) new ALambdaS889S0100000_5((C269690Aaq) aLambdaS530S0200000_5.l0, 152), 35));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, ((KtvComponentAnchorLogicWidget) aLambdaS530S0200000_5.l1).h);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS530S0200000_5 aLambdaS530S0200000_5) {
        KtvRoomViewModel ktvRoomViewModel = (KtvRoomViewModel) aLambdaS530S0200000_5.l1;
        MusicPanel musicPanel = ((C0PWE) aLambdaS530S0200000_5.l0).LIZIZ;
        ktvRoomViewModel.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        CompositeDisposable compositeDisposable = ktvRoomViewModel.w;
        Observable<C12M5<KtvUserWeeklyHotRankResponse>> ktvUserWeeklyHotRank = ((KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class)).getKtvUserWeeklyHotRank(musicPanel.getMusic().LJIILIIL(), ktvRoomViewModel.gl1().getRoomId(), KtExtFunsKt.parseLong(musicPanel.getMusic().LJJIFFI()), musicPanel.getMusic().LJJIFFI());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        compositeDisposable.add(ktvUserWeeklyHotRank.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS34S0100100_5(jCurrentTimeMillis, ktvRoomViewModel, 91), 43), new AConsumerS93S0100000_5((Function1) new ALambdaS13S0000100_5(jCurrentTimeMillis, 19), 43)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS530S0200000_5 aLambdaS530S0200000_5) {
        String string;
        KtvMusic music;
        List<C262010A8m> listLJJIIJ;
        C262010A8m c262010A8m;
        Long l;
        KtvModeModel ktvModeModel = C268660AYb.LIZ;
        long jCurrentTimeMillis = System.currentTimeMillis();
        Integer numValueOf = Integer.valueOf(JumpScene.KTV.getValue());
        Gson gson = C0E5W.LIZJ;
        MusicPanel musicPanel = (MusicPanel) aLambdaS530S0200000_5.l0;
        String string2 = null;
        if (musicPanel != null && (music = musicPanel.getMusic()) != null && (listLJJIIJ = music.LJJIIJ()) != null && (c262010A8m = (C262010A8m) CollectionsKt___CollectionsKt.getOrNull(listLJJIIJ, 0)) != null && (l = c262010A8m.b) != null) {
            string = l.toString();
        } else {
            string = null;
        }
        MusicPanel musicPanel2 = (MusicPanel) aLambdaS530S0200000_5.l0;
        if (musicPanel2 != null) {
            string2 = Long.valueOf(musicPanel2.getMusicId()).toString();
        }
        Disposable disposableLJ = ktvModeModel.LJ(jCurrentTimeMillis, new JumpRealTimeChorusRoomParams(numValueOf, GsonProtectorUtils.toJson(gson, CollectionsKt__CollectionsJVMKt.listOf(new JumpRoomInfo(string, string2, "")))), new ALambdaS889S0100000_5((BaseOrderSongViewModel) aLambdaS530S0200000_5.l1, NitaOptAB.OPEN_ALL), AFLambdaS357S0000000_5.get$arr$(67));
        if (disposableLJ != null) {
            RxUtilKt.LIZIZ(disposableLJ, ((BaseOrderSongViewModel) aLambdaS530S0200000_5.l1).B);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS530S0200000_5 aLambdaS530S0200000_5) {
        ILinkerDetail linkerDetail;
        List<Long> playModes;
        C307620Buv.f.getClass();
        if (C269530Aaa.LIZLLL() || ((linkerDetail = ((KtvComponentAudienceLogicWidget) aLambdaS530S0200000_5.l1).f.getLinkerDetail()) != null && (playModes = linkerDetail.getPlayModes()) != null && playModes.contains(23L))) {
            KtvComponentUIWidget ktvComponentUIWidget = ((KtvComponentAudienceLogicWidget) aLambdaS530S0200000_5.l1).h;
            if (ktvComponentUIWidget != null) {
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119dda);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                ktvComponentUIWidget.V.LIZJ(5L, strLJJIII);
            }
        } else {
            Boolean bool = (Boolean) aLambdaS530S0200000_5.l0;
            Boolean bool2 = Boolean.TRUE;
            if (Intrinsics.areEqual(bool, bool2)) {
                ((KtvComponentAudienceLogicWidget) aLambdaS530S0200000_5.l1).getClass();
                PluginProperty<Boolean> pluginProperty = C0C07.LJJIJIIJIL;
                if (!pluginProperty.LIZ().booleanValue()) {
                    C289910BHu.LJ(pluginProperty, bool2);
                    KtvComponentUIWidget ktvComponentUIWidget2 = ((KtvComponentAudienceLogicWidget) aLambdaS530S0200000_5.l1).h;
                    if (ktvComponentUIWidget2 != null) {
                        String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119ddc);
                        Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                        ktvComponentUIWidget2.V.LIZJ(3L, strLJJIII2);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS530S0200000_5(MusicPanel musicPanel, SoloKtvOrderSongViewModel soloKtvOrderSongViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = musicPanel;
        this.l1 = soloKtvOrderSongViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS530S0200000_5(KtvComponentAnchorLogicWidget ktvComponentAnchorLogicWidget, C269690Aaq c269690Aaq, int i) {
        super(0);
        this.$t = i;
        this.l1 = ktvComponentAnchorLogicWidget;
        this.l0 = c269690Aaq;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS530S0200000_5(KtvRoomViewModel ktvRoomViewModel, C0PWE c0pwe, int i) {
        super(0);
        this.$t = i;
        this.l1 = ktvRoomViewModel;
        this.l0 = c0pwe;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS530S0200000_5(KtvComponentAudienceLogicWidget ktvComponentAudienceLogicWidget, Boolean bool, int i) {
        super(0);
        this.$t = i;
        this.l1 = ktvComponentAudienceLogicWidget;
        this.l0 = bool;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS530S0200000_5(MusicPanel musicPanel, BaseOrderSongViewModel baseOrderSongViewModel, int i) {
        super(0);
        this.$t = i;
        this.l0 = musicPanel;
        this.l1 = baseOrderSongViewModel;
    }
}
