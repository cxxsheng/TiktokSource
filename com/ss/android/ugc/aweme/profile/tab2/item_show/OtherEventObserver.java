package com.ss.android.ugc.aweme.profile.tab2.item_show;

import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.experiment.ProfileVisibleItemSettings;
import com.ss.android.ugc.aweme.profile.tab2.item_show.ItemVisibleObserver;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;

/* loaded from: classes17.dex */
public final class OtherEventObserver {
    public final RecyclerView LIZ;
    public final ItemVisibleObserver LIZIZ;

    public final void LIZ(ItemVisibleObserver.VisibleReason reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (ProfileVisibleItemSettings.LIZ()) {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getMain()), null, null, new OtherEventObserver$handle$1(this, reason, null), 3, null);
        } else {
            BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO()), null, null, new OtherEventObserver$handle$2(this, reason, null), 3, null);
        }
    }

    public OtherEventObserver(RecyclerView recyclerView, ItemVisibleObserver itemVisibleObserver) {
        Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
        Intrinsics.checkNotNullParameter(itemVisibleObserver, "itemVisibleObserver");
        this.LIZ = recyclerView;
        this.LIZIZ = itemVisibleObserver;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object LIZIZ(com.ss.android.ugc.aweme.profile.tab2.item_show.ItemVisibleObserver.VisibleReason r6, kotlin.coroutines.Continuation<? super kotlin.Unit> r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof com.ss.android.ugc.aweme.profile.tab2.item_show.OtherEventObserver$innerHandle$1
            if (r0 == 0) goto L28
            r3 = r7
            com.ss.android.ugc.aweme.profile.tab2.item_show.OtherEventObserver$innerHandle$1 r3 = (com.ss.android.ugc.aweme.profile.tab2.item_show.OtherEventObserver$innerHandle$1) r3
            int r2 = r3.label
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            r0 = r2 & r1
            if (r0 == 0) goto L28
            int r2 = r2 - r1
            r3.label = r2
        L12:
            java.lang.Object r4 = r3.result
            java.lang.Object r2 = kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r3.label
            r0 = 1
            if (r1 == 0) goto L36
            if (r1 != r0) goto L2e
            java.lang.Object r6 = r3.L$1
            com.ss.android.ugc.aweme.profile.tab2.item_show.ItemVisibleObserver$VisibleReason r6 = (com.ss.android.ugc.aweme.profile.tab2.item_show.ItemVisibleObserver.VisibleReason) r6
            java.lang.Object r3 = r3.L$0
            com.ss.android.ugc.aweme.profile.tab2.item_show.OtherEventObserver r3 = (com.ss.android.ugc.aweme.profile.tab2.item_show.OtherEventObserver) r3
            goto L4a
        L28:
            com.ss.android.ugc.aweme.profile.tab2.item_show.OtherEventObserver$innerHandle$1 r3 = new com.ss.android.ugc.aweme.profile.tab2.item_show.OtherEventObserver$innerHandle$1
            r3.<init>(r5, r7)
            goto L12
        L2e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r0)
            throw r1
        L36:
            kotlin.ResultKt.throwOnFailure(r4)
            r3.L$0 = r5     // Catch: java.lang.Exception -> L5c
            r3.L$1 = r6     // Catch: java.lang.Exception -> L5c
            r3.label = r0     // Catch: java.lang.Exception -> L5c
            r0 = 500(0x1f4, double:2.47E-321)
            java.lang.Object r0 = kotlinx.coroutines.DelayKt.delay(r0, r3)     // Catch: java.lang.Exception -> L5c
            if (r0 != r2) goto L48
            return r2
        L48:
            r3 = r5
            goto L4d
        L4a:
            kotlin.ResultKt.throwOnFailure(r4)     // Catch: java.lang.Exception -> L5c
        L4d:
            com.ss.android.ugc.aweme.profile.tab2.item_show.ItemVisibleObserver r0 = r3.LIZIZ     // Catch: java.lang.Exception -> L5c
            com.ss.android.ugc.aweme.profile.tab2.item_show.ItemShowFreqManager r2 = r0.LIZIZ     // Catch: java.lang.Exception -> L5c
            kotlin.jvm.internal.ALambdaS548S0200000_23 r1 = new kotlin.jvm.internal.ALambdaS548S0200000_23     // Catch: java.lang.Exception -> L5c
            r0 = 30
            r1.<init>(r3, r6, r0)     // Catch: java.lang.Exception -> L5c
            r2.LIZ(r1)     // Catch: java.lang.Exception -> L5c
            goto L6f
        L5c:
            r4 = move-exception
            java.lang.String r3 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.s.a.u.aw.pr.tab2.ite1.oth4"
            java.lang.String r0 = "innh"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r1, r0, r3, r2)
            java.lang.String r1 = "PageVisibleObserver"
            java.lang.String r0 = "handle"
            com.ss.android.ugc.aweme.profile.panda.utils.PandaLog.LIZJ(r1, r0, r4)
        L6f:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.item_show.OtherEventObserver.LIZIZ(com.ss.android.ugc.aweme.profile.tab2.item_show.ItemVisibleObserver$VisibleReason, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
