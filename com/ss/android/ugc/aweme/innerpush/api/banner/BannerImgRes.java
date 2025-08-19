package com.ss.android.ugc.aweme.innerpush.api.banner;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes44.dex */
public final class BannerImgRes {
    public String callerId;
    public int posi;
    public int resID;
    public AvatarResType type;
    public String url;
    public UrlModel urlModel;

    public final BannerImgRes copy(String str, UrlModel urlModel, int i, AvatarResType type, String callerId, int i2) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        return new BannerImgRes(str, urlModel, i, type, callerId, i2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BannerImgRes)) {
            return false;
        }
        BannerImgRes bannerImgRes = (BannerImgRes) obj;
        return Intrinsics.areEqual(this.url, bannerImgRes.url) && Intrinsics.areEqual(this.urlModel, bannerImgRes.urlModel) && this.resID == bannerImgRes.resID && this.type == bannerImgRes.type && Intrinsics.areEqual(this.callerId, bannerImgRes.callerId) && this.posi == bannerImgRes.posi;
    }

    public int hashCode() {
        String str = this.url;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        UrlModel urlModel = this.urlModel;
        return ((((((((iHashCode + (urlModel != null ? urlModel.hashCode() : 0)) * 31) + this.resID) * 31) + this.type.hashCode()) * 31) + this.callerId.hashCode()) * 31) + this.posi;
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BannerImgRes(url=");
        sb.append(this.url);
        sb.append(", urlModel=");
        sb.append(this.urlModel);
        sb.append(", resID=");
        sb.append(this.resID);
        sb.append(", type=");
        sb.append(this.type);
        sb.append(", callerId=");
        sb.append(this.callerId);
        sb.append(", posi=");
        sb.append(this.posi);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCallerId() {
        return this.callerId;
    }

    public final int getPosi() {
        return this.posi;
    }

    public final int getResID() {
        return this.resID;
    }

    public final AvatarResType getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public final UrlModel getUrlModel() {
        return this.urlModel;
    }

    public BannerImgRes() {
        this(null, null, -1, AvatarResType.STATIC, "", 0);
    }

    public final boolean isAvailable() {
        if (TextUtils.isEmpty(this.url) && this.urlModel == null && this.resID == -1) {
            return false;
        }
        return true;
    }

    public final void setPosi(int i) {
        this.posi = i;
    }

    public final void setResID(int i) {
        this.resID = i;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setUrlModel(UrlModel urlModel) {
        this.urlModel = urlModel;
    }

    public final void setCallerId(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.callerId = str;
    }

    public final void setRes(int i) {
        this.url = null;
        this.urlModel = null;
        this.resID = i;
    }

    public final void setType(AvatarResType avatarResType) {
        Intrinsics.checkNotNullParameter(avatarResType, "<set-?>");
        this.type = avatarResType;
    }

    public final void setRes(UrlModel urlModel) {
        this.url = null;
        this.urlModel = urlModel;
        this.resID = -1;
    }

    public final void setRes(String str) {
        this.url = str;
        this.urlModel = null;
        this.resID = -1;
    }

    public BannerImgRes(String str, UrlModel urlModel, int i, AvatarResType type, String callerId, int i2) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(callerId, "callerId");
        this.url = str;
        this.urlModel = urlModel;
        this.resID = i;
        this.type = type;
        this.callerId = callerId;
        this.posi = i2;
    }
}
