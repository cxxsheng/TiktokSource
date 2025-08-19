package com.bytedance.android.livesdk.microom;

import X.C04KM;
import X.C1633706Lc;
import X.C2359291HGy;
import X.C2472809fn;
import X.C274780Aj3;
import X.C285720B1r;
import Y.AConsumerS94S0100000_6;
import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.room.LiveRoomCacheManager;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.random.Random;

/* loaded from: classes52.dex */
public final class MicRoomEnterOfficialWidget extends LiveRecyclableWidget implements OnMessageListener {
    public final CompositeDisposable a = new CompositeDisposable();
    public IMessageManager b;
    public long c;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a100.a195";
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1633706Lc.LIZLLL(this);
        this.a.clear();
        IMessageManager iMessageManager = this.b;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener(MessageType.OFFICIAL_CHANNEL_FOR_USER_MESSAGE.getIntType(), this);
        }
    }

    public final void Ig() {
        String str;
        String micRoomJumpType;
        if (this.c == 0) {
            return;
        }
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        String str2 = "";
        if (!filter.getMap().containsKey("enter_from_merge")) {
            str = "";
        } else {
            str = filter.getMap().get("enter_from_merge");
        }
        if (filter.getMap().containsKey("enter_method")) {
            str2 = filter.getMap().get("enter_method");
        }
        Bundle bundle = new Bundle();
        bundle.putString("enter_from_merge", str);
        bundle.putString("enter_method", str2);
        bundle.putBoolean("is_mic_room_refresh", true);
        bundle.putBoolean("mic_room_block", true);
        bundle.putBoolean("live.intent.extra.IS_LOYAL_AUDIENCE", true);
        C285720B1r c285720B1r = new C285720B1r(this.c, "live_detail", bundle);
        c285720B1r.LIZJ = "jump_source_mic_room";
        c285720B1r.LJFF = true;
        c285720B1r.LJIIIIZZ = "sourceJumpToOtherMicRoomEnterOfficialW";
        IMicRoomService iMicRoomService = (IMicRoomService) ServiceManager.getService(IMicRoomService.class);
        if (iMicRoomService != null) {
            iMicRoomService.setMicRoomJumpType("non_carousel_to_carousel_auto");
        }
        IMicRoomService iMicRoomService2 = (IMicRoomService) ServiceManager.getService(IMicRoomService.class);
        if (iMicRoomService2 != null) {
            micRoomJumpType = iMicRoomService2.getMicRoomJumpType();
        } else {
            micRoomJumpType = null;
        }
        bundle.putString("mic_room_jump_type", micRoomJumpType);
        Lazy<LiveRoomCacheManager> lazy = LiveRoomCacheManager.LIZLLL;
        C04KM.LIZ().LIZLLL(this.c);
        this.dataCenter.lambda$put$1("cmd_mic_room_jump", Boolean.TRUE);
        RxBus.LIZJ().LIZ(c285720B1r);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        long id;
        C1633706Lc.LIZJ(this);
        this.b = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        Room room = (Room) this.dataCenter.get("data_room", (String) null);
        if (room != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        this.c = id;
        IMessageManager iMessageManager = this.b;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.OFFICIAL_CHANNEL_FOR_USER_MESSAGE.getIntType(), this);
        }
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        int i;
        if (iMessage == null || iMessage.getIntType() != MessageType.OFFICIAL_CHANNEL_FOR_USER_MESSAGE.getIntType() || !(iMessage instanceof C2472809fn) || ((IMicRoomService) ServiceManager.LJIIJ(IMicRoomService.class)).disableReEnterRoomForLinkGuest()) {
            return;
        }
        this.a.clear();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mic room: receive User message.  delay = ");
        C2472809fn c2472809fn = (C2472809fn) iMessage;
        sb.append((int) c2472809fn.c);
        ALogger.d("mic room", StringBuilderCache.release(sb));
        long j = c2472809fn.c;
        if (j <= 2) {
            i = 20;
        } else {
            i = (int) j;
        }
        long j2 = 1000;
        long jNextInt = Random.Default.nextInt(2, i);
        long jCurrentTimeMillis = (c2472809fn.a - (LiveNtpUtil.currentTimeMillis() / j2)) + jNextInt;
        if ((c2472809fn.b - (LiveNtpUtil.currentTimeMillis() / j2)) - jNextInt < 0) {
            return;
        }
        if (jCurrentTimeMillis <= 0) {
            Ig();
        } else {
            this.a.add(Observable.timer(jCurrentTimeMillis, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 638), 402), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(254), 402)));
        }
    }
}
