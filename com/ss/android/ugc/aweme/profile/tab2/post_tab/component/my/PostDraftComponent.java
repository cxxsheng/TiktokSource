package com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my;

import O.O;
import X.C0O4K;
import X.C10N8;
import X.C10NB;
import X.C10XF;
import X.C10XG;
import X.C16EX;
import X.C19305510Xy;
import X.C1DZD;
import X.C216200lh;
import X.InterfaceC19307810Yv;
import X.InterfaceC19501011Bd;
import X.InterfaceC19509511Ek;
import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRouter;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.draft.model.AwemeDraft;
import com.ss.android.ugc.aweme.experiment.ProfileDraftAndPrivateEntranceExp;
import com.ss.android.ugc.aweme.framework.services.dyext.AsyncService;
import com.ss.android.ugc.aweme.framework.services.dyext.ServiceManagerExt;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import com.ss.android.ugc.aweme.profile.experiment.ProfilePostTabEmptyTaskGuideExp;
import com.ss.android.ugc.aweme.profile.model.ChallengeGuider;
import com.ss.android.ugc.aweme.profile.model.ProfileStripePositionViewModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaLog;
import com.ss.android.ugc.aweme.profile.tab.AbsTabComponent;
import com.ss.android.ugc.aweme.profile.tab.TabPageState;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostAwemeAdapter;
import com.ss.android.ugc.aweme.profile.tab2.post_tab.PostTabFragment2;
import com.ss.android.ugc.aweme.profile.viewmodel.ProfileViewModel;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher;
import com.ss.android.ugc.aweme.utils.DebounceOnClickListener;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.ALambdaS125S0110000_12;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS949S0100000_12;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;

/* loaded from: classes33.dex */
public final class PostDraftComponent extends AbsTabComponent implements InterfaceC19509511Ek {
    public static final /* synthetic */ Collection k;
    public boolean f;
    public C10XF g;
    public C10NB h;
    public boolean e = true;
    public boolean i = true;
    public final PostDraftComponent$mDraftDataCallback$1 j = new IDraftDataWatcher.DraftDataCallbackAdapter() { // from class: com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostDraftComponent$mDraftDataCallback$1
        @Override // com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher.DraftDataCallbackAdapter, com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher.DraftDataCallback
        public final void onDraftUpdate(AwemeDraft draft) {
            Intrinsics.checkNotNullParameter(draft, "draft");
            PostDraftComponent postDraftComponent = this.LIZ;
            postDraftComponent.getClass();
            IExternalService iExternalService = (IExternalService) ServiceManagerExt.getOrNull(IExternalService.class);
            if (iExternalService != null) {
                iExternalService.draftService().queryFirstNormalDraftAsync(new ALambdaS896S0100000_12(postDraftComponent, 725));
            }
        }

        /* JADX WARN: Type inference failed for: r0v4, types: [T, kotlin.Unit] */
        @Override // com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher.DraftDataCallbackAdapter, com.ss.android.ugc.aweme.services.draft.IDraftDataWatcher.DraftDataCallback
        public final void onDraftDelete(List<? extends AwemeDraft> drafts, boolean z) {
            Intrinsics.checkNotNullParameter(drafts, "drafts");
            PostDraftComponent postDraftComponent = this.LIZ;
            CallScope callScope = new CallScope();
            AwemePaasTargetUtilsKt.getCurrentAppTarget();
            if (!callScope.getHasMatched()) {
                CallResult callResult = callScope.getCallResult();
                Hive.INSTANCE.loadServiceByUser(IExternalService.class, "onDraftDelete", new ALambdaS949S0100000_12(postDraftComponent, 45));
                callResult.value = Unit.INSTANCE;
            }
            callScope.getCallResult();
        }
    };

    static {
        ArrayList arrayList = new ArrayList(7);
        k = arrayList;
        arrayList.add(new C0O4K(101, 0, TabPageState.ON_CREATE, false, "onCreate"));
        arrayList.add(new C0O4K(102, 0, TabPageState.ON_CREATE_VIEW, false, "onCreateView"));
        arrayList.add(new C0O4K(103, 0, TabPageState.ON_VIEW_CREATED, false, "onViewCreated"));
        arrayList.add(new C0O4K(104, 0, TabPageState.ON_RESUME, false, "onResume"));
        arrayList.add(new C0O4K(105, 0, TabPageState.ON_DESTROY_VIEW, false, "onDestroyView"));
        arrayList.add(new C0O4K(106, 0, TabPageState.USER_VISIBLE_HINT, false, "onUserVisibleHint"));
        arrayList.add(new C0O4K(107, -100, TabPageState.LOAD_FULL_USER, false, "onSetUser"));
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final Collection<C0O4K<TabPageState>> getComponentMessages() {
        return k;
    }

    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent, X.C0O4J
    public final String key() {
        return "PostDraftComponent";
    }

    @Override // X.InterfaceC19509511Ek
    public final void Ae0() throws Throwable {
        C10NB c10nb = this.h;
        if (c10nb != null) {
            c10nb.LIZJ();
        }
    }

    @Override // X.InterfaceC19509511Ek
    public final void X01() {
        C10NB c10nb = this.h;
        if (c10nb != null) {
            c10nb.LIZ();
        }
    }

    public final void LJIILIIL() {
        C1DZD c1dzdPy;
        PostAwemeAdapter awemeAdapter;
        InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
        if (interfaceC19307810Yv != null && (c1dzdPy = interfaceC19307810Yv.py()) != null && (awemeAdapter = c1dzdPy.getAwemeAdapter()) != null && awemeAdapter.LLZIL()) {
            ServiceManagerExt.loadPlugin("m.l.plugin.tools_plugin", null).then(AFLambdaS365S0000000_12.get$arr$(613));
        }
    }

    @Override // X.InterfaceC19509511Ek
    public final int j7() {
        View view;
        C10XF c10xf = this.g;
        if (c10xf != null) {
            c10xf.isShowing();
        }
        C10NB c10nb = this.h;
        if (c10nb != null) {
            View view2 = c10nb.LIZJ;
            ViewParent parent = null;
            if (view2 != null) {
                parent = view2.getParent();
            }
            if (parent != null || ((view = c10nb.LIZLLL) != null && view.getParent() != null)) {
                if (this.h == null) {
                    return 0;
                }
                return (int) UIUtils.dip2Px(AppContextManager.INSTANCE.getApplicationContext(), 180.0f);
            }
            return -1;
        }
        return -1;
    }

    public final void LJIIJ() throws Throwable {
        C1DZD c1dzdPy;
        int i;
        C19305510Xy.LIZ("PostDraftComponent <hideDraftBox> start");
        InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
        if (interfaceC19307810Yv != null && (c1dzdPy = interfaceC19307810Yv.py()) != null) {
            PostAwemeAdapter awemeAdapter = c1dzdPy.getAwemeAdapter();
            ProfileViewModel profileViewModelMh = c1dzdPy.Mh();
            if (awemeAdapter != null) {
                C19305510Xy.LIZ("PostAwemeAdapter <hideDraftBox> start");
                int iLLLZL = awemeAdapter.LLLZL();
                if (iLLLZL >= 0) {
                    int i2 = 0;
                    i = -1;
                    while (true) {
                        if (!ProfileDraftAndPrivateEntranceExp.LIZIZ ? awemeAdapter.getItemViewType(i2) == 1 : awemeAdapter.getItemViewType(i2) == 23) {
                            i = i2;
                        }
                        if (i2 == iLLLZL) {
                            break;
                        } else {
                            i2++;
                        }
                    }
                } else {
                    i = -1;
                }
                awemeAdapter.M = false;
                awemeAdapter.P = null;
                if (i != -1) {
                    C19305510Xy.LIZ("PostAwemeAdapter <hideDraftBox> notifyItemRemoved");
                    if (awemeAdapter.j()) {
                        awemeAdapter.notifyItemChanged(i);
                    } else {
                        awemeAdapter.notifyItemRemoved(i);
                    }
                }
                C19305510Xy.LIZ("PostAwemeAdapter <hideDraftBox> end");
                if (profileViewModelMh != null) {
                    profileViewModelMh.el1(false);
                }
                n50(awemeAdapter, profileViewModelMh, this.b);
                q10(awemeAdapter, this.b);
            }
        }
        C19305510Xy.LIZ("PostDraftComponent <hideDraftBox> end");
    }

    @Override // X.InterfaceC19509511Ek
    public final void N21(boolean z) {
        IPostDraftFlavorAdapter iPostDraftFlavorAdapterLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPostDraftFlavorAdapter.class, false);
        if (serviceFromMap != null) {
            iPostDraftFlavorAdapterLIZIZ = (IPostDraftFlavorAdapter) serviceFromMap;
        } else {
            iPostDraftFlavorAdapterLIZIZ = PostDraftFlavorAdapterDefault.LIZIZ();
        }
        iPostDraftFlavorAdapterLIZIZ.LIZ(new ALambdaS125S0110000_12(this, z, 4), z);
        C19305510Xy.LIZ("PostDraftComponent <showDraftBox> done");
    }

    public static void LJIIL(long j) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("type", "load_entrance");
        eventMapBuilderNewBuilder.appendParam("duration", j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("tool_performance_draft_entrance", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostDraftComponent", "com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostDraftComponent", "mobEntranceLoad", "(J)V", "0");
    }

    @Subscribe
    public final void onPublishStatusUpdate(C16EX event) throws Throwable {
        C1DZD c1dzdPy;
        Intrinsics.checkNotNullParameter(event, "event");
        PandaLog.LIZLLL("PostTabFragment2TAG", "onPublishStatusUpdate()");
        if (event.LIZ == 9) {
            C19305510Xy.LIZ("PostDraftComponent <onPublishStatusUpdate> PUBLISH_FAILED");
            N21(false);
        }
        if (event.LIZ == 2) {
            C19305510Xy.LIZ("PostDraftComponent <onPublishStatusUpdate> PUBLISH_START");
            N21(false);
        }
        InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
        if (interfaceC19307810Yv != null && (c1dzdPy = interfaceC19307810Yv.py()) != null) {
            PostAwemeAdapter awemeAdapter = c1dzdPy.getAwemeAdapter();
            ProfileViewModel profileViewModelMh = c1dzdPy.Mh();
            if (awemeAdapter != null) {
                n50(awemeAdapter, profileViewModelMh, this.b);
                Intrinsics.checkNotNull(awemeAdapter);
                q10(awemeAdapter, this.b);
            }
        }
    }

    public static boolean LJIIIZ(User user, PostAwemeAdapter postAwemeAdapter) {
        int basicItemCount;
        if (user == null || postAwemeAdapter == null || user.getAwemeCount() > 0) {
            return false;
        }
        if (C216200lh.LIZ) {
            basicItemCount = postAwemeAdapter.LLLZZ();
        } else {
            basicItemCount = postAwemeAdapter.getBasicItemCount();
        }
        if (postAwemeAdapter.LLZIL() || postAwemeAdapter.j() || basicItemCount > 0) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILJJIL(com.ss.android.ugc.aweme.draft.model.AwemeDraft r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 385
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostDraftComponent.LJIILJJIL(com.ss.android.ugc.aweme.draft.model.AwemeDraft, boolean):void");
    }

    @Override // X.InterfaceC19509511Ek
    public final void q10(PostAwemeAdapter postAwemeAdapter, Fragment fragment) throws Throwable {
        PostTabFragment2 postTabFragment2;
        final C10NB c10nb;
        User curUser;
        final Context context;
        Fragment parentFragment;
        boolean z = false;
        if (LJIIIZ(AccountProxyService.userService().getCurUser(), postAwemeAdapter)) {
            ProfileStripePositionViewModel.Companion.getClass();
            ProfileStripePositionViewModel profileStripePositionViewModelLIZ = ProfileStripePositionViewModel.Companion.LIZ(fragment);
            if (profileStripePositionViewModelLIZ != null) {
                profileStripePositionViewModelLIZ.al1(true);
            }
            if (postAwemeAdapter != null) {
                postAwemeAdapter.setShowFooter(false);
            }
        } else {
            ProfileStripePositionViewModel.Companion.getClass();
            ProfileStripePositionViewModel profileStripePositionViewModelLIZ2 = ProfileStripePositionViewModel.Companion.LIZ(fragment);
            if (profileStripePositionViewModelLIZ2 != null) {
                profileStripePositionViewModelLIZ2.al1(false);
            }
            if (postAwemeAdapter != null) {
                postAwemeAdapter.setShowFooter(true);
            }
        }
        if (ProfilePostTabEmptyTaskGuideExp.LIZIZ()) {
            C10XG c10xg = (C10XG) LIZJ(C10XG.class);
            if (LJIIIZ(AccountProxyService.userService().getCurUser(), postAwemeAdapter)) {
                if (c10xg != null) {
                    c10xg.ui0();
                    return;
                }
                return;
            } else {
                if (c10xg == null) {
                    return;
                }
                c10xg.d51();
                return;
            }
        }
        if (this.h == null) {
            return;
        }
        InterfaceC19307810Yv interfaceC19307810Yv = (InterfaceC19307810Yv) LIZJ(InterfaceC19307810Yv.class);
        Integer numValueOf = null;
        if (interfaceC19307810Yv != null) {
            Fragment fragment2 = this.b;
            if (fragment2 != null) {
                parentFragment = fragment2.getParentFragment();
            } else {
                parentFragment = null;
            }
            Fragment fragmentVW0 = interfaceC19307810Yv.VW0(parentFragment);
            if (fragmentVW0 != null) {
                fragmentVW0.getUserVisibleHint();
            }
        }
        if ((fragment instanceof PostTabFragment2) && (postTabFragment2 = (PostTabFragment2) fragment) != null && (c10nb = this.h) != null && (curUser = AccountProxyService.userService().getCurUser()) != null) {
            if (curUser.getAwemeCount() > 0) {
                String strLIZIZ = FunctoolsKt.LIZIZ(c10nb);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("user.awemeCount:");
                sb.append(curUser.getAwemeCount());
                ALog.i(strLIZIZ, StringBuilderCache.release(sb));
                c10nb.LIZ();
            } else if (postAwemeAdapter != null && (postAwemeAdapter.LLZIL() || postAwemeAdapter.LLLZZ() > 0)) {
                c10nb.LIZ();
            } else {
                c10nb.LJIIJ = curUser.getChallengeGuider();
                DmtStatusView dmtStatusView = postTabFragment2.l;
                if (dmtStatusView == null) {
                    c10nb.LIZIZ();
                } else {
                    String strLIZIZ2 = FunctoolsKt.LIZIZ(c10nb);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("fragment.mStatusView.visibility == View.VISIBLE:");
                    if (dmtStatusView.getVisibility() == 0) {
                        z = true;
                    }
                    sb2.append(z);
                    sb2.append(", fragment.mStatusView.isShowingEmpty:");
                    sb2.append(dmtStatusView.isShowingEmpty());
                    sb2.append(", fragment.mStatusView.parent:");
                    sb2.append(dmtStatusView.getParent());
                    sb2.append(", fragment.mTabPageRoot.childCount:");
                    ViewGroup viewGroup = postTabFragment2.f4742m;
                    if (viewGroup != null) {
                        numValueOf = Integer.valueOf(viewGroup.getChildCount());
                    }
                    sb2.append(numValueOf);
                    ALog.i(strLIZIZ2, StringBuilderCache.release(sb2));
                    if (dmtStatusView.getVisibility() == 0) {
                        if (dmtStatusView.isShowingEmpty() || C10N8.LIZ(postTabFragment2)) {
                            c10nb.LIZIZ();
                            dmtStatusView.setVisibility(8);
                        }
                    } else {
                        c10nb.LIZIZ();
                    }
                }
                if (c10nb.LIZJ != null && c10nb.LJIIIZ != null && (context = c10nb.LIZIZ.get()) != null) {
                    DebounceOnClickListener debounceOnClickListener = new DebounceOnClickListener() { // from class: com.ss.android.ugc.aweme.profile.ui.PostEmptyProfileGuideManager$guideClick$clickEvent$1
                        @Override // com.ss.android.ugc.aweme.utils.DebounceOnClickListener
                        public final void doClick(View view) {
                            String challengeType;
                            try {
                                AsyncService<IExternalService> asyncServiceAsyncSpi = IExternalService.Companion.asyncSpi(null);
                                asyncServiceAsyncSpi.withDialog(context);
                                asyncServiceAsyncSpi.execute(AFLambdaS365S0000000_12.get$arr$(614));
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.ui.PostEmptyProfileGuideManager$guideClick$clickEvent$1", "docl", "java/lang/Exception", ProfileManager.VERSION);
                                ALog.i(FunctoolsKt.LIZIZ(this), O.C("clear challenge failed: ", e.getMessage()));
                            }
                            SmartRouter.buildRoute(context, c10nb.LJIIIZ).open();
                            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                            ChallengeGuider challengeGuider = c10nb.LJIIJ;
                            if (challengeGuider == null || (challengeType = challengeGuider.getChallengeType()) == null) {
                                challengeType = "";
                            }
                            eventMapBuilderNewBuilder.appendParam("type", challengeType);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("personal_homepage_answer_click", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.ui.PostEmptyProfileGuideManager", "com.ss.android.ugc.aweme.profile.ui.PostEmptyProfileGuideManager$guideClick$clickEvent$1", "doClick", "(Landroid/view/View;)V", "0");
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        {
                            super(800L);
                        }
                    };
                    View view = c10nb.LJFF;
                    if (view != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, debounceOnClickListener);
                    }
                    TextView textView = c10nb.LJI;
                    if (textView != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(textView, debounceOnClickListener);
                    }
                    View view2 = c10nb.LJIIIIZZ;
                    if (view2 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view2, debounceOnClickListener);
                    }
                }
            }
        }
        InterfaceC19501011Bd interfaceC19501011Bd = (InterfaceC19501011Bd) LIZJ(InterfaceC19501011Bd.class);
        if (interfaceC19501011Bd == null) {
            return;
        }
        interfaceC19501011Bd.lJ();
    }

    @Override // X.InterfaceC19509511Ek
    public final void n50(PostAwemeAdapter postAwemeAdapter, ProfileViewModel profileViewModel, Fragment fragment) {
        if (this.g == null) {
            return;
        }
        if (fragment != null && fragment.getUserVisibleHint() && this.i) {
            this.i = false;
        }
        C10XF c10xf = this.g;
        if (c10xf != null) {
            c10xf.LIZ(postAwemeAdapter, profileViewModel);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0091  */
    /* JADX WARN: Type inference failed for: r0v67, types: [T, X.10XE] */
    @Override // com.ss.android.ugc.aweme.profile.tab.AbsTabComponent
    /* renamed from: LJIIIIZZ */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void run(int r8, com.ss.android.ugc.aweme.profile.tab.TabPageState r9, android.os.Bundle r10, X.C039G r11, boolean r12) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 470
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.profile.tab2.post_tab.component.my.PostDraftComponent.run(int, com.ss.android.ugc.aweme.profile.tab.TabPageState, android.os.Bundle, X.039G, boolean):void");
    }
}
