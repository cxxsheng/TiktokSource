package com.ss.android.ugc.dynamic.network.api;

import Y.AFunctionS445S0100000_12;
import android.os.Parcel;
import android.os.Parcelable;
import com.bef.effectsdk.BuildConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.google.gson.JsonObject;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.utils.IntAsBooleanAdapter;
import com.ss.android.ugc.dynamic.network.BaseResponse;
import com.ss.android.ugc.dynamic.network.adapter.StringToJsonAdapterFactory;
import com.ss.android.ugc.dynamic.network.api.ActivityInfoApi;
import com.ss.android.ugc.dynamic.network.api.PreloadImageApi;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS309S0000000_12;
import kotlin.jvm.internal.AFLambdaS365S0000000_12;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class ActivityInfoApi {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS309S0000000_12.get$arr$(543));

    public interface Api {
        @GET("/aweme/commercial_shooter/activity_info")
        Observable<BaseResponse<JsonObject>> queryActivityInfoV1(@Query("activity_id") String str, @Query(Constants.EXTRA_KEY_APP_VERSION) String str2);

        @GET("/aweme/commercial_shooter/activity_info/v2")
        Observable<BaseResponse<ActivityInfo>> queryActivityInfoV2(@Query("activity_id") String str, @Query(Constants.EXTRA_KEY_APP_VERSION) String str2, @Query("effect_sdk_version") String str3, @Query("schema_mode_id") String str4);

        @GET("/aweme/commercial_shooter/activity_info/v2")
        Observable<BaseResponse<JsonObject>> queryActivityInfoV2String(@Query("activity_id") String str, @Query(Constants.EXTRA_KEY_APP_VERSION) String str2, @Query("effect_sdk_version") String str3, @Query("schema_mode_id") String str4);
    }

    public static final class ActivityInfo extends BaseResponse<ActivityInfo> implements Parcelable {
        public static final Parcelable.Creator<ActivityInfo> CREATOR = new Parcelable.Creator<ActivityInfo>() { // from class: X.0Kro
            @Override // android.os.Parcelable.Creator
            public final ActivityInfoApi.ActivityInfo[] newArray(int i) {
                return new ActivityInfoApi.ActivityInfo[i];
            }

            @Override // android.os.Parcelable.Creator
            public final ActivityInfoApi.ActivityInfo createFromParcel(Parcel parcel) {
                ActivityInfoApi.CommonConfig commonConfigCreateFromParcel;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                String string = parcel.readString();
                if (parcel.readInt() == 0) {
                    commonConfigCreateFromParcel = null;
                } else {
                    commonConfigCreateFromParcel = ActivityInfoApi.CommonConfig.CREATOR.createFromParcel(parcel);
                }
                return new ActivityInfoApi.ActivityInfo(string, commonConfigCreateFromParcel, parcel.readString());
            }
        };

        @SerializedName("activity_config")
        public String activityConfig;
        public String activityString;

        @SerializedName("common_config")
        public CommonConfig commonConfig;

        public final ActivityInfo copy(String str, CommonConfig commonConfig, String str2) {
            return new ActivityInfo(str, commonConfig, str2);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ActivityInfo)) {
                return false;
            }
            ActivityInfo activityInfo = (ActivityInfo) obj;
            return Intrinsics.areEqual(this.activityConfig, activityInfo.activityConfig) && Intrinsics.areEqual(this.commonConfig, activityInfo.commonConfig) && Intrinsics.areEqual(this.activityString, activityInfo.activityString);
        }

        public int hashCode() {
            String str = this.activityConfig;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            CommonConfig commonConfig = this.commonConfig;
            int iHashCode2 = (iHashCode + (commonConfig == null ? 0 : commonConfig.hashCode())) * 31;
            String str2 = this.activityString;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ActivityInfo(activityConfig=");
            sb.append(this.activityConfig);
            sb.append(", commonConfig=");
            sb.append(this.commonConfig);
            sb.append(", activityString=");
            sb.append(this.activityString);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.activityConfig);
            CommonConfig commonConfig = this.commonConfig;
            if (commonConfig == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                commonConfig.writeToParcel(dest, i);
            }
            dest.writeString(this.activityString);
        }

        public final String getActivityConfig() {
            return this.activityConfig;
        }

        public final String getActivityString() {
            return this.activityString;
        }

        public final CommonConfig getCommonConfig() {
            return this.commonConfig;
        }

        public ActivityInfo() {
            this("{}", new CommonConfig(new TemplateConfig(0, 0, new ShootConfig(false, false, false, ""), false), new LynxPkgSchema("", "", "", "", "", ""), false, null, CollectionsKt__CollectionsKt.emptyList(), null, CollectionsKt__CollectionsKt.emptyList()), null);
        }

        public final void setActivityConfig(String str) {
            this.activityConfig = str;
        }

        public final void setActivityString(String str) {
            this.activityString = str;
        }

        public final void setCommonConfig(CommonConfig commonConfig) {
            this.commonConfig = commonConfig;
        }

        public ActivityInfo(String str, CommonConfig commonConfig, String str2) {
            super(0, "", "", null);
            this.activityConfig = str;
            this.commonConfig = commonConfig;
            this.activityString = str2;
        }
    }

    public static final class CommonConfig implements Parcelable {
        public static final Parcelable.Creator<CommonConfig> CREATOR = new Parcelable.Creator<CommonConfig>() { // from class: X.0Kru
            @Override // android.os.Parcelable.Creator
            public final ActivityInfoApi.CommonConfig[] newArray(int i) {
                return new ActivityInfoApi.CommonConfig[i];
            }

            @Override // android.os.Parcelable.Creator
            public final ActivityInfoApi.CommonConfig createFromParcel(Parcel parcel) {
                ActivityInfoApi.TemplateConfig templateConfigCreateFromParcel;
                ActivityInfoApi.LynxPkgSchema lynxPkgSchemaCreateFromParcel;
                boolean z;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                PreloadImageApi.Resource resourceCreateFromParcel = null;
                if (parcel.readInt() == 0) {
                    templateConfigCreateFromParcel = null;
                } else {
                    templateConfigCreateFromParcel = ActivityInfoApi.TemplateConfig.CREATOR.createFromParcel(parcel);
                }
                ActivityInfoApi.TemplateConfig templateConfig = templateConfigCreateFromParcel;
                if (parcel.readInt() == 0) {
                    lynxPkgSchemaCreateFromParcel = null;
                } else {
                    lynxPkgSchemaCreateFromParcel = ActivityInfoApi.LynxPkgSchema.CREATOR.createFromParcel(parcel);
                }
                ActivityInfoApi.LynxPkgSchema lynxPkgSchema = lynxPkgSchemaCreateFromParcel;
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                String string = parcel.readString();
                ArrayList<String> arrayListCreateStringArrayList = parcel.createStringArrayList();
                if (parcel.readInt() != 0) {
                    resourceCreateFromParcel = PreloadImageApi.Resource.CREATOR.createFromParcel(parcel);
                }
                return new ActivityInfoApi.CommonConfig(templateConfig, lynxPkgSchema, z, string, arrayListCreateStringArrayList, resourceCreateFromParcel, parcel.createStringArrayList());
            }
        };

        @SerializedName("draw_award_info")
        public String drawAwardInfo;

        @SerializedName("mode")
        @JsonAdapter(IntAsBooleanAdapter.class)
        public boolean isPreview;

        @SerializedName("lynx_pkg_schema")
        @JsonAdapter(StringToJsonAdapterFactory.class)
        public final LynxPkgSchema lynxPkgSchema;

        @SerializedName("resource_list_new")
        public PreloadImageApi.Resource resource;

        @SerializedName("resource_list")
        public List<String> resourceList;

        @SerializedName("template_config")
        @JsonAdapter(StringToJsonAdapterFactory.class)
        public final TemplateConfig templateConfig;

        @SerializedName("url_prefix")
        public List<String> urlPrefixList;

        public final CommonConfig copy(TemplateConfig templateConfig, LynxPkgSchema lynxPkgSchema, boolean z, String str, List<String> resourceList, PreloadImageApi.Resource resource, List<String> urlPrefixList) {
            Intrinsics.checkNotNullParameter(resourceList, "resourceList");
            Intrinsics.checkNotNullParameter(urlPrefixList, "urlPrefixList");
            return new CommonConfig(templateConfig, lynxPkgSchema, z, str, resourceList, resource, urlPrefixList);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof CommonConfig)) {
                return false;
            }
            CommonConfig commonConfig = (CommonConfig) obj;
            return Intrinsics.areEqual(this.templateConfig, commonConfig.templateConfig) && Intrinsics.areEqual(this.lynxPkgSchema, commonConfig.lynxPkgSchema) && this.isPreview == commonConfig.isPreview && Intrinsics.areEqual(this.drawAwardInfo, commonConfig.drawAwardInfo) && Intrinsics.areEqual(this.resourceList, commonConfig.resourceList) && Intrinsics.areEqual(this.resource, commonConfig.resource) && Intrinsics.areEqual(this.urlPrefixList, commonConfig.urlPrefixList);
        }

        public int hashCode() {
            TemplateConfig templateConfig = this.templateConfig;
            int iHashCode = (templateConfig == null ? 0 : templateConfig.hashCode()) * 31;
            LynxPkgSchema lynxPkgSchema = this.lynxPkgSchema;
            int iHashCode2 = (((iHashCode + (lynxPkgSchema == null ? 0 : lynxPkgSchema.hashCode())) * 31) + (this.isPreview ? 1231 : 1237)) * 31;
            String str = this.drawAwardInfo;
            int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.resourceList.hashCode()) * 31;
            PreloadImageApi.Resource resource = this.resource;
            return ((iHashCode3 + (resource != null ? resource.hashCode() : 0)) * 31) + this.urlPrefixList.hashCode();
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("CommonConfig(templateConfig=");
            sb.append(this.templateConfig);
            sb.append(", lynxPkgSchema=");
            sb.append(this.lynxPkgSchema);
            sb.append(", isPreview=");
            sb.append(this.isPreview);
            sb.append(", drawAwardInfo=");
            sb.append(this.drawAwardInfo);
            sb.append(", resourceList=");
            sb.append(this.resourceList);
            sb.append(", resource=");
            sb.append(this.resource);
            sb.append(", urlPrefixList=");
            sb.append(this.urlPrefixList);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            TemplateConfig templateConfig = this.templateConfig;
            if (templateConfig == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                templateConfig.writeToParcel(dest, i);
            }
            LynxPkgSchema lynxPkgSchema = this.lynxPkgSchema;
            if (lynxPkgSchema == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                lynxPkgSchema.writeToParcel(dest, i);
            }
            dest.writeInt(this.isPreview ? 1 : 0);
            dest.writeString(this.drawAwardInfo);
            dest.writeStringList(this.resourceList);
            PreloadImageApi.Resource resource = this.resource;
            if (resource == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                resource.writeToParcel(dest, i);
            }
            dest.writeStringList(this.urlPrefixList);
        }

        public final String getDrawAwardInfo() {
            return this.drawAwardInfo;
        }

        public final LynxPkgSchema getLynxPkgSchema() {
            return this.lynxPkgSchema;
        }

        public final PreloadImageApi.Resource getResource() {
            return this.resource;
        }

        public final List<String> getResourceList() {
            return this.resourceList;
        }

        public final TemplateConfig getTemplateConfig() {
            return this.templateConfig;
        }

        public final List<String> getUrlPrefixList() {
            return this.urlPrefixList;
        }

        public final boolean isPreview() {
            return this.isPreview;
        }

        public CommonConfig() {
            this(new TemplateConfig(0, 0, new ShootConfig(false, false, false, ""), false), new LynxPkgSchema("", "", "", "", "", ""), false, null, CollectionsKt__CollectionsKt.emptyList(), null, CollectionsKt__CollectionsKt.emptyList());
        }

        public final void setDrawAwardInfo(String str) {
            this.drawAwardInfo = str;
        }

        public final void setPreview(boolean z) {
            this.isPreview = z;
        }

        public final void setResource(PreloadImageApi.Resource resource) {
            this.resource = resource;
        }

        public final void setResourceList(List<String> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.resourceList = list;
        }

        public final void setUrlPrefixList(List<String> list) {
            Intrinsics.checkNotNullParameter(list, "<set-?>");
            this.urlPrefixList = list;
        }

        public CommonConfig(TemplateConfig templateConfig, LynxPkgSchema lynxPkgSchema, boolean z, String str, List<String> resourceList, PreloadImageApi.Resource resource, List<String> urlPrefixList) {
            Intrinsics.checkNotNullParameter(resourceList, "resourceList");
            Intrinsics.checkNotNullParameter(urlPrefixList, "urlPrefixList");
            this.templateConfig = templateConfig;
            this.lynxPkgSchema = lynxPkgSchema;
            this.isPreview = z;
            this.drawAwardInfo = str;
            this.resourceList = resourceList;
            this.resource = resource;
            this.urlPrefixList = urlPrefixList;
        }
    }

    public static final class LynxPkgSchema implements Parcelable {
        public static final Parcelable.Creator<LynxPkgSchema> CREATOR = new Parcelable.Creator<LynxPkgSchema>() { // from class: X.0Krw
            @Override // android.os.Parcelable.Creator
            public final ActivityInfoApi.LynxPkgSchema[] newArray(int i) {
                return new ActivityInfoApi.LynxPkgSchema[i];
            }

            @Override // android.os.Parcelable.Creator
            public final ActivityInfoApi.LynxPkgSchema createFromParcel(Parcel parcel) {
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                return new ActivityInfoApi.LynxPkgSchema(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString());
            }
        };

        @SerializedName("publish_end")
        public final String publishEnd;

        @SerializedName("publish_end_test")
        public final String publishEndTest;

        @SerializedName("recordpage")
        public final String recordPage;

        @SerializedName("recordpage_test")
        public final String recordPageTest;

        @SerializedName("total")
        public final String total;

        @SerializedName("total_test")
        public final String totalTest;

        public final LynxPkgSchema copy(String str, String str2, String str3, String str4, String str5, String str6) {
            return new LynxPkgSchema(str, str2, str3, str4, str5, str6);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof LynxPkgSchema)) {
                return false;
            }
            LynxPkgSchema lynxPkgSchema = (LynxPkgSchema) obj;
            return Intrinsics.areEqual(this.recordPage, lynxPkgSchema.recordPage) && Intrinsics.areEqual(this.recordPageTest, lynxPkgSchema.recordPageTest) && Intrinsics.areEqual(this.publishEnd, lynxPkgSchema.publishEnd) && Intrinsics.areEqual(this.publishEndTest, lynxPkgSchema.publishEndTest) && Intrinsics.areEqual(this.total, lynxPkgSchema.total) && Intrinsics.areEqual(this.totalTest, lynxPkgSchema.totalTest);
        }

        public int hashCode() {
            String str = this.recordPage;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.recordPageTest;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.publishEnd;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.publishEndTest;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.total;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.totalTest;
            return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("LynxPkgSchema(recordPage=");
            sb.append(this.recordPage);
            sb.append(", recordPageTest=");
            sb.append(this.recordPageTest);
            sb.append(", publishEnd=");
            sb.append(this.publishEnd);
            sb.append(", publishEndTest=");
            sb.append(this.publishEndTest);
            sb.append(", total=");
            sb.append(this.total);
            sb.append(", totalTest=");
            sb.append(this.totalTest);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeString(this.recordPage);
            dest.writeString(this.recordPageTest);
            dest.writeString(this.publishEnd);
            dest.writeString(this.publishEndTest);
            dest.writeString(this.total);
            dest.writeString(this.totalTest);
        }

        public final String getPublishEnd() {
            return this.publishEnd;
        }

        public final String getPublishEndTest() {
            return this.publishEndTest;
        }

        public final String getRecordPage() {
            return this.recordPage;
        }

        public final String getRecordPageTest() {
            return this.recordPageTest;
        }

        public final String getTotal() {
            return this.total;
        }

        public final String getTotalTest() {
            return this.totalTest;
        }

        public LynxPkgSchema() {
            this("", "", "", "", "", "");
        }

        public LynxPkgSchema(String str, String str2, String str3, String str4, String str5, String str6) {
            this.recordPage = str;
            this.recordPageTest = str2;
            this.publishEnd = str3;
            this.publishEndTest = str4;
            this.total = str5;
            this.totalTest = str6;
        }
    }

    public static final class ShootConfig implements Parcelable {
        public static final Parcelable.Creator<ShootConfig> CREATOR = new Parcelable.Creator<ShootConfig>() { // from class: X.0Krs
            @Override // android.os.Parcelable.Creator
            public final ActivityInfoApi.ShootConfig[] newArray(int i) {
                return new ActivityInfoApi.ShootConfig[i];
            }

            @Override // android.os.Parcelable.Creator
            public final ActivityInfoApi.ShootConfig createFromParcel(Parcel parcel) {
                boolean z;
                boolean z2;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                boolean z3 = true;
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (parcel.readInt() != 0) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (parcel.readInt() == 0) {
                    z3 = false;
                }
                return new ActivityInfoApi.ShootConfig(z, z2, z3, parcel.readString());
            }
        };

        @SerializedName("camera_position")
        public String cameraPosition;

        @SerializedName("check_camera_auth")
        public boolean checkCameraAuth;

        @SerializedName("check_micro_auth")
        public boolean checkMicroAuth;

        @SerializedName("check_storage_auth")
        public boolean checkStorageAuth;

        public final ShootConfig copy(boolean z, boolean z2, boolean z3, String str) {
            return new ShootConfig(z, z2, z3, str);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof ShootConfig)) {
                return false;
            }
            ShootConfig shootConfig = (ShootConfig) obj;
            return this.checkCameraAuth == shootConfig.checkCameraAuth && this.checkMicroAuth == shootConfig.checkMicroAuth && this.checkStorageAuth == shootConfig.checkStorageAuth && Intrinsics.areEqual(this.cameraPosition, shootConfig.cameraPosition);
        }

        public int hashCode() {
            int i = (((((this.checkCameraAuth ? 1231 : 1237) * 31) + (this.checkMicroAuth ? 1231 : 1237)) * 31) + (this.checkStorageAuth ? 1231 : 1237)) * 31;
            String str = this.cameraPosition;
            return i + (str == null ? 0 : str.hashCode());
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ShootConfig(checkCameraAuth=");
            sb.append(this.checkCameraAuth);
            sb.append(", checkMicroAuth=");
            sb.append(this.checkMicroAuth);
            sb.append(", checkStorageAuth=");
            sb.append(this.checkStorageAuth);
            sb.append(", cameraPosition=");
            sb.append(this.cameraPosition);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.checkCameraAuth ? 1 : 0);
            dest.writeInt(this.checkMicroAuth ? 1 : 0);
            dest.writeInt(this.checkStorageAuth ? 1 : 0);
            dest.writeString(this.cameraPosition);
        }

        public final String getCameraPosition() {
            return this.cameraPosition;
        }

        public final boolean getCheckCameraAuth() {
            return this.checkCameraAuth;
        }

        public final boolean getCheckMicroAuth() {
            return this.checkMicroAuth;
        }

        public final boolean getCheckStorageAuth() {
            return this.checkStorageAuth;
        }

        public ShootConfig() {
            this(false, false, false, "");
        }

        public final void setCameraPosition(String str) {
            this.cameraPosition = str;
        }

        public final void setCheckCameraAuth(boolean z) {
            this.checkCameraAuth = z;
        }

        public final void setCheckMicroAuth(boolean z) {
            this.checkMicroAuth = z;
        }

        public final void setCheckStorageAuth(boolean z) {
            this.checkStorageAuth = z;
        }

        public ShootConfig(boolean z, boolean z2, boolean z3, String str) {
            this.checkCameraAuth = z;
            this.checkMicroAuth = z2;
            this.checkStorageAuth = z3;
            this.cameraPosition = str;
        }
    }

    public static final class TemplateConfig implements Parcelable {
        public static final Parcelable.Creator<TemplateConfig> CREATOR = new Parcelable.Creator<TemplateConfig>() { // from class: X.0Krt
            @Override // android.os.Parcelable.Creator
            public final ActivityInfoApi.TemplateConfig[] newArray(int i) {
                return new ActivityInfoApi.TemplateConfig[i];
            }

            @Override // android.os.Parcelable.Creator
            public final ActivityInfoApi.TemplateConfig createFromParcel(Parcel parcel) {
                ActivityInfoApi.ShootConfig shootConfigCreateFromParcel;
                boolean z;
                Intrinsics.checkNotNullParameter(parcel, "parcel");
                int i = parcel.readInt();
                int i2 = parcel.readInt();
                if (parcel.readInt() == 0) {
                    shootConfigCreateFromParcel = null;
                } else {
                    shootConfigCreateFromParcel = ActivityInfoApi.ShootConfig.CREATOR.createFromParcel(parcel);
                }
                ActivityInfoApi.ShootConfig shootConfig = shootConfigCreateFromParcel;
                if (parcel.readInt() != 0) {
                    z = true;
                } else {
                    z = false;
                }
                return new ActivityInfoApi.TemplateConfig(i, i2, shootConfig, z);
            }
        };

        @SerializedName("return_source_page_after_publish")
        public final boolean returnSourcePageAfterPublish;

        @SerializedName("shoot_config")
        public final ShootConfig shootConfig;

        @SerializedName("template_type")
        public int templateType;

        @SerializedName("version")
        public int version;

        public final TemplateConfig copy(int i, int i2, ShootConfig shootConfig, boolean z) {
            return new TemplateConfig(i, i2, shootConfig, z);
        }

        @Override // android.os.Parcelable
        public final int describeContents() {
            return 0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof TemplateConfig)) {
                return false;
            }
            TemplateConfig templateConfig = (TemplateConfig) obj;
            return this.version == templateConfig.version && this.templateType == templateConfig.templateType && Intrinsics.areEqual(this.shootConfig, templateConfig.shootConfig) && this.returnSourcePageAfterPublish == templateConfig.returnSourcePageAfterPublish;
        }

        public int hashCode() {
            int i = ((this.version * 31) + this.templateType) * 31;
            ShootConfig shootConfig = this.shootConfig;
            return ((i + (shootConfig == null ? 0 : shootConfig.hashCode())) * 31) + (this.returnSourcePageAfterPublish ? 1231 : 1237);
        }

        public String toString() {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TemplateConfig(version=");
            sb.append(this.version);
            sb.append(", templateType=");
            sb.append(this.templateType);
            sb.append(", shootConfig=");
            sb.append(this.shootConfig);
            sb.append(", returnSourcePageAfterPublish=");
            sb.append(this.returnSourcePageAfterPublish);
            sb.append(')');
            return StringBuilderCache.release(sb);
        }

        @Override // android.os.Parcelable
        public final void writeToParcel(Parcel dest, int i) {
            Intrinsics.checkNotNullParameter(dest, "dest");
            dest.writeInt(this.version);
            dest.writeInt(this.templateType);
            ShootConfig shootConfig = this.shootConfig;
            if (shootConfig == null) {
                dest.writeInt(0);
            } else {
                dest.writeInt(1);
                shootConfig.writeToParcel(dest, i);
            }
            dest.writeInt(this.returnSourcePageAfterPublish ? 1 : 0);
        }

        public final boolean getReturnSourcePageAfterPublish() {
            return this.returnSourcePageAfterPublish;
        }

        public final ShootConfig getShootConfig() {
            return this.shootConfig;
        }

        public final int getTemplateType() {
            return this.templateType;
        }

        public final int getVersion() {
            return this.version;
        }

        public TemplateConfig() {
            this(0, 0, new ShootConfig(false, false, false, ""), false);
        }

        public final void setTemplateType(int i) {
            this.templateType = i;
        }

        public final void setVersion(int i) {
            this.version = i;
        }

        public TemplateConfig(int i, int i2, ShootConfig shootConfig, boolean z) {
            this.version = i;
            this.templateType = i2;
            this.shootConfig = shootConfig;
            this.returnSourcePageAfterPublish = z;
        }
    }

    public static Observable LIZ(String activityId, String appVersion, String schemaModeID) {
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(schemaModeID, "schemaModeID");
        Observable<R> map = ((Api) LIZ.getValue()).queryActivityInfoV2String(activityId, appVersion, BuildConfig.VERSION_NAME, schemaModeID).map(new AFunctionS445S0100000_12((Function1) AFLambdaS365S0000000_12.get$arr$(923), 42));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
