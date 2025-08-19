package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.spring.outshare;

import X.C05I4;
import android.view.View;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class BackFlowState extends C05I4 {
    public final Function0<Unit> attachCallback;
    public final Integer btnColor;
    public final String btnText;
    public final Integer btnTextColor;
    public final Integer cardColor;
    public final String icon;
    public final Function1<View, Unit> joinClick;
    public Integer noticeBg;
    public final Integer noticeColor;
    public final String noticeText;
    public final String title;

    public final BackFlowState copy(String str, String str2, String str3, String str4, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Function1<? super View, Unit> function1, Function0<Unit> function0) {
        return new BackFlowState(str, str2, str3, str4, num, num2, num3, num4, num5, function1, function0);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BackFlowState)) {
            return false;
        }
        BackFlowState backFlowState = (BackFlowState) obj;
        return Intrinsics.areEqual(this.noticeText, backFlowState.noticeText) && Intrinsics.areEqual(this.icon, backFlowState.icon) && Intrinsics.areEqual(this.title, backFlowState.title) && Intrinsics.areEqual(this.btnText, backFlowState.btnText) && Intrinsics.areEqual(this.noticeColor, backFlowState.noticeColor) && Intrinsics.areEqual(this.noticeBg, backFlowState.noticeBg) && Intrinsics.areEqual(this.cardColor, backFlowState.cardColor) && Intrinsics.areEqual(this.btnTextColor, backFlowState.btnTextColor) && Intrinsics.areEqual(this.btnColor, backFlowState.btnColor) && Intrinsics.areEqual(this.joinClick, backFlowState.joinClick) && Intrinsics.areEqual(this.attachCallback, backFlowState.attachCallback);
    }

    public int hashCode() {
        String str = this.noticeText;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.icon;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.btnText;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.noticeColor;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.noticeBg;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.cardColor;
        int iHashCode7 = (iHashCode6 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.btnTextColor;
        int iHashCode8 = (iHashCode7 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.btnColor;
        int iHashCode9 = (iHashCode8 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Function1<View, Unit> function1 = this.joinClick;
        int iHashCode10 = (iHashCode9 + (function1 == null ? 0 : function1.hashCode())) * 31;
        Function0<Unit> function0 = this.attachCallback;
        return iHashCode10 + (function0 != null ? function0.hashCode() : 0);
    }

    public String toString() {
        return "BackFlowState(noticeText=" + this.noticeText + ", icon=" + this.icon + ", title=" + this.title + ", btnText=" + this.btnText + ", noticeColor=" + this.noticeColor + ", noticeBg=" + this.noticeBg + ", cardColor=" + this.cardColor + ", btnTextColor=" + this.btnTextColor + ", btnColor=" + this.btnColor + ", joinClick=" + this.joinClick + ", attachCallback=" + this.attachCallback + ')';
    }

    public final Function0<Unit> getAttachCallback() {
        return this.attachCallback;
    }

    public final Integer getBtnColor() {
        return this.btnColor;
    }

    public final String getBtnText() {
        return this.btnText;
    }

    public final Integer getBtnTextColor() {
        return this.btnTextColor;
    }

    public final Integer getCardColor() {
        return this.cardColor;
    }

    public final String getIcon() {
        return this.icon;
    }

    public final Function1<View, Unit> getJoinClick() {
        return this.joinClick;
    }

    public final Integer getNoticeBg() {
        return this.noticeBg;
    }

    public final Integer getNoticeColor() {
        return this.noticeColor;
    }

    public final String getNoticeText() {
        return this.noticeText;
    }

    public final String getTitle() {
        return this.title;
    }

    public BackFlowState() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public final void setNoticeBg(Integer num) {
        this.noticeBg = num;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public BackFlowState(String str, String str2, String str3, String str4, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Function1<? super View, Unit> function1, Function0<Unit> function0) {
        this.noticeText = str;
        this.icon = str2;
        this.title = str3;
        this.btnText = str4;
        this.noticeColor = num;
        this.noticeBg = num2;
        this.cardColor = num3;
        this.btnTextColor = num4;
        this.btnColor = num5;
        this.joinClick = function1;
        this.attachCallback = function0;
    }
}
