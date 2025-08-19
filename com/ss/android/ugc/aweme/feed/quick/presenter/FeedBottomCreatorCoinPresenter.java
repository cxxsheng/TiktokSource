package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.C1102730eh2;
import Y.ACListenerS35S1100000_25;
import Y.ACallableS27S0110000_25;
import Y.ACallableS412S0100000_25;
import android.view.View;
import bolts.Task;
import com.bytedance.android.annie.util.ThreadUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.mapmode.utils.MapModeKtxKt;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.campaign.coin.task.digg.CoinFriendDiggTaskServiceImpl;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.ALambdaS909S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes19.dex */
public final class FeedBottomCreatorCoinPresenter extends FeedBottomBasePresenter {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f10018t = 0;
    public C1102730eh2 s;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final int LJJJJZ() {
        return R.color.__res_0x7f060095;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    public final void LJJJLL() {
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        super.LJJJJ();
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b A[Catch: Exception -> 0x008a, PHI: r5
      0x003b: PHI (r5v4 java.lang.Object) = (r5v0 java.lang.Object), (r5v5 java.lang.Object) binds: [B:14:0x0039, B:12:0x0036] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {Exception -> 0x008a, blocks: (B:2:0x0000, B:4:0x0011, B:6:0x0022, B:9:0x002c, B:11:0x0032, B:15:0x003b, B:18:0x0042, B:21:0x0054, B:23:0x005d, B:26:0x0064), top: B:31:0x0000 }] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0041 A[PHI: r5
      0x0041: PHI (r5v3 java.lang.Object) = (r5v0 java.lang.Object), (r5v4 java.lang.Object) binds: [B:14:0x0039, B:16:0x003f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJL() {
        /*
            r8 = this;
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r1 = r8.getQuery()     // Catch: java.lang.Exception -> L8a
            r0 = 2131371916(0x7f0a278c, float:1.836388E38)
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r1.LJIIJ(r0)     // Catch: java.lang.Exception -> L8a
            boolean r0 = r0.LJIIZILJ()     // Catch: java.lang.Exception -> L8a
            if (r0 == 0) goto La5
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r1 = r8.getQuery()     // Catch: java.lang.Exception -> L8a
            r0 = 2131408452(0x7f0ab644, float:1.8437984E38)
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r1.LJIIJ(r0)     // Catch: java.lang.Exception -> L8a
            boolean r0 = r0.LJIIZILJ()     // Catch: java.lang.Exception -> L8a
            if (r0 == 0) goto La5
            com.ss.android.ugc.campaign.api.coin.ICoinService r1 = com.ss.android.ugc.campaign.host.CoinServiceImpl.LJIIIZ()     // Catch: java.lang.Exception -> L8a
            java.lang.String r7 = "biz_version"
            java.lang.String r6 = ""
            if (r1 == 0) goto L38
            com.google.gson.JsonObject r0 = r1.getGoldFeature()     // Catch: java.lang.Exception -> L8a
            if (r0 == 0) goto L38
            com.google.gson.JsonElement r5 = r0.get(r7)     // Catch: java.lang.Exception -> L8a
            if (r5 != 0) goto L3b
        L38:
            r5 = r6
            if (r1 == 0) goto L41
        L3b:
            java.lang.String r4 = r1.LJ()     // Catch: java.lang.Exception -> L8a
            if (r4 != 0) goto L42
        L41:
            r4 = r6
        L42:
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r3 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()     // Catch: java.lang.Exception -> L8a
            java.lang.String r2 = "page"
            com.ss.android.ugc.campaign.api.coin.digg.ICoinFriendDiggTaskService r1 = com.ss.android.ugc.campaign.coin.task.digg.CoinFriendDiggTaskServiceImpl.LJI()     // Catch: java.lang.Exception -> L8a
            r0 = 1
            java.lang.String r0 = r1.LIZIZ(r0)     // Catch: java.lang.Exception -> L8a
            if (r0 != 0) goto L54
            r0 = r6
        L54:
            r3.appendParam(r2, r0)     // Catch: java.lang.Exception -> L8a
            java.lang.String r1 = "content"
            X.0eh2 r0 = r8.s     // Catch: java.lang.Exception -> L8a
            if (r0 == 0) goto L64
            java.lang.String r0 = r0.LIZJ()     // Catch: java.lang.Exception -> L8a
            if (r0 == 0) goto L64
            r6 = r0
        L64:
            r3.appendParam(r1, r6)     // Catch: java.lang.Exception -> L8a
            r3.appendParam(r7, r5)     // Catch: java.lang.Exception -> L8a
            java.lang.String r1 = "scene"
            java.lang.String r0 = "feed_bar"
            r3.appendParam(r1, r0)     // Catch: java.lang.Exception -> L8a
            java.lang.String r0 = "task_id"
            r3.appendParam(r0, r4)     // Catch: java.lang.Exception -> L8a
            java.lang.String r0 = "coin_collect_like_bottom_bar_show"
            java.util.Map r1 = r3.builder()     // Catch: java.lang.Exception -> L8a
            java.lang.String r2 = "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomCreatorCoinPresenter"
            java.lang.String r3 = "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomCreatorCoinPresenter"
            java.lang.String r4 = "mobShowRealImpl"
            java.lang.String r5 = "()V"
            java.lang.String r6 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r0, r1, r2, r3, r4, r5, r6)     // Catch: java.lang.Exception -> L8a
            return
        L8a:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.f.q.pre.fee219"
            java.lang.String r2 = "msrea1imp"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = "mobShowRealImpl error:"
            java.lang.String r0 = r4.getMessage()
            java.lang.String r1 = O.O.C(r1, r0)
            java.lang.String r0 = "CreatorCoin"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r0, r1)
        La5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomCreatorCoinPresenter.LJJL():void");
    }

    public final void LJJLIIIJLJLI(boolean z) {
        String strLIZIZ;
        String strLIZ;
        String strLIZIZ2;
        String strLIZJ;
        if (!ThreadUtils.LIZIZ()) {
            ALog.d("CreatorCoin", "not in main thread");
            Task.call(new ACallableS27S0110000_25(this, z, 0), Task.UI_THREAD_EXECUTOR);
            return;
        }
        if (z) {
            MapModeKtxKt.runOnUiThread(ThreadUtils.LIZ, 1000L, new ALambdaS856S0100000_25(this, 181));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setTextAndListenersForView: ");
        C1102730eh2 c1102730eh2 = this.s;
        if (c1102730eh2 != null) {
            strLIZIZ = c1102730eh2.LIZIZ();
        } else {
            strLIZIZ = null;
        }
        sb.append(strLIZIZ);
        StringBuilderCache.release(sb);
        C1102730eh2 c1102730eh22 = this.s;
        if (c1102730eh22 != null && (strLIZJ = c1102730eh22.LIZJ()) != null) {
            getQuery().LJIIJ(R.id._12p_res_0x7f0ab644).LJJIII(strLIZJ);
        }
        C1102730eh2 c1102730eh23 = this.s;
        if (c1102730eh23 != null && (strLIZIZ2 = c1102730eh23.LIZIZ()) != null) {
            getQuery().LJIIJ(R.id._12o_res_0x7f0ab643).LJJIII(strLIZIZ2);
        }
        C1102730eh2 c1102730eh24 = this.s;
        if (c1102730eh24 != null && (strLIZ = c1102730eh24.LIZ()) != null) {
            getQuery().LJIIJ(R.id.oas).LJFF(new ACListenerS35S1100000_25(strLIZ, this, 0));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        String strLIZLLL;
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJJJIL(view, qModel);
        C1102730eh2 c1102730eh2 = this.s;
        if (c1102730eh2 != null && (strLIZLLL = c1102730eh2.LIZLLL()) != null) {
            CoinFriendDiggTaskServiceImpl.LJI().LIZJ(strLIZLLL, new ALambdaS909S0100000_25(this, 80));
        } else {
            LJJLIIIJLJLI(false);
        }
        Task.call(new ACallableS412S0100000_25(this, 8), Task.UI_THREAD_EXECUTOR);
    }
}
