package com.bytedance.android.livesdk.microom;

import X.C1621630sBy;
import X.C1673506aA;
import X.C2472609fl;
import X.C2476909gS;
import X.C2536909q8;
import X.C2572909vw;
import X.InterfaceC918970Zue;
import Y.AConsumerS91S0100000_3;
import Y.AFunctionS439S0100000_3;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.rxutils.ObservableCompat;
import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.setting.LivePhotoEditExperiments;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS355S0000000_3;
import kotlin.jvm.internal.ALambdaS10S0000100_1;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class MicRoomAnchorTimeControlWidget extends LiveRecyclableWidget implements OnMessageListener {
    public static final String g = MicRoomAnchorTimeControlWidget.class.getSimpleName();
    public final CompositeDisposable a = new CompositeDisposable();
    public IMessageManager b;
    public boolean c;
    public Room d;
    public Disposable e;
    public Disposable f;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        this.a.clear();
        IMicRoomService iMicRoomService = (IMicRoomService) ServiceManager.getService(IMicRoomService.class);
        if (iMicRoomService != null) {
            iMicRoomService.setAnchorDisable(false);
        }
        IMicRoomService iMicRoomService2 = (IMicRoomService) ServiceManager.getService(IMicRoomService.class);
        if (iMicRoomService2 != null) {
            iMicRoomService2.setAnchorMicRoomStatus(0);
        }
        IMessageManager iMessageManager = this.b;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(this);
        }
    }

    public final void Ig(long j) {
        if (j > 1) {
            return;
        }
        this.c = false;
        C1673506aA.LIZJ().LJII(ToolbarButton.VOTE);
        C1673506aA.LIZJ().LJII(ToolbarButton.LOTTERY);
        C1673506aA.LJFF().LJII(ToolbarButton.PK);
        C1673506aA.LJFF().LJII(ToolbarButton.INTERACTION);
        C1673506aA.LJFF().LJII(ToolbarButton.INTERACTION_AUDIENCE);
        C1673506aA.LJFF().LJII(ToolbarButton.INTERACTION_ROOM);
        IMicRoomService iMicRoomService = (IMicRoomService) ServiceManager.getService(IMicRoomService.class);
        if (iMicRoomService != null) {
            iMicRoomService.setAnchorDisable(false);
        }
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null) {
            iLinkServiceExternal.updateMicRoomAnchorStatus(3);
        }
        this.dataCenter.lambda$put$1("cmd_mic_room_anchor_status", 3);
        IMicRoomService iMicRoomService2 = (IMicRoomService) ServiceManager.getService(IMicRoomService.class);
        if (iMicRoomService2 != null) {
            iMicRoomService2.setAnchorMicRoomStatus(3);
        }
    }

    public final void Jg(C2476909gS c2476909gS) {
        ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
        if (iLinkServiceExternal != null) {
            iLinkServiceExternal.updateMicRoomAnchorStatus(2);
        }
        this.dataCenter.lambda$put$1("cmd_mic_room_anchor_status", 2);
        IMicRoomService iMicRoomService = (IMicRoomService) ServiceManager.getService(IMicRoomService.class);
        if (iMicRoomService != null) {
            iMicRoomService.setAnchorMicRoomStatus(2);
        }
        Kg(c2476909gS.b);
        C1673506aA.LJFF().LJII(ToolbarButton.PK);
        C1673506aA.LJFF().LJII(ToolbarButton.INTERACTION);
        C1673506aA.LJFF().LJII(ToolbarButton.INTERACTION_AUDIENCE);
        C1673506aA.LJFF().LJII(ToolbarButton.INTERACTION_ROOM);
        C1673506aA.LIZJ().LJII(ToolbarButton.KTV);
        C1673506aA.LIZJ().LJII(ToolbarButton.VOTE);
    }

    public final void Kg(long j) {
        long jCurrentTimeMillis = j - (LiveNtpUtil.currentTimeMillis() / 1000);
        if (jCurrentTimeMillis <= 0) {
            return;
        }
        this.dataCenter.lambda$put$1("mic_room_widget_show", Boolean.FALSE);
        this.dataCenter.lambda$put$1("mic_room_widget_entry_show", Boolean.TRUE);
        ObservableCompat observableCompat = ObservableCompat.LIZ;
        TimeUnit timeUnit = TimeUnit.SECONDS;
        observableCompat.getClass();
        Disposable disposableLIZJ = ((InterfaceC918970Zue) ObservableCompat.LIZJ(1L, timeUnit).take(1 + jCurrentTimeMillis).map(new AFunctionS439S0100000_3((Function1) new ALambdaS10S0000100_1(jCurrentTimeMillis, 4), 32)).observeOn(AndroidSchedulers.mainThread()).as(autoDispose())).LIZJ(new AConsumerS91S0100000_3((Function1) new ALambdaS887S0100000_3(this, 813), 525), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(501), 525));
        this.a.add(disposableLIZJ);
        this.f = disposableLIZJ;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        OfficialChannelInfo officialChannelInfo;
        IMicRoomService iMicRoomService = (IMicRoomService) ServiceManager.getService(IMicRoomService.class);
        if (iMicRoomService != null) {
            iMicRoomService.setAnchorDisable(false);
        }
        this.b = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        this.d = (Room) this.dataCenter.get("data_room", (String) null);
        IMessageManager iMessageManager = this.b;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.OFFICIAL_CHANNEL_FOR_ANCHOR_MESSAGE.getIntType(), this);
        }
        IMessageManager iMessageManager2 = this.b;
        if (iMessageManager2 != null) {
            iMessageManager2.addMessageListener(MessageType.OFFICIAL_CHANNEL_MODIFY_MESSAGE.getIntType(), this);
        }
        this.c = false;
        Room room = this.d;
        if (room != null && (officialChannelInfo = room.officialChannelInfo) != null) {
            Kg(officialChannelInfo.endTimeStamp);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        Integer numValueOf;
        String idStr;
        long liveRoomId;
        String idStr2 = null;
        if (iMessage != null) {
            numValueOf = Integer.valueOf(iMessage.getIntType());
        } else {
            numValueOf = null;
        }
        int intType = MessageType.OFFICIAL_CHANNEL_FOR_ANCHOR_MESSAGE.getIntType();
        String str = g;
        if (numValueOf != null && numValueOf.intValue() == intType) {
            if ((iMessage instanceof C2476909gS) && iMessage != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("mic room: on anchor message. start time = ");
                C2476909gS c2476909gS = (C2476909gS) iMessage;
                sb.append(c2476909gS.a);
                sb.append(", officialid = ");
                User user = c2476909gS.e;
                if (user != null) {
                    idStr2 = user.getIdStr();
                }
                sb.append(idStr2);
                ALogger.d(str, StringBuilderCache.release(sb));
                this.a.clear();
                ILinkServiceExternal iLinkServiceExternal = (ILinkServiceExternal) ServiceManager.getService(ILinkServiceExternal.class);
                if (iLinkServiceExternal != null) {
                    iLinkServiceExternal.updateMicRoomAnchorStatus(1);
                }
                this.dataCenter.lambda$put$1("cmd_mic_room_anchor_status", 1);
                DataCenter dataCenter = this.dataCenter;
                User user2 = c2476909gS.e;
                if (user2 == null || (idStr = user2.getIdStr()) == null) {
                    idStr = "0";
                }
                dataCenter.lambda$put$1("cmd_mic_room_channel_user_id", idStr);
                DataCenter dataCenter2 = this.dataCenter;
                User user3 = c2476909gS.e;
                if (user3 != null) {
                    liveRoomId = user3.getLiveRoomId();
                } else {
                    liveRoomId = 0;
                }
                dataCenter2.lambda$put$1("cmd_mic_room_channel_room_id", Long.valueOf(liveRoomId));
                IMicRoomService iMicRoomService = (IMicRoomService) ServiceManager.getService(IMicRoomService.class);
                if (iMicRoomService != null) {
                    iMicRoomService.setAnchorMicRoomStatus(1);
                }
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a64d);
                C1673506aA.LJFF().LJIIJ(ToolbarButton.PK, strLJJIII);
                C1673506aA.LJFF().LJIIJ(ToolbarButton.INTERACTION, strLJJIII);
                C1673506aA.LJFF().LJIIJ(ToolbarButton.INTERACTION_AUDIENCE, strLJJIII);
                C1673506aA.LJFF().LJIIJ(ToolbarButton.INTERACTION_ROOM, strLJJIII);
                C1673506aA.LIZJ().LJIIJ(ToolbarButton.KTV, strLJJIII);
                C1673506aA.LIZJ().LJIIJ(ToolbarButton.VOTE, strLJJIII);
                C2536909q8 c2536909q8LIZIZ = C2572909vw.LIZIZ(C1621630sBy.LJJIII(R.string.__res_0x7f11a64c));
                IMessageManager iMessageManager = this.b;
                if (iMessageManager != null) {
                    iMessageManager.insertMessage(c2536909q8LIZIZ, true);
                }
                long jCurrentTimeMillis = c2476909gS.a - (LiveNtpUtil.currentTimeMillis() / 1000);
                if (jCurrentTimeMillis <= 0) {
                    Jg(c2476909gS);
                } else {
                    Disposable disposableSubscribe = Observable.timer(jCurrentTimeMillis, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS91S0100000_3((Function1) new ALambdaS476S0200000_3(this, c2476909gS, 111), 525), new AConsumerS91S0100000_3((Function1) AFLambdaS355S0000000_3.get$arr$(LivePhotoEditExperiments.DEFAULT), 525));
                    this.a.add(disposableSubscribe);
                    this.e = disposableSubscribe;
                }
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("OfficialChannelForAnchorMessage -start time = ");
                sb2.append(c2476909gS.a);
                sb2.append(", end time = ");
                sb2.append(c2476909gS.b);
                String s = StringBuilderCache.release(sb2);
                Intrinsics.checkNotNullParameter(s, "s");
                return;
            }
            return;
        }
        int intType2 = MessageType.OFFICIAL_CHANNEL_MODIFY_MESSAGE.getIntType();
        if (numValueOf == null || numValueOf.intValue() != intType2 || !(iMessage instanceof C2472609fl) || iMessage == null) {
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("mic room: on modify message. start time = ");
        C2472609fl c2472609fl = (C2472609fl) iMessage;
        sb3.append(c2472609fl.a);
        sb3.append(", end time = ");
        sb3.append(Long.valueOf(c2472609fl.b));
        ALogger.d(str, StringBuilderCache.release(sb3));
        Disposable disposable = this.f;
        if (disposable != null) {
            disposable.dispose();
        }
        this.dataCenter.lambda$put$1("cmd_mic_room_channel_user_id", c2472609fl.LJIILJJIL());
        long jCurrentTimeMillis2 = LiveNtpUtil.currentTimeMillis() / 1000;
        long j = c2472609fl.b;
        if (jCurrentTimeMillis2 >= j) {
            Ig(0L);
        } else {
            Kg(j);
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("OChannelModifyMessage -start time = ");
        sb4.append(c2472609fl.a);
        sb4.append(", end time = ");
        sb4.append(c2472609fl.b);
        String s2 = StringBuilderCache.release(sb4);
        Intrinsics.checkNotNullParameter(s2, "s");
    }
}
