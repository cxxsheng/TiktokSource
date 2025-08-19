package com.ss.android.ugc.aweme.feed.model;

import X.C445510HSg;
import android.os.Parcel;
import android.os.Parcelable;
import java.io.Serializable;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes51.dex */
public final class PoiAnchorDataWrapper implements Serializable, Parcelable {
    public static final Parcelable.Creator<PoiAnchorDataWrapper> CREATOR = new C445510HSg(PoiAnchorDataWrapper.class);
    public long cardExpireTime;
    public AnchorCardStatus cardStatus;
    public Map<String, ? extends Object> data;
    public AnchorCardGeckoStatus geckoLoadStatus;
    public boolean hasDownGrade;
    public boolean hasShownCard;
    public Boolean isCardClickClose;
    public Boolean isCardShow;
    public long requestBackTime;
    public TempoEnginStatus tempoEngineStatus;

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i) {
        parcel.writeParcelable(this.cardStatus, i);
        parcel.writeMap(this.data);
        if (this.isCardShow == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isCardShow.booleanValue() ? (byte) 1 : (byte) 0);
        }
        if (this.isCardClickClose == null) {
            parcel.writeByte((byte) 0);
        } else {
            parcel.writeByte((byte) 1);
            parcel.writeByte(this.isCardClickClose.booleanValue() ? (byte) 1 : (byte) 0);
        }
        parcel.writeLong(this.requestBackTime);
        parcel.writeLong(this.cardExpireTime);
        parcel.writeParcelable(this.geckoLoadStatus, i);
        parcel.writeByte(this.hasShownCard ? (byte) 1 : (byte) 0);
        parcel.writeParcelable(this.tempoEngineStatus, i);
        parcel.writeByte(this.hasDownGrade ? (byte) 1 : (byte) 0);
    }

    public final long getCardExpireTime() {
        return this.cardExpireTime;
    }

    public final AnchorCardStatus getCardStatus() {
        return this.cardStatus;
    }

    public final Map<String, Object> getData() {
        return this.data;
    }

    public final AnchorCardGeckoStatus getGeckoLoadStatus() {
        return this.geckoLoadStatus;
    }

    public final boolean getHasDownGrade() {
        return this.hasDownGrade;
    }

    public final boolean getHasShownCard() {
        return this.hasShownCard;
    }

    public final long getRequestBackTime() {
        return this.requestBackTime;
    }

    public final TempoEnginStatus getTempoEngineStatus() {
        return this.tempoEngineStatus;
    }

    public final Boolean isCardClickClose() {
        return this.isCardClickClose;
    }

    public final Boolean isCardShow() {
        return this.isCardShow;
    }

    public PoiAnchorDataWrapper() {
        Boolean bool = Boolean.FALSE;
        this.isCardShow = bool;
        this.isCardClickClose = bool;
    }

    public final boolean isLoading() {
        if (this.cardStatus == AnchorCardStatus.Loading) {
            return true;
        }
        return false;
    }

    public final boolean isCardDataExpire() {
        Integer num;
        Map<String, ? extends Object> map = this.data;
        if (map == null) {
            return true;
        }
        Intrinsics.checkNotNull(map);
        Object obj = map.get("status_code");
        if (!(obj instanceof Integer) || (num = (Integer) obj) == null || num.intValue() != 0) {
            return true;
        }
        Map<String, ? extends Object> map2 = this.data;
        Intrinsics.checkNotNull(map2);
        if (map2.get("card_info") == null || (System.currentTimeMillis() - this.requestBackTime) / 1000 > this.cardExpireTime) {
            return true;
        }
        return false;
    }

    public final void setCardClickClose(Boolean bool) {
        this.isCardClickClose = bool;
    }

    public final void setCardExpireTime(long j) {
        this.cardExpireTime = j;
    }

    public final void setCardShow(Boolean bool) {
        this.isCardShow = bool;
    }

    public final void setCardStatus(AnchorCardStatus anchorCardStatus) {
        this.cardStatus = anchorCardStatus;
    }

    public final void setData(Map<String, ? extends Object> map) {
        this.data = map;
    }

    public final void setGeckoLoadStatus(AnchorCardGeckoStatus anchorCardGeckoStatus) {
        this.geckoLoadStatus = anchorCardGeckoStatus;
    }

    public final void setHasDownGrade(boolean z) {
        this.hasDownGrade = z;
    }

    public final void setHasShownCard(boolean z) {
        this.hasShownCard = z;
    }

    public final void setRequestBackTime(long j) {
        this.requestBackTime = j;
    }

    public final void setTempoEngineStatus(TempoEnginStatus tempoEnginStatus) {
        this.tempoEngineStatus = tempoEnginStatus;
    }

    public PoiAnchorDataWrapper(Parcel parcel) {
        boolean z;
        boolean z2;
        boolean z3;
        Boolean bool = Boolean.FALSE;
        this.isCardShow = bool;
        this.isCardClickClose = bool;
        this.cardStatus = (AnchorCardStatus) parcel.readParcelable(AnchorCardStatus.class.getClassLoader());
        this.data = parcel.readHashMap(PoiAnchorDataWrapper.class.getClassLoader());
        if (parcel.readByte() == 0) {
            this.isCardShow = null;
        } else {
            if (parcel.readByte() != 0) {
                z = true;
            } else {
                z = false;
            }
            this.isCardShow = Boolean.valueOf(z);
        }
        if (parcel.readByte() == 0) {
            this.isCardClickClose = null;
        } else {
            if (parcel.readByte() != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.isCardClickClose = Boolean.valueOf(z2);
        }
        this.requestBackTime = parcel.readLong();
        this.cardExpireTime = parcel.readLong();
        this.geckoLoadStatus = (AnchorCardGeckoStatus) parcel.readParcelable(AnchorCardGeckoStatus.class.getClassLoader());
        if (parcel.readByte() != 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.hasShownCard = z3;
        this.tempoEngineStatus = (TempoEnginStatus) parcel.readParcelable(TempoEnginStatus.class.getClassLoader());
        this.hasDownGrade = parcel.readByte() != 0;
    }
}
