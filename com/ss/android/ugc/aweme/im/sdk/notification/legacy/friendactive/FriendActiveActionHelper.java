package com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive;

import X.C0FF8;
import X.C1754270vdu;
import X.C2245971Coi;
import X.C568800MCl;
import android.content.Context;
import android.view.View;
import com.bd.im.model.xr.XrMobEnterFrom;
import com.bd.im.model.xr.XrMobEnterMethod;
import com.bd.im.model.xr.XrMobParams;
import com.ss.android.ugc.aweme.im.sdk.chat.utils.RtcChatCallHelper;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.IIMXRtcProxy;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.StartIMSingleCallParams;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS0S3310000_8;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class FriendActiveActionHelper {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new Companion();
    }

    public static final class Companion {
        public static void LIZJ(String str) {
            final String str2 = "inner_push";
            final String str3 = "friend_online_call_remind";
            C0FF8 c0ff8 = new C0FF8();
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZ = "";
            userRequestParam.LIZIZ = str;
            FriendActivePushHandler.Companion.getClass();
            c0ff8.LIZJ(FriendActivePushHandler.tag);
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            IMUserRepository.LJIILJJIL(c0ff8.LIZ, new Function1<IMUser, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActiveActionHelper$Companion$enterFeedShare$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(IMUser iMUser) throws NumberFormatException {
                    long j;
                    String displayName;
                    String uid;
                    IMUser iMUser2 = iMUser;
                    ArrayList arrayList = new ArrayList();
                    if (iMUser2 != null && (uid = iMUser2.getUid()) != null) {
                        j = Long.parseLong(uid);
                    } else {
                        j = 0;
                    }
                    Long lValueOf = Long.valueOf(j);
                    if (iMUser2 != null) {
                        displayName = iMUser2.getDisplayName();
                    } else {
                        displayName = null;
                    }
                    arrayList.add(new Pair(lValueOf, displayName));
                    IIMXRtcProxy xrtcProxy = C1754270vdu.LIZ().getProxy().getXrtcProxy();
                    if (xrtcProxy != null) {
                        xrtcProxy.LJJIJL(-1L, arrayList, str2, str3, "feed", "call_back_icon", new XrMobParams(XrMobEnterFrom.INNER_PUSH.getValue(), XrMobEnterMethod.OTHER.getValue(), null, null));
                    }
                    return Unit.INSTANCE;
                }
            });
        }

        public static void LIZIZ(Context context, String str) {
            Intrinsics.checkNotNullParameter(context, "context");
            C0FF8 c0ff8 = new C0FF8();
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZ = "";
            userRequestParam.LIZIZ = str;
            FriendActivePushHandler.Companion.getClass();
            c0ff8.LIZJ(FriendActivePushHandler.tag);
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS918S0100000_34(context, 853));
        }

        public static void LIZ(String str, final String clickFrom, final int i, final boolean z, int i2) {
            if ((i2 & 2) != 0) {
                clickFrom = "inner_push";
            }
            if ((i2 & 4) != 0) {
                i = 1;
            }
            if ((i2 & 8) != 0) {
                z = false;
            }
            Intrinsics.checkNotNullParameter(clickFrom, "clickFrom");
            C0FF8 c0ff8 = new C0FF8();
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZ = "";
            userRequestParam.LIZIZ = str;
            FriendActivePushHandler.Companion.getClass();
            c0ff8.LIZJ(FriendActivePushHandler.tag);
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            IMUserRepository.LJIILJJIL(c0ff8.LIZ, new Function1<IMUser, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActiveActionHelper$Companion$enterCallPage$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(IMUser iMUser) {
                    IMUser iMUser2 = iMUser;
                    XrMobParams xrMobParams = new XrMobParams(XrMobEnterFrom.OTHER.getValue(), XrMobEnterMethod.OTHER.getValue(), null, null);
                    if (iMUser2 != null) {
                        String str2 = clickFrom;
                        int i3 = i;
                        boolean z2 = z;
                        long jLIZLLL = C568800MCl.LIZLLL();
                        RtcChatCallHelper.LJIIIZ(new StartIMSingleCallParams(iMUser2, null, Long.valueOf(jLIZLLL), false, str2, C2245971Coi.LIZ(), i3, null, null, z2, null, null, null, null, null, null, xrMobParams), null, null);
                    }
                    return Unit.INSTANCE;
                }
            });
        }

        public static void LIZLLL(Context context, String str, String str2, String str3, Map map, Map map2, int i) {
            boolean z;
            Map extParams = map2;
            Map logMap = map;
            String enterFrom = str2;
            if ((i & 4) != 0) {
                z = true;
            } else {
                z = false;
            }
            String enterMethod = "inner_push";
            if ((i & 8) != 0) {
                enterFrom = "inner_push";
            }
            if ((i & 16) == 0) {
                enterMethod = str3;
            }
            if ((i & 32) != 0) {
                logMap = new LinkedHashMap();
            }
            if ((i & 64) != 0) {
                extParams = new LinkedHashMap();
            }
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
            Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
            Intrinsics.checkNotNullParameter(logMap, "logMap");
            Intrinsics.checkNotNullParameter(extParams, "extParams");
            C0FF8 c0ff8 = new C0FF8();
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZ = "";
            userRequestParam.LIZIZ = str;
            FriendActivePushHandler.Companion.getClass();
            c0ff8.LIZJ(FriendActivePushHandler.tag);
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            IMUserRepository.LJIILJJIL(c0ff8.LIZ, new ALambdaS0S3310000_8(context, str, enterFrom, enterMethod, logMap, z, extParams, 0));
        }

        public static void LJ(final Context context, String str, final String str2, final String str3, final String str4, final String str5, final String str6, final View view) {
            Intrinsics.checkNotNullParameter(context, "context");
            C0FF8 c0ff8 = new C0FF8();
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LIZ = "";
            userRequestParam.LIZIZ = str;
            FriendActivePushHandler.Companion.getClass();
            c0ff8.LIZJ(FriendActivePushHandler.tag);
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            IMUserRepository.LJIILJJIL(c0ff8.LIZ, new Function1<IMUser, Unit>() { // from class: com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActiveActionHelper$Companion$sayHiToFriend$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                /* JADX WARN: Removed duplicated region for block: B:20:0x007f  */
                @Override // kotlin.jvm.functions.Function1
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public /* bridge */ /* synthetic */ kotlin.Unit invoke(com.ss.android.ugc.aweme.im.service.model.IMUser r16) {
                    /*
                        r15 = this;
                        r10 = r16
                        com.ss.android.ugc.aweme.im.service.model.IMUser r10 = (com.ss.android.ugc.aweme.im.service.model.IMUser) r10
                        if (r10 == 0) goto La2
                        java.lang.String r6 = r2
                        android.view.View r13 = r3
                        java.lang.String r12 = r4
                        java.lang.String r4 = r5
                        java.lang.String r1 = r6
                        android.content.Context r11 = r7
                        java.lang.String r8 = r8
                        Y.ACallableS17S1300000_48 r9 = new Y.ACallableS17S1300000_48
                        r14 = 0
                        r9.<init>(r10, r11, r12, r13, r14)
                        java.util.concurrent.Executor r0 = bolts.Task.UI_THREAD_EXECUTOR
                        bolts.Task.call(r9, r0)
                        java.lang.String r0 = "👋👋👋"
                        com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent r3 = com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent.obtain(r0)
                        boolean r0 = android.text.TextUtils.isEmpty(r6)
                        if (r0 != 0) goto L35
                        r3.setScene(r6)
                        if (r13 == 0) goto L35
                        com.ss.android.ugc.aweme.im.service.security.LinkScene r0 = com.ss.android.ugc.aweme.im.service.security.LinkScene.FAST_MEDIA
                        X.C1744080vNT.LJI(r13, r3, r0)
                    L35:
                        java.lang.String r5 = X.C1748520vUd.LIZLLL(r10)
                        X.0us5 r2 = new X.0us5
                        r2.<init>()
                        r11 = 0
                        r10 = 1
                        if (r8 == 0) goto L60
                        kotlin.Pair[] r7 = new kotlin.Pair[r10]
                        java.lang.String r9 = "push_type"
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r9, r8)
                        r7[r11] = r0
                        java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r7)
                        r2.LJJIFFI = r0
                        kotlin.Pair[] r7 = new kotlin.Pair[r10]
                        kotlin.Pair r0 = kotlin.TuplesKt.to(r9, r8)
                        r7[r11] = r0
                        java.util.Map r0 = kotlin.collections.MapsKt.mutableMapOf(r7)
                        r2.LJJII = r0
                    L60:
                        java.lang.String r0 = r2.LIZ
                        if (r0 == 0) goto L6a
                        int r0 = r0.length()
                        if (r0 != 0) goto L87
                    L6a:
                        java.lang.String r0 = "notify_online_friends"
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
                        if (r0 != 0) goto L7f
                        X.1CmN r0 = com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActivePushHandler.Companion
                        r0.getClass()
                        java.lang.String r0 = com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActivePushHandler.tag
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
                        if (r0 == 0) goto L87
                    L7f:
                        boolean r0 = com.ss.android.ugc.aweme.im.sdk.abtest.FriendLaunchLadingMobSetting.LIZ()
                        if (r0 == 0) goto L87
                        r2.LIZ = r12
                    L87:
                        r2.LIZIZ = r4
                        r2.LJJI = r1
                        r0 = 0
                        X.0vMm r1 = X.C1743660vMn.LIZIZ(r0)
                        com.bytedance.ies.im.core.send.MessageTask r0 = r1.LIZ
                        r0.LIZIZ = r5
                        r1.LJIIJ(r3)
                        r1.LJI(r2)
                        X.0uSp r0 = new X.0uSp
                        r0.<init>()
                        r1.LJFF(r0)
                    La2:
                        kotlin.Unit r0 = kotlin.Unit.INSTANCE
                        return r0
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.im.sdk.notification.legacy.friendactive.FriendActiveActionHelper$Companion$sayHiToFriend$1.invoke(java.lang.Object):java.lang.Object");
                }
            });
        }
    }
}
