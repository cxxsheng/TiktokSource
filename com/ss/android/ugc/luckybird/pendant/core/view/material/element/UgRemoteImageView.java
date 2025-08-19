package com.ss.android.ugc.luckybird.pendant.core.view.material.element;

import X.C0XNL;
import X.C1126860fJx;
import X.C1141290fhE;
import X.C537801wT;
import android.content.Context;
import android.graphics.drawable.Drawable;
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

    public final String getRemoteViewUrlByTag() {
        Object tag = this.b.getTag(R.id.s99);
        if (tag instanceof String) {
            return (String) tag;
        }
        return null;
    }

    public final void setIcon(final C1126860fJx c1126860fJx) {
        C537801wT.LIZIZ(new Runnable() { // from class: com.ss.android.ugc.luckybird.pendant.core.view.material.element.UgRemoteImageView.setIcon.1
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                final String strLJ;
                Integer numValueOf;
                Integer numValueOf2;
                Integer numLIZ;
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
                C1126860fJx c1126860fJx2 = c1126860fJx;
                String strLIZIZ = null;
                if (c1126860fJx2 != null) {
                    strLJ = c1126860fJx2.LJ();
                } else {
                    strLJ = null;
                }
                C1126860fJx c1126860fJx3 = c1126860fJx;
                if (c1126860fJx3 != null) {
                    numValueOf = Integer.valueOf(c1126860fJx3.LJFF());
                } else {
                    numValueOf = null;
                }
                C1126860fJx c1126860fJx4 = c1126860fJx;
                if (c1126860fJx4 != null) {
                    numValueOf2 = Integer.valueOf(c1126860fJx4.LIZJ());
                } else {
                    numValueOf2 = null;
                }
                C1126860fJx c1126860fJx5 = c1126860fJx;
                if (c1126860fJx5 != null) {
                    numLIZ = c1126860fJx5.LIZ();
                } else {
                    numLIZ = null;
                }
                C1126860fJx c1126860fJx6 = c1126860fJx;
                if (c1126860fJx6 != null) {
                    strLIZIZ = c1126860fJx6.LIZIZ();
                }
                if (strLJ != null && strLJ.length() != 0) {
                    z = false;
                }
                if (z) {
                    UgRemoteImageView.this.b.setVisibility(8);
                    UgRemoteImageView.this.LIZ(numLIZ, strLIZIZ, numValueOf, numValueOf2, Float.valueOf(0.0f), Float.valueOf(0.0f));
                    return;
                }
                UgRemoteImageView.LIZIZ(UgRemoteImageView.this.b, numValueOf, numValueOf2);
                UgRemoteImageView.this.b.setVisibility(0);
                UgRemoteImageView.this.c.setVisibility(8);
                if (Intrinsics.areEqual(UgRemoteImageView.this.getRemoteViewUrlByTag(), strLJ)) {
                    return;
                }
                final UgRemoteImageView ugRemoteImageView2 = UgRemoteImageView.this;
                final Integer num = numLIZ;
                final String str = strLIZIZ;
                final Integer num2 = numValueOf;
                final Integer num3 = numValueOf2;
                C1141290fhE.LIZ("PendantRemoteImageView", ugRemoteImageView2.b, strLJ, new Function1<Boolean, Unit>() { // from class: com.ss.android.ugc.luckybird.pendant.core.view.material.element.UgRemoteImageView.setIcon.1.1
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(1);
                    }

                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                        if (bool.booleanValue()) {
                            ugRemoteImageView2.setRemoteViewUrl(strLJ);
                        } else {
                            ugRemoteImageView2.setRemoteViewUrl("");
                            ugRemoteImageView2.b.setVisibility(8);
                            ugRemoteImageView2.LIZ(num, str, num2, num3, Float.valueOf(0.0f), Float.valueOf(0.0f));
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UgRemoteImageView(Context context) {
        super(context, null, 0, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.b = new RemoteImageView(context);
        this.c = new DuxImageView(context, null, 6, 0);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.luckybird.pen1.co.v.mat.el.ugr1", "com_ss_android_ugc_luckybird_pendant_core_view_material_element_UgRemoteImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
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
                    CatcherTrace.reportThrowable(th, "c.s.a.u.luckybird.pen1.co.v.mat.el.ugr1", "sedefic", "java/lang/Throwable", ProfileManager.VERSION);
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
