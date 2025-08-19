package com.ss.android.ugc.aweme.poi.model;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

/* loaded from: classes38.dex */
public class PoiCommodity implements Serializable {

    @SerializedName("book_url")
    public String book_url;

    @SerializedName("queue_status")
    public int queueStatus;

    @SerializedName("queue_url")
    public String queue_url;

    public boolean isAvailable() {
        int i = this.queueStatus;
        if (i >= 2 && i <= 4) {
            return false;
        }
        return true;
    }
}
