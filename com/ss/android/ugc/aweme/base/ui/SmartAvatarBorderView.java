package com.ss.android.ugc.aweme.base.ui;

import X.C0XNL;
import X.C2227308hI;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.listener.DummyImageDisplayListener;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.components.DeferredReleaser;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.ab.image.FrescoFeedAttachOpt;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.lego.LegoExecutor;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;

/* loaded from: classes45.dex */
public class SmartAvatarBorderView extends SmartCircleImageView {
    public static boolean b;
    public UrlModel a;

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        if (FrescoFeedAttachOpt.LIZ()) {
            DeferredReleaser.getInstance().scheduleDeferredRelease(new DeferredReleaser.Releasable() { // from class: X.08dy
                @Override // com.facebook.drawee.components.DeferredReleaser.Releasable
                public final void release() {
                    SmartAvatarBorderView smartAvatarBorderView = this.a;
                    boolean z = SmartAvatarBorderView.b;
                    if (!smartAvatarBorderView.isAttachedToWindow()) {
                        smartAvatarBorderView.a = null;
                        smartAvatarBorderView.setController(null);
                    }
                }
            });
        }
    }

    @Override // com.bytedance.lighten.loader.SmartCircleImageView, com.bytedance.lighten.loader.SmartImageView
    public final void init() {
        super.init();
        getHierarchy().setPlaceholderImage(R.drawable.ic_img_signin_defaultavatar, ScalingUtils.ScaleType.FIT_XY);
        if (getHierarchy().getRoundingParams() != null) {
            getHierarchy().getRoundingParams().setBorderWidth(UIUtils.dip2Px(getContext(), 2.0f));
            getHierarchy().getRoundingParams().setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f0603c5));
            getHierarchy().getRoundingParams().setPadding(UIUtils.dip2Px(getContext(), 1.0f));
        }
    }

    public SmartAvatarBorderView(Context context) {
        super(context);
    }

    public static void setAsyncOpt(boolean z) {
        b = z;
    }

    public void setBorderWidthPx(int i) {
        if (getHierarchy().getRoundingParams() != null) {
            getHierarchy().getRoundingParams().setBorderWidth(i);
        }
    }

    public void setRoundingParamsPadding(float f) {
        if (getHierarchy().getRoundingParams() != null) {
            getHierarchy().getRoundingParams().setPadding(f);
        }
    }

    @Override // com.bytedance.lighten.loader.SmartCircleImageView, com.bytedance.lighten.loader.SmartImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ba.ui.SmartAvatarBorderView", "com_ss_android_ugc_aweme_base_ui_SmartAvatarBorderView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public void setBorderColor(int i) {
        if (getHierarchy().getRoundingParams() != null) {
            getHierarchy().getRoundingParams().setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
        }
    }

    public void setBorderWidth(int i) {
        if (getHierarchy().getRoundingParams() != null) {
            getHierarchy().getRoundingParams().setBorderWidth(UIUtils.dip2Px(getContext(), i));
        }
    }

    public SmartAvatarBorderView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public final void LJI(UrlModel urlModel, int i, int i2, String str, boolean z) {
        LJIIL(urlModel, null, i, i2, str, z, null, false);
    }

    public final void LJIILIIL(UrlModel urlModel, int[] iArr, int i, int i2, String str, boolean z, ImageDisplayListener imageDisplayListener, boolean z2) {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad;
        if (z2) {
            lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZIZ(urlModel, true));
        } else {
            lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        }
        if (iArr != null) {
            lightenImageRequestBuilderLoad.LIZLLL(iArr);
        }
        lightenImageRequestBuilderLoad.resize(i, i2);
        lightenImageRequestBuilderLoad.callerId(str);
        lightenImageRequestBuilderLoad.LJJIZ = z;
        lightenImageRequestBuilderLoad.into(this);
        lightenImageRequestBuilderLoad.display(imageDisplayListener);
    }

    public final void LJIIL(final UrlModel urlModel, final int[] iArr, final int i, final int i2, final String str, final boolean z, final DummyImageDisplayListener dummyImageDisplayListener, final boolean z2) {
        if (this.a == urlModel) {
            return;
        }
        if (SettingsManager.getInstance().getBooleanValue("legacy_deduplicate_border_view_with_uri", true) && this.a != null && urlModel != null && !TextUtils.isEmpty(urlModel.getUri()) && TextUtils.equals(this.a.getUri(), urlModel.getUri())) {
            return;
        }
        this.a = urlModel;
        if (b) {
            LegoExecutor.INSTANCE.getLegoHandler().post(new Runnable() { // from class: X.08dz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.i.LJIILIIL(urlModel, iArr, i, i2, str, z, dummyImageDisplayListener, z2);
                }
            });
        } else {
            LJIILIIL(urlModel, iArr, i, i2, str, z, dummyImageDisplayListener, z2);
        }
    }
}
