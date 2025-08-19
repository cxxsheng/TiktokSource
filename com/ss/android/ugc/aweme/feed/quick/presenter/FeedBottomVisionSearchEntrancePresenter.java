package com.ss.android.ugc.aweme.feed.quick.presenter;

import X.AbstractC1321470kNq;
import X.C1334550kiw;
import X.C2271821DpJ;
import X.InterfaceC1334560kix;
import X.InterfaceC1334580kiz;
import Y.ACListenerS40S0200000_28;
import Y.ACallableS415S0100000_28;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import bolts.Task;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import com.ss.android.ugc.aweme.constants.BottomBarName;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.model.search.VisionSearch;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedBottomVisionSearchEntrancePresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.service.HomepageCommonService;
import com.ss.android.ugc.aweme.services.BusinessComponentServiceUtils;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.ALambdaS553S0200000_28;
import kotlin.jvm.internal.ALambdaS574S0200000_49;
import kotlin.jvm.internal.Intrinsics;
import om.ss.android.ugc.aweme.relatedsearch.ui.fragment.RelatedSearchLayout;

/* loaded from: classes22.dex */
public final class FeedBottomVisionSearchEntrancePresenter extends FeedKtAsyncPresenter {
    public final String q = BottomBarName.RELATED_LIVE.getNameValue();
    public RelatedSearchLayout r;
    public InterfaceC1334560kix s;

    /* renamed from: t, reason: collision with root package name */
    public C1334550kiw f10028t;
    public boolean u;
    public String v;
    public InterfaceC1334580kiz w;
    public boolean x;

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        Task.call(new ACallableS415S0100000_28(this, 12), MobClickHelper.getExecutorService());
    }

    public final String LJJJJLI() {
        String str = this.v;
        if (str != null) {
            return str;
        }
        Intrinsics.throwUninitializedPropertyAccessException("sessionId");
        return null;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().vmOfFragment(FeedItemFragmentVM.class, fragment);
        feedItemFragmentVM.v1.observe(fragment, new AbstractC1321470kNq<C1334550kiw>() { // from class: X.0kiu
            @Override // X.AbstractC1321470kNq
            public final void LIZ(C1334550kiw c1334550kiw) {
                C1334550kiw data = c1334550kiw;
                Intrinsics.checkNotNullParameter(data, "data");
                FeedBottomVisionSearchEntrancePresenter feedBottomVisionSearchEntrancePresenter = this.a;
                if (feedBottomVisionSearchEntrancePresenter.x) {
                    feedBottomVisionSearchEntrancePresenter.f10028t = data;
                    if (feedBottomVisionSearchEntrancePresenter.u) {
                        Intrinsics.checkNotNull(data);
                        feedBottomVisionSearchEntrancePresenter.LJJJJLL(data);
                        this.a.u = false;
                    }
                }
            }
        });
        feedItemFragmentVM.b.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.1DpL
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                String aid;
                VisionSearch visionSearch;
                String eventType;
                String title = null;
                if (!bool.booleanValue()) {
                    FeedBottomVisionSearchEntrancePresenter feedBottomVisionSearchEntrancePresenter = this.a;
                    feedBottomVisionSearchEntrancePresenter.w = null;
                    feedBottomVisionSearchEntrancePresenter.x = false;
                    return;
                }
                if (this.a.getQuery().LJJIJIL().getVisibility() != 0) {
                    return;
                }
                if (!C2271821DpJ.LIZ) {
                    FeedBottomVisionSearchEntrancePresenter feedBottomVisionSearchEntrancePresenter2 = this.a;
                    feedBottomVisionSearchEntrancePresenter2.getClass();
                    BusinessComponentServiceUtils.getBusinessBridgeService().LIZ().LJ(feedBottomVisionSearchEntrancePresenter2.getQContext().context());
                }
                Aweme awemeLJJIJLIJ = this.a.LJJIJLIJ();
                String str = "";
                if (awemeLJJIJLIJ == null || (aid = awemeLJJIJLIJ.getAid()) == null) {
                    aid = "";
                }
                FeedBottomVisionSearchEntrancePresenter feedBottomVisionSearchEntrancePresenter3 = this.a;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(C2271821DpJ.LIZJ().getDeviceId());
                sb.append(aid);
                sb.append(System.currentTimeMillis());
                String strRelease = StringBuilderCache.release(sb);
                feedBottomVisionSearchEntrancePresenter3.getClass();
                Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
                feedBottomVisionSearchEntrancePresenter3.v = strRelease;
                FeedBottomVisionSearchEntrancePresenter feedBottomVisionSearchEntrancePresenter4 = this.a;
                feedBottomVisionSearchEntrancePresenter4.x = true;
                VideoItemParams videoItemParamsLJJIZ = feedBottomVisionSearchEntrancePresenter4.LJJIZ();
                if (videoItemParamsLJJIZ != null && (eventType = videoItemParamsLJJIZ.getEventType()) != null) {
                    str = eventType;
                }
                String sessionId = this.a.LJJJJLI();
                Aweme awemeLJJIJLIJ2 = this.a.LJJIJLIJ();
                if (awemeLJJIJLIJ2 != null && (visionSearch = awemeLJJIJLIJ2.getVisionSearch()) != null) {
                    title = visionSearch.getTitle();
                }
                Intrinsics.checkNotNullParameter(sessionId, "sessionId");
                InterfaceC2271681Dp5 interfaceC2271681Dp5LJFF = C2271821DpJ.LJFF();
                C19904312nW c19904312nW = new C19904312nW();
                c19904312nW.LIZJ("group_id", aid);
                c19904312nW.LIZJ("enter_from", str);
                c19904312nW.LIZJ("vs_session_id", sessionId);
                C2271821DpJ.LIZ().LJFF();
                c19904312nW.LIZJ("vs_entrance_type", "trending_line");
                c19904312nW.LIZJ("vs_title", title);
                Map<String, String> map = c19904312nW.LIZ;
                Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
                interfaceC2271681Dp5LJFF.onEventV3("figure_identification_icon_show", map);
            }
        });
        feedItemFragmentVM.x1.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.0kiv
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                boolean zBooleanValue = bool.booleanValue();
                FeedBottomVisionSearchEntrancePresenter feedBottomVisionSearchEntrancePresenter = this.a;
                if (feedBottomVisionSearchEntrancePresenter.x && zBooleanValue) {
                    C1334550kiw c1334550kiw = feedBottomVisionSearchEntrancePresenter.f10028t;
                    feedBottomVisionSearchEntrancePresenter.u = false;
                    if (c1334550kiw == null) {
                        feedBottomVisionSearchEntrancePresenter.u = true;
                    } else {
                        feedBottomVisionSearchEntrancePresenter.LJJJJLL(c1334550kiw);
                        this.a.f10028t = null;
                    }
                }
            }
        });
    }

    public final void LJJJJLL(C1334550kiw c1334550kiw) {
        String aid;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null) {
            aid = awemeLJJIJLIJ.getAid();
        } else {
            aid = null;
        }
        c1334550kiw.LIZJ = aid;
        int intValue = ABManager.getInstance().getIntValue(true, "visual_search_entry", 31744, 1);
        if (intValue != 2 && intValue != 4) {
            getQuery().LJJ(new ALambdaS574S0200000_49(this, c1334550kiw, 18));
        } else {
            getQuery().LJJ(new ALambdaS553S0200000_28(this, c1334550kiw, 42));
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJJL(final QModel qModel) {
        if (qModel == null) {
            return;
        }
        View viewLJJIJIL = getQuery().LJJIJIL();
        Context context = getQContext().context();
        if (context instanceof Activity) {
            HomepageCommonService.LJII().LJJIL();
            View viewFindViewById = ((Activity) context).findViewById(R.id._4vj_res_0x7f0ac80e);
            if (viewFindViewById instanceof RelatedSearchLayout) {
                this.r = (RelatedSearchLayout) viewFindViewById;
            }
        }
        if (this.r != null) {
            getQuery().LJFF(new ACListenerS40S0200000_28(viewLJJIJIL, this, 8));
            this.s = new InterfaceC1334560kix() { // from class: X.0kit
                @Override // X.InterfaceC1334560kix
                public final int LIZJ() {
                    HomepageCommonService.LJII().LJJIL();
                    return R.id._4vj_res_0x7f0ac80e;
                }

                @Override // X.InterfaceC1334560kix
                public final void LIZ() {
                    QModel qModel2 = qModel;
                    Intrinsics.checkNotNull(qModel2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.model.VideoItemParams");
                    VideoItemParams videoItemParams = (VideoItemParams) qModel2;
                    if (videoItemParams.feedItemFragment.getActivity() == null) {
                        return;
                    }
                    QContext qContext = this.LIZ.getQContext();
                    C1025120cfr feedItemFragment = videoItemParams.feedItemFragment;
                    Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                    ((FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment)).x1.postValue(Boolean.TRUE);
                }

                @Override // X.InterfaceC1334560kix
                public final void LIZIZ() {
                    Intent intent = new Intent("android.intent.action.USER_PRESENT");
                    intent.putExtra("enter_from", "related_keyword_general_search");
                    LocalBroadcastManager.getInstance(this.LIZ.getQContext().context()).sendBroadcast(intent);
                    this.LIZ.LJJIL().bl1(null, "video_resume_play");
                }

                @Override // X.InterfaceC1334560kix
                public final void LIZLLL(FragmentActivity activity, boolean z) {
                    Intrinsics.checkNotNullParameter(activity, "activity");
                    if (BusinessComponentServiceUtils.getBusinessBridgeService().LIZ().LIZLLL()) {
                        if (z && !(activity instanceof AppMonitor.IHomeActivity)) {
                            if (!activity.isFinishing()) {
                                activity.finish();
                            }
                            this.LIZ.getClass();
                            Activity[] activityStack = ActivityStack.getActivityStack();
                            Intrinsics.checkNotNullExpressionValue(activityStack, "getActivityStack(...)");
                            List listReversed = ArraysKt___ArraysKt.reversed(activityStack);
                            int size = listReversed.size();
                            for (int i = 0; i < size; i++) {
                                Activity activity2 = (Activity) listReversed.get(i);
                                if (!(activity2 instanceof AppMonitor.IHomeActivity) && !activity2.isFinishing()) {
                                    activity2.finish();
                                }
                            }
                        } else {
                            BusinessComponentServiceUtils.getBusinessBridgeService().LIZ().LIZIZ(this.LIZ.getQContext().context());
                            activity.onBackPressed();
                        }
                        LIZIZ();
                        return;
                    }
                    BusinessComponentServiceUtils.getBusinessBridgeService().LIZ().LIZIZ(this.LIZ.getQContext().context());
                    activity.onBackPressed();
                    LIZIZ();
                }
            };
            if (!C2271821DpJ.LIZ) {
                BusinessComponentServiceUtils.getBusinessBridgeService().LIZ().LJ(getQContext().context());
            }
        }
        VideoItemParams videoItemParams = (VideoItemParams) qModel;
        Intrinsics.checkNotNullParameter(videoItemParams, "<set-?>");
        this.k = videoItemParams;
    }
}
