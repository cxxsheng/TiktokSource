package kotlin.jvm.internal;

import X.AbstractC1580530r7g;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1428380nAH;
import X.C1578720r4l;
import X.C1578830r4w;
import X.C1578900r53;
import X.C1579350r5m;
import X.C1580810r88;
import X.C1585380rFV;
import X.C1595140rVF;
import X.C1595420rVh;
import X.C1605150rlO;
import X.C1605160rlP;
import X.C1621630sBy;
import X.C1637570sbg;
import X.C1640740sgn;
import X.C1642800sk7;
import X.C1645280so7;
import X.C20936016pX;
import X.C21248617yr;
import X.C2582009xP;
import X.C266750AQs;
import X.C267290ASu;
import X.C941030aUE;
import X.C945080aal;
import X.C946800adX;
import X.InterfaceC1579000r5D;
import X.InterfaceC1579180r5V;
import X.InterfaceC1579360r5n;
import X.InterfaceC1591810rPs;
import X.InterfaceC1702406ep;
import X.InterfaceC20867216eR;
import Y.AConsumerS119S0100000_32;
import android.content.Context;
import androidx.core.util.Consumer;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.live.base.model.message.IItemShareMessage;
import com.bytedance.android.live.base.model.message.ITrafficSceneMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.utils.ExceptionUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.network.response.RequestError;
import com.bytedance.android.live.recharge.IRechargeService;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.room.incentiveinfo.datamonitor.AnchorTrafficSupportDataChangeMonitor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IProp;
import com.bytedance.android.livesdk.gift.model.ISendGiftResult;
import com.bytedance.android.livesdk.gift.platform.format.service.FormatSendGiftService;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.utils.ChatChannelUtils;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageChangeSource;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageType;
import com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelManager;
import com.bytedance.android.livesdk.interactivity.chatchannel.usecase.ChatChannelCreateAndInviteRequestV2;
import com.bytedance.android.livesdk.interactivity.chatchannel.usecase.ChatChannelCreateAndInviteRequestV3;
import com.bytedance.android.livesdk.interactivity.chatchannel.widget.invite.ChannelEmptyWidget;
import com.bytedance.android.livesdk.interactivity.comment.share.InteractivityShareAppLogger;
import com.bytedance.android.livesdk.interactivity.pin.container.v2.PinContainerHighlightProcessor;
import com.bytedance.android.livesdk.log.model.SendGiftResultLog;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Observable;
import io.reactivex.ObservableEmitter;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import org.json.JSONException;

/* loaded from: classes27.dex */
public class ALambdaS40S0200100_32 extends Lambda implements Function1 {
    public final int $t;
    public long j2;
    public Object l0;
    public Object l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S0200100_32(ChatChannelManager chatChannelManager, long j, C1578720r4l c1578720r4l, int i) {
        super(1);
        this.$t = i;
        this.l1 = chatChannelManager;
        this.j2 = j;
        this.l0 = c1578720r4l;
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

    public static /* bridge */ /* synthetic */ Object invoke$10(ALambdaS40S0200100_32 aLambdaS40S0200100_32, Object obj) {
        Throwable th = (Throwable) obj;
        C267290ASu.LIZIZ("unpin failed", th);
        ExceptionUtils.handleException(((PinContainerHighlightProcessor) aLambdaS40S0200100_32.l1).getContext(), th);
        C1595420rVh.LIZJ((C1595140rVF) aLambdaS40S0200100_32.l0, th, aLambdaS40S0200100_32.j2, null, ((PinContainerHighlightProcessor) aLambdaS40S0200100_32.l1).LJIL());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$11(ALambdaS40S0200100_32 aLambdaS40S0200100_32, Object obj) {
        Throwable th = (Throwable) obj;
        C267290ASu.LIZIZ("remove all failed", th);
        ExceptionUtils.handleException(((PinContainerHighlightProcessor) aLambdaS40S0200100_32.l1).getContext(), th);
        C1595420rVh.LIZJ((C1595140rVF) aLambdaS40S0200100_32.l0, th, aLambdaS40S0200100_32.j2, null, ((PinContainerHighlightProcessor) aLambdaS40S0200100_32.l1).LJIL());
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$4(ALambdaS40S0200100_32 aLambdaS40S0200100_32, Object obj) {
        Throwable th = (Throwable) obj;
        Boolean bool = C1578830r4w.LIZ;
        C1578830r4w.LJII((InterfaceC1579180r5V) aLambdaS40S0200100_32.l0, th, aLambdaS40S0200100_32.j2);
        if (th instanceof ApiServerException) {
            ToastUtil.centerToast(((ApiServerException) th).getPrompt());
        }
        Disposable disposable = ((ChatChannelCreateAndInviteRequestV2) aLambdaS40S0200100_32.l1).c;
        if (disposable != null) {
            disposable.dispose();
        }
        AbstractC1580530r7g.e = false;
        ToastUtil.centerToast(R.string.__res_0x7f119326);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$5(kotlin.jvm.internal.ALambdaS40S0200100_32 r5, java.lang.Object r6) {
        /*
            X.0aUE r6 = (X.C941030aUE) r6
            java.lang.Boolean r0 = X.C1578830r4w.LIZ
            java.lang.Object r3 = r5.l0
            X.0r5V r3 = (X.InterfaceC1579180r5V) r3
            java.lang.String r2 = r6.logId
            long r0 = r5.j2
            X.C1578830r4w.LJIIIIZZ(r3, r2, r0)
            T r0 = r6.data
            X.0r6w r0 = (X.C1580070r6w) r0
            if (r0 == 0) goto L37
            int r4 = r0.LIZJ
            long r2 = r0.LIZ
            java.lang.String r0 = r0.LIZIZ
            if (r0 != 0) goto L1f
        L1d:
            java.lang.String r0 = ""
        L1f:
            java.lang.Object r1 = r5.l1
            com.bytedance.android.livesdk.interactivity.chatchannel.usecase.ChatChannelCreateAndInviteRequestV3 r1 = (com.bytedance.android.livesdk.interactivity.chatchannel.usecase.ChatChannelCreateAndInviteRequestV3) r1
            com.bytedance.android.livehostapi.business.depend.share.ShareParams r0 = r1.LIZ(r4, r2, r0)
            r1.j = r0
            java.lang.Object r0 = r5.l1
            com.bytedance.android.livesdk.interactivity.chatchannel.usecase.ChatChannelCreateAndInviteRequestV3 r0 = (com.bytedance.android.livesdk.interactivity.chatchannel.usecase.ChatChannelCreateAndInviteRequestV3) r0
            io.reactivex.disposables.Disposable r0 = r0.c
            if (r0 == 0) goto L34
            r0.dispose()
        L34:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L37:
            r4 = 0
            r2 = -1
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS40S0200100_32.invoke$5(kotlin.jvm.internal.ALambdaS40S0200100_32, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$6(ALambdaS40S0200100_32 aLambdaS40S0200100_32, Object obj) {
        Throwable th = (Throwable) obj;
        Boolean bool = C1578830r4w.LIZ;
        C1578830r4w.LJII((InterfaceC1579180r5V) aLambdaS40S0200100_32.l0, th, aLambdaS40S0200100_32.j2);
        if (th instanceof ApiServerException) {
            ToastUtil.centerToast(((ApiServerException) th).getPrompt());
        }
        Disposable disposable = ((ChatChannelCreateAndInviteRequestV3) aLambdaS40S0200100_32.l1).c;
        if (disposable != null) {
            disposable.dispose();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:12:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$3(kotlin.jvm.internal.ALambdaS40S0200100_32 r5, java.lang.Object r6) {
        /*
            X.0aUE r6 = (X.C941030aUE) r6
            java.lang.Boolean r0 = X.C1578830r4w.LIZ
            java.lang.Object r3 = r5.l0
            X.0r5V r3 = (X.InterfaceC1579180r5V) r3
            java.lang.String r2 = r6.logId
            long r0 = r5.j2
            X.C1578830r4w.LJIIIIZZ(r3, r2, r0)
            T r0 = r6.data
            X.0r6w r0 = (X.C1580070r6w) r0
            if (r0 == 0) goto L4b
            int r4 = r0.LIZJ
            long r1 = r0.LIZ
            java.lang.String r3 = r0.LIZIZ
            if (r3 != 0) goto L1f
        L1d:
            java.lang.String r3 = ""
        L1f:
            java.lang.Object r6 = r5.l1
            com.bytedance.android.livesdk.interactivity.chatchannel.usecase.ChatChannelCreateAndInviteRequestV2 r6 = (com.bytedance.android.livesdk.interactivity.chatchannel.usecase.ChatChannelCreateAndInviteRequestV2) r6
            java.lang.Object r5 = r5.l0
            X.0r5V r5 = (X.InterfaceC1579180r5V) r5
            io.reactivex.disposables.Disposable r0 = r6.c
            if (r0 == 0) goto L2e
            r0.dispose()
        L2e:
            com.bytedance.android.livehostapi.business.depend.share.ShareParams r4 = r6.LIZ(r4, r1, r3)
            java.lang.Class<com.bytedance.android.livehostapi.business.IHostBusiness> r0 = com.bytedance.android.livehostapi.business.IHostBusiness.class
            com.bytedance.android.live.base.IService r3 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livehostapi.business.IHostBusiness r3 = (com.bytedance.android.livehostapi.business.IHostBusiness) r3
            if (r3 == 0) goto L48
            android.content.Context r2 = r6.f
            java.util.List<X.0rFV> r1 = r6.h
            X.0r4g r0 = new X.0r4g
            r0.<init>()
            r3.shareInviteMsg(r2, r4, r1, r0)
        L48:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L4b:
            r4 = 0
            r1 = -1
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS40S0200100_32.invoke$3(kotlin.jvm.internal.ALambdaS40S0200100_32, java.lang.Object):java.lang.Object");
    }

    public static /* bridge */ /* synthetic */ Object invoke$8(ALambdaS40S0200100_32 aLambdaS40S0200100_32, Object obj) {
        List it = (List) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        ChannelEmptyWidget channelEmptyWidget = (ChannelEmptyWidget) aLambdaS40S0200100_32.l1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("load group chat success. num=");
        sb.append(it.size());
        sb.append(" cost=");
        sb.append(System.currentTimeMillis() - aLambdaS40S0200100_32.j2);
        channelEmptyWidget.Ig(StringBuilderCache.release(sb));
        ((ArrayList) ((ChannelEmptyWidget) aLambdaS40S0200100_32.l1).f).addAll(it);
        ((ObservableEmitter) aLambdaS40S0200100_32.l0).onComplete();
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$0(ALambdaS40S0200100_32 aLambdaS40S0200100_32, Object obj) {
        ((ITrafficSceneMessage) ((IMessage) aLambdaS40S0200100_32.l0)).setStatus(2L);
        C1605160rlP c1605160rlP = ((AnchorTrafficSupportDataChangeMonitor) aLambdaS40S0200100_32.l1).i.get(Long.valueOf(aLambdaS40S0200100_32.j2));
        if (c1605160rlP != null) {
            c1605160rlP.LIZIZ = (IMessage) aLambdaS40S0200100_32.l0;
        }
        AnchorTrafficSupportDataChangeMonitor anchorTrafficSupportDataChangeMonitor = (AnchorTrafficSupportDataChangeMonitor) aLambdaS40S0200100_32.l1;
        C1605160rlP c1605160rlP2 = anchorTrafficSupportDataChangeMonitor.i.get(Long.valueOf(aLambdaS40S0200100_32.j2));
        if (c1605160rlP2 == null) {
            c1605160rlP2 = ((AnchorTrafficSupportDataChangeMonitor) aLambdaS40S0200100_32.l1).h;
        }
        anchorTrafficSupportDataChangeMonitor.LJFF(C1605150rlO.LIZ(c1605160rlP2));
        HashMap<Long, Disposable> map = ((AnchorTrafficSupportDataChangeMonitor) aLambdaS40S0200100_32.l1).n;
        Long lValueOf = Long.valueOf(aLambdaS40S0200100_32.j2);
        AnchorTrafficSupportDataChangeMonitor anchorTrafficSupportDataChangeMonitor2 = (AnchorTrafficSupportDataChangeMonitor) aLambdaS40S0200100_32.l1;
        Observable observableDelay = Observable.just("").delay(9500L, TimeUnit.MILLISECONDS);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Disposable disposableSubscribe = observableDelay.compose(new C945080aal()).subscribe(new AConsumerS119S0100000_32((Function1) new ALambdaS58S0100100_32((AnchorTrafficSupportDataChangeMonitor) aLambdaS40S0200100_32.l1, aLambdaS40S0200100_32.j2, 6), 61));
        Intrinsics.checkNotNullExpressionValue(disposableSubscribe, "subscribe(...)");
        anchorTrafficSupportDataChangeMonitor2.LIZJ(disposableSubscribe);
        map.put(lValueOf, disposableSubscribe);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static /* bridge */ /* synthetic */ java.lang.Object invoke$2(kotlin.jvm.internal.ALambdaS40S0200100_32 r9, java.lang.Object r10) {
        /*
            X.0aUE r10 = (X.C941030aUE) r10
            java.lang.Object r1 = r9.l1
            com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelManager r1 = (com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelManager) r1
            T r0 = r10.data
            X.0r5r r0 = (X.C1579400r5r) r0
            X.0r6L r2 = r0.LIZ
            r3 = 1
            long r4 = r9.j2
            r6 = 8
            com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannel r5 = com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelManager.Zk1(r1, r2, r3, r4, r6)
            if (r5 == 0) goto Lbb
            long r0 = r9.j2
            java.lang.Object r3 = r9.l1
            com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelManager r3 = (com.bytedance.android.livesdk.interactivity.chatchannel.manager.ChatChannelManager) r3
            java.lang.Object r4 = r9.l0
            X.0r4l r4 = (X.C1578720r4l) r4
            X.C1578850r4y.LJ(r5)
            java.lang.Boolean r2 = X.C1578830r4w.LIZ
            java.lang.String r2 = r10.logId
            X.C1578830r4w.LIZJ(r5, r2, r0)
            long r6 = r5.a
            T r0 = r10.data
            X.0r5r r0 = (X.C1579400r5r) r0
            com.bytedance.android.livesdkapi.message.Text r9 = r0.LIZIZ
            X.0r5Q r8 = new X.0r5Q
            r8.<init>()
            com.bytedance.android.livesdkapi.message.CommonMessageData r2 = new com.bytedance.android.livesdkapi.message.CommonMessageData
            r2.<init>()
            r0 = 0
            r2.messageId = r0
            r2.channelId = r6
            r2.setDisplayText(r9)
            r8.baseMessage = r2
            r0 = 1
            r8.b = r0
            r3.hL(r8)
            long r0 = r5.a
            r3.g80(r0)
            long r1 = r5.a
            com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageChangeSource r0 = com.bytedance.android.livesdk.interactivity.api.publicscreen.viewpager.PublicScreenAreaPageChangeSource.ChannelCreate
            r3.sI0(r1, r0)
            kotlin.jvm.internal.ALambdaS505S0200000_32 r1 = new kotlin.jvm.internal.ALambdaS505S0200000_32
            r0 = 157(0x9d, float:2.2E-43)
            r1.<init>(r5, r10, r0)
            r3.cl1(r1)
            r3.kl1()
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            r3 = 0
            if (r4 == 0) goto Lbe
            boolean r0 = r4.LIZIZ
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
        L75:
            java.lang.String r1 = X.C1578730r4m.LJIIIIZZ(r0)
            java.lang.String r0 = "is_group"
            r2.put(r0, r1)
            if (r4 == 0) goto L9e
            java.lang.String r1 = r4.LJFF
            if (r1 == 0) goto L89
            java.lang.String r0 = "group_list"
            r2.put(r0, r1)
        L89:
            java.lang.String r1 = r4.LJ
            if (r1 == 0) goto L92
            java.lang.String r0 = "friend_list"
            r2.put(r0, r1)
        L92:
            int r0 = r4.LIZLLL
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r1 = r0.toString()
            if (r1 != 0) goto La0
        L9e:
            java.lang.String r1 = "0"
        La0:
            java.lang.String r0 = "number"
            r2.put(r0, r1)
            if (r4 == 0) goto Lad
            boolean r0 = r4.LIZJ
            java.lang.Boolean r3 = java.lang.Boolean.valueOf(r0)
        Lad:
            java.lang.String r1 = X.C1578730r4m.LJIIIIZZ(r3)
            java.lang.String r0 = "is_repeat"
            r2.put(r0, r1)
            java.lang.String r0 = "livesdk_match_chat_channel_set_success"
            X.C1578730r4m.LJII(r0, r2)
        Lbb:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        Lbe:
            r0 = r3
            goto L75
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.jvm.internal.ALambdaS40S0200100_32.invoke$2(kotlin.jvm.internal.ALambdaS40S0200100_32, java.lang.Object):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$9(ALambdaS40S0200100_32 aLambdaS40S0200100_32, Object obj) {
        String strLJJIII;
        InterfaceC1591810rPs roomDataContext;
        InterfaceC1702406ep<IMessageManager> interfaceC1702406epLJIIL;
        IMessageManager value;
        C941030aUE c941030aUE = (C941030aUE) obj;
        C2582009xP c2582009xP = (C2582009xP) c941030aUE.data;
        if (c2582009xP != null) {
            FlexModel flexModel = (FlexModel) C21248617yr.LIZLLL(IItemShareMessage.class);
            C1428380nAH c1428380nAH = (C1428380nAH) aLambdaS40S0200100_32.l0;
            long j = aLambdaS40S0200100_32.j2;
            IItemShareMessage iItemShareMessage = (IItemShareMessage) flexModel;
            ICommonMessageData iCommonMessageData = (ICommonMessageData) ((FlexModel) C21248617yr.LIZLLL(ICommonMessageData.class));
            iCommonMessageData.setCreateTime(System.currentTimeMillis());
            iCommonMessageData.setRoomId(j);
            iCommonMessageData.setMessageId(-1L);
            iCommonMessageData.setShowMsg(true);
            iCommonMessageData.setMessageId(c2582009xP.LIZLLL);
            iCommonMessageData.setMethod("WebcastItemShareMessage");
            iItemShareMessage.setBaseMessage(iCommonMessageData);
            iItemShareMessage.setShareText(c2582009xP.LIZ);
            iItemShareMessage.setItemStyle(c2582009xP.LIZIZ);
            iItemShareMessage.setPublicAreaCommon(c2582009xP.LIZJ);
            iItemShareMessage.setTrackingParams(c1428380nAH.LJ);
            iItemShareMessage.setMessageMethod("WebcastItemShareMessage");
            IRoomContextService iRoomContextService = (IRoomContextService) ServiceManager.getService(IRoomContextService.class);
            if (iRoomContextService != null && (roomDataContext = iRoomContextService.getRoomDataContext(null, 0L)) != null && (interfaceC1702406epLJIIL = roomDataContext.LJIIL()) != null && (value = interfaceC1702406epLJIIL.getValue()) != null) {
                value.insertMessage(iItemShareMessage, true);
            }
            InteractivityShareAppLogger.LIZJ((C1428380nAH) aLambdaS40S0200100_32.l0);
            Consumer consumer = (Consumer) aLambdaS40S0200100_32.l1;
            if (consumer != null) {
                consumer.accept(Boolean.TRUE);
            }
        } else {
            RequestError requestError = c941030aUE.error;
            if (requestError == null || (strLJJIII = requestError.prompts) == null) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b35d);
            }
            ToastUtil.centerToast(strLJJIII);
        }
        return Unit.INSTANCE;
    }

    public static /* bridge */ /* synthetic */ Object invoke$1(ALambdaS40S0200100_32 aLambdaS40S0200100_32, Object obj) throws JSONException {
        int diamondCount;
        String string;
        ExtraResponse extraResponse = (ExtraResponse) obj;
        long jLIZIZ = C946800adX.LIZIZ();
        FormatSendGiftService formatSendGiftService = (FormatSendGiftService) aLambdaS40S0200100_32.l1;
        ISendGiftResult iSendGiftResult = (ISendGiftResult) extraResponse.LIZJ;
        long j = aLambdaS40S0200100_32.j2;
        formatSendGiftService.getClass();
        String traceId = iSendGiftResult.getTraceId();
        String str = "0";
        if (traceId == null) {
            traceId = "0";
        }
        String logId = iSendGiftResult.getLogId();
        if (logId == null) {
            logId = "0";
        }
        C1642800sk7.LJJIJL(iSendGiftResult, traceId, logId, j, jLIZIZ);
        long j2 = ((C1645280so7) aLambdaS40S0200100_32.l0).LIZ;
        String logId2 = ((ISendGiftResult) extraResponse.LIZJ).getLogId();
        IBaseUser iBaseUser = (IBaseUser) ((FlexModel) C21248617yr.LIZLLL(IBaseUser.class));
        String str2 = ((C1645280so7) aLambdaS40S0200100_32.l0).LIZLLL;
        str2.toString();
        iBaseUser.setIdString(str2);
        C1640740sgn.LJIIL(j2, 0L, logId2, jLIZIZ, iBaseUser);
        ((IRechargeService) ServiceManager.LJIIJ(IRechargeService.class)).rechargeCenter().sync("format send gift success");
        C1645280so7 c1645280so7 = (C1645280so7) aLambdaS40S0200100_32.l0;
        FormatSendGiftService formatSendGiftService2 = (FormatSendGiftService) aLambdaS40S0200100_32.l1;
        C1148580fsz c1148580fsz = new C1148580fsz();
        C1148680ft9 c1148680ft9 = new C1148680ft9(c1148580fsz.LIZ);
        Map<String, String> mapEmptyMap = c1645280so7.LJIIIIZZ;
        if (mapEmptyMap == null && (mapEmptyMap = formatSendGiftService2.b) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        c1148680ft9.LIZIZ(mapEmptyMap);
        c1148680ft9.LIZ("gift_source", c1645280so7.LJFF);
        c1148680ft9.LIZ("gift_show_from", c1645280so7.LJII);
        IGift gift = ((ISendGiftResult) extraResponse.LIZJ).getGift();
        if (gift != null && (string = Integer.valueOf(gift.getDiamondCount()).toString()) != null) {
            str = string;
        }
        c1148680ft9.LIZ("money_per_unit", str);
        C20936016pX c20936016pX = new C20936016pX();
        IGift gift2 = ((ISendGiftResult) extraResponse.LIZJ).getGift();
        if (gift2 != null) {
            diamondCount = gift2.getDiamondCount();
        } else {
            diamondCount = 0;
        }
        long giftId = ((ISendGiftResult) extraResponse.LIZJ).getGiftId();
        long propId = ((ISendGiftResult) extraResponse.LIZJ).getPropId();
        IProp prop = ((ISendGiftResult) extraResponse.LIZJ).getProp();
        int sendType = ((ISendGiftResult) extraResponse.LIZJ).getSendType();
        long j3 = c1645280so7.LIZJ;
        c20936016pX.LIZLLL(new SendGiftResultLog(giftId, gift2, propId, prop, sendType, j3, j3, 1L, diamondCount));
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_send_gift", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return Unit.INSTANCE;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* bridge */ /* synthetic */ Object invoke$7(ALambdaS40S0200100_32 aLambdaS40S0200100_32, Object obj) {
        String string;
        PropertyOwner<String> propertyOwnerLJIIJJI;
        String str;
        C1579350r5m it = (C1579350r5m) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LJIIIZ) {
            InterfaceC1579180r5V interfaceC1579180r5VPB = ((InterfaceC1579000r5D) aLambdaS40S0200100_32.l0).PB(it.LIZJ);
            if (interfaceC1579180r5VPB != null && interfaceC1579180r5VPB.LJIIZILJ()) {
                InterfaceC1579180r5V interfaceC1579180r5VPB2 = ((InterfaceC1579000r5D) aLambdaS40S0200100_32.l0).PB(it.LIZJ);
                if (interfaceC1579180r5VPB2 != null) {
                    C1580810r88 c1580810r88 = (C1580810r88) aLambdaS40S0200100_32.l1;
                    long j = aLambdaS40S0200100_32.j2;
                    InterfaceC1579000r5D interfaceC1579000r5D = (InterfaceC1579000r5D) aLambdaS40S0200100_32.l0;
                    Context context = c1580810r88.context;
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    c1580810r88.Kg(context, j, interfaceC1579180r5VPB2, interfaceC1579000r5D);
                    C1580810r88.Jg(String.valueOf(interfaceC1579180r5VPB2.LJIIL()), String.valueOf(interfaceC1579180r5VPB2.getChannelId()), String.valueOf(interfaceC1579180r5VPB2.LIZLLL()), true, false, ((Boolean) interfaceC1579180r5VPB2.LIZ().c).booleanValue(), interfaceC1579180r5VPB2.LJIIZILJ());
                }
            } else {
                InterfaceC1579180r5V interfaceC1579180r5VPB3 = ((InterfaceC1579000r5D) aLambdaS40S0200100_32.l0).PB(it.LIZJ);
                if (interfaceC1579180r5VPB3 != null && (propertyOwnerLJIIJJI = interfaceC1579180r5VPB3.LJIIJJI()) != null && (str = propertyOwnerLJIIJJI.c) != null && str.length() > 0) {
                    ToastUtil.centerToast(str);
                }
            }
        } else {
            InterfaceC1579360r5n interfaceC1579360r5nLJIIIIZZ = ChatChannelUtils.LJIIIIZZ(((C1580810r88) aLambdaS40S0200100_32.l1).getRoomContext());
            if (interfaceC1579360r5nLJIIIIZZ != null) {
                interfaceC1579360r5nLJIIIIZZ.DQ(PublicScreenAreaPageType.ChatChannel, it.LIZJ, PublicScreenAreaPageChangeSource.Manual);
            }
            InterfaceC1579180r5V interfaceC1579180r5VPB4 = ((InterfaceC1579000r5D) aLambdaS40S0200100_32.l0).PB(it.LIZJ);
            if (interfaceC1579180r5VPB4 != null) {
                InterfaceC1579000r5D interfaceC1579000r5D2 = (InterfaceC1579000r5D) aLambdaS40S0200100_32.l0;
                C1580810r88 c1580810r882 = (C1580810r88) aLambdaS40S0200100_32.l1;
                interfaceC1579000r5D2.g80(interfaceC1579180r5VPB4.getChannelId());
                boolean z = it.LJIIJ;
                String strValueOf = String.valueOf(interfaceC1579180r5VPB4.LJIIL());
                boolean zBooleanValue = ((Boolean) interfaceC1579180r5VPB4.LIZ().c).booleanValue();
                String strValueOf2 = String.valueOf(interfaceC1579180r5VPB4.getChannelId());
                String strValueOf3 = String.valueOf(interfaceC1579180r5VPB4.LIZLLL());
                boolean zLJIIZILJ = interfaceC1579180r5VPB4.LJIIZILJ();
                c1580810r882.getClass();
                C1580810r88.Jg(strValueOf, strValueOf2, strValueOf3, false, z, zBooleanValue, zLJIIZILJ);
                boolean z2 = it.LJIIJ;
                String strValueOf4 = String.valueOf(interfaceC1579180r5VPB4.LJIIL());
                boolean zBooleanValue2 = ((Boolean) interfaceC1579180r5VPB4.LIZ().c).booleanValue();
                C266750AQs c266750AQsLJIILIIL = interfaceC1579180r5VPB4.LJIILIIL();
                if (c266750AQsLJIILIIL == null || (string = Long.valueOf(c266750AQsLJIILIIL.LIZ).toString()) == null) {
                    string = "0";
                }
                C1578900r53.LIZ("click_top_tab", z2, zBooleanValue2, interfaceC1579180r5VPB4.LJIIZILJ(), strValueOf4, string, String.valueOf(interfaceC1579180r5VPB4.getChannelId()), String.valueOf(interfaceC1579180r5VPB4.LIZLLL()));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S0200100_32(IMessage iMessage, AnchorTrafficSupportDataChangeMonitor anchorTrafficSupportDataChangeMonitor, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = iMessage;
        this.l1 = anchorTrafficSupportDataChangeMonitor;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS40S0200100_32) (LINE:67305472) kotlin.jvm.internal.ALambdaS40S0200100_32.$t int, block:B:2:0x0000 */
    public ALambdaS40S0200100_32(C1428380nAH c1428380nAH, C1428380nAH c1428380nAH2, Consumer<Boolean> consumer, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l0 = c1428380nAH;
        this.l1 = c1428380nAH2;
        this.j2 = consumer;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 7, insn: 0x0000: IPUT (r7 I:int), (r2 I:kotlin.jvm.internal.ALambdaS40S0200100_32) (LINE:67371008) kotlin.jvm.internal.ALambdaS40S0200100_32.$t int, block:B:2:0x0000 */
    public ALambdaS40S0200100_32(PinContainerHighlightProcessor pinContainerHighlightProcessor, PinContainerHighlightProcessor pinContainerHighlightProcessor2, C1595140rVF<?> c1595140rVF, long j) {
        int i;
        super(1);
        this.$t = i;
        this.l1 = pinContainerHighlightProcessor;
        this.l0 = pinContainerHighlightProcessor2;
        this.j2 = c1595140rVF;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S0200100_32(InterfaceC1579180r5V interfaceC1579180r5V, long j, ChatChannelCreateAndInviteRequestV2 chatChannelCreateAndInviteRequestV2, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC1579180r5V;
        this.j2 = j;
        this.l1 = chatChannelCreateAndInviteRequestV2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S0200100_32(FormatSendGiftService formatSendGiftService, long j, C1645280so7 c1645280so7, int i) {
        super(1);
        this.$t = i;
        this.l1 = formatSendGiftService;
        this.j2 = j;
        this.l0 = c1645280so7;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S0200100_32(InterfaceC1579000r5D interfaceC1579000r5D, C1580810r88 c1580810r88, long j, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC1579000r5D;
        this.l1 = c1580810r88;
        this.j2 = j;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 6, insn: 0x0007: IPUT (r6 I:java.lang.Object), (r1 I:kotlin.jvm.internal.ALambdaS40S0200100_32) (LINE:67633159) kotlin.jvm.internal.ALambdaS40S0200100_32.l0 java.lang.Object, block:B:2:0x0000 */
    public ALambdaS40S0200100_32(ChannelEmptyWidget channelEmptyWidget, ChannelEmptyWidget channelEmptyWidget2, long j, ObservableEmitter<List<C1585380rFV>> observableEmitter) {
        Object obj;
        super(1);
        this.$t = observableEmitter;
        this.l1 = channelEmptyWidget;
        this.j2 = channelEmptyWidget2;
        this.l0 = obj;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ALambdaS40S0200100_32(InterfaceC1579180r5V interfaceC1579180r5V, long j, ChatChannelCreateAndInviteRequestV3 chatChannelCreateAndInviteRequestV3, int i) {
        super(1);
        this.$t = i;
        this.l0 = interfaceC1579180r5V;
        this.j2 = j;
        this.l1 = chatChannelCreateAndInviteRequestV3;
    }
}
