package com.ss.android.ugc.aweme.feed.presenter;

import X.AbstractC1321470kNq;
import X.AnonymousClass1164;
import X.C08WD;
import X.C0G0D;
import X.C1105240el5;
import X.C1383990m0g;
import X.C1655810t56;
import X.C1690660tzJ;
import X.C19388010mR;
import X.C19422310ry;
import X.C19423010s5;
import X.C19423110s6;
import X.C19512111Fk;
import X.C816770VuC;
import Y.AUListenerS222S0100000_38;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import android.view.animation.LinearInterpolator;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.bottomaction.BottomActionTracker;
import com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter;
import com.ss.android.ugc.aweme.feed.quick.viewmodel.FeedItemFragmentVM;
import com.ss.android.ugc.aweme.feed.widget.FeedFollowUserBtn;
import com.ss.android.ugc.aweme.following.ui.view.FollowUserBtn;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.aweme.main.IMainActivity;
import com.ss.android.ugc.aweme.profile.model.FollowStatus;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.recommend.reduce.ReduceRecommendDialog;
import com.ss.android.ugc.aweme.service.RelationService;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.KtExtensionsKt;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import com.ss.android.ugc.campaign.api.coin.ICoinShareManagerService;
import com.ss.android.ugc.campaign.coin.task.service.CoinShareManagerServiceImpl;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.ALambdaS563S0200000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes33.dex */
public class FamiliarFollowActionPresenter extends FamiliarFollowButtonPresenter {
    public static final Set<String> B = new LinkedHashSet();
    public static final Map<String, Integer> C = new LinkedHashMap();
    public static final Set<Integer> D = SetsKt__SetsKt.mutableSetOf(1, 11);
    public boolean A;
    public final String w;
    public final HashSet<String> x;
    public final Set<String> y;
    public boolean z;

    public FamiliarFollowActionPresenter() {
        super("not_following_friend_btn");
        this.w = "not_following_friend_btn";
        this.x = new HashSet<>();
        this.y = new LinkedHashSet();
    }

    @Override // com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowButtonPresenter
    public final boolean LJJJLL() {
        String str;
        HashMap<String, String> extra;
        if (Intrinsics.areEqual(LJJIZ().LJJ().getFrom(), "from_relation_list_card")) {
            FeedParam feedParamLJJ = LJJIZ().LJJ();
            if (feedParamLJJ != null && (extra = feedParamLJJ.getExtra()) != null) {
                str = extra.get("relation_post_aweme_scene");
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, "fans_list")) {
                return true;
            }
            return false;
        }
        return false;
    }

    public final boolean LJJZZI() {
        Boolean boolValueOf;
        User author;
        if (SettingsManager.getInstance().getBooleanValue("hide_follow_btn_switch", true) && !LJJJLL()) {
            if (Intrinsics.areEqual(LJJIZ().getEventType(), "homepage_hot") || Intrinsics.areEqual(LJJIZ().getEventType(), "homepage_familiar")) {
                Aweme awemeLJJIJLIJ = LJJIJLIJ();
                if (awemeLJJIJLIJ != null && (author = awemeLJJIJLIJ.getAuthor()) != null) {
                    boolValueOf = Boolean.valueOf(author.hideRecFollowButton);
                } else {
                    boolValueOf = null;
                }
                if (C0G0D.LIZLLL(boolValueOf)) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return false;
    }

    public final void LJJZZIII(boolean z) {
        if (this.w != null && this.A && hasBind()) {
            if (!z || getQuery().LJIIJ(R.id._4qj_res_0x7f0ac743).LJIIZILJ()) {
                this.A = false;
                Lazy lazy = BottomActionTracker.LIZ;
                BottomActionTracker.LIZLLL(this.w, LJJIZ().getAweme(), LJJIZ().getEventType(), null, null, false, null);
            }
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowButtonPresenter
    public void LJJLIIJ(User user) {
        Intrinsics.checkNotNullParameter(user, "user");
        if (user.getUid() != null) {
            ALambdaS563S0200000_38 aLambdaS563S0200000_38 = new ALambdaS563S0200000_38(user, this, 42);
            int i = C19423010s5.LIZLLL;
            C19423110s6.LIZ().LIZIZ();
            C19423110s6.LIZ().LJFF();
            if (!AnonymousClass1164.LIZIZ.LJIIJJI().LJIIIIZZ().isRecUserNewSetting()) {
                C19423010s5 c19423010s5LIZ = C19423110s6.LIZ();
                Intrinsics.areEqual(this.h, "homepage_hot");
                if (c19423010s5LIZ.LIZ() && (ActivityStack.getTopActivity() instanceof IMainActivity)) {
                    Activity topActivity = ActivityStack.getTopActivity();
                    Intrinsics.checkNotNullExpressionValue(topActivity, "getTopActivity(...)");
                    ReduceRecommendDialog reduceRecommendDialog = new ReduceRecommendDialog(topActivity, Intrinsics.areEqual(this.h, "homepage_hot"), 0);
                    reduceRecommendDialog.setCallBack(aLambdaS563S0200000_38);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(reduceRecommendDialog);
                    return;
                }
            }
            aLambdaS563S0200000_38.invoke();
            DmtToast.makeNeutralToast(getQContext().context(), R.string.__res_0x7f11b464).show();
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowButtonPresenter
    public boolean LJJLL(VideoItemParams videoItemParams) {
        boolean z;
        String aid;
        Aweme aweme;
        String aid2;
        Intrinsics.checkNotNullParameter(videoItemParams, "videoItemParams");
        int iLJIILLIIL = RelationService.INSTANCE.feedService().LJIILLIIL(videoItemParams.getAweme(), videoItemParams.getEventType(), new ALambdaS563S0200000_38(this, videoItemParams, 40));
        if (iLJIILLIIL == 0) {
            z = true;
        } else {
            z = false;
        }
        Aweme aweme2 = videoItemParams.getAweme();
        if (aweme2 == null || (aid = aweme2.getAid()) == null) {
            aid = "";
        }
        EventBusWrapper.post(new C1383990m0g(z, aid));
        if (!z && (aweme = videoItemParams.getAweme()) != null && (aid2 = aweme.getAid()) != null && !StringsKt__StringsKt.isBlank(aid2) && !D.contains(Integer.valueOf(iLJIILLIIL))) {
            C.put(aid2, Integer.valueOf(iLJIILLIIL));
        }
        return z;
    }

    @Override // com.ss.android.ugc.aweme.feed.quick.presenter.FeedKtAsyncPresenter
    public final void LJJJI(Fragment fragment) {
        QLiveData<Boolean> qLiveData;
        QLiveData<Integer> qLiveData2;
        QLiveData<C1690660tzJ> qLiveData3;
        QLiveData<Integer> qLiveData4;
        QLiveData<C1690660tzJ> qLiveData5;
        QLiveData<Boolean> qLiveData6;
        QLiveData<Boolean> qLiveData7;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        C1655810t56 c1655810t56 = (C1655810t56) getQContext().asyncVmOfFragment(C1655810t56.class, fragment);
        if (c1655810t56 != null && (qLiveData7 = c1655810t56.a) != null) {
            qLiveData7.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.10s1
                @Override // X.AbstractC1321470kNq
                public final void LIZ(Boolean bool) {
                    String aid;
                    if (bool.booleanValue()) {
                        String eventType = this.a.LJJIZ().getEventType();
                        Aweme awemeLJJIJLIJ = this.a.LJJIJLIJ();
                        if (awemeLJJIJLIJ != null) {
                            aid = awemeLJJIJLIJ.getAid();
                        } else {
                            aid = null;
                        }
                        if (!C19419910ra.LIZ(eventType, aid)) {
                            FamiliarFollowActionPresenter familiarFollowActionPresenter = this.a;
                            C816770VuC.LIZLLL(familiarFollowActionPresenter, familiarFollowActionPresenter.LJJIZ());
                        }
                    }
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM != null && (qLiveData6 = feedItemFragmentVM.s) != null) {
            qLiveData6.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.10rw
                /* JADX WARN: Removed duplicated region for block: B:19:0x007d  */
                @Override // X.AbstractC1321470kNq
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(java.lang.Boolean r4) {
                    /*
                        r3 = this;
                        java.lang.Boolean r4 = (java.lang.Boolean) r4
                        boolean r2 = r4.booleanValue()
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "feedViewPagerPageSelected: data="
                        r1.append(r0)
                        r1.append(r2)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        X.C19419810rZ.LIZ(r0)
                        com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter r0 = r3.a
                        r0.z = r2
                        if (r2 != 0) goto L3c
                        com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r1 = r0.getQuery()
                        r0 = 2131412803(0x7f0ac743, float:1.8446809E38)
                        com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r1 = r1.LJIIJ(r0)
                        r0 = 8
                        r1.LJJIJLIJ(r0)
                        com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter r0 = r3.a
                        java.util.HashSet<java.lang.String> r0 = r0.x
                        r0.clear()
                        com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter r0 = r3.a
                        r0.LJJLIIIJ()
                    L3b:
                        return
                    L3c:
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LJJIJLIJ()
                        if (r0 == 0) goto L3b
                        com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter r0 = r3.a
                        com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.LJJIZ()
                        int r0 = r0.LJIJ()
                        r2 = 0
                        if (r0 != 0) goto L86
                        boolean r0 = X.C19420010rb.LIZ()
                        if (r0 != 0) goto L7d
                        com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter r0 = r3.a
                        java.lang.String r1 = r0.h
                        java.lang.String r0 = "homepage_familiar"
                        boolean r0 = android.text.TextUtils.equals(r1, r0)
                        if (r0 != 0) goto L7d
                        com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter r0 = r3.a
                        com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.LJJIZ()
                        java.lang.String r1 = r0.getEventType()
                        com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter r0 = r3.a
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LJJIJLIJ()
                        if (r0 == 0) goto La4
                        java.lang.String r0 = r0.getAid()
                    L77:
                        boolean r0 = X.C19419910ra.LIZ(r1, r0)
                        if (r0 == 0) goto L86
                    L7d:
                        com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter r1 = r3.a
                        com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r1.LJJIZ()
                        X.C816770VuC.LIZLLL(r1, r0)
                    L86:
                        com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter r1 = r3.a
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.LJJIJLIJ()
                        if (r0 == 0) goto L9c
                        com.ss.android.ugc.aweme.profile.model.User r0 = r0.getAuthor()
                        if (r0 == 0) goto L9c
                        int r0 = r0.getFollowStatus()
                        java.lang.Integer r2 = java.lang.Integer.valueOf(r0)
                    L9c:
                        int r0 = X.C0G0D.LJI(r2)
                        r1.LJL(r0)
                        return
                    La4:
                        r0 = r2
                        goto L77
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C19422110rw.LIZ(java.lang.Object):void");
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM2 = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM2 != null && (qLiveData5 = feedItemFragmentVM2.K4) != null) {
            qLiveData5.observe(fragment, new AbstractC1321470kNq<C1690660tzJ>() { // from class: X.10rz
                @Override // X.AbstractC1321470kNq
                public final void LIZ(C1690660tzJ c1690660tzJ) {
                    Integer numValueOf;
                    User author;
                    C1690660tzJ data = c1690660tzJ;
                    Intrinsics.checkNotNullParameter(data, "data");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onHandleResumeP: fromType=");
                    sb.append(data.LIZ);
                    C19419810rZ.LIZ(StringBuilderCache.release(sb));
                    FamiliarFollowActionPresenter familiarFollowActionPresenter = this.a;
                    familiarFollowActionPresenter.z = true;
                    Aweme awemeLJJIJLIJ = familiarFollowActionPresenter.LJJIJLIJ();
                    if (awemeLJJIJLIJ != null && (author = awemeLJJIJLIJ.getAuthor()) != null) {
                        numValueOf = Integer.valueOf(author.getFollowStatus());
                    } else {
                        numValueOf = null;
                    }
                    familiarFollowActionPresenter.LJL(C0G0D.LJI(numValueOf));
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM3 = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM3 != null && (qLiveData4 = feedItemFragmentVM3.e) != null) {
            qLiveData4.observe(fragment, new AbstractC1321470kNq<Integer>() { // from class: X.10rx
                @Override // X.AbstractC1321470kNq
                public final void LIZ(Integer num) {
                    Integer numValueOf;
                    User author;
                    int iIntValue = num.intValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("holderOnResume: data=");
                    sb.append(iIntValue);
                    C19419810rZ.LIZ(StringBuilderCache.release(sb));
                    FamiliarFollowActionPresenter familiarFollowActionPresenter = this.a;
                    familiarFollowActionPresenter.z = true;
                    Aweme awemeLJJIJLIJ = familiarFollowActionPresenter.LJJIJLIJ();
                    if (awemeLJJIJLIJ != null && (author = awemeLJJIJLIJ.getAuthor()) != null) {
                        numValueOf = Integer.valueOf(author.getFollowStatus());
                    } else {
                        numValueOf = null;
                    }
                    familiarFollowActionPresenter.LJL(C0G0D.LJI(numValueOf));
                    FamiliarFollowActionPresenter familiarFollowActionPresenter2 = this.a;
                    if (familiarFollowActionPresenter2.shouldShow(familiarFollowActionPresenter2.LJJIZ())) {
                        C816770VuC.LIZJ(familiarFollowActionPresenter2, 0);
                    }
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM4 = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM4 != null && (qLiveData3 = feedItemFragmentVM4.L4) != null) {
            qLiveData3.observe(fragment, new AbstractC1321470kNq<C1690660tzJ>() { // from class: X.10s2
                @Override // X.AbstractC1321470kNq
                public final void LIZ(C1690660tzJ c1690660tzJ) {
                    C1690660tzJ data = c1690660tzJ;
                    Intrinsics.checkNotNullParameter(data, "data");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onHandlePauseP: fromType=");
                    sb.append(data.LIZ);
                    C19419810rZ.LIZ(StringBuilderCache.release(sb));
                    this.a.z = false;
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM5 = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM5 != null && (qLiveData2 = feedItemFragmentVM5.f) != null) {
            qLiveData2.observe(fragment, new AbstractC1321470kNq<Integer>() { // from class: X.10s0
                @Override // X.AbstractC1321470kNq
                public final void LIZ(Integer num) {
                    int iIntValue = num.intValue();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("holderOnPause: data=");
                    sb.append(iIntValue);
                    C19419810rZ.LIZ(StringBuilderCache.release(sb));
                    FamiliarFollowActionPresenter familiarFollowActionPresenter = this.a;
                    if (familiarFollowActionPresenter.shouldShow(familiarFollowActionPresenter.LJJIZ())) {
                        C816770VuC.LIZJ(familiarFollowActionPresenter, 0);
                    }
                    this.a.z = false;
                }
            });
        }
        FeedItemFragmentVM feedItemFragmentVM6 = (FeedItemFragmentVM) getQContext().asyncVmOfFragment(FeedItemFragmentVM.class, fragment);
        if (feedItemFragmentVM6 != null && (qLiveData = feedItemFragmentVM6.b) != null) {
            qLiveData.observe(fragment, new AbstractC1321470kNq<Boolean>() { // from class: X.10rv
                /* JADX WARN: Removed duplicated region for block: B:20:0x008d  */
                @Override // X.AbstractC1321470kNq
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void LIZ(java.lang.Boolean r5) {
                    /*
                        r4 = this;
                        java.lang.Boolean r5 = (java.lang.Boolean) r5
                        boolean r2 = r5.booleanValue()
                        java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                        java.lang.String r0 = "pageSelectedLiveData: data="
                        r1.append(r0)
                        r1.append(r2)
                        java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                        X.C19419810rZ.LIZ(r0)
                        com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter r0 = r4.a
                        r0.z = r2
                        r0.A = r2
                        if (r2 != 0) goto L53
                        com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r1 = r0.getQuery()
                        r0 = 2131412803(0x7f0ac743, float:1.8446809E38)
                        com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r1 = r1.LJIIJ(r0)
                        r0 = 8
                        r1.LJJIJLIJ(r0)
                        com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter r0 = r4.a
                        java.util.HashSet<java.lang.String> r0 = r0.x
                        r0.clear()
                        com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter r0 = r4.a
                        X.10ry r1 = r0.LJJLIIIJ()
                        if (r1 == 0) goto L4d
                        com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter r0 = r4.a
                        com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.LJJIZ()
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.getAweme()
                        r1.Zk1(r0)
                    L4d:
                        com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter r0 = r4.a
                        r0.LJJLIIIJ()
                    L52:
                        return
                    L53:
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LJJIJLIJ()
                        if (r0 == 0) goto L52
                        com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter r0 = r4.a
                        r2 = 0
                        r0.v = r2
                        boolean r0 = X.C19420010rb.LIZ()
                        r3 = 0
                        if (r0 != 0) goto L8d
                        com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter r0 = r4.a
                        java.lang.String r1 = r0.h
                        java.lang.String r0 = "homepage_familiar"
                        boolean r0 = android.text.TextUtils.equals(r1, r0)
                        if (r0 != 0) goto L8d
                        com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter r0 = r4.a
                        com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r0.LJJIZ()
                        java.lang.String r1 = r0.getEventType()
                        com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter r0 = r4.a
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r0.LJJIJLIJ()
                        if (r0 == 0) goto Lc0
                        java.lang.String r0 = r0.getAid()
                    L87:
                        boolean r0 = X.C19419910ra.LIZ(r1, r0)
                        if (r0 == 0) goto L9c
                    L8d:
                        com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter r1 = r4.a
                        com.ss.android.ugc.aweme.feed.model.VideoItemParams r0 = r1.LJJIZ()
                        boolean r0 = r1.shouldShow(r0)
                        if (r0 == 0) goto L9c
                        X.C816770VuC.LIZJ(r1, r2)
                    L9c:
                        com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter r1 = r4.a
                        com.ss.android.ugc.aweme.feed.model.Aweme r0 = r1.LJJIJLIJ()
                        if (r0 == 0) goto Lb2
                        com.ss.android.ugc.aweme.profile.model.User r0 = r0.getAuthor()
                        if (r0 == 0) goto Lb2
                        int r0 = r0.getFollowStatus()
                        java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
                    Lb2:
                        int r0 = X.C0G0D.LJI(r3)
                        r1.LJL(r0)
                        com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter r1 = r4.a
                        r0 = 1
                        r1.LJJZZIII(r0)
                        return
                    Lc0:
                        r0 = r3
                        goto L87
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C19422010rv.LIZ(java.lang.Object):void");
                }
            });
        }
    }

    @Override // com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowButtonPresenter
    public final void LJJLIIIJJI(int i) {
        User author;
        Aweme awemeLJJIJLIJ = LJJIJLIJ();
        if (awemeLJJIJLIJ != null && (author = awemeLJJIJLIJ.getAuthor()) != null) {
            View viewLJJIJIL = getQuery().LJIIJ(R.id.ch8).LJJIJIL();
            Intrinsics.checkNotNull(viewLJJIJIL, "null cannot be cast to non-null type com.ss.android.ugc.aweme.feed.widget.FeedFollowUserBtn");
            FeedFollowUserBtn followUserBtn = (FeedFollowUserBtn) viewLJJIJIL;
            View dislikeBtn = getQuery().LJIIJ(R.id.che).LJJIJIL();
            Intrinsics.checkNotNull(dislikeBtn, "null cannot be cast to non-null type com.bytedance.ies.dmt.ui.widget.DmtTextView");
            if (i != 0) {
                Context context = getQContext().context();
                int followerStatus = author.getFollowerStatus();
                float fLJJLIIIJILLIZJL = (LJJLIIIJILLIZJL() - 6.0f) / 2;
                float fLJJLIIIJILLIZJL2 = LJJLIIIJILLIZJL();
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(followUserBtn, "followUserBtn");
                Intrinsics.checkNotNullParameter(dislikeBtn, "dislikeBtn");
                if (dislikeBtn.getVisibility() != 8) {
                    dislikeBtn.setVisibility(8);
                    followUserBtn.LJIIIZ(i, followerStatus);
                    ValueAnimator valueAnimatorOfInt = ValueAnimator.ofInt((int) UIUtils.dip2Px(context, fLJJLIIIJILLIZJL), (int) UIUtils.dip2Px(context, fLJJLIIIJILLIZJL2));
                    valueAnimatorOfInt.setInterpolator(new LinearInterpolator());
                    valueAnimatorOfInt.setDuration(200L);
                    valueAnimatorOfInt.addUpdateListener(new AUListenerS222S0100000_38(followUserBtn, 6));
                    valueAnimatorOfInt.start();
                    return;
                }
                return;
            }
            Context context2 = getQContext().context();
            int followerStatus2 = author.getFollowerStatus();
            float fLJJLIIIJILLIZJL3 = (LJJLIIIJILLIZJL() - 6.0f) / 2;
            float fLJJLIIIJILLIZJL4 = LJJLIIIJILLIZJL();
            Intrinsics.checkNotNullParameter(context2, "context");
            Intrinsics.checkNotNullParameter(followUserBtn, "followUserBtn");
            Intrinsics.checkNotNullParameter(dislikeBtn, "dislikeBtn");
            if (dislikeBtn.getVisibility() == 0) {
                return;
            }
            dislikeBtn.setVisibility(0);
            followUserBtn.LJIIIZ(i, followerStatus2);
            ValueAnimator valueAnimatorOfInt2 = ValueAnimator.ofInt((int) UIUtils.dip2Px(context2, fLJJLIIIJILLIZJL4), (int) UIUtils.dip2Px(context2, fLJJLIIIJILLIZJL3));
            valueAnimatorOfInt2.setInterpolator(new LinearInterpolator());
            valueAnimatorOfInt2.setDuration(200L);
            valueAnimatorOfInt2.addUpdateListener(new AUListenerS222S0100000_38(followUserBtn, 7));
            valueAnimatorOfInt2.start();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJL(int r15) {
        /*
            r14 = this;
            boolean r0 = r14.z
            if (r0 != 0) goto L5
            return
        L5:
            com.ss.android.ugc.aweme.kiwi.util.AsyncQuery r0 = r14.getQuery()
            boolean r0 = r0.LJIIZILJ()
            if (r0 != 0) goto L10
            return
        L10:
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r14.LJJIJLIJ()
            r5 = 0
            if (r0 == 0) goto L28
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getAuthor()
            if (r0 == 0) goto L28
            java.lang.String r0 = r0.getUid()
        L21:
            java.lang.String r3 = com.ss.android.ugc.aweme.utils.KtExtensionsKt.LIZ(r0)
            if (r3 != 0) goto L2a
            return
        L28:
            r0 = r5
            goto L21
        L2a:
            java.util.Set<java.lang.String> r0 = r14.y
            boolean r0 = r0.contains(r3)
            if (r0 != 0) goto L33
            return
        L33:
            java.util.Set<java.lang.String> r2 = com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter.B
            boolean r0 = r2.contains(r3)
            if (r0 == 0) goto L3c
            return
        L3c:
            com.ss.android.ugc.aweme.service.RelationService r0 = com.ss.android.ugc.aweme.service.RelationService.INSTANCE
            X.10mU r0 = r0.promoteService()
            r0.LIZLLL()
            X.10mR r1 = X.C19388010mR.LIZ
            com.ss.android.ugc.aweme.feed.model.Aweme r0 = r14.LJJIJLIJ()
            if (r0 == 0) goto L57
            com.ss.android.ugc.aweme.profile.model.User r0 = r0.getAuthor()
            if (r0 == 0) goto L57
            java.lang.String r5 = r0.getUid()
        L57:
            r4 = 0
            int r0 = r1.LIZ(r15, r4, r5)
            if (r0 == 0) goto La3
            java.lang.String r6 = r14.h
            r0 = 1
            if (r15 == r0) goto La7
            r0 = 2
            if (r15 == r0) goto La4
            r0 = 4
            if (r15 == r0) goto La7
            java.lang.String r1 = ""
        L6b:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r4)
            java.lang.String r7 = "follow_card_message_button_show"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r4 = com.ss.android.ugc.aweme.app.event.EventMapBuilder.newBuilder()
            java.lang.String r0 = "enter_from"
            r4.appendParam(r0, r6)
            java.lang.String r0 = "follow_type"
            r4.appendParam(r0, r1)
            if (r5 == 0) goto L8a
            java.lang.String r1 = "show_cnt"
            int r0 = r5.intValue()
            r4.appendParam(r1, r0)
        L8a:
            java.util.Map r8 = r4.builder()
            java.lang.String r9 = "com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter"
            java.lang.String r10 = "com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter"
            java.lang.String r11 = "mobFollowCardMessageButtonShow"
            java.lang.String r12 = "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V"
            java.lang.String r13 = "0"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r7, r8, r9, r10, r11, r12, r13)
            java.util.Set<java.lang.String> r0 = r14.y
            r0.remove(r3)
            r2.add(r3)
        La3:
            return
        La4:
            java.lang.String r1 = "mutual"
            goto L6b
        La7:
            java.lang.String r1 = "single"
            goto L6b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter.LJL(int):void");
    }

    @Override // com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowButtonPresenter
    public final void LJJLJ(FollowStatus status) {
        String uid;
        String nickname;
        String aid;
        String storyWrappedAwemeId;
        String storyWrappedAwemeId2;
        User author;
        User author2;
        String strLIZ;
        User author3;
        Intrinsics.checkNotNullParameter(status, "status");
        String uid2 = null;
        if (status.getFollowStatus() == 0) {
            C19422310ry c19422310ryLJJLIIIJ = LJJLIIIJ();
            if (c19422310ryLJJLIIIJ != null) {
                c19422310ryLJJLIIIJ.Zk1(LJJIJLIJ());
            }
            if (getQuery().LJIIZILJ()) {
                LJJJJLI();
                LJJJJZ();
                LJJJJLL();
            } else if (!LJJJLL()) {
                C816770VuC.LIZLLL(this, LJJIZ());
            }
        } else if (C816770VuC.LIZIZ(getQuery().LJIIJ(R.id._4qj_res_0x7f0ac743).LJJIJIL())) {
            if (this.v) {
                C08WD c08wd = (C08WD) getQuery().LJIIJ(R.id.ch8).LJJIJIL();
                c08wd.setFromFollowAction(true);
                c08wd.LJIIIZ(status.getFollowStatus(), status.getFollowerStatus());
            } else {
                LJJLIIIJJI(status.getFollowStatus());
            }
            RelationService.INSTANCE.promoteService().LIZLLL();
            C19388010mR c19388010mR = C19388010mR.LIZ;
            Aweme awemeLJJIJLIJ = LJJIJLIJ();
            if (awemeLJJIJLIJ != null && (author2 = awemeLJJIJLIJ.getAuthor()) != null) {
                uid = author2.getUid();
            } else {
                uid = null;
            }
            if (c19388010mR.LIZ(status.getFollowStatus(), 0, uid) == 0) {
                FamiliarFollowButtonPresenter.LJJJLIIL(this, false, 3);
            } else {
                C19422310ry c19422310ryLJJLIIIJ2 = LJJLIIIJ();
                if (c19422310ryLJJLIIIJ2 != null) {
                    Aweme awemeLJJIJLIJ2 = LJJIJLIJ();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onAwemeGroupInteractionBtnShow, name=");
                    if (awemeLJJIJLIJ2 != null && (author = awemeLJJIJLIJ2.getAuthor()) != null) {
                        nickname = author.getNickname();
                    } else {
                        nickname = null;
                    }
                    sb.append(nickname);
                    sb.append(", aid=");
                    if (awemeLJJIJLIJ2 != null) {
                        aid = awemeLJJIJLIJ2.getAid();
                    } else {
                        aid = null;
                    }
                    sb.append(aid);
                    sb.append(", groupid=");
                    if (awemeLJJIJLIJ2 != null) {
                        storyWrappedAwemeId = awemeLJJIJLIJ2.getStoryWrappedAwemeId();
                    } else {
                        storyWrappedAwemeId = null;
                    }
                    sb.append(storyWrappedAwemeId);
                    Logger.i("feed_follow_btn_log", StringBuilderCache.release(sb));
                    if (awemeLJJIJLIJ2 == null || (storyWrappedAwemeId2 = awemeLJJIJLIJ2.getStoryWrappedAwemeId()) == null) {
                        storyWrappedAwemeId2 = "";
                    }
                    if (storyWrappedAwemeId2.length() > 0) {
                        c19422310ryLJJLIIIJ2.a.add(storyWrappedAwemeId2);
                    }
                }
            }
        }
        if (LJJJLL()) {
            int followStatus = status.getFollowStatus();
            if (followStatus != 0) {
                if (followStatus == 1 || followStatus == 2 || followStatus == 4) {
                    C816770VuC.LIZJ(this, 8);
                }
            } else {
                C19422310ry c19422310ryLJJLIIIJ3 = LJJLIIIJ();
                if (c19422310ryLJJLIIIJ3 != null) {
                    c19422310ryLJJLIIIJ3.b = true;
                }
            }
        }
        Aweme awemeLJJIJLIJ3 = LJJIJLIJ();
        if (awemeLJJIJLIJ3 != null && (author3 = awemeLJJIJLIJ3.getAuthor()) != null) {
            uid2 = author3.getUid();
        }
        String strLIZ2 = KtExtensionsKt.LIZ(uid2);
        if (strLIZ2 != null && (strLIZ = KtExtensionsKt.LIZ(status.getUserId())) != null && Intrinsics.areEqual(strLIZ2, strLIZ) && status.isFollowSuccess() && status.getFollowStatus() != 0 && status.getFollowStatus() != 3) {
            this.y.add(strLIZ2);
        }
        LJL(status.getFollowStatus());
    }

    /* JADX WARN: Removed duplicated region for block: B:68:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01bf  */
    @Override // X.AbstractC1076190e0E, X.InterfaceC816740Vu9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean handleModuleVisibility(int r13) {
        /*
            Method dump skipped, instructions count: 471
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowActionPresenter.handleModuleVisibility(int):boolean");
    }

    @Override // com.ss.android.ugc.aweme.feed.presenter.FamiliarFollowButtonPresenter
    public final void LJJLIL(int i, User user) {
        String str;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(user, "user");
        if (LJJJLL()) {
            C816770VuC.LIZJ(this, 8);
            return;
        }
        ICoinShareManagerService iCoinShareManagerServiceLJJIJLIJ = CoinShareManagerServiceImpl.LJJIJLIJ();
        C1105240el5 c1105240el5LJIL = iCoinShareManagerServiceLJJIJLIJ.LJIL();
        String str2 = null;
        if (c1105240el5LJIL != null) {
            str = c1105240el5LJIL.LJIIIZ;
        } else {
            str = null;
        }
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            CharSequence charSequenceLJIIJJI = getQuery().LJIIJ(R.id.ch_).LJIIJJI();
            if (charSequenceLJIIJJI != null && (string2 = charSequenceLJIIJJI.toString()) != null) {
                string = StringsKt__StringsKt.trim((CharSequence) string2).toString();
            } else {
                string = null;
            }
            C1105240el5 c1105240el5LJIL2 = iCoinShareManagerServiceLJJIJLIJ.LJIL();
            if (c1105240el5LJIL2 != null) {
                str2 = c1105240el5LJIL2.LJIIIZ;
            }
            Intrinsics.areEqual(string, str2);
        }
        LJJLIIIIJ().LJII();
        C19512111Fk.LIZIZ.markJustFollowedFromVideo(LJJIJLIJ(), this.h);
        if (this.v) {
            ((C08WD) getQuery().LJIIJ(R.id.ch8).LJJIJIL()).setFromFollowAction(true);
            ((FollowUserBtn) getQuery().LJIIJ(R.id.ch8).LJJIJIL()).LJIIIZ(i, user.getFollowerStatus());
        } else {
            LJJLIIIJJI(i);
        }
    }
}
