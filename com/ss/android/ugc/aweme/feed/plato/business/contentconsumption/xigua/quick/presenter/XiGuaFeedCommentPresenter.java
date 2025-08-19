package com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.xigua.quick.presenter;

import X.C1077430e2E;
import X.C16EO;
import X.C1994307ko;
import X.C562730LvQ;
import X.C863940Xo5;
import X.C877750YOs;
import android.content.Context;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.utils.CommentDiversionXiGuaHelper;
import com.ss.android.ugc.aweme.search.ISearchService;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.greenrobot.eventbus.ThreadMode;

/* loaded from: classes18.dex */
public final class XiGuaFeedCommentPresenter extends C1077430e2E {
    public final Lazy T = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS855S0100000_24(this, 519));

    @Override // X.C1077430e2E
    public final long LJJJJLL(Aweme aweme) {
        if (ISearchService.Companion.LIZ(ISearchService.LIZ).LLJJL()) {
            return C877750YOs.LIZ(aweme);
        }
        return 0L;
    }

    @Override // X.C1077430e2E
    public final long LJJJJZ(Aweme aweme) {
        if (ISearchService.Companion.LIZ(ISearchService.LIZ).LLJJL()) {
            return C877750YOs.LIZ(aweme);
        }
        return 0L;
    }

    @Subscribe(threadMode = ThreadMode.MAIN)
    public final void onOpenXiguaEvent(C863940Xo5 event) {
        VideoItemParams videoItemParams;
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        if (TextUtils.equals(event.LIZ.getAid(), this.h.getAid()) && (videoItemParams = this.g) != null && Intrinsics.areEqual(videoItemParams.getEventType(), event.LIZLLL)) {
            CommentDiversionXiGuaHelper commentDiversionXiGuaHelper = (CommentDiversionXiGuaHelper) this.T.getValue();
            Aweme mAweme = this.h;
            Intrinsics.checkNotNullExpressionValue(mAweme, "mAweme");
            commentDiversionXiGuaHelper.openXigua(mAweme, event.LIZJ);
            int i = event.LIZJ;
            if (i != 7) {
                if (i != 8) {
                    str = "";
                } else {
                    str = "feed_bottom";
                }
            } else {
                str = "feed_comment_bottom";
            }
            C562730LvQ c562730LvQ = C1994307ko.b;
            Context mContext = this.z;
            Intrinsics.checkNotNullExpressionValue(mContext, "mContext");
            c562730LvQ.getClass();
            TrackerAttributionWrapper.mobClickHelperOnEventV3("click_xg_comment_bottom_bar", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("enter_from", this.i), TuplesKt.to("search_id", C562730LvQ.LIZ(mContext).getSearchId()), TuplesKt.to("search_result_id", C16EO.LIZIZ(this.h)), TuplesKt.to("enter_method", str)), "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.xigua.quick.presenter.XiGuaFeedCommentPresenter", "com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.xigua.quick.presenter.XiGuaFeedCommentPresenter", "mobCommentClick", "(I)V", "0");
        }
    }
}
