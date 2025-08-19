package com.ss.android.ugc.aweme.projectscreen_impl.exp;

import X.C1693080u3D;
import X.C1693090u3E;
import Y.AConsumerS135S0100000_48;
import android.util.LruCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoControl;
import com.ss.android.ugc.aweme.projectscreen_impl.net.CastApi;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS346S0000000_48;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class CastSettingHelper {
    public static final LruCache<String, String> LIZ = new LruCache<>(20);
    public static final LruCache<String, Boolean> LIZIZ;
    public static final List<String> LIZJ;
    public static final Lazy LIZLLL;
    public static final Lazy LJ;
    public static final Lazy LJFF;

    static {
        new LruCache(20);
        LIZIZ = new LruCache<>(100);
        LIZJ = new ArrayList();
        LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(539));
        LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(537));
        LJFF = LazyKt__LazyJVMKt.lazy(AFLambdaS346S0000000_48.get$arr$(538));
    }

    public static boolean LJ(Integer num) {
        if (CollectionsKt___CollectionsKt.contains((List) LJFF.getValue(), num)) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(Aweme aweme) {
        String aid;
        Boolean bool;
        Boolean bool2 = null;
        if (aweme != null) {
            aid = aweme.getAid();
        } else {
            aid = null;
        }
        boolean z = false;
        if (aid == null) {
            return false;
        }
        if (!aweme.isNotFreeSeriesAweme() && !aweme.isNorFreeAweme()) {
            if (C1693080u3D.LJIILIIL(aweme) && !C1693090u3E.LJIJI(aweme)) {
                return false;
            }
            VideoControl videoControl = aweme.getVideoControl();
            if (videoControl != null) {
                bool2 = videoControl.allowProjectScreen;
            }
            z = true;
            if (bool2 != null) {
                VideoControl videoControl2 = aweme.getVideoControl();
                if (videoControl2 == null || (bool = videoControl2.allowProjectScreen) == null) {
                    return true;
                }
                return bool.booleanValue();
            }
            LruCache<String, Boolean> lruCache = LIZIZ;
            if (lruCache.get(aid) != null) {
                Boolean bool3 = lruCache.get(aid);
                Intrinsics.checkNotNullExpressionValue(bool3, "get(...)");
                return bool3.booleanValue();
            }
        }
        return z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(List groupIdList) {
        Intrinsics.checkNotNullParameter(groupIdList, "groupIdList");
        if (groupIdList.isEmpty()) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : groupIdList) {
            if (true ^ ((ArrayList) LIZJ).contains(obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (LIZIZ.get(next) == null) {
                arrayList2.add(next);
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            ((ArrayList) LIZJ).add(it2.next());
        }
        CastApi.LIZ().getCastEnable(FormatExtensionKtKt.toJSONString(arrayList2)).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS135S0100000_48((Function1) AFLambdaS356S0000000_4.get$arr$(531), 87), new AConsumerS135S0100000_48((Function1) AFLambdaS383S0000000_25.get$arr$(507), 87));
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0062  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme r7) {
        /*
            com.ss.android.ugc.aweme.live.IAdSupportService r0 = com.ss.android.ugc.aweme.live.LiveAdSupportService.LJIJ()
            int r0 = r0.LJIIIIZZ(r7)
            r6 = 0
            r5 = 1
            if (r0 != r5) goto Ld
            return r6
        Ld:
            if (r7 == 0) goto L16
            boolean r0 = r7.isSelfSee()
            if (r0 != r5) goto L16
        L15:
            return r6
        L16:
            com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService r0 = com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService.LIZIZ
            boolean r0 = r0.LJFF(r7)
            if (r0 == 0) goto L15
            if (r7 == 0) goto L41
            com.ss.android.ugc.aweme.profile.model.User r0 = r7.getAuthor()
            if (r0 == 0) goto L2d
            boolean r0 = r0.isSecret()
            if (r0 != r5) goto L2d
            return r6
        L2d:
            boolean r0 = r7.isCopyRightLongVideo()
            if (r0 != r5) goto L3c
            boolean r0 = X.C1D7C.LIZ()
            if (r0 == 0) goto L3a
            return r5
        L3a:
            if (r7 == 0) goto L41
        L3c:
            int r4 = r7.getAwemeType()
            goto L43
        L41:
            r4 = -100
        L43:
            kotlin.Lazy r3 = com.ss.android.ugc.aweme.projectscreen_impl.exp.CastSettingHelper.LIZLLL
            java.lang.Object r1 = r3.getValue()
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L58
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            boolean r0 = r1.contains(r0)
            if (r0 != r5) goto L58
            return r5
        L58:
            kotlin.Lazy r2 = com.ss.android.ugc.aweme.projectscreen_impl.exp.CastSettingHelper.LJ
            java.lang.Object r1 = r2.getValue()
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L6d
            java.lang.Integer r0 = java.lang.Integer.valueOf(r4)
            boolean r0 = r1.contains(r0)
            if (r0 != r5) goto L6d
            return r6
        L6d:
            java.lang.Object r0 = r2.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L15
            boolean r0 = r0.isEmpty()
            if (r0 != r5) goto L15
            java.lang.Object r0 = r3.getValue()
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L15
            boolean r0 = r0.isEmpty()
            if (r0 != r5) goto L15
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.projectscreen_impl.exp.CastSettingHelper.LIZJ(com.ss.android.ugc.aweme.feed.model.Aweme):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0048 A[PHI: r7
      0x0048: PHI (r7v3 java.lang.String) = (r7v0 java.lang.String), (r7v4 java.lang.String) binds: [B:25:0x0046, B:23:0x0043] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004e A[PHI: r7
      0x004e: PHI (r7v2 java.lang.String) = (r7v0 java.lang.String), (r7v3 java.lang.String) binds: [B:25:0x0046, B:27:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZIZ(X.C2264901De9 r11) {
        /*
            Method dump skipped, instructions count: 266
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.projectscreen_impl.exp.CastSettingHelper.LIZIZ(X.1De9):java.lang.String");
    }
}
