package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C2146908Mm;
import X.C814860Vr7;
import X.C814870Vr8;
import X.C814910VrC;
import Y.ACListenerS45S0200000_33;
import android.content.Context;
import android.graphics.Rect;
import android.text.TextPaint;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.feed.experiment.AggregatedPlayerRefactorExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.pad.exp.FeedLargeScreenAdaption;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedSyncTitlePresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.function.FeedBasicModeModule;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import kotlin.jvm.internal.ALambdaS492S0200000_19;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public class FeedTitleModule extends FeedBasicModeModule {
    public static final /* synthetic */ int b = 0;
    public final FeedSyncTitlePresenter a;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedTitleModule";
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return this.a;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final int visibility(QModel qModel) {
        return C814910VrC.LIZIZ(qModel);
    }

    public FeedTitleModule(int i) {
        super(i);
        new FeedKtAsyncPresenter() { // from class: X.0tPu
            static {
                new Object() { // from class: X.0tPv
                };
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJJ() {
                getQuery().LJIIJ(R.id.title).LJFF(null);
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJIJIL() {
                String aid;
                String desc;
                View viewLJJIJIL = getQuery().LJIIJ(R.id.title).LJJIJIL();
                Rect rect = new Rect();
                FeedCommonLogger feedCommonLogger = FeedCommonLogger.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("aid: ");
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                Boolean boolValueOf = null;
                if (awemeLJJIJLIJ != null) {
                    aid = awemeLJJIJLIJ.getAid();
                } else {
                    aid = null;
                }
                sb.append(aid);
                sb.append(" desc: ");
                Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                if (awemeLJJIJLIJ2 != null) {
                    desc = awemeLJJIJLIJ2.getDesc();
                } else {
                    desc = null;
                }
                sb.append(desc);
                sb.append(" real ui ");
                if (viewLJJIJIL != null) {
                    boolValueOf = Boolean.valueOf(viewLJJIJIL.getGlobalVisibleRect(rect));
                }
                sb.append(boolValueOf);
                sb.append(rect.toShortString());
                feedCommonLogger.LJIIIZ(3, "FeedTitlePresenter", StringBuilderCache.release(sb));
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJIL(View view, QModel qModel) {
                User author;
                Intrinsics.checkNotNullParameter(view, "view");
                if (qModel == null) {
                    return;
                }
                VideoItemParams videoItemParams = (VideoItemParams) qModel;
                if (videoItemParams.getAweme() != null) {
                    getQuery().LJIIJ(R.id.title).LJFF(new ACListenerS45S0200000_33(this, qModel, 4));
                }
                Aweme aweme = videoItemParams.getAweme();
                if (aweme != null) {
                    author = aweme.getAuthor();
                } else {
                    author = null;
                }
                if (author != null) {
                    User curUser = AccountProxyService.userService().getCurUser();
                    if (StringUtils.equal(author.getUid(), curUser.getUid())) {
                        author.roomId = curUser.roomId;
                    }
                    getQuery().LJIIJ(R.id.title).LJJIII(getQContext().context().getString(R.string.__res_0x7f113036, UserNameUtils.LIZIZ(author, "")));
                    TextPaint paint = ((TextView) getQuery().LJIIJ(R.id.title).LJJIJIL()).getPaint();
                    Intrinsics.checkNotNullExpressionValue(paint, "getPaint(...)");
                    paint.setFakeBoldText(true);
                } else {
                    getQuery().LJIIJ(R.id.title).LJJIII("");
                }
                if (videoItemParams.getAweme() != null && ((!videoItemParams.getAweme().isCanPlay() || videoItemParams.getAweme().isDelete()) && !C2026907q4.LIZIZ(videoItemParams.getAweme()))) {
                    getQuery().LJIIJ(R.id.title).LJJIJLIJ(4);
                } else {
                    getQuery().LJIIJ(R.id.title).LJJIJLIJ(0);
                }
                if (videoItemParams.LJJJJIZL()) {
                    getQuery().LJIIJ(R.id.title).LJJIJLIJ(8);
                }
                if (!AggregatedPlayerRefactorExperiment.LJ(videoItemParams) && videoItemParams.LJJJLIIL()) {
                    getQuery().LJIIJ(R.id.title).LJJIJLIJ(8);
                }
            }
        };
        this.a = new FeedSyncTitlePresenter();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final void onViewCreated(View view) {
        ViewGroup viewGroupLIZ;
        ViewGroup viewGroupLIZ2;
        Intrinsics.checkNotNullParameter(view, "view");
        if (FeedLargeScreenAdaption.LIZIZ() && (viewGroupLIZ = C2146908Mm.LIZ(view)) != null && (viewGroupLIZ2 = C2146908Mm.LIZ(viewGroupLIZ)) != null) {
            C814870Vr8.LIZ(new BreakPointConfig(C814860Vr7.LIZ(getUiManager())), new ALambdaS492S0200000_19(viewGroupLIZ2, view, 83));
        }
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final View onCreateView(Context context, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(context, "context");
        return C814910VrC.LIZ(context);
    }
}
