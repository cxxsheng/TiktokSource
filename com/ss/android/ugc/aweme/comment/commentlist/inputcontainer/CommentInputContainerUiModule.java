package com.ss.android.ugc.aweme.comment.commentlist.inputcontainer;

import X.C08TW;
import X.C1037410czg;
import X.C1037450czk;
import X.C1037650d04;
import X.C1037670d06;
import X.C1037680d07;
import X.C1038650d1g;
import X.C1038660d1h;
import X.C1038720d1n;
import X.C1041280d5v;
import X.C1043750d9u;
import X.C1047100dFJ;
import X.C1047690dGG;
import X.C1052020dNF;
import X.C1056400dUJ;
import X.InterfaceC1037480czn;
import X.InterfaceC1038690d1k;
import X.InterfaceC1038700d1l;
import X.InterfaceC1038710d1m;
import X.InterfaceC1038730d1o;
import X.InterfaceC1039100d2P;
import X.InterfaceC1041800d6l;
import X.InterfaceC1049520dJD;
import X.InterfaceC1056560dUZ;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig;
import com.ss.android.ugc.aweme.comment.param.NotLoginParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.settings.CommentControlUtil;
import com.ss.android.ugc.aweme.comment.ui.CommentListFragment;
import com.ss.android.ugc.aweme.comment.util.CommentHelper;
import com.ss.android.ugc.aweme.experiment.CommentFeatureSettingsForListFragmentAbilityCoupling;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentInputContainerUiModule extends C1038650d1g<C1037410czg, C1037650d04> implements InterfaceC1038730d1o {
    public final C1047690dGG e;
    public ViewGroup f;
    public final C1038660d1h g;
    public InterfaceC1038700d1l h;

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJIL() throws Throwable {
        LJJIIJZLJL();
    }

    @Override // X.InterfaceC1038730d1o
    public final ViewGroup getContainer() {
        return this.f;
    }

    public final void LJJIIJZLJL() throws Throwable {
        boolean z;
        CommentListPanelConfig commentListPanelConfig;
        NotLoginParam notLoginParam;
        Aweme awemeLIZIZ;
        InterfaceC1038700d1l interfaceC1038700d1lLIZ;
        View view;
        CommentListPanelConfig commentListPanelConfig2;
        C1047690dGG c1047690dGG = this.e;
        VideoCommentPageParam videoCommentPageParam = c1047690dGG.h;
        if (c1047690dGG.e == null) {
            return;
        }
        Lazy lazy = CommentHelper.LIZ;
        if (videoCommentPageParam != null && (((commentListPanelConfig2 = videoCommentPageParam.getCommentListPanelConfig()) != null && commentListPanelConfig2.isCanShowExternalBar()) || videoCommentPageParam.isSlidesDetail())) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            ViewGroup viewGroup = this.f;
            if (viewGroup != null) {
                viewGroup.setVisibility(8);
            }
            C1038660d1h c1038660d1h = this.g;
            C1047690dGG c1047690dGG2 = this.e;
            VideoCommentPageParam videoCommentPageParam2 = c1047690dGG2.h;
            CommentRoot<?> commentRoot = c1047690dGG2.d;
            if (commentRoot != null) {
                awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
            } else {
                awemeLIZIZ = null;
            }
            c1038660d1h.getClass();
            if (videoCommentPageParam2 != null && awemeLIZIZ != null) {
                Iterator<InterfaceC1038690d1k> it = c1038660d1h.LIZ.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    InterfaceC1038690d1k next = it.next();
                    if (next.LIZIZ(videoCommentPageParam2)) {
                        C1038720d1n c1038720d1nLJJIIJ = LJJIIJ(next.getTagName());
                        if (c1038720d1nLJJIIJ == null) {
                            break;
                        }
                        if (((LinkedHashMap) c1038660d1h.LIZIZ).get(next) != null) {
                            interfaceC1038700d1lLIZ = (InterfaceC1038700d1l) ((LinkedHashMap) c1038660d1h.LIZIZ).get(next);
                            if (interfaceC1038700d1lLIZ != null) {
                                interfaceC1038700d1lLIZ.LIZ(c1038720d1nLJJIIJ);
                            }
                        } else {
                            interfaceC1038700d1lLIZ = next.LIZ(c1038720d1nLJJIIJ);
                            c1038660d1h.LIZIZ.put(next, interfaceC1038700d1lLIZ);
                            interfaceC1038700d1lLIZ.LIZ(c1038720d1nLJJIIJ);
                        }
                    }
                }
                interfaceC1038700d1lLIZ = null;
            } else {
                interfaceC1038700d1lLIZ = null;
            }
            InterfaceC1038700d1l interfaceC1038700d1l = this.h;
            if (interfaceC1038700d1lLIZ != interfaceC1038700d1l || interfaceC1038700d1lLIZ == null) {
                if (interfaceC1038700d1l != null && (view = interfaceC1038700d1l.getView()) != null) {
                    view.setVisibility(8);
                }
                InterfaceC1038700d1l interfaceC1038700d1l2 = this.h;
                if (interfaceC1038700d1l2 != null) {
                    interfaceC1038700d1l2.unbind();
                }
                this.h = null;
                if (interfaceC1038700d1lLIZ == null) {
                    return;
                }
            }
            View view2 = interfaceC1038700d1lLIZ.getView();
            if (view2 != null) {
                view2.setVisibility(0);
            }
            this.h = interfaceC1038700d1lLIZ;
            return;
        }
        CommentRoot<?> commentRoot2 = this.e.d;
        if (videoCommentPageParam != null && (commentListPanelConfig = videoCommentPageParam.getCommentListPanelConfig()) != null && commentListPanelConfig.isHasBottomInputBar()) {
            CommentControlUtil.LIZ.getClass();
            if (CommentControlUtil.LJII(videoCommentPageParam, commentRoot2) && !videoCommentPageParam.isCommentClose()) {
                Fragment fragment = this.e.e;
                if (videoCommentPageParam == null || (notLoginParam = videoCommentPageParam.getNotLoginParam()) == null || !notLoginParam.isCommentInputBarDisable() || !(fragment instanceof CommentListFragment)) {
                    ViewGroup viewGroup2 = this.f;
                    if (viewGroup2 != null) {
                        viewGroup2.setVisibility(0);
                        int childCount = viewGroup2.getChildCount();
                        for (int i = 0; i < childCount; i++) {
                            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup2, i);
                            Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt, "getChildAt(...)");
                            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt.setVisibility(8);
                        }
                    }
                    C1047690dGG c1047690dGG3 = this.e;
                    VideoCommentPageParam videoCommentPageParam3 = c1047690dGG3.h;
                    Fragment fragment2 = c1047690dGG3.e;
                    if (fragment2 == null || videoCommentPageParam3 == null) {
                        return;
                    }
                    if (C1047100dFJ.LJII(c1047690dGG3.d)) {
                        if (C1037450czk.LIZ) {
                            VM vm = this.a;
                            C08TW event = C1037670d06.LIZ;
                            vm.getClass();
                            Intrinsics.checkNotNullParameter(event, "event");
                            vm.cl1(event);
                            return;
                        }
                        InterfaceC1037480czn interfaceC1037480czn = (InterfaceC1037480czn) C1056400dUJ.LIZ(InterfaceC1037480czn.class, fragment2);
                        if (interfaceC1037480czn == null) {
                            return;
                        }
                        interfaceC1037480czn.xL();
                        return;
                    }
                    if (C1037450czk.LIZ) {
                        VM vm2 = this.a;
                        C08TW event2 = C1037680d07.LIZ;
                        vm2.getClass();
                        Intrinsics.checkNotNullParameter(event2, "event");
                        vm2.cl1(event2);
                        return;
                    }
                    InterfaceC1039100d2P interfaceC1039100d2P = (InterfaceC1039100d2P) C1056400dUJ.LIZ(InterfaceC1039100d2P.class, fragment2);
                    if (interfaceC1039100d2P != null) {
                        interfaceC1039100d2P.Df(0);
                    }
                    InterfaceC1039100d2P interfaceC1039100d2P2 = (InterfaceC1039100d2P) C1056400dUJ.LIZ(InterfaceC1039100d2P.class, fragment2);
                    if (interfaceC1039100d2P2 == null) {
                        return;
                    }
                    interfaceC1039100d2P2.z00();
                    return;
                }
            }
        }
        ViewGroup viewGroup3 = this.f;
        if (viewGroup3 == null) {
            return;
        }
        viewGroup3.setVisibility(8);
    }

    public final C1038720d1n LJJIIJ(String tag) {
        Aweme awemeLIZIZ;
        Fragment fragment;
        ViewGroup viewGroupW5;
        C1043750d9u c1043750d9u;
        InterfaceC1049520dJD interfaceC1049520dJD;
        Intrinsics.checkNotNullParameter(tag, "tag");
        C1047690dGG c1047690dGG = this.e;
        VideoCommentPageParam videoCommentPageParam = c1047690dGG.h;
        CommentRoot<?> commentRoot = c1047690dGG.d;
        if (commentRoot != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        } else {
            awemeLIZIZ = null;
        }
        Fragment fragment2 = this.e.e;
        if (awemeLIZIZ == null || fragment2 == null || videoCommentPageParam == null || !Intrinsics.areEqual(tag, "related_video_comment") || (fragment = this.e.e) == null) {
            return null;
        }
        if (CommentFeatureSettingsForListFragmentAbilityCoupling.LIZ()) {
            InterfaceC1041800d6l interfaceC1041800d6l = (InterfaceC1041800d6l) C1056400dUJ.LIZ(InterfaceC1041800d6l.class, fragment);
            if (interfaceC1041800d6l == null) {
                return null;
            }
            viewGroupW5 = interfaceC1041800d6l.w5();
        } else {
            InterfaceC1038710d1m interfaceC1038710d1m = (InterfaceC1038710d1m) C1056400dUJ.LIZ(InterfaceC1038710d1m.class, fragment);
            if (interfaceC1038710d1m == null) {
                return null;
            }
            viewGroupW5 = interfaceC1038710d1m.w5();
        }
        if (viewGroupW5 == null || (c1043750d9u = this.e.i) == null || (interfaceC1049520dJD = c1043750d9u.G) == null) {
            return null;
        }
        return new C1038720d1n(awemeLIZIZ, videoCommentPageParam, viewGroupW5, interfaceC1049520dJD, fragment2, new ALambdaS855S0100000_24(this, 273));
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        int i;
        CommentListPanelConfig commentListPanelConfig;
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        ViewGroup viewGroup3 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.lwr);
        this.f = viewGroup3;
        if (viewGroup3 != null) {
            VideoCommentPageParam videoCommentPageParam = this.e.h;
            if (videoCommentPageParam != null && (commentListPanelConfig = videoCommentPageParam.getCommentListPanelConfig()) != null && !commentListPanelConfig.isHasBottomInputBar()) {
                i = 8;
            } else {
                i = 0;
            }
            viewGroup3.setVisibility(i);
        }
        if (this.e.f && (viewGroup2 = this.f) != null) {
            viewGroup2.setPadding(viewGroup2.getPaddingLeft(), viewGroup2.getPaddingTop(), 0, viewGroup2.getPaddingBottom());
        }
        CommentColorMode commentColorMode = this.e.g;
        if (C1041280d5v.LJFF(commentColorMode)) {
            ViewGroup viewGroup4 = this.f;
            if (viewGroup4 != null) {
                viewGroup4.setBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.e.b, R.color.__res_0x7f060117));
            }
        } else if (C1041280d5v.LIZLLL(commentColorMode) && (viewGroup = this.f) != null) {
            viewGroup.setBackground(ContextCompat.getDrawable(this.e.b, R.drawable.__res_0x7f0807e4));
        }
        VM vm = this.a;
        InterfaceC1056560dUZ interfaceC1056560dUZ = new InterfaceC1056560dUZ() { // from class: X.0d1j
            @Override // X.InterfaceC1056560dUZ
            public void onEventReceive(C08TW event) throws Throwable {
                Intrinsics.checkNotNullParameter(event, "event");
                if (event instanceof C1047950dGg) {
                    this.LIZ.LJJIIJZLJL();
                }
            }
        };
        vm.getClass();
        vm.e = interfaceC1056560dUZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentInputContainerUiModule(C1047690dGG cmtContext, C1037650d04 viewModel) {
        super(viewModel);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.e = cmtContext;
        this.g = new C1038660d1h();
        Fragment fragment = cmtContext.e;
        if (fragment != null) {
            C1056400dUJ.LIZLLL(InterfaceC1038730d1o.class, this, fragment);
        }
    }
}
