package com.ss.android.ugc.aweme.comment.ui;

import X.C08TW;
import X.C1041290d5w;
import X.C1041300d5x;
import X.C1047940dGf;
import X.C1047950dGg;
import X.C1048340dHJ;
import X.C1048390dHO;
import X.C1053000dOp;
import X.C1053070dOw;
import X.C1053120dP1;
import X.C1055330dSa;
import X.C1056400dUJ;
import X.C1056760dUt;
import X.C1056810dUy;
import X.C1056820dUz;
import X.C1056940dVB;
import X.C1057070dVO;
import X.C1057270dVi;
import X.C1058840dYF;
import X.C1059010dYW;
import X.C1059240dYt;
import X.C1075230dyg;
import X.C20224513y4;
import X.C21629419e5;
import X.C2304211F1c;
import X.InterfaceC1044400dAx;
import X.InterfaceC1048380dHN;
import X.InterfaceC1049030dIQ;
import X.InterfaceC1049260dIn;
import X.InterfaceC1053180dP7;
import X.InterfaceC1056080dTn;
import X.InterfaceC1056920dV9;
import X.InterfaceC1057080dVP;
import X.InterfaceC1057810dWa;
import X.InterfaceC1068180dnJ;
import X.InterfaceC2238708j8;
import X.RunnableC1056860dV3;
import android.app.Activity;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.util.Consumer;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import androidx.viewpager.widget.ViewPager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmPage;
import com.bytedance.android.btm.api.BtmPageClass;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer;
import com.ss.android.ugc.aweme.comment.logger.CommentLoggerBuilder;
import com.ss.android.ugc.aweme.comment.manager.CommentBubbleManager;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentListPageFragment;
import com.ss.android.ugc.aweme.comment.ui.immersive.ImmerseFullWrapper;
import com.ss.android.ugc.aweme.comment.ui.immersive.ImmersePauseWrapper;
import com.ss.android.ugc.aweme.comment.ui.page.ability.impl.CommentPageAbilityImpl;
import com.ss.android.ugc.aweme.comment.ui.page.ability.impl.CommentPageOrientationAbilityImpl;
import com.ss.android.ugc.aweme.comment.ui.page.ability.impl.CommentPageTabStateAbilityImpl;
import com.ss.android.ugc.aweme.comment.ui.page.ability.impl.CommentUIAbilityImpl;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import com.ss.android.ugc.aweme.comment.widget.CommentNestedLayout;
import com.ss.android.ugc.aweme.nita.inflate.CommentInflateCommitter;
import com.ss.android.ugc.aweme.search.entrance.api.ISearchEntranceService;
import com.ss.android.ugc.aweme.search.entrance.mainstruct.homepage.service.SearchEntranceServiceImpl;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.Deprecated;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

@BtmPage("a1128.b3565")
/* loaded from: classes18.dex */
public class CommentListPageFragment extends C1058840dYF implements ICommentListPageContainer, InterfaceC1056080dTn {
    public CommentNestedLayout e;
    public CommentRoot<?> g;
    public int h;
    public C1055330dSa j;
    public C1048340dHJ k;
    public InterfaceC2238708j8<C21629419e5> l;
    public ImmersePauseWrapper n;
    public String o;
    public CommentOrientationViewModel p;
    public final C1056760dUt q;
    public RunnableC1056860dV3 r;
    public VideoCommentPageParam f = new VideoCommentPageParam("", "", 0, CommentListScene.UNKNOWN);

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9015m = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 346));

    public boolean BV() {
        return false;
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer
    public boolean F9() {
        return this instanceof C1053120dP1;
    }

    @Override // X.InterfaceC1056080dTn
    public final void QM() {
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer
    public final LifecycleOwner Ry() {
        return this;
    }

    @Override // X.InterfaceC1056080dTn
    public final void S5(ViewGroup viewGroup) {
    }

    @Override // X.InterfaceC1056080dTn
    public final ICommentInputManager V9() {
        return null;
    }

    @Override // X.InterfaceC1056080dTn
    public final void WU(CommentResponse commentResponse) {
    }

    @Override // X.C1058840dYF, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/ss/android/ugc/aweme/comment/ui/CommentListPageFragment";
    }

    @Override // X.C1058840dYF, com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "CommentListPageFragment";
    }

    @Override // X.InterfaceC1056080dTn
    public final boolean ji() {
        return false;
    }

    @Override // X.InterfaceC1056080dTn
    public final InterfaceC1068180dnJ mS() {
        return null;
    }

    @Override // X.InterfaceC1056080dTn
    public final void p4(ViewGroup viewGroup) {
    }

    public final ImmerseFullWrapper AV() {
        return (ImmerseFullWrapper) this.f9015m.getValue();
    }

    public final boolean CV() {
        CommentOrientationViewModel commentOrientationViewModel = this.p;
        if (commentOrientationViewModel == null || !commentOrientationViewModel.dl1()) {
            return false;
        }
        return true;
    }

    @Deprecated(message = "移步CommentPageAbility")
    public void show() {
        InterfaceC1057080dVP.LIZ.getClass();
        InterfaceC1057080dVP interfaceC1057080dVPLIZ = C1057270dVi.LIZ(this);
        if (interfaceC1057080dVPLIZ != null) {
            interfaceC1057080dVPLIZ.show();
        }
    }

    static {
        BtmSDK.INSTANCE.registerPageClass(new BtmPageClass(CommentListPageFragment.class, "", "a1128.b3565", false, false, true));
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer
    @Deprecated(message = "移步CommentPageAbility#isShowing")
    public final boolean isShowing() {
        InterfaceC1057080dVP.LIZ.getClass();
        InterfaceC1057080dVP interfaceC1057080dVPLIZ = C1057270dVi.LIZ(this);
        if (interfaceC1057080dVPLIZ != null && interfaceC1057080dVPLIZ.isShowing()) {
            return true;
        }
        return false;
    }

    @Override // X.C1058840dYF, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        C1059010dYW.LIZIZ = null;
        C1059010dYW.LIZJ = null;
        CommentBubbleManager.LIZIZ();
        RunnableC1056860dV3 runnableC1056860dV3 = this.r;
        if (runnableC1056860dV3 != null) {
            ThreadUtils.LIZ(runnableC1056860dV3);
        }
        CommentLoggerBuilder commentLoggerBuilderLIZIZ = C1053070dOw.LIZIZ("destroy view");
        commentLoggerBuilderLIZIZ.LJ("CommentListPageFragment", "onDestroyView");
        commentLoggerBuilderLIZIZ.LIZLLL();
    }

    public CommentListPageFragment() {
        ISearchEntranceService iSearchEntranceServiceLIZ;
        List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(new InterfaceC1056920dV9() { // from class: X.0dUs
            @Override // X.InterfaceC1056920dV9
            public final void LIZ(final C1058840dYF fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                fragment.c.LJII(new Consumer() { // from class: X.0dOP
                    @Override // androidx.core.util.Consumer
                    public final void accept(Object obj) {
                        CommentListPageFragment commentListPageFragment;
                        VideoCommentPageParam videoCommentPageParam;
                        C1058840dYF c1058840dYF = fragment;
                        String groupId = null;
                        if ((c1058840dYF instanceof CommentListPageFragment) && (commentListPageFragment = (CommentListPageFragment) c1058840dYF) != null && (videoCommentPageParam = commentListPageFragment.f) != null) {
                            groupId = videoCommentPageParam.getGroupId();
                        }
                        C1052720dON.LIZ(c1058840dYF, groupId, obj.getClass().getSimpleName(), "CommentListPageFragment");
                    }
                });
                C1059960da3.LIZ(fragment, C1058860dYH.class, AFLambdaS382S0000000_24.get$arr$(54));
                C1059960da3.LJI(fragment, new Consumer() { // from class: X.0dUw
                    @Override // androidx.core.util.Consumer
                    public final void accept(Object obj) {
                        if (!((Boolean) obj).booleanValue() && fragment.isViewValid()) {
                            C19353610gt.LIZIZ("comment_list");
                        }
                    }
                });
                C1059960da3.LJ(fragment, C1056810dUy.class, AFLambdaS382S0000000_24.get$arr$(55));
                C1059960da3.LIZIZ(fragment, C1057440dVz.class, AFLambdaS382S0000000_24.get$arr$(56));
                C1059960da3.LJ(fragment, C1054070dQY.class, new ALambdaS908S0100000_24(fragment, 273));
            }
        });
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(ISearchEntranceService.class, false);
        if (serviceFromMap != null) {
            iSearchEntranceServiceLIZ = (ISearchEntranceService) serviceFromMap;
        } else {
            iSearchEntranceServiceLIZ = SearchEntranceServiceImpl.LIZ();
        }
        C20224513y4.LIZIZ(listMutableListOf, iSearchEntranceServiceLIZ.getCommentSearchPluginPreloadMonitor());
        Iterator it = listMutableListOf.iterator();
        while (it.hasNext()) {
            ((InterfaceC1056920dV9) it.next()).LIZ(this);
        }
        C1056400dUJ.LIZLLL(InterfaceC1057080dVP.class, new CommentPageAbilityImpl(this), this);
        C1056400dUJ.LIZLLL(InterfaceC1053180dP7.class, new CommentPageTabStateAbilityImpl(this), this);
        C1056400dUJ.LIZLLL(InterfaceC1044400dAx.class, new CommentPageOrientationAbilityImpl(this), this);
        this.q = new C1056760dUt(this);
    }

    @Override // X.InterfaceC1056080dTn
    public final void Nm(InterfaceC1049260dIn interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
    }

    @Override // X.InterfaceC1056080dTn
    public final void aP(C1075230dyg observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
    }

    @Override // X.InterfaceC1056080dTn
    public final void sk(Comment comment) {
        Intrinsics.checkNotNullParameter(comment, "comment");
    }

    @Override // com.ss.android.ugc.aweme.comment.list.ICommentListPageContainer
    public final void Lo(InterfaceC1057810dWa pageItem) {
        Intrinsics.checkNotNullParameter(pageItem, "pageItem");
        xV(new C1056820dUz(pageItem));
    }

    @Override // X.InterfaceC1056080dTn
    public final void QP(InterfaceC2238708j8<C21629419e5> listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.l = listener;
        xV(new C1056940dVB(listener));
    }

    public final void xV(C08TW event) {
        Intrinsics.checkNotNullParameter(event, "event");
        C1056760dUt c1056760dUt = this.q;
        C1055330dSa c1055330dSa = this.j;
        c1056760dUt.getClass();
        C1056760dUt.LIZ(c1055330dSa, event);
    }

    public CommentOrientationViewModel zV(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return C1041300d5x.LIZ(activity);
    }

    public final void EV(String closeType) {
        Intrinsics.checkNotNullParameter(closeType, "closeType");
        this.c.LJIIJ(new C1056810dUy(closeType));
        InterfaceC2238708j8<C21629419e5> interfaceC2238708j8 = this.l;
        if (interfaceC2238708j8 != null) {
            interfaceC2238708j8.onInternalEvent(new C21629419e5(57));
        }
        BtmSDK.INSTANCE.onPageHide((Fragment) this, Boolean.FALSE);
    }

    public final void GV(CommentRoot<?> commentRoot) {
        String str;
        String str2;
        long jLIZ;
        C1057070dVO c1057070dVO;
        CommentRoot<?> commentRoot2 = this.g;
        if (commentRoot2 != null) {
            str = commentRoot2.LIZ;
        } else {
            str = null;
        }
        if (commentRoot != null) {
            str2 = commentRoot.LIZ;
        } else {
            str2 = null;
        }
        if (StringsKt__StringsJVMKt.equals$default(str, str2, false, 2, null)) {
            return;
        }
        this.g = commentRoot;
        VideoCommentPageParam videoCommentPageParam = this.f;
        if (commentRoot != null) {
            jLIZ = CommentRoot.LIZ(commentRoot);
        } else {
            jLIZ = 0;
        }
        videoCommentPageParam.setCommentCount(jLIZ);
        C1055330dSa c1055330dSa = this.j;
        if (c1055330dSa != null && (c1057070dVO = c1055330dSa.LJ) != null) {
            c1057070dVO.LIZ = commentRoot;
        }
        xV(new C1047940dGf(commentRoot));
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0dV3] */
    @Override // X.C1058840dYF, androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (C1059240dYt.LIZ()) {
            RunnableC1056860dV3 runnableC1056860dV3 = this.r;
            if (runnableC1056860dV3 == null) {
                this.r = new Runnable() { // from class: X.0dV3
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.AV().LIZJ(this.a.CV());
                    }
                };
            } else {
                ThreadUtils.LIZ(runnableC1056860dV3);
            }
            ThreadUtils.LIZJ(500L, this.r);
        }
    }

    @Override // X.C1058840dYF, com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        Serializable serializable;
        super.onCreate(bundle);
        Bundle arguments = getArguments();
        if (arguments != null) {
            serializable = arguments.getSerializable("id");
        } else {
            serializable = null;
        }
        Intrinsics.checkNotNull(serializable, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam");
        VideoCommentPageParam videoCommentPageParam = (VideoCommentPageParam) serializable;
        this.f = videoCommentPageParam;
        C1055330dSa c1055330dSa = new C1055330dSa(new C1057070dVO(this.g, videoCommentPageParam, AV(), getActivity(), this, BV()));
        this.j = c1055330dSa;
        this.q.LIZIZ(c1055330dSa);
    }

    @Override // X.C1058840dYF
    public final void vV(View view) {
        C1057070dVO c1057070dVO;
        Intrinsics.checkNotNullParameter(view, "view");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            this.p = zV(activity);
        }
        C1055330dSa c1055330dSa = this.j;
        if (c1055330dSa != null && (c1057070dVO = c1055330dSa.LJ) != null) {
            c1057070dVO.LJI = this.p;
        }
        ViewPager viewPager = (ViewPager) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wee);
        if (viewPager != null) {
            viewPager.addOnPageChangeListener(new ViewPager.OnPageChangeListener() { // from class: X.0dUu
                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrollStateChanged(int i) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageScrolled(int i, float f, int i2) {
                }

                @Override // androidx.viewpager.widget.ViewPager.OnPageChangeListener
                public final void onPageSelected(final int i) {
                    int iYJ0;
                    this.a.xV(new AbstractC1056970dVE(i) { // from class: X.0dV0
                        public final int LIZ;

                        public final Object[] LIZ() {
                            return new Object[]{Integer.valueOf(this.LIZ)};
                        }

                        public final boolean equals(Object obj) {
                            if (this == obj) {
                                return true;
                            }
                            if (obj instanceof C1056830dV0) {
                                return CheckNpe.checkEqual(((C1056830dV0) obj).LIZ(), LIZ());
                            }
                            return false;
                        }

                        public final int hashCode() {
                            return Objects.hash(LIZ());
                        }

                        public final String toString() {
                            return CheckNpe.toStringFormat("CommentPageEvent$PageSelectEvent:%s", LIZ());
                        }

                        {
                            this.LIZ = i;
                        }
                    });
                    CommentListPageFragment commentListPageFragment = this.a;
                    commentListPageFragment.h = i;
                    C1048340dHJ c1048340dHJ = commentListPageFragment.k;
                    if (c1048340dHJ != null) {
                        InterfaceC1048380dHN.j2.getClass();
                        InterfaceC1048380dHN interfaceC1048380dHNLIZ = C1048390dHO.LIZ(commentListPageFragment);
                        if (interfaceC1048380dHNLIZ != null) {
                            iYJ0 = interfaceC1048380dHNLIZ.YJ0(i);
                        } else {
                            iYJ0 = 1;
                        }
                        c1048340dHJ.c = iYJ0;
                    }
                    this.a.AV().LIZJ(this.a.CV());
                }
            });
        }
        C1055330dSa c1055330dSa2 = this.j;
        if (c1055330dSa2 != null) {
            c1055330dSa2.LJIIIIZZ(view);
        }
    }

    public final void FV(VideoCommentPageParam pageParam) {
        boolean z;
        Intrinsics.checkNotNullParameter(pageParam, "pageParam");
        String groupId = pageParam.getGroupId();
        String groupId2 = this.f.getGroupId();
        Object obj = "";
        if (groupId2 == null) {
            groupId2 = "";
        }
        if (!TextUtils.equals(groupId, groupId2) || pageParam.isCommentClose() != this.f.isCommentClose() || pageParam.isCommentLimited() != this.f.isCommentLimited() || pageParam.isEnableComment() != this.f.isEnableComment() || pageParam.isFromPreload() != this.f.isFromPreload() || (SettingsManager.getInstance().getIntValue("comment_add_reset_condition", 1) == 1 && pageParam.getOpenFromType() != this.f.getOpenFromType())) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommentListPageFragment: resetPageParam() => differentAweme = ");
        sb.append(z);
        C1053000dOp.LJ(StringBuilderCache.release(sb));
        Map<String, Object> extra = this.f.getExtra();
        Object obj2 = pageParam.getExtra().get("search_show_comment_style");
        if (obj2 != null) {
            obj = obj2;
        }
        extra.put("search_show_comment_style", obj);
        this.f.setInSplitContainer(BV());
        pageParam.setInSplitContainer(BV());
        if (pageParam.getLocatePageType() != 1) {
            C2304211F1c.LIZJ("SHOW_COMMENT_LIST", pageParam.getGroupId());
            C2304211F1c.LIZJ("MOB_COMMENT_LIST", pageParam.getGroupId());
        }
        if (!z) {
            this.f.setEnterCommentMethod(pageParam.getEnterCommentMethod());
            this.f.setEnterMethod(pageParam.getEnterMethod());
            this.f.setHideStyle(pageParam.getHideStyle());
            AV().LIZJ(CV());
            ImmersePauseWrapper immersePauseWrapper = this.n;
            if (immersePauseWrapper != null) {
                immersePauseWrapper.LIZ(CV());
            }
            this.f.setOnShowHeightChangeListener(pageParam.getOnShowHeightChangeListener());
            this.f.setOnCommentTransYStartListener(pageParam.getOnCommentTransYStartListener());
            wV(pageParam, false);
            InterfaceC1048380dHN.j2.getClass();
            InterfaceC1048380dHN interfaceC1048380dHNLIZ = C1048390dHO.LIZ(this);
            if (interfaceC1048380dHNLIZ != null) {
                interfaceC1048380dHNLIZ.KA(pageParam, false);
            }
            xV(new C1047950dGg(pageParam, false));
            return;
        }
        wV(pageParam, true);
        AV().LIZJ(CV());
        ImmersePauseWrapper immersePauseWrapper2 = this.n;
        if (immersePauseWrapper2 != null) {
            immersePauseWrapper2.LIZ(CV());
        }
        InterfaceC1048380dHN.j2.getClass();
        InterfaceC1048380dHN interfaceC1048380dHNLIZ2 = C1048390dHO.LIZ(this);
        if (interfaceC1048380dHNLIZ2 != null) {
            interfaceC1048380dHNLIZ2.KA(pageParam, true);
        }
        xV(new C1047950dGg(pageParam, true));
    }

    @Override // X.InterfaceC1056080dTn
    public final void Et(Comment comment, String method) {
        Intrinsics.checkNotNullParameter(method, "method");
    }

    public final void wV(VideoCommentPageParam newPageParam, boolean z) {
        C1057070dVO c1057070dVO;
        Intrinsics.checkNotNullParameter(newPageParam, "newPageParam");
        if (z) {
            this.f = newPageParam;
        }
        C1055330dSa c1055330dSa = this.j;
        if (c1055330dSa != null && (c1057070dVO = c1055330dSa.LJ) != null) {
            c1057070dVO.LIZIZ = newPageParam;
        }
    }

    @Override // X.C1058840dYF
    public final View uV(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        TransmitHandler transmitHandler = CommentInflateCommitter.LIZ;
        if (CommentInflateCommitter.LIZ(getContext(), "comment_page")) {
            Context context = getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = CommentInflateCommitter.LIZIZ(R.layout.__res_0x7f0d0443, (Activity) context);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d0443, viewGroup, false);
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        }
        this.e = (CommentNestedLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.root_layout);
        ImmersePauseWrapper immersePauseWrapper = new ImmersePauseWrapper();
        this.n = immersePauseWrapper;
        immersePauseWrapper.LIZIZ(this, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        CommentNestedLayout commentNestedLayout = this.e;
        if (commentNestedLayout != null) {
            commentNestedLayout.setMImmersePauseWrapper(this.n);
        }
        this.k = C1041290d5w.LIZIZ(getActivity());
        C1056400dUJ.LIZLLL(InterfaceC1049030dIQ.class, new CommentUIAbilityImpl(this), this);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
