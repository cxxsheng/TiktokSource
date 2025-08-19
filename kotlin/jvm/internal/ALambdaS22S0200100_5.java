package kotlin.jvm.internal;

import X.AbstractC311190C1q;
import X.C04YE;
import X.C0AZ5;
import X.C0AZ6;
import X.C0CB7;
import X.C0PRG;
import X.C12M5;
import X.C1621630sBy;
import X.C269830Ab4;
import X.C269880Ab9;
import X.C270760AcZ;
import X.C271280AdP;
import X.C313670CBe;
import X.C651350PZy;
import X.C652320PbX;
import X.C652510Pbq;
import X.C652520Pbr;
import X.C652710PcA;
import X.C653580PdZ;
import X.C951570alE;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162304Zu;
import X.InterfaceC1591810rPs;
import X.InterfaceC270380Abx;
import X.InterfaceC655010Pfs;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.ktv.common.karaokestation.viewmodel.CommonOrderSongViewModel;
import com.bytedance.android.live.ktv.common.model.api.GroupInfo;
import com.bytedance.android.live.ktv.common.model.api.GroupInfoResponse;
import com.bytedance.android.live.ktv.common.model.api.PromptsResult;
import com.bytedance.android.live.liveinteract.api.fulllink.LinkMonitorData;
import com.bytedance.android.live.liveinteract.api.fulllink.TalkRoomBusinessFullLinkMonitor;
import com.bytedance.android.live.liveinteract.plantform.model.PersonalKaraokeMediaInfo;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex;
import com.bytedance.android.live.liveinteract.voicechat.emoji.panel.InteractEmojiPanelPresenter;
import com.bytedance.android.live.soloktv.model.GetPersonalKaraokeMediaInfoResponse;
import com.bytedance.android.live.soloktv.model.PracticeSongModel;
import com.bytedance.android.live.soloktv.model.StartPersonalSingResponse;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvcomponent.KtvComponentOrderSongDataContext;
import com.bytedance.android.livesdk.ktvimpl.ktvcomponent.core.strategey.KtvComponentSingleBroadcastStrategy;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.viewmodel.KtvGroupViewModel;
import com.bytedance.android.livesdk.message.model.KtvMusic;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.model.live.linker.LinkmicMediaParam;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes51.dex */
public class ALambdaS22S0200100_5 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS22S0200100_5) kotlin.jvm.internal.ALambdaS22S0200100_5.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS22S0200100_5) kotlin.jvm.internal.ALambdaS22S0200100_5.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS22S0200100_5, kotlin.jvm.internal.Lambda] */
    public ALambdaS22S0200100_5(long j, long j2, PracticeSongModel practiceSongModel, Function3<? super String, ? super Integer, ? super String, Unit> function3) {
        long j3;
        Object obj;
        lambda.$t = function3;
        lambda.j2 = j3;
        lambda.l1 = obj;
        lambda.l0 = practiceSongModel;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S0200100_5(long j, MusicPanel musicPanel, C652320PbX c652320PbX, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l0 = musicPanel;
        this.l1 = c652320PbX;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S0200100_5(KtvComponentSingleBroadcastStrategy ktvComponentSingleBroadcastStrategy, long j, KtvMusic ktvMusic, int i) {
        super(1);
        this.$t = i;
        this.l1 = ktvComponentSingleBroadcastStrategy;
        this.j2 = j;
        this.l0 = ktvMusic;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS22S0200100_5 aLambdaS22S0200100_5, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((CommonOrderSongViewModel) aLambdaS22S0200100_5.l1).a.LJFF(false, it, (C271280AdP) aLambdaS22S0200100_5.l0, aLambdaS22S0200100_5.j2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS22S0200100_5 aLambdaS22S0200100_5, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        ((AbstractC311190C1q) aLambdaS22S0200100_5.l1).e = false;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long emojiId = ((ITalkRoomDynamicEmojiFlex) aLambdaS22S0200100_5.l0).getEmojiId();
        int emojiType = ((ITalkRoomDynamicEmojiFlex) aLambdaS22S0200100_5.l0).getEmojiType();
        long j = aLambdaS22S0200100_5.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLJJLL(emojiType, emojiId, j, th);
        C0AZ5 viewInterface = ((AbstractC311190C1q) aLambdaS22S0200100_5.l1).getViewInterface();
        if (viewInterface != null) {
            Intrinsics.checkNotNull(th);
            viewInterface.onSendDynamicEmojiFailure(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS22S0200100_5 aLambdaS22S0200100_5, Object obj) throws JSONException {
        Throwable th = (Throwable) obj;
        ((InteractEmojiPanelPresenter) aLambdaS22S0200100_5.l1).b = false;
        TalkRoomBusinessFullLinkMonitor talkRoomBusinessFullLinkMonitor = TalkRoomBusinessFullLinkMonitor.LIZ;
        long emojiId = ((ITalkRoomDynamicEmojiFlex) aLambdaS22S0200100_5.l0).getEmojiId();
        int emojiType = ((ITalkRoomDynamicEmojiFlex) aLambdaS22S0200100_5.l0).getEmojiType();
        long j = aLambdaS22S0200100_5.j2;
        talkRoomBusinessFullLinkMonitor.getClass();
        TalkRoomBusinessFullLinkMonitor.LJLJJLL(emojiType, emojiId, j, th);
        C0CB7.LJLJI(th, true);
        C0AZ6 viewInterface = ((InteractEmojiPanelPresenter) aLambdaS22S0200100_5.l1).getViewInterface();
        if (viewInterface != null) {
            Intrinsics.checkNotNull(th);
            viewInterface.onSendInteractEmojiFailed(th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS22S0200100_5 aLambdaS22S0200100_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvComponentSingleBroadcastStrategy: add_song_cancel_prepare_apply, success, ");
        sb.append(c12m5.logId);
        ALogger.w("KtvComponent_MergeMode", StringBuilderCache.release(sb));
        C04YE c04ye = (C04YE) aLambdaS22S0200100_5.l0;
        if (c04ye != null) {
            c04ye.accept(Boolean.TRUE);
        }
        ((KtvComponentSingleBroadcastStrategy) aLambdaS22S0200100_5.l1).c = false;
        C0PRG.LIZIZ.LJIIJ(LinkMonitorData.ApiCancelAddSongPrepareApply, System.currentTimeMillis() - aLambdaS22S0200100_5.j2, c12m5.logId, new JSONObject());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS22S0200100_5 aLambdaS22S0200100_5, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvComponentSingleBroadcastStrategy: add_song_cancel_prepare_apply, failure, logId=");
        sb.append(C269830Ab4.LIZJ(th));
        ALogger.w("KtvComponent_MergeMode", StringBuilderCache.release(sb));
        ExceptionUtils.handleException(((KtvComponentSingleBroadcastStrategy) aLambdaS22S0200100_5.l1).a.getContext(), th);
        C04YE c04ye = (C04YE) aLambdaS22S0200100_5.l0;
        if (c04ye != null) {
            c04ye.accept(Boolean.FALSE);
        }
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiCancelAddSongPrepareApply, System.currentTimeMillis() - aLambdaS22S0200100_5.j2, th, new JSONObject());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS22S0200100_5 aLambdaS22S0200100_5, Object obj) {
        Integer searchIndex;
        String strLIZLLL = C270760AcZ.LIZLLL();
        String strLIZJ = C270760AcZ.LIZJ();
        long j = aLambdaS22S0200100_5.j2;
        String strLJI = C270760AcZ.LJI();
        String fromRequestType = ((MusicPanel) aLambdaS22S0200100_5.l1).getFromRequestType();
        if (Intrinsics.areEqual(((MusicPanel) aLambdaS22S0200100_5.l1).getFromRequestType(), "search")) {
            searchIndex = ((MusicPanel) aLambdaS22S0200100_5.l1).getSearchIndex();
        } else {
            searchIndex = null;
        }
        C651350PZy.LIZ(j, searchIndex, strLIZLLL, strLIZJ, "open", strLJI, fromRequestType, ((MusicPanel) aLambdaS22S0200100_5.l1).getSearchId(), ((MusicPanel) aLambdaS22S0200100_5.l1).getSearchRequestId());
        ((InterfaceC270380Abx) aLambdaS22S0200100_5.l0).LIZ(true);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS22S0200100_5 aLambdaS22S0200100_5, Object obj) {
        Integer searchIndex;
        String strLIZLLL = C270760AcZ.LIZLLL();
        String strLIZJ = C270760AcZ.LIZJ();
        long j = aLambdaS22S0200100_5.j2;
        String strLJI = C270760AcZ.LJI();
        String fromRequestType = ((MusicPanel) aLambdaS22S0200100_5.l1).getFromRequestType();
        if (Intrinsics.areEqual(((MusicPanel) aLambdaS22S0200100_5.l1).getFromRequestType(), "search")) {
            searchIndex = ((MusicPanel) aLambdaS22S0200100_5.l1).getSearchIndex();
        } else {
            searchIndex = null;
        }
        C651350PZy.LIZ(j, searchIndex, strLIZLLL, strLIZJ, "close", strLJI, fromRequestType, ((MusicPanel) aLambdaS22S0200100_5.l1).getSearchId(), ((MusicPanel) aLambdaS22S0200100_5.l1).getSearchRequestId());
        ((InterfaceC270380Abx) aLambdaS22S0200100_5.l0).LIZ(false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS22S0200100_5 aLambdaS22S0200100_5, Object obj) {
        String liveCoreExtInfo;
        PersonalKaraokeMediaInfo personalKaraokeMediaInfo;
        C12M5 c12m5 = (C12M5) obj;
        C652520Pbr.LIZ.LJIIJ(LinkMonitorData.ApiSoloKtvGetPersonalKaraokeMediaInfo, System.currentTimeMillis() - aLambdaS22S0200100_5.j2, c12m5.logId, new JSONObject());
        PracticeSongModel practiceSongModel = (PracticeSongModel) aLambdaS22S0200100_5.l1;
        LinkmicMediaParam linkmicMediaParam = ((GetPersonalKaraokeMediaInfoResponse) c12m5.LIZJ).getLinkmicMediaParam();
        if (linkmicMediaParam != null && (personalKaraokeMediaInfo = linkmicMediaParam.getPersonalKaraokeMediaInfo()) != null) {
            liveCoreExtInfo = personalKaraokeMediaInfo.getLiveCoreExtInfo();
        } else {
            liveCoreExtInfo = null;
        }
        practiceSongModel.LIZLLL = liveCoreExtInfo;
        C653580PdZ.G.getClass();
        C653580PdZ c653580PdZLIZ = C652510Pbq.LIZ();
        String str = ((PracticeSongModel) aLambdaS22S0200100_5.l1).LIZLLL;
        c653580PdZLIZ.o = str;
        ((Function3) aLambdaS22S0200100_5.l0).invoke(str, 0, null);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS22S0200100_5 aLambdaS22S0200100_5, Object obj) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtUa;
        C12M5 c12m5 = (C12M5) obj;
        C652520Pbr c652520Pbr = C652520Pbr.LIZ;
        c652520Pbr.LJIIJ(LinkMonitorData.ApiSoloKtvOrderSong, System.currentTimeMillis() - aLambdaS22S0200100_5.j2, c12m5.logId, new JSONObject());
        c652520Pbr.LIZLLL((MusicPanel) aLambdaS22S0200100_5.l0, "choose_api_success", null);
        InterfaceC1591810rPs interfaceC1591810rPsLJ = C313670CBe.LJ();
        if (interfaceC1591810rPsLJ != null && (interfaceC1162204ZtUa = interfaceC1591810rPsLJ.Ua()) != null && !interfaceC1162204ZtUa.getValue().booleanValue()) {
            ToastUtil.centerToast(((PromptsResult) c12m5.LIZJ).getPromptWithEarphone());
        } else {
            ToastUtil.centerToast(((PromptsResult) c12m5.LIZJ).getPrompt());
        }
        ((C652320PbX) aLambdaS22S0200100_5.l1).LJII((MusicPanel) aLambdaS22S0200100_5.l0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS22S0200100_5 aLambdaS22S0200100_5, Object obj) {
        Throwable th = (Throwable) obj;
        C652520Pbr c652520Pbr = C652520Pbr.LIZ;
        c652520Pbr.LJI(LinkMonitorData.ApiSoloKtvOrderSong, System.currentTimeMillis() - aLambdaS22S0200100_5.j2, th, new JSONObject());
        c652520Pbr.LIZLLL((MusicPanel) aLambdaS22S0200100_5.l0, "choose_api_fail", null);
        ((C652320PbX) aLambdaS22S0200100_5.l1).LJI((MusicPanel) aLambdaS22S0200100_5.l0);
        if (th instanceof ApiServerException) {
            ToastUtil.centerToast(((ApiServerException) th).getPrompt());
        } else {
            ExceptionUtils.handleException(C1621630sBy.LJI(), th);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS22S0200100_5 aLambdaS22S0200100_5, Object obj) {
        Throwable th = (Throwable) obj;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KtvComponentSingleBroadcastStrategy: add_song_prepare_apply, failure, logId=");
        sb.append(C269830Ab4.LIZJ(th));
        ALogger.w("KtvComponent_MergeMode", StringBuilderCache.release(sb));
        ExceptionUtils.handleException(((KtvComponentSingleBroadcastStrategy) aLambdaS22S0200100_5.l1).a.getContext(), th);
        C0PRG.LIZIZ.LJI(LinkMonitorData.ApiAddSongPrepareApply, System.currentTimeMillis() - aLambdaS22S0200100_5.j2, th, new JSONObject());
        KtvMusic ktvMusic = (KtvMusic) aLambdaS22S0200100_5.l0;
        if (ktvMusic != null) {
            KtvComponentOrderSongDataContext.f.getClass();
            InterfaceC655010Pfs interfaceC655010PfsLIZ = KtvComponentOrderSongDataContext.Companion.LIZ();
            if (interfaceC655010PfsLIZ != null) {
                interfaceC655010PfsLIZ.yY0(new MusicPanel(ktvMusic, 0, null, false, null, null, null, 536870910), false, null);
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS22S0200100_5 aLambdaS22S0200100_5, Object obj) {
        boolean z;
        GroupInfo groupInfo;
        List<GroupInfo> groupInfoList;
        List<GroupInfo> groupInfoList2;
        C12M5 c12m5 = (C12M5) obj;
        GroupInfoResponse groupInfoResponse = (GroupInfoResponse) c12m5.LIZJ;
        if (groupInfoResponse != null && (groupInfoList2 = groupInfoResponse.getGroupInfoList()) != null && !groupInfoList2.isEmpty()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            String strLIZIZ = C269880Ab9.LIZIZ();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("groupInfoList is null");
            sb.append(", invoke class :");
            sb.append(KtvGroupViewModel.class.getSimpleName());
            ALogger.i(strLIZIZ, StringBuilderCache.release(sb));
        } else {
            KtvGroupViewModel ktvGroupViewModel = (KtvGroupViewModel) aLambdaS22S0200100_5.l1;
            GroupInfoResponse groupInfoResponse2 = (GroupInfoResponse) c12m5.LIZJ;
            if (groupInfoResponse2 != null && (groupInfoList = groupInfoResponse2.getGroupInfoList()) != null) {
                groupInfo = groupInfoList.get(0);
            } else {
                groupInfo = null;
            }
            ktvGroupViewModel.h = groupInfo;
            Function1 function1 = (Function1) aLambdaS22S0200100_5.l0;
            if (function1 != null) {
                function1.invoke(((KtvGroupViewModel) aLambdaS22S0200100_5.l1).h);
            }
            String strLIZIZ2 = C269880Ab9.LIZIZ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("getGroupInfo success");
            sb2.append(", invoke class :");
            sb2.append(KtvGroupViewModel.class.getSimpleName());
            ALogger.i(strLIZIZ2, StringBuilderCache.release(sb2));
            C0PRG.LIZIZ.LJIIJ(LinkMonitorData.ApiGetGroupInfo, System.currentTimeMillis() - aLambdaS22S0200100_5.j2, c12m5.logId, new JSONObject());
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS22S0200100_5 aLambdaS22S0200100_5, Object obj) {
        C12M5 c12m5 = (C12M5) obj;
        C652520Pbr.LIZ.LJIIJ(LinkMonitorData.ApiSoloKtvPersonalKaraokeStart, System.currentTimeMillis() - aLambdaS22S0200100_5.j2, c12m5.logId, new JSONObject());
        ((PracticeSongModel) aLambdaS22S0200100_5.l1).LIZIZ = Long.valueOf(((StartPersonalSingResponse) c12m5.LIZJ).getKaraokeId());
        C653580PdZ.G.getClass();
        C652510Pbq.LIZ().p = Long.valueOf(((StartPersonalSingResponse) c12m5.LIZJ).getKaraokeId());
        C652710PcA.LJJJJI();
        C653580PdZ c653580PdZLIZ = C652510Pbq.LIZ();
        C951570alE c951570alE = c653580PdZLIZ.c;
        KProperty<?>[] kPropertyArr = C653580PdZ.H;
        InterfaceC1162304Zu interfaceC1162304Zu = (InterfaceC1162304Zu) c951570alE.LIZ(c653580PdZLIZ, kPropertyArr[0]);
        if (interfaceC1162304Zu == null || !((Boolean) interfaceC1162304Zu.getValue()).booleanValue()) {
            C653580PdZ c653580PdZLIZ2 = C652510Pbq.LIZ();
            InterfaceC1162304Zu interfaceC1162304Zu2 = (InterfaceC1162304Zu) c653580PdZLIZ2.c.LIZ(c653580PdZLIZ2, kPropertyArr[0]);
            if (interfaceC1162304Zu2 != null) {
                interfaceC1162304Zu2.setValue(Boolean.TRUE);
            }
        }
        Function0 function0 = (Function0) aLambdaS22S0200100_5.l0;
        if (function0 != null) {
            function0.invoke();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S0200100_5(InteractEmojiPanelPresenter interactEmojiPanelPresenter, ITalkRoomDynamicEmojiFlex iTalkRoomDynamicEmojiFlex, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = interactEmojiPanelPresenter;
        this.l0 = iTalkRoomDynamicEmojiFlex;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S0200100_5(AbstractC311190C1q abstractC311190C1q, ITalkRoomDynamicEmojiFlex iTalkRoomDynamicEmojiFlex, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = abstractC311190C1q;
        this.l0 = iTalkRoomDynamicEmojiFlex;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S0200100_5(CommonOrderSongViewModel commonOrderSongViewModel, C271280AdP c271280AdP, long j, int i) {
        super(1);
        this.$t = i;
        this.l1 = commonOrderSongViewModel;
        this.l0 = c271280AdP;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS22S0200100_5) (LINE:67436544) kotlin.jvm.internal.ALambdaS22S0200100_5.$t int, block:B:2:0x0000 */
    public ALambdaS22S0200100_5(KtvGroupViewModel ktvGroupViewModel, KtvGroupViewModel ktvGroupViewModel2, Function1<? super GroupInfo, Unit> function1, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l1 = ktvGroupViewModel;
        this.l0 = ktvGroupViewModel2;
        this.j2 = function1;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS22S0200100_5) (LINE:67502080) kotlin.jvm.internal.ALambdaS22S0200100_5.$t int, block:B:2:0x0000 */
    public ALambdaS22S0200100_5(KtvComponentSingleBroadcastStrategy ktvComponentSingleBroadcastStrategy, KtvComponentSingleBroadcastStrategy ktvComponentSingleBroadcastStrategy2, C04YE<Boolean> c04ye, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l1 = ktvComponentSingleBroadcastStrategy;
        this.l0 = ktvComponentSingleBroadcastStrategy2;
        this.j2 = c04ye;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS22S0200100_5) (LINE:67567616) kotlin.jvm.internal.ALambdaS22S0200100_5.$t int, block:B:2:0x0000 */
    public ALambdaS22S0200100_5(C04YE c04ye, C04YE<Boolean> c04ye2, KtvComponentSingleBroadcastStrategy ktvComponentSingleBroadcastStrategy, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = c04ye;
        this.l1 = c04ye2;
        this.j2 = ktvComponentSingleBroadcastStrategy;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 3, insn: 0x0003: IPUT (r3 I:long), (r1 I:kotlin.jvm.internal.ALambdaS22S0200100_5) (LINE:67633155) kotlin.jvm.internal.ALambdaS22S0200100_5.j2 long, block:B:2:0x0000 */
    /* JADX WARN: Not initialized variable reg: 5, insn: 0x0005: IPUT (r5 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS22S0200100_5) (LINE:67633157) kotlin.jvm.internal.ALambdaS22S0200100_5.l1 java.lang.Object, block:B:2:0x0000 */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlin.jvm.internal.ALambdaS22S0200100_5, kotlin.jvm.internal.Lambda] */
    public ALambdaS22S0200100_5(long j, long j2, PracticeSongModel practiceSongModel, Function0<Unit> function0) {
        long j3;
        Object obj;
        lambda.$t = function0;
        lambda.j2 = j3;
        lambda.l1 = obj;
        lambda.l0 = practiceSongModel;
        ?? lambda = new Lambda(1);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS22S0200100_5(long j, MusicPanel musicPanel, InterfaceC270380Abx interfaceC270380Abx, int i) {
        super(1);
        this.$t = i;
        this.j2 = j;
        this.l1 = musicPanel;
        this.l0 = interfaceC270380Abx;
    }
}
