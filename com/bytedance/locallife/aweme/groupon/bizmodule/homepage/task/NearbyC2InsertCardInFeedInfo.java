package com.bytedance.locallife.aweme.groupon.bizmodule.homepage.task;

import X.C976630bPe;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes17.dex */
public final class NearbyC2InsertCardInFeedInfo {

    @SerializedName("card_data")
    public final C976630bPe cardData;

    @SerializedName("column")
    public final int column;

    @SerializedName("insert_type")
    public final int insertType;

    @SerializedName("position")
    public final int position;

    @SerializedName("row")
    public final int row;

    public final C976630bPe getCardData() {
        return this.cardData;
    }

    public final int getColumn() {
        return this.column;
    }

    public final int getInsertType() {
        return this.insertType;
    }

    public final int getPosition() {
        return this.position;
    }

    public final int getRow() {
        return this.row;
    }

    public NearbyC2InsertCardInFeedInfo() {
        this(null, 0, 0, 0, 0);
    }

    public NearbyC2InsertCardInFeedInfo(C976630bPe c976630bPe, int i, int i2, int i3, int i4) {
        this.cardData = c976630bPe;
        this.insertType = i;
        this.position = i2;
        this.column = i3;
        this.row = i4;
    }
}
