package com.ss.android.ugc.aweme.progressbar;

import X.AbstractViewOnClickListenerC693200R0x;
import X.AnonymousClass0482;
import X.C0XNL;
import X.C1473905j4;
import X.InterfaceC1374400llD;
import X.InterfaceC1374540llR;
import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.broken_chain.TransmitDelegateUtil;
import com.ss.android.ugc.tools.utils.UIUtils;
import defpackage.v2;
import kotlin.jvm.internal.ALambdaS162S0101000_17;
import kotlin.jvm.internal.ALambdaS173S0101000_29;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes24.dex */
public final class ImagesProgressGroupView extends LinearLayout implements InterfaceC1374400llD {
    public final float a;
    public final float b;
    public final float c;
    public InterfaceC1374540llR d;
    public int e;

    public InterfaceC1374540llR getOnProgressClickListener() {
        return this.d;
    }

    @Override // X.InterfaceC1374400llD
    public final void LIZ() {
        setVisibility(0);
    }

    @Override // X.InterfaceC1374400llD
    public final void gone() {
        setVisibility(8);
    }

    @Override // X.InterfaceC1374400llD
    public void setOnProgressClickListener(InterfaceC1374540llR interfaceC1374540llR) {
        this.d = interfaceC1374540llR;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v2, types: [java.lang.Object, java.lang.Runnable] */
    @Override // android.view.View, X.InterfaceC1374400llD
    public final boolean post(Runnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return super.post(TransmitDelegateUtil.setDelegateAndReturn(action, "_d_p", new CallbackRunnable(action)));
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pro35.ImagesProgressGroupView", "com_ss_android_ugc_aweme_progressbar_ImagesProgressGroupView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public ImagesProgressGroupView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOrientation(0);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        this.a = UIUtils.dip2Px(context2, 3.0f);
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        this.b = UIUtils.dip2Px(context3, 12.0f);
        Context context4 = getContext();
        Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
        this.c = UIUtils.dip2Px(context4, 5.0f);
    }

    @Override // X.InterfaceC1374400llD
    public final void J7(float f, int i) {
        AnonymousClass0482 anonymousClass0482;
        AnonymousClass0482 anonymousClass04822;
        if (i >= 0 && i < getChildCount()) {
            if (this.e == i) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i);
                if ((viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt instanceof AnonymousClass0482) && (anonymousClass04822 = (AnonymousClass0482) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt) != null) {
                    anonymousClass04822.setProgress(f);
                    return;
                }
                return;
            }
            this.e = i;
            int childCount = getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt(this, i2);
                if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2 instanceof AnonymousClass0482) {
                    anonymousClass0482 = (AnonymousClass0482) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_getChildAt2;
                } else {
                    anonymousClass0482 = null;
                }
                if (i2 < i) {
                    if (anonymousClass0482 != null) {
                        anonymousClass0482.setProgress(1.0f);
                    }
                } else if (i2 == i) {
                    if (anonymousClass0482 != null) {
                        anonymousClass0482.setProgress(f);
                    }
                } else if (anonymousClass0482 != null) {
                    anonymousClass0482.setProgress(0.0f);
                }
            }
        }
    }

    @Override // X.InterfaceC1374400llD
    public final void se(int i, boolean z) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        float screenWidth = UIUtils.getScreenWidth(getContext()) - (2 * this.b);
        this.e = 0;
        float f = i;
        float f2 = screenWidth / ((13.0f * f) - 1);
        float f3 = 12.0f * f2;
        float f4 = this.c;
        if (f2 > f4) {
            f3 = (screenWidth - ((i - 1) * f4)) / f;
            f2 = f4;
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(f2);
        int iRoundToInt2 = MathKt__MathJVMKt.roundToInt(f3);
        int i2 = i - 1;
        float f5 = (iRoundToInt2 * i) + (iRoundToInt * i2);
        if (f5 > screenWidth) {
            iRoundToInt2 -= MathKt__MathJVMKt.roundToInt((f5 - screenWidth) / f);
        }
        for (final int i3 = 0; i3 < i; i3++) {
            final AnonymousClass0482 anonymousClass0482 = new AnonymousClass0482(getContext());
            anonymousClass0482.setPostInvalidate(z);
            int i4 = (int) this.a;
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(iRoundToInt2, i4 + ((int) UIUtils.dip2Px(context, 40.0f)));
            if (i3 != i2) {
                layoutParams.rightMargin = iRoundToInt;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(anonymousClass0482, layoutParams);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(anonymousClass0482, new AbstractViewOnClickListenerC693200R0x() { // from class: X.0llP
                @Override // X.AbstractViewOnClickListenerC693200R0x
                public final void LIZ(View view) {
                    InterfaceC1374540llR onProgressClickListener = this.d.getOnProgressClickListener();
                    if (onProgressClickListener != null) {
                        onProgressClickListener.LIZ(this.d.e, i3);
                    }
                    if (this.d.e == i3) {
                        AnonymousClass0482 anonymousClass04822 = anonymousClass0482;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(this.d.getContext().getString(R.string.__res_0x7f11239a));
                        sb.append(this.d.getContext().getString(R.string.__res_0x7f114d9e));
                        sb.append(i3 + 1);
                        C1473905j4.LIZ(anonymousClass04822, StringBuilderCache.release(sb));
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(800L);
                }
            });
            C1473905j4.LIZLLL(anonymousClass0482, new ALambdaS173S0101000_29(this, i3, 4), new ALambdaS162S0101000_17(this, i3, 0), true);
            addView(anonymousClass0482);
        }
    }
}
