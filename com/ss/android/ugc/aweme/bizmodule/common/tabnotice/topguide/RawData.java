package com.ss.android.ugc.aweme.bizmodule.common.tabnotice.topguide;

import X.C984140bbl;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes17.dex */
public final class RawData {

    @SerializedName("card_raw_data")
    public final String cardRawData;

    @SerializedName("frequency_data")
    public final C984140bbl frequencyData;

    public final RawData copy(String str, C984140bbl c984140bbl) {
        return new RawData(str, c984140bbl);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RawData)) {
            return false;
        }
        RawData rawData = (RawData) obj;
        return Intrinsics.areEqual(this.cardRawData, rawData.cardRawData) && Intrinsics.areEqual(this.frequencyData, rawData.frequencyData);
    }

    public int hashCode() {
        String str = this.cardRawData;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C984140bbl c984140bbl = this.frequencyData;
        return iHashCode + (c984140bbl != null ? c984140bbl.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RawData(cardRawData=");
        sb.append(this.cardRawData);
        sb.append(", frequencyData=");
        sb.append(this.frequencyData);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getCardRawData() {
        return this.cardRawData;
    }

    public final C984140bbl getFrequencyData() {
        return this.frequencyData;
    }

    public RawData() {
        this(null, null);
    }

    public RawData(String str, C984140bbl c984140bbl) {
        this.cardRawData = str;
        this.frequencyData = c984140bbl;
    }
}
