package com.ss.android.ugc.aweme.comment.adapter.vh.components;

import X.AbstractC1037950d0Y;
import X.AnonymousClass0178;
import X.C1037030cz4;
import X.C1037840d0N;
import X.C1037960d0Z;
import X.C1037980d0b;
import X.C1038390d1G;
import X.C1039270d2g;
import X.C1039290d2i;
import X.C1040540d4j;
import X.C1040550d4k;
import X.C1040620d4r;
import X.C1040630d4s;
import X.C1041090d5c;
import X.C1041120d5f;
import X.C1041510d6I;
import X.C1043910dAA;
import X.C1044620dBJ;
import X.C1044770dBY;
import X.C1047160dFP;
import X.C1053410dPU;
import X.C1053420dPV;
import X.C1054250dQq;
import X.C1056400dUJ;
import X.C1317804yz;
import X.C1317904z0;
import X.C2227308hI;
import X.InterfaceC1044810dBc;
import X.InterfaceC1044930dBo;
import X.InterfaceC1048380dHN;
import X.InterfaceC961310b0w;
import Y.ACListenerS26S0200000_13;
import Y.ASListenerS15S0100000_24;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.core.CacheChoice;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.ImageLoadListener;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.interfaces.DraweeController;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.widget.CircularProgressView;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.ImageCommentComponent;
import com.ss.android.ugc.aweme.comment.api.ICommentItem;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentFixImageComponentLeakSettings;
import com.ss.android.ugc.aweme.comment.experiment.CommentImageComponentLiveOpt;
import com.ss.android.ugc.aweme.comment.experiment.CommentListQualityOptExp;
import com.ss.android.ugc.aweme.comment.experiment.CommentPublishImageCmtExperiment;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.ui.CommentListPageRouter;
import com.ss.android.ugc.aweme.comment.ui.CommentViewDelegate;
import com.ss.android.ugc.aweme.comment.ui.ViewStubDelegate;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.feed.ui.LongPressLayout;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import java.lang.ref.WeakReference;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS549S0200000_24;
import kotlin.jvm.internal.ALambdaS855S0100000_24;
import kotlin.jvm.internal.ALambdaS908S0100000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes18.dex */
public final class ImageCommentComponent extends AbstractC1037950d0Y {
    public RemoteImageView LJII;
    public LongPressLayout LJIIIIZZ;
    public CircularProgressView LJIIIZ;
    public TextView LJIIJ;
    public TextView LJIIJJI;
    public View LJIIL;
    public View LJIILIIL;
    public DuxImageView LJIILJJIL;
    public DuxTextView LJIILL;
    public ViewStubDelegate<ConstraintLayout> LJIILLIIL;
    public View LJIIZILJ;
    public ImageView LJIJ;
    public DmtTextView LJIJI;
    public View LJIJJ;
    public ImageView LJIJJLI;
    public DmtTextView LJIL;
    public UrlModel LJJ;
    public LinearLayout LJJI;
    public DuxImageView LJJIFFI;
    public FrameLayout LJJII;
    public TextView LJJIII;
    public long LJJIIJ;
    public boolean LJJIIJZLJL = true;
    public CommentViewDelegate LJJIIZ;
    public InterfaceC1044810dBc LJJIIZI;
    public InterfaceC1044930dBo LJJIJ;
    public C1041510d6I LJJIJIIJI;

    @Override // X.AbstractC1040350d4Q
    public final void LJIJJLI() {
        Comment comment;
        CommentItemViewState commentItemViewState;
        C1047160dFP c1047160dFP = C1047160dFP.LIZ;
        C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z != null && (commentItemViewState = c1037960d0Z.LIZ) != null) {
            comment = commentItemViewState.getComment();
        } else {
            comment = null;
        }
        if (c1047160dFP.isDuringPosting(comment)) {
            LJJIIZ(false);
        } else {
            if (!LJJIFFI()) {
                return;
            }
            LJJIIZ(true);
        }
    }

    public final Integer LJJI() {
        List<ICommentItem> listLIZJ;
        CommentItemViewState commentItemViewState;
        boolean z = C1044770dBY.LIZ;
        InterfaceC1044930dBo interfaceC1044930dBo = this.LJJIJ;
        CommentViewDelegate commentViewDelegate = this.LJJIIZ;
        CommentItemViewState commentItemViewState2 = null;
        if ((interfaceC1044930dBo == null || (listLIZJ = interfaceC1044930dBo.im()) == null) && (commentViewDelegate == null || (listLIZJ = commentViewDelegate.LIZJ()) == null)) {
            return null;
        }
        C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z != null) {
            commentItemViewState = c1037960d0Z.LIZ;
        } else {
            commentItemViewState = null;
        }
        if (commentItemViewState instanceof ICommentItem) {
            commentItemViewState2 = commentItemViewState;
        }
        return Integer.valueOf(CollectionsKt___CollectionsKt.indexOf((List<? extends CommentItemViewState>) listLIZJ, commentItemViewState2));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJJIFFI() {
        /*
            r3 = this;
            com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent r0 = X.C1038390d1G.LIZIZ(r3)
            r2 = 0
            if (r0 == 0) goto L2b
            com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel r0 = r0.LJIIJJI
            if (r0 == 0) goto L2b
            boolean r1 = r0.dl1()
            r0 = 1
            if (r1 != r0) goto L2b
        L12:
            boolean r0 = com.ss.android.ugc.aweme.experiment.CommentXiguaToFeedExperiment.LIZ(r0)
            if (r0 == 0) goto L2d
            com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent r0 = X.C1038390d1G.LIZIZ(r3)
            if (r0 == 0) goto L29
            com.ss.android.ugc.aweme.comment.root.CommentRoot r0 = r0.LJJIII()
        L22:
            boolean r0 = X.C1047100dFJ.LJII(r0)
            if (r0 == 0) goto L2d
            return r2
        L29:
            r0 = 0
            goto L22
        L2b:
            r0 = 0
            goto L12
        L2d:
            com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent r0 = X.C1038390d1G.LIZIZ(r3)
            if (r0 == 0) goto L3d
            com.ss.android.ugc.aweme.comment.param.CommentListPanelConfig r0 = r0.LJJII()
            if (r0 == 0) goto L3d
            boolean r2 = r0.isHasItemReplyButton()
        L3d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.adapter.vh.components.ImageCommentComponent.LJJIFFI():boolean");
    }

    public final void LJJIIZI() {
        CommentItemViewState commentItemViewState;
        CommentItemViewState commentItemViewState2;
        C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z != null && (commentItemViewState2 = c1037960d0Z.LIZ) != null && commentItemViewState2.LIZ() == 1) {
            return;
        }
        C1037960d0Z c1037960d0Z2 = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z2 != null && (commentItemViewState = c1037960d0Z2.LIZ) != null) {
            commentItemViewState.LJJI(1);
        }
        View view = this.LJIILIIL;
        if (view == null) {
            return;
        }
        ViewExtensionsKt.makeGone(view);
    }

    public final boolean LJJII() {
        CommentItemViewState commentItemViewState;
        Integer numValueOf;
        Object layoutManager;
        int iFindFirstVisibleItemPosition;
        int iFindLastVisibleItemPosition;
        C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
        LinearLayoutManager linearLayoutManager = null;
        if (c1037960d0Z != null) {
            commentItemViewState = c1037960d0Z.LIZ;
        } else {
            commentItemViewState = null;
        }
        C1040630d4s c1040630d4s = (C1040630d4s) ((LinkedHashMap) C1040620d4r.LIZ).get(C1043910dAA.LIZ(commentItemViewState));
        if (c1040630d4s != null) {
            numValueOf = Integer.valueOf(c1040630d4s.LJIIIIZZ);
        } else {
            numValueOf = null;
        }
        boolean z = C1044770dBY.LIZ;
        RecyclerView recyclerViewLJFF = C1044770dBY.LJFF(this.LJJIIZI, this.LJJIIZ);
        if (recyclerViewLJFF != null) {
            layoutManager = recyclerViewLJFF.getLayoutManager();
        } else {
            layoutManager = null;
        }
        if (layoutManager instanceof LinearLayoutManager) {
            linearLayoutManager = (LinearLayoutManager) layoutManager;
        }
        if (linearLayoutManager != null) {
            iFindFirstVisibleItemPosition = linearLayoutManager.findFirstVisibleItemPosition();
            iFindLastVisibleItemPosition = linearLayoutManager.findLastVisibleItemPosition();
        } else {
            iFindFirstVisibleItemPosition = 0;
            iFindLastVisibleItemPosition = 0;
        }
        if (iFindFirstVisibleItemPosition == -1 || iFindLastVisibleItemPosition == -1) {
            return true;
        }
        IntRange intRange = new IntRange(iFindFirstVisibleItemPosition, iFindLastVisibleItemPosition);
        if (numValueOf == null || !intRange.contains(numValueOf.intValue())) {
            return false;
        }
        return true;
    }

    public final void LJJIIJ(float f) {
        GenericDraweeHierarchy hierarchy;
        RoundingParams roundingParams;
        GenericDraweeHierarchy hierarchy2;
        RemoteImageView remoteImageView = this.LJII;
        if (remoteImageView != null && (hierarchy = remoteImageView.getHierarchy()) != null && (roundingParams = hierarchy.getRoundingParams()) != null) {
            roundingParams.setBorderWidth(f);
            RemoteImageView remoteImageView2 = this.LJII;
            if (remoteImageView2 != null && (hierarchy2 = remoteImageView2.getHierarchy()) != null) {
                hierarchy2.setRoundingParams(roundingParams);
            }
        }
    }

    public final void LJJIJIIJIL(Comment comment) {
        List<CommentImageStruct> imageList;
        List<CommentImageStruct> imageList2;
        FrameLayout frameLayout;
        TextView textView;
        if (!C1037030cz4.LIZIZ()) {
            return;
        }
        Integer numValueOf = null;
        if (this.LJJII == null) {
            ViewStubDelegate<ConstraintLayout> viewStubDelegate = this.LJIILLIIL;
            if (viewStubDelegate != null) {
                frameLayout = (FrameLayout) viewStubDelegate.LIZLLL(R.id.ro1);
            } else {
                frameLayout = null;
            }
            this.LJJII = frameLayout;
            ViewStubDelegate<ConstraintLayout> viewStubDelegate2 = this.LJIILLIIL;
            if (viewStubDelegate2 != null) {
                textView = (TextView) viewStubDelegate2.LIZLLL(R.id.ro2);
            } else {
                textView = null;
            }
            this.LJJIII = textView;
        }
        if (comment != null && (imageList = comment.getImageList()) != null && imageList.size() > 1) {
            FrameLayout frameLayout2 = this.LJJII;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(0);
            }
            TextView textView2 = this.LJJIII;
            if (textView2 != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append('+');
                if (comment != null && (imageList2 = comment.getImageList()) != null) {
                    numValueOf = Integer.valueOf(imageList2.size() - 1);
                }
                sb.append(numValueOf);
                textView2.setText(StringBuilderCache.release(sb));
                return;
            }
            return;
        }
        FrameLayout frameLayout3 = this.LJJII;
        if (frameLayout3 == null) {
            return;
        }
        frameLayout3.setVisibility(8);
    }

    public final void LJJIJIL(Comment comment) {
        DuxImageView duxImageView = null;
        LinearLayout linearLayout = null;
        if (!C1037030cz4.LIZJ()) {
            if (this.LJJI == null) {
                ViewStubDelegate<ConstraintLayout> viewStubDelegate = this.LJIILLIIL;
                if (viewStubDelegate != null) {
                    linearLayout = (LinearLayout) viewStubDelegate.LIZLLL(R.id.lhw);
                }
                this.LJJI = linearLayout;
                if (linearLayout != null) {
                    C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(linearLayout);
                    c1317904z0LIZ.LIZ(R.color.__res_0x7f060035);
                    c1317904z0LIZ.LIZJ.setCornerRadius(UnitUtils.dp2px(4.0d));
                    c1317904z0LIZ.LIZJ();
                }
            }
            LinearLayout linearLayout2 = this.LJJI;
            if (linearLayout2 != null) {
                ViewExtentionKt.LIZIZ(linearLayout2, C1044620dBJ.LJJIJIL(comment));
                return;
            }
            return;
        }
        if (this.LJJIFFI == null) {
            ViewStubDelegate<ConstraintLayout> viewStubDelegate2 = this.LJIILLIIL;
            if (viewStubDelegate2 != null) {
                duxImageView = (DuxImageView) viewStubDelegate2.LIZLLL(R.id.o9v);
            }
            this.LJJIFFI = duxImageView;
        }
        DuxImageView duxImageView2 = this.LJJIFFI;
        if (duxImageView2 == null) {
            return;
        }
        ViewExtentionKt.LIZIZ(duxImageView2, C1044620dBJ.LJJIJL(0, comment));
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) throws InterruptedException {
        Comment comment;
        CommentViewDelegate commentViewDelegate;
        Fragment commentListFragment;
        Fragment commentListFragment2;
        C1037960d0Z state = (C1037960d0Z) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        Comment comment2 = null;
        if (this.LJJIIJZLJL) {
            if (C1044770dBY.LIZ) {
                Lazy lazy = CommentListPageRouter.LIZIZ;
                InterfaceC1048380dHN interfaceC1048380dHN = (InterfaceC1048380dHN) C1056400dUJ.LIZ(InterfaceC1048380dHN.class, CommentListPageRouter.LIZJ(LJIIIZ()));
                if (interfaceC1048380dHN != null && (commentListFragment2 = interfaceC1048380dHN.getCommentListFragment()) != null) {
                    InterfaceC1044810dBc.J2.getClass();
                    this.LJJIIZI = C1041120d5f.LIZ(commentListFragment2);
                    InterfaceC1044930dBo.I2.getClass();
                    this.LJJIJ = C1041090d5c.LIZ(commentListFragment2);
                }
            } else {
                Lazy lazy2 = CommentListPageRouter.LIZIZ;
                InterfaceC1048380dHN interfaceC1048380dHN2 = (InterfaceC1048380dHN) C1056400dUJ.LIZ(InterfaceC1048380dHN.class, CommentListPageRouter.LIZJ(LJIIIZ()));
                if (interfaceC1048380dHN2 != null && (commentListFragment = interfaceC1048380dHN2.getCommentListFragment()) != null) {
                    commentViewDelegate = C1037980d0b.LIZ(commentListFragment).F;
                } else {
                    commentViewDelegate = null;
                }
                this.LJJIIZ = commentViewDelegate;
            }
            RecyclerView recyclerViewLJFF = C1044770dBY.LJFF(this.LJJIIZI, this.LJJIIZ);
            if (((Boolean) CommentFixImageComponentLeakSettings.LIZ.getValue()).booleanValue()) {
                if (recyclerViewLJFF != null) {
                    recyclerViewLJFF.addOnScrollListener(new RecyclerView.OnScrollListener(this) { // from class: X.0d4h
                        public final WeakReference<ImageCommentComponent> a;

                        {
                            Intrinsics.checkNotNullParameter(this, "imageCommentComponent");
                            this.a = new WeakReference<>(this);
                        }

                        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                        public final void onScrollStateChanged(RecyclerView recyclerView, int i) {
                            String strLIZ;
                            C1037960d0Z c1037960d0Z;
                            CommentItemViewState commentItemViewState;
                            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                            ImageCommentComponent imageCommentComponent = this.a.get();
                            if (imageCommentComponent == null) {
                                recyclerView.removeOnScrollListener(this);
                                return;
                            }
                            if (imageCommentComponent.LJJII()) {
                                ImageCommentComponent imageCommentComponent2 = this.a.get();
                                if (imageCommentComponent2 != null && (c1037960d0Z = (C1037960d0Z) imageCommentComponent2.LIZLLL) != null && (commentItemViewState = c1037960d0Z.LIZ) != null) {
                                    strLIZ = C1043910dAA.LIZ(commentItemViewState);
                                } else {
                                    strLIZ = null;
                                }
                                C1040620d4r.LJ(strLIZ, false);
                            }
                        }

                        @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                        public final void onScrolled(RecyclerView recyclerView, int i, int i2) {
                            String strLIZ;
                            C1037960d0Z c1037960d0Z;
                            CommentItemViewState commentItemViewState;
                            Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                            ImageCommentComponent imageCommentComponent = this.a.get();
                            if (imageCommentComponent == null) {
                                recyclerView.removeOnScrollListener(this);
                                return;
                            }
                            if (i == 0 && i2 == 0 && imageCommentComponent.LJJII()) {
                                ImageCommentComponent imageCommentComponent2 = this.a.get();
                                if (imageCommentComponent2 != null && (c1037960d0Z = (C1037960d0Z) imageCommentComponent2.LIZLLL) != null && (commentItemViewState = c1037960d0Z.LIZ) != null) {
                                    strLIZ = C1043910dAA.LIZ(commentItemViewState);
                                } else {
                                    strLIZ = null;
                                }
                                C1040620d4r.LJ(strLIZ, true);
                            }
                        }
                    });
                }
            } else if (recyclerViewLJFF != null) {
                recyclerViewLJFF.addOnScrollListener(new ASListenerS15S0100000_24(this, 4));
            }
            this.LJJIIJZLJL = false;
        }
        CommentItemViewState commentItemViewState = state.LIZ;
        if (commentItemViewState != null) {
            comment = commentItemViewState.getComment();
        } else {
            comment = null;
        }
        LJJIJ(comment);
        C1047160dFP c1047160dFP = C1047160dFP.LIZ;
        CommentItemViewState commentItemViewState2 = state.LIZ;
        if (commentItemViewState2 != null) {
            comment2 = commentItemViewState2.getComment();
        }
        if (c1047160dFP.isDuringPosting(comment2)) {
            LJJIIZ(false);
        } else {
            if (!LJJIFFI()) {
                return;
            }
            LJJIIZ(true);
        }
    }

    public final void LJJIJIIJI(CommentImageStruct commentImageStruct) {
        int uploadProgress;
        if (commentImageStruct != null) {
            uploadProgress = commentImageStruct.getUploadProgress();
            if (uploadProgress != -1) {
                if (uploadProgress == 100) {
                    TextView textView = this.LJIIJ;
                    if (textView != null) {
                        textView.setVisibility(8);
                    }
                    CircularProgressView circularProgressView = this.LJIIIZ;
                    if (circularProgressView != null) {
                        circularProgressView.setVisibility(8);
                    }
                    TextView textView2 = this.LJIIJJI;
                    if (textView2 != null) {
                        textView2.setVisibility(8);
                    }
                    View view = this.LJIIL;
                    if (view != null) {
                        view.setVisibility(8);
                        return;
                    }
                    return;
                }
            } else {
                TextView textView3 = this.LJIIJ;
                if (textView3 != null) {
                    textView3.setVisibility(0);
                }
                CircularProgressView circularProgressView2 = this.LJIIIZ;
                if (circularProgressView2 != null) {
                    circularProgressView2.setVisibility(0);
                }
                TextView textView4 = this.LJIIJJI;
                if (textView4 != null) {
                    textView4.setVisibility(0);
                }
                View view2 = this.LJIIL;
                if (view2 != null) {
                    view2.setVisibility(0);
                }
                TextView textView5 = this.LJIIJJI;
                if (textView5 != null) {
                    textView5.setText(R.string.__res_0x7f1109a6);
                }
                LJJIIZ(false);
                return;
            }
        } else {
            uploadProgress = 0;
        }
        TextView textView6 = this.LJIIJ;
        if (textView6 != null) {
            textView6.setVisibility(0);
        }
        CircularProgressView circularProgressView3 = this.LJIIIZ;
        if (circularProgressView3 != null) {
            circularProgressView3.setVisibility(0);
        }
        TextView textView7 = this.LJIIJJI;
        if (textView7 != null) {
            textView7.setVisibility(0);
        }
        View view3 = this.LJIIL;
        if (view3 != null) {
            view3.setVisibility(0);
        }
        TextView textView8 = this.LJIIJ;
        if (textView8 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(uploadProgress);
            sb.append('%');
            textView8.setText(StringBuilderCache.release(sb));
        }
        CircularProgressView circularProgressView4 = this.LJIIIZ;
        if (circularProgressView4 != null) {
            circularProgressView4.setProgress(uploadProgress);
        }
        TextView textView9 = this.LJIIJJI;
        if (textView9 != null) {
            textView9.setText(R.string.__res_0x7f1109a7);
        }
        LJJIIZ(false);
    }

    public final void LJJ(boolean z) {
        View view;
        TextView textView;
        View view2;
        C1039270d2g c1039270d2g;
        View view3;
        CommentItemViewState commentItemViewState;
        Comment comment;
        C1039270d2g c1039270d2g2;
        CommentItemViewState commentItemViewState2;
        Comment comment2;
        C1039270d2g c1039270d2g3;
        TextView textView2;
        CommentItemViewState commentItemViewState3;
        Comment comment3;
        C1039270d2g c1039270d2g4;
        View view4;
        CommentItemViewState commentItemViewState4;
        Comment comment4 = null;
        if (z) {
            if (CommentPublishImageCmtExperiment.LIZIZ()) {
                C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
                if (c1037960d0Z != null && (commentItemViewState4 = c1037960d0Z.LIZ) != null) {
                    comment3 = commentItemViewState4.getComment();
                } else {
                    comment3 = null;
                }
                if (C1044620dBJ.LJJJI(comment3) && (c1039270d2g4 = (C1039270d2g) LJIIIIZZ(C1039270d2g.class)) != null && c1039270d2g4.LJJI()) {
                    C1039270d2g c1039270d2g5 = (C1039270d2g) LJIIIIZZ(C1039270d2g.class);
                    if (c1039270d2g5 != null && (view4 = c1039270d2g5.LJII) != null) {
                        view4.setVisibility(0);
                        return;
                    }
                    return;
                }
            }
            if (CommentPublishImageCmtExperiment.LIZJ()) {
                C1037960d0Z c1037960d0Z2 = (C1037960d0Z) this.LIZLLL;
                if (c1037960d0Z2 != null && (commentItemViewState3 = c1037960d0Z2.LIZ) != null) {
                    comment2 = commentItemViewState3.getComment();
                } else {
                    comment2 = null;
                }
                if (C1044620dBJ.LJJJI(comment2) && (c1039270d2g3 = (C1039270d2g) LJIIIIZZ(C1039270d2g.class)) != null && c1039270d2g3.LJJI()) {
                    C1039290d2i c1039290d2i = (C1039290d2i) LJIIIIZZ(C1039290d2i.class);
                    if (c1039290d2i == null || (textView2 = c1039290d2i.LJII) == null) {
                        return;
                    }
                    textView2.setVisibility(0);
                    return;
                }
            }
            C1041510d6I c1041510d6I = this.LJJIJIIJI;
            if (c1041510d6I != null && c1041510d6I.LIZJ()) {
                C1037960d0Z c1037960d0Z3 = (C1037960d0Z) this.LIZLLL;
                if (c1037960d0Z3 != null && (commentItemViewState2 = c1037960d0Z3.LIZ) != null) {
                    comment = commentItemViewState2.getComment();
                } else {
                    comment = null;
                }
                if (C1044620dBJ.LJJJI(comment) && (c1039270d2g2 = (C1039270d2g) LJIIIIZZ(C1039270d2g.class)) != null && c1039270d2g2.LJJI()) {
                    View view5 = this.LJIIZILJ;
                    if (view5 == null) {
                        return;
                    }
                    view5.setVisibility(0);
                    return;
                }
            }
            if (!CommentPublishImageCmtExperiment.LIZLLL()) {
                return;
            }
            C1037960d0Z c1037960d0Z4 = (C1037960d0Z) this.LIZLLL;
            if (c1037960d0Z4 != null && (commentItemViewState = c1037960d0Z4.LIZ) != null) {
                comment4 = commentItemViewState.getComment();
            }
            if (!C1044620dBJ.LJJJI(comment4) || (c1039270d2g = (C1039270d2g) LJIIIIZZ(C1039270d2g.class)) == null || !c1039270d2g.LJJI() || (view3 = this.LJIJJ) == null) {
                return;
            }
            view3.setVisibility(0);
            return;
        }
        if (CommentPublishImageCmtExperiment.LIZIZ()) {
            C1039270d2g c1039270d2g6 = (C1039270d2g) LJIIIIZZ(C1039270d2g.class);
            if (c1039270d2g6 == null || (view2 = c1039270d2g6.LJII) == null) {
                return;
            }
            view2.setVisibility(8);
            return;
        }
        if (CommentPublishImageCmtExperiment.LIZJ()) {
            C1039290d2i c1039290d2i2 = (C1039290d2i) LJIIIIZZ(C1039290d2i.class);
            if (c1039290d2i2 == null || (textView = c1039290d2i2.LJII) == null) {
                return;
            }
            textView.setVisibility(8);
            return;
        }
        if (this.LJJIJIIJI != null && C1041510d6I.LIZ()) {
            View view6 = this.LJIIZILJ;
            if (view6 == null) {
                return;
            }
            view6.setVisibility(8);
            return;
        }
        if (!CommentPublishImageCmtExperiment.LIZLLL() || (view = this.LJIJJ) == null) {
            return;
        }
        view.setVisibility(8);
    }

    public final void LJJIII(CommentImageStruct commentImageStruct) {
        UrlModel mediumUrl;
        String strLIZ;
        String cid;
        GenericDraweeHierarchy hierarchy;
        DraweeController controller;
        CommentItemViewState commentItemViewState;
        String strLJJIIJ;
        GenericDraweeHierarchy hierarchy2;
        CommentItemViewState commentItemViewState2;
        Comment comment;
        CommentItemViewState commentItemViewState3;
        CommentItemViewState commentItemViewState4;
        GenericDraweeHierarchy hierarchy3;
        String strLIZ2 = null;
        if (commentImageStruct != null) {
            mediumUrl = commentImageStruct.getMediumUrl();
        } else {
            mediumUrl = null;
        }
        if (mediumUrl != null && mediumUrl.equals(this.LJJ)) {
            return;
        }
        this.LJJ = mediumUrl;
        ColorDrawable colorDrawable = new ColorDrawable();
        Context contextLJIIIZ = LJIIIZ();
        CommentColorMode commentColorModeLIZ = C1038390d1G.LIZ(this);
        if (commentColorModeLIZ == null) {
            commentColorModeLIZ = CommentColorMode.MODE_LIGHT;
        }
        colorDrawable.setColor(CommentColorUtil.LIZ(contextLJIIIZ, R.color.__res_0x7f06001d, commentColorModeLIZ));
        RemoteImageView remoteImageView = this.LJII;
        if (remoteImageView != null && (hierarchy3 = remoteImageView.getHierarchy()) != null) {
            hierarchy3.setPlaceholderImage(colorDrawable);
        }
        LJJIIJ(0.0f);
        ALambdaS855S0100000_24 aLambdaS855S0100000_24 = new ALambdaS855S0100000_24(this, 222);
        ALambdaS855S0100000_24 aLambdaS855S0100000_242 = new ALambdaS855S0100000_24(this, 221);
        C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z != null && (commentItemViewState4 = c1037960d0Z.LIZ) != null) {
            strLIZ = C1043910dAA.LIZ(commentItemViewState4);
        } else {
            strLIZ = null;
        }
        C1040550d4k c1040550d4k = new C1040550d4k(strLIZ, aLambdaS855S0100000_24, aLambdaS855S0100000_242);
        if (mediumUrl != null) {
            C1037960d0Z c1037960d0Z2 = (C1037960d0Z) this.LIZLLL;
            if (c1037960d0Z2 != null && (commentItemViewState3 = c1037960d0Z2.LIZ) != null) {
                commentItemViewState3.LJJI(0);
            }
            C1037960d0Z c1037960d0Z3 = (C1037960d0Z) this.LIZLLL;
            if (c1037960d0Z3 != null && (commentItemViewState2 = c1037960d0Z3.LIZ) != null && (comment = commentItemViewState2.getComment()) != null) {
                cid = comment.getCid();
            } else {
                cid = null;
            }
            if (C1053420dPV.LIZ(cid)) {
                RemoteImageView remoteImageView2 = this.LJII;
                if (remoteImageView2 != null && (hierarchy2 = remoteImageView2.getHierarchy()) != null) {
                    hierarchy2.setFadeDuration(0);
                }
            } else {
                RemoteImageView remoteImageView3 = this.LJII;
                if (remoteImageView3 != null && (hierarchy = remoteImageView3.getHierarchy()) != null) {
                    hierarchy.setFadeDuration(300);
                }
            }
            if (AnonymousClass0178.LIZ()) {
                VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
                if (vHSharedDataComponentLIZIZ != null) {
                    strLJJIIJ = vHSharedDataComponentLIZIZ.LJJIIJ();
                } else {
                    strLJJIIJ = null;
                }
                if (StringsKt__StringsJVMKt.equals$default(strLJJIIJ, "offline_mode", false, 2, null)) {
                    RemoteImageView remoteImageView4 = this.LJII;
                    if (remoteImageView4 != null) {
                        remoteImageView4.setImageResource(R.drawable.__res_0x7f080806);
                    }
                    LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(mediumUrl));
                    lightenImageRequestBuilderLoad.LJJIJ = CacheChoice.CUSTOM;
                    lightenImageRequestBuilderLoad.LJJJJI = "offline_comment_image";
                    lightenImageRequestBuilderLoad.loadBitmap(new ImageLoadListener() { // from class: X.0d4i
                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCanceled() {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onProgress(float f) {
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onCompleted(Bitmap bitmap) {
                            RemoteImageView remoteImageView5;
                            C1275970jCS.LIZ(bitmap);
                            if (bitmap != null && (remoteImageView5 = this.a.LJII) != null) {
                                remoteImageView5.setImageBitmap(bitmap);
                            }
                            this.a.LJJIIZI();
                        }

                        @Override // com.bytedance.lighten.core.listener.ImageLoadListener
                        public final void onFailed(Throwable th) {
                            CommentItemViewState commentItemViewState5;
                            ImageCommentComponent imageCommentComponent = this.a;
                            C1037960d0Z c1037960d0Z4 = (C1037960d0Z) imageCommentComponent.LIZLLL;
                            if (c1037960d0Z4 != null && (commentItemViewState5 = c1037960d0Z4.LIZ) != null) {
                                commentItemViewState5.LJJI(-1);
                            }
                            View view = imageCommentComponent.LJIILIIL;
                            if (view != null) {
                                ViewExtensionsKt.LJIIIIZZ(view);
                            }
                        }
                    });
                    return;
                }
            }
            ImageRequest[] imageRequestArrLIZLLL = C1053410dPU.LIZLLL(mediumUrl, new ALambdaS908S0100000_24(this, 146));
            if (imageRequestArrLIZLLL == null || imageRequestArrLIZLLL.length == 0) {
                return;
            }
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            RemoteImageView remoteImageView5 = this.LJII;
            if (remoteImageView5 != null) {
                controller = remoteImageView5.getController();
            } else {
                controller = null;
            }
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(controller);
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(c1040550d4k);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
            C1037960d0Z c1037960d0Z4 = (C1037960d0Z) this.LIZLLL;
            if (c1037960d0Z4 != null && (commentItemViewState = c1037960d0Z4.LIZ) != null) {
                strLIZ2 = C1043910dAA.LIZ(commentItemViewState);
            }
            pipelineDraweeControllerBuilder.setImageOriginListener(new C1040540d4j(strLIZ2));
            pipelineDraweeControllerBuilder.setCallerContext((Object) "comment_list_image");
            pipelineDraweeControllerBuilder.setAutoPlayAnimations(true);
            pipelineDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArrLIZLLL);
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilder.build();
            Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
            RemoteImageView remoteImageView6 = this.LJII;
            if (remoteImageView6 == null) {
                return;
            }
            remoteImageView6.setController(abstractDraweeControllerBuild);
        }
    }

    public final void LJJIJ(Comment comment) throws InterruptedException {
        View viewLIZJ;
        FoldableViewComponent foldableViewComponent;
        C1037960d0Z c1037960d0Z;
        CommentItemViewState commentItemViewState;
        Comment comment2;
        List<CommentImageStruct> imageList;
        UrlModel mediumUrl;
        String cid;
        Integer width;
        Integer height;
        CommentImageStruct commentImageStruct;
        View viewLIZJ2;
        FoldableViewComponent foldableViewComponent2;
        List<CommentImageStruct> imageList2;
        List<CommentImageStruct> imageList3;
        CommentImageStruct commentImageStruct2;
        List<CommentImageStruct> imageList4;
        View viewLIZJ3;
        FoldableViewComponent foldableViewComponent3;
        List<CommentImageStruct> imageList5;
        UrlModel mediumUrl2;
        String cid2;
        Integer width2;
        Integer height2;
        List<CommentImageStruct> imageList6;
        CommentImageStruct commentImageStruct3;
        CommentRoot<?> commentRootLJJIII = null;
        if (CommentListQualityOptExp.LIZ()) {
            if (comment != null && (imageList5 = comment.getImageList()) != null && imageList5.size() == 1) {
                if (comment != null && (imageList6 = comment.getImageList()) != null && (commentImageStruct3 = (CommentImageStruct) CollectionsKt___CollectionsKt.getOrNull(imageList6, 0)) != null) {
                    mediumUrl2 = commentImageStruct3.getMediumUrl();
                } else {
                    mediumUrl2 = null;
                }
                if (comment != null) {
                    cid2 = comment.getCid();
                } else {
                    cid2 = null;
                }
                if (mediumUrl2 != null) {
                    width2 = mediumUrl2.getWidth();
                    height2 = mediumUrl2.getHeight();
                } else {
                    width2 = null;
                    height2 = null;
                }
                C1040620d4r.LIZIZ(width2, height2, LJJI(), cid2);
                ALambdaS549S0200000_24 aLambdaS549S0200000_24 = new ALambdaS549S0200000_24(this, comment, 15);
                ViewStubDelegate<ConstraintLayout> viewStubDelegate = this.LJIILLIIL;
                if (viewStubDelegate != null && viewStubDelegate.LIZ()) {
                    aLambdaS549S0200000_24.invoke();
                } else {
                    ViewStubDelegate<ConstraintLayout> viewStubDelegate2 = this.LJIILLIIL;
                    if (viewStubDelegate2 != null) {
                        viewStubDelegate2.LJ(aLambdaS549S0200000_24);
                    }
                }
            } else {
                ViewStubDelegate<ConstraintLayout> viewStubDelegate3 = this.LJIILLIIL;
                if (viewStubDelegate3 != null && viewStubDelegate3.LIZ()) {
                    ViewStubDelegate<ConstraintLayout> viewStubDelegate4 = this.LJIILLIIL;
                    if (viewStubDelegate4 != null) {
                        viewStubDelegate4.LJII(8);
                    }
                    ViewStubDelegate<ConstraintLayout> viewStubDelegate5 = this.LJIILLIIL;
                    if (viewStubDelegate5 != null && (viewLIZJ3 = viewStubDelegate5.LIZJ()) != null && (foldableViewComponent3 = (FoldableViewComponent) LJIIIIZZ(FoldableViewComponent.class)) != null) {
                        foldableViewComponent3.LJJIIZ(viewLIZJ3);
                    }
                }
            }
            Context contextLJIIIZ = LJIIIZ();
            VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
            if (vHSharedDataComponentLIZIZ != null) {
                commentRootLJJIII = vHSharedDataComponentLIZIZ.LJJIII();
            }
            this.LJJIJIIJI = new C1041510d6I(contextLJIIIZ, comment, commentRootLJJIII, false);
            return;
        }
        if ((comment != null && (imageList4 = comment.getImageList()) != null && imageList4.size() == 1) || (C1037030cz4.LIZIZ() && (c1037960d0Z = (C1037960d0Z) this.LIZLLL) != null && (commentItemViewState = c1037960d0Z.LIZ) != null && (comment2 = commentItemViewState.getComment()) != null && (imageList = comment2.getImageList()) != null && imageList.size() > 1)) {
            if (comment != null && (imageList3 = comment.getImageList()) != null && (commentImageStruct2 = (CommentImageStruct) CollectionsKt___CollectionsKt.getOrNull(imageList3, 0)) != null) {
                mediumUrl = commentImageStruct2.getMediumUrl();
            } else {
                mediumUrl = null;
            }
            if (comment != null) {
                cid = comment.getCid();
            } else {
                cid = null;
            }
            if (mediumUrl != null) {
                width = mediumUrl.getWidth();
                height = mediumUrl.getHeight();
            } else {
                width = null;
                height = null;
            }
            C1040620d4r.LIZIZ(width, height, LJJI(), cid);
            ViewStubDelegate<ConstraintLayout> viewStubDelegate6 = this.LJIILLIIL;
            if (viewStubDelegate6 != null) {
                viewStubDelegate6.LJII(0);
            }
            if (comment != null && (imageList2 = comment.getImageList()) != null) {
                commentImageStruct = (CommentImageStruct) CollectionsKt___CollectionsKt.getOrNull(imageList2, 0);
            } else {
                commentImageStruct = null;
            }
            LJJIIJZLJL(comment, commentImageStruct);
            ViewStubDelegate<ConstraintLayout> viewStubDelegate7 = this.LJIILLIIL;
            if (viewStubDelegate7 != null && (viewLIZJ2 = viewStubDelegate7.LIZJ()) != null && (foldableViewComponent2 = (FoldableViewComponent) LJIIIIZZ(FoldableViewComponent.class)) != null) {
                foldableViewComponent2.LJJ(viewLIZJ2);
            }
            if (CommentListQualityOptExp.LIZJ() || CommentImageComponentLiveOpt.LIZ()) {
                LJJIJIL(comment);
                LJJIJIIJIL(comment);
            }
        } else {
            ViewStubDelegate<ConstraintLayout> viewStubDelegate8 = this.LJIILLIIL;
            if (viewStubDelegate8 != null && viewStubDelegate8.LIZJ) {
                viewStubDelegate8.LJII(8);
                ViewStubDelegate<ConstraintLayout> viewStubDelegate9 = this.LJIILLIIL;
                if (viewStubDelegate9 != null && (viewLIZJ = viewStubDelegate9.LIZJ()) != null && (foldableViewComponent = (FoldableViewComponent) LJIIIIZZ(FoldableViewComponent.class)) != null) {
                    foldableViewComponent.LJJIIZ(viewLIZJ);
                }
            }
        }
        if (!CommentListQualityOptExp.LIZJ() && !CommentImageComponentLiveOpt.LIZ()) {
            LJJIJIL(comment);
            LJJIJIIJIL(comment);
        }
        Context contextLJIIIZ2 = LJIIIZ();
        VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ2 != null) {
            commentRootLJJIII = vHSharedDataComponentLIZIZ2.LJJIII();
        }
        this.LJJIJIIJI = new C1041510d6I(contextLJIIIZ2, comment, commentRootLJJIII, false);
    }

    public final void LJJIIZ(boolean z) {
        View view;
        View view2;
        boolean z2;
        Comment comment;
        C1039270d2g c1039270d2g;
        View viewLIZLLL;
        ImageView imageView;
        CommentItemViewState commentItemViewState;
        Comment comment2;
        C1039270d2g c1039270d2g2;
        View viewLIZLLL2;
        ImageView imageView2;
        DmtTextView dmtTextView;
        String strLJJIIJ;
        String strLJJIIJZLJL;
        String strLIZ;
        Comment comment3;
        CommentItemViewState commentItemViewState2;
        Comment comment4;
        CommentItemViewState commentItemViewState3;
        CommentItemViewState commentItemViewState4;
        CommentItemViewState commentItemViewState5;
        if (CommentPublishImageCmtExperiment.LIZLLL()) {
            View view3 = this.LJIJJ;
            if (view3 != null) {
                view3.setVisibility(8);
            }
        } else if (this.LJJIJIIJI != null && C1041510d6I.LIZ() && (view = this.LJIIZILJ) != null) {
            view.setVisibility(8);
        }
        if (z) {
            C1041510d6I c1041510d6I = this.LJJIJIIJI;
            if (c1041510d6I != null && c1041510d6I.LIZJ()) {
                z2 = true;
            } else {
                z2 = false;
            }
            DmtTextView dmtTextView2 = null;
            numValueOf = null;
            numValueOf = null;
            Integer numValueOf = null;
            if (z2) {
                C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
                if (c1037960d0Z != null && (commentItemViewState5 = c1037960d0Z.LIZ) != null) {
                    comment2 = commentItemViewState5.getComment();
                } else {
                    comment2 = null;
                }
                if (C1044620dBJ.LJJJI(comment2) && (c1039270d2g2 = (C1039270d2g) LJIIIIZZ(C1039270d2g.class)) != null && c1039270d2g2.LJJI()) {
                    ViewStubDelegate<ConstraintLayout> viewStubDelegate = this.LJIILLIIL;
                    if (viewStubDelegate != null) {
                        viewLIZLLL2 = viewStubDelegate.LIZLLL(R.id.lhe);
                    } else {
                        viewLIZLLL2 = null;
                    }
                    this.LJIIZILJ = viewLIZLLL2;
                    ViewStubDelegate<ConstraintLayout> viewStubDelegate2 = this.LJIILLIIL;
                    if (viewStubDelegate2 != null) {
                        imageView2 = (ImageView) viewStubDelegate2.LIZLLL(R.id.u5_);
                    } else {
                        imageView2 = null;
                    }
                    this.LJIJ = imageView2;
                    ViewStubDelegate<ConstraintLayout> viewStubDelegate3 = this.LJIILLIIL;
                    if (viewStubDelegate3 != null) {
                        dmtTextView = (DmtTextView) viewStubDelegate3.LIZLLL(R.id.u5__res_0x7f0a8a95);
                    } else {
                        dmtTextView = null;
                    }
                    this.LJIJI = dmtTextView;
                    View view4 = this.LJIIZILJ;
                    if (view4 != null) {
                        view4.setVisibility(0);
                    }
                    ImageView imageView3 = this.LJIJ;
                    if (imageView3 != null) {
                        imageView3.setVisibility(0);
                    }
                    DmtTextView dmtTextView3 = this.LJIJI;
                    if (dmtTextView3 != null) {
                        dmtTextView3.setVisibility(0);
                    }
                    String curUserId = AccountProxyService.userService().getCurUserId();
                    VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this);
                    if (vHSharedDataComponentLIZIZ != null) {
                        strLJJIIJ = vHSharedDataComponentLIZIZ.LJJIIJ();
                    } else {
                        strLJJIIJ = null;
                    }
                    VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this);
                    if (vHSharedDataComponentLIZIZ2 != null) {
                        strLJJIIJZLJL = vHSharedDataComponentLIZIZ2.LJJIIJZLJL();
                    } else {
                        strLJJIIJZLJL = null;
                    }
                    C1037960d0Z c1037960d0Z2 = (C1037960d0Z) this.LIZLLL;
                    if (c1037960d0Z2 != null && (commentItemViewState4 = c1037960d0Z2.LIZ) != null) {
                        strLIZ = C1043910dAA.LIZ(commentItemViewState4);
                    } else {
                        strLIZ = null;
                    }
                    C1037960d0Z c1037960d0Z3 = (C1037960d0Z) this.LIZLLL;
                    if (c1037960d0Z3 != null && (commentItemViewState3 = c1037960d0Z3.LIZ) != null) {
                        comment3 = commentItemViewState3.getComment();
                    } else {
                        comment3 = null;
                    }
                    String strLJIIJ = C1044620dBJ.LJIIJ(comment3);
                    C1037960d0Z c1037960d0Z4 = (C1037960d0Z) this.LIZLLL;
                    if (c1037960d0Z4 != null && (commentItemViewState2 = c1037960d0Z4.LIZ) != null && (comment4 = commentItemViewState2.getComment()) != null) {
                        numValueOf = Integer.valueOf(C1044620dBJ.LJII(comment4));
                    }
                    C1054250dQq.LIZIZ(numValueOf, curUserId, strLJJIIJ, strLJJIIJZLJL, strLIZ, strLJIIJ);
                    View view5 = this.LJIIZILJ;
                    if (view5 != null) {
                        C1317904z0 c1317904z0LIZ = C1317804yz.LIZ(view5);
                        c1317904z0LIZ.LIZ(R.color.__res_0x7f061793);
                        float f = Constants.LJ;
                        c1317904z0LIZ.LIZIZ(0.0f, 0.0f, f, f);
                        c1317904z0LIZ.LIZJ();
                    }
                    ImageView imageView4 = this.LJIJ;
                    if (imageView4 != null) {
                        imageView4.setImageDrawable(CommentColorUtil.LIZJ(R.drawable.__res_0x7f082af1, R.color.ConstTextInverse, LJIIIZ()));
                    }
                    View view6 = this.LJIIZILJ;
                    if (view6 != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view6, new ACListenerS26S0200000_13(view6, this, 10));
                        return;
                    }
                    return;
                }
            }
            if (!CommentPublishImageCmtExperiment.LIZLLL()) {
                return;
            }
            C1037960d0Z c1037960d0Z5 = (C1037960d0Z) this.LIZLLL;
            if (c1037960d0Z5 != null && (commentItemViewState = c1037960d0Z5.LIZ) != null) {
                comment = commentItemViewState.getComment();
            } else {
                comment = null;
            }
            if (!C1044620dBJ.LJJJI(comment) || (c1039270d2g = (C1039270d2g) LJIIIIZZ(C1039270d2g.class)) == null || !c1039270d2g.LJJI()) {
                return;
            }
            ViewStubDelegate<ConstraintLayout> viewStubDelegate4 = this.LJIILLIIL;
            if (viewStubDelegate4 != null) {
                viewLIZLLL = viewStubDelegate4.LIZLLL(R.id.lhg);
            } else {
                viewLIZLLL = null;
            }
            this.LJIJJ = viewLIZLLL;
            ViewStubDelegate<ConstraintLayout> viewStubDelegate5 = this.LJIILLIIL;
            if (viewStubDelegate5 != null) {
                imageView = (ImageView) viewStubDelegate5.LIZLLL(R.id.u6q);
            } else {
                imageView = null;
            }
            this.LJIJJLI = imageView;
            ViewStubDelegate<ConstraintLayout> viewStubDelegate6 = this.LJIILLIIL;
            if (viewStubDelegate6 != null) {
                dmtTextView2 = (DmtTextView) viewStubDelegate6.LIZLLL(R.id.u6r);
            }
            this.LJIL = dmtTextView2;
            View view7 = this.LJIJJ;
            if (view7 != null) {
                view7.setVisibility(0);
            }
            ImageView imageView5 = this.LJIJJLI;
            if (imageView5 != null) {
                imageView5.setVisibility(0);
            }
            DmtTextView dmtTextView4 = this.LJIL;
            if (dmtTextView4 != null) {
                dmtTextView4.setVisibility(0);
            }
            ImageView imageView6 = this.LJIJJLI;
            if (imageView6 != null) {
                imageView6.setImageDrawable(CommentColorUtil.LIZJ(R.drawable.__res_0x7f082bb0, R.color.__res_0x7f060095, LJIIIZ()));
            }
            View view8 = this.LJIJJ;
            if (view8 == null) {
                return;
            }
            C1317904z0 c1317904z0LIZ2 = C1317804yz.LIZ(view8);
            c1317904z0LIZ2.LIZJ.setCornerRadius(UnitUtils.dp2px(16.0d));
            c1317904z0LIZ2.LIZ(R.color.__res_0x7f06103a);
            c1317904z0LIZ2.LIZJ();
            return;
        }
        if (this.LJJIJIIJI != null && C1041510d6I.LIZ()) {
            View view9 = this.LJIIZILJ;
            if (view9 == null) {
                return;
            }
            view9.setVisibility(8);
            return;
        }
        if (!CommentPublishImageCmtExperiment.LIZLLL() || (view2 = this.LJIJJ) == null) {
            return;
        }
        view2.setVisibility(8);
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        this.LJIILLIIL = C1037840d0N.LIZ(R.id.lif, itemView, CommentListQualityOptExp.LIZ());
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01af  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x01d2 A[PHI: r1
      0x01d2: PHI (r1v1 java.lang.Integer) = (r1v0 java.lang.Integer), (r1v24 java.lang.Integer) binds: [B:127:0x01ce, B:10:0x001d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002b  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0145  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJZLJL(com.ss.android.ugc.aweme.comment.model.Comment r7, com.ss.android.ugc.aweme.comment.model.CommentImageStruct r8) {
        /*
            Method dump skipped, instructions count: 472
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.adapter.vh.components.ImageCommentComponent.LJJIIJZLJL(com.ss.android.ugc.aweme.comment.model.Comment, com.ss.android.ugc.aweme.comment.model.CommentImageStruct):void");
    }
}
