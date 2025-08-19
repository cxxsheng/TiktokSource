package com.bytedance.android.livesdk.vscore_impl.paidlive.ablity.saleticket;

import X.AbstractC2371261HlJ;
import X.C04YJ;
import X.C07H1;
import X.C07NN;
import X.C07OB;
import X.C1704906fE;
import X.C1893507Na;
import X.C2496609jd;
import X.C929640aBr;
import X.InterfaceC2371351HlS;
import android.os.Message;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.message.IRoomTicketMessage;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.live.core.utils.KotlinUtilsKt;
import com.bytedance.android.live.core.utils.functional.Optional;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.message.model.RoomTicketMessage;
import com.bytedance.android.livesdk.vscore_api.paid.PaidSceneEnum;
import com.bytedance.android.livesdk.vscore_impl.paidlive.NewPaidLiveUtils;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidLiveData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.PaidProductData;
import com.bytedance.android.livesdkapi.depend.model.live.pay.TicketData;
import com.bytedance.android.livesdkapi.jsb.IExternalBrowserService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.concurrent.TimeUnit;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.ALambdaS889S0100000_5;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes49.dex */
public final class PaidLiveTicketSaleManager extends ViewModel implements C07H1, OnMessageListener, WeakHandler.IHandler, InterfaceC2371351HlS {
    public final C07OB a;
    public final DataCenter b;
    public final PropertyOwner<Optional<IRoomTicketMessage>> c;
    public final PropertyOwner d;
    public final PropertyOwner<Optional<C1893507Na>> e;
    public final PropertyOwner f;
    public long g;
    public final long h;
    public final TicketStateMachine i;
    public final WeakHandler j;

    @Override // X.C07H1
    public final PropertyOwner UA() {
        return this.f;
    }

    @Override // X.C07H1
    public final PropertyOwner getCardInfo() {
        return this.d;
    }

    /* loaded from: classes13.dex */
    public static final class Companion {

        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
        public static final class HandlerMessage {
            public static final /* synthetic */ EnumEntries $ENTRIES;
            public static final /* synthetic */ HandlerMessage[] $VALUES;
            public static final HandlerMessage TICKET_CARD_DISPLAY_TIME_OUT;
            public static final HandlerMessage TICKET_CARD_SHIELD_TIME_OUT;

            public static EnumEntries<HandlerMessage> getEntries() {
                return $ENTRIES;
            }

            public static HandlerMessage[] values() {
                return (HandlerMessage[]) $VALUES.clone();
            }

            static {
                HandlerMessage handlerMessage = new HandlerMessage("TICKET_CARD_SHIELD_TIME_OUT", 0);
                TICKET_CARD_SHIELD_TIME_OUT = handlerMessage;
                HandlerMessage handlerMessage2 = new HandlerMessage("TICKET_CARD_DISPLAY_TIME_OUT", 1);
                TICKET_CARD_DISPLAY_TIME_OUT = handlerMessage2;
                HandlerMessage[] handlerMessageArr = {handlerMessage, handlerMessage2};
                $VALUES = handlerMessageArr;
                $ENTRIES = EnumEntriesKt.enumEntries(handlerMessageArr);
            }

            public static HandlerMessage valueOf(String str) {
                return (HandlerMessage) Enum.valueOf(HandlerMessage.class, str);
            }

            public HandlerMessage(String str, int i) {
            }
        }
    }

    @Override // X.C07H1
    public final void Yf0() {
        this.i.LIZ(new AbstractC2371261HlJ() { // from class: X.1HlN
        });
    }

    @Override // X.InterfaceC2371351HlS
    public final void Tx0() {
        this.c.LIZJ(KotlinUtilsKt.LIZ(null));
        Zk1(Companion.HandlerMessage.TICKET_CARD_DISPLAY_TIME_OUT);
        Zk1(Companion.HandlerMessage.TICKET_CARD_SHIELD_TIME_OUT);
        this.e.LIZJ(KotlinUtilsKt.LIZ(null));
    }

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        QmiHandler.removeCallbacksAndMessages2(this.j, null);
        IMessageManager value = this.a.LJIIL().getValue();
        if (value != null) {
            value.removeMessageListener(this);
        }
    }

    @Override // X.InterfaceC2371351HlS
    public final void RA0() {
        this.c.LIZJ(KotlinUtilsKt.LIZ(null));
        Zk1(Companion.HandlerMessage.TICKET_CARD_DISPLAY_TIME_OUT);
        Companion.HandlerMessage handlerMessage = Companion.HandlerMessage.TICKET_CARD_SHIELD_TIME_OUT;
        Zk1(handlerMessage);
        long millis = TimeUnit.SECONDS.toMillis(this.h);
        WeakHandler weakHandler = this.j;
        weakHandler.sendMessageDelayed(weakHandler.obtainMessage(handlerMessage.ordinal()), millis);
    }

    public final boolean Yk1() {
        if (C07NN.LIZLLL(this.b).ch()) {
            if (C07NN.LIZLLL(this.b).Hg(PaidSceneEnum.PAID_ROOM)) {
                if (!C1704906fE.LJI().LIZ(this.b) || C07NN.LIZLLL(this.b).Hg(PaidSceneEnum.PAID_PRIVILEGE_CAMERA)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    @Override // X.InterfaceC2371351HlS
    public final void Dg1(C1893507Na info) {
        Intrinsics.checkNotNullParameter(info, "info");
        this.e.LIZJ(KotlinUtilsKt.LIZ(info));
    }

    public final void Zk1(Companion.HandlerMessage handlerMessage) {
        QmiHandler.removeMessages2(this.j, handlerMessage.ordinal());
    }

    @Override // X.InterfaceC2371351HlS
    public final void gF0(RoomTicketMessage message) {
        long j;
        Intrinsics.checkNotNullParameter(message, "message");
        this.c.LIZJ(KotlinUtilsKt.LIZ(message));
        int i = message.cardDuration;
        if (i > 0) {
            j = i;
        } else {
            j = this.g;
        }
        this.g = j;
        Companion.HandlerMessage handlerMessage = Companion.HandlerMessage.TICKET_CARD_DISPLAY_TIME_OUT;
        Zk1(handlerMessage);
        Zk1(Companion.HandlerMessage.TICKET_CARD_SHIELD_TIME_OUT);
        long millis = TimeUnit.SECONDS.toMillis(this.g);
        WeakHandler weakHandler = this.j;
        weakHandler.sendMessageDelayed(weakHandler.obtainMessage(handlerMessage.ordinal()), millis);
    }

    @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        Integer numValueOf;
        Runnable runnable;
        Object obj = null;
        if (message != null) {
            numValueOf = Integer.valueOf(message.what);
        } else {
            numValueOf = null;
        }
        int iOrdinal = Companion.HandlerMessage.TICKET_CARD_DISPLAY_TIME_OUT.ordinal();
        if (numValueOf != null && numValueOf.intValue() == iOrdinal) {
            this.i.LIZ(new AbstractC2371261HlJ() { // from class: X.1HlO
            });
            return;
        }
        int iOrdinal2 = Companion.HandlerMessage.TICKET_CARD_SHIELD_TIME_OUT.ordinal();
        if (numValueOf != null && numValueOf.intValue() == iOrdinal2) {
            this.i.LIZ(new AbstractC2371261HlJ() { // from class: X.1HlR
            });
            return;
        }
        if (message != null) {
            obj = message.obj;
        }
        if (!(obj instanceof Runnable) || (runnable = (Runnable) obj) == null) {
            return;
        }
        runnable.run();
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) throws JSONException {
        String str;
        if (!(iMessage instanceof RoomTicketMessage)) {
            return;
        }
        RoomTicketMessage message = (RoomTicketMessage) iMessage;
        Intrinsics.checkNotNullParameter(message, "message");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("receive message: ");
        sb.append(GsonProtectorUtils.toJson(GsonHelper.get(), message));
        ALogger.i("PaidLiveTicketSaleTracer", StringBuilderCache.release(sb));
        int i = message.actionType;
        boolean z = true;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        if (i == 5 && C07NN.LIZLLL(this.b).ch()) {
                            long j = message.ticketId;
                            String ownerIdStr = message.getOwnerIdStr();
                            Intrinsics.checkNotNullExpressionValue(ownerIdStr, "getOwnerIdStr(...)");
                            C2496609jd c2496609jd = message.productList;
                            if (c2496609jd != null) {
                                str = c2496609jd.LIZIZ;
                            } else {
                                str = null;
                            }
                            if (message.bringProductStatus != 1) {
                                z = false;
                            }
                            C1893507Na c1893507Na = new C1893507Na(j, ownerIdStr, "", z, str, 8);
                            this.i.LIZ(new AbstractC2371261HlJ(c1893507Na) { // from class: X.1HlI
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super("MessageEnable", null, c1893507Na, 2);
                                    Intrinsics.checkNotNullParameter(c1893507Na, "info");
                                }
                            });
                            Dg1(c1893507Na);
                        }
                    } else {
                        this.i.LIZ(new AbstractC2371261HlJ() { // from class: X.1HlQ
                        });
                    }
                } else if (Yk1()) {
                    this.i.LIZ(new AbstractC2371261HlJ(message) { // from class: X.1HlK
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super("MessageShow", message, null, 4);
                            Intrinsics.checkNotNullParameter(message, "message");
                        }
                    });
                }
            } else if (!C07NN.LIZLLL(this.b).ch()) {
                this.i.LIZ(new AbstractC2371261HlJ() { // from class: X.1HlP
                });
            }
        } else if (!C07NN.LIZLLL(this.b).ch()) {
            long j2 = message.ticketId;
            String ownerIdStr2 = message.getOwnerIdStr();
            Intrinsics.checkNotNullExpressionValue(ownerIdStr2, "getOwnerIdStr(...)");
            String ticketPanelJumpUrlV2 = message.ticketPanelJumpUrlV2;
            Intrinsics.checkNotNullExpressionValue(ticketPanelJumpUrlV2, "ticketPanelJumpUrlV2");
            C1893507Na c1893507Na2 = new C1893507Na(j2, ownerIdStr2, ticketPanelJumpUrlV2, false, (String) null, 56);
            this.i.LIZ(new AbstractC2371261HlJ(c1893507Na2) { // from class: X.1HlI
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super("MessageEnable", null, c1893507Na2, 2);
                    Intrinsics.checkNotNullParameter(c1893507Na2, "info");
                }
            });
            Dg1(c1893507Na2);
        }
        IExternalBrowserService iExternalBrowserService = (IExternalBrowserService) ServiceManager.LJIIJ(IExternalBrowserService.class);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("product_id", String.valueOf(message.ticketId));
        iExternalBrowserService.enqueueEvent("onExplainProductChanged", jSONObject);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("send product_id to ");
        sb2.append(message.ticketId);
        ALogger.i("PaidLiveTicketSaleManager", StringBuilderCache.release(sb2));
    }

    public PaidLiveTicketSaleManager(C07OB roomContext, DataCenter dataCenter) {
        PaidProductData paidProductData;
        String str;
        TicketData ticketInfo;
        boolean z;
        PaidLiveData paidLiveData;
        PaidProductData paidProductData2;
        Integer num;
        PaidLiveData paidLiveData2;
        PaidProductData paidProductData3;
        PaidProductData.ToolBar toolBar;
        PaidLiveData paidLiveData3;
        PaidProductData paidProductData4;
        String str2;
        String str3;
        String str4;
        String str5;
        boolean z2;
        PaidLiveData paidLiveData4;
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.a = roomContext;
        this.b = dataCenter;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PaidLiveTicketSaleManager[");
        sb.append(hashCode());
        sb.append(']');
        String strRelease = StringBuilderCache.release(sb);
        Optional optionalLIZJ = Optional.LIZJ(null);
        Intrinsics.checkNotNullExpressionValue(optionalLIZJ, "ofNullable(...)");
        PropertyOwner<Optional<IRoomTicketMessage>> propertyOwner = new PropertyOwner<>(optionalLIZJ);
        this.c = propertyOwner;
        this.d = propertyOwner;
        Optional optionalLIZJ2 = Optional.LIZJ(null);
        Intrinsics.checkNotNullExpressionValue(optionalLIZJ2, "ofNullable(...)");
        PropertyOwner<Optional<C1893507Na>> propertyOwner2 = new PropertyOwner<>(optionalLIZJ2);
        this.e = propertyOwner2;
        this.f = propertyOwner2;
        this.g = 10L;
        this.h = 120L;
        TicketStateMachine ticketStateMachine = new TicketStateMachine(this);
        this.i = ticketStateMachine;
        WeakHandler weakHandler = new WeakHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), this);
        QmiHandler.setName2(weakHandler, "PaidLiveTicketSaleManager_<init>_handler");
        this.j = weakHandler;
        C929640aBr.LIZIZ(new C04YJ(dataCenter));
        roomContext.LJIIL().LIZ(new ALambdaS889S0100000_5(this, 213));
        Room room = DataCenterExtensionsKt.room(dataCenter);
        if (room != null && (paidLiveData4 = room.paidLiveData) != null) {
            paidProductData = paidLiveData4.getPaidProductData();
        } else {
            paidProductData = null;
        }
        str = "";
        if (paidProductData != null) {
            ALogger.i(strRelease, "init PaidLiveTicketSaleManager from paidProductData");
            Room room2 = DataCenterExtensionsKt.room(dataCenter);
            if (room2 != null && (paidLiveData3 = room2.paidLiveData) != null && (paidProductData4 = paidLiveData3.getPaidProductData()) != null) {
                PaidProductData.ToolBar toolBar2 = paidProductData4.toolBar;
                if (toolBar2 != null) {
                    String str6 = toolBar2.sixJumpUrl;
                    str6 = str6 == null ? "" : str6;
                    PaidProductData.ToolBar toolBar3 = paidProductData4.productList;
                    if (toolBar3 != null) {
                        str5 = toolBar3.sixJumpUrl;
                    } else {
                        str5 = null;
                    }
                    Integer num2 = paidProductData4.bringProductStatus;
                    if (num2 != null && num2.intValue() == 1) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    ticketStateMachine.LIZ(new AbstractC2371261HlJ(new C1893507Na(0L, "0", str6, "", str5, z2)) { // from class: X.1HlL
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super("RoomEnable", null, info, 2);
                            Intrinsics.checkNotNullParameter(info, "info");
                        }
                    });
                    ALogger.i(strRelease, "init PaidLiveTicketSaleManager from paidProductData do RoomEnable");
                }
                PaidProductData.ExplainCard explainCard = paidProductData4.explainCard;
                if (explainCard != null && explainCard.status == 1 && Yk1()) {
                    RoomTicketMessage roomTicketMessage = new RoomTicketMessage();
                    roomTicketMessage.actionType = 3;
                    roomTicketMessage.ticketId = 0L;
                    PaidProductData.ExplainCard explainCard2 = paidProductData4.explainCard;
                    if (explainCard2 != null && (str4 = explainCard2.cardJumpUrl) != null) {
                        str = str4;
                    }
                    roomTicketMessage.cardUrl = str;
                    roomTicketMessage.cardDuration = 10;
                    PaidProductData.ToolBar toolBar4 = paidProductData4.toolBar;
                    if (toolBar4 != null) {
                        str2 = toolBar4.panelJumpUrl;
                    } else {
                        str2 = null;
                    }
                    roomTicketMessage.ticketPanelJumpUrl = str2;
                    if (toolBar4 != null) {
                        str3 = toolBar4.sixJumpUrl;
                    } else {
                        str3 = null;
                    }
                    roomTicketMessage.ticketPanelJumpUrlV2 = str3;
                    roomTicketMessage.ticketPanelJumpUrlV3 = toolBar4 != null ? toolBar4.nineJumpUrl : null;
                    ticketStateMachine.LIZ(new AbstractC2371261HlJ(roomTicketMessage) { // from class: X.1HlM
                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super("RoomShow", roomTicketMessage, null, 4);
                            Intrinsics.checkNotNullParameter(roomTicketMessage, "message");
                        }
                    });
                    ALogger.i(strRelease, "init PaidLiveTicketSaleManager from paidProductData do RoomShow with explainCard");
                    return;
                }
                return;
            }
            return;
        }
        ALogger.i(strRelease, "try init PaidLiveTicketSaleManager from getSaleTicketRoomTicketInfo");
        NewPaidLiveUtils.LIZ.getClass();
        Room room3 = (Room) dataCenter.get("data_room", (String) null);
        if (room3 == null || (ticketInfo = room3.getTicketInfo()) == null || ticketInfo.isOutOfStore() || !ticketInfo.isSelling()) {
            return;
        }
        ALogger.i(strRelease, "start init PaidLiveTicketSaleManager from getSaleTicketRoomTicketInfo");
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("enter room with ticketInfo: ");
        sb2.append(GsonProtectorUtils.toJson(GsonHelper.get(), ticketInfo));
        ALogger.i("PaidLiveTicketSaleTracer", StringBuilderCache.release(sb2));
        long j = ticketInfo.ticketId;
        String ownerIdStr = ticketInfo.getOwnerIdStr();
        Intrinsics.checkNotNullExpressionValue(ownerIdStr, "getOwnerIdStr(...)");
        String str7 = ticketInfo.ticketPanelJumpUrlV2;
        str = str7 != null ? str7 : "";
        String ticketCategoryLogStr = ticketInfo.getTicketCategoryLogStr();
        Intrinsics.checkNotNullExpressionValue(ticketCategoryLogStr, "getTicketCategoryLogStr(...)");
        Room room4 = DataCenterExtensionsKt.room(dataCenter);
        if (room4 != null && (paidLiveData2 = room4.paidLiveData) != null && (paidProductData3 = paidLiveData2.getPaidProductData()) != null && (toolBar = paidProductData3.productList) != null) {
            str = toolBar.sixJumpUrl;
        }
        Room room5 = DataCenterExtensionsKt.room(dataCenter);
        if (room5 != null && (paidLiveData = room5.paidLiveData) != null && (paidProductData2 = paidLiveData.getPaidProductData()) != null && (num = paidProductData2.bringProductStatus) != null && num.intValue() == 1) {
            z = true;
        } else {
            z = false;
        }
        ticketStateMachine.LIZ(new AbstractC2371261HlJ(new C1893507Na(j, ownerIdStr, str, ticketCategoryLogStr, str, z)) { // from class: X.1HlL
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("RoomEnable", null, info, 2);
                Intrinsics.checkNotNullParameter(info, "info");
            }
        });
        ALogger.i(strRelease, "init PaidLiveTicketSaleManager from getSaleTicketRoomTicketInfo do RoomEnable");
        if (!ticketInfo.isExplanationCardShowing() || !Yk1()) {
            return;
        }
        RoomTicketMessage roomTicketMessage2 = new RoomTicketMessage();
        roomTicketMessage2.actionType = 3;
        roomTicketMessage2.ticketId = ticketInfo.ticketId;
        roomTicketMessage2.cardUrl = ticketInfo.ticketExplanationCardUrl;
        roomTicketMessage2.cardDuration = ticketInfo.ticketExplanationCardLastDuration;
        roomTicketMessage2.ticketPanelJumpUrl = ticketInfo.ticketPanelJumpUrl;
        roomTicketMessage2.ticketPanelJumpUrlV2 = ticketInfo.ticketPanelJumpUrlV2;
        roomTicketMessage2.ticketPanelJumpUrlV3 = ticketInfo.ticketPanelJumpUrlV3;
        ticketStateMachine.LIZ(new AbstractC2371261HlJ(roomTicketMessage2) { // from class: X.1HlM
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super("RoomShow", roomTicketMessage2, null, 4);
                Intrinsics.checkNotNullParameter(roomTicketMessage2, "message");
            }
        });
        ALogger.i(strRelease, "init PaidLiveTicketSaleManager from getSaleTicketRoomTicketInfo do RoomShow with explainCard");
    }
}
