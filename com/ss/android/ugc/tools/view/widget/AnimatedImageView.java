package com.ss.android.ugc.tools.view.widget;

import X.C0XNL;
import X.C678990QdS;
import X.InterfaceC678970QdQ;
import X.InterfaceC678980QdR;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.drawee.view.SimpleDraweeView;
import com.facebook.imagepipeline.image.CloseableAnimatedImage;
import com.facebook.imagepipeline.image.ImageInfo;
import com.ss.android.ugc.tools.view.widget.AnimatedImageView;
import defpackage.v2;
import java.lang.ref.WeakReference;

/* loaded from: classes9.dex */
public class AnimatedImageView extends SimpleDraweeView {
    public WeakReference<InterfaceC678980QdR> a;
    public boolean b;
    public boolean c;
    public boolean d;
    public final C678990QdS e;

    public String getUrl() {
        return "";
    }

    public void setImageLoadFinishListener(InterfaceC678970QdQ interfaceC678970QdQ) {
    }

    public ControllerListener<ImageInfo> getControllerListener() {
        return this.e;
    }

    public void setAttached(boolean z) {
        this.b = z;
    }

    public void setUserVisibleHint(boolean z) {
        this.d = z;
    }

    public void setAnimationListener(InterfaceC678980QdR interfaceC678980QdR) {
        this.a = new WeakReference<>(interfaceC678980QdR);
    }

    @Override // com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.t.v.w.AnimatedImageView", "com_ss_android_ugc_tools_view_widget_AnimatedImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0QdS] */
    public AnimatedImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.e = new BaseControllerListener<ImageInfo>() { // from class: X.0QdS
            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onRelease(String str) {
                super.onRelease(str);
                this.LIZ.c = false;
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
                super.onFailure(str, th);
                this.LIZ.c = false;
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onIntermediateImageSet(String str, Object obj) {
                super.onIntermediateImageSet(str, obj);
                this.LIZ.c = false;
            }

            @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
                Animatable animatable2;
                ImageInfo imageInfo = (ImageInfo) obj;
                this.LIZ.getClass();
                String url = this.LIZ.getUrl();
                if (!TextUtils.isEmpty(url)) {
                    C1887150z6E c1887150z6E = C679100Qdd.LIZ;
                    if (c1887150z6E.LIZJ(url) == null && (imageInfo instanceof CloseableAnimatedImage)) {
                        c1887150z6E.LIZ(url, (CloseableAnimatedImage) imageInfo);
                    }
                }
                if (animatable != null) {
                    AnimatedImageView animatedImageView = this.LIZ;
                    animatedImageView.c = true;
                    if (animatedImageView.b && animatedImageView.getController() != null && animatedImageView.b && animatedImageView.c && animatedImageView.d && (animatable2 = animatedImageView.getController().getAnimatable()) != null && !animatable2.isRunning()) {
                        animatable2.start();
                        WeakReference<InterfaceC678980QdR> weakReference = animatedImageView.a;
                        if (weakReference != null && weakReference.get() != null) {
                            animatedImageView.a.get().LIZ();
                            return;
                        }
                        return;
                    }
                    return;
                }
                this.LIZ.c = false;
            }
        };
    }
}
