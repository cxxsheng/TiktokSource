package com.ss.android.ugc.aweme.comment.adapter.vh.components;

import X.AbstractC1037950d0Y;
import X.C0O3W;
import X.C1037840d0N;
import X.C1037960d0Z;
import X.C1038390d1G;
import X.C1039430d2w;
import X.C1039670d3K;
import X.C1039820d3Z;
import X.C1041840d6p;
import X.C1041850d6q;
import X.C1053330dPM;
import X.C1053420dPV;
import X.C1068710doA;
import X.C1883590z0U;
import X.C644350P9a;
import X.InterfaceC1744070vNS;
import X.InterfaceC961310b0w;
import Y.ACListenerS61S0100000_24;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.ColorDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.facebook.drawee.view.DraweeView;
import com.facebook.imagepipeline.common.ImageDecodeOptionsBuilder;
import com.facebook.imagepipeline.listener.BaseRequestListener;
import com.facebook.imagepipeline.request.ImageRequest;
import com.facebook.imagepipeline.request.ImageRequestBuilder;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.comment.Constants;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.EmojiComponent;
import com.ss.android.ugc.aweme.comment.adapter.vh.components.VHSharedDataComponent;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.experiment.CommentListQualityOptExp;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentItemViewState;
import com.ss.android.ugc.aweme.comment.root.CommentRoot;
import com.ss.android.ugc.aweme.comment.statistics.CommentMobParameters;
import com.ss.android.ugc.aweme.comment.ui.ViewStubDelegate;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.comment.viewmodel.CommentOrientationViewModel;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.utils.LoadParams;
import com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.UtilsKt;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.jvm.internal.ALambdaS298S0300000_24;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes18.dex */
public final class EmojiComponent extends AbstractC1037950d0Y {
    public ViewStubDelegate<RemoteImageView> LJII;
    public boolean LJIIIIZZ;
    public C1053330dPM LJIIIZ;
    public final int LJIIJ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 100, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public UrlModel LJIIJJI;

    public final void LJJII() {
        GenericDraweeHierarchy genericDraweeHierarchy;
        GenericDraweeHierarchy genericDraweeHierarchy2;
        RoundingParams roundingParams;
        DraweeView draweeView;
        GenericDraweeHierarchy genericDraweeHierarchy3;
        ViewStubDelegate<RemoteImageView> viewStubDelegate = this.LJII;
        if (viewStubDelegate == null) {
            return;
        }
        DraweeView draweeView2 = (DraweeView) viewStubDelegate.LIZJ();
        if (draweeView2 != null && (genericDraweeHierarchy2 = (GenericDraweeHierarchy) draweeView2.getHierarchy()) != null && (roundingParams = genericDraweeHierarchy2.getRoundingParams()) != null) {
            if (C1038390d1G.LJ(this)) {
                roundingParams.setOverlayColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIIIZ(), R.color.BGPrimary));
                roundingParams.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIIIZ(), R.color.__res_0x7f0600f2));
            } else if (C1038390d1G.LIZLLL(this)) {
                roundingParams.setOverlayColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIIIZ(), R.color.TextReverse));
                roundingParams.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIIIZ(), R.color.__res_0x7f06009d));
            } else {
                roundingParams.setOverlayColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(LJIIIZ(), R.color.ConstTextInverse));
            }
            ViewStubDelegate<RemoteImageView> viewStubDelegate2 = this.LJII;
            if (viewStubDelegate2 != null && (draweeView = (DraweeView) viewStubDelegate2.LIZJ()) != null && (genericDraweeHierarchy3 = (GenericDraweeHierarchy) draweeView.getHierarchy()) != null) {
                genericDraweeHierarchy3.setRoundingParams(roundingParams);
            }
        }
        ColorDrawable colorDrawable = new ColorDrawable();
        Context contextLJIIIZ = LJIIIZ();
        CommentColorMode commentColorModeLIZ = C1038390d1G.LIZ(this);
        if (commentColorModeLIZ == null) {
            commentColorModeLIZ = CommentColorMode.MODE_LIGHT;
        }
        colorDrawable.setColor(CommentColorUtil.LIZ(contextLJIIIZ, R.color.__res_0x7f06001d, commentColorModeLIZ));
        if (draweeView2 != null && (genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView2.getHierarchy()) != null) {
            genericDraweeHierarchy.setPlaceholderImage(colorDrawable);
        }
        LJJIFFI(0.0f);
    }

    public final void LJJIFFI(float f) {
        DraweeView draweeView;
        GenericDraweeHierarchy genericDraweeHierarchy;
        RoundingParams roundingParams;
        ViewStubDelegate<RemoteImageView> viewStubDelegate = this.LJII;
        if (viewStubDelegate != null && (draweeView = (DraweeView) viewStubDelegate.LIZJ()) != null && (genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy()) != null && (roundingParams = genericDraweeHierarchy.getRoundingParams()) != null) {
            roundingParams.setBorderWidth(f);
            GenericDraweeHierarchy genericDraweeHierarchy2 = (GenericDraweeHierarchy) draweeView.getHierarchy();
            if (genericDraweeHierarchy2 != null) {
                genericDraweeHierarchy2.setRoundingParams(roundingParams);
            }
        }
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILL(InterfaceC961310b0w interfaceC961310b0w) throws InterruptedException {
        C1037960d0Z state = (C1037960d0Z) interfaceC961310b0w;
        Intrinsics.checkNotNullParameter(state, "state");
        CommentItemViewState commentItemViewState = state.LIZ;
        Comment comment = null;
        if (commentItemViewState != null) {
            comment = commentItemViewState.getComment();
        }
        ViewStubDelegate<RemoteImageView> viewStubDelegate = this.LJII;
        if (viewStubDelegate != null) {
            if (CommentListQualityOptExp.LIZ()) {
                if (comment != null && comment.getEmoji() != null) {
                    ALambdaS298S0300000_24 aLambdaS298S0300000_24 = new ALambdaS298S0300000_24(this, (EmojiComponent) comment, (Comment) viewStubDelegate, (ViewStubDelegate<RemoteImageView>) 6);
                    if (viewStubDelegate.LIZ()) {
                        aLambdaS298S0300000_24.invoke();
                        return;
                    } else {
                        viewStubDelegate.LJ(aLambdaS298S0300000_24);
                        return;
                    }
                }
                if (!viewStubDelegate.LIZ()) {
                    return;
                }
                viewStubDelegate.LJII(8);
                FoldableViewComponent foldableViewComponent = (FoldableViewComponent) LJIIIIZZ(FoldableViewComponent.class);
                if (foldableViewComponent == null) {
                    return;
                }
                foldableViewComponent.LJJIIZ(viewStubDelegate.LIZJ());
                return;
            }
            if (comment != null && comment.getEmoji() != null) {
                if (!viewStubDelegate.LIZJ) {
                    viewStubDelegate.LJFF(new ACListenerS61S0100000_24(this, 32));
                    viewStubDelegate.LJI(new View.OnLongClickListener() { // from class: X.051x
                        @Override // android.view.View.OnLongClickListener
                        public final boolean onLongClick(View view) {
                            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                                return LIZ(this, view);
                            }
                            OperateMonitor.onLongClick(view, ViewOnLongClickListenerC13290051x.class.getName());
                            return LIZ(this, view);
                        }

                        public static boolean LIZ(ViewOnLongClickListenerC13290051x viewOnLongClickListenerC13290051x, View view) {
                            String simpleName;
                            try {
                                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                                    String strLIZ = v2.LIZ();
                                    StringBuilder sb = new StringBuilder();
                                    sb.append(System.currentTimeMillis());
                                    sb.append(",3,");
                                    sb.append(viewOnLongClickListenerC13290051x.toString());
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
                                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ada.vh.com7.EmojiComponent$defaultUpdateGifEmoji$2", "com_ss_android_ugc_aweme_comment_adapter_vh_components_EmojiComponent$defaultUpdateGifEmoji$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            viewOnLongClickListenerC13290051x.a.LJJI(view);
                            if (Boolean.TRUE != null) {
                                return true;
                            }
                            throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                        }
                    });
                    LJJII();
                }
                viewStubDelegate.LJII(0);
                Emoji emoji = comment.getEmoji();
                Intrinsics.checkNotNull(emoji);
                LJJIII(emoji);
                ViewGroup.LayoutParams layoutParams = viewStubDelegate.LIZJ().getLayoutParams();
                if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                    ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = Constants.LJI;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewStubDelegate.LIZJ(), layoutParams);
                }
                FoldableViewComponent foldableViewComponent2 = (FoldableViewComponent) LJIIIIZZ(FoldableViewComponent.class);
                if (foldableViewComponent2 == null) {
                    return;
                }
                foldableViewComponent2.LJJ(viewStubDelegate.LIZJ());
                return;
            }
            if (!viewStubDelegate.LIZJ) {
                return;
            }
            viewStubDelegate.LJII(8);
            FoldableViewComponent foldableViewComponent3 = (FoldableViewComponent) LJIIIIZZ(FoldableViewComponent.class);
            if (foldableViewComponent3 == null) {
                return;
            }
            foldableViewComponent3.LJJIIZ(viewStubDelegate.LIZJ());
        }
    }

    public final void LJJI(View view) {
        C644350P9a c644350P9a;
        CommentRoot<?> commentRootLJJIII;
        Comment comment;
        CommentItemViewState commentItemViewState;
        CommentItemViewState commentItemViewState2;
        Comment comment2;
        C644350P9a c644350P9a2;
        CommentItemViewState commentItemViewState3;
        VHSharedDataComponent vHSharedDataComponentLIZIZ;
        CommentOrientationViewModel commentOrientationViewModel;
        VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ2 != null) {
            c644350P9a = vHSharedDataComponentLIZIZ2.LJIIIIZZ;
        } else {
            c644350P9a = null;
        }
        C1039670d3K.LIZ(c644350P9a);
        C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z != null && (commentItemViewState2 = c1037960d0Z.LIZ) != null && commentItemViewState2.getComment() != null && !this.LJIIIIZZ && view != null) {
            if (C1039430d2w.LIZ && (vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(this)) != null && (commentOrientationViewModel = vHSharedDataComponentLIZIZ.LJIIJJI) != null && commentOrientationViewModel.dl1()) {
                C1039820d3Z c1039820d3Z = (C1039820d3Z) LJIIIIZZ(C1039820d3Z.class);
                if (c1039820d3Z != null) {
                    c1039820d3Z.LJJI(0);
                }
            } else {
                C1037960d0Z c1037960d0Z2 = (C1037960d0Z) this.LIZLLL;
                if (c1037960d0Z2 != null && (commentItemViewState3 = c1037960d0Z2.LIZ) != null) {
                    comment2 = commentItemViewState3.getComment();
                } else {
                    comment2 = null;
                }
                Intrinsics.checkNotNull(comment2);
                VHSharedDataComponent vHSharedDataComponentLIZIZ3 = C1038390d1G.LIZIZ(this);
                if (vHSharedDataComponentLIZIZ3 != null) {
                    c644350P9a2 = vHSharedDataComponentLIZIZ3.LJIIIIZZ;
                } else {
                    c644350P9a2 = null;
                }
                C1068710doA.LIZJ(view, c644350P9a2, comment2);
            }
        }
        String str = "cell_sticker_longpress";
        String strLIZ = C0O3W.LIZ(LJIIL());
        VHSharedDataComponent vHSharedDataComponentLIZIZ4 = C1038390d1G.LIZIZ(this);
        if (vHSharedDataComponentLIZIZ4 != null) {
            commentRootLJJIII = vHSharedDataComponentLIZIZ4.LJJIII();
        } else {
            commentRootLJJIII = null;
        }
        C1037960d0Z c1037960d0Z3 = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z3 != null && (commentItemViewState = c1037960d0Z3.LIZ) != null) {
            comment = commentItemViewState.getComment();
        } else {
            comment = null;
        }
        C1041840d6p.LIZ(new C1041850d6q(str, strLIZ, commentRootLJJIII, comment, false, 112), null);
    }

    /* JADX WARN: Type inference failed for: r0v27, types: [X.0dPM] */
    public final void LJJIII(Emoji emoji) {
        DraweeView draweeView;
        GenericDraweeHierarchy genericDraweeHierarchy;
        DraweeView draweeView2;
        GenericDraweeHierarchy genericDraweeHierarchy2;
        CommentItemViewState commentItemViewState;
        Comment comment;
        View viewLIZJ;
        ViewGroup.LayoutParams layoutParams;
        Intrinsics.checkNotNullParameter(emoji, "emoji");
        if (this.LJII == null) {
            return;
        }
        UrlModel animateUrl = emoji.getAnimateUrl();
        ViewStubDelegate<RemoteImageView> viewStubDelegate = this.LJII;
        String cid = null;
        if (viewStubDelegate != null && (viewLIZJ = viewStubDelegate.LIZJ()) != null && (layoutParams = viewLIZJ.getLayoutParams()) != null) {
            layoutParams.height = this.LJIIJ;
            layoutParams.width = this.LJIIJ;
        }
        if (this.LJIIIZ == null) {
            this.LJIIIZ = new InterfaceC1744070vNS() { // from class: X.0dPM
                @Override // X.InterfaceC1744070vNS
                public final void R1() {
                    GenericDraweeHierarchy genericDraweeHierarchy3;
                    EmojiComponent emojiComponent = this.a;
                    ViewStubDelegate<RemoteImageView> viewStubDelegate2 = emojiComponent.LJII;
                    if (viewStubDelegate2 != null) {
                        DraweeView draweeView3 = (DraweeView) viewStubDelegate2.LIZJ();
                        if (draweeView3 != null && (genericDraweeHierarchy3 = (GenericDraweeHierarchy) draweeView3.getHierarchy()) != null) {
                            genericDraweeHierarchy3.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_CROP);
                        }
                        if (emojiComponent.LJIIIIZZ) {
                            emojiComponent.LJIIIIZZ = false;
                        }
                    }
                }

                @Override // X.InterfaceC1744070vNS
                public final void onSuccess() {
                    String strLJJIIJ;
                    String strLJJIIJZLJL;
                    String strLJJIFFI;
                    CommentItemViewState commentItemViewState2;
                    EmojiComponent emojiComponent = this.a;
                    emojiComponent.LJIIIIZZ = false;
                    C1053310dPK c1053310dPK = new C1053310dPK();
                    VHSharedDataComponent vHSharedDataComponentLIZIZ = C1038390d1G.LIZIZ(emojiComponent);
                    String strLIZ = null;
                    if (vHSharedDataComponentLIZIZ != null) {
                        strLJJIIJ = vHSharedDataComponentLIZIZ.LJJIIJ();
                    } else {
                        strLJJIIJ = null;
                    }
                    c1053310dPK.LIZIZ = strLJJIIJ;
                    VHSharedDataComponent vHSharedDataComponentLIZIZ2 = C1038390d1G.LIZIZ(emojiComponent);
                    if (vHSharedDataComponentLIZIZ2 != null) {
                        strLJJIIJZLJL = vHSharedDataComponentLIZIZ2.LJJIIJZLJL();
                    } else {
                        strLJJIIJZLJL = null;
                    }
                    c1053310dPK.LIZJ = strLJJIIJZLJL;
                    VHSharedDataComponent vHSharedDataComponentLIZIZ3 = C1038390d1G.LIZIZ(emojiComponent);
                    if (vHSharedDataComponentLIZIZ3 != null) {
                        strLJJIFFI = vHSharedDataComponentLIZIZ3.LJJIFFI();
                    } else {
                        strLJJIFFI = null;
                    }
                    c1053310dPK.LIZLLL = strLJJIFFI;
                    C1037960d0Z c1037960d0Z = (C1037960d0Z) emojiComponent.LIZLLL;
                    if (c1037960d0Z != null && (commentItemViewState2 = c1037960d0Z.LIZ) != null) {
                        strLIZ = C1043910dAA.LIZ(commentItemViewState2);
                    }
                    c1053310dPK.LJIIJ = strLIZ;
                    C1053360dPP.LIZIZ(new CommentMobParameters(c1053310dPK));
                    Lazy lazy = UtilsKt.LIZ;
                    emojiComponent.LJJIFFI(UnitUtils.dp2px(0.5d));
                }

                @Override // X.InterfaceC1744070vNS
                public final void onFail() {
                    int i;
                    int i2;
                    DraweeView draweeView3;
                    DraweeView draweeView4;
                    GenericDraweeHierarchy genericDraweeHierarchy3;
                    View viewLIZJ2;
                    EmojiComponent emojiComponent = this.a;
                    if (emojiComponent.LJII == null) {
                        return;
                    }
                    if (C1038390d1G.LJ(emojiComponent)) {
                        i2 = R.color.__res_0x7f060040;
                        i = R.drawable.__res_0x7f08086c;
                    } else if (C1038390d1G.LIZLLL(this.a)) {
                        i2 = R.color.__res_0x7f060080;
                        i = R.drawable.__res_0x7f08086d;
                    } else {
                        i = R.drawable.__res_0x7f08086e;
                        i2 = R.color.BGInputReverse;
                    }
                    ViewStubDelegate<RemoteImageView> viewStubDelegate2 = this.a.LJII;
                    if (viewStubDelegate2 != null && (viewLIZJ2 = viewStubDelegate2.LIZJ()) != null) {
                        viewLIZJ2.setBackgroundResource(i2);
                    }
                    ViewStubDelegate<RemoteImageView> viewStubDelegate3 = this.a.LJII;
                    if (viewStubDelegate3 != null && (draweeView4 = (DraweeView) viewStubDelegate3.LIZJ()) != null && (genericDraweeHierarchy3 = (GenericDraweeHierarchy) draweeView4.getHierarchy()) != null) {
                        genericDraweeHierarchy3.setActualImageScaleType(ScalingUtils.ScaleType.CENTER_INSIDE);
                    }
                    ViewStubDelegate<RemoteImageView> viewStubDelegate4 = this.a.LJII;
                    if (viewStubDelegate4 != null && (draweeView3 = (DraweeView) viewStubDelegate4.LIZJ()) != null) {
                        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                        ViewStubDelegate<RemoteImageView> viewStubDelegate5 = this.a.LJII;
                        Intrinsics.checkNotNull(viewStubDelegate5);
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(((DraweeView) viewStubDelegate5.LIZJ()).getController());
                        ImageRequestBuilder imageRequestBuilderNewBuilderWithResourceId = ImageRequestBuilder.newBuilderWithResourceId(i);
                        ImageDecodeOptionsBuilder imageDecodeOptionsBuilder = new ImageDecodeOptionsBuilder();
                        imageDecodeOptionsBuilder.setBitmapConfig(Bitmap.Config.ARGB_8888);
                        imageRequestBuilderNewBuilderWithResourceId.setImageDecodeOptions(imageDecodeOptionsBuilder.build());
                        pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setImageRequest(imageRequestBuilderNewBuilderWithResourceId.build());
                        draweeView3.setController(pipelineDraweeControllerBuilderNewDraweeControllerBuilder.build());
                    }
                    EmojiComponent emojiComponent2 = this.a;
                    emojiComponent2.getClass();
                    Lazy lazy = UtilsKt.LIZ;
                    emojiComponent2.LJJIFFI(UnitUtils.dp2px(0.5d));
                    this.a.LJIIIIZZ = true;
                }
            };
        }
        C1037960d0Z c1037960d0Z = (C1037960d0Z) this.LIZLLL;
        if (c1037960d0Z != null && (commentItemViewState = c1037960d0Z.LIZ) != null && (comment = commentItemViewState.getComment()) != null) {
            cid = comment.getCid();
        }
        if (C1053420dPV.LIZ(cid)) {
            ViewStubDelegate<RemoteImageView> viewStubDelegate2 = this.LJII;
            if (viewStubDelegate2 != null && (draweeView2 = (DraweeView) viewStubDelegate2.LIZJ()) != null && (genericDraweeHierarchy2 = (GenericDraweeHierarchy) draweeView2.getHierarchy()) != null) {
                genericDraweeHierarchy2.setFadeDuration(0);
            }
        } else {
            ViewStubDelegate<RemoteImageView> viewStubDelegate3 = this.LJII;
            if (viewStubDelegate3 != null && (draweeView = (DraweeView) viewStubDelegate3.LIZJ()) != null && (genericDraweeHierarchy = (GenericDraweeHierarchy) draweeView.getHierarchy()) != null) {
                genericDraweeHierarchy.setFadeDuration(300);
            }
        }
        if (animateUrl == null || !animateUrl.equals(this.LJIIJJI)) {
            ViewStubDelegate<RemoteImageView> viewStubDelegate4 = this.LJII;
            Intrinsics.checkNotNull(viewStubDelegate4);
            LoadParams.Builder builder = new LoadParams.Builder((RemoteImageView) viewStubDelegate4.LIZJ());
            LoadParams loadParams = builder.LIZIZ;
            loadParams.LIZIZ = animateUrl;
            loadParams.LJI = true;
            builder.LIZIZ.LJFF = new BaseRequestListener() { // from class: X.0d3s
                @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                public final void onRequestSuccess(ImageRequest imageRequest, String str, boolean z) {
                    HandlerC1059040dYZ handlerC1059040dYZ = C1059010dYW.LIZ;
                    C1059010dYW.LJIIJ("emoji");
                }

                @Override // com.facebook.imagepipeline.listener.BaseRequestListener, com.facebook.imagepipeline.listener.RequestListener
                public final void onRequestFailure(ImageRequest imageRequest, String str, Throwable th, boolean z) {
                    HandlerC1059040dYZ handlerC1059040dYZ = C1059010dYW.LIZ;
                    C1059010dYW.LJIIJ("emoji");
                }
            };
            builder.LIZLLL(this.LJIIIZ);
            C1883590z0U.LIZIZ(builder.LIZ());
        }
        this.LJIIJJI = animateUrl;
    }

    /* JADX WARN: Code restructure failed: missing block: B:54:0x012a, code lost:
    
        if (r20 != null) goto L55;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x024c  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x024e  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x01fb  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x020c  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0225  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJ(com.ss.android.ugc.aweme.comment.model.Comment r20) {
        /*
            Method dump skipped, instructions count: 610
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.comment.adapter.vh.components.EmojiComponent.LJJ(com.ss.android.ugc.aweme.comment.model.Comment):void");
    }

    @Override // X.AbstractC1040350d4Q
    public final void LJIILJJIL(View itemView, RecyclerView.ViewHolder holder) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(holder, "holder");
        super.LJIILJJIL(itemView, holder);
        this.LJII = C1037840d0N.LIZ(R.id.jyg, itemView, CommentListQualityOptExp.LIZ());
    }
}
