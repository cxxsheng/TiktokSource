package com.ss.android.ugc.aweme.fund.redpacket.widget;

import X.C0XNL;
import X.C1709230uTG;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.GenericDraweeHierarchy;
import com.facebook.drawee.generic.RoundingParams;
import com.im.infra.abtest.AbTestMonitorImage;
import com.im.infra.utils.DuxUnitExtensionKt;
import com.im.infra.utils.ImFrescoUtils;
import com.ss.android.ugc.aweme.base.FrescoHelper;
import com.ss.android.ugc.aweme.base.model.AppImageUri;
import defpackage.v2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes29.dex */
public final class AvatarListOverlapView extends FrameLayout {
    public int a;
    public float b;
    public float c;
    public float d;
    public int e;
    public String f;

    public final float getAvatarBorderSize() {
        return this.c;
    }

    public final float getAvatarOffset() {
        return this.d;
    }

    public final float getAvatarSize() {
        return this.b;
    }

    public final String getLastTipLabel() {
        return this.f;
    }

    public final int getMaxAvatarNumber() {
        return this.a;
    }

    public final int getZAlignment() {
        return this.e;
    }

    public final void setAvatarBorderSize(float f) {
        this.c = f;
    }

    public final void setAvatarOffset(float f) {
        this.d = f;
    }

    public final void setAvatarSize(float f) {
        this.b = f;
    }

    public final void setLastTipLabel(String str) {
        this.f = str;
    }

    public final void setMaxAvatarNumber(int i) {
        this.a = i;
    }

    public final void setZAlignment(int i) {
        this.e = i;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.fun.red.w.AvatarListOverlapView", "com_ss_android_ugc_aweme_fund_redpacket_widget_AvatarListOverlapView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZIZ(List<? extends AppImageUri> list) {
        GradientDrawable gradientDrawable;
        ConstraintLayout.LayoutParams layoutParams;
        if (list.isEmpty()) {
            setVisibility(8);
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews(this);
        setVisibility(0);
        List listTake = CollectionsKt___CollectionsKt.take(list, this.a);
        int size = listTake.size();
        int i = 0;
        for (Object obj : CollectionsKt___CollectionsKt.reversed(listTake)) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            AppImageUri appImageUri = (AppImageUri) obj;
            if (this.f != null && (!StringsKt__StringsKt.isBlank(r0))) {
                if (i == (this.e == 1 ? 0 : size - 1)) {
                    Context context = getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    C1709230uTG c1709230uTG = new C1709230uTG(context, null);
                    CrescentImageView imageView = c1709230uTG.getImageView();
                    imageView.setCrescentEnable(false);
                    GenericDraweeHierarchy hierarchy = imageView.getHierarchy();
                    RoundingParams roundingParams = imageView.getHierarchy().getRoundingParams();
                    if (roundingParams == null) {
                        roundingParams = new RoundingParams();
                    }
                    roundingParams.setBorder(0, DuxUnitExtensionKt.LIZIZ(context, this.c));
                    hierarchy.setRoundingParams(roundingParams);
                    int iLIZIZ = (int) DuxUnitExtensionKt.LIZIZ(context, this.c);
                    imageView.setPadding(iLIZIZ, iLIZIZ, iLIZIZ, iLIZIZ);
                    c1709230uTG.setImage(appImageUri);
                    FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams((int) DuxUnitExtensionKt.LIZIZ(context, this.b), (int) DuxUnitExtensionKt.LIZIZ(context, this.b));
                    layoutParams2.gravity = 21;
                    layoutParams2.setMarginEnd(((int) DuxUnitExtensionKt.LIZIZ(context, this.d)) * i);
                    float f = this.b;
                    float f2 = this.c;
                    Context context2 = c1709230uTG.getContext();
                    Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                    float fLIZIZ = DuxUnitExtensionKt.LIZIZ(context2, f);
                    Context context3 = c1709230uTG.getContext();
                    Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
                    float f3 = 2;
                    float fLIZIZ2 = fLIZIZ - (DuxUnitExtensionKt.LIZIZ(context3, f2) * f3);
                    ViewGroup.LayoutParams layoutParams3 = c1709230uTG.d.getLayoutParams();
                    if ((layoutParams3 instanceof ConstraintLayout.LayoutParams) && (layoutParams = (ConstraintLayout.LayoutParams) layoutParams3) != null) {
                        int i3 = (int) fLIZIZ2;
                        ((ViewGroup.MarginLayoutParams) layoutParams).height = i3;
                        ((ViewGroup.MarginLayoutParams) layoutParams).width = i3;
                        layoutParams.startToStart = 0;
                        layoutParams.endToEnd = 0;
                        layoutParams.topToTop = 0;
                        layoutParams.bottomToBottom = 0;
                    }
                    Drawable background = c1709230uTG.d.getBackground();
                    if ((background instanceof GradientDrawable) && (gradientDrawable = (GradientDrawable) background) != null) {
                        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#4D000000"));
                        gradientDrawable.setCornerRadius(fLIZIZ2 / f3);
                    }
                    String str = this.f;
                    if (str != null && (!StringsKt__StringsKt.isBlank(str))) {
                        c1709230uTG.setText(str);
                    }
                    addView(c1709230uTG, layoutParams2);
                } else {
                    Context context4 = getContext();
                    Intrinsics.checkNotNullExpressionValue(context4, "getContext(...)");
                    LIZ(context4, appImageUri, i, size);
                }
            } else {
                Context context5 = getContext();
                Intrinsics.checkNotNullExpressionValue(context5, "getContext(...)");
                LIZ(context5, appImageUri, i, size);
            }
            i = i2;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AvatarListOverlapView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = 4;
        this.b = 31.0f;
        this.c = 3.5f;
        this.d = 19.0f;
        this.e = -1;
    }

    public final void LIZ(Context context, AppImageUri appImageUri, int i, int i2) {
        int i3;
        float fLIZIZ;
        CrescentImageView crescentImageView = new CrescentImageView(context, null);
        if (this.e == 1) {
            fLIZIZ = DuxUnitExtensionKt.LIZIZ(context, this.d);
            i3 = 0;
        } else {
            i3 = i2 - 1;
            fLIZIZ = -DuxUnitExtensionKt.LIZIZ(context, this.d);
        }
        if (i == i3) {
            crescentImageView.setCrescentEnable(false);
        } else {
            crescentImageView.setXOffsetOfMask(fLIZIZ);
        }
        GenericDraweeHierarchy hierarchy = crescentImageView.getHierarchy();
        RoundingParams roundingParams = crescentImageView.getHierarchy().getRoundingParams();
        if (roundingParams == null) {
            roundingParams = new RoundingParams();
        }
        roundingParams.setBorder(0, DuxUnitExtensionKt.LIZIZ(context, this.c));
        hierarchy.setRoundingParams(roundingParams);
        int iLIZIZ = (int) DuxUnitExtensionKt.LIZIZ(context, this.c);
        crescentImageView.setPadding(iLIZIZ, iLIZIZ, iLIZIZ, iLIZIZ);
        ImFrescoUtils.INSTANCE.getClass();
        AbTestMonitorImage.LIZ.getClass();
        if (AbTestMonitorImage.LIZ()) {
            FrescoHelper.LIZIZ(crescentImageView, appImageUri, ImFrescoUtils.LIZIZ("AvatarListOverlapView"));
        } else {
            FrescoHelper.LIZIZ(crescentImageView, appImageUri, null);
        }
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) DuxUnitExtensionKt.LIZIZ(context, this.b), (int) DuxUnitExtensionKt.LIZIZ(context, this.b));
        layoutParams.gravity = 21;
        layoutParams.setMarginEnd(((int) DuxUnitExtensionKt.LIZIZ(context, this.d)) * i);
        addView(crescentImageView, layoutParams);
    }
}
