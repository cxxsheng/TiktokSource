package com.ss.android.ugc.aweme.discover.mixfeed;

import X.C09E0;
import X.C404380Fmb;
import X.C445510HSg;
import X.C709902j8;
import X.C892490Yt2;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import com.google.gson.reflect.TypeToken;
import com.squareup.wire.ProtoAdapter;
import com.ss.android.ugc.aweme.commercialize.model.SearchAdDynamicPatchData;
import com.ss.android.ugc.aweme.discover.model.Data;
import com.ss.android.ugc.aweme.discover.model.Layout;
import com.ss.android.ugc.aweme.discover.model.SearchFeedback;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.json.JSONObject;

/* loaded from: classes15.dex */
public class DynamicPatch implements Serializable, Cloneable, Parcelable {
    public transient IBulletContainerWithData a;

    @SerializedName("ad_show_fail_refer")
    public String adShowFailRefer;

    @SerializedName("ad_style_type")
    public int adStyleType;

    @SerializedName("aweme_list")
    public List<JsonElement> awemeListElement;
    public List<?> awemeListRaw;
    public AwemeRawAd awemeRawAd;

    @SerializedName("bullet_schema")
    public String bulletSchema;

    @SerializedName("card_height")
    public int cardHeight;

    @SerializedName("card_type_name")
    public String cardTypeName;

    @SerializedName("custom_schema")
    public String customSchema;

    @SerializedName("data")
    public Data data;

    @SerializedName("detail_index")
    public int detailIndex;

    @SerializedName("feedback")
    public SearchFeedback feedback;
    public transient String geckoTemplateSource;

    @SerializedName("gecko_version")
    public String geckoVersion;

    @SerializedName("has_video")
    public boolean hasVideo;

    @SerializedName("height")
    public int height;

    @SerializedName("hydrate_source")
    public String hydrateSource;

    @SerializedName("hydrate_type")
    public Integer hydrateType;

    @SerializedName("hydrate_url")
    public String hydrateUrl;

    @SerializedName("is_aladdin")
    public boolean isAladdin;
    public boolean isGetedAweme;
    public boolean isPatchUpdate;

    @SerializedName("is_ssr")
    public Boolean isSSR;

    @SerializedName("layout")
    public Layout layout;

    @SerializedName("load_more_info")
    public Map<String, Object> loadMoreInfo;
    public List<Aweme> mAwemeList;
    public String mRawDataDiff;

    @SerializedName("max_gecko_version")
    public Long maxGeckoVersion;

    @SerializedName("min_gecko_version")
    public Long minGeckoVersion;

    @SerializedName("not_inject_aweme_list")
    public Boolean notInjectAwemeList;

    @SerializedName("origin_type")
    public int originType;
    public String parentComponentType;

    @SerializedName("raw_data")
    public String rawData;
    public Map<String, Object> rawDataPatch;

    @SerializedName("schema")
    public String schema;

    @SerializedName("ad_data")
    public SearchAdDynamicPatchData searchAdDynamicPatchData;

    @SerializedName("ssr_template_key")
    public String ssrTemplateKey;

    @SerializedName("ssr_version")
    public Integer ssrVersion;

    @SerializedName("static_card_not_play")
    public Boolean staticCardNotPlay;
    public int statusCode;
    public String subCardName;

    @SerializedName("template_source")
    public String templateSource;
    public int total;

    @SerializedName("width")
    public int width;
    public static final Parcelable.Creator<DynamicPatch> CREATOR = new C445510HSg(DynamicPatch.class);
    public static final ProtoAdapter<DynamicPatch> ADAPTER = new ProtobufMusicDynamicPatchAdapter();

    public interface IBulletContainerWithData {
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.layout, i);
        parcel.writeMap(this.loadMoreInfo);
        parcel.writeString(this.rawData);
        parcel.writeString(this.schema);
        parcel.writeString(this.customSchema);
        parcel.writeString(this.bulletSchema);
        parcel.writeInt(this.height);
        parcel.writeInt(this.width);
        parcel.writeInt(this.originType);
        parcel.writeByte(this.hasVideo ? (byte) 1 : (byte) 0);
        parcel.writeString(this.cardTypeName);
        parcel.writeInt(this.cardHeight);
        parcel.writeParcelable(this.data, i);
        parcel.writeList(this.awemeListRaw);
        if (this.notInjectAwemeList == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.notInjectAwemeList.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeTypedList(this.awemeListElement);
        if (this.isSSR == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isSSR.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeString(this.templateSource);
        parcel.writeString(this.hydrateSource);
        if (this.ssrVersion == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.ssrVersion.intValue());
        }
        parcel.writeString(this.ssrTemplateKey);
        parcel.writeString(this.hydrateUrl);
        if (this.hydrateType == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeInt(this.hydrateType.intValue());
        }
        parcel.writeString(this.geckoVersion);
        if (this.minGeckoVersion == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.minGeckoVersion.longValue());
        }
        if (this.maxGeckoVersion == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeLong(this.maxGeckoVersion.longValue());
        }
        parcel.writeTypedList(this.mAwemeList);
        parcel.writeByte(this.isAladdin ? (byte) 1 : (byte) 0);
        parcel.writeInt(this.detailIndex);
        parcel.writeInt(this.adStyleType);
        parcel.writeString(this.adShowFailRefer);
        parcel.writeParcelable(this.searchAdDynamicPatchData, i);
        if (this.staticCardNotPlay == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.staticCardNotPlay.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeParcelable(this.feedback, i);
        parcel.writeInt(this.total);
        parcel.writeString(this.subCardName);
        parcel.writeString(this.parentComponentType);
        parcel.writeParcelable(this.awemeRawAd, i);
        parcel.writeString(this.mRawDataDiff);
        parcel.writeInt(this.statusCode);
        parcel.writeByte(this.isGetedAweme ? (byte) 1 : (byte) 0);
        parcel.writeByte(this.isPatchUpdate ? (byte) 1 : (byte) 0);
        parcel.writeMap(this.rawDataPatch);
    }

    public String getAdShowFailRefer() {
        return this.adShowFailRefer;
    }

    public int getAdStyleType() {
        return this.adStyleType;
    }

    public List<JsonElement> getAwemeListElement() {
        return this.awemeListElement;
    }

    public IBulletContainerWithData getBulletContainerWithData() {
        return this.a;
    }

    public String getBulletSchema() {
        return this.bulletSchema;
    }

    public int getCardHeight() {
        return this.cardHeight;
    }

    public String getCardTypeName() {
        return this.cardTypeName;
    }

    public String getCustomSchema() {
        return this.customSchema;
    }

    public Data getData() {
        return this.data;
    }

    public int getDetailIndex() {
        return this.detailIndex;
    }

    public boolean getHasVideo() {
        return this.hasVideo;
    }

    public int getHeight() {
        return this.height;
    }

    public Layout getLayout() {
        return this.layout;
    }

    public Map<String, Object> getLoadMoreInfo() {
        return this.loadMoreInfo;
    }

    public Boolean getNotInjectAwemeList() {
        return this.notInjectAwemeList;
    }

    public int getOriginType() {
        return this.originType;
    }

    public String getParentComponentType() {
        return this.parentComponentType;
    }

    public String getRawData() {
        return this.rawData;
    }

    public String getRawDataDiff() {
        return this.mRawDataDiff;
    }

    public Map<String, Object> getRawDataPatch() {
        return this.rawDataPatch;
    }

    public String getSchema() {
        return this.schema;
    }

    public SearchAdDynamicPatchData getSearchAdDynamicPatchData() {
        return this.searchAdDynamicPatchData;
    }

    public Boolean getStaticCardNotPlay() {
        return this.staticCardNotPlay;
    }

    public int getStatusCode() {
        return this.statusCode;
    }

    public String getSubCardName() {
        return this.subCardName;
    }

    public int getTotal() {
        return this.total;
    }

    public int getWidth() {
        return this.width;
    }

    public boolean isPatchUpdate() {
        return this.isPatchUpdate;
    }

    public Object clone() {
        return super.clone();
    }

    public void setAwemeListElDirty() {
        this.awemeListRaw = null;
        this.mAwemeList = null;
    }

    public DynamicPatch() {
        this.isSSR = Boolean.FALSE;
        this.isGetedAweme = false;
        this.isPatchUpdate = false;
    }

    public boolean isAwemeMix() {
        return "aweme_mix".equals(this.cardTypeName);
    }

    public List<?> getAwemeListRaw() {
        if (this.awemeListRaw == null) {
            List<JsonElement> list = this.awemeListElement;
            if (list != null) {
                this.awemeListRaw = LIZ(list);
            } else {
                List<Aweme> list2 = this.mAwemeList;
                if (list2 != null) {
                    this.awemeListRaw = LIZ(list2);
                }
            }
        }
        return this.awemeListRaw;
    }

    public List<Aweme> getAwemeList() {
        if (this.mAwemeList == null && this.awemeListElement != null) {
            new Object() { // from class: X.0Yt2
            }.getClass();
            ABManager aBManager = ABManager.getInstance();
            boolean booleanValue = false;
            if (aBManager != null) {
                booleanValue = aBManager.getBooleanValue(true, "search_get_aweme_list_fix", 31744, false);
            }
            if (booleanValue) {
                List<Aweme> listTransformAweme = transformAweme(this.awemeListElement);
                synchronized (C892490Yt2.class) {
                    if (this.mAwemeList == null) {
                        this.mAwemeList = listTransformAweme;
                    }
                }
            } else {
                this.mAwemeList = transformAweme(this.awemeListElement);
            }
        }
        return this.mAwemeList;
    }

    public Integer getHydrateType() {
        if (!this.isSSR.booleanValue()) {
            return null;
        }
        Integer num = this.hydrateType;
        if (num == null) {
            return 1;
        }
        if (num.intValue() != 1 && this.hydrateType.intValue() != 2) {
            return 1;
        }
        return this.hydrateType;
    }

    public boolean getIsSSR() {
        String str;
        if (this.isSSR.booleanValue() && (str = this.templateSource) != null && !TextUtils.isEmpty(str)) {
            String str2 = this.hydrateSource;
            if (str2 == null || TextUtils.isEmpty(str2)) {
                String str3 = this.hydrateUrl;
                if (str3 != null && !TextUtils.isEmpty(str3)) {
                    return true;
                }
                return false;
            }
            return true;
        }
        return false;
    }

    public AwemeRawAd getAwemeRawAd() {
        if (!this.isGetedAweme) {
            this.isGetedAweme = true;
            try {
                JSONObject jSONObject = new JSONObject(this.rawData);
                if (jSONObject.has("raw_ad_data")) {
                    this.awemeRawAd = (AwemeRawAd) C09E0.LIZ().fromJson(jSONObject.optString("raw_ad_data"), AwemeRawAd.class);
                } else {
                    this.awemeRawAd = (AwemeRawAd) C09E0.LIZ().fromJson(this.rawData, AwemeRawAd.class);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.dyn14", "gawraad", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return this.awemeRawAd;
    }

    public int hashCode() {
        int iHashCode;
        int iHashCode2;
        int iHashCode3;
        int iHashCode4;
        int iHashCode5;
        Layout layout = this.layout;
        int iHashCode6 = 0;
        if (layout != null) {
            iHashCode = layout.hashCode();
        } else {
            iHashCode = 0;
        }
        int i = iHashCode * 31;
        String str = this.rawData;
        if (str != null) {
            iHashCode2 = str.hashCode();
        } else {
            iHashCode2 = 0;
        }
        int i2 = (i + iHashCode2) * 31;
        String str2 = this.schema;
        if (str2 != null) {
            iHashCode3 = str2.hashCode();
        } else {
            iHashCode3 = 0;
        }
        int i3 = (i2 + iHashCode3) * 31;
        String str3 = this.customSchema;
        if (str3 != null) {
            iHashCode4 = str3.hashCode();
        } else {
            iHashCode4 = 0;
        }
        int i4 = (i3 + iHashCode4) * 31;
        String str4 = this.bulletSchema;
        if (str4 != null) {
            iHashCode5 = str4.hashCode();
        } else {
            iHashCode5 = 0;
        }
        int i5 = (i4 + iHashCode5) * 31;
        String str5 = this.cardTypeName;
        if (str5 != null) {
            iHashCode6 = str5.hashCode();
        }
        return ((i5 + iHashCode6) * 31) + this.height;
    }

    public void setAdStyleType(int i) {
        this.adStyleType = i;
    }

    public void setAwemeList(List<Aweme> list) {
        this.mAwemeList = list;
    }

    public void setAwemeListElement(List<JsonElement> list) {
        this.awemeListElement = list;
    }

    public void setAwemeListRaw(List<?> list) {
        this.awemeListRaw = list;
    }

    public void setBulletContainerWithData(IBulletContainerWithData iBulletContainerWithData) {
        this.a = iBulletContainerWithData;
    }

    public void setBulletSchema(String str) {
        this.bulletSchema = str;
    }

    public void setCardHeight(int i) {
        this.cardHeight = i;
    }

    public void setCardTypeName(String str) {
        this.cardTypeName = str;
    }

    public void setCustomSchema(String str) {
        this.customSchema = str;
    }

    public void setData(Data data) {
        this.data = data;
    }

    public void setDetailIndex(int i) {
        this.detailIndex = i;
    }

    public void setHasVideo(boolean z) {
        this.hasVideo = z;
    }

    public void setHeight(int i) {
        this.height = i;
    }

    public void setLayout(Layout layout) {
        this.layout = layout;
    }

    public void setLoadMoreInfo(Map<String, Object> map) {
        this.loadMoreInfo = map;
    }

    public void setNotInjectAwemeList(Boolean bool) {
        this.notInjectAwemeList = bool;
    }

    public void setOriginType(int i) {
        this.originType = i;
    }

    public void setParentComponentType(String str) {
        this.parentComponentType = str;
    }

    public void setPatchUpdate(boolean z) {
        this.isPatchUpdate = z;
    }

    public void setRawData(String str) {
        this.rawData = str;
    }

    public void setRawDataDiff(String str) {
        this.mRawDataDiff = str;
    }

    public void setRawDataPatch(Map<String, Object> map) {
        this.rawDataPatch = map;
    }

    public void setSchema(String str) {
        this.schema = str;
    }

    public void setSearchAdDynamicPatchData(SearchAdDynamicPatchData searchAdDynamicPatchData) {
        this.searchAdDynamicPatchData = searchAdDynamicPatchData;
    }

    public void setStatusCode(int i) {
        this.statusCode = i;
    }

    public void setSubCardName(String str) {
        this.subCardName = str;
    }

    public void setTotal(int i) {
        this.total = i;
    }

    public void setWidth(int i) {
        this.width = i;
    }

    public void setHydrateType(int i) {
        this.hydrateType = Integer.valueOf(i);
    }

    public static List LIZ(List list) {
        if (list == null) {
            return null;
        }
        try {
            return C404380Fmb.LIZ(list);
        } catch (AssertionError e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.dyn14", "tra2awli", "java/lang/AssertionError", ProfileManager.VERSION);
            return null;
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.d.mix.dyn14", "tra2awli", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DynamicPatch)) {
            return false;
        }
        DynamicPatch dynamicPatch = (DynamicPatch) obj;
        if (this.height == dynamicPatch.height && C709902j8.LIZ(this.layout, dynamicPatch.layout) && C709902j8.LIZ(this.rawData, dynamicPatch.rawData) && C709902j8.LIZ(this.cardTypeName, dynamicPatch.cardTypeName) && C709902j8.LIZ(this.schema, dynamicPatch.schema) && C709902j8.LIZ(this.bulletSchema, dynamicPatch.bulletSchema) && C709902j8.LIZ(this.customSchema, dynamicPatch.customSchema)) {
            return true;
        }
        return false;
    }

    public List<Aweme> transformAweme(List<?> list) {
        Aweme aweme;
        if (list == null) {
            return null;
        }
        try {
            Gson gson = GsonProvider.CC.get().getGson();
            new Object() { // from class: X.0Yt1
            }.getClass();
            ABManager aBManager = ABManager.getInstance();
            boolean booleanValue = false;
            if (aBManager != null) {
                booleanValue = aBManager.getBooleanValue(true, "search_aweme_list_parse_opt", 31744, false);
            }
            if (booleanValue) {
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if ((obj instanceof JsonElement) && (aweme = (Aweme) gson.fromJson((JsonElement) obj, Aweme.class)) != null) {
                        arrayList.add(aweme);
                    }
                }
                return arrayList;
            }
            return (List) gson.fromJson(gson.toJson(list), new TypeToken<List<Aweme>>() { // from class: X.08BB
            }.getType());
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.mix.dyn14", "tra2aw", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public DynamicPatch(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        this.isSSR = Boolean.FALSE;
        this.isGetedAweme = false;
        this.isPatchUpdate = false;
        this.layout = (Layout) parcel.readParcelable(Layout.class.getClassLoader());
        this.loadMoreInfo = parcel.readHashMap(DynamicPatch.class.getClassLoader());
        this.rawData = parcel.readString();
        this.schema = parcel.readString();
        this.customSchema = parcel.readString();
        this.bulletSchema = parcel.readString();
        this.height = parcel.readInt();
        this.width = parcel.readInt();
        this.originType = parcel.readInt();
        if (parcel.readByte() != 0) {
            z = true;
        } else {
            z = false;
        }
        this.hasVideo = z;
        this.cardTypeName = parcel.readString();
        this.cardHeight = parcel.readInt();
        this.data = (Data) parcel.readParcelable(Data.class.getClassLoader());
        this.awemeListRaw = parcel.readArrayList(DynamicPatch.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.notInjectAwemeList = null;
        } else {
            if (parcel.readByte() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.notInjectAwemeList = Boolean.valueOf(z2);
        }
        this.awemeListElement = parcel.createTypedArrayList(JsonElement.CREATOR);
        if (parcel.readByte() == 0) {
            this.isSSR = null;
        } else {
            if (parcel.readByte() != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.isSSR = Boolean.valueOf(z3);
        }
        this.templateSource = parcel.readString();
        this.hydrateSource = parcel.readString();
        if (parcel.readByte() == 0) {
            this.ssrVersion = null;
        } else {
            this.ssrVersion = Integer.valueOf(parcel.readInt());
        }
        this.ssrTemplateKey = parcel.readString();
        this.hydrateUrl = parcel.readString();
        if (parcel.readByte() == 0) {
            this.hydrateType = null;
        } else {
            this.hydrateType = Integer.valueOf(parcel.readInt());
        }
        this.geckoVersion = parcel.readString();
        if (parcel.readByte() == 0) {
            this.minGeckoVersion = null;
        } else {
            this.minGeckoVersion = Long.valueOf(parcel.readLong());
        }
        if (parcel.readByte() == 0) {
            this.maxGeckoVersion = null;
        } else {
            this.maxGeckoVersion = Long.valueOf(parcel.readLong());
        }
        this.mAwemeList = parcel.createTypedArrayList(Aweme.CREATOR);
        if (parcel.readByte() != 0) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.isAladdin = z4;
        this.detailIndex = parcel.readInt();
        this.adStyleType = parcel.readInt();
        this.adShowFailRefer = parcel.readString();
        this.searchAdDynamicPatchData = (SearchAdDynamicPatchData) parcel.readParcelable(SearchAdDynamicPatchData.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.staticCardNotPlay = null;
        } else {
            if (parcel.readByte() != 0) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.staticCardNotPlay = Boolean.valueOf(z5);
        }
        this.feedback = (SearchFeedback) parcel.readParcelable(SearchFeedback.class.getClassLoader());
        this.total = parcel.readInt();
        this.subCardName = parcel.readString();
        this.parentComponentType = parcel.readString();
        this.awemeRawAd = (AwemeRawAd) parcel.readParcelable(AwemeRawAd.class.getClassLoader());
        this.mRawDataDiff = parcel.readString();
        this.statusCode = parcel.readInt();
        if (parcel.readByte() != 0) {
            z6 = true;
        } else {
            z6 = false;
        }
        this.isGetedAweme = z6;
        this.isPatchUpdate = parcel.readByte() != 0;
        this.rawDataPatch = parcel.readHashMap(DynamicPatch.class.getClassLoader());
    }
}
