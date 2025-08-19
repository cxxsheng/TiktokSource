package com.ss.android.ugc.aweme.search.voice.entrance;

import X.C0XNL;
import X.C1191840h0l;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.airbnb.lottie.LottieAnimationView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.RemoteImageView;
import com.ss.android.ugc.aweme.search.ai.api.ISearchAiUiService;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS857S0100000_26;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes20.dex */
public final class VosEntranceItem extends ConstraintLayout {
    public final Lazy a;
    public String b;
    public Drawable c;
    public boolean d;
    public String e;
    public String f;

    public final String getIconUrl() {
        return this.f;
    }

    public final String getLottieFile() {
        return this.e;
    }

    public final Drawable getStaticIcon() {
        return this.c;
    }

    public final String getTitle() {
        return this.b;
    }

    public final boolean getUseImageTxt() {
        return this.d;
    }

    public final DuxTextView getTitleView() {
        return (DuxTextView) this.a.getValue();
    }

    public final RemoteImageView getIconView() {
        if (this.d) {
            return (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w1__res_0x7f0a968e);
        }
        return (RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w19);
    }

    public final LottieAnimationView getLottieAnimationView() {
        if (this.d) {
            return (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w1_);
        }
        return (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w1__res_0x7f0a9690);
    }

    public final void E1() {
        if (this.b != null) {
            DuxTextView titleView = getTitleView();
            if (titleView != null) {
                titleView.setText(this.b);
            }
            DuxTextView titleView2 = getTitleView();
            if (titleView2 != null) {
                titleView2.setVisibility(0);
            }
        }
        if (this.d) {
            D1((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w1__res_0x7f0a968e), (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w1_));
        } else {
            D1((RemoteImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w19), (LottieAnimationView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.w1__res_0x7f0a9690));
        }
    }

    public final void setIconUrl(String str) {
        this.f = str;
    }

    public final void setLottieFile(String str) {
        this.e = str;
    }

    public final void setStaticIcon(Drawable drawable) {
        this.c = drawable;
    }

    public final void setTitle(String str) {
        this.b = str;
    }

    public final void setUseImageTxt(boolean z) {
        this.d = z;
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.voi.ent.vos1", "com_ss_android_ugc_aweme_search_voice_entrance_VosEntranceItem_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public VosEntranceItem(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x0043, code lost:
    
        if (r6.length() != 0) goto L20;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:34:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void D1(com.ss.android.ugc.aweme.base.ui.RemoteImageView r10, com.airbnb.lottie.LottieAnimationView r11) {
        /*
            r9 = this;
            android.graphics.drawable.Drawable r7 = r9.c
            java.lang.String r6 = r9.f
            java.lang.String r8 = r9.e
            r5 = 0
            if (r8 == 0) goto L36
            if (r11 == 0) goto L1d
            java.lang.String r0 = "voice/images"
            r11.setImageAssetsFolder(r0)     // Catch: java.lang.Exception -> L1f
            r11.setAnimation(r8)     // Catch: java.lang.Exception -> L1f
            r0 = -1
            r11.setRepeatCount(r0)     // Catch: java.lang.Exception -> L1f
            r11.playAnimation()     // Catch: java.lang.Exception -> L1f
            r11.setVisibility(r5)     // Catch: java.lang.Exception -> L1f
        L1d:
            r0 = 1
            goto L37
        L1f:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.sea.voi.ent.vos1"
            java.lang.String r2 = "ulotic"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.String r1 = "load "
            java.lang.String r0 = " lottie error"
            java.lang.String r0 = O.O.C(r1, r8, r0)
            X.C1170050gRc.LIZIZ(r0, r4)
        L36:
            r0 = 0
        L37:
            r1 = 8
            if (r0 != 0) goto L45
            if (r7 != 0) goto L4b
            if (r6 == 0) goto L45
            int r0 = r6.length()
            if (r0 != 0) goto L4d
        L45:
            if (r10 == 0) goto L4a
            r10.setVisibility(r1)
        L4a:
            return
        L4b:
            if (r6 == 0) goto L61
        L4d:
            int r0 = r6.length()
            if (r0 == 0) goto L61
            com.ss.android.ugc.aweme.base.FrescoHelper.bindImage(r10, r6)
        L56:
            if (r10 == 0) goto L5b
        L58:
            r10.setVisibility(r5)
        L5b:
            if (r11 == 0) goto L60
            r11.setVisibility(r1)
        L60:
            return
        L61:
            if (r7 == 0) goto L56
            if (r10 == 0) goto L5b
            r10.setImageDrawable(r7)
            goto L58
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ss.android.ugc.aweme.search.voice.entrance.VosEntranceItem.D1(com.ss.android.ugc.aweme.base.ui.RemoteImageView, com.airbnb.lottie.LottieAnimationView):void");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VosEntranceItem(Context context, AttributeSet attributeSet, int i) {
        String strLIZJ;
        int i2;
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = LazyKt__LazyJVMKt.lazy(new ALambdaS857S0100000_26(this, 1077));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.lottie_fileName, R.attr.__res_0x7f040c2e, R.attr.__res_0x7f040d09, R.attr.__res_0x7f040edb}, i, 0);
        this.b = typedArrayObtainStyledAttributes.getString(1);
        this.c = typedArrayObtainStyledAttributes.getDrawable(2);
        this.d = typedArrayObtainStyledAttributes.getBoolean(3, false);
        this.e = typedArrayObtainStyledAttributes.getString(0);
        typedArrayObtainStyledAttributes.recycle();
        ISearchAiUiService iSearchAiUiServiceLIZIZ = C1191840h0l.LIZIZ();
        if (iSearchAiUiServiceLIZIZ != null) {
            strLIZJ = iSearchAiUiServiceLIZIZ.LIZJ(context);
        } else {
            strLIZJ = null;
        }
        this.f = strLIZJ;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        Context context2 = getContext();
        if (this.d) {
            i2 = R.layout.__res_0x7f0d313e;
        } else {
            i2 = R.layout.__res_0x7f0d313d;
        }
        View.inflate(context2, i2, this);
        E1();
    }
}
