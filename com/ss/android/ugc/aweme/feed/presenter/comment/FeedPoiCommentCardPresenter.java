package com.ss.android.ugc.aweme.feed.presenter.comment;

import X.AbstractC1321470kNq;
import X.AnonymousClass1618;
import X.AnonymousClass1662;
import X.C1002310c54;
import X.C1025120cfr;
import X.C1035700cwv;
import X.C1036190cxi;
import X.C1357405Cv;
import X.C13KT;
import X.C1494905mS;
import X.C161I;
import X.C161J;
import X.C1670270tSQ;
import X.InterfaceC1670530tSq;
import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.ViewModelProviders;
import androidx.recyclerview.widget.RecyclerView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.feed.cleanmode.CleanModeCommand;
import com.ss.android.ugc.aweme.feed.component.PoiRateEntryScoreIconView;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.presenter.comment.FeedPoiCommentCardPresenter;
import com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.kiwi.presenter.QContext;
import com.ss.android.ugc.aweme.kiwi.util.AsyncQuery;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.poi.PoiServiceImpl;
import com.ss.android.ugc.aweme.poi.model.PoiAwemeTagRateCardStruct;
import com.ss.android.ugc.aweme.poi.model.PoiBizStruct;
import com.ss.android.ugc.aweme.poi.model.PoiStruct;
import com.ss.android.ugc.aweme.poi.model.PoiTagRateGradeStruct;
import com.ss.android.ugc.aweme.poi.service.IPoiService;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.DelegateAnimatorListener;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS316S0300000_42;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.ALambdaS926S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes38.dex */
public final class FeedPoiCommentCardPresenter extends FeedKtAsyncPresenter {
    public C161I B;
    public boolean D;
    public final CleanModeCommand E;
    public final C1035700cwv F;
    public final C161J G;
    public final Function1<PoiTagRateGradeStruct, Unit> H;
    public FrameLayout q;
    public DmtTextView r;
    public DmtTextView s;

    /* renamed from: t, reason: collision with root package name */
    public RemoteImageView f10009t;
    public LinearLayout u;
    public C1357405Cv v;
    public RecyclerView w;
    public PoiRateEntryScoreIconView x;
    public DmtTextView y;
    public boolean z;
    public String A = AnonymousClass1662.LIZIZ().LIZ();
    public final C13KT C = new C13KT();

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJJ() {
        EventBusWrapper.unregister(this);
        C161I c161i = this.B;
        if (c161i != null) {
            AsyncQuery query = getQuery();
            Intrinsics.checkNotNullParameter(query, "query");
            query.LJJ(new ALambdaS873S0100000_42(c161i, 202));
            c161i.LIZLLL = false;
            c161i.LJ = false;
        }
    }

    /* JADX WARN: Type inference failed for: r0v16, types: [X.0cwv] */
    /* JADX WARN: Type inference failed for: r0v17, types: [X.161J] */
    public FeedPoiCommentCardPresenter() {
        CleanModeCommand cleanModeCommand = new CleanModeCommand(true, "FeedPoiCommentCardPresenter");
        cleanModeCommand.LIZLLL();
        cleanModeCommand.LIZ();
        cleanModeCommand.LIZJ();
        cleanModeCommand.LJIIIIZZ(CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(R.id.ihc), Integer.valueOf(R.id.b3i), Integer.valueOf(R.id.igb), Integer.valueOf(R.id.t_f_res_0x7f0a8546), Integer.valueOf(R.id.t___res_0x7f0a84ed)}));
        this.E = cleanModeCommand;
        this.F = new AnimatorListenerAdapter() { // from class: X.0cwv
            public DelegateAnimatorListener _d_p;

            @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
            public final void onAnimationEnd(Animator animation) {
                String aid;
                Intrinsics.checkNotNullParameter(animation, "animation");
                if (this.a.LJJJ() && this.a.LJJIZ().feedItemFragment != null && !this.a.LJJIZ().feedItemFragment.isDetached()) {
                    QContext qContext = this.a.getQContext();
                    C1025120cfr feedItemFragment = this.a.LJJIZ().feedItemFragment;
                    Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
                    QLiveData<String> qLiveData = ((FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment)).P2;
                    Aweme awemeLJJIJLIJ = this.a.LJJIJLIJ();
                    if (awemeLJJIJLIJ == null || (aid = awemeLJJIJLIJ.getAid()) == null) {
                        aid = "";
                    }
                    qLiveData.setValue(aid);
                    if (Intrinsics.areEqual(this.a.LJJIZ().getEventType(), "personal_homepage")) {
                        FrameLayout frameLayout = this.a.q;
                        if (frameLayout == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("poiCommentLayout");
                            frameLayout = null;
                        }
                        frameLayout.setVisibility(8);
                        FeedPoiCommentCardPresenter feedPoiCommentCardPresenter = this.a;
                        feedPoiCommentCardPresenter.getQuery().LJJ(new ALambdaS855S0100000_24(feedPoiCommentCardPresenter, 524));
                    }
                }
            }
        };
        this.G = new InterfaceC1670530tSq() { // from class: X.161J
            @Override // X.InterfaceC1670530tSq
            public final VideoItemParams LIZ() {
                return this.LIZ.LJJIZ();
            }

            @Override // X.InterfaceC1670530tSq
            public final String LIZIZ() {
                return this.LIZ.A;
            }

            @Override // X.InterfaceC1670530tSq
            public final C13KT LIZJ() {
                return this.LIZ.C;
            }

            @Override // X.InterfaceC1670530tSq
            public final QContext LIZLLL() {
                return this.LIZ.getQContext();
            }

            @Override // X.InterfaceC1670530tSq
            public final Aweme LJ() {
                return this.LIZ.LJJIJLIJ();
            }
        };
        this.H = new ALambdaS926S0100000_42(this, 225);
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJIL() {
        PoiBizStruct poiBizStruct;
        PoiAwemeTagRateCardStruct poiAwemeTagRateCardStruct;
        PoiAwemeTagRateCardStruct poiAwemeTagRateCardStruct2;
        PoiBizStruct poiBizStruct2;
        PoiBizStruct poiBizStruct3;
        IKitViewService iKitViewService;
        String aid;
        this.A = AnonymousClass1662.LIZIZ().LIZ();
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (poiBizStruct = awemeLJJIJLIJ.getPoiBizStruct()) != null && poiBizStruct.getPoiAwemeTagRateCardStruct() != null) {
            if (Intrinsics.areEqual(LJJIZ().getEventType(), "personal_homepage")) {
                IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
                Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                if (awemeLJJIJLIJ2 == null || (aid = awemeLJJIJLIJ2.getAid()) == null) {
                    aid = "";
                }
                if (!iPoiServiceLLJJJJLIIL.LLJJIII(aid)) {
                    getQuery().LJJ(new ALambdaS855S0100000_24(this, 522));
                    return;
                }
            }
            C161I c161i = this.B;
            if (c161i != null) {
                C13KT c13ktLIZ = c161i.LIZ();
                c13ktLIZ.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("card_tech_type", "Lynx");
                c13ktLIZ.LIZIZ = System.currentTimeMillis();
                c13ktLIZ.LIZIZ("card_selected", linkedHashMap);
                PoiCommentLynxCard poiCommentLynxCard = c161i.LIZIZ;
                if (poiCommentLynxCard != null && (iKitViewService = poiCommentLynxCard.b) != null) {
                    iKitViewService.sendEvent("on_page_selected", null);
                }
            }
            Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
            if (awemeLJJIJLIJ3 != null && (poiBizStruct3 = awemeLJJIJLIJ3.getPoiBizStruct()) != null) {
                poiAwemeTagRateCardStruct = poiBizStruct3.getPoiAwemeTagRateCardStruct();
            } else {
                poiAwemeTagRateCardStruct = null;
            }
            if (!AnonymousClass1618.LIZIZ(poiAwemeTagRateCardStruct)) {
                C13KT c13kt = this.C;
                c13kt.getClass();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("card_tech_type", "Native");
                c13kt.LIZIZ = System.currentTimeMillis();
                c13kt.LIZIZ("card_selected", linkedHashMap2);
            }
            if (this.D) {
                Aweme awemeLJJIJLIJ4 = LJJIJLIJ();
                if (awemeLJJIJLIJ4 != null && (poiBizStruct2 = awemeLJJIJLIJ4.getPoiBizStruct()) != null) {
                    poiAwemeTagRateCardStruct2 = poiBizStruct2.getPoiAwemeTagRateCardStruct();
                } else {
                    poiAwemeTagRateCardStruct2 = null;
                }
                if (!AnonymousClass1618.LIZIZ(poiAwemeTagRateCardStruct2)) {
                    LJJJJLL("show_comment_bar", null);
                    LJJJJZ("show_to_comment_entrance", null);
                }
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJIJL() {
        IKitViewService iKitViewService;
        C161I c161i = this.B;
        if (c161i != null) {
            PoiCommentLynxCard poiCommentLynxCard = c161i.LIZIZ;
            Float fValueOf = null;
            if (poiCommentLynxCard != null && (iKitViewService = poiCommentLynxCard.b) != null) {
                iKitViewService.sendEvent("on_page_unselected", null);
            }
            FrameLayout frameLayout = c161i.LIZJ;
            if (frameLayout == null || frameLayout.getVisibility() != 8) {
                FrameLayout frameLayout2 = c161i.LIZJ;
                if (frameLayout2 != null) {
                    fValueOf = Float.valueOf(frameLayout2.getAlpha());
                }
                if (!Intrinsics.areEqual(fValueOf, 0.0f)) {
                    return;
                }
            }
            C13KT c13ktLIZ = c161i.LIZ();
            boolean z = c161i.LJI;
            boolean z2 = c161i.LJII;
            boolean z3 = c161i.LJIIIIZZ;
            c13ktLIZ.getClass();
            String strRelease = "";
            if (z2) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("");
                sb.append(" card load fail");
                strRelease = StringBuilderCache.release(sb);
            }
            if (z3) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(strRelease);
                sb2.append("; card is not ready");
                strRelease = StringBuilderCache.release(sb2);
            }
            if (z) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(strRelease);
                sb3.append("; user hide card");
                strRelease = StringBuilderCache.release(sb3);
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("fail_reason", strRelease);
            c13ktLIZ.LIZIZ("card_show_fail", linkedHashMap);
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        QContext qContext = getQContext();
        C1025120cfr feedItemFragment = LJJIZ().feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment, "feedItemFragment");
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) qContext.vmOfFragment(FeedItemFragmentVM.class, feedItemFragment);
        QLiveData<Boolean> qLiveData = feedItemFragmentVM.y2;
        C1025120cfr feedItemFragment2 = LJJIZ().feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment2, "feedItemFragment");
        qLiveData.observe(feedItemFragment2, new AbstractC1321470kNq<Boolean>() { // from class: X.0cv7
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Boolean bool) {
                String aid;
                String aid2;
                if (bool.booleanValue()) {
                    if (Intrinsics.areEqual(this.a.LJJIZ().getEventType(), "personal_homepage")) {
                        IPoiService iPoiServiceLLJJJJLIIL = PoiServiceImpl.LLJJJJLIIL();
                        Aweme awemeLJJIJLIJ = this.a.LJJIJLIJ();
                        String str = "";
                        if (awemeLJJIJLIJ == null || (aid = awemeLJJIJLIJ.getAid()) == null) {
                            aid = "";
                        }
                        if (iPoiServiceLLJJJJLIIL.LLJJIII(aid)) {
                            IPoiService iPoiServiceLLJJJJLIIL2 = PoiServiceImpl.LLJJJJLIIL();
                            Aweme awemeLJJIJLIJ2 = this.a.LJJIJLIJ();
                            if (awemeLJJIJLIJ2 != null && (aid2 = awemeLJJIJLIJ2.getAid()) != null) {
                                str = aid2;
                            }
                            iPoiServiceLLJJJJLIIL2.LLI(str);
                            FeedPoiCommentCardPresenter feedPoiCommentCardPresenter = this.a;
                            feedPoiCommentCardPresenter.getQuery().LJJ(new ALambdaS855S0100000_24(feedPoiCommentCardPresenter, 523));
                        }
                    }
                    FeedPoiCommentCardPresenter feedPoiCommentCardPresenter2 = this.a;
                    feedPoiCommentCardPresenter2.getQuery().LJJ(new ALambdaS873S0100000_42(feedPoiCommentCardPresenter2, CameraPositionSearchWaitTime.DEFAULT));
                }
            }
        });
        QLiveData<Integer> qLiveData2 = feedItemFragmentVM.e;
        C1025120cfr feedItemFragment3 = LJJIZ().feedItemFragment;
        Intrinsics.checkNotNullExpressionValue(feedItemFragment3, "feedItemFragment");
        qLiveData2.observe(feedItemFragment3, new AbstractC1321470kNq<Integer>() { // from class: X.0cv6
            @Override // X.AbstractC1321470kNq
            public final void LIZ(Integer num) {
                FrameLayout frameLayout;
                if (num.intValue() == 2 && (frameLayout = this.a.q) != null && frameLayout.getVisibility() == 0 && Intrinsics.areEqual(this.a.LJJIZ().getEventType(), "personal_homepage")) {
                    FeedPoiCommentCardPresenter feedPoiCommentCardPresenter = this.a;
                    if (feedPoiCommentCardPresenter.D) {
                        feedPoiCommentCardPresenter.getQuery().LJJ(new ALambdaS855S0100000_24(feedPoiCommentCardPresenter, 523));
                    }
                }
            }
        });
    }

    public final void LJJJJLI(VideoItemParams videoItemParams) {
        PoiAwemeTagRateCardStruct poiAwemeTagRateCardStruct;
        String str;
        PoiStruct poiStruct;
        String aid;
        PoiBizStruct poiBizStruct;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (poiBizStruct = awemeLJJIJLIJ.getPoiBizStruct()) != null) {
            poiAwemeTagRateCardStruct = poiBizStruct.getPoiAwemeTagRateCardStruct();
        } else {
            poiAwemeTagRateCardStruct = null;
        }
        if (!AnonymousClass1618.LIZIZ(poiAwemeTagRateCardStruct)) {
            LJJJJLL("close_comment_bar", null);
        }
        Aweme aweme = videoItemParams.getAweme();
        if (aweme != null && (aid = aweme.getAid()) != null) {
            PoiServiceImpl.LLJJJJLIIL().LJJI(aid);
        }
        if (Intrinsics.areEqual(LJJIZ().getEventType(), "poi_page") || Intrinsics.areEqual(LJJIZ().getEventType(), "personal_homepage")) {
            Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
            if (awemeLJJIJLIJ2 != null && (poiStruct = awemeLJJIJLIJ2.getPoiStruct()) != null) {
                str = poiStruct.poiId;
            } else {
                str = null;
            }
            C1036190cxi.LIZ(str);
        }
        hideWithAnim(new C1494905mS(null));
    }

    @Subscribe
    public final void hideWithAnim(C1494905mS event) {
        PoiBizStruct poiBizStruct;
        String aid;
        String aid2;
        String str;
        PoiStruct poiStruct;
        Intrinsics.checkNotNullParameter(event, "event");
        String str2 = event.LIZ;
        if (str2 != null) {
            Aweme awemeLJJIJLIJ = LJJIJLIJ();
            if (awemeLJJIJLIJ != null && (poiStruct = awemeLJJIJLIJ.getPoiStruct()) != null) {
                str = poiStruct.poiId;
            } else {
                str = null;
            }
            if (!str2.equals(str)) {
                return;
            }
        }
        if (LJJJ()) {
            FragmentActivity activity = LJJIZ().feedItemFragment.getActivity();
            if (activity == null) {
                return;
            }
            Aweme aweme = ((C1670270tSQ) ViewModelProviders.of(activity).get(C1670270tSQ.class)).e;
            if (aweme != null) {
                aid = aweme.getAid();
            } else {
                aid = null;
            }
            Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
            if (awemeLJJIJLIJ2 != null) {
                aid2 = awemeLJJIJLIJ2.getAid();
            } else {
                aid2 = null;
            }
            if (!Intrinsics.areEqual(aid, aid2)) {
                return;
            }
        }
        Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
        if (awemeLJJIJLIJ3 != null && (poiBizStruct = awemeLJJIJLIJ3.getPoiBizStruct()) != null) {
            poiBizStruct.setPoiAwemeTagRateCardStruct(null);
        }
        this.D = false;
        getQuery().LJJ(new ALambdaS873S0100000_42(this, 199));
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJIL(View view, QModel qModel) {
        Intrinsics.checkNotNullParameter(view, "view");
        EventBusWrapper.register(this);
        getQuery().LJJ(new ALambdaS316S0300000_42(this, qModel, view, 6));
    }

    public final void LJJJJLL(String str, Map<String, String> map) {
        String str2;
        String backendTypeCode;
        String str3;
        PoiBizStruct poiBizStruct;
        PoiAwemeTagRateCardStruct poiAwemeTagRateCardStruct;
        List<PoiTagRateGradeStruct> rateGrade;
        PoiStruct poiStruct;
        PoiStruct poiStruct2;
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LJJIZ().getEventType());
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        Integer numValueOf = null;
        if (awemeLJJIJLIJ != null && (poiStruct2 = awemeLJJIJLIJ.getPoiStruct()) != null) {
            str2 = poiStruct2.poiId;
        } else {
            str2 = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_id", str2);
        Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
        if (awemeLJJIJLIJ2 != null && (poiStruct = awemeLJJIJLIJ2.getPoiStruct()) != null) {
            backendTypeCode = poiStruct.getBackendTypeCode();
        } else {
            backendTypeCode = null;
        }
        eventMapBuilderNewBuilder.appendParam("poi_backend_type", backendTypeCode);
        if (this.z) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        eventMapBuilderNewBuilder.appendParam("has_reward", str3);
        Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
        if (awemeLJJIJLIJ3 != null && (poiBizStruct = awemeLJJIJLIJ3.getPoiBizStruct()) != null && (poiAwemeTagRateCardStruct = poiBizStruct.getPoiAwemeTagRateCardStruct()) != null && (rateGrade = poiAwemeTagRateCardStruct.getRateGrade()) != null) {
            numValueOf = Integer.valueOf(rateGrade.size());
        }
        eventMapBuilderNewBuilder.appendParam("attitude_grades_cnt", numValueOf);
        if (map == null) {
            map = new LinkedHashMap<>();
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(str, mapBuilder);
    }

    public final void LJJJJZ(String str, Map<String, String> map) {
        String str2;
        Integer numValueOf;
        PoiBizStruct poiBizStruct;
        PoiAwemeTagRateCardStruct poiAwemeTagRateCardStruct;
        List<PoiTagRateGradeStruct> rateGrade;
        if (Intrinsics.areEqual(LJJIZ().getEventType(), "personal_homepage")) {
            str2 = "personal_homepage_bar";
        } else {
            str2 = "homepage_familiar_bar";
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("enter_from", LJJIZ().getEventType());
        eventMapBuilderNewBuilder.appendParam("entrance_name", str2);
        eventMapBuilderNewBuilder.appendParam("source_type", 1);
        eventMapBuilderNewBuilder.appendParam("creation_id", this.A);
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (poiBizStruct = awemeLJJIJLIJ.getPoiBizStruct()) != null && (poiAwemeTagRateCardStruct = poiBizStruct.getPoiAwemeTagRateCardStruct()) != null && (rateGrade = poiAwemeTagRateCardStruct.getRateGrade()) != null) {
            numValueOf = Integer.valueOf(rateGrade.size());
        } else {
            numValueOf = null;
        }
        eventMapBuilderNewBuilder.appendParam("attitude_grades_cnt", numValueOf);
        if (map == null) {
            map = new LinkedHashMap<>();
        }
        for (Map.Entry<String, String> entry : map.entrySet()) {
            eventMapBuilderNewBuilder.appendParam(entry.getKey(), entry.getValue());
        }
        Map<String, String> mapBuilder = eventMapBuilderNewBuilder.builder();
        Intrinsics.checkNotNullExpressionValue(mapBuilder, "builder(...)");
        C1002310c54.LIZJ(str, mapBuilder);
    }
}
