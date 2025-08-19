package com.ss.android.ugc.aweme.im.business.chat.msgcell.common.content.root.sharevideo;

import X.C05I4;
import X.C0MFH;
import X.C1746200vQt;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes29.dex */
public final class CoverState extends C05I4 {
    public final String callerId;
    public final C0MFH clickListener;
    public final String diggText;
    public final String hotSpotTag;
    public final Integer pictureIconDrawable;
    public final int pictureIconVisibility;
    public final Integer placeHolderDrawable;
    public final int playIconVisibility;
    public final C1746200vQt preloadData;
    public final Function0<Unit> reportCallback;
    public final Integer typeForMob;
    public final UrlModel urlModel;

    public final CoverState copy(Function0<Unit> function0, C1746200vQt c1746200vQt, UrlModel urlModel, String callerId, String str, int i, int i2, Integer num, Integer num2, String str2, Integer num3, C0MFH c0mfh) {
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        return new CoverState(function0, c1746200vQt, urlModel, callerId, str, i, i2, num, num2, str2, num3, c0mfh);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CoverState)) {
            return false;
        }
        CoverState coverState = (CoverState) obj;
        return Intrinsics.areEqual(this.reportCallback, coverState.reportCallback) && Intrinsics.areEqual(this.preloadData, coverState.preloadData) && Intrinsics.areEqual(this.urlModel, coverState.urlModel) && Intrinsics.areEqual(this.callerId, coverState.callerId) && Intrinsics.areEqual(this.hotSpotTag, coverState.hotSpotTag) && this.playIconVisibility == coverState.playIconVisibility && this.pictureIconVisibility == coverState.pictureIconVisibility && Intrinsics.areEqual(this.pictureIconDrawable, coverState.pictureIconDrawable) && Intrinsics.areEqual(this.placeHolderDrawable, coverState.placeHolderDrawable) && Intrinsics.areEqual(this.diggText, coverState.diggText) && Intrinsics.areEqual(this.typeForMob, coverState.typeForMob) && Intrinsics.areEqual(this.clickListener, coverState.clickListener);
    }

    public int hashCode() {
        Function0<Unit> function0 = this.reportCallback;
        int iHashCode = (function0 == null ? 0 : function0.hashCode()) * 31;
        C1746200vQt c1746200vQt = this.preloadData;
        int iHashCode2 = (iHashCode + (c1746200vQt == null ? 0 : c1746200vQt.hashCode())) * 31;
        UrlModel urlModel = this.urlModel;
        int iHashCode3 = (((iHashCode2 + (urlModel == null ? 0 : urlModel.hashCode())) * 31) + this.callerId.hashCode()) * 31;
        String str = this.hotSpotTag;
        int iHashCode4 = (((((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.playIconVisibility) * 31) + this.pictureIconVisibility) * 31;
        Integer num = this.pictureIconDrawable;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.placeHolderDrawable;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.diggText;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num3 = this.typeForMob;
        int iHashCode8 = (iHashCode7 + (num3 == null ? 0 : num3.hashCode())) * 31;
        C0MFH c0mfh = this.clickListener;
        return iHashCode8 + (c0mfh != null ? c0mfh.hashCode() : 0);
    }

    public String toString() {
        return "CoverState(reportCallback=" + this.reportCallback + ", preloadData=" + this.preloadData + ", urlModel=" + this.urlModel + ", callerId=" + this.callerId + ", hotSpotTag=" + this.hotSpotTag + ", playIconVisibility=" + this.playIconVisibility + ", pictureIconVisibility=" + this.pictureIconVisibility + ", pictureIconDrawable=" + this.pictureIconDrawable + ", placeHolderDrawable=" + this.placeHolderDrawable + ", diggText=" + this.diggText + ", typeForMob=" + this.typeForMob + ", clickListener=" + this.clickListener + ')';
    }

    public final String getCallerId() {
        return this.callerId;
    }

    public final C0MFH getClickListener() {
        return this.clickListener;
    }

    public final String getDiggText() {
        return this.diggText;
    }

    public final String getHotSpotTag() {
        return this.hotSpotTag;
    }

    public final Integer getPictureIconDrawable() {
        return this.pictureIconDrawable;
    }

    public final int getPictureIconVisibility() {
        return this.pictureIconVisibility;
    }

    public final Integer getPlaceHolderDrawable() {
        return this.placeHolderDrawable;
    }

    public final int getPlayIconVisibility() {
        return this.playIconVisibility;
    }

    public final C1746200vQt getPreloadData() {
        return this.preloadData;
    }

    public final Function0<Unit> getReportCallback() {
        return this.reportCallback;
    }

    public final Integer getTypeForMob() {
        return this.typeForMob;
    }

    public final UrlModel getUrlModel() {
        return this.urlModel;
    }

    public CoverState() {
        this(null, null, null, "", null, 8, 8, null, null, null, null, null);
    }

    public CoverState(Function0<Unit> function0, C1746200vQt c1746200vQt, UrlModel urlModel, String callerId, String str, int i, int i2, Integer num, Integer num2, String str2, Integer num3, C0MFH c0mfh) {
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        this.reportCallback = function0;
        this.preloadData = c1746200vQt;
        this.urlModel = urlModel;
        this.callerId = callerId;
        this.hotSpotTag = str;
        this.playIconVisibility = i;
        this.pictureIconVisibility = i2;
        this.pictureIconDrawable = num;
        this.placeHolderDrawable = num2;
        this.diggText = str2;
        this.typeForMob = num3;
        this.clickListener = c0mfh;
    }
}
