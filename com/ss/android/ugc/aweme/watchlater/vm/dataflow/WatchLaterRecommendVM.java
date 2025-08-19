package com.ss.android.ugc.aweme.watchlater.vm.dataflow;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.watchlater.network.api.WatchLaterApi;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class WatchLaterRecommendVM extends ViewModel {
    public static final Keva f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_KevaBinderLancet_getRepo("watch_later_rec_repo", 1);
    public boolean a;
    public Boolean b;
    public boolean c;
    public final MutableLiveData<List<Aweme>> d;
    public final WatchLaterApi e;

    public final List<Aweme> Zk1() {
        if (!this.a) {
            return CollectionsKt__CollectionsKt.emptyList();
        }
        List<Aweme> value = this.d.getValue();
        if (value != null) {
            return value;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public WatchLaterRecommendVM() {
        boolean z;
        long j = f.getLong("watch_later_rec_timestamp", 0L);
        if (j > 0 && System.currentTimeMillis() - j <= 86400000) {
            z = false;
        } else {
            z = true;
        }
        this.a = z;
        this.d = new MutableLiveData<>();
        WatchLaterApi.LIZ.getClass();
        this.e = WatchLaterApi.Companion.LIZJ;
    }

    public static Map Yk1() {
        return MapsKt__MapsKt.mapOf(TuplesKt.to("feed_type", ProfileManager.VERSION), TuplesKt.to("count", "8"), TuplesKt.to("max_cursor", "0"), TuplesKt.to("min_cursor", "0"), TuplesKt.to("other_biz", "watch_later"));
    }

    public final void bl1(String aid) {
        Intrinsics.checkNotNullParameter(aid, "aid");
        List mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) Zk1());
        if (mutableList.isEmpty()) {
            return;
        }
        MutableLiveData<List<Aweme>> mutableLiveData = this.d;
        ArrayList arrayList = new ArrayList();
        for (Object obj : mutableList) {
            if (!Intrinsics.areEqual(((Aweme) obj).getAid(), aid)) {
                arrayList.add(obj);
            }
        }
        mutableLiveData.setValue(arrayList);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0028  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x007c A[Catch: Exception -> 0x00a2, TryCatch #0 {Exception -> 0x00a2, blocks: (B:30:0x0071, B:31:0x0074, B:33:0x007c, B:38:0x0090, B:40:0x0094, B:44:0x009d, B:34:0x0081, B:35:0x0084, B:37:0x008c, B:20:0x0047, B:22:0x004b, B:26:0x005a), top: B:49:0x001d }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008c A[Catch: Exception -> 0x00a2, TryCatch #0 {Exception -> 0x00a2, blocks: (B:30:0x0071, B:31:0x0074, B:33:0x007c, B:38:0x0090, B:40:0x0094, B:44:0x009d, B:34:0x0081, B:35:0x0084, B:37:0x008c, B:20:0x0047, B:22:0x004b, B:26:0x005a), top: B:49:0x001d }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object al1(kotlin.coroutines.Continuation<? super java.util.List<? extends com.ss.android.ugc.aweme.feed.model.Aweme>> r9) {
        /*
            r8 = this;
            boolean r0 = r9 instanceof com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterRecommendVM$getRecommendList$1
            if (r0 == 0) goto L28
            r7 = r9
            com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterRecommendVM$getRecommendList$1 r7 = (com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterRecommendVM$getRecommendList$1) r7
            int r2 = r7.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L28
            int r2 = r2 - r1
            r7.label = r2
        L12:
            java.lang.Object r2 = r7.result
            java.lang.Object r6 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r0 = r7.label
            r5 = 0
            r4 = 2
            r3 = 1
            if (r0 == 0) goto L3b
            if (r0 == r3) goto L36
            if (r0 != r4) goto L2e
            java.lang.Object r1 = r7.L$0
            com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterRecommendVM r1 = (com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterRecommendVM) r1
            goto L71
        L28:
            com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterRecommendVM$getRecommendList$1 r7 = new com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterRecommendVM$getRecommendList$1
            r7.<init>(r8, r9)
            goto L12
        L2e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L36:
            java.lang.Object r1 = r7.L$0
            com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterRecommendVM r1 = (com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterRecommendVM) r1
            goto L81
        L3b:
            kotlin.ResultKt.throwOnFailure(r2)
            boolean r0 = r8.c
            if (r0 == 0) goto L47
            java.util.List r0 = r8.Zk1()
            return r0
        L47:
            boolean r0 = X.C1987907jm.LIZIZ     // Catch: java.lang.Exception -> La2
            if (r0 == 0) goto L5a
            com.ss.android.ugc.aweme.watchlater.network.api.WatchLaterApi r0 = r8.e     // Catch: java.lang.Exception -> La2
            r7.L$0 = r8     // Catch: java.lang.Exception -> La2
            r7.label = r3     // Catch: java.lang.Exception -> La2
            java.lang.Object r2 = r0.getWatchLaterRecommend(r7)     // Catch: java.lang.Exception -> La2
            if (r2 != r6) goto L58
            return r6
        L58:
            r1 = r8
            goto L84
        L5a:
            com.ss.android.ugc.aweme.watchlater.network.api.WatchLaterApi r2 = r8.e     // Catch: java.lang.Exception -> La2
            java.util.Map r1 = Yk1()     // Catch: java.lang.Exception -> La2
            java.util.Map r0 = kotlin.collections.MapsKt.emptyMap()     // Catch: java.lang.Exception -> La2
            r7.L$0 = r8     // Catch: java.lang.Exception -> La2
            r7.label = r4     // Catch: java.lang.Exception -> La2
            java.lang.Object r2 = r2.getMediumFeed(r1, r0, r7)     // Catch: java.lang.Exception -> La2
            if (r2 != r6) goto L6f
            return r6
        L6f:
            r1 = r8
            goto L74
        L71:
            kotlin.ResultKt.throwOnFailure(r2)     // Catch: java.lang.Exception -> La2
        L74:
            com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse r2 = (com.ss.android.ugc.aweme.ml.video.channel.network.response.MLViewChannelResponse) r2     // Catch: java.lang.Exception -> La2
            java.util.List r0 = r2.getFeedList()     // Catch: java.lang.Exception -> La2
            if (r0 == 0) goto L90
            java.util.List r5 = kotlin.collections.CollectionsKt.toMutableList(r0)     // Catch: java.lang.Exception -> La2
            goto L90
        L81:
            kotlin.ResultKt.throwOnFailure(r2)     // Catch: java.lang.Exception -> La2
        L84:
            com.ss.android.ugc.aweme.watchlater.network.model.response.WatchLaterRecommendResponse r2 = (com.ss.android.ugc.aweme.watchlater.network.model.response.WatchLaterRecommendResponse) r2     // Catch: java.lang.Exception -> La2
            java.util.List r0 = r2.getItems()     // Catch: java.lang.Exception -> La2
            if (r0 == 0) goto L90
            java.util.List r5 = kotlin.collections.CollectionsKt.toMutableList(r0)     // Catch: java.lang.Exception -> La2
        L90:
            r1.c = r3     // Catch: java.lang.Exception -> La2
            if (r5 == 0) goto L9b
            boolean r0 = r5.isEmpty()     // Catch: java.lang.Exception -> La2
            if (r0 != 0) goto L9b
            r3 = 0
        L9b:
            if (r3 == 0) goto Lb2
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Exception -> La2
            return r5
        La2:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.wat1.vm.dat13.wat7"
            java.lang.String r2 = "grec2li"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.util.List r5 = kotlin.collections.CollectionsKt.emptyList()
        Lb2:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.watchlater.vm.dataflow.WatchLaterRecommendVM.al1(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
