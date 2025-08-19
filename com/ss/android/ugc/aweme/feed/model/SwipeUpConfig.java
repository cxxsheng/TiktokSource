package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes.dex */
public final class SwipeUpConfig implements Serializable, Parcelable {
    public static final Parcelable.Creator<SwipeUpConfig> CREATOR = new C445510HSg(SwipeUpConfig.class);
    public static final Companion Companion = new Companion();

    @SerializedName("background_color")
    public final String backgroundColorStr;

    @SerializedName("distance")
    public final int distance;

    @SerializedName("duration")
    public final long duration;

    @SerializedName("swipe_action")
    public final int swipeAction;

    @SerializedName("swipe_tap_action")
    public final int tabAction;

    @SerializedName("text")
    public final String text;

    public static final class Companion {
    }

    public final SwipeUpConfig copy(int i, int i2, int i3, String str, long j, String str2) {
        return new SwipeUpConfig(i, i2, i3, str, j, str2);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SwipeUpConfig)) {
            return false;
        }
        SwipeUpConfig swipeUpConfig = (SwipeUpConfig) obj;
        return this.distance == swipeUpConfig.distance && this.swipeAction == swipeUpConfig.swipeAction && this.tabAction == swipeUpConfig.tabAction && Intrinsics.areEqual(this.text, swipeUpConfig.text) && this.duration == swipeUpConfig.duration && Intrinsics.areEqual(this.backgroundColorStr, swipeUpConfig.backgroundColorStr);
    }

    public int hashCode() {
        int i = ((((this.distance * 31) + this.swipeAction) * 31) + this.tabAction) * 31;
        String str = this.text;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.duration;
        int i2 = (((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.backgroundColorStr;
        return i2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SwipeUpConfig(distance=");
        sb.append(this.distance);
        sb.append(", swipeAction=");
        sb.append(this.swipeAction);
        sb.append(", tabAction=");
        sb.append(this.tabAction);
        sb.append(", text=");
        sb.append(this.text);
        sb.append(", duration=");
        sb.append(this.duration);
        sb.append(", backgroundColorStr=");
        sb.append(this.backgroundColorStr);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeInt(this.distance);
        parcel.writeInt(this.swipeAction);
        parcel.writeInt(this.tabAction);
        parcel.writeString(this.text);
        parcel.writeLong(this.duration);
        parcel.writeString(this.backgroundColorStr);
    }

    public final String getBackgroundColorStr() {
        return this.backgroundColorStr;
    }

    public final int getDistance() {
        return this.distance;
    }

    public final long getDuration() {
        return this.duration;
    }

    public final int getSwipeAction() {
        return this.swipeAction;
    }

    public final int getTabAction() {
        return this.tabAction;
    }

    public final String getText() {
        return this.text;
    }

    public SwipeUpConfig() {
        this(6, 0, 0, null, -1L, null);
    }

    public final int getBackgroundColor() {
        String strRelease;
        Object objCreateFailure;
        String str = this.backgroundColorStr;
        if (str == null || StringsKt__StringsKt.isBlank(str)) {
            return 0;
        }
        Object obj = null;
        if (StringsKt__StringsJVMKt.startsWith$default(this.backgroundColorStr, "#", false, 2, null)) {
            strRelease = this.backgroundColorStr;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append('#');
            sb.append(this.backgroundColorStr);
            strRelease = StringBuilderCache.release(sb);
        }
        try {
            objCreateFailure = Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(strRelease));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.mo.swi27", "gbacol", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj = objCreateFailure;
        }
        Integer num = (Integer) obj;
        if (num == null) {
            return 0;
        }
        return num.intValue();
    }

    public SwipeUpConfig(Parcel parcel) {
        this(6, 0, 0, null, -1L, null);
        this.distance = parcel.readInt();
        this.swipeAction = parcel.readInt();
        this.tabAction = parcel.readInt();
        this.text = parcel.readString();
        this.duration = parcel.readLong();
        this.backgroundColorStr = parcel.readString();
    }

    public SwipeUpConfig(int i, int i2, int i3, String str, long j, String str2) {
        this.distance = i;
        this.swipeAction = i2;
        this.tabAction = i3;
        this.text = str;
        this.duration = j;
        this.backgroundColorStr = str2;
    }
}
