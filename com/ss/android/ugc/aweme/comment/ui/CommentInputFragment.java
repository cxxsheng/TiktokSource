package com.ss.android.ugc.aweme.comment.ui;

import X.AbstractC1054300dQv;
import X.AbstractC1055540dSv;
import X.AbstractC1055640dT5;
import X.C03B7;
import X.C0BJV;
import X.C0LML;
import X.C0UR9;
import X.C1038580d1Z;
import X.C1041290d5w;
import X.C1047100dFJ;
import X.C1047380dFl;
import X.C1047430dFq;
import X.C1048340dHJ;
import X.C1048570dHg;
import X.C1048700dHt;
import X.C1049320dIt;
import X.C1050820dLJ;
import X.C1051100dLl;
import X.C1052020dNF;
import X.C1054360dR1;
import X.C1055130dSG;
import X.C1055180dSL;
import X.C1055260dST;
import X.C1056400dUJ;
import X.C1057280dVj;
import X.C1060860dbV;
import X.C1060870dbW;
import X.C1063530dfo;
import X.C1065250dia;
import X.C1068710doA;
import X.C114G;
import X.C1317804yz;
import X.C1317904z0;
import X.C1351460lAD;
import X.C14HE;
import X.C1IUN;
import X.C213500lG;
import X.C21629419e5;
import X.C2255381D9h;
import X.C846490X2m;
import X.C920003bv;
import X.InterfaceC1047640dGB;
import X.InterfaceC1049520dJD;
import X.InterfaceC1049920dJr;
import X.InterfaceC1051350dMA;
import X.InterfaceC1052670dOI;
import X.InterfaceC1054410dR6;
import X.InterfaceC1054920dRv;
import Y.ACListenerS255S0200000_24;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS550S0100000_24;
import Y.ACListenerS61S0100000_24;
import Y.AObjectS162S0100000_24;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.view.MarginLayoutParamsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.ies.dmt.ui.widget.DmtEditText;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.aweme.track.chain.ITrackContext;
import com.bytedance.ies.uikit.base.AbsFragment;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.closefriends.service.MomentService;
import com.ss.android.ugc.aweme.comment.CommentServiceImpl;
import com.ss.android.ugc.aweme.comment.api.bravo.config.BravoInputConfig;
import com.ss.android.ugc.aweme.comment.commentinputmanager.CommentInputManager;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.BravoCommentDetailFeedInputAlignAB;
import com.ss.android.ugc.aweme.comment.experiment.BravoCommentDetailFeedInputOptAB;
import com.ss.android.ugc.aweme.comment.input.ContentModelTAG;
import com.ss.android.ugc.aweme.comment.input.InputContent;
import com.ss.android.ugc.aweme.comment.model.AudioModel;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentResponse;
import com.ss.android.ugc.aweme.comment.param.CommentInputParam;
import com.ss.android.ugc.aweme.comment.param.HintConfig;
import com.ss.android.ugc.aweme.comment.param.PublishMobParam;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.services.CommentService;
import com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam;
import com.ss.android.ugc.aweme.comment.services.OnKeyBoardService;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.statistics.CommentStatisticsPart2;
import com.ss.android.ugc.aweme.comment.statistics.SupportedCmtTrackChainEvents;
import com.ss.android.ugc.aweme.comment.ui.CommentInputFragment;
import com.ss.android.ugc.aweme.comment.ui.FastEmojiCommentEditManager;
import com.ss.android.ugc.aweme.comment.ui.NormalCommentEditManager;
import com.ss.android.ugc.aweme.comment.util.VideoCommentHelper;
import com.ss.android.ugc.aweme.detail.ui.FadeImageView;
import com.ss.android.ugc.aweme.experiment.CommentFixKeyboardLeakMemorySettings;
import com.ss.android.ugc.aweme.experiment.CommentVideoCommentExperiment;
import com.ss.android.ugc.aweme.experiment.CommentXiguaToFeedExperiment;
import com.ss.android.ugc.aweme.familiar.feed.api.FamiliarFeedService;
import com.ss.android.ugc.aweme.familiar.feed.api.FeedPinchService;
import com.ss.android.ugc.aweme.familiar.service.BrandService;
import com.ss.android.ugc.aweme.feed.api.GlobalApiKt;
import com.ss.android.ugc.aweme.feed.experiment.FeedProfileRewardEntranceExperiment;
import com.ss.android.ugc.aweme.feed.experiment.LPPEnableCleanModeAB;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeStatus;
import com.ss.android.ugc.aweme.feed.model.LiveCommentHideEvent;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.cleanmode.CleanModeServiceImpl;
import com.ss.android.ugc.aweme.feed.plato.core.play.FeedPlayerContext;
import com.ss.android.ugc.aweme.privacy.service.PrivacyPermissionService;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.social.at.MentionEditText;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallResult;
import com.ss.aweme.paas.CallScope;
import com.ss.ugc.aweme.AdmireAuth;
import java.util.Objects;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS437S0000000_24;
import kotlin.jvm.internal.ALambdaS166S0110000_24;
import kotlin.jvm.internal.ALambdaS342S0300000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS961S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.greenrobot.eventbus.Subscribe;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class CommentInputFragment extends AbsFragment implements C0LML, InterfaceC1051350dMA {
    public static final /* synthetic */ int Q = 0;
    public String A;
    public String B;
    public String C;
    public boolean D;
    public boolean E;
    public boolean F;
    public String G;
    public NormalCommentEditManager H;
    public boolean M;
    public int N;

    /* renamed from: O, reason: collision with root package name */
    public AObjectS162S0100000_24 f9009O;
    public MentionEditText c;
    public InterceptTouchFrameLayout d;
    public View e;
    public ViewGroup f;
    public TextView g;
    public ViewGroup h;
    public ViewGroup j;
    public C1048700dHt k;
    public Runnable l;

    /* renamed from: m, reason: collision with root package name */
    public C1048570dHg f9010m;
    public ViewGroup n;
    public View o;
    public DmtTextView p;
    public View q;
    public View r;
    public View s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f9011t;
    public View u;
    public View v;
    public C2255381D9h w;
    public InterfaceC1054920dRv x;
    public CommentInputManager y;
    public InterfaceC1052670dOI z;
    public String I = "";

    /* renamed from: J, reason: collision with root package name */
    public boolean f9008J = true;
    public boolean K = true;
    public int L = -1;
    public final Lazy P = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 344));

    @Override // X.InterfaceC1051350dMA
    public final InterfaceC1051350dMA SE() {
        return null;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/ss/android/ugc/aweme/comment/ui/CommentInputFragment";
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "CommentInputFragment";
    }

    @Override // X.C0LML
    public final void hideIme() {
    }

    @Override // X.InterfaceC1051350dMA
    public final ITrackContext mh() {
        return null;
    }

    @Override // X.InterfaceC1051350dMA
    public final InterfaceC1051350dMA referrerTrackNode() {
        return null;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onPause() throws NoSuchMethodException, SecurityException {
        super.onPause();
        this.mStatusActive = false;
    }

    public final FeedParam LJJIL() {
        InterfaceC1054920dRv interfaceC1054920dRv = this.x;
        if (interfaceC1054920dRv != null) {
            return interfaceC1054920dRv.h8();
        }
        return null;
    }

    @Override // X.C0LML
    public final void dg() {
        GlobalApiKt.ifNotNull(this.v, this.c, AFLambdaS437S0000000_24.get$arr$(7));
    }

    public final String getEventType() {
        String eventType;
        InterfaceC1054920dRv interfaceC1054920dRv = this.x;
        if (interfaceC1054920dRv == null || (eventType = interfaceC1054920dRv.getEventType()) == null) {
            return "";
        }
        return eventType;
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, com.bytedance.ies.uikit.base.IComponent
    public final boolean isViewValid() {
        if (super.isViewValid() && getContext() != null) {
            return true;
        }
        return false;
    }

    @Override // X.C0LML
    public final void N8() {
        this.D = true;
        View view = this.e;
        if (view != null) {
            view.setVisibility(4);
        }
        View view2 = this.e;
        if (view2 != null) {
            view2.setEnabled(false);
        }
    }

    @Override // X.C0LML
    public final void SN() {
        CommentInputManager commentInputManager;
        if (!isViewValid()) {
            return;
        }
        MentionEditText mentionEditText = this.c;
        if (mentionEditText != null) {
            mentionEditText.setFocusable(false);
        }
        if (isViewValid() && (commentInputManager = this.y) != null) {
            commentInputManager.wd();
        }
    }

    @Override // X.C0LML
    public final DmtEditText bu() {
        View view = getView();
        if (view != null) {
            return (DmtEditText) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_r);
        }
        return null;
    }

    @Override // X.C0LML
    public final void dismissAllowingStateLoss() {
        Fragment fragmentFindFragmentByTag;
        FragmentManager fragmentManager = getFragmentManager();
        if (fragmentManager != null && (fragmentFindFragmentByTag = fragmentManager.findFragmentByTag("comment_input_tag")) != null) {
            FragmentTransaction fragmentTransactionBeginTransaction = fragmentManager.beginTransaction();
            fragmentTransactionBeginTransaction.remove(fragmentFindFragmentByTag);
            fragmentTransactionBeginTransaction.commitAllowingStateLoss();
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onResume() throws NoSuchMethodException, SecurityException {
        super.onResume();
        SN();
        InterfaceC1054920dRv interfaceC1054920dRv = this.x;
        if (interfaceC1054920dRv != null) {
            interfaceC1054920dRv.onInternalEvent(new C21629419e5(9));
        }
    }

    public final CommentRoot<?> LJIIJJI() {
        CommentRoot<?> commentRootLJIIJJI;
        Aweme aweme;
        InterfaceC1054920dRv interfaceC1054920dRv = this.x;
        if (interfaceC1054920dRv != null) {
            commentRootLJIIJJI = interfaceC1054920dRv.LJIIJJI();
        } else {
            commentRootLJIIJJI = null;
        }
        Aweme awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI);
        if (awemeLIZIZ != null && (aweme = awemeLIZIZ.commentFeedOuterAweme) != null) {
            return C1050820dLJ.LIZ(aweme);
        }
        InterfaceC1054920dRv interfaceC1054920dRv2 = this.x;
        if (interfaceC1054920dRv2 == null) {
            return null;
        }
        return interfaceC1054920dRv2.LJIIJJI();
    }

    @Override // X.C0LML
    public final void mG() {
        int i = 0;
        this.D = false;
        boolean zIsPinchingOrStableView = FeedPinchService.INSTANCE.getPinchService().isPinchingOrStableView(getActivity(), getEventType());
        if (TextUtils.equals(getEventType(), "comment_board") || !zIsPinchingOrStableView || !LPPEnableCleanModeAB.LIZ()) {
            View view = this.e;
            if (view != null) {
                if (this.E) {
                    i = 4;
                }
                view.setVisibility(i);
            }
            View view2 = this.e;
            if (view2 != null) {
                view2.setEnabled(true);
            }
        }
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.x = null;
        EventBusWrapper.unregister(this);
        CommentInputManager commentInputManager = this.y;
        if (commentInputManager != null) {
            commentInputManager.destroy();
        }
        if (CommentFixKeyboardLeakMemorySettings.LIZ()) {
            View view = this.e;
            if (view != null) {
                TimonTransmit.android_view_View_removeCallbacks(view, this.l);
            }
            View view2 = this.e;
            if (view2 != null) {
                TimonTransmit.android_view_View_removeCallbacks(view2, null);
            }
            this.l = null;
        }
        if (C213500lG.LIZ == 1) {
            AObjectS162S0100000_24 aObjectS162S0100000_24 = this.f9009O;
            if (aObjectS162S0100000_24 != null) {
                CleanModeServiceImpl.LJJIIJ().removeNonHolderCleanObserver(getActivity(), aObjectS162S0100000_24);
            }
            this.f9009O = null;
        }
    }

    public final Comment uV() {
        InterfaceC1054920dRv interfaceC1054920dRv = this.x;
        if (interfaceC1054920dRv != null && interfaceC1054920dRv.getReplyComment() != null) {
            InterfaceC1054920dRv interfaceC1054920dRv2 = this.x;
            if (interfaceC1054920dRv2 == null) {
                return null;
            }
            return interfaceC1054920dRv2.getReplyComment();
        }
        C1055180dSL c1055180dSLLIZ = C1054360dR1.LIZ(getActivity(), ContentModelTAG.DEFAULT);
        if (!(c1055180dSLLIZ instanceof InterfaceC1054410dR6) || c1055180dSLLIZ == null) {
            return null;
        }
        return c1055180dSLLIZ.zF0();
    }

    public final int vV() {
        if (C1047100dFJ.LJII(LJIIJJI()) && C1IUN.LIZJ.LLJJL()) {
            ViewGroup viewGroup = this.n;
            if (viewGroup == null) {
                return 8;
            }
            return viewGroup.getVisibility();
        }
        ViewGroup viewGroup2 = this.f;
        if (viewGroup2 == null) {
            return 8;
        }
        return viewGroup2.getVisibility();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [T, java.lang.Boolean] */
    public final boolean zV() {
        String tabName;
        CommentRoot<?> commentRootLJIIJJI;
        Aweme awemeLIZIZ;
        AdmireAuth admireAuth;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            CallResult callResult = callScope.getCallResult();
            boolean z = false;
            if (TextUtils.equals(this.A, "others_homepage")) {
                FeedParam feedParamLJJIL = LJJIL();
                if (feedParamLJJIL != null) {
                    tabName = feedParamLJJIL.getTabName();
                } else {
                    tabName = null;
                }
                if (Intrinsics.areEqual(tabName, "output") && (commentRootLJIIJJI = LJIIJJI()) != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI)) != null && (admireAuth = awemeLIZIZ.admireAuth) != null && admireAuth.authorCanAdmire == 1) {
                    Lazy lazy = FeedProfileRewardEntranceExperiment.LIZ;
                    if (((Number) lazy.getValue()).intValue() == 1 || ((Number) lazy.getValue()).intValue() == 2) {
                        z = true;
                    }
                }
            }
            callResult.value = Boolean.valueOf(z);
        }
        return ((Boolean) callScope.getCallResult().value).booleanValue();
    }

    @Override // X.C0LML
    public final void i3() {
        C1055130dSG c1055130dSG;
        Object objEm;
        FeedPlayerContext feedPlayerContext;
        String str;
        String cid;
        if (this.c == null) {
            return;
        }
        if (this.K) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                C1055180dSL c1055180dSLLIZ = C1047380dFl.LIZ(activity);
                CommentRoot<?> commentRootLJIIJJI = LJIIJJI();
                if (commentRootLJIIJJI != null) {
                    str = commentRootLJIIJJI.LIZ;
                } else {
                    str = null;
                }
                Comment commentUV = uV();
                if (commentUV != null) {
                    cid = commentUV.getCid();
                } else {
                    cid = null;
                }
                InputContent inputContentZN = c1055180dSLLIZ.ZN(str, cid, true);
                if (inputContentZN != null) {
                    AudioModel audioModel = inputContentZN.LJII;
                    inputContentZN.LJII = null;
                    InterfaceC1049920dJr interfaceC1049920dJr = inputContentZN.LIZJ;
                    if (interfaceC1049920dJr != null) {
                        interfaceC1049920dJr.invoke(audioModel, null);
                    }
                }
            }
            C1063530dfo.LIZLLL = false;
        }
        CommentInputManager commentInputManager = this.y;
        if (commentInputManager != null) {
            if (C1047430dFq.LIZ()) {
                commentInputManager.p5(false);
            } else {
                commentInputManager.p5(true);
            }
        }
        if (this.K) {
            C1048340dHJ c1048340dHJLIZ = C1041290d5w.LIZ();
            if (c1048340dHJLIZ != null) {
                c1048340dHJLIZ.d = false;
                c1048340dHJLIZ.e = false;
            }
            CommentInputManager commentInputManager2 = this.y;
            if (commentInputManager2 != null && (c1055130dSG = commentInputManager2.LIZIZ) != null) {
                InterfaceC1054920dRv interfaceC1054920dRv = this.x;
                if (interfaceC1054920dRv != null) {
                    objEm = interfaceC1054920dRv.Em();
                } else {
                    objEm = null;
                }
                if (objEm instanceof FeedPlayerContext) {
                    feedPlayerContext = (FeedPlayerContext) objEm;
                } else {
                    feedPlayerContext = null;
                }
                c1055130dSG.q = feedPlayerContext;
            }
        } else {
            this.K = true;
        }
        NormalCommentEditManager normalCommentEditManager = this.H;
        if (normalCommentEditManager != null) {
            normalCommentEditManager.i3();
        }
        this.G = null;
    }

    @Override // X.C0LML
    public final void aJ(float f) {
        View view = this.u;
        if (view != null) {
            view.setAlpha(f);
        }
    }

    @Override // X.C0LML
    public final void v1(boolean z) {
        NormalCommentEditManager normalCommentEditManager = this.H;
        if (normalCommentEditManager != null) {
            normalCommentEditManager.v1(z);
        }
    }

    @Override // X.C0LML
    public final void Db(boolean z) {
        InterceptTouchFrameLayout interceptTouchFrameLayout = this.d;
        if (interceptTouchFrameLayout != null) {
            interceptTouchFrameLayout.setRejectTouch(!z);
        }
    }

    @Override // X.C0LML
    public final void Sa(boolean z) {
        GlobalApiKt.ifNotNull(this.v, this.c, new ALambdaS166S0110000_24(z, this, 2));
    }

    @Override // X.C0LML
    public final void gN(boolean z) {
        this.M = z;
        NormalCommentEditManager normalCommentEditManager = this.H;
        if (normalCommentEditManager != null) {
            normalCommentEditManager.l3(z);
        }
    }

    @Override // X.C0LML
    public final void onPageSelected(final int i) {
        C1048570dHg c1048570dHg = this.f9010m;
        if (c1048570dHg != null) {
            c1048570dHg.LJFF(new C0UR9(i) { // from class: X.0UR8
                public final int LIZ;

                public final Object[] LIZ() {
                    return new Object[]{Integer.valueOf(this.LIZ)};
                }

                public final boolean equals(Object obj) {
                    if (this == obj) {
                        return true;
                    }
                    if (obj instanceof C0UR8) {
                        return CheckNpe.checkEqual(((C0UR8) obj).LIZ(), LIZ());
                    }
                    return false;
                }

                public final int hashCode() {
                    return Objects.hash(LIZ());
                }

                public final String toString() {
                    return CheckNpe.toStringFormat("BottomComponentEvent$OnPageSelectEvent:%s", LIZ());
                }

                {
                    this.LIZ = i;
                }
            });
        }
    }

    @Override // X.C0LML
    public final void ON(boolean z) {
        int i;
        this.f9011t = z;
        if (!zV()) {
            if (z) {
                i = 4;
            } else {
                i = 0;
            }
            wV(i);
        }
    }

    @Override // X.C0LML
    public final void cb(final String str) {
        Intrinsics.checkNotNullParameter(str, "str");
        CommentInputManager commentInputManager = this.y;
        if (commentInputManager != null) {
            commentInputManager.LJIILL(new ICmtInputManagerParam() { // from class: X.0dRy
                @Override // com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam
                public final void updateParam(CommentInputParam commentInputParam) {
                    HintConfig hintConfig;
                    if (commentInputParam != null && (hintConfig = commentInputParam.LJI) != null) {
                        String str2 = str;
                        Intrinsics.checkNotNullParameter(str2, "<set-?>");
                        hintConfig.LIZIZ = str2;
                    }
                }
            });
        }
        i3();
    }

    @Subscribe
    public final void onLiveCommentHideEvent(LiveCommentHideEvent liveCommentHideEvent) {
        View view = this.e;
        if (view != null && view.getVisibility() == 4) {
            return;
        }
        kB(true, true);
    }

    @Subscribe
    public final void onCommentEvent(C1051100dLl event) {
        String str;
        CommentInputManager commentInputManager;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZ == 8) {
            Object obj = event.LIZIZ;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
            CommentRoot<?> commentRootLJIIJJI = LJIIJJI();
            if (commentRootLJIIJJI != null) {
                str = commentRootLJIIJJI.LIZ;
            } else {
                str = null;
            }
            if (Intrinsics.areEqual(str, obj) && (commentInputManager = this.y) != null) {
                commentInputManager.wd();
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        ViewParent parent;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (this.N != newConfig.screenWidthDp) {
            View view = this.u;
            View view2 = null;
            if (view != null) {
                parent = view.getParent();
            } else {
                parent = null;
            }
            if (parent instanceof View) {
                view2 = parent;
            }
            AV(view, view2);
            this.N = newConfig.screenWidthDp;
        }
    }

    @Subscribe
    public final void onDislikeAwemeEvent(C1351460lAD event) {
        int iHashCode;
        Intrinsics.checkNotNullParameter(event, "event");
        if (getActivity() != null) {
            int i = event.LJ;
            FragmentActivity activity = getActivity();
            if (activity != null) {
                iHashCode = activity.hashCode();
            } else {
                iHashCode = 0;
            }
            if (i != iHashCode || event.LIZIZ != 2 || event.LJII) {
                return;
            }
            if (event.LIZ) {
                N8();
            } else {
                mG();
            }
        }
    }

    @Override // X.C0LML
    public final void pK(boolean z) throws Resources.NotFoundException {
        if (isViewValid()) {
            if (C114G.LIZIZ.LJFF(getEventType()) && !this.F) {
                if (LJIIJJI() != null) {
                    CommentRoot<?> commentRootLJIIJJI = LJIIJJI();
                    if (commentRootLJIIJJI != null && commentRootLJIIJJI.LJ()) {
                        return;
                    }
                } else {
                    return;
                }
            }
            LP(z);
        }
    }

    @Override // X.C0LML
    public final void rv(float f) throws Resources.NotFoundException {
        int i;
        View view = this.e;
        if (view == null) {
            return;
        }
        view.setAlpha(f);
        View view2 = this.e;
        boolean z = false;
        if (view2 != null) {
            if (f > 0.0f) {
                i = 0;
            } else {
                i = 4;
            }
            view2.setVisibility(i);
        }
        if (f > 0.0f) {
            z = true;
        }
        pK(z);
    }

    public final void wV(int i) {
        View view;
        Integer num = 8;
        num.intValue();
        if (BravoCommentDetailFeedInputOptAB.LIZIZ() && i == 4) {
            i = num.intValue();
        }
        View view2 = this.r;
        if (view2 != null) {
            view2.setVisibility(i);
        }
        if (((Boolean) BravoCommentDetailFeedInputOptAB.LIZJ.getValue()).booleanValue() && (view = this.s) != null) {
            view.setVisibility(i);
        }
    }

    @Override // X.C0LML
    public final void LP(boolean z) throws Resources.NotFoundException {
        ViewGroup.LayoutParams layoutParams;
        float f;
        View view;
        this.F = true;
        if (!isViewValid()) {
            return;
        }
        View view2 = this.e;
        if (view2 != null) {
            layoutParams = view2.getLayoutParams();
        } else {
            layoutParams = null;
        }
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        int i = 0;
        if (z) {
            if (vV() == 8) {
                xV(true);
                int i2 = C14HE.LJIIL;
                C920003bv.LIZ.getClass();
                boolean z2 = C14HE.LJIILIIL;
                if (z2) {
                    ViewUtils.LJIILIIL(this.q, 8);
                } else {
                    ViewUtils.LJIILIIL(this.q, 0);
                }
                int dimensionPixelOffset = requireContext().getResources().getDimensionPixelOffset(R.dimen.__res_0x7f0701e2);
                marginLayoutParams.height = dimensionPixelOffset;
                if (z2) {
                    marginLayoutParams.height = dimensionPixelOffset + C14HE.LJII(getActivity());
                }
                View view3 = this.e;
                if (view3 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view3, marginLayoutParams);
                }
            }
            if (this.E) {
                ALog.d("inputBottomShow", "setInputVisiable true when livemode ");
            }
        } else if (vV() == 0) {
            xV(false);
            View view4 = this.q;
            if (view4 != null) {
                view4.setVisibility(8);
            }
            marginLayoutParams.height = 1;
            View view5 = this.e;
            if (view5 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view5, marginLayoutParams);
            }
        }
        FeedParam feedParamLJJIL = LJJIL();
        if (feedParamLJJIL != null && feedParamLJJIL.isMyProfile() && (view = this.e) != null) {
            TimonTransmit.android_view_View_removeCallbacks(view, this.l);
        }
        View view6 = this.e;
        if (view6 != null) {
            if (!z || (!Intrinsics.areEqual(getEventType(), "comment_board") && this.D)) {
                i = 8;
            }
            view6.setVisibility(i);
        }
        View view7 = this.e;
        if (view7 != null) {
            if (z) {
                f = 1.0f;
            } else {
                f = 0.0f;
            }
            view7.setAlpha(f);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c9  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x014d  */
    /* JADX WARN: Type inference failed for: r0v12, types: [T, java.lang.Boolean] */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0dHj, X.0dOG] */
    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onCreate(android.os.Bundle r6) {
        /*
            Method dump skipped, instructions count: 353
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.ui.CommentInputFragment.onCreate(android.os.Bundle):void");
    }

    public final void xV(boolean z) {
        InterfaceC1049520dJD interfaceC1049520dJD;
        String enterFrom;
        int i;
        if (z) {
            if (C1047100dFJ.LJII(LJIIJJI()) && C1IUN.LIZJ.LLJJL()) {
                ViewGroup viewGroup = this.f;
                if (viewGroup != null) {
                    viewGroup.setVisibility(8);
                }
                ViewGroup viewGroup2 = this.n;
                if (viewGroup2 != null) {
                    viewGroup2.setVisibility(0);
                }
                View view = this.o;
                if (view != null) {
                    C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(view);
                    c1317904z0LIZ.LIZ(R.color.__res_0x7f060091);
                    c1317904z0LIZ.LIZJ.setCornerRadius(UnitUtils.dp2px(50.0d));
                    c1317904z0LIZ.LIZJ();
                }
                DmtTextView dmtTextView = this.p;
                if (dmtTextView != null) {
                    if (CommentXiguaToFeedExperiment.LIZ(false)) {
                        i = R.string.__res_0x7f110ab8;
                    } else {
                        i = R.string.__res_0x7f110ab7;
                    }
                    dmtTextView.setText(i);
                }
                DmtTextView dmtTextView2 = this.p;
                if (dmtTextView2 != null) {
                    dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(dmtTextView2.getResources(), R.color.__res_0x7f060097));
                    return;
                }
                return;
            }
            ViewGroup viewGroup3 = this.n;
            if (viewGroup3 != null) {
                viewGroup3.setVisibility(8);
            }
            ViewGroup viewGroup4 = this.f;
            if (viewGroup4 != null) {
                viewGroup4.setVisibility(0);
            }
            NormalCommentEditManager normalCommentEditManager = this.H;
            if (!(normalCommentEditManager instanceof NormalCommentEditManager)) {
                return;
            }
            Intrinsics.checkNotNull(normalCommentEditManager, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.ui.NormalCommentEditManager");
            LJIIJJI();
            if (!NoDoubleClickUtils.LIZ(normalCommentEditManager.LJIIIIZZ, 800L)) {
                FadeImageView fadeImageView = normalCommentEditManager.LJIIIIZZ;
                if (fadeImageView != null) {
                    fadeImageView.setVisibility(8);
                }
                Lazy lazy = VideoCommentHelper.LIZ;
                if (CommentVideoCommentExperiment.LIZ() && !C1068710doA.LIZIZ() && ((interfaceC1049520dJD = normalCommentEditManager.LJIIJJI) == null || (enterFrom = interfaceC1049520dJD.getEnterFrom()) == null || !enterFrom.equals("school_daily"))) {
                    FadeImageView fadeImageView2 = normalCommentEditManager.LJIIIIZZ;
                    if (fadeImageView2 != null) {
                        fadeImageView2.setVisibility(0);
                    }
                    InterfaceC1049520dJD interfaceC1049520dJD2 = normalCommentEditManager.LJIIJJI;
                    if (interfaceC1049520dJD2 != null) {
                        interfaceC1049520dJD2.vd("detail");
                    }
                    if (!VideoCommentHelper.LIZ()) {
                        TextView textView = normalCommentEditManager.LJIIIZ;
                        if (textView != null) {
                            Intrinsics.checkNotNull(textView);
                            textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(textView.getContext(), R.color.__res_0x7f060098));
                        }
                        if (normalCommentEditManager.LJIIJ == null) {
                            normalCommentEditManager.LJIIJ = new C0BJV(normalCommentEditManager.LJIIIZ, normalCommentEditManager.LJFF);
                        }
                    }
                }
            }
            NormalCommentEditManager normalCommentEditManager2 = this.H;
            Intrinsics.checkNotNull(normalCommentEditManager2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.ui.NormalCommentEditManager");
            normalCommentEditManager2.LIZJ(LJIIJJI());
            return;
        }
        ViewGroup viewGroup5 = this.f;
        if (viewGroup5 != null) {
            viewGroup5.setVisibility(8);
        }
        ViewGroup viewGroup6 = this.n;
        if (viewGroup6 == null) {
            return;
        }
        viewGroup6.setVisibility(8);
    }

    public final void AV(View view, View view2) {
        if (view == null) {
            return;
        }
        int screenWidth = UIUtils.getScreenWidth(getActivity());
        if (view2 instanceof RelativeLayout) {
            RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(screenWidth, -2);
            layoutParams.addRule(12);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        } else {
            if (view2 instanceof FrameLayout) {
                FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(screenWidth, -2);
                layoutParams2.gravity = 80;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams2);
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new ViewGroup.LayoutParams(screenWidth, -2));
        }
    }

    @Override // X.C0LML
    public final void kB(final boolean z, final boolean z2) {
        float f;
        View view;
        View view2 = this.e;
        if (view2 == null) {
            this.E = z;
            return;
        }
        if (!z && z2) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        view2.setAlpha(f);
        if ((z || !z2) && (view = this.e) != null) {
            view.setVisibility(4);
        }
        Runnable runnable = new Runnable() { // from class: X.0dRz
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                boolean z3;
                CommentInputFragment commentInputFragment = this.a;
                if (!z && z2) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                commentInputFragment.pK(z3);
            }
        };
        this.l = runnable;
        View view3 = this.e;
        if (view3 != null) {
            TimonTransmit.android_view_View_post(view3, runnable);
        }
    }

    @Override // X.C0LML
    public final void UQ(int i, boolean z) {
        ViewGroup.LayoutParams layoutParams;
        int iDp2px;
        MentionEditText mentionEditText = this.c;
        if (mentionEditText != null) {
            ViewGroup.LayoutParams layoutParams2 = mentionEditText.getLayoutParams();
            if (layoutParams2 instanceof LinearLayout.LayoutParams) {
                LinearLayout.LayoutParams layoutParams3 = (LinearLayout.LayoutParams) layoutParams2;
                layoutParams3.width = i;
                layoutParams3.weight = 0.0f;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(mentionEditText, layoutParams2);
            } else if (layoutParams2 instanceof ConstraintLayout.LayoutParams) {
                C1065250dia.LIZIZ(i, UnitUtils.dp2px(42.0d), mentionEditText);
            }
            DmtTextView dmtTextView = this.p;
            if (dmtTextView != null) {
                layoutParams = dmtTextView.getLayoutParams();
            } else {
                layoutParams = null;
            }
            if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                if (z) {
                    iDp2px = UnitUtils.dp2px(97.0d);
                } else {
                    iDp2px = 0;
                }
                MarginLayoutParamsCompat.setMarginEnd(marginLayoutParams, iDp2px);
                DmtTextView dmtTextView2 = this.p;
                if (dmtTextView2 != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView2, layoutParams);
                    return;
                }
                return;
            }
            return;
        }
        this.L = i;
    }

    @Override // X.InterfaceC1051350dMA
    public final void nh(C03B7 params, String eventName) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        C1060860dbV c1060860dbVLIZ = C1060870dbW.LIZ(new ALambdaS855S0100000_24(params, 343));
        c1060860dbVLIZ.LIZIZ = eventName;
        c1060860dbVLIZ.LIZ(SupportedCmtTrackChainEvents.POST_COMMENT, SupportedCmtTrackChainEvents.ENTER_TEXT, SupportedCmtTrackChainEvents.CMT_PLUS_FEATURE_CLICK, SupportedCmtTrackChainEvents.CMT_PLUS_BUTTON_CLICK, SupportedCmtTrackChainEvents.CMT_PLUS_BOARD_SHOW, SupportedCmtTrackChainEvents.SHOW_COMMENT_EMOJI, SupportedCmtTrackChainEvents.EMOJI_CLICK, SupportedCmtTrackChainEvents.SHOW_EMOJI_BOARD, SupportedCmtTrackChainEvents.ADD_COMMENT_AT, SupportedCmtTrackChainEvents.COMMENT_AT_SHOW, SupportedCmtTrackChainEvents.SEARCH_COMMENT_AT, SupportedCmtTrackChainEvents.CMT_PLUS_FEATURE_SHOW);
    }

    @Override // com.bytedance.ies.uikit.base.AbsFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String eventType;
        String eventType2;
        String cid;
        String str;
        CharSequence charSequence;
        boolean zFB;
        ViewGroup viewGroup;
        String str2;
        View view2;
        BravoInputConfig bravoInputConfigVb;
        C1055130dSG c1055130dSG;
        CommentInputParam commentInputParam;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        InterfaceC1054920dRv interfaceC1054920dRv = this.x;
        if (interfaceC1054920dRv != null && (bravoInputConfigVb = interfaceC1054920dRv.vb()) != null) {
            CommentInputManager commentInputManager = this.y;
            if (commentInputManager != null) {
                commentInputManager.LJIILL(new C1055260dST(bravoInputConfigVb));
            }
            CommentInputManager commentInputManager2 = this.y;
            if (commentInputManager2 != null && (c1055130dSG = commentInputManager2.LIZIZ) != null && (commentInputParam = c1055130dSG.h) != null) {
                commentInputParam.LJIIJJI = 9;
            }
        }
        GlobalApiKt.ifNotNull(this.H, getContext(), new ALambdaS961S0100000_24(this, 28));
        int i = 0;
        if (BravoCommentDetailFeedInputOptAB.LIZIZ() && (view2 = this.e) != null) {
            view2.setBackgroundResource(0);
        }
        C1048570dHg c1048570dHg = this.f9010m;
        if (c1048570dHg != null) {
            c1048570dHg.LJFF(new C1057280dVj(view));
        }
        CommentInputManager commentInputManager3 = this.y;
        if (commentInputManager3 != null) {
            commentInputManager3.LIZJ(new AbstractC1054300dQv() { // from class: X.0dQw
                @Override // X.AbstractC1054300dQv
                public final Comment LIZ() {
                    return this.LIZ.uV();
                }

                @Override // X.AbstractC1054300dQv
                public final void LIZIZ(PublishMobParam param) {
                    Intrinsics.checkNotNullParameter(param, "param");
                    if (((Boolean) BravoCommentDetailFeedInputOptAB.LIZJ.getValue()).booleanValue()) {
                        NormalCommentEditManager normalCommentEditManager = this.LIZ.H;
                        if (normalCommentEditManager != null) {
                            normalCommentEditManager.p3(param);
                            return;
                        }
                        return;
                    }
                    NormalCommentEditManager normalCommentEditManager2 = this.LIZ.H;
                    if (!(normalCommentEditManager2 instanceof FastEmojiCommentEditManager)) {
                        return;
                    }
                    Intrinsics.checkNotNull(normalCommentEditManager2, "null cannot be cast to non-null type com.ss.android.ugc.aweme.comment.ui.FastEmojiCommentEditManager");
                    normalCommentEditManager2.p3(param);
                }

                @Override // X.AbstractC1054300dQv
                public final void LIZJ(PublishMobParam param) {
                    CommentInputFragment commentInputFragment = this.LIZ;
                    commentInputFragment.getClass();
                    Intrinsics.checkNotNullParameter(param, "param");
                    InterfaceC1054920dRv interfaceC1054920dRv2 = commentInputFragment.x;
                    if (interfaceC1054920dRv2 != null) {
                        interfaceC1054920dRv2.a9(param.LJIIZILJ);
                    }
                    String str3 = commentInputFragment.I;
                    if (TextUtils.isEmpty(str3)) {
                        str3 = "";
                    }
                    param.LJJLIIIJ = str3;
                    commentInputFragment.I = "";
                    if (commentInputFragment.x != null) {
                        C21629419e5 c21629419e5 = new C21629419e5(11, param);
                        InterfaceC1054920dRv interfaceC1054920dRv3 = commentInputFragment.x;
                        if (interfaceC1054920dRv3 != null) {
                            interfaceC1054920dRv3.onInternalEvent(c21629419e5);
                        }
                    }
                }

                @Override // X.AbstractC1054300dQv
                public final void LJ(Comment comment) {
                    AbstractC1054300dQv publishService;
                    C1055130dSG c1055130dSG2;
                    InterfaceC1054380dR3 interfaceC1054380dR3;
                    CommentInputManager commentInputManager4 = this.LIZ.y;
                    if (commentInputManager4 != null && (c1055130dSG2 = commentInputManager4.LIZIZ) != null && (interfaceC1054380dR3 = c1055130dSG2.E) != null) {
                        interfaceC1054380dR3.ah0(null);
                    }
                    C1055180dSL c1055180dSLLIZ = C1054360dR1.LIZ(this.LIZ.getActivity(), ContentModelTAG.DEFAULT);
                    if ((c1055180dSLLIZ instanceof InterfaceC1054410dR6) && c1055180dSLLIZ != null) {
                        c1055180dSLLIZ.K60();
                    }
                    this.LIZ.i3();
                    InterfaceC1054920dRv interfaceC1054920dRv2 = this.LIZ.x;
                    if (interfaceC1054920dRv2 != null && (publishService = interfaceC1054920dRv2.getPublishService()) != null) {
                        publishService.LJ(comment);
                    }
                }

                @Override // X.AbstractC1054300dQv
                public final void LJFF(CommentResponse commentResponse) {
                    Comment comment;
                    AbstractC1054300dQv publishService;
                    InterfaceC1054920dRv interfaceC1054920dRv2 = this.LIZ.x;
                    String string = null;
                    if (interfaceC1054920dRv2 != null && interfaceC1054920dRv2.getPublishService() != null) {
                        if (Intrinsics.areEqual(this.LIZ.getEventType(), "comment_board")) {
                            Context contextRequireContext = this.LIZ.requireContext();
                            Context context = this.LIZ.getContext();
                            if (context != null) {
                                string = context.getString(R.string.__res_0x7f11168d);
                            }
                            DuxToast.showText(contextRequireContext, string);
                        } else {
                            Context contextRequireContext2 = this.LIZ.requireContext();
                            Context context2 = this.LIZ.getContext();
                            if (context2 != null) {
                                string = context2.getString(R.string.__res_0x7f1116a8);
                            }
                            DuxToast.showText(contextRequireContext2, string);
                        }
                        InterfaceC1054920dRv interfaceC1054920dRv3 = this.LIZ.x;
                        if (interfaceC1054920dRv3 != null && (publishService = interfaceC1054920dRv3.getPublishService()) != null) {
                            publishService.LJFF(commentResponse);
                            return;
                        }
                        return;
                    }
                    CommentInputFragment commentInputFragment = this.LIZ;
                    if (!commentInputFragment.isViewValid() || commentInputFragment.getActivity() == null || commentInputFragment.getContext() == null || (comment = commentResponse.comment) == null) {
                        return;
                    }
                    GlobalApiKt.ifNotNull(commentInputFragment.getActivity(), commentInputFragment.getContext(), new ALambdaS342S0300000_24(commentInputFragment, comment, commentResponse, 1));
                }

                @Override // X.AbstractC1054300dQv
                public final void LIZLLL(Exception exc, int i2, Comment comment) {
                    int i3;
                    AbstractC1054300dQv publishService;
                    InterfaceC1054920dRv interfaceC1054920dRv2 = this.LIZ.x;
                    Context context = null;
                    if (interfaceC1054920dRv2 != null && interfaceC1054920dRv2.getPublishService() != null) {
                        InterfaceC1054920dRv interfaceC1054920dRv3 = this.LIZ.x;
                        if (interfaceC1054920dRv3 != null && (publishService = interfaceC1054920dRv3.getPublishService()) != null) {
                            publishService.LIZLLL(exc, i2, comment);
                            return;
                        }
                        return;
                    }
                    if (exc == null || comment == null) {
                        return;
                    }
                    CommentInputFragment commentInputFragment = this.LIZ;
                    commentInputFragment.getClass();
                    MentionEditText mentionEditText = commentInputFragment.c;
                    if (mentionEditText != null) {
                        context = mentionEditText.getContext();
                    }
                    if (i2 == 3) {
                        i3 = R.string.__res_0x7f113306;
                    } else {
                        i3 = R.string.__res_0x7f111649;
                    }
                    C1069870dq2.LIZJ(context, exc, i3, false);
                    NormalCommentEditManager normalCommentEditManager = commentInputFragment.H;
                    if (normalCommentEditManager != null) {
                        normalCommentEditManager.m3(comment);
                    }
                    if (i2 != 3) {
                        return;
                    }
                    C1093580eSH.LIZIZ.LJFF().LJIIIZ(commentInputFragment.getEventType(), C1052020dNF.LIZIZ(commentInputFragment.LJIIJJI()), "detail", "click_comment", false, TextUtils.isEmpty(comment.getText()));
                }
            });
        }
        CommentInputManager commentInputManager4 = this.y;
        if (commentInputManager4 != null) {
            commentInputManager4.LIZJ(new AbstractC1055640dT5() { // from class: X.0dgu
                @Override // X.AbstractC1055640dT5
                public final boolean LIZIZ() {
                    FragmentActivity activity;
                    Aweme awemeLIZIZ;
                    Aweme awemeLIZIZ2;
                    Aweme awemeLIZIZ3;
                    Aweme awemeLIZIZ4;
                    Aweme awemeLIZIZ5;
                    CommentRoot<?> commentRootLJIIJJI;
                    CommentRoot<?> commentRootLJIIJJI2;
                    Aweme awemeLIZIZ6;
                    CommentRoot<?> commentRootLJIIJJI3;
                    CommentRoot<?> commentRootLJIIJJI4;
                    CommentRoot<?> commentRootLJIIJJI5;
                    Aweme awemeLIZIZ7;
                    AwemeStatus status;
                    CommentRoot<?> commentRootLJIIJJI6;
                    Aweme awemeLIZIZ8;
                    CommentInputFragment commentInputFragment = this.LIZ;
                    boolean z = false;
                    if (commentInputFragment.isViewValid() && (activity = commentInputFragment.getActivity()) != null && !C1047100dFJ.LJII(commentInputFragment.LJIIJJI())) {
                        CommentRoot<?> commentRootLJIIJJI7 = commentInputFragment.LJIIJJI();
                        Aweme awemeLIZIZ9 = null;
                        if (commentRootLJIIJJI7 != null) {
                            awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI7);
                        } else {
                            awemeLIZIZ = null;
                        }
                        if (C2026907q4.LIZIZ(awemeLIZIZ)) {
                            Context context = commentInputFragment.getContext();
                            CommentRoot<?> commentRootLJIIJJI8 = commentInputFragment.LJIIJJI();
                            if (commentRootLJIIJJI8 != null) {
                                awemeLIZIZ9 = C1052020dNF.LIZIZ(commentRootLJIIJJI8);
                            }
                            DmtToast.makeNegativeToast(context, C2026907q4.LIZ(R.string.__res_0x7f11b77c, awemeLIZIZ9)).show();
                        } else {
                            CommentRoot<?> commentRootLJIIJJI9 = commentInputFragment.LJIIJJI();
                            if (commentRootLJIIJJI9 != null) {
                                awemeLIZIZ2 = C1052020dNF.LIZIZ(commentRootLJIIJJI9);
                            } else {
                                awemeLIZIZ2 = null;
                            }
                            if (awemeLIZIZ2 != null && (commentRootLJIIJJI6 = commentInputFragment.LJIIJJI()) != null && (awemeLIZIZ8 = C1052020dNF.LIZIZ(commentRootLJIIJJI6)) != null && !awemeLIZIZ8.isCanPlay()) {
                                CommentRoot<?> commentRootLJIIJJI10 = commentInputFragment.LJIIJJI();
                                if (commentRootLJIIJJI10 != null) {
                                    awemeLIZIZ9 = C1052020dNF.LIZIZ(commentRootLJIIJJI10);
                                }
                                Intrinsics.checkNotNull(awemeLIZIZ9);
                                if (awemeLIZIZ9.isImage()) {
                                    UIUtils.displayToast(commentInputFragment.getContext(), R.string.__res_0x7f114dd9);
                                    return false;
                                }
                                UIUtils.displayToast(commentInputFragment.getContext(), R.string.__res_0x7f11b77c);
                                return false;
                            }
                            CommentRoot<?> commentRootLJIIJJI11 = commentInputFragment.LJIIJJI();
                            if (commentRootLJIIJJI11 != null && C1052020dNF.LIZIZ(commentRootLJIIJJI11) != null && (commentRootLJIIJJI5 = commentInputFragment.LJIIJJI()) != null && (awemeLIZIZ7 = C1052020dNF.LIZIZ(commentRootLJIIJJI5)) != null && (status = awemeLIZIZ7.getStatus()) != null && status.isDelete()) {
                                UIUtils.displayToast(activity, R.string.__res_0x7f11b6e3);
                                return false;
                            }
                            CommentRoot<?> commentRootLJIIJJI12 = commentInputFragment.LJIIJJI();
                            if (commentRootLJIIJJI12 != null) {
                                awemeLIZIZ3 = C1052020dNF.LIZIZ(commentRootLJIIJJI12);
                            } else {
                                awemeLIZIZ3 = null;
                            }
                            if (C21629519e6.LJJJJJL(awemeLIZIZ3)) {
                                UIUtils.displayToast(activity, R.string.__res_0x7f110f8b);
                                return false;
                            }
                            MomentService momentService = MomentService.INSTANCE;
                            CommentRoot<?> commentRootLJIIJJI13 = commentInputFragment.LJIIJJI();
                            if (commentRootLJIIJJI13 != null) {
                                awemeLIZIZ4 = C1052020dNF.LIZIZ(commentRootLJIIJJI13);
                            } else {
                                awemeLIZIZ4 = null;
                            }
                            if (momentService.LJJIJ(awemeLIZIZ4)) {
                                UIUtils.displayToast(activity, R.string.__res_0x7f11090f);
                                return false;
                            }
                            PrivacyPermissionService privacyPermissionService = PrivacyPermissionService.LIZIZ;
                            CommentRoot<?> commentRootLJIIJJI14 = commentInputFragment.LJIIJJI();
                            if (commentRootLJIIJJI14 != null) {
                                awemeLIZIZ5 = C1052020dNF.LIZIZ(commentRootLJIIJJI14);
                            } else {
                                awemeLIZIZ5 = null;
                            }
                            if (privacyPermissionService.LJIIJJI(awemeLIZIZ5)) {
                                C1975607hn c1975607hn = C1975607hn.LIZ;
                                CommentRoot<?> commentRootLJIIJJI15 = commentInputFragment.LJIIJJI();
                                if (commentRootLJIIJJI15 != null) {
                                    awemeLIZIZ6 = C1052020dNF.LIZIZ(commentRootLJIIJJI15);
                                } else {
                                    awemeLIZIZ6 = null;
                                }
                                c1975607hn.getClass();
                                if (!C1975607hn.LIZ(awemeLIZIZ6) && ((commentRootLJIIJJI3 = commentInputFragment.LJIIJJI()) == null || C1052020dNF.LIZIZ(commentRootLJIIJJI3) == null || (commentRootLJIIJJI4 = commentInputFragment.LJIIJJI()) == null || !commentRootLJIIJJI4.LJ())) {
                                    UIUtils.displayToast(activity, R.string.__res_0x7f113354);
                                    return false;
                                }
                            }
                            if (FamiliarFeedService.INSTANCE.getFamiliar24StoryService().LIZJ()) {
                                CommentRoot<?> commentRootLJIIJJI16 = commentInputFragment.LJIIJJI();
                                if (commentRootLJIIJJI16 != null) {
                                    awemeLIZIZ9 = C1052020dNF.LIZIZ(commentRootLJIIJJI16);
                                }
                                if (momentService.LJJIJ(awemeLIZIZ9)) {
                                    BrandService brandService = BrandService.INSTANCE;
                                    brandService.getClass();
                                    UIUtils.displayToast(activity, brandService.getString(R.string.__res_0x7f115de7, BrandService.LIZIZ));
                                    return false;
                                }
                            }
                            CommentRoot<?> commentRootLJIIJJI17 = commentInputFragment.LJIIJJI();
                            if (privacyPermissionService.LIZ(C1052020dNF.LIZIZ(commentInputFragment.LJIIJJI())) && (commentRootLJIIJJI = commentInputFragment.LJIIJJI()) != null && commentRootLJIIJJI.LIZIZ() != null && (commentRootLJIIJJI2 = commentInputFragment.LJIIJJI()) != null && commentRootLJIIJJI2.LJ()) {
                                Aweme awemeLIZIZ10 = C1052020dNF.LIZIZ(commentRootLJIIJJI17);
                                if (awemeLIZIZ10 != null) {
                                    C2255381D9h c2255381D9h = commentInputFragment.w;
                                    if (c2255381D9h != null) {
                                        c2255381D9h.LJJJJL(0, awemeLIZIZ10);
                                    }
                                    DmtDialog.Builder builder = new DmtDialog.Builder(commentInputFragment.getContext());
                                    builder.setMessage(R.string.__res_0x7f116c93);
                                    builder.setNegativeButton(R.string.__res_0x7f110cca, new ACListenerS550S0100000_24(awemeLIZIZ10, 2));
                                    builder.setPositiveButton(R.string.__res_0x7f114fc2, new ACListenerS255S0200000_24(commentInputFragment, awemeLIZIZ10, 0));
                                    builder.create().showDefaultDialog();
                                }
                                z = true;
                            }
                            return !z;
                        }
                    }
                    return false;
                }
            });
        }
        CommentInputManager commentInputManager5 = this.y;
        if (commentInputManager5 != null) {
            commentInputManager5.LIZJ(new OnKeyBoardService() { // from class: X.0dOH
                @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
                public final void LIZJ(String returnMethod) {
                    String str3;
                    String uid;
                    User userLIZIZ;
                    CommentInputFragment commentInputFragment = this.LIZ;
                    commentInputFragment.getClass();
                    Intrinsics.checkNotNullParameter(returnMethod, "returnMethod");
                    String str4 = commentInputFragment.A;
                    CommentRoot<?> commentRootLJIIJJI = commentInputFragment.LJIIJJI();
                    String str5 = "";
                    if (commentRootLJIIJJI == null || (str3 = commentRootLJIIJJI.LIZ) == null) {
                        str3 = "";
                    }
                    CommentRoot<?> commentRootLJIIJJI2 = commentInputFragment.LJIIJJI();
                    if (commentRootLJIIJJI2 == null || (userLIZIZ = commentRootLJIIJJI2.LIZIZ()) == null || (uid = userLIZIZ.getUid()) == null) {
                        uid = "";
                    }
                    CommentStatisticsPart2.LJFF(returnMethod, str4, str3, uid);
                    C1053310dPK c1053310dPK = new C1053310dPK();
                    if (Intrinsics.areEqual(returnMethod, "box")) {
                        str5 = "click_text_bar_above_emoji_board";
                    } else if (Intrinsics.areEqual(returnMethod, "icon")) {
                        str5 = "click_keyboard_icon";
                    }
                    c1053310dPK.LIZ = str5;
                    CommentMobParameters commentMobParameters = new CommentMobParameters(c1053310dPK);
                    commentMobParameters.setCommentTrackNode(commentInputFragment);
                    commentInputFragment.G = str5;
                    C1048920dIF.LJIIL(commentInputFragment.A, commentInputFragment.LJIIJJI(), "original", "list", null, commentMobParameters);
                }

                @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
                public final void LIZIZ(int i2, String str3) {
                    String str4;
                    User userLIZIZ;
                    String uid;
                    if (str3 != null) {
                        CommentInputFragment commentInputFragment = this.LIZ;
                        commentInputFragment.getClass();
                        String str5 = commentInputFragment.A;
                        CommentRoot<?> commentRootLJIIJJI = commentInputFragment.LJIIJJI();
                        String str6 = "";
                        if (commentRootLJIIJJI == null || (str4 = commentRootLJIIJJI.LIZ) == null) {
                            str4 = "";
                        }
                        CommentRoot<?> commentRootLJIIJJI2 = commentInputFragment.LJIIJJI();
                        if (commentRootLJIIJJI2 != null && (userLIZIZ = commentRootLJIIJJI2.LIZIZ()) != null && (uid = userLIZIZ.getUid()) != null) {
                            str6 = uid;
                        }
                        CommentStatisticsPart2.LJ(i2, str5, str4, str6);
                    }
                }

                @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
                public final void LIZLLL(Boolean bool, CommentMobParameters commentMobParameters) {
                    if (bool != null) {
                        CommentInputFragment commentInputFragment = this.LIZ;
                        bool.booleanValue();
                        if (commentInputFragment.f9011t && commentInputFragment.r != null && !commentInputFragment.zV()) {
                            commentInputFragment.wV(4);
                        }
                        View view3 = commentInputFragment.e;
                        if (view3 != null) {
                            view3.setVisibility(0);
                        }
                        InterfaceC1054920dRv interfaceC1054920dRv2 = commentInputFragment.x;
                        if (interfaceC1054920dRv2 != null) {
                            interfaceC1054920dRv2.onInternalEvent(new C21629419e5(9));
                        }
                        InterfaceC1052670dOI interfaceC1052670dOI = commentInputFragment.z;
                        if (interfaceC1052670dOI != null) {
                            interfaceC1052670dOI.LIZ();
                        }
                    }
                }

                @Override // com.ss.android.ugc.aweme.comment.services.OnKeyBoardService
                public final void LJ(boolean z, CommentMobParameters commentMobParameters) {
                    CommentInputFragment commentInputFragment = this.LIZ;
                    if (commentInputFragment.f9011t && commentInputFragment.r != null && !commentInputFragment.zV()) {
                        commentInputFragment.wV(0);
                    }
                    View view3 = commentInputFragment.e;
                    if (view3 != null) {
                        view3.setVisibility(4);
                    }
                    InterfaceC1054920dRv interfaceC1054920dRv2 = commentInputFragment.x;
                    if (interfaceC1054920dRv2 != null) {
                        interfaceC1054920dRv2.onInternalEvent(new C21629419e5(8));
                    }
                    InterfaceC1052670dOI interfaceC1052670dOI = commentInputFragment.z;
                    if (interfaceC1052670dOI != null) {
                        interfaceC1052670dOI.LIZIZ();
                    }
                    if (commentMobParameters != null && !TextUtils.equals(commentMobParameters.getClickType(), "click_emoji_icon")) {
                        C1048920dIF.LJIIL(commentInputFragment.A, commentInputFragment.LJIIJJI(), "original", "list", null, commentMobParameters);
                        commentInputFragment.G = commentMobParameters.getClickType();
                    }
                }
            });
        }
        CommentInputManager commentInputManager6 = this.y;
        if (commentInputManager6 != null) {
            commentInputManager6.LIZJ(new AbstractC1055540dSv() { // from class: X.0dRt
                @Override // X.AbstractC1055540dSv
                public final void LIZLLL() {
                    Aweme awemeLIZIZ;
                    CommentInputFragment commentInputFragment = this.LIZ;
                    CommentRoot<?> commentRootLJIIJJI = commentInputFragment.LJIIJJI();
                    if (commentRootLJIIJJI != null && (awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI)) != null) {
                        awemeLIZIZ.isAwemeFromXiGua();
                    }
                    NormalCommentEditManager normalCommentEditManager = commentInputFragment.H;
                    if (normalCommentEditManager != null) {
                        normalCommentEditManager.o3();
                    }
                }

                @Override // X.AbstractC1055540dSv
                public final void LIZJ(InputContent inputContent) {
                    String cid2;
                    CommentInputFragment commentInputFragment = this.LIZ;
                    FragmentActivity activity = commentInputFragment.getActivity();
                    if (activity != null) {
                        C1055180dSL c1055180dSLLIZ = C1047380dFl.LIZ(activity);
                        Comment commentUV = commentInputFragment.uV();
                        String str3 = null;
                        if (commentUV != null) {
                            cid2 = commentUV.getCid();
                        } else {
                            cid2 = null;
                        }
                        CommentRoot<?> commentRootLJIIJJI = commentInputFragment.LJIIJJI();
                        if (commentRootLJIIJJI != null) {
                            str3 = commentRootLJIIJJI.LIZ;
                        }
                        InputContent inputContentZN = c1055180dSLLIZ.ZN(str3, cid2, true);
                        NormalCommentEditManager normalCommentEditManager = commentInputFragment.H;
                        if (normalCommentEditManager != null) {
                            normalCommentEditManager.k3(inputContentZN, commentInputFragment.h);
                        }
                    }
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r0v22, types: [T, kotlin.Unit] */
                /* JADX WARN: Type inference failed for: r0v23, types: [T, java.lang.Boolean] */
                @Override // X.AbstractC1055540dSv
                public final boolean LIZIZ(String clickType) {
                    InterfaceC1054920dRv interfaceC1054920dRv2;
                    VideoCommentPageParam videoCommentPageParamZA;
                    Aweme awemeLIZIZ;
                    Intrinsics.checkNotNullParameter(clickType, "clickType");
                    CommentInputFragment commentInputFragment = this.LIZ;
                    if (commentInputFragment.getContext() == null || commentInputFragment.LJIIJJI() == null) {
                        return false;
                    }
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Boolean.FALSE;
                    }
                    if (!((Boolean) callScope.getCallResult().value).booleanValue() || BravoCommentDetailFeedInputAlignAB.LIZ() > 0) {
                        return false;
                    }
                    CommentService.LIZ.getClass();
                    if (CommentServiceImpl.LLLL().LLJZ(commentInputFragment.getContext()) || !Intrinsics.areEqual(clickType, "click_text_bar") || (interfaceC1054920dRv2 = commentInputFragment.x) == null || (videoCommentPageParamZA = interfaceC1054920dRv2.ZA()) == null) {
                        return false;
                    }
                    videoCommentPageParamZA.setEnterMethod(clickType);
                    videoCommentPageParamZA.setForceOpenReply(AccountProxyService.userService().isLogin());
                    CallScope callScope2 = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope2.getHasMatched()) {
                        callScope2.getCallResult().value = Unit.INSTANCE;
                    }
                    callScope2.getCallResult();
                    videoCommentPageParamZA.setCanShowTimeComment(true);
                    CommentService commentServiceLLLL = CommentServiceImpl.LLLL();
                    FragmentActivity activity = commentInputFragment.getActivity();
                    CommentRoot<?> commentRootLJIIJJI = commentInputFragment.LJIIJJI();
                    if (commentRootLJIIJJI != null) {
                        awemeLIZIZ = C1052020dNF.LIZIZ(commentRootLJIIJJI);
                    } else {
                        awemeLIZIZ = null;
                    }
                    commentServiceLLLL.LJJJJ(activity, awemeLIZIZ, videoCommentPageParamZA);
                    return true;
                }
            });
        }
        CommentInputManager commentInputManager7 = this.y;
        if (commentInputManager7 != null) {
            commentInputManager7.LJIILL(new ICmtInputManagerParam() { // from class: X.0dRx
                @Override // com.ss.android.ugc.aweme.comment.services.ICmtInputManagerParam
                public final void updateParam(CommentInputParam commentInputParam2) {
                    C1054510dRG c1054510dRG;
                    if (commentInputParam2 != null && (c1054510dRG = commentInputParam2.LJFF) != null) {
                        c1054510dRG.LIZ(this.LIZ);
                    }
                }
            });
        }
        this.g = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ebz);
        ViewGroup viewGroup2 = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ebv);
        this.h = viewGroup2;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        String str3 = this.B;
        if (str3 != null && Intrinsics.areEqual(str3, "related_video_page") && (str2 = this.C) != null && !Intrinsics.areEqual(str2, "click_related_video_column_list")) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.m3a);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, new ACListenerS40S0100000_2(this, 1627));
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.mye);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
            }
        }
        this.j = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_u_res_0x7f0a2060);
        C1048700dHt c1048700dHt = new C1048700dHt(getContext(), false);
        this.k = c1048700dHt;
        ViewGroup.LayoutParams layoutParams = null;
        c1048700dHt.LIZ(this.g, this.h, null, this.j);
        C1048700dHt c1048700dHt2 = this.k;
        if (c1048700dHt2 != null) {
            ACListenerS61S0100000_24 aCListenerS61S0100000_24 = new ACListenerS61S0100000_24(this, 63);
            ViewGroup viewGroup3 = c1048700dHt2.LJFF;
            if (viewGroup3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewGroup3, aCListenerS61S0100000_24);
            }
        }
        FeedParam feedParamLJJIL = LJJIL();
        if (feedParamLJJIL != null) {
            eventType = feedParamLJJIL.getEventType();
        } else {
            eventType = null;
        }
        if (TextUtils.equals(eventType, "comment_board") && C1038580d1Z.LIZIZ() && (viewGroup = this.j) != null) {
            viewGroup.setPadding(viewGroup.getPaddingLeft(), viewGroup.getPaddingTop(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), viewGroup.getPaddingBottom());
        }
        FeedParam feedParamLJJIL2 = LJJIL();
        if (feedParamLJJIL2 != null) {
            eventType2 = feedParamLJJIL2.getEventType();
        } else {
            eventType2 = null;
        }
        if (!TextUtils.equals(eventType2, "comment_board") || !C1038580d1Z.LIZIZ()) {
            FragmentActivity activity = getActivity();
            if (activity != null) {
                Comment commentUV = uV();
                if (commentUV != null) {
                    cid = commentUV.getCid();
                } else {
                    cid = null;
                }
                C1055180dSL c1055180dSLLIZ = C1047380dFl.LIZ(activity);
                CommentRoot<?> commentRootLJIIJJI = LJIIJJI();
                if (commentRootLJIIJJI != null) {
                    str = commentRootLJIIJJI.LIZ;
                } else {
                    str = null;
                }
                InputContent inputContentZN = c1055180dSLLIZ.ZN(str, cid, true);
                MentionEditText mentionEditText = this.c;
                if (mentionEditText != null) {
                    if (inputContentZN == null || (charSequence = inputContentZN.LIZ) == null) {
                        charSequence = "";
                    }
                    mentionEditText.setText(charSequence);
                }
                MentionEditText mentionEditText2 = this.c;
                if (mentionEditText2 != null) {
                    mentionEditText2.setMentionTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(activity, R.color.Secondary));
                }
                MentionEditText mentionEditText3 = this.c;
                if (mentionEditText3 != null) {
                    C1049320dIt.LIZIZ(mentionEditText3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(mentionEditText3.getResources(), R.color.Secondary));
                }
                C846490X2m.LIZIZ(this.c, CommentColorMode.MODE_DARK, null);
                CommentInputManager commentInputManager8 = this.y;
                if (commentInputManager8 != null) {
                    commentInputManager8.qd(inputContentZN);
                }
            }
            ViewGroup viewGroup4 = this.f;
            if (viewGroup4 != null) {
                viewGroup4.setBackgroundResource(R.drawable.__res_0x7f084279);
            }
            MentionEditText mentionEditText4 = this.c;
            if (mentionEditText4 != null) {
                layoutParams = mentionEditText4.getLayoutParams();
            }
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.leftMargin = UnitUtils.dp2px(10.0d);
            marginLayoutParams.setMarginStart(UnitUtils.dp2px(10.0d));
            MentionEditText mentionEditText5 = this.c;
            if (mentionEditText5 != null) {
                mentionEditText5.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(mentionEditText5.getResources(), R.color.__res_0x7f060095));
                mentionEditText5.setHintTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(mentionEditText5.getResources(), R.color.__res_0x7f060097));
                mentionEditText5.setPadding(0, 0, UnitUtils.dp2px(10.0d), 0);
                mentionEditText5.setTextDirection(3);
                mentionEditText5.setTextAlignment(5);
            }
            int i2 = this.L;
            if (i2 > 0) {
                UQ(i2, true);
            }
            NormalCommentEditManager normalCommentEditManager = this.H;
            if (normalCommentEditManager != null) {
                normalCommentEditManager.onViewCreated(view, bundle);
            }
        }
        AObjectS162S0100000_24 aObjectS162S0100000_24 = new AObjectS162S0100000_24(this, 42);
        if (C213500lG.LIZ == 1) {
            this.f9009O = aObjectS162S0100000_24;
        }
        CleanModeServiceImpl.LJJIIJ().observeNonHolderClean(this, getEventType(), aObjectS162S0100000_24);
        DmtTextView dmtTextView = this.p;
        if (dmtTextView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(dmtTextView, new ACListenerS61S0100000_24(this, 57));
        }
        ViewGroup viewGroup5 = this.n;
        if (viewGroup5 != null) {
            viewGroup5.setBackgroundResource(R.drawable.__res_0x7f084279);
        }
        ViewGroup viewGroup6 = this.f;
        if (viewGroup6 != null) {
            viewGroup6.setPadding(0, viewGroup6.getPaddingTop(), 0, viewGroup6.getPaddingBottom());
        }
        int i3 = C14HE.LJIIL;
        C14HE c14he = C920003bv.LIZ;
        ViewGroup viewGroup7 = this.f;
        View view3 = this.q;
        View view4 = this.v;
        c14he.getClass();
        C14HE.LIZIZ(viewGroup7, view3, view4);
        C14HE.LIZIZ(this.n, this.q, this.v);
        if (!Intrinsics.areEqual(getEventType(), "comment_board") && this.D) {
            N8();
        }
        boolean z = this.E;
        InterfaceC1054920dRv interfaceC1054920dRv2 = this.x;
        if (interfaceC1054920dRv2 != null) {
            zFB = interfaceC1054920dRv2.fB();
        } else {
            zFB = false;
        }
        kB(z, zFB);
        View view5 = getView();
        if (view5 != null) {
            if (!this.f9008J) {
                i = 4;
            }
            view5.setVisibility(i);
        }
        if (this.f9011t && this.r != null && !zV()) {
            wV(4);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        boolean zPush = SceneContextTracker.push(this, "onActivityResult", "fragment");
        super.onActivityResult(i, i2, intent);
        InterfaceC1047640dGB interfaceC1047640dGB = (InterfaceC1047640dGB) C1056400dUJ.LIZ(InterfaceC1047640dGB.class, this);
        if (interfaceC1047640dGB != null) {
            interfaceC1047640dGB.onActivityResult(i, i2, intent);
        }
        SceneContextTracker.pop(zPush);
    }

    /* JADX WARN: Removed duplicated region for block: B:8:0x002b  */
    /* JADX WARN: Type inference failed for: r0v42, types: [X.0dRw] */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r13, android.view.ViewGroup r14, android.os.Bundle r15) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 377
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.ui.CommentInputFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }
}
