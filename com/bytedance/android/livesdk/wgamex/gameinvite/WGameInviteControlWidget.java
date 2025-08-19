package com.bytedance.android.livesdk.wgamex.gameinvite;

import X.AbstractC1419370mvk;
import X.AbstractC21237917x8;
import X.C04YG;
import X.C12M5;
import X.C1635900sYz;
import X.C1637570sbg;
import X.C17R1;
import X.C21237417x3;
import X.C21237517x4;
import X.C21237717x6;
import X.C21237817x7;
import X.C21238017x9;
import X.C21238117xA;
import X.C2479009gn;
import X.C2479409gr;
import X.C945080aal;
import X.InterfaceC1525905rS;
import X.InterfaceC1702506eq;
import X.InterfaceC21069517Qk;
import X.InterfaceC918970Zue;
import Y.AActionS418S0200000_43;
import Y.AConsumerS117S0100000_30;
import Y.AConsumerS93S0100000_5;
import Y.ADListenerS723S0100000_43;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.IBrowserService;
import com.bytedance.android.live.core.tetris.widgets.LiveWidget;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.profit.lottery.LotteryState;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.wgamex.gameinvite.AnchorInviteViewModel;
import com.bytedance.android.livesdk.wgamex.gameinvite.WGameInviteControlWidget;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.disposables.Disposables;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS354S0000000_2;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.ALambdaS942S0100000_5;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class WGameInviteControlWidget extends LiveWidget implements OnMessageListener, Observer<KVData> {
    public CompositeDisposable a = new CompositeDisposable();
    public final Lazy b = LazyKt__LazyJVMKt.lazy(new ALambdaS834S0100000_3(this, 446));
    public final Lazy c = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 97));
    public AnchorInviteDialogFragment d;
    public AudienceInviteDialogFragment e;
    public boolean f;
    public Disposable g;
    public long h;
    public long i;
    public long j;
    public C2479409gr k;
    public Disposable l;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final AnchorInviteViewModel Ig() {
        return (AnchorInviteViewModel) this.b.getValue();
    }

    public final AudienceInviteViewModel Jg() {
        return (AudienceInviteViewModel) this.c.getValue();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        AnchorInviteDialogFragment anchorInviteDialogFragment = this.d;
        if (anchorInviteDialogFragment != null) {
            anchorInviteDialogFragment.dismissAllowingStateLoss();
        }
        AudienceInviteDialogFragment audienceInviteDialogFragment = this.e;
        if (audienceInviteDialogFragment != null) {
            audienceInviteDialogFragment.dismissAllowingStateLoss();
        }
        this.a.dispose();
        Disposable disposable = this.l;
        if (disposable != null) {
            disposable.dispose();
        }
        this.a = new CompositeDisposable();
    }

    public final void Lg() {
        if (isViewValid() && !(Ig().e instanceof C21238117xA) && this.d == null) {
            C21237417x3 c21237417x3 = AnchorInviteDialogFragment.Companion;
            DataCenter dataCenter = this.dataCenter;
            Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
            AnchorInviteViewModel anchorInviteViewModelIg = Ig();
            long j = this.i;
            ADListenerS723S0100000_43 aDListenerS723S0100000_43 = new ADListenerS723S0100000_43(this, 3);
            c21237417x3.getClass();
            AnchorInviteDialogFragment anchorInviteDialogFragmentLIZ = C21237417x3.LIZ(dataCenter, anchorInviteViewModelIg, j, aDListenerS723S0100000_43);
            Context context = this.context;
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            FragmentManager supportFragmentManager = ((FragmentActivity) context).getSupportFragmentManager();
            Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
            anchorInviteDialogFragmentLIZ.show(supportFragmentManager, "AnchorGameInvite");
            this.d = anchorInviteDialogFragmentLIZ;
        }
    }

    public final void reset() {
        this.i = 0L;
        if (this.f) {
            this.dataCenter.lambda$put$1("cmd_refetch_broadcast_game_list", new Object());
            Disposable disposable = this.l;
            if (disposable != null) {
                disposable.dispose();
            }
            Disposable disposable2 = this.g;
            if (disposable2 != null) {
                disposable2.dispose();
            }
            AnchorInviteViewModel anchorInviteViewModelIg = Ig();
            if (!(anchorInviteViewModelIg.e instanceof C21238117xA)) {
                C21238117xA c21238117xA = new C21238117xA();
                anchorInviteViewModelIg.e = c21238117xA;
                anchorInviteViewModelIg.f.onNext(c21238117xA);
            }
            anchorInviteViewModelIg.d = null;
            anchorInviteViewModelIg.a = 0L;
            anchorInviteViewModelIg.c = 0L;
            this.j = 0L;
            this.k = null;
            return;
        }
        AudienceInviteViewModel audienceInviteViewModelJg = Jg();
        audienceInviteViewModelJg.Yk1().setValue(0);
        audienceInviteViewModelJg.e = null;
        audienceInviteViewModelJg.d = null;
        audienceInviteViewModelJg.a = 0L;
        audienceInviteViewModelJg.b = null;
        audienceInviteViewModelJg.f = null;
        audienceInviteViewModelJg.c = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.GAME_INVITE_MESSAGE.getIntType(), this);
            Disposable disposableLIZ = Disposables.LIZ(new AActionS418S0200000_43(iMessageManager, this, 12));
            Intrinsics.checkNotNullExpressionValue(disposableLIZ, "fromAction(...)");
            this.a.add(disposableLIZ);
        }
        Object obj = this.dataCenter.get("data_is_anchor", (String) Boolean.FALSE);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        this.f = ((Boolean) obj).booleanValue();
        Intrinsics.checkNotNullExpressionValue(this.dataCenter.get("data_room", (String) null), "get(...)");
        Object obj2 = this.dataCenter.get("data_room_id", (String) 0L);
        Intrinsics.checkNotNullExpressionValue(obj2, "get(...)");
        this.h = ((Number) obj2).longValue();
        DataCenter dataCenter = this.dataCenter;
        dataCenter.observe("cmd_wgame_anchor_show_invite_dialog", this);
        dataCenter.observeForever("cmd_wgameinvite_refresh_status", this);
        if (this.f) {
            AnchorInviteViewModel anchorInviteViewModelIg = Ig();
            long j = this.h;
            ALambdaS942S0100000_5 aLambdaS942S0100000_5 = new ALambdaS942S0100000_5(this, 4);
            anchorInviteViewModelIg.getClass();
            Observable<C12M5<GameStatusResponse>> observableStatus = ((GameInviteRetrofitApi) LiveClient.get().getService(GameInviteRetrofitApi.class)).status(j, 0L, 0L);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            Disposable disposableSubscribe = observableStatus.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5(aLambdaS942S0100000_5, 53), RxUtil.LIZIZ);
            Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
            ((CompositeDisposable) anchorInviteViewModelIg.h.getValue()).add(disposableSubscribe);
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        String key2 = null;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual(key, "cmd_wgame_anchor_show_invite_dialog")) {
            AbstractC21237917x8 abstractC21237917x8 = Ig().e;
            if (abstractC21237917x8 instanceof C21237517x4) {
                if (((C21237517x4) abstractC21237917x8).LIZIZ.LIZJ != 1) {
                    ToastUtil.centerToast(R.string.__res_0x7f11b37a);
                    return;
                } else {
                    Lg();
                    return;
                }
            }
            if (abstractC21237917x8 instanceof C21237717x6) {
                if (((C21237717x6) abstractC21237917x8).LIZIZ.LIZJ != 1) {
                    ToastUtil.centerToast(R.string.__res_0x7f11b37a);
                    return;
                } else {
                    Lg();
                    return;
                }
            }
            if (abstractC21237917x8 instanceof C21237817x7) {
                Lg();
                return;
            } else if (abstractC21237917x8 instanceof C21238117xA) {
                return;
            } else {
                throw new NoWhenBranchMatchedException();
            }
        }
        if (kVData != null) {
            key2 = kVData.getKey();
        }
        if (!Intrinsics.areEqual(key2, "cmd_wgameinvite_refresh_status") || !this.f || this.i == 0) {
            return;
        }
        Ig().Yk1();
    }

    /* JADX WARN: Removed duplicated region for block: B:55:0x00c2  */
    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onMessage(com.ss.ugc.live.sdk.message.data.IMessage r18) {
        /*
            Method dump skipped, instructions count: 548
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.wgamex.gameinvite.WGameInviteControlWidget.onMessage(com.ss.ugc.live.sdk.message.data.IMessage):void");
    }

    public final void Kg(C2479009gn c2479009gn, String str) {
        InterfaceC1525905rS interfaceC1525905rSW21;
        if (c2479009gn == null) {
            return;
        }
        long j = this.i;
        if (j == c2479009gn.LIZJ) {
            return;
        }
        if (j != 0) {
            reset();
        }
        try {
            C21238017x9 c21238017x9 = (C21238017x9) GsonHelper.get().fromJson(str, C21238017x9.class);
            if (c21238017x9 != null) {
                this.i = c2479009gn.LIZJ;
                if (this.f) {
                    Ig().a = this.i;
                    Ig().d = c21238017x9;
                    Ig().b = this.h;
                    Ig().c = c2479009gn.LIZLLL;
                    this.l = RxUtilKt.LIZLLL(Ig().f).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS93S0100000_5((Function1) new ALambdaS927S0100000_43(this, 403), 54));
                    C04YG c04yg = RoomContext.R9;
                    DataCenter dataCenter = this.dataCenter;
                    c04yg.getClass();
                    final RoomContext roomContextLIZ = C04YG.LIZ(0L, dataCenter);
                    if (roomContextLIZ != null) {
                        ((InterfaceC1702506eq) roomContextLIZ.K8.LIZ(roomContextLIZ, RoomContext.S9[10])).LIZJ(new ALambdaS861S0100000_30(this, 700));
                        C17R1 c17r1LJFF = C1635900sYz.LJFF();
                        if (c17r1LJFF != null && (interfaceC1525905rSW21 = c17r1LJFF.w21()) != null) {
                            final AnchorInviteViewModel anchorInviteViewModelIg = Ig();
                            interfaceC1525905rSW21.LIZ(new InterfaceC21069517Qk(roomContextLIZ, anchorInviteViewModelIg) { // from class: X.17Qr
                                public final RoomContext LIZ;
                                public final AnchorInviteViewModel LIZIZ;

                                @Override // X.InterfaceC21069517Qk
                                public final void onUnload() {
                                }

                                @Override // X.InterfaceC21069517Qk
                                public final void LIZ(C21070117Qq lotteryContext) {
                                    Intrinsics.checkNotNullParameter(lotteryContext, "lotteryContext");
                                    lotteryContext.Zk1().LIZJ().LIZ(new ALambdaS927S0100000_43(lotteryContext, 404));
                                }

                                @Override // X.InterfaceC21069517Qk
                                public final void LIZIZ(Map<String, String> extra) {
                                    Intrinsics.checkNotNullParameter(extra, "extra");
                                    AnchorInviteViewModel anchorInviteViewModel = this.LIZIZ;
                                    extra.put("play_kind", String.valueOf(anchorInviteViewModel.c));
                                    extra.put("game_id", String.valueOf(anchorInviteViewModel.a));
                                }

                                @Override // X.InterfaceC21069517Qk
                                public final boolean LIZJ(InterfaceC1476180oPN lottery) {
                                    C1485830oew c1485830oew;
                                    C21072517Ro c21072517Ro;
                                    Intrinsics.checkNotNullParameter(lottery, "lottery");
                                    if (this.LIZ.isAnchor().getValue().booleanValue()) {
                                        return false;
                                    }
                                    LotteryState state = lottery.getState();
                                    if (!(state instanceof C1485830oew) || (c1485830oew = (C1485830oew) state) == null || (c21072517Ro = c1485830oew.LIZ) == null || c21072517Ro.LIZLLL != 3 || C1646670sqM.LIZ.getValue().booleanValue()) {
                                        return false;
                                    }
                                    return true;
                                }

                                {
                                    Intrinsics.checkNotNullParameter(roomContextLIZ, "roomContext");
                                    Intrinsics.checkNotNullParameter(anchorInviteViewModelIg, "viewModel");
                                    this.LIZ = roomContextLIZ;
                                    this.LIZIZ = anchorInviteViewModelIg;
                                }
                            });
                        }
                    }
                    this.g = ((InterfaceC918970Zue) ((IBrowserService) ServiceManager.LJIIJ(IBrowserService.class)).registerExternalMethodFactory(new AbstractC1419370mvk() { // from class: X.0muK
                        @Override // X.AbstractC1419370mvk
                        public final Map<String, BaseStatefulMethod.Provider> LJ(InterfaceC945780abt manager) {
                            Intrinsics.checkNotNullParameter(manager, "manager");
                            final WGameInviteControlWidget wGameInviteControlWidget = this.LIZ;
                            return MapsKt__MapsJVMKt.mapOf(TuplesKt.to("wgamexInviteAction", new BaseStatefulMethod.Provider() { // from class: X.0muL
                                @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
                                public final BaseStatefulMethod provideMethod() {
                                    final DataCenter dataCenter2 = wGameInviteControlWidget.dataCenter;
                                    Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
                                    final AnchorInviteViewModel anchorInviteViewModelIg2 = wGameInviteControlWidget.Ig();
                                    return new BaseStatefulMethod<JSONObject, Unit>(dataCenter2, anchorInviteViewModelIg2) { // from class: X.0muM
                                        public final AnchorInviteViewModel a;
                                        public final CompositeDisposable b;

                                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                        public final void onTerminate() {
                                        }

                                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                        public final void onDestroy() {
                                            super.onDestroy();
                                            this.b.clear();
                                        }

                                        {
                                            Intrinsics.checkNotNullParameter(dataCenter2, "dataCenter");
                                            Intrinsics.checkNotNullParameter(anchorInviteViewModelIg2, "anchorInviteViewModel");
                                            this.a = anchorInviteViewModelIg2;
                                            this.b = new CompositeDisposable();
                                        }

                                        @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
                                        public final void invoke(JSONObject jSONObject, CallContext context) {
                                            JSONObject params = jSONObject;
                                            Intrinsics.checkNotNullParameter(params, "params");
                                            Intrinsics.checkNotNullParameter(context, "context");
                                            int iOptInt = params.optInt("status", 0);
                                            long jOptLong = params.optLong("user_id");
                                            if (jOptLong != 0) {
                                                if (iOptInt != 1) {
                                                    if (iOptInt == 3) {
                                                        ToastUtil.centerToast(R.string.__res_0x7f11b37a);
                                                    }
                                                } else {
                                                    if (!NetworkUtils.isNetworkAvailable(C1621630sBy.LJI())) {
                                                        C1478810oTc.LIZ(C1621630sBy.LJI(), R.string.__res_0x7f11947c);
                                                        return;
                                                    }
                                                    Disposable disposableSubscribe = this.a.Zk1(jOptLong).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30((Function1) AFLambdaS388S0000000_30.get$arr$(316), 3), new AConsumerS117S0100000_30((Function1) AFLambdaS354S0000000_2.get$arr$(72), 3));
                                                    Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
                                                    this.b.add(disposableSubscribe);
                                                }
                                            }
                                        }
                                    };
                                }
                            }));
                        }
                    }).as(autoDispose())).LIZIZ();
                    return;
                }
                AudienceInviteViewModel audienceInviteViewModelJg = Jg();
                long j2 = this.i;
                DataCenter dataCenter2 = this.dataCenter;
                Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
                Context context = this.context;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                audienceInviteViewModelJg.getClass();
                audienceInviteViewModelJg.a = j2;
                audienceInviteViewModelJg.b = c21238017x9;
                audienceInviteViewModelJg.d = dataCenter2;
                audienceInviteViewModelJg.e = context;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.wg.gam34.wga", "invmod", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
