package com.ss.android.ugc.aweme.poi.model;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.discover.model.Challenge;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class PoiQRDetailStruct extends BaseResponse implements Serializable {

    @SerializedName("coupon_activity")
    public final PoiCouponActivityStruct activity;

    @SerializedName("challenge")
    public final Challenge challenge;
    public Exception poiActivityException;

    public final PoiQRDetailStruct copy(PoiCouponActivityStruct poiCouponActivityStruct, Challenge challenge) {
        return new PoiQRDetailStruct(poiCouponActivityStruct, challenge);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PoiQRDetailStruct)) {
            return false;
        }
        PoiQRDetailStruct poiQRDetailStruct = (PoiQRDetailStruct) obj;
        return Intrinsics.areEqual(this.activity, poiQRDetailStruct.activity) && Intrinsics.areEqual(this.challenge, poiQRDetailStruct.challenge);
    }

    public int hashCode() {
        PoiCouponActivityStruct poiCouponActivityStruct = this.activity;
        int iHashCode = (poiCouponActivityStruct == null ? 0 : poiCouponActivityStruct.hashCode()) * 31;
        Challenge challenge = this.challenge;
        return iHashCode + (challenge != null ? challenge.hashCode() : 0);
    }

    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse
    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PoiQRDetailStruct(activity=");
        sb.append(this.activity);
        sb.append(", challenge=");
        sb.append(this.challenge);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final PoiCouponActivityStruct getActivity() {
        return this.activity;
    }

    public final Challenge getChallenge() {
        return this.challenge;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.ss.android.ugc.aweme.base.api.BaseResponse, com.ss.android.ugc.aweme.base.api.ModelChecker
    public <T> T checkValid() {
        try {
            super.checkValid();
            return this;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.mo.poi135", "chval", "java/lang/Exception", ProfileManager.VERSION);
            this.poiActivityException = e;
            return this;
        }
    }

    public PoiQRDetailStruct(PoiCouponActivityStruct poiCouponActivityStruct, Challenge challenge) {
        this.activity = poiCouponActivityStruct;
        this.challenge = challenge;
    }
}
