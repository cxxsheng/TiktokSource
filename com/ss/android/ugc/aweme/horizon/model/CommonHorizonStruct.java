package com.ss.android.ugc.aweme.horizon.model;

import X.C1656850t6m;
import X.C1660790tD8;
import X.C1662330tFc;
import X.C218400m3;
import X.C2226908hE;
import X.C2227308hI;
import X.InterfaceC1660550tCk;
import X.InterfaceC20076613aD;
import android.net.Uri;
import com.bytedance.android.horizon.base.model.HorizonStruct;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.horizon.utils.CommonHorizonUtils;
import com.ss.ugc.aweme.ImageUrlStruct;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes28.dex */
public class CommonHorizonStruct extends HorizonStruct {
    public transient Uri a;
    public Aweme aweme;
    public final Map<String, InterfaceC1660550tCk> bizStructDataMap;
    public final String enterFrom;
    public Float imageCenterY;
    public C1662330tFc photoModel;
    public ImageUrlStruct urlStruct;
    public C1660790tD8 videoModel;

    public final Aweme getAweme() {
        return this.aweme;
    }

    @Override // com.bytedance.android.horizon.base.model.HorizonStruct
    public Map<String, InterfaceC1660550tCk> getBizStructDataMap() {
        return this.bizStructDataMap;
    }

    public final String getEnterFrom() {
        return this.enterFrom;
    }

    public final Float getImageCenterY() {
        return this.imageCenterY;
    }

    public final Uri getLowImageUri() {
        return this.a;
    }

    public final ImageUrlStruct getUrlStruct() {
        return this.urlStruct;
    }

    @Override // com.bytedance.android.horizon.base.model.HorizonStruct
    public C1660790tD8 getVideoModel() {
        if (this.videoModel == null) {
            this.videoModel = LIZ();
        }
        return this.videoModel;
    }

    public int hashCode() {
        int iHashCode;
        ImageUrlStruct imageUrlStruct = this.urlStruct;
        if (imageUrlStruct != null) {
            iHashCode = imageUrlStruct.hashCode();
        } else {
            iHashCode = 0;
        }
        return iHashCode * 31;
    }

    @Override // com.bytedance.android.horizon.base.model.HorizonStruct
    public C1662330tFc getPhotoModel() {
        if (this.photoModel == null) {
            Lazy lazy = HorizonModelHelper.LIZ;
            ImageUrlStruct imageUrlStruct = this.urlStruct;
            CommonHorizonUtils commonHorizonUtils = CommonHorizonUtils.INSTANCE;
            Aweme aweme = this.aweme;
            commonHorizonUtils.getClass();
            this.photoModel = new C1662330tFc(HorizonModelHelper.LIZIZ(imageUrlStruct, CommonHorizonUtils.LJ(aweme)));
        }
        return this.photoModel;
    }

    @Override // com.bytedance.android.horizon.base.model.HorizonStruct
    public boolean updateModel() {
        this.videoModel = LIZ();
        Lazy lazy = HorizonModelHelper.LIZ;
        ImageUrlStruct imageUrlStruct = this.urlStruct;
        CommonHorizonUtils commonHorizonUtils = CommonHorizonUtils.INSTANCE;
        Aweme aweme = this.aweme;
        commonHorizonUtils.getClass();
        this.photoModel = new C1662330tFc(HorizonModelHelper.LIZIZ(imageUrlStruct, CommonHorizonUtils.LJ(aweme)));
        return true;
    }

    public final C1660790tD8 LIZ() {
        boolean z;
        C2226908hE c2226908hELIZ;
        Video video;
        UrlModel cover;
        String uri;
        if (C218400m3.LIZ) {
            z = !CommonAdDataBaseUtils.LJL(this.aweme);
        } else {
            z = true;
        }
        Lazy lazy = HorizonModelHelper.LIZ;
        ImageUrlStruct urlStruct = getUrlStruct();
        if (urlStruct != null && (video = urlStruct.video) != null && (cover = video.getCover()) != null && (uri = cover.getUri()) != null && uri.length() != 0) {
            c2226908hELIZ = C2227308hI.LIZ(cover);
        } else {
            c2226908hELIZ = HorizonModelHelper.LIZ(urlStruct);
        }
        InterfaceC20076613aD interfaceC20076613aDLJ = HorizonModelHelper.LJ(this);
        C1656850t6m c1656850t6m = new C1656850t6m();
        c1656850t6m.LIZ = z;
        return new C1660790tD8(c2226908hELIZ, interfaceC20076613aDLJ, c1656850t6m);
    }

    public final void setAweme(Aweme aweme) {
        this.aweme = aweme;
    }

    public final void setImageCenterY(Float f) {
        this.imageCenterY = f;
    }

    public final void setLowImageUri(Uri uri) {
        this.a = uri;
    }

    public final void setUrlStruct(ImageUrlStruct imageUrlStruct) {
        Intrinsics.checkNotNullParameter(imageUrlStruct, "<set-?>");
        this.urlStruct = imageUrlStruct;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls2, cls)) {
            return false;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.ss.android.ugc.aweme.horizon.model.CommonHorizonStruct");
        try {
            if (Intrinsics.areEqual(this.urlStruct, ((CommonHorizonStruct) obj).urlStruct)) {
                return true;
            }
            return false;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hor.mo.com256", "equ", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            return false;
        }
    }

    public CommonHorizonStruct(ImageUrlStruct urlStruct, Aweme aweme, String str) {
        Intrinsics.checkNotNullParameter(urlStruct, "urlStruct");
        this.urlStruct = urlStruct;
        this.aweme = aweme;
        this.enterFrom = str;
        this.bizStructDataMap = new ConcurrentHashMap();
    }
}
