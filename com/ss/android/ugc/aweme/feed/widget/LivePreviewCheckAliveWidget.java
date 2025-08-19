package com.ss.android.ugc.aweme.feed.widget;

import X.C0LNJ;
import X.C0LNR;
import X.C0ZO6;
import X.C0ZTU;
import X.C0ZVG;
import X.C0ZVH;
import X.C1EWD;
import X.C2008307n4;
import X.C779660UbR;
import X.C916260ZqH;
import X.C920120ZwV;
import X.InterfaceC1616790s4A;
import X.InterfaceC787010UnI;
import Y.AConsumerS109S0100000_22;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.event.RoomStatusEvent;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.message.PreviewUserBlockMessage;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.livesdkapi.service.ILiveService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.livesdk.preview.base.VHWidget;
import com.bytedance.livesdk.preview.viewmodel.PreviewViewHolderType;
import com.bytedance.livesdk.preview.viewmodel.VHPreviewContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.experiment.CheckLiveStatusByteLinkOpt;
import com.ss.android.ugc.aweme.feed.experiments.LivePreviewEndLiveCardExp;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.widget.LivePreviewCheckAliveWidget;
import com.ss.android.ugc.aweme.live.IAdSupportService;
import com.ss.android.ugc.aweme.live.Live;
import com.ss.android.ugc.aweme.live.LiveAdSupportService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS317S0000000_19;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.ALambdaS6S2100100_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes16.dex */
public final class LivePreviewCheckAliveWidget extends VHWidget {
    public long o;
    public Aweme p;
    public Room q;

    /* renamed from: t, reason: collision with root package name */
    public C0ZVG f10151t;
    public C0ZVH u;
    public boolean r = true;
    public final Lazy s = LazyKt__LazyJVMKt.lazy(AFLambdaS320S0000000_22.get$arr$(845));
    public final Lazy v = LazyKt__LazyJVMKt.lazy(AFLambdaS317S0000000_19.get$arr$(619));
    public final IAdSupportService w = LiveAdSupportService.LJIJ();
    public final C916260ZqH x = new OnMessageListener() { // from class: X.0ZqH
        @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
        public final void onMessage(IMessage iMessage) {
            Long lValueOf;
            Long lValueOf2;
            ILiveService serviceWithoutInit;
            if (iMessage != null && (iMessage instanceof PreviewUserBlockMessage)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("messageId=");
                AbstractC1602990rhu abstractC1602990rhu = (AbstractC1602990rhu) iMessage;
                CommonMessageData commonMessageData = abstractC1602990rhu.baseMessage;
                Long lValueOf3 = null;
                if (commonMessageData != null) {
                    lValueOf = Long.valueOf(commonMessageData.messageId);
                } else {
                    lValueOf = null;
                }
                sb.append(lValueOf);
                sb.append(", isSelected = ");
                sb.append(this.a.j);
                sb.append(", enterFromMerge=");
                sb.append(this.a.Eh().j);
                C1EWD.LIZJ(4, "LivePreviewCheckAliveWidget", StringBuilderCache.release(sb));
                LivePreviewCheckAliveWidget livePreviewCheckAliveWidget = this.a;
                CommonMessageData commonMessageData2 = abstractC1602990rhu.baseMessage;
                if (commonMessageData2 != null) {
                    lValueOf2 = Long.valueOf(commonMessageData2.roomId);
                } else {
                    lValueOf2 = null;
                }
                Room room = livePreviewCheckAliveWidget.q;
                if (room != null) {
                    lValueOf3 = Long.valueOf(room.getRoomId());
                }
                if (Intrinsics.areEqual(lValueOf2, lValueOf3) && (serviceWithoutInit = Live.getServiceWithoutInit()) != null) {
                    Boolean bool = Boolean.TRUE;
                    if (Intrinsics.areEqual(serviceWithoutInit.getLiveSettingValue("live_preview_block_draw", bool), bool)) {
                        this.a.yi(R.string.__res_0x7f1152ed, "block_draw_next");
                        C1EWD.LIZJ(4, "LivePreviewCheckAliveWidget", "DeleteLivePreviewEvent->CHECK_LIVE_TYPE_DRAW");
                    }
                }
            }
        }
    };

    @Override // com.bytedance.livesdk.preview.merge.AbsMergeWidget
    public final String getMergeTag() {
        return "LivePreviewCheckAliveWidget";
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void unLoad() {
        super.unLoad();
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void ti() {
        this.p = null;
        this.q = null;
        oi(MessageType.PREVIEW_USER_BLOCK_MESSAGE.getIntType(), this.x);
        this.o = 0L;
        zi(true);
        EventBusWrapper.unregister(this);
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Yh() {
        List<String> listLJII;
        super.Yh();
        if (!CheckLiveStatusByteLinkOpt.LIZ().LIZIZ() || ((listLJII = CheckLiveStatusByteLinkOpt.LIZ().LJII()) != null && !listLJII.contains(Eh().j))) {
            ui("draw", "preview", true);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x003b A[PHI: r0
      0x003b: PHI (r0v4 java.lang.String) = (r0v3 java.lang.String), (r0v8 java.lang.String) binds: [B:25:0x0038, B:18:0x0027] A[DONT_GENERATE, DONT_INLINE], RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String wi() {
        /*
            r3 = this;
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r3.q
            r2 = 0
            if (r0 == 0) goto L11
            com.bytedance.android.livesdkapi.depend.model.live.LiveStatusInfo r0 = r0.liveStatusInfo
            if (r0 == 0) goto L11
            int r1 = r0.getLiveStatus()
            r0 = 2
            if (r1 != r0) goto L11
            r2 = 1
        L11:
            java.lang.String r1 = ""
            if (r2 == 0) goto L2a
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r3.q
            if (r0 == 0) goto L29
            com.bytedance.android.livesdkapi.depend.model.live.LiveStatusInfo r0 = r0.liveStatusInfo
            if (r0 == 0) goto L29
            com.bytedance.android.live.base.model.user.User r0 = r0.getLiveUser()
            if (r0 == 0) goto L29
            java.lang.String r0 = r0.getIdStr()
            if (r0 != 0) goto L3b
        L29:
            return r1
        L2a:
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r3.q
            if (r0 == 0) goto L29
            com.bytedance.android.live.base.model.user.User r0 = r0.getOwner()
            if (r0 == 0) goto L29
            java.lang.String r0 = r0.getIdString()
            if (r0 != 0) goto L3b
            return r1
        L3b:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.widget.LivePreviewCheckAliveWidget.wi():java.lang.String");
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Wh() {
        InterfaceC1616790s4A<C0ZO6> interfaceC1616790s4ABl1;
        PublishSubject publishSubjectOnEvent;
        Disposable disposableSubscribe;
        C0ZVH c0zvh;
        InterfaceC1616790s4A interfaceC1616790s4A;
        PublishSubject publishSubjectOnEvent2;
        Disposable disposableSubscribe2;
        super.Wh();
        this.f10151t = (C0ZVG) Nh(C0ZVG.class);
        this.u = (C0ZVH) Nh(C0ZVH.class);
        if (!CheckLiveStatusByteLinkOpt.LIZ().LIZJ() && (c0zvh = this.u) != null && (interfaceC1616790s4A = (InterfaceC1616790s4A) c0zvh.c.LIZ(c0zvh, C0ZVH.e[1])) != null && (publishSubjectOnEvent2 = interfaceC1616790s4A.onEvent()) != null && (disposableSubscribe2 = publishSubjectOnEvent2.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 403), 154))) != null) {
            autoDispose(disposableSubscribe2);
        }
        C0ZVG c0zvg = this.f10151t;
        if (c0zvg != null && (interfaceC1616790s4ABl1 = c0zvg.bl1()) != null && (publishSubjectOnEvent = interfaceC1616790s4ABl1.onEvent()) != null && (disposableSubscribe = publishSubjectOnEvent.subscribe(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 404), 154))) != null) {
            autoDispose(disposableSubscribe);
        }
        EventBusWrapper.register(this);
    }

    @Subscribe
    public final void onLiveKickOutEvent(C0ZTU event) {
        Room room;
        Intrinsics.checkNotNullParameter(event, "event");
        if (this.j && (room = this.q) != null && event.LIZ == room.getRoomId()) {
            yi(-1, "LiveAudienceKickOut");
        }
    }

    public final void zi(boolean z) {
        this.r = z;
        Eh().ql1().setValue(Boolean.valueOf(z));
    }

    @Subscribe
    public final void onFollowLiveStatusChange(RoomStatusEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Room room = this.q;
        if (room != null && room.getId() == event.a && event.d) {
            zi(false);
            xi("watched");
        }
    }

    @Subscribe
    public final void onRoomDislike(C2008307n4 event) {
        Room room;
        Aweme aweme;
        Intrinsics.checkNotNullParameter(event, "event");
        if ((ABManager.getInstance().getBooleanValue(true, "live_enable_dislike_delete_preview", 31744, false) || ((aweme = this.p) != null && aweme.isAd())) && this.j && (room = this.q) != null && event.LIZ == room.getRoomId()) {
            yi(-1, "NotInterestingLiveReasonAction.dislikeLiveRoom");
        }
    }

    @Override // com.bytedance.livesdk.preview.base.VHWidget
    public final void Qh(Room room) {
        List<String> listLJII;
        C920120ZwV c920120ZwV;
        VHPreviewContext vHPreviewContextEh = Eh();
        Aweme aweme = null;
        if ((vHPreviewContextEh instanceof C920120ZwV) && (c920120ZwV = (C920120ZwV) vHPreviewContextEh) != null) {
            aweme = c920120ZwV.x2;
        }
        this.p = aweme;
        this.q = room;
        Ig(MessageType.PREVIEW_USER_BLOCK_MESSAGE.getIntType(), this.x);
        if (!CheckLiveStatusByteLinkOpt.LIZ().LIZLLL() || ((listLJII = CheckLiveStatusByteLinkOpt.LIZ().LJII()) != null && !listLJII.contains(Eh().j))) {
            ui("boost", "preview_before", true);
        }
        EventBusWrapper.register(this);
    }

    public final void xi(String str) {
        Room room;
        String str2;
        String idString;
        long jLongValue;
        long jLongValue2;
        if (!this.r && (room = this.q) != null && room.getLiveRoomMode() != 5) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            Aweme aweme = this.p;
            VHPreviewContext vHPreviewContextEh = Eh();
            if (vHPreviewContextEh != null) {
                str2 = vHPreviewContextEh.j;
            } else {
                str2 = null;
            }
            eventMapBuilderNewBuilder.appendParam("enter_from_merge", CommonAdDataBaseUtils.LJJIII(aweme, str2));
            User owner = room.getOwner();
            if (owner == null || (idString = owner.getIdString()) == null) {
                idString = "0";
            }
            eventMapBuilderNewBuilder.appendParam("anchor_id", idString);
            eventMapBuilderNewBuilder.appendParam("room_id", room.getId());
            eventMapBuilderNewBuilder.appendParam("enter_method", "live_cell");
            eventMapBuilderNewBuilder.appendParam("type", str);
            String str3 = Eh().f7902J;
            if (str3 == null) {
                str3 = "draw";
            }
            eventMapBuilderNewBuilder.appendParam("resume_type", str3);
            Long l = Eh().K;
            long jLongValue3 = -1;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = -1;
            }
            eventMapBuilderNewBuilder.appendParam("frontier_conn_status", jLongValue);
            Long l2 = Eh().L;
            if (l2 != null) {
                jLongValue2 = l2.longValue();
            } else {
                jLongValue2 = -1;
            }
            eventMapBuilderNewBuilder.appendParam("last_disconn_ms", jLongValue2);
            Long l3 = Eh().M;
            if (l3 != null) {
                jLongValue3 = l3.longValue();
            }
            eventMapBuilderNewBuilder.appendParam("last_conn_ms", jLongValue3);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("livesdk_livecell_finish_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.widget.LivePreviewCheckAliveWidget", "com.ss.android.ugc.aweme.feed.widget.LivePreviewCheckAliveWidget", "logLiveNotAlive", "(Ljava/lang/String;)V", "0");
        }
    }

    public final void yi(int i, String str) {
        if (Eh().x1 != PreviewViewHolderType.DetailPreviewLiveViewHolder) {
            C0LNJ c0lnj = new C0LNJ(Eh().j, i, this.p, str);
            if (Intrinsics.areEqual(c0lnj.LIZJ, "draw")) {
                C779660UbR c779660UbR = LivePreviewEndLiveCardExp.LIZ;
                if (LivePreviewEndLiveCardExp.LIZ(Eh().j)) {
                    EventBusWrapper.post(new C0LNR(this.p, c0lnj));
                    return;
                }
            }
            EventBusWrapper.post(c0lnj);
        }
    }

    public final void ui(String str, String str2, boolean z) {
        long roomId;
        boolean zContains;
        String requestId;
        IRoom liveRoom;
        String strWi = wi();
        if (TextUtils.isEmpty(strWi)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("checkAlive_error intercepted by uid ");
            sb.append(strWi);
            C1EWD.LIZJ(4, "LivePreviewCheckAliveWidget", StringBuilderCache.release(sb));
            return;
        }
        if (!z && System.currentTimeMillis() - this.o < 5000) {
            C1EWD.LIZJ(4, "LivePreviewCheckAliveWidget", "checkAlive_error intercepted by min duration");
            return;
        }
        String strValueOf = String.valueOf(this.w.LJIIIIZZ(this.p));
        String strValueOf2 = String.valueOf(this.w.LJIIL(this.p));
        String str3 = (String) BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.ss.android.ugc.aweme.feed.widget.LivePreviewCheckAliveWidget$checkAlive$requestTag$1
            @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
            public final int triggerType() {
                return 0;
            }
        }).second;
        this.o = System.currentTimeMillis();
        Aweme aweme = this.p;
        if (aweme != null && (liveRoom = aweme.getLiveRoom()) != null) {
            roomId = liveRoom.getRoomId();
        } else {
            roomId = 0;
        }
        List<String> listLJI = CheckLiveStatusByteLinkOpt.LIZ().LJI();
        if (listLJI != null) {
            zContains = listLJI.contains(str);
        } else {
            zContains = false;
        }
        InterfaceC787010UnI interfaceC787010UnI = (InterfaceC787010UnI) this.v.getValue();
        int iLJ = ((InterfaceC787010UnI) this.v.getValue()).LJ(this.p, Eh().j);
        Aweme aweme2 = this.p;
        if (aweme2 == null || (requestId = aweme2.getRequestId()) == null) {
            requestId = null;
        }
        Disposable disposableLIZIZ = interfaceC787010UnI.LIZIZ(strWi, iLJ, strValueOf, strValueOf2, requestId, ProfileManager.VERSION, str3, new ALambdaS6S2100100_22(this, strWi, roomId, str, 1), new ALambdaS906S0100000_22(this, 402), str2, zContains);
        if (disposableLIZIZ != null) {
            autoDispose(disposableLIZIZ);
        }
    }
}
