package com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.module;

import X.C03B7;
import X.C08RF;
import X.C0CVR;
import X.C0KCU;
import X.C0Z9X;
import X.C0ZHL;
import X.C0ZHW;
import X.C1016103rQ;
import X.C1048150dH0;
import X.C1051150dLq;
import X.C1052170dNU;
import X.C1054560dRL;
import X.C1055880dTT;
import X.C1060860dbV;
import X.C1060870dbW;
import X.C1068250dnQ;
import X.C1068260dnR;
import X.C1068350dna;
import X.C1068380dnd;
import X.C1068390dne;
import X.C1072130dtg;
import X.C10K4;
import X.C1200500hEj;
import X.C1HGI;
import X.C2082707z4;
import X.C2227308hI;
import X.C854303Fi;
import X.C898510Z6o;
import X.InterfaceC1049260dIn;
import X.InterfaceC1051180dLt;
import X.InterfaceC1051350dMA;
import X.InterfaceC1056080dTn;
import X.InterfaceC1068180dnJ;
import X.InterfaceC879560YVr;
import X.InterfaceC891850Ys0;
import X.InterfaceC896970Z0q;
import X.InterfaceC898280Z5r;
import Y.ACListenerS37S0200000_24;
import Y.AObjectS80S0200000_24;
import android.content.Context;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import bytekn.foundation.concurrent.lock.AtomicBoolean;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.DuxUnitExtensionKt;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.im.infra.utils.NullableExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarImageView;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.input.ICommentInputManager;
import com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig;
import com.ss.android.ugc.aweme.comment.param.CommentListScene;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatistics;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.module.SearchAiOriginalCommentModule;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.ss.android.ugc.aweme.utils.FamiliarFeedCommonExtensionsKt;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.SoftReference;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS497S0200000_24;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class SearchAiOriginalCommentModule extends BaseModule implements InterfaceC879560YVr {
    public static final int F = DuxUnitExtensionKt.dp2px(36);
    public static final AtomicBoolean G = new AtomicBoolean(false);
    public static final AtomicBoolean H = new AtomicBoolean(false);
    public boolean A;
    public boolean B;
    public boolean C;
    public final Lazy D;
    public final Lazy E;
    public final C0Z9X d;
    public final Aweme e;
    public Fragment f;
    public ICommentInputManager g;
    public C1068260dnR h;
    public InterfaceC1068180dnJ i;
    public ConstraintLayout j;
    public boolean k;
    public final C1068250dnQ l;

    /* renamed from: m, reason: collision with root package name */
    public FrameLayout f12015m;
    public FrameLayout n;
    public DuxTextView o;
    public MentionEditText p;
    public Boolean q;
    public Boolean r;
    public SmartAvatarImageView s;

    /* renamed from: t, reason: collision with root package name */
    public C1068390dne f12016t;
    public C1068380dnd u;
    public InterfaceC891850Ys0<C898510Z6o> v;
    public C0ZHW w;
    public int x;
    public InterfaceC898280Z5r y;
    public boolean z;

    @Override // X.InterfaceC879560YVr
    public final boolean LJZI() {
        return this.k;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void onDetach() {
        super.onDetach();
        H.setValue(false);
        G.setValue(false);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroyView() {
        boolean zPush = SceneContextTracker.push(this, "onDestroyView", "business");
        super.onDestroyView();
        SceneContextTracker.pop(zPush);
        this.q = null;
        this.z = false;
    }

    @Override // X.InterfaceC879560YVr
    public final Integer LJLIIL() {
        View viewLJJIJL;
        RecyclerView recyclerView;
        ConstraintLayout constraintLayout;
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0 = this.v;
        if (interfaceC891850Ys0 != null) {
            viewLJJIJL = interfaceC891850Ys0.LJJIJL();
        } else {
            viewLJJIJL = null;
        }
        if (!(viewLJJIJL instanceof RecyclerView) || (recyclerView = (RecyclerView) viewLJJIJL) == null || (constraintLayout = this.j) == null) {
            return null;
        }
        return Integer.valueOf(recyclerView.getChildAdapterPosition(constraintLayout));
    }

    public final void O0(boolean z) {
        if (this.A == z) {
            return;
        }
        this.A = z;
        Fragment fragment = this.f;
        if (fragment != null) {
            fragment.setUserVisibleHint(z);
        }
        C1068390dne c1068390dne = this.f12016t;
        if (c1068390dne == null) {
            Intrinsics.throwUninitializedPropertyAccessException("basicVM");
            c1068390dne = null;
        }
        c1068390dne.g = z;
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0dnQ] */
    public SearchAiOriginalCommentModule(C0Z9X c0z9x) {
        Aweme aweme;
        this.d = c0z9x;
        if (c0z9x != null) {
            aweme = c0z9x.LIZ;
        } else {
            aweme = null;
        }
        this.e = aweme;
        this.l = new InterfaceC1049260dIn() { // from class: X.0dnQ
            @Override // X.InterfaceC1049260dIn
            public final void LIZ() {
                InterfaceC1068180dnJ interfaceC1068180dnJ = this.LIZ.i;
                if (interfaceC1068180dnJ != null) {
                    interfaceC1068180dnJ.LIZ();
                }
            }
        };
        this.x = -1;
        this.D = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 695));
        this.E = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 696));
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        C1068390dne c1068390dneLIZ = C1016103rQ.LIZ(moduleContext.LIZJ);
        if (c1068390dneLIZ == null) {
            return;
        }
        this.f12016t = c1068390dneLIZ;
        C1068380dnd c1068380dndLIZ = C0KCU.LIZ(moduleContext.LIZJ);
        if (c1068380dndLIZ == null) {
            return;
        }
        this.u = c1068380dndLIZ;
        G.setValue(true);
    }

    public final void K0(View view) {
        final ALambdaS855S0100000_24 aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(this, 693);
        if (view != null) {
            if (ViewCompat.isLaidOut(view) && !view.isLayoutRequested()) {
                C1200500hEj.LIZIZ("SearchAiContentCommentModule", "doOnLayout:非预加载策略,尝试检查评论区列表容器是否显示在屏幕中");
                aLambdaS855S0100000_24.invoke();
            } else {
                view.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0dng
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        view2.removeOnLayoutChangeListener(this);
                        C1200500hEj.LIZIZ("SearchAiContentCommentModule", "doOnLayout:非预加载策略,尝试检查评论区列表容器是否显示在屏幕中");
                        aLambdaS855S0100000_24.invoke();
                    }
                });
            }
        }
        FrameLayout frameLayout = this.f12015m;
        if (frameLayout != null) {
            if (ViewCompat.isLaidOut(frameLayout) && !frameLayout.isLayoutRequested()) {
                C1200500hEj.LIZIZ("SearchAiContentCommentModule", "doOnLayout:预加载策略,尝试检查评论区列表容器是否显示在屏幕中");
                aLambdaS855S0100000_24.invoke();
            } else {
                frameLayout.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: X.0dnh
                    @Override // android.view.View.OnLayoutChangeListener
                    public final void onLayoutChange(View view2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
                        view2.removeOnLayoutChangeListener(this);
                        C1200500hEj.LIZIZ("SearchAiContentCommentModule", "doOnLayout:预加载策略,尝试检查评论区列表容器是否显示在屏幕中");
                        aLambdaS855S0100000_24.invoke();
                    }
                });
            }
        }
        C1068390dne c1068390dne = this.f12016t;
        if (c1068390dne == null) {
            Intrinsics.throwUninitializedPropertyAccessException("basicVM");
            c1068390dne = null;
        }
        C1072130dtg<Integer> c1072130dtg = c1068390dne.e;
        C0ZHL c0zhlB0 = B0();
        Intrinsics.checkNotNull(c0zhlB0);
        LifecycleOwner viewLifecycleOwner = c0zhlB0.LIZIZ.getViewLifecycleOwner();
        Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        c1072130dtg.LIZLLL(viewLifecycleOwner, new C854303Fi(new ALambdaS497S0200000_24(this, (SearchAiOriginalCommentModule) aLambdaS855S0100000_24, (Function0<Unit>) 131)));
    }

    @Override // X.InterfaceC879560YVr
    public final void LLLJIL(DuxTextView title) {
        long commentCount;
        AwemeStatistics statistics;
        Intrinsics.checkNotNullParameter(title, "title");
        if (!G.getValue()) {
            return;
        }
        Aweme aweme = this.e;
        if (aweme != null && (statistics = aweme.getStatistics()) != null) {
            commentCount = statistics.getCommentCount();
        } else {
            commentCount = 0;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("updateCommentTitle: 当前获取到的评论数为");
        sb.append(commentCount);
        C1200500hEj.LIZIZ("SearchAiContentCommentModule", StringBuilderCache.release(sb));
        this.o = title;
        if (commentCount <= 0) {
            title.setText("评论");
        } else {
            title.setText(AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f117811, C1HGI.LIZIZ(commentCount)));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        InterfaceC898280Z5r interfaceC898280Z5r;
        Object next2;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof InterfaceC891850Ys0)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC891850Ys0)) {
            next = null;
        }
        InterfaceC891850Ys0<C898510Z6o> interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
        if (interfaceC891850Ys0 == null) {
            return;
        }
        this.v = interfaceC891850Ys0;
        InterfaceC896970Z0q interfaceC896970Z0qA0 = interfaceC891850Ys0.a0();
        if ((interfaceC896970Z0qA0 instanceof InterfaceC898280Z5r) && (interfaceC898280Z5r = (InterfaceC898280Z5r) interfaceC896970Z0qA0) != null) {
            this.y = interfaceC898280Z5r;
            Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
            while (true) {
                if (it2.hasNext()) {
                    next2 = it2.next();
                    if (next2 == null || (next2 instanceof C0ZHW)) {
                        break;
                    }
                } else {
                    next2 = null;
                    break;
                }
            }
            if (next2 instanceof C0ZHW) {
                obj = next2;
            }
            C0ZHW c0zhw = (C0ZHW) obj;
            if (c0zhw == null) {
                return;
            }
            this.w = c0zhw;
        }
    }

    @Override // X.InterfaceC879560YVr
    public final void LJJLJ(ConstraintLayout rootView) {
        Context context;
        LifecycleOwner viewLifecycleOwner;
        Fragment fragment;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        if (this.e != null && G.getValue() && !this.k) {
            C1200500hEj.LIZIZ("SearchAiContentCommentModule", "initFastCommentArea: 尝试初始化评论区顶部的快速评论区域");
            ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.iac);
            Intrinsics.checkNotNull(constraintLayout);
            ViewExtensionsKt.LJIIIIZZ(constraintLayout);
            this.j = constraintLayout;
            Intrinsics.checkNotNull(constraintLayout);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.mgm);
            SmartAvatarImageView smartAvatarImageView = (SmartAvatarImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
            smartAvatarImageView.getHierarchy().setPlaceholderImage(R.drawable.__res_0x7f08534b);
            User curUser = AccountProxyService.userService().getCurUser();
            Intrinsics.checkNotNull(smartAvatarImageView);
            J0(curUser, smartAvatarImageView);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(smartAvatarImageView, new ACListenerS37S0200000_24(this, smartAvatarImageView, 83));
            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "apply(...)");
            this.s = smartAvatarImageView;
            CommentService.LIZ.getClass();
            CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
            C0ZHL c0zhlB0 = B0();
            Long lValueOf = null;
            if (c0zhlB0 != null) {
                context = c0zhlB0.LIZ;
            } else {
                context = null;
            }
            C1055880dTT c1055880dTTLLLIIIIL = commentServiceLLLL.LLLIIIIL(context);
            if (c1055880dTTLLLIIIIL != null) {
                Aweme aweme = this.e;
                Intrinsics.checkNotNull(aweme);
                View viewLIZ = c1055880dTTLLLIIIIL.LIZ(aweme, true, false);
                if (viewLIZ != null) {
                    c1055880dTTLLLIIIIL.LIZIZ(new C08RF() { // from class: X.0dnP
                        @Override // X.C08RF
                        public final void LIZ(int i, String emojiText, List emojiList, boolean z) {
                            Intrinsics.checkNotNullParameter(emojiList, "emojiList");
                            Intrinsics.checkNotNullParameter(emojiText, "emojiText");
                            SearchAiOriginalCommentModule searchAiOriginalCommentModule = this.LIZ;
                            MentionEditText mentionEditText = searchAiOriginalCommentModule.p;
                            ICommentInputManager iCommentInputManager = searchAiOriginalCommentModule.g;
                            C1068390dne basicVM = searchAiOriginalCommentModule.f12016t;
                            Editable text = null;
                            if (basicVM == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("basicVM");
                                basicVM = null;
                            }
                            Intrinsics.checkNotNullParameter(basicVM, "basicVM");
                            Editable.Factory factory = Editable.Factory.getInstance();
                            StringBuilder sb = StringBuilderCache.get();
                            if (mentionEditText != null) {
                                text = mentionEditText.getText();
                            }
                            sb.append((Object) text);
                            sb.append(emojiText);
                            Editable editableNewEditable = factory.newEditable(StringBuilderCache.release(sb));
                            if (editableNewEditable != null && iCommentInputManager != null) {
                                iCommentInputManager.LJIILIIL(editableNewEditable);
                            }
                            if (mentionEditText != null) {
                                CommentService.LIZ.getClass();
                                CommentServiceImpl.LLLL().LLFII(mentionEditText, CommentColorMode.MODE_DARK);
                            }
                            basicVM.h = "click_zero_comment_text_bar";
                            basicVM.c.setValue(Unit.INSTANCE);
                        }
                    });
                    I0(viewLIZ, (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.hlf));
                }
            }
            C1068390dne c1068390dne = this.f12016t;
            if (c1068390dne == null) {
                Intrinsics.throwUninitializedPropertyAccessException("basicVM");
                c1068390dne = null;
            }
            C1072130dtg<SoftReference<InterfaceC1056080dTn>> c1072130dtg = c1068390dne.a;
            C0ZHL c0zhlB02 = B0();
            Intrinsics.checkNotNull(c0zhlB02);
            LifecycleOwner viewLifecycleOwner2 = c0zhlB02.LIZIZ.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
            c1072130dtg.LIZLLL(viewLifecycleOwner2, new C854303Fi(new ALambdaS497S0200000_24(this, rootView, 132)));
            CommentServiceImpl.LLLL().LLJ();
            C1048150dH0 c1048150dH0 = C1048150dH0.LIZ;
            C0ZHL c0zhlB03 = B0();
            if (c0zhlB03 != null && (fragment = c0zhlB03.LIZIZ) != null) {
                viewLifecycleOwner = fragment.getViewLifecycleOwner();
            } else {
                viewLifecycleOwner = null;
            }
            c1048150dH0.LIZJ(viewLifecycleOwner, new AObjectS80S0200000_24(this, rootView, 15));
            AccountProxyService.get().addLoginOrLogoutListener((C1068350dna) this.D.getValue());
            AwemeStatistics statistics = this.e.getStatistics();
            if (statistics != null) {
                lValueOf = Long.valueOf(statistics.getCommentCount());
            }
            L0(NullableExtensionsKt.LIZIZ(lValueOf), rootView);
            this.k = true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01b7  */
    @Override // X.InterfaceC879560YVr
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LLLZL(android.widget.FrameLayout r9) {
        /*
            Method dump skipped, instructions count: 445
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.module.SearchAiOriginalCommentModule.LLLZL(android.widget.FrameLayout):void");
    }

    public static boolean I0(final View view, final ViewGroup viewGroup) {
        if (viewGroup != null && view != null) {
            if (view.getParent() != null) {
                return false;
            }
            FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0dnc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1200500hEj.LJ("SearchAiContentCommentModule", "addViewSafely: 执行add逻辑", null);
                    viewGroup.addView(view);
                }
            });
            return true;
        }
        C1200500hEj.LJ("SearchAiContentCommentModule", "addViewSafely: 父view或子view为空，不执行add", null);
        return false;
    }

    public static void J0(User user, SmartAvatarImageView smartAvatarImageView) {
        if (user == null) {
            return;
        }
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(user.getAvatarThumb()));
        lightenImageRequestBuilderLoad.LIZLLL(C10K4.LIZ(100));
        int i = F;
        lightenImageRequestBuilderLoad.resize(i, i);
        lightenImageRequestBuilderLoad.LJJIZ = true;
        lightenImageRequestBuilderLoad.into(smartAvatarImageView);
        lightenImageRequestBuilderLoad.display();
    }

    public static boolean N0(final View view, final ViewGroup viewGroup) {
        if (viewGroup != null && view != null) {
            try {
                if (!Intrinsics.areEqual(view.getParent(), viewGroup) || view.getParent() == null) {
                    return false;
                }
                FamiliarFeedCommonExtensionsKt.LIZIZ(new Runnable() { // from class: X.0dnb
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1200500hEj.LJ("SearchAiContentCommentModule", "removeViewSafely: 执行remove逻辑", null);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, view);
                    }
                });
                return true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.specificbiz.bi.con4.mod.SearchAiOriginalCommentModule", "removeViewSafely", "java/lang/Exception", ProfileManager.VERSION);
                C1200500hEj.LJ("SearchAiContentCommentModule", "removeViewSafely: 移除view失败，导致预加载也失败了", null);
                CrashlyticsWrapper.log("SearchAiContentCommentModule", e.getMessage());
                return false;
            }
        }
        C1200500hEj.LJ("SearchAiContentCommentModule", "removeViewSafely: 父view或子view为空，不执行remove", null);
        return false;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onViewCreated(View view, Bundle bundle) {
        FrameLayout frameLayout;
        FrameLayout frameLayout2;
        Intrinsics.checkNotNullParameter(view, "view");
        boolean zPush = SceneContextTracker.push(this, "onViewCreated", "business");
        super.onViewCreated(view, bundle);
        SceneContextTracker.pop(zPush);
        C0ZHL c0zhlB0 = B0();
        Intrinsics.checkNotNull(c0zhlB0);
        View viewInflate = LayoutInflater.from(c0zhlB0.LIZ).inflate(R.layout.__res_0x7f0d0220, (ViewGroup) null);
        if (viewInflate instanceof FrameLayout) {
            frameLayout = (FrameLayout) viewInflate;
        } else {
            frameLayout = null;
        }
        this.n = frameLayout;
        if (frameLayout != null) {
            this.f12015m = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(frameLayout, R.id.sq0);
            C0ZHW c0zhw = this.w;
            if (c0zhw != null) {
                frameLayout2 = c0zhw.e;
            } else {
                frameLayout2 = null;
            }
            I0(frameLayout, frameLayout2);
        }
        Aweme aweme = this.e;
        if (aweme != null) {
            M0(null, aweme);
        }
    }

    public final void L0(long j, View view) {
        boolean z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCommentCountChange:监测到评论数量变化，更新快速评论区UI，当前获取的评论数量为");
        sb.append(j);
        sb.append(",isCmtCountZero的值为");
        sb.append(this.q);
        C1200500hEj.LIZIZ("SearchAiContentCommentModule", StringBuilderCache.release(sb));
        if (j <= 0) {
            z = true;
        } else {
            z = false;
        }
        if (Intrinsics.areEqual(Boolean.valueOf(z), this.q)) {
            C1200500hEj.LIZIZ("SearchAiContentCommentModule", "onCommentCountChange:没有发生变化，直接return");
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("handleFastCommentAreaVisibility: 当前是否零评论？");
        sb2.append(z);
        C1200500hEj.LIZIZ("SearchAiContentCommentModule", StringBuilderCache.release(sb2));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hwl);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewExtentionKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, z);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hlf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ViewExtentionKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, z);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ct1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        ViewExtentionKt.LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, !z);
        P0(view, z);
        this.q = Boolean.valueOf(z);
    }

    public final void P0(View view, boolean z) {
        ICommentInputManager iCommentInputManager = this.g;
        if (iCommentInputManager == null) {
            this.r = Boolean.valueOf(z);
            return;
        }
        C1068390dne c1068390dne = null;
        this.r = null;
        if (z) {
            MentionEditText mentionEditText = (MentionEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hwl);
            C0ZHL c0zhlB0 = B0();
            Intrinsics.checkNotNull(c0zhlB0);
            mentionEditText.setMentionTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(c0zhlB0.LIZ, R.color.__res_0x7f0603d9));
            this.p = mentionEditText;
            iCommentInputManager.LJIIJ(mentionEditText, "commentInputManager_edit");
            iCommentInputManager.LJIIJ(null, "commentInputManager_image");
            iCommentInputManager.LJIIJ(null, "commentInputManager_at");
            iCommentInputManager.LJIIJ(null, "commentInputManager_emoji");
            iCommentInputManager.LJIIJJI("commentInputManager_edit");
        } else {
            MentionEditText mentionEditText2 = (MentionEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.hwk);
            mentionEditText2.setMentionTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(mentionEditText2.getContext(), R.color.__res_0x7f0603d9));
            this.p = mentionEditText2;
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.iv_image);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.a56);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mxm);
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, (View.OnTouchListener) this.E.getValue());
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, (View.OnTouchListener) this.E.getValue());
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, (View.OnTouchListener) this.E.getValue());
            iCommentInputManager.LJIIJ(this.p, "commentInputManager_edit");
            iCommentInputManager.LJIIJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "commentInputManager_image");
            iCommentInputManager.LJIIJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "commentInputManager_at");
            iCommentInputManager.LJIIJ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "commentInputManager_emoji");
            iCommentInputManager.LJIIJJI("commentInputManager_edit");
            iCommentInputManager.LJIIJJI("commentInputManager_image");
            iCommentInputManager.LJIIJJI("commentInputManager_at");
            iCommentInputManager.LJIIJJI("commentInputManager_emoji");
        }
        MentionEditText mentionEditText3 = this.p;
        if (mentionEditText3 != null) {
            mentionEditText3.setKeyListener(null);
            mentionEditText3.setEllipsize(TextUtils.TruncateAt.END);
            mentionEditText3.addTextChangedListener(new TextWatcher() { // from class: X.0dnV
                @Override // android.text.TextWatcher
                public final void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
                }

                @Override // android.text.TextWatcher
                public final void afterTextChanged(Editable editable) {
                    if (editable == null) {
                        return;
                    }
                    C1068390dne c1068390dne2 = this.a.f12016t;
                    if (c1068390dne2 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("basicVM");
                        c1068390dne2 = null;
                    }
                    c1068390dne2.getClass();
                    c1068390dne2.b.setValue(editable);
                }
            });
            GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(mentionEditText3, (View.OnTouchListener) this.E.getValue());
            C1068390dne c1068390dne2 = this.f12016t;
            if (c1068390dne2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("basicVM");
            } else {
                c1068390dne = c1068390dne2;
            }
            Editable value = c1068390dne.b.getValue();
            if (value != null) {
                mentionEditText3.setText(value);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.0dnR, androidx.fragment.app.FragmentManager$FragmentLifecycleCallbacks] */
    public final void M0(FrameLayout frameLayout, Aweme aweme) {
        String str;
        String str2;
        boolean z;
        C0ZHL c0zhlB0 = B0();
        Intrinsics.checkNotNull(c0zhlB0);
        final FragmentManager childFragmentManager = c0zhlB0.LIZIZ.getChildFragmentManager();
        Intrinsics.checkNotNullExpressionValue(childFragmentManager, "getChildFragmentManager(...)");
        ?? r0 = new FragmentManager.FragmentLifecycleCallbacks() { // from class: X.0dnR
            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.fragment.app.FragmentManager.FragmentLifecycleCallbacks
            public final void onFragmentViewCreated(FragmentManager fm, Fragment f, View v, Bundle bundle) {
                Intrinsics.checkNotNullParameter(fm, "fm");
                Intrinsics.checkNotNullParameter(f, "f");
                Intrinsics.checkNotNullParameter(v, "v");
                if (f instanceof InterfaceC1056080dTn) {
                    C1200500hEj.LIZIZ("SearchAiContentCommentModule", "realAddCommentListFragment: 成功嵌入了评论列表的Fragment");
                    InterfaceC1056080dTn interfaceC1056080dTn = (InterfaceC1056080dTn) f;
                    this.a.i = interfaceC1056080dTn.mS();
                    interfaceC1056080dTn.Nm(this.a.l);
                    f.setUserVisibleHint(this.a.A);
                    C1068390dne c1068390dne = this.a.f12016t;
                    if (c1068390dne == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("basicVM");
                        c1068390dne = null;
                    }
                    c1068390dne.getClass();
                    c1068390dne.a.setValue(new SoftReference<>(f));
                    SearchAiOriginalCommentModule searchAiOriginalCommentModule = this.a;
                    C1068260dnR c1068260dnR = searchAiOriginalCommentModule.h;
                    if (c1068260dnR != null) {
                        childFragmentManager.unregisterFragmentLifecycleCallbacks(c1068260dnR);
                        searchAiOriginalCommentModule.h = null;
                    }
                }
            }
        };
        this.h = r0;
        boolean z2 = false;
        childFragmentManager.registerFragmentLifecycleCallbacks(r0, false);
        Rect rect = new Rect();
        String aid = aweme.getAid();
        C0Z9X c0z9x = this.d;
        FrameLayout frameLayout2 = null;
        if (c0z9x != null) {
            str = c0z9x.LIZJ;
        } else {
            str = null;
        }
        VideoCommentPageParam videoCommentPageParam = new VideoCommentPageParam(aid, str, 0, CommentListScene.AI_SEARCH_ORIGINAL);
        C0Z9X c0z9x2 = this.d;
        if (c0z9x2 != null) {
            str2 = c0z9x2.LIZJ;
        } else {
            str2 = null;
        }
        videoCommentPageParam.setEnterFrom(str2);
        videoCommentPageParam.setAuthorUid(aweme.getAuthorUid());
        videoCommentPageParam.setSource(0);
        videoCommentPageParam.setEnableComment(!aweme.isCmtSwt());
        CommentService.LIZ.getClass();
        videoCommentPageParam.setCommentClose(CommentServiceImpl.LLLL().LLII(aweme));
        if (!CommentServiceImpl.LLLL().LLII(aweme) && !CommentServiceImpl.LLLL().LLILL(aweme)) {
            z = true;
        } else {
            z = false;
        }
        videoCommentPageParam.setCommentLimited(z);
        videoCommentPageParam.forceRefresh(false);
        videoCommentPageParam.setForceHideKeyboard(true);
        videoCommentPageParam.setPreviousPage("ai_chat_original_page");
        videoCommentPageParam.setOpenFromType(4);
        videoCommentPageParam.setCustomColorMode(CommentColorMode.MODE_LIGHT_OR_DARK);
        videoCommentPageParam.setSearchAiOriginal(true);
        CommentListPanelConfig.Companion.getClass();
        C1052170dNU c1052170dNU = new C1052170dNU();
        c1052170dNU.LJII = false;
        videoCommentPageParam.setCommentListPanelConfig(c1052170dNU.LIZ());
        videoCommentPageParam.setExternalAbility(new InterfaceC1051180dLt() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.module.SearchAiOriginalCommentModule$generateCommentPageParam$1$1
            @Override // X.InterfaceC1051180dLt
            public final Function1<Boolean, Unit> LJJJJL() {
                return null;
            }

            @Override // X.InterfaceC1051180dLt
            public final Function1<C2082707z4, Unit> LL() {
                return null;
            }

            @Override // X.InterfaceC1051180dLt
            public final Function0<Unit> LLIIZ() {
                return null;
            }

            @Override // X.InterfaceC1051180dLt
            public final Function1<C0CVR, Unit> LLLLJ() {
                return null;
            }

            @Override // X.InterfaceC1051180dLt
            public final Function0<Unit> LLLZZIL() {
                return null;
            }

            @Override // X.InterfaceC1051180dLt
            public final Function0<Unit> LLZL() {
                return null;
            }

            @Override // X.InterfaceC1051180dLt
            public final Function0<Unit> f() {
                return null;
            }

            @Override // X.InterfaceC1051180dLt
            public final Function1<C1051150dLq, Unit> LLFZ() {
                return new ALambdaS908S0100000_24(this.a, 607);
            }

            @Override // X.InterfaceC1051180dLt
            public final Function0<Unit> LLLJIL() {
                return new ALambdaS855S0100000_24(this.a, 694);
            }
        });
        C1054560dRL.LIZ(videoCommentPageParam, new InterfaceC1051350dMA() { // from class: com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.content.module.SearchAiOriginalCommentModule$generateCommentPageParam$1$2
            @Override // X.InterfaceC1051350dMA
            public final InterfaceC1051350dMA SE() {
                return null;
            }

            @Override // X.InterfaceC1051350dMA
            public final ITrackContext mh() {
                return null;
            }

            @Override // X.InterfaceC1051350dMA
            public final InterfaceC1051350dMA referrerTrackNode() {
                return null;
            }

            @Override // X.InterfaceC1051350dMA
            public final void nh(C03B7 params, String eventName) {
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(eventName, "eventName");
                C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new ALambdaS832S0100000_1(params, 384));
                c1060860dbVLIZ.LIZIZ = eventName;
                c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.POST_COMMENT, SupportedCmtTrackChainEvents.POST_COMMENT_FINISH, SupportedCmtTrackChainEvents.CLICK_COMMENT_BUTTON);
            }
        });
        String str3 = "";
        if (frameLayout != null) {
            if (frameLayout.getGlobalVisibleRect(rect)) {
                CommentListFragment commentListFragmentLJIJJ = CommentServiceImpl.LLLL().LJIJJ(videoCommentPageParam, aweme, false);
                FragmentTransaction fragmentTransactionBeginTransaction = childFragmentManager.beginTransaction();
                fragmentTransactionBeginTransaction.replace(frameLayout.getId(), commentListFragmentLJIJJ, "comment_fragment");
                fragmentTransactionBeginTransaction.commitAllowingStateLoss();
                this.f = commentListFragmentLJIJJ;
                CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                String eventType = videoCommentPageParam.getEventType();
                if (eventType != null) {
                    str3 = eventType;
                }
                commentServiceLLLL.LLJI(str3, aweme, videoCommentPageParam, null);
                if (this.B && this.C) {
                    z2 = true;
                }
                O0(z2);
                H.setValue(true);
                C0ZHW c0zhw = this.w;
                if (c0zhw != null) {
                    frameLayout2 = c0zhw.e;
                }
                N0(this.n, frameLayout2);
                return;
            }
            C1200500hEj.LJ("SearchAiContentCommentModule", "realAddCommentListFragment: 尝试添加fragment时view未上屏", null);
            return;
        }
        if (this.f12015m == null) {
            return;
        }
        CommentListFragment commentListFragmentLJIJJ2 = CommentServiceImpl.LLLL().LJIJJ(videoCommentPageParam, aweme, false);
        FragmentTransaction fragmentTransactionBeginTransaction2 = childFragmentManager.beginTransaction();
        FrameLayout frameLayout3 = this.f12015m;
        Intrinsics.checkNotNull(frameLayout3);
        fragmentTransactionBeginTransaction2.replace(frameLayout3.getId(), commentListFragmentLJIJJ2, "comment_fragment");
        fragmentTransactionBeginTransaction2.commitAllowingStateLoss();
        this.f = commentListFragmentLJIJJ2;
        CommentService commentServiceLLLL2 = CommentServiceImpl.LLLL();
        String eventType2 = videoCommentPageParam.getEventType();
        if (eventType2 != null) {
            str3 = eventType2;
        }
        commentServiceLLLL2.LLJI(str3, aweme, videoCommentPageParam, null);
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        boolean zPush = SceneContextTracker.push(this, "onCreateView", "business");
        super.onCreateView(inflater, viewGroup, bundle);
        SceneContextTracker.pop(zPush);
        if (B0() != null) {
            C0ZHL c0zhlB0 = B0();
            Intrinsics.checkNotNull(c0zhlB0);
            C1068380dnd c1068380dndLIZ = C0KCU.LIZ(c0zhlB0.LIZJ);
            if (c1068380dndLIZ == null) {
                return;
            }
            this.u = c1068380dndLIZ;
            C1072130dtg<Lifecycle.Event> c1072130dtg = c1068380dndLIZ.a;
            C0ZHL c0zhlB02 = B0();
            Intrinsics.checkNotNull(c0zhlB02);
            LifecycleOwner viewLifecycleOwner = c0zhlB02.LIZIZ.getViewLifecycleOwner();
            Intrinsics.checkNotNullExpressionValue(viewLifecycleOwner, "getViewLifecycleOwner(...)");
            c1072130dtg.LIZLLL(viewLifecycleOwner, new C854303Fi(new ALambdaS908S0100000_24(this, 608)));
        }
    }
}
