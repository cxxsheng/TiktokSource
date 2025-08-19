package kotlin.jvm.internal;

import X.AbstractC21237917x8;
import X.C12M5;
import X.C1637570sbg;
import X.C21237617x5;
import X.C21238117xA;
import X.C2478009gd;
import X.C2479009gn;
import X.C2518909nE;
import X.C268930AZc;
import X.C270770Aca;
import X.C648850PQi;
import X.C945080aal;
import X.InterfaceC655010Pfs;
import Y.AConsumerS93S0100000_5;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.ktv.common.model.api.UpdateSingerStateResponse;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.wgamex.WGameCommonRetrofitApi;
import com.bytedance.android.livesdk.ktvimpl.base.api.KtvRoomApi;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.firstleveltab.MineFirstLevelTabFragment;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.firstleveltab.OrderedFirstLevelTabFragment;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.util.KSongOrderSongUtilKt;
import com.bytedance.android.livesdk.ktvimpl.base.logger.KtvLoggerHelper;
import com.bytedance.android.livesdk.ktvimpl.base.viewmodel.KtvSingerViewModel;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.wgamex.gameinvite.WGameInviteControlWidget;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.model.ModeType;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* loaded from: classes51.dex */
public class ALambdaS942S0100000_5 extends Lambda implements Function2 {
    public final int $t;
    public Object l0;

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
            default:
                return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS942S0100000_5(Function2 function2, Function2<? super String, ? super Boolean, Unit> function22) {
        super(2);
        this.$t = function22;
        this.l0 = function2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS942S0100000_5(KtvSingerViewModel ktvSingerViewModel, int i) {
        super(2);
        this.$t = i;
        this.l0 = ktvSingerViewModel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS942S0100000_5(OrderedFirstLevelTabFragment orderedFirstLevelTabFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = orderedFirstLevelTabFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS942S0100000_5(WGameInviteControlWidget wGameInviteControlWidget, int i) {
        super(2);
        this.$t = i;
        this.l0 = wGameInviteControlWidget;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS942S0100000_5(MineFirstLevelTabFragment mineFirstLevelTabFragment, int i) {
        super(2);
        this.$t = i;
        this.l0 = mineFirstLevelTabFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS942S0100000_5(Function1 function1, Function1<? super String, Unit> function12) {
        super(2);
        this.$t = function12;
        this.l0 = function1;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS942S0100000_5 aLambdaS942S0100000_5, Object obj, Object obj2) {
        String prompt = (String) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        Intrinsics.checkNotNullParameter(prompt, "prompt");
        ((Function2) aLambdaS942S0100000_5.l0).invoke(prompt, Boolean.valueOf(zBooleanValue));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS942S0100000_5 aLambdaS942S0100000_5, Object obj, Object obj2) {
        String url = (String) obj2;
        Intrinsics.checkNotNullParameter((String) obj, "<unused var>");
        Intrinsics.checkNotNullParameter(url, "url");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("upload text poster image success, url: ");
        sb.append(url);
        C268930AZc.LIZJ("TextPosterHelper", StringBuilderCache.release(sb));
        ((Function1) aLambdaS942S0100000_5.l0).invoke(url);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS942S0100000_5 aLambdaS942S0100000_5, Object obj, Object obj2) {
        String strHP0;
        String str;
        ModeType modeTypeN41;
        C270770Aca c270770AcaFC;
        int iIntValue = ((Number) obj).intValue();
        String secondLevelTabDes = (String) obj2;
        Intrinsics.checkNotNullParameter(secondLevelTabDes, "secondLevelTabDes");
        InterfaceC655010Pfs interfaceC655010Pfs = ((MineFirstLevelTabFragment) aLambdaS942S0100000_5.l0).baseOrderSongViewModel;
        if (interfaceC655010Pfs == null || (strHP0 = interfaceC655010Pfs.hP0()) == null) {
            strHP0 = " ";
        }
        InterfaceC655010Pfs interfaceC655010Pfs2 = ((MineFirstLevelTabFragment) aLambdaS942S0100000_5.l0).baseOrderSongViewModel;
        if (interfaceC655010Pfs2 == null || (c270770AcaFC = interfaceC655010Pfs2.FC()) == null || (str = c270770AcaFC.LIZ) == null) {
            str = "";
        }
        InterfaceC655010Pfs interfaceC655010Pfs3 = ((MineFirstLevelTabFragment) aLambdaS942S0100000_5.l0).baseOrderSongViewModel;
        if (interfaceC655010Pfs3 != null) {
            modeTypeN41 = interfaceC655010Pfs3.n41();
        } else {
            modeTypeN41 = null;
        }
        KSongOrderSongUtilKt.LJIIL(strHP0, iIntValue, secondLevelTabDes, str, modeTypeN41);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS942S0100000_5 aLambdaS942S0100000_5, Object obj, Object obj2) {
        int iIntValue = ((Number) obj).intValue();
        long jLongValue = ((Number) obj2).longValue();
        KtvSingerViewModel ktvSingerViewModel = (KtvSingerViewModel) aLambdaS942S0100000_5.l0;
        ktvSingerViewModel.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long roomId = ktvSingerViewModel.b.getRoomEntity().getRoomId();
        CompositeDisposable compositeDisposable = ktvSingerViewModel.e;
        Observable<C12M5<UpdateSingerStateResponse>> observableUpdateSingerState = ((KtvRoomApi) LiveClient.get().getService(KtvRoomApi.class)).updateSingerState(roomId, roomId, jLongValue, iIntValue);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        compositeDisposable.add(observableUpdateSingerState.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS0S0001200_5(jCurrentTimeMillis, jLongValue, iIntValue, 2), 32), new AConsumerS93S0100000_5((Function1) new ALambdaS0S0001200_5(jCurrentTimeMillis, jLongValue, iIntValue, 3), 32)));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS942S0100000_5 aLambdaS942S0100000_5, Object obj, Object obj2) {
        C2518909nE c2518909nE = (C2518909nE) obj;
        C2479009gn c2479009gn = (C2479009gn) obj2;
        if (((WGameInviteControlWidget) aLambdaS942S0100000_5.l0).isViewValid()) {
            AbstractC21237917x8 abstractC21237917x8LIZ = C21237617x5.LIZ(c2518909nE, c2479009gn);
            if (c2479009gn != null && !(abstractC21237917x8LIZ instanceof C21238117xA)) {
                WGameInviteControlWidget wGameInviteControlWidget = (WGameInviteControlWidget) aLambdaS942S0100000_5.l0;
                Observable<C12M5<C2478009gd>> observableFetchConfigExtra = ((WGameCommonRetrofitApi) LiveClient.get().getService(WGameCommonRetrofitApi.class)).fetchConfigExtra(((WGameInviteControlWidget) aLambdaS942S0100000_5.l0).h, c2479009gn.LIZJ, c2479009gn.LIZLLL);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                Disposable disposableSubscribe = observableFetchConfigExtra.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS228S0300000_5((WGameInviteControlWidget) aLambdaS942S0100000_5.l0, c2479009gn, c2518909nE, 8), 54), new AConsumerS93S0100000_5((Function1) new ALambdaS266S0300000_43(c2479009gn, (WGameInviteControlWidget) aLambdaS942S0100000_5.l0, c2518909nE, 21), 54));
                Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                wGameInviteControlWidget.a.add(disposableSubscribe);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS942S0100000_5 aLambdaS942S0100000_5, Object obj, Object obj2) {
        String strHP0;
        String str;
        ModeType modeTypeN41;
        C270770Aca c270770AcaFC;
        int iIntValue = ((Number) obj).intValue();
        String secondLevelTabDes = (String) obj2;
        Intrinsics.checkNotNullParameter(secondLevelTabDes, "secondLevelTabDes");
        InterfaceC655010Pfs interfaceC655010Pfs = ((OrderedFirstLevelTabFragment) aLambdaS942S0100000_5.l0).baseOrderSongViewModel;
        if (interfaceC655010Pfs == null || (strHP0 = interfaceC655010Pfs.hP0()) == null) {
            strHP0 = " ";
        }
        InterfaceC655010Pfs interfaceC655010Pfs2 = ((OrderedFirstLevelTabFragment) aLambdaS942S0100000_5.l0).baseOrderSongViewModel;
        if (interfaceC655010Pfs2 == null || (c270770AcaFC = interfaceC655010Pfs2.FC()) == null || (str = c270770AcaFC.LIZ) == null) {
            str = "";
        }
        InterfaceC655010Pfs interfaceC655010Pfs3 = ((OrderedFirstLevelTabFragment) aLambdaS942S0100000_5.l0).baseOrderSongViewModel;
        if (interfaceC655010Pfs3 != null) {
            modeTypeN41 = interfaceC655010Pfs3.n41();
        } else {
            modeTypeN41 = null;
        }
        KSongOrderSongUtilKt.LJIIL(strHP0, iIntValue, secondLevelTabDes, str, modeTypeN41);
        HashMap map = new HashMap();
        map.put("function_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2());
        map.put("function_type2", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getFunctionType2());
        C648850PQi.LIZIZ(map);
        map.put("user_type", KtvLoggerHelper.LJJIJIIJIL());
        KtvLoggerHelper.LJJLIIIJLLLLLLLZ(map);
        map.put("play_mode", KtvLoggerHelper.LJJIIZ());
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_ksong_order_show", map, IRoom.class);
        return Unit.INSTANCE;
    }
}
