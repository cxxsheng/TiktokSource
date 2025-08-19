package com.bytedance.live.livelink.kmp.impl.core.video;

import X.C0P1O;
import X.C0P1Q;
import X.C0P2L;
import X.C0P3F;
import X.C0P9S;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.bytertc.engine.UserInfo;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.HashMap;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS144S1200000_15;
import kotlin.jvm.internal.ALambdaS191S1100000_15;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final /* synthetic */ class CommonVideoManager$init$1 extends FunctionReferenceImpl implements Function1<C0P2L, Unit> {
    public CommonVideoManager$init$1(Object obj) {
        super(1, obj, C0P1Q.class, "rtcRoomUserChangeCallback", "rtcRoomUserChangeCallback(Lcom/bytedance/live/livelink/kmp/api/base/event/Event;)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(C0P2L c0p2l) {
        invoke2(c0p2l);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(C0P2L p0) {
        Object obj;
        String str;
        int iIntValue;
        Integer num;
        UserInfo userInfo;
        Intrinsics.checkNotNullParameter(p0, "p0");
        C0P1Q c0p1q = (C0P1Q) this.receiver;
        c0p1q.getClass();
        if (p0.LIZ == EventCategory.RTC_ROOM_EVENT) {
            String str2 = p0.LIZIZ.LIZ;
            Object obj2 = null;
            if (Intrinsics.areEqual(str2, "onUserJoined")) {
                HashMap<String, Object> map = p0.LIZJ;
                if (map != null) {
                    obj2 = map.get("userInfo");
                }
                if ((obj2 instanceof UserInfo) && (userInfo = (UserInfo) obj2) != null) {
                    String roomId = String.valueOf(p0.LIZJ.get("eventRoomId"));
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ON_USER_JOINED event.eventType.typeIdStr=");
                    sb.append(p0.LIZIZ.LIZ);
                    sb.append(" roomId=");
                    sb.append(roomId);
                    sb.append(" userInfo=");
                    sb.append(userInfo);
                    sb.append(" mainRoomId=");
                    sb.append(c0p1q.LJIIIIZZ());
                    sb.append(" selfRtcId=");
                    sb.append(c0p1q.LJIIIZ());
                    C0P9S.LIZJ("CommonVideoManager", StringBuilderCache.release(sb));
                    if (Intrinsics.areEqual(userInfo.uid, c0p1q.LJIIIZ())) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("Received onUserJoined but me=");
                        sb2.append(userInfo.uid);
                        C0P9S.LIZJ("CommonVideoManager", StringBuilderCache.release(sb2));
                        return;
                    }
                    if (c0p1q.LJIIIIZZ().length() > 0 && !Intrinsics.areEqual(roomId, c0p1q.LJIIIIZZ())) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("Received onUserJoined but not main room, ow=");
                        sb3.append(p0.LIZJ.get("eventRoomId"));
                        sb3.append(" main=");
                        sb3.append(c0p1q.LJIIIIZZ());
                        C0P9S.LIZJ("CommonVideoManager", StringBuilderCache.release(sb3));
                        return;
                    }
                    C0P1O c0p1o = c0p1q.LIZJ;
                    c0p1o.getClass();
                    Intrinsics.checkNotNullParameter(roomId, "roomId");
                    C0P3F c0p3fLJIJI = c0p1o.LIZ.LJIJI();
                    if (c0p3fLJIJI == null) {
                        return;
                    }
                    c0p3fLJIJI.LIZIZ(0L, "handleRemoteUserJoined", new ALambdaS144S1200000_15(c0p1o, roomId, userInfo, 7));
                    return;
                }
                return;
            }
            if (!Intrinsics.areEqual(str2, "onUserLeave")) {
                return;
            }
            HashMap<String, Object> map2 = p0.LIZJ;
            if (map2 != null) {
                obj = map2.get("uid");
            } else {
                obj = null;
            }
            if (!(obj instanceof String) || (str = (String) obj) == null) {
                return;
            }
            String roomId2 = String.valueOf(p0.LIZJ.get("eventRoomId"));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("ON_USER_JOINED event.eventType.typeIdStr=");
            sb4.append(p0.LIZIZ.LIZ);
            sb4.append(" roomId=");
            sb4.append(roomId2);
            sb4.append("  uid=");
            sb4.append(str);
            sb4.append(" mainRoomId=");
            sb4.append(c0p1q.LJIIIIZZ());
            sb4.append(" selfRtcId=");
            sb4.append(c0p1q.LJIIIZ());
            C0P9S.LIZJ("CommonVideoManager", StringBuilderCache.release(sb4));
            HashMap<String, Object> map3 = p0.LIZJ;
            if (map3 != null) {
                obj2 = map3.get(MiPushCommandMessage.KEY_REASON);
            }
            if ((obj2 instanceof Integer) && (num = (Integer) obj2) != null) {
                iIntValue = num.intValue();
            } else {
                iIntValue = -1;
            }
            if (c0p1q.LJIIIIZZ().length() > 0 && !Intrinsics.areEqual(roomId2, c0p1q.LJIIIIZZ())) {
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("Received onUserLeave but not main room, now=");
                sb5.append(roomId2);
                sb5.append(" main=");
                sb5.append(c0p1q.LJIIIIZZ());
                sb5.append(" reason=");
                sb5.append(iIntValue);
                C0P9S.LIZJ("CommonVideoManager", StringBuilderCache.release(sb5));
                return;
            }
            C0P1O c0p1o2 = c0p1q.LIZJ;
            c0p1o2.getClass();
            Intrinsics.checkNotNullParameter(roomId2, "roomId");
            C0P3F c0p3fLJIJI2 = c0p1o2.LIZ.LJIJI();
            if (c0p3fLJIJI2 == null) {
                return;
            }
            c0p3fLJIJI2.LIZIZ(0L, "Video_VideoSubscribeManager handleRemoveUserLeaved", new ALambdaS191S1100000_15(c0p1o2, str, 18));
        }
    }
}
