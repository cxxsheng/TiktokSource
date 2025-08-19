package com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive;

import X.C0MXR;
import X.C1704980uMP;
import X.C1723450uqC;
import com.bytedance.android.livesdkapi.depend.model.live.ChatGroupExtendData;
import com.bytedance.android.livesdkapi.depend.model.live.IChatGroupExtendData;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.InjectionViewModelKt;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.test.ShareLivePendantShowConfig;
import com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.test.ShareLivePendantShowSettings;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent;
import com.ss.android.ugc.aweme.im.sdk.chat.viewholder.ChatRoomLiveStateManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt;
import kotlin.coroutines.jvm.internal.BaseContinuationImpl;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.ALambdaS921S0100000_37;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;

/* loaded from: classes44.dex */
public final class LivePendantInfoCellLogic extends AbsCellLogic<LivePendantInfoState, LivePendantInfoUI> {
    public List<IChatGroupExtendData> chatGroupExtendDataArray;
    public final ShareLiveContent content;
    public int curShowType;
    public long internalTs;
    public ChatRoomLiveStateManager mLiveStateManager;
    public final C1704980uMP<C0MXR<? extends BaseContent>> param;
    public Job repeatJob;

    public final C1704980uMP<C0MXR<? extends BaseContent>> getParam() {
        return this.param;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic
    public C0MXR<? extends BaseContent> getSplitData() {
        return this.param.LIZIZ;
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void onDestroy() {
        super.onDestroy();
        cancelUpdatePendantInfoJob();
    }

    private final void cancelUpdatePendantInfoJob() {
        Job job = this.repeatJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.repeatJob = null;
        this.curShowType = -1;
    }

    public final void cancelPendantInfoSyncShow() {
        cancelUpdatePendantInfoJob();
        setState(AFLambdaS395S0000000_37.get$arr$(69));
    }

    public final void preViewEnd() {
        setState(AFLambdaS395S0000000_37.get$arr$(71));
    }

    @Override // com.ss.android.ugc.aweme.im.business.chat.msgcell.common.AbsCellLogic, X.InterfaceC1710700uVd
    public void asyncUpdateState() {
        if (this.mLiveStateManager == null) {
            this.mLiveStateManager = (ChatRoomLiveStateManager) InjectionViewModelKt.LIZIZ(getCellInteract().LJIILLIIL(), "live_state_manager");
        }
    }

    private final void createUpdatePendantInfoJob() {
        Integer numValueOf;
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("createUpdatePendantInfoJob, chatGroupExtendDataArray.size=");
        List<IChatGroupExtendData> list = this.chatGroupExtendDataArray;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        List<IChatGroupExtendData> list2 = this.chatGroupExtendDataArray;
        if (list2 != null && !list2.isEmpty()) {
            List<IChatGroupExtendData> list3 = this.chatGroupExtendDataArray;
            if (list3 != null && list3.size() == 1) {
                cancelUpdatePendantInfoJob();
                setState(new ALambdaS921S0100000_37(this, 367));
                return;
            }
            Job job = this.repeatJob;
            if (job != null && !job.isCancelled()) {
                return;
            }
            cancelUpdatePendantInfoJob();
            this.repeatJob = BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, Dispatchers.getMain(), null, new AnonymousClass3(null), 2, null);
            return;
        }
        cancelUpdatePendantInfoJob();
        setState(AFLambdaS395S0000000_37.get$arr$(70));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public LivePendantInfoCellLogic(C1704980uMP<? extends C0MXR<? extends BaseContent>> param) {
        super(param.LIZ, param.LIZJ);
        Intrinsics.checkNotNullParameter(param, "param");
        this.param = param;
        T t2 = getSplitData().LIZIZ;
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.im.sdk.chat.model.ShareLiveContent");
        this.content = (ShareLiveContent) t2;
        this.curShowType = -1;
        this.internalTs = PageSessionHandleDelay.DEFAULT;
    }

    @DebugMetadata(c = "com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LivePendantInfoCellLogic$createUpdatePendantInfoJob$3", f = "LivePendantCellLogic.kt", i = {}, l = {254}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.ss.android.ugc.aweme.im.sdk.chat.cell.content.sharelive.LivePendantInfoCellLogic$createUpdatePendantInfoJob$3, reason: invalid class name */
    /* loaded from: classes32.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        public int label;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return LivePendantInfoCellLogic.this.new AnonymousClass3(continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((BaseContinuationImpl) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object next;
            Integer type;
            long j;
            IChatGroupExtendData iChatGroupExtendData;
            Integer type2;
            Object chatGroupExtendData;
            Object coroutine_suspended = IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i != 0 && i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            do {
                LivePendantInfoCellLogic livePendantInfoCellLogic = LivePendantInfoCellLogic.this;
                List<IChatGroupExtendData> list = livePendantInfoCellLogic.chatGroupExtendDataArray;
                Integer numBoxInt = null;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            IChatGroupExtendData iChatGroupExtendData2 = (IChatGroupExtendData) next;
                            if (iChatGroupExtendData2 != null) {
                                Integer type3 = iChatGroupExtendData2.getType();
                                int i2 = livePendantInfoCellLogic.curShowType;
                                if (type3 != null && type3.intValue() == i2) {
                                    break;
                                }
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                } else {
                    next = null;
                }
                List<IChatGroupExtendData> list2 = LivePendantInfoCellLogic.this.chatGroupExtendDataArray;
                if (list2 != null) {
                    if (next == null) {
                        chatGroupExtendData = new ChatGroupExtendData();
                    } else {
                        chatGroupExtendData = next;
                    }
                    numBoxInt = Boxing.boxInt(list2.indexOf(chatGroupExtendData));
                }
                int iIntValue = -1;
                if (next == null) {
                    LivePendantInfoCellLogic livePendantInfoCellLogic2 = LivePendantInfoCellLogic.this;
                    List<IChatGroupExtendData> list3 = livePendantInfoCellLogic2.chatGroupExtendDataArray;
                    if (list3 != null && (iChatGroupExtendData = list3.get(0)) != null && (type2 = iChatGroupExtendData.getType()) != null) {
                        iIntValue = type2.intValue();
                    }
                    livePendantInfoCellLogic2.curShowType = iIntValue;
                    LivePendantInfoCellLogic livePendantInfoCellLogic3 = LivePendantInfoCellLogic.this;
                    livePendantInfoCellLogic3.setState(new ALambdaS921S0100000_37(livePendantInfoCellLogic3, 368));
                } else {
                    LivePendantInfoCellLogic livePendantInfoCellLogic4 = LivePendantInfoCellLogic.this;
                    List<IChatGroupExtendData> list4 = livePendantInfoCellLogic4.chatGroupExtendDataArray;
                    if (list4 != null && numBoxInt != null && numBoxInt.intValue() >= 0 && list4.size() > 0) {
                        IChatGroupExtendData iChatGroupExtendData3 = list4.get((numBoxInt.intValue() + 1) % list4.size());
                        if (iChatGroupExtendData3 != null && (type = iChatGroupExtendData3.getType()) != null) {
                            iIntValue = type.intValue();
                        }
                        livePendantInfoCellLogic4.curShowType = iIntValue;
                        livePendantInfoCellLogic4.setState(new ALambdaS921S0100000_37(iChatGroupExtendData3, 369));
                    }
                }
                j = LivePendantInfoCellLogic.this.internalTs;
                this.label = 1;
            } while (DelayKt.delay(j, this) != coroutine_suspended);
            return coroutine_suspended;
        }
    }

    public final void updatePendantInfo(List<IChatGroupExtendData> chatGroupExtendDataList) {
        boolean zIsLiving;
        boolean z;
        Integer numValueOf;
        ChatRoomLiveStateManager chatRoomLiveStateManager;
        int interval;
        Intrinsics.checkNotNullParameter(chatGroupExtendDataList, "chatGroupExtendDataList");
        LiveStatusCellLogic liveStatusCellLogic = (LiveStatusCellLogic) getCellInteract().LJIJI(LiveStatusCellLogic.class);
        if (liveStatusCellLogic != null) {
            zIsLiving = liveStatusCellLogic.isLiving();
        } else {
            zIsLiving = false;
        }
        if (zIsLiving && !((LivePendantInfoState) getStateReference().LIZ).getPreViewEnd()) {
            z = true;
        } else {
            z = false;
        }
        IMModuleTag iMModuleTag = IMModuleTag.CHAT_ROOM;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updatePendantInfo, chatGroupExtendDataArray.size=");
        List<IChatGroupExtendData> list = this.chatGroupExtendDataArray;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", content.roomId=");
        sb.append(this.content.getRoomId());
        sb.append(", isLive=");
        sb.append(z);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        ShareLivePendantShowSettings.LIZ.getClass();
        Lazy lazy = ShareLivePendantShowSettings.LIZJ;
        if (((ShareLivePendantShowConfig) lazy.getValue()).getShow() == 1) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(getSessionInfo().getConversationId());
            if (z && conversationLJII != null && conversationLJII.isGroupChat() && (chatRoomLiveStateManager = this.mLiveStateManager) != null) {
                String roomOwnerId = this.content.getRoomOwnerId();
                String roomSecOwnerId = this.content.getRoomSecOwnerId();
                String str = "";
                if (roomSecOwnerId == null) {
                    roomSecOwnerId = "";
                }
                String roomId = this.content.getRoomId();
                if (roomId != null) {
                    str = roomId;
                }
                if (((ShareLivePendantShowConfig) lazy.getValue()).getInterval() <= 0) {
                    interval = ShareLivePendantShowSettings.LIZIZ.getInterval();
                } else {
                    interval = ((ShareLivePendantShowConfig) lazy.getValue()).getInterval();
                }
                chatRoomLiveStateManager.LJIILL(interval * 1000, roomOwnerId, roomSecOwnerId, str);
            }
            this.chatGroupExtendDataArray = chatGroupExtendDataList;
            if (!z) {
                cancelUpdatePendantInfoJob();
                setState(AFLambdaS395S0000000_37.get$arr$(72));
                return;
            } else {
                createUpdatePendantInfoJob();
                return;
            }
        }
        IMLog2.LJIIJ(iMModuleTag, "updatePendantInfo return", null);
    }
}
