package com.ss.android.ugc.aweme.qrcode.userqr;

import X.AnonymousClass1160;
import X.C0LXS;
import X.C0LXU;
import X.C1141670fhq;
import X.C194872115v;
import X.C511540Jv3;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.dmt.ui.widget.DmtStatusView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.qrcode.utils.QRLargeFontUtils;
import com.ss.android.ugc.aweme.utils.RelationLog;
import com.ss.android.ugc.aweme.utils.ViewExtensionFunctionsKt;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Result;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS869S0100000_38;
import kotlin.jvm.internal.ALambdaS922S0100000_38;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;

/* loaded from: classes33.dex */
public final class QRCodeCardModule implements ByteXGenericLifecycleObserver {
    public final C194872115v a;
    public final Lazy b;
    public final Lazy c;
    public DuxImageView d;
    public final Lazy e;
    public final Lazy f;
    public final Lazy g;
    public final Lazy h;
    public final Lazy i;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    private final void onDestroy() {
        this.a.LIZIZ.getLifecycle().removeObserver(this);
    }

    public final AnonymousClass1160 LIZIZ() {
        return (AnonymousClass1160) this.b.getValue();
    }

    public final Drawable LIZ() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.LIZ, R.color.__res_0x7f060056));
        gradientDrawable.setStroke(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 1, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.a.LIZ, R.color.__res_0x7f0600f2));
        return gradientDrawable;
    }

    public final void showLoading() {
        Animation animation;
        DmtStatusView dmtStatusView = (DmtStatusView) this.i.getValue();
        if (dmtStatusView != null) {
            dmtStatusView.showLoading();
        }
        DuxImageView duxImageView = this.d;
        if (duxImageView != null && ((animation = duxImageView.getAnimation()) == null || !animation.hasStarted() || animation.hasEnded())) {
            RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 360.0f, 1, 0.5f, 1, 0.5f);
            rotateAnimation.setDuration(1000L);
            rotateAnimation.setRepeatCount(-1);
            rotateAnimation.setInterpolator(new LinearInterpolator());
            duxImageView.startAnimation(rotateAnimation);
        }
        LIZJ(false);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    private final void onCreate() {
        MutableLiveData<Result<C0LXS>> mutableLiveData;
        ViewGroup.LayoutParams layoutParams;
        TextView tvDouyinID = LIZIZ().getTvDouyinID();
        if (tvDouyinID != null) {
            tvDouyinID.setVisibility(0);
            Drawable drawableLIZIZ = C1141670fhq.LIZ.LIZIZ(R.drawable.__res_0x7f0851e4, R.color.__res_0x7f060187, this.a.LIZ);
            if (drawableLIZIZ != null) {
                float f = 18;
                drawableLIZIZ.setBounds(0, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            } else {
                drawableLIZIZ = null;
            }
            tvDouyinID.setCompoundDrawables(null, null, drawableLIZIZ, null);
        }
        DmtTextView douyinSlogan = LIZIZ().getDouyinSlogan();
        if (douyinSlogan != null) {
            douyinSlogan.setVisibility(8);
        }
        if (((Boolean) QRLargeFontUtils.LIZ.getValue()).booleanValue()) {
            ImageView qrCode = LIZIZ().getQrCode();
            if (qrCode != null && (layoutParams = qrCode.getLayoutParams()) != null) {
                layoutParams.height = (int) (QRLargeFontUtils.LIZ() * layoutParams.height);
                layoutParams.width = (int) (QRLargeFontUtils.LIZ() * layoutParams.width);
            }
            float fLIZIZ = QRLargeFontUtils.LIZIZ();
            if (fLIZIZ == FontMode.LargeFont115.getFontScale()) {
                int iDip2Px = (int) UIUtils.dip2Px(this.a.LIZ, 16.0f);
                View topRight = LIZIZ().getTopRight();
                if (topRight != null) {
                    ViewExtensionFunctionsKt.setMargin(topRight, 0, iDip2Px, iDip2Px, 0);
                }
            } else if (fLIZIZ == FontMode.LargeFont130.getFontScale()) {
                int iDip2Px2 = (int) UIUtils.dip2Px(this.a.LIZ, 19.0f);
                View topRight2 = LIZIZ().getTopRight();
                if (topRight2 != null) {
                    ViewExtensionFunctionsKt.setMargin(topRight2, 0, iDip2Px2, iDip2Px2, 0);
                }
            }
        }
        showLoading();
        UrlModel urlModel = C0LXU.LIZJ().LIZJ;
        if (urlModel != null) {
            RelationLog.i("QRCodeCardModule", "tryShowCacheRQCode: 有缓存，准备展示缓存");
            BuildersKt__Builders_commonKt.launch$default((LifecycleCoroutineScope) this.c.getValue(), null, null, new QRCodeCardModule$dismissLoadingAndDisplay$1(this, urlModel, null), 3, null);
        }
        QRPageViewModel qRPageViewModel = (QRPageViewModel) this.f.getValue();
        if (qRPageViewModel != null && (mutableLiveData = qRPageViewModel.d) != null) {
            mutableLiveData.observe(this.a.LIZIZ, new C511540Jv3(new ALambdaS922S0100000_38(this, 800)));
        }
        QRPageViewModel qRPageViewModel2 = (QRPageViewModel) this.f.getValue();
        if (qRPageViewModel2 != null) {
            qRPageViewModel2.Yk1(this.a.LIZJ);
        }
    }

    public final void LIZJ(boolean z) {
        float f;
        if (z) {
            f = 1.0f;
        } else {
            f = 0.0f;
        }
        View view = (View) this.g.getValue();
        if (view != null) {
            view.setAlpha(f);
        }
        View view2 = (View) this.h.getValue();
        if (view2 != null) {
            view2.setAlpha(f);
        }
    }

    public QRCodeCardModule(C194872115v param) {
        Intrinsics.checkNotNullParameter(param, "param");
        this.a = param;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.NONE;
        this.b = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 637));
        this.c = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 638));
        this.e = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 639));
        this.f = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 641));
        this.g = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 640));
        this.h = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 643));
        this.i = LazyKt__LazyJVMKt.lazy(lazyThreadSafetyMode, (Function0) new ALambdaS869S0100000_38(this, 642));
    }
}
