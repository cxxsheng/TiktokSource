package kotlin.jvm.internal;

import X.C07L2;
import X.C07UJ;
import X.C07UU;
import X.C1621630sBy;
import X.C2513809mP;
import X.C2556109tE;
import X.C941030aUE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1916807Vz;
import X.InterfaceC1927007Zx;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.dialog.LiveTrialCountViewDialog;
import com.bytedance.android.live.broadcast.widget.LiveAnchorTrialServiceWidget;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.vscore_impl.component.tabs.popup.MultiTabBubbleManager;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.PrivilegeAuthenticationAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.authentication.SubscribeAuthenticationAbility;
import com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.common.PaidPlayerListenAbility;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.episode.Episode;
import com.bytedance.android.livesdkapi.depend.model.live.episode.EpisodeGroup;
import com.bytedance.android.livesdkapi.depend.model.live.episode.main.IMainEpisode;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.vs.MultiTab;
import com.bytedance.android.livesdkapi.paidlive.IPaidLiveTraceMonitor;
import com.bytedance.android.livesdkapi.roomplayer.IPaidLiveRefreshStreamListener;
import com.bytedance.android.livesdkapi.roomplayer.PaidLivePingV2Response;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* loaded from: classes34.dex */
public class ALambdaS109S0101000_3 extends Lambda implements Function1 {
    public final int $t;
    public int i1;
    public Object l0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S0101000_3(int i, PaidLivePingV2Response paidLivePingV2Response, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = paidLivePingV2Response;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS109S0101000_3 aLambdaS109S0101000_3, Object obj) {
        InterfaceC1927007Zx l = (InterfaceC1927007Zx) obj;
        Intrinsics.checkNotNullParameter(l, "l");
        l.LIZIZ(aLambdaS109S0101000_3.i1 / ((int) ((PaidPlayerListenAbility) aLambdaS109S0101000_3.l0).b));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS109S0101000_3 aLambdaS109S0101000_3, Object obj) {
        ((Function0) aLambdaS109S0101000_3.l0).invoke();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request ping error! type : ");
        sb.append(aLambdaS109S0101000_3.i1);
        sb.append(" , ");
        sb.append(((Throwable) obj).getMessage());
        ALogger.i("PaidReplayLogTag", StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS109S0101000_3 aLambdaS109S0101000_3, Object obj) {
        Throwable th = (Throwable) obj;
        InterfaceC1916807Vz interfaceC1916807Vz = ((PrivilegeAuthenticationAbility) aLambdaS109S0101000_3.l0).d;
        if (interfaceC1916807Vz != null) {
            Intrinsics.checkNotNull(th);
            interfaceC1916807Vz.onError(th);
        }
        PrivilegeAuthenticationAbility privilegeAuthenticationAbility = (PrivilegeAuthenticationAbility) aLambdaS109S0101000_3.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request ping error! type : ");
        sb.append(aLambdaS109S0101000_3.i1);
        sb.append(" , ");
        sb.append(th.getMessage());
        privilegeAuthenticationAbility.LIZIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS109S0101000_3 aLambdaS109S0101000_3, Object obj) {
        Throwable th = (Throwable) obj;
        InterfaceC1916807Vz interfaceC1916807Vz = ((SubscribeAuthenticationAbility) aLambdaS109S0101000_3.l0).d;
        if (interfaceC1916807Vz != null) {
            Intrinsics.checkNotNull(th);
            interfaceC1916807Vz.onError(th);
        }
        SubscribeAuthenticationAbility subscribeAuthenticationAbility = (SubscribeAuthenticationAbility) aLambdaS109S0101000_3.l0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request ping error! type : ");
        sb.append(aLambdaS109S0101000_3.i1);
        sb.append(" , ");
        sb.append(th.getMessage());
        subscribeAuthenticationAbility.LIZIZ(StringBuilderCache.release(sb));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS109S0101000_3 aLambdaS109S0101000_3, Object obj) {
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtBo1;
        InterfaceC1162204Zt<Room> room;
        Room value;
        RoomContext roomContext = ((LiveAnchorTrialServiceWidget) aLambdaS109S0101000_3.l0).getRoomContext();
        if (roomContext != null && (room = roomContext.getRoom()) != null && (value = room.getValue()) != null) {
            value.visibilityRange = aLambdaS109S0101000_3.i1;
        }
        RoomContext roomContext2 = ((LiveAnchorTrialServiceWidget) aLambdaS109S0101000_3.l0).getRoomContext();
        if (roomContext2 != null && (interfaceC1162204ZtBo1 = roomContext2.Bo1()) != null) {
            interfaceC1162204ZtBo1.setValue(Integer.valueOf(aLambdaS109S0101000_3.i1));
        }
        LiveTrialCountViewDialog liveTrialCountViewDialog = new LiveTrialCountViewDialog(((LiveAnchorTrialServiceWidget) aLambdaS109S0101000_3.l0).getContext());
        liveTrialCountViewDialog.setCanceledOnTouchOutside(false);
        liveTrialCountViewDialog.setCancelable(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(liveTrialCountViewDialog);
        ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f1191f5));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS109S0101000_3 aLambdaS109S0101000_3, Object obj) {
        if (((Boolean) obj).booleanValue()) {
            RxBus.LIZJ().LIZ(new C07L2(aLambdaS109S0101000_3.i1, (MultiTab.Bubble) aLambdaS109S0101000_3.l0));
            LinkedList<MultiTab.Bubble> linkedList = MultiTabBubbleManager.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(((MultiTab.Bubble) aLambdaS109S0101000_3.l0).getBubbleId());
            sb.append(" at tabid:");
            sb.append(((MultiTab.Bubble) aLambdaS109S0101000_3.l0).getShowTabId());
            sb.append(" centerPos:");
            sb.append(aLambdaS109S0101000_3.i1);
            sb.append(" try to show bubble send ShowMultiTabPopupEvent  after ");
            sb.append(((MultiTab.Bubble) aLambdaS109S0101000_3.l0).getDelay());
            sb.append(" second ");
            MultiTabBubbleManager.LIZIZ(StringBuilderCache.release(sb));
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS109S0101000_3 aLambdaS109S0101000_3, Object obj) {
        Throwable th = (Throwable) obj;
        ((C07UJ) aLambdaS109S0101000_3.l0).LJIIIIZZ(aLambdaS109S0101000_3.i1, th.getMessage());
        Iterator it = ((ArrayList) ((C07UJ) aLambdaS109S0101000_3.l0).c).iterator();
        while (it.hasNext()) {
            IPaidLiveRefreshStreamListener iPaidLiveRefreshStreamListener = (IPaidLiveRefreshStreamListener) it.next();
            iPaidLiveRefreshStreamListener.LIZ(aLambdaS109S0101000_3.i1, th.getMessage());
            C07UJ c07uj = (C07UJ) aLambdaS109S0101000_3.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("listener ");
            sb.append(iPaidLiveRefreshStreamListener);
            sb.append(" notify request camera info fail");
            c07uj.LIZ(IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_REFRESH_REQUEST_FAIL, StringBuilderCache.release(sb), null);
        }
        C07UJ c07uj2 = (C07UJ) aLambdaS109S0101000_3.l0;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("requestFullRightStream: request camera infos fail, reason ");
        sb2.append(th.getMessage());
        c07uj2.LIZ(null, StringBuilderCache.release(sb2), null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS109S0101000_3 aLambdaS109S0101000_3, Object obj) {
        StreamUrl streamUrl;
        Long keepAliveTime;
        PaidLiveData paidLiveData;
        C941030aUE c941030aUE = (C941030aUE) obj;
        Room room = (Room) c941030aUE.data;
        if (room != null && (streamUrl = room.getStreamUrl()) != null) {
            C07UJ c07uj = (C07UJ) aLambdaS109S0101000_3.l0;
            int i = aLambdaS109S0101000_3.i1;
            c07uj.getClass();
            streamUrl.validatePullUrl();
            if (streamUrl.hasLiveCoreSDKData()) {
                streamUrl.validateMultiPullData();
            }
            c07uj.LJFF((Room) c941030aUE.data, null, i);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("requestFullRightStream: request stream url success, keepalivetime ");
            Room room2 = (Room) c941030aUE.data;
            if (room2 != null && (paidLiveData = room2.paidLiveData) != null) {
                keepAliveTime = paidLiveData.getKeepAliveTime();
            } else {
                keepAliveTime = null;
            }
            sb.append(keepAliveTime);
            sb.append(", isPreview=");
            sb.append(c07uj instanceof C07UU);
            c07uj.LIZ(IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_REFRESH_REQUEST_SUCCESS, StringBuilderCache.release(sb), null);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS109S0101000_3 aLambdaS109S0101000_3, Object obj) {
        Map<Integer, C2556109tE> privilegeInfo;
        C2556109tE c2556109tE;
        C2513809mP c2513809mP;
        Map<Integer, C2556109tE> privilegeInfo2;
        C2556109tE c2556109tE2;
        C2513809mP c2513809mP2;
        List episodeGroup = (List) obj;
        Intrinsics.checkNotNullParameter(episodeGroup, "episodeGroup");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(episodeGroup, 10));
        Iterator it = episodeGroup.iterator();
        while (it.hasNext()) {
            List<Episode> listEmptyList = ((EpisodeGroup) it.next()).episodes;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList.add(listEmptyList);
        }
        List listFlatten = CollectionsKt__IterablesKt.flatten(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listFlatten) {
            IMainEpisode iMainEpisode = (IMainEpisode) ((FlexModelBase) obj2).castToOrNull(IMainEpisode.class);
            if (iMainEpisode != null && iMainEpisode.isPrivilegeClarity()) {
                arrayList2.add(obj2);
            }
        }
        int i = aLambdaS109S0101000_3.i1;
        PaidLivePingV2Response paidLivePingV2Response = (PaidLivePingV2Response) aLambdaS109S0101000_3.l0;
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            FlexModelBase flexModelBase = (FlexModelBase) it2.next();
            IMainEpisode iMainEpisode2 = (IMainEpisode) flexModelBase.castToOrNull(IMainEpisode.class);
            if (iMainEpisode2 != null && (privilegeInfo2 = iMainEpisode2.getPrivilegeInfo()) != null && (c2556109tE2 = privilegeInfo2.get(4)) != null && (c2513809mP2 = c2556109tE2.d) != null) {
                c2513809mP2.b = i;
            }
            IMainEpisode iMainEpisode3 = (IMainEpisode) flexModelBase.castToOrNull(IMainEpisode.class);
            if (iMainEpisode3 != null && (privilegeInfo = iMainEpisode3.getPrivilegeInfo()) != null && (c2556109tE = privilegeInfo.get(4)) != null && (c2513809mP = c2556109tE.d) != null) {
                c2513809mP.c = paidLivePingV2Response.f;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS109S0101000_3 aLambdaS109S0101000_3, Object obj) {
        Map<Integer, C2556109tE> privilegeInfo;
        C2556109tE c2556109tE;
        C2513809mP c2513809mP;
        Map<Integer, C2556109tE> privilegeInfo2;
        C2556109tE c2556109tE2;
        C2513809mP c2513809mP2;
        List episodeGroup = (List) obj;
        Intrinsics.checkNotNullParameter(episodeGroup, "episodeGroup");
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(episodeGroup, 10));
        Iterator it = episodeGroup.iterator();
        while (it.hasNext()) {
            List<Episode> listEmptyList = ((EpisodeGroup) it.next()).episodes;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt__CollectionsKt.emptyList();
            }
            arrayList.add(listEmptyList);
        }
        List listFlatten = CollectionsKt__IterablesKt.flatten(arrayList);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : listFlatten) {
            IMainEpisode iMainEpisode = (IMainEpisode) ((FlexModelBase) obj2).castToOrNull(IMainEpisode.class);
            if (iMainEpisode != null && iMainEpisode.isPrivilegeClarity()) {
                arrayList2.add(obj2);
            }
        }
        int i = aLambdaS109S0101000_3.i1;
        PaidLivePingV2Response paidLivePingV2Response = (PaidLivePingV2Response) aLambdaS109S0101000_3.l0;
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            FlexModelBase flexModelBase = (FlexModelBase) it2.next();
            IMainEpisode iMainEpisode2 = (IMainEpisode) flexModelBase.castToOrNull(IMainEpisode.class);
            if (iMainEpisode2 != null && (privilegeInfo2 = iMainEpisode2.getPrivilegeInfo()) != null && (c2556109tE2 = privilegeInfo2.get(4)) != null && (c2513809mP2 = c2556109tE2.d) != null) {
                c2513809mP2.b = i;
            }
            IMainEpisode iMainEpisode3 = (IMainEpisode) flexModelBase.castToOrNull(IMainEpisode.class);
            if (iMainEpisode3 != null && (privilegeInfo = iMainEpisode3.getPrivilegeInfo()) != null && (c2556109tE = privilegeInfo.get(4)) != null && (c2513809mP = c2556109tE.d) != null) {
                c2513809mP.c = paidLivePingV2Response.f;
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS109S0101000_3 aLambdaS109S0101000_3, Object obj) {
        Throwable th = (Throwable) obj;
        ((C07UJ) aLambdaS109S0101000_3.l0).LJIIIIZZ(aLambdaS109S0101000_3.i1, th.getMessage());
        Iterator it = ((ArrayList) ((C07UJ) aLambdaS109S0101000_3.l0).c).iterator();
        while (it.hasNext()) {
            IPaidLiveRefreshStreamListener iPaidLiveRefreshStreamListener = (IPaidLiveRefreshStreamListener) it.next();
            iPaidLiveRefreshStreamListener.LIZ(aLambdaS109S0101000_3.i1, th.getMessage());
            C07UJ c07uj = (C07UJ) aLambdaS109S0101000_3.l0;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("listener ");
            sb.append(iPaidLiveRefreshStreamListener);
            sb.append(" notify request room stream url fail, reason ");
            sb.append(th.getMessage());
            c07uj.LIZ(IPaidLiveTraceMonitor.SERVICE.PAIDLIVE_REFRESH_REQUEST_FAIL, StringBuilderCache.release(sb), null);
        }
        C07UJ c07uj2 = (C07UJ) aLambdaS109S0101000_3.l0;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("requestFullRightStream: request stream url fail, reason ");
        sb2.append(th.getMessage());
        sb2.append(", isPreview=");
        sb2.append(((C07UJ) aLambdaS109S0101000_3.l0) instanceof C07UU);
        c07uj2.LIZ(null, StringBuilderCache.release(sb2), null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$6(kotlin.jvm.internal.ALambdaS109S0101000_3 r12, java.lang.Object r13) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS109S0101000_3.invoke$6(kotlin.jvm.internal.ALambdaS109S0101000_3, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S0101000_3(LiveAnchorTrialServiceWidget liveAnchorTrialServiceWidget, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = liveAnchorTrialServiceWidget;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S0101000_3(SubscribeAuthenticationAbility subscribeAuthenticationAbility, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = subscribeAuthenticationAbility;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S0101000_3(PrivilegeAuthenticationAbility privilegeAuthenticationAbility, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = privilegeAuthenticationAbility;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S0101000_3(C07UJ c07uj, int i, int i2) {
        super(1);
        this.$t = i2;
        this.l0 = c07uj;
        this.i1 = i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS109S0101000_3(int i, int i2, Function0<Unit> function0) {
        super(1);
        this.$t = function0;
        this.i1 = i;
        this.l0 = i2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S0101000_3(int i, C07UJ c07uj, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = c07uj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S0101000_3(int i, MultiTab.Bubble bubble, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = bubble;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS109S0101000_3(int i, PaidPlayerListenAbility paidPlayerListenAbility, int i2) {
        super(1);
        this.$t = i2;
        this.i1 = i;
        this.l0 = paidPlayerListenAbility;
    }
}
