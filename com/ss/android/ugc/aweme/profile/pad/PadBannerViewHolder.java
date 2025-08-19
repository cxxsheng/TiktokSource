package com.ss.android.ugc.aweme.profile.pad;

import X.C10V1;
import X.C10V2;
import X.C10V4;
import X.C10W6;
import X.C373370Edg;
import Y.ACListenerS8S0101000_3;
import android.graphics.PointF;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.graphics.ColorUtils;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.core.ScaleType;
import com.bytedance.lighten.loader.SmartImageView;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.pad_api.profile.IPadUIService;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS2S0701000_38;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes33.dex */
public final class PadBannerViewHolder {
    public final View LIZ;

    public PadBannerViewHolder(View rootView) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        this.LIZ = rootView;
    }

    public static void LIZIZ(View view, View view2, int i) {
        int alphaComponent = ColorUtils.setAlphaComponent(i, 80);
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setOrientation(GradientDrawable.Orientation.LEFT_RIGHT);
        gradientDrawable.setColors(new int[]{i, alphaComponent});
        if (view != null) {
            view.setBackground(gradientDrawable);
        }
        if (view2 != null) {
            view2.setBackgroundColor(i);
        }
    }

    public final void LIZ(int i, C10V1 params, C10V4 c10v4, Function2<? super Boolean, ? super String, Unit> imageLoadCallBack) {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        SmartImageView smartImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        ViewGroup.LayoutParams layoutParams;
        ViewGroup.LayoutParams layoutParams2;
        ViewGroup.LayoutParams layoutParams3;
        ViewGroup.LayoutParams layoutParams4;
        ViewGroup.LayoutParams layoutParams5;
        ViewGroup.LayoutParams layoutParams6;
        LightenImageRequestBuilder lightenImageRequestBuilder;
        int i2;
        GenericDraweeHierarchy hierarchy;
        ViewGroup.LayoutParams layoutParams7;
        ViewGroup.LayoutParams layoutParams8;
        ViewGroup.LayoutParams layoutParams9;
        ViewGroup.LayoutParams layoutParams10;
        ViewGroup.LayoutParams layoutParams11;
        ViewGroup.LayoutParams layoutParams12;
        ViewGroup.LayoutParams layoutParams13;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(imageLoadCallBack, "imageLoadCallBack");
        View view = this.LIZ;
        if ((view instanceof ViewGroup) && view != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.swf);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof View)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
        }
        View view2 = this.LIZ;
        if ((view2 instanceof ViewGroup) && view2 != null) {
            smartImageView = (SmartImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.sxp);
        } else {
            smartImageView = null;
        }
        if (!(smartImageView instanceof SmartImageView)) {
            smartImageView = null;
        }
        View view3 = this.LIZ;
        if ((view3 instanceof ViewGroup) && view3 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.uw2);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof View)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = null;
        }
        View view4 = this.LIZ;
        if ((view4 instanceof ViewGroup) && view4 != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.uwu);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        if (!(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 instanceof View)) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = null;
        }
        if (smartImageView != null && (layoutParams13 = smartImageView.getLayoutParams()) != null) {
            layoutParams13.height = params.LJFF;
        }
        DuxWindowAdaptManager.INSTANCE.getClass();
        int i3 = DuxWindowAdaptManager.LJI(null).LIZJ;
        if (IPadUIService.LIZ.getInstance().LIZJ() == 0) {
            if (i3 < UnitUtils.dp2px(650.0d)) {
                if (smartImageView != null && (layoutParams12 = smartImageView.getLayoutParams()) != null) {
                    layoutParams12.width = -1;
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams11 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                    layoutParams11.width = -1;
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && (layoutParams10 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams()) != null) {
                    layoutParams10.width = -1;
                }
            } else {
                if (smartImageView != null && (layoutParams9 = smartImageView.getLayoutParams()) != null) {
                    layoutParams9.width = UnitUtils.dp2px(650.0d);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams8 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                    layoutParams8.width = UnitUtils.dp2px(655.0d);
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && (layoutParams7 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams()) != null) {
                    layoutParams7.width = UnitUtils.dp2px(655.0d);
                }
            }
        } else if (i3 > UnitUtils.dp2px(710.0d)) {
            if (smartImageView != null && (layoutParams6 = smartImageView.getLayoutParams()) != null) {
                layoutParams6.width = i3 / 2;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams5 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                layoutParams5.width = (i3 / 2) + UnitUtils.dp2px(5.0d);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && (layoutParams4 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams()) != null) {
                layoutParams4.width = (i3 / 2) + UnitUtils.dp2px(5.0d);
            }
        } else {
            if (smartImageView != null && (layoutParams3 = smartImageView.getLayoutParams()) != null) {
                layoutParams3.width = (params.LJFF / 9) * 16;
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null && (layoutParams2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getLayoutParams()) != null) {
                layoutParams2.width = ((params.LJFF / 9) * 16) + UnitUtils.dp2px(5.0d);
            }
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null && (layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getLayoutParams()) != null) {
                layoutParams.width = ((params.LJFF / 9) * 16) + UnitUtils.dp2px(5.0d);
            }
        }
        if (c10v4 != null) {
            lightenImageRequestBuilder = c10v4.LIZ;
        } else {
            lightenImageRequestBuilder = null;
        }
        if (C10W6.LJIIZILJ(params.LIZ) && lightenImageRequestBuilder != null) {
            lightenImageRequestBuilder.callerId("profile_long_video_cover");
        }
        if (smartImageView != null && (hierarchy = smartImageView.getHierarchy()) != null) {
            hierarchy.setActualImageFocusPoint(new PointF(1.0f, 0.0f));
        }
        if (c10v4 != null) {
            C373370Edg<Integer> c373370Edg = c10v4.LIZLLL;
            if (c373370Edg != null) {
                ALambdaS2S0701000_38 aLambdaS2S0701000_38 = new ALambdaS2S0701000_38(this, c10v4, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, lightenImageRequestBuilder, smartImageView, params, i, 0);
                Integer num = c373370Edg.LIZJ;
                if (num != null) {
                    aLambdaS2S0701000_38.invoke(num);
                } else {
                    c373370Edg.LIZ = aLambdaS2S0701000_38;
                }
                ALambdaS2S0701000_38 aLambdaS2S0701000_382 = new ALambdaS2S0701000_38(this, c10v4, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, lightenImageRequestBuilder, smartImageView, params, i, 1);
                Throwable th = c373370Edg.LIZLLL;
                if (th != null) {
                    aLambdaS2S0701000_382.invoke(th);
                } else {
                    c373370Edg.LIZIZ = aLambdaS2S0701000_382;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, new ACListenerS8S0101000_3(params, i, C10W6.LJIL(params.LIZ), 4));
            }
            i2 = c10v4.LIZIZ;
        } else {
            i2 = 0;
        }
        LIZIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, i2);
        if (lightenImageRequestBuilder != null) {
            lightenImageRequestBuilder.actualImageScaleType(ScaleType.FOCUS_CROP);
            lightenImageRequestBuilder.into(smartImageView);
            lightenImageRequestBuilder.display(new C10V2(params, i, null));
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, new ACListenerS8S0101000_3(params, i, C10W6.LJIL(params.LIZ), 4));
    }
}
