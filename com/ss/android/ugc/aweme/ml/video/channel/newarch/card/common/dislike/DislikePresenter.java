package com.ss.android.ugc.aweme.ml.video.channel.newarch.card.common.dislike;

import X.AbstractC2204171B8i;
import X.C10731041m;
import X.C21331418Td;
import Y.ACListenerS50S0100000_13;
import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS844S0100000_13;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class DislikePresenter extends AbstractC2204171B8i {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(LazyThreadSafetyMode.NONE, (Function0) new ALambdaS844S0100000_13(this, 635));

    @Override // X.AbstractC2204171B8i
    public final void onBindData(Aweme aweme) {
        boolean zBooleanValue;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        ViewGroup viewGroup;
        GradientDrawable gradientDrawable;
        int color;
        ColorDrawable colorDrawable;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        super.onBindData(aweme);
        Boolean bool = (Boolean) aweme.getOtherParam("ML_VIDEO_DISLIKE");
        if (bool != null) {
            zBooleanValue = bool.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (zBooleanValue) {
            View rootView = getRootView();
            if (rootView != null) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.qjw);
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.rgc);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                    ViewExtensionsKt.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
                }
                Context context = rootView.getContext();
                Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                C10731041m c10731041m = new C10731041m(context);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c10731041m, R.id.cm9), new ACListenerS50S0100000_13(this, 225));
                C21331418Td.LIZIZ("addDeletedMaskLayer");
                Drawable background = null;
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 instanceof ViewGroup) {
                    viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
                } else {
                    viewGroup = null;
                }
                if (viewGroup != null) {
                    viewGroup.addView(c10731041m, new ViewGroup.LayoutParams(-1, -1));
                }
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 == null) {
                    if (rootView instanceof ViewGroup) {
                        ((ViewGroup) rootView).addView(c10731041m, new ViewGroup.LayoutParams(-1, -1));
                    }
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(c10731041m, R.id.f8w);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                        background = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getBackground();
                    }
                    if (!(background instanceof GradientDrawable) || (gradientDrawable = (GradientDrawable) background) == null) {
                        gradientDrawable = new GradientDrawable();
                        Drawable background2 = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.getBackground();
                        if ((background2 instanceof ColorDrawable) && (colorDrawable = (ColorDrawable) background2) != null) {
                            color = colorDrawable.getColor();
                        } else {
                            color = 0;
                        }
                        gradientDrawable.setColor(color);
                    }
                    float fApplyDimension = TypedValue.applyDimension(1, 4, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
                    gradientDrawable.setCornerRadii(new float[]{fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension, fApplyDimension});
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setBackground(gradientDrawable);
                    }
                }
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView, R.id.kwc);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
                    ViewExtensionsKt.makeGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
                }
                Aweme aweme2 = getAweme();
                if (aweme2 != null) {
                    aweme2.setHasDislike(true);
                }
                Aweme aweme3 = getAweme();
                if (aweme3 != null) {
                    aweme3.update(getAweme());
                    return;
                }
                return;
            }
            return;
        }
        C21331418Td.LIZIZ("removeDeletedMaskLayer");
        View rootView2 = getRootView();
        if (rootView2 == null || (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(rootView2, R.id.rgc)) == null) {
            return;
        }
        ViewExtensionsKt.LJIIIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
    }
}
