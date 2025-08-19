package com.ss.android.ugc.aweme.discover.absettings;

import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.bytedance.vcloud.vctrace.BuildConfig;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS339S0000000_41;

@SettingsKey("search_poi_info_request_config")
/* loaded from: classes37.dex */
public final class SearchLifeLocationDialogConfig {

    @Group(isDefault = true, value = "默认空")
    public static final PoiInfoRequestConfig LIZ;
    public static final Lazy LIZIZ;

    public static final class LocationRequest implements Serializable {

        @SerializedName("action_text")
        public String actionText;

        @SerializedName("cancel_text")
        public String cancelText;

        @SerializedName("sub_title")
        public String subTitle;

        @SerializedName(MiPushMessage.KEY_TITLE)
        public String title;

        public final String getActionText() {
            return this.actionText;
        }

        public final String getCancelText() {
            return this.cancelText;
        }

        public final String getSubTitle() {
            return this.subTitle;
        }

        public final String getTitle() {
            return this.title;
        }

        public final void setActionText(String str) {
            this.actionText = str;
        }

        public final void setCancelText(String str) {
            this.cancelText = str;
        }

        public final void setSubTitle(String str) {
            this.subTitle = str;
        }

        public final void setTitle(String str) {
            this.title = str;
        }
    }

    public static final class PoiInfoRequestConfig implements Serializable {

        @SerializedName("location_authorization_bar_config")
        public LocationRequest locationAuthorizationBar;

        @SerializedName("location_authorization_request")
        public LocationRequest locationAuthorizationRequest;

        @SerializedName("location_service_request")
        public LocationRequest locationServiceRequest;

        public final LocationRequest getLocationAuthorizationBar() {
            return this.locationAuthorizationBar;
        }

        public final LocationRequest getLocationAuthorizationRequest() {
            return this.locationAuthorizationRequest;
        }

        public final LocationRequest getLocationServiceRequest() {
            return this.locationServiceRequest;
        }

        public final void setLocationAuthorizationBar(LocationRequest locationRequest) {
            this.locationAuthorizationBar = locationRequest;
        }

        public final void setLocationAuthorizationRequest(LocationRequest locationRequest) {
            this.locationAuthorizationRequest = locationRequest;
        }

        public final void setLocationServiceRequest(LocationRequest locationRequest) {
            this.locationServiceRequest = locationRequest;
        }
    }

    static {
        PoiInfoRequestConfig poiInfoRequestConfig = new PoiInfoRequestConfig();
        LocationRequest locationRequest = new LocationRequest();
        locationRequest.setTitle("定位服务未开启");
        locationRequest.setSubTitle("手机定位服务未开启，定位功能无法使用。请开启“访问位置信息”");
        locationRequest.setActionText("去设置");
        locationRequest.setCancelText("暂不");
        poiInfoRequestConfig.setLocationServiceRequest(locationRequest);
        LocationRequest locationRequest2 = new LocationRequest();
        locationRequest2.setTitle("开启定位，发现身边更多优惠");
        locationRequest2.setSubTitle("权限管理-位置信息-使用时允许");
        locationRequest2.setActionText("去开启");
        locationRequest2.setCancelText("暂不开启");
        poiInfoRequestConfig.setLocationAuthorizationRequest(locationRequest2);
        LIZ = poiInfoRequestConfig;
        LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS339S0000000_41.get$arr$(BuildConfig.VERSION_CODE));
    }
}
