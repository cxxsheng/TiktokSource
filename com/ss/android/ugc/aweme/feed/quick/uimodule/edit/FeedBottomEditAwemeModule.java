package com.ss.android.ugc.aweme.feed.quick.uimodule.edit;

import X.C1079940e6H;
import X.C19270310Kk;
import X.C21577819Px;
import X.C21629519e6;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter;
import com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QAsyncPresenter;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.ui.VideoPublishConfig;
import com.ss.android.ugc.aweme.services.video.IAVPublishService;
import com.ss.ugc.aweme.EditAwemeBarInfo;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedBottomEditAwemeModule extends FeedBottomBaseModule {
    public final Lazy d;

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomEditAwemeModule";
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        C21577819Px.LIZ.getClass();
        return C21577819Px.LJJIIJZLJL;
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return (QAsyncPresenter) this.d.getValue();
    }

    public FeedBottomEditAwemeModule() {
        super((Object) null);
        this.d = LazyKt__LazyJVMKt.lazy((FeedBottomEditAwemeModule$_presenter$2) new Function0<C1079940e6H>() { // from class: com.ss.android.ugc.aweme.feed.quick.uimodule.edit.FeedBottomEditAwemeModule$_presenter$2
            /* JADX WARN: Type inference failed for: r0v0, types: [X.0e6H] */
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ C1079940e6H invoke() {
                return new FeedBottomBasePresenter() { // from class: X.0e6H
                    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
                    public final int LJJJJZ() {
                        return R.color.ConstTextInverse;
                    }

                    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
                    public final void LJJJLL() {
                    }

                    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
                    public final void LJJL() {
                        Aweme awemeLJJIJLIJ = LJJIJLIJ();
                        if (awemeLJJIJLIJ == null) {
                            return;
                        }
                        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                        eventMapBuilderNewBuilder.appendParam("author_id", awemeLJJIJLIJ.getAuthorUid());
                        eventMapBuilderNewBuilder.appendParam("group_id", awemeLJJIJLIJ.getAid());
                        TrackerAttributionWrapper.mobClickHelperOnEventV3("master_modify_fail_notice_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomEditAwemePresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomEditAwemePresenter", "mobShowRealImpl", "()V", "0");
                    }

                    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
                    public final void onClick(View view) {
                        IExternalService orNull;
                        IAVPublishService iAVPublishServicePublishService;
                        Activity activity;
                        EditAwemeBarInfo editAwemeBarInfo;
                        AwemeStatus status;
                        EditAwemeBarInfo editAwemeBarInfo2;
                        super.onClick(view);
                        Aweme awemeLJJIJLIJ = LJJIJLIJ();
                        if (awemeLJJIJLIJ == null) {
                            return;
                        }
                        AwemeStatus status2 = awemeLJJIJLIJ.getStatus();
                        if ((status2 == null || (editAwemeBarInfo = status2.awemeEditInfo) == null || !editAwemeBarInfo.hasModifiedAll || (status = awemeLJJIJLIJ.getStatus()) == null || (editAwemeBarInfo2 = status.awemeEditInfo) == null || editAwemeBarInfo2.editStatus <= 0) && (orNull = IExternalService.Companion.getOrNull()) != null && (iAVPublishServicePublishService = orNull.publishService()) != null) {
                            VideoPublishConfig.Builder builder = new VideoPublishConfig.Builder("");
                            builder.shootWay("reedit");
                            builder.enterFrom("fix_again");
                            VideoPublishConfig videoPublishConfigBuild = builder.build();
                            Context context = getQContext().context();
                            if ((context instanceof Activity) && (activity = (Activity) context) != null) {
                                iAVPublishServicePublishService.startEditAwemePublishPage(activity, videoPublishConfigBuild, awemeLJJIJLIJ);
                            }
                        }
                    }

                    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
                    public final void LJJJIL(View view, QModel qModel) {
                        String str;
                        int i;
                        EditAwemeBarInfo editAwemeBarInfo;
                        AwemeStatus status;
                        EditAwemeBarInfo editAwemeBarInfo2;
                        EditAwemeBarInfo editAwemeBarInfo3;
                        Intrinsics.checkNotNullParameter(view, "view");
                        Aweme awemeLJJIJLIJ = LJJIJLIJ();
                        if (awemeLJJIJLIJ == null) {
                            return;
                        }
                        super.LJJJIL(view, qModel);
                        getQuery().LJIL(R.id.kj8, AFLambdaS382S0000000_24.get$arr$(85));
                        AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.kk0);
                        AwemeStatus status2 = awemeLJJIJLIJ.getStatus();
                        if (status2 != null && (editAwemeBarInfo3 = status2.awemeEditInfo) != null) {
                            str = editAwemeBarInfo3.barToast;
                        } else {
                            str = null;
                        }
                        asyncQueryLJIIJ.LJJIII(str);
                        asyncQueryLJIIJ.LJJIIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.ConstTextInverse));
                        int i2 = 8;
                        getQuery().LJIIJ(R.id.dl_).LJJIJLIJ(8);
                        AwemeStatus status3 = awemeLJJIJLIJ.getStatus();
                        boolean z = true;
                        if (status3 == null || (editAwemeBarInfo = status3.awemeEditInfo) == null || !editAwemeBarInfo.hasModifiedAll || (status = awemeLJJIJLIJ.getStatus()) == null || (editAwemeBarInfo2 = status.awemeEditInfo) == null || editAwemeBarInfo2.editStatus <= 0) {
                            z = false;
                        }
                        AsyncQuery asyncQueryLJIIJ2 = getQuery().LJIIJ(R.id.z0k);
                        if (!z) {
                            i = 0;
                        } else {
                            i = 8;
                        }
                        asyncQueryLJIIJ2.LJJIJLIJ(i);
                        asyncQueryLJIIJ2.LJIILIIL(R.drawable.__res_0x7f0813e6);
                        AsyncQuery asyncQueryLJIIJ3 = getQuery().LJIIJ(R.id.f_a);
                        asyncQueryLJIIJ3.LJJIII(getQContext().context().getString(R.string.__res_0x7f111c5d));
                        if (!z) {
                            i2 = 0;
                        }
                        asyncQueryLJIIJ3.LJJIJLIJ(i2);
                        asyncQueryLJIIJ3.LJJIIJ(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getQContext().context(), R.color.__res_0x7f060097));
                    }
                };
            }
        });
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    public final int LJJIJIIJIL(Aweme aweme, VideoItemParams params, String eventType) {
        int i;
        AwemeStatus status;
        EditAwemeBarInfo editAwemeBarInfo;
        String str;
        EditAwemeBarInfo editAwemeBarInfo2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(params, "params");
        AwemeStatus status2 = aweme.getStatus();
        if (status2 != null && (editAwemeBarInfo2 = status2.awemeEditInfo) != null) {
            i = editAwemeBarInfo2.editStatus;
        } else {
            i = -1;
        }
        if (i == 1) {
            if (!C19270310Kk.LIZIZ.LJIILL().LIZJ(aweme, "modify_review_bar_close", eventType)) {
            }
            return 8;
        }
        if (i == 3 && C19270310Kk.LIZIZ.LJIILL().LIZJ(aweme, "item_title_review_not_pass_bar_close", eventType)) {
            return 8;
        }
        if (!C21629519e6.LJJJJLL(aweme) || (status = aweme.getStatus()) == null || (editAwemeBarInfo = status.awemeEditInfo) == null || (str = editAwemeBarInfo.barToast) == null || str.length() <= 0) {
            return 8;
        }
        return 0;
    }
}
