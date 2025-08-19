package com.ss.android.ugc.aweme.comment.ui.page.manager;

import X.C1038630d1e;
import X.C1038650d1g;
import X.C1041290d5w;
import X.C1043750d9u;
import X.C1044620dBJ;
import X.C1048110dGw;
import X.C1048330dHI;
import X.C1048340dHJ;
import X.C1048390dHO;
import X.C1050820dLJ;
import X.C1052020dNF;
import X.C1056400dUJ;
import X.C1057070dVO;
import X.C1058840dYF;
import X.C1061010dbk;
import X.C1061020dbl;
import X.C213600lH;
import X.C213700lI;
import X.C508500Jq9;
import X.InterfaceC1048370dHM;
import X.InterfaceC1048380dHN;
import X.InterfaceC1056560dUZ;
import Y.ACListenerS61S0100000_24;
import android.graphics.Typeface;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.popover.DuxPopover;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.comment.experiment.CommentLargeFontFitPhaseThreeExp;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentColorViewModel;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;
import t.TimonTransmit;

/* loaded from: classes18.dex */
public final class CommentManagerEntranceModule extends C1038650d1g<C1048330dHI, CommentManagerEntranceViewModel> implements InterfaceC1048370dHM {
    public final C1057070dVO e;
    public LinearLayout f;
    public DmtTextView g;
    public ConstraintLayout h;
    public ImageView i;
    public DmtTabLayout j;
    public ConstraintLayout k;
    public final Lazy l;

    /* renamed from: m, reason: collision with root package name */
    public final Lazy f9020m;
    public Integer n;
    public DuxBadgeView o;
    public DuxPopover p;
    public boolean q;
    public boolean r;
    public boolean s;

    public final CommentColorViewModel LJJIIJZLJL() {
        return (CommentColorViewModel) this.f9020m.getValue();
    }

    public final InterfaceC1048380dHN LJJIIZI() {
        C1048390dHO c1048390dHO = InterfaceC1048380dHN.j2;
        C1058840dYF c1058840dYF = this.e.LIZLLL;
        c1048390dHO.getClass();
        return C1048390dHO.LIZ(c1058840dYF);
    }

    public final Fragment getFragment() {
        InterfaceC1048380dHN interfaceC1048380dHNLJJIIZI = LJJIIZI();
        if (interfaceC1048380dHNLJJIIZI != null) {
            return interfaceC1048380dHNLJJIIZI.getCommentListFragment();
        }
        return null;
    }

    public final void LJJIJL() {
        FragmentActivity fragmentActivity = this.e.LIZJ;
        if (fragmentActivity == null) {
            return;
        }
        ImageView imageView = this.i;
        if (imageView != null) {
            imageView.setImageDrawable(CommentColorUtil.tintDrawable(fragmentActivity, R.drawable.__res_0x7f082cb7, R.color.__res_0x7f060198, LJJIIJZLJL().Yk1()));
        }
        DmtTextView dmtTextView = this.g;
        if (dmtTextView != null) {
            dmtTextView.setTextColor(CommentColorUtil.LIZ(fragmentActivity, R.color.__res_0x7f060198, LJJIIJZLJL().Yk1()));
        }
    }

    public final void LJJIJ() {
        Aweme awemeLIZIZ;
        String groupId;
        String eventType;
        CommentRoot<?> commentRoot = this.e.LIZ;
        Integer numValueOf = null;
        if (commentRoot != null) {
            awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
        } else {
            awemeLIZIZ = null;
        }
        if (C1048110dGw.LIZ(C1050820dLJ.LIZ(awemeLIZIZ))) {
            VideoCommentPageParam videoCommentPageParam = this.e.LIZIZ;
            User curUser = AccountProxyService.userService().getCurUser();
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (videoCommentPageParam != null) {
                groupId = videoCommentPageParam.getGroupId();
            } else {
                groupId = null;
            }
            eventMapBuilderNewBuilder.appendParam("group_id", groupId);
            if (videoCommentPageParam != null) {
                eventType = videoCommentPageParam.getEventType();
            } else {
                eventType = null;
            }
            eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", eventType);
            if (curUser != null) {
                numValueOf = Integer.valueOf(curUser.getFollowerCount());
            }
            eventMapBuilderNewBuilder.appendParam("fans_num", numValueOf);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_mgt_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CmtManagerStatistics", "com.ss.android.ugc.aweme.comment.statistics.CmtManagerStatistics", "sendCmtManagerIconShow", "(Lcom/ss/android/ugc/aweme/comment/param/VideoCommentPageParam;)V", ProfileManager.VERSION);
        }
    }

    public final void LJJIJIIJIL() {
        DmtTabLayout dmtTabLayoutO6;
        MutableLiveData<Integer> mutableLiveData;
        InterfaceC1048380dHN interfaceC1048380dHNLJJIIZI = LJJIIZI();
        if (interfaceC1048380dHNLJJIIZI != null) {
            dmtTabLayoutO6 = interfaceC1048380dHNLJJIIZI.o6();
        } else {
            dmtTabLayoutO6 = null;
        }
        this.j = dmtTabLayoutO6;
        if (dmtTabLayoutO6 != null) {
            dmtTabLayoutO6.addOnTabSelectedListener(new DmtTabLayout.OnTabSelectedListener() { // from class: X.0dHL
                @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                public final void onTabReselected(DmtTabLayout.Tab tab) {
                }

                @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                public final void onTabSelected(DmtTabLayout.Tab tab) {
                    InterfaceC1048380dHN interfaceC1048380dHNLJJIIZI2;
                    if (tab != null && (interfaceC1048380dHNLJJIIZI2 = this.a.LJJIIZI()) != null && interfaceC1048380dHNLJJIIZI2.YJ0(tab.getPosition()) == 1) {
                        this.a.LJJIJIIJI(true);
                    }
                }

                @Override // com.bytedance.ies.dmt.ui.widget.tablayout.DmtTabLayout.OnTabSelectedListener
                public final void onTabUnselected(DmtTabLayout.Tab tab) {
                    InterfaceC1048380dHN interfaceC1048380dHNLJJIIZI2;
                    if (tab != null && (interfaceC1048380dHNLJJIIZI2 = this.a.LJJIIZI()) != null && interfaceC1048380dHNLJJIIZI2.YJ0(tab.getPosition()) == 1) {
                        this.a.LJJIJIIJI(false);
                    }
                }
            });
        }
        LJJIIJ();
        LJJIJIL(false);
        FragmentActivity fragmentActivity = this.e.LIZJ;
        if (fragmentActivity != null) {
            C1048340dHJ c1048340dHJLIZIZ = C1041290d5w.LIZIZ(fragmentActivity);
            if (c1048340dHJLIZIZ != null && (mutableLiveData = c1048340dHJLIZIZ.b) != null) {
                mutableLiveData.observe(fragmentActivity, new C508500Jq9(new ALambdaS908S0100000_24(this, 282)));
            }
            VM vm = this.a;
            InterfaceC1056560dUZ interfaceC1056560dUZ = new InterfaceC1056560dUZ() { // from class: X.0dHK
                /* JADX WARN: Removed duplicated region for block: B:11:0x0028  */
                @Override // X.InterfaceC1056560dUZ
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void onEventReceive(X.C08TW r6) {
                    /*
                        r5 = this;
                        java.lang.String r0 = "event"
                        kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
                        boolean r0 = r6 instanceof X.C1047950dGg
                        r4 = 0
                        if (r0 == 0) goto L44
                        com.ss.android.ugc.aweme.comment.ui.page.manager.CommentManagerEntranceModule r3 = r5.LIZ
                        X.0dGg r6 = (X.C1047950dGg) r6
                        boolean r2 = r6.LIZIZ
                        if (r2 != 0) goto L28
                        X.0dHN r0 = r3.LJJIIZI()
                        if (r0 == 0) goto L42
                        int r0 = r0.GS0()
                        java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
                    L20:
                        java.lang.Integer r0 = r3.n
                        boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                        if (r0 != 0) goto L2e
                    L28:
                        r3.LJJIIJ()
                        r3.LJJIJIL(r2)
                    L2e:
                        X.0dHN r0 = r3.LJJIIZI()
                        if (r0 == 0) goto L3c
                        int r0 = r0.GS0()
                        java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
                    L3c:
                        r3.n = r4
                        r3.LJJIJ()
                    L41:
                        return
                    L42:
                        r1 = r4
                        goto L20
                    L44:
                        boolean r0 = r6 instanceof X.C1056840dV1
                        r2 = 1
                        if (r0 == 0) goto L63
                        X.0dV1 r6 = (X.C1056840dV1) r6
                        int r0 = r6.LIZ
                        if (r0 != 0) goto L41
                        com.ss.android.ugc.aweme.comment.ui.page.manager.CommentManagerEntranceModule r1 = r5.LIZ
                        com.bytedance.dux.popover.DuxPopover r0 = r1.p
                        if (r0 == 0) goto L41
                        boolean r0 = r0.isShowing()
                        if (r0 != r2) goto L41
                        com.bytedance.dux.popover.DuxPopover r0 = r1.p
                        if (r0 == 0) goto L41
                        com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(r0)
                        return
                    L63:
                        boolean r0 = r6 instanceof X.C1056820dUz
                        if (r0 == 0) goto L9a
                        com.ss.android.ugc.aweme.comment.ui.page.manager.CommentManagerEntranceModule r0 = r5.LIZ
                        X.0dHN r1 = r0.LJJIIZI()
                        if (r1 == 0) goto L41
                        r0 = r6
                        X.0dUz r0 = (X.C1056820dUz) r0
                        X.0dWa r0 = r0.LIZ
                        int r0 = r1.LB0(r0)
                        java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
                        if (r0 == 0) goto L41
                        int r0 = r0.intValue()
                        if (r0 != r2) goto L41
                        com.ss.android.ugc.aweme.comment.ui.page.manager.CommentManagerEntranceModule r2 = r5.LIZ
                        X.0dUz r6 = (X.C1056820dUz) r6
                        X.0dWa r0 = r6.LIZ
                        java.lang.String r1 = r0.getTabDisplayTitle()
                        com.bytedance.ies.dmt.ui.widget.DmtTextView r0 = r2.g
                        if (r0 == 0) goto L41
                        if (r1 != 0) goto L96
                        java.lang.String r1 = ""
                    L96:
                        r0.setText(r1)
                        return
                    L9a:
                        boolean r0 = r6 instanceof X.C1057430dVy
                        if (r0 == 0) goto L41
                        com.ss.android.ugc.aweme.comment.ui.page.manager.CommentManagerEntranceModule r0 = r5.LIZ
                        r0.q = r2
                        java.lang.Class<X.0dHM> r1 = X.InterfaceC1048370dHM.class
                        com.ss.android.ugc.aweme.comment.ui.page.manager.CommentManagerEntranceModule r0 = r5.LIZ
                        X.C1056400dUJ.LJFF(r1, r0)
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C1048350dHK.onEventReceive(X.08TW):void");
                }
            };
            vm.getClass();
            vm.e = interfaceC1056560dUZ;
            if (C213700lI.LIZ != 1 || !this.q) {
                C1056400dUJ.LIZLLL(InterfaceC1048370dHM.class, this, this.e.LIZLLL);
            }
        }
    }

    public final void LJJIIJ() {
        DuxBadgeView duxBadgeView;
        Integer numValueOf;
        Aweme awemeLIZIZ;
        if (this.r) {
            return;
        }
        final ImageView imageView = null;
        if (C1038630d1e.LIZ) {
            CommentRoot<?> commentRoot = this.e.LIZ;
            if (commentRoot != null) {
                awemeLIZIZ = C1052020dNF.LIZIZ(commentRoot);
            } else {
                awemeLIZIZ = null;
            }
            if (!C1048110dGw.LIZ(C1050820dLJ.LIZ(awemeLIZIZ))) {
                return;
            }
        }
        View view = this.d;
        if (view == null) {
            return;
        }
        this.r = true;
        ConstraintLayout constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d0i);
        this.k = constraintLayout;
        if (constraintLayout != null) {
            duxBadgeView = (DuxBadgeView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout, R.id.d0h);
        } else {
            duxBadgeView = null;
        }
        this.o = duxBadgeView;
        ConstraintSet constraintSet = new ConstraintSet();
        constraintSet.clone(this.k);
        constraintSet.connect(R.id.d0j, 6, R.id.d0k, 7, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        constraintSet.applyTo(this.k);
        InterfaceC1048380dHN interfaceC1048380dHNLJJIIZI = LJJIIZI();
        if (interfaceC1048380dHNLJJIIZI != null) {
            numValueOf = Integer.valueOf(interfaceC1048380dHNLJJIIZI.GS0());
        } else {
            numValueOf = null;
        }
        this.n = numValueOf;
        ConstraintLayout constraintLayout2 = this.k;
        if (constraintLayout2 != null) {
            imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(constraintLayout2, R.id.d0k);
        }
        FragmentActivity fragmentActivity = this.e.LIZJ;
        if (fragmentActivity != null && imageView != null) {
            imageView.setImageDrawable(CommentColorUtil.tintDrawable(fragmentActivity, R.drawable.__res_0x7f082dca, R.color.TextPrimary, LJJIIJZLJL().Yk1()));
        }
        if (CommentLargeFontFitPhaseThreeExp.LIZ() && imageView != null) {
            TimonTransmit.android_view_View_post(imageView, new Runnable() { // from class: X.0dOk
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    imageView.setPivotX(r1.getWidth() / 2.0f);
                    imageView.setPivotY(r1.getHeight() / 2.0f);
                    ImageView imageView2 = imageView;
                    Lazy lazy = CommentLargeFontFitPhaseThreeExp.LIZ;
                    imageView2.setScaleX(RangesKt___RangesKt.coerceAtMost(LargeFontModeService.LIZ().getSpecialFontScale(UGCMonitor.EVENT_COMMENT), 1.3f));
                    imageView.setScaleY(RangesKt___RangesKt.coerceAtMost(LargeFontModeService.LIZ().getSpecialFontScale(UGCMonitor.EVENT_COMMENT), 1.3f));
                }
            });
        }
        ConstraintLayout constraintLayout3 = this.k;
        if (constraintLayout3 != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(constraintLayout3, new ACListenerS61S0100000_24(this, 65));
        }
        LJJIJ();
        FragmentActivity fragmentActivity2 = this.e.LIZJ;
        if (fragmentActivity2 != null) {
            ((C1043750d9u) this.l.getValue()).B.observe(fragmentActivity2, new C508500Jq9(new ALambdaS908S0100000_24(this, 281)));
        }
    }

    @Override // X.InterfaceC1048370dHM
    public final DuxPopover eo0() {
        boolean z;
        String eventType;
        String groupId;
        FragmentActivity fragmentActivity;
        ConstraintLayout constraintLayout = this.k;
        if (constraintLayout != null && ViewExtensionsKt.isVisibile(constraintLayout)) {
            z = true;
        } else {
            z = false;
        }
        String authorUid = null;
        if (z) {
            C1061010dbk c1061010dbk = new C1061010dbk();
            c1061010dbk.LIZ = "cmtmanagerpop";
            c1061010dbk.LIZIZ = true;
            c1061010dbk.LIZJ(1);
            C1061020dbl.LIZ(c1061010dbk.LIZIZ());
            if (C1061020dbl.LJII("cmtmanagerpop")) {
                C1061020dbl.LIZIZ("cmtmanagerpop");
                if (this.p == null && (fragmentActivity = this.e.LIZJ) != null) {
                    DuxPopover.Builder builder = new DuxPopover.Builder(fragmentActivity);
                    builder.setUseDefaultView(false);
                    builder.setBubbleText(C1044620dBJ.LJJJJZ(R.string.__res_0x7f110a09));
                    builder.setNeedArrow(true);
                    builder.setOutSideTouchable(true);
                    builder.LJIJ = CommentColorUtil.LIZ(fragmentActivity, R.color.__res_0x7f0603f3, LJJIIJZLJL().Yk1());
                    builder.setBgColor(CommentColorUtil.LIZ(fragmentActivity, R.color.__res_0x7f0603f1, LJJIIJZLJL().Yk1()));
                    builder.setYOffset(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, -4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                    this.p = builder.build();
                }
                DuxPopover duxPopover = this.p;
                if (duxPopover != null) {
                    duxPopover.show(this.k, 48, false);
                }
                VideoCommentPageParam videoCommentPageParam = this.e.LIZIZ;
                EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
                if (videoCommentPageParam != null) {
                    eventType = videoCommentPageParam.getEventType();
                } else {
                    eventType = null;
                }
                eventMapBuilderNewBuilder.appendParamIfNotNull("enter_from", eventType);
                if (videoCommentPageParam != null) {
                    groupId = videoCommentPageParam.getGroupId();
                } else {
                    groupId = null;
                }
                eventMapBuilderNewBuilder.appendParam("group_id", groupId);
                if (videoCommentPageParam != null) {
                    authorUid = videoCommentPageParam.getAuthorUid();
                }
                eventMapBuilderNewBuilder.appendParam("author_id", authorUid);
                eventMapBuilderNewBuilder.appendParam("feature_name", "search_and_process_in_batch");
                TrackerAttributionWrapper.mobClickHelperOnEventV3("comment_mgt_bubble_show", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.comment.statistics.CmtManagerStatistics", "com.ss.android.ugc.aweme.comment.statistics.CmtManagerStatistics", "sendCmtManagerBubbleShow", "(Lcom/ss/android/ugc/aweme/comment/param/VideoCommentPageParam;)V", ProfileManager.VERSION);
                return this.p;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
    public final void LJJII(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        super.LJJII(rootView);
        if (C213600lH.LIZ != 1) {
            LJJIJIIJIL();
        }
    }

    public final void LJJIJIIJI(boolean z) {
        if (z) {
            DmtTextView dmtTextView = this.g;
            if (dmtTextView != null) {
                dmtTextView.setTypeface(Typeface.defaultFromStyle(1));
            }
            FragmentActivity fragmentActivity = this.e.LIZJ;
            if (fragmentActivity != null) {
                ImageView imageView = this.i;
                if (imageView != null) {
                    imageView.setImageDrawable(CommentColorUtil.tintDrawable(fragmentActivity, R.drawable.__res_0x7f082cb7, R.color.TextPrimary, LJJIIJZLJL().Yk1()));
                }
                DmtTextView dmtTextView2 = this.g;
                if (dmtTextView2 != null) {
                    dmtTextView2.setTextColor(CommentColorUtil.LIZ(fragmentActivity, R.color.TextPrimary, LJJIIJZLJL().Yk1()));
                    return;
                }
                return;
            }
            return;
        }
        DmtTextView dmtTextView3 = this.g;
        if (dmtTextView3 != null) {
            dmtTextView3.setTypeface(Typeface.defaultFromStyle(0));
        }
        LJJIJL();
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x016f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIJIL(boolean r9) {
        /*
            Method dump skipped, instructions count: 371
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.ui.page.manager.CommentManagerEntranceModule.LJJIJIL(boolean):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CommentManagerEntranceModule(C1057070dVO cmtContext, CommentManagerEntranceViewModel viewModel) {
        MutableLiveData<String> mutableLiveData;
        super(viewModel);
        Intrinsics.checkNotNullParameter(cmtContext, "cmtContext");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.e = cmtContext;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.l = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS855S0100000_24(this, 382));
        this.f9020m = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS855S0100000_24(this, 381));
        if (C213600lH.LIZ == 1) {
            FragmentActivity fragmentActivity = cmtContext.LIZJ;
            Intrinsics.checkNotNull(fragmentActivity);
            C1048340dHJ c1048340dHJLIZIZ = C1041290d5w.LIZIZ(fragmentActivity);
            if (c1048340dHJLIZIZ != null && (mutableLiveData = c1048340dHJLIZIZ.a) != null) {
                mutableLiveData.observe(cmtContext.LIZLLL, new C508500Jq9(new ALambdaS908S0100000_24(this, 280)));
            }
        }
    }
}
