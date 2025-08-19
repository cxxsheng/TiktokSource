package com.bytedance.ies.ckresource_combined_impl.model;

import android.os.Parcel;
import android.os.Parcelable;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ckresource_combined_impl.gson.GsonUtils;
import com.bytedance.ies.ckresource_combined_impl.model.CKGenericTemplateModel;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonParseException;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class CKGenericTemplateModel implements Parcelable, Serializable {
    public static final Parcelable.Creator CREATOR = new Parcelable.Creator() { // from class: X.0Flz
        @Override // android.os.Parcelable.Creator
        public final Object createFromParcel(Parcel parcel) {
            LinkedHashMap linkedHashMap;
            String string = parcel.readString();
            String string2 = parcel.readString();
            long j = parcel.readLong();
            long j2 = parcel.readLong();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
            String string6 = parcel.readString();
            String string7 = parcel.readString();
            int i = parcel.readInt();
            String string8 = parcel.readString();
            if (parcel.readInt() != 0) {
                int i2 = parcel.readInt();
                linkedHashMap = new LinkedHashMap(i2);
                while (i2 != 0) {
                    linkedHashMap.put(parcel.readString(), parcel.readValue(Object.class.getClassLoader()));
                    i2--;
                }
            } else {
                linkedHashMap = null;
            }
            return new CKGenericTemplateModel(string, string2, j, j2, string3, string4, string5, arrayListCreateStringArrayList, string6, string7, i, string8, linkedHashMap);
        }

        @Override // android.os.Parcelable.Creator
        public final Object[] newArray(int i) {
            return new CKGenericTemplateModel[i];
        }
    };
    public CKGenericTemplateAuthor author;
    public CKGenericTemplateAuthor author_info;
    public String biz_extra;
    public Map<String, ? extends Object> business_data;
    public List<Long> challenge;
    public Boolean contain_common_res;
    public HashMap<String, CKGenericTemplateCover> cover_map;
    public String desc;
    public CKGenericTemplateDynamicCover dynamic_cover;
    public List<String> effect_info;
    public String extra;
    public HashMap<String, CKGenericTemplateFile> file_map;
    public Integer fragment_count;
    public int from_type;
    public boolean is_collected;
    public String loki_id;
    public String media_id;
    public String music_id;
    public String region_key;
    public String req_id;
    public String sdk_version;
    public String segment_info;
    public long sub_type;
    public List<String> tags;
    public String template_id;
    public String title;
    public long type;
    public Long useagmount;
    public CKGenericTemplateVideoMap video_map;

    private Object[] getObjects() {
        return new Object[]{this.template_id, this.region_key, Long.valueOf(this.type), Long.valueOf(this.sub_type), this.media_id, this.title, this.desc, this.tags, this.extra, this.req_id, Integer.valueOf(this.from_type), this.biz_extra, this.business_data};
    }

    public final CKGenericTemplateModel copy(String str, String str2, long j, long j2, String str3, String str4, String str5, List<String> list, String str6, String str7, int i, String str8, Map<String, ? extends Object> map) {
        return new CKGenericTemplateModel(str, str2, j, j2, str3, str4, str5, list, str6, str7, i, str8, map);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof CKGenericTemplateModel) {
            return CheckNpe.checkEqual(((CKGenericTemplateModel) obj).getObjects(), getObjects());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(getObjects());
    }

    public String toString() {
        return CheckNpe.toStringFormat("CKGenericTemplateModel:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", getObjects());
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeString(this.template_id);
        parcel.writeString(this.region_key);
        parcel.writeLong(this.type);
        parcel.writeLong(this.sub_type);
        parcel.writeString(this.media_id);
        parcel.writeString(this.title);
        parcel.writeString(this.desc);
        parcel.writeStringList(this.tags);
        parcel.writeString(this.extra);
        parcel.writeString(this.req_id);
        parcel.writeInt(this.from_type);
        parcel.writeString(this.biz_extra);
        Map<String, ? extends Object> map = this.business_data;
        if (map == null) {
            parcel.writeInt(0);
            return;
        }
        parcel.writeInt(1);
        parcel.writeInt(map.size());
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            parcel.writeString(entry.getKey());
            parcel.writeValue(entry.getValue());
        }
    }

    public String getBizExtra() {
        return this.biz_extra;
    }

    public final String getBiz_extra() {
        return this.biz_extra;
    }

    public final Map<String, Object> getBusiness_data() {
        return this.business_data;
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getExtra() {
        return this.extra;
    }

    public final int getFrom_type() {
        return this.from_type;
    }

    public final String getMedia_id() {
        return this.media_id;
    }

    public final String getRegion_key() {
        return this.region_key;
    }

    public final String getReq_id() {
        return this.req_id;
    }

    public final long getSub_type() {
        return this.sub_type;
    }

    public final List<String> getTags() {
        return this.tags;
    }

    public final String getTemplate_id() {
        return this.template_id;
    }

    public final String getTitle() {
        return this.title;
    }

    public final long getType() {
        return this.type;
    }

    public CKGenericTemplateModel() {
        this(null, null, -1L, 0L, null, null, null, null, null, null, -1, "", null);
    }

    public final List<Long> getChallenge() {
        Object obj;
        Map<String, ? extends Object> map = this.business_data;
        Object obj2 = null;
        if (map != null) {
            obj = map.get("challenge");
        } else {
            obj = null;
        }
        if (obj instanceof List) {
            obj2 = obj;
        }
        return (List) obj2;
    }

    public final Boolean getContain_common_res() {
        Object obj;
        Map<String, ? extends Object> map = this.business_data;
        if (map != null) {
            obj = map.get("contain_common_res");
        } else {
            obj = null;
        }
        return Boolean.valueOf(Intrinsics.areEqual(obj, Boolean.TRUE));
    }

    public final Integer getFragment_count() {
        Object obj;
        Map<String, ? extends Object> map = this.business_data;
        if (map != null) {
            obj = map.get("fragment_count");
        } else {
            obj = null;
        }
        if (!(obj instanceof Double)) {
            obj = null;
        }
        Double d = (Double) obj;
        if (d == null) {
            return null;
        }
        return Integer.valueOf((int) d.doubleValue());
    }

    public final String getLoki_id() {
        Object obj;
        Map<String, ? extends Object> map = this.business_data;
        if (map != null && (obj = map.get("loki_id")) != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getMusic_id() {
        Object obj;
        Map<String, ? extends Object> map = this.business_data;
        if (map != null && (obj = map.get("music_id")) != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getSdk_version() {
        Object obj;
        Map<String, ? extends Object> map = this.business_data;
        if (map != null && (obj = map.get("sdk_version")) != null) {
            return obj.toString();
        }
        return null;
    }

    public final String getSegment_info() {
        Object obj;
        Map<String, ? extends Object> map = this.business_data;
        if (map != null && (obj = map.get("segment_info")) != null) {
            return obj.toString();
        }
        return null;
    }

    public final Long getUseagmount() {
        Object obj;
        Map<String, ? extends Object> map = this.business_data;
        if (map != null) {
            obj = map.get("use_agmount");
        } else {
            obj = null;
        }
        if (!(obj instanceof Double)) {
            obj = null;
        }
        Double d = (Double) obj;
        if (d == null) {
            return null;
        }
        return Long.valueOf((long) d.doubleValue());
    }

    public final boolean is_collected() {
        Object obj;
        Map<String, ? extends Object> map = this.business_data;
        Object obj2 = null;
        if (map != null) {
            obj = map.get("is_collected");
        } else {
            obj = null;
        }
        if (obj instanceof Boolean) {
            obj2 = obj;
        }
        return Intrinsics.areEqual(obj2, Boolean.TRUE);
    }

    public final CKGenericTemplateAuthor getAuthor() {
        Object obj;
        if (this.author == null) {
            Map<String, ? extends Object> map = this.business_data;
            if (map != null) {
                obj = map.get("author_info");
            } else {
                obj = null;
            }
            try {
                GsonUtils gsonUtils = GsonUtils.LIZIZ;
                this.author = (CKGenericTemplateAuthor) GsonProtectorUtils.fromJson(gsonUtils.getINSTANCE(), GsonProtectorUtils.toJson(gsonUtils.getINSTANCE(), obj), CKGenericTemplateAuthor.class);
            } catch (JsonParseException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.ckr.mo.CKGenericTemplateModel", "getAuthor", "com/google/gson/JsonParseException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return this.author;
    }

    public final CKGenericTemplateAuthor getAuthor_info() {
        Object obj;
        if (this.author_info == null) {
            Map<String, ? extends Object> map = this.business_data;
            if (map != null) {
                obj = map.get("author_info");
            } else {
                obj = null;
            }
            try {
                GsonUtils gsonUtils = GsonUtils.LIZIZ;
                this.author_info = (CKGenericTemplateAuthor) GsonProtectorUtils.fromJson(gsonUtils.getINSTANCE(), GsonProtectorUtils.toJson(gsonUtils.getINSTANCE(), obj), CKGenericTemplateAuthor.class);
            } catch (JsonParseException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.ckr.mo.CKGenericTemplateModel", "getAuthor_info", "com/google/gson/JsonParseException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return this.author_info;
    }

    public final CKGenericTemplateVideoMap getVideo_map() {
        Object obj;
        if (this.video_map == null) {
            Map<String, ? extends Object> map = this.business_data;
            if (map != null) {
                obj = map.get("video_map");
            } else {
                obj = null;
            }
            try {
                GsonUtils gsonUtils = GsonUtils.LIZIZ;
                this.video_map = (CKGenericTemplateVideoMap) GsonProtectorUtils.fromJson(gsonUtils.getINSTANCE(), GsonProtectorUtils.toJson(gsonUtils.getINSTANCE(), obj), CKGenericTemplateVideoMap.class);
            } catch (JsonParseException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.ckr.mo.CKGenericTemplateModel", "getVideo_map", "com/google/gson/JsonParseException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return this.video_map;
    }

    public final HashMap<String, CKGenericTemplateCover> getCover_map() {
        Object obj;
        if (this.cover_map == null) {
            Map<String, ? extends Object> map = this.business_data;
            if (map != null) {
                obj = map.get("cover_map");
            } else {
                obj = null;
            }
            try {
                GsonUtils gsonUtils = GsonUtils.LIZIZ;
                Gson instance = gsonUtils.getINSTANCE();
                String json = GsonProtectorUtils.toJson(gsonUtils.getINSTANCE(), obj);
                TypeToken<?> parameterized = TypeToken.getParameterized(HashMap.class, String.class, CKGenericTemplateCover.class);
                Intrinsics.checkExpressionValueIsNotNull(parameterized, "TypeToken.getParameteriz…                        )");
                this.cover_map = (HashMap) GsonProtectorUtils.fromJson(instance, json, parameterized.getType());
            } catch (JsonParseException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.ckr.mo.CKGenericTemplateModel", "getCover_map", "com/google/gson/JsonParseException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return this.cover_map;
    }

    public final CKGenericTemplateDynamicCover getDynamic_cover() {
        Object obj;
        if (this.dynamic_cover == null) {
            Map<String, ? extends Object> map = this.business_data;
            CKGenericTemplateDynamicCover dynamic_cover = null;
            if (map != null) {
                obj = map.get("dynamic_cover_map");
            } else {
                obj = null;
            }
            try {
                GsonUtils gsonUtils = GsonUtils.LIZIZ;
                CKGenericTemplateDynamicCoverMap cKGenericTemplateDynamicCoverMap = (CKGenericTemplateDynamicCoverMap) GsonProtectorUtils.fromJson(gsonUtils.getINSTANCE(), GsonProtectorUtils.toJson(gsonUtils.getINSTANCE(), obj), CKGenericTemplateDynamicCoverMap.class);
                if (cKGenericTemplateDynamicCoverMap != null) {
                    dynamic_cover = cKGenericTemplateDynamicCoverMap.getDynamic_cover();
                }
                this.dynamic_cover = dynamic_cover;
            } catch (JsonParseException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.ckr.mo.CKGenericTemplateModel", "getDynamic_cover", "com/google/gson/JsonParseException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return this.dynamic_cover;
    }

    public final List<String> getEffect_info() {
        Object obj;
        CKGenericTemplateFileInfo file_info;
        if (this.effect_info == null) {
            Map<String, ? extends Object> map = this.business_data;
            List<String> dependency = null;
            if (map != null) {
                obj = map.get("file_map");
            } else {
                obj = null;
            }
            try {
                GsonUtils gsonUtils = GsonUtils.LIZIZ;
                CKGenericTemplateFile cKGenericTemplateFile = (CKGenericTemplateFile) GsonProtectorUtils.fromJson(gsonUtils.getINSTANCE(), GsonProtectorUtils.toJson(gsonUtils.getINSTANCE(), obj), CKGenericTemplateFile.class);
                if (cKGenericTemplateFile != null && (file_info = cKGenericTemplateFile.getFile_info()) != null) {
                    dependency = file_info.getDependency();
                }
                this.effect_info = dependency;
            } catch (JsonParseException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.ckr.mo.CKGenericTemplateModel", "getEffect_info", "com/google/gson/JsonParseException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return this.effect_info;
    }

    public final HashMap<String, CKGenericTemplateFile> getFile_map() {
        Object obj;
        if (this.file_map == null) {
            Map<String, ? extends Object> map = this.business_data;
            if (map != null) {
                obj = map.get("file_map");
            } else {
                obj = null;
            }
            try {
                GsonUtils gsonUtils = GsonUtils.LIZIZ;
                Gson instance = gsonUtils.getINSTANCE();
                String json = GsonProtectorUtils.toJson(gsonUtils.getINSTANCE(), obj);
                TypeToken<?> parameterized = TypeToken.getParameterized(HashMap.class, String.class, CKGenericTemplateFile.class);
                Intrinsics.checkExpressionValueIsNotNull(parameterized, "TypeToken.getParameteriz…                        )");
                this.file_map = (HashMap) GsonProtectorUtils.fromJson(instance, json, parameterized.getType());
            } catch (JsonParseException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.ckr.mo.CKGenericTemplateModel", "getFile_map", "com/google/gson/JsonParseException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        return this.file_map;
    }

    public final void setAuthor(CKGenericTemplateAuthor cKGenericTemplateAuthor) {
        this.author = cKGenericTemplateAuthor;
    }

    public final void setAuthor_info(CKGenericTemplateAuthor cKGenericTemplateAuthor) {
        this.author_info = cKGenericTemplateAuthor;
    }

    public void setBizExtra(String str) {
        this.biz_extra = str;
    }

    public final void setBiz_extra(String str) {
        this.biz_extra = str;
    }

    public final void setBusiness_data(Map<String, ? extends Object> map) {
        this.business_data = map;
    }

    public final void setChallenge(List<Long> list) {
        this.challenge = list;
    }

    public final void setContain_common_res(Boolean bool) {
        this.contain_common_res = bool;
    }

    public final void setCover_map(HashMap<String, CKGenericTemplateCover> map) {
        this.cover_map = map;
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setDynamic_cover(CKGenericTemplateDynamicCover cKGenericTemplateDynamicCover) {
        this.dynamic_cover = cKGenericTemplateDynamicCover;
    }

    public final void setEffect_info(List<String> list) {
        this.effect_info = list;
    }

    public final void setExtra(String str) {
        this.extra = str;
    }

    public final void setFile_map(HashMap<String, CKGenericTemplateFile> map) {
        this.file_map = map;
    }

    public final void setFragment_count(Integer num) {
        this.fragment_count = num;
    }

    public final void setFrom_type(int i) {
        this.from_type = i;
    }

    public final void setLoki_id(String str) {
        this.loki_id = str;
    }

    public final void setMedia_id(String str) {
        this.media_id = str;
    }

    public final void setMusic_id(String str) {
        this.music_id = str;
    }

    public final void setRegion_key(String str) {
        this.region_key = str;
    }

    public final void setReq_id(String str) {
        this.req_id = str;
    }

    public final void setSdk_version(String str) {
        this.sdk_version = str;
    }

    public final void setSegment_info(String str) {
        this.segment_info = str;
    }

    public final void setSub_type(long j) {
        this.sub_type = j;
    }

    public final void setTags(List<String> list) {
        this.tags = list;
    }

    public final void setTemplate_id(String str) {
        this.template_id = str;
    }

    public final void setTitle(String str) {
        this.title = str;
    }

    public final void setType(long j) {
        this.type = j;
    }

    public final void setUseagmount(Long l) {
        this.useagmount = l;
    }

    public final void setVideo_map(CKGenericTemplateVideoMap cKGenericTemplateVideoMap) {
        this.video_map = cKGenericTemplateVideoMap;
    }

    public final void set_collected(boolean z) {
        this.is_collected = z;
    }

    public CKGenericTemplateModel(String str, String str2, long j, long j2, String str3, String str4, String str5, List<String> list, String str6, String str7, int i, String str8, Map<String, ? extends Object> map) {
        this.template_id = str;
        this.region_key = str2;
        this.type = j;
        this.sub_type = j2;
        this.media_id = str3;
        this.title = str4;
        this.desc = str5;
        this.tags = list;
        this.extra = str6;
        this.req_id = str7;
        this.from_type = i;
        this.biz_extra = str8;
        this.business_data = map;
        this.useagmount = -1L;
        this.fragment_count = -1;
    }
}
