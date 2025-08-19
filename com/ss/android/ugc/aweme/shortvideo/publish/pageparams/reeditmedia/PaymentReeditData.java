package com.ss.android.ugc.aweme.shortvideo.publish.pageparams.reeditmedia;

import X.C749360TKx;
import com.ss.ugc.aweme.ContentChargeStruct;
import com.ss.ugc.aweme.EntertainmentProductStruct;
import com.ss.ugc.aweme.creative.ChargeInfoAnchorInfoStruct;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes11.dex */
public final class PaymentReeditData implements Serializable {
    public static final C749360TKx Companion = new C749360TKx();
    public final String awemeId;
    public final ContentChargeStruct chargeContentInfo;
    public final String decryptionKey;
    public Map<String, String> extra;
    public final boolean isPaidVideo;
    public final EntertainmentProductStruct productInfo;
    public List<? extends ChargeInfoAnchorInfoStruct> reeditHistoryItemBindList;
    public final Integer videoDurationByAweme;

    public final String getAwemeId() {
        return this.awemeId;
    }

    public final ContentChargeStruct getChargeContentInfo() {
        return this.chargeContentInfo;
    }

    public final String getDecryptionKey() {
        return this.decryptionKey;
    }

    public final Map<String, String> getExtra() {
        return this.extra;
    }

    public final EntertainmentProductStruct getProductInfo() {
        return this.productInfo;
    }

    public final List<ChargeInfoAnchorInfoStruct> getReeditHistoryItemBindList() {
        return this.reeditHistoryItemBindList;
    }

    public final Integer getVideoDurationByAweme() {
        return this.videoDurationByAweme;
    }

    public final boolean isPaidVideo() {
        return this.isPaidVideo;
    }

    public final void setReeditHistoryItemBindList(List<? extends ChargeInfoAnchorInfoStruct> list) {
        this.reeditHistoryItemBindList = list;
    }

    public final void setExtra(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.extra = map;
    }

    public PaymentReeditData(boolean z, ContentChargeStruct contentChargeStruct, EntertainmentProductStruct entertainmentProductStruct, Integer num, String str, String str2, List<? extends ChargeInfoAnchorInfoStruct> list, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.isPaidVideo = z;
        this.chargeContentInfo = contentChargeStruct;
        this.productInfo = entertainmentProductStruct;
        this.videoDurationByAweme = num;
        this.awemeId = str;
        this.decryptionKey = str2;
        this.reeditHistoryItemBindList = list;
        this.extra = extra;
    }
}
