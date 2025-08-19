package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring;

import X.C05I4;
import X.C0KVA;
import android.graphics.drawable.Drawable;
import android.view.View;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class FacialState extends C05I4 {
    public final String btnBg;
    public final Drawable btnBgDefault;
    public final String btnText;
    public final Float btnTextAlpha;
    public final Integer btnTextColor;
    public final String contentBg;
    public final Drawable contentBgDefault;
    public final C0KVA icon;
    public final String iconDefault;
    public final boolean isDarkMode;
    public final Function0<Unit> mobAttachCallback;
    public final Function2<View, SessionInfo, Unit> onCardClick;
    public final String subNameTitle;
    public final String subTitle;
    public final String title;

    public final FacialState copy(boolean z, C0KVA c0kva, String str, String str2, Drawable drawable, String str3, String str4, String str5, String str6, Integer num, Float f, String str7, Drawable drawable2, Function2<? super View, ? super SessionInfo, Unit> function2, Function0<Unit> function0) {
        return new FacialState(z, c0kva, str, str2, drawable, str3, str4, str5, str6, num, f, str7, drawable2, function2, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FacialState)) {
            return false;
        }
        FacialState facialState = (FacialState) obj;
        return this.isDarkMode == facialState.isDarkMode && Intrinsics.areEqual(this.icon, facialState.icon) && Intrinsics.areEqual(this.iconDefault, facialState.iconDefault) && Intrinsics.areEqual(this.contentBg, facialState.contentBg) && Intrinsics.areEqual(this.contentBgDefault, facialState.contentBgDefault) && Intrinsics.areEqual(this.title, facialState.title) && Intrinsics.areEqual(this.subNameTitle, facialState.subNameTitle) && Intrinsics.areEqual(this.subTitle, facialState.subTitle) && Intrinsics.areEqual(this.btnText, facialState.btnText) && Intrinsics.areEqual(this.btnTextColor, facialState.btnTextColor) && Intrinsics.areEqual((Object) this.btnTextAlpha, (Object) facialState.btnTextAlpha) && Intrinsics.areEqual(this.btnBg, facialState.btnBg) && Intrinsics.areEqual(this.btnBgDefault, facialState.btnBgDefault) && Intrinsics.areEqual(this.onCardClick, facialState.onCardClick) && Intrinsics.areEqual(this.mobAttachCallback, facialState.mobAttachCallback);
    }

    public int hashCode() {
        int i = (this.isDarkMode ? 1231 : 1237) * 31;
        C0KVA c0kva = this.icon;
        int iHashCode = (i + (c0kva == null ? 0 : c0kva.hashCode())) * 31;
        String str = this.iconDefault;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.contentBg;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Drawable drawable = this.contentBgDefault;
        int iHashCode4 = (iHashCode3 + (drawable == null ? 0 : drawable.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.subNameTitle;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.subTitle;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.btnText;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Integer num = this.btnTextColor;
        int iHashCode9 = (iHashCode8 + (num == null ? 0 : num.hashCode())) * 31;
        Float f = this.btnTextAlpha;
        int iHashCode10 = (iHashCode9 + (f == null ? 0 : f.hashCode())) * 31;
        String str7 = this.btnBg;
        int iHashCode11 = (iHashCode10 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Drawable drawable2 = this.btnBgDefault;
        int iHashCode12 = (iHashCode11 + (drawable2 == null ? 0 : drawable2.hashCode())) * 31;
        Function2<View, SessionInfo, Unit> function2 = this.onCardClick;
        int iHashCode13 = (iHashCode12 + (function2 == null ? 0 : function2.hashCode())) * 31;
        Function0<Unit> function0 = this.mobAttachCallback;
        return iHashCode13 + (function0 != null ? function0.hashCode() : 0);
    }

    public final String getBtnBg() {
        return this.btnBg;
    }

    public final Drawable getBtnBgDefault() {
        return this.btnBgDefault;
    }

    public final String getBtnText() {
        return this.btnText;
    }

    public final Float getBtnTextAlpha() {
        return this.btnTextAlpha;
    }

    public final Integer getBtnTextColor() {
        return this.btnTextColor;
    }

    public final String getContentBg() {
        return this.contentBg;
    }

    public final Drawable getContentBgDefault() {
        return this.contentBgDefault;
    }

    public final C0KVA getIcon() {
        return this.icon;
    }

    public final String getIconDefault() {
        return this.iconDefault;
    }

    public final Function0<Unit> getMobAttachCallback() {
        return this.mobAttachCallback;
    }

    public final Function2<View, SessionInfo, Unit> getOnCardClick() {
        return this.onCardClick;
    }

    public final String getSubNameTitle() {
        return this.subNameTitle;
    }

    public final String getSubTitle() {
        return this.subTitle;
    }

    public final String getTitle() {
        return this.title;
    }

    public final boolean isDarkMode() {
        return this.isDarkMode;
    }

    public FacialState() {
        this(false, null, null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public String toString() {
        return "icon = " + this.icon + ", iconDefault = " + this.iconDefault + ", contentBg = " + this.contentBg + ", contentBgDefault = " + this.contentBgDefault + ", title = " + this.title + ", subNameTitle = " + this.subNameTitle + ", subTitle = " + this.subTitle + ", btnText = " + this.btnText + ", btnTextColor = " + this.btnTextColor + ", btnTextAlpha = " + this.btnTextAlpha + ", btnBg = " + this.btnBg + ", btnBgDefault = " + this.btnBgDefault + ", ";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public FacialState(boolean z, C0KVA c0kva, String str, String str2, Drawable drawable, String str3, String str4, String str5, String str6, Integer num, Float f, String str7, Drawable drawable2, Function2<? super View, ? super SessionInfo, Unit> function2, Function0<Unit> function0) {
        this.isDarkMode = z;
        this.icon = c0kva;
        this.iconDefault = str;
        this.contentBg = str2;
        this.contentBgDefault = drawable;
        this.title = str3;
        this.subNameTitle = str4;
        this.subTitle = str5;
        this.btnText = str6;
        this.btnTextColor = num;
        this.btnTextAlpha = f;
        this.btnBg = str7;
        this.btnBgDefault = drawable2;
        this.onCardClick = function2;
        this.mobAttachCallback = function0;
    }
}
