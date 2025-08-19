package com.ss.ugc.aweme;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public final class PhotoModel implements Serializable {
    public transient Uri a;
    public Float imageCenterY;
    public List<TagBean> tagList = new ArrayList();
    public ImageUrlStruct urlStruct;

    public final Float getImageCenterY() {
        return this.imageCenterY;
    }

    public final Uri getLowImageUri() {
        return this.a;
    }

    public final List<TagBean> getTagList() {
        return this.tagList;
    }

    public final ImageUrlStruct getUrlStruct() {
        return this.urlStruct;
    }

    public int hashCode() {
        int iHashCode;
        ImageUrlStruct imageUrlStruct = this.urlStruct;
        if (imageUrlStruct != null) {
            iHashCode = imageUrlStruct.hashCode();
        } else {
            iHashCode = 0;
        }
        return (iHashCode * 31) + this.tagList.hashCode();
    }

    public final void setImageCenterY(Float f) {
        this.imageCenterY = f;
    }

    public final void setLowImageUri(Uri uri) {
        this.a = uri;
    }

    public final void setUrlStruct(ImageUrlStruct imageUrlStruct) {
        this.urlStruct = imageUrlStruct;
    }

    public final void setTagList(List<TagBean> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.tagList = list;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(PhotoModel.class, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.ugc.aweme.PhotoModel");
        try {
            if (!Intrinsics.areEqual(this.urlStruct, ((PhotoModel) obj).urlStruct)) {
                return false;
            }
            if (Intrinsics.areEqual(this.tagList, ((PhotoModel) obj).tagList)) {
                return true;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.u.aw.PhotoModel", "equ", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }
}
