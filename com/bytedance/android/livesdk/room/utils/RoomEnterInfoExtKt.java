package com.bytedance.android.livesdk.room.utils;

/* loaded from: classes16.dex */
public final class RoomEnterInfoExtKt {
    /* JADX WARN: Removed duplicated region for block: B:17:0x0044  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String makeEnterRoomSource(com.bytedance.android.livesdk.chatroom.room.RoomEnterInfo r7) {
        /*
            java.lang.String r0 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = r7.getEnterMerge()
            r6 = 0
            if (r0 == 0) goto Lc9
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 != 0) goto Lc9
            r0 = 0
        L13:
            r4 = 45
            if (r0 != 0) goto L71
            java.lang.String r0 = r7.getEnterMethod()
            if (r0 == 0) goto L6c
            boolean r0 = kotlin.text.StringsKt.isBlank(r0)
            if (r0 != 0) goto L6c
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r7.getEnterMerge()
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = r7.getEnterMethod()
            r1.append(r0)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
        L3c:
            if (r3 == 0) goto L45
        L3e:
            int r0 = r3.length()
            if (r0 <= 0) goto L45
            r6 = 1
        L45:
            java.lang.String r2 = "null-null"
            if (r6 == 0) goto L57
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r2)
            if (r0 != 0) goto L57
            java.lang.String r0 = "-"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r0)
            if (r0 == 0) goto Ldf
        L57:
            java.lang.String r1 = r7.LJIJ
            java.lang.String r0 = "ad_union"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Lcc
            java.lang.String r1 = r7.LJIJ
            java.lang.String r0 = "ad_link_search"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto Lcc
            return r2
        L6c:
            java.lang.String r3 = r7.getEnterMerge()
            goto L3c
        L71:
            java.lang.Class<X.0Aj3> r1 = X.C274780Aj3.class
            com.bytedance.android.livesdk.log.MiddlewareLiveLogger r0 = com.bytedance.android.livesdk.log.MiddlewareLiveLogger.inst()
            com.bytedance.android.livesdk.log.filter.ILiveLogFilter r5 = r0.getFilter(r1)
            boolean r0 = r5 instanceof com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter
            java.lang.String r3 = ""
            if (r0 == 0) goto L3e
            java.util.Map r1 = r5.getMap()
            java.lang.String r0 = "enter_from"
            java.lang.Object r2 = r1.get(r0)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 != 0) goto L90
            r2 = r3
        L90:
            java.util.Map r1 = r5.getMap()
            java.lang.String r0 = "source"
            java.lang.Object r0 = r1.get(r0)
            java.lang.String r0 = (java.lang.String) r0
            if (r0 == 0) goto L9f
            r3 = r0
        L9f:
            java.util.Map r1 = r5.getMap()
            com.bytedance.android.livesdk.log.LogValueMapUtil.dataMapping(r2, r3, r1)
            java.lang.String r0 = "enter_from_merge"
            java.lang.Object r2 = r1.get(r0)
            java.lang.String r2 = (java.lang.String) r2
            java.lang.String r0 = "enter_method"
            java.lang.Object r1 = r1.get(r0)
            java.lang.String r1 = (java.lang.String) r1
            java.lang.StringBuilder r0 = com.bytedance.memoryx.StringBuilderCache.get()
            r0.append(r2)
            r0.append(r4)
            r0.append(r1)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r0)
            goto L3c
        Lc9:
            r0 = 1
            goto L13
        Lcc:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r7.LJIJ
            r1.append(r0)
            java.lang.String r0 = "-h5"
            r1.append(r0)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            return r3
        Ldf:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.room.utils.RoomEnterInfoExtKt.makeEnterRoomSource(com.bytedance.android.livesdk.chatroom.room.RoomEnterInfo):java.lang.String");
    }
}
