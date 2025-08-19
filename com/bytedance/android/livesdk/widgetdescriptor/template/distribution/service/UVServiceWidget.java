package com.bytedance.android.livesdk.widgetdescriptor.template.distribution.service;

import X.C04YG;
import X.C1566205xx;
import X.C21248617yr;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1689306ci;
import X.InterfaceC1702406ep;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.bytedance.android.live.base.model.live.RoomViewStats;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget;
import com.bytedance.android.livesdk.message.model.RoomStatsMessage;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class UVServiceWidget extends RoomRecyclableWidget implements OnMessageListener {
    public long a;
    public long b;
    public IMessageManager c;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.livesdk.chatroom.widget.RoomRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.a = 0L;
        this.b = 0L;
        IMessageManager iMessageManager = this.c;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if (iMessage != null && (iMessage instanceof RoomStatsMessage)) {
            Jg((RoomStatsMessage) iMessage);
        }
    }

    public final void Jg(RoomStatsMessage roomStatsMessage) {
        if (roomStatsMessage.getDisplayVersion() < this.b) {
            return;
        }
        if (roomStatsMessage.getDisplayVersion() > this.b) {
            this.b = roomStatsMessage.getDisplayVersion();
            Ig(roomStatsMessage);
        } else {
            if (roomStatsMessage.getIncremental()) {
                if (roomStatsMessage.getDisplayValue() <= this.a) {
                    return;
                }
                this.a = roomStatsMessage.getDisplayValue();
                Ig(roomStatsMessage);
                return;
            }
            Ig(roomStatsMessage);
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        Room room;
        IMessageManager iMessageManager;
        DataCenter dataCenter = this.dataCenter;
        RoomViewStats viewStats = null;
        if (dataCenter != null) {
            room = (Room) dataCenter.get("data_room", (String) null);
        } else {
            room = null;
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            iMessageManager = (IMessageManager) dataCenter2.get("data_message_manager", (String) null);
        } else {
            iMessageManager = null;
        }
        this.c = iMessageManager;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener("WebcastRoomStatsMessage", this);
        }
        if (room != null) {
            viewStats = room.getViewStats();
        }
        Kg(viewStats);
        runWithRoomEntered(new ALambdaS916S0100000_32(this, 984));
    }

    public final void Kg(RoomViewStats roomViewStats) {
        RoomStatsMessage roomStatsMessage;
        InterfaceC1162704Zy<RoomStatsMessage> interfaceC1162704ZySl1;
        RoomStatsMessage value;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162704ZySl1 = roomContextLIZLLL.sl1()) != null && (value = interfaceC1162704ZySl1.getValue()) != null) {
            Jg(value);
            return;
        }
        if (roomViewStats == null || (roomStatsMessage = (RoomStatsMessage) C21248617yr.LIZLLL(RoomStatsMessage.class)) == null) {
            return;
        }
        roomStatsMessage.set_hidden(roomViewStats.isHidden());
        roomStatsMessage.setDisplayVersion(roomViewStats.getDisplayVersion());
        roomStatsMessage.setDisplayMiddle(roomViewStats.getDisplayMiddle());
        roomStatsMessage.setDisplayLong(roomViewStats.getDisplayLong());
        roomStatsMessage.setDisplayValue(roomViewStats.getDisplayValue());
        roomStatsMessage.setIncremental(roomViewStats.isIncremental());
        roomStatsMessage.setDisplayType(roomViewStats.getDisplayType());
        Jg(roomStatsMessage);
    }

    public final void Ig(RoomStatsMessage roomStatsMessage) {
        Object obj;
        Object obj2;
        InterfaceC1689306ci interfaceC1689306ci;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epGl1;
        InterfaceC1689306ci interfaceC1689306ci2;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epGl12;
        InterfaceC1162204Zt<Room> room;
        Room value;
        RoomViewStats viewStats;
        InterfaceC1689306ci interfaceC1689306ci3;
        InterfaceC1702406ep<ViewModel> interfaceC1702406epGl13;
        InterfaceC1162704Zy<RoomStatsMessage> interfaceC1162704ZySl1;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doCountRefresh, audienceCount = ");
        sb.append(roomStatsMessage.getDisplayMiddle());
        ALogger.i("UVServiceWidget", StringBuilderCache.release(sb));
        C04YG c04yg = RoomContext.R9;
        RoomContext roomContextLIZLLL = C04YG.LIZLLL(c04yg, this.dataCenter, 0L, 2);
        if (roomContextLIZLLL != null && (interfaceC1162704ZySl1 = roomContextLIZLLL.sl1()) != null) {
            interfaceC1162704ZySl1.setValue(roomStatsMessage);
        }
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_member_count", Integer.valueOf((int) roomStatsMessage.getTotal()));
        }
        DataCenter dataCenter2 = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter2, "dataCenter");
        long total = roomStatsMessage.getTotal();
        RoomContext roomContextLIZLLL2 = C04YG.LIZLLL(c04yg, dataCenter2, 0L, 2);
        Object obj3 = null;
        if (roomContextLIZLLL2 != null && (interfaceC1702406epGl13 = roomContextLIZLLL2.gl1()) != null) {
            obj = (ViewModel) interfaceC1702406epGl13.getValue();
        } else {
            obj = null;
        }
        if ((obj instanceof InterfaceC1689306ci) && (interfaceC1689306ci3 = (InterfaceC1689306ci) obj) != null) {
            interfaceC1689306ci3.Y11(total);
        }
        RoomContext dataContext = getDataContext();
        if (dataContext != null && (room = dataContext.getRoom()) != null && (value = room.getValue()) != null && (viewStats = value.getViewStats()) != null) {
            viewStats.setDisplayMiddle(roomStatsMessage.getDisplayMiddle());
            viewStats.setDisplayLong(roomStatsMessage.getDisplayLong());
        }
        DataCenter dataCenter3 = this.dataCenter;
        if (dataCenter3 != null) {
            dataCenter3.lambda$put$1("data_member_count_str", roomStatsMessage.getDisplayLong());
            dataCenter3.lambda$put$1("data_room_pcu", Long.valueOf(roomStatsMessage.getDisplayValue()));
            long displayValue = roomStatsMessage.getDisplayValue();
            RoomContext roomContextLIZLLL3 = C04YG.LIZLLL(c04yg, dataCenter3, 0L, 2);
            if (roomContextLIZLLL3 != null && (interfaceC1702406epGl12 = roomContextLIZLLL3.gl1()) != null) {
                obj2 = (ViewModel) interfaceC1702406epGl12.getValue();
            } else {
                obj2 = null;
            }
            if ((obj2 instanceof InterfaceC1689306ci) && (interfaceC1689306ci2 = (InterfaceC1689306ci) obj2) != null) {
                interfaceC1689306ci2.gT(displayValue);
            }
            String displayLong = roomStatsMessage.getDisplayLong();
            RoomContext roomContextLIZLLL4 = C04YG.LIZLLL(c04yg, dataCenter3, 0L, 2);
            if (roomContextLIZLLL4 != null && (interfaceC1702406epGl1 = roomContextLIZLLL4.gl1()) != null) {
                obj3 = (ViewModel) interfaceC1702406epGl1.getValue();
            }
            if ((obj3 instanceof InterfaceC1689306ci) && (interfaceC1689306ci = (InterfaceC1689306ci) obj3) != null) {
                interfaceC1689306ci.Us(displayLong);
            }
        }
        IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
        if (iBroadcastService != null) {
            iBroadcastService.updateGameMsgViewUserCount(Long.valueOf(roomStatsMessage.getTotal()));
        }
    }
}
