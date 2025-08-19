package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive;

import X.C05I4;
import X.C07V1;
import X.C0FQE;
import X.C0MFH;
import X.C0MZ8;
import X.C1027220cjF;
import X.C14U3;
import X.C16ET;
import X.C1723450uqC;
import X.C1724700usD;
import X.C1726060uuP;
import X.C1746200vQt;
import X.C1748690vUu;
import X.C1838840xqJ;
import X.C20433414qf;
import X.C2234501CQz;
import X.C2249361CuB;
import X.C2249371CuC;
import X.C2249401CuF;
import X.C409400Fuh;
import X.C514870K1a;
import X.C522410KUa;
import X.C555440Ljf;
import X.C559630LqQ;
import X.C571090MLg;
import X.InterfaceC1702770uIq;
import X.InterfaceC1732500v4n;
import X.InterfaceC20453814tx;
import X.InterfaceC20666515nA;
import X.InterfaceC279930ArM;
import X.InterfaceC787010UnI;
import X.InterfaceC909240Zex;
import Y.AConsumerS135S0100000_48;
import Y.AObjectS160S0100000_22;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.livesdkapi.TTLiveService;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.IChatGroupExtendData;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.LiveNearbyTVInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.StreamUrl;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.livesdkapi.feed.IInteractFeedView;
import com.bytedance.android.livesdkapi.paidlive.IPaidLivePresenter;
import com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener;
import com.bytedance.android.livesdkapi.roomplayer.IRoomEventHub;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerScene;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.lighten.core.CircleOptions;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.im.abtest.ABIMExperienceOptPart1;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.CellInteract;
import com.ss.android.ugc.aweme.im.consult.event.IMLiveRoomCloseEvent;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveAnchorInfoCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LivePendantInfoCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveStatusCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent;
import com.ss.android.ugc.aweme.im.sdk.chat.refactor.vh.live.IMLivePlayManager;
import com.ss.android.ugc.aweme.im.sdk.chat.view.RoundCornerFrameLayout;
import com.ss.android.ugc.aweme.im.sdk.chat.viewholder.ChatRoomLiveStateManager;
import com.ss.android.ugc.aweme.im.sdk.chat.viewholder.ShareLiveStateController;
import com.ss.android.ugc.aweme.im.sdk.common.FrescoLoadParams;
import com.ss.android.ugc.aweme.im.sdk.common.ImFrescoHelper;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.thread.ImThreadManager;
import com.ss.android.ugc.aweme.im.zoom.ZoomUtils;
import com.ss.android.ugc.aweme.live.IMRevFeedViewManager;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateApi;
import com.ss.android.ugc.aweme.live.feedpage.LiveStateManagerV2;
import com.ss.android.ugc.aweme.live.log.LiveLogParam;
import com.ss.android.ugc.aweme.live.log.LiveLogParamUtilKt;
import com.ss.android.ugc.aweme.live.settings.ChatMsgEnterLiveOptV2;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.AFLambdaS407S0000000_48;
import kotlin.jvm.internal.ALambdaS520S0200000_48;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* loaded from: classes44.dex */
public final class LiveStreamCoverCellViewUI extends AbsCellUI<LiveStreamCoverState> implements InterfaceC1732500v4n, C14U3, InterfaceC20453814tx, InterfaceC1702770uIq {
    public C0MZ8 alphaAnimTouchHandle = new C0MZ8();
    public final C2249401CuF contentClickListener;
    public RemoteImageView coverIv;
    public ShareLiveContent currentContent;
    public Message currentMessage;
    public boolean isBlockedLastTime;
    public RoundCornerFrameLayout liveStreamContainer;
    public boolean logLiveCardShow;
    public HashMap<String, List<IChatGroupExtendData>> mChatGroupExtendDataMap;
    public HashMap<String, Boolean> mDataReadyMap;
    public Set<Long> mDisplayedSet;
    public HashMap<String, C2249371CuC> mLiveCardInfoMap;
    public IMessageManager mLiveMessageManager;
    public InterfaceC909240Zex mLivePlayHelper;
    public Room mLiveRoomStruct;
    public long mLiveStartPlayTime;
    public boolean mLiveStarted;
    public ChatRoomLiveStateManager mLiveStateManager;
    public final InterfaceC787010UnI mLiveStateManagerV2;
    public final OnMessageListener mMessageListener;
    public IPaidLivePresenter mPaidLivePresenter;
    public IMRevFeedViewManager mRevFeedViewManager;
    public HashMap<String, Room> mRoomMap;
    public HashMap<String, Long> mRoomUpdateTimeMap;
    public long mStartCheckBlockTime;
    public long mStartCheckTime;
    public ShareLiveStateController mStateController;
    public final PaidLiveCallback paidLiveCallback;
    public final C07V1 paidLiveMessageManager;
    public RoundCornerFrameLayout paidMaskViewContainer;
    public HashMap<String, String> paidMobParams;
    public RoundCornerFrameLayout pkProgressBarContainer;
    public DuxImageView playIcon;
    public SessionInfo sessionInfo;
    public View shareLiveCardBgView;

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public int getContainerId() {
        return R.id.o___res_0x7f0a65f3;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710750uVi
    public boolean isContentCell() {
        return true;
    }

    @Override // X.C14U3
    public boolean isPkCard() {
        return false;
    }

    @Override // X.InterfaceC1702770uIq
    public Map<String, String> mobExt() {
        return null;
    }

    @Override // X.C14U3
    public boolean useCache() {
        return true;
    }

    public final C0MZ8 getAlphaAnimTouchHandle() {
        return this.alphaAnimTouchHandle;
    }

    @Override // X.InterfaceC1732500v4n
    public View getValidContent() {
        return getMMyView();
    }

    @Override // X.C14U3
    public void updateState() {
        bindRoomInfo();
        logLiveCardShow();
    }

    private final boolean isShowBottomCardFix() {
        ShareLiveContent shareLiveContent = this.currentContent;
        if (shareLiveContent == null || !shareLiveContent.isShowBottomCardFix()) {
            return false;
        }
        return true;
    }

    public String getCardRoomId() {
        ShareLiveContent shareLiveContent = this.currentContent;
        if (shareLiveContent != null) {
            return shareLiveContent.getRoomId();
        }
        return null;
    }

    @Override // X.C14U3
    public String getRoomOwnerId() {
        ShareLiveContent shareLiveContent = this.currentContent;
        if (shareLiveContent != null) {
            return shareLiveContent.getRoomOwnerId();
        }
        return null;
    }

    @Override // X.C14U3
    public String getRoomSecOwnerId() {
        ShareLiveContent shareLiveContent = this.currentContent;
        if (shareLiveContent != null) {
            return shareLiveContent.getRoomSecOwnerId();
        }
        return null;
    }

    @Override // X.C14U3
    public String getSecSender() {
        String secSender;
        Message message = this.currentMessage;
        if (message == null || (secSender = message.getSecSender()) == null) {
            return "";
        }
        return secSender;
    }

    private final Room buildCurrentRoomInfo() {
        HashMap<String, Room> map = this.mRoomMap;
        if (map != null && map.containsKey(getRoomOwnerId())) {
            return map.get(getRoomOwnerId());
        }
        return null;
    }

    private final void checkLiveAlive() {
        Room room = this.mLiveRoomStruct;
        if (room != null) {
            LiveOuterService.LLLLLLIL().getLive().asyncCheckRoomStatus(room.getId(), new InterfaceC279930ArM() { // from class: X.1CuD
                @Override // X.InterfaceC279930ArM
                public final void onFailed() {
                }

                @Override // X.InterfaceC279930ArM
                public final void onSuccess(boolean z) {
                    if (!z) {
                        this.LIZ.stop();
                        String roomOwnerId = this.LIZ.getRoomOwnerId();
                        if (roomOwnerId != null) {
                            EventBusWrapper.post(new C20453514tu(roomOwnerId, null, null, this.LIZ.sessionInfo));
                        }
                    }
                }
            });
        }
    }

    @Override // X.C14U3
    public String getShareTypeEcom() {
        int conversationType;
        InterfaceC20666515nA shareService = C1027220cjF.LIZIZ().getShareService();
        Message message = this.currentMessage;
        if (message != null) {
            conversationType = message.getConversationType();
        } else {
            conversationType = -1;
        }
        return shareService.LJIJ(conversationType);
    }

    public final void startCheckLiveState() {
        if (System.currentTimeMillis() - this.mStartCheckTime < 5000) {
            return;
        }
        this.mStartCheckTime = System.currentTimeMillis();
        checkLiveAlive();
    }

    private final boolean canUseCurrentRoom() {
        long jLongValue;
        Long l;
        HashMap<String, Long> map = this.mRoomUpdateTimeMap;
        if (map != null && (l = map.get(getRoomOwnerId())) != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = -1;
        }
        if (this.mLiveStarted) {
            if (SystemClock.uptimeMillis() - jLongValue < ChatMsgEnterLiveOptV2.INSTANCE.playingRoomExpireTime()) {
                return true;
            }
            return false;
        }
        if (SystemClock.uptimeMillis() - jLongValue < ChatMsgEnterLiveOptV2.INSTANCE.roomExpireTime()) {
            return true;
        }
        return false;
    }

    private final boolean isUnLive() {
        Room room;
        String roomOwnerId = getRoomOwnerId();
        HashMap<String, Room> map = this.mRoomMap;
        if (map != null) {
            room = map.get(roomOwnerId);
        } else {
            room = null;
        }
        HashMap<String, Room> map2 = this.mRoomMap;
        if (map2 != null) {
            Intrinsics.checkNotNull(map2);
            if (map2.containsKey(roomOwnerId) && !isUnLive(room)) {
                return false;
            }
            return true;
        }
        return true;
    }

    private final void releaseMessageManager() {
        IMessageManager iMessageManager = this.mLiveMessageManager;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(MessageType.ROOM_STATS.getIntType(), this.mMessageListener);
            IMessageManager iMessageManager2 = this.mLiveMessageManager;
            if (iMessageManager2 != null) {
                iMessageManager2.stopMessage(false);
            }
            IMessageManager iMessageManager3 = this.mLiveMessageManager;
            if (iMessageManager3 != null) {
                iMessageManager3.release();
            }
        }
        this.mLiveMessageManager = null;
    }

    @Override // X.InterfaceC20453814tx
    public void destroy() {
        InterfaceC909240Zex interfaceC909240Zex = this.mLivePlayHelper;
        if (interfaceC909240Zex != null) {
            interfaceC909240Zex.destroy();
        }
        IPaidLivePresenter iPaidLivePresenter = this.mPaidLivePresenter;
        if (iPaidLivePresenter != null) {
            iPaidLivePresenter.release();
        }
        releaseMessageManager();
        IMRevFeedViewManager iMRevFeedViewManager = this.mRevFeedViewManager;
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
    public Rect getLocation() {
        int[] iArr = new int[2];
        Rect rect = new Rect();
        RemoteImageView remoteImageView = this.coverIv;
        if (remoteImageView == null) {
            Intrinsics.throwUninitializedPropertyAccessException("coverIv");
            remoteImageView = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(remoteImageView, iArr);
        int i = iArr[0];
        rect.set(i, iArr[1], remoteImageView.getWidth() + i, iArr[1] + remoteImageView.getHeight());
        return rect;
    }

    public String getRoomId() {
        Room room;
        String string;
        HashMap<String, Room> map = this.mRoomMap;
        if (map != null && (room = map.get(getRoomOwnerId())) != null) {
            Long lValueOf = Long.valueOf(room.getId());
            if (lValueOf.longValue() > 0 && (string = lValueOf.toString()) != null) {
                return string;
            }
        }
        return "";
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onAttachedToWindow() {
        IMLivePlayManager iMLivePlayManager;
        super.onAttachedToWindow();
        ChatRoomLiveStateManager chatRoomLiveStateManager = this.mLiveStateManager;
        if (chatRoomLiveStateManager != null && (iMLivePlayManager = chatRoomLiveStateManager.y) != null) {
            ((ArrayList) iMLivePlayManager.g).add(this);
            ChatRoomLiveStateManager chatRoomLiveStateManager2 = this.mLiveStateManager;
            if (chatRoomLiveStateManager2 != null) {
                chatRoomLiveStateManager2.f10667m = true;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onAttachedFromWindow: ");
            sb.append(this);
            StringBuilderCache.release(sb);
        }
        this.logLiveCardShow = true;
        logLiveCardShow();
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI, X.InterfaceC1710620uVV
    public void onDetachedFromWindow() {
        IMLivePlayManager iMLivePlayManager;
        super.onDetachedFromWindow();
        ChatRoomLiveStateManager chatRoomLiveStateManager = this.mLiveStateManager;
        if (chatRoomLiveStateManager != null && (iMLivePlayManager = chatRoomLiveStateManager.y) != null) {
            ((ArrayList) iMLivePlayManager.g).remove(this);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onDetachedFromWindow: ");
            sb.append(this);
            StringBuilderCache.release(sb);
        }
    }

    @Override // X.C14U3
    public void updateRoomLivePendant() {
        CellInteract cellInteractLIZ;
        LivePendantInfoCellLogic livePendantInfoCellLogic;
        List<IChatGroupExtendData> arrayList;
        if (this.currentContent == null) {
            IMLog.LIZJ("bindRoomInfo content null");
            return;
        }
        String roomOwnerId = getRoomOwnerId();
        if (roomOwnerId != null && roomOwnerId.length() != 0 && (cellInteractLIZ = getMHolderContext().LIZ()) != null && (livePendantInfoCellLogic = (LivePendantInfoCellLogic) cellInteractLIZ.LJIJI(LivePendantInfoCellLogic.class)) != null) {
            HashMap<String, List<IChatGroupExtendData>> map = this.mChatGroupExtendDataMap;
            if (map == null || (arrayList = map.get(roomOwnerId)) == null) {
                arrayList = new ArrayList<>();
            }
            livePendantInfoCellLogic.updatePendantInfo(arrayList);
        }
    }

    /* JADX WARN: Type inference failed for: r0v14, types: [X.1CuF] */
    public LiveStreamCoverCellViewUI() {
        LiveStateManagerV2 liveStateManagerV2LLLIILIL = LiveOuterService.LLLLLLIL().LLLIILIL();
        Intrinsics.checkNotNullExpressionValue(liveStateManagerV2LLLIILIL, "getLiveStateManagerV2(...)");
        this.mLiveStateManagerV2 = liveStateManagerV2LLLIILIL;
        this.mMessageListener = new OnMessageListener() { // from class: X.1CuG
            @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
            public final void onMessage(IMessage iMessage) {
            }
        };
        this.paidMobParams = MapsKt__MapsKt.hashMapOf(TuplesKt.to("enter_method", "live_cover"), TuplesKt.to("enter_from_merge", "chat"), TuplesKt.to("ticket_entrance", "paidlive_window_tryend_card"));
        this.paidLiveMessageManager = new C07V1() { // from class: X.0Zf9
            @Override // X.C07V1
            public final void LIZ(IPaidLiveMessageListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                IMessageManager iMessageManager = this.LIZ.mLiveMessageManager;
                if (iMessageManager != null) {
                    iMessageManager.addMessageListener(MessageType.PAID_LIVE_DATA_MESSAGE.getIntType(), listener);
                }
                IMessageManager iMessageManager2 = this.LIZ.mLiveMessageManager;
                if (iMessageManager2 != null) {
                    iMessageManager2.addMessageListener(MessageType.PAID_LIVE_TYPE_MODIFY_MESSAGE.getIntType(), listener);
                }
            }

            @Override // X.C07V1
            public final void LIZIZ(IPaidLiveMessageListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                IMessageManager iMessageManager = this.LIZ.mLiveMessageManager;
                if (iMessageManager != null) {
                    iMessageManager.removeMessageListener(MessageType.PAID_LIVE_DATA_MESSAGE.getIntType(), listener);
                }
                IMessageManager iMessageManager2 = this.LIZ.mLiveMessageManager;
                if (iMessageManager2 != null) {
                    iMessageManager2.removeMessageListener(MessageType.PAID_LIVE_TYPE_MODIFY_MESSAGE.getIntType(), listener);
                }
            }
        };
        this.paidLiveCallback = new PaidLiveCallback() { // from class: X.1Cu4
            @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
            public final void LLJJ(Bundle bundle) {
            }

            @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
            public final void refreshStreamUrl(IRoom iRoom) {
            }

            @Override // com.bytedance.android.livesdkapi.paidlive.PaidLiveCallback
            public final void LIZ(int i, Long l, String str, boolean z) {
                LivePendantInfoCellLogic livePendantInfoCellLogic;
                LiveAnchorInfoCellLogic liveAnchorInfoCellLogic;
                LiveStatusCellLogic liveStatusCellLogic;
                if (C1748690vUu.LIZ(str)) {
                    CellInteract cellInteractLIZ = this.a.getMHolderContext().LIZ();
                    if (cellInteractLIZ != null && (liveStatusCellLogic = (LiveStatusCellLogic) cellInteractLIZ.LJIJI(LiveStatusCellLogic.class)) != null) {
                        liveStatusCellLogic.changeToPaidLive(str);
                    }
                    if (Intrinsics.areEqual(str, "试看结束")) {
                        CellInteract cellInteractLIZ2 = this.a.getMHolderContext().LIZ();
                        if (cellInteractLIZ2 != null && (liveAnchorInfoCellLogic = (LiveAnchorInfoCellLogic) cellInteractLIZ2.LJIJI(LiveAnchorInfoCellLogic.class)) != null) {
                            liveAnchorInfoCellLogic.setAnchorInfoCanShow(false);
                        }
                        CellInteract cellInteractLIZ3 = this.a.getMHolderContext().LIZ();
                        if (cellInteractLIZ3 != null && (livePendantInfoCellLogic = (LivePendantInfoCellLogic) cellInteractLIZ3.LJIJI(LivePendantInfoCellLogic.class)) != null) {
                            livePendantInfoCellLogic.preViewEnd();
                        }
                    }
                }
            }
        };
        this.contentClickListener = new C0MFH() { // from class: X.1CuF
            @Override // X.C0MFH
            public final void LJI(View view, SessionInfo sessionInfo) {
                Intrinsics.checkNotNullParameter(view, "view");
                Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
                this.a.contentClickListener(sessionInfo);
            }
        };
    }

    private final void checkLiveBlockState() {
        String requestId;
        String roomOwnerId = getRoomOwnerId();
        if (roomOwnerId == null) {
            return;
        }
        LiveStateApi liveStateApiLJI = this.mLiveStateManagerV2.LJI();
        String strValueOf = String.valueOf(331);
        Room room = this.mLiveRoomStruct;
        if (room == null || (requestId = room.getRequestId()) == null) {
            requestId = "";
        }
        liveStateApiLJI.checkUserLiveStatus(roomOwnerId, strValueOf, "0", "0", requestId, ProfileManager.VERSION, (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveStreamCoverCellViewUI.checkLiveBlockState.1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second, "", "").subscribeOn(ImThreadManager.LIZLLL()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) new ALambdaS906S0100000_22(this, 575), 30), new AConsumerS135S0100000_48((Function1) AFLambdaS365S0000000_12.get$arr$(388), 30));
    }

    private final String getEnterMethod() {
        List<String> groupIdList;
        ShareLiveContent shareLiveContent = this.currentContent;
        if (shareLiveContent != null) {
            groupIdList = shareLiveContent.getGroupIdList();
        } else {
            groupIdList = null;
        }
        if (C1748690vUu.LIZIZ(groupIdList)) {
            return "group_live_cover";
        }
        if (isShowBottomCardFix()) {
            return "video_bar";
        }
        SessionInfo sessionInfo = this.sessionInfo;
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

    @Override // X.InterfaceC20453814tx
    public void play() {
        String roomId;
        ShareLiveContent shareLiveContent = this.currentContent;
        if (shareLiveContent != null && shareLiveContent.getType() == 2104) {
            ShareLiveContent shareLiveContent2 = this.currentContent;
            if (shareLiveContent2 != null) {
                roomId = shareLiveContent2.getRoomId();
            } else {
                roomId = null;
            }
            if (!Intrinsics.areEqual(roomId, getRoomId())) {
                return;
            }
        }
        if (System.currentTimeMillis() - this.mStartCheckBlockTime < 5000) {
            if (!this.isBlockedLastTime) {
                TimonTransmit.android_view_View_postDelayed(getItemView(), new Runnable() { // from class: X.0ZqI
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.doPlay();
                    }
                }, 150L);
            }
        } else {
            this.mStartCheckBlockTime = System.currentTimeMillis();
            checkLiveBlockState();
        }
    }

    public final void startMessageManager() {
        IMessageManager privateLetterMessageManager;
        long roomId;
        releaseMessageManager();
        ILiveService liveService = TTLiveService.getLiveService();
        long roomId2 = 0;
        if (liveService != null) {
            Room room = this.mLiveRoomStruct;
            if (room != null) {
                roomId = room.getRoomId();
            } else {
                roomId = 0;
            }
            privateLetterMessageManager = liveService.getPrivateLetterMessageManager(roomId, getItemView().getContext(), new HashMap());
        } else {
            privateLetterMessageManager = null;
        }
        this.mLiveMessageManager = privateLetterMessageManager;
        if (privateLetterMessageManager != null) {
            privateLetterMessageManager.addMessageListener(MessageType.ROOM_STATS.getIntType(), this.mMessageListener);
            IMessageManager iMessageManager = this.mLiveMessageManager;
            if (iMessageManager != null) {
                iMessageManager.startMessage();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("init and start message manager,roomId is ");
            Room room2 = this.mLiveRoomStruct;
            if (room2 != null) {
                roomId2 = room2.getRoomId();
            }
            sb.append(roomId2);
            StringBuilderCache.release(sb);
        }
    }

    @Override // X.InterfaceC20453814tx
    public void stop() {
        UrlModel roomCover;
        if (this.mLiveStartPlayTime > 0) {
            C2249361CuB.LJFF("livesdk_live_window_duration", this.mRoomMap, this.mLiveCardInfoMap, this.currentContent, this.currentMessage, this.sessionInfo, getEnterMethod(), this.mLiveStartPlayTime, "card");
            this.mLiveStartPlayTime = 0L;
        }
        InterfaceC909240Zex interfaceC909240Zex = this.mLivePlayHelper;
        if (interfaceC909240Zex != null) {
            interfaceC909240Zex.stop();
        }
        ShareLiveContent shareLiveContent = this.currentContent;
        if (shareLiveContent != null) {
            roomCover = shareLiveContent.getRoomCover();
        } else {
            roomCover = null;
        }
        bindCoverIv(roomCover, "LiveStreamCoverCellViewHolder");
        this.mLiveStarted = false;
        IPaidLivePresenter iPaidLivePresenter = this.mPaidLivePresenter;
        if (iPaidLivePresenter != null) {
            iPaidLivePresenter.LIZIZ();
        }
        IMessageManager iMessageManager = this.mLiveMessageManager;
        if (iMessageManager != null) {
            iMessageManager.stopMessage(false);
        }
        IMRevFeedViewManager iMRevFeedViewManager = this.mRevFeedViewManager;
        if (iMRevFeedViewManager != null) {
            iMRevFeedViewManager.LJIIIZ();
        }
    }

    private final void bindRoomInfo() {
        LivePendantInfoCellLogic livePendantInfoCellLogic;
        List<IChatGroupExtendData> arrayList;
        Long lValueOf;
        Set<Long> set;
        String str;
        Room room;
        Room room2;
        if (this.currentContent == null) {
            IMLog.LIZJ("bindRoomInfo content null");
            return;
        }
        String roomOwnerId = getRoomOwnerId();
        boolean z = false;
        if (roomOwnerId != null && roomOwnerId.length() != 0) {
            HashMap<String, Room> map = this.mRoomMap;
            String roomOwnerId2 = null;
            if (map != null && map.containsKey(roomOwnerId)) {
                HashMap<String, Room> map2 = this.mRoomMap;
                if (map2 != null) {
                    room2 = map2.get(roomOwnerId);
                } else {
                    room2 = null;
                }
                if (isUnLive(room2)) {
                    changeToUnLive(room2);
                } else {
                    Intrinsics.checkNotNull(room2);
                    changeToLive(room2, roomOwnerId);
                }
                z = true;
            } else {
                changeToUnLive(null);
            }
            Message message = this.currentMessage;
            if (message != null && (lValueOf = Long.valueOf(message.getMsgId())) != null) {
                lValueOf.longValue();
                if (z && lValueOf.longValue() != 0 && (set = this.mDisplayedSet) != null) {
                    Intrinsics.checkNotNull(set);
                    if (!set.contains(lValueOf)) {
                        HashMap<String, Room> map3 = this.mRoomMap;
                        ShareLiveContent shareLiveContent = this.currentContent;
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        if (shareLiveContent != null) {
                            roomOwnerId2 = shareLiveContent.getRoomOwnerId();
                        }
                        if (!TextUtils.isEmpty(roomOwnerId2) && map3 != null && map3.containsKey(roomOwnerId2) && (room = map3.get(roomOwnerId2)) != null && room.getId() != 0) {
                            str = "live";
                        } else {
                            str = "end";
                        }
                        eventMapBuilderNewBuilder.appendParam("show_type", str);
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_share_chat_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveCardLogger", "com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveCardLogger", "logShareLiveShow", "(Ljava/util/HashMap;Lcom/ss/android/ugc/aweme/im/sdk/chat/model/ShareLiveContent;)V", "0");
                        Set<Long> set2 = this.mDisplayedSet;
                        if (set2 != null) {
                            set2.add(lValueOf);
                        }
                    }
                }
            }
            CellInteract cellInteractLIZ = getMHolderContext().LIZ();
            if (cellInteractLIZ != null && (livePendantInfoCellLogic = (LivePendantInfoCellLogic) cellInteractLIZ.LJIJI(LivePendantInfoCellLogic.class)) != null) {
                HashMap<String, List<IChatGroupExtendData>> map4 = this.mChatGroupExtendDataMap;
                if (map4 == null || (arrayList = map4.get(roomOwnerId)) == null) {
                    arrayList = new ArrayList<>();
                }
                livePendantInfoCellLogic.updatePendantInfo(arrayList);
            }
        }
    }

    private final Bundle buildJumpRoomBundle() {
        String collectionid;
        int conversationType;
        long sender;
        String fromRequestId;
        String lifeExtraInfo;
        boolean z;
        String cameraId;
        String matchId;
        String liveCommonShareParams;
        String matchId2;
        String cameraId2;
        Bundle bundle = new Bundle();
        ShareLiveContent shareLiveContent = this.currentContent;
        String tabId = null;
        if (shareLiveContent != null) {
            InterfaceC20666515nA shareService = C1027220cjF.LIZIZ().getShareService();
            String ecomShareTrackParams = shareLiveContent.getEcomShareTrackParams();
            Message message = this.currentMessage;
            if (message != null) {
                conversationType = message.getConversationType();
            } else {
                conversationType = -1;
            }
            Message message2 = this.currentMessage;
            if (message2 != null) {
                sender = message2.getSender();
            } else {
                sender = -1;
            }
            String strLJJIFFI = shareService.LJJIFFI(conversationType, ecomShareTrackParams, "live", Long.valueOf(sender));
            if (strLJJIFFI != null) {
                bundle.putString("ecom_live_params", strLJJIFFI);
            }
            ShareLiveContent shareLiveContent2 = this.currentContent;
            if (shareLiveContent2 != null) {
                fromRequestId = shareLiveContent2.getFromRequestId();
            } else {
                fromRequestId = null;
            }
            bundle.putString("from_request_id", fromRequestId);
            ShareLiveContent shareLiveContent3 = this.currentContent;
            if (shareLiveContent3 != null) {
                lifeExtraInfo = shareLiveContent3.getLifeExtraInfo();
            } else {
                lifeExtraInfo = null;
            }
            if (lifeExtraInfo != null && lifeExtraInfo.length() != 0) {
                z = false;
            } else {
                z = true;
            }
            if (!z) {
                bundle.putString("life_extra_info", lifeExtraInfo);
            }
            try {
                ShareLiveContent shareLiveContent4 = this.currentContent;
                if (shareLiveContent4 != null && (cameraId2 = shareLiveContent4.getCameraId()) != null) {
                    bundle.putLong("live.intent.extra.EXTRA_VS_CAMERA_ID", C522410KUa.LJ(cameraId2));
                }
                ShareLiveContent shareLiveContent5 = this.currentContent;
                if (shareLiveContent5 != null && (matchId2 = shareLiveContent5.getMatchId()) != null) {
                    bundle.putLong("live.intent.extra.EXTRA_VS_MATCH_ID", C522410KUa.LJ(matchId2));
                }
                ShareLiveContent shareLiveContent6 = this.currentContent;
                if (shareLiveContent6 != null) {
                    bundle.putInt("camera_type", shareLiveContent6.getCameraType());
                }
                ShareLiveContent shareLiveContent7 = this.currentContent;
                if (shareLiveContent7 != null && (liveCommonShareParams = shareLiveContent7.getLiveCommonShareParams()) != null) {
                    bundle.putString("live_common_share_params", liveCommonShareParams);
                }
            } catch (ClassCastException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ce.con4.sha20.LiveStreamCoverCellViewUI", "bujurobun", "java/lang/ClassCastException", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("match_id: ");
                ShareLiveContent shareLiveContent8 = this.currentContent;
                if (shareLiveContent8 != null) {
                    cameraId = shareLiveContent8.getCameraId();
                } else {
                    cameraId = null;
                }
                sb.append(cameraId);
                sb.append(" and camera_id: ");
                ShareLiveContent shareLiveContent9 = this.currentContent;
                if (shareLiveContent9 != null) {
                    matchId = shareLiveContent9.getMatchId();
                } else {
                    matchId = null;
                }
                sb.append(matchId);
                sb.append(" string to long fail, ");
                sb.append(e);
                C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 12);
            }
        }
        bundle.putString("ecom_info", C2249361CuB.LIZLLL(this.mRoomMap, this.mLiveCardInfoMap, this.currentContent));
        bundle.putString("coupon_type", C2249361CuB.LIZIZ(this.mRoomMap, this.mLiveCardInfoMap, this.currentContent));
        ShareLiveContent shareLiveContent10 = this.currentContent;
        if (shareLiveContent10 != null) {
            collectionid = shareLiveContent10.getCollectionid();
        } else {
            collectionid = null;
        }
        bundle.putString("collection_id", collectionid);
        ShareLiveContent shareLiveContent11 = this.currentContent;
        if (shareLiveContent11 != null) {
            tabId = shareLiveContent11.getTabId();
        }
        bundle.putString("multitab_select_tabid", tabId);
        bundle.putString("live.intent.EXTRA_VS_SHARE_PLATFORM", "chat_merge");
        return bundle;
    }

    public final void doPlay() {
        boolean z;
        String streamUrl;
        StreamUrl streamUrl2;
        C2249371CuC c2249371CuC;
        Integer numValueOf;
        Set set;
        Room room;
        String roomOwnerId = getRoomOwnerId();
        RoundCornerFrameLayout roundCornerFrameLayout = null;
        if (roomOwnerId != null) {
            HashMap<String, Room> map = this.mRoomMap;
            if (map != null) {
                room = map.get(roomOwnerId);
            } else {
                room = null;
            }
            this.mLiveRoomStruct = room;
        }
        Room room2 = this.mLiveRoomStruct;
        if (room2 == null || room2.getId() == 0 || isUnLive(room2)) {
            return;
        }
        long id = room2.getId();
        if (room2.getStatus() == 4 || this.mLiveStarted) {
            return;
        }
        ShareLiveContent shareLiveContent = this.currentContent;
        if (shareLiveContent != null && Intrinsics.areEqual(shareLiveContent.isSubCamera(), Boolean.TRUE)) {
            return;
        }
        ChatRoomLiveStateManager chatRoomLiveStateManager = this.mLiveStateManager;
        if (chatRoomLiveStateManager != null && (set = (Set) chatRoomLiveStateManager.k.getValue()) != null) {
            set.contains(String.valueOf(id));
        }
        LiveNearbyTVInfo liveNearbyTVInfo = room2.tvInfo;
        if (liveNearbyTVInfo != null && liveNearbyTVInfo.isIdle) {
            return;
        }
        HashMap<String, C2249371CuC> map2 = this.mLiveCardInfoMap;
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
        this.mLiveStarted = true;
        this.mLiveStartPlayTime = System.currentTimeMillis();
        ShareLiveContent shareLiveContent2 = this.currentContent;
        if (shareLiveContent2 != null && (streamUrl = shareLiveContent2.getStreamUrl()) != null && (!TextUtils.isEmpty(streamUrl))) {
            try {
                Gson gson = GsonHelper.get();
                if (gson != null && (streamUrl2 = (StreamUrl) gson.fromJson(streamUrl, StreamUrl.class)) != null) {
                    room2.setStreamUrl(streamUrl2);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.cha.ce.con4.sha20.LiveStreamCoverCellViewUI", "dopl", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("streamUrl:  ");
                sb.append(e);
                C559630LqQ.LJFF(StringBuilderCache.release(sb), false, false, false, 12);
            }
        }
        InterfaceC909240Zex interfaceC909240Zex = this.mLivePlayHelper;
        if (interfaceC909240Zex != null) {
            RoundCornerFrameLayout roundCornerFrameLayout2 = this.liveStreamContainer;
            if (roundCornerFrameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liveStreamContainer");
            } else {
                roundCornerFrameLayout = roundCornerFrameLayout2;
            }
            LivePlayerScene.LIZ.getClass();
            interfaceC909240Zex.LJJIJ(true, room2, roundCornerFrameLayout, LivePlayerScene.LJIILJJIL, new ALambdaS520S0200000_48(this, room2, 51));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0262  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final void logLiveCardShow() {
        /*
            Method dump skipped, instructions count: 866
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveStreamCoverCellViewUI.logLiveCardShow():void");
    }

    public void bindCountdownContent(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
    }

    public final void setAlphaAnimTouchHandle(C0MZ8 c0mz8) {
        Intrinsics.checkNotNullParameter(c0mz8, "<set-?>");
        this.alphaAnimTouchHandle = c0mz8;
    }

    private final void initPaidPresenterOnBind(Room room) {
        LivePlayerView playerView;
        ILivePlayerClient client;
        tryInitPaidLivePresenter(room);
        InterfaceC909240Zex interfaceC909240Zex = this.mLivePlayHelper;
        if (interfaceC909240Zex != null && (playerView = interfaceC909240Zex.getPlayerView()) != null && (client = playerView.getClient()) != null && client.isPlaying()) {
            initPaidLivePresenterOnPlay(client);
        }
    }

    public final void initPaidLivePresenterOnPlay(ILivePlayerClient iLivePlayerClient) {
        IPaidLivePresenter iPaidLivePresenter;
        if (this.mPaidLivePresenter == null) {
            tryInitPaidLivePresenter(this.mLiveRoomStruct);
        }
        IPaidLivePresenter iPaidLivePresenter2 = this.mPaidLivePresenter;
        if (iPaidLivePresenter2 != null) {
            iPaidLivePresenter2.LJ(false);
        }
        if (iLivePlayerClient != null && (iPaidLivePresenter = this.mPaidLivePresenter) != null) {
            iPaidLivePresenter.LJFF(iLivePlayerClient, Boolean.TRUE);
        }
    }

    private final void changeToUnLive(Room room) {
        UrlModel roomCover;
        LiveStatusCellLogic liveStatusCellLogic;
        ShareLiveContent shareLiveContent = this.currentContent;
        if (shareLiveContent != null) {
            roomCover = shareLiveContent.getRoomCover();
        } else {
            roomCover = null;
        }
        bindCoverIv(roomCover, "LiveStreamCoverCellViewHolder");
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (liveStatusCellLogic = (LiveStatusCellLogic) cellInteractLIZ.LJIJI(LiveStatusCellLogic.class)) != null) {
            liveStatusCellLogic.changeToUnLive();
        }
        IPaidLivePresenter iPaidLivePresenter = this.mPaidLivePresenter;
        if (iPaidLivePresenter != null) {
            iPaidLivePresenter.LIZ();
        }
        IMessageManager iMessageManager = this.mLiveMessageManager;
        if (iMessageManager != null) {
            iMessageManager.stopMessage(false);
        }
    }

    private final void updatePaidMobParams(Room room) {
        if (room != null) {
            HashMap<String, String> hashMap = LiveLogParamUtilKt.fromRoom(LiveLogParam.LJIIIZ, room).toHashMap();
            hashMap.putAll(this.paidMobParams);
            hashMap.put("from_content_type", "others");
            TicketData ticketInfo = room.getTicketInfo();
            if (ticketInfo != null) {
                hashMap.put("from_content_id", String.valueOf(ticketInfo.ticketId));
            }
            this.paidMobParams = hashMap;
        }
    }

    private final boolean isUnLive(Room room) {
        String roomId;
        List<String> groupIdList;
        String conversationId;
        if (room != null && room.getId() != 0) {
            ShareLiveContent shareLiveContent = this.currentContent;
            String conversationId2 = null;
            if (shareLiveContent != null) {
                roomId = shareLiveContent.getRoomId();
            } else {
                roomId = null;
            }
            if (Intrinsics.areEqual(roomId, getRoomId())) {
                ShareLiveContent shareLiveContent2 = this.currentContent;
                if (shareLiveContent2 != null) {
                    groupIdList = shareLiveContent2.getGroupIdList();
                } else {
                    groupIdList = null;
                }
                if (C1748690vUu.LIZIZ(groupIdList)) {
                    Intrinsics.checkNotNull(groupIdList);
                    Message message = this.currentMessage;
                    if (message != null) {
                        conversationId = message.getConversationId();
                    } else {
                        conversationId = null;
                    }
                    if (!groupIdList.contains(conversationId)) {
                        return true;
                    }
                    C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                    Message message2 = this.currentMessage;
                    if (message2 != null) {
                        conversationId2 = message2.getConversationId();
                    }
                    Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId2);
                    C1838840xqJ c1838840xqJ = C1838840xqJ.LIZIZ;
                    if (c1838840xqJ.LIZJ().LJIIJ(conversationLJII) || c1838840xqJ.LIZJ().LJI(conversationLJII) != 0) {
                        return true;
                    }
                    return false;
                }
                return false;
            }
        }
        return true;
    }

    private final void tryInitPaidLivePresenter(Room room) {
        int iLJI;
        if (this.mPaidLivePresenter == null) {
            this.mPaidLivePresenter = LiveOuterService.LLLLLLIL().LJIL();
        }
        if (ABIMExperienceOptPart1.LJFF()) {
            iLJI = MathKt__MathJVMKt.roundToInt(ABIMExperienceOptPart1.LJIIL());
        } else {
            Context context = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iLJI = ZoomUtils.LJI(context, 12);
        }
        RoundCornerFrameLayout roundCornerFrameLayout = this.paidMaskViewContainer;
        if (roundCornerFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paidMaskViewContainer");
            roundCornerFrameLayout = null;
        }
        roundCornerFrameLayout.LIZ(iLJI, iLJI, iLJI, iLJI);
        updatePaidMobParams(room);
        IPaidLivePresenter iPaidLivePresenter = this.mPaidLivePresenter;
        if (iPaidLivePresenter != null) {
            RoundCornerFrameLayout roundCornerFrameLayout2 = this.paidMaskViewContainer;
            if (roundCornerFrameLayout2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("paidMaskViewContainer");
                roundCornerFrameLayout2 = null;
            }
            IPaidLivePresenter.DefaultImpls.bindData$default(iPaidLivePresenter, room, roundCornerFrameLayout2, false, this.paidMobParams, this.paidLiveCallback, 4, null, this.paidLiveMessageManager, null, 256, null);
        }
    }

    public final void registerPlayerEvent(LifecycleOwner lifecycleOwner) {
        LivePlayerView playerView;
        ILivePlayerClient client;
        IRoomEventHub eventHub;
        InterfaceC909240Zex interfaceC909240Zex = this.mLivePlayHelper;
        if (interfaceC909240Zex != null && (playerView = interfaceC909240Zex.getPlayerView()) != null && (client = playerView.getClient()) != null && (eventHub = client.getEventHub()) != null) {
            eventHub.getVideoSizeChanged().observe(lifecycleOwner, new AObjectS160S0100000_22(this, 239));
            eventHub.getFirstFrame().observe(lifecycleOwner, new C514870K1a(new ALambdaS932S0100000_48(this, 183)));
            eventHub.getPlayComplete().observe(lifecycleOwner, new C514870K1a(new ALambdaS932S0100000_48(this, 184)));
            eventHub.getPlayerMediaError().observe(lifecycleOwner, new C514870K1a(AFLambdaS407S0000000_48.get$arr$(67)));
        }
    }

    public final void startRevFeedViewManager(Room room) {
        Integer numValueOf;
        HashMap<String, C2249371CuC> map;
        IMessageManager iMessageManager;
        C2249371CuC c2249371CuC;
        HashMap<String, C2249371CuC> map2 = this.mLiveCardInfoMap;
        RoundCornerFrameLayout roundCornerFrameLayout = null;
        if (map2 != null && (c2249371CuC = map2.get(getRoomOwnerId())) != null) {
            numValueOf = Integer.valueOf(c2249371CuC.LIZJ());
        } else {
            numValueOf = null;
        }
        if ((numValueOf == null || (numValueOf.intValue() != 1 && numValueOf.intValue() != 2 && numValueOf.intValue() != 3)) && !isShowBottomCardFix() && (map = this.mLiveCardInfoMap) != null && map.containsKey(getRoomOwnerId())) {
            ShareLiveContent shareLiveContent = this.currentContent;
            if ((shareLiveContent != null && shareLiveContent.getType() == 2104) || (iMessageManager = this.mLiveMessageManager) == null) {
                return;
            }
            IMRevFeedViewManager iMRevFeedViewManager = this.mRevFeedViewManager;
            if (iMRevFeedViewManager == null) {
                InterfaceC909240Zex interfaceC909240Zex = this.mLivePlayHelper;
                RoundCornerFrameLayout roundCornerFrameLayout2 = this.pkProgressBarContainer;
                if (roundCornerFrameLayout2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("pkProgressBarContainer");
                } else {
                    roundCornerFrameLayout = roundCornerFrameLayout2;
                }
                IMessageManager iMessageManager2 = this.mLiveMessageManager;
                Intrinsics.checkNotNull(iMessageManager2);
                this.mRevFeedViewManager = new IMRevFeedViewManager(interfaceC909240Zex, roundCornerFrameLayout, room, iMessageManager2);
            } else {
                Intrinsics.checkNotNull(iMessageManager);
                iMRevFeedViewManager.LJIIJJI(iMessageManager, room);
            }
            IMRevFeedViewManager iMRevFeedViewManager2 = this.mRevFeedViewManager;
            if (iMRevFeedViewManager2 == null) {
                return;
            }
            iMRevFeedViewManager2.LJIIIIZZ();
        }
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public void onViewCreated(ViewGroup parent) {
        int iLJI;
        GradientDrawable gradientDrawable;
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.e33);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.coverIv = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.pr2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.liveStreamContainer = (RoundCornerFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.r2f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.playIcon = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.x4c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.shareLiveCardBgView = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.k_x_res_0x7f0a4cce);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.paidMaskViewContainer = (RoundCornerFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(parent, R.id.tfm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.pkProgressBarContainer = (RoundCornerFrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        if (ABIMExperienceOptPart1.LJFF()) {
            iLJI = MathKt__MathJVMKt.roundToInt(ABIMExperienceOptPart1.LJIIL());
        } else {
            Context context = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iLJI = ZoomUtils.LJI(context, 12);
        }
        RoundCornerFrameLayout roundCornerFrameLayout = this.liveStreamContainer;
        Drawable drawableMutate = null;
        if (roundCornerFrameLayout == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveStreamContainer");
            roundCornerFrameLayout = null;
        }
        roundCornerFrameLayout.LIZ(iLJI, iLJI, iLJI, iLJI);
        RoundCornerFrameLayout roundCornerFrameLayout2 = this.pkProgressBarContainer;
        if (roundCornerFrameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("pkProgressBarContainer");
            roundCornerFrameLayout2 = null;
        }
        roundCornerFrameLayout2.LIZ(iLJI, iLJI, iLJI, iLJI);
        RoundCornerFrameLayout roundCornerFrameLayout3 = this.paidMaskViewContainer;
        if (roundCornerFrameLayout3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("paidMaskViewContainer");
            roundCornerFrameLayout3 = null;
        }
        roundCornerFrameLayout3.LIZ(iLJI, iLJI, iLJI, iLJI);
        if (this.mStateController == null) {
            ShareLiveStateController shareLiveStateController = new ShareLiveStateController(getItemView());
            this.mStateController = shareLiveStateController;
            shareLiveStateController.j = "paid_live_data_private_letter";
        }
        Context context2 = getItemView().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        ChatRoomLiveStateManager chatRoomLiveStateManager = (ChatRoomLiveStateManager) InjectionViewModelKt.LIZIZ(context2, "live_state_manager");
        this.mLiveStateManager = chatRoomLiveStateManager;
        if (chatRoomLiveStateManager != null) {
            chatRoomLiveStateManager.LJFF(this);
        }
        ChatRoomLiveStateManager chatRoomLiveStateManager2 = this.mLiveStateManager;
        if (chatRoomLiveStateManager2 != null) {
            chatRoomLiveStateManager2.l = "paid_live_data_private_letter";
        }
        if (ABIMExperienceOptPart1.LJFF()) {
            View view = this.shareLiveCardBgView;
            if (view == null) {
                Intrinsics.throwUninitializedPropertyAccessException("shareLiveCardBgView");
                view = null;
            }
            Drawable background = view.getBackground();
            if (background != null) {
                drawableMutate = background.mutate();
            }
            if ((drawableMutate instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) drawableMutate) != null) {
                gradientDrawable.setCornerRadii(new float[]{0.0f, 0.0f, 0.0f, 0.0f, ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL(), ABIMExperienceOptPart1.LJIIL()});
                View view2 = this.shareLiveCardBgView;
                if (view2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("shareLiveCardBgView");
                } else {
                    view2.setBackground(gradientDrawable);
                }
            }
        }
    }

    public final void contentClickListener(SessionInfo sessionInfo) {
        boolean z;
        int conversationType;
        String conversationId;
        String roomOwnerId;
        HashMap<String, C2249371CuC> map;
        C2249371CuC c2249371CuC;
        C409400Fuh c409400FuhLIZIZ;
        String str;
        Long lValueOf;
        Long lValueOf2;
        String str2;
        String roomOwnerId2;
        String roomOwnerId3;
        String roomSecOwnerId;
        String schema;
        String matchId;
        String cameraId;
        String string;
        String liveCommonShareParams;
        C2249361CuB.LJII("sdk_share_card_click", sessionInfo, this.currentContent, this.currentMessage, isUnLive());
        ShareLiveContent shareLiveContent = this.currentContent;
        if (shareLiveContent != null && shareLiveContent.getType() == 2104) {
            z = true;
        } else {
            z = false;
        }
        String roomSecOwnerId2 = null;
        if (z) {
            if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
                Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                if (currentActivity != null) {
                    DmtToast.makeNeutralToast(currentActivity, R.string.__res_0x7f116154).show();
                    return;
                }
                return;
            }
            EventBusWrapper.post(new IMLiveRoomCloseEvent());
            if (!isUnLive()) {
                ShareLiveContent shareLiveContent2 = this.currentContent;
                if (shareLiveContent2 != null && (schema = shareLiveContent2.getSchema()) != null) {
                    Uri.Builder builderAppendQueryParameter = Uri.parse(schema).buildUpon().appendQueryParameter("enter_from_merge", "chat").appendQueryParameter("enter_method", "live_cover");
                    ShareLiveContent shareLiveContent3 = this.currentContent;
                    if (shareLiveContent3 != null) {
                        matchId = shareLiveContent3.getMatchId();
                    } else {
                        matchId = null;
                    }
                    Uri.Builder builderAppendQueryParameter2 = builderAppendQueryParameter.appendQueryParameter("match_id", matchId);
                    ShareLiveContent shareLiveContent4 = this.currentContent;
                    if (shareLiveContent4 != null) {
                        cameraId = shareLiveContent4.getCameraId();
                    } else {
                        cameraId = null;
                    }
                    Uri.Builder builderAppendQueryParameter3 = builderAppendQueryParameter2.appendQueryParameter("camera_id", cameraId);
                    ShareLiveContent shareLiveContent5 = this.currentContent;
                    if (shareLiveContent5 != null) {
                        string = Integer.valueOf(shareLiveContent5.getCameraType()).toString();
                    } else {
                        string = null;
                    }
                    Uri.Builder builderAppendQueryParameter4 = builderAppendQueryParameter3.appendQueryParameter("camera_type", string).appendQueryParameter("share_platform", "chat_merge");
                    ShareLiveContent shareLiveContent6 = this.currentContent;
                    if (shareLiveContent6 != null) {
                        liveCommonShareParams = shareLiveContent6.getLiveCommonShareParams();
                    } else {
                        liveCommonShareParams = null;
                    }
                    String string2 = builderAppendQueryParameter4.appendQueryParameter("live_common_share_params", liveCommonShareParams).build().toString();
                    Intrinsics.checkNotNullExpressionValue(string2, "toString(...)");
                    C16ET c16etLIZ = C1726060uuP.LIZ(string2, "share_live_card");
                    c16etLIZ.LJFF = "smart_router";
                    c16etLIZ.LIZIZ();
                }
            } else {
                C16ET c16etLIZ2 = C1726060uuP.LIZ("aweme://user/profile/", "share_live_card");
                c16etLIZ2.LJFF = "smart_router";
                ShareLiveContent shareLiveContent7 = this.currentContent;
                if (shareLiveContent7 != null) {
                    roomOwnerId3 = shareLiveContent7.getRoomOwnerId();
                } else {
                    roomOwnerId3 = null;
                }
                c16etLIZ2.LIZJ.putExtra("uid", roomOwnerId3);
                ShareLiveContent shareLiveContent8 = this.currentContent;
                if (shareLiveContent8 != null) {
                    roomSecOwnerId = shareLiveContent8.getRoomSecOwnerId();
                } else {
                    roomSecOwnerId = null;
                }
                c16etLIZ2.LIZJ.putExtra("sec_user_id", roomSecOwnerId);
                c16etLIZ2.LIZJ.putExtra("enter_from", "chat");
                c16etLIZ2.LIZIZ();
            }
        } else {
            if (isUnLive()) {
                C16ET c16etLIZ3 = C1726060uuP.LIZ("aweme://user/profile/", "share_live_card");
                c16etLIZ3.LJFF = "smart_router";
                ShareLiveContent shareLiveContent9 = this.currentContent;
                if (shareLiveContent9 != null) {
                    roomOwnerId2 = shareLiveContent9.getRoomOwnerId();
                } else {
                    roomOwnerId2 = null;
                }
                c16etLIZ3.LIZJ.putExtra("uid", roomOwnerId2);
                ShareLiveContent shareLiveContent10 = this.currentContent;
                if (shareLiveContent10 != null) {
                    roomSecOwnerId2 = shareLiveContent10.getRoomSecOwnerId();
                }
                c16etLIZ3.LIZJ.putExtra("sec_user_id", roomSecOwnerId2);
                c16etLIZ3.LIZJ.putExtra("enter_from", "chat");
                c16etLIZ3.LIZIZ();
                return;
            }
            InterfaceC20666515nA shareService = C1027220cjF.LIZIZ().getShareService();
            String strLIZ = C2249361CuB.LIZ(this.mRoomMap, this.mLiveCardInfoMap, this.currentContent, this.currentMessage, true, false);
            Message message = this.currentMessage;
            if (message != null) {
                conversationType = message.getConversationType();
            } else {
                conversationType = -1;
            }
            Message message2 = this.currentMessage;
            if (message2 == null || (conversationId = message2.getConversationId()) == null) {
                conversationId = "";
            }
            shareService.LJI(conversationType, strLIZ, "live", null, conversationId);
            Bundle bundleBuildJumpRoomBundle = buildJumpRoomBundle();
            Room roomBuildCurrentRoomInfo = buildCurrentRoomInfo();
            C2249361CuB.LJFF("livesdk_live_sharecard_click", this.mRoomMap, this.mLiveCardInfoMap, this.currentContent, this.currentMessage, sessionInfo, getEnterMethod(), this.mLiveStartPlayTime, "card");
            ChatRoomLiveStateManager chatRoomLiveStateManager = this.mLiveStateManager;
            if (chatRoomLiveStateManager != null) {
                chatRoomLiveStateManager.LJI(getRoomOwnerId());
            }
            ShareLiveStateController shareLiveStateController = this.mStateController;
            if (shareLiveStateController != null) {
                ChatRoomLiveStateManager chatRoomLiveStateManager2 = this.mLiveStateManager;
                if (chatRoomLiveStateManager2 != null) {
                    str2 = chatRoomLiveStateManager2.b;
                } else {
                    str2 = null;
                }
                shareLiveStateController.LIZJ(roomBuildCurrentRoomInfo, bundleBuildJumpRoomBundle, str2, canUseCurrentRoom());
            }
            ShareLiveContent shareLiveContent11 = this.currentContent;
            if (shareLiveContent11 != null && (roomOwnerId = shareLiveContent11.getRoomOwnerId()) != null && (map = this.mLiveCardInfoMap) != null && (c2249371CuC = map.get(roomOwnerId)) != null && (c409400FuhLIZIZ = c2249371CuC.LIZIZ()) != null) {
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                eventMapBuilderNewBuilder.appendParam("enter_from", "chat");
                eventMapBuilderNewBuilder.appendParam("room_id", shareLiveContent11.getRoomId());
                eventMapBuilderNewBuilder.appendParam("anchor_id", roomOwnerId);
                if (sessionInfo.isSingleChat()) {
                    str = "private";
                } else {
                    str = "group";
                }
                eventMapBuilderNewBuilder.appendParam("chat_type", str);
                Message message3 = this.currentMessage;
                if (message3 != null) {
                    lValueOf = Long.valueOf(message3.getSender());
                } else {
                    lValueOf = null;
                }
                eventMapBuilderNewBuilder.appendParam("from_user_id", lValueOf);
                eventMapBuilderNewBuilder.appendParam("to_user_id", C0FQE.LIZ());
                Message message4 = this.currentMessage;
                if (message4 != null) {
                    lValueOf2 = Long.valueOf(message4.getConversationShortId());
                } else {
                    lValueOf2 = null;
                }
                eventMapBuilderNewBuilder.appendParam("conversation_id", lValueOf2);
                eventMapBuilderNewBuilder.appendParam("product_id", c409400FuhLIZIZ.LIZ());
                eventMapBuilderNewBuilder.appendParam("poi_device_samecity", c409400FuhLIZIZ.LIZIZ());
                eventMapBuilderNewBuilder.appendParam("click_type", "card_top_click");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("im_life_live_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveStreamCoverCellViewUI", "com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LiveStreamCoverCellViewUI", "contentClickListener", "(Lcom/ss/android/ugc/aweme/im/sdk/chat/SessionInfo;)V", "0");
            }
        }
        C571090MLg.LJI(this.currentMessage, "enterprise_click_company_message", null, null, 12);
        ShareLiveStateController shareLiveStateController2 = this.mStateController;
        if (shareLiveStateController2 != null) {
            shareLiveStateController2.e = sessionInfo;
        }
        getMHolderContext().LIZIZ(this.alphaAnimTouchHandle);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public View onCreateView(Context context, ViewGroup itemView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        View viewLIZIZ = C2234501CQz.LIZIZ(context, R.layout.__res_0x7f0d16ca, itemView, false, -1);
        Intrinsics.checkNotNullExpressionValue(viewLIZIZ, "getView(...)");
        return viewLIZIZ;
    }

    public final void bindCoverIv(UrlModel urlModel, String str) {
        float fLJI;
        if (urlModel == null) {
            ImFrescoHelper.LIZ.getClass();
            ImFrescoHelper.LJJIL(str, "roomCover is null");
            return;
        }
        if (C1748690vUu.LIZIZ(urlModel.getUrlList())) {
            RemoteImageView remoteImageView = this.coverIv;
            if (remoteImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coverIv");
                remoteImageView = null;
            }
            C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView);
            c555440Ljf.LIZ.setUrlModel(urlModel);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("cause_");
            sb.append(str);
            c555440Ljf.LIZ(StringBuilderCache.release(sb));
            CircleOptions.Builder builderNewBuilder = CircleOptions.newBuilder();
            if (ABIMExperienceOptPart1.LJFF()) {
                fLJI = ABIMExperienceOptPart1.LJIIL();
            } else {
                Context context = getItemView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                fLJI = ZoomUtils.LJI(context, 12);
            }
            builderNewBuilder.cornersRadius(fLJI);
            CircleOptions circleOptionsBuild = builderNewBuilder.build();
            FrescoLoadParams frescoLoadParams = c555440Ljf.LIZ;
            frescoLoadParams.LJJ = circleOptionsBuild;
            ImFrescoHelper.loadFresco(frescoLoadParams);
            return;
        }
        ImFrescoHelper.LIZ.getClass();
        ImFrescoHelper.LJJIL(str, "");
    }

    private final void changeToLive(Room room, String str) {
        LiveStatusCellLogic liveStatusCellLogic;
        List<String> groupIdList;
        UrlModel roomCover;
        ShareLiveContent shareLiveContent;
        String conversationId = null;
        boolean z = false;
        if (room.getCover() != null) {
            if (isShowBottomCardFix() || ((shareLiveContent = this.currentContent) != null && Intrinsics.areEqual(shareLiveContent.isSubCamera(), Boolean.TRUE))) {
                ShareLiveContent shareLiveContent2 = this.currentContent;
                if (shareLiveContent2 != null) {
                    roomCover = shareLiveContent2.getRoomCover();
                } else {
                    roomCover = null;
                }
            } else {
                roomCover = new UrlModel();
                ImageModel cover = room.getCover();
                Intrinsics.checkNotNull(cover);
                roomCover.setUri(cover.getUri());
                ImageModel cover2 = room.getCover();
                Intrinsics.checkNotNull(cover2);
                roomCover.setUrlList(cover2.getUrls());
            }
            bindCoverIv(roomCover, "LiveStreamCoverCellViewHolder");
        }
        ShareLiveContent shareLiveContent3 = this.currentContent;
        if (shareLiveContent3 != null && (groupIdList = shareLiveContent3.getGroupIdList()) != null) {
            Message message = this.currentMessage;
            if (message != null) {
                conversationId = message.getConversationId();
            }
            if (groupIdList.contains(conversationId)) {
                z = true;
            }
        }
        CellInteract cellInteractLIZ = getMHolderContext().LIZ();
        if (cellInteractLIZ != null && (liveStatusCellLogic = (LiveStatusCellLogic) cellInteractLIZ.LJIJI(LiveStatusCellLogic.class)) != null) {
            liveStatusCellLogic.changeToLive(z);
        }
        initPaidPresenterOnBind(room);
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellUI
    public /* bridge */ /* synthetic */ void onBindState(C05I4 c05i4, int i, List list) {
        onBindState((LiveStreamCoverState) c05i4, i, (List<? extends Object>) list);
    }

    public void onBindState(LiveStreamCoverState state, int i, List<? extends Object> payloads) {
        UrlModel roomCover;
        int iLJI;
        float fLJI;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(payloads, "payloads");
        this.currentMessage = state.getMsg();
        this.currentContent = state.getContent();
        this.sessionInfo = state.getMSessionInfo();
        this.mLivePlayHelper = state.getLivePlayHelper();
        RoundCornerFrameLayout roundCornerFrameLayout = null;
        if (state.getCoverPreloadData() != null) {
            C1746200vQt coverPreloadData = state.getCoverPreloadData();
            CircleOptions.Builder builder = new CircleOptions.Builder();
            if (ABIMExperienceOptPart1.LJFF()) {
                fLJI = ABIMExperienceOptPart1.LJIIL();
            } else {
                Context context = getItemView().getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                fLJI = ZoomUtils.LJI(context, 12);
            }
            builder.cornersRadius(fLJI);
            coverPreloadData.LJIIJJI = builder.build();
            RemoteImageView remoteImageView = this.coverIv;
            if (remoteImageView == null) {
                Intrinsics.throwUninitializedPropertyAccessException("coverIv");
                remoteImageView = null;
            }
            ImFrescoHelper.LJIIIZ(coverPreloadData, remoteImageView, null, null, null, false);
        } else {
            ShareLiveContent shareLiveContent = this.currentContent;
            if (shareLiveContent != null && shareLiveContent.getRoomCover() != null) {
                ShareLiveContent shareLiveContent2 = this.currentContent;
                if (shareLiveContent2 != null) {
                    roomCover = shareLiveContent2.getRoomCover();
                } else {
                    roomCover = null;
                }
                bindCoverIv(roomCover, "LiveStreamCoverCellViewHolder1");
            } else {
                RemoteImageView remoteImageView2 = this.coverIv;
                if (remoteImageView2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("coverIv");
                    remoteImageView2 = null;
                }
                C555440Ljf c555440Ljf = new C555440Ljf(remoteImageView2);
                c555440Ljf.LIZ.LJ = R.drawable.im_share_live_cover;
                c555440Ljf.LIZ("cause_LiveStreamCoverCellViewHolder2");
                ImFrescoHelper.loadFresco(c555440Ljf.LIZ);
            }
        }
        if (ABIMExperienceOptPart1.LJFF()) {
            iLJI = MathKt__MathJVMKt.roundToInt(ABIMExperienceOptPart1.LJIIL());
        } else {
            Context context2 = getItemView().getContext();
            Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
            iLJI = ZoomUtils.LJI(context2, 12);
        }
        RoundCornerFrameLayout roundCornerFrameLayout2 = this.liveStreamContainer;
        if (roundCornerFrameLayout2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("liveStreamContainer");
        } else {
            roundCornerFrameLayout = roundCornerFrameLayout2;
        }
        roundCornerFrameLayout.LIZ(iLJI, iLJI, iLJI, iLJI);
        bindRoomInfo();
        getMHolderContext().LIZLLL(this.contentClickListener);
        ShareLiveStateController shareLiveStateController = this.mStateController;
        if (shareLiveStateController != null) {
            Message message = this.currentMessage;
            ShareLiveContent shareLiveContent3 = this.currentContent;
            shareLiveStateController.b = message;
            shareLiveStateController.c = shareLiveContent3;
        }
    }

    @Override // X.C14U3
    public void setRoomData(HashMap<String, Room> map, HashMap<String, List<IChatGroupExtendData>> map2, HashMap<String, Long> roomUpdateTimeMap, Set<Long> set, HashMap<String, C2249371CuC> map3, HashMap<String, Boolean> map4) {
        Intrinsics.checkNotNullParameter(roomUpdateTimeMap, "roomUpdateTimeMap");
        this.mRoomMap = map;
        this.mChatGroupExtendDataMap = map2;
        this.mRoomUpdateTimeMap = roomUpdateTimeMap;
        this.mLiveCardInfoMap = map3;
        this.mDataReadyMap = map4;
        this.mDisplayedSet = set;
    }

    @Override // X.InterfaceC1702770uIq
    public void mobBindTime(long j, long j2, int i, int i2, Boolean bool, Message msg) {
        String string;
        Integer typeForMob;
        Intrinsics.checkNotNullParameter(msg, "msg");
        LiveStreamCoverState mState = getMState();
        if (mState == null || (typeForMob = mState.getTypeForMob()) == null || (string = typeForMob.toString()) == null) {
            string = "";
        }
        C1724700usD.LJIIIIZZ("21", string, String.valueOf(i), String.valueOf(i2));
    }
}
