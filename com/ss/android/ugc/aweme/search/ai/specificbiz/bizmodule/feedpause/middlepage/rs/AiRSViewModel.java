package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.rs;

import X.C1201420hGD;
import X.C1201600hGV;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QViewModel;
import com.ss.android.ugc.aweme.search.ai.specificbiz.api.SearchAiApi;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.feedpause.middlepage.FeedPauseFeedInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class AiRSViewModel extends QViewModel {
    public C1201600hGV a;
    public C1201420hGD b;
    public UrlModel c;
    public final Lazy d = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(389));

    public final void Yk1(String imageUri) {
        String strLIZ;
        Integer numLJFF;
        String strLIZJ;
        FeedPauseFeedInfo feedPauseFeedInfo;
        FeedPauseFeedInfo feedPauseFeedInfo2;
        FeedPauseFeedInfo feedPauseFeedInfo3;
        FeedPauseFeedInfo feedPauseFeedInfo4;
        Intrinsics.checkNotNullParameter(imageUri, "imageUri");
        try {
            SearchAiApi.RealApi realApiLIZ = SearchAiApi.LIZ();
            C1201420hGD c1201420hGD = this.b;
            Integer numLIZLLL = null;
            if (c1201420hGD != null && (feedPauseFeedInfo4 = c1201420hGD.LJ) != null) {
                strLIZ = feedPauseFeedInfo4.LIZ();
            } else {
                strLIZ = null;
            }
            C1201420hGD c1201420hGD2 = this.b;
            if (c1201420hGD2 != null && (feedPauseFeedInfo3 = c1201420hGD2.LJ) != null) {
                numLJFF = feedPauseFeedInfo3.LJFF();
            } else {
                numLJFF = null;
            }
            C1201420hGD c1201420hGD3 = this.b;
            if (c1201420hGD3 != null && (feedPauseFeedInfo2 = c1201420hGD3.LJ) != null) {
                strLIZJ = feedPauseFeedInfo2.LIZJ();
            } else {
                strLIZJ = null;
            }
            C1201420hGD c1201420hGD4 = this.b;
            if (c1201420hGD4 != null && (feedPauseFeedInfo = c1201420hGD4.LJ) != null) {
                numLIZLLL = feedPauseFeedInfo.LIZLLL();
            }
            realApiLIZ.uploadFeedPauseFrame(strLIZ, imageUri, numLJFF, strLIZJ, numLIZLLL);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.feedpause.middlepage.rs.AiRSViewModel", "uploadFeedPauseFrame", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
