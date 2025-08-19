package kotlin.jvm.internal;

import X.C0MRZ;
import X.C1025120cfr;
import X.C1748700vUv;
import X.C1854550yFe;
import X.C18ED;
import X.C1AXP;
import X.C1AYN;
import X.C1B8E;
import X.C20300714Os;
import X.C21687819nV;
import X.C2179271AAo;
import X.C2185431AYg;
import X.C2185441AYh;
import X.C2186041AaF;
import X.C2187151Ac2;
import X.C2187251AcC;
import X.C2187981AdN;
import X.C2189041Af5;
import X.C2189241AfP;
import X.C2189431Afi;
import X.C2189641Ag3;
import X.C2190661Ahh;
import X.C2191621AjF;
import X.C2194521Anv;
import X.C2194541Anx;
import X.C2194581Ao1;
import X.C23435090c;
import X.InterfaceC2186531Ab2;
import X.InterfaceC2187131Ac0;
import X.InterfaceC2190111Ago;
import X.InterfaceC2190901Ai5;
import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import androidx.core.view.MotionEventCompat;
import androidx.fragment.app.Fragment;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.button.DuxButton;
import com.bytedance.ies.logic.model.ProfileNaviTab;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ui_for_d.api.ProfileNaviMultipleRolesState;
import com.bytedance.ies.ui_for_d.api.ProfileNaviMultipleRolesViewModel;
import com.bytedance.ies.ui_for_d.view.mutipleRoles.ProfileNaviMultipleRolesFragment;
import com.bytedance.ies.ui_for_d.viewModel.ProfileNaviPublishViewModel;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.model.collections.defaultimpl.DefaultXReadableMapImpl;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.apibean.SongListInfo;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.c2page.common.newarchitecture.config.page.PreloadType;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.dsp.MDPageKey;
import com.ss.android.ugc.aweme.dsp.collect.CollectViewModel;
import com.ss.android.ugc.aweme.dsp.collect.MixCollectionInfo;
import com.ss.android.ugc.aweme.dsp.common.api.bean.MusicMixedCollectionsResponse;
import com.ss.android.ugc.aweme.dsp.common.repo.DspRepository;
import com.ss.android.ugc.aweme.dsp.playerservice.datasource.MDLunaDataSource;
import com.ss.android.ugc.aweme.dsp.playlist.addsong.MusicPlaylistAddSongViewModel;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailDataSource;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailResponse;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistWrapper;
import com.ss.android.ugc.aweme.dsp.playlist.videopublishment.PlaylistVideoEntranceFragment;
import com.ss.android.ugc.aweme.dsp.playlist.videopublishment.PlaylistVideoLogParams;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import com.ss.android.ugc.aweme.feed.detail_page_panel.config.DetailPagePanelFeedPreloadCountConfig;
import com.ss.android.ugc.aweme.feed.detail_page_panel.model.DetailPagePanelParams;
import com.ss.android.ugc.aweme.feed.detail_page_panel.quick.double_column.exp.DPPC2FeedNitaExp;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketCoverManageResponse;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfo;
import com.ss.android.ugc.aweme.fund.redpacket.model.RedPacketInfoResponse;
import com.ss.android.ugc.aweme.fund.redpacket.panel.BaseOpenPanel;
import com.ss.android.ugc.aweme.fund.redpacket.panel.RedPacketOverDuePanel;
import com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketDetailHeaderViewHolder;
import com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketDetailUserViewHolder;
import com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailHeaderViewHolder;
import com.ss.android.ugc.aweme.fund.redpacket.vh.RedPacketSpringDetailUserViewHolder;
import com.ss.android.ugc.aweme.fund.redpacket.videoredpacket.FeedVideoRedPacketPresenter;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketCoverManageViewModel;
import com.ss.android.ugc.aweme.fund.redpacket.viewmodel.RedPacketDetailViewModel;
import com.ss.android.ugc.aweme.fund.transfer.def.TransferPayStatus;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferPayStatusResponse;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferReceiveParams;
import com.ss.android.ugc.aweme.fund.transfer.model.TransferSendParams;
import com.ss.android.ugc.aweme.fund.transfer.panel.BaseTransferReceivePanel;
import com.ss.android.ugc.aweme.fund.transfer.panel.TransferSendPanel;
import com.ss.android.ugc.aweme.fund.transfer.utils.CJPayService;
import com.ss.android.ugc.aweme.fund.transfer.utils.TransferPaymentUtils;
import com.ss.android.ugc.aweme.fund.transfer.viewmodel.TransferSendViewModel;
import com.ss.android.ugc.aweme.homepage.tab.monitor.stat.BusinessEnterEventConsumer;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.sdk.core.SecUidOfIMUserManager;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.ui.QUIManager;
import com.ss.android.ugc.aweme.miniluna.idl.base.LunaBaseResponse;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetMediaResource;
import com.ss.android.ugc.aweme.miniluna.idl.media.Track;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.idl.vip.UpsellResponse;
import com.ss.android.ugc.aweme.miniluna.vip.UpsellInfoReresher;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import com.ss.android.ugc.aweme.player.player.PageContext;
import com.ss.android.ugc.aweme.services.clonex.UserStruct;
import com.ss.android.ugc.aweme.services.composer.common.BizDataDsl;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorState;
import com.ss.android.ugc.aweme.viewModel.ProfileNaviEditorViewModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes42.dex */
public class ALambdaS170S1100000_46 extends Lambda implements Function1 {
    public final int $t;
    public Object l1;
    public String s0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S1100000_46(C20300714Os c20300714Os, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = c20300714Os;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S1100000_46(CollectViewModel collectViewModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = collectViewModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S1100000_46(MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = musicPlaylistAddSongViewModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S1100000_46(RedPacketOverDuePanel redPacketOverDuePanel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = redPacketOverDuePanel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S1100000_46(RedPacketDetailHeaderViewHolder redPacketDetailHeaderViewHolder, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = redPacketDetailHeaderViewHolder;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S1100000_46(RedPacketDetailUserViewHolder redPacketDetailUserViewHolder, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = redPacketDetailUserViewHolder;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S1100000_46(RedPacketSpringDetailHeaderViewHolder redPacketSpringDetailHeaderViewHolder, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = redPacketSpringDetailHeaderViewHolder;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S1100000_46(FeedVideoRedPacketPresenter feedVideoRedPacketPresenter, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = feedVideoRedPacketPresenter;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S1100000_46(BaseTransferReceivePanel baseTransferReceivePanel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseTransferReceivePanel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S1100000_46(TransferSendPanel transferSendPanel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = transferSendPanel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S1100000_46(BusinessEnterEventConsumer businessEnterEventConsumer, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = businessEnterEventConsumer;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S1100000_46(String str, SongListInfo songListInfo, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = songListInfo;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S1100000_46(String str, PlaylistVideoEntranceFragment playlistVideoEntranceFragment, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = playlistVideoEntranceFragment;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S1100000_46(String str, DetailPagePanelParams detailPagePanelParams, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = detailPagePanelParams;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S1100000_46(String str, RedPacketSpringDetailHeaderViewHolder redPacketSpringDetailHeaderViewHolder, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = redPacketSpringDetailHeaderViewHolder;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S1100000_46(String str, BaseTransferReceivePanel baseTransferReceivePanel, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = baseTransferReceivePanel;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S1100000_46(String str, UpsellInfoReresher upsellInfoReresher, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = upsellInfoReresher;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S1100000_46(String str, Integer num, int i) {
        super(1);
        this.$t = i;
        this.s0 = str;
        this.l1 = num;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS170S1100000_46(String str, String str2, List<? extends C2194581Ao1> list) {
        super(1);
        this.$t = list;
        this.s0 = str;
        this.l1 = str2;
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
            default:
                return null;
        }
    }

    public static /* bridge */ /* synthetic */ Object invoke$20(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) {
        View it = (View) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        SecUidOfIMUserManager.LIZLLL(aLambdaS170S1100000_46.s0, "BaseTransferReceivePanel-mOnClickListener4UserCb", new ALambdaS930S0100000_46((BaseTransferReceivePanel) aLambdaS170S1100000_46.l1, 455));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$22(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) {
        Throwable it = (Throwable) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((TransferSendViewModel) aLambdaS170S1100000_46.l1).Zk1(null, aLambdaS170S1100000_46.s0);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$24(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) {
        Fragment it = (Fragment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((BusinessEnterEventConsumer) aLambdaS170S1100000_46.l1).LIZ().LIZJ(aLambdaS170S1100000_46.s0, "attach_business");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$25(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((BusinessEnterEventConsumer) aLambdaS170S1100000_46.l1).LIZ().LIZJ(aLambdaS170S1100000_46.s0, "switched");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$26(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) {
        Fragment it = (Fragment) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((BusinessEnterEventConsumer) aLambdaS170S1100000_46.l1).LIZ().LIZJ(aLambdaS170S1100000_46.s0, "attach_business");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$27(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) {
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ((BusinessEnterEventConsumer) aLambdaS170S1100000_46.l1).LIZ().LIZJ(aLambdaS170S1100000_46.s0, "switched");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) {
        InterfaceC2190111Ago it = (InterfaceC2190111Ago) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.iV0(aLambdaS170S1100000_46.s0, (SongListInfo) aLambdaS170S1100000_46.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) {
        InterfaceC2190901Ai5 it = (InterfaceC2190901Ai5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.yK0(aLambdaS170S1100000_46.s0, (List) aLambdaS170S1100000_46.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) {
        InterfaceC2190901Ai5 it = (InterfaceC2190901Ai5) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        it.R71(aLambdaS170S1100000_46.s0, (List) aLambdaS170S1100000_46.l1);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$13(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) {
        String uid;
        IMUser iMUser = (IMUser) obj;
        if (iMUser == null || (uid = iMUser.getUid()) == null) {
            uid = "";
        }
        C1748700vUv.LIZ.LJII(uid, ((RedPacketDetailHeaderViewHolder) aLambdaS170S1100000_46.l1).t2().kl1(), aLambdaS170S1100000_46.s0, false, null, null, "chat");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$14(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) {
        String uid;
        IMUser iMUser = (IMUser) obj;
        if (iMUser == null || (uid = iMUser.getUid()) == null) {
            uid = "";
        }
        C1748700vUv.LIZ.LJII(uid, ((RedPacketDetailUserViewHolder) aLambdaS170S1100000_46.l1).a, aLambdaS170S1100000_46.s0, false, null, null, "chat");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$16(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) {
        String uid;
        IMUser iMUser = (IMUser) obj;
        if (iMUser == null || (uid = iMUser.getUid()) == null) {
            uid = "";
        }
        C1748700vUv.LIZ.LJII(uid, ((RedPacketSpringDetailHeaderViewHolder) aLambdaS170S1100000_46.l1).G2().kl1(), aLambdaS170S1100000_46.s0, false, null, null, "chat");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$17(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) {
        String uid;
        IMUser iMUser = (IMUser) obj;
        if (iMUser == null || (uid = iMUser.getUid()) == null) {
            uid = "";
        }
        C1748700vUv.LIZ.LJII(uid, ((RedPacketSpringDetailUserViewHolder) aLambdaS170S1100000_46.l1).f10303m, aLambdaS170S1100000_46.s0, false, null, null, "chat");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$19(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) {
        String uid;
        String conversationId;
        IMUser iMUser = (IMUser) obj;
        if (iMUser == null || (uid = iMUser.getUid()) == null) {
            uid = "";
        }
        TransferReceiveParams transferReceiveParams = ((BaseTransferReceivePanel) aLambdaS170S1100000_46.l1).LJIIL().a;
        if (transferReceiveParams != null) {
            conversationId = transferReceiveParams.getConversationId();
        } else {
            conversationId = null;
        }
        C1748700vUv.LIZ.LJII(uid, conversationId, aLambdaS170S1100000_46.s0, false, null, null, "chat");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$21(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) {
        String uid;
        String conversationId;
        IMUser iMUser = (IMUser) obj;
        if (iMUser == null || (uid = iMUser.getUid()) == null) {
            uid = "";
        }
        TransferSendParams transferSendParams = ((TransferSendPanel) aLambdaS170S1100000_46.l1).LJIIL().c;
        if (transferSendParams != null) {
            conversationId = transferSendParams.getConversationId();
        } else {
            conversationId = null;
        }
        C1748700vUv.LIZ.LJII(uid, conversationId, aLambdaS170S1100000_46.s0, false, null, null, "chat");
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) {
        String str;
        String str2;
        BizDataDsl bizData = (BizDataDsl) obj;
        Intrinsics.checkNotNullParameter(bizData, "$this$bizData");
        bizData.setCreationId(aLambdaS170S1100000_46.s0);
        PlaylistVideoLogParams playlistVideoLogParams = ((PlaylistVideoEntranceFragment) aLambdaS170S1100000_46.l1).f;
        if (playlistVideoLogParams != null) {
            str = playlistVideoLogParams.a;
        } else {
            str = null;
        }
        bizData.setFromGroupId(str);
        bizData.setShootWay("playlist_content_upload_entrance");
        PageContext pageContext = ((PlaylistVideoEntranceFragment) aLambdaS170S1100000_46.l1).e;
        if (pageContext == null || (str2 = pageContext.a) == null) {
            str2 = "feed_anchor_playlist_video_create_page";
        }
        bizData.setEnterFrom(str2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) {
        C1B8E ability = (C1B8E) obj;
        Intrinsics.checkNotNullParameter(ability, "$this$ability");
        ability.LIZJ(new ALambdaS96S1000000_46(aLambdaS170S1100000_46.s0, 14));
        ability.LIZJ = new C2179271AAo(PreloadType.ONLY_COVER, DetailPagePanelFeedPreloadCountConfig.LIZ(), ((Boolean) DPPC2FeedNitaExp.LIZJ.getValue()).booleanValue(), false, 24);
        ability.LIZLLL(new ALambdaS930S0100000_46((DetailPagePanelParams) aLambdaS170S1100000_46.l1, 401));
        ability.LIZIZ(new ALambdaS910S0100000_26((DetailPagePanelParams) aLambdaS170S1100000_46.l1, 142));
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) {
        RedPacketCoverInfo redPacketCoverInfoLJJLIIIJLJLI;
        String videoAddr;
        BaseOpenPanel baseOpenPanel = (BaseOpenPanel) aLambdaS170S1100000_46.l1;
        String str = aLambdaS170S1100000_46.s0;
        RedPacketCoverManageResponse value = ((RedPacketCoverManageViewModel) baseOpenPanel.y.getValue()).Yk1().getValue();
        if (value != null && (redPacketCoverInfoLJJLIIIJLJLI = value.LJJLIIIJLJLI()) != null && (videoAddr = redPacketCoverInfoLJJLIIIJLJLI.getVideoAddr()) != null && videoAddr.length() != 0) {
            baseOpenPanel.LJJIJIIJIL(videoAddr);
            if (StringExtKt.isNotNullOrEmpty(str)) {
                C2185441AYh c2185441AYhLIZ = C2185431AYg.LIZ();
                Intrinsics.checkNotNull(str);
                c2185441AYhLIZ.LIZIZ(str, videoAddr);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$12(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) {
        RedPacketCoverInfo redPacketCoverInfoLJJLIIIJLJLI;
        String videoAddr;
        RedPacketOverDuePanel redPacketOverDuePanel = (RedPacketOverDuePanel) aLambdaS170S1100000_46.l1;
        String str = aLambdaS170S1100000_46.s0;
        RedPacketCoverManageResponse value = ((RedPacketCoverManageViewModel) redPacketOverDuePanel.r.getValue()).Yk1().getValue();
        if (value != null && (redPacketCoverInfoLJJLIIIJLJLI = value.LJJLIIIJLJLI()) != null && (videoAddr = redPacketCoverInfoLJJLIIIJLJLI.getVideoAddr()) != null && videoAddr.length() != 0) {
            redPacketOverDuePanel.LJJII(videoAddr);
            if (StringExtKt.isNotNullOrEmpty(str)) {
                C2185441AYh c2185441AYhLIZ = C2185431AYg.LIZ();
                Intrinsics.checkNotNull(str);
                c2185441AYhLIZ.LIZIZ(str, videoAddr);
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$15(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) throws JSONException {
        DuxButton it = (DuxButton) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        String str = aLambdaS170S1100000_46.s0;
        if (str != null) {
            Long lValueOf = null;
            if (!StringsKt__StringsKt.isBlank(str)) {
                RedPacketSpringDetailHeaderViewHolder redPacketSpringDetailHeaderViewHolder = (RedPacketSpringDetailHeaderViewHolder) aLambdaS170S1100000_46.l1;
                redPacketSpringDetailHeaderViewHolder.getClass();
                TransferPaymentUtils.LJIIIIZZ(redPacketSpringDetailHeaderViewHolder.w2(), str, CJPayService.CJPaySchema.getValue(), new ALambdaS982S0100000_46(redPacketSpringDetailHeaderViewHolder, 88));
                RedPacketDetailViewModel redPacketDetailViewModelG2 = redPacketSpringDetailHeaderViewHolder.G2();
                Message message = redPacketSpringDetailHeaderViewHolder.G2().e.LIZLLL;
                if (message != null) {
                    lValueOf = Long.valueOf(message.getSender());
                }
                C1AYN.LJIIZILJ("wallet_im_redpacket_detail_bind_click", redPacketDetailViewModelG2, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("from_user_id", String.valueOf(lValueOf))));
            }
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$28(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) throws JSONException {
        UpsellResponse upsellResponse = (UpsellResponse) obj;
        if (Intrinsics.areEqual(aLambdaS170S1100000_46.s0, ((UpsellInfoReresher) aLambdaS170S1100000_46.l1).LIZ())) {
            UpsellInfoReresher upsellInfoReresher = (UpsellInfoReresher) aLambdaS170S1100000_46.l1;
            Intrinsics.checkNotNull(upsellResponse);
            upsellInfoReresher.b = upsellResponse;
            long jCurrentTimeMillis = System.currentTimeMillis();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("data_type", "upsells");
            jSONObject.put("data", FormatExtensionKtKt.toJSONObject(upsellResponse));
            EventCenter.enqueueEvent(new Event("mini_luna_vip_data_event", jCurrentTimeMillis, new DefaultXReadableMapImpl(jSONObject)));
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$3(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) {
        BaseResponse baseResponse;
        Integer numValueOf;
        ApiServerException apiServerException;
        Throwable cause = ((Throwable) obj).getCause();
        Object rawResponse = null;
        if ((cause instanceof ApiServerException) && (apiServerException = (ApiServerException) cause) != null) {
            rawResponse = apiServerException.getRawResponse();
        }
        if ((rawResponse instanceof BaseResponse) && (baseResponse = (BaseResponse) rawResponse) != null && (numValueOf = Integer.valueOf(baseResponse.status_code)) != null && numValueOf.intValue() == 1000005 && numValueOf != null) {
            Ref.ObjectRef objectRef = (Ref.ObjectRef) aLambdaS170S1100000_46.l1;
            String str = aLambdaS170S1100000_46.s0;
            numValueOf.intValue();
            BehaviorSubject behaviorSubject = (BehaviorSubject) objectRef.element;
            Track track = new Track();
            track.setId(str);
            track.setStatus(20);
            behaviorSubject.onNext(CollectionsKt__CollectionsJVMKt.listOf(new TrackPlayable(track, -1L)));
        } else {
            ((BehaviorSubject) ((Ref.ObjectRef) aLambdaS170S1100000_46.l1).element).onNext(CollectionsKt__CollectionsKt.emptyList());
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) {
        ProfileNaviMultipleRolesState setState = (ProfileNaviMultipleRolesState) obj;
        Intrinsics.checkNotNullParameter(setState, "$this$setState");
        ProfileNaviMultipleRolesViewModel profileNaviMultipleRolesViewModel = (ProfileNaviMultipleRolesViewModel) aLambdaS170S1100000_46.l1;
        String str = aLambdaS170S1100000_46.s0;
        List<UserStruct> allRoles = setState.getAllRoles();
        profileNaviMultipleRolesViewModel.getClass();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : allRoles) {
            if (StringsKt__StringsKt.contains$default((CharSequence) ((UserStruct) obj2).getNickname(), (CharSequence) str, false, 2, (Object) null)) {
                arrayList.add(obj2);
            }
        }
        return setState.copy(setState.enterMultiRoles, setState.allActions, setState.selectedAction, setState.lastAction, setState.allRoles, arrayList, setState.selectedRoles, setState.backgrounds, setState.selectedBg, setState.resetBg, setState.rolesChangeFinished, setState.enterFrom, setState.enterMethod, setState.enterRoles, setState.changeClothes, setState.backgroundKey, setState.actionPoseKey, setState.landingFriendPageFlag, setState.isEditorFinish, setState.changeFriendsVisible, setState.changeBackgroundVisible, setState.switchDefaultActionToast, setState.exclusiveGroups, setState.mentions, setState.hashtags, setState.fetchExtraUsers);
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) {
        String uid;
        String secUid;
        String nickname;
        String name;
        ProfileNaviMultipleRolesState state = (ProfileNaviMultipleRolesState) obj;
        Intrinsics.checkNotNullParameter(state, "state");
        UserStruct userStruct = (UserStruct) CollectionsKt___CollectionsKt.getOrNull(CollectionsKt___CollectionsKt.toList(state.getSelectedRoles()), 0);
        ProfileNaviPublishViewModel profileNaviPublishViewModel = (ProfileNaviPublishViewModel) ((ProfileNaviMultipleRolesFragment) aLambdaS170S1100000_46.l1).f.getValue();
        String str = aLambdaS170S1100000_46.s0;
        String name2 = null;
        if (userStruct != null) {
            uid = userStruct.getUid();
            secUid = userStruct.getSecUid();
            nickname = userStruct.getNickname();
        } else {
            uid = null;
            secUid = null;
            nickname = null;
        }
        String strLIZIZ = state.getSelectedAction().LIZIZ();
        Effect effect = state.getSelectedAction().LIZ;
        if (effect != null) {
            name = effect.getName();
        } else {
            name = null;
        }
        Effect selectedBg = state.getSelectedBg();
        if (selectedBg != null) {
            name2 = selectedBg.getName();
        }
        profileNaviPublishViewModel.kl1(str, uid, secUid, nickname, strLIZIZ, name, name2, state.getSelectedAction().LIZJ());
        if (((ArrayList) ((ProfileNaviMultipleRolesFragment) aLambdaS170S1100000_46.l1).wV().kl1()).isEmpty()) {
            ((ProfileNaviMultipleRolesFragment) aLambdaS170S1100000_46.l1).uV(CollectionsKt__CollectionsKt.emptyList());
            return Unit.INSTANCE;
        }
        return ((ProfileNaviMultipleRolesFragment) aLambdaS170S1100000_46.l1).wV().il1();
    }

    public static /* bridge */ /* synthetic */ Object invoke$2(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) {
        long size;
        String id;
        MusicMixedCollectionsResponse musicMixedCollectionsResponse = (MusicMixedCollectionsResponse) obj;
        CollectViewModel collectViewModel = (CollectViewModel) aLambdaS170S1100000_46.l1;
        ArrayList<SongListInfo> arrayList = new ArrayList<>();
        ArrayList<MixCollectionInfo> mixedPlaylist = musicMixedCollectionsResponse.getMixedPlaylist();
        if (mixedPlaylist != null) {
            arrayList.addAll(C2189431Afi.LJFF(mixedPlaylist));
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        Iterator<SongListInfo> it = arrayList.iterator();
        while (it.hasNext()) {
            SongListInfo next = it.next();
            SongListInfo songListInfo = next;
            if (songListInfo != null) {
                id = songListInfo.getId();
            } else {
                id = null;
            }
            if (hashSet.add(id)) {
                arrayList2.add(next);
            }
        }
        new ArrayList(arrayList2);
        collectViewModel.i = arrayList;
        CollectViewModel collectViewModel2 = (CollectViewModel) aLambdaS170S1100000_46.l1;
        ArrayList<SongListInfo> arrayList3 = collectViewModel2.i;
        if (arrayList3 != null) {
            size = arrayList3.size();
        } else {
            size = 0;
        }
        collectViewModel2.k = size;
        CollectViewModel collectViewModel3 = (CollectViewModel) aLambdaS170S1100000_46.l1;
        collectViewModel3.u.setValue(new C2189641Ag3(collectViewModel3.bl1(), ((CollectViewModel) aLambdaS170S1100000_46.l1).k));
        MDPageKey mDPageKey = ((CollectViewModel) aLambdaS170S1100000_46.l1).f;
        if (mDPageKey != null) {
            C2191621AjF.LIZJ(mDPageKey).LIZJ.put(aLambdaS170S1100000_46.s0, musicMixedCollectionsResponse);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$23(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) throws Resources.NotFoundException {
        String strLIZJ;
        String str;
        String entrance;
        TransferPayStatusResponse it = (TransferPayStatusResponse) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        int iLJJLIIIJLLLLLLLZ = it.LJJLIIIJLLLLLLLZ();
        TransferPayStatus transferPayStatus = TransferPayStatus.PAY_SUCCESS;
        if (iLJJLIIIJLLLLLLLZ == transferPayStatus.getValue()) {
            TransferSendParams transferSendParams = ((TransferSendViewModel) aLambdaS170S1100000_46.l1).c;
            if (transferSendParams != null) {
                entrance = transferSendParams.getEntrance();
            } else {
                entrance = null;
            }
            if (!Intrinsics.areEqual(entrance, "wallet")) {
                ((TransferSendViewModel) aLambdaS170S1100000_46.l1).cl1().setValue(Boolean.FALSE);
            }
            ((TransferSendViewModel) aLambdaS170S1100000_46.l1).bl1().setValue(new Pair<>(transferPayStatus, aLambdaS170S1100000_46.s0));
        } else if (iLJJLIIIJLLLLLLLZ == TransferPayStatus.PAY_PROCESSING.getValue()) {
            ((TransferSendViewModel) aLambdaS170S1100000_46.l1).Zk1(it, aLambdaS170S1100000_46.s0);
        } else {
            TransferPayStatus transferPayStatus2 = TransferPayStatus.PAY_FAIL;
            if (iLJJLIIIJLLLLLLLZ == transferPayStatus2.getValue()) {
                ((TransferSendViewModel) aLambdaS170S1100000_46.l1).cl1().setValue(Boolean.FALSE);
                NextLiveData<Pair<TransferPayStatus, String>> nextLiveDataBl1 = ((TransferSendViewModel) aLambdaS170S1100000_46.l1).bl1();
                if (IMExtensionsKt.isNonNullOrEmpty(it.getBizMsg())) {
                    strLIZJ = it.getBizMsg();
                    Intrinsics.checkNotNull(strLIZJ);
                } else {
                    strLIZJ = C23435090c.LIZJ(R.string.__res_0x7f11480d);
                }
                nextLiveDataBl1.setValue(new Pair<>(transferPayStatus2, strLIZJ));
            }
        }
        if (it.LJJLIIIJLLLLLLLZ() == transferPayStatus.getValue()) {
            str = "0";
        } else {
            str = ProfileManager.VERSION;
        }
        TransferSendParams transferSendParams2 = ((TransferSendViewModel) aLambdaS170S1100000_46.l1).c;
        Intrinsics.checkNotNull(transferSendParams2);
        C1AXP.LJIIJJI(str, "pay", transferSendParams2);
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) {
        String str;
        String it = (String) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModel = (MusicPlaylistAddSongViewModel) aLambdaS170S1100000_46.l1;
        String string = UUID.randomUUID().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        musicPlaylistAddSongViewModel.I = string;
        MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModel2 = (MusicPlaylistAddSongViewModel) aLambdaS170S1100000_46.l1;
        String query = aLambdaS170S1100000_46.s0;
        musicPlaylistAddSongViewModel2.F = query;
        String searchId = musicPlaylistAddSongViewModel2.I;
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", "playlist_detail");
        eventMapBuilderNewBuilder.appendParam("query", query);
        eventMapBuilderNewBuilder.appendParam("search_method", "input");
        eventMapBuilderNewBuilder.appendParam("search_id", searchId);
        eventMapBuilderNewBuilder.appendParam("request_id", "");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("playlist_addsong_click_search", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "com.ss.android.ugc.aweme.dsp.common.utils.MusicLoggerUtil", "logPlaylistAddSongClickSearch", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "0");
        MusicPlaylistAddSongViewModel musicPlaylistAddSongViewModel3 = (MusicPlaylistAddSongViewModel) aLambdaS170S1100000_46.l1;
        String str2 = musicPlaylistAddSongViewModel3.F;
        String str3 = musicPlaylistAddSongViewModel3.I;
        if (!Intrinsics.areEqual(musicPlaylistAddSongViewModel3.c, "kTempMusicPlaylistID")) {
            str = ((MusicPlaylistAddSongViewModel) aLambdaS170S1100000_46.l1).c;
        } else {
            str = null;
        }
        return DspRepository.LJIIJJI(str2, str3, 0L, ((MusicPlaylistAddSongViewModel) aLambdaS170S1100000_46.l1).e, str);
    }

    public static final void invoke$handleSecUid$0(BaseTransferReceivePanel baseTransferReceivePanel, String str) {
        String conversationId;
        String string;
        new C1854550yFe().LJIILIIL(str, "chat_redpacket_detail", "click_head");
        TransferReceiveParams transferReceiveParams = baseTransferReceivePanel.LJIIL().a;
        if (transferReceiveParams != null && (conversationId = transferReceiveParams.getConversationId()) != null) {
            GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
            List listLJIIJ = GroupMemberManager.LJIIJ(conversationId);
            if (listLJIIJ != null) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLJIIJ) {
                    IMContact iMContact = (IMContact) obj;
                    if (Intrinsics.areEqual(iMContact.getSecUid(), str) || Intrinsics.areEqual(iMContact.getSecUid(), str)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.isEmpty()) {
                    baseTransferReceivePanel.LIZJ(str);
                    return;
                }
                IMMember iMMember = (IMMember) CollectionsKt___CollectionsKt.getOrNull(arrayList, 0);
                String conversationId2 = null;
                if (iMMember != null) {
                    string = Long.valueOf(iMMember.getUid()).toString();
                } else {
                    string = null;
                }
                TransferReceiveParams transferReceiveParams2 = baseTransferReceivePanel.LJIIL().a;
                if (transferReceiveParams2 != null) {
                    conversationId2 = transferReceiveParams2.getConversationId();
                }
                C1748700vUv.LIZ.LJII(string, conversationId2, str, false, null, null, "chat");
                return;
            }
            baseTransferReceivePanel.LIZJ(str);
            return;
        }
        baseTransferReceivePanel.LIZJ(str);
    }

    public static /* bridge */ /* synthetic */ Object invoke$18(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) {
        Boolean boolValueOf;
        RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ;
        long dueTime;
        View viewRootView;
        RedPacketInfoResponse infoResponse = (RedPacketInfoResponse) obj;
        Intrinsics.checkNotNullParameter(infoResponse, "infoResponse");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getRedPacketInfo: response=");
        sb.append(infoResponse);
        C0MRZ.LIZJ("FeedVideoRedPacketPresenter", StringBuilderCache.release(sb));
        if (infoResponse.isValid() && (redPacketInfoLJJLIIIJLLLLLLLZ = infoResponse.LJJLIIIJLLLLLLLZ()) != null && redPacketInfoLJJLIIIJLLLLLLLZ.isValid() && infoResponse.LJJLIIIJLJLI() != 1008 && ((FeedVideoRedPacketPresenter) aLambdaS170S1100000_46.l1).b0(infoResponse)) {
            RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ2 = infoResponse.LJJLIIIJLLLLLLLZ();
            if (redPacketInfoLJJLIIIJLLLLLLLZ2 != null) {
                FeedVideoRedPacketPresenter feedVideoRedPacketPresenter = (FeedVideoRedPacketPresenter) aLambdaS170S1100000_46.l1;
                String str = aLambdaS170S1100000_46.s0;
                feedVideoRedPacketPresenter.f = infoResponse;
                if (redPacketInfoLJJLIIIJLLLLLLLZ2.isAllReceived()) {
                    dueTime = redPacketInfoLJJLIIIJLLLLLLLZ2.getAllReceivedTime();
                } else if (redPacketInfoLJJLIIIJLLLLLLLZ2.isOverDue()) {
                    dueTime = redPacketInfoLJJLIIIJLLLLLLLZ2.getDueTime();
                } else {
                    dueTime = 0;
                }
                feedVideoRedPacketPresenter.f0(redPacketInfoLJJLIIIJLLLLLLLZ2);
                feedVideoRedPacketPresenter.d0(feedVideoRedPacketPresenter.g, dueTime, redPacketInfoLJJLIIIJLLLLLLLZ2.getLimitText());
                QUIManager uiManager = feedVideoRedPacketPresenter.getUiManager();
                if (uiManager != null && (viewRootView = uiManager.rootView()) != null && viewRootView.getVisibility() == 0) {
                    EventBusWrapper.register(feedVideoRedPacketPresenter);
                    if (feedVideoRedPacketPresenter.videoItemParams.feedItemFragment != null) {
                        QContext qContext = feedVideoRedPacketPresenter.getQContext();
                        C1025120cfr feedItemFragment = feedVideoRedPacketPresenter.videoItemParams.feedItemFragment;
                        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("order_no:");
                        sb2.append(str);
                        sb2.append(", pageSelect: ");
                        sb2.append(feedItemFragmentVM.b.getValue());
                        C0MRZ.LIZ("FeedVideoRedPacketPresenter", StringBuilderCache.release(sb2));
                    }
                }
            }
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("infoResponse=");
            sb3.append(infoResponse.isValid());
            sb3.append(" redPacketInfo=");
            RedPacketInfo redPacketInfoLJJLIIIJLLLLLLLZ3 = infoResponse.LJJLIIIJLLLLLLLZ();
            if (redPacketInfoLJJLIIIJLLLLLLLZ3 != null) {
                boolValueOf = Boolean.valueOf(redPacketInfoLJJLIIIJLLLLLLLZ3.isValid());
            } else {
                boolValueOf = null;
            }
            sb3.append(boolValueOf);
            sb3.append(" bizCode=");
            sb3.append(infoResponse.LJJLIIIJLJLI());
            sb3.append(" shouldShowBtn=");
            sb3.append(((FeedVideoRedPacketPresenter) aLambdaS170S1100000_46.l1).b0(infoResponse));
            C0MRZ.LIZIZ("FeedVideoRedPacketPresenter", StringBuilderCache.release(sb3));
            ((FeedVideoRedPacketPresenter) aLambdaS170S1100000_46.l1).Z();
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$29(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        C20300714Os c20300714Os = (C20300714Os) aLambdaS170S1100000_46.l1;
        C2187251AcC c2187251AcCLIZIZ = C2187151Ac2.LIZIZ(3, c20300714Os.LIZ, c20300714Os.LIZIZ);
        String str = aLambdaS170S1100000_46.s0;
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        String str2 = setStateImmediate.headStickerPath;
        String str3 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcCLIZIZ, str2, str3, list4, str, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$30(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) {
        String str;
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
        if (StringsKt__StringsKt.contains$default((CharSequence) ((ProfileNaviEditorViewModel) aLambdaS170S1100000_46.l1).c, (CharSequence) "AvatarCoShooting", false, 2, (Object) null)) {
            str = "p_coshooting_lod";
        } else {
            str = "p_creative_lod";
        }
        int iLIZ = C21687819nV.LIZ(0, applicationContext, str);
        String path = aLambdaS170S1100000_46.s0;
        Intrinsics.checkNotNullParameter(path, "path");
        C2187251AcC c2187251AcCLIZJ = C2187151Ac2.LIZJ(1, iLIZ, 66668, path);
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        String str2 = setStateImmediate.headStickerPath;
        String str3 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str4 = setStateImmediate.avatarPictureKey;
        String str5 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcCLIZJ, str2, str3, list4, str4, str5, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$31(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) {
        ProfileNaviEditorState setStateImmediate = (ProfileNaviEditorState) obj;
        Intrinsics.checkNotNullParameter(setStateImmediate, "$this$setStateImmediate");
        C2187251AcC c2187251AcCLJ = C2187151Ac2.LJ(((Integer) aLambdaS170S1100000_46.l1).intValue(), aLambdaS170S1100000_46.s0);
        List<? extends ProfileNaviTab> list = setStateImmediate.tabList;
        List<? extends InterfaceC2186531Ab2> list2 = setStateImmediate.highTabList;
        int i = setStateImmediate.curSecondTabIndex;
        int i2 = setStateImmediate.curHighTabIndex;
        List<? extends InterfaceC2187131Ac0> list3 = setStateImmediate.parentCategoryList;
        String str = setStateImmediate.headStickerPath;
        String str2 = setStateImmediate.pluginPath;
        List<C18ED> list4 = setStateImmediate.prePluginPaths;
        String str3 = setStateImmediate.avatarPictureKey;
        String str4 = setStateImmediate.bodyPictureKey;
        setStateImmediate.getClass();
        return setStateImmediate.copy(list, list2, i, i2, list3, c2187251AcCLJ, str, str2, list4, str3, str4, null, setStateImmediate.userConfig, setStateImmediate.naviDoneLoading, setStateImmediate.animationStarted, setStateImmediate.setUpConfigChanged, setStateImmediate.isHeadEffectLoaded, setStateImmediate.isEditorFinish, setStateImmediate.isEmotionTab, setStateImmediate.hasEdited, setStateImmediate.hasEditedEmotion, setStateImmediate.enterFrom, setStateImmediate.isNightMode, setStateImmediate.isVirtualRolePage, setStateImmediate.loadFinish, setStateImmediate.collections, setStateImmediate.fontEndItemMap, setStateImmediate.fontInspirationMap, setStateImmediate.effectLoadingFinish, setStateImmediate.enterEmotionKey, setStateImmediate.isShowSummerActivityButton, setStateImmediate.isDisableCompleteButton, setStateImmediate.isForceToDisableCompleteButton, setStateImmediate.curDownloadFinishEffectId, setStateImmediate.isNaviModelReady, setStateImmediate.isDownLoading, setStateImmediate.updateCategoryKey, setStateImmediate.landingFriendPageFlag, setStateImmediate.curBusinessScene, setStateImmediate.starterAvatarSelected, setStateImmediate.editorFrom, setStateImmediate.customBgmId, setStateImmediate.updateConfigTime, setStateImmediate.editorPlaceHolderKey, setStateImmediate.editorPlaceHolderWithEmotionKey, setStateImmediate.publishPlaceHolderKey, setStateImmediate.publishPlaceHolderWithEmotionKey, setStateImmediate.isClosePageAfterDone, setStateImmediate.ignoreHiddens, setStateImmediate.necessaryEffects, setStateImmediate.necessaryToast, setStateImmediate.lastSelectedCollectionKey, setStateImmediate.lastSelectedHeadKey, setStateImmediate.lastSelectedMakeupKey, setStateImmediate.effectChannelResponse);
    }

    public static /* bridge */ /* synthetic */ Object invoke$5(ALambdaS170S1100000_46 aLambdaS170S1100000_46, Object obj) {
        ArrayList arrayList;
        final boolean zBooleanValue;
        MusicPlaylistDetailResponse response = (MusicPlaylistDetailResponse) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        List<MusicPlaylistWrapper> list = MusicPlaylistDetailDataSource.LIZ;
        Integer num = (Integer) aLambdaS170S1100000_46.l1;
        List<MDMediaStruct> mediaList = response.getMediaList();
        if (mediaList != null) {
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : mediaList) {
                String id = ((MDMediaStruct) obj2).getId();
                if (!arrayList3.contains(id)) {
                    arrayList2.add(obj2);
                    arrayList3.add(id);
                }
            }
            arrayList = new ArrayList();
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                C2194521Anv c2194521AnvLIZ = C2194541Anx.LIZ((MDMediaStruct) it.next(), C2189241AfP.LJI);
                if (c2194521AnvLIZ != null) {
                    arrayList.add(c2194521AnvLIZ);
                }
            }
        } else {
            List<NetMediaResource> mediaResources = response.getMediaResources();
            if (mediaResources != null) {
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                for (Object obj3 : mediaResources) {
                    String id2 = ((NetMediaResource) obj3).getId();
                    if (!arrayList5.contains(id2)) {
                        arrayList4.add(obj3);
                        arrayList5.add(id2);
                    }
                }
                arrayList = new ArrayList();
                Iterator it2 = arrayList4.iterator();
                while (it2.hasNext()) {
                    NetMediaResource netMediaResource = (NetMediaResource) it2.next();
                    C2189241AfP c2189241AfP = C2189241AfP.LJI;
                    LunaBaseResponse.Companion.getClass();
                    MDLunaDataSource mDLunaDataSourceLIZJ = C2190661Ahh.LIZJ(netMediaResource, c2189241AfP, num, C2187981AdN.LIZ(response));
                    if (mDLunaDataSourceLIZJ != null) {
                        arrayList.add(mDLunaDataSourceLIZJ);
                    }
                }
            }
            return response;
        }
        ArrayList arrayList6 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            Object next = it3.next();
            C2189041Af5 c2189041Af5 = new C2189041Af5();
            c2189041Af5.setData(next);
            arrayList6.add(c2189041Af5);
        }
        final String playlistId = aLambdaS170S1100000_46.s0;
        List<MusicPlaylistWrapper> list2 = MusicPlaylistDetailDataSource.LIZ;
        final List dataList = CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList6);
        Boolean hasMore = response.getHasMore();
        if (hasMore != null) {
            zBooleanValue = hasMore.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Intrinsics.checkNotNullParameter(dataList, "dataList");
        Intrinsics.checkNotNullParameter(playlistId, "playlistId");
        AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailDataSource$setCacheDataForLoadMore$1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (Intrinsics.areEqual(MusicPlaylistDetailDataSource.LIZIZ, playlistId)) {
                    List<MusicPlaylistWrapper> list3 = MusicPlaylistDetailDataSource.LIZ;
                    ArrayList arrayList7 = new ArrayList();
                    for (MusicPlaylistWrapper musicPlaylistWrapper : list3) {
                        if (musicPlaylistWrapper.getData() instanceof C2194581Ao1) {
                            arrayList7.add(musicPlaylistWrapper);
                        }
                    }
                    ArrayList arrayList8 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList7, 10));
                    Iterator it4 = arrayList7.iterator();
                    while (it4.hasNext()) {
                        Object data = ((MusicPlaylistWrapper) it4.next()).getData();
                        Intrinsics.checkNotNull(data, "null cannot be cast to non-null type com.ss.android.ugc.aweme.player.queue.IDataSource");
                        arrayList8.add(((C2194581Ao1) data).getId());
                    }
                    CollectionsKt__MutableCollectionsKt.removeAll((List) dataList, (Function1) new ALambdaS930S0100000_46(arrayList8, (List<C2186041AaF>) 299));
                    ((ArrayList) MusicPlaylistDetailDataSource.LIZ).addAll(dataList);
                    List<MusicPlaylistWrapper> list4 = MusicPlaylistDetailDataSource.LIZ;
                    MusicPlaylistDetailDataSource.LIZLLL = zBooleanValue;
                }
            }
        });
        return response;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S1100000_46(ProfileNaviMultipleRolesFragment profileNaviMultipleRolesFragment, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = profileNaviMultipleRolesFragment;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S1100000_46(RedPacketSpringDetailUserViewHolder redPacketSpringDetailUserViewHolder, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = redPacketSpringDetailUserViewHolder;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S1100000_46(Integer num, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = num;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S1100000_46(TransferSendViewModel transferSendViewModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = transferSendViewModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S1100000_46(ProfileNaviEditorViewModel profileNaviEditorViewModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = profileNaviEditorViewModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S1100000_46(ProfileNaviMultipleRolesViewModel profileNaviMultipleRolesViewModel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = profileNaviMultipleRolesViewModel;
        this.s0 = str;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public ALambdaS170S1100000_46(Ref.ObjectRef objectRef, Ref.ObjectRef<BehaviorSubject<List<IPlayable>>> objectRef2, String str) {
        super(1);
        this.$t = str;
        this.l1 = objectRef;
        this.s0 = objectRef2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS170S1100000_46(BaseOpenPanel baseOpenPanel, String str, int i) {
        super(1);
        this.$t = i;
        this.l1 = baseOpenPanel;
        this.s0 = str;
    }
}
