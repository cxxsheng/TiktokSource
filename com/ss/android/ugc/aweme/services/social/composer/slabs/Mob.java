package com.ss.android.ugc.aweme.services.social.composer.slabs;

import com.ss.android.ugc.aweme.services.composer.common.Slab;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes5.dex */
public final class Mob implements Slab, Serializable {
    public boolean isOwnVideo;
    public Map<String, String> passThrough;
    public String enterFrom = "";
    public String enterMethod = "";
    public String shootWay = "";
    public String shootEnterFrom = "";
    public String shootEnterMethod = "";
    public String contentType = "";
    public String contentSource = "";

    public final String getContentSource() {
        return this.contentSource;
    }

    public final String getContentType() {
        return this.contentType;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final String getEnterMethod() {
        return this.enterMethod;
    }

    public final Map<String, String> getPassThrough() {
        return this.passThrough;
    }

    public final String getShootEnterFrom() {
        return this.shootEnterFrom;
    }

    public final String getShootEnterMethod() {
        return this.shootEnterMethod;
    }

    public final String getShootWay() {
        return this.shootWay;
    }

    public final boolean isOwnVideo() {
        return this.isOwnVideo;
    }

    public final void setOwnVideo(boolean z) {
        this.isOwnVideo = z;
    }

    public final void setPassThrough(Map<String, String> map) {
        this.passThrough = map;
    }

    public final void setContentSource(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.contentSource = str;
    }

    public final void setContentType(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.contentType = str;
    }

    public final void setEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterFrom = str;
    }

    public final void setEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.enterMethod = str;
    }

    public final void setShootEnterFrom(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.shootEnterFrom = str;
    }

    public final void setShootEnterMethod(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.shootEnterMethod = str;
    }

    public final void setShootWay(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.shootWay = str;
    }

    public final void convertFromDTO(com.ss.ugc.aweme.creation.BizData bizData) {
        Intrinsics.checkNotNullParameter(bizData, "bizData");
        String str = new String();
        String enterFrom = bizData.getEnterFrom();
        if (enterFrom == null) {
            enterFrom = str;
        }
        this.enterFrom = enterFrom;
        String shootWay = bizData.getShootWay();
        if (shootWay == null) {
            shootWay = str;
        }
        this.shootWay = shootWay;
        String contentType = bizData.getContentType();
        if (contentType == null) {
            contentType = str;
        }
        this.contentType = contentType;
        String enterMethod = bizData.getEnterMethod();
        if (enterMethod == null) {
            enterMethod = str;
        }
        this.enterMethod = enterMethod;
        this.passThrough = bizData.getPassThrough();
        String contentSource = bizData.getContentSource();
        if (contentSource == null) {
            contentSource = str;
        }
        this.contentSource = contentSource;
        String shootEnterMethod = bizData.getShootEnterMethod();
        if (shootEnterMethod != null) {
            str = shootEnterMethod;
        }
        this.shootEnterMethod = str;
    }
}
