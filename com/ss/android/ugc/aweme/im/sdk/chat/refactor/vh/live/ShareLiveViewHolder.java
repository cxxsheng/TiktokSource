package com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live;

import X.C07V1;
import X.C0AZ4;
import X.C0FQE;
import X.C1027220cjF;
import X.C14U3;
import X.C1702480uIN;
import X.C1702490uIO;
import X.C1704720uLz;
import X.C1707880uR5;
import X.C1723450uqC;
import X.C1724700usD;
import X.C1748690vUu;
import X.C1838840xqJ;
import X.C1854550yFe;
import X.C2249371CuC;
import X.C391090FEy;
import X.C409400Fuh;
import X.C555440Ljf;
import X.C559630LqQ;
import X.C567060M5t;
import X.C575070MaE;
import X.C817760Vvn;
import X.C909340Zf7;
import X.C909350Zf8;
import X.C921650Zyy;
import X.C930870aDq;
import X.InterfaceC1709500uTh;
import X.InterfaceC1709710uU2;
import X.InterfaceC20453814tx;
import X.InterfaceC20666515nA;
import X.InterfaceC787010UnI;
import X.InterfaceC909240Zex;
import Y.AConsumerS135S0100000_48;
import Y.AObjectS160S0100000_22;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmItemBuilder;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdk.log.model.LiveVSLog;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IChatGroupExtendData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveNearbyTVInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.livesdkapi.feed.IInteractFeedView;
import com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter;
import com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.network.IBuilder;
import com.bytedance.ies.ugc.aweme.network.RetrofitFactory;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.im.infra.utils.IMExtKt;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feedliveshare.impl.FlsExpServiceImpl;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.AdapterController;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler;
import com.ss.android.ugc.aweme.im.sdk.abtest.ImNetMonitorReportSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.NoEntranceReason;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GetShopGuideInfoResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent;
import com.ss.android.ugc.aweme.im.sdk.chat.net.InfoByBattleApi;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.ShareLiveViewHolder;
import com.ss.android.ugc.aweme.im.sdk.chat.view.LiveLifeServiceBottomCard;
import com.ss.android.ugc.aweme.im.sdk.chat.view.LiveMarketBottomCard;
import com.ss.android.ugc.aweme.im.sdk.chat.view.RoundCornerFrameLayout;
import com.ss.android.ugc.aweme.im.sdk.chat.viewholder.ChatRoomLiveStateManager;
import com.ss.android.ugc.aweme.im.sdk.chat.viewholder.ShareLiveStateController;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.report.ImNetMonitorInterceptor;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.utils.MessageCellStyleHelper;
import com.ss.android.ugc.aweme.im.widget.ContentViewContainer;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import com.ss.android.ugc.aweme.live.IMRevFeedViewManager;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateApi;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.exview.ExViewStub;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS879S0100000_48;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class ShareLiveViewHolder extends BasicViewHolder<C1704720uLz> implements C14U3, InterfaceC20453814tx {
    public HashMap<String, Long> A5;
    public HashMap<String, C2249371CuC> B5;
    public HashMap<String, Boolean> C5;
    public ShareLiveStateController D5;
    public Set<Long> E5;
    public View F5;
    public boolean G5;
    public boolean H5;
    public boolean I5;
    public boolean J5;
    public int K5;
    public String L5;
    public ViewGroup M4;
    public String M5;
    public ViewGroup N4;
    public Context N5;
    public FrameLayout O4;
    public ShareLiveContent O5;
    public RemoteImageView P4;
    public long P5;
    public RoundCornerFrameLayout Q4;
    public final Lazy Q5;
    public RoundCornerFrameLayout R4;
    public final ChatRoomLiveStateManager R5;
    public View S4;
    public final AdapterController<Message> S5;
    public LinearLayout T4;
    public final InterfaceC909240Zex T5;
    public RemoteImageView U4;
    public IPaidLivePresenter U5;
    public TextView V4;
    public Room V5;
    public TextView W4;
    public boolean W5;
    public RoundCornerFrameLayout X4;
    public long X5;
    public LinearLayout Y4;
    public long Y5;
    public LinearLayout Z4;
    public long Z5;
    public LottieAnimationView a5;
    public final InterfaceC787010UnI a6;
    public TextView b5;
    public boolean b6;
    public View c5;
    public IMessageManager c6;
    public TextView d5;
    public final C909340Zf7 d6;
    public LinearLayout e5;
    public final C909350Zf8 e6;
    public LinearLayout f5;
    public final ShareLiveViewHolder$paidLiveCallback$1 f6;
    public RemoteImageView g5;
    public HashMap<String, String> g6;
    public TextView h5;
    public IMRevFeedViewManager h6;
    public LottieAnimationView i5;
    public boolean i6;
    public TextView j5;
    public String j6;
    public TextView k5;
    public ViewGroup l5;
    public DmtTextView m5;
    public LinearLayout n5;
    public LiveMarketBottomCard o5;
    public LiveLifeServiceBottomCard p5;
    public C1702480uIN q5;
    public C1702490uIO r5;
    public ViewGroup s5;
    public ViewGroup t5;
    public RemoteImageView u5;
    public ImageView v5;
    public TextView w5;
    public RemoteImageView x5;
    public RemoteImageView y5;
    public HashMap<String, Room> z5;

    @Override // X.C14U3
    public final void updateRoomLivePendant() {
    }

    @Override // X.C14U3
    public final boolean useCache() {
        return true;
    }

    @Override // X.C14U3
    public final boolean isPkCard() {
        return this.G5;
    }

    public final boolean H4() {
        ShareLiveContent shareLiveContent = this.O5;
        if (shareLiveContent == null || !shareLiveContent.isShowBottomCardFix()) {
            return false;
        }
        return true;
    }

    @Override // X.C14U3
    public final String getRoomOwnerId() {
        ShareLiveContent shareLiveContent = this.O5;
        if (shareLiveContent != null) {
            return shareLiveContent.getRoomOwnerId();
        }
        return null;
    }

    @Override // X.C14U3
    public final String getRoomSecOwnerId() {
        ShareLiveContent shareLiveContent;
        if (this.C1 == null || (shareLiveContent = this.O5) == null) {
            return null;
        }
        return shareLiveContent.getRoomSecOwnerId();
    }

    @Override // X.C14U3
    public final String getSecSender() {
        String secSender = Z2().getSecSender();
        if (secSender == null) {
            return "";
        }
        return secSender;
    }

    @Override // X.C14U3
    public final void updateState() throws JSONException, NumberFormatException {
        if (this.G5) {
            u4();
        }
        r4();
        K4();
    }

    public final void Q4() {
        LinearLayout linearLayout = this.f5;
        if (linearLayout != null) {
            BaseContent baseContent = this.C1;
            if (baseContent != null) {
                baseContent.getType();
            }
            linearLayout.setVisibility(8);
        }
        RemoteImageView remoteImageView = this.g5;
        if (remoteImageView != null) {
            remoteImageView.setVisibility(8);
        }
        TextView textView = this.h5;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    @Override // X.C14U3
    public final String getShareTypeEcom() {
        return C1027220cjF.LIZIZ().getShareService().LJIJ(Z2().getConversationType());
    }

    public final String B4() {
        HashMap<String, Room> map;
        HashMap<String, C2249371CuC> map2;
        HashMap<String, C2249371CuC> map3;
        C2249371CuC c2249371CuC;
        String roomOwnerId = getRoomOwnerId();
        if (!this.G5 && (map = this.z5) != null && map.containsKey(roomOwnerId) && (map2 = this.B5) != null && map2.containsKey(roomOwnerId) && (map3 = this.B5) != null && (c2249371CuC = map3.get(roomOwnerId)) != null) {
            String strLJ = c2249371CuC.LJ();
            if (!TextUtils.isEmpty(strLJ)) {
                return strLJ;
            }
        }
        return "introduce_info";
    }

    public final String E4() {
        Room room;
        String string;
        HashMap<String, Room> map = this.z5;
        if (map != null && (room = map.get(getRoomOwnerId())) != null) {
            Long lValueOf = Long.valueOf(room.getId());
            if (lValueOf.longValue() > 0 && (string = lValueOf.toString()) != null) {
                return string;
            }
        }
        return "";
    }

    public final void F4() {
        TextView textView = this.k5;
        if (textView != null) {
            textView.setVisibility(8);
        }
        LiveMarketBottomCard liveMarketBottomCard = this.o5;
        if (liveMarketBottomCard != null) {
            liveMarketBottomCard.setVisibility(8);
        }
        LiveLifeServiceBottomCard liveLifeServiceBottomCard = this.p5;
        if (liveLifeServiceBottomCard != null) {
            liveLifeServiceBottomCard.setVisibility(8);
        }
        C1702490uIO c1702490uIO = this.r5;
        if (c1702490uIO != null) {
            c1702490uIO.setVisibility(8);
        }
        C1702480uIN c1702480uIN = this.q5;
        if (c1702480uIN != null) {
            c1702480uIN.setVisibility(8);
        }
    }

    public final boolean I4() {
        Room room;
        String roomOwnerId = getRoomOwnerId();
        HashMap<String, Room> map = this.z5;
        if (map != null) {
            room = map.get(roomOwnerId);
        } else {
            room = null;
        }
        HashMap<String, Room> map2 = this.z5;
        if (map2 != null) {
            Intrinsics.checkNotNull(map2);
            if (map2.containsKey(roomOwnerId) && !J4(room)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final void N4() {
        IMessageManager iMessageManager = this.c6;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(MessageType.ROOM_STATS.getWsMethod(), this.d6);
            IMessageManager iMessageManager2 = this.c6;
            if (iMessageManager2 != null) {
                iMessageManager2.stopMessage(false);
            }
            IMessageManager iMessageManager3 = this.c6;
            if (iMessageManager3 != null) {
                iMessageManager3.release();
            }
        }
        this.c6 = null;
    }

    public final void P4() {
        LottieAnimationView lottieAnimationView = this.i5;
        if (lottieAnimationView != null) {
            lottieAnimationView.clearAnimation();
        }
        LinearLayout linearLayout = this.f5;
        if (linearLayout != null) {
            BaseContent baseContent = this.C1;
            if (baseContent != null) {
                baseContent.getType();
            }
            linearLayout.setVisibility(8);
        }
        LottieAnimationView lottieAnimationView2 = this.i5;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setVisibility(8);
        }
        TextView textView = this.j5;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    @Override // X.InterfaceC20453814tx
    public final void destroy() {
        InterfaceC909240Zex interfaceC909240Zex = this.T5;
        if (interfaceC909240Zex != null) {
            interfaceC909240Zex.destroy();
        }
        IPaidLivePresenter iPaidLivePresenter = this.U5;
        if (iPaidLivePresenter != null) {
            iPaidLivePresenter.release();
        }
        N4();
        IMRevFeedViewManager iMRevFeedViewManager = this.h6;
        if (iMRevFeedViewManager != null && iMRevFeedViewManager.LJII()) {
            iMRevFeedViewManager.LJFF();
            Disposable disposable = iMRevFeedViewManager.k;
            if (disposable != null) {
                disposable.dispose();
            }
            IInteractFeedView iInteractFeedView = iMRevFeedViewManager.g;
            if (iInteractFeedView != null) {
                iInteractFeedView.reset();
            }
        }
    }

    @Override // X.InterfaceC20453814tx
    public final Rect getLocation() {
        int[] iArr = new int[2];
        Rect rect = new Rect();
        RemoteImageView remoteImageView = this.P4;
        if (remoteImageView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(remoteImageView, iArr);
            int i = iArr[0];
            rect.set(i, iArr[1], remoteImageView.getWidth() + i, iArr[1] + remoteImageView.getHeight());
        }
        return rect;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onAttachedToWindow() throws JSONException {
        IMLivePlayManager iMLivePlayManager;
        super.onAttachedToWindow();
        ChatRoomLiveStateManager chatRoomLiveStateManager = this.R5;
        if (chatRoomLiveStateManager != null && (iMLivePlayManager = chatRoomLiveStateManager.y) != null) {
            ((ArrayList) iMLivePlayManager.g).add(this);
            ChatRoomLiveStateManager chatRoomLiveStateManager2 = this.R5;
            if (chatRoomLiveStateManager2 != null) {
                chatRoomLiveStateManager2.f10667m = true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAttachedFromWindow: ");
            sb.append(this);
            StringBuilderCache.release(sb);
        }
        this.J5 = true;
        K4();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.AbstractViewOnClickListenerC1702500uIP
    public final void onDetachedFromWindow() {
        IMLivePlayManager iMLivePlayManager;
        super.onDetachedFromWindow();
        ChatRoomLiveStateManager chatRoomLiveStateManager = this.R5;
        if (chatRoomLiveStateManager != null && (iMLivePlayManager = chatRoomLiveStateManager.y) != null) {
            ((ArrayList) iMLivePlayManager.g).remove(this);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDetachedFromWindow: ");
            sb.append(this);
            StringBuilderCache.release(sb);
        }
        LottieAnimationView lottieAnimationView = this.a5;
        if (lottieAnimationView != null) {
            lottieAnimationView.clearAnimation();
        }
        LottieAnimationView lottieAnimationView2 = this.i5;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.clearAnimation();
        }
    }

    @Override // X.InterfaceC20453814tx
    public final void stop() {
        UrlModel roomCover = null;
        if (this.Z5 > 0) {
            L4(this, "livesdk_live_window_duration", null, null, 6);
            this.Z5 = 0L;
        }
        InterfaceC909240Zex interfaceC909240Zex = this.T5;
        if (interfaceC909240Zex != null) {
            interfaceC909240Zex.stop();
        }
        ShareLiveContent shareLiveContent = this.O5;
        if (shareLiveContent != null) {
            roomCover = shareLiveContent.getRoomCover();
        }
        q4(roomCover, "ShareLiveViewHolder7");
        this.W5 = false;
        IPaidLivePresenter iPaidLivePresenter = this.U5;
        if (iPaidLivePresenter != null) {
            iPaidLivePresenter.LIZIZ();
        }
        IMessageManager iMessageManager = this.c6;
        if (iMessageManager != null) {
            iMessageManager.stopMessage(false);
        }
        IMRevFeedViewManager iMRevFeedViewManager = this.h6;
        if (iMRevFeedViewManager != null) {
            iMRevFeedViewManager.LJIIIZ();
        }
    }

    public final String y4() {
        HashMap<String, Room> map;
        HashMap<String, C2249371CuC> map2;
        HashMap<String, C2249371CuC> map3;
        C2249371CuC c2249371CuC;
        String roomOwnerId = getRoomOwnerId();
        if (!this.G5 && (map = this.z5) != null && map.containsKey(roomOwnerId) && (map2 = this.B5) != null && map2.containsKey(roomOwnerId) && (map3 = this.B5) != null && (c2249371CuC = map3.get(roomOwnerId)) != null) {
            String strLIZLLL = c2249371CuC.LIZLLL();
            if (!TextUtils.isEmpty(strLIZLLL)) {
                return strLIZLLL;
            }
        }
        return "other";
    }

    public final String w4() {
        List<String> groupIdList;
        ShareLiveContent shareLiveContent = this.O5;
        if (shareLiveContent != null) {
            groupIdList = shareLiveContent.getGroupIdList();
        } else {
            groupIdList = null;
        }
        if (C1748690vUu.LIZIZ(groupIdList)) {
            return "group_live_cover";
        }
        if (H4()) {
            return "video_bar";
        }
        SessionInfo sessionInfo = this.n4;
        if (!(sessionInfo instanceof GroupSessionInfo)) {
            return "live_cover";
        }
        Intrinsics.checkNotNull(sessionInfo, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo");
        GroupSessionInfo groupSessionInfo = (GroupSessionInfo) sessionInfo;
        if (!Intrinsics.areEqual(groupSessionInfo.getGroupType(), "fans") && !Intrinsics.areEqual(groupSessionInfo.getGroupType(), "creator_fans")) {
            return "live_cover";
        }
        return "fansgroup_live_cover";
    }

    public final String x4() {
        HashMap<String, Room> map;
        HashMap<String, C2249371CuC> map2;
        HashMap<String, C2249371CuC> map3;
        C2249371CuC c2249371CuC;
        C0AZ4 c0az4LIZ;
        Integer numLIZ;
        String roomOwnerId = getRoomOwnerId();
        if (!this.G5 && (map = this.z5) != null && map.containsKey(roomOwnerId) && (map2 = this.B5) != null && map2.containsKey(roomOwnerId) && (map3 = this.B5) != null && (c2249371CuC = map3.get(roomOwnerId)) != null && (c0az4LIZ = c2249371CuC.LIZ()) != null && (numLIZ = c0az4LIZ.LIZ()) != null) {
            return String.valueOf(numLIZ.intValue());
        }
        return "";
    }

    @Override // X.InterfaceC20453814tx
    public final void play() {
        boolean z;
        String requestId;
        ShareLiveContent shareLiveContent = this.O5;
        if (shareLiveContent != null && shareLiveContent.getType() == 2104) {
            z = true;
        } else {
            z = false;
        }
        String roomId = null;
        if (z) {
            ShareLiveContent shareLiveContent2 = this.O5;
            if (shareLiveContent2 != null) {
                roomId = shareLiveContent2.getRoomId();
            }
            if (!Intrinsics.areEqual(roomId, E4())) {
                return;
            }
        }
        if (System.currentTimeMillis() - this.Y5 < 5000) {
            if (!this.b6) {
                TimonTransmit.android_view_View_postDelayed(this.itemView, new Runnable() { // from class: X.0ZqJ
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.t4();
                    }
                }, 150L);
                return;
            }
            return;
        }
        this.Y5 = System.currentTimeMillis();
        String roomOwnerId = getRoomOwnerId();
        if (roomOwnerId == null) {
            return;
        }
        LiveStateApi liveStateApiLJI = this.a6.LJI();
        String strValueOf = String.valueOf(331);
        Room room = this.V5;
        if (room == null || (requestId = room.getRequestId()) == null) {
            requestId = "";
        }
        liveStateApiLJI.checkUserLiveStatus(roomOwnerId, strValueOf, "0", "0", requestId, ProfileManager.VERSION, (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.ShareLiveViewHolder$checkLiveBlockState$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second, "", "").subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS906S0100000_22(this, 576), 32), new AConsumerS135S0100000_48((Function1) AFLambdaS365S0000000_12.get$arr$(394), 32));
    }

    public final void u4() throws NumberFormatException {
        long j;
        long j2;
        long pkId;
        long channelId;
        String roomId;
        InfoByBattleApi.LIZ.getClass();
        IBuilder iBuilderAddConverterFactory = RetrofitFactory.createIRetrofitFactorybyMonsterPlugin(false).createBuilder("https://webcast.amemv.com").addConverterFactory(PlatformAbility.LIZIZ.getLive().LJFF());
        if (ImNetMonitorReportSettings.LIZ()) {
            iBuilderAddConverterFactory.addInterceptor(new ImNetMonitorInterceptor());
        }
        Object objCreate = iBuilderAddConverterFactory.build().create(InfoByBattleApi.class);
        Intrinsics.checkNotNullExpressionValue(objCreate, "create(...)");
        InfoByBattleApi infoByBattleApi = (InfoByBattleApi) objCreate;
        String roomOwnerId = getRoomOwnerId();
        long toRoomId = 0;
        if (roomOwnerId != null) {
            j = Long.parseLong(roomOwnerId);
        } else {
            j = 0;
        }
        ShareLiveContent shareLiveContent = this.O5;
        if (shareLiveContent != null && (roomId = shareLiveContent.getRoomId()) != null) {
            j2 = Long.parseLong(roomId);
        } else {
            j2 = 0;
        }
        ShareLiveContent shareLiveContent2 = this.O5;
        if (shareLiveContent2 != null) {
            pkId = shareLiveContent2.getPkId();
        } else {
            pkId = 0;
        }
        ShareLiveContent shareLiveContent3 = this.O5;
        if (shareLiveContent3 != null) {
            channelId = shareLiveContent3.getChannelId();
        } else {
            channelId = 0;
        }
        ShareLiveContent shareLiveContent4 = this.O5;
        if (shareLiveContent4 != null) {
            toRoomId = shareLiveContent4.getToRoomId();
        }
        infoByBattleApi.fetchBattleInfo(j, j2, pkId, channelId, "fans_group_pk_message", toRoomId).subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS932S0100000_48(this, CameraPositionSearchWaitTime.DEFAULT), 32), new AConsumerS135S0100000_48((Function1) AFLambdaS365S0000000_12.get$arr$(395), 32));
    }

    public final void t4() {
        boolean z;
        String streamUrl;
        StreamUrl streamUrl2;
        C2249371CuC c2249371CuC;
        Integer numValueOf;
        Set set;
        String roomOwnerId = getRoomOwnerId();
        Room room = null;
        if (roomOwnerId != null) {
            HashMap<String, Room> map = this.z5;
            if (map != null) {
                room = map.get(roomOwnerId);
            }
            this.V5 = room;
        }
        Room room2 = this.V5;
        if (room2 == null || room2.getId() == 0 || J4(room2)) {
            return;
        }
        long id = room2.getId();
        if (room2.getStatus() == 4 || this.W5) {
            return;
        }
        ShareLiveContent shareLiveContent = this.O5;
        if (shareLiveContent != null && Intrinsics.areEqual(shareLiveContent.isSubCamera(), Boolean.TRUE)) {
            return;
        }
        ChatRoomLiveStateManager chatRoomLiveStateManager = this.R5;
        if (chatRoomLiveStateManager != null && (set = (Set) chatRoomLiveStateManager.k.getValue()) != null) {
            set.contains(String.valueOf(id));
        }
        LiveNearbyTVInfo liveNearbyTVInfo = room2.tvInfo;
        if (liveNearbyTVInfo != null && liveNearbyTVInfo.isIdle) {
            return;
        }
        HashMap<String, C2249371CuC> map2 = this.B5;
        if (map2 != null && (c2249371CuC = map2.get(roomOwnerId)) != null && (numValueOf = Integer.valueOf(c2249371CuC.LIZJ())) != null && (numValueOf.intValue() == 1 || numValueOf.intValue() == 2 || numValueOf.intValue() == 3)) {
            z = true;
        } else {
            z = false;
        }
        if (room2.getLiveRoomMode() == 3 && z) {
            return;
        }
        Map<String, Long> map3 = room2.linkMap;
        if (map3 != null && (map3.containsKey("8") || room2.linkMap.containsKey("12"))) {
            return;
        }
        this.W5 = true;
        this.Z5 = System.currentTimeMillis();
        ShareLiveContent shareLiveContent2 = this.O5;
        if (shareLiveContent2 != null && (streamUrl = shareLiveContent2.getStreamUrl()) != null && (!TextUtils.isEmpty(streamUrl))) {
            try {
                Gson gson = GsonHelper.get();
                if (gson != null && (streamUrl2 = (StreamUrl) gson.fromJson(streamUrl, StreamUrl.class)) != null) {
                    room2.setStreamUrl(streamUrl2);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.re.vh.l.sha19", "dopl", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("streamUrl:  ");
                sb.append(e);
                C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 12);
            }
        }
        InterfaceC909240Zex interfaceC909240Zex = this.T5;
        if (interfaceC909240Zex != null) {
            RoundCornerFrameLayout roundCornerFrameLayout = this.Q4;
            LivePlayerScene.LIZ.getClass();
            interfaceC909240Zex.LJJIJ(true, room2, roundCornerFrameLayout, LivePlayerScene.LJIILJJIL, new ALambdaS495S0200000_22(this, room2, 107));
        }
    }

    public final void K4() throws JSONException {
        HashMap<String, Boolean> map;
        Room room;
        String fromRequestId;
        boolean z;
        HashMap<String, Room> map2;
        String shopGuideId;
        Object obj;
        String str;
        Object obj2;
        String subScribePaidStatus;
        String roomOwnerId;
        HashMap<String, C2249371CuC> map3;
        C2249371CuC c2249371CuC;
        C409400Fuh c409400FuhLIZIZ;
        String str2;
        HashMap<String, Boolean> map4 = this.C5;
        String str3 = "";
        if (map4 != null) {
            String roomOwnerId2 = getRoomOwnerId();
            if (roomOwnerId2 == null) {
                roomOwnerId2 = "";
            }
            if (Intrinsics.areEqual(map4.get(roomOwnerId2), Boolean.TRUE)) {
                Message messageZ2 = Z2();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("sdk_share_card_show_");
                sb.append(I4());
                if (!C391090FEy.LIZ(messageZ2, StringBuilderCache.release(sb))) {
                    O4("sdk_share_card_show");
                }
            }
        }
        if (this.J5 && (map = this.C5) != null) {
            String roomOwnerId3 = getRoomOwnerId();
            if (roomOwnerId3 == null) {
                roomOwnerId3 = "";
            }
            if (Intrinsics.areEqual(map.get(roomOwnerId3), Boolean.TRUE)) {
                if (this.O5 != null) {
                    InterfaceC20666515nA shareService = C1027220cjF.LIZIZ().getShareService();
                    String strV4 = v4(false, true);
                    int conversationType = Z2().getConversationType();
                    String conversationId = Z2().getConversationId();
                    Intrinsics.checkNotNullExpressionValue(conversationId, "getConversationId(...)");
                    shareService.LJIJJLI(conversationType, strV4, "live", "fansgroup", conversationId);
                }
                ShareLiveContent shareLiveContent = this.O5;
                if (shareLiveContent != null && (roomOwnerId = shareLiveContent.getRoomOwnerId()) != null && (map3 = this.B5) != null && (c2249371CuC = map3.get(roomOwnerId)) != null && (c409400FuhLIZIZ = c2249371CuC.LIZIZ()) != null) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    eventMapBuilderNewBuilder.appendParam("enter_from", "chat");
                    eventMapBuilderNewBuilder.appendParam("room_id", shareLiveContent.getRoomId());
                    eventMapBuilderNewBuilder.appendParam("anchor_id", roomOwnerId);
                    SessionInfo sessionInfo = this.n4;
                    if (sessionInfo != null && sessionInfo.isSingleChat()) {
                        str2 = "private";
                    } else {
                        str2 = "group";
                    }
                    eventMapBuilderNewBuilder.appendParam("chat_type", str2);
                    eventMapBuilderNewBuilder.appendParam("from_user_id", Z2().getSender());
                    eventMapBuilderNewBuilder.appendParam("to_user_id", C0FQE.LIZ());
                    eventMapBuilderNewBuilder.appendParam("conversation_id", Z2().getConversationShortId());
                    eventMapBuilderNewBuilder.appendParam("product_id", c409400FuhLIZIZ.LIZ());
                    eventMapBuilderNewBuilder.appendParam("poi_device_samecity", c409400FuhLIZIZ.LIZIZ());
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("im_life_live_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.ShareLiveViewHolder", "com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.ShareLiveViewHolder", "reportLifeServiceProductShow", "()V", "0");
                }
                String roomOwnerId4 = null;
                L4(this, "livesdk_live_sharecard_show", this.O5, null, 4);
                HashMap map5 = new HashMap();
                String str4 = "0";
                if (this.C1 != null) {
                    ShareLiveContent shareLiveContent2 = this.O5;
                    if (shareLiveContent2 == null || shareLiveContent2.getPaidType() != 1) {
                        obj = "0";
                    } else {
                        obj = ProfileManager.VERSION;
                    }
                    map5.put("is_paidlive", obj);
                    ShareLiveContent shareLiveContent3 = this.O5;
                    if (shareLiveContent3 != null && shareLiveContent3.getViewRight() == 9) {
                        str = "vmember";
                    } else {
                        ShareLiveContent shareLiveContent4 = this.O5;
                        if (shareLiveContent4 != null && shareLiveContent4.getViewRight() == 0) {
                            str = "try";
                        } else {
                            str = "regular";
                        }
                    }
                    map5.put("watch_paidlive_status", str);
                    ShareLiveContent shareLiveContent5 = this.O5;
                    if (shareLiveContent5 == null || !shareLiveContent5.isSubScribeRoom()) {
                        obj2 = "0";
                    } else {
                        obj2 = ProfileManager.VERSION;
                    }
                    map5.put("is_member_live", obj2);
                    ShareLiveContent shareLiveContent6 = this.O5;
                    if (shareLiveContent6 == null || (subScribePaidStatus = shareLiveContent6.getSubScribePaidStatus()) == null) {
                        subScribePaidStatus = "";
                    }
                    map5.put("watch_member_live_status", subScribePaidStatus);
                }
                ShareLiveContent shareLiveContent7 = this.O5;
                if (shareLiveContent7 != null) {
                    map5.put("from_request_id", String.valueOf(shareLiveContent7.getFromRequestId()));
                    GetShopGuideInfoResponse getShopGuideInfoResponse = ShareLiveContent.shopGuideInfoRecord;
                    if (getShopGuideInfoResponse != null && Intrinsics.areEqual(getShopGuideInfoResponse.isShopGuide(), Boolean.TRUE)) {
                        str4 = ProfileManager.VERSION;
                    }
                    map5.put("is_from_shopping_guide", str4);
                    GetShopGuideInfoResponse getShopGuideInfoResponse2 = ShareLiveContent.shopGuideInfoRecord;
                    if (getShopGuideInfoResponse2 != null && (shopGuideId = getShopGuideInfoResponse2.getShopGuideId()) != null) {
                        str3 = shopGuideId;
                    }
                    map5.put("shopping_guide_id", str3);
                    String lifeExtraInfo = shareLiveContent7.getLifeExtraInfo();
                    if (lifeExtraInfo != null && lifeExtraInfo.length() != 0) {
                        map5.put("life_extra_info", lifeExtraInfo);
                    }
                }
                if (getRoomOwnerId() != null && (map2 = this.z5) != null) {
                    room = map2.get(getRoomOwnerId());
                    if (room != null && room.isMergeVSRoom()) {
                        LiveVSLog.p.getClass();
                        map5.putAll(C930870aDq.LIZIZ(room).LIZ());
                    }
                } else {
                    room = null;
                }
                BtmSDK btmSDK = BtmSDK.INSTANCE;
                BtmItemBuilder btmItemBuilder = new BtmItemBuilder("c73904.d263090", null);
                btmItemBuilder.withView(this.t5);
                map5.put("btm_id", btmSDK.obtainEventBtmParams(btmItemBuilder.build()));
                if (!I4() && !TextUtils.isEmpty(E4())) {
                    String strE4 = E4();
                    ShareLiveContent shareLiveContent8 = this.O5;
                    if (shareLiveContent8 != null) {
                        roomOwnerId4 = shareLiveContent8.getRoomOwnerId();
                    }
                    String strW4 = w4();
                    String ecomInfo = B4();
                    String couponType = x4();
                    long sender = Z2().getSender();
                    Intrinsics.checkNotNullParameter(ecomInfo, "ecomInfo");
                    Intrinsics.checkNotNullParameter(couponType, "couponType");
                    if (room == null) {
                        z = false;
                    } else {
                        LiveOuterService.LLLLLLIL().LLIIIJ();
                        C921650Zyy c921650Zyy = C921650Zyy.LIZ;
                        LiveLogParam liveLogParamFromRoom = LiveLogParamUtilKt.fromRoom(LiveLogParam.LJIIIZ, room);
                        long jSafeToLong = IMExtKt.safeToLong(strE4);
                        if (jSafeToLong == null) {
                            jSafeToLong = 0L;
                        }
                        liveLogParamFromRoom.LIZJ = jSafeToLong;
                        liveLogParamFromRoom.LIZLLL = roomOwnerId4;
                        liveLogParamFromRoom.LIZ = "chat";
                        if (TextUtils.isEmpty(strW4)) {
                            strW4 = "live_cover";
                        }
                        liveLogParamFromRoom.LIZIZ = strW4;
                        liveLogParamFromRoom.LJ = "click";
                        ShareLiveContent shareLiveContent9 = this.O5;
                        if (shareLiveContent9 != null) {
                            fromRequestId = shareLiveContent9.getFromRequestId();
                        } else {
                            fromRequestId = null;
                        }
                        liveLogParamFromRoom.LJFF = fromRequestId;
                        liveLogParamFromRoom.LIZJ("_params_live_platform", "live");
                        liveLogParamFromRoom.LIZJ("from_user_id", String.valueOf(sender));
                        liveLogParamFromRoom.LIZJ("ecom_info", ecomInfo);
                        if (couponType.length() != 0) {
                            liveLogParamFromRoom.LIZJ("coupon_type", couponType);
                        }
                        liveLogParamFromRoom.LIZJ("is_with_cover", ProfileManager.VERSION);
                        liveLogParamFromRoom.LIZJ("chat_type", C1854550yFe.LJJ(this.n4));
                        liveLogParamFromRoom.LIZLLL(map5);
                        try {
                            PageFinder pageFinderVia = PageFinder.via(ActivityStack.getTopActivity());
                            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
                            Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("c0.d0", pageFinderVia);
                            if (mapCreateReportParams.isEmpty()) {
                                PageFinder pageFinderVia2 = PageFinder.via(ActivityStack.getTopActivity());
                                Intrinsics.checkNotNullExpressionValue(pageFinderVia2, "via(...)");
                                mapCreateReportParams = btmSDK.createReportParams("a1128.b3295.c0.d0", pageFinderVia2);
                            }
                            for (Map.Entry<String, Object> entry : mapCreateReportParams.entrySet()) {
                                String key = entry.getKey();
                                Object value = entry.getValue();
                                if (key != null && value != null) {
                                    liveLogParamFromRoom.LIZJ(key, value.toString());
                                }
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.re.vh.l.sha19", "shlivmssne", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        c921650Zyy.LIZJ(liveLogParamFromRoom);
                        z = false;
                    }
                    this.J5 = z;
                }
            }
        }
    }

    public final void r4() {
        Set<Long> set;
        String str;
        Room room;
        Room room2;
        ViewGroup.LayoutParams layoutParams;
        UrlModel roomCover;
        ShareLiveContent shareLiveContent;
        LivePlayerView playerView;
        ILivePlayerClient client;
        ShareLiveContent shareLiveContent2;
        ViewGroup viewGroup;
        HashMap<String, C2249371CuC> map;
        BaseContent baseContent;
        boolean z = false;
        this.I5 = false;
        if (this.C1 == null) {
            IMLog.LIZJ("bindRoomInfo content null");
            return;
        }
        String roomOwnerId = getRoomOwnerId();
        if (roomOwnerId != null && roomOwnerId.length() != 0) {
            HashMap<String, Room> map2 = this.z5;
            UrlModel roomCover2 = null;
            if (map2 != null && map2.containsKey(roomOwnerId)) {
                HashMap<String, Room> map3 = this.z5;
                if (map3 != null) {
                    room2 = map3.get(roomOwnerId);
                } else {
                    room2 = null;
                }
                if (J4(room2)) {
                    s4(room2);
                } else {
                    Intrinsics.checkNotNull(room2);
                    LinearLayout linearLayout = this.T4;
                    if (linearLayout != null) {
                        linearLayout.setVisibility(8);
                    }
                    ViewGroup viewGroup2 = this.t5;
                    if (viewGroup2 != null) {
                        viewGroup2.setVisibility(8);
                    }
                    ViewGroup viewGroup3 = this.s5;
                    if (viewGroup3 != null) {
                        viewGroup3.setVisibility(8);
                    }
                    TextView textView = this.k5;
                    if (textView != null) {
                        textView.setVisibility(8);
                    }
                    TextView textView2 = this.w5;
                    if (textView2 != null) {
                        textView2.setVisibility(8);
                    }
                    RemoteImageView remoteImageView = this.x5;
                    if (remoteImageView != null) {
                        remoteImageView.setVisibility(8);
                    }
                    RemoteImageView remoteImageView2 = this.y5;
                    if (remoteImageView2 != null) {
                        remoteImageView2.setVisibility(8);
                    }
                    DmtTextView dmtTextView = this.m5;
                    if (dmtTextView != null) {
                        dmtTextView.setText("点击加入");
                    }
                    o4(room2);
                    View view = this.S4;
                    if (view != null) {
                        layoutParams = view.getLayoutParams();
                        if (layoutParams != null) {
                            Context context = this.itemView.getContext();
                            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                            layoutParams.height = ZoomUtils.LJI(context, 100);
                        }
                    } else {
                        layoutParams = null;
                    }
                    View view2 = this.S4;
                    if (view2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view2, layoutParams);
                    }
                    View view3 = this.S4;
                    if (view3 != null) {
                        view3.setBackgroundResource(R.drawable.im_share_live_card_bg_radius);
                    }
                    View view4 = this.S4;
                    if (view4 != null) {
                        view4.setVisibility(0);
                    }
                    if (!this.G5 && !H4() && (map = this.B5) != null && map.containsKey(roomOwnerId) && ((baseContent = this.C1) == null || baseContent.getType() != 2104)) {
                        this.i6 = true;
                    }
                    View view5 = this.F5;
                    if (view5 != null) {
                        ViewParent parent = view5.getParent();
                        if ((parent instanceof ViewGroup) && (viewGroup = (ViewGroup) parent) != null) {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, this.F5);
                        }
                    }
                    if (this.G5 && this.F5 != null && !this.H5) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("isPkShare ");
                        sb.append(this.G5);
                        sb.append(" isPkFinished ");
                        sb.append(this.H5);
                        IMLog.i(StringBuilderCache.release(sb));
                        ViewGroup viewGroup4 = this.N4;
                        if (viewGroup4 != null) {
                            viewGroup4.addView(this.F5, 2);
                        }
                        this.I5 = true;
                    } else if (room2.getCover() != null) {
                        if (H4() || ((shareLiveContent = this.O5) != null && Intrinsics.areEqual(shareLiveContent.isSubCamera(), Boolean.TRUE))) {
                            ShareLiveContent shareLiveContent3 = this.O5;
                            if (shareLiveContent3 != null) {
                                roomCover = shareLiveContent3.getRoomCover();
                            } else {
                                roomCover = null;
                            }
                        } else {
                            roomCover = new UrlModel();
                            ImageModel cover = room2.getCover();
                            Intrinsics.checkNotNull(cover);
                            roomCover.setUri(cover.getUri());
                            ImageModel cover2 = room2.getCover();
                            Intrinsics.checkNotNull(cover2);
                            roomCover.setUrlList(cover2.getUrls());
                        }
                        q4(roomCover, "ShareLiveViewHolder3");
                    }
                    if (room2.getCover() != null) {
                        if (H4() || ((shareLiveContent2 = this.O5) != null && Intrinsics.areEqual(shareLiveContent2.isSubCamera(), Boolean.TRUE))) {
                            ShareLiveContent shareLiveContent4 = this.O5;
                            if (shareLiveContent4 != null) {
                                roomCover2 = shareLiveContent4.getRoomCover();
                            }
                        } else {
                            roomCover2 = new UrlModel();
                            ImageModel cover3 = room2.getCover();
                            Intrinsics.checkNotNull(cover3);
                            roomCover2.setUri(cover3.getUri());
                            ImageModel cover4 = room2.getCover();
                            Intrinsics.checkNotNull(cover4);
                            roomCover2.setUrlList(cover4.getUrls());
                        }
                        q4(roomCover2, "ShareLiveViewHolder8");
                    }
                    S4(room2);
                    InterfaceC909240Zex interfaceC909240Zex = this.T5;
                    if (interfaceC909240Zex != null && (playerView = interfaceC909240Zex.getPlayerView()) != null && (client = playerView.getClient()) != null && client.isPlaying()) {
                        G4(client);
                    }
                }
                z = true;
            } else {
                s4(null);
            }
            long msgId = Z2().getMsgId();
            if (z && msgId != 0 && (set = this.E5) != null) {
                Intrinsics.checkNotNull(set);
                if (!set.contains(Long.valueOf(msgId))) {
                    EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                    String roomOwnerId2 = getRoomOwnerId();
                    HashMap<String, Room> map4 = this.z5;
                    if (!TextUtils.isEmpty(roomOwnerId2) && map4 != null && map4.containsKey(roomOwnerId2) && (room = map4.get(roomOwnerId2)) != null && room.getId() != 0) {
                        str = "live";
                    } else {
                        str = "end";
                    }
                    eventMapBuilderNewBuilder.appendParam("show_type", str);
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_share_chat_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.ShareLiveViewHolder", "com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.ShareLiveViewHolder", "logShareLiveShow", "()V", "0");
                    Set<Long> set2 = this.E5;
                    if (set2 != null) {
                        set2.add(Long.valueOf(msgId));
                    }
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0uIN] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0uIO] */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void s3() {
        super.s3();
        this.N5 = this.itemView.getContext();
        this.M4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.rl5);
        this.N4 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content);
        this.O4 = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.content_container);
        this.P4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.e33);
        this.Q4 = (RoundCornerFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.pr2);
        this.R4 = (RoundCornerFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.tfm);
        this.S4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.x4c);
        this.T4 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.a_x_res_0x7f0a0c61);
        this.U4 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.b4q);
        this.V4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.b97);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.r2f);
        this.W4 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.k_w_res_0x7f0a4ccd);
        this.X4 = (RoundCornerFrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.k_x_res_0x7f0a4cce);
        this.Y4 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.v4__res_0x7f0a90bb);
        this.Z4 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.pue);
        this.a5 = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._0zb_res_0x7f0aaf77);
        this.b5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._01v_res_0x7f0aafdb);
        this.c5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._0bf_res_0x7f0aab9d);
        this.d5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._2d0_res_0x7f0ab8a9);
        this.e5 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o2e);
        this.f5 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o2f);
        this.g5 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.b77);
        this.h5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.b8__res_0x7f0a127c);
        this.i5 = (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.b9f);
        this.j5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.e41);
        this.k5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3t6_res_0x7f0ac18a);
        this.l5 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o21);
        this.m5 = (DmtTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.dcm);
        this.n5 = (LinearLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o2g);
        this.o5 = (LiveMarketBottomCard) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o2b);
        this.p5 = (LiveLifeServiceBottomCard) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o7t);
        final ViewStub viewStub = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o37);
        this.q5 = new ExViewStub(viewStub) { // from class: X.0uIN
            @Override // com.ss.android.ugc.exview.ExViewStub
            public final int layoutDesc() {
                return R.layout.__res_0x7f0d1c34;
            }

            @Override // com.ss.android.ugc.exview.ExViewStub
            public final void init(View parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.fx1);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tv_name);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.fx2);
            }
        };
        final ViewStub viewStub2 = (ViewStub) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id.o90);
        this.r5 = new ExViewStub(viewStub2) { // from class: X.0uIO
            @Override // com.ss.android.ugc.exview.ExViewStub
            public final int layoutDesc() {
                return R.layout.__res_0x7f0d1c37;
            }

            @Override // com.ss.android.ugc.exview.ExViewStub
            public final void init(View parentView) {
                Intrinsics.checkNotNullParameter(parentView, "parentView");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tfe);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tfz);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parentView, R.id.tfb);
            }
        };
        this.s5 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3tz_res_0x7f0ac183);
        this.t5 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3t1_res_0x7f0ac185);
        this.u5 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3ty_res_0x7f0ac182);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3t2_res_0x7f0ac186);
        this.v5 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3t0_res_0x7f0ac184);
        this.w5 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3t5_res_0x7f0ac189);
        this.x5 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3t3_res_0x7f0ac187);
        this.y5 = (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.itemView, R.id._3t4_res_0x7f0ac188);
        if (this.D5 == null) {
            View itemView = this.itemView;
            Intrinsics.checkNotNullExpressionValue(itemView, "itemView");
            ShareLiveStateController shareLiveStateController = new ShareLiveStateController(itemView);
            this.D5 = shareLiveStateController;
            shareLiveStateController.j = "paid_live_data_private_letter";
        }
        TextView textView = this.W4;
        if (textView != null) {
            C1707880uR5.LIZLLL(textView);
        }
    }

    public final void G4(ILivePlayerClient iLivePlayerClient) {
        IPaidLivePresenter iPaidLivePresenter;
        if (this.U5 == null) {
            S4(this.V5);
        }
        IPaidLivePresenter iPaidLivePresenter2 = this.U5;
        if (iPaidLivePresenter2 != null) {
            iPaidLivePresenter2.LJ(false);
        }
        if (iLivePlayerClient != null && (iPaidLivePresenter = this.U5) != null) {
            iPaidLivePresenter.LJFF(iLivePlayerClient, Boolean.TRUE);
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final void i4(Message msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        ContentViewContainer contentViewContainer = this.x;
        if (contentViewContainer != null) {
            contentViewContainer.LIZIZ(MessageCellStyleHelper.LIZ(this.g2).LJIIJ);
        }
    }

    public final void p4(Room roomStruct) {
        Intrinsics.checkNotNullParameter(roomStruct, "roomStruct");
        if (J4(roomStruct)) {
            s4(roomStruct);
        } else {
            o4(roomStruct);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0035  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void T4(boolean r5) {
        /*
            r4 = this;
            r3 = 0
            if (r5 == 0) goto L35
            com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent r0 = r4.O5
            r2 = 1
            if (r0 == 0) goto L35
            java.util.List r1 = r0.getGroupIdList()
            if (r1 == 0) goto L35
            com.bytedance.im.core.model.Message r0 = r4.Z2()
            java.lang.String r0 = r0.getConversationId()
            boolean r0 = r1.contains(r0)
            if (r0 != r2) goto L35
        L1c:
            android.view.View r1 = r4.c5
            if (r1 == 0) goto L26
            if (r2 == 0) goto L32
            r0 = 0
        L23:
            r1.setVisibility(r0)
        L26:
            android.widget.TextView r0 = r4.d5
            if (r0 == 0) goto L31
            if (r2 != 0) goto L2e
            r3 = 8
        L2e:
            r0.setVisibility(r3)
        L31:
            return
        L32:
            r0 = 8
            goto L23
        L35:
            r2 = 0
            goto L1c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.ShareLiveViewHolder.T4(boolean):void");
    }

    public static String C4(Room room) {
        ImageModel cover;
        if (room != null && room.getCover() != null && (cover = room.getCover()) != null && cover.getUrls() != null) {
            ImageModel cover2 = room.getCover();
            Intrinsics.checkNotNull(cover2);
            if (cover2.getUrls().size() > 0) {
                ImageModel cover3 = room.getCover();
                Intrinsics.checkNotNull(cover3);
                if (cover3.getUrls().get(0) != null) {
                    ImageModel cover4 = room.getCover();
                    Intrinsics.checkNotNull(cover4);
                    return cover4.getUrls().get(0);
                }
                return "";
            }
            return "";
        }
        return "";
    }

    public final boolean J4(Room room) {
        String roomId;
        if (room == null || room.getId() == 0) {
            return true;
        }
        ShareLiveContent shareLiveContent = this.O5;
        List<String> groupIdList = null;
        if (shareLiveContent != null) {
            roomId = shareLiveContent.getRoomId();
        } else {
            roomId = null;
        }
        if (!Intrinsics.areEqual(roomId, E4())) {
            return true;
        }
        ShareLiveContent shareLiveContent2 = this.O5;
        if (shareLiveContent2 != null) {
            groupIdList = shareLiveContent2.getGroupIdList();
        }
        if (C1748690vUu.LIZIZ(groupIdList)) {
            Intrinsics.checkNotNull(groupIdList);
            if (!groupIdList.contains(Z2().getConversationId())) {
                return true;
            }
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(Z2().getConversationId());
            C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
            if (c1838840xqJ.LIZJ().LJIIJ(conversationLJII) || c1838840xqJ.LIZJ().LJI(conversationLJII) != 0) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final void M4(LifecycleOwner lifecycleOwner) {
        LivePlayerView playerView;
        ILivePlayerClient client;
        IRoomEventHub eventHub;
        InterfaceC909240Zex interfaceC909240Zex = this.T5;
        if (interfaceC909240Zex != null && (playerView = interfaceC909240Zex.getPlayerView()) != null && (client = playerView.getClient()) != null && (eventHub = client.getEventHub()) != null) {
            eventHub.getVideoSizeChanged().observe(lifecycleOwner, new AObjectS160S0100000_22(this, ReportExperiment.MASK_REPORT));
            eventHub.getFirstFrame().observe(lifecycleOwner, new C567060M5t(new ALambdaS932S0100000_48(this, 201)));
            eventHub.getPlayComplete().observe(lifecycleOwner, new C567060M5t(new ALambdaS906S0100000_22(this, 578)));
            eventHub.getPlayerMediaError().observe(lifecycleOwner, new C567060M5t(AFLambdaS407S0000000_48.get$arr$(68)));
        }
    }

    public final void R4(int i) {
        ViewGroup.LayoutParams layoutParams;
        int iLJI;
        LottieAnimationView lottieAnimationView = this.a5;
        if (lottieAnimationView != null) {
            lottieAnimationView.clearAnimation();
        }
        LinearLayout linearLayout = this.Y4;
        if (linearLayout != null) {
            linearLayout.setVisibility(i);
        }
        LottieAnimationView lottieAnimationView2 = this.a5;
        if (lottieAnimationView2 != null) {
            lottieAnimationView2.setVisibility(i);
        }
        TextView textView = this.b5;
        if (textView != null) {
            textView.setVisibility(i);
        }
        TextView textView2 = this.b5;
        if (textView2 != null) {
            textView2.setText("直播中");
        }
        TextView textView3 = this.b5;
        ViewGroup.MarginLayoutParams marginLayoutParams = null;
        if (textView3 != null) {
            layoutParams = textView3.getLayoutParams();
        } else {
            layoutParams = null;
        }
        if ((layoutParams instanceof LinearLayout.LayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
            if (I4()) {
                iLJI = 0;
            } else {
                Context context = this.itemView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                iLJI = ZoomUtils.LJI(context, 4);
            }
            marginLayoutParams.setMarginStart(iLJI);
        }
        TextView textView4 = this.b5;
        if (textView4 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(textView4, marginLayoutParams);
        }
    }

    public final void S4(Room room) {
        if (this.U5 == null) {
            this.U5 = LiveOuterService.LLLLLLIL().LJIL();
        }
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iLJI = ZoomUtils.LJI(context, 12);
        RoundCornerFrameLayout roundCornerFrameLayout = this.X4;
        if (roundCornerFrameLayout != null) {
            roundCornerFrameLayout.LIZ(iLJI, iLJI, iLJI, iLJI);
        }
        if (room != null) {
            HashMap<String, String> hashMap = LiveLogParamUtilKt.fromRoom(LiveLogParam.LJIIIZ, room).toHashMap();
            hashMap.putAll(this.g6);
            hashMap.put("from_content_type", "others");
            TicketData ticketInfo = room.getTicketInfo();
            if (ticketInfo != null) {
                hashMap.put("from_content_id", String.valueOf(ticketInfo.ticketId));
            }
            this.g6 = hashMap;
        }
        IPaidLivePresenter iPaidLivePresenter = this.U5;
        if (iPaidLivePresenter != null) {
            IPaidLivePresenter.DefaultImpls.bindData$default(iPaidLivePresenter, room, this.X4, false, this.g6, this.f6, 4, null, this.e6, null, 256, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v10, types: [X.0Zf8] */
    /* JADX WARN: Type inference failed for: r0v11, types: [com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.ShareLiveViewHolder$paidLiveCallback$1] */
    public ShareLiveViewHolder(View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.H5 = true;
        this.P5 = 3L;
        this.Q5 = LazyKt__LazyJVMKt.lazy(new ALambdaS879S0100000_48(this, 220));
        this.S5 = (AdapterController) InjectionViewModelKt.LIZJ(this, "DelegateAdapter");
        LiveStateManagerV2 liveStateManagerV2LLLIILIL = LiveOuterService.LLLLLLIL().LLLIILIL();
        Intrinsics.checkNotNullExpressionValue(liveStateManagerV2LLLIILIL, "getLiveStateManagerV2(...)");
        this.a6 = liveStateManagerV2LLLIILIL;
        this.d6 = C909340Zf7.a;
        this.e6 = new C07V1() { // from class: X.0Zf8
            @Override // X.C07V1
            public final void LIZ(IPaidLiveMessageListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                IMessageManager iMessageManager = this.LIZ.c6;
                if (iMessageManager != null) {
                    iMessageManager.addMessageListener(MessageType.PAID_LIVE_DATA_MESSAGE.getIntType(), listener);
                }
                IMessageManager iMessageManager2 = this.LIZ.c6;
                if (iMessageManager2 != null) {
                    iMessageManager2.addMessageListener(MessageType.PAID_LIVE_TYPE_MODIFY_MESSAGE.getIntType(), listener);
                }
            }

            @Override // X.C07V1
            public final void LIZIZ(IPaidLiveMessageListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                IMessageManager iMessageManager = this.LIZ.c6;
                if (iMessageManager != null) {
                    iMessageManager.removeMessageListener(MessageType.PAID_LIVE_DATA_MESSAGE.getIntType(), listener);
                }
                IMessageManager iMessageManager2 = this.LIZ.c6;
                if (iMessageManager2 != null) {
                    iMessageManager2.removeMessageListener(MessageType.PAID_LIVE_TYPE_MODIFY_MESSAGE.getIntType(), listener);
                }
            }
        };
        this.f6 = new PaidLiveCallback() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.ShareLiveViewHolder$paidLiveCallback$1
            @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
            public final void LLJJ(Bundle bundle) {
            }

            @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
            public final void refreshStreamUrl(IRoom iRoom) {
                Room room;
                ShareLiveViewHolder shareLiveViewHolder;
                InterfaceC909240Zex interfaceC909240Zex;
                if ((iRoom instanceof Room) && (room = (Room) iRoom) != null && (interfaceC909240Zex = (shareLiveViewHolder = this.a).T5) != null) {
                    LivePlayerScene.LIZ.getClass();
                    interfaceC909240Zex.LJJIIZ(true, LivePlayerScene.LJIILJJIL, room, shareLiveViewHolder.Q4, "paid_live_refresh_stream", new ALambdaS906S0100000_22(shareLiveViewHolder, 577));
                }
            }

            @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
            public final void LIZ(int i, Long l, String str, boolean z) {
                if (!TextUtils.isEmpty(str)) {
                    TextView textView = this.a.W4;
                    if (textView != null) {
                        textView.setText(str);
                    }
                    TextView textView2 = this.a.W4;
                    if (textView2 != null) {
                        C1707880uR5.LJFF(textView2);
                    }
                    this.a.R4(8);
                    return;
                }
                TextView textView3 = this.a.W4;
                if (textView3 == null) {
                    return;
                }
                C1707880uR5.LIZLLL(textView3);
            }
        };
        this.g6 = MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_method", "live_cover"), TuplesKt.to("enter_from_merge", "chat"), TuplesKt.to("ticket_entrance", "paidlive_window_tryend_card"));
        this.j6 = "";
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ChatRoomLiveStateManager chatRoomLiveStateManager = (ChatRoomLiveStateManager) InjectionViewModelKt.LIZIZ(context, "live_state_manager");
        this.R5 = chatRoomLiveStateManager;
        if (chatRoomLiveStateManager != null) {
            chatRoomLiveStateManager.LJFF(this);
            chatRoomLiveStateManager.l = "paid_live_data_private_letter";
        }
        this.T5 = LiveOuterService.LLLLLLIL().LJZI(null);
        LiveMarketBottomCard liveMarketBottomCard = this.o5;
        if (liveMarketBottomCard != null) {
            liveMarketBottomCard.setChatRoomLiveStateManager(chatRoomLiveStateManager);
        }
        LiveLifeServiceBottomCard liveLifeServiceBottomCard = this.p5;
        if (liveLifeServiceBottomCard != null) {
            liveLifeServiceBottomCard.setLiveStateManager(chatRoomLiveStateManager);
        }
    }

    public final void O4(String str) {
        String conversationId;
        String str2;
        String str3;
        String roomOwnerId;
        String str4;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        SessionInfo sessionInfo = this.n4;
        String roomId = null;
        if (sessionInfo == null || (conversationId = sessionInfo.getSingleChatFromUserId()) == null) {
            SessionInfo sessionInfo2 = this.n4;
            if (sessionInfo2 != null) {
                conversationId = sessionInfo2.getConversationId();
            } else {
                conversationId = null;
            }
        }
        eventMapBuilderNewBuilder.appendParam("to_user_id", conversationId);
        SessionInfo sessionInfo3 = this.n4;
        if (sessionInfo3 != null && sessionInfo3.isSingleChat()) {
            str2 = "private";
        } else {
            str2 = "group";
        }
        eventMapBuilderNewBuilder.appendParam("chat_type", str2);
        eventMapBuilderNewBuilder.appendParam("conversation_id", Z2().getConversationShortId());
        eventMapBuilderNewBuilder.appendParam("message_id", Z2().getMsgId());
        eventMapBuilderNewBuilder.appendParam("scene_type", "live");
        eventMapBuilderNewBuilder.appendParam("card_key", "share_live");
        ShareLiveContent shareLiveContent = this.O5;
        if (shareLiveContent != null && shareLiveContent.getType() == 2104) {
            str3 = "share_live_with_chat";
        } else {
            str3 = "share_live_normal";
        }
        eventMapBuilderNewBuilder.appendParam("card_type", str3);
        ShareLiveContent shareLiveContent2 = this.O5;
        if (shareLiveContent2 != null) {
            roomOwnerId = shareLiveContent2.getRoomOwnerId();
        } else {
            roomOwnerId = null;
        }
        eventMapBuilderNewBuilder.appendParam("author_id", roomOwnerId);
        ShareLiveContent shareLiveContent3 = this.O5;
        if (shareLiveContent3 != null) {
            roomId = shareLiveContent3.getRoomId();
        }
        eventMapBuilderNewBuilder.appendParam("room_id", roomId);
        if (I4()) {
            str4 = "off";
        } else {
            str4 = "on";
        }
        eventMapBuilderNewBuilder.appendParam("live_status", str4);
        TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.ShareLiveViewHolder", "com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.ShareLiveViewHolder", "reportShareCard", "(Ljava/lang/String;)V", "0");
    }

    public final void o4(Room room) {
        ViewGroup.LayoutParams layoutParams;
        PaidLiveData paidLiveData;
        User owner;
        SessionInfo sessionInfo;
        ShareLiveContent shareLiveContent;
        R4(0);
        LinearLayout linearLayout = this.T4;
        if (linearLayout != null) {
            linearLayout.setVisibility(0);
        }
        P4();
        Q4();
        LinearLayout linearLayout2 = this.Z4;
        if (linearLayout2 != null) {
            linearLayout2.setBackgroundResource(R.drawable.im_share_live_top_run_bg_gray);
        }
        LottieAnimationView lottieAnimationView = this.a5;
        if (lottieAnimationView != null) {
            lottieAnimationView.setBackgroundResource(R.drawable.im_share_live_top_lottie_run_bg);
            LottieAnimationView lottieAnimationView2 = this.a5;
            if (lottieAnimationView2 != null) {
                TimonTransmit.android_view_View_post(lottieAnimationView2, new Runnable() { // from class: X.1Cew
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        LottieAnimationView lottieAnimationView3 = this.a.a5;
                        if (lottieAnimationView3 != null) {
                            lottieAnimationView3.playAnimation();
                        }
                    }
                });
            }
        }
        if (FlsExpServiceImpl.LJIIJ().canCreateFlsRoom() && room != null && (((paidLiveData = room.paidLiveData) == null || paidLiveData.paidType != 1) && !room.isPaidSubscribeRoom() && !room.isOfficialChannelRoom && room.getLiveRoomMode() != 5 && (((owner = room.getOwner()) == null || owner.getSecret() != 1) && room.getId() != 0 && (((sessionInfo = this.n4) == null || !sessionInfo.isGroupChat() || sessionInfo.groupDisableVoipEntranceReason() == NoEntranceReason.ENABLE) && ((shareLiveContent = this.O5) == null || !Intrinsics.areEqual(shareLiveContent.isSubCamera(), Boolean.TRUE)))))) {
            this.K5 = 1;
        }
        F4();
        LinearLayout linearLayout3 = this.T4;
        Context context = this.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iLJI = ZoomUtils.LJI(context, 0);
        if (linearLayout3 != null) {
            layoutParams = linearLayout3.getLayoutParams();
        } else {
            layoutParams = null;
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.setMarginEnd(iLJI);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout3, marginLayoutParams);
        BaseContent baseContent = this.C1;
        if (baseContent != null && baseContent.getType() == 2104) {
            TextView textView = this.b5;
            if (textView != null) {
                textView.setText("直播中·边看边聊");
            }
        } else {
            TextView textView2 = this.b5;
            if (textView2 != null) {
                textView2.setText(C817760Vvn.LJFF(R.string.__res_0x7f114ce4));
            }
        }
        T4(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x01a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void s4(com.bytedance.android.livesdkapi.depend.model.live.Room r7) {
        /*
            Method dump skipped, instructions count: 436
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.ShareLiveViewHolder.s4(com.bytedance.android.livesdkapi.depend.model.live.Room):void");
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    public final InterfaceC1709500uTh P3(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        final boolean z = this.u2;
        return new C575070MaE(message, baseContent, this, context, z) { // from class: X.0uMB
            public final /* synthetic */ ShareLiveViewHolder LJIIIZ;

            @Override // X.C575070MaE, X.InterfaceC1709500uTh
            public final boolean LJIIL() {
                ShareLiveContent shareLiveContent = this.LJIIIZ.O5;
                boolean z2 = false;
                if (shareLiveContent != null && shareLiveContent.getType() == 2104) {
                    z2 = true;
                }
                return !z2;
            }

            {
                Intrinsics.checkNotNull(context);
            }
        };
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC579400MhD
    public final InterfaceC1709710uU2 provideHandler(final Message message, final BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        final Context context = this.itemView.getContext();
        return new DefaultLongClickHandler(baseContent, this, context) { // from class: X.0uMA
            public final /* synthetic */ ShareLiveViewHolder LJIIJ;

            @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.longclick.DefaultLongClickHandler, X.InterfaceC1709710uU2
            public final void LJIIJ(View v) {
                Intrinsics.checkNotNullParameter(v, "v");
                final ShareLiveViewHolder shareLiveViewHolder = this.LJIIJ;
                final Message message2 = this.LJIIIZ;
                ShareLiveContent shareLiveContent = shareLiveViewHolder.O5;
                if (shareLiveContent != null) {
                    shareLiveContent.requestShopGuideId(new InterfaceC1745800vQF() { // from class: X.0yFo
                        @Override // X.InterfaceC1745800vQF
                        public final void LIZ(GetShopGuideInfoResponse getShopGuideInfoResponse, Integer num, Throwable th) {
                            String str;
                            String message3;
                            if (getShopGuideInfoResponse == null) {
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("shopGuideInfoResponse is null!statusCode:");
                                sb.append(num);
                                sb.append(", throwable: ");
                                if (th != null) {
                                    message3 = th.getMessage();
                                } else {
                                    message3 = null;
                                }
                                sb.append(message3);
                                IMLog.LIZJ(StringBuilderCache.release(sb));
                                return;
                            }
                            HashMap map = new HashMap();
                            ShareLiveViewHolder shareLiveViewHolder2 = shareLiveViewHolder;
                            Message message4 = message2;
                            String roomOwnerId = shareLiveViewHolder2.getRoomOwnerId();
                            String str2 = "";
                            if (roomOwnerId == null) {
                                roomOwnerId = "";
                            }
                            map.put("author_id", roomOwnerId);
                            String conversationId = message4.getConversationId();
                            if (conversationId == null) {
                                conversationId = "";
                            }
                            map.put("conversation_id", conversationId);
                            map.put("to_user_id", String.valueOf(C1754620veT.LJ(message4.getConversationId())));
                            map.put("chat_type", C1854550yFe.LJJ(shareLiveViewHolder2.n4));
                            map.put("group_type", C1854550yFe.LJJIII(shareLiveViewHolder2.n4));
                            Boolean boolIsShopGuide = getShopGuideInfoResponse.isShopGuide();
                            Boolean bool = Boolean.TRUE;
                            if (Intrinsics.areEqual(boolIsShopGuide, bool)) {
                                str = ProfileManager.VERSION;
                            } else {
                                str = "0";
                            }
                            map.put("is_from_shopping_guide", str);
                            String shopGuideId = getShopGuideInfoResponse.getShopGuideId();
                            if (shopGuideId != null) {
                                str2 = shopGuideId;
                            }
                            map.put("shopping_guide_id", str2);
                            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
                            c1849320y7D.LJIIZILJ(map);
                            C1866710yZG.LJFF("chat_share_live", c1849320y7D.builder());
                            if (!Intrinsics.areEqual(getShopGuideInfoResponse.isShopGuide(), bool)) {
                                return;
                            }
                            DmtToast.makeNeutralToast(shareLiveViewHolder.itemView.getContext(), "你是导购员，分享将被记录").show();
                        }
                    });
                }
                super.LJIIJ(v);
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(context, this.LJIIIZ, baseContent);
                this.LJIIJ = this;
                Intrinsics.checkNotNull(context);
            }
        };
    }

    public final void q4(UrlModel urlModel, String str) {
        if (urlModel == null) {
            ImFrescoHelper.LIZ.getClass();
            ImFrescoHelper.LJJIL(str, "roomCover is null");
            return;
        }
        if (C1748690vUu.LIZIZ(urlModel.getUrlList())) {
            C555440Ljf c555440Ljf = new C555440Ljf(this.P4);
            c555440Ljf.LIZ.setUrlModel(urlModel);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cause_");
            sb.append(str);
            c555440Ljf.LIZ(StringBuilderCache.release(sb));
            CircleOptions.Builder builder = new CircleOptions.Builder();
            Intrinsics.checkNotNullExpressionValue(this.itemView.getContext(), "getContext(...)");
            builder.cornersRadius(ZoomUtils.LJI(r1, 12));
            CircleOptions circleOptionsBuild = builder.build();
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJJ = circleOptionsBuild;
            ImFrescoHelper.loadFresco(frescoLoadParams);
            return;
        }
        ImFrescoHelper.LIZ.getClass();
        ImFrescoHelper.LJJIL(str, "");
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0089  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String v4(boolean r10, boolean r11) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 230
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.ShareLiveViewHolder.v4(boolean, boolean):java.lang.String");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x01f1  */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx r15, int r16, java.util.List r17) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 575
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.ShareLiveViewHolder.r2(com.ss.android.ugc.aweme.im.business.chat.msgcell.SplitDataEx, int, java.util.List):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:118:0x028e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void L4(com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.ShareLiveViewHolder r16, java.lang.String r17, com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent r18, java.lang.String r19, int r20) {
        /*
            Method dump skipped, instructions count: 772
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.ShareLiveViewHolder.L4(com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.ShareLiveViewHolder, java.lang.String, com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent, java.lang.String, int):void");
    }

    @Override // X.C14U3
    public final void setRoomData(HashMap<String, Room> map, HashMap<String, List<IChatGroupExtendData>> map2, HashMap<String, Long> roomUpdateTimeMap, Set<Long> set, HashMap<String, C2249371CuC> map3, HashMap<String, Boolean> map4) {
        Intrinsics.checkNotNullParameter(roomUpdateTimeMap, "roomUpdateTimeMap");
        if (!this.G5) {
            this.z5 = map;
            this.A5 = roomUpdateTimeMap;
            this.B5 = map3;
        }
        this.C5 = map4;
        this.E5 = set;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.BasicViewHolder, X.InterfaceC1702770uIq
    public final void mobBindTime(long j, long j2, int i, int i2, Boolean bool, Message msg) {
        String string;
        BaseContent baseContent;
        Intrinsics.checkNotNullParameter(msg, "msg");
        T t2 = this.v2;
        if (t2 == 0 || (baseContent = (BaseContent) t2.LIZIZ) == null || (string = Integer.valueOf(baseContent.getType()).toString()) == null) {
            string = "";
        }
        C1724700usD.LJIIIIZZ("21", string, String.valueOf(i), String.valueOf(i2));
    }
}
