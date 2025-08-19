package com.ss.android.ugc.aweme.payment.autounlock;

import X.AnonymousClass0999;
import X.C094Z;
import X.C099I;
import X.C0UI2;
import X.C1694280u59;
import X.C1694300u5B;
import X.C1694610u5g;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.dux.common.live_data.NextLiveData;
import com.bytedance.frameworks.baselib.network.http.util.LRUCache;
import com.bytedance.ies.safemode.SmartProtected.utils.gson.JsonObjectExtensionKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.payment.settings.IAPAutoUnlockSetting;
import com.ss.android.ugc.aweme.utils.ConcurrentHashSet;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import kotlin.Lazy;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;

/* loaded from: classes28.dex */
public final class IAPAutoUnlockViewModel extends QViewModel {
    public static final /* synthetic */ int i = 0;
    public String a;
    public Long b;
    public final ConcurrentHashSet<String> c = new ConcurrentHashSet<>();
    public final ConcurrentHashSet<String> d = new ConcurrentHashSet<>();
    public final LRUCache<String, AnonymousClass0999> e = new LRUCache<>(5);
    public final NextLiveData<C1694300u5B> f = new NextLiveData<>();
    public final NextLiveData<String> g = new NextLiveData<>();
    public final NextLiveData<String> h = new NextLiveData<>();

    public final boolean Yk1(Aweme aweme) {
        String seriesId;
        if (aweme != null) {
            seriesId = aweme.getSeriesId();
        } else {
            seriesId = null;
        }
        if (TextUtils.isEmpty(seriesId)) {
            return false;
        }
        Lazy lazy = IAPAutoUnlockSetting.LIZIZ;
        if ((!((C1694280u59) lazy.getValue()).LIZ() || !this.c.contains(seriesId)) && !((C1694280u59) lazy.getValue()).LIZIZ()) {
            return false;
        }
        return true;
    }

    public final void dl1(String str, IAPAutoUnlockStatus status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (TextUtils.isEmpty(str)) {
            ALog.i("AutoUnlockVM", "setAutoUnlockOpen seriesId is empty");
            return;
        }
        if (str != null) {
            int i2 = C0UI2.LIZ[status.ordinal()];
            if (i2 != 1) {
                if (i2 == 2) {
                    this.c.remove(str);
                    return;
                }
                throw new NoWhenBranchMatchedException();
            }
            this.c.add(str);
        }
    }

    public final void cl1(Aweme aweme, VideoItemParams videoItemParams) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        ConcurrentHashSet<String> concurrentHashSet = this.d;
        String aid = aweme.getAid();
        String str = "";
        if (aid == null) {
            aid = "";
        }
        if (concurrentHashSet.contains(aid)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getBuyPanelInfo for ");
            sb.append(C099I.LIZ(aweme));
            sb.append(", is requesting, skip");
            ALog.i("AutoUnlockVM", StringBuilderCache.release(sb));
            return;
        }
        ConcurrentHashSet<String> concurrentHashSet2 = this.d;
        String aid2 = aweme.getAid();
        if (aid2 == null) {
            aid2 = "";
        }
        concurrentHashSet2.add(aid2);
        LRUCache<String, AnonymousClass0999> lRUCache = this.e;
        String aid3 = aweme.getAid();
        if (aid3 != null) {
            str = aid3;
        }
        lRUCache.LIZLLL(str);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("start getBuyPanelInfo for ");
        sb2.append(C099I.LIZ(aweme));
        ALog.i("AutoUnlockVM", StringBuilderCache.release(sb2));
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new IAPAutoUnlockViewModel$requestOrderBuyPanelInfo$1(aweme, this, videoItemParams, null), 3, null);
    }

    public final void bl1(Aweme aweme, VideoItemParams videoItemParams, String containerId) {
        int iIntValue;
        int iIntValue2;
        Integer numLJII;
        Integer numLJII2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(containerId, "containerId");
        if (!Yk1(aweme)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("orderBuy for ");
            sb.append(C099I.LIZ(aweme));
            sb.append(", not unlock automatically, skip");
            ALog.i("AutoUnlockVM", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("start orderBuy for ");
        sb2.append(C099I.LIZ(aweme));
        ALog.i("AutoUnlockVM", StringBuilderCache.release(sb2));
        LRUCache<String, AnonymousClass0999> lRUCache = this.e;
        String aid = aweme.getAid();
        if (aid == null) {
            aid = "";
        }
        AnonymousClass0999 anonymousClass0999LIZIZ = lRUCache.LIZIZ(aid);
        if (anonymousClass0999LIZIZ == null) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("orderBuy for ");
            sb3.append(C099I.LIZ(aweme));
            sb3.append(", orderBuyPanelInfo is null, open ent_bill_page");
            ALog.e("AutoUnlockVM", StringBuilderCache.release(sb3));
            return;
        }
        JsonObject jsonObject = anonymousClass0999LIZIZ.LIZIZ;
        if (jsonObject != null && (numLJII2 = JsonObjectExtensionKt.LJII(jsonObject, "recharge_card_amount")) != null) {
            iIntValue = numLJII2.intValue();
        } else {
            iIntValue = -1;
        }
        JsonObject jsonObject2 = anonymousClass0999LIZIZ.LIZIZ;
        if (jsonObject2 != null && (numLJII = JsonObjectExtensionKt.LJII(jsonObject2, "pay_amount")) != null) {
            iIntValue2 = numLJII.intValue();
        } else {
            iIntValue2 = 0;
        }
        if (iIntValue2 > iIntValue) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("orderBuy for ");
            sb4.append(C099I.LIZ(aweme));
            sb4.append(", playlet balance is not enough, open ent_bill_page");
            ALog.e("AutoUnlockVM", StringBuilderCache.release(sb4));
            dl1(aweme.getSeriesId(), IAPAutoUnlockStatus.CLOSE);
            C094Z.LJFF(this.g, containerId);
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new IAPAutoUnlockViewModel$requestOrderBuy$1(anonymousClass0999LIZIZ, FormatExtensionKtKt.toJSONString(C1694610u5g.LIZIZ.LJIILL(aweme)), this, aweme, videoItemParams, containerId, null), 3, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01b9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object Zk1(com.ss.android.ugc.aweme.feed.model.Aweme r28, com.ss.android.ugc.aweme.feed.model.VideoItemParams r29, java.lang.Object r30, kotlinx.coroutines.flow.Flow<kotlin.Result<com.ss.android.ugc.aweme.payment.autounlock.model.IAPAutoUnlockOrderBuyPanelResponse>> r31, int r32, long r33, kotlin.coroutines.Continuation<? super kotlin.Unit> r35) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.autounlock.IAPAutoUnlockViewModel.Zk1(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.model.VideoItemParams, java.lang.Object, kotlinx.coroutines.flow.Flow, int, long, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0178  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object al1(com.ss.android.ugc.aweme.feed.model.Aweme r26, com.ss.android.ugc.aweme.feed.model.VideoItemParams r27, java.lang.Object r28, kotlinx.coroutines.flow.Flow<kotlin.Result<com.ss.android.ugc.aweme.payment.autounlock.model.IAPAutoUnlockOrderBuyResponse>> r29, java.lang.String r30, int r31, long r32, kotlin.coroutines.Continuation<? super kotlin.Unit> r34) {
        /*
            Method dump skipped, instructions count: 391
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.payment.autounlock.IAPAutoUnlockViewModel.al1(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.model.VideoItemParams, java.lang.Object, kotlinx.coroutines.flow.Flow, java.lang.String, int, long, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
