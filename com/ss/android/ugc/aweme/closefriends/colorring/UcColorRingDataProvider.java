package com.ss.android.ugc.aweme.closefriends.colorring;

import X.C379470EnW;
import X.C381700Er7;
import Y.AFunctionS442S0100000_8;
import com.ss.android.ugc.aweme.usercenter.model.ApiTable;
import io.reactivex.Observable;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS360S0000000_8;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes54.dex */
public final class UcColorRingDataProvider {
    public static final /* synthetic */ int LIZ = 0;

    public static Observable LIZ() {
        Observable<R> map = C381700Er7.LIZIZ.LJJII(ApiTable.ColorRing).map(new AFunctionS442S0100000_8((Function1) AFLambdaS360S0000000_8.get$arr$(173), 1));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Deprecated(message = "验证queryAllAsync()方法没问题后，把这个方法下掉", replaceWith = @ReplaceWith(expression = "queryAllAsync()", imports = {}))
    public static Observable LIZIZ() {
        Observable<R> map = C381700Er7.LIZIZ.LIZJ(ApiTable.ColorRing, C379470EnW.LIZ()).LIZ().map(new AFunctionS442S0100000_8((Function1) AFLambdaS360S0000000_8.get$arr$(174), 1));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:17:0x007b  */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r3v6, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.util.List LIZJ() {
        /*
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "UcColorRingHelper queryAllSync call isTableCacheLoaded = "
            r1.<init>(r0)
            X.0Er7 r4 = X.C381700Er7.LIZIZ
            com.ss.android.ugc.aweme.usercenter.model.ApiTable r3 = com.ss.android.ugc.aweme.usercenter.model.ApiTable.ColorRing
            boolean r0 = r4.LJJIFFI(r3)
            r1.append(r0)
            java.lang.String r1 = r1.toString()
            java.lang.String r0 = "UcColorRingDataProvider"
            com.ss.android.agilelogger.ALog.i(r0, r1)
            int r0 = com.ss.android.common.util.NetworkUtils.getServerTime()
            long r0 = (long) r0
            boolean r2 = r4.LJJIFFI(r3)
            r6 = 0
            if (r2 == 0) goto L54
            X.0EnV r2 = X.C379470EnW.LIZ()
            com.ss.android.ugc.aweme.usercenter.model.UserCenterResponse r2 = r4.LJIILLIIL(r3, r2)
            java.lang.Object r2 = r2.getResult()
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto Le7
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Iterator r4 = r2.iterator()
        L40:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L66
            java.lang.Object r2 = r4.next()
            X.0Enm r2 = (X.C379630Enm) r2
            com.ss.android.ugc.aweme.usercenter.model.ColorRingModel r2 = r2.LJI
            if (r2 == 0) goto L40
            r3.add(r2)
            goto L40
        L54:
            X.0Emk r2 = r4.LJ()
            java.lang.Object r2 = r2.get()
            com.ss.android.ugc.aweme.usercenter.model.UserCenterResponse r2 = (com.ss.android.ugc.aweme.usercenter.model.UserCenterResponse) r2
            java.lang.Object r3 = r2.getResult()
            java.util.List r3 = (java.util.List) r3
            if (r3 == 0) goto Le7
        L66:
            java.util.ArrayList r6 = new java.util.ArrayList
            r2 = 10
            int r2 = kotlin.collections.CollectionsKt.collectionSizeOrDefault(r3, r2)
            r6.<init>(r2)
            java.util.Iterator r14 = r3.iterator()
        L75:
            boolean r2 = r14.hasNext()
            if (r2 == 0) goto Le7
            java.lang.Object r5 = r14.next()
            com.ss.android.ugc.aweme.usercenter.model.ColorRingIdlModel r5 = (com.ss.android.ugc.aweme.usercenter.model.ColorRingIdlModel) r5
            java.util.List r2 = r5.getItems()
            int r10 = r2.size()
            java.util.List r2 = r5.getItems()
            java.util.ArrayList r11 = new java.util.ArrayList
            r11.<init>()
            java.util.Iterator r13 = r2.iterator()
        L96:
            boolean r2 = r13.hasNext()
            if (r2 == 0) goto Lc7
            java.lang.Object r9 = r13.next()
            r12 = r9
            X.0vnS r12 = (X.C1760190vnS) r12
            long r7 = r12.LIZJ()
            r3 = 0
            int r2 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r2 <= 0) goto L96
            long r2 = r12.LIZJ()
            long r7 = r0 - r2
            kotlin.Lazy r2 = com.ss.android.ugc.aweme.closefriends.experiment.MomentColorRingExpireTtlSetting.LIZ
            java.lang.Object r2 = r2.getValue()
            java.lang.Number r2 = (java.lang.Number) r2
            long r3 = r2.longValue()
            int r2 = (r7 > r3 ? 1 : (r7 == r3 ? 0 : -1))
            if (r2 >= 0) goto L96
            r11.add(r9)
            goto L96
        Lc7:
            r5.setItems(r11)
            int r2 = r11.size()
            if (r10 == r2) goto Le3
            java.lang.String r7 = "client_find_expired_color_ring_item"
            java.util.Map r8 = kotlin.collections.MapsKt.emptyMap()
            java.lang.String r9 = "com.ss.android.ugc.aweme.closefriends.colorring.UcColorRingDataProvider"
            java.lang.String r10 = "com.ss.android.ugc.aweme.closefriends.colorring.UcColorRingDataProvider"
            java.lang.String r11 = "queryAllSync"
            java.lang.String r12 = "()Ljava/util/List;"
            java.lang.String r13 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r7, r8, r9, r10, r11, r12, r13)
        Le3:
            r6.add(r5)
            goto L75
        Le7:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.closefriends.colorring.UcColorRingDataProvider.LIZJ():java.util.List");
    }
}
