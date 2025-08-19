package com.ss.android.ugc.aweme.ug_common.icon;

import X.C0XNL;
import X.C1126820fJt;
import X.C1141290fhE;
import X.C537801wT;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.drawable.ScalingUtils;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.ui.UIExtKt;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes19.dex */
public final class UgRemoteImageView extends FrameLayout {
    public boolean a;
    public final RemoteImageView b;
    public final DuxImageView c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UgRemoteImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public final String getRemoteViewUrlByTag() {
        Object tag = this.b.getTag(R.id.s99);
        if (tag instanceof String) {
            return (String) tag;
        }
        return null;
    }

    public final void setIcon(final C1126820fJt c1126820fJt) {
        C537801wT.LIZIZ(new Runnable() { // from class: com.ss.android.ugc.aweme.ug_common.icon.UgRemoteImageView.setIcon.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final String str;
                final Integer num;
                final Integer num2;
                final Integer num3;
                final String str2;
                Float fValueOf;
                UgRemoteImageView ugRemoteImageView = UgRemoteImageView.this;
                boolean z = true;
                if (!ugRemoteImageView.a) {
                    ugRemoteImageView.a = true;
                    ugRemoteImageView.c.setScaleType(ImageView.ScaleType.FIT_XY);
                    DuxImageView duxImageView = ugRemoteImageView.c;
                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams.gravity = 17;
                    ugRemoteImageView.addView(duxImageView, layoutParams);
                    GenericDraweeHierarchy hierarchy = ugRemoteImageView.b.getHierarchy();
                    if (hierarchy != null) {
                        hierarchy.setActualImageScaleType(ScalingUtils.ScaleType.FIT_XY);
                    }
                    RemoteImageView remoteImageView = ugRemoteImageView.b;
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-1, -1);
                    layoutParams2.gravity = 17;
                    ugRemoteImageView.addView(remoteImageView, layoutParams2);
                }
                C1126820fJt c1126820fJt2 = c1126820fJt;
                Float fValueOf2 = null;
                if (c1126820fJt2 != null) {
                    str = c1126820fJt2.LIZ;
                    num = c1126820fJt2.LJFF;
                    num2 = c1126820fJt2.LJI;
                    num3 = c1126820fJt2.LIZIZ;
                    str2 = c1126820fJt2.LIZJ;
                } else {
                    str = null;
                    num = null;
                    num2 = null;
                    num3 = null;
                    str2 = null;
                }
                if (str != null && str.length() != 0) {
                    z = false;
                }
                if (z) {
                    UgRemoteImageView.this.b.setVisibility(8);
                    UgRemoteImageView ugRemoteImageView2 = UgRemoteImageView.this;
                    C1126820fJt c1126820fJt3 = c1126820fJt;
                    if (c1126820fJt3 != null) {
                        fValueOf = Float.valueOf(c1126820fJt3.LIZLLL);
                    } else {
                        fValueOf = null;
                    }
                    C1126820fJt c1126820fJt4 = c1126820fJt;
                    if (c1126820fJt4 != null) {
                        fValueOf2 = Float.valueOf(c1126820fJt4.LJ);
                    }
                    ugRemoteImageView2.LIZ(num3, str2, num, num2, fValueOf, fValueOf2);
                    return;
                }
                UgRemoteImageView.LIZIZ(UgRemoteImageView.this.b, num, num2);
                UgRemoteImageView.this.b.setVisibility(0);
                UgRemoteImageView.this.c.setVisibility(8);
                if (Intrinsics.areEqual(UgRemoteImageView.this.getRemoteViewUrlByTag(), str)) {
                    return;
                }
                final UgRemoteImageView ugRemoteImageView3 = UgRemoteImageView.this;
                RemoteImageView remoteImageView2 = ugRemoteImageView3.b;
                final C1126820fJt c1126820fJt5 = c1126820fJt;
                C1141290fhE.LIZ("PendantRemoteImageView", remoteImageView2, str, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.aweme.ug_common.icon.UgRemoteImageView.setIcon.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        if (bool.booleanValue()) {
                            ugRemoteImageView3.setRemoteViewUrl(str);
                        } else {
                            ugRemoteImageView3.setRemoteViewUrl("");
                            ugRemoteImageView3.b.setVisibility(8);
                            ugRemoteImageView3.LIZ(num3, str2, num, num2, Float.valueOf(c1126820fJt5.LIZLLL), Float.valueOf(c1126820fJt5.LJ));
                        }
                        return Unit.INSTANCE;
                    }
                });
            }
        });
    }

    public final void setRemoteViewUrl(String str) {
        this.b.setTag(R.id.s99, str);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ug_.ic.ugr1", "com_ss_android_ugc_aweme_ug_common_icon_UgRemoteImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public UgRemoteImageView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0, 0);
        this.b = new RemoteImageView(context);
        this.c = new DuxImageView(context, null, 6, 0);
    }

    public static void LIZIZ(View view, Integer num, Integer num2) {
        int iRoundToInt;
        int iRoundToInt2 = -1;
        if (num != null && num.intValue() > 0) {
            iRoundToInt = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, num.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        } else {
            iRoundToInt = -1;
        }
        if (num2 != null && num2.intValue() > 0) {
            iRoundToInt2 = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, num2.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        }
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (layoutParams != null) {
            layoutParams.width = iRoundToInt;
            layoutParams.height = iRoundToInt2;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, layoutParams);
        }
    }

    public final void LIZ(Integer num, String str, Integer num2, Integer num3, Float f, Float f2) {
        float fFloatValue;
        if (num != null) {
            LIZIZ(this.c, num2, num3);
            DuxImageView duxImageView = this.c;
            float fFloatValue2 = 0.0f;
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            duxImageView.setRotationX(fFloatValue);
            DuxImageView duxImageView2 = this.c;
            if (f2 != null) {
                fFloatValue2 = f2.floatValue();
            }
            duxImageView2.setRotationY(fFloatValue2);
            this.c.setVisibility(0);
            if (str != null && str.length() != 0) {
                try {
                    Drawable drawable = ContextCompat.getDrawable(getContext(), num.intValue());
                    Integer numLJI = UIExtKt.LJI(str);
                    if (drawable != null && numLJI != null) {
                        DrawableCompat.wrap(drawable);
                        Drawable drawableMutate = drawable.mutate();
                        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
                        DrawableCompat.setTint(drawableMutate, numLJI.intValue());
                        this.c.setImageDrawable(drawableMutate);
                        return;
                    }
                    this.c.setImageResource(num.intValue());
                    return;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ug_.ic.ugr1", "sedefic", "java/lang/Throwable", ProfileManager.VERSION);
                    ALog.e("PendantRemoteImageView", "set default icon failed: t=" + th);
                    this.c.setImageResource(num.intValue());
                    return;
                }
            }
            this.c.setImageResource(num.intValue());
            return;
        }
        this.c.setVisibility(8);
    }
}
