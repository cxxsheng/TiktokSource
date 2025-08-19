package com.bytedance.dux.avatar;

import X.C0XNL;
import X.C809630Vig;
import X.C849450XDw;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.appcompat.widget.AppCompatImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.api.DuxComponent;
import com.bytedance.dux.largefont.DuxLargeFontHelper;
import com.bytedance.dux.widget.DuxCircleImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.Lazy;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* loaded from: classes13.dex */
public final class DuxAvatar extends ConstraintLayout {
    public static final DuxComponent i = DuxComponent.AVATAR;
    public final boolean a;
    public final DuxCircleImageView b;
    public final DuxCircleImageView c;
    public final AppCompatImageView d;
    public final Space e;
    public IconType f;
    public int g;
    public boolean h;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DuxAvatar(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 12);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class AvatarSize {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ AvatarSize[] $VALUES;
        public static final AvatarSize DP_16;
        public static final AvatarSize DP_20;
        public static final AvatarSize DP_24;
        public static final AvatarSize DP_32;
        public static final AvatarSize DP_36;
        public static final AvatarSize DP_40;
        public static final AvatarSize DP_48;
        public static final AvatarSize DP_56;
        public static final AvatarSize DP_64;
        public static final AvatarSize DP_72;
        public final int dpValue;

        public static EnumEntries<AvatarSize> getEntries() {
            return $ENTRIES;
        }

        public final int getDpValue() {
            return this.dpValue;
        }

        public static AvatarSize[] values() {
            return (AvatarSize[]) $VALUES.clone();
        }

        static {
            AvatarSize avatarSize = new AvatarSize("DP_16", 0, 16);
            DP_16 = avatarSize;
            AvatarSize avatarSize2 = new AvatarSize("DP_20", 1, 20);
            DP_20 = avatarSize2;
            AvatarSize avatarSize3 = new AvatarSize("DP_24", 2, 24);
            DP_24 = avatarSize3;
            AvatarSize avatarSize4 = new AvatarSize("DP_32", 3, 32);
            DP_32 = avatarSize4;
            AvatarSize avatarSize5 = new AvatarSize("DP_36", 4, 36);
            DP_36 = avatarSize5;
            AvatarSize avatarSize6 = new AvatarSize("DP_40", 5, 40);
            DP_40 = avatarSize6;
            AvatarSize avatarSize7 = new AvatarSize("DP_48", 6, 48);
            DP_48 = avatarSize7;
            AvatarSize avatarSize8 = new AvatarSize("DP_56", 7, 56);
            DP_56 = avatarSize8;
            AvatarSize avatarSize9 = new AvatarSize("DP_64", 8, 64);
            DP_64 = avatarSize9;
            AvatarSize avatarSize10 = new AvatarSize("DP_72", 9, 72);
            DP_72 = avatarSize10;
            AvatarSize[] avatarSizeArr = {avatarSize, avatarSize2, avatarSize3, avatarSize4, avatarSize5, avatarSize6, avatarSize7, avatarSize8, avatarSize9, avatarSize10};
            $VALUES = avatarSizeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(avatarSizeArr);
        }

        public static AvatarSize valueOf(String str) {
            return (AvatarSize) Enum.valueOf(AvatarSize.class, str);
        }

        public AvatarSize(String str, int i, int i2) {
            this.dpValue = i2;
        }
    }

    public final AppCompatImageView getBackgroundImageView() {
        return this.d;
    }

    public final DuxCircleImageView getContentImageView() {
        return this.b;
    }

    public final DuxCircleImageView getLogoImageView() {
        return this.c;
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class IconType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ IconType[] $VALUES;
        public static final IconType LOGO;
        public static final IconType ONLINE;

        public static EnumEntries<IconType> getEntries() {
            return $ENTRIES;
        }

        public static IconType[] values() {
            return (IconType[]) $VALUES.clone();
        }

        static {
            IconType iconType = new IconType("ONLINE", 0);
            ONLINE = iconType;
            IconType iconType2 = new IconType("LOGO", 1);
            LOGO = iconType2;
            IconType[] iconTypeArr = {iconType, iconType2};
            $VALUES = iconTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(iconTypeArr);
        }

        public static IconType valueOf(String str) {
            return (IconType) Enum.valueOf(IconType.class, str);
        }

        public IconType(String str, int i) {
        }
    }

    public final void setIconBorderColor(int i2) {
        this.g = i2;
    }

    public final void setAvatar(int i2) {
        this.b.setImageResource(i2);
    }

    public final void setIconType(IconType iconType) {
        Intrinsics.checkNotNullParameter(iconType, "iconType");
        this.f = iconType;
    }

    private final void setAdaptLargeFontInternal(Boolean bool) {
        Lazy lazy = DuxLargeFontHelper.LIZ;
        this.h = DuxLargeFontHelper.LIZ(i, bool);
    }

    public final void setAvatar(Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        this.b.setImageBitmap(bitmap);
    }

    public final void setAvatar(Drawable drawable) {
        this.b.setImageDrawable(drawable);
    }

    public final void setAvatarInset(int i2) {
        DuxCircleImageView duxCircleImageView = this.b;
        ViewGroup.LayoutParams layoutParams = duxCircleImageView.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(i2, i2, i2, i2);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxCircleImageView, marginLayoutParams);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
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
                CatcherTrace.reportThrowable(e, "c.b.du.ava.DuxAvatar", "com_bytedance_dux_avatar_DuxAvatar_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x033c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02b2  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setAvatarSize(com.bytedance.dux.avatar.DuxAvatar.AvatarSize r10) {
        /*
            Method dump skipped, instructions count: 896
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.dux.avatar.DuxAvatar.setAvatarSize(com.bytedance.dux.avatar.DuxAvatar$AvatarSize):void");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DuxAvatar(Context context, AttributeSet attributeSet, int i2) {
        float f;
        DisplayMetrics displayMetrics;
        attributeSet = (i2 & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet);
        this.a = false;
        AvatarSize avatarSize = AvatarSize.DP_16;
        this.f = IconType.LOGO;
        this.g = -1;
        Lazy lazy = DuxLargeFontHelper.LIZ;
        DuxComponent duxComponent = i;
        this.h = DuxLargeFontHelper.LIZ(duxComponent, null);
        Gson gson = C809630Vig.LIZ;
        Intrinsics.checkNotNullParameter(duxComponent, "<this>");
        boolean zLJI = C849450XDw.LIZIZ.LJI(duxComponent.getId());
        ViewGroup.inflate(context, R.layout.__res_0x7f0d0c3c, this);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04010c, R.attr.__res_0x7f04085e});
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        if (typedArrayObtainStyledAttributes.hasValue(0)) {
            setAdaptLargeFontInternal(Boolean.valueOf(typedArrayObtainStyledAttributes.getBoolean(0, false)));
        }
        if (typedArrayObtainStyledAttributes.hasValue(1)) {
            this.a = typedArrayObtainStyledAttributes.getBoolean(1, false);
        }
        typedArrayObtainStyledAttributes.recycle();
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        DuxCircleImageView duxCircleImageView = (DuxCircleImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.b = duxCircleImageView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iv_icon);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (DuxCircleImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.b1);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (AppCompatImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.hi);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (Space) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        setClipChildren(false);
        if (zLJI) {
            f = (float) 0.5d;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        } else {
            f = 1;
            displayMetrics = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics();
        }
        duxCircleImageView.setBorderWidth(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, displayMetrics)));
        duxCircleImageView.setBorderColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.LineReverse2));
    }

    public final void D1(int i2, int i3, int i4, int i5) {
        Space space = this.e;
        ViewGroup.LayoutParams layoutParams = space.getLayoutParams();
        if (layoutParams != null) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.rightMargin = i2;
            marginLayoutParams.bottomMargin = i3;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(space, marginLayoutParams);
            setAvatarInset(1);
            this.c.setContentPadding(0);
            this.c.setBorderWidth(i4);
            this.c.setBorderColor(this.g);
            DuxCircleImageView duxCircleImageView = this.c;
            ViewGroup.LayoutParams layoutParams2 = duxCircleImageView.getLayoutParams();
            if (layoutParams2 != null) {
                ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
                int i6 = i5 + (i4 * 2);
                marginLayoutParams2.width = i6;
                marginLayoutParams2.height = i6;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxCircleImageView, marginLayoutParams2);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
        }
        throw new NullPointerException("null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
    }
}
