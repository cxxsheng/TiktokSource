package com.ss.android.ugc.aweme.comment.ui.header;

import X.AbstractC1038750d1q;
import X.C1038850d20;
import X.C1038870d22;
import Y.ACListenerS14S0201000_24;
import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.arch.logic.StateViewModel;
import com.ss.android.ugc.aweme.arch.ui2.UIModule;
import com.ss.android.ugc.aweme.comment.IHeaderViewDependency;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.CommentImageViewWrapper;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.param.VideoCommentPageParam;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.ViewStubDelegate;
import com.ss.android.ugc.aweme.comment.ui.header.CommentHeaderContentModule;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class CommentDefaultHeaderViewDependency implements IHeaderViewDependency {
    public final Activity activity;
    public final Comment comment;
    public final CommentRoot<?> commentRoot;
    public final Lazy headerView$delegate;
    public final VideoCommentPageParam pageParam;

    public final Activity getActivity() {
        return this.activity;
    }

    public final Comment getComment() {
        return this.comment;
    }

    public final CommentRoot<?> getCommentRoot() {
        return this.commentRoot;
    }

    public final VideoCommentPageParam getPageParam() {
        return this.pageParam;
    }

    public final View createHeaderView() {
        View viewInflate = LayoutInflater.from(this.activity).inflate(R.layout.__res_0x7f0d0486, (ViewGroup) null);
        final Comment comment = this.comment;
        final CommentRoot<?> commentRoot = this.commentRoot;
        final VideoCommentPageParam videoCommentPageParam = this.pageParam;
        AbstractC1038750d1q<C1038870d22, C1038850d20> abstractC1038750d1q = new AbstractC1038750d1q<C1038870d22, C1038850d20>(comment, commentRoot, videoCommentPageParam) { // from class: X.0czK
            public static final /* synthetic */ int LJII = 0;
            public final Comment LJ;
            public final CommentRoot<?> LJFF;
            public final VideoCommentPageParam LJI;

            @Override // X.AbstractC1038750d1q
            public final StateViewModel LJ() {
                return new C1038850d20();
            }

            @Override // X.AbstractC1038750d1q
            public final List<AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>>> LIZJ() {
                ArrayList arrayList = new ArrayList();
                arrayList.add(new AbstractC1038750d1q<C1035300cwH, C1038350d1C<C1035300cwH>>(this.LJ, this.LJFF, this.LJI) { // from class: X.0czG
                    public final Comment LJ;
                    public final CommentRoot<?> LJFF;
                    public final VideoCommentPageParam LJI;

                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        return new C1038350d1C(new C1035300cwH(this.LJ, this.LJFF, this.LJI));
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        C1038350d1C viewModel = (C1038350d1C) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new C1037070cz8(viewModel);
                    }

                    {
                        Intrinsics.checkNotNullParameter(comment, "comment");
                        this.LJ = comment;
                        this.LJFF = commentRoot;
                        this.LJI = videoCommentPageParam;
                    }
                });
                arrayList.add(new AbstractC1038750d1q<C1035300cwH, C1038350d1C<C1035300cwH>>(this.LJ, this.LJFF, this.LJI) { // from class: X.0czH
                    public final Comment LJ;
                    public final CommentRoot<?> LJFF;
                    public final VideoCommentPageParam LJI;

                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        return new C1038350d1C(new C1035300cwH(this.LJ, this.LJFF, this.LJI));
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        C1038350d1C viewModel = (C1038350d1C) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new C1039900d3h(viewModel);
                    }

                    {
                        Intrinsics.checkNotNullParameter(comment, "comment");
                        this.LJ = comment;
                        this.LJFF = commentRoot;
                        this.LJI = videoCommentPageParam;
                    }
                });
                final Comment comment2 = this.LJ;
                final CommentRoot<?> commentRoot2 = this.LJFF;
                final VideoCommentPageParam videoCommentPageParam2 = this.LJI;
                arrayList.add(new AbstractC1038750d1q<C1035300cwH, C1038350d1C<C1035300cwH>>(comment2, commentRoot2, videoCommentPageParam2) { // from class: X.0czN
                    public final Comment LJ;
                    public final CommentRoot<?> LJFF;
                    public final VideoCommentPageParam LJI;

                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        return new C1038350d1C(new C1035300cwH(this.LJ, this.LJFF, this.LJI));
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        C1038350d1C viewModel = (C1038350d1C) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new CommentHeaderContentModule(viewModel);
                    }

                    {
                        Intrinsics.checkNotNullParameter(comment2, "comment");
                        this.LJ = comment2;
                        this.LJFF = commentRoot2;
                        this.LJI = videoCommentPageParam2;
                    }
                });
                arrayList.add(new AbstractC1038750d1q<C1035300cwH, C1038350d1C<C1035300cwH>>(this.LJ, this.LJFF, this.LJI) { // from class: X.0czE
                    public final Comment LJ;
                    public final CommentRoot<?> LJFF;
                    public final VideoCommentPageParam LJI;

                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        return new C1038350d1C(new C1035300cwH(this.LJ, this.LJFF, this.LJI));
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        C1038350d1C viewModel = (C1038350d1C) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new UIModule<C1035300cwH, C1038350d1C<C1035300cwH>>(viewModel) { // from class: X.0czA
                            public TextView e;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(viewModel);
                                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                            }

                            @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
                            public final void LJJII(View rootView) {
                                Intrinsics.checkNotNullParameter(rootView, "rootView");
                                super.LJJII(rootView);
                                this.e = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.eda);
                            }

                            @Override // X.InterfaceC1038770d1s
                            public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
                                String commentTag;
                                String groupId;
                                C1035300cwH s = (C1035300cwH) interfaceC374110Ees;
                                Intrinsics.checkNotNullParameter(s, "s");
                                Comment comment3 = s.LIZ;
                                VideoCommentPageParam videoCommentPageParam3 = s.LIZJ;
                                String authorUid = null;
                                if (videoCommentPageParam3 != null) {
                                    commentTag = videoCommentPageParam3.getCommentTag();
                                } else {
                                    commentTag = null;
                                }
                                VideoCommentPageParam videoCommentPageParam4 = s.LIZJ;
                                if (videoCommentPageParam4 != null) {
                                    groupId = videoCommentPageParam4.getGroupId();
                                } else {
                                    groupId = null;
                                }
                                VideoCommentPageParam videoCommentPageParam5 = s.LIZJ;
                                if (videoCommentPageParam5 != null) {
                                    authorUid = videoCommentPageParam5.getAuthorUid();
                                }
                                C1037100czB.LIZJ(commentTag, groupId, authorUid, comment3, this.e, CommentColorMode.MODE_LIGHT);
                            }
                        };
                    }

                    {
                        Intrinsics.checkNotNullParameter(comment, "comment");
                        this.LJ = comment;
                        this.LJFF = commentRoot;
                        this.LJI = videoCommentPageParam;
                    }
                });
                final Comment comment3 = this.LJ;
                final CommentRoot<?> commentRoot3 = this.LJFF;
                final VideoCommentPageParam videoCommentPageParam3 = this.LJI;
                arrayList.add(new AbstractC1038750d1q<C1035300cwH, C1038350d1C<C1035300cwH>>(comment3, commentRoot3, videoCommentPageParam3) { // from class: X.0czO
                    public final Comment LJ;
                    public final CommentRoot<?> LJFF;
                    public final VideoCommentPageParam LJI;

                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        return new C1038350d1C(new C1035300cwH(this.LJ, this.LJFF, this.LJI));
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        C1038350d1C viewModel = (C1038350d1C) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new C1039420d2v(viewModel);
                    }

                    {
                        Intrinsics.checkNotNullParameter(comment3, "comment");
                        this.LJ = comment3;
                        this.LJFF = commentRoot3;
                        this.LJI = videoCommentPageParam3;
                    }
                });
                final Comment comment4 = this.LJ;
                final CommentRoot<?> commentRoot4 = this.LJFF;
                final VideoCommentPageParam videoCommentPageParam4 = this.LJI;
                arrayList.add(new AbstractC1038750d1q<C1035300cwH, C1038350d1C<C1035300cwH>>(comment4, commentRoot4, videoCommentPageParam4) { // from class: X.0czM
                    public final Comment LJ;
                    public final CommentRoot<?> LJFF;
                    public final VideoCommentPageParam LJI;

                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        return new C1038350d1C(new C1035300cwH(this.LJ, this.LJFF, this.LJI));
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        C1038350d1C viewModel = (C1038350d1C) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new C1037340czZ(viewModel);
                    }

                    {
                        Intrinsics.checkNotNullParameter(comment4, "comment");
                        this.LJ = comment4;
                        this.LJFF = commentRoot4;
                        this.LJI = videoCommentPageParam4;
                    }
                });
                arrayList.add(new AbstractC1038750d1q<C1035300cwH, C1038350d1C<C1035300cwH>>(this.LJ, this.LJFF, this.LJI) { // from class: X.0czF
                    public final Comment LJ;
                    public final CommentRoot<?> LJFF;
                    public final VideoCommentPageParam LJI;

                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        return new C1038350d1C(new C1035300cwH(this.LJ, this.LJFF, this.LJI));
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        C1038350d1C viewModel = (C1038350d1C) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new UIModule<C1035300cwH, C1038350d1C<C1035300cwH>>(viewModel) { // from class: X.0cz3
                            public static final /* synthetic */ int g = 0;
                            public ViewStubDelegate<LinearLayout> e;
                            public final List<CommentImageViewWrapper> f;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(viewModel);
                                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                                this.f = new ArrayList();
                            }

                            @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
                            public final void LJJII(View rootView) {
                                Intrinsics.checkNotNullParameter(rootView, "rootView");
                                super.LJJII(rootView);
                                this.e = C1037840d0N.LIZ(R.id.liu, rootView, false);
                            }

                            @Override // X.InterfaceC1038770d1s
                            public final void JU(InterfaceC374110Ees interfaceC374110Ees) {
                                List<CommentImageStruct> imageList;
                                int size;
                                int childCount;
                                int size2;
                                int childCount2;
                                ViewGroup viewGroup;
                                ViewGroup viewGroup2;
                                ViewStubDelegate<LinearLayout> viewStubDelegate;
                                ViewGroup viewGroup3;
                                View viewLIZJ;
                                View viewLIZJ2;
                                C1035300cwH s = (C1035300cwH) interfaceC374110Ees;
                                Intrinsics.checkNotNullParameter(s, "s");
                                Comment comment5 = s.LIZ;
                                if (C1037030cz4.LIZ() && (imageList = comment5.getImageList()) != null && imageList.size() > 1) {
                                    ViewStubDelegate<LinearLayout> viewStubDelegate2 = this.e;
                                    if (viewStubDelegate2 != null && (viewLIZJ2 = viewStubDelegate2.LIZJ()) != null) {
                                        C1044620dBJ.LJJJJZI(viewLIZJ2, null, null, null, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 20, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null);
                                    }
                                    ViewStubDelegate<LinearLayout> viewStubDelegate3 = this.e;
                                    if (viewStubDelegate3 != null && (viewLIZJ = viewStubDelegate3.LIZJ()) != null) {
                                        C1044620dBJ.LJJJJZI(viewLIZJ, null, null, null, Integer.valueOf(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), null, null);
                                    }
                                    ViewStubDelegate<LinearLayout> viewStubDelegate4 = this.e;
                                    if (viewStubDelegate4 != null) {
                                        viewStubDelegate4.LJII(0);
                                    }
                                    if (((ArrayList) this.f).isEmpty() && (viewStubDelegate = this.e) != null && (viewGroup3 = (ViewGroup) viewStubDelegate.LIZJ()) != null) {
                                        int childCount3 = viewGroup3.getChildCount();
                                        for (int i = 0; i < childCount3; i++) {
                                            ((ArrayList) this.f).add(new CommentImageViewWrapper(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(viewGroup3, i), i, true, CommentColorMode.MODE_LIGHT));
                                        }
                                    }
                                    List<CommentImageStruct> imageList2 = comment5.getImageList();
                                    if (imageList2 != null) {
                                        size = imageList2.size();
                                    } else {
                                        size = 0;
                                    }
                                    ViewStubDelegate<LinearLayout> viewStubDelegate5 = this.e;
                                    if (viewStubDelegate5 != null && (viewGroup2 = (ViewGroup) viewStubDelegate5.LIZJ()) != null) {
                                        childCount = viewGroup2.getChildCount();
                                    } else {
                                        childCount = 0;
                                    }
                                    if (size > childCount) {
                                        CommentImageViewWrapper commentImageViewWrapper = (CommentImageViewWrapper) CollectionsKt___CollectionsKt.lastOrNull((List) this.f);
                                        if (commentImageViewWrapper != null) {
                                            commentImageViewWrapper.LJIILIIL = true;
                                        }
                                        CommentImageViewWrapper commentImageViewWrapper2 = (CommentImageViewWrapper) CollectionsKt___CollectionsKt.lastOrNull((List) this.f);
                                        if (commentImageViewWrapper2 != null) {
                                            ViewStubDelegate<LinearLayout> viewStubDelegate6 = this.e;
                                            if (viewStubDelegate6 != null && (viewGroup = (ViewGroup) viewStubDelegate6.LIZJ()) != null) {
                                                childCount2 = viewGroup.getChildCount();
                                            } else {
                                                childCount2 = 0;
                                            }
                                            commentImageViewWrapper2.LIZJ(size - childCount2);
                                        }
                                    } else {
                                        CommentImageViewWrapper commentImageViewWrapper3 = (CommentImageViewWrapper) CollectionsKt___CollectionsKt.lastOrNull((List) this.f);
                                        if (commentImageViewWrapper3 != null) {
                                            commentImageViewWrapper3.LJIILIIL = false;
                                        }
                                    }
                                    Iterator it = ((ArrayList) this.f).iterator();
                                    while (it.hasNext()) {
                                        ((CommentImageViewWrapper) it.next()).LIZ.setVisibility(4);
                                    }
                                    List<CommentImageStruct> imageList3 = comment5.getImageList();
                                    if (imageList3 != null) {
                                        size2 = imageList3.size();
                                    } else {
                                        size2 = 0;
                                    }
                                    int iMin = Math.min(size2, 3);
                                    for (int i2 = 0; i2 < iMin; i2++) {
                                        ((CommentImageViewWrapper) ((ArrayList) this.f).get(i2)).LIZ(comment5, i2, new ACListenerS14S0201000_24(comment5, i2, this, 0), new View.OnLongClickListener() { // from class: X.050g
                                            @Override // android.view.View.OnLongClickListener
                                            public final boolean onLongClick(View view) {
                                                if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                                    return LIZ(this, view);
                                                }
                                                OperateMonitor.onLongClick(view, ViewOnLongClickListenerC13247050g.class.getName());
                                                return LIZ(this, view);
                                            }

                                            public static boolean LIZ(ViewOnLongClickListenerC13247050g viewOnLongClickListenerC13247050g, View view) {
                                                String simpleName;
                                                try {
                                                    if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                                        String strLIZ = v2.LIZ();
                                                        StringBuilder sb = new StringBuilder();
                                                        sb.append(System.currentTimeMillis());
                                                        sb.append(",3,");
                                                        sb.append(viewOnLongClickListenerC13247050g.toString());
                                                        sb.append(',');
                                                        if (view == null) {
                                                            simpleName = null;
                                                        } else {
                                                            simpleName = view.getClass().getSimpleName();
                                                        }
                                                        sb.append(simpleName);
                                                        sb.append(',');
                                                        sb.append(strLIZ);
                                                        C0XNL.LIZJ.LIZ(sb.toString());
                                                    }
                                                } catch (Exception e) {
                                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ui.he.CommentHeaderImagesModule$showImage$3", "com_ss_android_ugc_aweme_comment_ui_header_CommentHeaderImagesModule$showImage$3_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                                                }
                                                viewOnLongClickListenerC13247050g.getClass();
                                                if (Boolean.FALSE != null) {
                                                    return false;
                                                }
                                                throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                                            }
                                        }, true);
                                    }
                                    return;
                                }
                                ViewStubDelegate<LinearLayout> viewStubDelegate7 = this.e;
                                if (viewStubDelegate7 != null && viewStubDelegate7.LIZJ) {
                                    if (viewStubDelegate7 != null) {
                                        viewStubDelegate7.LJII(8);
                                    }
                                    Iterator it2 = ((ArrayList) this.f).iterator();
                                    while (it2.hasNext()) {
                                        ((CommentImageViewWrapper) it2.next()).LIZ.setVisibility(8);
                                    }
                                }
                            }
                        };
                    }

                    {
                        Intrinsics.checkNotNullParameter(comment, "comment");
                        this.LJ = comment;
                        this.LJFF = commentRoot;
                        this.LJI = videoCommentPageParam;
                    }
                });
                final Comment comment5 = this.LJ;
                final CommentRoot<?> commentRoot5 = this.LJFF;
                final VideoCommentPageParam videoCommentPageParam5 = this.LJI;
                arrayList.add(new AbstractC1038750d1q<C1035300cwH, C1038350d1C<C1035300cwH>>(comment5, commentRoot5, videoCommentPageParam5) { // from class: X.0czL
                    public final Comment LJ;
                    public final CommentRoot<?> LJFF;
                    public final VideoCommentPageParam LJI;

                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        return new C1038350d1C(new C1035300cwH(this.LJ, this.LJFF, this.LJI));
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        C1038350d1C viewModel = (C1038350d1C) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new C1040510d4g(viewModel);
                    }

                    {
                        Intrinsics.checkNotNullParameter(comment5, "comment");
                        this.LJ = comment5;
                        this.LJFF = commentRoot5;
                        this.LJI = videoCommentPageParam5;
                    }
                });
                arrayList.add(new AbstractC1038750d1q<C1035300cwH, C1038350d1C<C1035300cwH>>(this.LJ, this.LJFF, this.LJI) { // from class: X.0czJ
                    public final Comment LJ;
                    public final CommentRoot<?> LJFF;
                    public final VideoCommentPageParam LJI;

                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        return new C1038350d1C(new C1035300cwH(this.LJ, this.LJFF, this.LJI));
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        C1038350d1C viewModel = (C1038350d1C) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new C1040470d4c(viewModel);
                    }

                    {
                        Intrinsics.checkNotNullParameter(comment, "comment");
                        this.LJ = comment;
                        this.LJFF = commentRoot;
                        this.LJI = videoCommentPageParam;
                    }
                });
                arrayList.add(new AbstractC1038750d1q<C1035300cwH, C1038350d1C<C1035300cwH>>(this.LJ, this.LJFF, this.LJI) { // from class: X.0czI
                    public final Comment LJ;
                    public final CommentRoot<?> LJFF;
                    public final VideoCommentPageParam LJI;

                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        return new C1038350d1C(new C1035300cwH(this.LJ, this.LJFF, this.LJI));
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        C1038350d1C viewModel = (C1038350d1C) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new C1037330czY(viewModel);
                    }

                    {
                        Intrinsics.checkNotNullParameter(comment, "comment");
                        this.LJ = comment;
                        this.LJFF = commentRoot;
                        this.LJI = videoCommentPageParam;
                    }
                });
                final Comment comment6 = this.LJ;
                final CommentRoot<?> commentRoot6 = this.LJFF;
                final VideoCommentPageParam videoCommentPageParam6 = this.LJI;
                arrayList.add(new AbstractC1038750d1q<C1035300cwH, C1037590czy>(comment6, commentRoot6, videoCommentPageParam6) { // from class: X.0czS
                    public final Comment LJ;
                    public final CommentRoot<?> LJFF;
                    public final VideoCommentPageParam LJI;

                    @Override // X.AbstractC1038750d1q
                    public final StateViewModel LJ() {
                        return new C1037590czy(new C1035300cwH(this.LJ, this.LJFF, this.LJI));
                    }

                    @Override // X.AbstractC1038750d1q
                    public final List<AbstractC1038750d1q<? extends InterfaceC374110Ees, ? extends StateViewModel<? extends InterfaceC374110Ees>>> LIZJ() {
                        ArrayList arrayList2 = new ArrayList();
                        final Comment comment7 = this.LJ;
                        final CommentRoot<?> commentRoot7 = this.LJFF;
                        final VideoCommentPageParam videoCommentPageParam7 = this.LJI;
                        arrayList2.add(new AbstractC1038750d1q<C1035300cwH, C1037520czr>(comment7, commentRoot7, videoCommentPageParam7) { // from class: X.0czW
                            public final Comment LJ;
                            public final CommentRoot<?> LJFF;
                            public final VideoCommentPageParam LJI;

                            @Override // X.AbstractC1038750d1q
                            public final StateViewModel LJ() {
                                return new C1037520czr(new C1035300cwH(this.LJ, this.LJFF, this.LJI));
                            }

                            @Override // X.AbstractC1038750d1q
                            public final UIModule LIZLLL(StateViewModel stateViewModel) {
                                C1037520czr viewModel = (C1037520czr) stateViewModel;
                                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                                return new C1037610d00(viewModel);
                            }

                            {
                                Intrinsics.checkNotNullParameter(comment7, "comment");
                                this.LJ = comment7;
                                this.LJFF = commentRoot7;
                                this.LJI = videoCommentPageParam7;
                            }
                        });
                        final Comment comment8 = this.LJ;
                        final CommentRoot<?> commentRoot8 = this.LJFF;
                        final VideoCommentPageParam videoCommentPageParam8 = this.LJI;
                        arrayList2.add(new AbstractC1038750d1q<C1035300cwH, C1037490czo>(comment8, commentRoot8, videoCommentPageParam8) { // from class: X.0czV
                            public final Comment LJ;
                            public final CommentRoot<?> LJFF;
                            public final VideoCommentPageParam LJI;

                            @Override // X.AbstractC1038750d1q
                            public final StateViewModel LJ() {
                                return new C1037490czo(new C1035300cwH(this.LJ, this.LJFF, this.LJI));
                            }

                            @Override // X.AbstractC1038750d1q
                            public final UIModule LIZLLL(StateViewModel stateViewModel) {
                                C1037490czo viewModel = (C1037490czo) stateViewModel;
                                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                                return new C1037550czu(viewModel);
                            }

                            {
                                Intrinsics.checkNotNullParameter(comment8, "comment");
                                this.LJ = comment8;
                                this.LJFF = commentRoot8;
                                this.LJI = videoCommentPageParam8;
                            }
                        });
                        return arrayList2;
                    }

                    @Override // X.AbstractC1038750d1q
                    public final UIModule LIZLLL(StateViewModel stateViewModel) {
                        final C1037590czy viewModel = (C1037590czy) stateViewModel;
                        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                        return new UIModule<C1035300cwH, C1037590czy>(viewModel) { // from class: X.0czT
                            public ViewGroup e;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            {
                                super(viewModel);
                                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                            }

                            @Override // X.InterfaceC1038770d1s
                            public final void JU(InterfaceC374110Ees s) {
                                ConstraintLayout constraintLayout;
                                Intrinsics.checkNotNullParameter(s, "s");
                                ViewGroup viewGroup = this.e;
                                if (viewGroup != null) {
                                    viewGroup.setVisibility(0);
                                }
                                View view = this.d;
                                if (view != null && GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d_t_res_0x7f0a1fe7) != null && (constraintLayout = (ConstraintLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.k46)) != null) {
                                    ConstraintSet constraintSet = new ConstraintSet();
                                    constraintSet.clone(constraintLayout);
                                    constraintSet.connect(R.id.f5__res_0x7f0a2bc6, 3, R.id.d_t_res_0x7f0a1fe7, 3);
                                    constraintSet.connect(R.id.f5__res_0x7f0a2bc6, 4, R.id.d_t_res_0x7f0a1fe7, 4);
                                    constraintSet.applyTo(constraintLayout);
                                }
                            }

                            @Override // com.ss.android.ugc.aweme.arch.ui2.UIModule
                            public final void LJJII(final View rootView) {
                                Intrinsics.checkNotNullParameter(rootView, "rootView");
                                super.LJJII(rootView);
                                this.e = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.f5__res_0x7f0a2bc6);
                                C1037590czy c1037590czy = (C1037590czy) this.a;
                                InterfaceC1037600czz interfaceC1037600czz = new InterfaceC1037600czz() { // from class: X.0czU
                                    @Override // X.InterfaceC1037600czz
                                    public final Context getContext() {
                                        return rootView.getContext();
                                    }
                                };
                                c1037590czy.getClass();
                                c1037590czy.h = interfaceC1037600czz;
                            }
                        };
                    }

                    {
                        Intrinsics.checkNotNullParameter(comment6, "comment");
                        this.LJ = comment6;
                        this.LJFF = commentRoot6;
                        this.LJI = videoCommentPageParam6;
                    }
                });
                return arrayList;
            }

            @Override // X.AbstractC1038750d1q
            public final UIModule LIZLLL(StateViewModel stateViewModel) {
                C1038850d20 viewModel = (C1038850d20) stateViewModel;
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                return new C1037240czP(viewModel);
            }

            {
                Intrinsics.checkNotNullParameter(comment, "comment");
                this.LJ = comment;
                this.LJFF = commentRoot;
                this.LJI = videoCommentPageParam;
            }
        };
        Intrinsics.checkNotNull(viewInflate);
        abstractC1038750d1q.LJIIIIZZ(viewInflate);
        return viewInflate;
    }

    @Override // com.ss.android.ugc.aweme.comment.IHeaderViewDependency
    public View getCmtHeaderView(LifecycleOwner lifecycleOwner) {
        return (View) this.headerView$delegate.getValue();
    }

    public CommentDefaultHeaderViewDependency(Activity activity, Comment comment, CommentRoot<?> commentRoot, VideoCommentPageParam videoCommentPageParam) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(comment, "comment");
        this.activity = activity;
        this.comment = comment;
        this.commentRoot = commentRoot;
        this.pageParam = videoCommentPageParam;
        this.headerView$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS855S0100000_24(this, 366));
    }
}
