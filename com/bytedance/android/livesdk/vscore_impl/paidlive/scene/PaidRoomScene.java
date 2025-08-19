package com.bytedance.android.livesdk.vscore_impl.paidlive.scene;

import X.C04L6;
import X.C04V0;
import X.C04YG;
import X.C04YJ;
import X.C061V;
import X.C067R;
import X.C07NN;
import X.C07O5;
import X.C07OB;
import X.C07PG;
import X.C07PL;
import X.C07U5;
import X.C07UK;
import X.C07UP;
import X.C07UR;
import X.C07US;
import X.C07UV;
import X.C07UW;
import X.C07UX;
import X.C07UY;
import X.C07UZ;
import X.C07V0;
import X.C07V1;
import X.C07V3;
import X.C07V4;
import X.C07VK;
import X.C07VL;
import X.C07VM;
import X.C07VR;
import X.C07VU;
import X.C07VW;
import X.C07VY;
import X.C07VZ;
import X.C07W3;
import X.C07W4;
import X.C07W5;
import X.C1621630sBy;
import X.C1704906fE;
import X.C1750306mY;
import X.C1750406mZ;
import X.C1756906nc;
import X.C1876507Gm;
import X.C1894507Nk;
import X.C1909407Td;
import X.C1911707Ua;
import X.C1912007Ud;
import X.C1912507Ui;
import X.C1912607Uj;
import X.C1912807Ul;
import X.C1912907Um;
import X.C1913607Ut;
import X.C1913807Uv;
import X.C1913907Uw;
import X.C1914007Ux;
import X.C1914207Uz;
import X.C1914307Va;
import X.C1914407Vb;
import X.C1914507Vc;
import X.C1915807Vp;
import X.C2359291HGy;
import X.C2556109tE;
import X.C274780Aj3;
import X.C909610ZfY;
import X.C929640aBr;
import X.InterfaceC1129404Nd;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1485280oe3;
import X.InterfaceC1530005s7;
import X.InterfaceC16034069l;
import X.InterfaceC1616790s4A;
import X.InterfaceC1876707Go;
import X.InterfaceC1893907Ne;
import X.InterfaceC1910507To;
import X.InterfaceC1910607Tp;
import X.InterfaceC1912107Ue;
import X.InterfaceC1913207Up;
import X.InterfaceC1913307Uq;
import X.InterfaceC1913407Ur;
import X.InterfaceC1927007Zx;
import Y.AConsumerS91S0100000_3;
import Y.AObjectS13S0000000_3;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.room.api.screenrotation.rotate.RotateInnerRequest;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.IHostBusiness;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.vs_base.base.setting.VSSettingKeys;
import com.bytedance.android.livesdk.config.LIVE_PAID_LIVE_TEMP_WATCH_CONFIG;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneViewEntry;
import com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState;
import com.bytedance.android.livesdk.vscore_api.paidlive.ability.common.PaidPreloadDataType;
import com.bytedance.android.livesdk.vscore_api.paidlive.scope.IPaidScope;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.PaidRoomTempWatchAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.PaidRoomTempWatchEndView;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PaidRoomAuthenticationAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.interact.PaidRoomInteractAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.shareticket.PaidShareTicketAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.watchcard.PaidRoomTempWatchCard;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene;
import com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeExtraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.episode.VSCameraInfo;
import com.bytedance.android.livesdkapi.depend.model.live.pay.AsyncAuthData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.ITicketData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.SubscribeMemberMark;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.main.IMainPaidLiveData;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.PaidLivePingV2Response;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.NextLiveData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS299S0000000_3;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS528S0200000_3;
import kotlin.jvm.internal.ALambdaS834S0100000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes34.dex */
public class PaidRoomScene extends BasePaidScene implements InterfaceC1927007Zx {
    public final Lazy A;
    public final C1876507Gm h;
    public int i;
    public final Lazy j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6933m;
    public boolean n;
    public boolean o;
    public Disposable p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public C1911707Ua f6934t;
    public final Lazy u;
    public final Lazy v;
    public boolean w;
    public boolean x;
    public final C1750306mY y;
    public boolean z;

    @Override // X.InterfaceC1927007Zx
    public void LIZIZ(int i) {
    }

    @Override // X.InterfaceC1927007Zx
    public void LJIIJ() {
    }

    @Override // X.InterfaceC1927007Zx
    public void LJIILIIL() {
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public void nE0(Room room) {
    }

    public int LJJJIL() {
        return this.i;
    }

    public final C07UX LJJJJ() {
        return (C07UX) getAbility(C07UX.class);
    }

    public final InterfaceC1910607Tp LJJJJIZL() {
        return (InterfaceC1910607Tp) getAbility(InterfaceC1910607Tp.class);
    }

    public long LJJJJJ() {
        return ((Number) this.j.getValue()).longValue();
    }

    public final InterfaceC1912107Ue LJJJJJL() {
        return (InterfaceC1912107Ue) C07NN.LIZIZ(this.a).Kg(InterfaceC1912107Ue.class);
    }

    public final C07UW LJJJJZ() {
        return (C07UW) getAbility(C07UW.class);
    }

    public final boolean LJJJJZI() {
        return ((Boolean) this.u.getValue()).booleanValue();
    }

    public TicketData LJJJLIIL() {
        IMainPaidLiveData iMainPaidLiveDataLJJJJLL = LJJJJLL();
        if (iMainPaidLiveDataLJJJJLL != null) {
            return iMainPaidLiveDataLJJJJLL.getTicketSession();
        }
        return null;
    }

    public final boolean LJJL() {
        Room roomLJJJJLI = LJJJJLI();
        if (roomLJJJJLI != null) {
            return roomLJJJJLI.isPaidRoom();
        }
        return false;
    }

    public final DataCenter getDataCenter() {
        return this.a.getPaidScopeDataProvider().getDataCenter();
    }

    private final void LJJLIIIJJIZ() {
        Disposable disposable = this.p;
        if (disposable != null) {
            disposable.dispose();
        }
        this.p = null;
        this.l = false;
        this.k = false;
        this.f6933m = false;
        this.n = false;
    }

    public final ILivePlayerClient LJJJJI() {
        return this.a.getPaidScopeDataProvider().getPlayerClient().invoke();
    }

    public final ILivePlayerClient LJJJJL() {
        InterfaceC1913307Uq interfaceC1913307Uq = (InterfaceC1913307Uq) C07NN.LIZIZ(this.a).Kg(InterfaceC1913307Uq.class);
        if (interfaceC1913307Uq != null) {
            return interfaceC1913307Uq.J7();
        }
        return null;
    }

    public final Room LJJJJLI() {
        InterfaceC1162204Zt<Room> interfaceC1162204ZtLIZIZ;
        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
        if (roomContext != null && (interfaceC1162204ZtLIZIZ = C1915807Vp.LIZIZ(roomContext)) != null) {
            return interfaceC1162204ZtLIZIZ.getValue();
        }
        return null;
    }

    public final IMainPaidLiveData LJJJJLL() {
        PaidLiveData paidLiveData;
        Room roomLJJJJLI = LJJJJLI();
        if (roomLJJJJLI != null && (paidLiveData = roomLJJJJLI.paidLiveData) != null) {
            return (IMainPaidLiveData) paidLiveData.castToOrNull(IMainPaidLiveData.class);
        }
        return null;
    }

    public boolean LJJJLL() {
        Room roomLJJJJLI;
        PaidLiveData paidLiveData;
        Integer numMo326getDelivery;
        if (!LJJL() || ((roomLJJJJLI = LJJJJLI()) != null && (paidLiveData = roomLJJJJLI.paidLiveData) != null && (numMo326getDelivery = paidLiveData.mo326getDelivery()) != null && numMo326getDelivery.intValue() == 0)) {
            return false;
        }
        return true;
    }

    public boolean LJJJLZIJ() {
        Room roomLJJJJLI;
        PaidLiveData paidLiveData;
        if (!LJJL() || ((roomLJJJJLI = LJJJJLI()) != null && (paidLiveData = roomLJJJJLI.paidLiveData) != null && paidLiveData.viewRight == 0)) {
            return false;
        }
        return true;
    }

    public final void LJJJZ() {
        C07UV c07uv = (C07UV) getAbility(C07UV.class);
        if (c07uv != null) {
            Room roomLJJJJLI = LJJJJLI();
            C1704906fE.LJI().LJIILLIIL(getDataCenter());
            c07uv.A41(roomLJJJJLI);
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public void onInit() {
        super.onInit();
        LJJLIIIJJI();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onInit with context:");
        sb.append(this.d);
        LJJ(StringBuilderCache.release(sb));
    }

    public C07UZ LJJIJIL() {
        Long lValueOf;
        C07UZ c07uz = new C07UZ();
        TicketData ticketDataLJJJLIIL = LJJJLIIL();
        C07V1 c07v1F7 = null;
        if (ticketDataLJJJLIIL != null) {
            lValueOf = Long.valueOf(ticketDataLJJJLIIL.ticketId);
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        Intrinsics.checkNotNullParameter(strValueOf, "<set-?>");
        c07uz.LIZIZ = strValueOf;
        c07uz.LIZ = this.g;
        C07V4 c07v4 = (C07V4) C07NN.LIZIZ(this.a).Kg(C07V4.class);
        if (c07v4 != null) {
            c07v1F7 = c07v4.F7();
        }
        c07uz.LJFF = c07v1F7;
        return c07uz;
    }

    public void LJJJI() {
        C07UY c07uy;
        Long lValueOf;
        if (VSSettingKeys.LIVE_ENT_BILL_PAGE_PRE_CACHE_CONFIG.getValue().LIZ() && (c07uy = (C07UY) C07NN.LIZIZ(this.a).Kg(C07UY.class)) != null) {
            TicketData ticketDataLJJJLIIL = LJJJLIIL();
            if (ticketDataLJJJLIIL != null) {
                lValueOf = Long.valueOf(ticketDataLJJJLIIL.ticketId);
            } else {
                lValueOf = null;
            }
            c07uy.Ac(String.valueOf(lValueOf), getSceneEnum(), PaidPreloadDataType.BUY_PANEL, 0);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [X.04L6, X.07Ua] */
    public final void LJJLIIIJILLIZJL() {
        C07VK c07vkBw0;
        LJJZZI();
        ?? r5 = new C04L6(this) { // from class: X.07Ua
            public final BasePaidScene LIZ;

            @Override // X.C04L6
            public final String getTag() {
                return "paid_live";
            }

            {
                Intrinsics.checkNotNullParameter(this, "roomScene");
                this.LIZ = this;
            }

            @Override // X.C04L6
            public final boolean LIZ(InterfaceC1903307Qu session, RotateInnerRequest request) {
                Intrinsics.checkNotNullParameter(session, "session");
                Intrinsics.checkNotNullParameter(request, "request");
                if (!this.LIZ.pn0().hasBuyTicket()) {
                    return true;
                }
                return false;
            }
        };
        this.f6934t = r5;
        C07VR c07vrLIZ = C07US.LIZ(C04YG.LIZLLL(RoomContext.R9, getDataCenter(), 0L, 2));
        if (c07vrLIZ != null && (c07vkBw0 = c07vrLIZ.Bw0()) != 0) {
            c07vkBw0.LIZIZ(r5);
        }
    }

    public final void LJJLIIIJLJLI() {
        IMainPaidLiveData iMainPaidLiveDataLJJJJLL;
        if (LJJL() && this.b.isInRoom() && !this.r && (iMainPaidLiveDataLJJJJLL = LJJJJLL()) != null && iMainPaidLiveDataLJJJJLL.getViewRight() == 9) {
            ToastUtil.centerToast(R.string.__res_0x7f11a327);
            this.r = true;
        }
    }

    public final void LJJZZI() {
        C07VR c07vrLIZ;
        C07VK c07vkBw0;
        C1911707Ua c1911707Ua = this.f6934t;
        if (c1911707Ua != null && (c07vrLIZ = C07US.LIZ(C04YG.LIZLLL(RoomContext.R9, getDataCenter(), 0L, 2))) != null && (c07vkBw0 = c07vrLIZ.Bw0()) != null) {
            c07vkBw0.LIZLLL(c1911707Ua);
        }
        this.f6934t = null;
    }

    public void LJLI() {
        ILivePlayerClient iLivePlayerClientLJJJJI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("unmute player, needChangeMuteStatus is ");
        sb.append(this.d.r);
        LJJ(StringBuilderCache.release(sb));
        if (!this.d.r) {
            return;
        }
        ILivePlayerClient iLivePlayerClientLJJJJI2 = LJJJJI();
        if (iLivePlayerClientLJJJJI2 != null) {
            iLivePlayerClientLJJJJI2.unmute("PaidRoomScene.unmutePlayer");
        }
        if (!this.b.isPreview() && (iLivePlayerClientLJJJJI = LJJJJI()) != null) {
            iLivePlayerClientLJJJJI.setPlayerVolume(1.0f);
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final void LJZL() {
        LJJZZI();
        this.d.dl1().setValue(Boolean.FALSE);
        C07UV c07uv = (C07UV) getAbility(C07UV.class);
        if (c07uv != null) {
            c07uv.YZ("exit", false);
        }
        this.r = false;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public Boolean NV() {
        long jLongValue;
        PaidLiveData paidLiveData;
        Long lMo327getDuration;
        Room roomLJJJJLI = LJJJJLI();
        if (roomLJJJJLI != null && (paidLiveData = roomLJJJJLI.paidLiveData) != null && (lMo327getDuration = paidLiveData.mo327getDuration()) != null) {
            jLongValue = lMo327getDuration.longValue();
        } else {
            jLongValue = 0;
        }
        if (jLongValue >= LJJJJJ()) {
            return Boolean.TRUE;
        }
        return Boolean.FALSE;
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public final int k81() {
        String pullStreamData;
        ILivePlayerClient iLivePlayerClientLJJJJI = LJJJJI();
        if (iLivePlayerClientLJJJJI == null || (pullStreamData = iLivePlayerClientLJJJJI.getPullStreamData()) == null || !StringsKt__StringsKt.contains$default((CharSequence) pullStreamData, (CharSequence) "keepalivetime", false, 2, (Object) null) || StringsKt__StringsKt.contains$default((CharSequence) pullStreamData, (CharSequence) "keepalivetime=0", false, 2, (Object) null)) {
            return 0;
        }
        return 1;
    }

    public boolean LJJIL() {
        EpisodeExtraInfo episodeExtraInfo;
        Map<String, C2556109tE> privilegeInfo;
        InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
        if (interfaceC1876707GoLJIIJJI == null || interfaceC1876707GoLJIIJJI.LIZ(getDataCenter())) {
            InterfaceC1876707Go interfaceC1876707GoLJIIJJI2 = C1756906nc.LJIIJJI();
            if (interfaceC1876707GoLJIIJJI2 != null && interfaceC1876707GoLJIIJJI2.LIZ(getDataCenter()) && !C1704906fE.LJI().LJFF(getDataCenter())) {
                Room roomLJJJJLI = LJJJJLI();
                if (roomLJJJJLI == null || (episodeExtraInfo = roomLJJJJLI.episodeExtra) == null || (privilegeInfo = episodeExtraInfo.getPrivilegeInfo()) == null || privilegeInfo.get(String.valueOf(PaidSceneEnum.PAID_PRIVILEGE_CAMERA.getPaidLiveTypeInt())) == null) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public final void LJJLIIIJLLLLLLLZ() {
        String str;
        if (!this.f6933m) {
            this.f6933m = true;
            IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_CLIENT_STATUS_CHECK_START, new LinkedHashMap(), null, this.b.name(), getSceneEnum().name(), 4, null);
        }
        if (!this.n && LJJJJI() == null) {
            C929640aBr c929640aBr = C929640aBr.LIZIZ;
            Pair[] pairArr = new Pair[2];
            if (this.a.getPaidScopeDataProvider().LIZLLL().invoke() == null) {
                str = "0";
            } else {
                str = ProfileManager.VERSION;
            }
            pairArr[0] = TuplesKt.to("has_paid_business", str);
            pairArr[1] = TuplesKt.to("use_paid_business", "0");
            IPaidLiveTraceMonitor.DefaultImpls.trace$default(c929640aBr, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_CLIENT_STATUS_ERROR, MapsKt__MapsKt.mutableMapOf(pairArr), null, this.b.name(), getSceneEnum().name(), 4, null);
            this.n = true;
        }
    }

    public final void LJJLIIJ() {
        Object obj;
        if (!this.k) {
            this.k = true;
            C929640aBr c929640aBr = C929640aBr.LIZIZ;
            Pair[] pairArr = new Pair[2];
            boolean zIsTempWatchEnd = pn0().isTempWatchEnd();
            String str = ProfileManager.VERSION;
            if (!zIsTempWatchEnd) {
                obj = "0";
            } else {
                obj = ProfileManager.VERSION;
            }
            pairArr[0] = TuplesKt.to("mask_view_visibility", obj);
            if (!pn0().hasBuyTicket()) {
                str = "0";
            }
            pairArr[1] = TuplesKt.to("has_ticket", str);
            IPaidLiveTraceMonitor.DefaultImpls.trace$default(c929640aBr, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_MUTE_STATUS_CHECK_START, MapsKt__MapsKt.mutableMapOf(pairArr), null, this.b.name(), getSceneEnum().name(), 4, null);
            Disposable disposable = this.p;
            if (disposable != null) {
                disposable.dispose();
            }
            this.p = Observable.interval(10L, TimeUnit.SECONDS).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 936), 614));
        }
    }

    public final void LJJZ() {
        Fragment fragment;
        if (this.b.isInRoom() && !this.z) {
            IHostBusiness iHostBusiness = (IHostBusiness) ServiceManager.getService(IHostBusiness.class);
            if (iHostBusiness != null) {
                FragmentActivity activityContext = this.a.getPaidScopeDataProvider().getActivityContext();
                LifecycleOwner lifecycleOwnerLIZ = this.a.getPaidScopeDataProvider().LIZ();
                if (lifecycleOwnerLIZ instanceof Fragment) {
                    fragment = (Fragment) lifecycleOwnerLIZ;
                } else {
                    fragment = null;
                }
                iHostBusiness.showPaySuccessGuide(activityContext, fragment, getSceneEnum().isReplay());
            }
            this.z = true;
        }
    }

    public C07VL LJJIJL() {
        Long lValueOf;
        long duration;
        InterfaceC1893907Ne interfaceC1893907Ne;
        String str;
        InterfaceC1530005s7 interfaceC1530005s7;
        InterfaceC1129404Nd interfaceC1129404NdLIZ = C1756906nc.LIZ();
        if (interfaceC1129404NdLIZ != null) {
            interfaceC1129404NdLIZ.LLLLII();
        }
        C07UR c07ur = this.g;
        boolean zBooleanValue = ((Boolean) this.v.getValue()).booleanValue();
        TicketData ticketDataLJJJLIIL = LJJJLIIL();
        if (ticketDataLJJJLIIL != null) {
            lValueOf = Long.valueOf(ticketDataLJJJLIIL.ticketId);
        } else {
            lValueOf = null;
        }
        String strValueOf = String.valueOf(lValueOf);
        long jLJJJJJ = LJJJJJ();
        IMainPaidLiveData iMainPaidLiveDataLJJJJLL = LJJJJLL();
        if (iMainPaidLiveDataLJJJJLL != null) {
            duration = iMainPaidLiveDataLJJJJLL.getDuration();
        } else {
            duration = 0;
        }
        IPaidScope iPaidScope = this.a;
        PaidSceneEnum sceneEnum = getSceneEnum();
        Map map = (Map) ((LinkedHashMap) C07PG.LIZ).get(iPaidScope);
        if (map != null && (interfaceC1530005s7 = (InterfaceC1530005s7) map.get(sceneEnum)) != null) {
            ScopeManager.LIZ.getClass();
            interfaceC1893907Ne = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s7, PaidRoomTempWatchCard.class);
        } else {
            interfaceC1893907Ne = null;
        }
        PaidRoomTempWatchCard paidRoomTempWatchCard = (PaidRoomTempWatchCard) interfaceC1893907Ne;
        if (paidRoomTempWatchCard != null) {
            TicketData ticketDataLJJJLIIL2 = LJJJLIIL();
            if (ticketDataLJJJLIIL2 == null || (str = ticketDataLJJJLIIL2.paidConversionJumpUrl) == null) {
                str = "";
            }
            paidRoomTempWatchCard.d = str;
        } else {
            paidRoomTempWatchCard = null;
        }
        return new C07VL(c07ur, true, true, zBooleanValue, strValueOf, jLJJJJJ, duration, paidRoomTempWatchCard, false, null, 1024);
    }

    public void LJJLI() {
        float fFloatValue;
        Float fValueOf;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> firstFrame;
        LJJLIIIJLLLLLLLZ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("client is ");
        sb.append(LJJJJI());
        LJJ(StringBuilderCache.release(sb));
        if (!this.d.r) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("mute player, needChangeMuteStatus is ");
            sb2.append(this.d.r);
            LJJ(StringBuilderCache.release(sb2));
            return;
        }
        ILivePlayerClient iLivePlayerClientLJJJJI = LJJJJI();
        if (iLivePlayerClientLJJJJI != null && (eventHub = iLivePlayerClientLJJJJI.getEventHub()) != null && (firstFrame = eventHub.getFirstFrame()) != null && Intrinsics.areEqual(firstFrame.getValue(), Boolean.FALSE)) {
            LJJ("client first frame false, skip");
            return;
        }
        ILivePlayerClient iLivePlayerClientLJJJJI2 = LJJJJI();
        if (iLivePlayerClientLJJJJI2 != null && iLivePlayerClientLJJJJI2.isMute()) {
            LJJ("client already mute, skip");
            return;
        }
        Float fValueOf2 = null;
        if (LJJJJI() != null) {
            ILivePlayerClient iLivePlayerClientLJJJJI3 = LJJJJI();
            if (iLivePlayerClientLJJJJI3 != null) {
                fValueOf = Float.valueOf(iLivePlayerClientLJJJJI3.curPlayerVolume());
            } else {
                fValueOf = null;
            }
            if (Intrinsics.areEqual(fValueOf, 0.0f)) {
                LJJ("client already playerVolume 0f, skip");
                return;
            }
        }
        ILivePlayerClient iLivePlayerClientLJJJJI4 = LJJJJI();
        if (iLivePlayerClientLJJJJI4 != null) {
            fValueOf2 = Float.valueOf(iLivePlayerClientLJJJJI4.curPlayerVolume());
        }
        if (pn0().hasFullRight()) {
            LJLI();
            if (LJJJJZI() && this.w) {
                ILivePlayerClient iLivePlayerClientLJJJJI5 = LJJJJI();
                if (iLivePlayerClientLJJJJI5 != null) {
                    iLivePlayerClientLJJJJI5.disableVideoRender(false);
                }
                this.w = false;
                LJJ("player set disableVideoRender false, cuz mutePlayer End");
            }
            LJJ("unmute player on mutePlayer");
            return;
        }
        ILivePlayerClient iLivePlayerClientLJJJJI6 = LJJJJI();
        if (iLivePlayerClientLJJJJI6 == null) {
            return;
        }
        if (this.b.isPreview()) {
            if (fValueOf2 != null) {
                fFloatValue = fValueOf2.floatValue();
            } else {
                fFloatValue = 1.0f;
            }
            iLivePlayerClientLJJJJI6.setPlayerVolume(fFloatValue);
        }
        iLivePlayerClientLJJJJI6.mute("PaidRoomScene.mutePlayer");
        LJJ("mute player on mutePlayer");
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public void onDestroy() {
        InterfaceC1910507To interfaceC1910507ToLJII;
        if (pn0().isActive()) {
            LJLI();
        }
        InterfaceC1913207Up interfaceC1913207Up = (InterfaceC1913207Up) C07NN.LIZIZ(this.a).Kg(InterfaceC1913207Up.class);
        if (interfaceC1913207Up != null) {
            interfaceC1913207Up.t7(getSceneEnum().name());
        }
        if (this.a.getPaidSceneViewEntry().isPreview() && this.d.el1().getValue().longValue() > 0 && !this.d.cl1().getValue().booleanValue() && (interfaceC1910507ToLJII = C1915807Vp.LJII(this)) != null) {
            interfaceC1910507ToLJII.CH0(System.currentTimeMillis() - this.d.el1().getValue().longValue(), MapsKt__MapsKt.emptyMap());
        }
        C07UV c07uv = (C07UV) getAbility(C07UV.class);
        if (c07uv != null) {
            c07uv.release();
        }
        super.onDestroy();
    }

    public final void LJJIZ() {
        boolean z;
        PaidLiveData paidLiveData;
        Long lNeedRefreshStream;
        ILivePlayerClient iLivePlayerClientLJJJJI;
        boolean z2;
        Long lValueOf;
        Long lValueOf2;
        Object obj;
        Object obj2;
        Object obj3;
        AsyncAuthData asyncAuthData;
        String pullStreamData;
        String str;
        String str2;
        Long keepAliveTime;
        Long asyncAuthAB;
        Long lNeedRefreshStream2;
        Long lValueOf3;
        Long lMo328getMaxViewDuration;
        PaidLiveData paidLiveData2;
        PaidLiveData paidLiveData3;
        ITicketData ticketSession;
        PaidLiveData paidLiveData4;
        PaidLiveData paidLiveData5;
        PaidLiveData paidLiveData6;
        PaidLiveData paidLiveData7;
        PaidLiveData paidLiveData8;
        ITicketData ticketSession2;
        PaidLiveData paidLiveData9;
        if (this.d.dl1().getValue().booleanValue() && this.x) {
            if (k81() == 1) {
                z = true;
            } else {
                z = false;
            }
            Room roomLJJJJLI = LJJJJLI();
            if (roomLJJJJLI != null && (paidLiveData = roomLJJJJLI.paidLiveData) != null && (lNeedRefreshStream = paidLiveData.needRefreshStream()) != null && lNeedRefreshStream.longValue() == 1 && (iLivePlayerClientLJJJJI = LJJJJI()) != null && iLivePlayerClientLJJJJI.getPullStreamData() != null) {
                Room roomLJJJJLI2 = LJJJJLI();
                if (roomLJJJJLI2 != null && (paidLiveData9 = roomLJJJJLI2.paidLiveData) != null && paidLiveData9.viewRight != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PaidRoomScene, checkPaidStreamType: roomId=");
                Room roomLJJJJLI3 = LJJJJLI();
                if (roomLJJJJLI3 != null) {
                    lValueOf = Long.valueOf(roomLJJJJLI3.getId());
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                sb.append(", hasBuyTicket=");
                sb.append(z2);
                sb.append(", isTempStream=");
                sb.append(z);
                sb.append(", ticketId=");
                Room roomLJJJJLI4 = LJJJJLI();
                if (roomLJJJJLI4 != null && (paidLiveData8 = roomLJJJJLI4.paidLiveData) != null && (ticketSession2 = paidLiveData8.getTicketSession()) != null) {
                    lValueOf2 = Long.valueOf(ticketSession2.getTicketId());
                } else {
                    lValueOf2 = null;
                }
                sb.append(lValueOf2);
                sb.append(", isPreview=");
                sb.append(this.b.isPreview());
                ALogger.i("PaidLiveTraceMonitorPaidRefreshStreamAbility", StringBuilderCache.release(sb));
                if (z2) {
                    if (!z) {
                        return;
                    }
                } else if (z) {
                    return;
                }
                C929640aBr c929640aBr = C929640aBr.LIZIZ;
                Pair[] pairArr = new Pair[6];
                String str3 = ProfileManager.VERSION;
                if (!z2) {
                    obj = "0";
                } else {
                    obj = ProfileManager.VERSION;
                }
                pairArr[0] = TuplesKt.to("has_right", obj);
                if (!this.b.isPreview()) {
                    obj2 = "0";
                } else {
                    obj2 = ProfileManager.VERSION;
                }
                pairArr[1] = TuplesKt.to("is_preview", obj2);
                if (!z) {
                    obj3 = "0";
                } else {
                    obj3 = ProfileManager.VERSION;
                }
                pairArr[2] = TuplesKt.to("is_temp_stream", obj3);
                Room roomLJJJJLI5 = LJJJJLI();
                if (roomLJJJJLI5 != null && (paidLiveData7 = roomLJJJJLI5.paidLiveData) != null) {
                    asyncAuthData = paidLiveData7.getAsyncAuthData();
                } else {
                    asyncAuthData = null;
                }
                pairArr[3] = TuplesKt.to("async_auth_data", String.valueOf(asyncAuthData));
                ILivePlayerClient iLivePlayerClientLJJJJI2 = LJJJJI();
                if (iLivePlayerClientLJJJJI2 == null || (pullStreamData = iLivePlayerClientLJJJJI2.getPullStreamData()) == null) {
                    pullStreamData = "";
                }
                pairArr[4] = TuplesKt.to("stream_data", pullStreamData);
                if (z2) {
                    str = "true";
                } else {
                    str = "false";
                }
                pairArr[5] = TuplesKt.to("has_buy_ticket", str);
                IPaidLiveTraceMonitor.DefaultImpls.trace$default(c929640aBr, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_REFRESH_STREAM_STATUS_VERIFY, null, MapsKt__MapsKt.mutableMapOf(pairArr), this.b.name(), getSceneEnum().name(), 2, null);
                if (this.b.isPreview()) {
                    return;
                }
                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                Pair[] pairArr2 = new Pair[8];
                if (z) {
                    str2 = "try";
                } else {
                    str2 = "regular";
                }
                pairArr2[0] = TuplesKt.to("stream_type", str2);
                if (!z2) {
                    str3 = "0";
                }
                pairArr2[1] = TuplesKt.to("has_right", str3);
                Room roomLJJJJLI6 = LJJJJLI();
                if (roomLJJJJLI6 != null && (paidLiveData6 = roomLJJJJLI6.paidLiveData) != null) {
                    keepAliveTime = paidLiveData6.getKeepAliveTime();
                } else {
                    keepAliveTime = null;
                }
                pairArr2[2] = TuplesKt.to("keep_alive_time", String.valueOf(keepAliveTime));
                Room roomLJJJJLI7 = LJJJJLI();
                if (roomLJJJJLI7 != null && (paidLiveData5 = roomLJJJJLI7.paidLiveData) != null) {
                    asyncAuthAB = paidLiveData5.getAsyncAuthAB();
                } else {
                    asyncAuthAB = null;
                }
                pairArr2[3] = TuplesKt.to("async_ab_type", String.valueOf(asyncAuthAB));
                Room roomLJJJJLI8 = LJJJJLI();
                if (roomLJJJJLI8 != null && (paidLiveData4 = roomLJJJJLI8.paidLiveData) != null) {
                    lNeedRefreshStream2 = paidLiveData4.needRefreshStream();
                } else {
                    lNeedRefreshStream2 = null;
                }
                pairArr2[4] = TuplesKt.to("need_refresh_stream", String.valueOf(lNeedRefreshStream2));
                Room roomLJJJJLI9 = LJJJJLI();
                if (roomLJJJJLI9 != null && (paidLiveData3 = roomLJJJJLI9.paidLiveData) != null && (ticketSession = paidLiveData3.getTicketSession()) != null) {
                    lValueOf3 = Long.valueOf(ticketSession.getTicketId());
                } else {
                    lValueOf3 = null;
                }
                pairArr2[5] = TuplesKt.to("ticket_id", String.valueOf(lValueOf3));
                Room roomLJJJJLI10 = LJJJJLI();
                if (roomLJJJJLI10 != null && (paidLiveData2 = roomLJJJJLI10.paidLiveData) != null) {
                    lMo328getMaxViewDuration = paidLiveData2.mo328getMaxViewDuration();
                } else {
                    lMo328getMaxViewDuration = null;
                }
                pairArr2[6] = TuplesKt.to("try_duration", String.valueOf(lMo328getMaxViewDuration));
                pairArr2[7] = TuplesKt.to("is_preview", "0");
                iLiveLoggerLIZLLL.sendLog("livesdk_paidlive_stream_type_error", MapsKt__MapsKt.mutableMapOf(pairArr2), C274780Aj3.class, Room.class);
            }
        }
    }

    public void LJJLIIIJJI() {
        InterfaceC1893907Ne interfaceC1893907Ne;
        C07PL c07pl;
        InterfaceC1530005s7 interfaceC1530005s7;
        InterfaceC1893907Ne interfaceC1893907Ne2;
        InterfaceC1530005s7 interfaceC1530005s72;
        InterfaceC1893907Ne interfaceC1893907Ne3;
        InterfaceC1530005s7 interfaceC1530005s73;
        InterfaceC1893907Ne interfaceC1893907Ne4;
        InterfaceC1530005s7 interfaceC1530005s74;
        InterfaceC1893907Ne interfaceC1893907Ne5;
        InterfaceC1530005s7 interfaceC1530005s75;
        InterfaceC1893907Ne interfaceC1893907Ne6;
        InterfaceC1530005s7 interfaceC1530005s76;
        InterfaceC1893907Ne interfaceC1893907Ne7;
        InterfaceC1530005s7 interfaceC1530005s77;
        InterfaceC1893907Ne interfaceC1893907Ne8;
        Map map;
        InterfaceC1530005s7 interfaceC1530005s78;
        InterfaceC1530005s7 interfaceC1530005s79;
        InterfaceC1530005s7 interfaceC1530005s710;
        InterfaceC1530005s7 interfaceC1530005s711;
        InterfaceC1530005s7 interfaceC1530005s712;
        InterfaceC1893907Ne interfaceC1893907Ne9;
        InterfaceC1530005s7 interfaceC1530005s713;
        InterfaceC1530005s7 interfaceC1530005s714;
        LinkedHashMap linkedHashMap = (LinkedHashMap) C07PG.LIZ;
        Map map2 = (Map) linkedHashMap.get(this.a);
        if (map2 != null && (interfaceC1530005s714 = (InterfaceC1530005s7) map2.get(getSceneEnum())) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne10 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s714, PaidRoomTempWatchAbility.class);
            if (interfaceC1893907Ne10 != null) {
                u20(C07UW.class, interfaceC1893907Ne10);
            }
        }
        switch (C1909407Td.LIZ[this.b.ordinal()]) {
            case 1:
                Map map3 = (Map) linkedHashMap.get(this.a);
                if (map3 != null && (interfaceC1530005s77 = (InterfaceC1530005s7) map3.get(getSceneEnum())) != null) {
                    ScopeManager.LIZ.getClass();
                    interfaceC1893907Ne7 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s77, C07VW.class);
                } else {
                    interfaceC1893907Ne7 = null;
                }
                c07pl = (C07PL) interfaceC1893907Ne7;
                break;
            case 2:
                Map map4 = (Map) linkedHashMap.get(this.a);
                if (map4 != null && (interfaceC1530005s76 = (InterfaceC1530005s7) map4.get(getSceneEnum())) != null) {
                    ScopeManager.LIZ.getClass();
                    interfaceC1893907Ne6 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s76, C1914407Vb.class);
                } else {
                    interfaceC1893907Ne6 = null;
                }
                c07pl = (C07PL) interfaceC1893907Ne6;
                break;
            case 3:
            case 4:
                Map map5 = (Map) linkedHashMap.get(this.a);
                if (map5 != null && (interfaceC1530005s75 = (InterfaceC1530005s7) map5.get(getSceneEnum())) != null) {
                    ScopeManager.LIZ.getClass();
                    interfaceC1893907Ne5 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s75, C07VU.class);
                } else {
                    interfaceC1893907Ne5 = null;
                }
                c07pl = (C07PL) interfaceC1893907Ne5;
                break;
            case 5:
                Map map6 = (Map) linkedHashMap.get(this.a);
                if (map6 != null && (interfaceC1530005s74 = (InterfaceC1530005s7) map6.get(getSceneEnum())) != null) {
                    ScopeManager.LIZ.getClass();
                    interfaceC1893907Ne4 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s74, C07VY.class);
                } else {
                    interfaceC1893907Ne4 = null;
                }
                c07pl = (C07PL) interfaceC1893907Ne4;
                break;
            case 6:
                Map map7 = (Map) linkedHashMap.get(this.a);
                if (map7 != null && (interfaceC1530005s73 = (InterfaceC1530005s7) map7.get(getSceneEnum())) != null) {
                    ScopeManager.LIZ.getClass();
                    interfaceC1893907Ne3 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s73, C1914507Vc.class);
                } else {
                    interfaceC1893907Ne3 = null;
                }
                c07pl = (C07PL) interfaceC1893907Ne3;
                break;
            case 7:
                Map map8 = (Map) linkedHashMap.get(this.a);
                if (map8 != null && (interfaceC1530005s72 = (InterfaceC1530005s7) map8.get(getSceneEnum())) != null) {
                    ScopeManager.LIZ.getClass();
                    interfaceC1893907Ne2 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s72, C1914307Va.class);
                } else {
                    interfaceC1893907Ne2 = null;
                }
                c07pl = (C07PL) interfaceC1893907Ne2;
                break;
            case 8:
                Map map9 = (Map) linkedHashMap.get(this.a);
                if (map9 != null && (interfaceC1530005s7 = (InterfaceC1530005s7) map9.get(getSceneEnum())) != null) {
                    ScopeManager.LIZ.getClass();
                    interfaceC1893907Ne = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s7, C07VZ.class);
                } else {
                    interfaceC1893907Ne = null;
                }
                c07pl = (C07PL) interfaceC1893907Ne;
                break;
            default:
                Map map10 = (Map) linkedHashMap.get(this.a);
                if (map10 != null && (interfaceC1530005s713 = (InterfaceC1530005s7) map10.get(getSceneEnum())) != null) {
                    ScopeManager.LIZ.getClass();
                    interfaceC1893907Ne9 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s713, PaidRoomTempWatchEndView.class);
                } else {
                    interfaceC1893907Ne9 = null;
                }
                c07pl = (C07PL) interfaceC1893907Ne9;
                break;
        }
        if (c07pl != null) {
            c07pl.setUIInfo(LJJIJLIJ(1));
            u20(C07PL.class, c07pl);
        }
        Map map11 = (Map) linkedHashMap.get(this.a);
        if (map11 != null && (interfaceC1530005s712 = (InterfaceC1530005s7) map11.get(getSceneEnum())) != null) {
            ScopeManager.LIZ.getClass();
            interfaceC1893907Ne8 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s712, PaidRoomAuthenticationAbility.class);
        } else {
            interfaceC1893907Ne8 = null;
        }
        PaidRoomAuthenticationAbility paidRoomAuthenticationAbility = (PaidRoomAuthenticationAbility) interfaceC1893907Ne8;
        if (paidRoomAuthenticationAbility != null) {
            paidRoomAuthenticationAbility.BN0(LJJIJIL(), null);
            u20(C07UX.class, paidRoomAuthenticationAbility);
        }
        Map map12 = (Map) linkedHashMap.get(this.a);
        if (map12 != null && (interfaceC1530005s711 = (InterfaceC1530005s7) map12.get(getSceneEnum())) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne11 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s711, PaidRoomInteractAbility.class);
            if (interfaceC1893907Ne11 != null) {
                u20(InterfaceC1910607Tp.class, interfaceC1893907Ne11);
            }
        }
        Map map13 = (Map) linkedHashMap.get(this.a);
        if (map13 != null && (interfaceC1530005s710 = (InterfaceC1530005s7) map13.get(getSceneEnum())) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne12 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s710, C07O5.class);
            if (interfaceC1893907Ne12 != null) {
                u20(InterfaceC1910507To.class, interfaceC1893907Ne12);
            }
        }
        Map map14 = (Map) linkedHashMap.get(this.a);
        if (map14 != null && (interfaceC1530005s79 = (InterfaceC1530005s7) map14.get(getSceneEnum())) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne13 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s79, PaidShareTicketAbility.class);
            if (interfaceC1893907Ne13 != null) {
                u20(InterfaceC1913407Ur.class, interfaceC1893907Ne13);
            }
        }
        if (this.b.isInRoom() && (map = (Map) linkedHashMap.get(this.a)) != null && (interfaceC1530005s78 = (InterfaceC1530005s7) map.get(getSceneEnum())) != null) {
            ScopeManager.LIZ.getClass();
            InterfaceC1893907Ne interfaceC1893907Ne14 = (InterfaceC1893907Ne) ScopeManager.LJFF(interfaceC1530005s78, C07UK.class);
            if (interfaceC1893907Ne14 != null) {
                u20(C07UV.class, interfaceC1893907Ne14);
            }
        }
        InterfaceC1913207Up interfaceC1913207Up = (InterfaceC1913207Up) C07NN.LIZIZ(this.a).Kg(InterfaceC1913207Up.class);
        if (interfaceC1913207Up != null) {
            interfaceC1913207Up.L9(getSceneEnum().name(), this);
        }
        if (this.b.isInRoom()) {
            C929640aBr.LIZIZ(new C04YJ(getDataCenter()));
        }
    }

    public final void LJJLIL() {
        Integer numValueOf;
        VSCameraInfo vSCameraInfoLJIILLIIL;
        long ticketId;
        PaidLiveData paidLiveData;
        ITicketData ticketSession;
        NextLiveData<Integer> nextLiveDataQb0;
        Integer value;
        NextLiveData<Integer> nextLiveDataQb02;
        Integer value2;
        PaidLiveData paidLiveData2;
        Long lMo327getDuration;
        C07UX c07uxLJJJJ;
        Room roomLJJJJLI;
        EpisodeExtraInfo episodeExtraInfo;
        Map<String, C2556109tE> privilegeInfo;
        if (!LJJIL()) {
            return;
        }
        InterfaceC1910507To interfaceC1910507ToLJII = C1915807Vp.LJII(this);
        if (interfaceC1910507ToLJII != null) {
            interfaceC1910507ToLJII.wH0();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startCheckPaidRoomInfo: hasShowVipToast=");
        sb.append(this.r);
        sb.append(", viewRight=");
        IMainPaidLiveData iMainPaidLiveDataLJJJJLL = LJJJJLL();
        if (iMainPaidLiveDataLJJJJLL != null) {
            numValueOf = Integer.valueOf(iMainPaidLiveDataLJJJJLL.getViewRight());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        LJJ(StringBuilderCache.release(sb));
        if (!LJJL() || ((vSCameraInfoLJIILLIIL = C1704906fE.LJI().LJIILLIIL(this.a.getPaidScopeDataProvider().getDataCenter())) != null && this.b.isPreview() && (vSCameraInfoLJIILLIIL.isPaidCamera() || ((roomLJJJJLI = LJJJJLI()) != null && (episodeExtraInfo = roomLJJJJLI.episodeExtra) != null && (privilegeInfo = episodeExtraInfo.getPrivilegeInfo()) != null && privilegeInfo.get("6") != null)))) {
            C07UR.LIZJ(this.g, new C1913807Uv());
            LJJZZI();
            return;
        }
        if (C1704906fE.LJI().LJIILLIIL(this.a.getPaidScopeDataProvider().getDataCenter()) != null && this.b.isInRoom() && VSSettingKeys.LIVE_VS_CAMERA_PAUSE_ROOM_TEMP.getValue().booleanValue()) {
            LJJ("startCheckPaidRoomInfo, isSubCameraInRoom transition to PauseRoomPaidMachine");
            C07UR c07ur = this.g;
            C1704906fE.LJI().LJIILLIIL(getDataCenter());
            C07UR.LIZJ(c07ur, new C1913907Uw());
            return;
        }
        C07UR.LIZJ(this.g, new C1913607Ut());
        LJJLIIIJILLIZJL();
        LJJIZ();
        this.f.clear();
        C07V3 c07v3 = (C07V3) C07NN.LIZIZ(this.a).Kg(C07V3.class);
        if (c07v3 != null) {
            c07v3.T3(getSceneEnum(), true);
        }
        C07U5 c07u5 = this.d;
        Disposable disposableSubscribe = ((InterfaceC1616790s4A) c07u5.q.LIZ(c07u5, C07U5.y[15])).onEvent().subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 937), 614));
        if (disposableSubscribe != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.f);
        }
        if (this.b.isPreview() && (c07uxLJJJJ = LJJJJ()) != null) {
            c07uxLJJJJ.hs();
        }
        long jLongValue = 0;
        if (!LJJJLZIJ()) {
            if (Intrinsics.areEqual(NV(), Boolean.TRUE)) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("startCheckPaidRoomInfo duration:");
                Room roomLJJJJLI2 = LJJJJLI();
                if (roomLJJJJLI2 != null && (paidLiveData2 = roomLJJJJLI2.paidLiveData) != null && (lMo327getDuration = paidLiveData2.mo327getDuration()) != null) {
                    jLongValue = lMo327getDuration.longValue();
                }
                sb2.append(jLongValue);
                sb2.append(" > maxDuration:");
                sb2.append(LJJJJJ());
                sb2.append(", tempWatchEndDirect");
                LJJ(StringBuilderCache.release(sb2));
                LJJJI();
                C07UR.LIZJ(this.g, new C07V0());
                this.d.el1().setValue(Long.valueOf(System.currentTimeMillis()));
                C07UW c07uwLJJJJZ = LJJJJZ();
                if (c07uwLJJJJZ != null && (nextLiveDataQb02 = c07uwLJJJJZ.qb0()) != null && (value2 = nextLiveDataQb02.getValue()) != null && value2.intValue() == 1) {
                    return;
                }
                C07UX c07uxLJJJJ2 = LJJJJ();
                if (c07uxLJJJJ2 != null) {
                    c07uxLJJJJ2.BN0(LJJIJIL(), null);
                }
                C07UW c07uwLJJJJZ2 = LJJJJZ();
                if (c07uwLJJJJZ2 == null) {
                    return;
                }
                c07uwLJJJJZ2.RB(LJJIJL());
                return;
            }
            if (!pn0().isTempWatchEnd()) {
                C07UR.LIZJ(this.g, new C1914207Uz());
            } else {
                C07UW c07uwLJJJJZ3 = LJJJJZ();
                if (c07uwLJJJJZ3 != null && (nextLiveDataQb0 = c07uwLJJJJZ3.qb0()) != null && (value = nextLiveDataQb0.getValue()) != null && value.intValue() == 1) {
                    LJJ("startCheckPaidRoomInfo skip start tempWatch cuz is isTempWatchEnd");
                } else {
                    C07UW c07uwLJJJJZ4 = LJJJJZ();
                    if (c07uwLJJJJZ4 != null) {
                        c07uwLJJJJZ4.RB(LJJIJL());
                    }
                    LJJ("startCheckPaidRoomInfo Timing stop in TempWatchEnd!!!! restart Timing");
                }
            }
        } else {
            Room roomLJJJJLI3 = LJJJJLI();
            if (roomLJJJJLI3 != null && (paidLiveData = roomLJJJJLI3.paidLiveData) != null && (ticketSession = paidLiveData.getTicketSession()) != null) {
                ticketId = ticketSession.getTicketId();
            } else {
                ticketId = 0;
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("startCheckPaidRoomInfo has paid for ");
            sb3.append(ticketId);
            sb3.append(", ready to change stateMachine");
            LJJ(StringBuilderCache.release(sb3));
            if (LJJJLL()) {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("startCheckPaidRoomInfo change to AuthCheckPaidDelivery for ");
                sb4.append(ticketId);
                LJJ(StringBuilderCache.release(sb4));
                C07UR.LIZJ(this.g, new C1912507Ui(String.valueOf(ticketId), null));
            } else if (ticketId != 0) {
                C07UX c07uxLJJJJ3 = LJJJJ();
                if (c07uxLJJJJ3 != null) {
                    c07uxLJJJJ3.BN0(LJJIJIL(), null);
                }
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("startCheckPaidRoomInfo change to AuthCheckPaidNoDelivery for ");
                sb5.append(ticketId);
                LJJ(StringBuilderCache.release(sb5));
                C07UR.LIZJ(this.g, new C1912607Uj(String.valueOf(ticketId), null));
            }
            InterfaceC1910507To interfaceC1910507ToLJII2 = C1915807Vp.LJII(this);
            if (interfaceC1910507ToLJII2 != null) {
                interfaceC1910507ToLJII2.wH0();
            }
        }
        if (this.x) {
            LJJLIIJ();
        }
        LJJLIIIJLLLLLLLZ();
    }

    public void LJJLIIIJL(int i) {
        this.i = i;
    }

    public void LJIIIIZZ(boolean z) {
        LJJ("onPlayerBackgroundHandlerRunning");
        LJJLJ(false);
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene
    public final void LJJIIJ(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        Intrinsics.checkNotNullParameter(transition, "transition");
        LJJIFFI(transition);
        LJJZZI();
    }

    @Override // X.InterfaceC1927007Zx
    public final void LIZJ(String errMessage) {
        Intrinsics.checkNotNullParameter(errMessage, "errMessage");
        C07UV c07uv = (C07UV) getAbility(C07UV.class);
        if (c07uv != null) {
            c07uv.YZ("player_error", false);
        }
    }

    public void LJIIJJI(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayerPlaying, playing:");
        sb.append(z);
        LJJ(StringBuilderCache.release(sb));
        this.x = true;
        LJJLIL();
        LJJLIIJ();
        LJJLIIIJLLLLLLLZ();
    }

    public void LJIILJJIL(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayerMute  mute : ");
        sb.append(z);
        LJJ(StringBuilderCache.release(sb));
        if (!z) {
            LJJLJ(true);
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public void ZI(C1912007Ud listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        C07UV c07uv = (C07UV) getAbility(C07UV.class);
        if (c07uv != null) {
            c07uv.iP0(listener);
        }
    }

    public void LJIIIZ(boolean z) {
        C07UW c07uwLJJJJZ;
        LJJ("onPlayerPlayingHandlerRunning");
        LJJJZ();
        if (pn0().isTempWatching() && (c07uwLJJJJZ = LJJJJZ()) != null) {
            c07uwLJJJJZ.RB(LJJIJL());
        }
        LJJLJ(false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.06mY] */
    public PaidRoomScene(IPaidScope scope) {
        super(scope);
        Intrinsics.checkNotNullParameter(scope, "scope");
        this.h = scope.getPaidScopeDataProvider().LIZIZ().getFirst();
        this.i = LIVE_PAID_LIVE_TEMP_WATCH_CONFIG.INSTANCE.getValue().LIZLLL();
        this.j = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS834S0100000_3(this, 429));
        this.q = true;
        this.u = LazyKt__LazyJVMKt.lazy(AFLambdaS299S0000000_3.get$arr$(386));
        this.v = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS299S0000000_3.get$arr$(385));
        this.y = new C067R<C061V>() { // from class: X.06mY
            @Override // X.C067R
            public final Class<? extends C067Q<C061V>> LIZIZ() {
                return C067N.class;
            }

            @Override // X.C067R
            public final boolean LIZ(C061V c061v) {
                C061V param = c061v;
                Intrinsics.checkNotNullParameter(param, "param");
                PaidRoomScene paidRoomScene = this.LIZ;
                View view = param.LIZ;
                MotionEvent event = param.LIZIZ;
                paidRoomScene.getClass();
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(event, "event");
                C1750406mZ value = paidRoomScene.d.gl1().getValue();
                if (value == null || !value.LIZ) {
                    return false;
                }
                int rawX = (int) event.getRawX();
                int rawY = (int) event.getRawY();
                Rect rect = value.LIZIZ;
                if (rect == null || !rect.contains(rawX, rawY)) {
                    return false;
                }
                ((GestureDetector) paidRoomScene.A.getValue()).onTouchEvent(event);
                return true;
            }
        };
        this.A = LazyKt__LazyJVMKt.lazy(new ALambdaS528S0200000_3(scope, this, 35));
    }

    public void LIZLLL(boolean z) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayerReleased release: ");
        sb.append(z);
        LJJ(StringBuilderCache.release(sb));
        this.x = false;
        if (!z) {
            return;
        }
        LJJLIIIJJIZ();
        if (pn0().isTempWatching() || pn0().isTempWatchEnd()) {
            C07UW c07uwLJJJJZ = LJJJJZ();
            if (c07uwLJJJJZ != null) {
                c07uwLJJJJZ.mx0();
            }
            C07UX c07uxLJJJJ = LJJJJ();
            if (c07uxLJJJJ != null) {
                c07uxLJJJJ.Pv();
            }
        }
        C07UR.LIZJ(this.g, new C1913807Uv());
    }

    @Override // X.InterfaceC1927007Zx
    public void LJFF(boolean z) {
        if (pn0().isActive()) {
            IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_PLAYER_FIRST_FRAME, MapsKt__MapsKt.mutableMapOf(TuplesKt.to("first_frame", String.valueOf(z))), null, this.b.name(), getSceneEnum().name(), 4, null);
        }
        C07UV c07uv = (C07UV) getAbility(C07UV.class);
        if (c07uv != null) {
            c07uv.YZ("first_frame", true);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene
    public void LJIILLIIL(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        Intrinsics.checkNotNullParameter(transition, "transition");
        InterfaceC1910507To interfaceC1910507ToLJII = C1915807Vp.LJII(this);
        if (interfaceC1910507ToLJII != null) {
            interfaceC1910507ToLJII.wH0();
        }
        if (((PaidSceneState) transition.LIZJ).isDeliveryTipShow() && this.d.bl1().getValue().booleanValue()) {
            LJJI("debug mode on, doDelivery skip, while try set to UnDelivery");
            return;
        }
        LJJLL(Boolean.FALSE);
        LJIJI(transition);
        C07UX c07uxLJJJJ = LJJJJ();
        if (c07uxLJJJJ != null) {
            c07uxLJJJJ.uO0();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x004c  */
    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJJIIZI(boolean r4) {
        /*
            r3 = this;
            java.lang.String r0 = "reset!!!!"
            r3.LJJ(r0)
            X.07UW r0 = r3.LJJJJZ()
            if (r0 == 0) goto Le
            r0.mx0()
        Le:
            X.07UX r0 = r3.LJJJJ()
            if (r0 == 0) goto L17
            r0.release()
        L17:
            X.07Ue r1 = r3.LJJJJJL()
            if (r1 == 0) goto L24
            com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum r0 = r3.getSceneEnum()
            r1.c3(r0)
        L24:
            boolean r0 = r3.LJJJJZI()
            r2 = 0
            if (r0 == 0) goto L3b
            r3.w = r2
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r0 = r3.LJJJJI()
            if (r0 == 0) goto L36
            r0.disableVideoRender(r2)
        L36:
            java.lang.String r0 = "player set disableVideoRender false, cuz reset"
            r3.LJJ(r0)
        L3b:
            if (r4 == 0) goto L47
            com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState r0 = r3.pn0()
            boolean r0 = r0.isActive()
            if (r0 == 0) goto L4c
        L47:
            r3.LJLI()
            if (r4 == 0) goto L65
        L4c:
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r3.getDataCenter()
            X.07PA r1 = X.C07NN.LIZLLL(r0)
            java.lang.Class<X.07V3> r0 = X.C07V3.class
            X.069m r1 = r1.Kg(r0)
            X.07V3 r1 = (X.C07V3) r1
            if (r1 == 0) goto L65
            com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum r0 = r3.getSceneEnum()
            r1.T3(r0, r2)
        L65:
            r3.LJJLIIIJJIZ()
            r3.LJJZZI()
            r3.s = r2
            r3.o = r2
            r0 = 1
            r3.q = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene.LJJIIZI(boolean):void");
    }

    public boolean LJJLIIIIJ(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        C1750406mZ value = this.d.gl1().getValue();
        if (value != null && !value.LIZ) {
            return false;
        }
        if (this.d.fl1().getValue().booleanValue()) {
            LJJLL(Boolean.TRUE);
        }
        if (pn0().isTempWatchEnd()) {
            InterfaceC1910607Tp interfaceC1910607TpLJJJJIZL = LJJJJIZL();
            if (interfaceC1910607TpLJJJJIZL != null) {
                interfaceC1910607TpLJJJJIZL.rk0(MapsKt__MapsKt.emptyMap(), "paidlive_live_tryend_card", true, null);
            }
            return true;
        }
        if (!pn0().isDeliveryTipShow()) {
            return false;
        }
        C07UX c07uxLJJJJ = LJJJJ();
        if (c07uxLJJJJ != null) {
            c07uxLJJJJ.uO0();
        }
        IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_DELIVERY_BUTTON_CLICK, null, null, this.b.name(), getSceneEnum().name(), 6, null);
        return true;
    }

    public final void LJJLJ(boolean z) {
        ILivePlayerClient iLivePlayerClientLJJJJI;
        if (!pn0().hasFullRight() && !C1704906fE.LJI().LJFF(getDataCenter())) {
            boolean zIsTempWatchEnd = pn0().isTempWatchEnd();
            boolean zIsDeliveryTipShow = pn0().isDeliveryTipShow();
            if ((zIsDeliveryTipShow || zIsTempWatchEnd) && (iLivePlayerClientLJJJJI = LJJJJI()) != null && !iLivePlayerClientLJJJJI.isMute()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mute player !  tempWatchIsEnd : ");
                sb.append(zIsTempWatchEnd);
                sb.append(" , deliveryTipIsShow : ");
                sb.append(zIsDeliveryTipShow);
                LJJ(StringBuilderCache.release(sb));
                if (z) {
                    ILivePlayerClient iLivePlayerClientLJJJJI2 = LJJJJI();
                    if (iLivePlayerClientLJJJJI2 != null) {
                        iLivePlayerClientLJJJJI2.setPlayerVolume(0.0f);
                        return;
                    }
                    return;
                }
                ILivePlayerClient iLivePlayerClientLJJJJI3 = LJJJJI();
                if (iLivePlayerClientLJJJJI3 == null) {
                    return;
                }
                iLivePlayerClientLJJJJI3.mute("PaidRoomScene.tryMutePlayer");
            }
        }
    }

    public void LJJLL(Boolean bool) {
        C07UV c07uv;
        Long lValueOf;
        PaidLiveData paidLiveData;
        ITicketData ticketSession;
        PaidLiveData paidLiveData2;
        Long lNeedRefreshStream;
        if (LJJL()) {
            Room roomLJJJJLI = LJJJJLI();
            if (((roomLJJJJLI != null && (paidLiveData2 = roomLJJJJLI.paidLiveData) != null && (lNeedRefreshStream = paidLiveData2.needRefreshStream()) != null && lNeedRefreshStream.longValue() == 1) || C1912807Ul.LIZ.getValue().booleanValue()) && (c07uv = (C07UV) getAbility(C07UV.class)) != null) {
                Room roomLJJJJLI2 = LJJJJLI();
                if (roomLJJJJLI2 != null && (paidLiveData = roomLJJJJLI2.paidLiveData) != null && (ticketSession = paidLiveData.getTicketSession()) != null) {
                    lValueOf = Long.valueOf(ticketSession.getTicketId());
                } else {
                    lValueOf = null;
                }
                c07uv.Kz0(bool, lValueOf);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public void Ze(long j) {
        InterfaceC1876707Go interfaceC1876707GoLJIIJJI;
        InterfaceC1876707Go interfaceC1876707GoLJIIJJI2;
        SettingKey<Boolean> settingKey = VSSettingKeys.LIVE_VS_CAMERA_PAUSE_ROOM_TEMP;
        if (settingKey.getValue().booleanValue() && (interfaceC1876707GoLJIIJJI2 = C1756906nc.LJIIJJI()) != null && !interfaceC1876707GoLJIIJJI2.LIZ(getDataCenter())) {
            LJJ("LIVE_VS_CAMERA_PAUSE_ROOM_TEMP true,onSwitchCamera  return : currentInSubCamera false");
            return;
        }
        if (!settingKey.getValue().booleanValue() && (interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI()) != null && !interfaceC1876707GoLJIIJJI.LJIL(j, getDataCenter())) {
            LJJ("LIVE_VS_CAMERA_PAUSE_ROOM_TEMP false,onSwitchCamera  return : isPaidCamera false");
            return;
        }
        C07UW c07uwLJJJJZ = LJJJJZ();
        if (c07uwLJJJJZ != null) {
            c07uwLJJJJZ.mx0();
        }
        C07UR.LIZJ(this.g, new C1913907Uw());
    }

    public void LJII(boolean z) {
        PaidLiveData paidLiveData;
        Long lNeedRefreshStream;
        InterfaceC1910507To interfaceC1910507ToLJII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPlayerStopped stopped: ");
        sb.append(z);
        LJJ(StringBuilderCache.release(sb));
        this.x = false;
        if (z) {
            if (this.a.getPaidSceneViewEntry().isPreview() && this.d.el1().getValue().longValue() > 0 && !this.d.cl1().getValue().booleanValue() && (interfaceC1910507ToLJII = C1915807Vp.LJII(this)) != null) {
                interfaceC1910507ToLJII.CH0(System.currentTimeMillis() - this.d.el1().getValue().longValue(), MapsKt__MapsKt.emptyMap());
            }
            LJJLIIIJJIZ();
            Room roomLJJJJLI = LJJJJLI();
            if ((roomLJJJJLI != null && (paidLiveData = roomLJJJJLI.paidLiveData) != null && (lNeedRefreshStream = paidLiveData.needRefreshStream()) != null && lNeedRefreshStream.longValue() == 1) || C1912907Um.LIZ.getValue().booleanValue()) {
                return;
            }
            if (!pn0().isTempWatching() && !pn0().isTempWatchEnd()) {
                return;
            }
            C07U5 c07u5 = this.d;
            if (((Boolean) ((InterfaceC1162304Zu) c07u5.w.LIZ(c07u5, C07U5.y[17])).getValue()).booleanValue()) {
                LJJ("onPlayerStopped stopped, but cuz float window showing, not stop tempwatch");
                return;
            }
            C07UW c07uwLJJJJZ = LJJJJZ();
            if (c07uwLJJJJZ != null) {
                c07uwLJJJJZ.mx0();
            }
            C07UX c07uxLJJJJ = LJJJJ();
            if (c07uxLJJJJ == null) {
                return;
            }
            c07uxLJJJJ.Pv();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene
    public void LJIIZILJ(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        C07W5 c07w5;
        int i;
        Intrinsics.checkNotNullParameter(transition, "transition");
        if (this.d.bl1().getValue().booleanValue()) {
            LJJI("debug mode on, doServerTimeCountDownUpdate skip");
            return;
        }
        SIDE_EFFECT side_effect = transition.LIZLLL;
        if (side_effect instanceof C07W5) {
            c07w5 = (C07W5) side_effect;
            if (c07w5 != null) {
                Long lValueOf = Long.valueOf(c07w5.LIZIZ);
                if (lValueOf != null && pn0().isTempWatching()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("doServerTimeCountDownUpdate: newDuration:");
                    sb.append(lValueOf);
                    LJJ(StringBuilderCache.release(sb));
                    C07UW c07uwLJJJJZ = LJJJJZ();
                    if (c07uwLJJJJZ != null) {
                        c07uwLJJJJZ.nt(lValueOf.longValue());
                    }
                    if (lValueOf.longValue() > LJJJJJ()) {
                        C07UR.LIZJ(this.g, new C07V0());
                    }
                }
            }
            if (C04V0.LIZ == 0 && c07w5 != null && (i = c07w5.LIZJ) > 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("update reportInterval from ");
                sb2.append(LJJJIL());
                sb2.append(" to ");
                sb2.append(i);
                LJJ(StringBuilderCache.release(sb2));
                LJJLIIIJL(i);
                return;
            }
            return;
        }
        c07w5 = null;
        LJJ("doServerTimeCountDownUpdate null event, return");
        if (C04V0.LIZ == 0) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene
    public void LJIJ(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        Intrinsics.checkNotNullParameter(transition, "transition");
        if (((PaidSceneState) transition.LIZ).hasFullRight() && this.d.bl1().getValue().booleanValue()) {
            LJJI("debug mode on, skip doStartTempWatch when delivery");
            return;
        }
        if (getSceneEnum() == PaidSceneEnum.PAID_ROOM && C1704906fE.LJI().LIZ(getDataCenter())) {
            return;
        }
        if (((PaidSceneState) transition.LIZ).isTempWatchEnd()) {
            LJJIFFI(transition);
        }
        if (!this.d.isCleared()) {
            C07U5 c07u5 = this.d;
            ((InterfaceC1162304Zu) c07u5.f.LIZ(c07u5, C07U5.y[4])).setValue(Long.valueOf(System.currentTimeMillis()));
        }
        C07UW c07uwLJJJJZ = LJJJJZ();
        if (c07uwLJJJJZ != null) {
            c07uwLJJJJZ.RB(LJJIJL());
        }
        C07UX c07uxLJJJJ = LJJJJ();
        if (c07uxLJJJJ != null) {
            c07uxLJJJJ.BN0(LJJIJIL(), null);
        }
        C07UX c07uxLJJJJ2 = LJJJJ();
        if (c07uxLJJJJ2 != null) {
            c07uxLJJJJ2.Sp0();
        }
        C07V3 c07v3 = (C07V3) C07NN.LIZLLL(getDataCenter()).Kg(C07V3.class);
        if (c07v3 != null) {
            c07v3.T3(getSceneEnum(), true);
        }
        LJJJI();
        InterfaceC1910507To interfaceC1910507ToLJII = C1915807Vp.LJII(this);
        if (interfaceC1910507ToLJII != null) {
            interfaceC1910507ToLJII.wH0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene
    public void LJIJI(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        InterfaceC1912107Ue interfaceC1912107UeLJJJJJL;
        Intrinsics.checkNotNullParameter(transition, "transition");
        Integer numValueOf = null;
        if (((PaidSceneState) transition.LIZJ).hasBuyTicket() && this.d.bl1().getValue().booleanValue()) {
            C07UW c07uwLJJJJZ = LJJJJZ();
            if (c07uwLJJJJZ != null) {
                c07uwLJJJJZ.mx0();
            }
            LJJI("debug mode on, doStopTempWatch skip");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("doStopTempWatch: hasShowVipToast=");
            sb.append(this.r);
            sb.append(", viewRight=");
            IMainPaidLiveData iMainPaidLiveDataLJJJJLL = LJJJJLL();
            if (iMainPaidLiveDataLJJJJLL != null) {
                numValueOf = Integer.valueOf(iMainPaidLiveDataLJJJJLL.getViewRight());
            }
            sb.append(numValueOf);
            LJJ(StringBuilderCache.release(sb));
            LJJLIIIJLJLI();
            return;
        }
        C07UW c07uwLJJJJZ2 = LJJJJZ();
        if (c07uwLJJJJZ2 != null) {
            c07uwLJJJJZ2.mx0();
        }
        C07UX c07uxLJJJJ = LJJJJ();
        if (c07uxLJJJJ != null) {
            c07uxLJJJJ.Pv();
        }
        if (((PaidSceneState) transition.LIZJ).hasBuyTicket()) {
            LJJLIIIJ(transition);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("doStopTempWatch: hasShowVipToast=");
            sb2.append(this.r);
            sb2.append(", viewRight=");
            IMainPaidLiveData iMainPaidLiveDataLJJJJLL2 = LJJJJLL();
            if (iMainPaidLiveDataLJJJJLL2 != null) {
                numValueOf = Integer.valueOf(iMainPaidLiveDataLJJJJLL2.getViewRight());
            }
            sb2.append(numValueOf);
            LJJ(StringBuilderCache.release(sb2));
            LJJLIIIJLJLI();
        }
        if (this.a.getPaidSceneViewEntry().isPreview() && ((PaidSceneState) transition.LIZJ).hasFullRight() && (interfaceC1912107UeLJJJJJL = LJJJJJL()) != null && interfaceC1912107UeLJJJJJL.La(getSceneEnum())) {
            LJJ("preview fallback hide HideTempWatchEndView");
            LJJIFFI(transition);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0076  */
    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void LJIJJ(X.C909610ZfY<? extends com.bytedance.android.livesdk.vscore_api.paidlive.PaidSceneState, ? extends X.C07VM, ? extends X.C07W4> r9) {
        /*
            r8 = this;
            java.lang.String r0 = "transition"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "doTimeCountDownUpdate with context:"
            r1.append(r0)
            X.07U5 r0 = r8.d
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r8.LJJ(r0)
            X.07UW r0 = r8.LJJJJZ()
            if (r0 != 0) goto L21
            return
        L21:
            X.07U5 r0 = r8.d
            X.04Zt r0 = r0.hl1()
            java.lang.Object r1 = r0.getValue()
            kotlin.Triple r1 = (kotlin.Triple) r1
            java.lang.Object r0 = r1.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            r0.longValue()
            java.lang.Object r0 = r1.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            r0.longValue()
            java.lang.Object r0 = r1.getThird()
            java.lang.Number r0 = (java.lang.Number) r0
            long r6 = r0.longValue()
            kotlin.Lazy r0 = r8.v
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L76
            com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient r0 = r8.LJJJJI()
            r5 = 0
            if (r0 == 0) goto L76
            com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub r0 = r0.getEventHub()
            if (r0 == 0) goto L76
            androidx.lifecycle.MutableLiveData r0 = r0.getFirstFrame()
            if (r0 == 0) goto L76
            java.lang.Object r1 = r0.getValue()
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L77
        L76:
            r5 = 1
        L77:
            boolean r0 = r8.LJJIL()
            if (r0 == 0) goto La4
            int r0 = r8.LJJJIL()
            long r0 = (long) r0
            long r3 = r6 % r0
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L95
            if (r5 == 0) goto L95
            X.07UX r0 = r8.LJJJJ()
            if (r0 == 0) goto L95
            r0.mo()
        L95:
            int r0 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r0 > 0) goto La3
            X.07UR r1 = r8.g
            X.07V0 r0 = new X.07V0
            r0.<init>()
            X.C07UR.LIZJ(r1, r0)
        La3:
            return
        La4:
            X.07UW r0 = r8.LJJJJZ()
            if (r0 == 0) goto La3
            r0.mx0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.vscore_impl.paidlive.scene.PaidRoomScene.LJIJJ(X.0ZfY):void");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene
    public void LJJIFFI(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        Integer numValueOf;
        Room roomLJJJJLI;
        PaidLiveData paidLiveData;
        Long lNeedRefreshStream;
        Intrinsics.checkNotNullParameter(transition, "transition");
        InterfaceC1910507To interfaceC1910507ToLJII = C1915807Vp.LJII(this);
        if (interfaceC1910507ToLJII != null) {
            interfaceC1910507ToLJII.wH0();
        }
        if (!C1704906fE.LJI().LIZ(getDataCenter()) && this.d.fl1().getValue().booleanValue() && (roomLJJJJLI = LJJJJLI()) != null && (paidLiveData = roomLJJJJLI.paidLiveData) != null && (lNeedRefreshStream = paidLiveData.needRefreshStream()) != null && lNeedRefreshStream.longValue() == 1) {
            return;
        }
        InterfaceC1912107Ue interfaceC1912107UeLJJJJJL = LJJJJJL();
        if (interfaceC1912107UeLJJJJJL != null) {
            interfaceC1912107UeLJJJJJL.c3(getSceneEnum());
        }
        if (LJJJJZI() && this.w) {
            ILivePlayerClient iLivePlayerClientLJJJJI = LJJJJI();
            if (iLivePlayerClientLJJJJI != null) {
                iLivePlayerClientLJJJJI.disableVideoRender(false);
            }
            this.w = false;
            LJJ("player set disableVideoRender false, cuz tryShowDeliveryTip deliveryStatus = 1");
        }
        if (((PaidSceneState) transition.LIZJ).hasBuyTicket()) {
            LJJLIIIJ(transition);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onHideTempWatchEndView: hasShowVipToast=");
            sb.append(this.r);
            sb.append(", viewRight=");
            IMainPaidLiveData iMainPaidLiveDataLJJJJLL = LJJJJLL();
            if (iMainPaidLiveDataLJJJJLL != null) {
                numValueOf = Integer.valueOf(iMainPaidLiveDataLJJJJLL.getViewRight());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            LJJ(StringBuilderCache.release(sb));
            LJJLIIIJLJLI();
        }
        LJLI();
        InterfaceC1876707Go interfaceC1876707GoLJIIJJI = C1756906nc.LJIIJJI();
        if (interfaceC1876707GoLJIIJJI != null) {
            interfaceC1876707GoLJIIJJI.LJIILIIL(getDataCenter());
        }
    }

    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene, X.InterfaceC1910407Tn
    public void LJL(IRoom iRoom) {
        Boolean value;
        Object obj;
        IUserService iUserService;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        InterfaceC1913407Ur interfaceC1913407Ur;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> playing;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onRoomEnter, entry = ");
        sb.append(this.b);
        sb.append(", playing:");
        ILivePlayerClient iLivePlayerClientLJJJJI = LJJJJI();
        InterfaceC1485280oe3 interfaceC1485280oe3User2 = null;
        if (iLivePlayerClientLJJJJI != null && (eventHub = iLivePlayerClientLJJJJI.getEventHub()) != null && (playing = eventHub.getPlaying()) != null) {
            value = playing.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        LJJ(StringBuilderCache.release(sb));
        this.d.dl1().setValue(Boolean.TRUE);
        LJJJZ();
        LJJLIL();
        C07PL c07pl = (C07PL) getAbility(C07PL.class);
        if (c07pl != null) {
            c07pl.onEnter();
        }
        if (LJJL()) {
            IUserService iUserService2 = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService2 != null) {
                interfaceC1485280oe3User2 = iUserService2.user();
            }
            if (interfaceC1485280oe3User2 != null && (iUserService = (IUserService) ServiceManager.getService(IUserService.class)) != null && (interfaceC1485280oe3User = iUserService.user()) != null && interfaceC1485280oe3User.isLogin() && LJJJLL() && (interfaceC1913407Ur = (InterfaceC1913407Ur) getAbility(InterfaceC1913407Ur.class)) != null) {
                interfaceC1913407Ur.j71(new AObjectS13S0000000_3(12));
            }
            C929640aBr c929640aBr = C929640aBr.LIZIZ;
            Pair[] pairArr = new Pair[2];
            String str = "true";
            if (pn0().hasBuyTicket()) {
                obj = "true";
            } else {
                obj = "false";
            }
            pairArr[0] = TuplesKt.to("has_buy_ticket", obj);
            if (!pn0().hasFullRight()) {
                str = "false";
            }
            pairArr[1] = TuplesKt.to("has_delivery", str);
            IPaidLiveTraceMonitor.DefaultImpls.trace$default(c929640aBr, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_PLAYER_BIND, MapsKt__MapsKt.mutableMapOf(pairArr), null, this.b.name(), getSceneEnum().name(), 4, null);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.vscore_impl.paidlive.scene.BasePaidScene
    public void LJJIIJZLJL(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> firstFrame;
        int i;
        InterfaceC1910607Tp interfaceC1910607TpLJJJJIZL;
        C07UX c07uxLJJJJ;
        Intrinsics.checkNotNullParameter(transition, "transition");
        InterfaceC1910507To interfaceC1910507ToLJII = C1915807Vp.LJII(this);
        if (interfaceC1910507ToLJII != null) {
            interfaceC1910507ToLJII.wH0();
        }
        if (!this.o) {
            LJJ("start refreshShareTicketInfo in onShowTempWatchEndView");
            InterfaceC1913407Ur interfaceC1913407Ur = (InterfaceC1913407Ur) getAbility(InterfaceC1913407Ur.class);
            if (interfaceC1913407Ur != null) {
                interfaceC1913407Ur.V50(new ALambdaS834S0100000_3(this, 430));
            }
        }
        InterfaceC16034069l interfaceC16034069l = (InterfaceC16034069l) C07NN.LIZIZ(this.a).Kg(InterfaceC16034069l.class);
        if (interfaceC16034069l != null) {
            interfaceC16034069l.Ib(getSceneEnum(), this.y);
        }
        InterfaceC1912107Ue interfaceC1912107UeLJJJJJL = LJJJJJL();
        if (interfaceC1912107UeLJJJJJL != null) {
            C07PL c07pl = (C07PL) getAbility(C07PL.class);
            if (!((PaidSceneState) transition.LIZ).isDeliveryTipShow() && !(transition.LIZIZ instanceof C1914007Ux)) {
                i = 1;
            } else {
                i = 2;
            }
            if (c07pl != null) {
                c07pl.setUIInfo(LJJIJLIJ(i));
            }
            if (i == 2 && (c07uxLJJJJ = LJJJJ()) != null) {
                c07uxLJJJJ.BN0(LJJIJIL(), null);
            }
            interfaceC1912107UeLJJJJJL.R9(getSceneEnum(), c07pl, this.q);
            if (C1894507Nk.LIZ.getValue().booleanValue() && this.q && ((this.a.getPaidSceneViewEntry() == PaidSceneViewEntry.IN_ROOM || this.a.getPaidSceneViewEntry() == PaidSceneViewEntry.REPLAY_IN_ROOM) && !pn0().hasBuyTicket() && getSceneEnum() != PaidSceneEnum.SUBSCRIBE_ROOM && (interfaceC1910607TpLJJJJIZL = LJJJJIZL()) != null)) {
                interfaceC1910607TpLJJJJIZL.rk0(MapsKt__MapsKt.emptyMap(), "auto_open", true, null);
            }
            this.q = false;
        }
        if (LJJJJZI()) {
            LJJLIIIJLLLLLLLZ();
            ILivePlayerClient iLivePlayerClientLJJJJI = LJJJJI();
            if (iLivePlayerClientLJJJJI != null && (eventHub = iLivePlayerClientLJJJJI.getEventHub()) != null && (firstFrame = eventHub.getFirstFrame()) != null && Intrinsics.areEqual(firstFrame.getValue(), Boolean.FALSE)) {
                LJJ("skip set disableVideoRender true, cuz notifyTempWatchEnd before firstFrame");
            } else {
                ILivePlayerClient iLivePlayerClientLJJJJI2 = LJJJJI();
                if (iLivePlayerClientLJJJJI2 != null) {
                    iLivePlayerClientLJJJJI2.disableVideoRender(true);
                }
                if (!this.w) {
                    LJJ("player set disableVideoRender true, cuz notifyTempWatchEnd");
                }
                this.w = true;
            }
        }
        LJJLI();
        if (this.d.fl1().getValue().booleanValue()) {
            IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_MASK_VIEW_SHOW, null, null, this.b.name(), getSceneEnum().name(), 6, null);
        }
    }

    public C07UP LJJIJLIJ(int i) {
        boolean zX0;
        IMainPaidLiveData iMainPaidLiveDataLJJJJLL;
        TicketData ticketSession;
        SubscribeMemberMark subscribeMemberMark;
        boolean z;
        String strLJJIII;
        String str;
        String strLIZLLL;
        String strLJJIII2;
        TicketData ticketSession2;
        String strLJJIII3;
        C07OB roomContext = this.a.getPaidScopeDataProvider().getRoomContext();
        if (roomContext != null) {
            zX0 = roomContext.x0();
        } else {
            zX0 = false;
        }
        if ((this.b.isInRoom() || this.b == PaidSceneViewEntry.FEED_PREVIEW) && (iMainPaidLiveDataLJJJJLL = LJJJJLL()) != null && (ticketSession = iMainPaidLiveDataLJJJJLL.getTicketSession()) != null && (subscribeMemberMark = ticketSession.subscribeMemberMark) != null && subscribeMemberMark.subscribeMemberFree) {
            z = true;
        } else {
            z = false;
        }
        C07W3 value = this.d.jl1().getValue();
        C07UP c07up = new C07UP();
        c07up.LIZ = i;
        if (i != 1) {
            if (i == 2) {
                if (zX0) {
                    strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11a32d);
                } else {
                    strLJJIII3 = C1621630sBy.LJJIII(R.string.__res_0x7f11a33d);
                }
                c07up.LJ = strLJJIII3;
                c07up.LJFF = "";
                c07up.LJII = C1621630sBy.LJJIII(R.string.__res_0x7f11a345);
                c07up.LJIIIIZZ = true;
            }
        } else {
            c07up.LJ = C1621630sBy.LJJIII(R.string.__res_0x7f11a343);
            if (zX0) {
                if (z) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a328);
                } else {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a32b);
                }
            } else if (z) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a337);
            } else if (zX0 || !z) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a33a);
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a33a);
            }
            c07up.LJFF = strLJJIII;
            c07up.LJII = C1621630sBy.LJJIII(R.string.__res_0x7f11a33e);
        }
        IMainPaidLiveData iMainPaidLiveDataLJJJJLL2 = LJJJJLL();
        if (iMainPaidLiveDataLJJJJLL2 != null && (ticketSession2 = iMainPaidLiveDataLJJJJLL2.getTicketSession()) != null) {
            str = ticketSession2.title;
        } else {
            str = null;
        }
        c07up.LIZIZ = str;
        IMainPaidLiveData iMainPaidLiveDataLJJJJLL3 = LJJJJLL();
        if (iMainPaidLiveDataLJJJJLL3 != null) {
            iMainPaidLiveDataLJJJJLL3.getTicketSession();
        }
        if (value != null && value.LIZ() && (strLIZLLL = value.LIZLLL()) != null && strLIZLLL.length() > 0) {
            LJJ("config shareTicket Ui info");
            if (zX0) {
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a34d);
            } else {
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11a34e);
            }
            c07up.LJFF = strLJJIII2;
            c07up.LJIIIIZZ = false;
        }
        if (this.b.isPreview()) {
            c07up.LJIIIZ = new ALambdaS887S0100000_3(this, 933);
            Bundle bundle = new Bundle();
            bundle.putString("enter_method", "paidlive_window_tryend");
            c07up.LJIIJJI = new ALambdaS476S0200000_3(bundle, this, 133);
        }
        return c07up;
    }

    public final void LJJJ(boolean z) {
        float fCurPlayerVolume;
        Boolean boolValueOf;
        Boolean value;
        Integer numValueOf;
        boolean zAreEqual;
        String str;
        String str2;
        IRoomEventHub eventHub;
        MutableLiveData<Boolean> firstFrame;
        IRoomEventHub eventHub2;
        MutableLiveData<Boolean> firstFrame2;
        ILivePlayerClient iLivePlayerClientLJJJJL = LJJJJL();
        if (iLivePlayerClientLJJJJL == null) {
            iLivePlayerClientLJJJJL = LJJJJI();
        }
        Integer numValueOf2 = null;
        if (iLivePlayerClientLJJJJL != null) {
            boolValueOf = Boolean.valueOf(iLivePlayerClientLJJJJL.isMute());
            fCurPlayerVolume = iLivePlayerClientLJJJJL.curPlayerVolume();
        } else {
            fCurPlayerVolume = -1.0f;
            boolValueOf = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mute status check, first frame ");
        if (iLivePlayerClientLJJJJL != null && (eventHub2 = iLivePlayerClientLJJJJL.getEventHub()) != null && (firstFrame2 = eventHub2.getFirstFrame()) != null) {
            value = firstFrame2.getValue();
        } else {
            value = null;
        }
        sb.append(value);
        sb.append(", mask visibility ");
        sb.append(pn0().isTempWatchEnd());
        sb.append(", has ticket ");
        sb.append(pn0().hasBuyTicket());
        sb.append(", has full right ");
        sb.append(pn0().hasFullRight());
        sb.append(", mute status ");
        sb.append(boolValueOf);
        sb.append(", client volume ");
        sb.append(fCurPlayerVolume);
        sb.append(", preview client ");
        ILivePlayerClient iLivePlayerClientLJJJJL2 = LJJJJL();
        if (iLivePlayerClientLJJJJL2 != null) {
            numValueOf = Integer.valueOf(iLivePlayerClientLJJJJL2.hashCode());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", paid client ");
        ILivePlayerClient iLivePlayerClientLJJJJI = LJJJJI();
        if (iLivePlayerClientLJJJJI != null) {
            numValueOf2 = Integer.valueOf(iLivePlayerClientLJJJJI.hashCode());
        }
        sb.append(numValueOf2);
        LJJ(StringBuilderCache.release(sb));
        if (iLivePlayerClientLJJJJL != null && (eventHub = iLivePlayerClientLJJJJL.getEventHub()) != null && (firstFrame = eventHub.getFirstFrame()) != null) {
            zAreEqual = Intrinsics.areEqual(firstFrame.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if ((zAreEqual && pn0().isTempWatchEnd() && Intrinsics.areEqual(boolValueOf, Boolean.FALSE) && fCurPlayerVolume > 0.0f) || (pn0().hasFullRight() && (Intrinsics.areEqual(boolValueOf, Boolean.TRUE) || fCurPlayerVolume == 0.0f))) {
            Pair[] pairArr = new Pair[4];
            if (pn0().isTempWatchEnd()) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            pairArr[0] = TuplesKt.to("mask_view_visibility", str);
            pairArr[1] = TuplesKt.to("mask_type", "temp_end_mask");
            pairArr[2] = TuplesKt.to("player_mute_status", String.valueOf(boolValueOf));
            pairArr[3] = TuplesKt.to("player_volume", String.valueOf(fCurPlayerVolume));
            Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(pairArr);
            if (this.b.isPreview()) {
                if (LJJJJL() == null) {
                    str2 = "null";
                } else if (Intrinsics.areEqual(LJJJJL(), LJJJJI())) {
                    str2 = "same";
                } else {
                    str2 = "diff";
                }
                mapMutableMapOf.put("is_same_client", str2);
            }
            if (z) {
                IPaidLiveTraceMonitor.DefaultImpls.trace$default(C929640aBr.LIZIZ, IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_AUDIENCE_MUTE_STATUS_CHECK, mapMutableMapOf, null, this.b.name(), getSceneEnum().name(), 4, null);
                this.l = true;
                return;
            } else {
                Disposable disposable = this.p;
                if (disposable != null) {
                    disposable.dispose();
                }
                this.p = Observable.interval(10L, TimeUnit.SECONDS).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 934), 614));
                return;
            }
        }
        Disposable disposable2 = this.p;
        if (disposable2 != null) {
            disposable2.dispose();
        }
        this.p = Observable.interval(10L, TimeUnit.SECONDS).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 935), 614));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void LJJLIIIJ(C909610ZfY<? extends PaidSceneState, ? extends C07VM, ? extends C07W4> transition) {
        PaidLivePingV2Response paidLivePingV2Response;
        PaidLiveData paidLiveData;
        PaidLiveData paidLiveData2;
        Intrinsics.checkNotNullParameter(transition, "transition");
        if (LJJL()) {
            PaidLiveData paidLiveData3 = new PaidLiveData();
            int i = 0;
            int i2 = 9;
            if (((PaidSceneState) transition.LIZ).hasFullRight()) {
                IMainPaidLiveData iMainPaidLiveDataLJJJJLL = LJJJJLL();
                if (iMainPaidLiveDataLJJJJLL == null || iMainPaidLiveDataLJJJJLL.getViewRight() != 9) {
                    i2 = 1;
                }
                paidLiveData3.viewRight = i2;
                paidLiveData3.setDelivery(1);
                LJJZ();
                LJJ("refresh room paidInfo: full Right");
            } else {
                C07VM c07vm = (C07VM) transition.LIZIZ;
                if (c07vm instanceof C1912607Uj) {
                    paidLivePingV2Response = ((C1912607Uj) c07vm).LIZIZ;
                } else {
                    if (c07vm instanceof C1912507Ui) {
                        paidLivePingV2Response = ((C1912507Ui) c07vm).LIZIZ;
                    }
                    getDataCenter().lambda$put$1("paid_live_paid_info_update", Boolean.TRUE);
                }
                if (paidLivePingV2Response != null) {
                    if (paidLivePingV2Response.d == 9) {
                        i = 9;
                    } else if (paidLivePingV2Response.c != 0) {
                        i = 1;
                    }
                    paidLiveData3.viewRight = i;
                    paidLiveData3.setDelivery(paidLivePingV2Response.f);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("refreshDataToOutSide! delivery : ");
                    sb.append(paidLivePingV2Response.f);
                    sb.append(" , viewRight: ");
                    sb.append(i);
                    LJJ(StringBuilderCache.release(sb));
                }
                getDataCenter().lambda$put$1("paid_live_paid_info_update", Boolean.TRUE);
            }
            Room room = (Room) getDataCenter().get("data_room", (String) null);
            IMainPaidLiveData iMainPaidLiveData = (IMainPaidLiveData) paidLiveData3.castTo(IMainPaidLiveData.class);
            Room roomLJJJJLI = LJJJJLI();
            if (roomLJJJJLI != null && (paidLiveData2 = roomLJJJJLI.paidLiveData) != null) {
                paidLiveData2.viewRight = paidLiveData3.viewRight;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("refresh room paidInfo: viewRight: ");
                sb2.append(paidLiveData2.viewRight);
                sb2.append(" -> ");
                sb2.append(paidLiveData3.viewRight);
                LJJ(StringBuilderCache.release(sb2));
                IMainPaidLiveData iMainPaidLiveData2 = (IMainPaidLiveData) paidLiveData2.castToOrNull(IMainPaidLiveData.class);
                if (iMainPaidLiveData2 != null) {
                    iMainPaidLiveData2.setDelivery(iMainPaidLiveData.getDelivery());
                    iMainPaidLiveData2.setShowDeliveryTip(iMainPaidLiveData.mo329getShowDeliveryTip());
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("refresh room paidInfo: delivery ");
                    sb3.append(iMainPaidLiveData2.getDelivery());
                    sb3.append(" -> ");
                    sb3.append(iMainPaidLiveData.getDelivery());
                    LJJ(StringBuilderCache.release(sb3));
                }
            }
            if (room != null && (paidLiveData = room.paidLiveData) != null) {
                paidLiveData.viewRight = paidLiveData3.viewRight;
                IMainPaidLiveData iMainPaidLiveData3 = (IMainPaidLiveData) paidLiveData.castToOrNull(IMainPaidLiveData.class);
                if (iMainPaidLiveData3 != null) {
                    iMainPaidLiveData3.setDelivery(iMainPaidLiveData.getDelivery());
                    iMainPaidLiveData3.setShowDeliveryTip(iMainPaidLiveData.mo329getShowDeliveryTip());
                }
            }
            getDataCenter().lambda$put$1("paid_live_paid_info_update", Boolean.TRUE);
        }
    }
}
