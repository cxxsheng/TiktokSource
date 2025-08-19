package com.bytedance.android.livesdk.revenue.service.hybrid.compat;

import X.C1615680s2N;
import android.content.Context;
import android.graphics.drawable.Animatable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import com.bytedance.android.live.WebpOpt;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.facebook.drawee.controller.ControllerListener;
import com.facebook.fresco.animation.drawable.AnimatedDrawable2;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.LynxUI;

/* loaded from: classes32.dex */
public class WebcastImage extends LynxUI<ImageView> {
    public boolean a;
    public int b;
    public String c;
    public Animatable d;

    @LynxUIMethod
    public void startAnim() {
        Animatable animatable = this.d;
        if (animatable != null && !animatable.isRunning()) {
            this.d.start();
        }
    }

    @LynxUIMethod
    public void stopAnim() {
        Animatable animatable = this.d;
        if (animatable != null && animatable.isRunning()) {
            this.d.stop();
        }
    }

    public final void LIZ() {
        if (TextUtils.isEmpty(this.c) || getView() == null || !ImageUtil.LIZIZ(getView().getContext())) {
            return;
        }
        Animatable animatable = this.d;
        if (animatable != null && animatable.isRunning()) {
            this.d.stop();
        }
        this.d = null;
        C1615680s2N c1615680s2NLJIIJJI = C1615680s2N.LJIIJJI(getView().getContext());
        c1615680s2NLJIIJJI.LJII(this.c);
        c1615680s2NLJIIJJI.LIZ(ImageView.ScaleType.CENTER_CROP);
        c1615680s2NLJIIJJI.LJIIZILJ = this.a;
        c1615680s2NLJIIJJI.LJIIIZ = this.b;
        c1615680s2NLJIIJJI.LJ = new ControllerListener() { // from class: X.0yqx
            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onFailure(String str, Throwable th) {
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onIntermediateImageFailed(String str, Throwable th) {
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onIntermediateImageSet(String str, Object obj) {
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onRelease(String str) {
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onSubmit(String str, Object obj) {
            }

            @Override // com.facebook.drawee.controller.ControllerListener
            public final void onFinalImageSet(String str, Object obj, Animatable animatable2) {
                if (animatable2 instanceof AnimatedDrawable2) {
                    WebpOpt.enableDropFrameScheduler((AnimatedDrawable2) animatable2);
                }
                this.LIZ.d = animatable2;
            }
        };
        c1615680s2NLJIIJJI.LJFF(getView());
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        return new ImageView(context);
    }

    @LynxProp(name = "auto-play")
    public void setAutoPlay(boolean z) {
        this.a = z;
        LIZ();
    }

    @LynxProp(name = "fade-duration")
    public void setFadeDuration(int i) {
        this.b = i;
        LIZ();
    }

    public WebcastImage(LynxContext lynxContext) {
        super(lynxContext);
        this.b = 300;
        this.c = "";
    }

    @LynxProp(name = "src")
    public void setSrc(String str) {
        this.c = str;
        if (getView() != null) {
            if (TextUtils.isEmpty(this.c)) {
                getView().setVisibility(8);
            } else {
                getView().setVisibility(0);
            }
        }
        LIZ();
    }
}
