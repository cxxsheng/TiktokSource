package com.ss.android.ugc.aweme.comment.keyboard.refactor.image;

import X.C0XNL;
import X.C1044620dBJ;
import X.C1FRZ;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.core.listener.DummyImageLoadListener;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.experiment.CmtCameraConfig;
import com.ss.android.ugc.aweme.comment.keyboard.refactor.image.CustomCameraView;
import com.ss.android.ugc.aweme.services.composer.common.BizDataCompat;
import com.ss.android.ugc.aweme.services.composer.common.CreationDslKt;
import com.ss.android.ugc.aweme.services.composer.feature.EnableMode;
import com.ss.android.ugc.aweme.services.composer.feature.FeatureConfig;
import com.ss.android.ugc.aweme.services.composer.flow.FlowConfig;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS893S0100000_9;
import kotlin.jvm.internal.ALambdaS896S0100000_12;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes18.dex */
public final class CustomCameraView extends FrameLayout {
    public DuxImageView a;
    public DuxTextView b;
    public View c;
    public String d;
    public String e;
    public Boolean f;
    public boolean g;
    public boolean h;

    public final BizDataCompat getBizData() {
        return CreationDslKt.bizData(new ALambdaS896S0100000_12(this, 177));
    }

    public final FeatureConfig getFeatureConfig() {
        return CreationDslKt.featureConfig(new ALambdaS922S0100000_38(this, 226));
    }

    public final FlowConfig getFlowConfig() {
        return CreationDslKt.flowConfig(new ALambdaS896S0100000_12(this, 178));
    }

    public static EnableMode LIZ(boolean z) {
        if (z) {
            return EnableMode.ENABLEMOEE_FORCE_OPEN;
        }
        return EnableMode.ENABLEMOEE_FORCE_CLOSE;
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com4.ke.re.ima.CustomCameraView", "com_ss_android_ugc_aweme_comment_keyboard_refactor_image_CustomCameraView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomCameraView(Context context) {
        DuxImageView duxImageView;
        Drawable drawable;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = true;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d0418, this);
        this.c = viewInflate;
        if (viewInflate != null) {
            duxImageView = (DuxImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.kzl);
        } else {
            duxImageView = null;
        }
        this.a = duxImageView;
        View view = this.c;
        this.b = view != null ? (DuxTextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.kz0) : null;
        View view2 = this.c;
        if (view2 != null) {
            ViewExtensionFunctionsKt.onDebounceClick(500L, view2, new ALambdaS893S0100000_9(this, 130));
        }
        DuxTextView duxTextView = this.b;
        if (duxTextView != null) {
            duxTextView.setText((String) CmtCameraConfig.LIZ.getValue());
        }
        C1FRZ.LIZLLL(C1FRZ.LIZ, "comment_common_resource", "comment_album/camera_icon.png", new DummyImageLoadListener() { // from class: X.0dib
            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onFailed(Throwable th) {
            }

            @Override // com.bytedance.lighten.core.listener.ImageLoadListener
            public final void onCompleted(Bitmap bitmap) {
                CustomCameraView customCameraView;
                DuxImageView duxImageView2;
                Resources resources;
                if (bitmap != null && (duxImageView2 = (customCameraView = this.a).a) != null) {
                    DuxImageView duxImageView3 = customCameraView.a;
                    if (duxImageView3 != null) {
                        resources = duxImageView3.getResources();
                    } else {
                        resources = null;
                    }
                    duxImageView2.setImageDrawable(new BitmapDrawable(resources, bitmap));
                }
            }
        });
        DuxImageView duxImageView2 = this.a;
        if (duxImageView2 != null && (drawable = duxImageView2.getDrawable()) != null) {
            DrawableCompat.setTint(drawable, C1044620dBJ.LJJJJLL(R.color.ConstTextInverse));
        }
    }
}
