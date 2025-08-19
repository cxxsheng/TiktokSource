package com.ss.android.ugc.aweme.im.business.wallpapersettingpage;

import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.service.model.PhotoParam;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import java.io.Serializable;

/* loaded from: classes6.dex */
public final class WallpaperPreviewData implements Serializable {
    public PhotoParam photoParam;
    public int scene;
    public String uri;
    public String url;
    public EncryptUrlModel urlModel;

    public final PhotoParam getPhotoParam() {
        return this.photoParam;
    }

    public final int getScene() {
        return this.scene;
    }

    public final String getUri() {
        return this.uri;
    }

    public final String getUrl() {
        return this.url;
    }

    public final EncryptUrlModel getUrlModel() {
        return this.urlModel;
    }

    public final boolean isValid() {
        String str;
        String str2;
        String str3;
        int i = this.scene;
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && (str3 = this.uri) != null && str3.length() != 0) {
                    return true;
                }
            } else {
                String str4 = this.uri;
                if ((str4 != null && str4.length() != 0 && (str2 = this.url) != null && str2.length() != 0) || (str = this.uri) == null || str.length() == 0) {
                    return true;
                }
            }
        } else if (this.photoParam != null) {
            return true;
        }
        return false;
    }

    public final boolean isValidV1() {
        EncryptUrlModel encryptUrlModel;
        String oid;
        String str;
        int i = this.scene;
        if (i != 1) {
            if (i != 2) {
                if (i == 3 && (str = this.uri) != null && str.length() != 0) {
                    return true;
                }
            } else {
                EncryptUrlModel encryptUrlModel2 = this.urlModel;
                if ((encryptUrlModel2 != null && IMExtensionsKt.isNonNullOrEmpty(encryptUrlModel2.getOid())) || (encryptUrlModel = this.urlModel) == null || (oid = encryptUrlModel.getOid()) == null || oid.length() == 0) {
                    return true;
                }
            }
        } else if (this.photoParam != null) {
            return true;
        }
        return false;
    }

    public final void setPhotoParam(PhotoParam photoParam) {
        this.photoParam = photoParam;
    }

    public final void setScene(int i) {
        this.scene = i;
    }

    public final void setUri(String str) {
        this.uri = str;
    }

    public final void setUrl(String str) {
        this.url = str;
    }

    public final void setUrlModel(EncryptUrlModel encryptUrlModel) {
        this.urlModel = encryptUrlModel;
    }
}
