package com.ss.android.ugc.aweme.poi.viewmodel;

import com.ss.android.ugc.aweme.poi.ui.map.PoiMapConstants$PoiMapStyle;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes38.dex */
public final class PoiMapParams implements Serializable {
    public boolean isLocal;
    public int nearbyCount;
    public boolean showModal;
    public boolean showNavi;
    public float zoom;
    public String aid = "";
    public String authorId = "";
    public String poiId = "";
    public String backendTypeCode = "";
    public String city = "";
    public String enterFrom = "";
    public String enterMethod = "";
    public String enterId = "";
    public int poiMapStyle = PoiMapConstants$PoiMapStyle.NORMAL.getValue();
    public String previousPage = "";
    public String previousPageEnterMethod = "";
    public String poiLatitude = "";
    public String poiLongitude = "";
    public String poiName = "";
    public String poiAddress = "";
    public String sessionId = "";
    public String mapSessionId = "";
    public String naviTransport = "";
    public String saleChannel = "";

    public final String getAid() {
        return this.aid;
    }

    public final String getAuthorId() {
        return this.authorId;
    }

    public final String getBackendTypeCode() {
        return this.backendTypeCode;
    }

    public final String getCity() {
        return this.city;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterId() {
        return this.enterId;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final String getMapSessionId() {
        return this.mapSessionId;
    }

    public final String getNaviTransport() {
        return this.naviTransport;
    }

    public final int getNearbyCount() {
        return this.nearbyCount;
    }

    public final String getPoiAddress() {
        return this.poiAddress;
    }

    public final String getPoiId() {
        return this.poiId;
    }

    public final String getPoiLatitude() {
        return this.poiLatitude;
    }

    public final String getPoiLongitude() {
        return this.poiLongitude;
    }

    public final int getPoiMapStyle() {
        return this.poiMapStyle;
    }

    public final String getPoiName() {
        return this.poiName;
    }

    public final String getPreviousPage() {
        return this.previousPage;
    }

    public final String getPreviousPageEnterMethod() {
        return this.previousPageEnterMethod;
    }

    public final String getSaleChannel() {
        return this.saleChannel;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final boolean getShowModal() {
        return this.showModal;
    }

    public final boolean getShowNavi() {
        return this.showNavi;
    }

    public final float getZoom() {
        return this.zoom;
    }

    public final boolean isLocal() {
        return this.isLocal;
    }

    public final void setLocal(boolean z) {
        this.isLocal = z;
    }

    public final void setNearbyCount(int i) {
        this.nearbyCount = i;
    }

    public final void setPoiMapStyle(int i) {
        this.poiMapStyle = i;
    }

    public final void setShowModal(boolean z) {
        this.showModal = z;
    }

    public final void setShowNavi(boolean z) {
        this.showNavi = z;
    }

    public final void setZoom(float f) {
        this.zoom = f;
    }

    public final void setAid(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.aid = str;
    }

    public final void setAuthorId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.authorId = str;
    }

    public final void setBackendTypeCode(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.backendTypeCode = str;
    }

    public final void setCity(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.city = str;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setEnterId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterId = str;
    }

    public final void setEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterMethod = str;
    }

    public final void setMapSessionId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mapSessionId = str;
    }

    public final void setNaviTransport(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.naviTransport = str;
    }

    public final void setPoiAddress(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.poiAddress = str;
    }

    public final void setPoiId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.poiId = str;
    }

    public final void setPoiLatitude(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.poiLatitude = str;
    }

    public final void setPoiLongitude(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.poiLongitude = str;
    }

    public final void setPoiName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.poiName = str;
    }

    public final void setPreviousPage(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.previousPage = str;
    }

    public final void setPreviousPageEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.previousPageEnterMethod = str;
    }

    public final void setSaleChannel(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.saleChannel = str;
    }

    public final void setSessionId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sessionId = str;
    }
}
