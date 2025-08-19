package com.ss.android.ugc.aweme.xiaoyi;

import Y.AConsumerS127S0100000_40;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.keva.Keva;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS338S0000000_40;
import kotlin.jvm.internal.AFLambdaS398S0000000_40;

/* loaded from: classes36.dex */
public final class DonationCenterForServer {
    public static final DonationCenterForServer LIZ = new DonationCenterForServer();
    public static final Map<String, FeatureType> LIZIZ;
    public static final Map<String, String> LIZJ;
    public static final String LIZLLL;
    public static final String LJ;
    public static final String LJFF;
    public static final String LJI;
    public static final Lazy LJII;
    public static long LJIIIIZZ;

    public static Keva LIZIZ() {
        return (Keva) LJII.getValue();
    }

    static {
        FeatureType featureType = FeatureType.FREQUENT_BROWSE;
        FeatureType featureType2 = FeatureType.NEW_MESSAGE;
        FeatureType featureType3 = FeatureType.VIDEO_RECOMMEND;
        LIZIZ = MapsKt__MapsKt.mapOf(TuplesKt.to("oftenWatchUser", featureType), TuplesKt.to("unreadMessage", featureType2), TuplesKt.to("dailyRecommend", featureType3));
        LIZJ = MapsKt__MapsKt.mapOf(TuplesKt.to(featureType.getTypeKey(), "oftenWatchUser"), TuplesKt.to(featureType2.getTypeKey(), "unreadMessage"), TuplesKt.to(featureType3.getTypeKey(), "dailyRecommend"));
        LIZLLL = "ug_donation_expired_time_repo";
        LJ = "donation_center_for_server_last_donation_time";
        LJFF = "donation_center_min_next_show_time";
        LJI = "donation_request_server_interval_time";
        LJII = LazyKt__LazyJVMKt.lazy(AFLambdaS338S0000000_40.get$arr$(916));
        LJIIIIZZ = -1L;
        AppMonitor.INSTANCE.getAppEnterBackgroundOb().subscribe(new AConsumerS127S0100000_40((Function1) AFLambdaS398S0000000_40.get$arr$(131), 79));
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x009b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZJ(java.util.concurrent.CopyOnWriteArrayList<X.C0LTI> r14, X.InterfaceC463880I0x r15, kotlinx.coroutines.CoroutineScope r16, kotlin.coroutines.Continuation<? super kotlin.Pair<? extends java.util.HashMap<java.lang.String, java.lang.String>, java.lang.Boolean>> r17) {
        /*
            r13 = this;
            r3 = r17
            boolean r0 = r3 instanceof com.ss.android.ugc.aweme.xiaoyi.DonationCenterForServer$getRequestParams$1
            if (r0 == 0) goto L9b
            r6 = r3
            com.ss.android.ugc.aweme.xiaoyi.DonationCenterForServer$getRequestParams$1 r6 = (com.ss.android.ugc.aweme.xiaoyi.DonationCenterForServer$getRequestParams$1) r6
            int r2 = r6.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L9b
            int r2 = r2 - r1
            r6.label = r2
        L14:
            java.lang.Object r5 = r6.result
            java.lang.Object r4 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r6.label
            r3 = 1
            if (r0 == 0) goto L6e
            if (r0 != r3) goto La2
            java.lang.Object r2 = r6.L$3
            kotlin.jvm.internal.Ref$BooleanRef r2 = (kotlin.jvm.internal.Ref.BooleanRef) r2
            java.lang.Object r1 = r6.L$2
            java.lang.Object r15 = r6.L$1
            X.0I0x r15 = (X.InterfaceC463880I0x) r15
            kotlin.ResultKt.throwOnFailure(r5)
        L2e:
            java.lang.String r7 = com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.toJSONString(r1)
            long r5 = com.ss.android.ugc.aweme.xiaoyi.DonationCenterForServer.LJIIIIZZ
            r3 = 0
            int r0 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r0 >= 0) goto L40
            X.0imc r0 = X.C997103oM.LIZ
            long r0 = r0.LJIIIIZZ
            com.ss.android.ugc.aweme.xiaoyi.DonationCenterForServer.LJIIIIZZ = r0
        L40:
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.lang.String r0 = "client_feature_info"
            r3.put(r0, r7)
            com.bytedance.user.engagement.service.model.DonationTiming r0 = r15.LIZ()
            java.lang.String r1 = r0.getValue()
            java.lang.String r0 = "donation_timing"
            r3.put(r0, r1)
            long r0 = com.ss.android.ugc.aweme.xiaoyi.DonationCenterForServer.LJIIIIZZ
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "last_launch_timestamp"
            r3.put(r0, r1)
            kotlin.Pair r1 = new kotlin.Pair
            boolean r0 = r2.element
            java.lang.Boolean r0 = kotlin.coroutines.jvm.internal.Boxing.boxBoolean(r0)
            r1.<init>(r3, r0)
            return r1
        L6e:
            kotlin.ResultKt.throwOnFailure(r5)
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            kotlin.jvm.internal.Ref$BooleanRef r2 = new kotlin.jvm.internal.Ref$BooleanRef
            r2.<init>()
            r8 = 0
            com.ss.android.ugc.aweme.xiaoyi.DonationCenterForServer$getRequestParams$job$1 r10 = new com.ss.android.ugc.aweme.xiaoyi.DonationCenterForServer$getRequestParams$job$1
            r10.<init>(r14, r1, r2, r8)
            r11 = 3
            r7 = r16
            r9 = r8
            r12 = r8
            kotlinx.coroutines.Job r0 = kotlinx.coroutines.BuildersKt.launch$default(r7, r8, r9, r10, r11, r12)
            r6.L$0 = r13
            r6.L$1 = r15
            r6.L$2 = r1
            r6.L$3 = r2
            r6.label = r3
            java.lang.Object r0 = r0.join(r6)
            if (r0 != r4) goto L2e
            return r4
        L9b:
            com.ss.android.ugc.aweme.xiaoyi.DonationCenterForServer$getRequestParams$1 r6 = new com.ss.android.ugc.aweme.xiaoyi.DonationCenterForServer$getRequestParams$1
            r6.<init>(r13, r3)
            goto L14
        La2:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xiaoyi.DonationCenterForServer.LIZJ(java.util.concurrent.CopyOnWriteArrayList, X.0I0x, kotlinx.coroutines.CoroutineScope, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x003b  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0198  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LIZ(java.util.concurrent.CopyOnWriteArrayList r32, X.InterfaceC463880I0x r33, java.util.HashMap r34, boolean r35, X.InterfaceC20029413Ij r36, boolean r37) {
        /*
            Method dump skipped, instructions count: 537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.xiaoyi.DonationCenterForServer.LIZ(java.util.concurrent.CopyOnWriteArrayList, X.0I0x, java.util.HashMap, boolean, X.13Ij, boolean):boolean");
    }
}
