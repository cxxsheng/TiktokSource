package com.bytedance.android.livesdk.microom;

import X.C1633706Lc;
import X.C1689906co;
import X.C2472609fl;
import X.InterfaceC1485280oe3;
import Y.AConsumerS94S0100000_6;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.room.IMicRoomService;
import com.bytedance.android.live.room.IMiddlewareMicRoomService;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.utils.ntp.LiveNtpUtil;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS358S0000000_6;
import kotlin.jvm.internal.ALambdaS476S0200000_3;
import kotlin.jvm.internal.ALambdaS479S0200000_6;
import kotlin.jvm.internal.ALambdaS77S0110000_6;
import kotlin.jvm.internal.ALambdaS887S0100000_3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;

/* loaded from: classes52.dex */
public final class MicRoomAudienceTimeControlWidget extends LiveRecyclableWidget implements OnMessageListener {
    public static final String f = MicRoomAudienceTimeControlWidget.class.getSimpleName();
    public Room a;
    public long b;
    public Room c;
    public final CompositeDisposable d = new CompositeDisposable();
    public final int e = 5;

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onInit(Object[] objArr) {
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public static boolean Lg() {
        Boolean boolLIZ = C1689906co.LIZ();
        Intrinsics.checkNotNullExpressionValue(boolLIZ, "openEnhance(...)");
        return boolLIZ.booleanValue();
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onUnload() {
        C1633706Lc.LIZLLL(this);
        this.d.clear();
        this.b = 0L;
        this.c = null;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        OfficialChannelInfo officialChannelInfo;
        OfficialChannelInfo officialChannelInfo2 = null;
        if ((iMessage instanceof C2472609fl) && iMessage != null) {
            ALogger.d(f, "mic room: receive OChannelModifyMessage");
            Room room = this.a;
            if (room != null && (officialChannelInfo = room.officialChannelInfo) != null) {
                officialChannelInfo.endTimeStamp = ((C2472609fl) iMessage).b;
            }
            this.d.clear();
            Room room2 = this.a;
            if (room2 != null) {
                officialChannelInfo2 = room2.officialChannelInfo;
            }
            Jg(officialChannelInfo2);
        }
    }

    public final long Ig(OfficialChannelInfo officialChannelInfo) {
        Map<Long, Long> map;
        Object obj = null;
        if (officialChannelInfo != null) {
            map = officialChannelInfo.delayEnterTime;
        } else {
            map = null;
        }
        if (map == null || officialChannelInfo.delayEnterTime.isEmpty()) {
            return 30L;
        }
        DataCenter dataCenter = this.dataCenter;
        Intrinsics.checkNotNullExpressionValue(dataCenter, "dataCenter");
        Object obj2 = dataCenter.get("data_member_count");
        if (obj2 == null) {
            obj2 = 0;
        }
        int iIntValue = ((Number) obj2).intValue();
        Iterator it = CollectionsKt___CollectionsKt.sorted(CollectionsKt___CollectionsKt.toList(officialChannelInfo.delayEnterTime.keySet())).iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (iIntValue <= ((Long) next).longValue()) {
                obj = next;
                break;
            }
        }
        Long l = (Long) obj;
        if (l == null) {
            return 30L;
        }
        Long l2 = officialChannelInfo.delayEnterTime.get(Long.valueOf(l.longValue()));
        if (l2 == null) {
            return 30L;
        }
        return l2.longValue();
    }

    public final void Jg(OfficialChannelInfo officialChannelInfo) {
        int i;
        if (officialChannelInfo == null || ((IMicRoomService) ServiceManager.LJIIJ(IMicRoomService.class)).disableReEnterRoomForLinkGuest()) {
            return;
        }
        if (Lg()) {
            i = 60;
        } else {
            i = 30;
        }
        long jCurrentTimeMillis = officialChannelInfo.endTimeStamp - (LiveNtpUtil.currentTimeMillis() / 1000);
        int iNextInt = Random.Default.nextInt(i, (int) (i + Math.max(1L, officialChannelInfo.maxNextTime)));
        String str = f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mic room: control to next: duration: ");
        sb.append(jCurrentTimeMillis);
        sb.append(", threshold: ");
        sb.append(iNextInt);
        ALogger.d(str, StringBuilderCache.release(sb));
        long j = iNextInt;
        if (jCurrentTimeMillis <= j) {
            ALogger.d(str, "mic room: control to next: duration < threshold");
            uh(officialChannelInfo, true);
        } else {
            ALogger.d(str, "mic room: control to next: duration > threshold");
            this.d.add(Observable.timer(jCurrentTimeMillis - j, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS479S0200000_6(this, officialChannelInfo, 71), 401), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(248), 401)));
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveRecyclableWidget
    public final void onLoad(Object[] objArr) {
        OfficialChannelInfo officialChannelInfo;
        Boolean boolValueOf;
        Long lValueOf;
        String ownerUserIdString;
        String idString;
        Long lValueOf2;
        OfficialChannelInfo officialChannelInfo2;
        OfficialChannelInfo officialChannelInfo3;
        User user;
        C1633706Lc.LIZJ(this);
        Room room = (Room) this.dataCenter.get("data_room", (String) null);
        this.a = room;
        if (room != null) {
            officialChannelInfo = room.officialChannelInfo;
        } else {
            officialChannelInfo = null;
        }
        this.b = 0L;
        this.c = null;
        IMessageManager iMessageManager = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(MessageType.OFFICIAL_CHANNEL_MODIFY_MESSAGE.getIntType(), this);
        }
        IMiddlewareMicRoomService iMiddlewareMicRoomService = (IMiddlewareMicRoomService) ServiceManager.getService(IMicRoomService.class);
        String str = f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mic room: load audience widget. isLoyalAudience = ");
        if (iMiddlewareMicRoomService != null) {
            boolValueOf = Boolean.valueOf(iMiddlewareMicRoomService.isLoyalAudience());
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        ALogger.d(str, StringBuilderCache.release(sb));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("mic room: currentRoomId = ");
        Room room2 = this.a;
        if (room2 != null) {
            lValueOf = Long.valueOf(room2.getId());
        } else {
            lValueOf = null;
        }
        sb2.append(lValueOf);
        sb2.append(", anchorid: ");
        Room room3 = this.a;
        if (room3 != null) {
            ownerUserIdString = room3.getOwnerUserIdString();
        } else {
            ownerUserIdString = null;
        }
        sb2.append(ownerUserIdString);
        sb2.append(", officialUid:");
        Room room4 = this.a;
        if (room4 != null && (officialChannelInfo3 = room4.officialChannelInfo) != null && (user = officialChannelInfo3.channelUser) != null) {
            idString = user.getIdString();
        } else {
            idString = null;
        }
        sb2.append(idString);
        sb2.append(", backupRoomId: ");
        Room room5 = this.a;
        if (room5 != null && (officialChannelInfo2 = room5.officialChannelInfo) != null) {
            lValueOf2 = Long.valueOf(officialChannelInfo2.backupRoomId);
        } else {
            lValueOf2 = null;
        }
        sb2.append(lValueOf2);
        ALogger.d(str, StringBuilderCache.release(sb2));
        Jg(officialChannelInfo);
        if (officialChannelInfo != null) {
            IMessageManager iMessageManager2 = (IMessageManager) this.dataCenter.get("data_message_manager", (String) null);
            long jCurrentTimeMillis = (officialChannelInfo.endTimeStamp - (LiveNtpUtil.currentTimeMillis() / 1000)) - 60;
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("mic room: send message duration = ");
            sb3.append(jCurrentTimeMillis);
            ALogger.d(str, StringBuilderCache.release(sb3));
            if (jCurrentTimeMillis > 0) {
                this.d.add(Observable.timer(jCurrentTimeMillis, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS887S0100000_3(iMessageManager2, 815), 401), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(252), 401)));
            }
        }
    }

    public final void Kg(long j, Room room) {
        if (room != null && room.getOwner() != null && j > 60) {
            long j2 = j - 60;
            String str = f;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mic room: start to trick count down after ");
            sb.append(j2);
            ALogger.d(str, StringBuilderCache.release(sb));
            this.d.add(Observable.timer(j2, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS476S0200000_3(this, room, 112), 401), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(250), 401)));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void uh(com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo r16, boolean r17) {
        /*
            Method dump skipped, instructions count: 289
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.microom.MicRoomAudienceTimeControlWidget.uh(com.bytedance.android.livesdkapi.depend.model.live.OfficialChannelInfo, boolean):void");
    }

    public final void th(OfficialChannelInfo officialChannelInfo, boolean z, long j) {
        IUser currentUser;
        InterfaceC1485280oe3 interfaceC1485280oe3User = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user();
        Boolean boolValueOf = null;
        String idString = null;
        if (interfaceC1485280oe3User != null) {
            currentUser = interfaceC1485280oe3User.getCurrentUser();
        } else {
            currentUser = null;
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            if (currentUser != null) {
                idString = currentUser.getIdString();
            }
            boolValueOf = Boolean.valueOf(iInteractService.isMicRoomHost(idString));
        }
        long jNextLong = 1;
        if (!Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
            jNextLong = Random.Default.nextLong(1L, Math.max(2L, Ig(officialChannelInfo)));
        }
        if (!Lg() || j <= 0) {
            j = jNextLong;
        }
        String str = f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mic room: scheduleJumpToNextRoom: jump delay = ");
        sb.append(j);
        ALogger.d(str, StringBuilderCache.release(sb));
        if (this.b == 0) {
            ToastUtil.centerToast(R.string.__res_0x7f11a646, 1);
        }
        this.d.add(Observable.timer(j, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS77S0110000_6(this, z, 23), 401), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(251), 401)));
    }

    public final void vh(long j, final OfficialChannelInfo officialChannelInfo, final boolean z, final long j2) {
        final Boolean bool = (Boolean) this.dataCenter.get("data_is_portrait", (String) Boolean.TRUE);
        String str = f;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mic room: scheduleJumpToNextRoom: duration = ");
        sb.append(j);
        ALogger.d(str, StringBuilderCache.release(sb));
        if (j <= 0) {
            th(officialChannelInfo, z, j2);
        } else {
            this.d.add(Observable.timer(j, TimeUnit.SECONDS).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS94S0100000_6((Function1) new Function1<Long, Unit>() { // from class: com.bytedance.android.livesdk.microom.MicRoomAudienceTimeControlWidget$scheduleJumpToNextRoom$disposable$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Long l) {
                    this.this$0.th(officialChannelInfo, z, j2);
                    if (!bool.booleanValue()) {
                        ToastUtil.centerToast(R.string.__res_0x7f11a649);
                    }
                    return Unit.INSTANCE;
                }
            }, 401), new AConsumerS94S0100000_6((Function1) AFLambdaS358S0000000_6.get$arr$(253), 401)));
        }
    }
}
