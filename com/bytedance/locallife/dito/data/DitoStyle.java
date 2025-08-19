package com.bytedance.locallife.dito.data;

import X.C1906080zal;
import X.C1910160zhL;
import X.InterfaceC1910540zhx;
import X.InterfaceC1910560zhz;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.locallife.dito.utils.DitoStyleParser;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.jvm.internal.ALambdaS974S0100000_37;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class DitoStyle implements Serializable {

    @SerializedName("backgroundColor")
    public final String backgroundColor;

    @SerializedName("border")
    public final String border;

    @SerializedName("isChildViewStick")
    public final ChildViewStick childViewStick;

    @SerializedName("isComponentStick")
    public boolean componentStick;

    @SerializedName("radius")
    public final List<Float> cornerRadius;

    @SerializedName("floatGravity")
    public final String floatGravity;

    @SerializedName("imageUrl")
    public final String imageUrl;

    @SerializedName("isStick")
    public boolean isStick;

    @SerializedName("linearGradient")
    public final String linearGradient;

    @SerializedName("margin")
    public final List<Float> margin;

    @SerializedName("nodeBackgroundColor")
    public final String nodeBackgroundColor;

    @SerializedName("padding")
    public final List<Float> padding;

    @SerializedName("presetHeight")
    public final Object presetHeight;

    @Deprecated(message = "Replaced by componentStick or childViewStick")
    public static /* synthetic */ void isStick$annotations() {
    }

    public final DitoStyle copy(boolean z, String str, String str2, String str3, List<Float> list, List<Float> list2, List<Float> list3, String str4, String str5, String str6, Object obj, boolean z2, ChildViewStick childViewStick) {
        return new DitoStyle(z, str, str2, str3, list, list2, list3, str4, str5, str6, obj, z2, childViewStick);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DitoStyle)) {
            return false;
        }
        DitoStyle ditoStyle = (DitoStyle) obj;
        return this.isStick == ditoStyle.isStick && Intrinsics.areEqual(this.floatGravity, ditoStyle.floatGravity) && Intrinsics.areEqual(this.backgroundColor, ditoStyle.backgroundColor) && Intrinsics.areEqual(this.nodeBackgroundColor, ditoStyle.nodeBackgroundColor) && Intrinsics.areEqual(this.margin, ditoStyle.margin) && Intrinsics.areEqual(this.padding, ditoStyle.padding) && Intrinsics.areEqual(this.cornerRadius, ditoStyle.cornerRadius) && Intrinsics.areEqual(this.border, ditoStyle.border) && Intrinsics.areEqual(this.imageUrl, ditoStyle.imageUrl) && Intrinsics.areEqual(this.linearGradient, ditoStyle.linearGradient) && Intrinsics.areEqual(this.presetHeight, ditoStyle.presetHeight) && this.componentStick == ditoStyle.componentStick && Intrinsics.areEqual(this.childViewStick, ditoStyle.childViewStick);
    }

    public int hashCode() {
        int i = (this.isStick ? 1231 : 1237) * 31;
        String str = this.floatGravity;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.backgroundColor;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.nodeBackgroundColor;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<Float> list = this.margin;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<Float> list2 = this.padding;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Float> list3 = this.cornerRadius;
        int iHashCode6 = (iHashCode5 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str4 = this.border;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.imageUrl;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.linearGradient;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Object obj = this.presetHeight;
        int iHashCode10 = (((iHashCode9 + (obj == null ? 0 : obj.hashCode())) * 31) + (this.componentStick ? 1231 : 1237)) * 31;
        ChildViewStick childViewStick = this.childViewStick;
        return iHashCode10 + (childViewStick != null ? childViewStick.hashCode() : 0);
    }

    public String toString() {
        return "DitoStyle(isStick=" + this.isStick + ", floatGravity=" + this.floatGravity + ", backgroundColor=" + this.backgroundColor + ", nodeBackgroundColor=" + this.nodeBackgroundColor + ", margin=" + this.margin + ", padding=" + this.padding + ", cornerRadius=" + this.cornerRadius + ", border=" + this.border + ", imageUrl=" + this.imageUrl + ", linearGradient=" + this.linearGradient + ", presetHeight=" + this.presetHeight + ", componentStick=" + this.componentStick + ", childViewStick=" + this.childViewStick + ')';
    }

    public final String getBackgroundColor() {
        return this.backgroundColor;
    }

    public final String getBorder() {
        return this.border;
    }

    public final ChildViewStick getChildViewStick() {
        return this.childViewStick;
    }

    public final boolean getComponentStick() {
        return this.componentStick;
    }

    public final List<Float> getCornerRadius() {
        return this.cornerRadius;
    }

    public final String getFloatGravity() {
        return this.floatGravity;
    }

    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final String getLinearGradient() {
        return this.linearGradient;
    }

    public final List<Float> getMargin() {
        return this.margin;
    }

    public final String getNodeBackgroundColor() {
        return this.nodeBackgroundColor;
    }

    public final List<Float> getPadding() {
        return this.padding;
    }

    public final Object getPresetHeight() {
        return this.presetHeight;
    }

    public final boolean isStick() {
        return this.isStick;
    }

    public DitoStyle() {
        this(false, null, null, null, null, null, null, null, null, null, null, false, null);
    }

    public final void setComponentStick(boolean z) {
        this.componentStick = z;
    }

    public final void setStick(boolean z) {
        this.isStick = z;
    }

    public final void setPresetSize(InterfaceC1910560zhz view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.LJIIIZ(this.presetHeight);
    }

    public final void setMargin(View containerView) {
        Object next;
        ViewGroup.MarginLayoutParams marginLayoutParams;
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        List<Float> list = this.margin;
        if (list == null || list.size() != 4) {
            return;
        }
        Iterator<T> it = this.margin.iterator();
        do {
            next = null;
            if (!it.hasNext()) {
                break;
            } else {
                next = it.next();
            }
        } while (((Number) next).floatValue() == 0.0f);
        Float f = (Float) next;
        if (f != null) {
            f.floatValue();
            ViewGroup.LayoutParams layoutParams = containerView.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                marginLayoutParams.setMargins(C1906080zal.LIZIZ(this.margin.get(0)), C1906080zal.LIZIZ(this.margin.get(1)), C1906080zal.LIZIZ(this.margin.get(2)), C1906080zal.LIZIZ(this.margin.get(3)));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(containerView, marginLayoutParams);
            }
        }
    }

    public final void setPadding(View containerView) {
        Object next;
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        List<Float> list = this.padding;
        if (list == null || list.size() != 4) {
            return;
        }
        Iterator<T> it = this.padding.iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (((Number) next).floatValue() != 0.0f) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        Float f = (Float) next;
        if (f != null) {
            f.floatValue();
            containerView.setPadding(C1906080zal.LIZIZ(this.padding.get(0)), C1906080zal.LIZIZ(this.padding.get(1)), C1906080zal.LIZIZ(this.padding.get(2)), C1906080zal.LIZIZ(this.padding.get(3)));
        }
    }

    public final void setRadius(InterfaceC1910540zhx it) {
        Intrinsics.checkNotNullParameter(it, "it");
        List<Float> list = this.cornerRadius;
        if (list == null || list.size() != 4) {
            return;
        }
        it.setRadius(C1906080zal.LIZIZ(this.cornerRadius.get(0)), C1906080zal.LIZIZ(this.cornerRadius.get(1)), C1906080zal.LIZIZ(this.cornerRadius.get(2)), C1906080zal.LIZIZ(this.cornerRadius.get(3)));
    }

    public final Drawable getGroupBackground(Context context, Map<String, ? extends List<String>> map) {
        List<String> list;
        String strLIZ;
        Drawable drawableLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        if (map == null || (list = map.get(this.backgroundColor)) == null || (strLIZ = C1910160zhL.LIZ(context, list)) == null || (drawableLIZIZ = C1910160zhL.LIZIZ(context, strLIZ)) == null) {
            String str = this.backgroundColor;
            if (str != null) {
                return C1910160zhL.LIZIZ(context, str);
            }
            return null;
        }
        return drawableLIZIZ;
    }

    public final void setBorder(InterfaceC1910540zhx it, Context context, Map<String, ? extends List<String>> map) {
        Intrinsics.checkNotNullParameter(it, "it");
        String str = this.border;
        if (str != null && str.length() != 0) {
            DitoStyleParser.LJFF(context, this.border, map, new ALambdaS974S0100000_37(it, 12));
        } else {
            it.LJIIJJI();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.graphics.drawable.Drawable getBackground(final android.view.View r15, java.util.Map<java.lang.String, ? extends java.util.List<java.lang.String>> r16, final java.lang.String r17, final com.bytedance.locallife.dito.core.viewmodel.DitoViewModel r18) {
        /*
            r14 = this;
            java.lang.String r0 = "ditoView"
            r13 = r15
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.lang.String r0 = "nodeTag"
            r8 = r17
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            android.content.Context r6 = r13.getContext()
            java.lang.String r0 = r14.nodeBackgroundColor
            if (r0 == 0) goto Ldf
            int r0 = r0.length()
            if (r0 == 0) goto Ldf
            java.lang.String r1 = r14.nodeBackgroundColor
        L1d:
            r2 = 0
            java.lang.String r4 = "context"
            r3 = r16
            if (r3 == 0) goto L3b
            java.lang.Object r0 = r3.get(r1)
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L3b
            java.lang.String r0 = X.C1910160zhL.LIZ(r6, r0)
            if (r0 == 0) goto L3b
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r4)
            android.graphics.drawable.Drawable r11 = X.C1910160zhL.LIZIZ(r6, r0)
            if (r11 != 0) goto L44
        L3b:
            if (r1 == 0) goto Ldc
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r4)
            android.graphics.drawable.Drawable r11 = X.C1910160zhL.LIZIZ(r6, r1)
        L44:
            java.lang.String r0 = r14.linearGradient
            if (r0 == 0) goto Ld9
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r4)
            android.graphics.drawable.Drawable r12 = X.C1910160zhL.LIZJ(r6, r0, r3)
        L4f:
            java.lang.String r3 = r14.imageUrl
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r6, r4)
            if (r3 == 0) goto Ld1
            int r0 = r3.length()
            if (r0 == 0) goto Ld1
            com.bytedance.locallife.dito.Dito r0 = com.bytedance.locallife.dito.Dito.LIZ
            X.0zi0 r1 = com.bytedance.locallife.dito.Dito.LIZ()
            java.lang.Class<X.0zhH> r0 = X.InterfaceC1910120zhH.class
            java.lang.Object r0 = r1.LIZ(r0)
            X.0zhH r0 = (X.InterfaceC1910120zhH) r0
            if (r0 == 0) goto Lc9
            android.graphics.Bitmap r3 = r0.LIZ(r3)
            if (r3 == 0) goto Lc9
            kotlin.Pair r5 = new kotlin.Pair
            android.content.res.Resources r2 = r6.getResources()
            java.lang.String r0 = "context.resources"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
            X.0cHO r1 = new X.0cHO
            r1.<init>(r2, r3)
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r5.<init>(r1, r0)
        L87:
            java.lang.Object r0 = r5.getSecond()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Lbe
            java.lang.String r9 = r14.imageUrl
            if (r9 == 0) goto Lbe
            int r0 = r9.length()
            if (r0 == 0) goto Lbe
            android.content.Context r10 = r13.getContext()
            com.bytedance.locallife.dito.Dito r0 = com.bytedance.locallife.dito.Dito.LIZ
            X.0zi0 r1 = com.bytedance.locallife.dito.Dito.LIZ()
            java.lang.Class<X.0zhH> r0 = X.InterfaceC1910120zhH.class
            java.lang.Object r0 = r1.LIZ(r0)
            X.0zhH r0 = (X.InterfaceC1910120zhH) r0
            if (r0 == 0) goto Lbe
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r4)
            X.0zhK r6 = new X.0zhK
            r7 = r18
            r6.<init>()
            r0.LIZIZ(r9, r10, r6)
        Lbe:
            java.lang.Object r0 = r5.getFirst()
            android.graphics.drawable.Drawable r0 = (android.graphics.drawable.Drawable) r0
            android.graphics.drawable.LayerDrawable r0 = com.bytedance.locallife.dito.utils.DitoStyleParser.LIZ(r11, r12, r0)
            return r0
        Lc9:
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r5.<init>(r2, r0)
            goto L87
        Ld1:
            kotlin.Pair r5 = new kotlin.Pair
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r5.<init>(r2, r0)
            goto L87
        Ld9:
            r12 = r2
            goto L4f
        Ldc:
            r11 = r2
            goto L44
        Ldf:
            java.lang.String r1 = r14.backgroundColor
            goto L1d
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.locallife.dito.data.DitoStyle.getBackground(android.view.View, java.util.Map, java.lang.String, com.bytedance.locallife.dito.core.viewmodel.DitoViewModel):android.graphics.drawable.Drawable");
    }

    public DitoStyle(boolean z, String str, String str2, String str3, List<Float> list, List<Float> list2, List<Float> list3, String str4, String str5, String str6, Object obj, boolean z2, ChildViewStick childViewStick) {
        this.isStick = z;
        this.floatGravity = str;
        this.backgroundColor = str2;
        this.nodeBackgroundColor = str3;
        this.margin = list;
        this.padding = list2;
        this.cornerRadius = list3;
        this.border = str4;
        this.imageUrl = str5;
        this.linearGradient = str6;
        this.presetHeight = obj;
        this.componentStick = z2;
        this.childViewStick = childViewStick;
    }
}
