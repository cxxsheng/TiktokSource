package com.ss.android.ugc.aweme.im.format.chatroom.single.logic;

import X.C1707680uQl;
import X.C1711350uWg;
import X.C779000UaN;
import X.C986703mg;
import X.InterfaceC1162304Zu;
import X.InterfaceC1728110uxi;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.format.chatroom.FormatPlayServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.formatengine.FormatEngineServiceLogic;
import com.ss.android.ugc.aweme.im.format.chatroom.single.event.InterruptSource;
import com.ss.android.ugc.aweme.im.format.utils.ConstValue$LeaveReason;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips2.RipsServiceLogic;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes29.dex */
public final class FormatLiveRoomEventLogic extends RipsServiceLogic {
    public static final /* synthetic */ KProperty<Object>[] e;
    public final ReadOnlyProperty c;
    public final ReadOnlyProperty d;

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic, X.InterfaceC1738350vEE
    public final void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.rips2.RipsServiceLogic
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    public final void LJIILLIIL() {
        ((FormatEngineServiceLogic) this.d.getValue(this, e[1])).LJIJ(ConstValue$LeaveReason.CLOSE_BY_USER);
        EventBusWrapper.post(new C1707680uQl(InterruptSource.Exit));
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLiveRoomEventLogic.class, "playServiceLogic", "getPlayServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/FormatPlayServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatLiveRoomEventLogic.class, "formatEngineServiceLogic", "getFormatEngineServiceLogic()Lcom/ss/android/ugc/aweme/im/format/chatroom/formatengine/FormatEngineServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        e = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLiveRoomEventLogic(InterfaceC1728110uxi ripsContext) {
        super(ripsContext, ripsContext.LJI());
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.c = getInjectionAware().LJIIIZ(this, FormatPlayServiceLogic.class, null);
        this.d = getInjectionAware().LJIIIZ(this, FormatEngineServiceLogic.class, null);
    }

    @Subscribe
    public final void onReceiveLiveStartEvent(C779000UaN event) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveLiveStartEvent: ");
        Room room = event.LIZ;
        if (room != null) {
            lValueOf = Long.valueOf(room.getRoomId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        IMLog.i("FormatLiveRoomEventLogic", StringBuilderCache.release(sb));
        LJIILLIIL();
    }

    @Subscribe
    public final void onReceiveLiveRoomExitEvent(C986703mg event) {
        Long lValueOf;
        C1711350uWg c1711350uWg;
        InterfaceC1162304Zu interfaceC1162304Zu;
        InterfaceC1162304Zu interfaceC1162304Zu2;
        Intrinsics.checkNotNullParameter(event, "event");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveLiveRoomExitEvent: ");
        Room room = event.LIZ;
        Object value = null;
        if (room != null) {
            lValueOf = Long.valueOf(room.getRoomId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        ALogger.i("FormatLiveRoomEventLogic", StringBuilderCache.release(sb));
        Room room2 = event.LIZ;
        if (room2 == null) {
            return;
        }
        Long lValueOf2 = Long.valueOf(room2.getRoomId());
        ReadOnlyProperty readOnlyProperty = this.c;
        KProperty<?>[] kPropertyArr = e;
        C1711350uWg c1711350uWg2 = ((FormatPlayServiceLogic) readOnlyProperty.getValue(this, kPropertyArr[0])).e;
        if (c1711350uWg2 != null && (interfaceC1162304Zu2 = (InterfaceC1162304Zu) c1711350uWg2.C.LIZ(c1711350uWg2, C1711350uWg.F[27])) != null) {
            value = interfaceC1162304Zu2.getValue();
        }
        if (Intrinsics.areEqual(lValueOf2, value) && (c1711350uWg = ((FormatPlayServiceLogic) this.c.getValue(this, kPropertyArr[0])).e) != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) c1711350uWg.B.LIZ(c1711350uWg, C1711350uWg.F[26])) != null && ((Boolean) interfaceC1162304Zu.getValue()).booleanValue()) {
            LJIILLIIL();
        }
    }
}
