package com.ss.android.ugc.aweme.comment.adapter.vh.components;

import X.C1040540d4j;
import X.C1040560d4l;
import X.C1040620d4r;
import X.C1044620dBJ;
import X.C1053410dPU;
import X.ViewOnClickListenerC1225704k8;
import Y.ACListenerS16S0200000_2;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeController;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.imagepipeline.request.ImageRequest;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.base.widget.CircularProgressView;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.comment.model.Comment;
import com.ss.android.ugc.aweme.comment.model.CommentImageStruct;
import com.ss.android.ugc.aweme.comment.util.CommentColorUtil;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.ViewExtentionKt;
import defpackage.v2;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS382S0000000_24;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CommentImageViewWrapper {
    public final View LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final CommentColorMode LIZLLL;
    public final RemoteImageView LJ;
    public final View LJFF;
    public final CircularProgressView LJI;
    public final DmtTextView LJII;
    public final DmtTextView LJIIIIZZ;
    public final DuxTextView LJIIIZ;
    public final FrameLayout LJIIJ;
    public final TextView LJIIJJI;
    public final DuxImageView LJIIL;
    public boolean LJIILIIL;

    public final void LIZJ(int i) {
        if (this.LIZJ) {
            TextView textView = this.LJIIJJI;
            StringBuilder sb = StringBuilderCache.get();
            sb.append('+');
            sb.append(i);
            textView.setText(StringBuilderCache.release(sb));
            return;
        }
        DuxTextView duxTextView = this.LJIIIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append('+');
        sb2.append(i);
        duxTextView.setText(StringBuilderCache.release(sb2));
    }

    public final void LIZLLL(CommentImageStruct commentImageStruct) {
        Intrinsics.checkNotNullParameter(commentImageStruct, "commentImageStruct");
        int uploadProgress = commentImageStruct.getUploadProgress();
        if (uploadProgress != -1) {
            if (uploadProgress != 100) {
                this.LJI.setVisibility(0);
                this.LJII.setVisibility(0);
                this.LJIIIIZZ.setVisibility(0);
                this.LJFF.setVisibility(0);
                this.LJIIIZ.setVisibility(8);
                this.LJIIJ.setVisibility(8);
                this.LIZ.setClickable(false);
                DmtTextView dmtTextView = this.LJII;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(uploadProgress);
                sb.append('%');
                dmtTextView.setText(StringBuilderCache.release(sb));
                this.LJI.setProgress(uploadProgress);
                this.LJIIIIZZ.setText(R.string.__res_0x7f1109a7);
                return;
            }
            this.LJI.setVisibility(8);
            this.LJII.setVisibility(8);
            this.LJIIIIZZ.setVisibility(8);
            this.LJFF.setVisibility(8);
            this.LJIIIZ.setVisibility(8);
            this.LJIIJ.setVisibility(8);
            this.LIZ.setClickable(true);
            if (!this.LJIILIIL) {
                return;
            }
            if (!this.LIZJ) {
                this.LJFF.setVisibility(0);
                this.LJIIIZ.setVisibility(0);
                return;
            } else {
                this.LJIIJ.setVisibility(0);
                return;
            }
        }
        this.LJI.setVisibility(0);
        this.LJII.setVisibility(0);
        this.LJIIIIZZ.setVisibility(0);
        this.LJFF.setVisibility(0);
        this.LJIIIZ.setVisibility(8);
        this.LJIIJ.setVisibility(8);
        this.LJIIIIZZ.setText(R.string.__res_0x7f1109a6);
        this.LIZ.setClickable(false);
    }

    public final void LIZIZ(List list, int i) {
        ViewOnClickListenerC1225704k8 listener = ViewOnClickListenerC1225704k8.a;
        Intrinsics.checkNotNullParameter(listener, "listener");
        UrlModel urlModel = (UrlModel) list.get(i);
        if (urlModel != null) {
            this.LIZ.setVisibility(0);
            View view = this.LIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, 371));
            C1040620d4r.LIZLLL(null, urlModel.getWidth(), urlModel.getHeight(), false, 8);
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(this.LJ.getController());
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext((Object) "comment_list_image");
            pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new C1040560d4l(null));
            PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
            pipelineDraweeControllerBuilder.setImageOriginListener(new C1040540d4j(null));
            pipelineDraweeControllerBuilder.setFirstAvailableImageRequests(C1053410dPU.LIZLLL(urlModel, AFLambdaS382S0000000_24.get$arr$(23)));
            AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilder.build();
            Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
            this.LJ.setController(abstractDraweeControllerBuild);
            CommentImageStruct commentImageStruct = new CommentImageStruct();
            commentImageStruct.setUploadProgress(100);
            LIZLLL(commentImageStruct);
        }
    }

    public CommentImageViewWrapper(View itemView, int i, boolean z, CommentColorMode colorMode) {
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(colorMode, "colorMode");
        this.LIZ = itemView;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = colorMode;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jr__res_0x7f0a42ab);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LJ = (RemoteImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lhf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LJFF = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kr5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LJI = (CircularProgressView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lg__res_0x7f0a4df6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJII = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.lhs);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJIIIIZZ = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.vyf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.LJIIIZ = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ro1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.LJIIJ = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ro2);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.LJIIJJI = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.o9v);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.LJIIL = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        itemView.setVisibility(8);
    }

    public final void LIZ(Comment comment, int i, View.OnClickListener listener, final View.OnLongClickListener onLongClickListener, boolean z) {
        List<CommentImageStruct> imageList;
        CommentImageStruct commentImageStruct;
        String strRelease;
        Integer width;
        Integer height;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (comment != null && (imageList = comment.getImageList()) != null && (commentImageStruct = imageList.get(i)) != null) {
            this.LIZ.setVisibility(0);
            View view = this.LIZ;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(view, new ACListenerS16S0200000_2(view, listener, 370));
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(this.LIZ, new View.OnLongClickListener() { // from class: X.051E
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                        return LIZ(this, view2);
                    }
                    OperateMonitor.onLongClick(view2, C051E.class.getName());
                    return LIZ(this, view2);
                }

                public static boolean LIZ(C051E c051e, View view2) {
                    boolean z2;
                    String simpleName;
                    try {
                        if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                            String strLIZ = v2.LIZ();
                            StringBuilder sb = new StringBuilder();
                            sb.append(System.currentTimeMillis());
                            sb.append(",3,");
                            sb.append(c051e.toString());
                            sb.append(',');
                            if (view2 == null) {
                                simpleName = null;
                            } else {
                                simpleName = view2.getClass().getSimpleName();
                            }
                            sb.append(simpleName);
                            sb.append(',');
                            sb.append(strLIZ);
                            C0XNL.LIZJ.LIZ(sb.toString());
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ada.vh.com7.CommentImageViewWrapper$bind$2", "com_ss_android_ugc_aweme_comment_adapter_vh_components_CommentImageViewWrapper$bind$2_com_bytedance_android_replay_business_touch_TouchEventLancet_onLongClick", "java/lang/Exception", ProfileManager.VERSION);
                    }
                    View.OnLongClickListener onLongClickListener2 = onLongClickListener;
                    if (onLongClickListener2 != null) {
                        onLongClickListener2.onLongClick(view2);
                    }
                    if (onLongClickListener != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    Boolean boolValueOf = Boolean.valueOf(z2);
                    if (boolValueOf != null) {
                        return boolValueOf.booleanValue();
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
                }
            });
            UrlModel mediumUrl = commentImageStruct.getMediumUrl();
            ImageRequest[] imageRequestArrLIZLLL = null;
            if (comment.getCid() == null) {
                strRelease = null;
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(comment.getCid());
                sb.append('_');
                sb.append(this.LIZIZ);
                strRelease = StringBuilderCache.release(sb);
            }
            DuxImageView duxImageView = this.LJIIL;
            CommentColorUtil commentColorUtil = CommentColorUtil.LIZ;
            CommentColorMode commentColorMode = CommentColorMode.MODE_LIGHT;
            commentColorUtil.getClass();
            CommentColorUtil.LJ(duxImageView, R.color.ConstTextInverse, commentColorMode);
            ViewExtentionKt.LIZIZ(this.LJIIL, C1044620dBJ.LJJIJL(i, comment));
            if (z) {
                if (mediumUrl != null) {
                    width = mediumUrl.getWidth();
                    height = mediumUrl.getHeight();
                } else {
                    width = null;
                    height = null;
                }
                C1040620d4r.LIZLLL(strRelease, width, height, false, 8);
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilderNewDraweeControllerBuilder = Fresco.newDraweeControllerBuilder();
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setOldController(this.LJ.getController());
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setCallerContext((Object) "comment_list_image");
                pipelineDraweeControllerBuilderNewDraweeControllerBuilder.setControllerListener(new C1040560d4l(strRelease));
                PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = pipelineDraweeControllerBuilderNewDraweeControllerBuilder;
                pipelineDraweeControllerBuilder.setImageOriginListener(new C1040540d4j(strRelease));
                if (mediumUrl != null) {
                    imageRequestArrLIZLLL = C1053410dPU.LIZLLL(mediumUrl, AFLambdaS382S0000000_24.get$arr$(22));
                }
                pipelineDraweeControllerBuilder.setFirstAvailableImageRequests(imageRequestArrLIZLLL);
                AbstractDraweeController abstractDraweeControllerBuild = pipelineDraweeControllerBuilder.build();
                Intrinsics.checkNotNullExpressionValue(abstractDraweeControllerBuild, "build(...)");
                RemoteImageView remoteImageView = this.LJ;
                if (remoteImageView != null) {
                    ColorDrawable colorDrawable = new ColorDrawable();
                    Context context = remoteImageView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    colorDrawable.setColor(CommentColorUtil.LIZ(context, R.color.__res_0x7f06001d, this.LIZLLL));
                    GenericDraweeHierarchy hierarchy = this.LJ.getHierarchy();
                    if (hierarchy != null) {
                        hierarchy.setPlaceholderImage(colorDrawable);
                    }
                }
                this.LJ.setController(abstractDraweeControllerBuild);
            }
            LIZLLL(commentImageStruct);
        }
    }
}
