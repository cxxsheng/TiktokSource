package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.parcel.runtime.AutoParcelManager;
import java.io.Serializable;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public class CardStruct implements Serializable, Parcelable {
    public static final Parcelable.Creator<CardStruct> CREATOR = new C445510HSg(CardStruct.class);

    @SerializedName("card_data")
    public Object cardData;

    @SerializedName("card_style")
    public int cardStyle;

    @SerializedName("card_type")
    public int cardType;

    @SerializedName("card_url")
    public String cardUrl;

    @SerializedName("close_btn_style")
    public int closeBtnStyle;

    @SerializedName("component_type")
    public int componentType;

    @SerializedName("disable_native_click")
    public boolean disableNativeClick;

    @SerializedName("dynamic_type")
    public int dynamicType;

    @SerializedName("font_scale_type")
    public int fontScaleType;

    @SerializedName("game_card_data")
    public String gameCardData;

    @SerializedName("live_card_style")
    public int liveCardStyle;

    @SerializedName("log_extra")
    public String logExtra;

    @SerializedName("preload_before_show")
    public int preloadBeforeVideoEnd;

    @SerializedName("preload_type")
    public int preloadType;

    @SerializedName("show_duration")
    public int showDuration;

    @SerializedName("show_seconds")
    public int showSeconds;

    @SerializedName("track_params")
    public Map<String, String> trackParams;

    @SerializedName("track_url_list")
    public UrlModel trackUrlList;

    public interface CardComponentType {
    }

    public interface IStatusCode {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.cardUrl);
        parcel.writeInt(this.cardType);
        parcel.writeInt(this.cardStyle);
        AutoParcelManager autoParcelManager = AutoParcelManager.getInstance();
        Object obj = this.cardData;
        autoParcelManager.getClass();
        AutoParcelManager.LIZJ(obj, i, parcel);
        parcel.writeInt(this.closeBtnStyle);
        parcel.writeMap(this.trackParams);
        parcel.writeInt(this.showSeconds);
        parcel.writeInt(this.showDuration);
        parcel.writeInt(this.dynamicType);
        parcel.writeParcelable(this.trackUrlList, i);
        parcel.writeInt(this.preloadType);
        parcel.writeString(this.logExtra);
        parcel.writeInt(this.preloadBeforeVideoEnd);
        parcel.writeString(this.gameCardData);
        parcel.writeInt(this.componentType);
        parcel.writeByte(this.disableNativeClick ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.fontScaleType);
        parcel.writeInt(this.liveCardStyle);
    }

    public CardStruct() {
    }

    public int getCardStyle() {
        return this.cardStyle;
    }

    public int getCardType() {
        return this.cardType;
    }

    public String getCardUrl() {
        return this.cardUrl;
    }

    public int getCloseBtnStyle() {
        return this.closeBtnStyle;
    }

    public int getComponentType() {
        return this.componentType;
    }

    public int getDynamicType() {
        return this.dynamicType;
    }

    public String getGameCardData() {
        return this.gameCardData;
    }

    public int getLiveCardStyle() {
        return this.liveCardStyle;
    }

    public String getLogExtra() {
        return this.logExtra;
    }

    public int getShowDuration() {
        return this.showDuration;
    }

    public int getShowSeconds() {
        return this.showSeconds;
    }

    public Map<String, String> getTrackParams() {
        return this.trackParams;
    }

    public UrlModel getTrackUrlList() {
        return this.trackUrlList;
    }

    public boolean isDisableNativeClick() {
        return this.disableNativeClick;
    }

    public boolean enableFontScale() {
        if (this.fontScaleType == 1) {
            return true;
        }
        return false;
    }

    public int getPreloadBeforeVideoEnd() {
        return this.preloadBeforeVideoEnd * 1000;
    }

    public boolean isEnablePreload() {
        if (this.preloadType == 1) {
            return true;
        }
        return false;
    }

    public JSONObject getCardData() {
        try {
            return FastJSONObject.anyToJSONObject(this.cardData);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.mo.car36", "gcard", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{card_url:");
        sb.append(this.cardUrl);
        sb.append(",card_type:");
        sb.append(this.cardType);
        sb.append(",card_style:");
        sb.append(this.cardStyle);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public void setCardData(Object obj) {
        this.cardData = obj;
    }

    public void setCardStyle(int i) {
        this.cardStyle = i;
    }

    public void setCardType(int i) {
        this.cardType = i;
    }

    public void setCardUrl(String str) {
        this.cardUrl = str;
    }

    public void setCloseBtnStyle(int i) {
        this.closeBtnStyle = i;
    }

    public void setComponentType(int i) {
        this.componentType = i;
    }

    public void setDisableNativeClick(boolean z) {
        this.disableNativeClick = z;
    }

    public void setGameCardData(String str) {
        this.gameCardData = str;
    }

    public void setLiveCardStyle(int i) {
        this.liveCardStyle = i;
    }

    public void setLogExtra(String str) {
        this.logExtra = str;
    }

    public void setPreloadBeforeVideoEnd(int i) {
        this.preloadBeforeVideoEnd = i;
    }

    public void setShowDuration(int i) {
        this.showDuration = i;
    }

    public void setShowSeconds(int i) {
        this.showSeconds = i;
    }

    public void setTrackParams(Map<String, String> map) {
        this.trackParams = map;
    }

    public void setTrackUrlList(UrlModel urlModel) {
        this.trackUrlList = urlModel;
    }

    public CardStruct(Parcel parcel) {
        boolean z;
        this.cardUrl = parcel.readString();
        this.cardType = parcel.readInt();
        this.cardStyle = parcel.readInt();
        this.cardData = AutoParcelManager.getInstance().LIZIZ(parcel);
        this.closeBtnStyle = parcel.readInt();
        this.trackParams = parcel.readHashMap(CardStruct.class.getClassLoader());
        this.showSeconds = parcel.readInt();
        this.showDuration = parcel.readInt();
        this.dynamicType = parcel.readInt();
        this.trackUrlList = (UrlModel) parcel.readParcelable(UrlModel.class.getClassLoader());
        this.preloadType = parcel.readInt();
        this.logExtra = parcel.readString();
        this.preloadBeforeVideoEnd = parcel.readInt();
        this.gameCardData = parcel.readString();
        this.componentType = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.disableNativeClick = z;
        this.fontScaleType = parcel.readInt();
        this.liveCardStyle = parcel.readInt();
    }
}
