package com.ss.android.ugc.aweme.external;

import X.C2193301Alx;
import android.os.Parcel;
import android.os.Parcelable;
import com.ss.android.ugc.aweme.dsp.luna.MiniLunaEnterData;
import com.ss.android.ugc.aweme.external.MobParam;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public final class MobParam implements Parcelable {
    public static final C2193301Alx CREATOR = new Parcelable.Creator<MobParam>() { // from class: X.1Alx
        @Override // android.os.Parcelable.Creator
        public final MobParam[] newArray(int i) {
            return new MobParam[i];
        }

        @Override // android.os.Parcelable.Creator
        public final MobParam createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new MobParam(parcel);
        }
    };
    public String actionSheetName;
    public String enterFrom;
    public String enterMethod;
    public HashMap<String, String> extra;
    public String isEmpty;
    public MiniLunaEnterData miniLunaEnterData;
    public String pageName;
    public String previousPage;
    public String queueName;
    public String sceneName;
    public long startTime;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public final String getActionSheetName() {
        return this.actionSheetName;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final HashMap<String, String> getExtra() {
        return this.extra;
    }

    public final MiniLunaEnterData getMiniLunaEnterData() {
        return this.miniLunaEnterData;
    }

    public final String getPageName() {
        return this.pageName;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final String getQueueName() {
        return this.queueName;
    }

    public final String getSceneName() {
        return this.sceneName;
    }

    public final long getStartTime() {
        return this.startTime;
    }

    public final String isEmpty() {
        return this.isEmpty;
    }

    public MobParam() {
        this.pageName = "";
        this.enterFrom = "";
        this.sceneName = "";
        this.enterMethod = "";
        this.queueName = "";
        this.startTime = System.currentTimeMillis();
        this.actionSheetName = "";
        this.previousPage = "";
        this.isEmpty = "0";
        this.extra = new HashMap<>();
    }

    public final MobParam buildMiniLunaEnterData(MiniLunaEnterData miniLunaEnterData) {
        this.miniLunaEnterData = miniLunaEnterData;
        return this;
    }

    public final MobParam buildStartTime(long j) {
        this.startTime = j;
        return this;
    }

    public final void setMiniLunaEnterData(MiniLunaEnterData miniLunaEnterData) {
        this.miniLunaEnterData = miniLunaEnterData;
    }

    public final void setStartTime(long j) {
        this.startTime = j;
    }

    public final MobParam buildActionSheetName(String actionSheetName) {
        Intrinsics.checkNotNullParameter(actionSheetName, "actionSheetName");
        this.actionSheetName = actionSheetName;
        return this;
    }

    public final MobParam buildEnterFrom(String enterFrom) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        this.enterFrom = enterFrom;
        return this;
    }

    public final MobParam buildEnterMethod(String enterMethod) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.enterMethod = enterMethod;
        return this;
    }

    public final MobParam buildExtra(HashMap<String, String> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.extra = extra;
        return this;
    }

    public final MobParam buildIsEmpty(String isEmpty) {
        Intrinsics.checkNotNullParameter(isEmpty, "isEmpty");
        this.isEmpty = isEmpty;
        return this;
    }

    public final MobParam buildPageName(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.pageName = pageName;
        return this;
    }

    public final MobParam buildPreviousPage(String previousPage) {
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        this.previousPage = previousPage;
        return this;
    }

    public final MobParam buildQueueName(String queueName) {
        Intrinsics.checkNotNullParameter(queueName, "queueName");
        this.queueName = queueName;
        return this;
    }

    public final MobParam buildSceneName(String sceneName) {
        Intrinsics.checkNotNullParameter(sceneName, "sceneName");
        this.sceneName = sceneName;
        return this;
    }

    public final void setActionSheetName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.actionSheetName = str;
    }

    public final void setEmpty(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.isEmpty = str;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterMethod = str;
    }

    public final void setExtra(HashMap<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.extra = map;
    }

    public final void setPageName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.pageName = str;
    }

    public final void setPreviousPage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.previousPage = str;
    }

    public final void setQueueName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.queueName = str;
    }

    public final void setSceneName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sceneName = str;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MobParam(Parcel parcel) {
        this();
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        String string = parcel.readString();
        this.pageName = string == null ? "" : string;
        String string2 = parcel.readString();
        this.enterFrom = string2 == null ? "" : string2;
        String string3 = parcel.readString();
        this.sceneName = string3 == null ? "" : string3;
        String string4 = parcel.readString();
        this.enterMethod = string4 == null ? "" : string4;
        String string5 = parcel.readString();
        this.queueName = string5 == null ? "" : string5;
        this.startTime = parcel.readLong();
        String string6 = parcel.readString();
        this.actionSheetName = string6 == null ? "" : string6;
        String string7 = parcel.readString();
        this.previousPage = string7 == null ? "" : string7;
        this.miniLunaEnterData = (MiniLunaEnterData) parcel.readParcelable(MiniLunaEnterData.class.getClassLoader());
        String string8 = parcel.readString();
        this.isEmpty = string8 != null ? string8 : "";
        parcel.readMap(this.extra, HashMap.class.getClassLoader());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        Intrinsics.checkNotNullParameter(parcel, "parcel");
        parcel.writeString(this.pageName);
        parcel.writeString(this.enterFrom);
        parcel.writeString(this.sceneName);
        parcel.writeString(this.enterMethod);
        parcel.writeString(this.queueName);
        parcel.writeLong(this.startTime);
        parcel.writeString(this.actionSheetName);
        parcel.writeString(this.previousPage);
        parcel.writeParcelable(this.miniLunaEnterData, i);
        parcel.writeString(this.isEmpty);
        parcel.writeMap(this.extra);
    }
}
