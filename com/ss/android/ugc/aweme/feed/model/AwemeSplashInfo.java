package com.ss.android.ugc.aweme.feed.model;

import X.C09E0;
import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.bytedance.services.apm.api.EnsureManager;
import com.google.gson.annotations.Expose;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.JsonToStringAdapter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import java.util.List;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class AwemeSplashInfo implements Serializable, Parcelable {
    public static final Parcelable.Creator<AwemeSplashInfo> CREATOR = new C445510HSg(AwemeSplashInfo.class);

    @Expose(deserialize = false, serialize = false)
    public transient boolean a;

    @SerializedName("player_access_key")
    public String aK;
    public transient boolean adCardShownOnce;

    @SerializedName("ad_id")
    public Long adId;

    @SerializedName("aweme_id")
    public String aid;

    @SerializedName("allow_display_room_icon")
    public boolean allowDisplayRoomIcon;
    public String anchorId;

    @SerializedName("aweme_source")
    public String awemeSource;

    @SerializedName("awesome_ad")
    public int awesomeAd;

    @SerializedName("awesome_splash_id")
    public String awesomeSplashId;

    @Expose(deserialize = false, serialize = false)
    public transient boolean b;

    @SerializedName("background_area")
    @JsonAdapter(JsonToStringAdapter.class)
    public String backgroundArea;

    @Expose(deserialize = false, serialize = false)
    public transient boolean c;

    @SerializedName("click_area")
    public ClickArea clickArea;

    @SerializedName("click_gravity")
    public int clickGravity;
    public transient boolean contextTrackSent;

    @SerializedName("creative_id")
    public Long creativeId;

    @Expose(deserialize = false, serialize = false)
    public transient boolean d;

    @SerializedName("demotion_area")
    @JsonAdapter(JsonToStringAdapter.class)
    public String demotionArea;

    @SerializedName("disable_hotstart_show")
    public boolean disableHotStartShow;

    @SerializedName("disable_splash_launch_period")
    public boolean disableSplashLaunchPeriod;

    @Expose(deserialize = false, serialize = false)
    public transient NewStyleInfo e;

    @SerializedName("enable_splash_open")
    public boolean enableSplashOpen;

    @SerializedName("end_time")
    public int endTime;

    @Expose(deserialize = false, serialize = false)
    public transient NewStyleInfo f;

    @SerializedName("forbid_native_view")
    public boolean forbidNativeView;

    @SerializedName("group_id")
    public Long groupId;
    public transient boolean hasUpdateLiving;

    @SerializedName("hot_show_type")
    public int hotShowType;
    public transient boolean isClickEnterLanding;

    @SerializedName("forbid_splash_transfer")
    public boolean isForbidSplashTransfer;

    @Expose(deserialize = false, serialize = false)
    public transient int isFromColdStart;

    @Expose(deserialize = false, serialize = false)
    public transient int isFromRealtime;

    @Expose(deserialize = false, serialize = false)
    public transient int isFromRealtimeV1;

    @SerializedName("is_invalid_ad")
    public boolean isInvalidAd;

    @SerializedName("is_pendant")
    public boolean isPendant;

    @SerializedName("is_premieres")
    public boolean isPremieres;

    @SerializedName("label_info")
    public LabelInfo labelInfo;

    @SerializedName("log_extra")
    public String logExtra;

    @SerializedName("logo_color")
    public int logoColor;

    @SerializedName("swipe_up_config")
    public SwipeUpConfig mSwipeUpConfig;

    @SerializedName("material_area")
    public MaterialArea materialArea;

    @SerializedName("compliance_area")
    @JsonAdapter(JsonToStringAdapter.class)
    public String newStyleInfoRawData;

    @SerializedName("predownload_text")
    public String predownloadText;

    @SerializedName("preload_size")
    public int preloadSize;

    @SerializedName("preload_type")
    public int preloadType;

    @SerializedName("qcpx_info")
    public QcpxInfo qcpxInfo;

    @SerializedName("show_live_info")
    public int showLiveInfo;

    @SerializedName("skip_info")
    public SkipInfo skipInfo;

    @SerializedName("slides_type")
    public int slidesType;

    @SerializedName("splash_button_text")
    public String splashButtonText;

    @Expose(deserialize = false, serialize = false)
    public transient long splashCreateId;

    @SerializedName("splash_feed_type")
    public int splashFeedType;

    @Expose(deserialize = false, serialize = false)
    public transient int splashLoadType;

    @Expose(deserialize = false, serialize = false)
    public transient String splashLogExtra;

    @SerializedName("splash_show_time")
    public float splashShowTime;

    @Expose(deserialize = false, serialize = false)
    public transient int splashShowType;

    @SerializedName("style_init_on_bind")
    public boolean styleInitOnBind;

    @SerializedName("theme_style")
    public int themeStyle;

    @SerializedName("toplive_style_type")
    public int topLiveStyleType;

    @SerializedName("topview_inspire_type")
    public int topViewInspireType;
    public transient TopViewLiveInfo topViewLiveInfo;

    @SerializedName("topview_type")
    public int topviewType;

    @SerializedName("transit_info")
    public TransitInfo transitInfo;

    @SerializedName("uri")
    public String uri;

    public static class ClickArea implements Serializable, Parcelable {
        public static final Parcelable.Creator<ClickArea> CREATOR = new C445510HSg(ClickArea.class);

        @SerializedName("background_color")
        public String backgroundColor;

        @SerializedName("breath_color")
        public String bgColor;

        @SerializedName("background_color_alpha")
        public int bgColorAlpha;

        @SerializedName("border_color")
        public String borderColor;

        @SerializedName("border_width")
        public float borderWidth;

        @SerializedName("bottom_margin")
        public int bottomMargin;

        @SerializedName("breath_extra_size")
        public ClickExtraSize breathArea;

        @SerializedName("button_height")
        public int buttonHeight;

        @SerializedName("button_text")
        public String buttonText;

        @SerializedName("button_width")
        public int buttonWidth;

        @SerializedName("click_extra_size")
        public ClickExtraSize clickExtraSize;

        @SerializedName("first_shake_text")
        public String firstShakeText;

        @SerializedName("full_count")
        public int fullCount;

        @SerializedName("full_periods")
        public List<ClickTimeInfo> fullPeriods;

        @SerializedName("full_timing")
        public long fullTiming;
        public transient boolean hasUpdateLiving;

        @SerializedName("live_param")
        public LiveParam liveParam;
        public transient long roomId = -1;

        @SerializedName("sensitivity_info")
        @JsonAdapter(JsonToStringAdapter.class)
        public String sensitivityInfo;

        @SerializedName("style_edition")
        public int styleEdition;

        @SerializedName("title_size")
        public int titleSize;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.buttonText);
            parcel.writeParcelable(this.clickExtraSize, i);
            parcel.writeString(this.backgroundColor);
            parcel.writeString(this.borderColor);
            parcel.writeFloat(this.borderWidth);
            parcel.writeInt(this.styleEdition);
            parcel.writeString(this.firstShakeText);
            parcel.writeInt(this.fullCount);
            parcel.writeLong(this.fullTiming);
            parcel.writeTypedList(this.fullPeriods);
            parcel.writeInt(this.buttonHeight);
            parcel.writeInt(this.buttonWidth);
            parcel.writeParcelable(this.breathArea, i);
            parcel.writeString(this.bgColor);
            parcel.writeInt(this.bottomMargin);
            parcel.writeInt(this.titleSize);
            parcel.writeInt(this.bgColorAlpha);
            parcel.writeParcelable(this.liveParam, i);
            parcel.writeString(this.sensitivityInfo);
        }

        public static class ClickExtraSize implements Serializable, Parcelable {
            public static final Parcelable.Creator<ClickExtraSize> CREATOR = new C445510HSg(ClickExtraSize.class);

            @SerializedName("bottom")
            public int bottom;

            @SerializedName("left")
            public int left;

            @SerializedName("right")
            public int right;

            @SerializedName("top")
            public int top;

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeInt(this.top);
                parcel.writeInt(this.left);
                parcel.writeInt(this.bottom);
                parcel.writeInt(this.right);
            }

            public ClickExtraSize() {
            }

            public int getBottom() {
                return this.bottom;
            }

            public int getLeft() {
                return this.left;
            }

            public int getRight() {
                return this.right;
            }

            public int getTop() {
                return this.top;
            }

            public ClickExtraSize(Parcel parcel) {
                this.top = parcel.readInt();
                this.left = parcel.readInt();
                this.bottom = parcel.readInt();
                this.right = parcel.readInt();
            }
        }

        /* loaded from: classes2.dex */
        public static class ClickTimeInfo implements Serializable, Parcelable {
            public static final Parcelable.Creator<ClickTimeInfo> CREATOR = new C445510HSg(ClickTimeInfo.class);

            @SerializedName("end")
            public long end;

            @SerializedName("start")
            public long start;

            @Override // android.os.Parcelable
            public int describeContents() {
                return 0;
            }

            @Override // android.os.Parcelable
            public void writeToParcel(Parcel parcel, int i) {
                parcel.writeLong(this.end);
                parcel.writeLong(this.start);
            }

            public ClickTimeInfo() {
            }

            public long getEnd() {
                return this.end;
            }

            public long getStart() {
                return this.start;
            }

            public void setEnd(long j) {
                this.end = j;
            }

            public void setStart(long j) {
                this.start = j;
            }

            public ClickTimeInfo(Parcel parcel) {
                this.end = parcel.readLong();
                this.start = parcel.readLong();
            }
        }

        public String getBackgroundColor() {
            return this.backgroundColor;
        }

        public String getBorderColor() {
            return this.borderColor;
        }

        public float getBorderWidth() {
            return this.borderWidth;
        }

        public int getBottomMargin() {
            return this.bottomMargin;
        }

        public ClickExtraSize getBreathArea() {
            return this.breathArea;
        }

        public int getButtonHeight() {
            return this.buttonHeight;
        }

        public int getButtonWidth() {
            return this.buttonWidth;
        }

        public ClickExtraSize getClickExtraSize() {
            return this.clickExtraSize;
        }

        public String getFirstShakeText() {
            return this.firstShakeText;
        }

        public int getFullCount() {
            return this.fullCount;
        }

        public List<ClickTimeInfo> getFullPeriods() {
            return this.fullPeriods;
        }

        public long getFullTiming() {
            return this.fullTiming;
        }

        public LiveParam getLiveParam() {
            return this.liveParam;
        }

        public String getSensitivityInfo() {
            return this.sensitivityInfo;
        }

        public int getTitleSize() {
            return this.titleSize;
        }

        public ClickArea() {
        }

        public String getBgColor() {
            if (TextUtils.isEmpty(this.bgColor)) {
                return "#3FFFFFFF";
            }
            return this.bgColor;
        }

        public String getBgColorAlpha() {
            int i = this.bgColorAlpha;
            if (i >= 0 && i <= 255) {
                return Integer.toHexString((i * 255) / 100);
            }
            return "";
        }

        public int getStyleEdition() {
            if (this.styleEdition == 0 && !TextUtils.isEmpty(this.backgroundColor)) {
                return 1;
            }
            return this.styleEdition;
        }

        public String getButtonText() {
            List<LiveTimeInfo> list;
            String str = this.buttonText;
            if (this.hasUpdateLiving) {
                if (this.roomId > 0) {
                    return this.liveParam.buttonText;
                }
                return str;
            }
            LiveParam liveParam = this.liveParam;
            if (liveParam == null || (list = liveParam.timeList) == null) {
                return str;
            }
            for (LiveTimeInfo liveTimeInfo : list) {
                long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
                if (jCurrentTimeMillis >= liveTimeInfo.start && jCurrentTimeMillis <= liveTimeInfo.end) {
                    return this.liveParam.buttonText;
                }
            }
            return str;
        }

        public void setBackgroundColor(String str) {
            this.backgroundColor = str;
        }

        public void setBorderColor(String str) {
            this.borderColor = str;
        }

        public void setBorderWidth(int i) {
            this.borderWidth = i;
        }

        public void setLiveParam(LiveParam liveParam) {
            this.liveParam = liveParam;
        }

        public void setSensitivityInfo(String str) {
            this.sensitivityInfo = str;
        }

        public void setStyleEdition(int i) {
            this.styleEdition = i;
        }

        public ClickArea(Parcel parcel) {
            this.buttonText = parcel.readString();
            this.clickExtraSize = (ClickExtraSize) parcel.readParcelable(ClickExtraSize.class.getClassLoader());
            this.backgroundColor = parcel.readString();
            this.borderColor = parcel.readString();
            this.borderWidth = parcel.readFloat();
            this.styleEdition = parcel.readInt();
            this.firstShakeText = parcel.readString();
            this.fullCount = parcel.readInt();
            this.fullTiming = parcel.readLong();
            this.fullPeriods = parcel.createTypedArrayList(ClickTimeInfo.CREATOR);
            this.buttonHeight = parcel.readInt();
            this.buttonWidth = parcel.readInt();
            this.breathArea = (ClickExtraSize) parcel.readParcelable(ClickExtraSize.class.getClassLoader());
            this.bgColor = parcel.readString();
            this.bottomMargin = parcel.readInt();
            this.titleSize = parcel.readInt();
            this.bgColorAlpha = parcel.readInt();
            this.liveParam = (LiveParam) parcel.readParcelable(LiveParam.class.getClassLoader());
            this.sensitivityInfo = parcel.readString();
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.aid);
        if (this.creativeId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.creativeId.longValue());
        }
        parcel.writeString(this.logExtra);
        parcel.writeString(this.aK);
        parcel.writeString(this.uri);
        if (this.groupId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.groupId.longValue());
        }
        if (this.adId == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.adId.longValue());
        }
        parcel.writeInt(this.topviewType);
        parcel.writeString(this.awesomeSplashId);
        parcel.writeInt(this.endTime);
        parcel.writeFloat(this.splashShowTime);
        parcel.writeByte(this.enableSplashOpen ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.preloadType);
        parcel.writeInt(this.hotShowType);
        parcel.writeByte(this.isInvalidAd ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.allowDisplayRoomIcon ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.skipInfo, i);
        parcel.writeParcelable(this.labelInfo, i);
        parcel.writeParcelable(this.mSwipeUpConfig, i);
        parcel.writeString(this.predownloadText);
        parcel.writeByte(this.disableHotStartShow ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.topViewInspireType);
        parcel.writeInt(this.clickGravity);
        parcel.writeInt(this.splashFeedType);
        parcel.writeInt(this.showLiveInfo);
        parcel.writeString(this.splashButtonText);
        parcel.writeInt(this.logoColor);
        parcel.writeInt(this.slidesType);
        parcel.writeInt(this.topLiveStyleType);
        parcel.writeInt(this.preloadSize);
        parcel.writeString(this.anchorId);
        parcel.writeInt(this.themeStyle);
        parcel.writeString(this.awemeSource);
        parcel.writeByte(this.isPendant ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isForbidSplashTransfer ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.disableSplashLaunchPeriod ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.forbidNativeView ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.awesomeAd);
        parcel.writeByte(this.styleInitOnBind ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.clickArea, i);
        parcel.writeString(this.newStyleInfoRawData);
        parcel.writeString(this.backgroundArea);
        parcel.writeParcelable(this.materialArea, i);
        parcel.writeString(this.demotionArea);
        parcel.writeParcelable(this.transitInfo, i);
        parcel.writeParcelable(this.qcpxInfo, i);
        parcel.writeByte(this.isPremieres ? (byte) 1 : (byte) 0);
    }

    /* loaded from: classes33.dex */
    public static class AnimeInfo implements Serializable, Parcelable {
        public static final Parcelable.Creator<AnimeInfo> CREATOR = new C445510HSg(AnimeInfo.class);

        @SerializedName("center_x")
        public float centerX;

        @SerializedName("center_y")
        public float centerY;

        @SerializedName("duration")
        public long duration;

        @SerializedName("guide_text")
        public String guideText;

        @SerializedName("height")
        public int height;

        @SerializedName("width")
        public int width;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.width);
            parcel.writeInt(this.height);
            parcel.writeLong(this.duration);
            parcel.writeString(this.guideText);
            parcel.writeFloat(this.centerX);
            parcel.writeFloat(this.centerY);
        }

        public float getCenterX() {
            return this.centerX;
        }

        public float getCenterY() {
            return this.centerY;
        }

        public long getDuration() {
            return this.duration;
        }

        public String getGuideText() {
            return this.guideText;
        }

        public int getHeight() {
            return this.height;
        }

        public int getWidth() {
            return this.width;
        }

        public AnimeInfo() {
            this.guideText = "立即点击，加入购物车";
            this.centerX = 0.5f;
            this.centerY = 0.5f;
        }

        public void setCenterX(float f) {
            this.centerX = f;
        }

        public void setCenterY(float f) {
            this.centerY = f;
        }

        public void setDuration(long j) {
            this.duration = j;
        }

        public void setGuideText(String str) {
            this.guideText = str;
        }

        public void setHeight(int i) {
            this.height = i;
        }

        public void setWidth(int i) {
            this.width = i;
        }

        public AnimeInfo(Parcel parcel) {
            this.guideText = "立即点击，加入购物车";
            this.centerX = 0.5f;
            this.centerY = 0.5f;
            this.width = parcel.readInt();
            this.height = parcel.readInt();
            this.duration = parcel.readLong();
            this.guideText = parcel.readString();
            this.centerX = parcel.readFloat();
            this.centerY = parcel.readFloat();
        }
    }

    public static class EcommerceCircleInfo implements Serializable {

        @SerializedName("countdown_text")
        public String countDownText;

        @SerializedName("server_time")
        public int ddl;

        @SerializedName("hide_day_count")
        public boolean hideDayCount;

        @SerializedName("button_text")
        public String showBtnText;

        @SerializedName("style")
        public int style;

        @SerializedName("text_index")
        public int textBreakIndex;

        public String getCountDownText() {
            return this.countDownText;
        }

        public int getDdl() {
            return this.ddl;
        }

        public String getShowBtnText() {
            return this.showBtnText;
        }

        public int getStyle() {
            return this.style;
        }

        public int getTextBreakIndex() {
            return this.textBreakIndex;
        }

        public boolean isHideDayCount() {
            return this.hideDayCount;
        }

        public void setDdl(int i) {
            this.ddl = i;
        }

        public void setShowBtnText(String str) {
            this.showBtnText = str;
        }

        public void setStyle(int i) {
            this.style = i;
        }

        public void setTextBreakIndex(int i) {
            this.textBreakIndex = i;
        }
    }

    /* loaded from: classes2.dex */
    public class LabelInfo implements Serializable, Parcelable {
        public static final Parcelable.Creator<LabelInfo> CREATOR = new C445510HSg(LabelInfo.class);

        @SerializedName("background_color")
        public String backgroundColor;

        @SerializedName("position")
        public int position;

        @SerializedName("text")
        public String text;

        @SerializedName("text_color")
        public String textColor;

        public LabelInfo(Parcel parcel) {
            this.position = parcel.readInt();
            this.text = parcel.readString();
            this.textColor = parcel.readString();
            this.backgroundColor = parcel.readString();
            AwemeSplashInfo.this = (AwemeSplashInfo) parcel.readParcelable(AwemeSplashInfo.class.getClassLoader());
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.position);
            parcel.writeString(this.text);
            parcel.writeString(this.textColor);
            parcel.writeString(this.backgroundColor);
            parcel.writeParcelable(AwemeSplashInfo.this, i);
        }

        public String getBackgroundColor() {
            return this.backgroundColor;
        }

        public int getPosition() {
            return this.position;
        }

        public String getText() {
            return this.text;
        }

        public String getTextColor() {
            return this.textColor;
        }

        public LabelInfo() {
        }
    }

    /* loaded from: classes16.dex */
    public static class LiveParam implements Serializable, Parcelable {
        public static final Parcelable.Creator<LiveParam> CREATOR = new C445510HSg(LiveParam.class);

        @SerializedName("live_button_text")
        public String buttonText;

        @SerializedName("live_time_period")
        public List<LiveTimeInfo> timeList;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeTypedList(this.timeList);
            parcel.writeString(this.buttonText);
        }

        public LiveParam() {
        }

        public String getButtonText() {
            return this.buttonText;
        }

        public List<LiveTimeInfo> getTimeList() {
            return this.timeList;
        }

        public LiveParam(Parcel parcel) {
            this.timeList = parcel.createTypedArrayList(LiveTimeInfo.CREATOR);
            this.buttonText = parcel.readString();
        }
    }

    /* loaded from: classes16.dex */
    public static class LiveTimeInfo implements Serializable, Parcelable {
        public static final Parcelable.Creator<LiveTimeInfo> CREATOR = new C445510HSg(LiveTimeInfo.class);

        @SerializedName("end_time")
        public long end;

        @SerializedName("start_time")
        public long start;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.start);
            parcel.writeLong(this.end);
        }

        public LiveTimeInfo() {
        }

        public long getEnd() {
            return this.end;
        }

        public long getStart() {
            return this.start;
        }

        public void setEnd(long j) {
            this.end = j;
        }

        public void setStart(long j) {
            this.start = j;
        }

        public LiveTimeInfo(Parcel parcel) {
            this.start = parcel.readLong();
            this.end = parcel.readLong();
        }
    }

    /* loaded from: classes2.dex */
    public static class MaterialArea implements Serializable, Parcelable {
        public static final Parcelable.Creator<MaterialArea> CREATOR = new C445510HSg(MaterialArea.class);

        @SerializedName("fallback")
        public boolean fallback;

        @SerializedName("style")
        public int style;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.style);
            parcel.writeByte(this.fallback ? (byte) 1 : (byte) 0);
        }

        public MaterialArea() {
        }

        public int getStyle() {
            return this.style;
        }

        public boolean isCardStyle() {
            if (this.style == 1) {
                return true;
            }
            return false;
        }

        public boolean isFrameStyle() {
            if (this.style == 0) {
                return true;
            }
            return false;
        }

        public boolean isCardFallBackStyle() {
            if (isCardStyle() && this.fallback) {
                return true;
            }
            return false;
        }

        public void setStyle(int i) {
            this.style = i;
        }

        public MaterialArea(Parcel parcel) {
            boolean z;
            this.style = parcel.readInt();
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.fallback = z;
        }
    }

    public static class NewStyleInfo implements Serializable {

        @SerializedName("tv_countdown_animation")
        public boolean animationNew;

        @SerializedName("round_area")
        public EcommerceCircleInfo ecommerceCircleInfo;

        @SerializedName("fresh_slide_area")
        @JsonAdapter(JsonToStringAdapter.class)
        public String freshSlideArea;

        @SerializedName("fresh_slide_button")
        @JsonAdapter(JsonToStringAdapter.class)
        public String freshSlideButton;

        @SerializedName("gift_meet")
        @JsonAdapter(JsonToStringAdapter.class)
        public String giftMeetInfo;

        @SerializedName("goods_card_info")
        @JsonAdapter(JsonToStringAdapter.class)
        public String goodsCardInfo;

        @Expose(deserialize = false, serialize = false)
        public transient JSONObject jsonObject;

        @SerializedName("live_param")
        public LiveParam liveParam;

        @SerializedName("long_click")
        public LongClickInfo longClickInfo;

        @SerializedName("slide_area")
        @JsonAdapter(JsonToStringAdapter.class)
        public String slideArea;

        @SerializedName("slide_button")
        @JsonAdapter(JsonToStringAdapter.class)
        public String slideButton;

        @SerializedName("style")
        public int style;

        @SerializedName("twist_info")
        public TwistInfo twistInfo;

        public EcommerceCircleInfo getEcommerceCircleInfo() {
            return this.ecommerceCircleInfo;
        }

        public String getFreshSlideArea() {
            return this.freshSlideArea;
        }

        public String getFreshSlideButton() {
            return this.freshSlideButton;
        }

        public String getGiftMeetInfo() {
            return this.giftMeetInfo;
        }

        public String getGoodsCardInfo() {
            return this.goodsCardInfo;
        }

        public JSONObject getJsonObject() {
            return this.jsonObject;
        }

        public LiveParam getLiveParam() {
            return this.liveParam;
        }

        public String getSlideArea() {
            return this.slideArea;
        }

        public String getSlideButton() {
            return this.slideButton;
        }

        public int getStyle() {
            return this.style;
        }

        public TwistInfo getTwistInfo() {
            return this.twistInfo;
        }

        public boolean isAnimationNew() {
            return this.animationNew;
        }

        public boolean isEcommerceCircleStyle() {
            if (this.style == 5) {
                return true;
            }
            return false;
        }

        public boolean isFrameStyle() {
            if (this.style == 33) {
                return true;
            }
            return false;
        }

        public boolean isGiftMeetStyle() {
            if (this.style == 24) {
                return true;
            }
            return false;
        }

        public boolean isGoodsCardStyle() {
            if (this.style == 16) {
                return true;
            }
            return false;
        }

        public boolean isNormalSlideStyle() {
            if (this.style == 2) {
                return true;
            }
            return false;
        }

        public boolean isSlideStyle() {
            int i = this.style;
            if (i != 2 && i != 17 && i != 18 && i != 19 && i != 20) {
                return false;
            }
            return true;
        }

        public boolean isNewSlideStyle() {
            int i = this.style;
            if (i != 17 && i != 18 && i != 19 && i != 20 && i != 27 && i != 32 && i != 33) {
                return false;
            }
            return true;
        }

        public void setFreshSlideArea(String str) {
            this.freshSlideArea = str;
        }

        public void setFreshSlideButton(String str) {
            this.freshSlideButton = str;
        }

        public void setGiftMeetInfo(String str) {
            this.giftMeetInfo = str;
        }

        public void setLiveParam(LiveParam liveParam) {
            this.liveParam = liveParam;
        }

        public void setSlideArea(String str) {
            this.slideArea = str;
        }

        public void setSlideButton(String str) {
            this.slideButton = str;
        }
    }

    /* loaded from: classes16.dex */
    public static class QcpxInfo implements Serializable, Parcelable {
        public static final Parcelable.Creator<QcpxInfo> CREATOR = new C445510HSg(QcpxInfo.class);

        @SerializedName("qpon_action")
        public int action;

        @SerializedName("expire_time")
        public long expireTime;

        @SerializedName("expire_time_str")
        public String expireTimeString;

        @SerializedName(Scene.SCENE_SERVICE)
        public String scene;

        @SerializedName("qpon_threshold")
        public long threshold;

        @SerializedName("qpon_token")
        public String token;

        @SerializedName("qpon_type")
        public int type;

        @SerializedName("qpon_value")
        public long value;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.expireTime);
            parcel.writeString(this.expireTimeString);
            parcel.writeInt(this.action);
            parcel.writeLong(this.threshold);
            parcel.writeString(this.token);
            parcel.writeInt(this.type);
            parcel.writeLong(this.value);
            parcel.writeString(this.scene);
        }

        public int getAction() {
            return this.action;
        }

        public long getExpireTime() {
            return this.expireTime;
        }

        public String getExpireTimeString() {
            return this.expireTimeString;
        }

        public String getScene() {
            return this.scene;
        }

        public long getThreshold() {
            return this.threshold;
        }

        public String getToken() {
            return this.token;
        }

        public int getType() {
            return this.type;
        }

        public long getValue() {
            return this.value;
        }

        public QcpxInfo() {
            this.expireTimeString = "";
            this.token = "";
            this.scene = "";
        }

        public void setAction(int i) {
            this.action = i;
        }

        public void setExpireTime(long j) {
            this.expireTime = j;
        }

        public void setExpireTimeString(String str) {
            this.expireTimeString = str;
        }

        public void setScene(String str) {
            this.scene = str;
        }

        public void setThreshold(long j) {
            this.threshold = j;
        }

        public void setToken(String str) {
            this.token = str;
        }

        public void setType(int i) {
            this.type = i;
        }

        public void setValue(long j) {
            this.value = j;
        }

        public QcpxInfo(Parcel parcel) {
            this.expireTimeString = "";
            this.token = "";
            this.scene = "";
            this.expireTime = parcel.readLong();
            this.expireTimeString = parcel.readString();
            this.action = parcel.readInt();
            this.threshold = parcel.readLong();
            this.token = parcel.readString();
            this.type = parcel.readInt();
            this.value = parcel.readLong();
            this.scene = parcel.readString();
        }
    }

    /* loaded from: classes33.dex */
    public static class ResourcePosition implements Serializable {

        @SerializedName("center_x")
        public float centerX;

        @SerializedName("center_y")
        public float centerY;

        public float getCenterX() {
            return this.centerX;
        }

        public float getCenterY() {
            return this.centerY;
        }

        public void setCenterX(float f) {
            this.centerX = f;
        }

        public void setCenterY(float f) {
            this.centerY = f;
        }
    }

    public static class SkipInfo implements Serializable, Parcelable {
        public static final Parcelable.Creator<SkipInfo> CREATOR = new C445510HSg(SkipInfo.class);

        @SerializedName("background_color")
        public String backgroundColor;

        @SerializedName("countdown_unit")
        public String countdownUnit;

        @SerializedName("countdown_enable")
        public int countdown_enable;

        @SerializedName("fake_click_height_size")
        public int fakeClickHeightSize;

        @SerializedName("fake_click_width_size")
        public int fakeClickWidthSize;

        @SerializedName("height_extra_size")
        public int heightExtraSize;

        @SerializedName("skip_action")
        public int skipAction;

        @SerializedName("slide_skip_info")
        public SlideSkipInfo slideSkipInfo;

        @SerializedName("text")
        public String text;

        @SerializedName("text_color")
        public String textColor;

        @SerializedName("width_extra_size")
        public int widthExtraSize;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.countdownUnit);
            parcel.writeInt(this.heightExtraSize);
            parcel.writeInt(this.widthExtraSize);
            parcel.writeInt(this.fakeClickWidthSize);
            parcel.writeInt(this.fakeClickHeightSize);
            parcel.writeString(this.textColor);
            parcel.writeString(this.backgroundColor);
            parcel.writeString(this.text);
            parcel.writeInt(this.countdown_enable);
            parcel.writeInt(this.skipAction);
            parcel.writeParcelable(this.slideSkipInfo, i);
        }

        public SkipInfo() {
        }

        public String getBackgroundColor() {
            return this.backgroundColor;
        }

        public String getCountdownUnit() {
            return this.countdownUnit;
        }

        public int getFakeClickHeightSize() {
            return this.fakeClickHeightSize;
        }

        public int getFakeClickWidthSize() {
            return this.fakeClickWidthSize;
        }

        public int getHeightExtraSize() {
            return this.heightExtraSize;
        }

        public int getSkipAction() {
            return this.skipAction;
        }

        public SlideSkipInfo getSlideSkipInfo() {
            return this.slideSkipInfo;
        }

        public String getText() {
            return this.text;
        }

        public String getTextColor() {
            return this.textColor;
        }

        public int getWidthExtraSize() {
            return this.widthExtraSize;
        }

        public boolean isCountdown_enable() {
            if (this.countdown_enable == 1) {
                return true;
            }
            return false;
        }

        public void setBackgroundColor(String str) {
            this.backgroundColor = str;
        }

        public void setText(String str) {
            this.text = str;
        }

        public void setTextColor(String str) {
            this.textColor = str;
        }

        public SkipInfo(Parcel parcel) {
            this.countdownUnit = parcel.readString();
            this.heightExtraSize = parcel.readInt();
            this.widthExtraSize = parcel.readInt();
            this.fakeClickWidthSize = parcel.readInt();
            this.fakeClickHeightSize = parcel.readInt();
            this.textColor = parcel.readString();
            this.backgroundColor = parcel.readString();
            this.text = parcel.readString();
            this.countdown_enable = parcel.readInt();
            this.skipAction = parcel.readInt();
            this.slideSkipInfo = (SlideSkipInfo) parcel.readParcelable(SlideSkipInfo.class.getClassLoader());
        }
    }

    public static class SlideClickInfo implements Serializable {

        @SerializedName("background_color")
        public String bgColor;

        @SerializedName("border_color")
        public String borderColor;

        @SerializedName("border_width")
        public float borderWidth;

        @SerializedName("button_text")
        public String butText;

        @SerializedName("slide_distance")
        public float slideDistance;

        public String getBgColor() {
            return this.bgColor;
        }

        public String getBorderColor() {
            return this.borderColor;
        }

        public float getBorderWidth() {
            return this.borderWidth;
        }

        public String getButText() {
            return this.butText;
        }

        public float getSlideDistance() {
            return this.slideDistance;
        }
    }

    /* loaded from: classes13.dex */
    public static class SlideOnlyInfo implements Serializable {

        @SerializedName("sub_title")
        public String subTitle;

        @SerializedName("threshold")
        public int threshold;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public String title;

        public String getSubTitle() {
            return this.subTitle;
        }

        public int getThreshold() {
            return this.threshold;
        }

        public String getTitle() {
            return this.title;
        }
    }

    /* loaded from: classes33.dex */
    public static class SlideSkipInfo implements Serializable, Parcelable {
        public static final Parcelable.Creator<SlideSkipInfo> CREATOR = new C445510HSg(SlideSkipInfo.class);

        @SerializedName("background_color")
        public String backgroundColor;

        @SerializedName("enable_fullscreen")
        public boolean enableFullscreen;

        @SerializedName("height")
        public int height;

        @SerializedName("slide_distance")
        public int slideDistance;

        @SerializedName("slide_text")
        public String slideText;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeString(this.slideText);
            parcel.writeInt(this.height);
            parcel.writeByte(this.enableFullscreen ? (byte) 1 : (byte) 0);
            parcel.writeInt(this.slideDistance);
            parcel.writeString(this.backgroundColor);
        }

        public SlideSkipInfo() {
        }

        public String getBackgroundColor() {
            return this.backgroundColor;
        }

        public int getHeight() {
            return this.height;
        }

        public int getSlideDistance() {
            return this.slideDistance;
        }

        public String getSlideText() {
            return this.slideText;
        }

        public boolean isEnableFullscreen() {
            return this.enableFullscreen;
        }

        public SlideSkipInfo(Parcel parcel) {
            boolean z;
            this.slideText = parcel.readString();
            this.height = parcel.readInt();
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.enableFullscreen = z;
            this.slideDistance = parcel.readInt();
            this.backgroundColor = parcel.readString();
        }
    }

    /* loaded from: classes33.dex */
    public static class TransitInfo implements Serializable, Parcelable {

        @SerializedName("after_anime")
        public AnimeInfo afterAnime;

        @SerializedName("pre_anime")
        public AnimeInfo preAnime;

        @SerializedName("style")
        public long style;
        public static final Parcelable.Creator<TransitInfo> CREATOR = new C445510HSg(TransitInfo.class);
        public static int TYPE_GOODS_DISPLAY = 2;
        public static int TYPE_BUTTON_ICON = 1;

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeLong(this.style);
            parcel.writeParcelable(this.preAnime, i);
            parcel.writeParcelable(this.afterAnime, i);
        }

        public TransitInfo() {
        }

        public AnimeInfo getAfterAnime() {
            return this.afterAnime;
        }

        public AnimeInfo getPreAnime() {
            return this.preAnime;
        }

        public long getStyle() {
            return this.style;
        }

        public boolean isButtonIcon() {
            if (this.style == TYPE_BUTTON_ICON) {
                return true;
            }
            return false;
        }

        public boolean isGoodsDisplay() {
            if (this.style == TYPE_GOODS_DISPLAY) {
                return true;
            }
            return false;
        }

        public void setAfterAnime(AnimeInfo animeInfo) {
            this.afterAnime = animeInfo;
        }

        public void setPreAnime(AnimeInfo animeInfo) {
            this.preAnime = animeInfo;
        }

        public void setStyle(long j) {
            this.style = j;
        }

        public TransitInfo(Parcel parcel) {
            this.style = parcel.readLong();
            this.preAnime = (AnimeInfo) parcel.readParcelable(AnimeInfo.class.getClassLoader());
            this.afterAnime = (AnimeInfo) parcel.readParcelable(AnimeInfo.class.getClassLoader());
        }
    }

    /* loaded from: classes33.dex */
    public static class TwistImageInfo implements Serializable {

        @SerializedName("uri")
        public String uri;

        @SerializedName("url_list")
        public List<String> urlList;

        public String getUri() {
            return this.uri;
        }

        public List<String> getUrlList() {
            return this.urlList;
        }
    }

    public static class TwistInfo implements Serializable {

        @SerializedName("first_image_info")
        public TwistImageInfo firstImageInfo;

        @SerializedName("guide_image_color")
        public String guideImageColor;

        @SerializedName("guide_image_info")
        public TwistImageInfo guideImageInfo;

        @SerializedName("guide_image_point")
        public ResourcePosition guideImagePoint;

        @SerializedName("guide_text")
        public String guideText;

        @SerializedName("is_bidirection")
        public int isBidirection;

        @SerializedName("second_image_info")
        public TwistImageInfo secondImageInfo;

        @SerializedName("style_edition")
        public int styleEdition;

        @SerializedName("third_image_info")
        public TwistImageInfo thirdImageInfo;

        @SerializedName("twist_angle_x")
        public int twistAngleX;

        @SerializedName("twist_angle_y")
        public int twistAngleY;

        @SerializedName("twist_angle_z")
        public int twistAngleZ;

        @SerializedName("twist_delay_time")
        public long twistDelayTime;

        @SerializedName("twist_image_info")
        public TwistImageInfo twistImageInfo;

        @SerializedName("twist_text")
        public String twistText;

        public TwistImageInfo getFirstImageInfo() {
            return this.firstImageInfo;
        }

        public String getGuideImageColor() {
            return this.guideImageColor;
        }

        public TwistImageInfo getGuideImageInfo() {
            return this.guideImageInfo;
        }

        public ResourcePosition getGuideImagePoint() {
            return this.guideImagePoint;
        }

        public String getGuideText() {
            return this.guideText;
        }

        public TwistImageInfo getSecondImageInfo() {
            return this.secondImageInfo;
        }

        public int getStyleEdition() {
            return this.styleEdition;
        }

        public TwistImageInfo getThirdImageInfo() {
            return this.thirdImageInfo;
        }

        public int getTwistAngleX() {
            return this.twistAngleX;
        }

        public int getTwistAngleY() {
            return this.twistAngleY;
        }

        public int getTwistAngleZ() {
            return this.twistAngleZ;
        }

        public long getTwistDelayTime() {
            return this.twistDelayTime;
        }

        public TwistImageInfo getTwistImageInfo() {
            return this.twistImageInfo;
        }

        public String getTwistText() {
            return this.twistText;
        }

        public int isBidirection() {
            return this.isBidirection;
        }
    }

    /* loaded from: classes13.dex */
    public static class WipeInfo implements Serializable {

        @SerializedName("sub_title")
        public String subTitle;

        @SerializedName("threshold")
        public int threshold;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public String title;

        public String getSubTitle() {
            return this.subTitle;
        }

        public int getThreshold() {
            return this.threshold;
        }

        public String getTitle() {
            return this.title;
        }
    }

    public int getAwesomeAd() {
        return this.awesomeAd;
    }

    public String getAwesomeSplashId() {
        return this.awesomeSplashId;
    }

    public String getBackgroundArea() {
        return this.backgroundArea;
    }

    public ClickArea getClickArea() {
        return this.clickArea;
    }

    public int getClickGravity() {
        return this.clickGravity;
    }

    public String getDemotionArea() {
        return this.demotionArea;
    }

    public int getEndTime() {
        return this.endTime;
    }

    public int getHotShowType() {
        return this.hotShowType;
    }

    public LabelInfo getLabelInfo() {
        return this.labelInfo;
    }

    public int getLogoColor() {
        return this.logoColor;
    }

    public MaterialArea getMaterialArea() {
        return this.materialArea;
    }

    public String getNewStyleInfoRawData() {
        return this.newStyleInfoRawData;
    }

    public String getPredownloadText() {
        return this.predownloadText;
    }

    public int getPreloadSize() {
        return this.preloadSize;
    }

    public int getPreloadType() {
        return this.preloadType;
    }

    public QcpxInfo getQcpxInfo() {
        return this.qcpxInfo;
    }

    public int getShowLiveInfo() {
        return this.showLiveInfo;
    }

    public SkipInfo getSkipInfo() {
        return this.skipInfo;
    }

    public int getSlidesType() {
        return this.slidesType;
    }

    public String getSplashButtonText() {
        return this.splashButtonText;
    }

    public int getSplashFeedType() {
        return this.splashFeedType;
    }

    public float getSplashShowTime() {
        return this.splashShowTime;
    }

    public SwipeUpConfig getSwipeUpConfig() {
        return this.mSwipeUpConfig;
    }

    public int getThemeStyle() {
        return this.themeStyle;
    }

    public int getTopLiveStyleType() {
        return this.topLiveStyleType;
    }

    public int getTopViewInspireType() {
        return this.topViewInspireType;
    }

    public int getTopviewType() {
        return this.topviewType;
    }

    public TransitInfo getTransitInfo() {
        return this.transitInfo;
    }

    public boolean isAllowDisplayRoomIcon() {
        return this.allowDisplayRoomIcon;
    }

    public boolean isDisableHotStartShow() {
        return this.disableHotStartShow;
    }

    public boolean isDisableSplashLaunchPeriod() {
        return this.disableSplashLaunchPeriod;
    }

    public boolean isEnableSplashOpen() {
        return this.enableSplashOpen;
    }

    public boolean isEnd() {
        return this.c;
    }

    public boolean isForbidNativeView() {
        return this.forbidNativeView;
    }

    public boolean isInvalidAd() {
        return this.isInvalidAd;
    }

    public boolean isPremieres() {
        return this.isPremieres;
    }

    public boolean isShouldResizeVideoView() {
        return this.d;
    }

    public boolean isShown() {
        return this.a;
    }

    public boolean isStartShow() {
        return this.b;
    }

    public boolean isStyleInitOnBind() {
        return this.styleInitOnBind;
    }

    public String getAwemeSource() {
        if (TextUtils.isEmpty(this.awemeSource)) {
            return "feed";
        }
        return this.awemeSource;
    }

    public boolean isTopViewPro() {
        if (this.awesomeAd == 12) {
            return true;
        }
        return false;
    }

    public AwemeSplashInfo() {
        this.splashShowTime = 3000.0f;
        this.splashCreateId = -1L;
        this.splashLogExtra = "";
        this.splashLoadType = -1;
        this.isFromRealtimeV1 = -1;
        this.isFromColdStart = -1;
        this.isFromRealtime = -1;
        this.splashShowType = -2;
        this.preloadSize = 810;
    }

    public NewStyleInfo getNewStyleInfo() {
        if (TextUtils.isEmpty(this.newStyleInfoRawData)) {
            return null;
        }
        NewStyleInfo newStyleInfo = this.e;
        if (newStyleInfo != null) {
            return newStyleInfo;
        }
        NewStyleInfo newStyleInfo2 = this.f;
        if (newStyleInfo2 != null) {
            return newStyleInfo2;
        }
        SplashAdComplianceAreaSettings.INSTANCE.getClass();
        if (!SplashAdComplianceAreaSettings.LIZ()) {
            try {
                NewStyleInfo newStyleInfo3 = (NewStyleInfo) C09E0.LIZ().fromJson(this.newStyleInfoRawData, NewStyleInfo.class);
                this.e = newStyleInfo3;
                newStyleInfo3.jsonObject = new JSONObject(this.newStyleInfoRawData);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.awe63", "gnestyi", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "getNewStyleInfo");
            }
            return this.e;
        }
        try {
            JSONObject jSONObject = new JSONObject(this.newStyleInfoRawData);
            NewStyleInfo newStyleInfo4 = new NewStyleInfo();
            this.f = newStyleInfo4;
            newStyleInfo4.style = jSONObject.optInt("style", 0);
            this.f.animationNew = jSONObject.optBoolean("tv_countdown_animation", false);
            this.f.jsonObject = jSONObject;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.f.mo.awe63", "gnestyi", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e2, "getNewStyleInfo_new");
        }
        return this.f;
    }

    public void setAllowDisplayRoomIcon(boolean z) {
        this.allowDisplayRoomIcon = z;
    }

    public void setAwemeSource(String str) {
        this.awemeSource = str;
    }

    public void setAwesomeAd(int i) {
        this.awesomeAd = i;
    }

    public void setAwesomeSplashId(String str) {
        this.awesomeSplashId = str;
    }

    public void setBackgroundArea(String str) {
        this.backgroundArea = str;
    }

    public void setClickGravity(int i) {
        this.clickGravity = i;
    }

    public void setDemotionArea(String str) {
        this.demotionArea = str;
    }

    public void setEnableSplashOpen(boolean z) {
        this.enableSplashOpen = z;
    }

    public void setEnd(boolean z) {
        this.c = z;
    }

    public void setEndTime(int i) {
        this.endTime = i;
    }

    public void setHotShowType(int i) {
        this.hotShowType = i;
    }

    public void setInvalidAd(boolean z) {
        this.isInvalidAd = z;
    }

    public void setLogoColor(int i) {
        this.logoColor = i;
    }

    public void setMaterialArea(MaterialArea materialArea) {
        this.materialArea = materialArea;
    }

    public void setNewStyleInfoRawData(String str) {
        this.newStyleInfoRawData = str;
    }

    public void setPreloadType(int i) {
        this.preloadType = i;
    }

    public void setPremieres(boolean z) {
        this.isPremieres = z;
    }

    public void setQcpxInfo(QcpxInfo qcpxInfo) {
        this.qcpxInfo = qcpxInfo;
    }

    public void setShouldResizeVideoView(boolean z) {
        this.d = z;
    }

    public void setShowLiveInfo(int i) {
        this.showLiveInfo = i;
    }

    public void setShown(boolean z) {
        this.a = z;
    }

    public void setSlidesType(int i) {
        this.slidesType = i;
    }

    public void setSplashButtonText(String str) {
        this.splashButtonText = str;
    }

    public void setSplashFeedType(int i) {
        this.splashFeedType = i;
    }

    public void setSplashShowTime(float f) {
        this.splashShowTime = f;
    }

    public void setStartShow(boolean z) {
        this.b = z;
    }

    public void setStyleInitOnBind(boolean z) {
        this.styleInitOnBind = z;
    }

    public void setThemeStyle(int i) {
        this.themeStyle = i;
    }

    public void setTopLiveStyleType(int i) {
        this.topLiveStyleType = i;
    }

    public void setTopViewInspireType(int i) {
        this.topViewInspireType = i;
    }

    public void setTopviewType(int i) {
        this.topviewType = i;
    }

    public void setTransitInfo(TransitInfo transitInfo) {
        this.transitInfo = transitInfo;
    }

    public AwemeSplashInfo(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        boolean z7;
        boolean z8;
        boolean z9;
        this.splashShowTime = 3000.0f;
        this.splashCreateId = -1L;
        this.splashLogExtra = "";
        this.splashLoadType = -1;
        this.isFromRealtimeV1 = -1;
        this.isFromColdStart = -1;
        this.isFromRealtime = -1;
        this.splashShowType = -2;
        this.preloadSize = 810;
        this.aid = parcel.readString();
        if (parcel.readByte() == 0) {
            this.creativeId = null;
        } else {
            this.creativeId = Long.valueOf(parcel.readLong());
        }
        this.logExtra = parcel.readString();
        this.aK = parcel.readString();
        this.uri = parcel.readString();
        if (parcel.readByte() == 0) {
            this.groupId = null;
        } else {
            this.groupId = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.adId = null;
        } else {
            this.adId = Long.valueOf(parcel.readLong());
        }
        this.topviewType = parcel.readInt();
        this.awesomeSplashId = parcel.readString();
        this.endTime = parcel.readInt();
        this.splashShowTime = parcel.readFloat();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.enableSplashOpen = z;
        this.preloadType = parcel.readInt();
        this.hotShowType = parcel.readInt();
        if (parcel.readByte() != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.isInvalidAd = z2;
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.allowDisplayRoomIcon = z3;
        this.skipInfo = (SkipInfo) parcel.readParcelable(SkipInfo.class.getClassLoader());
        this.labelInfo = (LabelInfo) parcel.readParcelable(LabelInfo.class.getClassLoader());
        this.mSwipeUpConfig = (SwipeUpConfig) parcel.readParcelable(SwipeUpConfig.class.getClassLoader());
        this.predownloadText = parcel.readString();
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.disableHotStartShow = z4;
        this.topViewInspireType = parcel.readInt();
        this.clickGravity = parcel.readInt();
        this.splashFeedType = parcel.readInt();
        this.showLiveInfo = parcel.readInt();
        this.splashButtonText = parcel.readString();
        this.logoColor = parcel.readInt();
        this.slidesType = parcel.readInt();
        this.topLiveStyleType = parcel.readInt();
        this.preloadSize = parcel.readInt();
        this.anchorId = parcel.readString();
        this.themeStyle = parcel.readInt();
        this.awemeSource = parcel.readString();
        if (parcel.readByte() != 0) {
            z5 = true;
        } else {
            z5 = false;
        }
        this.isPendant = z5;
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.isForbidSplashTransfer = z6;
        if (parcel.readByte() != 0) {
            z7 = true;
        } else {
            z7 = false;
        }
        this.disableSplashLaunchPeriod = z7;
        if (parcel.readByte() != 0) {
            z8 = true;
        } else {
            z8 = false;
        }
        this.forbidNativeView = z8;
        this.awesomeAd = parcel.readInt();
        if (parcel.readByte() != 0) {
            z9 = true;
        } else {
            z9 = false;
        }
        this.styleInitOnBind = z9;
        this.clickArea = (ClickArea) parcel.readParcelable(ClickArea.class.getClassLoader());
        this.newStyleInfoRawData = parcel.readString();
        this.backgroundArea = parcel.readString();
        this.materialArea = (MaterialArea) parcel.readParcelable(MaterialArea.class.getClassLoader());
        this.demotionArea = parcel.readString();
        this.transitInfo = (TransitInfo) parcel.readParcelable(TransitInfo.class.getClassLoader());
        this.qcpxInfo = (QcpxInfo) parcel.readParcelable(QcpxInfo.class.getClassLoader());
        this.isPremieres = parcel.readByte() != 0;
    }
}
