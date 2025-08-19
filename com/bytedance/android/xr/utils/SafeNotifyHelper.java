package com.bytedance.android.xr.utils;

import X.C1442705e2;
import X.C1813680xBj;
import X.C1820150xMA;
import X.C2387131IQa;
import X.C404100Fm9;
import com.bytedance.android.xr.business.ab.XrSafeNotifyABExperiment;
import com.bytedance.android.xr.business.ab.XrSafeNotifyConfigSettings;
import com.bytedance.android.xr.group.room.RoomRole;
import com.bytedance.android.xr.group.room.XrRoomInfo;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes31.dex */
public final class SafeNotifyHelper {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS305S0000000_9.get$arr$(26));

    public static boolean LIZ(XrRoomInfo xrRoomInfo) {
        Pair pairLIZJ;
        C1820150xMA c1820150xMA;
        if (XrSafeNotifyABExperiment.LIZ() && xrRoomInfo != null) {
            int i = C1813680xBj.LIZIZ[xrRoomInfo.LJJIL.ordinal()];
            if ((i == 1 || i == 2) && (pairLIZJ = LIZJ(xrRoomInfo)) != null && (c1820150xMA = (C1820150xMA) pairLIZJ.getSecond()) != null && LIZIZ(RoomRole.CALLEE, c1820150xMA) != null) {
                return true;
            }
            return false;
        }
        return false;
    }

    public static String LIZLLL(RoomRole roomRole) {
        int i = C1813680xBj.LIZ[roomRole.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4) {
                        return "viewer";
                    }
                    throw new NoWhenBranchMatchedException();
                }
                return "joiner";
            }
            return "callee";
        }
        return "caller";
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00c7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static kotlin.Pair LIZJ(com.bytedance.android.xr.group.room.XrRoomInfo r13) {
        /*
            Method dump skipped, instructions count: 349
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.utils.SafeNotifyHelper.LIZJ(com.bytedance.android.xr.group.room.XrRoomInfo):kotlin.Pair");
    }

    public static C2387131IQa LIZIZ(RoomRole roomRole, C1820150xMA c1820150xMA) {
        if (c1820150xMA == null) {
            return null;
        }
        Map<String, C2387131IQa> mapLIZIZ = c1820150xMA.LIZIZ();
        if (mapLIZIZ != null) {
            C2387131IQa c2387131IQa = mapLIZIZ.get(LIZLLL(roomRole));
            if (c2387131IQa == null) {
                if (c1820150xMA == null) {
                    return null;
                }
            } else {
                return c2387131IQa;
            }
        }
        Map<String, C2387131IQa> mapLIZIZ2 = c1820150xMA.LIZIZ();
        if (mapLIZIZ2 == null) {
            return null;
        }
        return mapLIZIZ2.get("default");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0055 A[PHI: r1
      0x0055: PHI (r1v1 boolean) = (r1v0 boolean), (r1v0 boolean), (r1v0 boolean), (r1v3 boolean) binds: [B:5:0x0024, B:7:0x0038, B:9:0x004d, B:11:0x0053] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJ(com.bytedance.android.xr.group.room.XrRoomInfo r11, java.lang.String r12, java.lang.String r13, kotlin.jvm.functions.Function0 r14, kotlin.jvm.functions.Function0 r15) {
        /*
            java.lang.String r0 = "chatType"
            r5 = r12
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "mediaType"
            r6 = r13
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "accept"
            r13 = r14
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "hangup"
            r14 = r15
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r0)
            boolean r0 = com.bytedance.android.xr.business.ab.XrSafeNotifyABExperiment.LIZ()
            r1 = 0
            if (r0 == 0) goto L59
            r11 = r11
            kotlin.Pair r0 = LIZJ(r11)
            if (r0 == 0) goto L55
            java.lang.Object r9 = r0.getFirst()
            java.lang.String r9 = (java.lang.String) r9
            java.lang.Object r0 = r0.getSecond()
            X.0xMA r0 = (X.C1820150xMA) r0
            com.bytedance.android.xr.group.room.RoomRole r4 = com.bytedance.android.xr.group.room.RoomRole.CALLEE
            X.1IQa r8 = LIZIZ(r4, r0)
            if (r8 == 0) goto L55
            com.bytedance.android.xr.utils.SafeNotifyContext r2 = new com.bytedance.android.xr.utils.SafeNotifyContext
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
            java.lang.String r7 = "callee"
            r10 = 0
            r15 = 640(0x280, float:8.97E-43)
            r12 = r10
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            X.05e2 r0 = r2.LIZJ()
            if (r0 == 0) goto L55
            boolean r1 = r0.LIZ()
            if (r1 != 0) goto L58
        L55:
            r13.invoke()
        L58:
            return r1
        L59:
            r13.invoke()
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.xr.utils.SafeNotifyHelper.LJ(com.bytedance.android.xr.group.room.XrRoomInfo, java.lang.String, java.lang.String, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0):boolean");
    }

    public static void LJFF(int i, String chatType, String mediaType, List uids, Function0 recall, Function0 downgrade) {
        Map<String, String> mapLIZ;
        String str;
        C404100Fm9 c404100Fm9;
        Map<String, C1820150xMA> mapLIZIZ;
        C1820150xMA c1820150xMA;
        RoomRole roomRole;
        C2387131IQa c2387131IQaLIZIZ;
        C1442705e2 c1442705e2LIZJ;
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        Intrinsics.checkNotNullParameter(mediaType, "mediaType");
        Intrinsics.checkNotNullParameter(uids, "uids");
        Intrinsics.checkNotNullParameter(recall, "recall");
        Intrinsics.checkNotNullParameter(downgrade, "downgrade");
        if (XrSafeNotifyABExperiment.LIZ()) {
            Lazy lazy = XrSafeNotifyConfigSettings.LIZIZ;
            C404100Fm9 c404100Fm92 = (C404100Fm9) lazy.getValue();
            if (c404100Fm92 == null || (mapLIZ = c404100Fm92.LIZ()) == null || (str = mapLIZ.get(String.valueOf(i))) == null || (c404100Fm9 = (C404100Fm9) lazy.getValue()) == null || (mapLIZIZ = c404100Fm9.LIZIZ()) == null || (c1820150xMA = mapLIZIZ.get(str)) == null || (c2387131IQaLIZIZ = LIZIZ((roomRole = RoomRole.CALLER), c1820150xMA)) == null || (c1442705e2LIZJ = new SafeNotifyContext(uids, roomRole, chatType, mediaType, "caller", c2387131IQaLIZIZ, str, Integer.valueOf(i), null, recall, null, null, 3328).LIZJ()) == null || !c1442705e2LIZJ.LIZ()) {
                downgrade.invoke();
                return;
            }
            return;
        }
        downgrade.invoke();
    }
}
