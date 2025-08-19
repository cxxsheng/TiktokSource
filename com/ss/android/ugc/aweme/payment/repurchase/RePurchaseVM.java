package com.ss.android.ugc.aweme.payment.repurchase;

import X.AnonymousClass0994;
import X.AnonymousClass0995;
import X.AnonymousClass0997;
import X.AnonymousClass0998;
import X.C099A;
import X.C1692780u2j;
import X.C1694410u5M;
import X.C1697760uAl;
import X.C778220UXx;
import X.C815260Vrl;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.arch.widgets.base.NextLiveData;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.payment.repurchase.model.EntertainmentOrderBuyResponse;
import com.ss.android.ugc.aweme.payment.trackevent.FeedPaymentTrackUtil;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.SeriesStructV2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes45.dex */
public final class RePurchaseVM extends QViewModel {
    public boolean g;
    public final Map<String, AnonymousClass0998> a = new LinkedHashMap();
    public final NextLiveData<Pair<String, AnonymousClass0998>> b = new NextLiveData<>();
    public final NextLiveData<Integer> c = new NextLiveData<>();
    public final NextLiveData<AnonymousClass0997> d = new NextLiveData<>();
    public final NextLiveData<C1694410u5M> e = new NextLiveData<>();
    public final NextLiveData<Pair<Integer, EntertainmentOrderBuyResponse>> f = new NextLiveData<>();
    public final NextLiveData<C778220UXx> h = new NextLiveData<>();
    public final NextLiveData<String> i = new NextLiveData<>();
    public final NextLiveData<C815260Vrl> j = new NextLiveData<>();
    public final Map<String, Boolean> k = new LinkedHashMap();

    public RePurchaseVM() {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "RePurchaseVM_<init>_mainHandler");
    }

    public final void Zk1(Aweme aweme, boolean z) {
        String str;
        if (aweme == null) {
            return;
        }
        C1697760uAl c1697760uAl = C1697760uAl.LIZIZ;
        String str2 = null;
        if (c1697760uAl.LJIIL(aweme) && !c1697760uAl.LJIILLIIL(aweme)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("start getRepurchaseInfo for [");
            SeriesStructV2 seriesStructV2 = aweme.seriesInfo;
            if (seriesStructV2 != null) {
                str = seriesStructV2.seriesName;
            } else {
                str = null;
            }
            sb.append(str);
            sb.append("](");
            sb.append(aweme.getAid());
            sb.append(") isFirst=");
            sb.append(z);
            ALog.i("RePurchaseVM", StringBuilderCache.release(sb));
            EntertainmentProductStruct entertainmentProductStruct = aweme.entertainmentProductInfo;
            if (entertainmentProductStruct != null) {
                str2 = entertainmentProductStruct.productIdStr;
            }
            int seriesCurrentEpisode = (int) aweme.getSeriesCurrentEpisode();
            String seriesId = aweme.getSeriesId();
            String aid = aweme.getAid();
            if (aid == null) {
                aid = "";
            }
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new RePurchaseVM$getRepurchaseInfo$1(str2, seriesCurrentEpisode, z, seriesId, aid, this, aweme, null), 3, null);
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("getRepurchaseInfo for [");
        SeriesStructV2 seriesStructV22 = aweme.seriesInfo;
        if (seriesStructV22 != null) {
            str2 = seriesStructV22.seriesName;
        }
        sb2.append(str2);
        sb2.append("](");
        sb2.append(aweme.getAid());
        sb2.append("), is not chargeContent or Paid, skip");
        ALog.i("RePurchaseVM", StringBuilderCache.release(sb2));
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005c A[PHI: r5
      0x005c: PHI (r5v2 java.lang.String) = (r5v0 java.lang.String), (r5v3 java.lang.String) binds: [B:23:0x005a, B:21:0x0057] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Yk1(com.ss.android.ugc.aweme.feed.model.Aweme r18, com.ss.android.ugc.aweme.payment.request.ApplyCouponScene r19, java.lang.String r20) {
        /*
            r17 = this;
            r3 = r20
            java.lang.String r0 = "scene"
            r7 = r19
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "start fetchPopupCouponData for ["
            r2.append(r0)
            r1 = 0
            r9 = r18
            if (r9 == 0) goto L81
            com.ss.ugc.aweme.SeriesStructV2 r0 = r9.seriesInfo
            if (r0 == 0) goto L81
            java.lang.String r0 = r0.seriesName
        L1d:
            r2.append(r0)
            java.lang.String r0 = "]("
            r2.append(r0)
            if (r9 == 0) goto L2b
            java.lang.String r1 = r9.getAid()
        L2b:
            r2.append(r1)
            java.lang.String r0 = ") scene:"
            r2.append(r0)
            r2.append(r7)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r2)
            java.lang.String r0 = "RePurchaseVM"
            com.ss.android.agilelogger.ALog.i(r0, r1)
            if (r9 == 0) goto L7d
            com.ss.ugc.aweme.EntertainmentProductStruct r0 = r9.entertainmentProductInfo
            if (r0 == 0) goto L7d
            java.lang.String r0 = r0.productIdStr
            if (r0 == 0) goto L7d
            r3 = r0
        L4a:
            long r0 = r9.getSeriesCurrentEpisode()
            int r4 = (int) r0
        L4f:
            java.lang.String r6 = ""
            if (r9 == 0) goto L59
            java.lang.String r5 = r9.getSeriesId()
            if (r5 != 0) goto L5c
        L59:
            r5 = r6
            if (r9 == 0) goto L63
        L5c:
            java.lang.String r0 = r9.getAid()
            if (r0 == 0) goto L63
            r6 = r0
        L63:
            kotlinx.coroutines.CoroutineDispatcher r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()
            kotlinx.coroutines.CoroutineScope r11 = kotlinx.coroutines.CoroutineScopeKt.CoroutineScope(r0)
            r10 = 0
            com.ss.android.ugc.aweme.payment.repurchase.RePurchaseVM$fetchPopupCouponData$1 r2 = new com.ss.android.ugc.aweme.payment.repurchase.RePurchaseVM$fetchPopupCouponData$1
            r8 = r17
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10)
            r15 = 3
            r12 = r10
            r13 = r10
            r14 = r2
            r16 = r10
            kotlinx.coroutines.BuildersKt.launch$default(r11, r12, r13, r14, r15, r16)
            return
        L7d:
            if (r9 != 0) goto L4a
            r4 = 0
            goto L4f
        L81:
            r0 = r1
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.repurchase.RePurchaseVM.Yk1(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.payment.request.ApplyCouponScene, java.lang.String):void");
    }

    public final void bl1(Aweme aweme, int i, Function1 onFailed) {
        Integer num;
        long j;
        long j2;
        long j3;
        ArrayList arrayList;
        Intrinsics.checkNotNullParameter(onFailed, "onFailed");
        ALog.i("RePurchaseVM", "start request orderBuyPanel");
        if (aweme == null) {
            ALog.e("RePurchaseVM", "orderBuyPanel aweme null");
            onFailed.invoke("请求aweme为空");
            return;
        }
        AnonymousClass0998 anonymousClass0998 = (AnonymousClass0998) ((LinkedHashMap) this.a).get(aweme.getAid());
        if (anonymousClass0998 == null) {
            ALog.e("RePurchaseVM", "orderBuyPanel repurchaseInfo null");
            onFailed.invoke("获取短剧复购信息失败");
            return;
        }
        List<C099A> list = anonymousClass0998.LIZIZ;
        AnonymousClass0994 anonymousClass0994 = new AnonymousClass0994();
        C1692780u2j c1692780u2j = anonymousClass0998.LIZLLL;
        if (c1692780u2j != null) {
            num = c1692780u2j.LIZ;
        } else {
            num = null;
        }
        anonymousClass0994.LIZ = num;
        if (c1692780u2j != null) {
            j = c1692780u2j.LIZIZ;
        } else {
            j = 0;
        }
        anonymousClass0994.LIZIZ = j;
        if (c1692780u2j != null) {
            j2 = c1692780u2j.LIZJ;
        } else {
            j2 = 0;
        }
        anonymousClass0994.LIZJ = j2;
        if (c1692780u2j != null) {
            j3 = c1692780u2j.LIZLLL;
        } else {
            j3 = 0;
        }
        anonymousClass0994.LIZLLL = j3;
        List<AnonymousClass0995> list2 = anonymousClass0998.LIZJ;
        if (list2 != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                String str = ((AnonymousClass0995) it.next()).LIZIZ;
                if (str == null) {
                    str = "";
                }
                arrayList.add(str);
            }
        } else {
            arrayList = null;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new RePurchaseVM$orderBuyPanel$2(list, anonymousClass0994, arrayList, FormatExtensionKtKt.toJSONString(FeedPaymentTrackUtil.Companion.LJIILL(aweme, null)), anonymousClass0998, this, aweme, i, 3, onFailed, null), 3, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0146 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0147  */
    /* JADX WARN: Type inference failed for: r0v9, types: [T, java.lang.String] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object al1(com.ss.android.ugc.aweme.feed.model.Aweme r26, java.lang.Object r27, kotlinx.coroutines.flow.Flow<kotlin.Result<com.ss.android.ugc.aweme.payment.repurchase.model.EntertainmentOrderBuyResponse>> r28, int r29, int r30, long r31, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r33, kotlin.coroutines.Continuation<? super kotlin.Unit> r34) {
        /*
            Method dump skipped, instructions count: 348
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.repurchase.RePurchaseVM.al1(com.ss.android.ugc.aweme.feed.model.Aweme, java.lang.Object, kotlinx.coroutines.flow.Flow, int, int, long, kotlin.jvm.functions.Function1, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
