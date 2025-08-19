package com.ss.android.ugc.aweme.commerce_challenge_impl.view;

import X.C0XNL;
import X.C591830N3a;
import android.content.Context;
import android.graphics.Outline;
import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.backends.pipeline.PipelineDraweeControllerBuilder;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.commerce_challenge_impl.view.CommerceWrapContentRemoteImageView;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;

/* loaded from: classes7.dex */
public class CommerceWrapContentRemoteImageView extends RemoteImageView {
    public final C591830N3a a;

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.RemoteImageView
    public final void init() {
        setOutlineProvider(new ViewOutlineProvider() { // from class: X.08JX
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view, Outline outline) {
                float aspectRatio = this.LIZ.getAspectRatio();
                float height = this.LIZ.getHeight();
                float width = this.LIZ.getWidth();
                if (height != 0.0f) {
                    float f = height * aspectRatio;
                    float f2 = (width - f) / 2.0f;
                    outline.setRoundRect((int) f2, 0, (int) (f2 + f), this.LIZ.getBottom(), UIUtils.dip2Px(this.LIZ.getContext(), 4.3f));
                }
            }
        });
        setClipToOutline(true);
    }

    @Override // com.ss.android.ugc.aweme.base.ui.RemoteImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com15.v.CommerceWrapContentRemoteImageView", "com_ss_android_ugc_aweme_commerce_challenge_impl_view_CommerceWrapContentRemoteImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public CommerceWrapContentRemoteImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.facebook.drawee.view.SimpleDraweeView
    public final void setImageURI(Uri uri, Object obj) {
        AbstractDraweeControllerBuilder controllerBuilder = getControllerBuilder();
        controllerBuilder.setControllerListener(this.a);
        controllerBuilder.setCallerContext(obj);
        PipelineDraweeControllerBuilder pipelineDraweeControllerBuilder = (PipelineDraweeControllerBuilder) controllerBuilder;
        pipelineDraweeControllerBuilder.setUri(uri);
        pipelineDraweeControllerBuilder.setOldController(getController());
        setController(pipelineDraweeControllerBuilder.build());
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0N3a] */
    public CommerceWrapContentRemoteImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, 0);
        this.a = new BaseControllerListener<ImageInfo>() { // from class: X.0N3a
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onIntermediateImageSet(String str, Object obj) {
                ImageInfo imageInfo = (ImageInfo) obj;
                CommerceWrapContentRemoteImageView commerceWrapContentRemoteImageView = this.LIZ;
                commerceWrapContentRemoteImageView.getClass();
                if (imageInfo != null) {
                    commerceWrapContentRemoteImageView.setAspectRatio(imageInfo.getWidth() / imageInfo.getHeight());
                    commerceWrapContentRemoteImageView.invalidateOutline();
                }
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                ImageInfo imageInfo = (ImageInfo) obj;
                CommerceWrapContentRemoteImageView commerceWrapContentRemoteImageView = this.LIZ;
                commerceWrapContentRemoteImageView.getClass();
                if (imageInfo != null) {
                    commerceWrapContentRemoteImageView.setAspectRatio(imageInfo.getWidth() / imageInfo.getHeight());
                    commerceWrapContentRemoteImageView.invalidateOutline();
                }
            }
        };
    }
}
