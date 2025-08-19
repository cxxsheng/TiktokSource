package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class TwistInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<TwistInfo> CREATOR = new C445510HSg(TwistInfo.class);

    @SerializedName("acceleration_sensitivity")
    public final float accelerationSensitivity;

    @SerializedName("angular_sensitivity")
    public final float angularSensitivity;

    @SerializedName("animation_alpha")
    public final float animationAlpha;

    @SerializedName("display_delay_time")
    public final long displayDelayTime;

    @SerializedName("first_image_info")
    public final TwistImageInfo firstImageInfo;

    @SerializedName("guide_image_color")
    public final String guideImageColor;

    @SerializedName("guide_image_info")
    public final TwistImageInfo guideImageInfo;

    @SerializedName("guide_image_point")
    public final ResourcePosition guideImagePoint;

    @SerializedName("guide_text")
    public final String guideText;

    @SerializedName("is_bidirection")
    public int isBidirection;

    @SerializedName("live_param")
    public LiveParam liveParam;

    @SerializedName("reset_when_overflow")
    public final int resetWhenOverflow;

    @SerializedName("second_image_info")
    public final TwistImageInfo secondImageInfo;

    @SerializedName("splash_twist_after_ms")
    public final int splashTwistAfterMs;

    @SerializedName("splash_twist_compliance")
    public final SplashTwistCompliance splashTwistCompliance;

    @SerializedName("style_edition")
    public final int styleEdition;

    @SerializedName("third_image_info")
    public final TwistImageInfo thirdImageInfo;

    @SerializedName("tips_line_break_index")
    public final int tipsLineBreakIndex;

    @SerializedName("twist_angle_x")
    public final int twistAngleX;

    @SerializedName("twist_angle_y")
    public final int twistAngleY;

    @SerializedName("twist_angle_z")
    public final int twistAngleZ;

    @SerializedName("twist_click_style")
    public final int twistClickStyle;

    @SerializedName("twist_delay_time")
    public final long twistDelayTime;

    @SerializedName("twist_image_info")
    public final TwistImageInfo twistImageInfo;

    @SerializedName("twist_text")
    public final String twistText;

    public final TwistInfo copy(TwistImageInfo twistImageInfo, TwistImageInfo twistImageInfo2, TwistImageInfo twistImageInfo3, int i, int i2, int i3, int i4, TwistImageInfo twistImageInfo4, String str, TwistImageInfo twistImageInfo5, String str2, String str3, ResourcePosition resourcePosition, long j, int i5, int i6, int i7, SplashTwistCompliance splashTwistCompliance, float f, long j2, float f2, float f3, int i8, int i9, LiveParam liveParam) {
        return new TwistInfo(twistImageInfo, twistImageInfo2, twistImageInfo3, i, i2, i3, i4, twistImageInfo4, str, twistImageInfo5, str2, str3, resourcePosition, j, i5, i6, i7, splashTwistCompliance, f, j2, f2, f3, i8, i9, liveParam);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TwistInfo)) {
            return false;
        }
        TwistInfo twistInfo = (TwistInfo) obj;
        return Intrinsics.areEqual(this.firstImageInfo, twistInfo.firstImageInfo) && Intrinsics.areEqual(this.secondImageInfo, twistInfo.secondImageInfo) && Intrinsics.areEqual(this.thirdImageInfo, twistInfo.thirdImageInfo) && this.styleEdition == twistInfo.styleEdition && this.twistAngleX == twistInfo.twistAngleX && this.twistAngleY == twistInfo.twistAngleY && this.twistAngleZ == twistInfo.twistAngleZ && Intrinsics.areEqual(this.twistImageInfo, twistInfo.twistImageInfo) && Intrinsics.areEqual(this.twistText, twistInfo.twistText) && Intrinsics.areEqual(this.guideImageInfo, twistInfo.guideImageInfo) && Intrinsics.areEqual(this.guideImageColor, twistInfo.guideImageColor) && Intrinsics.areEqual(this.guideText, twistInfo.guideText) && Intrinsics.areEqual(this.guideImagePoint, twistInfo.guideImagePoint) && this.twistDelayTime == twistInfo.twistDelayTime && this.twistClickStyle == twistInfo.twistClickStyle && this.tipsLineBreakIndex == twistInfo.tipsLineBreakIndex && this.splashTwistAfterMs == twistInfo.splashTwistAfterMs && Intrinsics.areEqual(this.splashTwistCompliance, twistInfo.splashTwistCompliance) && Float.compare(this.animationAlpha, twistInfo.animationAlpha) == 0 && this.displayDelayTime == twistInfo.displayDelayTime && Float.compare(this.angularSensitivity, twistInfo.angularSensitivity) == 0 && Float.compare(this.accelerationSensitivity, twistInfo.accelerationSensitivity) == 0 && this.resetWhenOverflow == twistInfo.resetWhenOverflow && this.isBidirection == twistInfo.isBidirection && Intrinsics.areEqual(this.liveParam, twistInfo.liveParam);
    }

    public int hashCode() {
        TwistImageInfo twistImageInfo = this.firstImageInfo;
        int iHashCode = (twistImageInfo == null ? 0 : twistImageInfo.hashCode()) * 31;
        TwistImageInfo twistImageInfo2 = this.secondImageInfo;
        int iHashCode2 = (iHashCode + (twistImageInfo2 == null ? 0 : twistImageInfo2.hashCode())) * 31;
        TwistImageInfo twistImageInfo3 = this.thirdImageInfo;
        int iHashCode3 = (((((((((iHashCode2 + (twistImageInfo3 == null ? 0 : twistImageInfo3.hashCode())) * 31) + this.styleEdition) * 31) + this.twistAngleX) * 31) + this.twistAngleY) * 31) + this.twistAngleZ) * 31;
        TwistImageInfo twistImageInfo4 = this.twistImageInfo;
        int iHashCode4 = (iHashCode3 + (twistImageInfo4 == null ? 0 : twistImageInfo4.hashCode())) * 31;
        String str = this.twistText;
        int iHashCode5 = (iHashCode4 + (str == null ? 0 : str.hashCode())) * 31;
        TwistImageInfo twistImageInfo5 = this.guideImageInfo;
        int iHashCode6 = (iHashCode5 + (twistImageInfo5 == null ? 0 : twistImageInfo5.hashCode())) * 31;
        String str2 = this.guideImageColor;
        int iHashCode7 = (iHashCode6 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.guideText;
        int iHashCode8 = (iHashCode7 + (str3 == null ? 0 : str3.hashCode())) * 31;
        ResourcePosition resourcePosition = this.guideImagePoint;
        int iHashCode9 = resourcePosition == null ? 0 : resourcePosition.hashCode();
        long j = this.twistDelayTime;
        int i = (((((((((iHashCode8 + iHashCode9) * 31) + ((int) (j ^ (j >>> 32)))) * 31) + this.twistClickStyle) * 31) + this.tipsLineBreakIndex) * 31) + this.splashTwistAfterMs) * 31;
        SplashTwistCompliance splashTwistCompliance = this.splashTwistCompliance;
        int iHashCode10 = (((i + (splashTwistCompliance == null ? 0 : splashTwistCompliance.hashCode())) * 31) + Float.floatToIntBits(this.animationAlpha)) * 31;
        long j2 = this.displayDelayTime;
        int iFloatToIntBits = (((((((((iHashCode10 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + Float.floatToIntBits(this.angularSensitivity)) * 31) + Float.floatToIntBits(this.accelerationSensitivity)) * 31) + this.resetWhenOverflow) * 31) + this.isBidirection) * 31;
        LiveParam liveParam = this.liveParam;
        return iFloatToIntBits + (liveParam != null ? liveParam.hashCode() : 0);
    }

    public String toString() {
        return "TwistInfo(firstImageInfo=" + this.firstImageInfo + ", secondImageInfo=" + this.secondImageInfo + ", thirdImageInfo=" + this.thirdImageInfo + ", styleEdition=" + this.styleEdition + ", twistAngleX=" + this.twistAngleX + ", twistAngleY=" + this.twistAngleY + ", twistAngleZ=" + this.twistAngleZ + ", twistImageInfo=" + this.twistImageInfo + ", twistText=" + this.twistText + ", guideImageInfo=" + this.guideImageInfo + ", guideImageColor=" + this.guideImageColor + ", guideText=" + this.guideText + ", guideImagePoint=" + this.guideImagePoint + ", twistDelayTime=" + this.twistDelayTime + ", twistClickStyle=" + this.twistClickStyle + ", tipsLineBreakIndex=" + this.tipsLineBreakIndex + ", splashTwistAfterMs=" + this.splashTwistAfterMs + ", splashTwistCompliance=" + this.splashTwistCompliance + ", animationAlpha=" + this.animationAlpha + ", displayDelayTime=" + this.displayDelayTime + ", angularSensitivity=" + this.angularSensitivity + ", accelerationSensitivity=" + this.accelerationSensitivity + ", resetWhenOverflow=" + this.resetWhenOverflow + ", isBidirection=" + this.isBidirection + ", liveParam=" + this.liveParam + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.firstImageInfo, i);
        parcel.writeParcelable(this.secondImageInfo, i);
        parcel.writeParcelable(this.thirdImageInfo, i);
        parcel.writeInt(this.styleEdition);
        parcel.writeInt(this.twistAngleX);
        parcel.writeInt(this.twistAngleY);
        parcel.writeInt(this.twistAngleZ);
        parcel.writeParcelable(this.twistImageInfo, i);
        parcel.writeString(this.twistText);
        parcel.writeParcelable(this.guideImageInfo, i);
        parcel.writeString(this.guideImageColor);
        parcel.writeString(this.guideText);
        parcel.writeParcelable(this.guideImagePoint, i);
        parcel.writeLong(this.twistDelayTime);
        parcel.writeInt(this.twistClickStyle);
        parcel.writeInt(this.tipsLineBreakIndex);
        parcel.writeInt(this.splashTwistAfterMs);
        parcel.writeParcelable(this.splashTwistCompliance, i);
        parcel.writeFloat(this.animationAlpha);
        parcel.writeLong(this.displayDelayTime);
        parcel.writeFloat(this.angularSensitivity);
        parcel.writeFloat(this.accelerationSensitivity);
        parcel.writeInt(this.resetWhenOverflow);
        parcel.writeInt(this.isBidirection);
        parcel.writeParcelable(this.liveParam, i);
    }

    /* loaded from: classes16.dex */
    public static final class LiveParam implements Serializable, Parcelable {
        public static final Parcelable.Creator<LiveParam> CREATOR = new C445510HSg(LiveParam.class);

        @SerializedName("live_button_text")
        public final String buttonText;

        @SerializedName("live_time_period")
        public final List<LiveTimeInfo> timeList;

        public final LiveParam copy(List<LiveTimeInfo> list, String str) {
            return new LiveParam(list, str);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LiveParam)) {
                return false;
            }
            LiveParam liveParam = (LiveParam) obj;
            return Intrinsics.areEqual(this.timeList, liveParam.timeList) && Intrinsics.areEqual(this.buttonText, liveParam.buttonText);
        }

        public int hashCode() {
            List<LiveTimeInfo> list = this.timeList;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            String str = this.buttonText;
            return iHashCode + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LiveParam(timeList=");
            sb.append(this.timeList);
            sb.append(", buttonText=");
            sb.append(this.buttonText);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeTypedList(this.timeList);
            parcel.writeString(this.buttonText);
        }

        public final String getButtonText() {
            return this.buttonText;
        }

        public final List<LiveTimeInfo> getTimeList() {
            return this.timeList;
        }

        public LiveParam() {
            this(null, null);
        }

        public LiveParam(Parcel parcel) {
            this(null, null);
            this.timeList = parcel.createTypedArrayList(LiveTimeInfo.CREATOR);
            this.buttonText = parcel.readString();
        }

        public LiveParam(List<LiveTimeInfo> list, String str) {
            this.timeList = list;
            this.buttonText = str;
        }
    }

    /* loaded from: classes16.dex */
    public static final class LiveTimeInfo implements Serializable, Parcelable {
        public static final Parcelable.Creator<LiveTimeInfo> CREATOR = new C445510HSg(LiveTimeInfo.class);

        @SerializedName("end_time")
        public long end;

        @SerializedName("start_time")
        public long start;

        public final Object[] LIZ() {
            return new Object[]{Long.valueOf(this.start), Long.valueOf(this.end)};
        }

        public final LiveTimeInfo copy(long j, long j2) {
            return new LiveTimeInfo(j, j2);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof LiveTimeInfo) {
                return CheckNpe.checkEqual(((LiveTimeInfo) obj).LIZ(), LIZ());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(LIZ());
        }

        public String toString() {
            return CheckNpe.toStringFormat("TwistInfo$LiveTimeInfo:%s,%s", LIZ());
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.start);
            parcel.writeLong(this.end);
        }

        public final long getEnd() {
            return this.end;
        }

        public final long getStart() {
            return this.start;
        }

        public LiveTimeInfo() {
            this(0L, 0L);
        }

        public final void setEnd(long j) {
            this.end = j;
        }

        public final void setStart(long j) {
            this.start = j;
        }

        public LiveTimeInfo(Parcel parcel) {
            this(0L, 0L);
            this.start = parcel.readLong();
            this.end = parcel.readLong();
        }

        public LiveTimeInfo(long j, long j2) {
            this.start = j;
            this.end = j2;
        }
    }

    /* loaded from: classes33.dex */
    public static final class ResourcePosition implements Serializable, Parcelable {
        public static final Parcelable.Creator<ResourcePosition> CREATOR = new C445510HSg(ResourcePosition.class);

        @SerializedName("center_x")
        public float centerX;

        @SerializedName("center_y")
        public float centerY;

        public final Object[] LIZ() {
            return new Object[]{Float.valueOf(this.centerX), Float.valueOf(this.centerY)};
        }

        public final ResourcePosition copy(float f, float f2) {
            return new ResourcePosition(f, f2);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof ResourcePosition) {
                return CheckNpe.checkEqual(((ResourcePosition) obj).LIZ(), LIZ());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(LIZ());
        }

        public String toString() {
            return CheckNpe.toStringFormat("TwistInfo$ResourcePosition:%s,%s", LIZ());
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeFloat(this.centerX);
            parcel.writeFloat(this.centerY);
        }

        public final float getCenterX() {
            return this.centerX;
        }

        public final float getCenterY() {
            return this.centerY;
        }

        public ResourcePosition() {
            this(0.0f, 0.0f);
        }

        public final void setCenterX(float f) {
            this.centerX = f;
        }

        public final void setCenterY(float f) {
            this.centerY = f;
        }

        public ResourcePosition(Parcel parcel) {
            this(0.0f, 0.0f);
            this.centerX = parcel.readFloat();
            this.centerY = parcel.readFloat();
        }

        public ResourcePosition(float f, float f2) {
            this.centerX = f;
            this.centerY = f2;
        }
    }

    /* loaded from: classes12.dex */
    public static final class SplashTwistCompliance implements Serializable, Parcelable {
        public static final Parcelable.Creator<SplashTwistCompliance> CREATOR = new C445510HSg(SplashTwistCompliance.class);

        @SerializedName("twist_count")
        public final int twistCount;

        @SerializedName("twist_time_ms")
        public final int twistTimeMs;

        @SerializedName("type")
        public final int type;

        public final Object[] LIZ() {
            return new Object[]{Integer.valueOf(this.type), Integer.valueOf(this.twistCount), Integer.valueOf(this.twistTimeMs)};
        }

        public final SplashTwistCompliance copy(int i, int i2, int i3) {
            return new SplashTwistCompliance(i, i2, i3);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof SplashTwistCompliance) {
                return CheckNpe.checkEqual(((SplashTwistCompliance) obj).LIZ(), LIZ());
            }
            return false;
        }

        public int hashCode() {
            return Objects.hash(LIZ());
        }

        public String toString() {
            return CheckNpe.toStringFormat("TwistInfo$SplashTwistCompliance:%s,%s,%s", LIZ());
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.type);
            parcel.writeInt(this.twistCount);
            parcel.writeInt(this.twistTimeMs);
        }

        public final int getTwistCount() {
            return this.twistCount;
        }

        public final int getTwistTimeMs() {
            return this.twistTimeMs;
        }

        public final int getType() {
            return this.type;
        }

        public SplashTwistCompliance() {
            this(0, -1, -1);
        }

        public SplashTwistCompliance(Parcel parcel) {
            this(0, -1, -1);
            this.type = parcel.readInt();
            this.twistCount = parcel.readInt();
            this.twistTimeMs = parcel.readInt();
        }

        public SplashTwistCompliance(int i, int i2, int i3) {
            this.type = i;
            this.twistCount = i2;
            this.twistTimeMs = i3;
        }
    }

    /* loaded from: classes12.dex */
    public static final class TwistImageInfo implements Serializable, Parcelable {
        public static final Parcelable.Creator<TwistImageInfo> CREATOR = new C445510HSg(TwistImageInfo.class);

        @SerializedName("height")
        public final int height;

        @SerializedName("uri")
        public final String uri;

        @SerializedName("url_list")
        public final List<String> urlList;

        @SerializedName("width")
        public final int width;

        public final TwistImageInfo copy(List<String> list, String str, int i, int i2) {
            return new TwistImageInfo(list, str, i, i2);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TwistImageInfo)) {
                return false;
            }
            TwistImageInfo twistImageInfo = (TwistImageInfo) obj;
            return Intrinsics.areEqual(this.urlList, twistImageInfo.urlList) && Intrinsics.areEqual(this.uri, twistImageInfo.uri) && this.width == twistImageInfo.width && this.height == twistImageInfo.height;
        }

        public int hashCode() {
            List<String> list = this.urlList;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            String str = this.uri;
            return ((((iHashCode + (str != null ? str.hashCode() : 0)) * 31) + this.width) * 31) + this.height;
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TwistImageInfo(urlList=");
            sb.append(this.urlList);
            sb.append(", uri=");
            sb.append(this.uri);
            sb.append(", width=");
            sb.append(this.width);
            sb.append(", height=");
            sb.append(this.height);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeStringList(this.urlList);
            parcel.writeString(this.uri);
            parcel.writeInt(this.width);
            parcel.writeInt(this.height);
        }

        public final int getHeight() {
            return this.height;
        }

        public final String getUri() {
            return this.uri;
        }

        public final List<String> getUrlList() {
            return this.urlList;
        }

        public final int getWidth() {
            return this.width;
        }

        public TwistImageInfo() {
            this(null, null, BalanceExecutionNormalLow.ID, BalanceExecutionNormalLow.ID);
        }

        public TwistImageInfo(Parcel parcel) {
            this(null, null, BalanceExecutionNormalLow.ID, BalanceExecutionNormalLow.ID);
            this.urlList = parcel.createStringArrayList();
            this.uri = parcel.readString();
            this.width = parcel.readInt();
            this.height = parcel.readInt();
        }

        public TwistImageInfo(List<String> list, String str, int i, int i2) {
            this.urlList = list;
            this.uri = str;
            this.width = i;
            this.height = i2;
        }
    }

    public final float getAccelerationSensitivity() {
        return this.accelerationSensitivity;
    }

    public final float getAngularSensitivity() {
        return this.angularSensitivity;
    }

    public final float getAnimationAlpha() {
        return this.animationAlpha;
    }

    public final long getDisplayDelayTime() {
        return this.displayDelayTime;
    }

    public final TwistImageInfo getFirstImageInfo() {
        return this.firstImageInfo;
    }

    public final String getGuideImageColor() {
        return this.guideImageColor;
    }

    public final TwistImageInfo getGuideImageInfo() {
        return this.guideImageInfo;
    }

    public final ResourcePosition getGuideImagePoint() {
        return this.guideImagePoint;
    }

    public final String getGuideText() {
        return this.guideText;
    }

    public final LiveParam getLiveParam() {
        return this.liveParam;
    }

    public final int getResetWhenOverflow() {
        return this.resetWhenOverflow;
    }

    public final TwistImageInfo getSecondImageInfo() {
        return this.secondImageInfo;
    }

    public final int getSplashTwistAfterMs() {
        return this.splashTwistAfterMs;
    }

    public final SplashTwistCompliance getSplashTwistCompliance() {
        return this.splashTwistCompliance;
    }

    public final int getStyleEdition() {
        return this.styleEdition;
    }

    public final TwistImageInfo getThirdImageInfo() {
        return this.thirdImageInfo;
    }

    public final int getTipsLineBreakIndex() {
        return this.tipsLineBreakIndex;
    }

    public final int getTwistAngleX() {
        return this.twistAngleX;
    }

    public final int getTwistAngleY() {
        return this.twistAngleY;
    }

    public final int getTwistAngleZ() {
        return this.twistAngleZ;
    }

    public final int getTwistClickStyle() {
        return this.twistClickStyle;
    }

    public final long getTwistDelayTime() {
        return this.twistDelayTime;
    }

    public final TwistImageInfo getTwistImageInfo() {
        return this.twistImageInfo;
    }

    public final String getTwistText() {
        return this.twistText;
    }

    public final int isBidirection() {
        return this.isBidirection;
    }

    public TwistInfo() {
        this(null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, 0L, 0, 0, 0, null, 1.0f, 0L, 0.0f, 0.0f, 0, 0, null);
    }

    public final String getLiveGuideText() {
        List<LiveTimeInfo> timeList;
        String buttonText;
        LiveParam liveParam = this.liveParam;
        if (liveParam != null) {
            timeList = liveParam.getTimeList();
        } else {
            timeList = null;
        }
        LiveParam liveParam2 = this.liveParam;
        if (liveParam2 != null) {
            buttonText = liveParam2.getButtonText();
        } else {
            buttonText = null;
        }
        if (timeList != null && !timeList.isEmpty() && buttonText != null && buttonText.length() != 0) {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            for (LiveTimeInfo liveTimeInfo : timeList) {
                long start = liveTimeInfo.getStart();
                long end = liveTimeInfo.getEnd();
                if (start <= jCurrentTimeMillis && jCurrentTimeMillis <= end) {
                    return buttonText;
                }
            }
        }
        return null;
    }

    public final void setBidirection(int i) {
        this.isBidirection = i;
    }

    public final void setLiveParam(LiveParam liveParam) {
        this.liveParam = liveParam;
    }

    public TwistInfo(Parcel parcel) {
        this(null, null, null, 0, 0, 0, 0, null, null, null, null, null, null, 0L, 0, 0, 0, null, 1.0f, 0L, 0.0f, 0.0f, 0, 0, null);
        this.firstImageInfo = (TwistImageInfo) parcel.readParcelable(TwistImageInfo.class.getClassLoader());
        this.secondImageInfo = (TwistImageInfo) parcel.readParcelable(TwistImageInfo.class.getClassLoader());
        this.thirdImageInfo = (TwistImageInfo) parcel.readParcelable(TwistImageInfo.class.getClassLoader());
        this.styleEdition = parcel.readInt();
        this.twistAngleX = parcel.readInt();
        this.twistAngleY = parcel.readInt();
        this.twistAngleZ = parcel.readInt();
        this.twistImageInfo = (TwistImageInfo) parcel.readParcelable(TwistImageInfo.class.getClassLoader());
        this.twistText = parcel.readString();
        this.guideImageInfo = (TwistImageInfo) parcel.readParcelable(TwistImageInfo.class.getClassLoader());
        this.guideImageColor = parcel.readString();
        this.guideText = parcel.readString();
        this.guideImagePoint = (ResourcePosition) parcel.readParcelable(ResourcePosition.class.getClassLoader());
        this.twistDelayTime = parcel.readLong();
        this.twistClickStyle = parcel.readInt();
        this.tipsLineBreakIndex = parcel.readInt();
        this.splashTwistAfterMs = parcel.readInt();
        this.splashTwistCompliance = (SplashTwistCompliance) parcel.readParcelable(SplashTwistCompliance.class.getClassLoader());
        this.animationAlpha = parcel.readFloat();
        this.displayDelayTime = parcel.readLong();
        this.angularSensitivity = parcel.readFloat();
        this.accelerationSensitivity = parcel.readFloat();
        this.resetWhenOverflow = parcel.readInt();
        this.isBidirection = parcel.readInt();
        this.liveParam = (LiveParam) parcel.readParcelable(LiveParam.class.getClassLoader());
    }

    public TwistInfo(TwistImageInfo twistImageInfo, TwistImageInfo twistImageInfo2, TwistImageInfo twistImageInfo3, int i, int i2, int i3, int i4, TwistImageInfo twistImageInfo4, String str, TwistImageInfo twistImageInfo5, String str2, String str3, ResourcePosition resourcePosition, long j, int i5, int i6, int i7, SplashTwistCompliance splashTwistCompliance, float f, long j2, float f2, float f3, int i8, int i9, LiveParam liveParam) {
        this.firstImageInfo = twistImageInfo;
        this.secondImageInfo = twistImageInfo2;
        this.thirdImageInfo = twistImageInfo3;
        this.styleEdition = i;
        this.twistAngleX = i2;
        this.twistAngleY = i3;
        this.twistAngleZ = i4;
        this.twistImageInfo = twistImageInfo4;
        this.twistText = str;
        this.guideImageInfo = twistImageInfo5;
        this.guideImageColor = str2;
        this.guideText = str3;
        this.guideImagePoint = resourcePosition;
        this.twistDelayTime = j;
        this.twistClickStyle = i5;
        this.tipsLineBreakIndex = i6;
        this.splashTwistAfterMs = i7;
        this.splashTwistCompliance = splashTwistCompliance;
        this.animationAlpha = f;
        this.displayDelayTime = j2;
        this.angularSensitivity = f2;
        this.accelerationSensitivity = f3;
        this.resetWhenOverflow = i8;
        this.isBidirection = i9;
        this.liveParam = liveParam;
    }
}
