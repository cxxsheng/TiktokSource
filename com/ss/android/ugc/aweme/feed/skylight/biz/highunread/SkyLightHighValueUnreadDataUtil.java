package com.ss.android.ugc.aweme.feed.skylight.biz.highunread;

import X.C202391141a;
import X.C202410141t;
import X.C967480bAt;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;

/* loaded from: classes36.dex */
public final class SkyLightHighValueUnreadDataUtil {
    public static final List<C967480bAt> LIZ;
    public static C967480bAt LIZIZ;

    static {
        ArrayList arrayList = new ArrayList();
        LIZ = arrayList;
        C202391141a c202391141a = C202410141t.LIZJ;
        if (c202391141a != null) {
            int[] iArrLIZJ = c202391141a.LIZJ();
            if (iArrLIZJ != null) {
                C967480bAt c967480bAt = new C967480bAt((Integer) null, (Boolean) null, Boolean.TRUE, (List) null, 24);
                c967480bAt.LIZ(iArrLIZJ);
                arrayList.add(c967480bAt);
            }
            int[] iArrLIZIZ = c202391141a.LIZIZ();
            if (iArrLIZIZ != null) {
                C967480bAt c967480bAt2 = new C967480bAt((Integer) null, Boolean.TRUE, (Boolean) null, (List) null, 24);
                c967480bAt2.LIZ(iArrLIZIZ);
                arrayList.add(c967480bAt2);
            }
            int[] iArrLIZ = c202391141a.LIZ();
            if (iArrLIZ != null) {
                C967480bAt c967480bAt3 = new C967480bAt((Integer) null, (Boolean) null, (Boolean) null, (List) null, 24);
                c967480bAt3.LIZ(iArrLIZ);
                arrayList.add(c967480bAt3);
                return;
            }
            return;
        }
        Boolean bool = Boolean.TRUE;
        Boolean bool2 = Boolean.FALSE;
        arrayList.addAll(CollectionsKt__CollectionsKt.listOf((Object[]) new C967480bAt[]{new C967480bAt((Integer) 1, (Boolean) null, bool, (List<Integer>) CollectionsKt__CollectionsKt.emptyList(), (Function1<? super Integer, ? extends List<Integer>>) AFLambdaS353S0000000_1.get$arr$(278)), new C967480bAt((Integer) 1, bool, bool2, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{5, 6}), 16), new C967480bAt((Integer) 1, bool2, bool2, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2, 3, 5}), 16), new C967480bAt((Integer) 2, (Boolean) null, bool, (List<Integer>) CollectionsKt__CollectionsKt.emptyList(), (Function1<? super Integer, ? extends List<Integer>>) AFLambdaS353S0000000_1.get$arr$(279)), new C967480bAt((Integer) 2, bool, bool2, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2, 5}), 16), new C967480bAt((Integer) 2, bool2, bool2, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{2, 3, 5}), 16), new C967480bAt((Integer) null, (Boolean) null, (Boolean) null, CollectionsKt__CollectionsKt.emptyList(), 16)}));
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x007f A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0013 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZ(java.util.List r7) {
        /*
            java.lang.String r0 = "roomList"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            boolean r0 = X.C202410141t.LIZ
            if (r0 != 0) goto La
            return r7
        La:
            java.util.LinkedHashSet r6 = new java.util.LinkedHashSet
            r6.<init>()
            java.util.Iterator r3 = r7.iterator()
        L13:
            boolean r0 = r3.hasNext()
            r2 = 1
            if (r0 == 0) goto L8e
            java.lang.Object r1 = r3.next()
            X.141Y r1 = (X.C141Y) r1
            int r0 = r1.LIZ
            if (r0 == r2) goto L54
            boolean r0 = r1.LIZ()
            if (r0 != 0) goto L54
            boolean r0 = r1.LIZIZ()
            if (r0 == 0) goto L13
            com.ss.android.ugc.aweme.live.feedpage.SkylightUnreadResp r0 = r1.LIZJ
            if (r0 == 0) goto L13
            java.util.List r0 = r0.getUserList()
            if (r0 == 0) goto L13
            java.util.Iterator r1 = r0.iterator()
        L3e:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto L13
            java.lang.Object r0 = r1.next()
            com.ss.android.ugc.aweme.profile.model.User r0 = (com.ss.android.ugc.aweme.profile.model.User) r0
            java.lang.String r0 = r0.getUid()
            if (r0 == 0) goto L3e
            r6.add(r0)
            goto L3e
        L54:
            X.0aS9 r2 = r1.LIZIZ
            if (r2 == 0) goto L13
            int r1 = r2.LJ()
            r0 = 2
            if (r1 == r0) goto L83
            int r1 = r2.LJ()
            r0 = 7
            if (r1 == r0) goto L83
            int r1 = r2.LJ()
            r0 = 5
            if (r1 == r0) goto L83
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = r2.LIZJ()
            if (r0 == 0) goto L13
            com.bytedance.android.live.base.model.user.User r0 = r0.getOwner()
            if (r0 == 0) goto L13
            java.lang.String r0 = r0.getIdString()
        L7d:
            if (r0 == 0) goto L13
            r6.add(r0)
            goto L13
        L83:
            com.bytedance.android.live.base.model.user.User r0 = r2.LIZLLL()
            if (r0 == 0) goto L13
            java.lang.String r0 = r0.getIdString()
            goto L7d
        L8e:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            java.util.Iterator r4 = r7.iterator()
        L97:
            boolean r0 = r4.hasNext()
            if (r0 == 0) goto Lc5
            java.lang.Object r3 = r4.next()
            r2 = r3
            X.141Y r2 = (X.C141Y) r2
            int r1 = r2.LIZ
            r0 = 15
            if (r1 != r0) goto Lc1
            X.141e r0 = r2.LIZLLL
            if (r0 == 0) goto Lb8
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.LIZ
            if (r0 == 0) goto Lb8
            java.lang.String r0 = r0.getUid()
            if (r0 != 0) goto Lba
        Lb8:
            java.lang.String r0 = ""
        Lba:
            boolean r0 = r6.contains(r0)
            if (r0 == 0) goto Lc1
            goto L97
        Lc1:
            r5.add(r3)
            goto L97
        Lc5:
            java.util.List r0 = kotlin.collections.CollectionsKt.toMutableList(r5)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.skylight.biz.highunread.SkyLightHighValueUnreadDataUtil.LIZ(java.util.List):java.util.List");
    }
}
