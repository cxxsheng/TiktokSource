package com.bytedance.live.livelink.kmp.impl.core.user;

import X.C0P2L;
import X.C0P2M;
import X.C0P2N;
import X.C0P2V;
import X.C0P35;
import X.C0P5I;
import X.C0P5J;
import X.C0P9S;
import X.InterfaceC642470P1u;
import X.InterfaceC642540P2b;
import X.InterfaceC642730P2u;
import com.bytedance.live.livelink.kmp.api.base.event.EventCategory;
import com.bytedance.live.livelink.kmp.impl.core.instance.LiveLinkService;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionConfigMaxFrameSize;
import com.ss.bytertc.engine.UserInfo;
import com.ss.bytertc.engine.type.RoomState;
import com.ss.bytertc.engine.type.RoomStateChangeReason;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import com.xiaomi.push.BuildConfig;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS66S1000000_15;
import kotlin.jvm.internal.ALambdaS899S0100000_15;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes8.dex */
public final class LinkUserManager implements C0P2V {
    public final InterfaceC642470P1u LIZ;
    public AtomicLong LIZIZ;
    public Map<String, Long> LIZJ;
    public final ConcurrentHashMap<String, CopyOnWriteArrayList<UserInfo>> LIZLLL;
    public final Set<String> LJ;

    @Override // X.C0P2V
    public final ConcurrentHashMap<String, CopyOnWriteArrayList<UserInfo>> LJFF() {
        return this.LIZLLL;
    }

    public final void LJII() {
        String strLIZ;
        String strLIZ2;
        InterfaceC642540P2b interfaceC642540P2bLJIILL = this.LIZ.LJIILL();
        if (interfaceC642540P2bLJIILL != null && (strLIZ2 = interfaceC642540P2bLJIILL.LIZ(EventCategory.RTC_ROOM_EVENT, null, new ALambdaS899S0100000_15(this, 767))) != null) {
            this.LJ.add(strLIZ2);
        }
        InterfaceC642540P2b interfaceC642540P2bLJIILL2 = this.LIZ.LJIILL();
        if (interfaceC642540P2bLJIILL2 != null && (strLIZ = interfaceC642540P2bLJIILL2.LIZ(EventCategory.RTC_ROOM_EVENT_EX, null, new ALambdaS899S0100000_15(this, CameraPositionConfigMaxFrameSize.DEFAULT))) != null) {
            this.LJ.add(strLIZ);
        }
    }

    public final void LJIIIIZZ() {
        for (String str : this.LJ) {
            InterfaceC642540P2b interfaceC642540P2bLJIILL = this.LIZ.LJIILL();
            if (interfaceC642540P2bLJIILL != null) {
                interfaceC642540P2bLJIILL.LIZIZ(str);
            }
        }
        this.LJ.clear();
        LIZLLL(BuildConfig.BUILD_TYPE);
    }

    @Override // X.C0P2V
    public final void LIZLLL(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeAllUsers source ");
        sb.append(source);
        C0P9S.LIZJ("LinkUserManager", StringBuilderCache.release(sb));
        this.LIZLLL.clear();
    }

    public LinkUserManager(LiveLinkService service) {
        Intrinsics.checkNotNullParameter(service, "service");
        this.LIZ = service;
        this.LIZIZ = new AtomicLong(0L);
        this.LIZJ = new LinkedHashMap();
        this.LIZLLL = new ConcurrentHashMap<>();
        this.LJ = new LinkedHashSet();
    }

    @Override // X.C0P2V
    public final long LIZ(String interactId) {
        Intrinsics.checkNotNullParameter(interactId, "interactId");
        synchronized (this.LIZJ) {
            for (Map.Entry<String, Long> entry : this.LIZJ.entrySet()) {
                if (Intrinsics.areEqual(interactId, entry.getKey())) {
                    return entry.getValue().longValue();
                }
            }
            long jIncrementAndGet = this.LIZIZ.incrementAndGet();
            this.LIZJ.put(interactId, Long.valueOf(jIncrementAndGet));
            return jIncrementAndGet;
        }
    }

    @Override // X.C0P2V
    public final void LIZIZ(String roomId, String source) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(source, "source");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("removeAllUsersInRoom in room ");
        sb.append(roomId);
        sb.append(" source ");
        sb.append(source);
        C0P9S.LIZJ("LinkUserManager", StringBuilderCache.release(sb));
        CopyOnWriteArrayList<UserInfo> copyOnWriteArrayList = this.LIZLLL.get(roomId);
        if (copyOnWriteArrayList != null) {
            copyOnWriteArrayList.clear();
        }
    }

    @Override // X.C0P2V
    public final UserInfo LJ(String roomId, String rtcUserId) {
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(rtcUserId, "rtcUserId");
        CopyOnWriteArrayList<UserInfo> copyOnWriteArrayList = this.LIZLLL.get(roomId);
        UserInfo userInfo = null;
        if (copyOnWriteArrayList == null) {
            return null;
        }
        Iterator<UserInfo> it = copyOnWriteArrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            UserInfo next = it.next();
            if (Intrinsics.areEqual(next.uid, rtcUserId)) {
                userInfo = next;
                break;
            }
        }
        return userInfo;
    }

    @Override // X.C0P2V
    public final void LIZJ(String roomId, UserInfo userInfo) {
        C0P2N c0p2n;
        C0P2M c0p2m;
        Intrinsics.checkNotNullParameter(roomId, "roomId");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addUserInfo roomId ");
        sb.append(roomId);
        sb.append(" userInfo ");
        sb.append(userInfo);
        C0P9S.LIZJ("LinkUserManager", StringBuilderCache.release(sb));
        if (StringsKt__StringsKt.isBlank(roomId)) {
            return;
        }
        String str = null;
        if (this.LIZLLL.containsKey(roomId)) {
            CopyOnWriteArrayList<UserInfo> copyOnWriteArrayList = this.LIZLLL.get(roomId);
            if (copyOnWriteArrayList != null) {
                Iterator<UserInfo> it = copyOnWriteArrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    UserInfo next = it.next();
                    if (Intrinsics.areEqual(next.uid, userInfo.uid)) {
                        if (next != null) {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("addUserInfo but already had roomId=");
                            sb2.append(roomId);
                            sb2.append(" rtcUserId=");
                            sb2.append(userInfo.uid);
                            C0P9S.LIZJ("LinkUserManager", StringBuilderCache.release(sb2));
                            return;
                        }
                    }
                }
            }
            CopyOnWriteArrayList<UserInfo> copyOnWriteArrayList2 = this.LIZLLL.get(roomId);
            if (copyOnWriteArrayList2 == null) {
                return;
            }
            copyOnWriteArrayList2.add(userInfo);
            return;
        }
        ConcurrentHashMap<String, CopyOnWriteArrayList<UserInfo>> concurrentHashMap = this.LIZLLL;
        CopyOnWriteArrayList<UserInfo> copyOnWriteArrayList3 = new CopyOnWriteArrayList<>();
        copyOnWriteArrayList3.add(userInfo);
        concurrentHashMap.put(roomId, copyOnWriteArrayList3);
        C0P35 c0p35LIZJ = this.LIZ.LIZJ();
        if (c0p35LIZJ != null && (c0p2n = (C0P2N) c0p35LIZJ.LIZIZ("TYPE_LIVE_RTC_EXT_INFO", Reflection.getOrCreateKotlinClass(C0P2N.class))) != null && (c0p2m = c0p2n.LIZJ) != null) {
            str = c0p2m.LIZIZ;
        }
        if (!Intrinsics.areEqual(roomId, String.valueOf(str))) {
            return;
        }
        this.LIZIZ = new AtomicLong(0L);
        this.LIZJ = new LinkedHashMap();
    }

    public final void LJI(C0P2L c0p2l, String str) {
        Object obj;
        Object obj2;
        Object obj3;
        String str2 = c0p2l.LIZIZ.LIZ;
        int iHashCode = str2.hashCode();
        Object obj4 = null;
        if (iHashCode != -1642280985) {
            if (iHashCode != 290739853) {
                if (iHashCode == 375208499 && str2.equals("onUserJoined") && (!StringsKt__StringsKt.isBlank(str)) && str != null && (obj3 = c0p2l.LIZJ.get("userInfo")) != null) {
                    UserInfo userInfo = (UserInfo) obj3;
                    UserInfo userInfo2 = new UserInfo(userInfo.getUid(), userInfo.extraInfo);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ON_USER_JOINED add user ");
                    sb.append(userInfo2.uid);
                    sb.append(" to user map for room ");
                    sb.append(str);
                    C0P9S.LIZJ("LinkUserManager", StringBuilderCache.release(sb));
                    CopyOnWriteArrayList<UserInfo> copyOnWriteArrayList = this.LIZLLL.get(str);
                    if (copyOnWriteArrayList != null) {
                        copyOnWriteArrayList.add(userInfo2);
                    }
                    InterfaceC642540P2b interfaceC642540P2bLJIILL = this.LIZ.LJIILL();
                    if (interfaceC642540P2bLJIILL != null) {
                        interfaceC642540P2bLJIILL.LIZJ(new C0P2L(EventCategory.LINK_USER_MANAGER, C0P5I.LIZIZ, MapsKt__MapsKt.hashMapOf(TuplesKt.to("userInfo", userInfo2), TuplesKt.to("roomId", str))));
                    }
                    InterfaceC642730P2u interfaceC642730P2uLJIILLIIL = this.LIZ.LJIILLIIL();
                    if (interfaceC642730P2uLJIILLIIL != null) {
                        String str3 = userInfo2.uid;
                        Intrinsics.checkNotNullExpressionValue(str3, "userInfo.uid");
                        interfaceC642730P2uLJIILLIIL.LIZIZ(str3, true);
                        return;
                    }
                    return;
                }
                return;
            }
            if (!str2.equals("onUserLeave") || !(!StringsKt__StringsKt.isBlank(str)) || str == null) {
                return;
            }
            String strValueOf = String.valueOf(c0p2l.LIZJ.get("uid"));
            CopyOnWriteArrayList<UserInfo> copyOnWriteArrayList2 = this.LIZLLL.get(str);
            if (copyOnWriteArrayList2 == null || !CollectionsKt__MutableCollectionsKt.removeAll((List) copyOnWriteArrayList2, (Function1) new ALambdaS66S1000000_15(strValueOf, 14))) {
                return;
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("ON_USER_LEAVE remove user ");
            sb2.append(strValueOf);
            sb2.append(" in user map for room ");
            sb2.append(str);
            C0P9S.LIZJ("LinkUserManager", StringBuilderCache.release(sb2));
            InterfaceC642540P2b interfaceC642540P2bLJIILL2 = this.LIZ.LJIILL();
            if (interfaceC642540P2bLJIILL2 != null) {
                interfaceC642540P2bLJIILL2.LIZJ(new C0P2L(EventCategory.LINK_USER_MANAGER, C0P5J.LIZIZ, MapsKt__MapsKt.hashMapOf(TuplesKt.to("userInfo", new UserInfo(strValueOf, "")), TuplesKt.to("roomId", str))));
            }
            InterfaceC642730P2u interfaceC642730P2uLJIILLIIL2 = this.LIZ.LJIILLIIL();
            if (interfaceC642730P2uLJIILLIIL2 == null) {
                return;
            }
            interfaceC642730P2uLJIILLIIL2.LIZIZ(strValueOf, false);
            return;
        }
        if (!str2.equals("onRoomStateChangedWithReason")) {
            return;
        }
        String strValueOf2 = String.valueOf(c0p2l.LIZJ.get("uid"));
        if (!Intrinsics.areEqual(c0p2l.LIZIZ.LIZ, "onRoomStateChangedWithReason")) {
            return;
        }
        HashMap<String, Object> map = c0p2l.LIZJ;
        if (map != null) {
            obj = map.get("state");
        } else {
            obj = null;
        }
        if (!(obj instanceof RoomState)) {
            obj = null;
        }
        HashMap<String, Object> map2 = c0p2l.LIZJ;
        if (map2 != null) {
            obj2 = map2.get(MiPushCommandMessage.KEY_REASON);
        } else {
            obj2 = null;
        }
        if (obj2 instanceof RoomStateChangeReason) {
            obj4 = obj2;
        }
        if (obj != RoomState.JOIN_SUCCESS || obj4 != RoomStateChangeReason.JOIN_ROOM) {
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(strValueOf2);
        sb3.append(" join room ");
        sb3.append(str);
        sb3.append(" success ");
        C0P9S.LIZJ("LinkUserManager", StringBuilderCache.release(sb3));
        LIZJ(str, new UserInfo(strValueOf2, ""));
    }
}
