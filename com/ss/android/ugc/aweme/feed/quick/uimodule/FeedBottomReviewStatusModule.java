package com.ss.android.ugc.aweme.feed.quick.uimodule;

import X.C21577819Px;
import android.text.TextUtils;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.commerce.base.res.ResUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QIPresenter;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.ugc.aweme.EditAwemeBarInfo;
import kotlin.jvm.internal.AFLambdaS395S0000000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class FeedBottomReviewStatusModule extends FeedBottomBaseModule {
    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final String moduleName() {
        return "FeedBottomReviewStatusModule";
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final DisplayStatus LJIL() {
        return DisplayStatus.MASTER_STATE;
    }

    public FeedBottomReviewStatusModule() {
        super((Object) null);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule, com.ss.android.ugc.aweme.feed.quick.uimodule.entry.FeedEntryModule
    public final String LJJII() {
        return BottomBarName.VIDEO_REVIEW_STATUS.getNameValue();
    }

    @Override // com.ss.android.ugc.aweme.kiwi.ui.QUIModule
    public final QIPresenter presenter() {
        return new FeedBottomBasePresenter() { // from class: X.16d1
            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final int LJJJJZ() {
                return R.color.__res_0x7f060095;
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJIJIL() {
                LJJJZ();
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void LJJL() {
                Integer reviewStatus;
                String aid;
                Long l;
                AwemeStatus status;
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("user_behavior_type", "show");
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                if (awemeLJJIJLIJ != null && (status = awemeLJJIJLIJ.getStatus()) != null) {
                    reviewStatus = status.getReviewStatus();
                } else {
                    reviewStatus = null;
                }
                String strLJJLIIIJLJLI = LJJLIIIJLJLI(reviewStatus);
                Object obj = "";
                if (strLJJLIIIJLJLI == null) {
                    strLJJLIIIJLJLI = "";
                }
                eventMapBuilder.appendParam("audit_result_status", strLJJLIIIJLJLI);
                eventMapBuilder.appendParam("audit_bar_text", LJJLIIIJLLLLLLLZ(LJJIJLIJ()));
                Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                if (awemeLJJIJLIJ2 == null || (aid = awemeLJJIJLIJ2.getAid()) == null) {
                    aid = "";
                }
                eventMapBuilder.appendParam("item_id", aid);
                Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
                if (awemeLJJIJLIJ3 != null && (l = awemeLJJIJLIJ3.authorUserId) != null) {
                    obj = l;
                }
                eventMapBuilder.appendParam("user_id", obj);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("playpage_item_audit_bar", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomReviewStatusPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomReviewStatusPresenter", "mobShowRealImpl", "()V", "0");
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void LJJJLL() {
                String fromGroupId;
                Integer reviewStatus;
                String aid;
                Object obj;
                AwemeStatus status;
                EventMapBuilder eventMapBuilder = new EventMapBuilder();
                eventMapBuilder.appendParam("enter_from", "personal_homepage");
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                Object obj2 = "";
                if (awemeLJJIJLIJ == null || (fromGroupId = awemeLJJIJLIJ.getFromGroupId()) == null) {
                    fromGroupId = "";
                }
                eventMapBuilder.appendParam("group_id", fromGroupId);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("enter_appeal", eventMapBuilder.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomReviewStatusPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomReviewStatusPresenter", "mobClickImpl", "()V", "0");
                EventMapBuilder eventMapBuilder2 = new EventMapBuilder();
                eventMapBuilder2.appendParam("user_behavior_type", "click");
                Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                if (awemeLJJIJLIJ2 != null && (status = awemeLJJIJLIJ2.getStatus()) != null) {
                    reviewStatus = status.getReviewStatus();
                } else {
                    reviewStatus = null;
                }
                String strLJJLIIIJLJLI = LJJLIIIJLJLI(reviewStatus);
                if (strLJJLIIIJLJLI == null) {
                    strLJJLIIIJLJLI = "";
                }
                eventMapBuilder2.appendParam("audit_result_status", strLJJLIIIJLJLI);
                eventMapBuilder2.appendParam("audit_bar_text", LJJLIIIJLLLLLLLZ(LJJIJLIJ()));
                Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
                if (awemeLJJIJLIJ3 == null || (aid = awemeLJJIJLIJ3.getAid()) == null) {
                    aid = "";
                }
                eventMapBuilder2.appendParam("item_id", aid);
                Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
                if (awemeLJJIJLIJ4 != null && (obj = awemeLJJIJLIJ4.authorUserId) != null) {
                    obj2 = obj;
                }
                eventMapBuilder2.appendParam("user_id", obj2);
                TrackerAttributionWrapper.mobClickHelperOnEventV3("playpage_item_audit_bar", eventMapBuilder2.builder(), "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomReviewStatusPresenter", "com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomReviewStatusPresenter", "mobClickImpl", "()V", "0");
            }

            public static String LJJLIIIJLJLI(Integer num) {
                if (num != null) {
                    if (num.intValue() == 1) {
                        return "get_off";
                    }
                    if (num.intValue() == 2) {
                        return "selfie";
                    }
                    if (num.intValue() == 3) {
                        return "not_recommended";
                    }
                    if (num.intValue() == 4) {
                        return "auditing";
                    }
                    if (num.intValue() == 5) {
                        return "friends_visible";
                    }
                    return null;
                }
                return null;
            }

            public final String LJJLIIIJLLLLLLLZ(Aweme aweme) {
                String strLJI;
                EditAwemeBarInfo editAwemeBarInfo;
                AwemeStatus status;
                EditAwemeBarInfo editAwemeBarInfo2;
                EditAwemeBarInfo editAwemeBarInfo3;
                String str;
                EditAwemeBarInfo editAwemeBarInfo4;
                AwemeStatus.ReviewResult reviewResult;
                AwemeStatus.ReviewResult.ExtraEntity extraEntity;
                if (aweme == null) {
                    return "no_match";
                }
                AwemeStatus status2 = aweme.getStatus();
                String str2 = null;
                if (status2 != null && (reviewResult = status2.getReviewResult()) != null && (extraEntity = reviewResult.getExtraEntity()) != null) {
                    strLJI = extraEntity.LJI();
                } else {
                    strLJI = null;
                }
                AwemeStatus status3 = aweme.getStatus();
                if (status3 != null && (editAwemeBarInfo = status3.awemeEditInfo) != null && editAwemeBarInfo.hasModifiedAll && (status = aweme.getStatus()) != null && (editAwemeBarInfo2 = status.awemeEditInfo) != null && editAwemeBarInfo2.editStatus == 1) {
                    AwemeStatus status4 = aweme.getStatus();
                    if (status4 != null && (editAwemeBarInfo4 = status4.awemeEditInfo) != null) {
                        str2 = editAwemeBarInfo4.barToast;
                    }
                    if (!TextUtils.isEmpty(str2)) {
                        AwemeStatus status5 = aweme.getStatus();
                        if (status5 == null || (editAwemeBarInfo3 = status5.awemeEditInfo) == null || (str = editAwemeBarInfo3.barToast) == null) {
                            return "";
                        }
                        return str;
                    }
                }
                if (aweme.isProhibitedAndShouldTell()) {
                    if (strLJI == null) {
                        return ResUtilKt.getString(R.string.__res_0x7f117139);
                    }
                } else if (aweme.isSelfSeeAndShouldTell()) {
                    if (strLJI == null) {
                        return ResUtilKt.getString(R.string.__res_0x7f117aa7);
                    }
                } else if (aweme.isNotRecommendAndShouldTell()) {
                    if (strLJI == null) {
                        return ResUtilKt.getString(R.string.__res_0x7f116381);
                    }
                } else if (aweme.isInReviewingAndShouldTell()) {
                    if (strLJI == null) {
                        return ResUtilKt.getString(R.string.__res_0x7f110aca);
                    }
                } else {
                    if (aweme.isNoRightAndShouldTell()) {
                        return ResUtilKt.getString(R.string.__res_0x7f117115);
                    }
                    if (aweme.isScopeLimitedAndShouldTell()) {
                        if (strLJI == null) {
                            return ResUtilKt.getString(R.string.__res_0x7f1177c8);
                        }
                    } else {
                        C16DV c16dv = C16DV.LIZ;
                        Aweme awemeLJJIJLIJ = LJJIJLIJ();
                        Intrinsics.checkNotNull(awemeLJJIJLIJ);
                        c16dv.getClass();
                        if (!C16DV.LIZIZ(awemeLJJIJLIJ)) {
                            return "no_match";
                        }
                        return ResUtilKt.getString(R.string.__res_0x7f110ac9);
                    }
                }
                return strLJI;
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter
            public final void onClick(View view) {
                String reviewDetailUrl;
                AwemeStatus status;
                EditAwemeBarInfo editAwemeBarInfo;
                Aweme awemeLJJIJLIJ;
                AwemeStatus status2;
                EditAwemeBarInfo editAwemeBarInfo2;
                super.onClick(view);
                Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                if (awemeLJJIJLIJ2 != null) {
                    reviewDetailUrl = awemeLJJIJLIJ2.getReviewDetailUrl();
                } else {
                    reviewDetailUrl = null;
                }
                Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
                boolean z = false;
                if (awemeLJJIJLIJ3 != null && (status = awemeLJJIJLIJ3.getStatus()) != null && (editAwemeBarInfo = status.awemeEditInfo) != null && editAwemeBarInfo.hasModifiedAll && (awemeLJJIJLIJ = LJJIJLIJ()) != null && (status2 = awemeLJJIJLIJ.getStatus()) != null && (editAwemeBarInfo2 = status2.awemeEditInfo) != null && editAwemeBarInfo2.editStatus == 1) {
                    z = true;
                }
                if (!TextUtils.isEmpty(reviewDetailUrl) && !z) {
                    FragmentActivity fragmentActivityActivity = getQContext().activity();
                    Intrinsics.checkNotNull(fragmentActivityActivity, "null cannot be cast to non-null type android.app.Activity");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(reviewDetailUrl);
                    sb.append("&enter_from=");
                    String eventType = LJJIZ().getEventType();
                    Intrinsics.checkNotNullExpressionValue(eventType, "getEventType(...)");
                    if (Intrinsics.areEqual(eventType, "personal_homepage")) {
                        eventType = "postwork_list";
                    }
                    sb.append(eventType);
                    SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(fragmentActivityActivity, StringBuilderCache.release(sb));
                    smartRouteBuildRoute.withParam("hide_nav_bar", true);
                    smartRouteBuildRoute.open();
                }
            }

            @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomBasePresenter, com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
            public final void LJJJIL(View view, QModel qModel) {
                String string;
                boolean z;
                AwemeStatus status;
                EditAwemeBarInfo editAwemeBarInfo;
                String str;
                EditAwemeBarInfo editAwemeBarInfo2;
                EditAwemeBarInfo editAwemeBarInfo3;
                EditAwemeBarInfo editAwemeBarInfo4;
                AwemeStatus.ReviewResult reviewResult;
                AwemeStatus.ReviewResult.ExtraEntity extraEntity;
                EditAwemeBarInfo editAwemeBarInfo5;
                AwemeStatus status2;
                EditAwemeBarInfo editAwemeBarInfo6;
                Intrinsics.checkNotNullParameter(view, "view");
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                if (awemeLJJIJLIJ == null) {
                    return;
                }
                super.LJJJIL(view, qModel);
                getQuery().LJIL(R.id.kj8, AFLambdaS395S0000000_37.get$arr$(63));
                AwemeStatus status3 = awemeLJJIJLIJ.getStatus();
                if (status3 == null || (editAwemeBarInfo5 = status3.awemeEditInfo) == null || !editAwemeBarInfo5.hasModifiedAll || (status2 = awemeLJJIJLIJ.getStatus()) == null || (editAwemeBarInfo6 = status2.awemeEditInfo) == null || editAwemeBarInfo6.editStatus != 1) {
                    getQuery().LJIIJ(R.id.z0k).LJIILIIL(R.drawable.__res_0x7f0813e6);
                }
                AwemeStatus status4 = awemeLJJIJLIJ.getStatus();
                String str2 = null;
                if (status4 != null && (reviewResult = status4.getReviewResult()) != null && (extraEntity = reviewResult.getExtraEntity()) != null) {
                    string = extraEntity.LJI();
                } else {
                    string = null;
                }
                AwemeStatus status5 = awemeLJJIJLIJ.getStatus();
                if (status5 != null && (editAwemeBarInfo4 = status5.awemeEditInfo) != null && editAwemeBarInfo4.hasModifiedAll) {
                    z = true;
                } else {
                    z = false;
                }
                if (z && (status = awemeLJJIJLIJ.getStatus()) != null && (editAwemeBarInfo = status.awemeEditInfo) != null && editAwemeBarInfo.editStatus == 1) {
                    AwemeStatus status6 = awemeLJJIJLIJ.getStatus();
                    if (status6 != null && (editAwemeBarInfo3 = status6.awemeEditInfo) != null) {
                        str = editAwemeBarInfo3.barToast;
                    } else {
                        str = null;
                    }
                    if (!TextUtils.isEmpty(str)) {
                        AsyncQuery asyncQueryLJIIJ = getQuery().LJIIJ(R.id.kk0);
                        AwemeStatus status7 = awemeLJJIJLIJ.getStatus();
                        if (status7 != null && (editAwemeBarInfo2 = status7.awemeEditInfo) != null) {
                            str2 = editAwemeBarInfo2.barToast;
                        }
                        asyncQueryLJIIJ.LJJIII(str2);
                        return;
                    }
                }
                if (awemeLJJIJLIJ.isProhibitedAndShouldTell()) {
                    AsyncQuery asyncQueryLJIIJ2 = getQuery().LJIIJ(R.id.kk0);
                    if (string == null) {
                        string = ResUtilKt.getString(R.string.__res_0x7f117139);
                    }
                    asyncQueryLJIIJ2.LJJIII(string);
                    return;
                }
                if (awemeLJJIJLIJ.isSelfSeeAndShouldTell()) {
                    AsyncQuery asyncQueryLJIIJ3 = getQuery().LJIIJ(R.id.kk0);
                    if (string == null) {
                        string = ResUtilKt.getString(R.string.__res_0x7f117aa7);
                    }
                    asyncQueryLJIIJ3.LJJIII(string);
                    return;
                }
                if (awemeLJJIJLIJ.isNotRecommendAndShouldTell()) {
                    AsyncQuery asyncQueryLJIIJ4 = getQuery().LJIIJ(R.id.kk0);
                    if (string == null) {
                        string = ResUtilKt.getString(R.string.__res_0x7f116381);
                    }
                    asyncQueryLJIIJ4.LJJIII(string);
                    return;
                }
                if (awemeLJJIJLIJ.isInReviewingAndShouldTell()) {
                    AsyncQuery asyncQueryLJIIJ5 = getQuery().LJIIJ(R.id.kk0);
                    if (string == null) {
                        string = ResUtilKt.getString(R.string.__res_0x7f110aca);
                    }
                    asyncQueryLJIIJ5.LJJIII(string);
                    return;
                }
                if (awemeLJJIJLIJ.isNoRightAndShouldTell()) {
                    getQuery().LJIIJ(R.id.kk0).LJJII(R.string.__res_0x7f110ad4);
                    return;
                }
                if (awemeLJJIJLIJ.isScopeLimitedAndShouldTell()) {
                    AsyncQuery asyncQueryLJIIJ6 = getQuery().LJIIJ(R.id.kk0);
                    if (string == null) {
                        string = ResUtilKt.getString(R.string.__res_0x7f1177c8);
                    }
                    asyncQueryLJIIJ6.LJJIII(string);
                    return;
                }
                C16DV c16dv = C16DV.LIZ;
                Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                Intrinsics.checkNotNull(awemeLJJIJLIJ2);
                c16dv.getClass();
                if (!C16DV.LIZIZ(awemeLJJIJLIJ2)) {
                    return;
                }
                getQuery().LJIIJ(R.id.kk0).LJJII(R.string.__res_0x7f110ac9);
            }
        };
    }

    @Override // X.InterfaceC792730UwW
    public final int priority() {
        C21577819Px.LIZ.getClass();
        return C21577819Px.LJJIIJ;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x007e  */
    @Override // com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomBaseModule
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJJIJIIJIL(com.ss.android.ugc.aweme.feed.model.Aweme r8, com.ss.android.ugc.aweme.feed.model.VideoItemParams r9, java.lang.String r10) {
        /*
            r7 = this;
            java.lang.String r0 = "aweme"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = "eventType"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            com.ss.android.ugc.aweme.services.scheduledpublish.ScheduledPublishShowLocationExperiment r0 = com.ss.android.ugc.aweme.services.scheduledpublish.ScheduledPublishShowLocationExperiment.INSTANCE
            boolean r6 = r0.enableShow()
            X.11Fk r0 = X.C19512111Fk.LIZIZ
            X.1Dd5 r0 = r0.getProfileWeakPostAbility()
            boolean r0 = r0.LIZLLL()
            r3 = 6
            r5 = 0
            if (r0 == 0) goto L69
            boolean r0 = X.C399870FfK.LIZ(r3, r8)
            if (r0 == 0) goto L7e
        L2a:
            X.114G r2 = X.C114G.LIZIZ
            r0 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.lang.String r0 = r9.getEventType()
            boolean r0 = r2.LJI(r8, r1, r0)
            if (r0 == 0) goto L7e
            r1 = 1
        L3c:
            X.16DV r0 = X.C16DV.LIZ
            r0.getClass()
            boolean r0 = X.C16DV.LJI(r8)
            if (r0 == 0) goto L63
            com.ss.android.ugc.aweme.feed.model.VideoControl r0 = r8.getVideoControl()
            if (r0 == 0) goto L66
            int r0 = r0.timerStatus
            if (r0 != 0) goto L66
            com.ss.android.ugc.aweme.feed.model.VideoControl r0 = r8.getVideoControl()
            if (r0 == 0) goto L66
            com.ss.ugc.aweme.TimerInfoStruct r0 = r0.timerInfo
            if (r0 == 0) goto L66
            java.lang.Long r0 = r0.getPublishTime()
            if (r0 == 0) goto L66
            if (r6 == 0) goto L66
        L63:
            r5 = 8
        L65:
            return r5
        L66:
            if (r1 == 0) goto L65
            goto L63
        L69:
            com.ss.ugc.aweme.BottomToolBar r0 = r8.getBottomToolbarInfo()
            if (r0 == 0) goto L7e
            java.lang.Long r0 = r0.getId()
            if (r0 == 0) goto L7e
            long r1 = r0.longValue()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 != 0) goto L7e
            goto L2a
        L7e:
            r1 = 0
            goto L3c
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.quick.uimodule.FeedBottomReviewStatusModule.LJJIJIIJIL(com.ss.android.ugc.aweme.feed.model.Aweme, com.ss.android.ugc.aweme.feed.model.VideoItemParams, java.lang.String):int");
    }
}
